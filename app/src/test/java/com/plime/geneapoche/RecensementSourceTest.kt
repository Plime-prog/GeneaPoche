package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RecensementSourceTest {
    private val p = Personne(id = 1, nom = "A", prenoms = "B", dateNaissance = "1880")
    private val src = Source(id = 7, titre = "Recensement Lyon", type = "recensement", commune = "Lyon", periode = "1901")
    private val autre = Source(id = 8, titre = "Etat civil", type = "naissance", periode = "1901")
    private val cit = Citation(id = 1, sourceId = 7, personneId = 1)

    @Test
    fun citationDeLAnneeCouverte() {
        assertNotNull(Provenance.citationRecensement(1901, p, listOf(src), listOf(cit)))
        assertNull(Provenance.citationRecensement(1906, p, listOf(src), listOf(cit)))
    }

    @Test
    fun seulLeTypeRecensementCompte() {
        val c = Citation(id = 2, sourceId = 8, personneId = 1)
        assertNull(Provenance.citationRecensement(1901, p, listOf(autre), listOf(c)))
    }

    @Test
    fun periodeEtenduEt1871Et1872() {
        val s = Source(id = 9, type = "recensement", periode = "1896-1901")
        val c = Citation(id = 3, sourceId = 9, personneId = 1)
        assertNotNull(Provenance.citationRecensement(1896, p, listOf(s), listOf(c)))
        assertNotNull(Provenance.citationRecensement(1901, p, listOf(s), listOf(c)))
        val s71 = Source(id = 10, type = "recensement", periode = "1871")
        val c71 = Citation(id = 4, sourceId = 10, personneId = 1)
        assertNotNull(Provenance.citationRecensement(1872, p, listOf(s71), listOf(c71)))
    }

    @Test
    fun ligneSourceeDevientUnResultat() {
        val l = LigneTab("recensement:1901", "Recensement 1901", "recensement", annee = 1901)
        val pr = Provenance.preuve(l, p, listOf(p), listOf(src), listOf(cit))
        assertEquals(Preuve.PROUVE, pr.etat)
        assertTrue(pr.valeur.contains("Lyon"))
        val sans = Provenance.preuve(l, p, listOf(p), listOf(src), emptyList())
        assertEquals(Preuve.MANQUANT, sans.etat)
    }

    @Test
    fun rechercheSourceeNEstPlusOuverte() {
        val ps = Piste(id = 1, texte = "t", personneId = 1, categorie = "tab:recensement:1901")
        assertTrue(Provenance.rechercheRecensementFaite(ps, listOf(p), listOf(src), listOf(cit)))
        assertFalse(Provenance.rechercheRecensementFaite(ps, listOf(p), listOf(src), emptyList()))
        val autreCat = Piste(id = 2, texte = "t", personneId = 1, categorie = "tab:naissance")
        assertFalse(Provenance.rechercheRecensementFaite(autreCat, listOf(p), listOf(src), listOf(cit)))
    }
}
