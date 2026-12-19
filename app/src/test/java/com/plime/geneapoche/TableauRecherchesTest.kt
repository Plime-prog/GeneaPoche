package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.200 : tableau de bord des recherches (lignes utiles, valeurs deduites, synchronisation avec les pistes).
class TableauRecherchesTest {
    private val ANNEE = 2026

    private fun pers(id: Long = 1L, naissance: String = "1850", deces: String = "1920", prenoms: String = "Jean", nom: String = "DURAND") =
        Personne(id = id, nom = nom, prenoms = prenoms, sexe = "M", dateNaissance = naissance, dateDeces = deces)

    private fun cles(p: Personne, base: List<Personne> = listOf(p), pistes: List<Piste> = emptyList()) =
        TableauRecherches.lignes(p, base, pistes, ANNEE).map { it.cle }

    @Test
    fun personneAdulteDecedee() {
        val c = cles(pers())
        listOf("identite", "naissance", "bapteme", "mariage:0", "enfant:0", "deces", "sepulture").forEach {
            assertTrue(it, c.contains(it))
        }
        // v0.202 : plus de ligne « acte » : une colonne « Acte »
        assertTrue(c.none { it.startsWith("acte_") })
        // l'ordre est celui demande : identite, N, acte N, B, acte B, mariages, enfants, deces, sepulture, recensements
        assertTrue(c.indexOf("naissance") < c.indexOf("bapteme"))
        assertTrue(c.indexOf("mariage:0") < c.indexOf("enfant:0"))
        assertTrue(c.indexOf("enfant:0") < c.indexOf("deces"))
        assertTrue(c.indexOf("sepulture") < c.indexOf("recensement:1851"))
    }

    @Test
    fun recensementsSeulementDansLesPeriodesReferencees() {
        val c = cles(pers()).filter { it.startsWith("recensement:") }
        assertEquals(13, c.size)
        assertTrue(c.contains("recensement:1872"))
        assertFalse(c.contains("recensement:1871"))
        assertFalse(c.contains("recensement:1916"))
        assertFalse(c.contains("recensement:1921"))
    }

    @Test
    fun anneesRecensementBornees() {
        assertEquals(emptyList<Int>(), TableauRecherches.anneesRecensement(1940, 2000))
        assertEquals(listOf(1836), TableauRecherches.anneesRecensement(1800, 1840))
        assertEquals(listOf(1931, 1936), TableauRecherches.anneesRecensement(1930, 2000))
    }

    @Test
    fun aucunRecensementSansNaissanceConnue() {
        assertTrue(cles(pers(naissance = "", deces = "")).none { it.startsWith("recensement:") })
    }

    @Test
    fun mineurSansMariageNiEnfant() {
        val enfant = pers(naissance = (ANNEE - 10).toString(), deces = "")
        val c = cles(enfant)
        assertTrue(c.none { it.startsWith("mariage") || it.startsWith("acte_M") || it.startsWith("enfant") })
        assertTrue(TableauRecherches.estMineur(enfant, ANNEE))
    }

    @Test
    fun decedeMineurSansMariageNiEnfant() {
        val c = cles(pers(naissance = "1850", deces = "1858"))
        assertTrue(c.none { it.startsWith("mariage") || it.startsWith("enfant") })
        assertTrue(c.contains("deces"))
    }

    @Test
    fun mineurAvecUnionConserveLaLigne() {
        val p = pers(naissance = "1850", deces = "1860")
        val q = pers(2L, "1851", "1930", "Marie")
        p.conjoint = 2L; q.conjoint = 1L
        assertTrue(cles(p, listOf(p, q)).contains("mariage:2"))
    }

    @Test
    fun contemporainDeMoinsDeCentAnsSansDecesNiSepulture() {
        val p = pers(naissance = "1950", deces = "")
        val c = cles(p)
        assertTrue(c.none { it == "deces" || it == "acte_D" || it == "sepulture" || it == "acte_S" })
        assertTrue(TableauRecherches.estContemporain(p, ANNEE))
    }

