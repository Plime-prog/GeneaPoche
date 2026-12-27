package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.207 : onglet « Manques » de la fiche : tout ce qui manque, par rubrique. Calcul pur, local, a l'affichage.

class SectionManques(val titre: String, val elements: List<String>)

fun sectionsManques(p: Personne, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>): List<SectionManques> {
    val res = ArrayList<SectionManques>()
    fun ajouter(titre: String, l: List<String>) { if (l.isNotEmpty()) res.add(SectionManques(titre, l)) }
    fun date(d: String, nom: String): String? = when {
        d.isBlank() -> "Date de $nom"
        !dateComplete(d) -> "Date de $nom incomplète (« $d »)"
        else -> null
    }
    fun lieu(l: String, dept: String, nom: String): String? = when {
        l.isBlank() -> "Lieu de $nom"
        !lieuComplet(l, dept) -> "Lieu de $nom à préciser (commune avec son code)"
        else -> null
    }
    val adulte = !vivantMoinsDe30(p)

    ajouter("Identité", listOfNotNull(
        if (p.nom.isBlank()) "Nom" else null,
        if (p.prenoms.isBlank()) "Prénoms" else null,
        if (p.sexe.isBlank()) "Sexe" else null
    ))
    ajouter("Naissance", listOfNotNull(date(p.dateNaissance, "naissance"), lieu(p.lieuNaissance, p.deptNaissance, "naissance")))
    ajouter("Filiation", listOfNotNull(
        if (p.pere == 0L) "Père" else null,
        if (p.mere == 0L) "Mère" else null
    ))
    val unions = p.conjoint != 0L || p.conjointsSupp.isNotEmpty()
    if (unions) ajouter("Union", listOfNotNull(date(p.dateMariage, "mariage"), lieu(p.lieuMariage, p.deptMariage, "mariage")))
    else if (adulte && !p.sansAlliance) ajouter("Union", listOf("Conjoint (ou « Sans alliance » si la personne n'a pas été mariée)"))
    val enfants = p.enfants.mapNotNull { id -> personneParId(personnes, id) }
    val enfantsSansNaissance = enfants.filter { it.dateNaissance.isBlank() }.map { "Naissance de " + it.prenoms.trim().ifEmpty { it.nom } }
    if (enfants.isEmpty() && adulte && !p.sansPosterite && unions) ajouter("Enfants", listOf("Enfants (ou « Sans postérité » si la personne n'en a pas eu)"))
    ajouter("Enfants", enfantsSansNaissance)
    if (decesAffichable(p)) ajouter("Décès", listOfNotNull(date(p.dateDeces, "décès"), lieu(p.lieuDeces, p.deptDeces, "décès")))
    ajouter("Profession", if (p.profession.isBlank() && adulte) listOf("Profession") else emptyList())
    val cites = citationsDe(citations, p.id)
    ajouter("Sources", if (cites.isEmpty()) listOf("Aucune source rattachée à cette personne") else emptyList())
    // v0.211 : l'acte de naissance est rattache des qu'il est coche « enregistre », qu'une citation vise la naissance
    // ou que la source citee est de type « naissance » (avant : seul le type de la source comptait).
    if (cites.isNotEmpty() && p.dateNaissance.isNotBlank() && !p.enregistreN &&
        cites.none { c -> c.cible == "N" || sourceParId(sources, c.sourceId)?.type == "naissance" }) {
        ajouter("Sources", listOf("Acte de naissance non rattaché"))
    }
    // Rubriques regroupees : un seul bloc « Sources ».
    val fusion = LinkedHashMap<String, MutableList<String>>()
    res.forEach { fusion.getOrPut(it.titre) { ArrayList() }.addAll(it.elements) }
    return fusion.map { SectionManques(it.key, it.value) }
}

fun nombreManques(sections: List<SectionManques>): Int = sections.sumOf { it.elements.size }

@Composable
fun OngletManques(p: Personne, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>) {
    val sections = sectionsManques(p, personnes, sources, citations)
    val (n, total) = indicateurPersonne(p)
    val pourcent = if (total == 0) 100 else (n * 100) / total
    var deplie by rememberMemo("manques_" + p.id, false)
    Column(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        // v0.215 : « À compléter » est fondu dans la Synthèse : un seul bloc replié, sans titre ni barre en double.
        Row(Modifier.fillMaxWidth().clickable { deplie = !deplie }.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Text((if (deplie) "▾ " else "▸ ") + "Compléments à saisir (" + nombreManques(sections) + ") · $pourcent % renseigné", Modifier.weight(1f),
                fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
        }
        if (!deplie) return@Column
        if (sections.isEmpty()) {
            Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow), border = BorderStroke(1.dp, CouleurBordVert)) {
                Text("✔ Rien ne manque sur cette fiche.", Modifier.padding(14.dp), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
        sections.forEach { s ->
            Card(
                Modifier.fillMaxWidth().padding(vertical = 3.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, CouleurBordVert)
            ) {
                Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(s.titre, Modifier.weight(1f), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(s.elements.size.toString(), fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold,
                            modifier = Modifier.background(CouleurRouge, RoundedCornerShape(12.dp)).padding(horizontal = 8.dp, vertical = 1.dp))
                    }
                    s.elements.forEach { e ->
                        Row(Modifier.padding(top = 3.dp), verticalAlignment = Alignment.Top) {
                            Text("○ ", color = CouleurRouge, fontSize = 13.sp)
                            Text(e, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}
