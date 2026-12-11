package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.184 : sous-menus de « Toutes » (Sosa, Aboville hors Sosa, Latéraux, Autres).
class SousMenusRecherchesTest {
    private fun pers(id: Long, sosa: String = "", lateral: String = "") =
        Personne(id = id, nom = "Dupont", prenoms = "P" + id, sosa = sosa, lateral = lateral)

    private fun tache(id: Long, pid: Long) = Piste(id = id, texte = "t", personneId = pid)

    @Test
    fun categories() {
        assertEquals(CAT_SOSA, categorieRecherche(pers(1, sosa = "6")))
        assertEquals(CAT_SOSA, categorieRecherche(pers(1, sosa = "1", lateral = "1")))
        assertEquals(CAT_ABOVILLE, categorieRecherche(pers(2, lateral = "1.2")))
        assertEquals(CAT_ABOVILLE, categorieRecherche(pers(2, lateral = "1.2.3b")))
        assertEquals(CAT_LATERAUX, categorieRecherche(pers(3, lateral = "6.1")))
        assertEquals(CAT_LATERAUX, categorieRecherche(pers(3, lateral = "12.2")))
        assertEquals(CAT_AUTRES, categorieRecherche(pers(4)))
        assertEquals(CAT_AUTRES, categorieRecherche(null))
    }

    @Test
    fun groupesParSousMenu() {
        val ps = listOf(
            pers(1, sosa = "1"), pers(2, sosa = "2"), pers(3, sosa = "5"),
            pers(4, lateral = "1.1"), pers(5, lateral = "1.1.2"), pers(6, lateral = "2.1"), pers(7, lateral = "5.3"),
            pers(8)
        )
        val t = ps.map { tache(it.id, it.id) }
        fun de(cat: Int) = t.filter { categorieRecherche(ps.first { p -> p.id == it.personneId }) == cat }
        assertEquals(listOf("G0 – De cujus", "G1 – Parents", "G2 – Grands-parents"), sousGroupes(CAT_SOSA, de(CAT_SOSA), ps).map { it.titre })
        assertEquals(listOf("D1 – Enfants", "D2 – Petits-enfants"), sousGroupes(CAT_ABOVILLE, de(CAT_ABOVILLE), ps).map { it.titre })
        assertEquals(
            listOf("Branches de G1 – Parents", "Branches de G2 – Grands-parents"),
            sousGroupes(CAT_LATERAUX, de(CAT_LATERAUX), ps).map { it.titre }
        )
        assertEquals(listOf("Sans numéro"), sousGroupes(CAT_AUTRES, de(CAT_AUTRES), ps).map { it.titre })
        assertTrue(sousGroupes(CAT_SOSA, emptyList(), ps).isEmpty())
    }

    @Test
    fun aucuneRechercheNEstPerdue() {
        val ps = (1L..40L).map { i ->
            when (i % 4) {
                0L -> pers(i, sosa = i.toString())
                1L -> pers(i, lateral = "1." + i)
                2L -> pers(i, lateral = (i + 1).toString() + ".1")
                else -> pers(i)
            }
        }
        val t = ps.map { tache(it.id, it.id) }
        val total = listOf(CAT_SOSA, CAT_ABOVILLE, CAT_LATERAUX, CAT_AUTRES).sumOf { cat ->
            val l = t.filter { categorieRecherche(ps.first { p -> p.id == it.personneId }) == cat }
            sousGroupes(cat, l, ps).sumOf { it.taches.size }
        }
        assertEquals(40, total)
    }
}
