package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BilanBaseTest {
    private fun compte(l: List<Int>, e: Int) = l.count { it == e }

    @Test
    fun naissanceProuveeMariageEtDecesManquants() {
        val p = Personne(id = 1, sosa = "4", nom = "A", dateNaissance = "1700", lieuNaissance = "Lyon")
        p.enregistreN = true
        val ind = indicateursBase(p, listOf(p), emptyList(), emptyList())
        assertEquals(6, ind.size)
        assertEquals(2, compte(ind, Preuve.PROUVE))
        assertEquals(4, compte(ind, Preuve.MANQUANT))
    }

    @Test
    fun saisieSansSourceEstAProuver() {
        val p = Personne(id = 1, sosa = "4", nom = "A", dateNaissance = "1700", lieuNaissance = "Lyon")
        val ind = indicateursBase(p, listOf(p), emptyList(), emptyList())
        assertEquals(2, compte(ind, Preuve.A_PROUVER))
    }

    @Test
    fun lieuVideResteManquantMemeSiActeEnregistre() {
        val p = Personne(id = 1, sosa = "4", nom = "A", dateNaissance = "1700")
        p.enregistreN = true
        val ind = indicateursBase(p, listOf(p), emptyList(), emptyList())
        assertEquals(1, compte(ind, Preuve.PROUVE))
    }

    @Test
    fun bilanSurLesSeulsSosa() {
        val a = Personne(id = 1, sosa = "2", nom = "A", dateNaissance = "1700", lieuNaissance = "Lyon")
        val b = Personne(id = 2, nom = "B", dateNaissance = "1700", lieuNaissance = "Lyon")
        val bilan = bilanBaseSosa(listOf(a, b), emptyList(), emptyList())
        assertEquals(1, bilan.personnes)
        assertEquals(0, bilan.personnesProuvees)
    }
}

class SosaParEtatTest {
    @Test
    fun separeAConfirmerATrouverEtPreuves() {
        val p = Personne(id = 1, sosa = "4", nom = "A", dateNaissance = "1700", lieuNaissance = "Lyon")
        val autre = Personne(id = 2, nom = "B", dateNaissance = "1700", lieuNaissance = "Lyon")
        val liste = listOf(p, autre)
        assertEquals(1, sosaParEtat(Preuve.A_PROUVER, liste, emptyList(), emptyList()).size)
        assertEquals(1, sosaParEtat(Preuve.MANQUANT, liste, emptyList(), emptyList()).size)
        assertEquals(0, sosaParEtat(Preuve.PROUVE, liste, emptyList(), emptyList()).size)
        p.enregistreN = true
        assertEquals(1, sosaParEtat(Preuve.PROUVE, liste, emptyList(), emptyList()).size)
    }

    @Test
    fun detailsContiennentLOrigine() {
        val p = Personne(id = 1, sosa = "4", nom = "A", dateNaissance = "1700", lieuNaissance = "Lyon")
        val d = detailsBase(p, listOf(p), emptyList(), emptyList())
        assertEquals("Naissance", d[0].nature)
        assertTrue(d[0].origine.startsWith("saisie sans source"))
    }
}
