package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.198 : revue approfondie des etats etablis « sans alliance » / « sans posterite ».
class EtatFamilialApprofondiTest {

    // Personne nee en 1850 : adulte, hors « jeunesse », donc tous les manques sont suggeres.
    private fun ancien(id: Long = 1L, prenoms: String = "Jean") =
        Personne(id = id, nom = "DURAND", prenoms = prenoms, sexe = "M", dateNaissance = "1850")

    private fun cles(p: Personne, base: List<Personne> = listOf(p)) = suggestionsPour(p, base).map { it.cle }

    // --- refus / acceptation -------------------------------------------------

    @Test
    fun marquerSansAllianceAccepteQuandAucunConjoint() {
        val p = ancien()
        assertNull(appliquerEtatFamilial(p, "alliance", true))
        assertTrue(p.sansAlliance)
    }

    @Test
    fun marquerSansAllianceRefuseAvecConjoint() {
        val p = ancien()
        p.conjoint = 2L
        val msg = appliquerEtatFamilial(p, "alliance", true)
        assertNotNull(msg)
        assertFalse(p.sansAlliance)
    }

    @Test
    fun marquerSansAllianceRefuseAvecConjointSupplementaire() {
        val p = ancien()
        p.conjointsSupp.add(3L)
        assertNotNull(appliquerEtatFamilial(p, "alliance", true))
        assertFalse(p.sansAlliance)
    }

    @Test
    fun marquerSansPosteriteRefuseAvecEnfants() {
        val p = ancien()
        p.enfants.add(5L)
        assertNotNull(appliquerEtatFamilial(p, "posterite", true))
        assertFalse(p.sansPosterite)
    }

    @Test
    fun retirerUnEtatEstToujoursPermis() {
        val p = ancien()
        p.sansAlliance = true
        p.sansPosterite = true
        p.conjoint = 2L
        p.enfants.add(5L)
        assertNull(appliquerEtatFamilial(p, "alliance", false))
        assertNull(appliquerEtatFamilial(p, "posterite", false))
        assertFalse(p.sansAlliance)
        assertFalse(p.sansPosterite)
    }

    @Test
    fun cleInconnueRefusee() {
        assertNotNull(appliquerEtatFamilial(ancien(), "autre", true))
    }

    @Test
    fun messagesEnFrancaisAccentue() {
        val p = ancien()
        p.conjoint = 2L
        p.enfants.add(5L)
        assertTrue(appliquerEtatFamilial(p, "alliance", true)!!.contains("d’abord"))
        assertTrue(appliquerEtatFamilial(p, "posterite", true)!!.contains("postérité"))
    }

    // --- suggestions du journal ---------------------------------------------

    @Test
    fun sansAllianceRetireTousLesMariages() {
        val p = ancien()
        p.dateMariage = "1880"        // date incomplete : « Préciser la date de mariage »
        assertTrue(cles(p).any { it.startsWith("mariage") })
        p.sansAlliance = true
        assertTrue(cles(p).none { it.startsWith("mariage") })
        assertFalse(cles(p).contains("conjoint"))
    }

    @Test
    fun sansAllianceRetireLeMariageDeLActeGroupe() {
        val p = ancien()
        p.dateNaissance = "12/05/1850"
        p.dateMariage = "12/05/1880"
        val avant = suggestionsPour(p, listOf(p)).firstOrNull { it.cle == "actes_enreg" }
        // v0.204 : les actes non enregistres ne sont plus des recherches
        assertNull(avant)
        p.sansAlliance = true
        val apres = suggestionsPour(p, listOf(p)).firstOrNull { it.cle.endsWith("_enreg") }
        if (apres != null) assertFalse(apres.titre.contains("mariage"))
    }

    @Test
    fun sansAllianceNeTouchePasLesEnfants() {
        val p = ancien()
        p.sansAlliance = true
        assertTrue(cles(p).contains("enfants"))
    }

    @Test
    fun sansPosteriteNeTouchePasLeConjoint() {
        val p = ancien()
        p.sansPosterite = true
        assertTrue(cles(p).contains("conjoint"))
        assertFalse(cles(p).contains("enfants"))
    }

    @Test
    fun lesDeuxEtatsFontTaireConjointEtEnfants() {
        val p = ancien()
        p.sansAlliance = true
        p.sansPosterite = true
        val c = cles(p)
        assertFalse(c.contains("conjoint"))
        assertFalse(c.contains("enfants"))
        assertTrue(c.any { it.startsWith("naissance") || it == "pere" || it == "mere" || it.startsWith("deces") })
    }

    @Test
    fun lesAutresRecherchesRestentIntactes() {
        val p = ancien()
        val avant = cles(p).filterNot { it == "conjoint" || it == "enfants" || it.startsWith("mariage") || it == "actes_enreg" }.toSet()
        p.sansAlliance = true
        p.sansPosterite = true
        val apres = cles(p).filterNot { it == "conjoint" || it == "enfants" || it.startsWith("mariage") || it == "actes_enreg" }.toSet()
        assertEquals(avant, apres)
    }

    @Test
    fun etatPerimeEstIgnoreParLeJournal() {
        val p = ancien()
        p.sansAlliance = true
        p.sansPosterite = true
        p.conjoint = 2L
        p.enfants.add(5L)
        assertFalse(p.sansAllianceEffectif())
        assertFalse(p.sansPosteriteEffectif())
        // conjoint et enfants presents : plus de suggestion « conjoint » / « enfants » de toute facon.
        assertFalse(cles(p).contains("conjoint"))
        assertFalse(cles(p).contains("enfants"))
    }

