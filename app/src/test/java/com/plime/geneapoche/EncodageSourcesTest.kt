package com.plime.geneapoche

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

// v0.238 : les textes des sources principales s'ecrivent en \uXXXX (CONTRIBUTING.md) : aucun caractere non ASCII
// dans le code ni dans les chaines ; seuls les commentaires peuvent en contenir.
class EncodageSourcesTest {
    private fun sources(): List<File>? {
        var d: File? = File("").absoluteFile
        while (d != null && !(File(d, "README.md").isFile && File(d, "app/src/main").isDirectory)) d = d.parentFile
        if (d == null) return null
        return File(d, "app/src/main").walkTopDown().filter { it.isFile && it.extension == "kt" }.toList()
    }

    // Partie « code » d'une ligne : sans commentaire final (// ou /* ... */) hors chaine.
    private fun codeSeul(ligne: String): String {
        val t = ligne.trim()
        if (t.startsWith("//") || t.startsWith("/*") || t.startsWith("*")) return ""
        var chaine = false
        var i = 0
        while (i < ligne.length) {
            val c = ligne[i]
            if (chaine) {
                if (c == '\\') i++ else if (c == '"') chaine = false
            } else {
                if (c == '"') chaine = true
                else if (c == '/' && i + 1 < ligne.length && (ligne[i + 1] == '/' || ligne[i + 1] == '*')) return ligne.substring(0, i)
            }
            i++
        }
        return ligne
    }

    @Test fun aucunCaractereNonAsciiHorsCommentaires() {
        val fs = sources(); assumeTrue(fs != null)
        val fautes = ArrayList<String>()
        fs!!.forEach { f ->
            f.readLines().forEachIndexed { i, l ->
                if (codeSeul(l).any { it.code > 127 }) fautes.add(f.name + ":" + (i + 1))
            }
        }
        assertTrue("Caracteres non ASCII dans le code (ecrire en \\uXXXX) : " + fautes.take(20), fautes.isEmpty())
    }
}
