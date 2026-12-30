package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.230 : aide integree (Premiers pas + Glossaire).
class AidePremiersPasTest {
    private fun cle(s: String) = sansAccents(s).lowercase().trim()

    @Test fun termesUniquesEtTriesAlphabetiquement() {
        val cles = GLOSSAIRE.map { cle(it.terme) }
        assertEquals(cles.size, cles.toSet().size)
        assertEquals(cles.sorted(), cles)
    }

    @Test fun definitionsNonVidesEtSansVouvoiement() {
        for (t in GLOSSAIRE) {
            assertTrue(t.terme, t.definition.length > 20)
            assertFalse(t.terme, Regex("\\bvous\\b|\\bvotre\\b|\\bvos\\b", RegexOption.IGNORE_CASE).containsMatchIn(t.definition))
        }
        for ((titre, texte) in PREMIERS_PAS) {
            assertTrue(titre, texte.length > 20)
            assertFalse(titre, Regex("\\bvous\\b|\\bvotre\\b|\\bvos\\b", RegexOption.IGNORE_CASE).containsMatchIn(texte))
        }
    }

    @Test fun termesDesMenusPresents() {
        val cles = GLOSSAIRE.map { cle(it.terme) }
        for (attendu in listOf("5 du jour", "implexe", "de cujus", "compl\u00E9tude", "manques", "gpbak et gpged", "d'aboville (num\u00E9rotation)")) {
            assertTrue(attendu, cles.any { it.startsWith(cle(attendu)) })
        }
    }

    @Test fun filtreIgnoreAccentsEtCasse() {
        assertEquals(GLOSSAIRE.size, filtrerGlossaire("  ").size)
        assertTrue(filtrerGlossaire("COMPLETUDE").any { it.terme == "Compl\u00E9tude" })
        assertTrue(filtrerGlossaire("zzzzqq").isEmpty())
    }

    @Test fun sept_etapes_de_premiers_pas() {
        assertEquals(7, PREMIERS_PAS.size)
    }

    @Test fun equivalencesHeredisCompletesEtSansVouvoiement() {
        assertTrue(EQUIVALENCES_HEREDIS.size >= 15)
        assertEquals(EQUIVALENCES_HEREDIS.size, EQUIVALENCES_HEREDIS.map { it.heredis }.toSet().size)
        for (e in EQUIVALENCES_HEREDIS) {
            assertTrue(e.heredis, e.geneapoche.length > 10)
            assertFalse(e.heredis, Regex("\\bvous\\b|\\bvotre\\b|\\bvos\\b", RegexOption.IGNORE_CASE).containsMatchIn(e.geneapoche))
        }
    }

    @Test fun equivalencesDisentCeQuiNExistePas() {
        val indisponibles = EQUIVALENCES_HEREDIS.filter { it.geneapoche.startsWith("Non disponible") }.map { it.heredis }
        assertTrue(indisponibles.any { it.contains("lettr") })
        assertTrue(indisponibles.any { it.contains("M\u00E9dias") })
        assertTrue(indisponibles.any { it.contains("confidentiel") })
    }
}
