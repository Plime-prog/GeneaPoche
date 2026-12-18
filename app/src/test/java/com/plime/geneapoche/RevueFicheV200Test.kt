package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.200 : chronologie (meme annee), unions racontees (divorce, veuvage, remariage), famille masquee.
class RevueFicheV200Test {
    private fun ev(annee: Int, mois: Int, jour: Int, libelle: String) = EvtFamille(annee, mois, jour, libelle)

    @Test
    fun memeAnneeSansMoisRangLogique() {
        val l = ordonnerEvenements(listOf(ev(1850, 0, 0, "Sépulture"), ev(1850, 0, 0, "Décès"), ev(1850, 0, 0, "Baptême"), ev(1850, 0, 0, "Naissance")))
        assertEquals(listOf("Naissance", "Baptême", "Décès", "Sépulture"), l.map { it.libelle })
    }

    @Test
    fun evenementSansMoisSeCaleSurSonRang() {
        val l = ordonnerEvenements(listOf(ev(1850, 5, 12, "Mariage avec X"), ev(1850, 0, 0, "Naissance"), ev(1850, 0, 0, "Décès"), ev(1850, 2, 1, "Baptême")))
        assertEquals(listOf("Naissance", "Baptême", "Mariage avec X", "Décès"), l.map { it.libelle })
    }

    @Test
    fun anneesDifferentesRestentTrieesParAnnee() {
        val l = ordonnerEvenements(listOf(ev(1860, 1, 1, "Décès"), ev(1850, 0, 0, "Naissance"), ev(1855, 3, 3, "Mariage")))
        assertEquals(listOf(1850, 1855, 1860), l.map { it.annee })
    }

    @Test
    fun ordreEtTailleConserves() {
        val src = (1..40).map { ev(1800 + it % 5, it % 4, it % 7, if (it % 3 == 0) "Décès" else "Mariage $it") }
        val r = ordonnerEvenements(src)
        assertEquals(src.size, r.size)
        assertEquals(r.map { it.annee }.sorted(), r.map { it.annee })
    }

    @Test
    fun rangs() {
        assertTrue(rangChrono("Naissance") < rangChrono("Baptême"))
        assertTrue(rangChrono("Baptême") < rangChrono("Mariage avec X"))
        assertTrue(rangChrono("Mariage avec X") < rangChrono("Naissance de la fille Y"))
        assertTrue(rangChrono("Naissance de la fille Y") < rangChrono("Décès"))
        assertTrue(rangChrono("Décès") < rangChrono("Sépulture"))
        assertEquals(0, rangChrono("Naissance (vers, calculée)"))
    }

    @Test
    fun veuvageDansLaChronologie() {
        val p = Personne(id = 1L, nom = "DURAND", prenoms = "Jean", sexe = "M", dateNaissance = "1850", dateDeces = "1920", conjoint = 2L)
        val c = Personne(id = 2L, nom = "MARTIN", prenoms = "Marie", sexe = "F", dateNaissance = "1852", dateDeces = "1890", conjoint = 1L)
        p.dateMariage = "1875"
        val l = chronologieFamille(p, listOf(p, c))
        assertTrue(l.any { it.libelle.startsWith("Veuvage : décès de l'épouse") })
    }

    @Test
    fun divorceNEstPasUnVeuvage() {
        val p = Personne(id = 1L, nom = "DURAND", prenoms = "Jean", sexe = "M", dateNaissance = "1850", dateDeces = "1920", conjoint = 2L)
        val c = Personne(id = 2L, nom = "MARTIN", prenoms = "Marie", sexe = "F", dateNaissance = "1852", dateDeces = "1890", conjoint = 1L)
        p.dateMariage = "1875"
        val u = p.infoUnion(2L, true)!!; u.fin = "divorce"; u.dateFin = "1880"
        val l = chronologieFamille(p, listOf(p, c))
        assertTrue(l.none { it.libelle.startsWith("Veuvage") })
        assertTrue(l.any { it.libelle.startsWith("Divorce") })
    }

