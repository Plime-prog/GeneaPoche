package com.plime.geneapoche

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.186 : l'enregistrement automatique d'une source compare ses champs (la classe n'est pas une data class).
class SourceAutoEnregistrementTest {
    @Test
    fun comparaisonParChamps() {
        val a = Source(id = 5, titre = "Registre", transcription = "Acte de naissance")
        val b = a.copie()
        assertTrue(a.memesChamps(b))
        b.transcription = "Acte de naissance de Jean"
        assertFalse(a.memesChamps(b))
    }
}
