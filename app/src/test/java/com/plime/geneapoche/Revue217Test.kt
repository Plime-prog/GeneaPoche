package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Revue217Test {
    @Test
    fun finalesEquivalentes() {
        assertTrue(nomApprochant("hubert", "huber"))
        assertTrue(nomApprochant("hubert", "hubere") || nomApprochant("hubert", "huberre"))
        assertTrue(nomApprochant("durand", "durant"))
        assertTrue(nomApprochant("laurent", "laurens"))
        assertTrue(nomApprochant("gauthier", "gautier"))
        assertTrue(nomApprochant("andre", "andr\u00E9"))
        assertFalse(nomApprochant("hubert", "durand"))
    }

    @Test
    fun particulesEtNomsComposes() {
        assertTrue(nomsCompatibles(listOf("le", "roux"), setOf("roux")))
        assertTrue(nomsCompatibles(listOf("roux"), setOf("le", "roux")))
        assertTrue(nomsCompatibles(listOf("dupont", "durand"), setOf("dupond")))
        assertTrue(nomsCompatibles(listOf("de", "la", "fontaine"), setOf("fontaine")))
        assertFalse(nomsCompatibles(listOf("le"), setOf("le", "roux")))
        assertFalse(nomsCompatibles(listOf("martin"), setOf("le", "roux")))
    }

    @Test
    fun sansParticulesGardeLesMotsDuNom() {
        assertEquals(listOf("roux"), sansParticules(listOf("le", "roux")))
    }
}
