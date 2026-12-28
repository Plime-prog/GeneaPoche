package com.plime.geneapoche

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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

// v0.159 / v0.181 : TACHES. Meme ligne, meme menu (statut, priorite, note) pour « Toutes »,
// « 5 du jour » et « Tâches » du Journal : une recherche est une tâche.

fun couleurPriorite(p: Int): Color = when (p) {
    1 -> Color(0xFFB3261E)
    3 -> Color(0xFF6B7A8F)
    else -> Color(0xFFB7791F)
}

fun couleurStatut(s: String): Color = when (s) {
    "E" -> Color(0xFF1B6E3C)
    "B" -> Color(0xFF6B4EA0)
    "S" -> CouleurGrisMoyen
    else -> Color(0xFF2F6DA8)
}

// v0.204 : epingle de couleur (statut et priorite), identique partout dans l'application.
@Composable
fun Epingle(couleur: Color, taille: androidx.compose.ui.unit.Dp = 12.dp) {
    // v0.210 : epingle plus haute et plus fine ; la couleur n'est que dans la TETE (fin contour gris).
    androidx.compose.foundation.Canvas(Modifier.size(width = taille * 0.7f, height = taille * 1.3f)) {
        val w = size.width
        val h = size.height
        drawLine(CouleurGrisTexte, androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.3f), androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.98f), strokeWidth = w * 0.09f)
        // v0.213 : contour fin, puis trait tres fin BLANC, puis la couleur dans la tete.
        val centre = androidx.compose.ui.geometry.Offset(w * 0.5f, h * 0.2f)
        drawCircle(CouleurGrisTexte, radius = w * 0.4f, center = centre)
        drawCircle(Color.White, radius = w * 0.35f, center = centre)
        drawCircle(couleur, radius = w * 0.31f, center = centre)
    }
}

// v0.213 : signal GLOBAL : tout changement de statut, de priorite ou de fin d'une recherche l'incremente ;
// les ecrans qui affichent des recherches le lisent et se redessinent immediatement.
// v0.222 : version des DONNEES (personnes) : incrementee a chaque enregistrement ; les listes triees ou filtrees de l'ecran
// Personnes sont memorisees et ne se recalculent que si elle change (avant : tri de toute la base a chaque redessin).
object VersionDonnees {
    var version by mutableStateOf(0)
    fun bump() { version++ }
}

object SignalPistes {
    var version by mutableStateOf(0)
    fun bump() { version++ }
}

// v0.213 : une recherche terminee (preuve apportee) ne porte plus d'epingles.
fun epinglesVisibles(t: Piste): Boolean = !t.faite

