package com.plime.geneapoche

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.177 : les notes de la fiche ne s'accumulent plus à chaque export/import ; les observations restent distinctes.
class NotesAllerRetourTest {
    private fun fiche() = Personne(
        id = 5L, nom = "MARTIN", prenoms = "Jean", sexe = "M",
        notesLibres = "Ma note personnelle.",
        situation = "meunier", naissanceCalculee = "vers 1850",
        naissanceCalculeeSource = "calculée d'après l'acte de mariage de Jean MARTIN du 01/02/1880",
        creeDepuis = "Identité créée d'après l'acte de mariage de Jean MARTIN le 01/02/1880", creeDepuisFiche = 5L
    )

    @Test fun troisAllerRetoursLaissentLesNotesIntactes() {
        var l = listOf(fiche())
        repeat(3) { l = importerGedcom(construireGedcom(l)) }
        assertEquals("Ma note personnelle.", l[0].notesLibres)
        assertEquals("meunier", l[0].situation)
        assertTrue(l[0].creeDepuis.startsWith("Identité créée"))
    }

    @Test fun notesDejaPolluteesSontReparees() {
        val pollue = "Ma note.\n\nGénéaPoche - Situation : meunier\n\nGénéaPoche - Situation : meunier\n\nMa note."
        assertEquals("Ma note.", nettoyerNotes(pollue, true))
        // sans donnees dans la fiche, la synthese est conservee (rien n'est perdu)
        assertEquals("Ma note.\n\nGénéaPoche - Situation : meunier", nettoyerNotes(pollue, false))
        assertFalse(nettoyerNotes("a\n\na", false).contains("a\n\na"))
    }

    @Test fun observationSuitLaDateCorrigee() {
        val src = Personne(id = 5L, nom = "MARTIN", prenoms = "Jean", dateMariage = "15/02/1880")
        val p = fiche()
        val obs = observationsDe(p, listOf(src))
        assertTrue(obs.first().texte.contains("15/02/1880"))
        assertFalse(obs.first().texte.contains("01/02/1880"))
        assertTrue(observationsDe(p).first().texte.contains("01/02/1880"))
    }
}
