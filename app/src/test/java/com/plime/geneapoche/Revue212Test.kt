package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.212 : Outils > « En même temps » (population vivante pendant une période, reliée entre elle).
class Revue212Test {
    private fun p(id: Long, naiss: String = "", deces: String = "", sexe: String = "") =
        Personne(id = id, nom = "N$id", prenoms = "P$id").also { it.dateNaissance = naiss; it.dateDeces = deces; it.sexe = sexe }

    @Test
    fun vivantEntreSelonLesDatesConnues() {
        val deux = presenceDe(p(1, "1812", "1887"))
        assertEquals(true, vivantEntre(deux, 1780, 1812))
        assertEquals(true, vivantEntre(deux, 1887, 1900))
        assertEquals(false, vivantEntre(deux, 1888, 1900))
        assertEquals(false, vivantEntre(deux, 1700, 1811))
        // naissance seule : vie supposee d'au plus 100 ans
        val seule = presenceDe(p(2, "1800"))
        assertEquals(true, vivantEntre(seule, 1890, 1895))
        assertEquals(false, vivantEntre(seule, 1901, 1950))
        assertEquals(false, vivantEntre(seule, 1700, 1799))
        // deces seul
        val dc = presenceDe(p(3, "", "1850"))
        assertEquals(true, vivantEntre(dc, 1760, 1770))
        assertEquals(false, vivantEntre(dc, 1851, 1900))
        // aucune date : rien n'est affirme
        assertNull(vivantEntre(presenceDe(p(4)), 1700, 1900))
    }

    @Test
    fun anneeCalculeeEstSignalee() {
        val c = p(1).also { it.naissanceCalculee = "1850" }
        val pr = presenceDe(c)
        assertEquals(1850, pr.naissance); assertTrue(pr.estimee)
        assertEquals("~1850–?", libelleDates(c))
        assertEquals("1812–1887", libelleDates(p(2, "1812", "1887")))
        assertFalse(presenceDe(p(3, "1812", "1887")).estimee)
    }

    @Test
    fun groupeAutourAscendantsFratrieEtConjoint() {
        val base = p(1, "1840", "1900", "M"); val pere = p(2, "1810", "1880", "M"); val mere = p(3, "1815", "1890", "F")
        val gp = p(4, "1780", "1850", "M"); val soeur = p(6, "1842", "1920", "F"); val epouse = p(7, "1845", "1930", "F")
        base.pere = 2; base.mere = 3; soeur.pere = 2; soeur.mere = 3; pere.pere = 4; base.conjoint = 7
        val ps = listOf(base, pere, mere, gp, soeur, epouse)
        val g = groupeAutour(base, ps, true)
        assertEquals(setOf(1L, 2L, 3L, 4L, 6L, 7L), g.map { it.personne.id }.toSet())
        assertEquals("sœur", g.first { it.personne.id == 6L }.relation)
        assertEquals("épouse", g.first { it.personne.id == 7L }.relation)
        assertEquals("grand-père paternel", g.first { it.personne.id == 4L }.relation)
        assertEquals(2, g.first { it.personne.id == 4L }.rang)
        assertEquals(setOf(1L, 2L, 3L, 4L), groupeAutour(base, ps, false).map { it.personne.id }.toSet())
    }

    @Test
    fun periodeEtDomaine() {
        assertEquals(1812 to 1887, periodeParDefaut(p(1, "1812", "1887")))
        assertEquals(1800 to 1880, periodeParDefaut(p(2, "1800")))
        assertEquals(1790 to 1870, periodeParDefaut(p(3, "", "1870")))
        assertNull(periodeParDefaut(p(4)))
        assertTrue(decesInconnu(p(5, "1800")))
        assertEquals(1800 to 1930, domaineAnnees(listOf(p(1, "1800", "1870"), p(2, "1830"))))
        assertNull(domaineAnnees(listOf(p(3))))
    }

    @Test
    fun evenementsEtMariageUneSeuleFois() {
        val a = p(1, "1810", "1880").also { it.dateMariage = "1840"; it.conjoint = 2 }
        val b = p(2, "1815", "1890").also { it.dateMariage = "1840"; it.conjoint = 1 }
        val e = evenementsPeriode(listOf(a, b), 1805, 1845)
        assertEquals(listOf("N", "N", "M"), e.map { it.genre })
        assertEquals(1, e.count { it.genre == "M" })
        assertTrue(evenementsPeriode(listOf(a, b), 1850, 1860).isEmpty())
    }

    @Test
    fun relationsEtPlaces() {
        assertEquals("père", relationDeN(2)); assertEquals("mère", relationDeN(3))
        assertEquals("grand-mère maternelle", relationDeN(7))
        assertEquals("arrière-grand-père", relationDeN(8))
        assertEquals(0, rangDeN(1)); assertEquals(1, rangDeN(3)); assertEquals(3, rangDeN(15))
        assertEquals(400f, abscisseAscendant(1, 800f), 0.01f)
        assertEquals(200f, abscisseAscendant(2, 800f), 0.01f)
        assertEquals(600f, abscisseAscendant(3, 800f), 0.01f)
        assertEquals(50f, abscisseAscendant(8, 800f), 0.01f)
        val s1 = p(1).also { it.sosa = "1"; it.pere = 2 }; val s2 = p(2).also { it.sosa = "2" }
        assertEquals(listOf(1L, 2L), groupeSosa(listOf(s1, s2)).map { it.personne.id })
        assertTrue(groupeSosa(listOf(p(9))).isEmpty())
    }
}
