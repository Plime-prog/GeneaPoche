package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.199 : registre des recherches negatives.
class RegistreNegatifTest {

    private fun neg(commune: String = "Plouguerneau", debut: String = "1840", fin: String = "1860", type: String = "N", registre: String = "", id: Long = 1L) =
        RechercheNegative(id = id, commune = commune, debut = debut, fin = fin, typeActe = type, registre = registre)

    private fun nee1850(lieu: String = "Plouguerneau"): Personne =
        Personne(id = 1L, nom = "DURAND", prenoms = "Jean", sexe = "M", dateNaissance = "1850", lieuNaissance = lieu)

    private fun cles(p: Personne, negs: List<RechercheNegative>) =
        RegistreNegatif.suggestionsFiltrees(p, listOf(p), negs).map { it.cle }

    // --- normalisation et validation ------------------------------------------

    @Test
    fun communeNormalisee() {
        assertEquals("plouguerneau", RegistreNegatif.communeNormalisee("Plouguerneau (29)"))
        assertEquals("plouguerneau", RegistreNegatif.communeNormalisee("  PLOUGUERNEAU, Finistère "))
        assertEquals("saint brieuc", RegistreNegatif.communeNormalisee("Saint-Brieuc"))
        assertEquals("", RegistreNegatif.communeNormalisee(" (29) "))
    }

    @Test
    fun validation() {
        assertNull(RegistreNegatif.valider("Brest", "1800", "1850", "N"))
        assertNull(RegistreNegatif.valider("Brest", "", "", "*"))
        assertNotNull(RegistreNegatif.valider("", "1800", "1850", "N"))
        assertNotNull(RegistreNegatif.valider("Brest", "18", "1850", "N"))
        assertNotNull(RegistreNegatif.valider("Brest", "1800", "abcd", "N"))
        assertNotNull(RegistreNegatif.valider("Brest", "1900", "1850", "N"))
        assertNotNull(RegistreNegatif.valider("Brest", "1800", "1850", "X"))
    }

    // --- couverture -------------------------------------------------------------

    @Test
    fun couvrePeriodeIncluse() {
        val n = neg()
        assertTrue(RegistreNegatif.couvre(n, "Plouguerneau", "N", "1850", "1850"))
        assertTrue(RegistreNegatif.couvre(n, "plouguerneau (29)", "N", "1840", "1860"))
        assertFalse(RegistreNegatif.couvre(n, "Plouguerneau", "N", "1830", "1850"))
        assertFalse(RegistreNegatif.couvre(n, "Plouguerneau", "N", "1850", "1870"))
    }

    @Test
    fun neCouvrePasAutreCommuneOuAutreType() {
        val n = neg()
        assertFalse(RegistreNegatif.couvre(n, "Lannilis", "N", "1850", "1850"))
        assertFalse(RegistreNegatif.couvre(n, "Plouguerneau", "D", "1850", "1850"))
        assertFalse(RegistreNegatif.couvre(n, "", "N", "1850", "1850"))
    }

    @Test
    fun tousActesCouvreTousLesTypes() {
        val n = neg(type = TYPE_TOUS_ACTES)
        listOf("N", "B", "M", "D", "S").forEach { assertTrue(RegistreNegatif.couvre(n, "Plouguerneau", it, "1850", "1850")) }
    }

    @Test
    fun periodeSansBorneNEstCouverteQueParUneNegativeSansBorne() {
        assertFalse(RegistreNegatif.couvre(neg(), "Plouguerneau", "N", "", ""))
        assertTrue(RegistreNegatif.couvre(neg(debut = "", fin = ""), "Plouguerneau", "N", "", ""))
        assertTrue(RegistreNegatif.couvre(neg(debut = "", fin = ""), "Plouguerneau", "N", "1850", "1850"))
        assertTrue(RegistreNegatif.couvre(neg(debut = "1800", fin = ""), "Plouguerneau", "N", "1850", ""))
        assertFalse(RegistreNegatif.couvre(neg(debut = "1800", fin = ""), "Plouguerneau", "N", "", ""))
    }

    @Test
    fun typeDeSuggestion() {
        assertEquals("N", RegistreNegatif.typeDeSuggestion("naissance_acte"))
        assertEquals("B", RegistreNegatif.typeDeSuggestion("bapteme_date"))
        assertEquals("M", RegistreNegatif.typeDeSuggestion("mariage_enreg"))
        assertEquals("D", RegistreNegatif.typeDeSuggestion("deces_lieu"))
        assertEquals("S", RegistreNegatif.typeDeSuggestion("sepulture_acte"))
        assertNull(RegistreNegatif.typeDeSuggestion("pere"))
        assertNull(RegistreNegatif.typeDeSuggestion("actes_enreg"))
        assertNull(RegistreNegatif.typeDeSuggestion("enfants"))
    }

