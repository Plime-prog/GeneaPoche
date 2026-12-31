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
        assertEquals("v0244-5.ged", nomFichierExport("0.244", 5, "ged"))
        assertEquals("v0244-5.gpged", nomFichierExport("0.244", 5, "gpged"))
    }

    @Test
    fun brancheSansNombre() {
        assertEquals("v0244-branche.ged", nomFichierExport("0.244", null, "ged", "branche"))
    }

    @Test
    fun versionIllisibleNeCassePas() {
        assertEquals("v0-3.ged", nomFichierExport("?", 3, "ged"))
    }
}
