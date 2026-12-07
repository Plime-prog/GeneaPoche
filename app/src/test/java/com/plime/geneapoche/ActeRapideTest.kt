package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.177 : acte rapide (recherche de la personne, contrôle des doublons) et recherche des sélecteurs.
class ActeRapideTest {
    private fun base() = listOf(
        Personne(id = 1L, nom = "MARTIN", prenoms = "Jean Pierre", sexe = "M", dateNaissance = "12/03/1850", lieuNaissance = "Bourges, 18033, Cher"),
        Personne(id = 2L, nom = "DUPONT", prenoms = "Martine", sexe = "F"),
        Personne(id = 3L, nom = "LÉVÊQUE", prenoms = "Éloïse", sexe = "F"),
        Personne(id = 4L, nom = "MARTIN-DURAND", prenoms = "Paul", sexe = "M")
    )

    @Test fun rechercheParNomOuPrenomDansTousLesOrdres() {
        val b = base()
        assertEquals(listOf(1L), candidatsActeRapide(b, "pierre martin").map { it.id })
        assertEquals(listOf(1L), candidatsActeRapide(b, "jean m").map { it.id })
        assertTrue(candidatsActeRapide(b, "mart").map { it.id }.containsAll(listOf(1L, 2L, 4L)))
    }

    @Test fun rechercheSansAccentsNiMajuscules() {
        val b = base()
        assertEquals(listOf(3L), candidatsActeRapide(b, "leveque eloise").map { it.id })
        assertEquals(listOf(3L), candidatsActeRapide(b, "ÉLOÏSE").map { it.id })
    }

    @Test fun inconnuNeDonneAucunCandidatEtSaisieVideToutesLesFiches() {
        val b = base()
        assertTrue(candidatsActeRapide(b, "zzz").isEmpty())
        assertTrue(candidatsActeRapide(b, "  ").isEmpty())
        assertEquals(4, filtrerPersonnes(b, "").size)
        assertEquals(1, filtrerPersonnes(b, "dupont").size)
    }

    @Test fun doublonExactBloqueEtDateDifferenteAvertit() {
        val jean = base()[0]
        val identique = diagnosticActeRapide(jean, "N", "12/03/1850", "Bourges, 18033, Cher")
        assertNotNull(identique); assertTrue(identique!!.bloquant)
        val autre = diagnosticActeRapide(jean, "N", "13/03/1850", "")
        assertNotNull(autre); assertTrue(autre!!.bloquant)
        assertNull(diagnosticActeRapide(jean, "D", "01/01/1900", ""))
    }

    @Test fun instantaneEtRestaurationRendentLaFicheComme() {
        val p = base()[0]
        val avant = instantaneActe(p, "N")
        p.dateNaissance = "01/01/1900"; p.lieuNaissance = "Paris"; p.deptNaissance = "75"
        restaurerInstantaneActe(p, "N", avant)
        assertEquals("12/03/1850", p.dateNaissance)
        assertEquals("Bourges, 18033, Cher", p.lieuNaissance)
        assertTrue(instantaneActe(p, "E").isEmpty())
    }

    @Test fun acteRapideDejaEnregistreEstRefuse() {
        val p = Personne(id = 9L, nom = "TEST", prenoms = "Anne")
        p.evenementsLibres.add(EvenementLibre(id = 1L, intitule = intituleActeRapide("D"), date = "05/06/1880"))
        val d = diagnosticActeRapide(p, "D", "05/06/1880", "")
        assertNotNull(d); assertTrue(d!!.bloquant)
        assertNull(diagnosticActeRapide(p, "D", "06/06/1880", ""))
    }
}