// v0.213 : texte long lisible en entier : tronque au depart, « Déplier » / « Replier » si besoin.
@Composable
fun TexteDeployable(texte: String, lignes: Int, taille: androidx.compose.ui.unit.TextUnit = 13.sp) {
    var deplie by remember(texte) { mutableStateOf(false) }
    var tronque by remember(texte) { mutableStateOf(false) }
    Text(
        texte, fontSize = taille,
        maxLines = if (deplie) Int.MAX_VALUE else lignes,
        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
        onTextLayout = { if (it.hasVisualOverflow) tronque = true }
    )
    if (tronque || deplie) Text(
        if (deplie) "\u25B4 Replier" else "\u25BE D\u00E9plier",
        Modifier.clickable { deplie = !deplie }.padding(vertical = 2.dp),
        fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun PastilleTache(texte: String, couleur: Color) {
    Surface(shape = RoundedCornerShape(50), color = couleur.copy(alpha = 0.14f)) {
        Text(
            texte, Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            fontSize = 11.sp, fontWeight = FontWeight.Bold, color = couleur, maxLines = 1
        )
    }
}

// En-tete de groupe DEPLOYABLE (v0.184) : toucher pour deplier ou replier.
@Composable
fun EnteteGroupeDeployable(titre: String, nombre: Int, ouvert: Boolean, onBasculer: () -> Unit) {
    Text(
        (if (ouvert) "\u25BE " else "\u25B8 ") + titre + " : " + nombre.toString(),
        Modifier.fillMaxWidth().clickable { onBasculer() }.padding(top = 12.dp, bottom = 8.dp),
        fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary
    )
}

// En-tete de generation (comme l'onglet Manques).
@Composable
fun EnteteGeneration(titre: String, nombre: Int) {
    Text(
        titre + " : " + nombre.toString(),
        Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 2.dp),
        fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary
    )
}

// v0.184 : `version` change a chaque modification (statut, priorite, note) : sans lui, Compose ne
// redessinait pas la ligne (meme objet Piste, champs modifies en place) et le statut ou la
// priorite n'etaient mis a jour qu'apres un changement d'ecran.
@Composable
fun LigneTache(t: Piste, personnes: List<Personne>, version: Int = 0, titreSeul: Boolean = false, onToucher: (Piste) -> Unit) {
    @Suppress("UNUSED_VARIABLE") val signal = SignalPistes.version // lu pour se redessiner a chaque changement
    val pers = personneParId(personnes, t.personneId)
    // v0.188 : pas de point d'interrogation pour une personne sans numero.
    val numero = pers?.numeroAffiche().orEmpty()
    Surface(
        Modifier.fillMaxWidth().padding(top = 4.dp),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Row(
            Modifier.fillMaxWidth().height(IntrinsicSize.Min).heightIn(min = 48.dp).clickable { onToucher(t) },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.width(5.dp).fillMaxHeight().background(couleurPriorite(t.priorite)))
            if (numero.isNotEmpty()) Text(
                numero, Modifier.width(44.dp).padding(start = 8.dp),
                fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
            ) else Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f).padding(vertical = 4.dp, horizontal = 4.dp)) {
                TexteDeployable(textePisteActuel(t, personnes), 2)
                if (!titreSeul) Row(
                    Modifier.padding(top = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // v0.213 : plus d'epingles une fois la recherche terminee (preuve apportee).
                    if (epinglesVisibles(t)) {
                        Epingle(couleurStatut(t.statut))
                        Epingle(couleurPriorite(t.priorite))
                    }
                    if (t.enCours.isNotBlank()) PastilleTache("note", Color(0xFF555555))
                    Text(
                        pers?.titre() ?: "", fontSize = 11.sp, maxLines = 1,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// Menu d'une tache / d'une recherche : statut, priorite, note, fiche, recherche de l'acte.
@Composable
fun DialogueTache(
    t: Piste,
    personnes: List<Personne>,
    onFermer: () -> Unit,
    onModifie: () -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    onOuvrirRecherche: (Piste) -> Unit,
    onSauver: () -> Unit,
    onSupprimer: (Piste) -> Unit
) {
    var statut by remember(t.id) { mutableStateOf(t.statut) }
    var priorite by remember(t.id) { mutableStateOf(t.priorite) }
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text(textePisteActuel(t, personnes), fontSize = 14.sp, maxLines = 3) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("Statut", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatutsTache.forEach { (code, nom) ->
                        FilterChip(
                            selected = statut == code,
                            onClick = { statut = code; t.statut = code; SignalPistes.bump(); onModifie(); onSauver() },
                            label = { Text(nom) },
                            leadingIcon = { Epingle(couleurStatut(code)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = couleurStatut(code).copy(alpha = 0.22f)
                            )
                        )
                    }
                }
                Text("Priorité", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.padding(top = 8.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PrioritesTache.forEach { (p, nom) ->
                        FilterChip(
                            selected = priorite == p,
                            onClick = { priorite = p; t.priorite = p; SignalPistes.bump(); onModifie(); onSauver() },
                            label = { Text(nom) },
                            leadingIcon = { Epingle(couleurPriorite(p)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = couleurPriorite(p).copy(alpha = 0.22f)
                            )
                        )
                    }
                }
                // v0.184 : statut et priorite s'appliquent tout de suite ; la note s'enregistre seule.
                ChampNoteAuto(
                    texte = t.enCours, cle = t.id,
                    onChange = { n -> t.enCours = n; t.enCoursDate = System.currentTimeMillis(); onModifie(); onSauver() },
                    libelle = "Notes : pages, cotes, pistes...",
                    minLignes = 3,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                )
                // v0.185 : notes de carnet reliees a cette recherche.
                BlocNotesLiees(LIEN_RECHERCHE, t.id, avantOuverture = onFermer)
                if (t.enCoursDate > 0L) Text(
                    "Enregistrée le " + formaterDateHeure(t.enCoursDate),
                    fontSize = 11.sp, color = Color.Gray
                )
                Row(Modifier.horizontalScroll(rememberScrollState()).padding(top = 4.dp)) {
                    TextButton(onClick = { val p = t.personneId; onFermer(); onOuvrirPersonne(p) }) { Text("Ouvrir la fiche") }
                    if (t.type == "A") {
                        TextButton(onClick = { onFermer(); onOuvrirRecherche(t) }) { Text("Faire la recherche") }
                    } else {
                        TextButton(onClick = { terminerTache(t, System.currentTimeMillis()); SignalPistes.bump(); onFermer(); onModifie(); onSauver() }) { Text("Terminer") }
                    }
                    TextButton(onClick = { onFermer(); onSupprimer(t); onModifie() }) { Text("Supprimer") }
                }
                if (t.type == "A") {
                    Text(
                        "Une recherche issue du Journal se termine quand l'information est renseignée dans la fiche.",
                        fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        confirmButton = { TextButton(onClick = onFermer) { Text("Fermer") } }
    )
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
    var tick by remember { mutableStateOf(0) }
    var filtreStatut by remember { mutableStateOf(0) }
    var filtrePriorite by remember { mutableStateOf(0) }
    var limite by remember(filtreStatut, filtrePriorite) { mutableStateOf(30) }
    var edition by remember { mutableStateOf<Piste?>(null) }
    var nouvelle by remember { mutableStateOf(false) }
    val ctx = androidx.compose.ui.platform.LocalContext.current
    // `tick` force le recalcul apres une modification d'une tache (champs mutables).
    val ouvertes = remember(pistes.size, tick) { pistes.filter { tacheOuverte(it) } }
    val liste = remember(pistes.size, tick, filtreStatut, filtrePriorite) {
        ordonnerTaches(filtrerTaches(ouvertes, filtreStatut, filtrePriorite), personnes)
    }

    Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp).verticalScroll(rememberScrollState())) {
        Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "Toutes les tâches : " + ouvertes.size.toString(),
                Modifier.weight(1f), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
            )
            TextButton(onClick = { nouvelle = true }) { Text("+ Nouvelle tâche") }
        }
        Text("Statut", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Tous", "À faire", "En cours", "En attente").forEachIndexed { i, nom ->
                val n = filtrerTaches(ouvertes, i, filtrePriorite).size
                FilterChip(selected = filtreStatut == i, onClick = { filtreStatut = i }, label = { Text(nom + " (" + n + ")") })
            }
        }
        Text("Priorité", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Toutes", "Haute", "Normale", "Basse").forEachIndexed { i, nom ->
                val n = filtrerTaches(ouvertes, filtreStatut, i).size
                FilterChip(
                    selected = filtrePriorite == i, onClick = { filtrePriorite = i }, label = { Text(nom + " (" + n + ")") },
                    colors = if (i == 0) FilterChipDefaults.filterChipColors()
                    else FilterChipDefaults.filterChipColors(selectedContainerColor = couleurPriorite(i).copy(alpha = 0.22f))
                )
            }
        }
        if (liste.isEmpty()) {
            Text("Rien dans ce menu.", Modifier.padding(8.dp), style = MaterialTheme.typography.bodySmall)
        }
        // v0.165 : la liste est dans une colonne defilante NON paresseuse : on n'affiche que les
        // premieres lignes (avec 5 000 personnes, plus de 5 000 pistes figeaient l'ecran).
        regrouperParGeneration(liste.take(limite), personnes).forEach { g ->
            EnteteGeneration(g.titre, g.taches.size)
            // v0.216 : filtre « En cours » : seulement le titre de la recherche.
            g.taches.forEach { t -> LigneTache(t, personnes, tick, titreSeul = filtreStatut == 2) { edition = it } }
        }
        if (liste.size > limite) {
            TextButton(onClick = { limite += 30 }) {
                Text("Afficher 30 de plus (reste " + (liste.size - limite).toString() + ")")
            }
        }
        Spacer(Modifier.height(24.dp))
    }

    edition?.let { t ->
        DialogueTache(
            t = t, personnes = personnes,
            onFermer = { edition = null },
            onModifie = { tick++ },
            onOuvrirPersonne = onOuvrirPersonne,
            onOuvrirRecherche = onOuvrirRecherche,
            onSauver = onSauver,
            onSupprimer = onSupprimer
        )
    }

    if (nouvelle) {
        var recherche by remember { mutableStateOf("") }
        var choisie by remember { mutableStateOf<Personne?>(null) }
        var texte by remember { mutableStateOf("") }
        val propositions = remember(recherche) {
            if (recherche.isBlank()) emptyList() else filtrerPersonnes(personnes, recherche).take(6)
        }
        AlertDialog(
            onDismissRequest = { nouvelle = false },
            title = { Text("Nouvelle tâche") },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    OutlinedTextField(
                        value = if (choisie != null) choisie!!.titre() else recherche,
                        onValueChange = { choisie = null; recherche = it },
                        label = { Text("Fiche (nom ou prénom)") }, singleLine = true,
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
                                creation = System.currentTimeMillis(), type = "P",
                                priorite = prioriteParDefaut(p, "")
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

// v0.204 : observation Geneanet presentee comme une recherche du jour ; « Recherche » la convertit en recherche.
@Composable
fun LigneObservation(texte: String, numero: String, onOuvrir: () -> Unit, onConvertir: () -> Unit) {
    Surface(Modifier.fillMaxWidth().padding(top = 4.dp), shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
        Row(
            Modifier.fillMaxWidth().height(IntrinsicSize.Min).heightIn(min = 48.dp).clickable { onOuvrir() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.width(5.dp).fillMaxHeight().background(CouleurVertFonce))
            if (numero.isNotEmpty()) Text(
                numero, Modifier.width(44.dp).padding(start = 8.dp),
                fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
            ) else Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f).padding(vertical = 4.dp, horizontal = 4.dp)) {
                TexteDeployable(texte, 3)
                Text("Observation Geneanet", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

// Recherche creee a partir d'une observation Geneanet (categorie « obs: » : conservee par le journal).
fun recherchePourObservation(ctx: android.content.Context, personneId: Long, texte: String): Piste =
    Piste(
        id = Stockage.prochainId(ctx), texte = texte, personneId = personneId,
        creation = System.currentTimeMillis(), type = "P", categorie = "obs:" + Math.abs(texte.hashCode())
    )


// v0.206 : filtre des recherches ouvertes par statut et/ou priorite (null = pas de filtre).
fun filtrerParEpingles(pistes: List<Piste>, statut: String?, priorite: Int?): List<Piste> =
    pistes.filter { (statut == null || it.statut == statut) && (priorite == null || it.priorite == priorite) }

// Epingle cliquable servant de filtre : cadre de sa couleur quand elle est active.
@Composable
fun PuceEpingle(couleur: Color, nom: String, active: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.size(40.dp).clickable(onClickLabel = nom) { onClick() }
            .background(if (active) couleur.copy(alpha = 0.22f) else Color.Transparent, RoundedCornerShape(8.dp))
            .border(if (active) 2.dp else 1.dp, if (active) couleur else Color.Gray.copy(alpha = 0.4f), RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) { Epingle(couleur, 18.dp) }
}
