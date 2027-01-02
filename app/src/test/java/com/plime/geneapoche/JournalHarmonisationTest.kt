package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.181 : harmonisation du Journal (priorites par defaut, generations, 5 du jour).
class JournalHarmonisationTest {
    private fun sosa(id: Long, n: String) = Personne(id = id, nom = "S" + id, prenoms = "P", sosa = n)
    private fun lateral(id: Long) = Personne(id = id, nom = "L" + id, prenoms = "P", lateral = "2.1")
    private fun libre(id: Long) = Personne(id = id, nom = "X" + id, prenoms = "P")
    private fun piste(id: Long, pers: Long, cle: String = "naissance_date") =
        Piste(id = id, texte = "t", personneId = pers, type = "A", categorie = cle)

    @Test fun generationsDesSosas() {
        assertEquals(0, generationDe(sosa(1, "1")))
        assertEquals(1, generationDe(sosa(2, "2")))
        assertEquals(1, generationDe(sosa(3, "3")))
        assertEquals(2, generationDe(sosa(4, "4")))
        assertEquals(2, generationDe(sosa(7, "7")))
        assertEquals(3, generationDe(sosa(8, "8")))
        assertEquals(9, generationDe(sosa(9, "1000")))
        assertNull(generationDe(lateral(5)))
        assertNull(generationDe(libre(6)))
        assertNull(generationDe(null))
    }

    @Test fun regroupementParGeneration() {
        val ps = listOf(sosa(1, "1"), sosa(2, "2"), sosa(3, "5"), lateral(4), libre(5))
        val taches = listOf(piste(10, 5), piste(11, 3), piste(12, 4), piste(13, 1), piste(14, 2), piste(15, 3))
        val g = regrouperParGeneration(taches, ps)
        assertEquals(listOf("G0 – De cujus", "G1 – Parents", "G2 – Grands-parents", "Latéraux", "Sans numéro"), g.map { it.titre })
        assertEquals(listOf(13L), g[0].taches.map { it.id })
        assertEquals(listOf(14L), g[1].taches.map { it.id })
        assertEquals(listOf(11L, 15L), g[2].taches.map { it.id })
        assertEquals(listOf(12L), g[3].taches.map { it.id })
        assertEquals(listOf(10L), g[4].taches.map { it.id })
    }

    @Test fun prioriteParDefautSelonLeRang() {
        // v0.209 : Sosa haute, lateraux normale, autres basse (quelle que soit la recherche).
        assertEquals(3, prioriteParDefaut(libre(1), "naissance_acte"))
        assertEquals(2, prioriteParDefaut(sosa(2, "6"), "pere"))
        assertEquals(1, prioriteParDefaut(sosa(2, "6"), "naissance_date"))
        assertEquals(3, prioriteParDefaut(libre(3), "pere"))
        assertEquals(3, prioriteParDefaut(lateral(4), "mariage_lieu"))
        assertEquals(3, prioriteParDefaut(null, "conjoint"))
    }

    @Test fun miseANiveauUniqueNeTouchePasLesChoix() {
        val ps = listOf(sosa(1, "3"), libre(2))
        val a = piste(1, 1, "naissance_date")
        val b = piste(2, 2, "naissance_acte")
        val c = piste(3, 2, "pere")
        val d = piste(4, 1, "mere").also { it.priorite = 3 }
        val e = piste(5, 1, "enfants").also { it.enCours = "note" }
        val n = appliquerPrioritesParDefaut(listOf(a, b, c, d, e), ps)
        assertEquals(1, n)
        assertEquals(1, a.priorite); assertEquals(2, b.priorite)
        assertEquals(2, c.priorite); assertEquals(3, d.priorite); assertEquals(2, e.priorite)
    }