    @Test
    fun retirerLeConjointNeFaitPasRevivreUnEtatPerime() {
        val p = ancien()
        p.sansAlliance = true
        p.conjoint = 2L                       // conjoint ajoute apres coup
        nettoyerEtatsFamiliaux(listOf(p))
        p.conjoint = 0L                       // puis retire : la recherche redevient legitime
        assertFalse(p.sansAlliance)
        assertTrue(cles(p).contains("conjoint"))
    }

    @Test
    fun jeuneVivantSansSuggestionAvecOuSansEtat() {
        val an = java.time.LocalDate.now().year - 10
        val p = Personne(id = 1L, nom = "NEO", prenoms = "Léa", sexe = "F", dateNaissance = an.toString())
        assertFalse(cles(p).contains("conjoint"))
        p.sansAlliance = true
        assertFalse(cles(p).contains("conjoint"))
    }

    @Test
    fun etatsParPersonneIndependants() {
        val a = ancien(1L, "Jean")
        val b = ancien(2L, "Paul")
        val base = listOf(a, b)
        a.sansAlliance = true
        assertFalse(cles(a, base).contains("conjoint"))
        assertTrue(cles(b, base).contains("conjoint"))
    }

    // --- nettoyage -----------------------------------------------------------

    @Test
    fun nettoyageEffaceSeulementLesEtatsPerimes() {
        val a = ancien(1L, "Jean"); a.sansAlliance = true; a.conjoint = 9L
        val b = ancien(2L, "Paul"); b.sansPosterite = true; b.enfants.add(8L)
        val c = ancien(3L, "Luc"); c.sansAlliance = true; c.sansPosterite = true
        val d = ancien(4L, "Marc")
        val n = nettoyerEtatsFamiliaux(listOf(a, b, c, d))
        assertEquals(2, n)
        assertFalse(a.sansAlliance)
        assertFalse(b.sansPosterite)
        assertTrue(c.sansAlliance && c.sansPosterite)
        assertFalse(d.sansAlliance || d.sansPosterite)
    }

    @Test
    fun nettoyageIdempotent() {
        val a = ancien(); a.sansAlliance = true; a.conjoint = 9L
        assertEquals(1, nettoyerEtatsFamiliaux(listOf(a)))
        assertEquals(0, nettoyerEtatsFamiliaux(listOf(a)))
    }

    // --- GEDCOM --------------------------------------------------------------

    @Test
    fun gedcomAllerRetourDesDeuxEtats() {
        val p = ancien(); p.sansAlliance = true; p.sansPosterite = true
        val q = ancien(2L, "Paul"); q.sansAlliance = true
        val r = ancien(3L, "Luc")
        val ged = construireGedcom(listOf(p, q, r))
        assertTrue(ged.contains("_GPSANS 1"))
        assertTrue(ged.contains("_GPPOST 1"))
        val retour = importerGedcomRapporte(ged).personnes
        val rp = retour.first { it.prenoms == "Jean" }
        val rq = retour.first { it.prenoms == "Paul" }
        val rr = retour.first { it.prenoms == "Luc" }
        assertTrue(rp.sansAlliance && rp.sansPosterite)
        assertTrue(rq.sansAlliance && !rq.sansPosterite)
        assertFalse(rr.sansAlliance || rr.sansPosterite)
    }

    @Test
    fun gedcomSansEtatNeContientAucuneBalise() {
        val ged = construireGedcom(listOf(ancien()))
        assertFalse(ged.contains("_GPSANS"))
        assertFalse(ged.contains("_GPPOST"))
    }

    // --- import / fusion -----------------------------------------------------

    @Test
    fun fusionReprendLesEtatsDeLaFicheImportee() {
        val existante = ancien()
        val imp = ancien(99L); imp.sansAlliance = true; imp.sansPosterite = true
        val base = mutableListOf(existante)
        var n = 1000L
        fusionnerImportees(base, listOf(imp)) { n++ }
        assertTrue(base.first { it.id == 1L }.sansAlliance)
        assertTrue(base.first { it.id == 1L }.sansPosterite)
    }

    @Test
    fun fusionNeContrediPasLaBase() {
        val existante = ancien(); existante.conjoint = 7L; existante.enfants.add(8L)
        val imp = ancien(99L); imp.sansAlliance = true; imp.sansPosterite = true
        val base = mutableListOf(existante)
        var n = 1000L
        fusionnerImportees(base, listOf(imp)) { n++ }
        assertFalse(base.first { it.id == 1L }.sansAlliance)
        assertFalse(base.first { it.id == 1L }.sansPosterite)
    }

    @Test
    fun fusionConserveLesEtatsDeLaBase() {
        val existante = ancien(); existante.sansAlliance = true
        val imp = ancien(99L)
        val base = mutableListOf(existante)
        var n = 1000L
        fusionnerImportees(base, listOf(imp)) { n++ }
        assertTrue(base.first { it.id == 1L }.sansAlliance)
    }

    @Test
    fun jsonConserveLesEtatsApresAppliquer() {
        val p = ancien()
        appliquerEtatFamilial(p, "alliance", true)
        appliquerEtatFamilial(p, "posterite", true)
        val q = Personne.depuisJson(p.versJson())
        assertTrue(q.sansAlliance && q.sansPosterite)
    }
}
