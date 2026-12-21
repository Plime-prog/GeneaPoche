package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.209 : En cours, statut « Suspendue », priorites selon le rang, 5 du jour par generation.
class Revue209Test {
    private fun sosa(id: Long, n: String) = Personne(id = id, nom = "S$id", prenoms = "P", sosa = n)
    private fun lateral(id: Long) = Personne(id = id, nom = "L$id", prenoms = "P", lateral = "2.1")
    private fun libre(id: Long) = Personne(id = id, nom = "X$id", prenoms = "P")
    private fun piste(id: Long, pers: Long, statut: String = "A") =
        Piste(id = id, texte = "t", personneId = pers, type = "A", categorie = "naissance_date").also { it.statut = statut }

    @Test
    fun statutSuspendueExisteEtEstExclu() {
        assertTrue(StatutsTache.any { it.first == "S" && it.second == "Suspendue" })
        assertEquals("Suspendue", libelleStatut("S"))
        val ps = listOf(sosa(1, "3"))
        assertTrue(eligibleCinqDuJour(piste(1, 1), ps))
        assertFalse(eligibleCinqDuJour(piste(2, 1, "S"), ps))
    }

    @Test
    fun prioriteSelonLeRangEtBasculeUnique() {
        val ps = listOf(sosa(1, "3"), lateral(2), libre(3))
        assertEquals(1, prioriteSelonRang(ps[0])); assertEquals(2, prioriteSelonRang(ps[1])); assertEquals(3, prioriteSelonRang(ps[2]))
        val l = listOf(piste(1, 1), piste(2, 2), piste(3, 3), piste(4, 1).also { it.faite = true })
        assertEquals(2, appliquerPrioritesSelonRang(l, ps)) // seules les priorites changees sont comptees ; la recherche faite n est pas touchee
        assertEquals(listOf(1, 2, 3, 2), l.map { it.priorite })
        assertEquals(0, appliquerPrioritesSelonRang(l, ps))
    }

    @Test
    fun cinqDuJourTroisPremieresGenerations() {
        val ps = listOf(sosa(1, "1"), sosa(2, "5"), sosa(3, "9"), sosa(4, "20"), lateral(5))
        // G0 (Sosa 1), G2 (Sosa 5) puis G3 (Sosa 9), G4 (Sosa 20)
        val l = listOf(piste(1, 1), piste(2, 2), piste(3, 3), piste(4, 4), piste(5, 5))
        assertEquals(listOf(1L, 2L), limiterParGeneration(l, ps).map { it.id })
        // generations 0 a 2 terminees : on monte d'une generation
        assertEquals(listOf(3L), limiterParGeneration(listOf(l[2], l[3], l[4]), ps).map { it.id })
        assertEquals(listOf(4L), limiterParGeneration(listOf(l[3], l[4]), ps).map { it.id })
        // plus aucun Sosa : les autres recherches sont rendues
        assertEquals(listOf(5L), limiterParGeneration(listOf(l[4]), ps).map { it.id })
    }

    @Test
    fun enCoursEtAjout() {
        val l = listOf(piste(1, 1, "E"), piste(2, 1, "A"), piste(3, 1, "S"), piste(4, 1, "B"), piste(5, 1, "E").also { it.faite = true })
        assertEquals(listOf(1L), recherchesEnCours(l).map { it.id })
        assertEquals(listOf(2L, 4L), recherchesAjoutables(l).map { it.id })
    }

    @Test
    fun blocsLibresJsonEtFusion() {
        val b = listOf(BlocEnCours(1L, "À revoir", listOf(5L, 7L)), BlocEnCours(2L, "", emptyList()))
        val json = RegistreNegatif.versJson(emptyList(), emptyMap(), emptyList(), SuiviActivite.VIDE, b)
        val lu = RegistreNegatif.blocsDepuisJson(json)
        assertEquals(2, lu.size)
        assertEquals("À revoir", lu[0].texte); assertEquals(listOf(5L, 7L), lu[0].personnes)
        val f = BlocsEnCours.fusionner(lu, listOf(BlocEnCours(2L, "autre", emptyList()), BlocEnCours(3L, "n", listOf(1L))))
        assertEquals(3, f.size); assertEquals("", f[1].texte)
        assertEquals(4L, BlocsEnCours.nouvelId(f))
        assertTrue(RegistreNegatif.blocsDepuisJson("x").isEmpty())
    }
}
