package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.json.JSONArray
import org.json.JSONObject

// v0.209 : Journal > « En cours ». Deux sortes de blocs :
//  - les recherches dont le statut est « En cours » (leur statut et leur presence ici sont une seule et meme chose) ;
//  - des blocs de saisie LIBRES (texte + une ou plusieurs personnes existantes, dont le nom ouvre la fiche).
// Les blocs libres sont conserves dans le fichier chiffre du registre (cle `encours`), donc dans le .gpbak.

class BlocEnCours(val id: Long, val texte: String, val personnes: List<Long>, val titre: String = "")

object BlocsEnCours {
    fun versJson(l: Collection<BlocEnCours>): JSONArray {
        val a = JSONArray()
        l.forEach { b ->
            val p = JSONArray(); b.personnes.forEach { p.put(it) }
            a.put(JSONObject().put("id", b.id).put("texte", b.texte).put("personnes", p).put("titre", b.titre))
        }
        return a
    }

    fun depuisJson(a: JSONArray?): List<BlocEnCours> {
        if (a == null) return emptyList()
        val res = ArrayList<BlocEnCours>()
        for (i in 0 until a.length()) {
            val o = a.optJSONObject(i) ?: continue
            val ids = ArrayList<Long>()
            val p = o.optJSONArray("personnes")
            if (p != null) for (k in 0 until p.length()) ids.add(p.optLong(k))
            res.add(BlocEnCours(o.optLong("id"), o.optString("texte"), ids.distinct(), o.optString("titre")))
        }
        return res
    }

    fun fusionner(base: List<BlocEnCours>, importes: List<BlocEnCours>): List<BlocEnCours> {
        val res = base.toMutableList()
        importes.forEach { b -> if (res.none { it.id == b.id }) res.add(b) }
        return res
    }

    fun nouvelId(l: Collection<BlocEnCours>): Long = (l.maxOfOrNull { it.id } ?: 0L) + 1L
}

// Recherches affichees dans « En cours » : ouvertes et au statut « E ».
fun recherchesEnCours(pistes: List<Piste>): List<Piste> = pistes.filter { !it.faite && it.statut == "E" }

// Recherches que l'on peut ajouter a « En cours » : ouvertes, ni deja en cours, ni suspendues.
fun recherchesAjoutables(pistes: List<Piste>): List<Piste> = pistes.filter { !it.faite && it.statut != "E" && it.statut != "S" }

