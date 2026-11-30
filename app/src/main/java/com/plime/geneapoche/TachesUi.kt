package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate

// v0.159 : sous-vue « Taches » du Journal > Recherches (apres « Priorites »).

private fun resumeTache(t: Piste, aujourdhui: LocalDate): String {
    val l = mutableListOf<String>()
    l.add(libelleStatut(t.statut))
    l.add("priorité " + libellePriorite(t.priorite).lowercase())
    val e = libelleEcheance(t, aujourdhui)
    if (e.isNotEmpty()) l.add("échéance : " + e)
    if (t.minutes > 0) l.add(t.minutes.toString() + " min")
    return l.joinToString(" · ")
}

@Composable
private fun LigneTache(
    t: Piste, personnes: List<Personne>, aujourdhui: LocalDate, onToucher: (Piste) -> Unit
) {
    val pers = personneParId(personnes, t.personneId)
    val numero = pers?.numeroAffiche()?.ifEmpty { "?" } ?: "?"
    val retard = etatEcheance(t, aujourdhui) == EtatEcheance.EN_RETARD
    Surface(
        Modifier.fillMaxWidth().padding(top = 3.dp),
        shape = RoundedCornerShape(8.dp),
        color = Color(0xFFF7F5F1)
    ) {
        Row(
            Modifier.fillMaxWidth().heightIn(min = 48.dp).clickable { onToucher(t) }.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(numero, Modifier.width(44.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = CouleurVertFonce)
            Column(Modifier.weight(1f)) {
                Text(textePisteActuel(t, personnes), fontSize = 13.sp, maxLines = 2)
                Text(
                    (pers?.titre() ?: "") + (if (pers != null) " · " else "") + resumeTache(t, aujourdhui),
                    fontSize = 11.sp,
                    color = if (retard) Color(0xFFB3261E) else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
        }
    }
}

@Composable
fun OngletTaches(
    pistes: List<Piste>,
    personnes: List<Personne>,
    onOuvrirPersonne: (Long) -> Unit,
    onOuvrirRecherche: (Piste) -> Unit,
    onSauver: () -> Unit,
    onSupprimer: (Piste) -> Unit,
    onAjouter: (Piste) -> Unit
) {
    val aujourdhui = LocalDate.now()
    var tick by remember { mutableStateOf(0) }
    var budget by remember { mutableStateOf(10) }
    var filtre by remember { mutableStateOf(0) }
    var limite by remember(filtre) { mutableStateOf(30) }
    var edition by remember { mutableStateOf<Piste?>(null) }
    var nouvelle by remember { mutableStateOf(false) }
    val ctx = androidx.compose.ui.platform.LocalContext.current
    // `tick` force le recalcul apres une modification d'une tache (champs mutables).
    val ouvertes = remember(pistes.size, tick) { pistes.filter { tacheOuverte(it) } }
    val (selection, total) = remember(pistes.size, tick, budget) {
        tachesPourDuree(ouvertes, personnes, aujourdhui, budget)
    }
    val liste = remember(pistes.size, tick, filtre) {
        ordonnerTaches(filtrerTaches(ouvertes, filtre, aujourdhui), personnes, aujourdhui)
    }
    val nbEstimees = ouvertes.count { it.minutes > 0 }

    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp).verticalScroll(rememberScrollState())) {
        Card(
            Modifier.fillMaxWidth().padding(vertical = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFF9CBF9A))
        ) {
            Column(Modifier.fillMaxWidth().padding(12.dp)) {
                Text("Que faire en " + budget.toString() + " minutes ce soir ?", fontWeight = FontWeight.Bold, color = CouleurVertFonce)
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(5, 10, 20, 30, 60).forEach { m ->
                        FilterChip(selected = budget == m, onClick = { budget = m }, label = { Text(m.toString() + " min") })
                    }
                }
                if (selection.isEmpty()) {
                    Text(
                        if (nbEstimees == 0) "Aucune tâche n'a de durée estimée : touchez une tâche et choisissez sa durée."
                        else "Aucune tâche à faire ne tient en " + budget.toString() + " minutes.",
                        Modifier.padding(top = 6.dp), style = MaterialTheme.typography.bodySmall
                    )
                } else {
                    Text(
                        selection.size.toString() + " tâche(s), " + total.toString() + " min au total",
                        Modifier.padding(top = 6.dp), style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    selection.forEach { t -> LigneTache(t, personnes, aujourdhui) { edition = it } }
                }
            }
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Toutes les tâches : " + ouvertes.size.toString(),
                Modifier.weight(1f), fontWeight = FontWeight.Bold, color = CouleurVertFonce
            )
            TextButton(onClick = { nouvelle = true }) { Text("+ Nouvelle tâche") }
        }
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("Toutes", "À faire", "En cours", "En attente", "En retard").forEachIndexed { i, nom ->
                val n = filtrerTaches(ouvertes, i, aujourdhui).size
                FilterChip(selected = filtre == i, onClick = { filtre = i }, label = { Text(nom + " (" + n + ")") })
            }
        }
        if (liste.isEmpty()) {
            Text("Rien dans ce menu.", Modifier.padding(8.dp), style = MaterialTheme.typography.bodySmall)
        }
        // v0.165 : la liste est dans une colonne defilante NON paresseuse : on n'affiche que les
        // premieres lignes (avec 5 000 personnes, plus de 5 000 pistes figeaient l'ecran).
        liste.take(limite).forEach { t -> LigneTache(t, personnes, aujourdhui) { edition = it } }
        if (liste.size > limite) {
            TextButton(onClick = { limite += 30 }) {
                Text("Afficher 30 de plus (reste " + (liste.size - limite).toString() + ")")
            }
        }
        Spacer(Modifier.height(24.dp))
    }

    edition?.let { t ->
        var statut by remember(t.id) { mutableStateOf(t.statut) }
        var priorite by remember(t.id) { mutableStateOf(t.priorite) }
        var minutes by remember(t.id) { mutableStateOf(t.minutes) }
        var echeance by remember(t.id) { mutableStateOf(t.echeance) }
        val valide = echeanceSaisieValide(echeance)
        AlertDialog(
            onDismissRequest = { edition = null },
            title = { Text(textePisteActuel(t, personnes), fontSize = 15.sp, maxLines = 3) },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    Text("Statut", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        StatutsTache.forEach { (code, nom) ->
                            FilterChip(selected = statut == code, onClick = { statut = code }, label = { Text(nom) })
                        }
                    }
                    Text("Priorité", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        PrioritesTache.forEach { (p, nom) ->
                            FilterChip(selected = priorite == p, onClick = { priorite = p }, label = { Text(nom) })
                        }
                    }
                    Text("Durée estimée", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(selected = minutes == 0, onClick = { minutes = 0 }, label = { Text("?") })
                        DureesTache.forEach { m ->
                            FilterChip(selected = minutes == m, onClick = { minutes = m }, label = { Text(m.toString() + " min") })
                        }
                    }
                    OutlinedTextField(
                        value = echeance, onValueChange = { echeance = it },
                        label = { Text("Échéance (jj/mm/aaaa)") },
                        isError = !valide, singleLine = true,
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                    )
                    Row(Modifier.horizontalScroll(rememberScrollState())) {
                        TextButton(onClick = { val p = t.personneId; edition = null; onOuvrirPersonne(p) }) { Text("Ouvrir la fiche") }
                        if (t.type == "A") {
                            TextButton(onClick = { edition = null; onOuvrirRecherche(t) }) { Text("Faire la recherche") }
                        } else {
                            TextButton(onClick = { terminerTache(t, System.currentTimeMillis()); edition = null; tick++; onSauver() }) { Text("Terminer") }
                            TextButton(onClick = { edition = null; onSupprimer(t); tick++ }) { Text("Supprimer") }
                        }
                    }
                    if (t.type == "A") {
                        Text(
                            "Une recherche issue du Journal se termine quand l'information est renseignée dans la fiche.",
                            fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(enabled = valide, onClick = {
                    t.statut = statut
                    t.priorite = priorite
                    t.minutes = minutes
                    t.echeance = normaliserEcheance(echeance)
                    edition = null
                    tick++
                    onSauver()
                }) { Text("Enregistrer") }
            },
            dismissButton = { TextButton(onClick = { edition = null }) { Text("Annuler") } }
        )
    }

    if (nouvelle) {
        var recherche by remember { mutableStateOf("") }
        var choisie by remember { mutableStateOf<Personne?>(null) }
        var texte by remember { mutableStateOf("") }
        val propositions = remember(recherche) {
            val q = sansAccents(recherche).lowercase().trim()
            if (q.length < 2) emptyList()
            else personnes.filter { sansAccents(it.titre()).lowercase().contains(q) }.take(6)
        }
        AlertDialog(
            onDismissRequest = { nouvelle = false },
            title = { Text("Nouvelle tâche") },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    OutlinedTextField(
                        value = if (choisie != null) choisie!!.titre() else recherche,
                        onValueChange = { choisie = null; recherche = it },
                        label = { Text("Personne (nom)") }, singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (choisie == null) propositions.forEach { p ->
                        TextButton(onClick = { choisie = p }) {
                            Text((p.numeroAffiche().ifEmpty { "?" }) + "  " + p.titre(), fontSize = 13.sp)
                        }
                    }
                    OutlinedTextField(
                        value = texte, onValueChange = { texte = it },
                        label = { Text("Que faire ?") },
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                    )
                }
            },
            confirmButton = {
                TextButton(enabled = choisie != null && texte.isNotBlank(), onClick = {
                    val p = choisie
                    if (p != null) {
                        onAjouter(
                            Piste(
                                id = Stockage.prochainId(ctx), texte = texte.trim(), personneId = p.id,
                                creation = System.currentTimeMillis(), type = "P"
                            )
                        )
                        tick++
                    }
                    nouvelle = false
                }) { Text("Ajouter") }
            },
            dismissButton = { TextButton(onClick = { nouvelle = false }) { Text("Annuler") } }
        )
    }
}
