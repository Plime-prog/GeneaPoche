package com.plime.geneapoche

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

// v0.171 : le nombre de tests annonce dans le README et dans docs/ARCHITECTURE.md doit toujours etre
// le nombre REEL de tests du depot. Si ce test echoue, la CI est rouge : corrigez les deux chiffres.
class DocumentationTestsTest {
    private fun racine(): File? {
        var d: File? = File("").absoluteFile
        while (d != null) {
            if (File(d, "README.md").isFile && File(d, "app/src/test").isDirectory) return d
            d = d.parentFile
        }
        return null
    }

    private fun nombreDeTests(r: File): Int {
        val rx = Regex("(?m)^\\s*@Test\\b")
        return File(r, "app/src/test").walkTopDown()
            .filter { it.isFile && it.extension == "kt" }
            .sumOf { rx.findAll(it.readText()).count() }
    }

    @Test fun readmeAnnonceLeBonNombreDeTests() {
        val r = racine()
        assumeTrue(r != null)
        val texte = File(r!!, "README.md").readText()
        val m = Regex("tests unitaires JVM \\((\\d+)\\)").find(texte)
        assertTrue("README : mention « tests unitaires JVM (N) » introuvable", m != null)
        assertEquals("README : nombre de tests a corriger", nombreDeTests(r), m!!.groupValues[1].toInt())
    }

    @Test fun architectureAnnonceLeBonNombreDeTests() {
        val r = racine()
        assumeTrue(r != null)
        val texte = File(r!!, "docs/ARCHITECTURE.md").readText()
        val m = Regex("(\\d+) fichiers, (\\d+) tests").find(texte)
        assertTrue("ARCHITECTURE : mention « N fichiers, N tests » introuvable", m != null)
        assertEquals("ARCHITECTURE : nombre de tests a corriger", nombreDeTests(r), m!!.groupValues[2].toInt())
    }
}
