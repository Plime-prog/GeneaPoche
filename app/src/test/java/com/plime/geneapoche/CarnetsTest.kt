package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.185 : menu Notes (modele pur).
class CarnetsTest {
    private fun note(id: Long, titre: String = "", texte: String = "", carnet: String = CARNET_DEFAUT,
                     tags: List<String> = emptyList(), liens: List<LienNote> = emptyList(), modif: Long = id, epingle: Boolean = false) =
        Note(id = id, titre = titre, texte = texte, carnet = carnet, tags = tags, liens = liens, creation = id, modification = modif, epinglee = epingle)

    @Test
    fun jsonAllerRetour() {
        val n = note(7, "Acte de Jean", "Voir cote 3E12\nà vérifier", "Berry", listOf("acte", "berry"),
            listOf(LienNote(LIEN_FICHE, 3), LienNote(LIEN_ACTE, 3, "N"), LienNote(LIEN_SOURCE, 9)), epingle = true)
        val b = Carnets.depuisJson(Carnets.versJson(listOf("Berry", "Vide"), listOf(n)))
        assertEquals(listOf("Berry", "Vide"), b.carnets)
        assertEquals(listOf(n), b.notes)
        assertTrue(Carnets.depuisJson("pas du json").notes.isEmpty())
        assertTrue(Carnets.depuisJson(null).carnets.isEmpty())
    }

    @Test
    fun tagsEtTitres() {
        assertEquals("État-civil", normaliserTag("  #État civil "))
        assertEquals("", normaliserTag("#"))
        assertEquals("Note sans titre", titreAffiche(note(1)))
        assertEquals("Première ligne", titreAffiche(note(1, texte = "\n Première ligne \nSuite")))
        assertEquals("Mon titre", titreAffiche(note(1, titre = "Mon titre", texte = "x")))
        assertEquals("Suite · fin", apercuNote(note(1, texte = "Première ligne\nSuite\nfin")))
        assertEquals("Première ligne · Suite", apercuNote(note(1, titre = "T", texte = "Première ligne\nSuite")))
    }

    @Test
    fun rechercheEtFiltres() {
        val a = note(1, "Archives du Cher", "cotes 3E", "Berry", listOf("archives"), modif = 10)
        val b = note(2, "Généalogie Dupont", "Étienne né en 1850", "Général", listOf("dupont", "archives"), modif = 20)
        val c = note(3, "Idée", "à faire", "Général", emptyList(), modif = 5, epingle = true)
        val toutes = listOf(a, b, c)
        assertEquals(listOf(3L, 2L, 1L), Carnets.filtrer(toutes, "", null, null).map { it.id })
        assertEquals(listOf(2L), Carnets.filtrer(toutes, "etienne", null, null).map { it.id })
        assertEquals(listOf(2L, 1L), Carnets.filtrer(toutes, "", null, "archives").map { it.id })
        assertEquals(listOf(1L), Carnets.filtrer(toutes, "cher", "Berry", null).map { it.id })
        assertEquals(listOf("archives" to 2, "dupont" to 1), Carnets.tagsPopulaires(toutes))
        // v0.186 : la majuscule saisie est conservee ; « Dupont » et « dupont » sont la meme etiquette.
        val d = note(4, "D", "", "Général", listOf("Dupont"), modif = 1)
        assertEquals(listOf("archives" to 2, "Dupont" to 2), Carnets.tagsPopulaires(toutes + d))
        assertEquals(listOf(2L, 4L), Carnets.filtrer(toutes + d, "", null, "DUPONT").map { it.id })
    }

    @Test
    fun fusionSansPerte() {
        val a = note(1, "A", "ancien", modif = 5)
        val b = note(2, "B", modif = 6)
        val aNouvelle = a.copy(texte = "plus récent", modification = 9)
        val c = note(3, "C", carnet = "Autre", modif = 7)
        val f = Carnets.fusionner(listOf(CARNET_DEFAUT), listOf(a, b), BlocCarnets(listOf("Autre"), listOf(aNouvelle, c)))
        assertEquals(setOf(1L, 2L, 3L), f.notes.map { it.id }.toSet())
        assertEquals("plus récent", f.notes.first { it.id == 1L }.texte)
        assertTrue("Autre" in f.carnets && CARNET_DEFAUT in f.carnets)
        // une note actuelle plus recente que celle de la sauvegarde est conservee
        val g = Carnets.fusionner(emptyList(), listOf(aNouvelle), BlocCarnets(emptyList(), listOf(a)))
        assertEquals("plus récent", g.notes.single().texte)
    }

    @Test
    fun notesLieesEtIdentifiants() {
        val a = note(1, liens = listOf(LienNote(LIEN_FICHE, 5)), modif = 1)
        val b = note(2, liens = listOf(LienNote(LIEN_ACTE, 5, "M")), modif = 2)
        val c = note(3, liens = listOf(LienNote(LIEN_RECHERCHE, 5)), modif = 3)
        val d = note(4, liens = listOf(LienNote(LIEN_SOURCE, 5)), modif = 4)
        val toutes = listOf(a, b, c, d)
        assertEquals(listOf(2L, 1L), Carnets.notesLiees(toutes, LIEN_FICHE, 5).map { it.id })
        assertEquals(listOf(3L), Carnets.notesLiees(toutes, LIEN_RECHERCHE, 5).map { it.id })
        assertEquals(listOf(4L), Carnets.notesLiees(toutes, LIEN_SOURCE, 5).map { it.id })
        assertFalse(Carnets.notesLiees(toutes, LIEN_FICHE, 6).isNotEmpty())
        assertEquals(1002L, Carnets.nouvelId(listOf(note(1000), note(1001)), 1000L))
    }
}
