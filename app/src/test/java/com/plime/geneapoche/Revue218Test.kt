package com.plime.geneapoche

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

// v0.218 : lieux au format Heredis (PLAC positionnel), Geneanet \u2020 / \u00B0 / ~, textes a l'infinitif.
class Revue218Test {
    @Test fun arrondissementParisEstExporteEnVilleEtSubdivision() {
        assertEquals("Paris,75056,Paris,,France,10e", lieuHeredis("Paris 10e, 75056, Paris", "75"))
    }

    @Test fun precisionEstExporteeEnSubdivision() {
        assertEquals("Plouguerneau,29212,Finist\u00E8re,,France,Ferme du Bois",
            lieuHeredis("Ferme du Bois, Plouguerneau, 29212, Finist\u00E8re", "29"))
    }

    @Test fun lieuHeredisReimporteDonneLeLieuInterne() {
        val plac = lieuHeredis("Paris 10e, 75056, Paris", "75")!!
        val (lieu, dept) = couperLieu(plac)
        assertEquals("Paris 10e, 75056, Paris", lieu)
        assertEquals("75", dept)
    }

    @Test fun precisionReimporteeRedevientPrecision() {
        val (lieu, dept) = couperLieu("Plouguerneau,29212,Finist\u00E8re,,France,Ferme du Bois")
        assertEquals("Ferme du Bois, Plouguerneau, 29212, Finist\u00E8re", lieu)
        assertEquals("29", dept)
    }

    @Test fun lieuEtrangerResteAuFormatHabituel() {
        assertNull(lieuHeredis("Amsterdam, Pays-Bas", ""))
    }

    @Test fun obeleVautDecesEn1869() {
        val n = extraireNomGn("Joseph MARTIN \u20201869")
        assertNotNull(n)
        assertEquals(1869, n!!.deces)
        assertNull(n.naissance)
    }

    @Test fun rondDeNaissanceVautNaissance() {
        val n = extraireNomGn("Marie DUPONT \u00B01854")
        assertNotNull(n)
        assertEquals(1854, n!!.naissance)
        assertNull(n.deces)
    }

    @Test fun tildeVautVers() {
        val n = extraireNomGn("Pierre DURAND \u00B0~1873")
        assertNotNull(n)
        assertEquals(1873, n!!.naissance)
        assertTrue(n.naissanceApprox)
        val d = extraireNomGn("Pierre DURAND \u00B01850 \u2020~1873")
        assertEquals(1850, d!!.naissance)
        assertEquals(1873, d.deces)
        assertTrue(d.decesApprox)
        assertFalse(d.naissanceApprox)
    }

    // Les textes affiches utilisent l'infinitif : ni vouvoiement ni imperatif en -ez.
    @Test fun lesTextesAffichesSontALInfinitif() {
        var d: File? = File("").absoluteFile
        while (d != null && !(File(d, "README.md").isFile && File(d, "app/src/main").isDirectory)) d = d.parentFile
        assumeTrue(d != null)
        val rx = Regex("\\b(vous|votre|vos|vous-m\u00EAme|saisissez|touchez|choisissez|ajoutez|indiquez|confirmez|utilisez|" +
            "pensez|notez|v\u00E9rifiez|r\u00E9essayez|cr\u00E9ez|ouvrez|pincez|glissez|d\u00E9finissez|entrez|posez|tapez|" +
            "renseignez|pr\u00E9cisez|restaurez|conservez|relancez|retirez|reliez|citez)\\b", RegexOption.IGNORE_CASE)
        val litteral = Regex("\"(?:[^\"\\\\\\n]|\\\\.)*\"")
        val fautes = ArrayList<String>()
        File(d!!, "app/src/main").walkTopDown().filter { it.isFile && it.extension == "kt" }.forEach { f ->
            f.readLines().forEachIndexed { i, l ->
                if (l.trim().startsWith("//") || l.trim().startsWith("*")) return@forEachIndexed
                litteral.findAll(l).forEach { m ->
                    val t = Regex("\\\\u([0-9A-Fa-f]{4})").replace(m.value) { it.groupValues[1].toInt(16).toChar().toString() }
                    if (rx.containsMatchIn(t)) fautes.add(f.name + ":" + (i + 1) + " " + t.take(60))
                }
            }
        }
        assertTrue("Textes non \u00E0 l'infinitif : $fautes", fautes.isEmpty())
    }
}
