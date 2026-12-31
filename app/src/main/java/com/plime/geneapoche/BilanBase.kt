package com.plime.geneapoche

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// v0.247 : BILAN DES 6 INDICATEURS DE BASE (dates et lieux de Naissance, Mariage, Deces), calcule avec
// le meme moteur que la fiche (Provenance.kt) : un seul decompte pour tous les ecrans.
// Un indicateur est :
//  - PROUVE : renseigne ET l'evenement est atteste par un acte ou une source cites ;
//  - A PROUVER : renseigne mais sans source (saisi, deduit ou recopie) ;
//  - MANQUANT : non renseigne.
// Le deces n'est compte que s'il est attendu (decesAffichable) ; le mariage n'est pas compte pour une
// personne decedee avant 15 ans (age connu). Logique pure : rien n'est invente.

fun indicateursBase(
    p: Personne, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>
): List<Int> {
    val res = mutableListOf<Int>()
    fun ajoute(l: LigneTab, date: String, lieu: String) {
        val pr = Provenance.preuve(l, p, personnes, sources, citations)
        fun etat(v: String) = if (v.isBlank()) Preuve.MANQUANT else if (pr.etat == Preuve.PROUVE) Preuve.PROUVE else Preuve.A_PROUVER
        res.add(etat(date)); res.add(etat(lieu))
    }
    ajoute(LigneTab("naissance", "Naissance", "naissance", "N"), p.dateNaissance.ifBlank { p.naissanceCalculee }, p.lieuNaissance)
    val nais = anneeDe(p.dateNaissance)
    val dec = anneeDe(p.dateDeces)
    val mortJeune = nais != null && dec != null && dec - nais < 15
    if (!mortJeune) {
        val u = unionsDe(p, personnes).firstOrNull()
        if (u != null) {
            ajoute(LigneTab("mariage:" + u.conjoint.id, "Mariage", "mariage", "M", conjointId = u.conjoint.id), u.date, u.lieu)
        } else {
            ajoute(LigneTab("mariage:0", "Mariage", "mariage", "M"), p.dateMariage, p.lieuMariage)
        }
    }
    if (decesAffichable(p)) {
        ajoute(LigneTab("deces", "D\u00E9c\u00E8s", "deces", "D"), p.dateDeces.ifBlank { p.decesCalcule }, p.lieuDeces)
    }
    return res
}

class BilanBase(val bilan: BilanPreuves, val personnes: Int, val personnesProuvees: Int)

// Bilan sur les personnes NUMEROTEES Sosa (la priorite du proprietaire).
fun bilanBaseSosa(personnes: List<Personne>, sources: List<Source>, citations: List<Citation>): BilanBase {
    var pr = 0; var ap = 0; var ma = 0; var n = 0; var tout = 0
    for (p in personnes) {
        if (numeroSosa(p) == null) continue
        val ind = indicateursBase(p, personnes, sources, citations)
        n++
        pr += ind.count { it == Preuve.PROUVE }
        ap += ind.count { it == Preuve.A_PROUVER }
        ma += ind.count { it == Preuve.MANQUANT }
        if (ind.all { it == Preuve.PROUVE }) tout++
    }
    return BilanBase(BilanPreuves(pr, ap, ma), n, tout)
}

@Composable
fun BlocBilanBase(personnes: List<Personne>, sources: List<Source>, citations: List<Citation>) {
    val b = remember(personnes.size, sources.size, citations.size, VersionDonnees.version) {
        try { bilanBaseSosa(personnes, sources, citations) } catch (e: Exception) { null }
    } ?: return
    if (b.personnes == 0) return
    Column(Modifier.fillMaxWidth().padding(8.dp)) {
        Text("Preuves des 6 indicateurs (Sosa)", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
        Text(
            "\u2714 Prouv\u00E9s : " + b.bilan.prouvees + "   \u26A0 \u00C0 prouver : " + b.bilan.aProuver + "   \u25CB Manquants : " + b.bilan.manquantes,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            b.personnesProuvees.toString() + " Sosa sur " + b.personnes + " ont leurs indicateurs tous prouv\u00E9s. Dates et lieux de naissance, mariage et d\u00E9c\u00E8s ; m\u00EAme d\u00E9compte que la fiche (onglet Recherches).",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
