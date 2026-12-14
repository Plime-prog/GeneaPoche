package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.191/v0.192 : relations lues dans le texte Geneanet recopie (exemples reels recopies par l'utilisateur).
class RelationsGeneanetTest {
    private val ex1 = """
Béatrice CLAUDINE GLERAN
Sosa : 649
Née le 28 juillet 1697 (dimanche) - Carhaix-Plouguer, 29024, Finistère, Bretagne, France
Décédée le 17 juin 1769 (samedi) - Scaër, 29274, Finistère, Bretagne, France, à l'âge de 71 ans
 
Parents
sosa Paul GLERAN ca 1660-1720
sosa Jeanne Francoise Gall (Le) 1662-1714
 
Union(s) et enfant(s)
Mariée le 9 novembre 1719 (jeudi), Plouguer, Carhaix-Plouguer, 29024, Finistère, Bretagne, France, avec sosa Antoine Laurent BRUNO ca 1672-1752 dont
Homme Antoine BRUNO 1719-1719
Femme Marguerite BRUNO ?1721-?1787
Homme René BRUNO ?1723-?1776
Homme Mathurin BRUNO ?1725-1738
Homme sosa PIERRE Henri BRUNO 1727-1774
Femme Marie BRUNO ?1729-?1779
Homme Francois BRUNO ?1732-?1738
Femme Louise BRUNO ?1738-?1801
Homme Julien BRUNO ca 1740-?1787
 
Frères et sœurs
Femme Perrine Gléran ?1679-
Femme Anne Jacquette Gléran ?1687
Homme Pierre Gleran ?1689
Femme Louise Gléran ?1691
Femme Marguerite Gléran ?1694
Femme sosa Béatrice CLAUDINE GLERAN 1697-1769
"""
    private val ex2 = """
Jean Marie BERTHELOT
Né le 19 octobre 1879 (dimanche) - Bannalec, 29004, Finistère, Bretagne, France
Décédé le 6 avril 1931 (lundi) - Quimperlé, 29233, Finistère, Bretagne, France, à l'âge de 51 ans
Sabotier (1903)
 
Parents
sosa Pierre René Charles BERTHELOT 1832-1892
sosa Marie Véronique NOC (Le) 1841-ca 1912
 
Union(s) et enfant(s)
Marié le 29 juillet 1903 (mercredi), Querrien, 29230, Finistère, Bretagne, France, avec Marie Josephe GOINVIC 1883-1931 dont
Femme Marie Francoise Joséphine BERTHELOT 1905-1986
Femme Marie Josèphe Perrine BERTHELOT 1907-1987
Homme Jean Marie BERTHELOT ?1909-?1935
 
Frères et sœurs
Femme Marie FRANCOISE BERTHELOT 1862-1918
Homme Louis Pierre Marie BERTHELOT 1864-1909
Homme PIERRE Francois BERTHELOT 1867-1909
Homme sosa Yves Nicolas BERTHELOT 1871-1930
Homme Joseph Francois Marie BERTHELOT 1877-1926
Homme Jean Marie BERTHELOT 1879-1931
"""

    private fun de(texte: String, rel: RelGn) = citationsGeneanet(texte).filter { it.relation == rel }

    @Test
    fun nomEtAnnees() {
        val a = extraireNomGn("Homme sosa PIERRE Henri BRUNO ?1727-1774")!!
        assertEquals("PIERRE Henri BRUNO", a.nom); assertEquals(1727, a.naissance); assertEquals(1774, a.deces); assertEquals("M", a.sexe)
        val b = extraireNomGn("sosa Jeanne Francoise Gall (Le) 1662-1714")!!
        assertEquals("Jeanne Francoise Le Gall", b.nom); assertEquals(1662, b.naissance); assertEquals(1714, b.deces)
        val c = extraireNomGn("Femme Perrine Gléran ?1679-")!!
        assertEquals(1679, c.naissance); assertNull(c.deces); assertEquals("F", c.sexe)
        assertEquals(1687, extraireNomGn("Femme Anne Jacquette Gléran ?1687")!!.naissance)
        val d = extraireNomGn("sosa Marie Véronique NOC (Le) 1841-ca 1912")!!
        assertEquals("Marie Véronique Le NOC", d.nom); assertEquals(1912, d.deces)
        assertNull(extraireNomGn("Née le 28 juillet 1697 (dimanche) - Carhaix-Plouguer, 29024, Finistère"))
        assertNull(extraireNomGn("Sabotier (1903)"))
    }

    @Test
    fun exemple1() {
        val parents = de(ex1, RelGn.PARENT)
        assertEquals(listOf("Paul GLERAN", "Jeanne Francoise Le Gall"), parents.map { it.nom })
        assertEquals(listOf("M", "F"), parents.map { it.sexe })
        val conj = de(ex1, RelGn.CONJOINT)
        assertEquals(listOf("Antoine Laurent BRUNO"), conj.map { it.nom })
        assertEquals(1672, conj[0].annee); assertEquals(1752, conj[0].anneeDeces)
        assertEquals(9, de(ex1, RelGn.ENFANT).size)
        assertEquals(6, de(ex1, RelGn.FRATRIE).size)
    }

    @Test
    fun exemple2() {
        assertEquals(2, de(ex2, RelGn.PARENT).size)
        assertEquals(listOf("Marie Josephe GOINVIC"), de(ex2, RelGn.CONJOINT).map { it.nom })
        assertEquals(3, de(ex2, RelGn.ENFANT).size)
        assertEquals(6, de(ex2, RelGn.FRATRIE).size)
    }

    private fun base2(): List<Personne> {
        val pere = Personne(id = 10, prenoms = "Pierre René Charles", nom = "Berthelot", sexe = "M", dateNaissance = "1832")
        val moi = Personne(id = 1, prenoms = "Jean Marie", nom = "Berthelot", sexe = "M", dateNaissance = "19/10/1879", pere = 10)
        val soeur = Personne(id = 11, prenoms = "Marie Francoise", nom = "Berthelot", sexe = "F", dateNaissance = "1862", pere = 10)
        val fils = Personne(id = 12, prenoms = "Jean Marie", nom = "Berthelot", sexe = "M", dateNaissance = "1909", pere = 1)
        moi.geneanet.add(LienGeneanet(1L, auteur = "Auteur", texte = ex2))
        return listOf(pere, moi, soeur, fils)
    }

    @Test
    fun homonymePereFilsDistinguesParLAnnee() {
        val base = base2()
        val moi = base[1]; val fils = base[3]
        val chezFils = observationsGeneanet(fils, base).map { it.texte }
        assertTrue(chezFils.toString(), chezFils.any { it.contains("comme fils de") && it.contains("lien déjà dans la base") })
        val chezMoi = observationsGeneanet(moi, base).map { it.texte }
        assertFalse(chezMoi.toString(), chezMoi.any { it.contains("homonymes") })
        assertTrue(chezMoi.toString(), chezMoi.any { it.contains("Marie Véronique Le NOC") && it.contains("mère") && it.contains("absent(e) de la base") })
        assertTrue(chezMoi.toString(), chezMoi.any { it.contains("Louis Pierre Marie BERTHELOT") && it.contains("frère") })
    }

    @Test
    fun soeurDejaLieeParLePere() {
        val base = base2()
        val t = observationsGeneanet(base[2], base).map { it.texte }
        assertTrue(t.toString(), t.any { it.contains("comme sœur de") && it.contains("lien déjà dans la base") })
    }

    @Test
    fun lienAbsentCoteParentEtAnneeDifferente() {
        val gleran = Personne(id = 1, prenoms = "Béatrice Claudine", nom = "Gleran", sexe = "F", dateNaissance = "28/07/1697")
        val paul = Personne(id = 2, prenoms = "Paul", nom = "Gleran", sexe = "M", dateNaissance = "1661")
        gleran.geneanet.add(LienGeneanet(1L, auteur = "Auteur", texte = ex1))
        val base = listOf(gleran, paul)
        val chezPaul = observationsGeneanet(paul, base).map { it.texte }
        assertTrue(chezPaul.toString(), chezPaul.any { it.contains("comme père de") && it.contains("lien absent de la base") && it.contains("Geneanet 1660, fiche 1661") })
        val chezElle = observationsGeneanet(gleran, base).map { it.texte }
        assertTrue(chezElle.toString(), chezElle.any { it.contains("lien absent de la base") && it.contains("père") })
        assertTrue(chezElle.toString(), chezElle.any { it.contains("Antoine Laurent BRUNO") && it.contains("absent(e) de la base") })
        // la fratrie ne cite pas la personne elle-meme
        assertFalse(chezElle.toString(), chezElle.any { it.contains("Béatrice CLAUDINE GLERAN") })
    }

    @Test
    fun phrasesEcrites() {
        val c = citationsGeneanet("Pierre DUPONT, fils de Jean DUPONT et de Marie LEROY. Marié avec Anne BERNARD.")
        assertEquals(listOf("Jean DUPONT", "Marie LEROY"), c.filter { it.relation == RelGn.PARENT }.map { it.nom })
        assertEquals(listOf("Anne BERNARD"), c.filter { it.relation == RelGn.CONJOINT }.map { it.nom })
    }

    @Test
    fun autreParentDansLaFiche() {
        val nicolas = Personne(id = 2, prenoms = "Nicolas", nom = "Bernais", sexe = "M")
        val autre = Personne(id = 3, prenoms = "Paul", nom = "Autre", sexe = "M")
        val jean = Personne(id = 1, prenoms = "Jean", nom = "Bernais", pere = 3)
        assertEquals(EtatLienGn.AUTRE, etatLienGn(RelGn.PARENT, jean, nicolas, listOf(jean, nicolas, autre)))
    }
}
