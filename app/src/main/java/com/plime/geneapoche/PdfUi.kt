package com.plime.geneapoche

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// v0.158 : outil « PDF » : fiche individuelle, arbre, petit livre de famille.
// Tout est genere sur le telephone ; le fichier est ecrit la ou l'utilisateur le choisit.
@Composable
fun OutilPdf(personnes: List<Personne>, onPicker: (Boolean) -> Unit = {}) {
    val ctx = LocalContext.current
    val portee = rememberCoroutineScope()
    var recherche by remember { mutableStateOf("") }
    var choisiId by remember { mutableStateOf(0L) }
    var generations by remember { mutableStateOf(5) }
    var masquer by remember { mutableStateOf(true) }
    var genre by remember { mutableStateOf(0) }
    var message by remember { mutableStateOf("") }
    val centre = personneParId(personnes, choisiId)
        ?: personnes.firstOrNull { it.sosa.trim() == "1" } ?: personnes.firstOrNull()

    val lanceur = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/pdf")) { uri ->
        onPicker(false)
        if (uri != null && centre != null) {
            message = "G\u00E9n\u00E9ration du PDF\u2026"
            portee.launch {
                val resultat = withContext(Dispatchers.Default) {
                    try {
                        val octets = when (genre) {
                            0 -> pdfFiche(centre, personnes, masquer)
                            1 -> pdfArbre(centre, personnes, generations, masquer)
                            else -> pdfLivre(centre, personnes, generations, masquer)
                        }
                        FichierExport.ecrire(ctx, uri, octets) ?: ("PDF enregistr\u00E9 (" + tailleLisible(octets.size.toLong()) + ").")
                    } catch (e: Exception) {
                        "PDF non cr\u00E9\u00E9 : " + (e.message ?: "erreur")
                    }
                }
                message = resultat
            }
        }
    }
    fun lancer(g: Int, nom: String) {
        genre = g
        message = ""
        onPicker(true)
        lanceur.launch(nom)
    }

    Column(Modifier.fillMaxWidth().padding(top = 4.dp)) {
        Text("Sortie PDF (sans r\u00E9seau)", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Text(
            "Le PDF est cr\u00E9\u00E9 sur ce t\u00E9l\u00E9phone, puis enregistr\u00E9 \u00E0 l'emplacement choisi ; il se transmet ensuite comme n'importe quel fichier.",
            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text("Personne centrale : " + (centre?.titre() ?: "aucune"), Modifier.padding(top = 12.dp), fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = recherche, onValueChange = { recherche = it }, singleLine = true,
            label = { Text("Chercher une autre personne") }, modifier = Modifier.fillMaxWidth()
        )
        if (recherche.isNotBlank()) {
            personnes.filter { contientSansAccents(it.nom + " " + it.prenoms, recherche.trim()) }.take(6).forEach { q ->
                Text(
                    q.titre() + (if (q.numeroBrut().isNotEmpty()) " (" + q.numeroBrut() + ")" else ""),
                    Modifier.fillMaxWidth().heightIn(min = 48.dp).clickable { choisiId = q.id; recherche = "" }.padding(vertical = 12.dp, horizontal = 4.dp)
                )
            }
        }
        Text("G\u00E9n\u00E9rations (arbre et livre)", Modifier.padding(top = 12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(4, 5, 6).forEach { n ->
                FilterChip(selected = generations == n, onClick = { generations = n }, label = { Text(n.toString()) })
            }
        }
        Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = masquer, onCheckedChange = { masquer = it })
            Text("Masquer les personnes vivantes (recommand\u00E9)")
        }
        val nomFichier = (centre?.nom?.trim()?.ifEmpty { "personne" } ?: "personne").replace(Regex("[^A-Za-z0-9]+"), "_")
        Button(onClick = { lancer(0, "fiche_" + nomFichier + ".pdf") }, enabled = centre != null, modifier = Modifier.fillMaxWidth().padding(top = 12.dp).heightIn(min = 48.dp)) {
            Text("Fiche individuelle")
        }
        Button(onClick = { lancer(1, "arbre_" + nomFichier + ".pdf") }, enabled = centre != null, modifier = Modifier.fillMaxWidth().padding(top = 8.dp).heightIn(min = 48.dp)) {
            Text("Arbre sur " + generations + " g\u00E9n\u00E9rations")
        }
        Button(onClick = { lancer(2, "livre_" + nomFichier + ".pdf") }, enabled = centre != null, modifier = Modifier.fillMaxWidth().padding(top = 8.dp).heightIn(min = 48.dp)) {
            Text("Petit livre de famille (r\u00E9cits)")
        }
        if (message.isNotEmpty()) Text(message, Modifier.padding(top = 12.dp), color = MaterialTheme.colorScheme.primary)
    }
}
