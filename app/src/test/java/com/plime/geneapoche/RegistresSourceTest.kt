package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.188 : types « Registre des ... » : meme evenement GEDCOM que l'acte correspondant, type exact conserve.
class RegistresSourceTest {
    @Test
    fun registresMappesSurLesMemesEvenements() {
        listOf("naissance" to "BIRT", "bapteme" to "BAPM", "mariage" to "MARR", "deces" to "DEAT", "sepulture" to "BURI").forEach { (acte, tag) ->
            assertEquals(tag, tagTypeSource(acte))
            assertEquals(tag, tagTypeSource("reg_" + acte))
            assertTrue(TypesSource.any { it.first == "reg_" + acte })
        }
        assertEquals("Registre des décès", libelleTypeSource("reg_deces"))
        // Les types existants ne changent pas (aucune migration).
        assertEquals("Acte de naissance", libelleTypeSource("naissance"))
        assertEquals("EVEN", tagTypeSource("autre"))
    }
}
