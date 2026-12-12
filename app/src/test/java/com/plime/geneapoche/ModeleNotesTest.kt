package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.187 : les carnets ne sont charges qu'apres le deverrouillage et vides au verrouillage.
class ModeleNotesTest {
    @Test
    fun chargerPuisVider() {
        val m = ModeleNotes(null)
        assertEquals(listOf(CARNET_DEFAUT), m.carnets.toList())
        val json = Carnets.versJson(
            listOf(CARNET_DEFAUT, "Archives"),
            listOf(Note(id = 5, titre = "À voir", carnet = "Archives", tags = listOf("Dupont")))
        )
        m.appliquer(json)
        assertEquals(listOf(CARNET_DEFAUT, "Archives"), m.carnets.toList())
        assertEquals(1, m.notes.size)
        m.vider()
        assertTrue(m.notes.isEmpty())
        assertEquals(listOf(CARNET_DEFAUT), m.carnets.toList())
    }
}