    private fun couple(): List<Personne> {
        val p = Personne(id = 1L, nom = "DURAND", prenoms = "Jean", sexe = "M", dateNaissance = "1850", dateDeces = "1920")
        val c1 = Personne(id = 2L, nom = "MARTIN", prenoms = "Marie", sexe = "F", dateNaissance = "1852", dateDeces = "1880")
        val c2 = Personne(id = 3L, nom = "LE GALL", prenoms = "Anne", sexe = "F", dateNaissance = "1858", dateDeces = "1930")
        p.conjoint = 2L; c1.conjoint = 1L; p.dateMariage = "1875"; p.lieuMariage = "Brest"
        p.conjointsSupp.add(3L); c2.conjoint = 1L
        val u = p.infoUnion(3L, true)!!; u.date = "1882"; u.lieu = "Lannilis"
        return listOf(p, c1, c2)
    }

    @Test
    fun veufPuisRemarie() {
        val l = couple()
        val ph = phrasesUnions(l[0], l)
        assertEquals(2, ph.size)
        assertTrue(ph[0], ph[0].startsWith("Il s'est marié") && ph[0].contains("MARTIN"))
        assertTrue(ph[1], ph[1].startsWith("Veuf de") && ph[1].contains("s'est remarié") && ph[1].contains("LE GALL"))
    }

    @Test
    fun divorceEnPremiereUnion() {
        val l = couple()
        val u = l[0].infoUnion(2L, true)!!; u.fin = "divorce"; u.dateFin = "1878"
        val ph = phrasesUnions(l[0], l)
        assertTrue(ph[1], ph[1].startsWith("Divorcé de"))
    }

    @Test
    fun resteVeufApresLaDerniereUnion() {
        val l = couple()
        l[2].dateDeces = "1915"          // la seconde épouse meurt avant lui
        val ph = phrasesUnions(l[0], l)
        assertTrue(ph.last(), ph.last().startsWith("Il est resté veuf de"))
    }

    @Test
    fun uneSeuleUnionEnCours() {
        val p = Personne(id = 1L, nom = "A", prenoms = "Jean", sexe = "M", dateNaissance = "1850", conjoint = 2L)
        val c = Personne(id = 2L, nom = "B", prenoms = "Marie", sexe = "F", dateNaissance = "1852", conjoint = 1L)
        val ph = phrasesUnions(p, listOf(p, c))
        assertEquals(1, ph.size)
        assertFalse(ph[0].contains("veuf"))
    }

    @Test
    fun femmeAuFeminin() {
        val l = couple()
        val f = l[2]; f.conjoint = 0L
        val m = Personne(id = 9L, nom = "X", prenoms = "Paul", sexe = "M", dateNaissance = "1855", dateDeces = "1900", conjoint = 3L)
        f.conjoint = 9L; m.conjoint = 3L
        val ph = phrasesUnions(f, listOf(f, m))
        assertTrue(ph[0], ph[0].startsWith("Elle s'est mariée"))
    }

    @Test
    fun decedeJeuneMasqueLaFamille() {
        val bebe = Personne(id = 1L, nom = "A", prenoms = "B", dateNaissance = "12/03/1850", dateDeces = "20/03/1850")
        assertTrue(decedeJeuneSansFamille(bebe, 0, 0))
        val ado = Personne(id = 2L, nom = "A", prenoms = "B", dateNaissance = "1850", dateDeces = "1864")
        assertTrue(decedeJeuneSansFamille(ado, 0, 0))
        val adulte = Personne(id = 3L, nom = "A", prenoms = "B", dateNaissance = "1850", dateDeces = "1865")
        assertFalse(decedeJeuneSansFamille(adulte, 0, 0))
        assertFalse(decedeJeuneSansFamille(bebe, 1, 0))
        assertFalse(decedeJeuneSansFamille(bebe, 0, 1))
        assertFalse(decedeJeuneSansFamille(Personne(id = 4L, dateNaissance = "1850"), 0, 0))
    }
}
