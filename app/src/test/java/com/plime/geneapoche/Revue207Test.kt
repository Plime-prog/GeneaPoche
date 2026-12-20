package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.207 : onglet Manques de la fiche, branches et fonction anti-routine.
class Revue207Test {
    private val JOUR = 24L * 3600L * 1000L

    private fun pers(sosa: Long, nom: String = "NOM$sosa") =
        Personne(id = sosa, sosa = sosa.toString(), nom = nom, prenoms = "Prénom", sexe = if (sosa % 2 == 0L) "M" else "F")

    // Sosa 1 a 15 (huit arriere-grands-parents) + deux enfants de la branche 8 (sosa 16 et 17).
    private val base: List<Personne> = (1L..17L).map { pers(it) }

    @Test
    fun huitBranchesIssuesDesArriereGrandsParents() {
        val b = branchesAscendantes(base)
        assertEquals(8, b.size)
        assertEquals(listOf(8L, 16L, 17L), b[0].membres.map { it.id }.sorted())
        assertEquals("Branche NOM8 (Sosa 8)", b[0].nom)
        assertEquals(listOf(9L), b[1].membres.map { it.id })
    }

    @Test
    fun sansAssezDeGenerationsOnRemonte() {
        val petite = (1L..7L).map { pers(it) }
        assertEquals(4, branchesAscendantes(petite).size)
        assertTrue(branchesAscendantes(listOf(pers(1))).isEmpty())
    }

    @Test
    fun manquesSeulementSansSuivi() {
        val s = suggererBranches(base, SuiviActivite.VIDE, 500 * JOUR)
        assertEquals(1, s.size)
        assertEquals(MotifBranche.MANQUES, s[0].motif)
        assertEquals("8", s[0].branche.racine.sosa)
    }

    @Test
    fun brancheAbandonnee() {
        val maintenant = 200 * JOUR
        val actives = base.filter { it.id !in listOf(8L, 16L, 17L) }.associate { it.id to ActivitePersonne(maintenant - JOUR, 2) }
        val s = suggererBranches(base, SuiviActivite(1L, actives), maintenant)
        val ab = s.first { it.motif == MotifBranche.ABANDONNEE }
        assertEquals("8", ab.branche.racine.sosa)
        assertTrue(ab.detail.contains("jamais ouverte"))
    }

    @Test
    fun branchePeuConsultee() {
        val maintenant = 200 * JOUR
        val m = base.associate { it.id to ActivitePersonne(maintenant - JOUR, if (it.id in listOf(8L, 16L, 17L)) 0 else 3) }
        val s = suggererBranches(base, SuiviActivite(1L, m), maintenant)
        assertEquals(1, s.count { it.motif == MotifBranche.PEU_CONSULTEE })
        assertTrue(s.none { it.motif == MotifBranche.ABANDONNEE })
    }

    @Test
    fun rienAffirmeSiLeSuiviEstTropRecent() {
        val maintenant = 10 * JOUR
        val s = suggererBranches(base, SuiviActivite(maintenant - 2 * JOUR, emptyMap()), maintenant)
        assertTrue(s.none { it.motif == MotifBranche.ABANDONNEE || it.motif == MotifBranche.PEU_CONSULTEE })
    }

    @Test
    fun suiviAllerRetourJsonEtFusion() {
        val a = SuiviActivite(5L, mapOf(1L to ActivitePersonne(100L, 2)))
        val json = RegistreNegatif.versJson(emptyList(), emptyMap(), emptyList(), a)
        val lu = RegistreNegatif.activiteDepuisJson(json)
        assertEquals(5L, lu.depuis); assertEquals(2, lu.parPersonne[1L]?.nb); assertEquals(100L, lu.parPersonne[1L]?.derniere)
        val f = a.fusionner(SuiviActivite(3L, mapOf(1L to ActivitePersonne(90L, 7), 2L to ActivitePersonne(10L, 1))))
        assertEquals(3L, f.depuis); assertEquals(7, f.parPersonne[1L]?.nb); assertEquals(100L, f.parPersonne[1L]?.derniere)
        assertEquals(2, f.parPersonne.size)
        assertEquals(SuiviActivite.VIDE.depuis, RegistreNegatif.activiteDepuisJson("x").depuis)
        val b = a.avec(9L, 200L, true)
        assertEquals(1, b.parPersonne[9L]?.nb); assertEquals(5L, b.depuis)
    }

    @Test
    fun rechercheDeBrancheChoisieParmiLesOuvertes() {
        val s = suggererBranches(base, SuiviActivite.VIDE, 500 * JOUR)
        assertNull(rechercheDeBranchePourLeJour(s, emptyList(), base, "2026-12-20"))
        val dansBranche = Piste(id = 1L, personneId = 16L)
        val ailleurs = Piste(id = 2L, personneId = 12L)
        val r = rechercheDeBranchePourLeJour(s, listOf(ailleurs, dansBranche), base, "2026-12-20")
        assertNotNull(r)
        assertEquals(1L, r!!.second.id)
    }

    @Test
    fun manquesDeLaFiche() {
        val p = Personne(id = 1L, nom = "DURAND", prenoms = "Jean", sexe = "M")
        val sections = sectionsManques(p, listOf(p), emptyList(), emptyList())
        val titres = sections.map { it.titre }
        assertTrue("Naissance" in titres)
        assertTrue("Filiation" in titres)
        assertTrue("Sources" in titres)
        assertEquals(listOf("Date de naissance", "Lieu de naissance"), sections.first { it.titre == "Naissance" }.elements)
        assertEquals(listOf("Père", "Mère"), sections.first { it.titre == "Filiation" }.elements)
        assertTrue(nombreManques(sections) >= 5)
    }

    @Test
    fun enfantSansNaissanceSignale() {
        val e = Personne(id = 2L, nom = "DURAND", prenoms = "Paul")
        val p = Personne(id = 1L, nom = "DURAND", prenoms = "Jean", enfants = mutableListOf(2L), conjoint = 3L)
        val s = sectionsManques(p, listOf(p, e), emptyList(), emptyList())
        assertEquals(listOf("Naissance de Paul"), s.first { it.titre == "Enfants" }.elements)
    }
}
