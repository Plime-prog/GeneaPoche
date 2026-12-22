package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.210 : provenance des informations, identifiant unique, 5 du jour (minimum 4), titre des notes « En cours ».
class Revue210Test {
    private fun pers(id: Long, nom: String = "Dupont", prenoms: String = "Jean") = Personne(id = id, nom = nom, prenoms = prenoms)
    private val src = listOf(Source(1L, titre = "Registre d'Annecy"))
    private val naiss = LigneTab("naissance", "Naissance", "naissance", "N")
    private val ident = LigneTab("identite", "Identité", "identite")

    @Test
    fun uneCitationCertifieAussitot() {
        val p = pers(1L).also { it.dateNaissance = "12/03/1850"; it.lieuNaissance = "Annecy" }
        val sans = Provenance.preuve(naiss, p, listOf(p), src, emptyList())
        assertEquals(Preuve.A_PROUVER, sans.etat)
        assertTrue(sans.origine.contains("saisie sans source"))
        val avec = Provenance.preuve(naiss, p, listOf(p), src, listOf(Citation(1L, 1L, 1L, "N")))
        assertEquals(Preuve.PROUVE, avec.etat)
        assertTrue(avec.origine.contains("Registre d'Annecy"))
        // une citation d'un AUTRE evenement ne certifie pas la naissance
        assertEquals(Preuve.A_PROUVER, Provenance.preuve(naiss, p, listOf(p), src, listOf(Citation(2L, 1L, 1L, "D"))).etat)
        p.enregistreN = true
        assertEquals(Preuve.PROUVE, Provenance.preuve(naiss, p, listOf(p), src, emptyList()).etat)
    }

    @Test
    fun deduiteRecopieeOuManquante() {
        val d = pers(1L).also { it.naissanceCalculee = "vers 1850"; it.naissanceCalculeeSource = "âge lu sur un acte" }
        val pd = Provenance.preuve(naiss, d, listOf(d), src, emptyList())
        assertEquals(Preuve.A_PROUVER, pd.etat)
        assertTrue(pd.valeur.contains("déduite")); assertTrue(pd.origine.startsWith("déduite : âge"))
        val g = pers(2L).also { it.dateNaissance = "1850"; it.geneanet.add(LienGeneanet(1L, texte = "x")) }
        assertTrue(Provenance.preuve(naiss, g, listOf(g), src, emptyList()).origine.contains("Geneanet"))
        val v = pers(3L)
        assertEquals(Preuve.MANQUANT, Provenance.preuve(naiss, v, listOf(v), src, emptyList()).etat)
        assertEquals(Preuve.A_PROUVER, Provenance.preuve(ident, v, listOf(v), src, emptyList()).etat)
        assertEquals(Preuve.PROUVE, Provenance.preuve(ident, v, listOf(v), src, listOf(Citation(1L, 1L, 3L, "N"))).etat)
    }

    @Test
    fun enfantProuveParSonActeEtBilan() {
        val pere = pers(1L); val e = pers(2L, prenoms = "Marie")
        pere.enfants.add(2L)
        val l = LigneTab("enfant:2", "Enfant : Marie", "enfant", enfantId = 2L)
        assertEquals(Preuve.A_PROUVER, Provenance.preuve(l, pere, listOf(pere, e), src, emptyList()).etat)
        assertEquals(Preuve.PROUVE, Provenance.preuve(l, pere, listOf(pere, e), src, listOf(Citation(1L, 1L, 2L, "B"))).etat)
        val b = Provenance.bilan(listOf(Preuve(0, "", ""), Preuve(1, "", ""), Preuve(1, "", ""), Preuve(2, "", "")))
        assertEquals(1, b.prouvees); assertEquals(2, b.aProuver); assertEquals(1, b.manquantes)
    }

    @Test
    fun identifiantUniqueEtHomonymes() {
        val a = pers(1L).also { it.dateNaissance = "12/03/1850" }
        assertEquals("DUPONT-JEAN-1850", Identifiant.cle(a))
        assertEquals("LEFEVRE-ELOISE-0000", Identifiant.cle(pers(2L, "Lefèvre", "Éloïse")))
        val b = pers(3L).also { it.dateNaissance = "1850" }
        val c = pers(4L).also { it.dateNaissance = "1872" }
        assertEquals(listOf(3L), Identifiant.memeIdentifiant(a, listOf(a, b, c)).map { it.id })
        assertTrue(Identifiant.memeIdentifiant(c, listOf(a, b, c)).isEmpty())
        assertEquals(1, Identifiant.homonymes(listOf(a, b, c)).size)
        assertEquals("né(e) en 1872", Identifiant.precision(c))
    }

    @Test
    fun observationsDeDeuxHomonymesRestentDistinctes() {
        val h1 = pers(1L, "Martin", "Jean"); val h2 = pers(2L, "Martin", "Jean")
        val x = pers(3L, "Dupont", "Pierre")
        h1.geneanet.add(LienGeneanet(1L, texte = "Pierre Dupont né en 1825.")); h2.geneanet.add(LienGeneanet(2L, texte = "Pierre Dupont né en 1825."))
        val l = toutesObservationsGeneanet(listOf(h1, h2, x))
        assertTrue(l.size >= 1)
        assertEquals(l.size, l.map { it.second }.distinct().size)
    }

    private fun sosaP(id: Long, n: String) = Personne(id = id, nom = "S$id", prenoms = "P", sosa = n)
    private fun piste(id: Long, pers: Long) = Piste(id = id, texte = "t", personneId = pers, type = "A", categorie = "naissance_date")

    @Test
    fun generationsMonteesJusquAQuatreRecherches() {
        val ps = listOf(sosaP(1, "1"), sosaP(2, "2"), sosaP(3, "4"), sosaP(4, "8"), sosaP(5, "16"))
        val l = (1L..5L).map { piste(it, it) }
        assertEquals(listOf(1L, 2L, 3L), limiterParGeneration(l, ps).map { it.id })
        assertEquals(listOf(1L, 2L, 3L, 4L), limiterParGeneration(l, ps, 2, 4).map { it.id })
        assertEquals(listOf(1L, 2L, 3L, 4L, 5L), limiterParGeneration(l, ps, 2, 5).map { it.id })
        // l'actualisation exclut la selection courante : la generation s'elargit
        assertEquals(listOf(1L, 2L, 3L, 4L), limiterParGeneration(l, ps, 2, 1, setOf(1L, 2L, 3L)).map { it.id })
    }

    @Test
    fun actualisationDonneDeNouvellesRecherches() {
        val l = (1L..9L).map { piste(it, it) }
        val actuelles = listOf(1L, 2L, 3L, 4L, 5L)
        val n = autresRecherches(l, 100L, actuelles)
        assertTrue(n.isNotEmpty())
        assertTrue(n.none { it in actuelles })
    }

    @Test
    fun titreDesNotesEnCours() {
        val b = listOf(BlocEnCours(1L, "texte", listOf(5L), "Mon titre"), BlocEnCours(2L, "", emptyList()))
        val lu = BlocsEnCours.depuisJson(BlocsEnCours.versJson(b))
        assertEquals("Mon titre", lu[0].titre)
        assertEquals("", lu[1].titre)
        assertFalse(lu[1].titre.isNotEmpty())
    }
}
