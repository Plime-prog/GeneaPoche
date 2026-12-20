package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.205 : synthese (coches uniquement sur la saisie), liens des enfants, archives, menus sur deux lignes.
class Revue205Test {
    private fun pers(id: Long, prenoms: String = "Jean") =
        Personne(id = id, nom = "DURAND", prenoms = prenoms, sexe = "M", dateNaissance = "1850", dateDeces = "1920")

    private fun neg(type: String, pid: Long) = RechercheNegative(1L, 0L, "Roubaix", "1850", "1850", type, "", pid, "")

    private val ligneN = LigneTab("naissance", "Naissance", "naissance")

    private fun symboles(ps: Piste?, acte: Piste? = null, negs: List<RechercheNegative> = emptyList(),
                         l: LigneTab = ligneN, personnes: List<Personne> = listOf(pers(1)),
                         sources: List<Source> = emptyList(), citations: List<Citation> = emptyList()) =
        TableauRecherches.symboles(l, personnes[0], personnes,
            TableauRecherches.valeurs(l, personnes[0], personnes, ps, sources, citations), acte, negs, sources, citations)

    @Test
    fun cochesDeduitesDeLaFicheEtRienPourLeReste() {
        val p = pers(1).apply { lieuNaissance = "Roubaix, 59512, Nord" }
        val sy = symboles(null, personnes = listOf(p))
        assertEquals("✔", sy[2 + 1]) // commune deduite de la fiche
        assertEquals("", sy[0]) // aucun resultat saisi
        assertEquals("", sy[1]) // pas d'acte
        assertEquals("", sy[7]) // jamais consulte
    }

    @Test
    fun lignesVidesRepliables() {
        assertEquals("R", TableauRecherches.genreRepliable(LigneTab("recensement:1851", "1851", "recensement")))
        assertEquals("BS", TableauRecherches.genreRepliable(LigneTab("bapteme", "B", "bapteme")))
        assertEquals("BS", TableauRecherches.genreRepliable(LigneTab("sepulture", "S", "sepulture")))
        assertEquals(null, TableauRecherches.genreRepliable(ligneN))
        assertEquals("Recensements : 13 lignes vides", TableauRecherches.texteResume("R", 13))
    }

    @Test
    fun filtreParEpingles() {
        val l = listOf(Piste(id = 1L, statut = "A", priorite = 1), Piste(id = 2L, statut = "E", priorite = 1), Piste(id = 3L, statut = "E", priorite = 3))
        assertEquals(3, filtrerParEpingles(l, null, null).size)
        assertEquals(listOf(2L, 3L), filtrerParEpingles(l, "E", null).map { it.id })
        assertEquals(listOf(2L), filtrerParEpingles(l, "E", 1).map { it.id })
    }

    @Test
    fun noteRattachableSeulementSiPasDejaLiee() {
        val a = Note(id = 1L, liens = listOf(LienNote(LIEN_FICHE, 5L)))
        val b = Note(id = 2L)
        assertEquals(listOf(2L), notesRattachables(listOf(a, b), LIEN_FICHE, 5L).map { it.id })
        assertEquals(2, notesRattachables(listOf(a, b), LIEN_FICHE, 6L).size)
    }

    @Test
    fun cochePourToutesSaisies() {
        val ps = Piste(id = 1L, personneId = 1L, methode = "Geneanet", lieu = "Roubaix", registre = "NMD", debut = "1850",
            lien = "https://x", consultation = 5L, resultat = "+")
        assertEquals(listOf("✔", "", "✔", "✔", "✔", "✔", "✔", "✔"), symboles(ps))
    }

    @Test
    fun croixSeulementSiRechercheNegativeEnregistree() {
        val acte = Piste(id = 2L, personneId = 1L, resultat = "-")
        assertEquals("", symboles(null, acte)[1])
        assertEquals("❌", symboles(null, acte, listOf(neg("N", 1L)))[1])
        // une negative d'une autre personne ou d'un autre type ne compte pas
        assertEquals("", symboles(null, acte, listOf(neg("N", 2L)))[1])
        assertEquals("", symboles(null, acte, listOf(neg("D", 1L)))[1])
    }

    @Test
    fun lienDeLEnfantEstCeluiDeSonActeDeNaissance() {
        val p = pers(1); val e = pers(2, "Paul")
        val naissance = Source(id = 10L, type = "naissance", url = "lien-naissance")
        val deces = Source(id = 11L, type = "deces", url = "lien-deces")
        val l = LigneTab("enfant:2", "Enfant", "enfant", enfantId = 2L)
        val seulDeces = listOf(Citation(1L, 11L, 2L))
        assertEquals("", symboles(null, l = l, personnes = listOf(p, e), sources = listOf(naissance, deces), citations = seulDeces)[6])
        assertEquals("", TableauRecherches.lienEnfant(e, listOf(naissance, deces), seulDeces))
        val avecNaissance = seulDeces + Citation(2L, 10L, 2L)
        assertEquals("lien-naissance", TableauRecherches.lienEnfant(e, listOf(naissance, deces), avecNaissance))
        assertEquals("✔", symboles(null, l = l, personnes = listOf(p, e), sources = listOf(naissance, deces), citations = avecNaissance)[6])
    }

    @Test
    fun archivesAllerRetourEtFusion() {
        val json = RegistreNegatif.versJson(emptyList(), mapOf("59" to "liens du Nord", "62" to " ", "75" to "Paris"))
        val lus = RegistreNegatif.archivesDepuisJson(json)
        assertEquals(mapOf("59" to "liens du Nord", "75" to "Paris"), lus)
        assertTrue(RegistreNegatif.depuisJson(json).isEmpty())
        assertTrue(RegistreNegatif.archivesDepuisJson("pas du json").isEmpty())
        assertTrue(RegistreNegatif.archivesDepuisJson(RegistreNegatif.versJson(emptyList())).isEmpty())
        val f = RegistreNegatif.fusionnerArchives(mapOf("59" to "garde"), mapOf("59" to "autre", "13" to "Marseille"))
        assertEquals("garde", f["59"]); assertEquals("Marseille", f["13"])
    }

    @Test
    fun tousLesDepartementsDansLaGrille() {
        val d = departementsArchives()
        assertEquals(NomsDepartements.size, d.size)
        assertEquals(d.size, d.map { it.first }.toSet().size)
        assertTrue(d.any { it.first == "59" && it.second == "Nord" })
        assertFalse(d.any { it.second.isBlank() })
    }

    @Test
    fun menusSurDeuxLignes() {
        assertEquals(4 to 4, repartirDeuxLignes(8))
        assertEquals(4 to 3, repartirDeuxLignes(7))
        assertEquals(1 to 0, repartirDeuxLignes(1))
    }
}
