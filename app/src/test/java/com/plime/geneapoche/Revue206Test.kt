package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.206 : lieux a l'etranger, conversion des anciennes communes.
class Revue206Test {
    @Test
    fun lieuEtrangerReconnuParLePays() {
        assertTrue(lieuEtranger("Mons, Belgique"))
        assertTrue(lieuEtranger("Eglise, Mons, belgique"))
        assertFalse(lieuEtranger("Belgique"))
        assertFalse(lieuEtranger("Roubaix, 59512, Nord"))
        assertTrue(lieuDejaChoisi("Mons, Belgique"))
    }

    @Test
    fun insertionEtrangerGardeLeLieuDit() {
        assertEquals("Mons, Belgique", insererLieuEtranger("Mons", "Belgique"))
        assertEquals("Eglise, Mons, Belgique", insererLieuEtranger("Eglise, Mons", "Belgique"))
        assertEquals("", insererLieuEtranger("", "Belgique"))
    }

    @Test
    fun tableDeReferenceAvecSources() {
        assertTrue(AnciennesCommunes.reference.isNotEmpty())
        AnciennesCommunes.reference.forEach {
            assertTrue(it.source.isNotBlank()); assertTrue(it.date.isNotBlank()); assertTrue(it.deReference)
            assertEquals("74", it.dept)
        }
        val r = AnciennesCommunes.chercher("seyn", emptyList())
        assertEquals(1, r.size)
        assertEquals("Annecy", r[0].actuel); assertEquals("74010", r[0].code)
        assertTrue(AnciennesCommunes.chercher("se", emptyList()).isEmpty())
    }

    @Test
    fun conversionPersonnelleEtJson() {
        val c = ConversionCommune("Hellemmes", "Lille", "59350", "1977", "INSEE")
        assertEquals("59", c.dept)
        assertNull(AnciennesCommunes.valider("Hellemmes", "59350", "INSEE"))
        assertNotNull(AnciennesCommunes.valider("Hellemmes", "59350", " "))
        val json = RegistreNegatif.versJson(emptyList(), emptyMap(), listOf(c) + AnciennesCommunes.reference)
        val lues = RegistreNegatif.anciennesDepuisJson(json)
        assertEquals(listOf(c), lues) // la table de reference n'est pas recopiee dans la sauvegarde
        assertEquals("Lille", AnciennesCommunes.chercher("Hellemmes", lues)[0].actuel)
        val f = AnciennesCommunes.fusionner(lues, listOf(c, ConversionCommune("Lomme", "Lille", "59350", "2000", "INSEE")))
        assertEquals(2, f.size)
        assertTrue(RegistreNegatif.anciennesDepuisJson("pas du json").isEmpty())
    }

    @Test
    fun corseEtOutreMerPourLeDepartement() {
        assertEquals("2A", ConversionCommune("x", "y", "2A004", "", "s").dept)
        assertEquals("971", ConversionCommune("x", "y", "97101", "", "s").dept)
    }
}