@Composable
fun EcranEnCours(
    pistes: List<Piste>,
    personnes: List<Personne>,
    tickPistes: Int,
    onOuvrirPersonne: (Long) -> Unit,
    onModifier: (Piste) -> Unit,
    onSauver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val modele = LocalModeleNegatives.current
    var ajoutRecherche by remember { mutableStateOf(false) }
    Column(modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 12.dp)) {
        @Suppress("UNUSED_VARIABLE") val signal = SignalPistes.version + tickPistes
        val enCours = recherchesEnCours(pistes)
        Text("Recherches en cours (" + enCours.size + ")", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 8.dp))
        Text("Toute recherche au statut \u00AB En cours \u00BB figure ici, et toute recherche ajout\u00E9e ici passe au statut \u00AB En cours \u00BB.", fontSize = 11.sp, color = GrisManquant)
        if (enCours.isEmpty()) Text("Aucune recherche en cours.", Modifier.padding(vertical = 8.dp), color = GrisManquant)
        // v0.215 : seulement le titre de la recherche (la personne est dans le titre ; toucher ouvre le menu).
        enCours.forEach { ps -> LigneTache(ps, personnes, tickPistes, titreSeul = true) { onModifier(it) } }
        TextButton(onClick = { ajoutRecherche = true }) { Text("+ Recherche existante") }

        Text("Notes", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 12.dp))
        if (modele == null) {
            Text("Disponibles une fois l'application d\u00E9verrouill\u00E9e.", color = GrisManquant)
        } else {
            modele.blocsEnCours.toList().forEach { b -> key(b.id) { BlocLibre(b, personnes, modele, onOuvrirPersonne) } }
            TextButton(onClick = { modele.definirBloc(BlocEnCours(BlocsEnCours.nouvelId(modele.blocsEnCours), "", emptyList())) }) { Text("+ Note") }
        }
        androidx.compose.foundation.layout.Spacer(Modifier.heightIn(min = 24.dp))
    }
    if (ajoutRecherche) {
        val dispo = recherchesAjoutables(pistes)
        AlertDialog(
            onDismissRequest = { ajoutRecherche = false },
            title = { Text("Mettre une recherche \u00AB En cours \u00BB") },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    if (dispo.isEmpty()) Text("Aucune autre recherche ouverte.")
                    dispo.take(60).forEach { ps ->
                        val p = personneParId(personnes, ps.personneId)
                        Text(
                            (if (p != null) libelleUnique(p) else "?") + " \u2014 " + textePisteActuel(ps, personnes),
                            Modifier.fillMaxWidth().heightIn(min = 44.dp).clickable { ps.statut = "E"; SignalPistes.bump(); onSauver(); ajoutRecherche = false }.padding(vertical = 8.dp),
                            fontSize = 13.sp
                        )
                    }
                }
            },
            confirmButton = { TextButton(onClick = { ajoutRecherche = false }) { Text("Fermer") } }
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun BlocLibre(b: BlocEnCours, personnes: List<Personne>, modele: ModeleNegatives, onOuvrirPersonne: (Long) -> Unit) {
    var texte by remember(b.id) { mutableStateOf(b.texte) }
    var choix by remember { mutableStateOf(false) }
    var titreEdite by remember { mutableStateOf<String?>(null) }
    // v0.213 : note repliable ; repliee au depart si elle contient deja du texte (titre + 1re ligne).
    var replie by remember(b.id) { mutableStateOf(b.texte.isNotBlank()) }
    // Enregistrement differe : pas d'ecriture a chaque lettre.
    LaunchedEffect(texte) {
        if (texte != b.texte) { delay(700); modele.definirBloc(BlocEnCours(b.id, texte, b.personnes, b.titre)) }
    }
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White), border = BorderStroke(1.dp, CouleurBordVert)
    ) {
        Column(Modifier.fillMaxWidth().padding(12.dp)) {
            // v0.210 : le titre se modifie par appui long.
            Text(
                (if (replie) "\u25B8 " else "\u25BE ") + b.titre.ifBlank { "Saisie libre" } + (if (b.titre.isBlank()) "  (appui long : titre)" else ""),
                Modifier.fillMaxWidth().combinedClickable(onClick = { replie = !replie }, onLongClick = { titreEdite = b.titre }).padding(bottom = 4.dp),
                fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 13.sp
            )
            if (replie) {
                if (texte.isNotBlank()) Text(texte, fontSize = 12.sp, maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis, color = CouleurGrisTexte)
                if (b.personnes.isNotEmpty()) Text(b.personnes.size.toString() + " personne(s)", fontSize = 11.sp, color = CouleurGrisTexte)
            } else {
            OutlinedTextField(texte, { texte = it }, modifier = Modifier.fillMaxWidth(), minLines = 2, label = { Text("Note") })
            b.personnes.forEach { id ->
                val p = personneParId(personnes, id)
                Text(
                    if (p != null) (p.numeroAffiche().let { if (it.isNotEmpty()) "$it \u00B7 " else "" }) + libelleUnique(p) else "Personne supprim\u00E9e",
                    Modifier.fillMaxWidth().heightIn(min = 40.dp).clickable(enabled = p != null) { onOuvrirPersonne(id) }.padding(vertical = 8.dp),
                    color = if (p != null) CouleurVertFonce else GrisManquant,
                    textDecoration = if (p != null) TextDecoration.Underline else null, fontSize = 14.sp
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                TextButton(onClick = { choix = true }) { Text("+ Personne existante", fontSize = 12.sp) }
                TextButton(onClick = { modele.supprimerBloc(b.id) }) { Text("Supprimer la note", fontSize = 12.sp) }
            }
            }
        }
    }
    if (choix) ChoixPersonneTableau(personnes, { x ->
        if (x.id !in b.personnes) modele.definirBloc(BlocEnCours(b.id, texte, b.personnes + x.id, b.titre))
        choix = false
    }) { choix = false }
    titreEdite?.let { t ->
        var saisie by remember(t) { mutableStateOf(t) }
        AlertDialog(
            onDismissRequest = { titreEdite = null },
            title = { Text("Titre de la note") },
            text = { OutlinedTextField(saisie, { saisie = it }, singleLine = true, modifier = Modifier.fillMaxWidth(), label = { Text("Titre") }) },
            confirmButton = { TextButton(onClick = { modele.definirBloc(BlocEnCours(b.id, texte, b.personnes, saisie.trim())); titreEdite = null }) { Text("Enregistrer") } },
            dismissButton = { TextButton(onClick = { titreEdite = null }) { Text("Annuler") } }
        )
    }
}
