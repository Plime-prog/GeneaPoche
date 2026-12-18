package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.201 : veuvage dans la chronologie de la fiche, observations Geneanet, observations du Journal.
class RevueFicheV201Test {
    private fun couple(): Pair<Personne, Personne> {
        val p = Personne(id = 1L, nom = "DURAND", prenoms = "Jean", sexe = "M", dateNaissance = "1850", dateDeces = "1920", conjoint = 2L)
        val c = Personne(id = 2L, nom = "MARTIN", prenoms = "Marie", sexe = "F", dateNaissance = "1852", dateDeces = "12/03/1890", conjoint = 1L)
        p.dateMariage = "1875"
        return p to c
    }

    @Test
    fun veuvageDansLaChronologieDeLaFiche() {
        val (p, c) = couple()
        val l = evenementsFamille(p, listOf(p, c))
        assertTrue(l.any { it.second.contains("Veuvage : décès de l'épouse") && it.first == 1890 })
    }

    @Test
    fun divorceDonneUnDecesSansVeuvage() {
        val (p, c) = couple()
        val u = p.infoUnion(2L, true)!!; u.fin = "divorce"; u.dateFin = "1880"
        val l = evenementsFamille(p, listOf(p, c))
        assertTrue(l.none { it.second.contains("Veuvage") })
        assertTrue(l.any { it.second.contains("Décès de l'épouse") })
    }

    @Test
    fun conjointDecedeApresLaPersonneNEstPasAffiche() {
        val (p, c) = couple()
        c.dateDeces = "1950"
        assertTrue(evenementsFamille(p, listOf(p, c)).none { it.second.contains("épouse") })
    }

    @Test
    fun lienGeneanetDejaPresentMasqueLesObservationsDesAutresFiches() {
        val a = Personne(id = 1L, prenoms = "Jean", nom = "Martin")
        a.geneanet.add(LienGeneanet(1L, auteur = "Marie D.", texte = "Pierre Dupont né en 1825, décédé en 1890."))
        val b = Personne(id = 2L, prenoms = "Pierre", nom = "Dupont", dateNaissance = "1825")
        assertEquals(1, observationsGeneanet(b, listOf(a, b)).size)
        b.geneanet.add(LienGeneanet(2L, lien = "https://exemple.invalid/b"))
        assertTrue(observationsGeneanet(b, listOf(a, b)).isEmpty())
    }

    @Test
    fun journalListeToutesLesObservationsGeneanet() {
        val a = Personne(id = 1L, prenoms = "Jean", nom = "Martin")
        a.geneanet.add(LienGeneanet(1L, auteur = "Marie D.", texte = "Pierre Dupont né en 1825, décédé en 1890."))
        val b = Personne(id = 2L, prenoms = "Pierre", nom = "Dupont", dateNaissance = "1825")
        val l = toutesObservationsGeneanet(listOf(a, b))
        assertTrue(l.isNotEmpty())
        assertTrue(l.any { it.second.contains("Dupont", ignoreCase = true) })
        assertFalse(toutesObservationsGeneanet(listOf(b)).isNotEmpty())
    }
}