    @Test
    fun contemporainDecedeGardeLesLignesDeces() {
        assertTrue(cles(pers(naissance = "1930", deces = "2001")).contains("deces"))
    }

    @Test
    fun centenaireSansDecesALesLignesDeces() {
        assertTrue(cles(pers(naissance = "1920", deces = "")).contains("deces"))
    }

    @Test
    fun sansAllianceEtSansPosteriteRetirentLesLignes() {
        val p = pers()
        p.sansAlliance = true; p.sansPosterite = true
        val c = cles(p)
        assertTrue(c.none { it.startsWith("mariage") || it.startsWith("acte_M") })
        assertFalse(c.contains("enfant:0"))
    }

    @Test
    fun uneLigneParUnionEtParEnfant() {
        val p = pers()
        val c1 = pers(2L, "1852", "1900", "Marie"); val c2 = pers(3L, "1860", "1930", "Anne")
        val e1 = pers(4L, "1875", "", "Paul"); val e2 = pers(5L, "1880", "", "Luc")
        p.conjoint = 2L; c1.conjoint = 1L; p.conjointsSupp.add(3L)
        p.enfants.addAll(listOf(5L, 4L))
        val c = cles(p, listOf(p, c1, c2, e1, e2))
        listOf("mariage:2", "mariage:3", "enfant:4", "enfant:5").forEach { assertTrue(it, c.contains(it)) }
        assertFalse(c.contains("mariage:0"))
        assertFalse(c.contains("enfant:0"))
        assertTrue("enfants chronologiques", c.indexOf("enfant:4") < c.indexOf("enfant:5"))
    }

    @Test
    fun lignesAjouteesApparaissent() {
        val p = pers()
        val m = Piste(10L, personneId = 1L, type = "P", categorie = TableauRecherches.categorie("mariage:x123"))
        val e = Piste(11L, personneId = 1L, type = "P", categorie = TableauRecherches.categorie("enfant:x124"))
        val autre = Piste(12L, personneId = 2L, type = "P", categorie = TableauRecherches.categorie("enfant:x999"))
        val c = TableauRecherches.lignes(p, listOf(p), listOf(m, e, autre), ANNEE)
        assertTrue(c.any { it.cle == "mariage:x123" && it.ajoutee })
        assertTrue(c.any { it.cle == "enfant:x124" && it.ajoutee })
        assertTrue(c.none { it.cle == "enfant:x999" })
    }

    // --- synchronisation avec les pistes du journal ---------------------------------------------

    @Test
    fun laLignePrendLaRechercheDuJournal() {
        val p = pers()
        val a = Piste(1L, personneId = 1L, type = "A", categorie = "naissance_acte")
        val l = TableauRecherches.lignes(p, listOf(p), listOf(a), ANNEE).first { it.cle == "naissance" }
        assertSame(a, TableauRecherches.piste(TableauRecherches.ligneActe(l)!!, p, listOf(a)))
    }

    @Test
    fun laPisteDuTableauPasseAvantCelleDuJournal() {
        val p = pers()
        val a = Piste(1L, personneId = 1L, type = "A", categorie = "naissance_acte")
        val t = Piste(2L, personneId = 1L, type = "P", categorie = TableauRecherches.categorie("acte_N"))
        val l = LigneTab("acte_N", "Acte de N", "naissance", "N")
        assertSame(t, TableauRecherches.piste(l, p, listOf(a, t)))
    }

    @Test
    fun pisteFaiteOuAutrePersonneIgnoree() {
        val p = pers()
        val l = LigneTab("acte_N", "Acte de N", "naissance", "N")
        val faite = Piste(1L, personneId = 1L, type = "A", categorie = "naissance_acte", faite = true)
        val autre = Piste(2L, personneId = 2L, type = "A", categorie = "naissance_acte")
        assertNull(TableauRecherches.piste(l, p, listOf(faite, autre)))
    }

