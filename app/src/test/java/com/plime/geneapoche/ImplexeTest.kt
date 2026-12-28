package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ImplexeTest {
    private fun p(id: Long, pere: Long = 0L, mere: Long = 0L): Personne {
        val q = Personne(id = id)
        q.nom = "N" + id; q.pere = pere; q.mere = mere
        return q
    }

    // A (pere) et B (mere) ont C et D ; C et D ont E : enfant de frere et soeur.
    private val fratrie = listOf(p(1), p(2), p(3, 1, 2), p(4, 1, 2), p(5, 3, 4))

    @Test fun enfantDeFrereEtSoeurACoefficientQuart() {
        assertEquals(0.25, coefficientConsanguinite(fratrie, 5)!!, 1e-9)
    }

    @Test fun enfantDeCousinsGermainsASeizieme() {
        // GP1 (1) et GP2 (2) ont P1 (3) et P2 (4) ; P1 + X(5) ont C1 (6) ; P2 + Y(7) ont C2 (8) ; C1 + C2 ont E (9).
        val l = listOf(p(1), p(2), p(5), p(7), p(3, 1, 2), p(4, 1, 2), p(6, 3, 5), p(8, 4, 7), p(9, 6, 8))
        assertEquals(0.0625, coefficientConsanguinite(l, 9)!!, 1e-9)
    }

    @Test fun enfantDePereEtFilleACoefficientQuart() {
        val l = listOf(p(1), p(2), p(4, 1, 2), p(5, 1, 4))
        assertEquals(0.25, coefficientConsanguinite(l, 5)!!, 1e-9)
    }

    @Test fun sansAncetreCommunLeCoefficientEstNul() {
        val l = listOf(p(1), p(2), p(3, 1, 2), p(4), p(5), p(6, 4, 5), p(7, 3, 6))
        assertEquals(0.0, coefficientConsanguinite(l, 7)!!, 1e-9)
    }

    @Test fun parentInconnuDonneZero() {
        assertEquals(0.0, coefficientConsanguinite(listOf(p(1), p(2, 1, 0)), 2)!!, 1e-9)
    }

    @Test fun implexeDeLaFratrie() {
        val r = analyserImplexe(fratrie[4], fratrie)
        assertEquals(2, r.generations.size)
        assertEquals(2, r.generations[0].places)
        assertEquals(4, r.generations[1].places)
        assertEquals(2, r.generations[1].distincts)
        assertEquals(2, r.generations[1].repetees)
        assertEquals(6, r.placesTotal)
        assertEquals(4, r.distinctsTotal)
        assertEquals(2.0 / 6.0, r.tauxImplexe, 1e-9)
        assertEquals(2, r.repetes.size)
        assertEquals(2, r.repetes[0].occurrences)
        assertNotNull(r.consanguinite)
    }

    @Test fun sansParentsAucunImplexe() {
        val r = analyserImplexe(p(1), listOf(p(1)))
        assertEquals(0, r.placesTotal)
        assertEquals(0.0, r.tauxImplexe, 0.0)
    }

    @Test fun cycleNeBoucleJamais() {
        val l = listOf(p(1, 2, 0), p(2, 1, 0), p(3, 1, 2))
        val r = analyserImplexe(l[2], l)
        assertTrue(r.generations.size <= 12)
        assertEquals(0.0, coefficientConsanguinite(l, 99)!!, 0.0)
    }

    @Test fun pourcentageEnFrancais() {
        assertEquals("25 %", pourcentageFrancais(0.25))
        assertEquals("6,3 %", pourcentageFrancais(0.0625))
        assertEquals("0 %", pourcentageFrancais(0.0))
    }
}
