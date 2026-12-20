package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.205 : Outils > Archives. Grille de tous les departements ; chacun peut recevoir un lien.
// Le lien est un simple TEXTE : l'application n'ouvre jamais de lien et n'a aucun acces au reseau.
// Les liens sont gardes dans le fichier chiffre du registre des recherches negatives (donc dans la sauvegarde .gpbak).

// Departements classes par code (numerique) ; la cle enregistree est le code en texte.
fun departementsArchives(): List<Pair<String, String>> = NomsDepartements.entries.map { it.key.toString() to it.value }

@Composable
fun OutilArchives() {
    val modele = LocalModeleNegatives.current
    var choisi by remember { mutableStateOf<Pair<String, String>?>(null) }
    Column(Modifier.fillMaxWidth()) {
        Text("Archives départementales", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(
            "Touchez un département pour y noter le lien de ses archives (texte simple, jamais ouvert). " +
                "Cadre vert : un lien est enregistré.",
            fontSize = 12.sp, color = GrisManquant, modifier = Modifier.padding(bottom = 6.dp)
        )
        if (modele == null) {
            Text("Les liens sont disponibles une fois l'application déverrouillée.", color = GrisManquant)
            return
        }
        departementsArchives().chunked(3).forEach { ligne ->
            Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                ligne.forEach { d ->
                    val lien = modele.archives[d.first].orEmpty()
                    Box(
                        Modifier.weight(1f).heightIn(min = 44.dp)
                            .border(BorderStroke(if (lien.isNotEmpty()) 2.dp else 1.dp, if (lien.isNotEmpty()) CouleurVertFonce else CouleurGrisBord))
                            .clickable { choisi = d }.padding(4.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Column {
                            Text(d.first + (if (lien.isNotEmpty()) " ✔" else ""), fontWeight = FontWeight.Bold, fontSize = 11.sp, color = CouleurVertFonce)
                            Text(d.second, fontSize = 11.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
                repeat(3 - ligne.size) { Box(Modifier.weight(1f)) {} }
            }
        }
    }
    choisi?.let { d ->
        var texte by remember(d.first) { mutableStateOf(modele?.archives?.get(d.first).orEmpty()) }
        AlertDialog(
            onDismissRequest = { choisi = null },
            title = { Text(d.first + " – " + d.second) },
            text = {
                OutlinedTextField(
                    value = texte, onValueChange = { texte = it },
                    label = { Text("Lien des archives") },
                    modifier = Modifier.fillMaxWidth(), minLines = 2
                )
            },
            confirmButton = { TextButton(onClick = { modele?.definirArchive(d.first, texte); choisi = null }) { Text("Enregistrer") } },
            dismissButton = {
                Row {
                    if (modele?.archives?.containsKey(d.first) == true) TextButton(onClick = { modele?.definirArchive(d.first, ""); choisi = null }) { Text("Effacer") }
                    TextButton(onClick = { choisi = null }) { Text("Annuler") }
                }
            }
        )
    }
}