    @Test
    fun marieDuConjointPrincipalSeulementEstRelieAuJournal() {
        val p = pers()
        val c1 = pers(2L, "1852", "1900", "Marie"); val c2 = pers(3L, "1860", "1930", "Anne")
        p.conjoint = 2L; p.conjointsSupp.add(3L)
        val a = Piste(1L, personneId = 1L, type = "A", categorie = "mariage_acte")
        val principal = LigneTab("acte_M:2", "x", "mariage", "M", conjointId = 2L)
        val second = LigneTab("acte_M:3", "x", "mariage", "M", conjointId = 3L)
        assertSame(a, TableauRecherches.piste(principal, p, listOf(a)))
        assertNull(TableauRecherches.piste(second, p, listOf(a)))
    }

    // --- valeurs deduites -----------------------------------------------------------------------

    @Test
    fun valeursDeduitesDeLaFiche() {
        val p = pers(); p.lieuNaissance = "Brest, 29019, Finistère"
        val l = LigneTab("acte_N", "Acte de N", "naissance", "N")
        val v = TableauRecherches.valeurs(l, p, listOf(p), null, emptyList(), emptyList())
        assertEquals("Brest, 29019, Finistère", v.commune)
        assertEquals("", v.registre)
        assertEquals("1850", v.debut); assertEquals("1850", v.fin)
        assertEquals("A", v.statut); assertEquals(2, v.priorite)
        assertTrue(v.propose)
        assertEquals("", v.methode)
    }

    @Test
    fun valeursEnregistreesPrennentLeDessus() {
        val p = pers(); p.lieuNaissance = "Brest"
        val ps = Piste(1L, personneId = 1L, type = "P", lieu = "Lannilis", debut = "1849", fin = "1851", registre = "Série 4E12", statut = "E", priorite = 1, enCours = "vu", methode = "Archives", lien = "cote 4E12", resultat = "-", consultation = 5L)
        val v = TableauRecherches.valeurs(LigneTab("acte_N", "x", "naissance", "N"), p, listOf(p), ps, emptyList(), emptyList())
        assertEquals("Lannilis", v.commune); assertEquals("1849", v.debut); assertEquals("Série 4E12", v.registre)
        assertEquals("E", v.statut); assertEquals(1, v.priorite); assertEquals("vu", v.note); assertEquals("Archives", v.methode)
        assertEquals("cote 4E12", v.lien); assertEquals("-", v.resultat); assertEquals(5L, v.consultation)
        assertFalse(v.propose)
    }

    @Test
    fun periodesParDefaut() {
        val p = pers()
        fun per(cle: String, groupe: String, type: String = "", an: Int = 0): Pair<String, String> {
            val v = TableauRecherches.valeurs(LigneTab(cle, "x", groupe, type, annee = an), p, listOf(p), null, emptyList(), emptyList())
            return v.debut to v.fin
        }
        assertEquals("1850" to "1851", per("acte_B", "bapteme", "B"))
        assertEquals("" to "", per("mariage:0", "mariage", "M"))
        assertEquals("1920" to "1920", per("acte_D", "deces", "D"))
        assertEquals("1881" to "1881", per("recensement:1881", "recensement", an = 1881))
        assertEquals("" to "", per("identite", "identite"))
    }

    @Test
    fun methodesProposeesGeneanetEtSources() {
        val p = pers()
        p.geneanet.add(LienGeneanet(1L, auteur = "Marie D.", texte = "x"))
        p.geneanet.add(LienGeneanet(2L, auteur = "", texte = "y"))
        val s = Source(7L, titre = "Registres paroissiaux", commune = "Brest", url = "https://exemple.invalid/ad")
        val autre = Source(8L, titre = "Cadastre", commune = "Lannilis")
        val cit = Citation(1L, 7L, 1L)
        val m = TableauRecherches.methodesProposees(p, listOf(s, autre), listOf(cit), "Brest, 29019, Finistère")
        assertTrue(m.toString(), m.none { it.startsWith("Geneanet") }) // v0.204 : plus de choix Geneanet
        assertTrue(m.any { it.contains("Registres paroissiaux") })
        assertTrue(m.none { it.contains("Cadastre") })
        assertEquals(listOf("https://exemple.invalid/ad"), TableauRecherches.liensPropose(m.first { it.contains("Registres") }, listOf(s, autre)))
    }

