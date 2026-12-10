package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.138 : un acte localise mais non "enregistre" n'etait plus une recherche ; v0.181 : il l'est de nouveau
// (« Retrouver l'acte de ... », priorite haute) tant que la coche « Enregistre » n'est pas posee.
class ActeNonEnregistreTest {

    @Test
    fun acte_localise_non_enregistre_est_une_recherche() {
        val p = Personne(
            id = 1, nom = "Dupont", prenoms = "Jean", sexe = "M",
            dateNaissance = "05/03/1850", lieuNaissance = "Bourges (18033)"
        )
        val cles = suggestionsPour(p, listOf(p)).map { it.cle }
        assertTrue(cles.toString(), "naissance_enreg" in cles)
        assertEquals(1, prioriteParDefaut(p, "naissance_enreg"))
    }

    @Test
    fun acte_enregistre_n_est_plus_une_recherche() {
        val p = Personne(
            id = 1, nom = "Dupont", prenoms = "Jean", sexe = "M",
            dateNaissance = "05/03/1850", lieuNaissance = "Bourges (18033)"
        ).also { it.enregistreN = true }
        val cles = suggestionsPour(p, listOf(p)).map { it.cle }
        assertFalse(cles.toString(), "naissance_enreg" in cles)
    }

    @Test
    fun plusieurs_actes_non_enregistres_une_seule_recherche() {
        val p = Personne(
            id = 1, nom = "Dupont", prenoms = "Jean", sexe = "M",
            dateNaissance = "05/03/1850", lieuNaissance = "Bourges (18033)",
            dateMariage = "10/05/1875", lieuMariage = "Bourges (18033)"
        )
        val cles = suggestionsPour(p, listOf(p)).map { it.cle }
        assertTrue(cles.toString(), "actes_enreg" in cles)
        assertFalse(cles.toString(), "naissance_enreg" in cles || "mariage_enreg" in cles)
        assertEquals(1, prioriteParDefaut(p, "actes_enreg"))
        p.enregistreM = true
        val apres = suggestionsPour(p, listOf(p)).map { it.cle }
        assertTrue(apres.toString(), "naissance_enreg" in apres)
        assertFalse(apres.toString(), "actes_enreg" in apres)
    }

    @Test
    fun sans_date_l_acte_reste_a_retrouver() {
        val p = Personne(id = 1, nom = "Dupont", prenoms = "Jean", sexe = "M")
        val cles = suggestionsPour(p, listOf(p)).map { it.cle }
        assertTrue(cles.toString(), "naissance_acte" in cles)
        assertFalse(cles.toString(), cles.any { it.endsWith("_enregistrer") })
    }
}
