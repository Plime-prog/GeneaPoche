package com.plime.geneapoche

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.175 : saisie rapide « contre la lassitude » : un acte minimal
// (type + personne + date + lieu) est enregistré en quelques secondes
// comme événement libre (type "E", chronologie de la personne), avec
// l'intitulé "à compléter". Aucun champ obligatoire de plus : la
// personne choisit le type, tape quelques lettres, choisit la fiche,
// tape la date, Enregistrer. L'acte définitif reste à saisir plus
// tard dans la fiche (aucun acte n'est stocké dans l'application,
// chantier 12.0). Réutilise enregistrerActe sans aucune modification.
@Composable
fun DialogueActeRapide(
    personnes: List<Personne>,
    onEnregistrer: (ActeSaisie) -> Unit,
    onFermer: () -> Unit
) {
    var type by remember { mutableStateOf("N") }
    var recherche by remember { mutableStateOf("") }
    var cible by remember { mutableStateOf<Personne?>(null) }
    var date by remember { mutableStateOf("") }
    var lieu by remember { mutableStateOf("") }
    var dept by remember { mutableStateOf("") }
    val types = listOf(
        "N" to "Naissance", "M" to "Mariage", "D" to "Décès",
        "S" to "Sépulture", "B" to "Baptême", "E" to "Autre"
    )
    val candidats = remember(recherche, cible) {
        if (cible != null) emptyList() else candidatsActeRapide(personnes, recherche)
    }
    // Pré-remplissage : la date et le lieu déjà présents dans la fiche (jamais écrasés si vous avez tapé autre chose).
    var preDate by remember { mutableStateOf("") }
    var preLieu by remember { mutableStateOf("") }
    LaunchedEffect(cible, type) {
        val e = cible?.let { dejaSaisi(it, type) }
        val nd = e?.first ?: ""
        val nl = e?.second ?: ""
        if (date.isBlank() || date == preDate) date = nd
        if (lieu.isBlank() || lieu == preLieu) lieu = nl
        dept = cible?.let { deptDejaSaisi(it, type) } ?: ""
        preDate = nd
        preLieu = nl
    }
    val diag = cible?.let { diagnosticActeRapide(it, type, date, lieu) }
    val lieuInvalide = communeAVerifier(lieu)
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text("Acte rapide", fontWeight = FontWeight.Bold) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    "Acte vu, à compléter plus tard dans la fiche",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    types.forEach { (c, l) ->
                        FilterChip(selected = type == c, onClick = { type = c }, label = { Text(l, fontSize = 12.sp, maxLines = 1) })
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = recherche,
                    onValueChange = { recherche = it; cible = null },
                    label = { Text("Personne concernée") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                val c = cible
                if (c != null) {
                    Text("Choisie : " + libelleUnique(c), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                } else {
                    candidats.forEach { p ->
                        TextButton(onClick = { cible = p; recherche = (p.prenoms + " " + p.nom).trim() }) {
                            Text(libelleUnique(p), fontSize = 13.sp, maxLines = 1)
                        }
                    }
                    if (recherche.isNotBlank() && candidats.isEmpty()) {
                        Text(
                            "Aucune personne de ce nom : choisissez une fiche existante.",
                            fontSize = 12.sp, color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date (jj/mm/aaaa)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Champ(
                    "Lieu (commune, facultatif)", lieu, { lieu = it },
                    erreur = lieuInvalide,
                    aide = if (lieuInvalide) "Choisissez une commune dans la liste" else "",
                    communes = true, onDept = { dept = it }
                )
                if (diag != null) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        diag.message, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                        color = if (diag.bloquant) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val p = cible ?: return@TextButton
                    val d = normaliserDate(date.trim())
                    // v0.178 : naissance, mariage, décès, sépulture, baptême = vrai acte (fiche, biographie, chronologie…).
                    if (type == "E") {
                        onEnregistrer(ActeSaisie(type = "E", personneId = p.id, intitule = intituleActeRapide(type), date = d, commune = lieu.trim(), dept = dept))
                    } else {
                        onEnregistrer(ActeSaisie(type = type, personneId = p.id, date = d, commune = lieu.trim(), dept = dept, rapide = true))
                    }
                    onFermer()
                },
                enabled = cible != null && (date.isNotBlank() || lieu.isNotBlank()) && !lieuInvalide && diag?.bloquant != true
            ) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onFermer) { Text("Annuler") } }
    )
}
