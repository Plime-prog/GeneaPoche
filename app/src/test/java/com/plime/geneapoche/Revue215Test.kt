package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Revue215Test {
    @Test
    fun exportLieuxAvecPrecision() {
        assertEquals("Paris 10e, Paris", lieuGedcom("Paris 10e, 75056, Paris", "75"))
        assertEquals("Ferme du Bois, Plouguerneau, Finist\u00E8re", lieuGedcom("Ferme du Bois, Plouguerneau, 29212, Finist\u00E8re", "29"))
        assertEquals("Roubaix, Nord", lieuGedcom("Roubaix, 59, Nord", "59"))
    }

    @Test
    fun reimportDuFormatPropose() {
        assertEquals("Ferme du Bois, Plouguerneau" to "29", couperLieu("Ferme du Bois, Plouguerneau, Finist\u00E8re"))
        assertEquals("Paris 10e" to "75", couperLieu("Paris 10e, Paris"))
        assertEquals("Roubaix" to "59", couperLieu("Roubaix, Nord"))
    }

    @Test
    fun controleCommuneAccepteLaPrecision() {
        val connues = listOf("Plouguerneau", "Paris")
        assertNull(RegistreNegatif.controleCommune("Paris 10e, Paris", connues, emptyList(), true))
        assertNull(RegistreNegatif.controleCommune("Ferme du Bois, Plouguerneau, Finist\u00E8re", connues, emptyList(), true))
        assertNotNull(RegistreNegatif.controleCommune("Inconnuville", connues, emptyList(), true))
    }

    @Test
    fun communeNormaliseeIgnoreArrondissementEtDepartement() {
        assertEquals("paris", RegistreNegatif.communeNormalisee("Paris 10e, Paris"))
        assertEquals("plouguerneau", RegistreNegatif.communeNormalisee("Ferme du Bois, Plouguerneau, Finist\u00E8re"))
        assertEquals("plouguerneau", RegistreNegatif.communeNormalisee("Plouguerneau (29)"))
    }

    @Test
    fun nomsDesGenerationsManques() {
        assertEquals("Trisa\u00EFeux", nomGenerationManques(4))
        assertEquals("Quadrisa\u00EFeux", nomGenerationManques(5))
    }

    @Test
    fun geneanetTanteNEstPasUneSoeur() {
        val texte = listOf(
            "Frères et sœurs", "Femme Anne DUPONT 1890-1950",
            "Grands parents paternels, oncles et tantes",
            "Homme Joseph XXX 1825-1896 mariés (1855)", "Femme Marie YYY 1820-",
            "Femme Marie XXX 1858- non mariés, sans descendants"
        ).joinToString("\n")
        val c = citationsGeneanet(texte)
        assertTrue(c.none { it.relation == RelGn.FRATRIE && it.nom.contains("XXX", ignoreCase = true) })
    }
}
