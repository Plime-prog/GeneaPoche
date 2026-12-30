package com.plime.geneapoche

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.185 : menu Notes (Journal > Notes) : carnets, etiquettes, liens vers fiches, recherches, actes
// et sources, enregistrement automatique. Les notes de fiche, de recherche et les notes libres du
// Journal y sont AUSSI affichees et modifiees sur place (une seule note, partout a jour).

private val PaletteCarnets = listOf(
    CouleurVert, CouleurAccentBleu, CouleurAccentOrange, CouleurAccentViolet,
    Color(0xFF00838F), Color(0xFFAD1457), Color(0xFF5D4037)
)

private const val FILTRE_FICHES = "@F"
private const val FILTRE_RECHERCHES = "@R"
private const val FILTRE_JOURNAL = "@J"

private fun couleurCarnet(nom: String): Color = when (nom) {
    CARNET_DEFAUT -> PaletteCarnets[0]
    "Fiches" -> Color(0xFF455A64)
    "Recherches" -> Color(0xFFB26A00)
    "Journal" -> Color(0xFF6D4C41)
    else -> PaletteCarnets[(nom.hashCode() and 0x7fffffff) % PaletteCarnets.size]
}

// Ligne de la liste : note de carnet ou note existante d'une fiche / d'une recherche / du Journal.
private class Entree(
    val cle: String,
    val titre: String,
    val apercu: String,
    val carnet: String,
    val tags: List<String>,
    val nbLiens: Int,
    val date: Long,
    val epinglee: Boolean
)

private fun nomActeLien(sous: String): String = when (sous) {
    "N" -> "Naissance"
    "B" -> "Bapt\u00EAme"
    "M" -> "Mariage"
    "D" -> "D\u00E9c\u00E8s"
    "S" -> "S\u00E9pulture"
    else -> "Acte"
}

private fun libelleLien(l: LienNote, personnes: List<Personne>, pistes: List<Piste>, sources: List<Source>): String = when (l.type) {
    LIEN_FICHE -> "Fiche \u00B7 " + (personneParId(personnes, l.id)?.titre() ?: "supprim\u00E9e")
    LIEN_ACTE -> nomActeLien(l.sous) + " \u00B7 " + (personneParId(personnes, l.id)?.titre() ?: "supprim\u00E9e")
    LIEN_RECHERCHE -> "Recherche \u00B7 " + (pistes.firstOrNull { it.id == l.id }?.let { textePisteActuel(it, personnes) } ?: "supprim\u00E9e")
    LIEN_SOURCE -> "Source \u00B7 " + (sources.firstOrNull { it.id == l.id }?.titre?.ifBlank { "sans titre" } ?: "supprim\u00E9e")
    else -> "Lien"
}

private fun dateRelative(ts: Long): String {
    if (ts <= 0L) return ""
    val jours = ((System.currentTimeMillis() - ts) / 86_400_000L).toInt()
    return when {
        jours <= 0 -> "aujourd'hui"
        jours == 1 -> "hier"
        jours < 7 -> "il y a " + jours.toString() + " j"
        else -> formaterDateHeure(ts).substringBefore(' ')
    }
}

