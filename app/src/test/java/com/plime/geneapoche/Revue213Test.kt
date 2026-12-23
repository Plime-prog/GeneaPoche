package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.213 : titres de generation, age realiste d'un enfant, controle de commune, Geneanet « Homme/Femme », epingles, chronologie.
class Revue213Test {
    private fun p(id: Long, naiss: String, sexe: String = "") =
        Personne(id = id, nom = "N$id", prenoms = "P$id").also { it.dateNaissance = naiss; it.sexe = sexe }

    @Test
    fun trisaieuxEtQuadrisaieux() {
        assertEquals("G4 – Trisaïeux", titreGeneration(4))
        assertEquals("G5 – Quadrisaïeux", titreGeneration(5))
        assertEquals("G6 – Ancêtres", titreGeneration(6))
        assertEquals("G4 – Génération des trisaïeux", titreGenerationLaterale(4))
        assertEquals("G5 – Génération des quadrisaïeux", titreGenerationLaterale(5))
    }

    @Test
    fun ageRealisteDunEnfant() {
        val mere = p(1, "1800", "F")
        val pere = p(2, "1800", "M")
        assertTrue(ageRealisteEnfant(mere, p(3, "1825")))
        assertFalse(ageRealisteEnfant(mere, p(3, "1790")))
        assertFalse(ageRealisteEnfant(mere, p(3, "1808")))
        assertFalse(ageRealisteEnfant(mere, p(3, "1860")))
        assertTrue(ageRealisteEnfant(pere, p(3, "1870")))
        assertTrue(ageRealisteEnfant(mere, p(3, "")))
    }

    @Test
    fun controleDeLaCommune() {
        val connues = listOf("Plouguerneau")
        assertNull(RegistreNegatif.controleCommune("Plouguerneau, 29212, Finistère", connues, emptyList(), true))
        assertNull(RegistreNegatif.controleCommune("plouguerneau", connues, emptyList(), true))
        assertTrue(RegistreNegatif.controleCommune("Plouguernau", connues, emptyList(), true) != null)
        assertNull(RegistreNegatif.controleCommune("Plouguernau", connues, listOf("Plouguernau"), true))
        assertNull(RegistreNegatif.controleCommune("Nimportequoi", emptyList(), emptyList(), false))
    }

    @Test
    fun hommeEtFemmeNeSontPasDesPrenoms() {
        val a = extraireNomGn("Homme sosa Pierre Henri BRUNO 1727-1774")
        assertEquals("M", a!!.sexe)
        assertFalse(a.nom.lowercase().contains("homme"))
        val b = extraireNomGn("Jeanne Femme: Gall 1662-1714")
        assertFalse(b!!.nom.lowercase().contains("femme"))
    }

    @Test
    fun epinglesMasqueesQuandLaRechercheEstTerminee() {
        val t = Piste(id = 1, texte = "x", personneId = 1, creation = 0L, type = "P")
        assertTrue(epinglesVisibles(t))
        t.faite = true
        assertFalse(epinglesVisibles(t))
    }

    @Test
    fun chronologieMemeAnnee() {
        val l = listOf(
            EvtFamille(1850, 0, 0, "Décès"),
            EvtFamille(1850, 0, 0, "Naissance"),
            EvtFamille(1850, 5, 2, "Mariage avec X"),
            EvtFamille(1850, 0, 0, "Sépulture"),
            EvtFamille(1850, 0, 0, "Décès de l'épouse Y")
        )
        val o = ordonnerEvenements(l).map { it.libelle }
        assertEquals(listOf("Naissance", "Mariage avec X", "Décès de l'épouse Y", "Décès", "Sépulture"), o)
    }
}
