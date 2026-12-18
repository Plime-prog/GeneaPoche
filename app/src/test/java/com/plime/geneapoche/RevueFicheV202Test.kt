package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.202 : les observations Geneanet ne montrent que ce qui manque dans la base.
class RevueFicheV202Test {
    private fun base(naissanceB: String, texte: String): Pair<Personne, Personne> {
        val a = Personne(id = 1L, prenoms = "Jean", nom = "Martin")
        a.geneanet.add(LienGeneanet(1L, auteur = "Marie D.", texte = texte))
        val b = Personne(id = 2L, prenoms = "Pierre", nom = "Dupont", dateNaissance = naissanceB)
        return a to b
    }

    @Test
    fun phraseDontToutesLesAneesSontSurLaFicheEstIgnoree() {
        val (a, b) = base("12/03/1825", "Pierre Dupont né en 1825 à Bourges.")
        assertTrue(observationsGeneanet(b, listOf(a, b)).isEmpty())
    }

    @Test
    fun phraseAvecUneAnneeAbsenteReste() {
        val (a, b) = base("12/03/1825", "Pierre Dupont né en 1825, décédé en 1890.")
        val l = observationsGeneanet(b, listOf(a, b))
        assertEquals(1, l.size)
        assertTrue(l[0].texte.contains("1890"))
    }

    @Test
    fun journalNeListeQueCeQuiManque() {
        val (a, b) = base("12/03/1825", "Pierre Dupont né en 1825 à Bourges.")
        assertTrue(toutesObservationsGeneanet(listOf(a, b)).isEmpty())
    }
}
