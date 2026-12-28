package com.plime.geneapoche

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// v0.225 : OPERATION NETTOYAGE. Analyse pure, APERCU avant toute modification.
// Corrections automatiques : uniquement les espaces superflus (debut, fin, doubles, insecables) dans les champs
// d'une seule ligne (noms, prenoms, profession, dates, lieux). Rien n'est invente ni deduit.
// A examiner a la main (jamais modifie par le nettoyage) : doublons possibles, dates invalides, communes ecrites de
// plusieurs facons, fiches isolees, fiches sans nom.

class PropositionNettoyage(val personneId: Long, val libelle: String, val avant: String, val apres: String)

class VarianteLieu(val formes: List<String>)

class RapportNettoyage(
    val propositions: List<PropositionNettoyage>,
    val doublons: List<Doublon>,
    val datesInvalides: List<Triple<Long, String, String>>,
    val variantesLieux: List<VarianteLieu>,
    val isolees: Int,
    val sansNom: Int
) {
    val nbAExaminer: Int get() = doublons.size + datesInvalides.size + variantesLieux.size + isolees + sansNom
}

private class ChampNettoyage(val libelle: String, val lire: (Personne) -> String, val ecrire: (Personne, String) -> Unit, val date: Boolean = false, val lieu: Boolean = false)

private val CHAMPS_NETTOYAGE: List<ChampNettoyage> = listOf(
    ChampNettoyage("Nom", { it.nom }, { p, v -> p.nom = v }),
    ChampNettoyage("Pr\u00E9noms", { it.prenoms }, { p, v -> p.prenoms = v }),
    ChampNettoyage("Profession", { it.profession }, { p, v -> p.profession = v }),
    ChampNettoyage("Naissance, date", { it.dateNaissance }, { p, v -> p.dateNaissance = v }, date = true),
    ChampNettoyage("Naissance, lieu", { it.lieuNaissance }, { p, v -> p.lieuNaissance = v }, lieu = true),
    ChampNettoyage("Bapt\u00EAme, date", { it.dateBapteme }, { p, v -> p.dateBapteme = v }, date = true),
    ChampNettoyage("Bapt\u00EAme, lieu", { it.lieuBapteme }, { p, v -> p.lieuBapteme = v }, lieu = true),
    ChampNettoyage("Mariage, date", { it.dateMariage }, { p, v -> p.dateMariage = v }, date = true),
    ChampNettoyage("Mariage, lieu", { it.lieuMariage }, { p, v -> p.lieuMariage = v }, lieu = true),
    ChampNettoyage("D\u00E9c\u00E8s, date", { it.dateDeces }, { p, v -> p.dateDeces = v }, date = true),
    ChampNettoyage("D\u00E9c\u00E8s, lieu", { it.lieuDeces }, { p, v -> p.lieuDeces = v }, lieu = true),
    ChampNettoyage("S\u00E9pulture, date", { it.dateSepulture }, { p, v -> p.dateSepulture = v }, date = true),
    ChampNettoyage("S\u00E9pulture, lieu", { it.lieuSepulture }, { p, v -> p.lieuSepulture = v }, lieu = true)
)

private val RX_ESPACES = Regex("[ \\t\\u00A0\\u202F]+")

// Espaces normalises : suites d'espaces reduites a une seule, espaces de debut et de fin retires.
fun espacesNormalises(s: String): String = RX_ESPACES.replace(s, " ").trim()

fun analyserNettoyage(personnes: List<Personne>, gardes: Set<String> = emptySet()): RapportNettoyage {
    val props = ArrayList<PropositionNettoyage>()
    val dates = ArrayList<Triple<Long, String, String>>()
    val communes = HashMap<String, LinkedHashSet<String>>()
    var sansNom = 0
    val references = HashSet<Long>()
    for (p in personnes) {
        references.add(p.pere); references.add(p.mere); references.add(p.conjoint)
        references.addAll(p.conjointsSupp); references.addAll(p.enfants)
    }
    var isolees = 0
    for (p in personnes) {
        if (p.nom.isBlank() && p.prenoms.isBlank()) sansNom++
        if (p.pere == 0L && p.mere == 0L && p.conjoint == 0L && p.conjointsSupp.isEmpty() && p.enfants.isEmpty() && !references.contains(p.id)) isolees++
        for (c in CHAMPS_NETTOYAGE) {
            val v = c.lire(p)
            if (v.isEmpty()) continue
            val n = espacesNormalises(v)
            if (n != v) props.add(PropositionNettoyage(p.id, c.libelle + " de " + p.titre(), v, n))
            if (c.date && !dateValide(n)) dates.add(Triple(p.id, c.libelle, n))
            if (c.lieu && n.isNotEmpty()) {
                val commune = communeDuLieu(n).trim()
                if (commune.isNotEmpty()) communes.getOrPut(sansAccents(commune).lowercase().replace(RX13, " ").trim()) { LinkedHashSet() }.add(commune)
            }
        }
    }
    val variantes = communes.values.filter { it.size > 1 }.map { VarianteLieu(it.toList()) }.sortedBy { it.formes.first() }
    return RapportNettoyage(props, doublonsPotentiels(personnes, gardes), dates, variantes, isolees, sansNom)
}

