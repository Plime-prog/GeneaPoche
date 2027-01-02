package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Test

class CitationRenseignementsTest {
    @Test
    fun seulsLesChampsRenseignesApparaissent() {
        val c = Citation(id = 1, sourceId = 1, personneId = 1, age = "35", profession = "tisserand")
        assertEquals("\u00E2ge 35 ans, profession tisserand", renseignementsCitation(c))
    }

    @Test
    fun toutRenseigne() {
        val c = Citation(id = 1, sourceId = 1, personneId = 1, age = "vers 40 ans", profession = "cultivateur", situation = "mari\u00E9", adresse = "4 rue Neuve")
        assertEquals("\u00E2ge vers 40 ans, profession cultivateur, situation mari\u00E9, adresse 4 rue Neuve", renseignementsCitation(c))
    }

    @Test
    fun rienDeRenseigneDonneVide() {
        assertEquals("", renseignementsCitation(Citation(id = 1, sourceId = 1, personneId = 1)))
    }

    @Test
    fun jsonAller_retourEtAncienneSauvegarde() {
        val c = Citation(id = 2, sourceId = 3, personneId = 4, age = "12", adresse = "Lyon")
        val r = Citation.depuisJson(c.versJson())
        assertEquals("12", r.age)
        assertEquals("Lyon", r.adresse)
        val ancien = org.json.JSONObject("{\"id\":5,\"sourceId\":1,\"personneId\":1}")
        assertEquals("", Citation.depuisJson(ancien).profession)
    }
}
