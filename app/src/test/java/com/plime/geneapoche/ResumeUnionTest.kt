package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.189 : resume d'une union affiche sous le conjoint dans la carte « Conjoint(s) ».
class ResumeUnionTest {
    private fun union(date: String, lieu: String, fin: String = "", dateFin: String = "") =
        UnionResolue(Personne(id = 2L), false, date, "", lieu, "", fin, dateFin)

    @Test
    fun sansInformation() {
        assertEquals("", resumeUnion(union("", "")))
    }

    @Test
    fun mariageSeulementLieu() {
        assertEquals("Mariage : Bourges", resumeUnion(union("", "Bourges")))
    }

    @Test
    fun divorceAjouteApresLeMariage() {
        val r = resumeUnion(union("", "Bourges", "divorce"))
        assertTrue(r, r.endsWith(" · divorce"))
    }
}
