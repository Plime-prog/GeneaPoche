package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.190 : observations deduites du texte recopie dans le bloc Geneanet.
class ObservationsGeneanetTest {
    private fun pers(id: Long, prenoms: String, nom: String, naissance: String = "") =
        Personne(id = id, prenoms = prenoms, nom = nom, dateNaissance = naissance)

    private fun avecTexte(p: Personne, texte: String, auteur: String = "Marie D.") =
        p.also { it.geneanet.add(LienGeneanet(1L, auteur = auteur, texte = texte)) }

    @Test
    fun citeUneAutrePersonneAvecLExtraitEtLeLien() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Louis DUPONT né en 1825 : mariage avec Anne Bernard le 12/05/1850.")
        val b = pers(2, "Pierre Louis", "Dupont", "1825")
        val obs = observationsGeneanet(b, listOf(a, b))
        assertEquals(1, obs.size)
        assertEquals(1L, obs[0].ficheId)
        assertTrue(obs[0].texte.contains("Marie D."))
        assertTrue(obs[0].texte.contains("12/05/1850"))
    }

    @Test
    fun anneeDejaSurLaFicheNEstPasSignalee() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Dupont né en 1825 à Bourges.")
        val b = pers(2, "Pierre", "Dupont", "12/03/1825")
        // v0.202 : toutes les années figurent déjà sur la fiche : rien de nouveau à signaler
        assertTrue(observationsGeneanet(b, listOf(a, b)).isEmpty())
    }

    @Test
    fun anneeAbsenteEstSignalee() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Dupont né en 1825, marié en 1850 à Bourges.")
        val b = pers(2, "Pierre", "Dupont", "1825")
        val t = observationsGeneanet(b, listOf(a, b))[0].texte
        assertTrue(t, t.contains("à vérifier : 1850"))
    }

    @Test
    fun nomSeulOuAutrePersonneNonCites() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Marie Dupont est née en 1830.")
        val b = pers(2, "Pierre", "Dupont")
        assertTrue(observationsGeneanet(b, listOf(a, b)).isEmpty())
    }

    @Test
    fun proprietaireNonCiteSurSaPropreFiche() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Jean Martin, cultivateur.")
        assertTrue(observationsGeneanet(a, listOf(a)).isEmpty())
    }

    @Test
    fun homonymeSignaleSiMemeNomPrenomsEtNaissance() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Dupont né en 1825, décédé en 1890.")
        val b = pers(2, "Pierre", "Dupont", "1825")
        val c = pers(3, "Pierre", "Dupont", "1825")
        val t = observationsGeneanet(b, listOf(a, b, c))[0].texte
        assertTrue(t, t.contains("homonyme"))
    }

    // v0.200 : un seul prénom ne suffit pas à identifier la personne.
    @Test
    fun unSeulPrenomNeSuffitPas() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Dupont né en 1825, laboureur.")
        val b = pers(2, "Pierre Louis", "Dupont", "1825")
        assertTrue(observationsGeneanet(b, listOf(a, b)).isEmpty())
    }

    @Test
    fun memeNomEtPrenomsMaisAutreNaissanceNonCite() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Dupont né en 1860, laboureur.")
        val b = pers(2, "Pierre", "Dupont", "1825")
        assertTrue(observationsGeneanet(b, listOf(a, b)).isEmpty())
    }

    @Test
    fun sansNaissanceIdentiteUniqueSuffit() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Dupont, laboureur.")
        val b = pers(2, "Pierre", "Dupont")
        assertEquals(1, observationsGeneanet(b, listOf(a, b)).size)
    }

    @Test
    fun sansNaissanceHomonymesNonCites() {
        val a = avecTexte(pers(1, "Jean", "Martin"), "Pierre Dupont, laboureur.")
        val b = pers(2, "Pierre", "Dupont")
        val c = pers(3, "Pierre", "Dupont")
        assertTrue(observationsGeneanet(b, listOf(a, b, c)).isEmpty())
    }
}