// Applique UNIQUEMENT les corrections d'espaces proposees ; renvoie le nombre de champs modifies.
fun appliquerNettoyage(personnes: List<Personne>, propositions: List<PropositionNettoyage>): Int {
    val parId = HashMap<Long, Personne>()
    for (p in personnes) parId[p.id] = p
    var n = 0
    for (c in CHAMPS_NETTOYAGE) {
        for (p in propositions.filter { it.libelle.startsWith(c.libelle + " de ") }) {
            val cible = parId[p.personneId] ?: continue
            val actuel = c.lire(cible)
            val propre = espacesNormalises(actuel)
            if (propre != actuel && actuel == p.avant) { c.ecrire(cible, propre); n++ }
        }
    }
    return n
}

private fun accordN(n: Int, singulier: String, pluriel: String): String = n.toString() + " " + (if (n <= 1) singulier else pluriel)

fun resumeNettoyage(r: RapportNettoyage): String {
    val sb = StringBuilder()
    sb.append("Corrections automatiques possibles : ").append(accordN(r.propositions.size, "champ avec espaces superflus", "champs avec espaces superflus")).append(".")
    sb.append(" \u00C0 examiner \u00E0 la main : ").append(r.nbAExaminer).append(" point").append(if (r.nbAExaminer > 1) "s" else "").append(".")
    return sb.toString()
}

private fun lignesExaminer(r: RapportNettoyage, personnes: List<Personne>): List<String> {
    val l = ArrayList<String>()
    if (r.doublons.isNotEmpty()) l.add("Doublons possibles : " + r.doublons.size + " (fusion guid\u00E9e dans la Synth\u00E8se)")
    if (r.datesInvalides.isNotEmpty()) {
        l.add("Dates non reconnues : " + r.datesInvalides.size)
        for (d in r.datesInvalides.take(10)) {
            val p = personnes.firstOrNull { it.id == d.first }
            l.add("   " + (p?.titre() ?: "?") + " \u2013 " + d.second + " : \u00AB " + d.third + " \u00BB")
        }
    }
    if (r.variantesLieux.isNotEmpty()) {
        l.add("Communes \u00E9crites de plusieurs fa\u00E7ons : " + r.variantesLieux.size)
        for (v in r.variantesLieux.take(10)) l.add("   " + v.formes.joinToString(" / "))
    }
    if (r.isolees > 0) l.add("Fiches sans aucun lien familial : " + r.isolees)
    if (r.sansNom > 0) l.add("Fiches sans nom ni pr\u00E9nom : " + r.sansNom)
    return l
}

@Composable
fun DialogueNettoyage(personnes: List<Personne>, gardes: Set<String>, onAppliquer: () -> Unit, onFermer: () -> Unit) {
    val rapport by produceState<RapportNettoyage?>(null, personnes.size) {
        value = withContext(Dispatchers.Default) { analyserNettoyage(personnes, gardes) }
    }
    var resultat by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = { onFermer() },
        title = { Text("Nettoyage de la base") },
        text = {
            Column(Modifier.heightIn(max = 440.dp).verticalScroll(rememberScrollState())) {
                val r = rapport
                if (r == null) {
                    Text("Analyse en cours\u2026")
                } else if (resultat.isNotEmpty()) {
                    Text(resultat)
                } else {
                    Text("Aper\u00E7u : rien n'est modifi\u00E9 avant l'application des corrections.", style = MaterialTheme.typography.bodySmall)
                    Text(resumeNettoyage(r), modifier = Modifier.padding(top = 8.dp))
                    if (r.propositions.isNotEmpty()) {
                        Text("Corrections automatiques (espaces)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 12.dp))
                        for (p in r.propositions.take(20)) {
                            Text(p.libelle + " : \u00AB " + p.avant + " \u00BB \u2192 \u00AB " + p.apres + " \u00BB", style = MaterialTheme.typography.bodySmall)
                        }
                        if (r.propositions.size > 20) Text("\u2026 et " + (r.propositions.size - 20) + " autres.", style = MaterialTheme.typography.bodySmall)
                    }
                    val examiner = lignesExaminer(r, personnes)
                    if (examiner.isNotEmpty()) {
                        Text("\u00C0 examiner \u00E0 la main (jamais modifi\u00E9 par le nettoyage)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 12.dp))
                        for (t in examiner) Text(t, style = MaterialTheme.typography.bodySmall)
                    }
                    if (r.propositions.isEmpty() && examiner.isEmpty()) Text("Rien \u00E0 nettoyer.", modifier = Modifier.padding(top = 8.dp))
                }
            }
        },
        confirmButton = {
            val r = rapport
            if (r != null && resultat.isEmpty() && r.propositions.isNotEmpty()) {
                TextButton(onClick = {
                    val n = appliquerNettoyage(personnes, r.propositions)
                    onAppliquer()
                    resultat = accordN(n, "champ corrig\u00E9", "champs corrig\u00E9s") + ". Les points \u00E0 examiner restent \u00E0 traiter \u00E0 la main."
                }) { Text("Appliquer les corrections") }
            } else {
                TextButton(onClick = { onFermer() }) { Text("Fermer") }
            }
        },
        dismissButton = {
            val r = rapport
            if (r != null && resultat.isEmpty() && r.propositions.isNotEmpty()) TextButton(onClick = { onFermer() }) { Text("Annuler") }
        }
    )
}
