package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.196 : les blocs Geneanet recopies voyagent dans le fichier .ged (aller-retour complet).
class GeneanetGedcomTest {
    private val texteLong = "Béatrice CLAUDINE GLERAN\nSosa : 649\n\nParents\nsosa Paul GLERAN ca 1660-1720 | avec une barre et un @ et une \\ oblique\n" +
        "Frères et sœurs\n" + "Femme Perrine Gléran ?1679-\n".repeat(30)

    @Test
    fun allerRetourComplet() {
        val p = Personne(id = 1, prenoms = "Béatrice", nom = "Gleran", sexe = "F")
        p.geneanet.add(LienGeneanet(111L, auteur = "Arbre A | privé", lien = "gw.geneanet.org/xx?n=gleran&p=beatrice", texte = texteLong, date = 1765000000000L))
        p.geneanet.add(LienGeneanet(222L, auteur = "Arbre B", texte = "Une ligne"))
        val q = Personne(id = 2, prenoms = "Paul", nom = "Gleran", sexe = "M")
        val ged = construireGedcom(listOf(p, q))
        assertTrue(ged.contains("_GPGN"))
        val retour = importerGedcomRapporte(ged).personnes.first { it.prenoms == "Béatrice" }
        assertEquals(2, retour.geneanet.size)
        val a = retour.geneanet[0]
        assertEquals("Arbre A | privé", a.auteur)
        assertEquals("gw.geneanet.org/xx?n=gleran&p=beatrice", a.lien)
        assertEquals(texteLong.trim(), a.texte.trim())
        assertEquals(1765000000000L, a.date)
        assertEquals("Une ligne", retour.geneanet[1].texte)
        assertTrue(importerGedcomRapporte(ged).personnes.first { it.prenoms == "Paul" }.geneanet.isEmpty())
    }

    @Test
    fun entreeVideNonExportee() {
        val p = Personne(id = 1, prenoms = "Jean", nom = "Dupont")
        p.geneanet.add(LienGeneanet(1L))
        assertFalse(construireGedcom(listOf(p)).contains("_GPGN"))
    }

    @Test
    fun fusionAjouteSansDoublon() {
        val existante = Personne(id = 1, prenoms = "Jean", nom = "Dupont", sexe = "M", dateNaissance = "1850")
        existante.geneanet.add(LienGeneanet(5L, auteur = "A", texte = "x"))
        val imp = Personne(id = 99, prenoms = "Jean", nom = "Dupont", sexe = "M", dateNaissance = "1850")
        imp.geneanet.add(LienGeneanet(7L, auteur = "A", texte = "x"))
        imp.geneanet.add(LienGeneanet(8L, auteur = "B", texte = "y"))
        val base = mutableListOf(existante)
        var n = 1000L
        fusionnerImportees(base, listOf(imp)) { n++ }
        assertEquals(2, base.first { it.id == 1L }.geneanet.size)
    }
}
