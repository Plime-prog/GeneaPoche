package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ComparateurGedcomTest {
    private fun p(id: Long, nom: String, prenoms: String, naiss: String = "", lieu: String = "", sexe: String = "") =
        Personne(id = id, nom = nom, prenoms = prenoms, dateNaissance = naiss, lieuNaissance = lieu, sexe = sexe)

    @Test fun personneAbsenteEstNouvelle() {
        val r = comparerGedcom(listOf(p(1, "DUPONT", "Jean")), listOf(p(1, "MARTIN", "Paul")))
        assertEquals(1, r.nombre(StatutComparaison.NOUVELLE))
    }

    @Test fun personneIdentiqueMemeAvecAccentsEtCasseDeLieu() {
        val base = listOf(p(1, "DUPONT", "Jean", "1850", "Rouen, 76540, Seine-Maritime", "M"))
        val imp = listOf(p(7, "dupont", "jean", "1850", "ROUEN", "m"))
        val r = comparerGedcom(base, imp)
        assertEquals(1, r.nombre(StatutComparaison.IDENTIQUE))
    }

    @Test fun champVideDeLaBaseEstCompletee() {
        val base = listOf(p(1, "DUPONT", "Jean", "1850"))
        val imp = listOf(p(2, "DUPONT", "Jean", "1850", "Rouen"))
        val r = comparerGedcom(base, imp)
        assertEquals(1, r.nombre(StatutComparaison.COMPLETEE))
        assertTrue(r.lignes[0].completees.contains("Naissance, lieu"))
    }

    @Test fun valeurDifferenteEstUnConflit() {
        val base = listOf(p(1, "DUPONT", "Jean", "1850", "Rouen"))
        val imp = listOf(p(2, "DUPONT", "Jean", "1850", "Caen"))
        val r = comparerGedcom(base, imp)
        assertEquals(1, r.nombre(StatutComparaison.CONFLIT))
        assertEquals("Rouen", r.lignes[0].differences[0].base)
        assertEquals("Caen", r.lignes[0].differences[0].fichier)
    }

    @Test fun anneesDeNaissanceIncompatiblesDonnentUneNouvellePersonne() {
        val base = listOf(p(1, "DUPONT", "Jean", "1850"))
        val imp = listOf(p(2, "DUPONT", "Jean", "1880"))
        assertEquals(1, comparerGedcom(base, imp).nombre(StatutComparaison.NOUVELLE))
    }

    @Test fun homonymeSansDateEstAVerifierEtJamaisFusionne() {
        val base = listOf(p(1, "DUPONT", "Jean", "1850"))
        val r = comparerGedcom(base, listOf(p(9, "DUPONT", "Jean", "")))
        assertEquals(1, r.nombre(StatutComparaison.A_VERIFIER))
        assertEquals(0, r.nombre(StatutComparaison.IDENTIQUE))
    }

    @Test fun nomsAvecAccentsEtTiretsSontRapproches() {
        val base = listOf(p(1, "DE LA FONTAINE", "Jean-Pierre", "1850"))
        val r = comparerGedcom(base, listOf(p(9, "de la fontaine", "Jean Pierre", "1850")))
        assertEquals(1, r.nombre(StatutComparaison.IDENTIQUE))
    }

    @Test fun lesConflitsSontListesEnPremier() {
        val base = listOf(p(1, "A", "a", "1850", "Rouen"), p(2, "B", "b", "1850"))
        val imp = listOf(p(3, "B", "b", "1850"), p(4, "C", "c"), p(5, "A", "a", "1850", "Caen"))
        val r = comparerGedcom(base, imp)
        assertEquals(StatutComparaison.CONFLIT, r.lignes[0].statut)
        assertEquals(StatutComparaison.NOUVELLE, r.lignes.last().statut)
    }

    @Test fun resumeEnFrancais() {
        val base = listOf(p(1, "A", "a", "1850", "Rouen"))
        val imp = listOf(p(2, "A", "a", "1850", "Caen"), p(3, "Z", "z"))
        val t = resumeComparaison(comparerGedcom(base, imp, 2, 3))
        assertTrue(t, t.contains("1 personne nouvelle"))
        assertTrue(t, t.contains("1 personne d\u00E9j\u00E0 pr\u00E9sente"))
        assertTrue(t, t.contains("1 en conflit"))
        assertTrue(t, t.contains("2 sources et 3 citations"))
        assertTrue(t, t.contains("conserve la valeur de la base"))
    }
}
