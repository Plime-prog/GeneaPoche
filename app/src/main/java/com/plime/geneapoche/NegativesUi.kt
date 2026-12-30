package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.199 : registre des recherches negatives (Journal > Recherches > Négatives).

// Valeurs proposees d'emblee dans le dialogue (depuis une recherche du journal).
data class PreRemplissageNegatif(
    val commune: String = "",
    val debut: String = "",
    val fin: String = "",
    val type: String = TYPE_TOUS_ACTES,
    val personneId: Long = 0L
)

@Composable
fun DialogueNegative(
    modele: ModeleNegatives,
    initial: PreRemplissageNegatif,
    onFermer: () -> Unit
) {
    var commune by remember { mutableStateOf(initial.commune) }
    var debut by remember { mutableStateOf(initial.debut) }
    var fin by remember { mutableStateOf(initial.fin) }
    var type by remember { mutableStateOf(initial.type) }
    var registre by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var erreur by remember { mutableStateOf("") }
    val ctxN = androidx.compose.ui.platform.LocalContext.current
    var baseOk by remember { mutableStateOf(BaseCommunes.pret()) }
    androidx.compose.runtime.LaunchedEffect(Unit) { BaseCommunes.charger(ctxN); baseOk = true }
    val sugg = remember(commune, baseOk) { if (baseOk) BaseCommunes.suggestions(partieSaisie(commune), 6) else emptyList() }
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text("Recherche sans r\u00E9sultat") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    "Noter ce qui a \u00E9t\u00E9 consult\u00E9 sans rien trouver : le journal ne reproposera plus une recherche enti\u00E8rement couverte.",
                    fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(commune, { commune = it; erreur = "" }, label = { Text("Commune consult\u00E9e") }, singleLine = true, modifier = Modifier.fillMaxWidth(), visualTransformation = SansCodeInsee())
                // v0.213 : suggestions de la base des communes (toucher pour choisir).
                if (!lieuDejaChoisi(commune)) sugg.forEach { c ->
                    Text(
                        c.nom + " (" + BaseCommunes.nomDept(c.dept) + ")",
                        Modifier.fillMaxWidth().clickable { commune = c.nom + ", " + c.code + ", " + BaseCommunes.nomDept(c.dept); erreur = "" }.padding(vertical = 8.dp),
                        fontSize = 13.sp, color = MaterialTheme.colorScheme.primary
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(debut, { debut = it.take(4); erreur = "" }, label = { Text("De (ann\u00E9e)") }, singleLine = true, modifier = Modifier.weight(1f))
                    OutlinedTextField(fin, { fin = it.take(4); erreur = "" }, label = { Text("\u00C0 (ann\u00E9e)") }, singleLine = true, modifier = Modifier.weight(1f))
                }
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RegistreNegatif.TYPES.forEach { t ->
                        FilterChip(selected = type == t, onClick = { type = t; erreur = "" }, label = { Text(RegistreNegatif.nomType(t)) })
                    }
                }
                OutlinedTextField(registre, { registre = it }, label = { Text("Registre consult\u00E9 (cote, s\u00E9rie, tables\u2026)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(note, { note = it }, label = { Text("Note") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                if (erreur.isNotEmpty()) Text(erreur, color = CouleurRouge, fontSize = 12.sp)
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val ec = RegistreNegatif.controleCommune(
                    commune, RegistreNegatif.segmentsCommune(commune).flatMap { sg -> BaseCommunes.suggestions(sg, 50).map { it.nom } },
                    modele.anciennes.map { it.ancien }, baseOk
                )
                val e = ec ?: modele.ajouter(commune, debut, fin, type, registre, initial.personneId, note)
                if (e == null) onFermer() else erreur = e
            }) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onFermer) { Text("Annuler") } }
    )
}

