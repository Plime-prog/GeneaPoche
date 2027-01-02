package com.plime.geneapoche

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// v0.224 : COMPARATEUR GEDCOM avant import. Pur et sans effet : il ne modifie ni la base ni le fichier. Il applique la meme
// regle de reconnaissance que la fusion (meme nom, memes prenoms, annees de naissance compatibles) et annonce, AVANT que
// l'utilisateur choisisse Fusionner ou Remplacer, ce qui est nouveau, deja present, complete ou en conflit.
// Regle de fusion rappelee : en cas de conflit la valeur de la BASE est conservee ; seuls les champs vides sont completes.

enum class StatutComparaison { NOUVELLE, IDENTIQUE, COMPLETEE, CONFLIT, A_VERIFIER }

class DifferenceChamp(val libelle: String, val base: String, val fichier: String)

class PersonneComparee(
    val fichier: Personne,
    val base: Personne?,
    val statut: StatutComparaison,
    val differences: List<DifferenceChamp>,
    val completees: List<String>,
    val raisons: List<String> = emptyList()
)

class RapportComparaison(
    val lignes: List<PersonneComparee>,
    val liensNouveaux: Int,
    val nbSources: Int,
    val nbCitations: Int
) {
    fun nombre(s: StatutComparaison): Int = lignes.count { it.statut == s }
}

internal fun anneesCompatibles(d1: String, d2: String): Boolean {
    val a1 = anneeDe(d1)
    val a2 = anneeDe(d2)
    return a1 == null || a2 == null || a1 == a2
}

private fun champsComparables(p: Personne): List<Pair<String, String>> = listOf(
    "Sexe" to p.sexe,
    "Naissance, date" to p.dateNaissance, "Naissance, lieu" to p.lieuNaissance,
    "Bapt\u00EAme, date" to p.dateBapteme, "Bapt\u00EAme, lieu" to p.lieuBapteme,
    "Mariage, date" to p.dateMariage, "Mariage, lieu" to p.lieuMariage,
    "D\u00E9c\u00E8s, date" to p.dateDeces, "D\u00E9c\u00E8s, lieu" to p.lieuDeces,
    "S\u00E9pulture, date" to p.dateSepulture, "S\u00E9pulture, lieu" to p.lieuSepulture,
    "Profession" to p.profession
)

private fun valeurComparable(libelle: String, v: String): String {
    val t = v.trim()
    return when {
        libelle == "Sexe" -> t.uppercase()
        libelle.endsWith(", lieu") -> sansAccents(communeDuLieu(t)).lowercase().trim()
        libelle == "Profession" -> sansAccents(t).lowercase()
        else -> t
    }
}

fun comparerGedcom(personnes: List<Personne>, importees: List<Personne>, nbSources: Int = 0, nbCitations: Int = 0): RapportComparaison {
    // v0.253 : meme moteur que la fusion (RapprochementGedcom.kt) : l'apercu annonce exactement ce que la fusion fera.
    val rapprochement = rapprocher(personnes, importees)
    val lignes = ArrayList<PersonneComparee>()
    var liens = 0
    for (imp in importees) {
        val inc = rapprochement.incertaines[imp.id]
        if (inc != null) {
            lignes.add(PersonneComparee(imp, inc.base, StatutComparaison.A_VERIFIER, emptyList(), emptyList(), inc.raisons))
            continue
        }
        val q = rapprochement.sures[imp.id]?.base
        if (q == null) {
            lignes.add(PersonneComparee(imp, null, StatutComparaison.NOUVELLE, emptyList(), emptyList()))
            continue
        }
        val diffs = ArrayList<DifferenceChamp>()
        val completees = ArrayList<String>()
        val cb = champsComparables(q)
        val cf = champsComparables(imp)
        for (i in cb.indices) {
            val libelle = cb[i].first
            val b = cb[i].second
            val f = cf[i].second
            if (f.isBlank()) continue
            if (b.isBlank()) { completees.add(libelle); continue }
            val different = if (libelle.endsWith(", date")) !datesCompatibles(b, f) else valeurComparable(libelle, b) != valeurComparable(libelle, f)
            if (different) diffs.add(DifferenceChamp(libelle, b.trim(), f.trim()))
        }
        if (q.pere == 0L && imp.pere != 0L) liens++
        if (q.mere == 0L && imp.mere != 0L) liens++
        if (q.conjoint == 0L && imp.conjoint != 0L) liens++
        val statut = when {
            diffs.isNotEmpty() -> StatutComparaison.CONFLIT
            completees.isNotEmpty() -> StatutComparaison.COMPLETEE
            else -> StatutComparaison.IDENTIQUE
        }
        lignes.add(PersonneComparee(imp, q, statut, diffs, completees))
    }
    val ordre = mapOf(StatutComparaison.CONFLIT to 0, StatutComparaison.A_VERIFIER to 1, StatutComparaison.COMPLETEE to 2, StatutComparaison.IDENTIQUE to 3, StatutComparaison.NOUVELLE to 4)
    return RapportComparaison(lignes.sortedBy { ordre[it.statut] ?: 9 }, liens, nbSources, nbCitations)
}

