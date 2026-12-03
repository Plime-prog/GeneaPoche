package com.plime.geneapoche

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

// v0.175 : garde-fou orthographique. Les textes affiches ne doivent pas contenir de fautes deja corrigees
// (accents oublies, majuscules sans accent, ligature manquante). La liste est a completer au fil des corrections.
class TextesFrancaisTest {
    private fun racine(): File? {
        var d: File? = File("").absoluteFile
        while (d != null) {
            if (File(d, "README.md").isFile && File(d, "app/src/main").isDirectory) return d
            d = d.parentFile
        }
        return null
    }

    private val interdits = listOf(
        "\\bEchec\\b", "\\bEcran\\b", "\\bEtat civil\\b", "\\bEvenement\\b", "\\bEcriture\\b",
        "soeur", "Memoire", "MEMOIRE", "memoire indisponible", "indechiffrable",
        "\\bl import\\b", "Concerne\\(e\\)", "FIGE \\(", "remplaceée", "c\\\\u00F4tes"
    ).map { Regex(it) }

    private val litteral = Regex("\"(?:[^\"\\\\\\n]|\\\\.)*\"")

    @Test fun lesTextesAffichesNeContiennentPasDeFauteConnue() {
        val r = racine()
        assumeTrue(r != null)
        val fautes = ArrayList<String>()
        File(r!!, "app/src/main").walkTopDown().filter { it.isFile && it.extension == "kt" }.forEach { f ->
            f.readLines().forEachIndexed { i, ligne ->
                val t = ligne.trim()
                if (t.startsWith("//") || t.startsWith("*") || t.startsWith("/*")) return@forEachIndexed
                val code = ligne.substringBefore(" // ")
                litteral.findAll(code).forEach { m ->
                    interdits.forEach { rx ->
                        if (rx.containsMatchIn(m.value)) fautes.add(f.name + ":" + (i + 1) + " " + m.value.take(60))
                    }
                }
            }
        }
        assertTrue("Fautes de francais dans les textes affiches : $fautes", fautes.isEmpty())
    }
}
