package com.plime.geneapoche

import org.junit.Assert.assertTrue
import org.junit.Test

// v0.195 : sur une grosse base, les observations Geneanet ne doivent pas figer l'ecran
// (avant, des expressions regulieres etaient recompilees des centaines de milliers de fois).
class PerformanceGeneanetTest {
    private val texte = """
Béatrice CLAUDINE GLERAN
Née le 28 juillet 1697 (dimanche) - Carhaix-Plouguer, 29024, Finistère, Bretagne, France
Parents
sosa Paul GLERAN ca 1660-1720
sosa Jeanne Francoise Gall (Le) 1662-1714
Union(s) et enfant(s)
Mariée le 9 novembre 1719 (jeudi), Plouguer, Carhaix-Plouguer, 29024, Finistère, Bretagne, France, avec sosa Antoine Laurent BRUNO ca 1672-1752 dont
Homme Antoine BRUNO 1719-1719
Femme Marguerite BRUNO ?1721-?1787
Homme René BRUNO ?1723-?1776
Homme Mathurin BRUNO ?1725-1738
Femme Marie BRUNO ?1729-?1779
Frères et sœurs
Femme Perrine Gléran ?1679-
Femme Anne Jacquette Gléran ?1687
Homme Pierre Gleran ?1689
Femme Louise Gléran ?1691
"""

    @Test
    fun cinqMillePersonnesSousQuelquesSecondes() {
        val base = ArrayList<Personne>()
        for (i in 1..5000) base.add(Personne(id = i.toLong(), prenoms = "Prenom" + (i % 300), nom = "Nom" + (i % 700), dateNaissance = (1600 + i % 300).toString()))
        val moi = Personne(id = 9000, prenoms = "Béatrice Claudine", nom = "Gleran", sexe = "F", dateNaissance = "1697")
        moi.geneanet.add(LienGeneanet(1L, auteur = "A", texte = texte))
        moi.geneanet.add(LienGeneanet(2L, auteur = "B", texte = texte))
        base.add(moi)
        val debut = System.nanoTime()
        repeat(5) { observationsGeneanet(moi, base) }
        // un autre cas : fiche sans texte Geneanet, mais d'autres fiches en portent
        repeat(5) { observationsGeneanet(base[10], base) }
        val ms = (System.nanoTime() - debut) / 1_000_000L
        assertTrue("trop lent : " + ms + " ms", ms < 8000L)
    }
}