@Composable
fun EcranNegatives(modele: ModeleNegatives, personnes: List<Personne>) {
    var ajout by remember { mutableStateOf(false) }
    var aSupprimer by remember { mutableStateOf<RechercheNegative?>(null) }
    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp).verticalScroll(rememberScrollState())) {
        Text(
            "Recherches effectu\u00E9es sans r\u00E9sultat : commune, p\u00E9riode, type d'acte et registre. Le journal ne repropose pas une recherche enti\u00E8rement couverte (m\u00EAme commune, m\u00EAme type d'acte, p\u00E9riode incluse).",
            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(vertical = 8.dp)
        )
        Button(onClick = { ajout = true }, Modifier.fillMaxWidth()) { Text("Ajouter une recherche sans r\u00E9sultat") }
        if (modele.liste.isEmpty()) {
            Text("Aucune recherche n\u00E9gative enregistr\u00E9e.", fontSize = 13.sp, color = GrisManquant, modifier = Modifier.padding(vertical = 12.dp))
        }
        // v0.215 : moteur de recherche + liste GROUPEE par commune, chaque groupe depliable.
        var q by remember { mutableStateOf("") }
        val ouverts = remember { androidx.compose.runtime.mutableStateListOf<String>() }
        val detailles = remember { androidx.compose.runtime.mutableStateListOf<Long>() }
        if (modele.liste.isNotEmpty()) OutlinedTextField(
            q, { q = it }, label = { Text("Rechercher (commune, registre, note, personne)") }, singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        )
        val tq = RegistreNegatif.communeNormalisee(q).ifEmpty { q.trim().lowercase() }
        val filtrees = modele.liste.filter { n ->
            q.isBlank() || RegistreNegatif.communeNormalisee(n.commune).contains(tq) ||
                n.registre.contains(q.trim(), ignoreCase = true) || n.note.contains(q.trim(), ignoreCase = true) ||
                (n.personneId != 0L && personneParId(personnes, n.personneId)?.titre()?.contains(q.trim(), ignoreCase = true) == true)
        }
        if (modele.liste.isNotEmpty() && filtrees.isEmpty()) Text("Aucun r\u00E9sultat.", fontSize = 13.sp, color = GrisManquant, modifier = Modifier.padding(vertical = 8.dp))
        filtrees.groupBy { RegistreNegatif.communeNormalisee(it.commune) }.toSortedMap().forEach { (cle, groupe) ->
            val nomGroupe = groupe.first().commune.substringBefore(",").trim().ifEmpty { cle }
            val ouvert = q.isNotBlank() || cle in ouverts
            Row(
                Modifier.fillMaxWidth().padding(top = 8.dp).clickable { if (cle in ouverts) ouverts.remove(cle) else ouverts.add(cle) },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text((if (ouvert) "\u25BE " else "\u25B8 ") + nomGroupe, Modifier.weight(1f), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(groupe.size.toString(), fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold,
                    modifier = Modifier.background(CouleurVertFonce, RoundedCornerShape(12.dp)).padding(horizontal = 8.dp, vertical = 2.dp))
            }
            if (ouvert) groupe.sortedByDescending { it.date }.forEach { n ->
            Card(
                Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                val detail = n.id in detailles
                Column(Modifier.fillMaxWidth().clickable { if (detail) detailles.remove(n.id) else detailles.add(n.id) }.padding(12.dp)) {
                    // v0.216 : liste groupee = TITRE de la recherche seul ; toucher le titre deplie le detail.
                    Text((if (detail) "\u25BE " else "\u25B8 ") + RegistreNegatif.libelle(n), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    if (detail && n.registre.isNotBlank()) Text("Registre : " + n.registre, fontSize = 12.sp)
                    val pers = if (n.personneId != 0L) personneParId(personnes, n.personneId) else null
                    if (detail && pers != null) Text("Pour : " + pers.titre(), fontSize = 12.sp)
                    if (detail && n.note.isNotBlank()) Text(n.note, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (detail && n.date > 0L) Text("Enregistr\u00E9e le " + formaterDateHeure(n.date), fontSize = 11.sp, color = Color.Gray)
                    if (detail) TextButton(onClick = { aSupprimer = n }) { Text("Supprimer", fontSize = 12.sp) }
                }
            }
            }
        }
    }
    if (ajout) DialogueNegative(modele, PreRemplissageNegatif(), onFermer = { ajout = false })
    aSupprimer?.let { n ->
        AlertDialog(
            onDismissRequest = { aSupprimer = null },
            title = { Text("Supprimer cette recherche n\u00E9gative ?") },
            text = { Text(RegistreNegatif.libelle(n) + "\n\nLes recherches qu'elle couvrait pourront \u00EAtre repropos\u00E9es par le journal.") },
            confirmButton = { TextButton(onClick = { modele.supprimer(n.id); aSupprimer = null }) { Text("Supprimer") } },
            dismissButton = { TextButton(onClick = { aSupprimer = null }) { Text("Annuler") } }
        )
    }
}
