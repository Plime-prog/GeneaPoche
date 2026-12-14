package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.193 : comparaison de l'en-tete Geneanet avec la fiche, et regroupement des doublons.
class EnteteGeneanetTest {
    private val texte = """
Béatrice CLAUDINE GLERAN
Sosa : 649
Née le 28 juillet 1697 (dimanche) - Carhaix-Plouguer, 29024, Finistère, Bretagne, France
Décédée le 17 juin 1769 (samedi) - Scaër, 29274, Finistère, Bretagne, France, à l'âge de 71 ans
 
Parents
sosa Paul GLERAN ca 1660-1720
 
Union(s) et enfant(s)
Mariée le 9 novembre 1719 (jeudi), Plouguer, Carhaix-Plouguer, 29024, Finistère, Bretagne, France, avec sosa Antoine Laurent BRUNO ca 1672-1752 dont
Homme Antoine BRUNO 1719-1719
"""

    @Test
    fun enteteLue() {
        val ev = enteteGeneanet(texte)
        assertEquals(listOf("naissance", "décès"), ev.map { it.libelle })
        assertEquals("28/07/1697", ev[0].date!!.texte()); assertEquals(listOf("Carhaix-Plouguer"), ev[0].lieux)
        assertEquals("17/06/1769", ev[1].date!!.texte()); assertEquals(listOf("Scaër"), ev[1].lieux)
    }

    @Test
    fun mariageLu() {
        val c = citationsGeneanet(texte).first { it.relation == RelGn.CONJOINT }
        assertEquals("09/11/1719", c.dateUnion!!.texte())
        assertEquals(listOf("Plouguer", "Carhaix-Plouguer"), c.lieuxUnion)
    }

    @Test
    fun etatsDeDate() {
        val d = DateGn(28, 7, 1697)
        assertEquals(EtatDateGn.VIDE, etatDateGn("", d))
        assertEquals(EtatDateGn.EGAL, etatDateGn("28/07/1697", d))
        assertEquals(EtatDateGn.PRECISE, etatDateGn("1697", d))
        assertEquals(EtatDateGn.DIFF, etatDateGn("12/03/1697", d))
        assertEquals(EtatDateGn.DIFF, etatDateGn("1698", d))
        assertEquals(EtatDateGn.EGAL, etatDateGn("28/07/1697", DateGn(null, null, 1697)))
    }

    @Test
    fun ecartsDeLieu() {
        val ev = enteteGeneanet(texte)[0]
        assertEquals("", ecartsEvtGn("28/07/1697", "Carhaix-Plouguer (29024)", ev))
        assertTrue(ecartsEvtGn("28/07/1697", "Scaër", ev).contains("lieu différent de la fiche"))
        assertTrue(ecartsEvtGn("", "", ev).contains("date absente de la fiche ; lieu absent de la fiche"))
    }

    @Test
    fun deuxArbresMemeInformationUneSeuleObservation() {
        val p = Personne(id = 1, prenoms = "Béatrice Claudine", nom = "Gleran", sexe = "F")
        p.geneanet.add(LienGeneanet(1L, auteur = "Arbre A", texte = texte))
        p.geneanet.add(LienGeneanet(2L, auteur = "Arbre B", texte = texte))
        val obs = observationsGeneanet(p, listOf(p)).map { it.texte }
        val naissance = obs.filter { it.contains("naissance le 28/07/1697") }
        assertEquals(obs.toString(), 1, naissance.size)
        assertTrue(naissance[0], naissance[0].startsWith("Geneanet (Arbre A, Arbre B) :"))
    }

    @Test
    fun mariageDifferentDeLaFiche() {
        val b = Personne(id = 1, prenoms = "Béatrice Claudine", nom = "Gleran", sexe = "F", dateNaissance = "28/07/1697",
            lieuNaissance = "Carhaix-Plouguer", dateDeces = "17/06/1769", lieuDeces = "Scaër",
            conjoint = 5, dateMariage = "09/11/1718", lieuMariage = "Scaër")
        val a = Personne(id = 5, prenoms = "Antoine Laurent", nom = "Bruno", sexe = "M", dateNaissance = "1672", conjoint = 1)
        b.geneanet.add(LienGeneanet(1L, auteur = "Arbre A", texte = texte))
        val obs = observationsGeneanet(b, listOf(b, a)).map { it.texte }
        assertTrue(obs.toString(), obs.any { it.contains(": mariage avec") && it.contains("date différente de la fiche") && it.contains("lieu différent de la fiche") })
        assertTrue(obs.toString(), obs.none { it.contains(": naissance") || it.contains(": décès") })
    }
}

// v0.194 : freres et soeurs deja presents dans la base, reconnus malgre un prenom different ou une annee estimee.
class FratrieGeneanetTest {
    private val texte = """
Béatrice CLAUDINE GLERAN
Parents
sosa Paul GLERAN ca 1660-1720
 
Frères et sœurs
Femme Perrine Gléran ?1679-
Femme Anne Jacquette Gléran ?1687
Femme sosa Béatrice CLAUDINE GLERAN 1697-1769
"""

    private fun base(): List<Personne> {
        val paul = Personne(id = 9, prenoms = "Paul", nom = "Gleran", sexe = "M")
        val moi = Personne(id = 1, prenoms = "Béatrice Claudine", nom = "Gleran", sexe = "F", dateNaissance = "28/07/1697", pere = 9)
        // annee de naissance eloignee de l'estimation (1676 contre ?1679 : 3 ans)
        val perrine = Personne(id = 2, prenoms = "Perrine", nom = "Gleran", sexe = "F", dateNaissance = "1675", pere = 9)
        // premier prenom different du premier mot ecrit
        val anne = Personne(id = 3, prenoms = "Jacquette", nom = "Gleran", sexe = "F", dateNaissance = "1687", pere = 9)
        moi.geneanet.add(LienGeneanet(1L, auteur = "Arbre A", texte = texte))
        return listOf(paul, moi, perrine, anne)
    }

    @Test
    fun freresEtSoeursDeLaBaseNeSontPasDitsAbsents() {
        val b = base()
        val obs = observationsGeneanet(b[1], b).map { it.texte }
        assertTrue(obs.toString(), obs.none { it.contains("absent(e) de la base") })
        assertTrue(obs.toString(), obs.none { it.contains("lien absent de la base") })
    }

    @Test
    fun coteFrereLeLienEstDejaDansLaBase() {
        val b = base()
        val t = observationsGeneanet(b[2], b).map { it.texte }
        assertTrue(t.toString(), t.any { it.contains("lien déjà dans la base") && it.contains("Naissance : Geneanet 1679, fiche 1675") })
        val t2 = observationsGeneanet(b[3], b).map { it.texte }
        assertTrue(t2.toString(), t2.any { it.contains("comme sœur de") && it.contains("lien déjà dans la base") })
    }
}
