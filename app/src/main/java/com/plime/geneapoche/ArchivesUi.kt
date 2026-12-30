package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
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
        Text("Archives d\u00E9partementales", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(
            "Toucher un d\u00E9partement pour y noter le lien de ses archives (texte simple, jamais ouvert). " +
                "Cadre vert : un lien est enregistr\u00E9.",
            fontSize = 12.sp, color = GrisManquant, modifier = Modifier.padding(bottom = 8.dp)
        )
        if (modele == null) {
            Text("Les liens sont disponibles une fois l'application d\u00E9verrouill\u00E9e.", color = GrisManquant)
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
                            Text(d.first + (if (lien.isNotEmpty()) " \u2714" else ""), fontWeight = FontWeight.Bold, fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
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
            title = { Text(d.first + " \u2013 " + d.second) },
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

// v0.206 : Outils > Communes : conversion des anciennes communes vers la commune actuelle.
// Table de reference (entrees verifiees, source indiquee) + conversions de l'utilisateur (source obligatoire).
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OutilCommunes() {
    val modele = LocalModeleNegatives.current
    val ctx = androidx.compose.ui.platform.LocalContext.current
    androidx.compose.runtime.LaunchedEffect(Unit) { BaseCommunes.charger(ctx) }
    var ancien by remember { mutableStateOf("") }
    var actuelle by remember { mutableStateOf<Commune?>(null) }
    var recherche by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var source by remember { mutableStateOf("") }
    var erreur by remember { mutableStateOf("") }
    var edite by remember { mutableStateOf<ConversionCommune?>(null) }
    Column(Modifier.fillMaxWidth()) {
        Text("Anciennes communes", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(
            "Saisir une ancienne commune dans un lieu : sa commune actuelle est propos\u00E9e. " +
                "La table de r\u00E9f\u00E9rence ne contient que des fusions v\u00E9rifi\u00E9es (source indiqu\u00E9e) ; il est possible d'en ajouter avec leur source officielle " +
                "(INSEE, code officiel g\u00E9ographique, Journal officiel, archives d\u00E9partementales).",
            fontSize = 12.sp, color = GrisManquant, modifier = Modifier.padding(bottom = 8.dp)
        )
        val toutes = (modele?.anciennes?.toList().orEmpty()) + AnciennesCommunes.reference
        // v0.216 : classement ALPHABETIQUE des ANCIENNES communes, regroupees par lettre (groupes depliables) ;
        // appui long sur une conversion saisie par vous : modification.
        val groupes = remember(toutes.size, modele?.anciennes?.size) {
            toutes.groupBy { sansAccents(it.ancien).trim().take(1).uppercase().ifEmpty { "#" } }
                .toSortedMap()
                .mapValues { (_, l) -> l.sortedBy { sansAccents(it.ancien).lowercase() } }
        }
        var ouverts by remember { mutableStateOf(setOf<String>()) }
        Text(toutes.size.toString() + " ancienne(s) commune(s), de A \u00E0 Z", fontSize = 11.sp, color = GrisManquant)
        groupes.forEach { (titre, liste) ->
            val ouvert = titre in ouverts
            Text(
                (if (ouvert) "\u25BE " else "\u25B8 ") + titre + " : " + liste.size,
                Modifier.fillMaxWidth().clickable { ouverts = if (ouvert) ouverts - titre else ouverts + titre }.padding(vertical = 8.dp),
                fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary
            )
            if (ouvert) liste.forEach { c ->
                Column(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp).border(BorderStroke(1.dp, CouleurGrisBord))
                        .combinedClickable(onClick = {}, onLongClick = {
                            if (!c.deReference) {
                                edite = c; ancien = c.ancien; date = c.date; source = c.source; erreur = ""
                                actuelle = BaseCommunes.suggestions(c.code, 3).firstOrNull { it.code == c.code }
                                recherche = c.actuel
                            }
                        })
                        .padding(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(c.ancien + " \u2192 " + c.actuel, Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        if (!c.deReference && modele != null) TextButton(onClick = { modele.supprimerConversion(c) }) { Text("Supprimer", fontSize = 11.sp) }
                    }
                    if (c.date.isNotBlank()) Text(c.date, fontSize = 11.sp)
                    Text("Source : " + c.source + (if (!c.deReference) "  (appui long : modifier)" else ""), fontSize = 11.sp, color = GrisManquant)
                }
            }
        }
        Text(if (edite != null) "Modifier la conversion" else "Ajouter une conversion", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
        Champ("Ancienne commune", ancien, { ancien = it; erreur = "" })
        Champ("Commune actuelle", recherche, { recherche = it; actuelle = null; erreur = "" })
        if (actuelle == null) {
            BaseCommunes.suggestions(recherche, 5).forEach { s ->
                Text(
                    s.nom + " (" + BaseCommunes.nomDept(s.dept) + ")",
                    Modifier.fillMaxWidth().clickable { actuelle = s; recherche = s.nom }.padding(horizontal = 8.dp, vertical = 8.dp),
                    fontSize = 12.sp, color = MaterialTheme.colorScheme.primary
                )
            }
        }
        Champ("Date de la fusion", date, { date = it })
        Champ("Source officielle (obligatoire)", source, { source = it; erreur = "" })
        if (erreur.isNotEmpty()) Text(erreur, color = CouleurRouge, fontSize = 12.sp)
        TextButton(onClick = {
            val a = actuelle
            val m = modele
            if (m == null) { erreur = "Disponible une fois l'application d\u00E9verrouill\u00E9e." }
            else {
                val avant = edite
                if (avant != null) m.supprimerConversion(avant)
                val e = m.ajouterConversion(ConversionCommune(ancien.trim(), a?.nom.orEmpty(), a?.code.orEmpty(), date.trim(), source.trim()))
                if (e != null) { erreur = e; if (avant != null) m.ajouterConversion(avant) }
                else { ancien = ""; actuelle = null; recherche = ""; date = ""; source = ""; edite = null }
            }
        }) { Text("Enregistrer la conversion") }
    }
}
