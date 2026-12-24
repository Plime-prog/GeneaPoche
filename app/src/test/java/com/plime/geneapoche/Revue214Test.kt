package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

// v0.214 : 5 du jour garantis, Geneanet (nombres, années), chronologie, repères et remplissage de « En même temps ».
class Revue214Test {
    private fun pers(id: Long, nom: String, prenoms: String, naiss: String = "", deces: String = "") =
        Personne(id = id, nom = nom, prenoms = prenoms).also { it.dateNaissance = naiss; it.dateDeces = deces }

    @Test
    fun remplissageDeLaCase() {
        val mere = pers(1, "A", "B", "1830", "1880")
        // periode 1850-1910 (60 ans) ; vie jusqu'en 1880 : 30 ans en commun = la moitie
        assertEquals(0.5f, fractionCommune(presenceDe(mere), 1850, 1910), 0.001f)
        assertEquals(1f, fractionCommune(presenceDe(mere), 1850, 1880), 0.001f)
        assertEquals(0f, fractionCommune(presenceDe(mere), 1881, 1910), 0.001f)
        assertEquals(1f, fractionCommune(presenceDe(mere), 1860, 1860), 0.001f)
        assertEquals(0f, fractionCommune(presenceDe(pers(2, "A", "C")), 1850, 1910), 0.001f)
    }

    @Test
    fun genreDesReperes() {
        assertEquals("P", genreRepere("Naissance"))
        assertEquals("P", genreRepere("Mariage avec X"))
        assertEquals("D", genreRepere("Naissance (vers, calculée)"))
        assertEquals("D", genreRepere("Naissance de la fille Y"))
        assertEquals("D", genreRepere("Veuvage : décès de l'épouse Z"))
        assertEquals("P", genreRepere("Décès"))
        val p = pers(1, "A", "B", "1800", "1870")
        assertTrue(reperesPersonnels(p, listOf(p)).any { it.texte == "Décès" && it.genre == "P" })
    }

    @Test
    fun cinqDuJourAvecPeuDeRecherchesEligibles() {
        val sosa = pers(1, "A", "B", "1800").also { it.sosa = "1" }
        val obs = (1..5).map { Piste(id = it.toLong(), texte = "o$it", personneId = 1, categorie = "obs:$it") }
        val vraies = (10..12).map { Piste(id = it.toLong(), texte = "r$it", personneId = 1, categorie = "tab:x$it") }
        // eligibles = uniquement des observations converties : les « autres » sont tout de meme trouvees dans les recherches ouvertes
        val r = autresDuJour(obs, obs + vraies, listOf(sosa), emptyList(), null, 20000L, 0, 3)
        assertEquals(3, r.size)
        assertEquals(setOf(10L, 11L, 12L), r.map { it.id }.toSet().intersect(setOf(10L, 11L, 12L)))
        // l'actualisation change le tirage
        val r2 = autresDuJour(vraies + obs, vraies + obs, listOf(sosa), emptyList(), 10L, 20000L, 1, 3)
        assertEquals(3, r2.size)
        assertFalse(r2.any { it.id == 10L })
    }

    @Test
    fun geneanetIgnoreLesNombresApresHommeFemme() {
        val a = extraireNomGn("Homme sosa 12 Pierre Henri BRUNO 1727-1774")!!
        assertEquals("Pierre Henri BRUNO", a.nom)
        assertEquals(1727, a.naissance); assertEquals(1774, a.deces)
        val b = extraireNomGn("Femme 1662-1714 Jeanne Gall")
        assertTrue(b == null || !b.nom.contains("1662"))
    }

    @Test
    fun incoherenceDesAnnees() {
        val q = pers(2, "BRUNO", "Pierre", "1731", "1774")
        val o = pers(1, "GALL", "Anne", "1760")
        o.geneanet = mutableListOf(LienGeneanet(id = 1, texte = "Parents\nHomme sosa Pierre BRUNO 1727-1774"))
        val l = incoherencesAnneesGeneanet(listOf(o, q))
        assertEquals(1, l.size)
        assertEquals(2L, l[0].first)
        assertTrue(l[0].second.contains("naissance : Geneanet 1727, base 1731"))
        // annees concordantes : rien
        q.dateNaissance = "1727"
        assertTrue(incoherencesAnneesGeneanet(listOf(o, q)).isEmpty())
    }

    @Test
    fun evenementAnneeSeuleApresLesEvenementsDates() {
        val e = listOf(
            18500305L to "ev:N",
            18500000L to "fam:0",       // annee seule
            18500620L to "evl:1",
            18501110L to "ev:D"
        )
        assertEquals(listOf("ev:N", "evl:1", "fam:0", "ev:D"), ordonnerChronologie(e).map { it.second })
    }

    @Test
    fun cleDepuisLigneGardeLeJour() {
        assertEquals(18500620L, cleDepuisLigne("20/06/1850 (12 ans) Décès de son père", 1850))
        assertEquals(18500000L, cleDepuisLigne("  /  /1850 Décès de sa mère", 1850))
    }
}
