package com.plime.geneapoche

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

// v0.228 : les documents doivent dire la meme chose que le code (version, nombre de fichiers, ordre de grandeur des lignes).
// Avant : seul le nombre de tests etait verifie ; les autres chiffres derivaient sans que personne ne s'en apercoive.
class CoherenceDocumentationTest {
    private fun racine(): File? {
        var d: File? = File("").absoluteFile
        while (d != null) {
            if (File(d, "README.md").isFile && File(d, "app/src/main").isDirectory) return d
            d = d.parentFile
        }
        return null
    }

    private fun lire(r: File, chemin: String): String = File(r, chemin).readText()

    private fun nbFichiers(r: File, dossier: String): Int =
        File(r, dossier).walkTopDown().count { it.isFile && it.extension == "kt" }

    private fun nbLignes(r: File, dossier: String): Int =
        File(r, dossier).walkTopDown().filter { it.isFile && it.extension == "kt" }.sumOf { it.readLines().size }

    private fun premier(texte: String, motif: String, nom: String): String {
        val m = Regex(motif).find(texte)
        assertTrue("Introuvable : $nom", m != null)
        return m!!.groupValues[1]
    }

    @Test fun laVersionEstIdentiqueDansTousLesDocuments() {
        val r = racine(); assumeTrue(r != null)
        val version = premier(lire(r!!, "app/build.gradle.kts"), "versionName = \"(0\\.\\d+)\"", "versionName")
        assertEquals("README : derni\u00E8re version", version, premier(lire(r, "README.md"), "derni\u00E8re version \\(v(0\\.\\d+)\\)", "README derni\u00E8re version"))
        assertEquals("README : APK release", version, premier(lire(r, "README.md"), "GeneaPoche-v(0\\.\\d+)-release\\.apk", "README APK release"))
        assertEquals("README : APK debug", version, premier(lire(r, "README.md"), "GeneaPoche-v(0\\.\\d+)-debug\\.apk", "README APK debug"))
        val changelog = lire(r, "CHANGELOG.md")
        assertEquals("CHANGELOG : premi\u00E8re section", version, premier(changelog.substringAfter("# Historique des versions"), "(?m)^## v(0\\.\\d+)", "CHANGELOG section"))
        assertEquals("ARCHITECTURE : version", version, premier(lire(r, "docs/ARCHITECTURE.md"), "\\(v(0\\.\\d+)\\)\\. Document", "ARCHITECTURE version"))
        assertEquals("RESTE-A-FAIRE : version", version, premier(lire(r, "docs/RESTE-A-FAIRE.md").lines().first(), "\\(v(0\\.\\d+)\\b", "RESTE-A-FAIRE version"))
    }

    @Test fun lesNombresDeFichiersSontExacts() {
        val r = racine(); assumeTrue(r != null)
        val principaux = nbFichiers(r!!, "app/src/main")
        val tests = nbFichiers(r, "app/src/test")
        val arch = lire(r, "docs/ARCHITECTURE.md")
        assertEquals("ARCHITECTURE : fichiers principaux", principaux, premier(arch, "\\((\\d+) fichiers, ~", "ARCHITECTURE fichiers principaux").toInt())
        assertEquals("ARCHITECTURE : fichiers de test", tests, premier(arch, "\\((\\d+) fichiers, \\d+ tests\\)", "ARCHITECTURE fichiers de test").toInt())
        val reste = lire(r, "docs/RESTE-A-FAIRE.md")
        assertEquals("RESTE-A-FAIRE : fichiers de test", tests, premier(reste, "\\d+ tests JVM \\((\\d+) fichiers\\)", "RESTE-A-FAIRE fichiers de test").toInt())
    }

    @Test fun leNombreDeTestsDuResteAFaireEstExact() {
        val r = racine(); assumeTrue(r != null)
        val rx = Regex("(?m)^\\s*@Test\\b")
        val n = File(r!!, "app/src/test").walkTopDown().filter { it.isFile && it.extension == "kt" }.sumOf { rx.findAll(it.readText()).count() }
        assertEquals("RESTE-A-FAIRE : nombre de tests", n, premier(lire(r, "docs/RESTE-A-FAIRE.md"), "(\\d+) tests JVM \\(", "RESTE-A-FAIRE tests").toInt())
    }

    @Test fun lOrdreDeGrandeurDesLignesEstJuste() {
        val r = racine(); assumeTrue(r != null)
        val reel = nbLignes(r!!, "app/src/main")
        val ecrit = premier(lire(r, "docs/ARCHITECTURE.md"), "fichiers, ~([0-9 ]+) lignes", "ARCHITECTURE lignes").replace(" ", "").toInt()
        assertTrue("ARCHITECTURE : ~$ecrit lignes \u00E9crites, $reel r\u00E9elles (\u00E9cart de plus de 5 %)", Math.abs(reel - ecrit) <= reel / 20)
    }

    @Test fun lesDeuxDocumentsPortentLaMemeDateDeMiseAJour() {
        val r = racine(); assumeTrue(r != null)
        val rx = "(\\d{1,2} (?:janvier|f\u00E9vrier|mars|avril|mai|juin|juillet|ao\u00FBt|septembre|octobre|novembre|d\u00E9cembre) 20\\d\\d)"
        val arch = premier(lire(r!!, "docs/ARCHITECTURE.md"), "Mise \u00E0 jour : $rx", "date ARCHITECTURE")
        val reste = premier(lire(r, "docs/RESTE-A-FAIRE.md").lines().first(), "\u00E9tat au $rx", "date RESTE-A-FAIRE")
        assertEquals("Dates de mise \u00E0 jour diff\u00E9rentes", arch, reste)
    }
}
