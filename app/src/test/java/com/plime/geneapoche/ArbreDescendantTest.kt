package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.186 : arbre descendant.
class ArbreDescendantTest {
    private fun pers(id: Long, enfants: List<Long> = emptyList(), conjoint: Long = 0L) =
        Personne(id = id, nom = "Dupont", prenoms = "P" + id, enfants = enfants.toMutableList(), conjoint = conjoint)

    @Test
    fun niveauxEtConjoint() {
        val ps = listOf(pers(1, listOf(2, 3), conjoint = 9), pers(9), pers(2, listOf(4)), pers(3), pers(4, listOf(5)), pers(5))
        val r = construireDescendance(ps[0], ps, 2)
        assertEquals(9L, r.conjoint?.id)
        assertEquals(listOf(2L, 3L), r.enfants.map { it.p.id })
        assertEquals(listOf(4L), r.enfants[0].enfants.map { it.p.id })
        // 4 a un enfant (5) au-dela de la profondeur : signale, non affiche.
        assertEquals(1, r.enfants[0].enfants[0].caches)
        assertEquals(0, r.enfants[0].enfants[0].enfants.size)
        assertEquals(4, compterNoeuds(r))
    }

    @Test
    fun cycleEtPlafond() {
        val cycle = listOf(pers(1, listOf(2)), pers(2, listOf(1, 3)), pers(3))
        assertEquals(3, compterNoeuds(construireDescendance(cycle[0], cycle, 9)))
        val larges = (1L..400L).map { pers(it, if (it == 1L) (2L..400L).toList() else emptyList()) }
        val r = construireDescendance(larges[0], larges, 3, maxNoeuds = 50)
        assertNotNull(r)
        assertEquals(50, compterNoeuds(r))
        assertTrue(r.caches > 0)
    }
}
