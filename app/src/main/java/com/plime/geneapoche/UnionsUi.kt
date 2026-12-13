package com.plime.geneapoche

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.189 : l'ancien bloc « Unions » est fondu dans la carte « Conjoint(s) » : une seule ligne par
// conjoint (toucher = ouvrir sa fiche), avec le resume de l'union dessous et un editeur replie.
fun resumeUnion(u: UnionResolue): String {
    val mariage = listOf(dateAffichee(u.date), u.lieu).filter { it.isNotBlank() }.joinToString(", ")
    val fin = when (u.fin) {
        "divorce" -> "divorce" + (if (u.dateFin.isNotBlank()) " " + dateAffichee(u.dateFin) else "")
        "annulation" -> "annulation" + (if (u.dateFin.isNotBlank()) " " + dateAffichee(u.dateFin) else "")
        else -> ""
    }
    return listOf(if (mariage.isNotBlank()) "Mariage : " + mariage else "", fin).filter { it.isNotBlank() }.joinToString(" \u00B7 ")
}

// Editeur d'UNE union (date, lieu, fin). Le mariage de l'union principale se modifie dans le bloc Mariage.
@Composable
fun EditeurUnion(p: Personne, u: UnionResolue, onEnregistrer: () -> Unit) {
    val id = u.conjoint.id
    var date by remember(p.id, id) { mutableStateOf(if (u.principale) "" else u.date) }
    var lieu by remember(p.id, id) { mutableStateOf(if (u.principale) "" else u.lieu) }
    var fin by remember(p.id, id) { mutableStateOf(u.fin) }
    var dateFin by remember(p.id, id) { mutableStateOf(u.dateFin) }
    Column(Modifier.fillMaxWidth().padding(bottom = 6.dp)) {
        if (u.principale) {
            Text(
                "Le mariage se modifie dans le bloc Mariage.",
                style = MaterialTheme.typography.bodySmall
            )
        } else {
            OutlinedTextField(
                value = date, onValueChange = { date = it }, singleLine = true,
                label = { Text("Date du mariage (jj/mm/aaaa)") }, modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = lieu, onValueChange = { lieu = it }, singleLine = true,
                label = { Text("Lieu du mariage") }, modifier = Modifier.fillMaxWidth()
            )
        }
        Row(Modifier.padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            FilterChip(selected = fin == "", onClick = { fin = "" }, label = { Text("En cours / d\u00E9c\u00E8s") })
            FilterChip(selected = fin == "divorce", onClick = { fin = "divorce" }, label = { Text("Divorce") })
            FilterChip(selected = fin == "annulation", onClick = { fin = "annulation" }, label = { Text("Annulation") })
        }
        if (fin != "") {
            OutlinedTextField(
                value = dateFin, onValueChange = { dateFin = it }, singleLine = true,
                label = { Text("Date (jj/mm/aaaa)") }, modifier = Modifier.fillMaxWidth()
            )
        }
        TextButton(onClick = {
            val infos = p.infoUnion(id, true)!!
            if (!u.principale) { infos.date = dateGreg(date.trim()); infos.lieu = lieu.trim() }
            infos.fin = fin
            infos.dateFin = if (fin == "") "" else dateGreg(dateFin.trim())
            onEnregistrer()
        }, modifier = Modifier.heightIn(min = 48.dp)) { Text("Enregistrer l'union", fontSize = 12.sp) }
    }
}
