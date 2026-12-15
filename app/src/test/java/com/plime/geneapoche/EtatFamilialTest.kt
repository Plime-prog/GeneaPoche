package com.plime.geneapoche

import org.json.JSONObject
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.197 : etats etablis "sans alliance" / "sans posterite" (recherche terminee).
// Le journal doit cesser de suggerer ce qui est constate, et les etats doivent
// survivre au round-trip JSON (donc aux sauvegardes .gpbak).
class EtatFamilialTest {

    private fun personne(): Personne = Personne(id = 7L, nom = "DURAND", prenoms = "Jean")

    @Test
    fun jsonRoundTrip() {
        val p = personne()
        p.sansAlliance = true
        p.sansPosterite = true
        val q = Personne.depuisJson(p.versJson())
        assertTrue(q.sansAlliance)
        assertTrue(q.sansPosterite)

        val r = Personne.depuisJson(personne().versJson())
        assertFalse(r.sansAlliance)
        assertFalse(r.sansPosterite)
    }

    @Test
    fun sansAllianceFaitTaireConjointEtMariage() {
        val p = personne()
        val avant = suggestionsPour(p, listOf(p)).map { it.cle }
        assertTrue(avant.contains("conjoint"))

        p.sansAlliance = true
        val apres = suggestionsPour(p, listOf(p)).map { it.cle }
        assertFalse(apres.contains("conjoint"))
        assertTrue(apres.none { it.startsWith("mariage") })
    }

    @Test
    fun sansPosteriteFaitTaireEnfants() {
        val p = personne()
        val avant = suggestionsPour(p, listOf(p)).map { it.cle }
        assertTrue(avant.contains("enfants"))

        p.sansPosterite = true
        val apres = suggestionsPour(p, listOf(p)).map { it.cle }
        assertFalse(apres.contains("enfants"))
    }
}
