package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class V168Test {
    private fun couple(): Triple<Personne, Personne, MutableList<Personne>> {
        val lui = Personne(id = 1, nom = "DUPONT", prenoms = "Jean", sexe = "M",
            dateMariage = "10/05/1850", lieuMariage = "Lyon", conjoint = 2)
        val elle = Personne(id = 2, nom = "MARTIN", prenoms = "Anne", sexe = "F",
            dateMariage = "10/05/1850", lieuMariage = "Lyon", conjoint = 1)
        return Triple(lui, elle, mutableListOf(lui, elle))
    }

    @Test fun remariageHommeSansConjointNiDate() {
        val (lui, _, l) = couple()
        assertTrue(aDejaUneUnion(lui, l))
        val a = prefillNouveauMariage(lui, l)
        assertFalse(a.editionFiche)
        assertEquals(1L, a.personneId)
        assertEquals(0L, a.marieeId)
        assertEquals("", a.marieeNom)
        assertEquals("", a.date)
        assertEquals("", a.commune)
        // la fiche d'origine est intacte
        assertEquals("10/05/1850", lui.dateMariage)
        assertEquals(2L, lui.conjoint)
    }

    @Test fun remariageFemmeElleEstLaMariee() {
        val (_, elle, l) = couple()
        val a = prefillNouveauMariage(elle, l)
        assertFalse(a.editionFiche)
        assertEquals(0L, a.personneId)
        assertEquals("", a.nom)
        assertEquals(2L, a.marieeId)
        assertEquals("", a.date)
        assertEquals(1L, elle.conjoint)
    }

    @Test fun personneSansUnionNEstPasUnRemariage() {
        val p = Personne(id = 5, nom = "SEUL", sexe = "M")
        assertFalse(aDejaUneUnion(p, mutableListOf(p)))
    }
}
