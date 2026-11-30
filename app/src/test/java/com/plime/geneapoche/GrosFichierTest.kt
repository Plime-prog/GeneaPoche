package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.159 : GROS FICHIER. Test.ged = faux arbre de 5 000 personnes (outils/generer_test_ged.py),
// GEDCOM 5.5.1 UTF-8 au format Heredis, dont dates republicaines et juliennes avec echappement
// de calendrier. Mesure la memoire (tas JVM, indicatif : Android compte autrement) et le temps de
// chaque grande operation. Les mesures sont ecrites dans la sortie ("MESURE_V159 ...").
class GrosFichierTest {
    private val rt = Runtime.getRuntime()

    private fun memoireMo(): Long {
        repeat(3) { System.gc() }
        Thread.sleep(50)
        return (rt.totalMemory() - rt.freeMemory()) / (1024L * 1024L)
    }

    private fun <T> mesurer(nom: String, f: () -> T): T {
        val t0 = System.nanoTime()
        val r = f()
        val ms = (System.nanoTime() - t0) / 1_000_000L
        println("MESURE_V159 " + nom + " : " + ms + " ms")
        return r
    }

    private fun lireTest(): String {
        val flux = javaClass.classLoader!!.getResourceAsStream("Test.ged")
        assertNotNull("Test.ged absent des ressources de test", flux)
        return flux!!.readBytes().toString(Charsets.UTF_8)
    }

    @Test fun importExportRenumerotationEtDiagnosticSurCinqMillePersonnes() {
        val texte = lireTest()
        println("MESURE_V159 fichier : " + texte.length / 1024 + " Ko, " + texte.count { it == '\n' } + " lignes")
        val avant = memoireMo()
        val res = mesurer("import GEDCOM") { importerGedcomRapporte(texte) }
        val personnes = res.personnes.toMutableList()
        val apres = memoireMo()
        println("MESURE_V159 memoire tas : avant import " + avant + " Mo, apres import (modele conserve) " + apres + " Mo, soit +" + (apres - avant) + " Mo pour 5000 personnes")
        assertEquals(5000, personnes.size)
        assertEquals(2, res.sources.size)

        // calendriers : dates republicaines et juliennes lues et VALIDES
        val toutes = personnes.flatMap { listOf(it.dateNaissance, it.dateBapteme, it.dateMariage, it.dateDeces, it.dateSepulture) }
        val repub = toutes.count { lireRepubli(it) != null }
        val julien = toutes.count { lireJulien(it) != null }
        println("MESURE_V159 dates republicaines lues : " + repub + ", dates juliennes lues : " + julien)
        assertTrue(repub > 50)
        assertTrue(julien > 20)
        assertEquals(emptyList<String>(), toutes.filter { !dateValide(it) }.take(5))
        assertTrue(toutes.none { it.contains("@#D") })

        // numerotation
        val cujus = personnes.first { it.sosa.trim() == "1" }
        mesurer("renumerotation") { renumeroter(personnes, cujus.id) }
        val numerotes = personnes.count { it.numeroBrut().isNotEmpty() }
        println("MESURE_V159 personnes numerotees : " + numerotes)
        assertTrue(numerotes >= 1023)

        // calculs du Journal et de l'ecran Personnes
        mesurer("anomalies de l'arbre") { anomaliesDeLArbre(personnes, emptySet()) }
        mesurer("doublons potentiels") { doublonsPotentiels(personnes) }
        mesurer("anciennes saisies a corriger") { erreursSaisie(personnes) }
        mesurer("personnes isolees") { personnesIsolees(personnes) }
        mesurer("trous genealogiques") { trousGenealogiques(personnes) }
        mesurer("alertes du jour") { alertesDuJour(personnes) }
        val n = mesurer("suggestions de recherche (toutes les personnes)") {
            personnes.sumOf { suggestionsPour(it, personnes).size }
        }
        println("MESURE_V159 suggestions : " + n)

        // export puis reimport : aucune date ne bouge
        val ged = mesurer("export GEDCOM") { construireGedcom(personnes) }
        println("MESURE_V159 export : " + ged.length / 1024 + " Ko")
        assertEquals(5000, ged.lines().count { it.endsWith(" INDI") })
        assertTrue(ged.contains("@#DFRENCH R@"))
        assertTrue(ged.contains("@#DJULIAN@"))
        val relu = mesurer("reimport GEDCOM") { importerGedcomRapporte(ged) }.personnes
        assertEquals(5000, relu.size)
        for (i in personnes.indices) {
            assertEquals("naissance " + i, personnes[i].dateNaissance, relu[i].dateNaissance)
            assertEquals("deces " + i, personnes[i].dateDeces, relu[i].dateDeces)
        }
        println("MESURE_V159 memoire tas en fin de test : " + memoireMo() + " Mo ; maximum de la JVM : " + rt.maxMemory() / (1024L * 1024L) + " Mo")
    }
}
