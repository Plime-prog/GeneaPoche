package com.plime.geneapoche

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

class Indicateur(val nature: String, val partie: String, val etat: Int, val valeur: String, val origine: String)

// v0.249 : detail des 6 indicateurs (nature : Naissance, Mariage, D\u00E9c\u00E8s ; partie : date ou lieu).
fun detailsBase(
    p: Personne, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>
): List<Indicateur> {
    val res = mutableListOf<Indicateur>()
    fun ajoute(nature: String, l: LigneTab, date: String, lieu: String) {
        val pr = Provenance.preuve(l, p, personnes, sources, citations)
        fun ind(partie: String, v: String): Indicateur {
            val etat = if (v.isBlank()) Preuve.MANQUANT else if (pr.etat == Preuve.PROUVE) Preuve.PROUVE else Preuve.A_PROUVER
            return Indicateur(nature, partie, etat, v.trim(), if (v.isBlank()) "aucune information" else pr.origine)
        }
        res.add(ind("date", date)); res.add(ind("lieu", lieu))
    }
    ajoute("Naissance", LigneTab("naissance", "Naissance", "naissance", "N"), p.dateNaissance.ifBlank { p.naissanceCalculee }, p.lieuNaissance)
    val nais = anneeDe(p.dateNaissance)
    val dec = anneeDe(p.dateDeces)
    val mortJeune = nais != null && dec != null && dec - nais < 15
    if (!mortJeune) {
        val u = unionsDe(p, personnes).firstOrNull()
        if (u != null) {
            ajoute("Mariage", LigneTab("mariage:" + u.conjoint.id, "Mariage", "mariage", "M", conjointId = u.conjoint.id), u.date, u.lieu)
        } else {
            ajoute("Mariage", LigneTab("mariage:0", "Mariage", "mariage", "M"), p.dateMariage, p.lieuMariage)
        }
    }
    if (decesAffichable(p)) {
        ajoute("D\u00E9c\u00E8s", LigneTab("deces", "D\u00E9c\u00E8s", "deces", "D"), p.dateDeces.ifBlank { p.decesCalcule }, p.lieuDeces)
    }
    return res
}

fun indicateursBase(
    p: Personne, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>
): List<Int> = detailsBase(p, personnes, sources, citations).map { it.etat }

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

// v0.249 : ecrans du Journal > Recherches : \u00C0 confirmer (mode 0 : renseign\u00E9 sans source), \u00C0 trouver (mode 1 :
// manquant), Preuves (mode 2 : prouv\u00E9, avec la source). Sosa seulement, m\u00EAme moteur que la fiche.
class LigneSosaIndicateurs(val personne: Personne, val indicateurs: List<Indicateur>)

fun sosaParEtat(
    etat: Int, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>
): List<LigneSosaIndicateurs> =
    personnes.filter { numeroSosa(it) != null }
        .sortedBy { numeroSosa(it) }
        .mapNotNull { p ->
            val l = detailsBase(p, personnes, sources, citations).filter { it.etat == etat }
            if (l.isEmpty()) null else LigneSosaIndicateurs(p, l)
        }

// v0.252 : recherches ACCESSOIRES des Sosa (bapteme, sepulture, militaire, recensements...) : hors des 5 du jour.
fun pistesAccessoires(pistes: List<Piste>, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>): List<Piste> {
    val parId = personnes.associateBy { it.id }
    return pistes.filter { ps ->
        !ps.faite && ps.categorie != "controle" && niveauCategorie(ps.categorie) == 0 &&
            parId[ps.personneId]?.let { numeroSosa(it) != null } == true &&
            !Provenance.rechercheRecensementFaite(ps, personnes, sources, citations)
    }.sortedBy { numeroSosa(parId[it.personneId]!!) }
}

@Composable
fun EcranAccessoires(
    pistes: List<Piste>, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>,
    onOuvrirPersonne: (Long) -> Unit, modifier: Modifier = Modifier
) {
    val liste = remember(pistes.size, personnes.size, sources.size, citations.size, VersionDonnees.version) {
        try { pistesAccessoires(pistes.toList(), personnes, sources, citations) } catch (e: Exception) { emptyList() }
    }
    LazyColumn(modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
        item {
            Text("Accessoires : bapt\u00EAme, s\u00E9pulture, militaire, recensements", fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 4.dp))
            Text(
                "Recherches des Sosa moins importantes que la confirmation des 6 indicateurs ; absentes des 5 du jour. Toucher une ligne pour ouvrir la fiche.",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (liste.isEmpty()) Text("Rien \u00E0 afficher ici.", Modifier.padding(vertical = 12.dp))
        }
        items(liste, key = { it.id }) { ps ->
            val p = personnes.firstOrNull { it.id == ps.personneId }
            Column(Modifier.fillMaxWidth().clickable { onOuvrirPersonne(ps.personneId) }.padding(vertical = 4.dp)) {
                Text((p?.let { "Sosa " + it.sosa.trim() + " \u2013 " + it.titre() } ?: "Personne inconnue"), fontWeight = FontWeight.Bold)
                Text(ps.texte, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun EcranIndicateurs(
    mode: Int, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>,
    onOuvrirPersonne: (Long) -> Unit, modifier: Modifier = Modifier
) {
    val etat = when (mode) { 0 -> Preuve.A_PROUVER; 1 -> Preuve.MANQUANT; else -> Preuve.PROUVE }
    val lignes = remember(mode, personnes.size, sources.size, citations.size, VersionDonnees.version) {
        try { sosaParEtat(etat, personnes, sources, citations) } catch (e: Exception) { emptyList() }
    }
    val titre = when (mode) {
        0 -> "\u26A0 \u00C0 confirmer : renseign\u00E9 mais sans acte ni source"
        1 -> "\u25CB \u00C0 trouver : information manquante"
        else -> "\u2714 Preuves : acte ou source cit\u00E9s"
    }
    LazyColumn(modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
        item {
            Text(titre, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 4.dp))
            Text(
                "Sosa seulement ; dates et lieux de naissance, mariage et d\u00E9c\u00E8s. Toucher une personne pour ouvrir sa fiche.",
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (lignes.isEmpty()) Text("Rien \u00E0 afficher ici.", Modifier.padding(vertical = 12.dp))
        }
        items(lignes, key = { it.personne.id }) { l ->
            Column(Modifier.fillMaxWidth().clickable { onOuvrirPersonne(l.personne.id) }.padding(vertical = 4.dp)) {
                Text("Sosa " + l.personne.sosa.trim() + " \u2013 " + l.personne.titre(), fontWeight = FontWeight.Bold)
                l.indicateurs.forEach { i ->
                    val v = if (i.valeur.isEmpty()) "" else " : " + i.valeur
                    Text(i.nature + " (" + i.partie + ")" + v + " \u2014 " + i.origine, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
