package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Test

class PlausiblesALActeTest {
    private val ne1850 = Personne(id = 1, nom = "A", dateNaissance = "12/03/1850")
    private val ne1900 = Personne(id = 2, nom = "B", dateNaissance = "1900")
    private val sansDate = Personne(id = 3, nom = "C")
    private val liste = listOf(ne1850, ne1900, sansDate)

    @Test
    fun retireLesNesApresLActe() {
        assertEquals(listOf(1L, 3L), plausiblesALActe(liste, 1880).map { it.id })
    }

    @Test
    fun retireLesTropAges() {
        assertEquals(listOf(2L, 3L), plausiblesALActe(liste, 1990).map { it.id })
    }

    @Test
    fun neEnLAnneeDeLActeReste() {
        assertEquals(listOf(1L, 2L, 3L), plausiblesALActe(liste, 1900).map { it.id })
    }

    @Test
    fun acteSansDateNeRetireRien() {
        assertEquals(3, plausiblesALActe(liste, null).size)
    }
}
