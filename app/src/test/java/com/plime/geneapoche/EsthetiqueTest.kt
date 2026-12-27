package com.plime.geneapoche

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

// v0.219 : garde-fou d'uniformit\u00E9 visuelle (coins, tailles de texte, gris).
class EsthetiqueTest {
    private fun sources(): List<File>? {
        var d: File? = File("").absoluteFile
        while (d != null && !(File(d, "README.md").isFile && File(d, "app/src/main").isDirectory)) d = d.parentFile
        if (d == null) return null
        return File(d, "app/src/main").walkTopDown().filter { it.isFile && it.extension == "kt" }.toList()
    }

    // Fichiers \u00E0 g\u00E9om\u00E9trie fixe (arbres, frise) : petits textes tol\u00E9r\u00E9s.
    private val geometrie = setOf("Arbre.kt", "Frise.kt", "Eventail.kt", "ArbreAboville.kt", "ArbreDescendant.kt",
        "VuesArbre.kt", "VuesArbre2.kt", "Edition.kt", "OutilsHistoire.kt")

    @Test fun coinsEtTexteUniformes() {
        val fs = sources(); assumeTrue(fs != null)
        val fautes = ArrayList<String>()
        val coin = Regex("RoundedCornerShape\\((\\d+)\\.dp\\)")
        val texte = Regex("fontSize = (\\d+)\\.sp")
        fs!!.forEach { f ->
            f.readLines().forEachIndexed { i, l ->
                if (f.name != "Theme.kt") coin.findAll(l).forEach { m ->
                    if (m.groupValues[1].toInt() !in setOf(3, 4, 8, 12)) fautes.add(f.name + ":" + (i + 1) + " coin " + m.value)
                }
                texte.findAll(l).forEach { m ->
                    val n = m.groupValues[1].toInt()
                    if (n < 11 && f.name !in geometrie) fautes.add(f.name + ":" + (i + 1) + " texte " + m.value)
                }
                if (f.name in setOf("MenuIcones.kt", "Outils.kt") && l.contains("Color(0x")) fautes.add(f.name + ":" + (i + 1) + " couleur brute (utiliser le th\u00E8me)")
                if (f.name != "Theme.kt" && f.name != "Esthetique.kt" && Regex("(color|tint) = CouleurVertFonce\\b").containsMatchIn(l)) fautes.add(f.name + ":" + (i + 1) + " vert fixe (utiliser colorScheme.primary)")
                if (f.name != "Theme.kt" && f.name != "Esthetique.kt" &&
                    Regex("Color\\(0xFF(616161|424242|757575|BDBDBD)\\)").containsMatchIn(l)) fautes.add(f.name + ":" + (i + 1) + " gris brut")
            }
        }
        assertTrue("Valeurs visuelles hors charte : $fautes", fautes.isEmpty())
    }
}
