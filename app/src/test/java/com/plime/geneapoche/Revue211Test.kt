package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.211 : cercle Sosa 1 a 15, changement de branche lie au Sosa, actualisation de la branche, acte de naissance rattache.
class Revue211Test {
    private fun sosa(id: Long, n: String, nom: String = "N$id") = Personne(id = id, nom = nom, prenoms = "P", sosa = n)
    private fun piste(id: Long, pers: Long) = Piste(id = id, texte = "t", personneId = pers, type = "A", categorie = "naissance_date")
    private val src = listOf(Source(1L, titre = "Registre"))

    private fun prouvee(id: Long, n: String): Pair<Personne, List<Citation>> {
        val p = sosa(id, n).also { it.dateNaissance = "12/03/2000" }
        return p to listOf(Citation(id * 10, 1L, id, "P"), Citation(id * 10 + 1, 1L, id, "N"))
    }

    @Test
    fun personneProuveeEtCercle() {
        val (a, ca) = prouvee(1L, "1")
        val b = sosa(2L, "2").also { it.dateNaissance = "12/03/2000" }
        assertTrue(personneProuvee(a, listOf(a), src, ca))
        assertFalse(personneProuvee(b, listOf(a, b), src, ca))
        assertNull(cercleSosaOuvert(listOf(a), src, ca))
        assertEquals(setOf(1L, 2L), cercleSosaOuvert(listOf(a, b), src, ca))
        // un Sosa au-dela de 15 ne compte pas dans le cercle
        val loin = sosa(3L, "16")
        assertNull(cercleSosaOuvert(listOf(a, loin), src, ca))
        assertNull(cercleSosaOuvert(emptyList(), src, ca))
    }

    @Test
    fun recherchesDuCercleAvecRepli() {
        val l = listOf(piste(1, 1), piste(2, 2), piste(3, 3))
        assertEquals(listOf(1L, 3L), pistesDuCercle(l, setOf(1L, 3L)).map { it.id })
        assertEquals(3, pistesDuCercle(l, setOf(9L)).size) // cercle sans recherche : rien ne reste vide
        assertEquals(3, pistesDuCercle(l, null).size)
    }

    @Test
    fun brancheLieeAuSosaEtActualisation() {
        // pere (Sosa 12) et fils (Sosa 24) de meme nom : la cible reste le Sosa 12 dans le cercle
        val r = sosa(12L, "12", "Martin"); val f = sosa(24L, "24", "Martin"); val r2 = sosa(13L, "13", "Durand")
        val s1 = SuggestionBranche(MotifBranche.MANQUES, Branche(r, listOf(r, f)), "d", f)
        val s2 = SuggestionBranche(MotifBranche.MANQUES, Branche(r2, listOf(r2)), "d", r2)
        val ps = listOf(r, f, r2)
        val ouvertes = listOf(piste(1, 24L), piste(2, 12L), piste(3, 13L))
        val tous = (0..5).mapNotNull { rechercheDeBranchePourLeJour(listOf(s1, s2), ouvertes, ps, 100L, it, SOSA_CERCLE) }
        assertTrue(tous.isNotEmpty())
        assertTrue(tous.all { it.second.personneId != 24L })
        // l'actualisation change bien la recherche proposee
        val a = rechercheDeBranchePourLeJour(listOf(s1, s2), ouvertes, ps, 100L, 0, SOSA_CERCLE)
        val b = rechercheDeBranchePourLeJour(listOf(s1, s2), ouvertes, ps, 100L, 1, SOSA_CERCLE)
        assertNotNull(a); assertNotNull(b); assertNotEquals(a!!.second.id, b!!.second.id)
        // hors cercle, le descendant redevient possible
        assertTrue((0..5).mapNotNull { rechercheDeBranchePourLeJour(listOf(s1), ouvertes, ps, 100L, it, null) }.any { it.second.personneId == 24L })
    }

    @Test
    fun acteDeNaissanceRattacheQuandCoche() {
        val p = sosa(1L, "1").also { it.dateNaissance = "12/03/1850" }
        val cite = listOf(Citation(1L, 1L, 1L, "P"))
        fun manque(pp: Personne, c: List<Citation>) =
            sectionsManques(pp, listOf(pp), src, c).any { s -> s.elements.any { it.contains("naissance non rattaché") } }
        assertTrue(manque(p, cite))
        assertFalse(manque(p, listOf(Citation(1L, 1L, 1L, "N"))))
        p.enregistreN = true
        assertFalse(manque(p, cite))
    }
}