private fun accord(n: Int, singulier: String, pluriel: String): String = n.toString() + " " + (if (n <= 1) singulier else pluriel)

// Phrase de synthese affichee dans la confirmation d'import.
fun resumeComparaison(r: RapportComparaison): String {
    val nouvelles = r.nombre(StatutComparaison.NOUVELLE)
    val identiques = r.nombre(StatutComparaison.IDENTIQUE)
    val completees = r.nombre(StatutComparaison.COMPLETEE)
    val conflits = r.nombre(StatutComparaison.CONFLIT)
    val presentes = identiques + completees + conflits
    val averifier = r.nombre(StatutComparaison.A_VERIFIER)
    val sb = StringBuilder("Comparaison avec la base : ")
    sb.append(accord(nouvelles, "personne nouvelle", "personnes nouvelles")).append(" ; ")
    sb.append(accord(presentes, "personne d\u00E9j\u00E0 pr\u00E9sente", "personnes d\u00E9j\u00E0 pr\u00E9sentes"))
    sb.append(" (").append(accord(identiques, "identique", "identiques")).append(", ")
        .append(accord(completees, "compl\u00E9t\u00E9e", "compl\u00E9t\u00E9es")).append(", ")
        .append(accord(conflits, "en conflit", "en conflit")).append(").")
    if (averifier > 0) sb.append(" ").append(accord(averifier, "homonyme possible non fusionn\u00E9", "homonymes possibles non fusionn\u00E9s")).append(" (ajout\u00E9(s) comme fiches distinctes, \u00E0 v\u00E9rifier).")
    if (r.liensNouveaux > 0) sb.append(" ").append(accord(r.liensNouveaux, "lien familial nouveau", "liens familiaux nouveaux")).append(" pour des personnes d\u00E9j\u00E0 pr\u00E9sentes.")
    if (r.nbSources > 0 || r.nbCitations > 0) sb.append(" Le fichier contient ").append(accord(r.nbSources, "source", "sources")).append(" et ").append(accord(r.nbCitations, "citation", "citations")).append(".")
    if (conflits > 0) sb.append(" En cas de conflit, la fusion conserve la valeur de la base et garde celle du fichier dans la note de la fiche.")
    return sb.toString()
}

@Composable
fun DialogueDetailComparaison(rapport: RapportComparaison, onFermer: () -> Unit) {
    AlertDialog(
        onDismissRequest = { onFermer() },
        title = { Text("D\u00E9tail de la comparaison") },
        text = {
            Column(Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState())) {
                val vues = rapport.lignes.take(150)
                var dernier: StatutComparaison? = null
                for (l in vues) {
                    if (l.statut != dernier) {
                        dernier = l.statut
                        val titre = when (l.statut) {
                            StatutComparaison.CONFLIT -> "En conflit (" + rapport.nombre(l.statut) + ")"
                            StatutComparaison.COMPLETEE -> "Compl\u00E9t\u00E9es par le fichier (" + rapport.nombre(l.statut) + ")"
                            StatutComparaison.IDENTIQUE -> "Identiques (" + rapport.nombre(l.statut) + ")"
                            StatutComparaison.A_VERIFIER -> "Homonymes possibles, non fusionn\u00E9s (" + rapport.nombre(l.statut) + ")"
                            StatutComparaison.NOUVELLE -> "Nouvelles (" + rapport.nombre(l.statut) + ")"
                        }
                        Text(titre, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 8.dp))
                    }
                    Text(l.fichier.titre(), style = MaterialTheme.typography.bodyMedium, modifier = Modifier.fillMaxWidth())
                    for (d in l.differences.take(4)) {
                        Text("   " + d.libelle + " : base \u00AB " + d.base + " \u00BB, fichier \u00AB " + d.fichier + " \u00BB", style = MaterialTheme.typography.bodySmall)
                    }
                    if (l.statut == StatutComparaison.A_VERIFIER) {
                        Text("   proche de " + (l.base?.titre() ?: "") + " : " + l.raisons.take(3).joinToString(", "), style = MaterialTheme.typography.bodySmall)
                    }
                    if (l.statut == StatutComparaison.COMPLETEE) {
                        Text("   apporte : " + l.completees.take(6).joinToString(", "), style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (rapport.lignes.size > vues.size) {
                    Text("\u2026 et " + (rapport.lignes.size - vues.size) + " autres personnes.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 8.dp))
                }
            }
        },
        confirmButton = { TextButton(onClick = { onFermer() }) { Text("Fermer") } }
    )
}