    @Test
    fun methodeParDefautSansGeneanetNiSource() {
        assertTrue(TableauRecherches.methodesProposees(pers(), emptyList(), emptyList(), "").isEmpty())
    }

    // --- enregistrement et controle ---------------------------------------------------------------

    @Test
    fun appliquerModifieLaPisteEtHorodateLaNote() {
        val ps = Piste(1L, personneId = 1L)
        val v = ValeursLigne("Geneanet", "Brest", "Naissances", "1849", "1851", "cote", 99L, "+", "B", 1, "note", false)
        assertTrue(TableauRecherches.appliquer(ps, v, 1234L))
        assertEquals("Brest", ps.lieu); assertEquals("1849", ps.debut); assertEquals("B", ps.statut); assertEquals(1, ps.priorite)
        assertEquals("note", ps.enCours); assertEquals(1234L, ps.enCoursDate); assertEquals("+", ps.resultat); assertEquals(99L, ps.consultation)
        assertFalse(TableauRecherches.appliquer(ps, v, 5000L))
        assertEquals(1234L, ps.enCoursDate)
    }

    @Test
    fun controleDeLaSaisie() {
        fun v(d: String, f: String, c: String = "") = ValeursLigne("", c, "", d, f, "", 0L, "", "A", 2, "", false)
        assertNull(TableauRecherches.controler(v("1800", "1850"), false))
        assertNull(TableauRecherches.controler(v("", ""), true))
        assertNotNull(TableauRecherches.controler(v("18", "1850"), false))
        assertNotNull(TableauRecherches.controler(v("1900", "1850"), false))
        assertNotNull(TableauRecherches.controler(v("", "abcd"), false))
        assertNotNull(TableauRecherches.controler(v("", "", "Brestt"), true))
        assertNull(TableauRecherches.controler(v("", "", "Brest, 29019, Finistère"), true))
    }

    @Test
    fun pisteConserveLesNouvellesColonnesEnJson() {
        val ps = Piste(3L, personneId = 1L, type = "P", categorie = "tab:acte_N", methode = "Geneanet\nArchives", registre = "R", lien = "L", consultation = 77L, resultat = "-")
        val r = Piste.depuisJson(ps.versJson())
        assertEquals("Geneanet\nArchives", r.methode); assertEquals("R", r.registre); assertEquals("L", r.lien)
        assertEquals(77L, r.consultation); assertEquals("-", r.resultat)
        val ancien = Piste.depuisJson(org.json.JSONObject("{\"id\":1}"))
        assertEquals("", ancien.methode); assertEquals(0L, ancien.consultation)
    }

    @Test
    fun symboles() {
        assertEquals("✔", TableauRecherches.symboleResultat("+"))
        assertEquals("❌", TableauRecherches.symboleResultat("-"))
        assertEquals("–", TableauRecherches.symboleResultat(""))
    }

    @Test
    fun moinsDeQuinzeAnsPasDeLignesAjoutables() {
        val p = pers(); p.dateNaissance = "10/05/2015"; p.dateDeces = ""
        assertTrue(TableauRecherches.moinsDe15(p, 2026))
        p.dateNaissance = "10/05/2005"
        assertFalse(TableauRecherches.moinsDe15(p, 2026))
        p.dateNaissance = "10/05/2015"; p.dateDeces = "01/01/2040"
        assertFalse(TableauRecherches.moinsDe15(p, 2026))
    }

    @Test
    fun lienParDefautGeneanetPuisSource() {
        val p = pers()
        assertEquals("", TableauRecherches.lienParDefaut("identite", p, emptyList(), emptyList(), ""))
        p.geneanet.add(LienGeneanet(1L, lien = "https://gw.example.invalid/p"))
        assertEquals("https://gw.example.invalid/p", TableauRecherches.lienParDefaut("identite", p, emptyList(), emptyList(), ""))
        // le lien Geneanet ne concerne que la ligne Identite
        assertEquals("", TableauRecherches.valeurs(LigneTab("naissance", "x", "naissance", "N"), p, listOf(p), null, emptyList(), emptyList()).lien)
        assertEquals("https://gw.example.invalid/p", TableauRecherches.valeurs(LigneTab("identite", "x", "identite"), p, listOf(p), null, emptyList(), emptyList()).lien)
    }