    @Test fun cinqDuJourSansAscendantsNiSansNumero() {
        val ps = listOf(sosa(1, "3"), lateral(2), libre(3))
        assertTrue(eligibleCinqDuJour(piste(1, 1, "naissance_date"), ps))
        // v0.248 : seuls les Sosa ; l'acte d'un indicateur de base compte (on confirme), pas un collateral
        assertTrue(eligibleCinqDuJour(piste(2, 1, "mariage_acte"), ps))
        assertFalse(eligibleCinqDuJour(piste(2, 2, "mariage_date"), ps))
        assertTrue(eligibleCinqDuJour(piste(3, 1, "pere"), ps))
        assertFalse(eligibleCinqDuJour(piste(4, 2, "mere"), ps))
        assertFalse(eligibleCinqDuJour(piste(8, 1, "bapteme_date"), ps))
        assertFalse(eligibleCinqDuJour(piste(9, 1, "recensement:1901"), ps))
        assertFalse(eligibleCinqDuJour(piste(5, 3, "naissance_date"), ps))
        assertFalse(eligibleCinqDuJour(piste(6, 99, "naissance_date"), ps))
        assertFalse(eligibleCinqDuJour(piste(7, 1, "naissance_date").also { it.faite = true }, ps))
    }
}

class NiveauCinqDuJourTest {
    private val sosa = Personne(id = 1, nom = "S", prenoms = "P", sosa = "3")
    private val collat = Personne(id = 2, nom = "C", prenoms = "P", lateral = "2.1")
    private fun piste(id: Long, pers: Long, cat: String) = Piste(id = id, texte = "t", personneId = pers, type = "A", categorie = cat)

    @Test fun niveaux() {
        val ps = listOf(sosa, collat)
        assertEquals(1, niveauCinqDuJour(piste(1, 1, "naissance_lieu"), ps))
        assertEquals(1, niveauCinqDuJour(piste(2, 1, "deces_acte"), ps))
        assertEquals(2, niveauCinqDuJour(piste(3, 1, "enfants"), ps))
        assertEquals(2, niveauCinqDuJour(piste(4, 1, "conjoint"), ps))
        assertEquals(0, niveauCinqDuJour(piste(5, 1, "sepulture_date"), ps))
        assertEquals(0, niveauCinqDuJour(piste(6, 2, "pere"), ps))
    }

    @Test fun niveauDeuxSeulementEnComplement() {
        val ps = listOf(sosa)
        val n1 = (1..5).map { piste(it.toLong(), 1, "naissance_date") }
        val n2 = piste(10, 1, "enfants")
        assertEquals(5, restreindreParNiveau(n1 + n2, ps).size)
        assertEquals(3, restreindreParNiveau(n1.take(2) + n2, ps).size)
    }
}

class ClassementPrioritesTest {
    private val sosa = Personne(id = 1, nom = "S", sosa = "3")
    private val collat = Personne(id = 2, nom = "C", lateral = "2.1")

    @Test fun niveauxDesCategories() {
        assertEquals(1, niveauCategorie("tab:naissance"))
        assertEquals(1, niveauCategorie("tab:mariage:12"))
        assertEquals(1, niveauCategorie("tab:acte_D"))
        assertEquals(1, niveauCategorie("deces_lieu"))
        assertEquals(2, niveauCategorie("tab:enfant:4"))
        assertEquals(2, niveauCategorie("pere"))
        assertEquals(3, niveauCategorie("obs:x"))
        assertEquals(0, niveauCategorie("tab:bapteme"))
        assertEquals(0, niveauCategorie("tab:recensement:1901"))
    }

    @Test fun prioritesSelonLeClassement() {
        assertEquals(1, prioriteSelonClassement(sosa, "tab:naissance"))
        assertEquals(2, prioriteSelonClassement(sosa, "conjoint"))
        assertEquals(3, prioriteSelonClassement(sosa, "tab:sepulture"))
        assertEquals(3, prioriteSelonClassement(collat, "naissance_date"))
        assertEquals(3, prioriteSelonClassement(null, "naissance_date"))
    }

    @Test fun bascule_neTouchePasLesChoix() {
        val a = Piste(id = 1, texte = "t", personneId = 1, categorie = "tab:sepulture")
        val b = Piste(id = 2, texte = "t", personneId = 1, categorie = "tab:sepulture").also { it.enCours = "note" }
        val n = appliquerPrioritesSelonClassement(listOf(a, b), listOf(sosa))
        assertEquals(1, n)
        assertEquals(3, a.priorite)
        assertEquals(2, b.priorite)
    }

    @Test fun lesLignesDuTableauSontDesormaisReconnuesPourLes5DuJour() {
        val ps = Piste(id = 1, texte = "t", personneId = 1, categorie = "tab:naissance")
        assertEquals(1, niveauCinqDuJour(ps, listOf(sosa)))
    }
}
