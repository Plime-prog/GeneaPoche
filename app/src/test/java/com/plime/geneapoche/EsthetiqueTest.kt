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

    // v0.227 : echelle d'espacement (2, 4, 8, 12, 16, 24), icones (16, 20, 24, 32, 40), couleurs d'avertissement nommees.
    @Test fun espacementsIconesEtCouleursUniformes() {
        val fs = sources(); assumeTrue(fs != null)
        val fautes = ArrayList<String>()
        val interdits = setOf(1, 3, 5, 6, 7, 9, 10, 14, 20)
        val interditsIcone = setOf(14, 18, 26, 28, 30, 36)
        val espace = Regex("(padding\\([^()]*\\)|spacedBy\\(\\d+\\.dp|Spacer\\(Modifier\\.[a-z]+\\(\\d+\\.dp\\)\\))")
        val nombre = Regex("(\\d+)\\.dp")
        val icone = Regex("\\.size\\((\\d+)\\.dp\\)")
        val ambre = Regex("Color\\(0xFF(FFF3E0|E6A23C|9C5A00|6B4A12|4A3000)\\)")
        fs!!.forEach { f ->
            if (f.name == "Theme.kt" || f.name == "Esthetique.kt") return@forEach
            f.readLines().forEachIndexed { i, l ->
                if (f.name !in geometrie) {
                    espace.findAll(l).forEach { m ->
                        nombre.findAll(m.value).forEach { n ->
                            if (n.groupValues[1].toInt() in interdits) fautes.add(f.name + ":" + (i + 1) + " espacement " + n.value)
                        }
                    }
                    icone.findAll(l).forEach { m ->
                        if (m.groupValues[1].toInt() in interditsIcone) fautes.add(f.name + ":" + (i + 1) + " taille " + m.value)
                    }
                }
                if (ambre.containsMatchIn(l)) fautes.add(f.name + ":" + (i + 1) + " couleur d'avertissement brute (utiliser CouleurAvert...)")
            }
        }
        assertTrue("Espacements, ic\u00F4nes ou couleurs hors charte : $fautes", fautes.isEmpty())
    }
}
