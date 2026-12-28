package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NettoyageTest {
    // La classe Personne normalise deja nom, prenoms, lieux et dates a la creation : les valeurs brutes (telles
    // qu'une ancienne saisie ou un import ont pu les laisser) sont donc posees APRES la creation.
    private fun p(id: Long, nom: String, prenoms: String, naiss: String = "", lieu: String = ""): Personne {
        val q = Personne(id = id)
        q.nom = nom; q.prenoms = prenoms; q.dateNaissance = naiss; q.lieuNaissance = lieu
        return q
    }

    @Test fun espacesNormalises() {
        assertEquals("DUPONT Jean", espacesNormalises("  DUPONT   Jean \u00A0"))
        assertEquals("", espacesNormalises("   "))
        assertEquals("Rouen", espacesNormalises("Rouen"))
    }

    @Test fun lApercuNeModifieRien() {
        val base = listOf(p(1, " DUPONT ", "Jean  Paul", "1850", "Rouen"))
        val r = analyserNettoyage(base)
        assertEquals(2, r.propositions.size)
        assertEquals(" DUPONT ", base[0].nom)
        assertEquals("Jean  Paul", base[0].prenoms)
    }

    @Test fun lApplicationCorrigeSeulementLesEspaces() {
        val base = listOf(p(1, " DUPONT ", "Jean  Paul", "1850", "Rouen"), p(2, "MARTIN", "Luc"))
        val r = analyserNettoyage(base)
        assertEquals(2, appliquerNettoyage(base, r.propositions))
        assertEquals("DUPONT", base[0].nom)
        assertEquals("Jean Paul", base[0].prenoms)
        assertEquals("1850", base[0].dateNaissance)
        assertEquals("MARTIN", base[1].nom)
        assertEquals(0, analyserNettoyage(base).propositions.size)
    }

    @Test fun uneValeurChangeeEntreApercuEtApplicationNEstPasTouchee() {
        val base = listOf(p(1, " DUPONT ", "Jean"))
        val r = analyserNettoyage(base)
        base[0].nom = " AUTRE  NOM "
        assertEquals(0, appliquerNettoyage(base, r.propositions))
        assertEquals(" AUTRE  NOM ", base[0].nom)
    }

    @Test fun dateInvalideEtDoublonEtIsoleeSontSignales() {
        val base = listOf(p(1, "DUPONT", "Jean", "31/02/1850"), p(2, "DUPONT", "Jean", "31/02/1850"), p(3, "", ""))
        val r = analyserNettoyage(base)
        assertEquals(2, r.datesInvalides.size)
        assertEquals(1, r.doublons.size)
        assertEquals(1, r.sansNom)
        assertTrue(r.isolees >= 1)
    }

    @Test fun communeEcriteDePlusieursFacons() {
        val base = listOf(p(1, "A", "a", "", "Rouen, 76540, Seine-Maritime"), p(2, "B", "b", "", "ROUEN"), p(3, "C", "c", "", "Caen"))
        val r = analyserNettoyage(base)
        assertEquals(1, r.variantesLieux.size)
        assertEquals(2, r.variantesLieux[0].formes.size)
    }

    @Test fun resumeEnFrancais() {
        val r = analyserNettoyage(listOf(p(1, " A ", "a")))
        val t = resumeNettoyage(r)
        assertTrue(t, t.contains("1 champ avec espaces superflus"))
    }
}
