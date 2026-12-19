package com.plime.geneapoche

import org.junit.Assert.assertFalse
import org.junit.Test

// v0.204 : les actes non enregistres ne sont plus des recherches (ni « Retrouver l'acte », ni « Rechercher l'acte »).
class ActeNonEnregistreTest {

    private fun cles(p: Personne) = suggestionsPour(p, listOf(p)).map { it.cle }

    @Test
    fun acte_localise_non_enregistre_n_est_plus_une_recherche() {
        val p = Personne(
            id = 1, nom = "Dupont", prenoms = "Jean", sexe = "M",
            dateNaissance = "05/03/1850", lieuNaissance = "Bourges (18033)"
        )
        assertFalse(cles(p).toString(), cles(p).any { cleActeNonEnregistre(it) })
    }

    @Test
    fun plusieurs_actes_non_enregistres_aucune_recherche() {
        val p = Personne(
            id = 1, nom = "Dupont", prenoms = "Jean", sexe = "M",
            dateNaissance = "05/03/1850", lieuNaissance = "Bourges (18033)",
            dateMariage = "10/05/1875", lieuMariage = "Bourges (18033)"
        )
        assertFalse(cles(p).toString(), cles(p).any { cleActeNonEnregistre(it) })
    }

    @Test
    fun sans_date_aucune_recherche_d_acte() {
        val p = Personne(id = 1, nom = "Dupont", prenoms = "Jean", sexe = "M")
        assertFalse(cles(p).toString(), cles(p).any { cleActeNonEnregistre(it) })
    }
}