@Composable
fun EcranNotes(
    modele: ModeleNotes,
    personnes: List<Personne>,
    pistes: List<Piste>,
    sources: List<Source>,
    notesLibres: String,
    onNotesLibres: (String) -> Unit,
    onSauver: () -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    onOuvrirRecherche: (Piste) -> Unit,
    onOuvrirSources: () -> Unit
) {
    var ouverte by rememberSaveable { mutableStateOf<String?>(null) }
    var requete by rememberSaveable { mutableStateOf("") }
    var carnetSel by rememberSaveable { mutableStateOf<String?>(null) }
    var tagSel by rememberSaveable { mutableStateOf<String?>(null) }
    var nouveauCarnet by remember { mutableStateOf(false) }
    var carnetGere by remember { mutableStateOf<String?>(null) }

    // Une note demandee depuis une fiche ou une recherche s'ouvre ici.
    val demande = modele.demande
    LaunchedEffect(demande) {
        if (demande != null) { ouverte = demande; modele.demande = null }
    }

    val cle = ouverte
    if (cle != null) {
        BackHandler(enabled = true) { ouverte = null }
        EditeurNote(
            cle = cle, modele = modele, personnes = personnes, pistes = pistes, sources = sources,
            notesLibres = notesLibres, onNotesLibres = onNotesLibres, onSauver = onSauver,
            onRetour = { ouverte = null },
            onOuvrirPersonne = onOuvrirPersonne, onOuvrirRecherche = onOuvrirRecherche, onOuvrirSources = onOuvrirSources
        )
        return
    }

    val carnetReel = carnetSel?.takeIf { !it.startsWith("@") }
    val notesFiltrees = Carnets.filtrer(modele.notes, requete, carnetReel, tagSel)
    val inclureVirtuelles = tagSel == null && (carnetSel == null || carnetSel!!.startsWith("@"))
    val entrees = ArrayList<Entree>()
    notesFiltrees.forEach { n ->
        entrees.add(Entree("N:" + n.id, titreAffiche(n), apercuNote(n), n.carnet, n.tags, n.liens.size, n.modification, n.epinglee))
    }
    val mots = Carnets.motsDeRecherche(requete)
    val fiches = if (inclureVirtuelles && (carnetSel == null || carnetSel == FILTRE_FICHES))
        personnes.filter { it.notesLibres.isNotBlank() && Carnets.contientTous(it.titre() + " " + it.notesLibres, mots) } else emptyList()
    val recherches = if (inclureVirtuelles && (carnetSel == null || carnetSel == FILTRE_RECHERCHES))
        pistes.filter { it.enCours.isNotBlank() && Carnets.contientTous(textePisteActuel(it, personnes) + " " + it.enCours, mots) } else emptyList()
    val journal = inclureVirtuelles && (carnetSel == null || carnetSel == FILTRE_JOURNAL) &&
        notesLibres.isNotBlank() && Carnets.contientTous("Notes libres du Journal " + notesLibres, mots)
    fiches.forEach { p ->
        entrees.add(Entree("F:" + p.id, p.titre(), p.notesLibres.trim().replace('\n', ' '), "Fiches", emptyList(), 1, 0L, false))
    }
    recherches.forEach { t ->
        entrees.add(Entree("R:" + t.id, textePisteActuel(t, personnes), t.enCours.trim().replace('\n', ' '), "Recherches", emptyList(), 1, t.enCoursDate, false))
    }
    if (journal) entrees.add(Entree("J", "Notes libres du Journal", notesLibres.trim().replace('\n', ' '), "Journal", emptyList(), 0, 0L, false))

    val nbFiches = personnes.count { it.notesLibres.isNotBlank() }
    val nbRecherches = pistes.count { it.enCours.isNotBlank() }
    val tags = Carnets.tagsPopulaires(modele.notes)

    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = requete, onValueChange = { requete = it },
                modifier = Modifier.weight(1f),
                singleLine = true,
                placeholder = { Text("Rechercher une note, une \u00E9tiquette\u2026") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = { if (requete.isNotEmpty()) TextButton(onClick = { requete = "" }) { Text("\u2715") } }
            )
            Button(onClick = {
                val n = modele.creer(carnet = carnetReel ?: CARNET_DEFAUT)
                ouverte = "N:" + n.id
            }) { Text("+ Note") }
        }
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(selected = carnetSel == null, onClick = { carnetSel = null; tagSel = null }, label = { Text("Toutes") })
            modele.carnets.forEach { c ->
                val n = modele.notes.count { it.carnet == c }
                FilterChip(
                    selected = carnetSel == c, onClick = { carnetSel = c },
                    label = { Text(c + " (" + n + ")") },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = couleurCarnet(c).copy(alpha = 0.22f))
                )
            }
            if (nbFiches > 0) FilterChip(
                selected = carnetSel == FILTRE_FICHES, onClick = { carnetSel = FILTRE_FICHES; tagSel = null },
                label = { Text("Fiches (" + nbFiches + ")") },
                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = couleurCarnet("Fiches").copy(alpha = 0.22f))
            )
            if (nbRecherches > 0) FilterChip(
                selected = carnetSel == FILTRE_RECHERCHES, onClick = { carnetSel = FILTRE_RECHERCHES; tagSel = null },
                label = { Text("Recherches (" + nbRecherches + ")") },
                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = couleurCarnet("Recherches").copy(alpha = 0.22f))
            )
            if (notesLibres.isNotBlank()) FilterChip(
                selected = carnetSel == FILTRE_JOURNAL, onClick = { carnetSel = FILTRE_JOURNAL; tagSel = null },
                label = { Text("Journal (1)") },
                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = couleurCarnet("Journal").copy(alpha = 0.22f))
            )
            TextButton(onClick = { nouveauCarnet = true }) { Text("+ Carnet") }
            if (carnetReel != null && carnetReel != CARNET_DEFAUT) TextButton(onClick = { carnetGere = carnetReel }) { Text("G\u00E9rer \u00AB " + carnetReel + " \u00BB") }
        }
        if (tags.isNotEmpty()) {
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                tags.take(30).forEach { (t, n) ->
                    FilterChip(
                        selected = tagSel == t, onClick = { tagSel = if (tagSel == t) null else t },
                        label = { Text("#" + t + " (" + n + ")", fontSize = 12.sp) }
                    )
                }
            }
        }
        if (entrees.isEmpty()) {
            Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    if (requete.isNotBlank() || tagSel != null) "Aucune note ne correspond." else "Le carnet est vide.",
                    fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                )
                Text(
                    "Toucher \u00AB + Note \u00BB : titre, texte, \u00E9tiquettes et liens vers une fiche, une recherche, un acte ou une source. Tout est enregistr\u00E9 automatiquement.",
                    Modifier.padding(top = 8.dp), style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        LazyColumn(Modifier.weight(1f).padding(horizontal = 12.dp)) {
            items(entrees, key = { it.cle }) { e -> CarteNote(e) { ouverte = e.cle } }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }

    if (nouveauCarnet) {
        DialogueNomCarnet(
            titre = "Nouveau carnet", initial = "", onFermer = { nouveauCarnet = false },
            onValider = { nom -> if (modele.ajouterCarnet(nom)) { carnetSel = nom.trim() }; nouveauCarnet = false }
        )
    }
    carnetGere?.let { c ->
        var renommer by remember(c) { mutableStateOf(false) }
        var supprimer by remember(c) { mutableStateOf(false) }
        if (renommer) {
            DialogueNomCarnet(
                titre = "Renommer le carnet", initial = c, onFermer = { renommer = false; carnetGere = null },
                onValider = { nom -> if (modele.renommerCarnet(c, nom)) carnetSel = nom.trim(); renommer = false; carnetGere = null }
            )
        } else if (supprimer) {
            AlertDialog(
                onDismissRequest = { supprimer = false; carnetGere = null },
                title = { Text("Supprimer le carnet \u00AB " + c + " \u00BB ?") },
                text = { Text("Ses notes ne sont pas supprim\u00E9es : elles passent dans \u00AB " + CARNET_DEFAUT + " \u00BB.") },
                confirmButton = { TextButton(onClick = { modele.supprimerCarnet(c); carnetSel = null; supprimer = false; carnetGere = null }) { Text("Supprimer") } },
                dismissButton = { TextButton(onClick = { supprimer = false; carnetGere = null }) { Text("Annuler") } }
            )
        } else {
            AlertDialog(
                onDismissRequest = { carnetGere = null },
                title = { Text("Carnet \u00AB " + c + " \u00BB") },
                text = {
                    Column {
                        if (c == CARNET_DEFAUT) Text("Le carnet \u00AB " + CARNET_DEFAUT + " \u00BB ne peut ni \u00EAtre renomm\u00E9 ni supprim\u00E9.")
                        else {
                            TextButton(onClick = { renommer = true }) { Text("Renommer") }
                            TextButton(onClick = { supprimer = true }) { Text("Supprimer") }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = { carnetGere = null }) { Text("Fermer") } }
            )
        }
    }
}

@Composable
private fun CarteNote(e: Entree, onToucher: () -> Unit) {
    val couleur = couleurCarnet(e.carnet)
    Surface(
        Modifier.fillMaxWidth().padding(top = 8.dp),
        shape = RoundedCornerShape(12.dp), color = Color.White,
        border = BorderStroke(1.dp, CouleurGrisBord), shadowElevation = 1.dp
    ) {
        Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min).heightIn(min = 64.dp).clickable { onToucher() }) {
            Box(Modifier.width(6.dp).fillMaxHeight().background(couleur))
            Column(Modifier.weight(1f).padding(horizontal = 12.dp, vertical = 8.dp)) {
                Text(
                    (if (e.epinglee) "\u2605 " else "") + e.titre,
                    fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1
                )
                if (e.apercu.isNotBlank()) Text(
                    e.apercu, fontSize = 13.sp, maxLines = 2,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 2.dp)
                )
                Row(Modifier.padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(e.carnet, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = couleur)
                    e.tags.take(3).forEach { Text("#" + it, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    if (e.nbLiens > 0) Text(e.nbLiens.toString() + (if (e.nbLiens > 1) " liens" else " lien"), fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.weight(1f))
                    Text(dateRelative(e.date), fontSize = 11.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
private fun DialogueNomCarnet(titre: String, initial: String, onFermer: () -> Unit, onValider: (String) -> Unit) {
    var nom by remember { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text(titre) },
        text = {
            OutlinedTextField(
                value = nom, onValueChange = { nom = it }, singleLine = true,
                label = { Text("Nom du carnet") }, modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = { TextButton(onClick = { onValider(nom) }, enabled = nom.isNotBlank()) { Text("Valider") } },
        dismissButton = { TextButton(onClick = onFermer) { Text("Annuler") } }
    )
}

// ---------------------------------------------------------------------------------- editeur

@Composable
private fun EditeurNote(
    cle: String,
    modele: ModeleNotes,
    personnes: List<Personne>,
    pistes: List<Piste>,
    sources: List<Source>,
    notesLibres: String,
    onNotesLibres: (String) -> Unit,
    onSauver: () -> Unit,
    onRetour: () -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    onOuvrirRecherche: (Piste) -> Unit,
    onOuvrirSources: () -> Unit
) {
    val genre = cle.substringBefore(':')
    val id = cle.substringAfter(':', "").toLongOrNull() ?: 0L
    Column(Modifier.fillMaxSize().padding(horizontal = 12.dp)) {
        when (genre) {
            "N" -> {
                val note = modele.notes.firstOrNull { it.id == id }
                if (note == null) { LaunchedEffect(Unit) { onRetour() }; return@Column }
                EditeurCarnet(note, modele, personnes, pistes, sources, onRetour, onOuvrirPersonne, onOuvrirRecherche, onOuvrirSources)
            }
            "F" -> {
                val p = personneParId(personnes, id)
                if (p == null) { LaunchedEffect(Unit) { onRetour() }; return@Column }
                EnteteEditeur("Note de la fiche", onRetour)
                PastilleLien("Fiche \u00B7 " + p.titre()) { onOuvrirPersonne(p.id) }
                Text("Cette note est celle de la fiche : la modifier ici ou sur la fiche change la m\u00EAme note.", Modifier.padding(vertical = 8.dp), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                ChampNoteAuto(
                    texte = p.notesLibres, cle = cle, onChange = { p.notesLibres = it.trim(); onSauver() },
                    modifier = Modifier.fillMaxWidth(), minLignes = 12
                )
            }
            "R" -> {
                val t = pistes.firstOrNull { it.id == id }
                if (t == null) { LaunchedEffect(Unit) { onRetour() }; return@Column }
                EnteteEditeur("Note de la recherche", onRetour)
                Text(textePisteActuel(t, personnes), fontWeight = FontWeight.Bold, fontSize = 14.sp, modifier = Modifier.padding(vertical = 4.dp))
                PastilleLien("Ouvrir la recherche") { onOuvrirRecherche(t) }
                Text("Cette note est celle de la recherche : la modifier ici ou dans son menu change la m\u00EAme note.", Modifier.padding(vertical = 8.dp), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                ChampNoteAuto(
                    texte = t.enCours, cle = cle,
                    onChange = { t.enCours = it; t.enCoursDate = System.currentTimeMillis(); onSauver() },
                    modifier = Modifier.fillMaxWidth(), minLignes = 12
                )
            }
            else -> {
                EnteteEditeur("Notes libres du Journal", onRetour)
                Text("Texte libre, enregistr\u00E9 automatiquement.", Modifier.padding(vertical = 8.dp), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                ChampNoteAuto(
                    texte = notesLibres, cle = "J", onChange = { onNotesLibres(it) },
                    modifier = Modifier.fillMaxWidth(), minLignes = 12
                )
            }
        }
    }
}

@Composable
private fun EnteteEditeur(titre: String, onRetour: () -> Unit, actions: @Composable () -> Unit = {}) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        TextButton(onClick = onRetour) { Text("\u2039 Notes", fontWeight = FontWeight.Bold) }
        Text(titre, Modifier.weight(1f), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        actions()
    }
}

@Composable
private fun PastilleLien(texte: String, onToucher: () -> Unit) {
    Surface(
        Modifier.padding(vertical = 2.dp).clickable { onToucher() },
        shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Text(texte, Modifier.padding(horizontal = 12.dp, vertical = 8.dp), fontSize = 13.sp, color = MaterialTheme.colorScheme.primary, maxLines = 1)
    }
}

@Composable
private fun androidx.compose.foundation.layout.ColumnScope.EditeurCarnet(
    note: Note,
    modele: ModeleNotes,
    personnes: List<Personne>,
    pistes: List<Piste>,
    sources: List<Source>,
    onRetour: () -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    onOuvrirRecherche: (Piste) -> Unit,
    onOuvrirSources: () -> Unit
) {
    var confirmer by remember(note.id) { mutableStateOf(false) }
    var ajoutLien by remember(note.id) { mutableStateOf(false) }
    var nouvelleEtiquette by remember(note.id) { mutableStateOf("") }
    EnteteEditeur("Note", onRetour) {
        TextButton(onClick = { modele.modifier(note.id) { it.copy(epinglee = !it.epinglee) } }) {
            Text(if (note.epinglee) "\u2605 \u00C9pingl\u00E9e" else "\u2606 \u00C9pingler")
        }
        TextButton(onClick = { confirmer = true }) { Text("Supprimer") }
    }
    Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
        ChampNoteAuto(
            texte = note.titre, cle = "t" + note.id,
            onChange = { t -> modele.modifier(note.id) { it.copy(titre = t) } },
            modifier = Modifier.fillMaxWidth(), libelle = "Titre", uneLigne = true, delaiMs = 500L
        )
        Text("Carnet", Modifier.padding(top = 8.dp), fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            modele.carnets.forEach { c ->
                FilterChip(
                    selected = note.carnet == c, onClick = { modele.modifier(note.id) { it.copy(carnet = c) } },
                    label = { Text(c) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = couleurCarnet(c).copy(alpha = 0.22f))
                )
            }
        }
        Text("\u00C9tiquettes", Modifier.padding(top = 8.dp), fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            note.tags.forEach { t ->
                FilterChip(
                    selected = true,
                    onClick = { modele.modifier(note.id) { n -> n.copy(tags = n.tags - t) } },
                    label = { Text("#" + t + "  \u2715", fontSize = 12.sp) }
                )
            }
            if (note.tags.isEmpty()) Text("aucune", fontSize = 12.sp, color = Color.Gray)
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = nouvelleEtiquette, onValueChange = { nouvelleEtiquette = it }, singleLine = true,
                placeholder = { Text("Nouvelle \u00E9tiquette") }, modifier = Modifier.weight(1f)
            )
            TextButton(
                onClick = {
                    val t = normaliserTag(nouvelleEtiquette)
                    if (t.isNotEmpty()) modele.modifier(note.id) { n -> if (n.tags.any { x -> x.equals(t, ignoreCase = true) }) n else n.copy(tags = n.tags + t) }
                    nouvelleEtiquette = ""
                },
                enabled = normaliserTag(nouvelleEtiquette).isNotEmpty()
            ) { Text("Ajouter") }
        }
        // Etiquettes deja utilisees ailleurs : un toucher pour reutiliser.
        val suggestions = Carnets.tagsPopulaires(modele.notes).map { it.first }.filter { s -> note.tags.none { it.equals(s, ignoreCase = true) } }.take(8)
        if (suggestions.isNotEmpty()) {
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                suggestions.forEach { t ->
                    FilterChip(selected = false, onClick = { modele.modifier(note.id) { n -> if (n.tags.any { x -> x.equals(t, ignoreCase = true) }) n else n.copy(tags = n.tags + t) } }, label = { Text("+ #" + t, fontSize = 12.sp) })
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Liens", Modifier.weight(1f), fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            TextButton(onClick = { ajoutLien = true }) { Text("+ Lien") }
        }
        if (note.liens.isEmpty()) Text("Aucun lien : relier cette note \u00E0 une fiche, une recherche, un acte ou une source.", fontSize = 12.sp, color = Color.Gray)
        note.liens.forEach { l ->
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.weight(1f)) {
                    PastilleLien(libelleLien(l, personnes, pistes, sources)) {
                        when (l.type) {
                            LIEN_FICHE, LIEN_ACTE -> onOuvrirPersonne(l.id)
                            LIEN_RECHERCHE -> pistes.firstOrNull { it.id == l.id }?.let { onOuvrirRecherche(it) }
                            LIEN_SOURCE -> onOuvrirSources()
                        }
                    }
                }
                TextButton(onClick = { modele.modifier(note.id) { n -> n.copy(liens = n.liens - l) } }) { Text("\u2715") }
            }
        }
        ChampNoteAuto(
            texte = note.texte, cle = "x" + note.id,
            onChange = { t -> modele.modifier(note.id) { it.copy(texte = t) } },
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp), libelle = "Note", minLignes = 10
        )
        Text(
            "Enregistr\u00E9e automatiquement \u00B7 modifi\u00E9e " + dateRelative(note.modification) + " \u00B7 cr\u00E9\u00E9e le " + formaterDateHeure(note.creation).substringBefore(' '),
            Modifier.padding(top = 8.dp, bottom = 24.dp), fontSize = 11.sp, color = Color.Gray
        )
    }
    if (confirmer) {
        AlertDialog(
            onDismissRequest = { confirmer = false },
            title = { Text("Supprimer cette note ?") },
            text = { Text("\u00AB " + titreAffiche(note) + " \u00BB sera supprim\u00E9e d\u00E9finitivement.") },
            confirmButton = { TextButton(onClick = { confirmer = false; modele.supprimer(note.id); onRetour() }) { Text("Supprimer") } },
            dismissButton = { TextButton(onClick = { confirmer = false }) { Text("Annuler") } }
        )
    }
    if (ajoutLien) {
        DialogueAjoutLien(
            personnes = personnes, pistes = pistes, sources = sources,
            onChoisi = { l -> modele.modifier(note.id) { n -> if (l in n.liens) n else n.copy(liens = n.liens + l) }; ajoutLien = false },
            onFermer = { ajoutLien = false }
        )
    }
}

@Composable
private fun DialogueAjoutLien(
    personnes: List<Personne>,
    pistes: List<Piste>,
    sources: List<Source>,
    onChoisi: (LienNote) -> Unit,
    onFermer: () -> Unit
) {
    var type by remember { mutableStateOf(LIEN_FICHE) }
    var saisie by remember { mutableStateOf("") }
    var personneActe by remember { mutableStateOf<Personne?>(null) }
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text("Ajouter un lien") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(LIEN_FICHE to "Fiche", LIEN_RECHERCHE to "Recherche", LIEN_ACTE to "Acte", LIEN_SOURCE to "Source").forEach { (t, nom) ->
                        FilterChip(selected = type == t, onClick = { type = t; saisie = ""; personneActe = null }, label = { Text(nom) })
                    }
                }
                val pa = personneActe
                if (type == LIEN_ACTE && pa != null) {
                    Text("Acte de " + pa.titre(), Modifier.padding(top = 8.dp), fontWeight = FontWeight.Bold)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("N", "B", "M", "D", "S").forEach { s ->
                            FilterChip(selected = false, onClick = { onChoisi(LienNote(LIEN_ACTE, pa.id, s)) }, label = { Text(nomActeLien(s)) })
                        }
                    }
                    TextButton(onClick = { personneActe = null }) { Text("Choisir une autre personne") }
                } else {
                    OutlinedTextField(
                        value = saisie, onValueChange = { saisie = it }, singleLine = true,
                        placeholder = { Text(if (type == LIEN_RECHERCHE) "Mot de la recherche" else if (type == LIEN_SOURCE) "Titre de la source" else "Nom ou pr\u00E9nom") },
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                    )
                    val resultats: List<Pair<String, LienNote?>> = when (type) {
                        LIEN_RECHERCHE -> pistes.filter { !it.faite && Carnets.texteCorrespond(saisie, textePisteActuel(it, personnes)) }.take(25)
                            .map { textePisteActuel(it, personnes) to LienNote(LIEN_RECHERCHE, it.id) }
                        LIEN_SOURCE -> sources.filter { Carnets.texteCorrespond(saisie, it.titre + " " + it.cote) }.take(25)
                            .map { it.titre.ifBlank { "Source sans titre" } to LienNote(LIEN_SOURCE, it.id) }
                        else -> filtrerPersonnes(personnes, saisie).take(25)
                            .map { (it.dateNaissance.trim().ifBlank { "?" } + " \u00B7 " + it.titre()) to (if (type == LIEN_FICHE) LienNote(LIEN_FICHE, it.id) else null) }
                    }
                    if (saisie.isBlank() && type != LIEN_SOURCE) Text("Taper quelques lettres pour chercher.", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(top = 8.dp))
                    resultats.forEachIndexed { i, (texte, lien) ->
                        Text(
                            texte, fontSize = 14.sp, maxLines = 2,
                            modifier = Modifier.fillMaxWidth().clickable {
                                if (lien != null) onChoisi(lien)
                                else filtrerPersonnes(personnes, saisie).getOrNull(i)?.let { personneActe = it }
                            }.padding(vertical = 12.dp)
                        )
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onFermer) { Text("Fermer") } }
    )
}

// ------------------------------------------------------------- notes liees (fiche, recherche)

// Bloc « Notes liees » d'une fiche (ses actes comptent), d'une recherche ou d'une source :
// les notes de carnet qui pointent vers elle, et « + Note liee » qui en cree une deja reliee.
@Composable
fun BlocNotesLiees(type: String, id: Long, modifier: Modifier = Modifier, avantOuverture: () -> Unit = {}) {
    val modele = LocalModeleNotes.current ?: return
    val ouvrir = LocalOuvrirNote.current
    val liees = Carnets.notesLiees(modele.notes, type, id)
    Column(modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Notes li\u00E9es" + (if (liees.isEmpty()) "" else " (" + liees.size + ")"),
                Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary
            )
            var choix by remember { mutableStateOf(false) }
            TextButton(onClick = { choix = true }) { Text("+ Note li\u00E9e") }
            if (choix) DialogueRattacherNote(type, id) { choix = false }
        }
        liees.take(6).forEach { n ->
            Row(
                Modifier.fillMaxWidth().clickable { avantOuverture(); ouvrir("N:" + n.id) }.padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(titreAffiche(n), Modifier.weight(1f), fontSize = 14.sp, maxLines = 1)
                Text(n.carnet, fontSize = 11.sp, color = couleurCarnet(n.carnet), fontWeight = FontWeight.Bold)
            }
        }
        if (liees.size > 6) Text("\u2026 et " + (liees.size - 6) + " autres dans Sources > Notes", fontSize = 11.sp, color = Color.Gray)
    }
}

