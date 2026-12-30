package com.plime.geneapoche

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

// v0.237 : gardes-fous d'accessibilite (TalkBack) lus dans les sources.
class AccessibiliteTest {
    private fun sources(): List<File>? {
        var d: File? = File("").absoluteFile
        while (d != null && !(File(d, "README.md").isFile && File(d, "app/src/main").isDirectory)) d = d.parentFile
        if (d == null) return null
        return File(d, "app/src/main").walkTopDown().filter { it.isFile && it.extension == "kt" }.toList()
    }

    // Un bouton-icone sans description serait muet pour TalkBack.
    @Test fun boutonsIconesToujoursDecrits() {
        val fs = sources(); assumeTrue(fs != null)
        val fautes = ArrayList<String>()
        fs!!.forEach { f ->
            val l = f.readLines()
            l.forEachIndexed { i, ligne ->
                if (ligne.contains("IconButton(")) {
                    // Premiere icone du bouton (dans les 25 lignes suivantes), puis ses 3 lignes.
                    val j = (i until minOf(l.size, i + 25)).firstOrNull { Regex("\\bIcon\\(").containsMatchIn(l[it]) }
                    if (j != null && l.subList(j, minOf(l.size, j + 3)).joinToString("\n").contains("contentDescription = null")) fautes.add(f.name + ":" + (i + 1))
                }
            }
        }
        assertTrue("IconButton sans description : $fautes", fautes.isEmpty())
    }

    // Les tuiles des menus et de la Boite a outils : emoji masque, role et etat annonces.
    @Test fun tuilesDeMenuAccessibles() {
        val fs = sources(); assumeTrue(fs != null)
        val menu = fs!!.first { it.name == "MenuIcones.kt" }.readText()
        assertTrue(menu.contains("Role.Tab") && menu.contains("selected = e.selectionne") && menu.contains("clearAndSetSemantics"))
        val outils = fs.first { it.name == "Outils.kt" }.readText()
        assertTrue(outils.contains("Role.Button") && outils.contains("clearAndSetSemantics"))
    }
}
