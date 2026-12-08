package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.180 : conjoint dans la saisie rapide d'un mariage (rôles, doublons, annulation).
class MariageRapideTest {
    private fun jean() = Personne(id = 1L, nom = "MARTIN", prenoms = "Jean", sexe = "M")
    private fun marie() = Personne(id = 2L, nom = "DUPONT", prenoms = "Marie", sexe = "F")

    @Test fun rolesDeduitsDesSexes() {
        val r1 = rolesMariage(jean(), marie())
        assertEquals(1L, r1?.marie?.id)
        assertEquals(2L, r1?.mariee?.id)
        val r2 = rolesMariage(marie(), jean())
        assertEquals(1L, r2?.marie?.id)
        assertEquals(2L, r2?.mariee?.id)
        val inconnue = Personne(id = 3L, nom = "X", prenoms = "Y")
        assertEquals(2L, rolesMariage(inconnue, marie())?.mariee?.id)
        assertEquals(3L, rolesMariage(inconnue, marie())?.marie?.id)
    }

    @Test fun memeSexeRefuse() {
        assertNull(rolesMariage(jean(), Personne(id = 5L, nom = "A", prenoms = "B", sexe = "M")))
        assertNull(rolesMariage(marie(), Personne(id = 6L, nom = "A", prenoms = "C", sexe = "F")))
    }

    @Test fun coupleDejaLieMemeDateBloqueDateDifferenteBloque() {
        val j = jean(); val m = marie()
        j.conjoint = m.id; m.conjoint = j.id
        j.dateMariage = "10/05/1880"; j.lieuMariage = "Bourges, 18033, Cher"
        assertTrue(diagnosticMariageRapide(j, m, "10/05/1880", "Bourges, 18033, Cher")!!.bloquant)
        assertTrue(diagnosticMariageRapide(j, m, "11/05/1880", "")!!.bloquant)
        assertFalse(diagnosticMariageRapide(j, m, "", "")!!.bloquant)
    }

    @Test fun remariageAvecAutreConjointEstSignaleSansBloquer() {
        val j = jean(); val m = marie()
        val autre = Personne(id = 7L, nom = "AUTRE", prenoms = "Anne", sexe = "F")
        j.conjoint = autre.id; autre.conjoint = j.id
        val d = diagnosticMariageRapide(j, m, "01/01/1900", "")
        assertNotNull(d)
        assertFalse(d!!.bloquant)
        assertTrue(d.message.contains("remariage"))
        assertNull(diagnosticMariageRapide(jean(), marie(), "01/01/1900", ""))
    }

    @Test fun etatUnionRestaureLesLiens() {
        val j = jean()
        val avant = etatUnion(j)
        j.conjoint = 9L
        j.conjointsSupp.add(10L)
        j.unions.add(InfoUnion(conjointId = 9L, date = "01/01/1900"))
        restaurerEtatUnion(j, avant)
        assertEquals(0L, j.conjoint)
        assertTrue(j.conjointsSupp.isEmpty())
        assertTrue(j.unions.isEmpty())
        assertEquals("M", j.sexe)
    }
}
