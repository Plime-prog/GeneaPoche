package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Revue216Test {
    @Test
    fun nomApprochantEstLeMemeNom() {
        assertTrue(nomApprochant("dupont", "dupond"))
        assertTrue(nomApprochant("lemaitre", "lemaistre"))
        assertTrue(nomApprochant("martin", "martin"))
        assertTrue(nomApprochant("hidee", "idee"))
        assertFalse(nomApprochant("dupont", "durand"))
        assertFalse(nomApprochant("roux", "roch"))
    }

    @Test
    fun motDansNomAccepteUneVariante() {
        assertTrue(motDansNom("dupond", setOf("jean", "dupont")))
        assertFalse(motDansNom("durand", setOf("jean", "dupont")))
    }

    @Test
    fun anneeEntreParenthesesEstLaNaissance() {
        val r = extraireNomGn("Homme (1825) Joseph XXX")
        assertEquals(1825, r?.naissance)
        val s = extraireNomGn("Joseph XXX (1825)")
        assertEquals(1825, s?.naissance)
    }

    @Test
    fun nomsDesGenerationsDeLArbre() {
        assertEquals("Trisa\u00EFeux", nomGeneration(4))
        assertEquals("Quadrisa\u00EFeux", nomGeneration(5))
        assertEquals("G\u00E9n\u00E9ration 6", nomGeneration(6))
    }
}
