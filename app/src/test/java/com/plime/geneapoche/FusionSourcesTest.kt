package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.241 : fusion des sources et citations d'un GEDCOM importe.
class FusionSourcesTest {
    private var compteur = 1000L
    private fun id() = ++compteur

    private fun src(id: Long, titre: String, cote: String = "", commune: String = "") =
        Source(id = id, titre = titre, cote = cote, commune = commune)

    private fun cit(id: Long, s: Long, p: Long, page: String = "") = Citation(id = id, sourceId = s, personneId = p, page = page)

    @Test fun sourceAbsenteAjouteeEtCitationRemappee() {
        val sources = mutableListOf<Source>()
        val citations = mutableListOf<Citation>()
        val r = fusionnerSources(sources, citations, listOf(src(1, "BMS Saint-Jean", "5Mi12")), listOf(cit(1, 1, 7, "f 3")), mapOf(7L to 42L)) { id() }
        assertEquals(1, r.sourcesAjoutees); assertEquals(1, r.citationsAjoutees)
        assertEquals(1, sources.size); assertEquals(1, citations.size)
        assertEquals(sources[0].id, citations[0].sourceId)
        assertEquals(42L, citations[0].personneId)
        assertEquals("f 3", citations[0].page)
        assertTrue(sources[0].id > 1000L)
    }

    @Test fun sourceDejaPresenteReconnueSansAccentsNiCasse() {
        val sources = mutableListOf(src(5, "Etat civil", "3E1", "Annecy"))
        val citations = mutableListOf<Citation>()
        val r = fusionnerSources(sources, citations, listOf(src(1, "\u00C9TAT CIVIL", "3e1", "annecy")), listOf(cit(1, 1, 7)), mapOf(7L to 42L)) { id() }
        assertEquals(0, r.sourcesAjoutees); assertEquals(1, r.sourcesReconnues)
        assertEquals(1, sources.size)
        assertEquals(5L, citations[0].sourceId)
    }

    @Test fun fusionRepeteeNeDuplique() {
        val sources = mutableListOf<Source>()
        val citations = mutableListOf<Citation>()
        val imp = listOf(src(1, "Registre", "A1"))
        val cits = listOf(cit(1, 1, 7, "p 2"))
        fusionnerSources(sources, citations, imp, cits, mapOf(7L to 42L)) { id() }
        val r = fusionnerSources(sources, citations, imp, cits, mapOf(7L to 42L)) { id() }
        assertEquals(1, sources.size); assertEquals(1, citations.size)
        assertEquals(0, r.citationsAjoutees); assertEquals(1, r.citationsIgnorees)
    }

    @Test fun citationSansPersonneOuSansSourceIgnoree() {
        val sources = mutableListOf<Source>()
        val citations = mutableListOf<Citation>()
        val r = fusionnerSources(sources, citations, listOf(src(1, "Registre")), listOf(cit(1, 1, 9), cit(2, 77, 7)), mapOf(7L to 42L)) { id() }
        assertEquals(0, citations.size); assertEquals(2, r.citationsIgnorees)
        assertEquals(1, sources.size)
    }

    @Test fun fusionDesPersonnesFournitLaCorrespondanceDesIds() {
        val base = mutableListOf(Personne(id = 1, nom = "DUPONT", prenoms = "Jean", dateNaissance = "01/01/1900"))
        val imp = listOf(
            Personne(id = 1, nom = "DUPONT", prenoms = "Jean", dateNaissance = "01/01/1900"),
            Personne(id = 2, nom = "MARTIN", prenoms = "Anne", dateNaissance = "02/02/1902")
        )
        val res = fusionnerImportees(base, imp) { id() }
        assertEquals(1L, res.idFinal[1L])
        assertEquals(2, base.size)
        assertEquals(base[1].id, res.idFinal[2L])
    }
}
