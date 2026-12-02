package com.plime.geneapoche

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
    val types = listOf(
        "N" to "Naissance", "M" to "Mariage", "D" to "Décès",
        "S" to "Sépulture", "B" to "Baptême", "E" to "Autre"
    )
    val candidats = if (recherche.trim().length < 2) emptyList()
        else personnes.filter { p ->
            (p.prenoms + " " + p.nom).contains(recherche.trim(), ignoreCase = true)
        }.take(3)
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text("Acte rapide", fontWeight = FontWeight.Bold) },
        text = {
            Column {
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
                }
                Spacer(Modifier.height(4.dp))
                OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date (jj/mm/aaaa)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = lieu, onValueChange = { lieu = it }, label = { Text("Lieu (facultatif)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val p = cible ?: return@TextButton
                    val lib = when (type) {
                        "N" -> "Acte de naissance vu (à compléter)"
                        "M" -> "Acte de mariage vu (à compléter)"
                        "D" -> "Acte de décès vu (à compléter)"
                        "S" -> "Acte de sépulture vu (à compléter)"
                        "B" -> "Acte de baptême vu (à compléter)"
                        else -> "Acte vu (à compléter)"
                    }
                    onEnregistrer(ActeSaisie(type = "E", personneId = p.id, intitule = lib, date = date.trim(), commune = lieu.trim()))
                    onFermer()
                },
                enabled = cible != null
            ) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onFermer) { Text("Annuler") } }
    )
}