    // --- journal ----------------------------------------------------------------

    @Test
    fun journalNeReproposePasUneRechercheCouverte() {
        val p = nee1850()
        assertTrue(cles(p, emptyList()).contains("naissance_date"))
        assertFalse(cles(p, listOf(neg())).contains("naissance_date"))
    }

    @Test
    fun journalGardeLesRecherchesNonCouvertes() {
        val p = nee1850()
        val sans = cles(p, emptyList())
        val avec = cles(p, listOf(neg(commune = "Lannilis")))
        assertEquals(sans, avec)
        val horsPeriode = cles(p, listOf(neg(debut = "1700", fin = "1800")))
        assertEquals(sans, horsPeriode)
    }

    @Test
    fun negativeNAffecteQueLeBonType() {
        val p = nee1850()
        val avec = cles(p, listOf(neg(type = "D")))
        assertTrue(avec.contains("naissance_date"))
    }

    @Test
    fun negativeNAffectePasLesAutresSuggestions() {
        val p = nee1850()
        val sans = cles(p, emptyList()).filterNot { it.startsWith("naissance") }
        val avec = cles(p, listOf(neg())).filterNot { it.startsWith("naissance") }
        assertEquals(sans, avec)
    }

    @Test
    fun supprimerLaNegativeFaitRevenirLaRecherche() {
        val p = nee1850()
        assertFalse(cles(p, listOf(neg())).contains("naissance_date"))
        assertTrue(cles(p, emptyList()).contains("naissance_date"))
    }

    // --- JSON et fusion ---------------------------------------------------------

    @Test
    fun jsonAllerRetour() {
        val l = listOf(neg(registre = "Tables décennales", id = 3L).copy(personneId = 7L, note = "Rien \"vu\"", date = 123L), neg(commune = "Brest", id = 4L, type = "*"))
        val r = RegistreNegatif.depuisJson(RegistreNegatif.versJson(l))
        assertEquals(l, r)
    }

    @Test
    fun jsonToleranteLesEntreesInvalides() {
        assertTrue(RegistreNegatif.depuisJson(null).isEmpty())
        assertTrue(RegistreNegatif.depuisJson("").isEmpty())
        assertTrue(RegistreNegatif.depuisJson("pas du json").isEmpty())
        assertTrue(RegistreNegatif.depuisJson("{\"negatives\":[{\"commune\":\"\"}]}").isEmpty())
        val r = RegistreNegatif.depuisJson("{\"negatives\":[{\"commune\":\"Brest\"}]}")
        assertEquals(1, r.size)
        assertEquals(TYPE_TOUS_ACTES, r[0].typeActe)
    }

    @Test
    fun fusionSansDoublon() {
        val base = listOf(neg(id = 1L, registre = "Naissances"))
        val imp = listOf(neg(id = 9L, commune = "plouguerneau (29)", registre = "NAISSANCES"), neg(id = 1L, commune = "Brest"))
        val f = RegistreNegatif.fusionner(base, imp)
        assertEquals(2, f.size)
        assertEquals(f.size, f.map { it.id }.toSet().size)
        assertTrue(f.any { it.commune == "Brest" })
    }

    @Test
    fun fusionIdempotente() {
        val base = listOf(neg(id = 1L), neg(id = 2L, commune = "Brest"))
        assertEquals(base, RegistreNegatif.fusionner(base, base))
    }

    @Test
    fun libelles() {
        assertEquals("Naissances · Plouguerneau · 1840–1860", RegistreNegatif.libelle(neg()))
        assertTrue(RegistreNegatif.libelle(neg(debut = "", fin = "")).endsWith("toutes périodes"))
        assertTrue(RegistreNegatif.libelle(neg(fin = "")).endsWith("depuis 1840"))
        assertTrue(RegistreNegatif.libelle(neg(debut = "")).endsWith("jusqu'en 1860"))
        assertEquals("Baptêmes", RegistreNegatif.nomType("B"))
    }

    @Test
    fun sauvegardeContientLeRegistre() {
        val json = RegistreNegatif.versJson(listOf(neg()))
        val clair = Sauvegarde.jsonSauvegarde(emptyList(), emptyList(), emptyList(), emptyList(), "", "", json)
        val racine = org.json.JSONObject(clair)
        assertEquals(json, racine.getString("negatives"))
        val sans = org.json.JSONObject(Sauvegarde.jsonSauvegarde(emptyList(), emptyList(), emptyList(), emptyList(), "", "", ""))
        assertFalse(sans.has("negatives"))
    }
}
