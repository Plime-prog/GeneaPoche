package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.186 : entrees Geneanet recopiees a la main (aucun acces reseau).
class GeneanetTest {
    @Test
    fun jsonAllerRetourSurLaFiche() {
        val p = Personne(id = 1, nom = "Dupont", prenoms = "Jean")
        p.geneanet.add(LienGeneanet(10, "M. Martin", "https://gw.geneanet.org/x?n=dupont", "Né en 1850 à Bourges"))
        p.geneanet.add(LienGeneanet(11, "", "", "Notes"))
        val relu = Personne.depuisJson(p.versJson())
        assertEquals(p.geneanet, relu.geneanet)
        // Fiche sans Geneanet : aucune cle ecrite.
        assertFalse(Personne(id = 2).versJson().has("geneanet"))
    }

    @Test
    fun fusionEtIdentifiants() {
        val a = listOf(LienGeneanet(1, "A", "u", "t"))
        val b = listOf(LienGeneanet(1, "A", "u", "t"), LienGeneanet(2, "B", "v", "x"), LienGeneanet(3, "C", "u", "t"))
        // Meme id ou meme lien + meme texte : pas de doublon.
        assertEquals(listOf(1L, 2L), LienGeneanet.fusionner(a, b).map { it.id })
        assertEquals(1001L, LienGeneanet.nouvelId(listOf(LienGeneanet(1000)), 1000L))
    }

    @Test
    fun videEtResume() {
        assertTrue(LienGeneanet(1).vide())
        assertFalse(LienGeneanet(1, texte = "x").vide())
        assertEquals("1 entrée", resumeGeneanet(listOf(LienGeneanet(1))))
        assertEquals("2 entrées", resumeGeneanet(listOf(LienGeneanet(1), LienGeneanet(2))))
    }
}