// v0.201 : bloc « Notes liees » de la FICHE : affiche seulement s'il y a des notes ; encadre comme les autres blocs.
@Composable
fun BlocNotesLieesFiche(id: Long) {
    val modele = LocalModeleNotes.current ?: return
    val ouvrir = LocalOuvrirNote.current
    val liees = Carnets.notesLiees(modele.notes, LIEN_FICHE, id)
    if (liees.isEmpty()) return
    CadrePliable("Notes li\u00E9es", liees.size.toString() + (if (liees.size > 1) " notes" else " note"), cle = "nl" + id) {
        liees.forEach { n ->
            Row(
                Modifier.fillMaxWidth().clickable { ouvrir("N:" + n.id) }.padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(titreAffiche(n), Modifier.weight(1f), fontSize = 14.sp, maxLines = 2)
                Text(n.carnet, fontSize = 11.sp, color = couleurCarnet(n.carnet), fontWeight = FontWeight.Bold)
            }
        }
    }
}


// v0.206 : « + Note liee » ne cree plus de note : elle propose la liste des notes DEJA existantes
// (pas encore rattachees a cet element) pour en rattacher une.
fun notesRattachables(notes: List<Note>, type: String, id: Long): List<Note> =
    notes.filter { n -> n.liens.none { it.type == type && it.id == id } }
        .sortedByDescending { it.modification }

@Composable
fun DialogueRattacherNote(type: String, id: Long, onFermer: () -> Unit) {
    val modele = LocalModeleNotes.current
    if (modele == null) { onFermer(); return }
    val dispo = notesRattachables(modele.notes.toList(), type, id)
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text("Rattacher une note existante") },
        text = {
            if (dispo.isEmpty()) Text("Aucune note disponible : la cr\u00E9er d'abord dans Sources > Notes.")
            else Column(Modifier.verticalScroll(rememberScrollState())) {
                dispo.forEach { n ->
                    Row(
                        Modifier.fillMaxWidth().clickable {
                            modele.modifier(n.id) { it.copy(liens = it.liens + LienNote(type, id)) }
                            onFermer()
                        }.padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(titreAffiche(n), Modifier.weight(1f), fontSize = 14.sp, maxLines = 2)
                        Text(n.carnet, fontSize = 11.sp, color = couleurCarnet(n.carnet), fontWeight = FontWeight.Bold)
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onFermer) { Text("Annuler") } }
    )
}
