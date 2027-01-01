package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.186 : sous-menus de « Toutes » (Sosa, Enfants, Conjoints, Autres).
class SousMenusRecherchesTest {
    private fun pers(id: Long, sosa: String = "", lateral: String = "") =
        Personne(id = id, nom = "Dupont", prenoms = "P" + id, sosa = sosa, lateral = lateral)

    private fun tache(id: Long, pid: Long) = Piste(id = id, texte = "t", personneId = pid)

    @Test
    fun categories() {
        assertEquals(CAT_SOSA, categorieRecherche(pers(1, sosa = "6")))
        assertEquals(CAT_SOSA, categorieRecherche(pers(1, sosa = "1", lateral = "1")))
        assertEquals(CAT_ENFANTS, categorieRecherche(pers(2, lateral = "1.2")))
        assertEquals(CAT_ENFANTS, categorieRecherche(pers(3, lateral = "6.1")))
        assertEquals(CAT_CONJOINTS, categorieRecherche(pers(2, lateral = "1.2.3b")))
        assertEquals(CAT_CONJOINTS, categorieRecherche(pers(3, lateral = "6.1a")))
        assertEquals(CAT_AUTRES, categorieRecherche(pers(4)))
        assertEquals(CAT_AUTRES, categorieRecherche(pers(5, lateral = "7")))
        assertEquals(CAT_AUTRES, categorieRecherche(null))
    }

    @Test
    fun groupesParSousMenu() {
        val ps = listOf(
            pers(1, sosa = "1"), pers(2, sosa = "2"), pers(3, sosa = "5"),
            pers(4, lateral = "1.1"), pers(5, lateral = "1.1.2"), pers(6, lateral = "2.1"),
            pers(7, lateral = "1.1a"), pers(9, lateral = "1.1.2b"),
            pers(8)
        )
        val t = ps.map { tache(it.id, it.id) }
        fun de(cat: Int) = t.filter { categorieRecherche(ps.first { p -> p.id == it.personneId }) == cat }
        assertEquals(listOf("G0 – De cujus", "G1 – Parents", "G2 – Grands-parents"), sousGroupes(CAT_SOSA, de(CAT_SOSA), ps).map { it.titre })
        assertEquals(
            listOf("G-2 – Génération des petits-enfants du de cujus", "G-1 – Génération des enfants du de cujus", "G0 – Génération du de cujus"),
            sousGroupes(CAT_ENFANTS, de(CAT_ENFANTS), ps).map { it.titre }
        )
        assertEquals(
            listOf("G-2 – Génération des petits-enfants du de cujus", "G-1 – Génération des enfants du de cujus"),
            sousGroupes(CAT_CONJOINTS, de(CAT_CONJOINTS), ps).map { it.titre }
        )
        assertEquals(listOf("Sans numéro"), sousGroupes(CAT_AUTRES, de(CAT_AUTRES), ps).map { it.titre })
        assertTrue(sousGroupes(CAT_SOSA, emptyList(), ps).isEmpty())
    }

    @Test
    fun aucuneRechercheNEstPerdue() {
        val ps = (1L..40L).map { i ->
            when (i % 5) {
                0L -> pers(i, sosa = i.toString())
                1L -> pers(i, lateral = "1." + i)
                2L -> pers(i, lateral = (i + 1).toString() + ".1a")
                3L -> pers(i, lateral = i.toString())
                else -> pers(i)
            }
        }
        val t = ps.map { tache(it.id, it.id) }
        val total = listOf(CAT_SOSA, CAT_ENFANTS, CAT_CONJOINTS, CAT_AUTRES).sumOf { cat ->
            val l = t.filter { categorieRecherche(ps.first { p -> p.id == it.personneId }) == cat }
            sousGroupes(cat, l, ps).sumOf { it.taches.size }
        }
        assertEquals(40, total)
    }

    @Test
    fun lesConjointsOntDesRecherchesMaisPasDansLes5DuJour() {
        val c = pers(14, lateral = "14.1.2a")
        val ps = listOf(c)
        assertTrue(suggestionsPour(c, ps).isNotEmpty())
        assertEquals(CAT_CONJOINTS, categorieRecherche(c))
        assertTrue(!eligibleCinqDuJour(tache(1, 14), ps))
        assertTrue(!eligibleCinqDuJour(tache(2, 15), listOf(pers(15, lateral = "14.1.3")))) // v0.248 : ni descendant ni collatéral, seuls les Sosa
    }

    @Test
    fun generationsLateralesDesExemplesDeLUtilisateur() {
        // Meme echelle que les Sosa : le premier nombre donne la generation, chaque point descend d'un cran.
        assertEquals(0, generationAboville("2.3"))
        assertEquals(3, generationAboville("44.2.3"))
        assertEquals(5, generationAboville("180.1.2"))
        assertEquals(6, generationAboville("226.4"))
        assertEquals(4, generationAboville("132.1.2.1"))
        assertEquals(-1, generationAboville("1.2"))
        assertEquals(null, generationAboville("x.1"))
        // Conjoints (lettre finale) : classes et groupes comme les exemples 2.3c, 226.4a, 132.1.2.1b.
        val ps = listOf(pers(1, lateral = "2.3c"), pers(2, lateral = "226.4a"), pers(3, lateral = "132.1.2.1b"))
        ps.forEach { assertEquals(CAT_CONJOINTS, categorieRecherche(it)) }
        val t = ps.map { tache(it.id, it.id) }
        assertEquals(3, sousGroupes(CAT_CONJOINTS, t, ps).sumOf { it.taches.size })
        assertEquals(
            listOf("G0 – Génération du de cujus", "G4 – Génération des trisaïeux", "G6 – Génération des ancêtres"),
            sousGroupes(CAT_CONJOINTS, t, ps).map { it.titre }
        )
    }
}
