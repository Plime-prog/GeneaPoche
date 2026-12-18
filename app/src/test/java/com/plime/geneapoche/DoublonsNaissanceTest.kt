package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.200 : un doublon = même nom, mêmes prénoms ET même date de naissance.
class DoublonsNaissanceTest {
    private fun pers(id: Long, prenoms: String, nom: String, naissance: String = "") =
        Personne(id = id, prenoms = prenoms, nom = nom, dateNaissance = naissance)

    @Test
    fun memeNomPrenomsEtNaissanceEstUnDoublon() {
        val d = doublonsPotentiels(listOf(pers(1, "Jean Marie", "Durand", "12/05/1850"), pers(2, "Jean Marie", "DURAND", "12/05/1850")))
        assertEquals(1, d.size)
    }

    @Test
    fun accentsEtCasseIgnores() {
        val d = doublonsPotentiels(listOf(pers(1, "Françoise", "Le Gall", "1850"), pers(2, "francoise", "LE GALL", "1850")))
        assertEquals(1, d.size)
    }

    @Test
    fun naissanceDifferenteNEstPasUnDoublon() {
        assertTrue(doublonsPotentiels(listOf(pers(1, "Jean", "Durand", "1850"), pers(2, "Jean", "Durand", "1851"))).isEmpty())
    }

    @Test
    fun naissanceInconnueNEstPasUnDoublon() {
        assertTrue(doublonsPotentiels(listOf(pers(1, "Jean", "Durand"), pers(2, "Jean", "Durand"))).isEmpty())
        assertTrue(doublonsPotentiels(listOf(pers(1, "Jean", "Durand", "1850"), pers(2, "Jean", "Durand"))).isEmpty())
    }

    @Test
    fun prenomsDifferentsNonDoublon() {
        assertTrue(doublonsPotentiels(listOf(pers(1, "Jean", "Durand", "1850"), pers(2, "Jean Marie", "Durand", "1850"))).isEmpty())
    }

    @Test
    fun dateIncompleteMemeAnnee() {
        assertEquals(1, doublonsPotentiels(listOf(pers(1, "Jean", "Durand", "1850"), pers(2, "Jean", "Durand", "12/05/1850"))).size)
        assertFalse(memeNaissance(pers(1, "J", "D", "12/05/1850"), pers(2, "J", "D", "13/05/1850")))
    }

    @Test
    fun paireGardeeIgnoree() {
        val l = listOf(pers(1, "Jean", "Durand", "1850"), pers(2, "Jean", "Durand", "1850"))
        assertTrue(doublonsPotentiels(l, setOf(cleDoublon(1, 2))).isEmpty())
    }
}
