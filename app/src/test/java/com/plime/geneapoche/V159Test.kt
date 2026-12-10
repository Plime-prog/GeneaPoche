package com.plime.geneapoche

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class V159Test {
    // ------------------------------------------------------------ republicain an II a XIII
    @Test fun repubDebutsDAnnee() {
        assertEquals("22/09/1793", repubAGregorien("1er vendémiaire an II"))
        assertEquals("23/09/1804", repubAGregorien("1 Vendemiaire an XIII"))
        assertEquals("24/09/1803", repubAGregorien("1 vendemiaire an 12"))
    }

    @Test fun repubDatesConnues() {
        assertEquals("27/07/1794", repubAGregorien("9 Thermidor an II"))
        assertEquals("09/11/1799", repubAGregorien("18 Brumaire an VIII"))
        assertEquals("31/12/1805", repubAGregorien("10 nivose an XIV"))
        assertNull(repubAGregorien("11 nivose an XIV"))
    }

    @Test fun repubJoursComplementaires() {
        assertEquals("22/09/1795", repubAGregorien("6 jour complémentaire an III"))
        assertEquals("22/09/1799", repubAGregorien("6 sans-culottides an VII"))
        assertEquals("20/09/1800", repubAGregorien("3e jour complémentaire an VIII"))
        assertNull(repubAGregorien("6 complémentaire an VIII"))
    }

    @Test fun repubAbreviationsEtAmbiguite() {
        assertEquals("27/07/1794", repubAGregorien("9 therm. an II"))
        assertNull(repubAGregorien("5 ven an II"))
        assertEquals("23/09/1793", repubAGregorien("2 vend. an II"))
    }

    // ------------------------------------------------------------ julien
    @Test fun julienConversions() {
        assertEquals("15/10/1582", repubAGregorien("05/10/1582 julien"))
        assertEquals("16/10/1700", repubAGregorien("05/10/1700 julien"))
        assertEquals("05/01/1701", repubAGregorien("25/12/1700 julien"))
        assertEquals("11/03/1700", repubAGregorien("29/02/1700 julien"))
        assertEquals("16/10/1700", repubAGregorien("5 octobre 1700 julien"))
        assertNull(repubAGregorien("30/02/1700 julien"))
        assertNull(repubAGregorien("29/02/1701 julien"))
    }

    @Test fun julienSaisieNormaliseeEtAnnee() {
        assertEquals("05/10/1700 julien", normaliserDate("5.10.1700 julien"))
        assertEquals("05/10/1700 julien", normaliserDate("5 octobre 1700 (julien)"))
        assertTrue(dateValide("05/10/1700 julien"))
        assertEquals(1701, anneeDe("25/12/1700 julien"))
        assertTrue(dateAffichee("25/12/1700 julien").contains("(05/01/1701)"))
        assertTrue(dateComplete("25/12/1700 julien"))
    }

    // ------------------------------------------------------------ GEDCOM
    @Test fun gedcomRepublicain() {
        assertEquals("@#DFRENCH R@ 22 GERM 2", dateGedcom("22 Germinal An II"))
        assertEquals("22 Germinal an II", dateFrancaise("@#DFRENCH R@ 22 GERM 2"))
        assertEquals("@#DFRENCH R@ 3 COMP 3", dateGedcom("3 complémentaire an III"))
        assertNotNull(lireRepubli(dateFrancaise("@#DFRENCH R@ 3 COMP 3")))
        assertEquals("@#DFRENCH R@ 1 VEND 13", dateGedcom("1er vendémiaire an XIII"))
    }

    @Test fun gedcomJulien() {
        assertEquals("@#DJULIAN@ 5 OCT 1700", dateGedcom("05/10/1700 julien"))
        assertEquals("05/10/1700 julien", dateFrancaise("@#DJULIAN@ 5 OCT 1700"))
        assertEquals("05/10/1700", dateFrancaise("@#DGREGORIAN@ 5 OCT 1700"))
        // un echappement julien n'est JAMAIS lu comme une date gregorienne (decalage de 11 jours)
        assertFalse(dateFrancaise("@#DJULIAN@ 5 OCT 1700") == "05/10/1700")
    }

    @Test fun gedcomGregorienInchange() {
        assertEquals("27 OCT 1890", dateGedcom("27/10/1890"))
        assertEquals("27/10/1890", dateFrancaise("27 OCT 1890"))
    }

    // ------------------------------------------------------------ taches (v0.181 : sans echeance ni duree)
    private fun t(id: Long, priorite: Int = 2, statut: String = "A", faite: Boolean = false) =
        Piste(id = id, texte = "t" + id, priorite = priorite, statut = statut, faite = faite)

    @Test fun tacheJsonAllerRetourEtAncienFormat() {
        val p = t(7, 1, "E")
        val q = Piste.depuisJson(JSONObject(p.versJson().toString()))
        assertEquals("E", q.statut); assertEquals(1, q.priorite)
        val ancien = Piste.depuisJson(JSONObject("{\"id\":3,\"texte\":\"x\"}"))
        assertEquals("A", ancien.statut); assertEquals(2, ancien.priorite)
        // un ancien fichier qui contient echeance et duree se lit toujours
        val vieux = Piste.depuisJson(JSONObject("{\"id\":4,\"texte\":\"y\",\"echeance\":\"01/12/2026\",\"minutes\":20}"))
        assertEquals(4L, vieux.id)
    }

    @Test fun ordreDeTravail() {
        val l = listOf(t(1, 3), t(2, 1), t(3, 2), t(4, 1))
        assertEquals(listOf(2L, 4L, 3L, 1L), ordonnerTaches(l, emptyList()).map { it.id })
    }

    @Test fun filtres() {
        val l = listOf(t(1), t(2, statut = "E"), t(3, statut = "B"), t(4, 1), t(5, faite = true))
        assertEquals(4, filtrerTaches(l, 0).size)
        assertEquals(listOf(1L, 4L), filtrerTaches(l, 1).map { it.id })
        assertEquals(listOf(2L), filtrerTaches(l, 2).map { it.id })
        assertEquals(listOf(3L), filtrerTaches(l, 3).map { it.id })
        assertEquals(listOf(4L), filtrerTaches(l, 0, 1).map { it.id })
        assertEquals(listOf(1L), filtrerTaches(l, 1, 2).map { it.id })
    }
}
