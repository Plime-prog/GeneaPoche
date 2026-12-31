package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Test

class NomFichierExportTest {
    @Test
    fun sauvegardeAvecNombreDePersonnes() {
        assertEquals("v0236-210.gpbak", nomFichierExport("0.236", 210, "gpbak"))
    }

    @Test
    fun gedcomCompletEtChiffre() {
        assertEquals("v0242-5.ged", nomFichierExport("0.242", 5, "ged"))
        assertEquals("v0242-5.gpged", nomFichierExport("0.242", 5, "gpged"))
    }

    @Test
    fun brancheSansNombre() {
        assertEquals("v0242-branche.ged", nomFichierExport("0.242", null, "ged", "branche"))
    }

    @Test
    fun versionIllisibleNeCassePas() {
        assertEquals("v0-3.ged", nomFichierExport("?", 3, "ged"))
    }
}
