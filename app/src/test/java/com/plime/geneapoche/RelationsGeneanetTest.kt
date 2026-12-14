package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.191 : relations (parents, grands-parents, fratrie, enfants, conjoints) lues dans le texte Geneanet recopie.
class RelationsGeneanetTest {
    private val modele = """
Jean BERNAIS
Travailleur de terre au Bas Vallin
Né le jeudi 5 mars 1753 - Cessieu (38)
Décédé le samedi 14 février 1824 (à l'âge de 70 ans) - Sérézin de la Tour
Parents
Nicolas BERNAIS 1712-1772
Benoîte PRIER 1731-1772
Marié le 23 janvier 1777 - Sérézin de la Tour
Avec Claire MUET 1756-1810
Enfants
Claude BERNAIS né le 3 mai 1778
Anne BERNAIS 1778-1812
Frères et sœurs
Jean BERNAIS 1747-1839
Anne BERNAIS 1748
Grands-parents paternels
Jean BERNAIS 1675-1745 et Jeanne PERRIN 1687-1747
Sources
Registre paroissial de Cessieu
"""

    private fun cits() = citationsGeneanet(modele)
    private fun de(rel: RelGn) = cits().filter { it.relation == rel }.map { it.prenoms + " " + it.nom }

    @Test
    fun nomExtrait() {
        val t = extraireNomGn("Marie Yvonne STEPHAN 1785-1855")!!
        assertEquals("Marie Yvonne", t.first); assertEquals("STEPHAN", t.second); assertEquals(1785, t.third)
        assertEquals("LE GALL", extraireNomGn("Jean Brévelaire LE GALL (1761-1828)")!!.second)
        assertNull(extraireNomGn("Né le jeudi 5 mars 1753 - Cessieu (38)"))
        assertNull(extraireNomGn("Registre paroissial de Cessieu"))
    }

    @Test
    fun rubriques() {
        assertEquals(listOf("Nicolas BERNAIS", "Benoîte PRIER"), de(RelGn.PARENT))
        assertEquals(listOf("Claire MUET"), de(RelGn.CONJOINT))
        assertEquals(listOf("Claude BERNAIS", "Anne BERNAIS"), de(RelGn.ENFANT))
        assertEquals(listOf("Jean BERNAIS", "Anne BERNAIS"), de(RelGn.FRATRIE))
        assertEquals(listOf("Jean BERNAIS", "Jeanne PERRIN"), de(RelGn.GRAND_PARENT))
    }

    @Test
    fun phrasesEcrites() {
        val c = citationsGeneanet("Pierre DUPONT, fils de Jean DUPONT et de Marie LEROY. Marié avec Anne BERNARD.")
        assertEquals(listOf("Jean DUPONT", "Marie LEROY"), c.filter { it.relation == RelGn.PARENT }.map { it.prenoms + " " + it.nom })
        assertEquals(listOf("Anne BERNARD"), c.filter { it.relation == RelGn.CONJOINT }.map { it.prenoms + " " + it.nom })
    }

    @Test
    fun lieuApresMarieNEstPasUnConjoint() {
        assertTrue(citationsGeneanet("Marié le 23 janvier 1777 - Sérézin de la Tour").isEmpty())
    }

    @Test
    fun lienAbsentDeLaBaseSignaleDesDeuxCotes() {
        val jean = Personne(id = 1, prenoms = "Jean", nom = "Bernais", dateNaissance = "05/03/1753")
        val nicolas = Personne(id = 2, prenoms = "Nicolas", nom = "Bernais", sexe = "M")
        jean.geneanet.add(LienGeneanet(1L, auteur = "Philippe D.", texte = modele))
        val base = listOf(jean, nicolas)
        val cote_nicolas = observationsGeneanet(nicolas, base).map { it.texte }
        assertTrue(cote_nicolas.toString(), cote_nicolas.any { it.contains("comme père de") && it.contains("lien absent de la base") })
        val cote_jean = observationsGeneanet(jean, base).map { it.texte }
        assertTrue(cote_jean.toString(), cote_jean.any { it.contains("Benoîte PRIER") && it.contains("absent") && it.contains("mère") || it.contains("Benoîte PRIER") && it.contains("absent(e)") })
        assertTrue(cote_jean.toString(), cote_jean.any { it.contains("lien absent de la base") && it.contains("comme p\u00E8re") })
    }

    @Test
    fun lienDejaPresentEtAnneeDifferente() {
        val nicolas = Personne(id = 2, prenoms = "Nicolas", nom = "Bernais", sexe = "M", dateNaissance = "1713")
        val jean = Personne(id = 1, prenoms = "Jean", nom = "Bernais", pere = 2)
        jean.geneanet.add(LienGeneanet(1L, auteur = "Philippe D.", texte = modele))
        val t = observationsGeneanet(nicolas, listOf(jean, nicolas)).map { it.texte }
        assertTrue(t.toString(), t.any { it.contains("lien déjà dans la base") && it.contains("Geneanet 1712, fiche 1713") })
        // du cote de Jean, le lien existe : rien a signaler pour ce parent
        assertTrue(observationsGeneanet(jean, listOf(jean, nicolas)).none { it.texte.contains("lien absent de la base") && it.texte.contains("comme p\u00E8re") })
        assertNotNull(t)
    }

    @Test
    fun autreParentDansLaFiche() {
        val nicolas = Personne(id = 2, prenoms = "Nicolas", nom = "Bernais", sexe = "M")
        val autre = Personne(id = 3, prenoms = "Paul", nom = "Autre", sexe = "M")
        val jean = Personne(id = 1, prenoms = "Jean", nom = "Bernais", pere = 3)
        assertEquals(EtatLienGn.AUTRE, etatLienGn(RelGn.PARENT, jean, nicolas, listOf(jean, nicolas, autre)))
    }
}