    @Test
    fun militaireSeulementPourLesHommesMajeurs() {
        assertTrue(cles(pers()).contains("militaire"))
        val f = pers(); f.sexe = "F"
        assertFalse(cles(f).contains("militaire"))
        val enfant = pers(naissance = (ANNEE - 10).toString(), deces = ""); enfant.sexe = "M"
        assertFalse(cles(enfant).contains("militaire"))
    }

    @Test
    fun colonneActeRetrouveLaPisteDeLActe() {
        val p = pers()
        assertEquals("acte_N", TableauRecherches.ligneActe(LigneTab("naissance", "N", "naissance", "N"))!!.cle)
        assertEquals("acte_M:7", TableauRecherches.ligneActe(LigneTab("mariage:7", "M", "mariage", "M", conjointId = 7L))!!.cle)
        assertNull(TableauRecherches.ligneActe(LigneTab("enfant:4", "E", "enfant")))
        assertNull(TableauRecherches.ligneActe(LigneTab("mariage:x1", "M", "mariage", "M", ajoutee = true)))
    }

    @Test
    fun lienParDefautDeLaCommuneRecherchee() {
        val p = pers()
        val s1 = Source(10L, titre = "AD Cher", commune = "Bourges", url = "https://ad.example.invalid/bourges")
        val s2 = Source(11L, titre = "AD Nievre", commune = "Nevers", url = "https://ad.example.invalid/nevers")
        assertEquals("https://ad.example.invalid/nevers", TableauRecherches.lienParDefaut("naissance", p, listOf(s1, s2), emptyList(), "Nevers"))
        assertEquals("", TableauRecherches.lienParDefaut("naissance", p, listOf(s1, s2), emptyList(), ""))
    }

    @Test
    fun parentPlusAge() {
        val e = pers(); e.dateNaissance = "1880"
        val v = pers(2L, "1850", "", "Pere"); val j = pers(3L, "1890", "", "Jeune"); val i = pers(4L, "", "", "Inconnu")
        assertTrue(plusAgeQue(v, e)); assertFalse(plusAgeQue(j, e)); assertTrue(plusAgeQue(i, e))
    }

    @Test
    fun intitulesAbreges() {
        val e = pers(5L, "1900", "", "Louis Marie")
        val p = pers(); p.enfants.add(5L)
        val l = TableauRecherches.lignes(p, listOf(p, e), emptyList(), ANNEE)
        fun ab(c: String) = TableauRecherches.abrege(l.first { it.cle == c }, listOf(p, e))
        assertEquals("Id", ab("identite")); assertEquals("N", ab("naissance")); assertEquals("B", ab("bapteme"))
        assertEquals("Mil.", ab("militaire")); assertEquals("D", ab("deces")); assertEquals("S", ab("sepulture"))
        assertEquals("Louis Marie", ab("enfant:5"))
    }

    @Test
    fun identiteSynchroniseeAvecLaCocheEtLesActes() {
        val p = pers()
        p.identiteVerifiee = "croix"
        assertEquals("-", TableauRecherches.resultatIdentite(p, emptyList()))
        p.identiteVerifiee = "coche"
        assertEquals("+", TableauRecherches.resultatIdentite(p, emptyList()))
        p.identiteVerifiee = "croix"
        val c = Citation(1L, 10L, p.id)
        assertEquals("+", TableauRecherches.resultatIdentite(p, listOf(c)))
    }

    @Test
    fun sourceChoisieRemplitRegistrePeriodeEtLien() {
        val s = Source(10L, titre = "AD Cher", cote = "4E 123", periode = "1792-1862", url = "ad.example.invalid")
        val c = TableauRecherches.champsDeSource(s)
        assertEquals("AD Cher – 4E 123", c.registre); assertEquals("1792", c.debut); assertEquals("1862", c.fin); assertEquals("ad.example.invalid", c.lien)
    }
}
