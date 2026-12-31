package com.plime.geneapoche

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ------------------------------------------------------------ Application deverrouillee

// v0.213 : en-tete de generation du menu Sosa (nombre de personnes, recherches ouvertes = indicateurs).
class EnteteGen(val g: Int, val titre: String, val nb: Int, val indicateurs: Int)

// Barre d'onglets de l'application : TOUJOURS visible en bas, fiche ouverte
// ou non (dans ce cas, choisir un onglet ferme aussi la fiche).
@Composable
fun BarreOnglets(onglet: Int, onChoisir: (Int) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = onglet == 0,
            onClick = { onChoisir(0) },
            icon = { Icon(Icons.Filled.Person, contentDescription = null) },
            label = { Text("Personnes") }
        )
        NavigationBarItem(
            selected = onglet == 1,
            onClick = { onChoisir(1) },
            icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
            label = { Text("Journal") }
        )
        NavigationBarItem(
            selected = onglet == 2,
            onClick = { onChoisir(2) },
            icon = { Icon(painterResource(R.drawable.ic_arbre), contentDescription = null) },
            label = { Text("Arbre") }
        )
        // v0.95 (12) : la Boite a outils devient un onglet a part entiere.
        NavigationBarItem(
            selected = onglet == 3,
            onClick = { onChoisir(3) },
            icon = { Icon(Icons.Filled.DateRange, contentDescription = null) },
            label = { Text("Outils") }
        )
        NavigationBarItem(
            selected = onglet == 4,
            onClick = { onChoisir(4) },
            icon = { Icon(painterResource(R.drawable.ic_sources), contentDescription = null) },
            label = { Text("Sources") }
        )
        // v0.101 : le bouton + devient le 6e onglet, Saisie.
        NavigationBarItem(
            selected = onglet == 5,
            onClick = { onChoisir(5) },
            icon = { Icon(Icons.Filled.Add, contentDescription = null) },
            label = { Text("Saisie") }
        )
    }
}
// G2-09 : l'etat de l'ecran (donnees affichees) regroupe en une seule classe,
// pour ramener la signature d'EcranApplication a 2 parametres.
class EtatApplication(
    val personnes: List<Personne>,
    val cujus: Personne?,
    val pistes: List<Piste>,
    val charge: Boolean,
    val message: String,
    val idOuvert: Long,
    val onglet: Int,
    val editionOuverte: Boolean,
    val editionCible: Personne?,
    val pickerRole: String,
    val confirmSuppression: Personne?,
    val arbreCentre: Long,
    // G3-17 : largeur etendue (tablette/paysage) pour une mise en page
    // adaptative (liste sur deux colonnes).
    val deuxColonnes: Boolean = false,
    // G3-19 : une suppression de personne vient d'avoir lieu (Snackbar
    // avec "Annuler").
    val annulationPossible: Boolean = false,
    // v0.175 : un enregistrement (evenement, saisie rapide) peut etre annule.
    val annulationEnregistrementPossible: Boolean = false,
    // v0.175 : date (ms) de la derniere sauvegarde .gpbak (rappel).
    val derniereSauvegarde: Long = 0L,
    // v0.78 : paires de doublons "gard\u00E9es les deux" (diagnostic).
    val doublonsGardes: Set<String> = emptySet(),
    // v0.88 : anomalies a verifier ignorees (cles).
    val anomaliesIgnorees: Set<String> = emptySet(),
    // 12.1 : sauvegarde automatique (.gpbak) dans un dossier choisi.
    val dossierSauvegarde: String = "",
    val seuilSauvegarde: Int = 25,
    val cleRecuperation: String = "",
    // v0.92 : carnet de sources (sources reutilisables + citations).
    val sources: List<Source> = emptyList(),
    val citations: List<Citation> = emptyList(),
    // v0.138 : bloc Notes libre de l'onglet Recherches.
    val notesLibres: String = ""
)

// G2-09 : toutes les actions de l'ecran regroupees en une seule classe.
class ActionsApplication(
    val onMessage: (String) -> Unit,
    val onIdOuvert: (Long) -> Unit,
    val onRetourFiche: () -> Unit,
    val onOnglet: (Int) -> Unit,
    // v0.141 : memorisation du dernier ecran ouvert.
    val onEditionOuverte: (Boolean) -> Unit,
    val onEditionCible: (Personne?) -> Unit,
    val onPickerRole: (String) -> Unit,
    val onConfirmSuppression: (Personne?) -> Unit,
    val enregistrer: () -> Unit,
    val supprimer: (Personne) -> Unit,
    val lier: (String, Long) -> Unit,
    val delier: (String, Long) -> Unit,
    val ajouterMariage: (String, String, String, String, String) -> Unit,
    val nouveauParent: (String, String, String) -> Unit,
    val nouveauTemoin: (String, Long, String, String) -> Unit,
    val retirerTemoin: (String, Long) -> Unit,
    val basculerSignature: (String, Long) -> Unit,
    // v0.197 : etats etablis sans alliance / sans posterite.
    val marquerEtatFamilial: (Personne, String, Boolean) -> Unit = { _, _, _ -> },
    val majEvenement: (String, String, String, String, String, String) -> Unit,
    // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements libres de la chronologie.
    val majEvenementLibre: (Personne, EvenementLibre) -> Unit,
    val supprimerEvenementLibre: (Personne, Long) -> Unit,
    val ajouterEnfant: (String, String, String, String) -> Unit,
    val definirCujus: (Personne) -> Unit,
    val choisirCujus: () -> Unit,
    val renumeroter: (Long) -> Unit,
    val supprimerPiste: (Piste) -> Unit,
    // Chantier 12.0 : coche "Enregistré" par type d'acte sur la fiche.
    val onBasculerEnregistre: (String) -> Unit = {},
    val onArbreCentre: (Long) -> Unit,
    val exporterGedcom: (Uri, Set<Long>?, Boolean, String, String) -> Unit,
    val importerGedcom: (Uri) -> Unit,
    val viderBase: () -> Unit,
    val enregistrerActe: (ActeSaisie) -> Unit,
    val sauvegarderBase: (Uri, String) -> Unit,
    val restaurerSauvegarde: (Uri, String) -> Unit,
    val restaurerImport: () -> Unit,
    // v0.42 : restauration des copies de rotation (.bak), secours base vide.
    val restaurerSecours: () -> Unit,
    // v0.43 : true quand un selecteur de fichiers est ouvert : suspend le
    // reverrouillage automatique (sinon la purge memoire vide la base).
    val picker: (Boolean) -> Unit,
    val changerPin: () -> Unit,
    val reglagesVerrouillage: () -> Unit,
    // G3-19 : annulation d'une suppression via le Snackbar.
    val onAnnulerSuppression: () -> Unit,
    // v0.175 : annulation d'un enregistrement (evenement libre, saisie
    // rapide) via le meme Snackbar.
    val onAnnulerEnregistrement: () -> Unit = {},
    val onPurgerAnnulation: () -> Unit,
    // G2-18 residuel : identifiants strictement croissants aussi pour les
    // nouvelles personnes creees par le dialogue d'edition.
    val prochainId: () -> Long,
    val validerInfo: (Personne, String, Boolean) -> Unit,
    // G\u00E9n\u00E9aPoche 11 : coche de certification de l'identit\u00E9
    // ("auto"/"coche"/"croix") et fusion guid\u00E9e d'un doublon.
    val validerIdentite: (Personne, String) -> Unit,
    val fusionner: (Long, Long) -> Unit,
    // v0.78 : garder les deux fiches d'une paire de doublons (d\u00E9finitif).
    val garderDoublon: (Long, Long) -> Unit,
    // v0.88 : Ignorer une anomalie a verifier, ou les reafficher toutes.
    val ignorerAnomalie: (String) -> Unit,
    val reafficherAnomalies: () -> Unit,
    val sauverNotesLibres: (String) -> Unit = {},
    // v0.90 : corriger en un clic un lieu d'ancienne saisie (journal).
    val corrigerLieu: (Long, String, String) -> Unit = { _, _, _ -> },
    // 12.1 : sauvegarde automatique apr\u00E8s N modifications dans un dossier
    // choisi + cl\u00E9 de r\u00E9cup\u00E9ration \u00E0 imprimer.
    val sauvegardeAuto: (Uri) -> Unit,
    val sauvegardeAutoOff: () -> Unit,
    val reglerSeuilSauvegarde: (Int) -> Unit,
    val afficherCleSauvegarde: () -> Unit,
    // v0.92 : carnet de sources. creerSource renvoie l'id attribue.
    val creerSource: (Source) -> Long = { 0L },
    val enregistrerSource: (Source) -> Unit = {},
    val supprimerSource: (Long) -> Unit = {},
    val enregistrerCitation: (Citation) -> Unit = {},
    val supprimerCitation: (Long) -> Unit = {}
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun EcranApplication(
    etat: EtatApplication,
    actions: ActionsApplication
) {
    with(etat) {
    with(actions) {
    // v0.94 (12) : le menu Saisie quitte la barre d'onglets et devient
    // un plein ecran ouvert depuis le bouton +.
    var saisieType by remember { mutableStateOf<String?>(null) }
    // v0.242 : numero de version lu une fois, pour nommer les fichiers exportes.
    val versionPourExport = versionApplication(LocalContext.current)
    // v0.141 : recherche precise a declencher a l'ouverture de la fiche.
    var actionFicheEnAttente by remember { mutableStateOf<String?>(null) }
    var saisieParentEnfant by remember { mutableStateOf(0L) }
    // v0.107 : intitule pre-rempli pour un evenement pre-intitule
    // (Situation militaire, Recensement de population).
    var saisieIntitulePre by remember { mutableStateOf("") }
    // v0.101 : la saisie est le 6e onglet (plus de bouton +).
    val saisieOuverte = onglet == 5
    var sourceSaisieOuverte by remember { mutableStateOf(false) }
    // v0.175 : saisie rapide d'un acte minimal (30 secondes, a completer plus tard).
    var acteRapideOuvert by remember { mutableStateOf(false) }
    // v0.96 : une image est chargee dans l'ecran scinde -> le bandeau du
    // haut (barre de titre de l'application) est masque pour agrandir la
    // zone de visualisation.
    var imageSaisiePresente by remember { mutableStateOf(false) }
    // v0.97 : toucher une carte de l'arbre NE CHANGE PLUS d'onglet : la
    // personne touchee est memorisee et sa fiche s'ouvre seulement quand
    // on bascule vers l'onglet Personnes (l'appui long ouvre toujours).
    var idToucheArbre by remember { mutableStateOf(0L) }
    // v0.154 : fiche ouverte depuis le Journal, l'Arbre ou une Source : toucher
    // Personnes affiche CETTE fiche (et non la liste).
    var ficheHorsListe by remember { mutableStateOf(false) }
    // v0.200 : tri et noeuds deplies d'Aboville remontes ici : ils survivent a l'ouverture d'une fiche
    // (au retour, les noms sont toujours deployes).
    // v0.215 : etats gardes en memoire de session : ils survivent a un verrouillage (retour a l'ecran quitte).
    var triPersonnes by rememberMemo("e_tri", 3)
    // v0.212 : derniere personne ouverte (periode par defaut de Outils > En meme temps) ;
    // v0.213 : c'est aussi la fiche affichee quand on touche « Personnes » depuis un autre menu.
    var derniereOuverte by rememberMemo("e_derniere", 0L)
    // v0.213 : Sosa regroupes par generation (deplie par defaut) ; generations repliees.
    var sosaRegroupe by remember { mutableStateOf(true) }
    // v0.214 : nombre de recherches ouvertes par personne (remplace l'ancien indicateur n/6 de chaque ligne).
    val signalPersonnes = SignalPistes.version
    val recParPersonne = remember(pistes.size, signalPersonnes, pistes.count { it.faite }) {
        pistes.filter { !it.faite }.groupingBy { it.personneId }.eachCount()
    }
    var gensRepliees by remember { mutableStateOf(setOf<Int>()) }
    var ouvertsAboville by remember { mutableStateOf<Set<String>>(emptySet()) }
    // v0.96 : changer d'onglet ferme l'ecran scinde (l'image ne doit
    // jamais rester affichee sur un autre ecran).
    val choisirOnglet: (Int) -> Unit = { o ->
        if (saisieOuverte || o == 5) {
            // Entrer dans l'onglet Saisie ou le quitter : retour au menu des actes.
            saisieType = null
            saisieParentEnfant = 0L
            saisieIntitulePre = ""
            if (o != 5) { imageSaisiePresente = false; sourceSaisieOuverte = false; acteRapideOuvert = false; if (saisieOuverte) onEditionOuverte(false) }
        }
        if (o == 0 && idToucheArbre != 0L) {
            ficheHorsListe = true
            onIdOuvert(idToucheArbre)
            idToucheArbre = 0L
        }
        onOnglet(o)
    }
    // v0.213 : comportement de la BARRE du bas (la pile de retour utilise choisirOnglet tel quel).
    val toucherOngletBarre: (Int) -> Unit = { o ->
        // v0.215 : depuis l'Arbre, « Personnes » ouvre la fiche de la personne CENTRALE de l'arbre.
        val cibleFiche = if (onglet == 2 && arbreCentre != 0L && personneParId(personnes, arbreCentre) != null) arbreCentre else derniereOuverte
        if (o == 0 && onglet != 0 && idOuvert == 0L && cibleFiche != 0L && personneParId(personnes, cibleFiche) != null) {
            // Depuis un autre menu, « Personnes » montre la fiche de la personne selectionnee.
            choisirOnglet(0)
            ficheHorsListe = false
            idToucheArbre = 0L
            onIdOuvert(cibleFiche)
        } else if (o == 0 && onglet == 0 && idOuvert != 0L) {
            // Retoucher « Personnes » rouvre la liste (menu Sosa).
            triPersonnes = 3
            onIdOuvert(0L)
        } else choisirOnglet(o)
    }
    // v0.95 (12) : menu interne de l'onglet Arbre (0 = arbre, 1 = ligne de vie).
    var vueArbre by rememberMemo("e_vue_arbre", 0)
    // v0.143 : sous-ecrans hisses ici pour faire partie de la pile de retour.
    // v0.181 : le menu par defaut du Journal est « 5 du jour » (vue 3), a l'ouverture comme a chaque appui sur Journal.
    var vueJournal by rememberMemo("e_vue_journal", 3)
    var vueStat by rememberMemo("e_vue_stat", 0)
    // v0.185 : une note demandee depuis une fiche ou une recherche ouvre Sources > Notes (v0.205).
    val modeleNotesApp = LocalModeleNotes.current
    val noteDemandee = modeleNotesApp?.demande
    LaunchedEffect(noteDemandee) {
        if (noteDemandee != null) {
            MemoireEcrans.valeurs["src_vue"] = 1 // v0.205 : les Notes sont dans Sources
            ficheHorsListe = false
            onIdOuvert(0L)
            choisirOnglet(4)
        }
    }
    var outilOuvert by rememberMemo("e_outil", 0)
    val sousCourant = when (onglet) {
        1 -> vueJournal * 10 + vueStat
        2 -> vueArbre
        3 -> outilOuvert
        else -> 0
    }
    // v0.141 : retour arriere unique et systematique. Chaque changement d'ecran
    // (onglet ou fiche) empile l'ecran quitte ; la fleche (et le bouton retour du
    // telephone) revient TOUJOURS vers l'ecran precedemment ouvert. D'abord on
    // ferme ce qui est ouvert par-dessus (choix d'une personne, edition, saisie).
    @Suppress("UNCHECKED_CAST")
    val pileEcrans = remember { MemoireEcrans.valeurs.getOrPut("e_pile") { androidx.compose.runtime.mutableStateListOf<Long>() } as androidx.compose.runtime.snapshots.SnapshotStateList<Long> }
    var dernierEcran by rememberMemo("e_dernier", codeEcran(onglet, idOuvert, sousCourant))
    var retourEnCours by remember { mutableStateOf(false) }
    LaunchedEffect(onglet, idOuvert, sousCourant) {
        val courant = codeEcran(onglet, idOuvert, sousCourant)
        if (courant != dernierEcran) {
            if (!retourEnCours) ajouterEcran(pileEcrans, dernierEcran)
            dernierEcran = courant
        }
        retourEnCours = false
    }
    val retourArriere: () -> Unit = {
        when {
            pickerRole.isNotEmpty() -> onPickerRole("")
            editionOuverte -> onEditionOuverte(false)
            sourceSaisieOuverte -> sourceSaisieOuverte = false
            acteRapideOuvert -> acteRapideOuvert = false
            saisieOuverte && saisieType != null -> saisieType = null
            else -> {
                val cible = depilerEcran(pileEcrans, codeEcran(onglet, idOuvert, sousCourant))
                if (cible != null) {
                    val o = ongletDeCode(cible)
                    val sous = sousDeCode(cible)
                    var id = idDeCode(cible)
                    if (id != 0L && personneParId(personnes, id) == null) id = 0L
                    retourEnCours = codeEcran(o, id, sous) != codeEcran(onglet, idOuvert, sousCourant)
                    idToucheArbre = 0L
                    when (o) {
                        1 -> { vueJournal = sous / 10; vueStat = sous % 10 }
                        2 -> vueArbre = if (sous == 1) 0 else sous
                        3 -> outilOuvert = sous
                    }
                    choisirOnglet(o)
                    onIdOuvert(id)
                } else if (idOuvert != 0L) {
                    onIdOuvert(0L)
                }
            }
        }
    }
    val peutRetourner = pickerRole.isNotEmpty() || editionOuverte || sourceSaisieOuverte || acteRapideOuvert || (saisieOuverte && saisieType != null) ||
        pileEcrans.isNotEmpty() || idOuvert != 0L
    BackHandler(enabled = peutRetourner) { retourArriere() }

    val ouverte = personneParId(personnes, idOuvert)
    LaunchedEffect(idOuvert) { if (idOuvert != 0L) derniereOuverte = idOuvert }
    // v0.207 : ouverture d'une fiche = consultation (suivi local pour la fonction anti-routine du Journal).
    val suiviActivite = if (SUIVI_ACTIVITE_ACTIF) LocalModeleNegatives.current else null
    if (SUIVI_ACTIVITE_ACTIF) LaunchedEffect(idOuvert) { if (idOuvert != 0L) suiviActivite?.noterActivite(idOuvert, true) }
    var menuGedcom by remember { mutableStateOf(false) }
    var aidePremiersPas by remember { mutableStateOf(false) }
    var aideGlossaire by remember { mutableStateOf(false) }
    var aideHeredis by remember { mutableStateOf(false) }
    var exclureVivants by remember { mutableStateOf(false) }
    // G\u00E9n\u00E9aPoche 3 : double export GEDCOM (5.5.1 pour Heredis, ou
    // 7.0.18, derni\u00E8re version du standard au 01/11/2026).
    var formatGedcom by remember { mutableStateOf("5.5.1") }
    // 12.2 : export GEDCOM chiffr\u00E9 (.gpged) avec phrase secr\u00E8te, et
    // rappel de suppression du fichier envoy\u00E9.
    var exportChiffre by remember { mutableStateOf(false) }
    var demandePhraseGedcom by remember { mutableStateOf(false) }
    var phraseSecreteGed by remember { mutableStateOf("") }
    var gedPhraseEnAttente by remember { mutableStateOf("") }
    var gedChiffreBranche by remember { mutableStateOf(false) }
    var confirmeVider by remember { mutableStateOf(false) }
    // G3-19 : retours utilisateur en Snackbar (plus de dialogue "Information"),
    // avec "Annuler" apres une suppression de personne.
    val etatSnackbar = remember { SnackbarHostState() }
    LaunchedEffect(message) {
        if (message.isNotEmpty()) {
            val apresSuppression = message == "Personne supprim\u00E9e." && annulationPossible
            // v0.175 : Annuler aussi apres un enregistrement (evenement
            // libre, saisie rapide) tant que l'annulation est en attente.
            val apresEnregistrement = !apresSuppression && annulationEnregistrementPossible &&
                message.startsWith("\u00C9v\u00E9nement enregistr")
            val resultat = etatSnackbar.showSnackbar(
                message,
                actionLabel = if (apresSuppression || apresEnregistrement) "Annuler" else null,
                duration = SnackbarDuration.Short
            )
            onMessage("")
            if (resultat == SnackbarResult.ActionPerformed) {
                if (apresSuppression) onAnnulerSuppression() else onAnnulerEnregistrement()
            } else if (apresSuppression) {
                onPurgerAnnulation()
            }
        }
    }

    // v0.148 : la fenetre d'edition d'une personne est aussi affichable DANS la
    // demi-zone basse de la Saisie (enLigne), l'image restant visible au-dessus.
    val afficherEdition: @Composable (Boolean) -> Unit = { enLigne ->
        // G2-18 residuel : identifiant alloue UNE seule fois par ouverture du
        // dialogue, strictement croissant (compteur persistant).
        val idNouvellePersonne = remember { prochainId() }
        key(editionCible?.id ?: idNouvellePersonne) {
        DialogueEdition(
            cible = editionCible,
            idNouvelle = idNouvellePersonne,
            // v0.107 : proposition systematique de fiche existante (nom + DATES).
            personnes = personnes,
            onOuvrirExistante = { q -> onEditionCible(q); onEditionOuverte(true) },
            onValider = { p2 ->
                if (editionCible == null) {
                    // Contr\u00F4le anti-doublon : une fiche portant d\u00E9j\u00E0 le m\u00EAme
                    // couple nom + pr\u00E9noms n'est JAMAIS recr\u00E9\u00E9e (insensible \u00E0 la casse).
                    // v0.77 : un VRAI doublon = m\u00EAme nom, m\u00EAmes pr\u00E9noms ET
                    // m\u00EAme date de naissance. Sinon c'est un homonyme : la
                    // nouvelle fiche est cr\u00E9\u00E9e.
                    val doublon = personnes.firstOrNull { q ->
                        // v0.124 : meme comparaison que l'anti-doublon de la saisie d'acte
                        // (casse, accents, tirets, ordre des prenoms ignores).
                        cleNom(q.nom) == cleNom(p2.nom) &&
                        clePrenomsNom(q.prenoms) == clePrenomsNom(p2.prenoms) &&
                        q.dateNaissance.isNotBlank() && p2.dateNaissance.isNotBlank() &&
                        q.dateNaissance == p2.dateNaissance
                    }
                    if (doublon != null) {
                        onMessage(
                            "Cette personne existe d\u00E9j\u00E0 (m\u00Eame nom, m\u00Eames pr\u00E9noms, m\u00Eame date de naissance) : " + doublon.titre() +
                            ". Ouvrir sa fiche pour la compl\u00E9ter (aucun doublon dans la base)."
                        )
                        return@DialogueEdition
                    }
                    (personnes as? MutableList<Personne>)?.add(p2)
                    if (pickerRole.isNotEmpty()) {
                        lier(pickerRole, p2.id)
                        onEditionOuverte(false)
                        return@DialogueEdition
                    }
                } else {
                    (personnes as? MutableList<Personne>)?.let { l ->
                        val i = l.indexOfFirst { q -> q.id == p2.id }
                        if (i >= 0) l[i] = p2
                    }
                }
                enregistrer()
                onEditionOuverte(false)
            },
            enLigne = enLigne,
            onAnnuler = { onEditionOuverte(false) },
            onSupprimer = {
                editionCible?.let { onConfirmSuppression(it) }
                onEditionOuverte(false)
            }
        )
        }
        }

    if (ouverte == null) {
        Scaffold(
            snackbarHost = { SnackbarHost(etatSnackbar) },
            topBar = {
                // v0.101 : sur l'onglet Saisie le titre est masque : seule la
                // barre des onglets reste, pour un maximum de place.
                if (!saisieOuverte) {
                TopAppBar(
                    navigationIcon = {
                        // v0.141 : fleche de retour sur chaque ecran.
                        IconButton(onClick = retourArriere, enabled = peutRetourner) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
                        }
                    },
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(R.drawable.ic_launcher_foreground),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Column {
                                Text("G\u00E9n\u00E9aPoche", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                Text(
                                    "Ma g\u00E9n\u00E9alogie dans ma poche \u2013 v" + versionApplication(LocalContext.current),
                                    fontSize = 11.sp,
                                    color = CouleurSurvol
                                )
                            }
                        }
                    },
                    actions = {
                        // G\u00E9n\u00E9aPoche 5 : l'intitul\u00E9 "GEDCOM" est
                        // remplac\u00E9 par une ic\u00F4ne de param\u00E9trages.
                        IconButton(onClick = { menuGedcom = true }) {
                            Icon(Icons.Filled.Settings, contentDescription = "Param\u00E9trages")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = PaletteGeneaPoche.primary,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White,
                        actionIconContentColor = Color.White
                    ),
                )
                } else {
                    // v0.141 : sur la Saisie (pas de titre) : fine barre avec la fleche.
                    androidx.compose.material3.Surface(color = PaletteGeneaPoche.primary) {
                        Row(
                            Modifier.fillMaxWidth().height(40.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = retourArriere, enabled = peutRetourner) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour", tint = Color.White)
                            }
                        }
                    }
                }
            },
            bottomBar = { BarreOnglets(onglet, toucherOngletBarre) }
        ) { marges ->
            var exportDialogue by remember { mutableStateOf(false) }
            var exportBrancheId by remember { mutableStateOf(0L) }
            var exportTout by remember { mutableStateOf(true) }
            var pickerBranche by remember { mutableStateOf(false) }
            // G1-08 : phrase secrete + lanceurs .gpbak (export et import).
            var phraseSecrete by remember { mutableStateOf("") }
            var phraseEnAttente by remember { mutableStateOf("") }
            var demandePhraseExport by remember { mutableStateOf(false) }
            var demandePhraseImport by remember { mutableStateOf(false) }
            // 12.1 : dialogue de sauvegarde automatique + dossier choisi.
            var dialogueSauvegardeAuto by remember { mutableStateOf(false) }
            var seuilSaisi by remember(dialogueSauvegardeAuto) { mutableStateOf(seuilSauvegarde.toString()) }
            val lanceurDossierSauvegarde = rememberLauncherForActivityResult(
                ActivityResultContracts.OpenDocumentTree()
            ) { uri ->
                picker(false)
                if (uri != null) sauvegardeAuto(uri)
            }
            val lanceurGpbakExport = rememberLauncherForActivityResult(
                ActivityResultContracts.CreateDocument("application/octet-stream")
            ) { uri ->
                picker(false)
                if (uri != null) sauvegarderBase(uri, phraseEnAttente)
            }
            val lanceurGpbakImport = rememberLauncherForActivityResult(
                ActivityResultContracts.OpenDocument()
            ) { uri ->
                picker(false)
                if (uri != null) restaurerSauvegarde(uri, phraseEnAttente)
            }

            val lanceurGedcom = rememberLauncherForActivityResult(
                ActivityResultContracts.CreateDocument("application/octet-stream")
            ) { uri ->
                picker(false)
                if (uri != null) {
                    // 12.2 : phrase en attente = export chiffr\u00E9 (.gpged).
                    val ph = gedPhraseEnAttente
                    gedPhraseEnAttente = ""
                    exporterGedcom(uri, null, exclureVivants, formatGedcom, ph)
                }
            }
            val lanceurGedcomBranche = rememberLauncherForActivityResult(
                ActivityResultContracts.CreateDocument("application/octet-stream")
            ) { uri ->
                picker(false)
                if (uri != null) {
                    val sel = exportBrancheId
                    // 12.2 : phrase en attente = export chiffr\u00E9 (.gpged).
                    val ph = gedPhraseEnAttente
                    gedPhraseEnAttente = ""
                    exporterGedcom(uri, if (sel != 0L) brancheDe(personnes, sel) else null, exclureVivants, formatGedcom, ph)
                }
            }
            val lanceurImport = rememberLauncherForActivityResult(
                ActivityResultContracts.OpenDocument()
            ) { uri ->
                picker(false)
                if (uri != null) importerGedcom(uri)
            }
            if (!charge) {
                Column(Modifier.fillMaxSize().padding(marges).padding(16.dp)) {
                    Text("Chargement\u2026")
                }
            } else if (onglet == 0) {
                if (personnes.isEmpty()) {
                    Column(
                        Modifier.fillMaxSize().padding(marges).padding(16.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        // v0.229 : premier lancement : trois points de depart au lieu d'un simple texte.
                        Text("Bienvenue : la base est vide.", style = MaterialTheme.typography.titleMedium)
                        Text("Trois fa\u00E7ons de commencer :", Modifier.padding(top = 8.dp, bottom = 12.dp))
                        Button(
                            onClick = { onEditionCible(null); onEditionOuverte(true) },
                            Modifier.fillMaxWidth()
                        ) { Text("Cr\u00E9er la premi\u00E8re personne (de cujus, n\u00B0 1)") }
                        OutlinedButton(
                            onClick = { picker(true); lanceurImport.launch(arrayOf("*/*")) },
                            Modifier.fillMaxWidth().padding(top = 8.dp)
                        ) { Text("Importer un fichier GEDCOM (Heredis, Geneanet\u2026)") }
                        OutlinedButton(
                            onClick = { phraseSecrete = ""; demandePhraseImport = true },
                            Modifier.fillMaxWidth().padding(top = 8.dp)
                        ) { Text("Restaurer une sauvegarde (.gpbak)") }
                        Text(
                            "Tout reste sur ce t\u00E9l\u00E9phone, chiffr\u00E9 par le code PIN. L'ic\u00F4ne Param\u00E9trages (en haut) regroupe l'export, les sauvegardes et la s\u00E9curit\u00E9.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 16.dp)
                        )
                    }
                } else {
                    // Onglet PERSONNES : compteur, tri A-Z / Aboville / Branches, index, cartes.
                    // triPersonnes : 0 = A-Z, 1 = Aboville (n croissant), 2 = Branches, 3 = Sosa.
                    // v0.95 (12) : SOSA par d\u00e9faut, puis Aboville, Branches, A-Z.
                    // v0.109 : tris PARESSEUX (calcules seulement si le tri affiche
                    // les utilise) et a cles pre-calculees : taper dans la recherche
                    // ne retrie plus toute la base a chaque frappe.
                    // v0.222 : listes MEMORISEES, recalculees seulement si les donnees changent (VersionDonnees) :
                    // avant, toute la base etait retriee a chaque redessin de l'ecran (chaque frappe, chaque depli).
                    val cleDonnees = VersionDonnees.version * 31 + personnes.size
                    val triees by remember(cleDonnees) { lazy(LazyThreadSafetyMode.NONE) { trierParNom(personnes) } }
                    val etatListe = rememberLazyListState()
                    // A-Z : lettre touchee = FILTRE (seuls les noms qui
                    // commencent par elle sont affiches) ; re-toucher efface.
                    var lettreChoisie by remember { mutableStateOf<Char?>(null) }
                    // Branches : id du grand-parent choisi (filtre), null = tout.
                    // G3-14 : recherche immediate par nom ou lieu.
                    var recherche by remember { mutableStateOf("") }
                    val lettresUtilisees by remember(cleDonnees) { lazy(LazyThreadSafetyMode.NONE) {
                        triees
                            .map { it.nom.trim().uppercase().firstOrNull() ?: '?' }
                            .toSet()
                    } }

                    // Liste affichee selon le tri et les filtres :
                    // A-Z : tout, ou la lettre choisie ; Aboville : n croissant ;
                    // Branches : tout, ou les personnes liees au grand-parent
                    // choisi (par les liens, quel que soit leur nom).
                    // v0.156 : les conjoints (numero + lettre) n'apparaissent ni dans d'Aboville ni dans Branches.
                    // v0.179 : une recherche porte sur TOUTES les fiches, quel que soit l'onglet (Aboville, Autres, lettre).
                    val entrees: List<Any> = remember(cleDonnees, recherche, triPersonnes, lettreChoisie) { if (recherche.isNotBlank()) {
                        triees.toList()
                    } else if (triPersonnes == 0) {
                        if (lettreChoisie == null) {
                            triees.toList()
                        } else {
                            triees.filter { (it.nom.trim().uppercase().firstOrNull() ?: '?') == lettreChoisie }
                        }
                    } else if (triPersonnes == 4) {
                        // v0.101 : menu Autres = TOUTES les personnes sans numero
                        // (ni Sosa ni d'Aboville), classees A-Z.
                        personnes.filter { it.numeroBrut().isEmpty() || estConjointNumerote(it) }
                            .sortedWith(compareBy({ it.nom.trim().uppercase() }, { it.prenoms.trim().uppercase() }))
                    } else {
                        // v0.158 : racines = ancetres Sosa ; chacun se deplie sur place.
                        listeSosa(personnes)
                    } }
                    // G3-14 : la recherche filtre sur nom, prenoms et lieux.
                    val entreesFiltrees: List<Any> = remember(entrees, recherche) { if (recherche.isBlank()) entrees else entrees.filter { entree ->
                        val pers = entree as Personne
                        // v0.124 : insensible aux accents ("lefevre" trouve "Lef\u00E8vre").
                        contientSansAccents(pers.nom + " " + pers.prenoms + " " + pers.lieuNaissance + " " + pers.lieuMariage + " " + pers.lieuDeces + " " +
                            // v0.213 : recherche par DATE (saisie telle quelle ou affichee).
                            listOf(pers.dateNaissance, pers.dateBapteme, pers.dateMariage, pers.dateDeces, pers.dateSepulture).filter { it.isNotBlank() }
                                .joinToString(" ") { it + " " + dateAffichee(it.trim()) }, recherche.trim())
                    } }
                    // G3-14 : en tri A-Z, sans filtre ni recherche, un
                    // en-tete collant par lettre guide le defilement.
                    val entreesListe: List<Any> = remember(entreesFiltrees, triPersonnes, lettreChoisie, recherche, sosaRegroupe, gensRepliees, signalPersonnes, pistes.size) { if (triPersonnes == 0 && lettreChoisie == null && recherche.isBlank()) {
                        val resultat = mutableListOf<Any>()
                        var derniereLettre: Char? = null
                        entreesFiltrees.forEach { entree ->
                            val pers = entree as Personne
                            val lettre = pers.nom.trim().uppercase().firstOrNull() ?: '?'
                            if (lettre != derniereLettre) {
                                resultat.add(lettre)
                                derniereLettre = lettre
                            }
                            resultat.add(pers)
                        }
                        resultat
                    } else if (triPersonnes == 3 && recherche.isBlank() && sosaRegroupe) {
                        // v0.210 : Sosa regroupes par GENERATION ; v0.213 : en-tetes repliables, nombre de personnes et d'indicateurs.
                        val resultat = mutableListOf<Any>()
                        val effectifs = entreesFiltrees.map { generationDe(it as Personne) }.groupingBy { it }.eachCount()
                        val recherchesParPers = pistes.filter { !it.faite }.groupingBy { it.personneId }.eachCount()
                        val indicParGen = HashMap<Int, Int>()
                        entreesFiltrees.forEach { e ->
                            val q = e as Personne
                            val gq = generationDe(q)
                            if (gq != null) indicParGen[gq] = (indicParGen[gq] ?: 0) + (recherchesParPers[q.id] ?: 0)
                        }
                        var derniere: Int? = -1
                        entreesFiltrees.forEach { entree ->
                            val pers = entree as Personne
                            val g = generationDe(pers)
                            if (g != derniere && g != null) {
                                resultat.add(EnteteGen(g, titreGeneration(g), effectifs[g] ?: 0, indicParGen[g] ?: 0))
                                derniere = g
                            }
                            if (g == null || g !in gensRepliees) resultat.add(pers)
                        }
                        resultat
                    } else {
                        entreesFiltrees
                    } }

                    Column(Modifier.fillMaxSize().padding(marges)) {
                        // G3-14 : recherche par nom ou lieu.
                        OutlinedTextField(
                            value = recherche,
                            onValueChange = { recherche = it },
                            placeholder = { Text("Rechercher un nom ou un lieu") },
                            singleLine = true,
                            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                            trailingIcon = {
                                if (recherche.isNotEmpty()) {
                                    Icon(Icons.Filled.Close, contentDescription = "Effacer la recherche", Modifier.clickable { recherche = "" })
                                }
                            },
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                        // Compteur et tris FIGES en haut de l'ecran.
                        Row(
                            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                                // v0.214 : un seul bouton « Sosa (n) » : les Sosa regroupes par generation.
                                FilterChip(
                                    selected = triPersonnes == 3,
                                    onClick = { triPersonnes = 3; sosaRegroupe = true },
                                    label = { Text("Sosa (" + personnes.count { estSosa(it) } + ")") }
                                )
                                Spacer(Modifier.width(8.dp))
                                FilterChip(
                                    selected = triPersonnes == 0,
                                    onClick = { triPersonnes = 0 },
                                    label = { Text("A\u2013Z (" + personnes.size + ")") }
                                )
                                Spacer(Modifier.width(8.dp))
                                // v0.101 : Autres = personnes sans n\u00B0 (Sosa / d'Aboville).
                                FilterChip(
                                    selected = triPersonnes == 4,
                                    onClick = { triPersonnes = 4 },
                                    label = { Text("Autres (" + personnes.count { it.numeroBrut().isEmpty() || estConjointNumerote(it) }.toString() + ")") }
                                )
                        }
                        // Index alphabetique ou 4 branches : FIGE aussi.
                        Row(
                            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp, vertical = 2.dp)
                        ) {
                                if (triPersonnes == 0) {
                                    // Alphabet complet, resserre pour tenir d'un coup d'oeil :
                                    // lettres inutilisees grisees.
                                    ('A'..'Z').forEach { lettre ->
                                        val utilisee = lettresUtilisees.contains(lettre)
                                        val active = lettreChoisie == lettre
                                        Text(
                                            lettre.toString(),
                                            Modifier
                                                .heightIn(min = 48.dp)
                                                .clickable(enabled = utilisee) {
                                                    lettreChoisie = if (active) null else lettre
                                                }
                                                .background(if (active) CouleurVert else Color.Transparent)
                                                .padding(horizontal = 4.dp, vertical = 2.dp),
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (active) Color.White else if (utilisee) CouleurVertFonce else CouleurInactif
                                        )
                                    }
                                }
                            }
                        if (deuxColonnes && triPersonnes != 3) {
                            // G3-17 : tablette ou paysage, grille a deux
                            // colonnes avec les memes cles stables.
                            LazyVerticalGrid(
                                columns = GridCells.Fixed(2),
                                modifier = Modifier.fillMaxWidth().weight(1f).padding(vertical = 4.dp)
                            ) {
                                entreesFiltrees.forEach { entree ->
                                    val p = entree as Personne
                                    item(key = p.id, contentType = "personne") {
                                        CartePersonne(
                                            p,
                                            onOuvrir = { ficheHorsListe = false; onIdOuvert(p.id) },
                                            onSupprimer = { onConfirmSuppression(p) },
                                            recherchesOuvertes = recParPersonne[p.id] ?: 0,
                                            sosa = triPersonnes == 3
                                        )
                                    }
                                }
                            }
                        } else {
                        LazyColumn(
                            Modifier.fillMaxWidth().weight(1f).padding(vertical = 4.dp),
                            state = etatListe
                        ) {
                            // G3-14 : cles stables (id) et en-tetes de lettre
                            // collants en tri A-Z.
                            entreesListe.forEach { entree ->
                                when (entree) {
                                    is Char -> stickyHeader(key = "lettre_" + entree, contentType = "lettre") {
                                        Text(
                                            entree.toString(),
                                            Modifier
                                                .fillMaxWidth()
                                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                                .padding(horizontal = 12.dp, vertical = 2.dp),
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.titleSmall
                                        )
                                    }
                                    is EnteteGen -> stickyHeader(key = "gen_" + entree.g, contentType = "generation") {
                                        val ouvertG = entree.g !in gensRepliees
                                        Text(
                                            (if (ouvertG) "\u25BE " else "\u25B8 ") + entree.titre + " : " + entree.nb + " / " + (1L shl entree.g) +
                                                (if (entree.indicateurs > 0) " \u00B7 " + entree.indicateurs + " recherche" + (if (entree.indicateurs > 1) "s" else "") + " ouverte" + (if (entree.indicateurs > 1) "s" else "") else ""),
                                            Modifier
                                                .fillMaxWidth()
                                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                                .clickable { gensRepliees = if (entree.g in gensRepliees) gensRepliees - entree.g else gensRepliees + entree.g }
                                                .padding(horizontal = 12.dp, vertical = 8.dp),
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            style = MaterialTheme.typography.titleSmall
                                        )
                                    }
                                    is String -> stickyHeader(key = "gen_" + entree, contentType = "generation") {
                                        Text(
                                            entree,
                                            Modifier
                                                .fillMaxWidth()
                                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                                .padding(horizontal = 12.dp, vertical = 4.dp),
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            style = MaterialTheme.typography.titleSmall
                                        )
                                    }
                                    else -> item(key = (entree as Personne).id, contentType = "personne") {
                                        val p = entree as Personne
                                        if (triPersonnes == 3) {
                                            Box(Modifier.padding(horizontal = 12.dp)) {
                                                NoeudAboville(
                                                    p, personnes, p.id.toString(), ouvertsAboville,
                                                    onBascule = { ch -> ouvertsAboville = if (ch in ouvertsAboville) ouvertsAboville - ch else ouvertsAboville + ch },
                                                    onFiche = { q -> ficheHorsListe = false; onIdOuvert(q.id) },
                                                    recherches = recParPersonne
                                                )
                                            }
                                        } else
                                        CartePersonne(
                                            p,
                                            onOuvrir = { ficheHorsListe = false; onIdOuvert(p.id) },
                                            onSupprimer = { onConfirmSuppression(p) },
                                            recherchesOuvertes = recParPersonne[p.id] ?: 0,
                                            sosa = triPersonnes == 3
                                        )
                                    }
                                }
                            }
                            if (entreesListe.isEmpty()) {
                                item {
                                    Text(
                                        "Aucun r\u00E9sultat pour \u00AB " + recherche.trim() + " \u00BB.",
                                        Modifier.fillMaxWidth().padding(16.dp),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            item { Spacer(Modifier.height(12.dp)) }
                        }
                        }
                    }
                }
            } else if (onglet == 2) {
                // G3-03 : marges du Scaffold (barre du haut, barre du bas)
                // appliquees aussi a ces onglets.
                Column(Modifier.fillMaxSize().padding(marges)) {
                    // v0.95 (12) : menu en haut, comme le menu Personnes.
                    BarreIcones(
                        buildList {
                            add(EntreeIcone("\uD83C\uDF33", "Arbre", vueArbre == 0 || vueArbre == 8) { vueArbre = 0 })
                            // v0.186 : bascule arbre ascendant <-> arbre descendant.
                            if (vueArbre == 0 || vueArbre == 8) {
                                add(EntreeIcone("\u21C5", if (vueArbre == 8) "Descendant" else "Ascendant", vueArbre == 8) { vueArbre = if (vueArbre == 8) 0 else 8 })
                            }
                            add(EntreeIcone("\uD83C\uDF05", "\u00C9ventail", vueArbre == 2) { vueArbre = 2 })
                            add(EntreeIcone("\u23F3", "Sablier", vueArbre == 3) { vueArbre = 3 })
                            add(EntreeIcone("\uD83D\uDD17", "Parent\u00E9", vueArbre == 4) { vueArbre = 4 })
                            add(EntreeIcone("\uD83C\uDFDB\uFE0F", "Histoire", vueArbre == 5) { vueArbre = 5 })
                            add(EntreeIcone("\uD83D\uDC6A", "Descendance", vueArbre == 6) { vueArbre = 6 })
                            add(EntreeIcone("\uD83D\uDCCA", "Compl\u00E9tude", vueArbre == 7) { vueArbre = 7 })
                        },
                        Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                    FilAriane(
                        "Arbre",
                        when (vueArbre) {
                            0 -> "Arbre ascendant"; 8 -> "Arbre descendant"; 2 -> "\u00C9ventail"; 3 -> "Sablier"; 4 -> "Parent\u00E9"
                            5 -> "Frise historique"; 6 -> "Descendance"; 7 -> "Compl\u00E9tude"; else -> ""
                        }
                    )
                    Box(Modifier.weight(1f).fillMaxWidth()) {
                        if (vueArbre == 0) {
                            EcranArbre(
                                personnes = personnes,
                                idCentre = arbreCentre,
                                // v0.97 : toucher une carte centre seulement
                                // (mémorise la personne) ; l'appui long
                                // ouvre la fiche.
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it); onOnglet(0) },
                                onCentrerSur = { onArbreCentre(it); idToucheArbre = it }
                            )
                        } else if (vueArbre == 2) {
                            // v0.142 : meme comportement qu'au toucher de l'arbre.
                            EcranEventail(
                                personnes = personnes,
                                idCentre = arbreCentre,
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it); onOnglet(0) },
                                onCentrerSur = { onArbreCentre(it); idToucheArbre = it }
                            )
                        } else if (vueArbre == 3) {
                            EcranSablier(
                                personnes = personnes,
                                idCentre = arbreCentre,
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it); onOnglet(0) },
                                onCentrerSur = { onArbreCentre(it); idToucheArbre = it }
                            )
                        } else if (vueArbre == 8) {
                            EcranArbreDescendant(
                                personnes = personnes,
                                idCentre = arbreCentre,
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it); onOnglet(0) },
                                onCentrerSur = { onArbreCentre(it); idToucheArbre = it }
                            )
                        } else if (vueArbre == 6) {
                            EcranDescendance(
                                personnes = personnes,
                                idCentre = arbreCentre,
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it); onOnglet(0) },
                                onCentrerSur = { onArbreCentre(it); idToucheArbre = it }
                            )
                        } else if (vueArbre == 7) {
                            EcranCompletude(
                                personnes = personnes,
                                idCentre = arbreCentre,
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it); onOnglet(0) },
                                onCentrerSur = { onArbreCentre(it); idToucheArbre = it }
                            )
                        } else if (vueArbre == 4) {
                            EcranParenteVue(
                                personnes = personnes,
                                idCentre = arbreCentre,
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it); onOnglet(0) },
                                onCentrerSur = { onArbreCentre(it); idToucheArbre = it }
                            )
                        } else {
                            EcranFrise(
                                personnes = personnes,
                                idChoisie = arbreCentre,
                                onOuvrir = { ficheHorsListe = true; onIdOuvert(it) },
                                onChoisir = { onArbreCentre(it) },
                                histoire = vueArbre == 5
                            )
                        }
                    }
                }
            } else if (onglet == 3) {
                // v0.95 (12) : la Boite a outils devient un onglet.
                Box(Modifier.fillMaxSize().padding(marges)) {
                EcranOutils(
                    personnes = personnes,
                    onAjouterNote = { id, texte ->
                        val cible = personneParId(personnes, id)
                        if (cible != null) {
                            cible.notesLibres = (if (cible.notesLibres.isBlank()) texte else cible.notesLibres.trim() + "\n" + texte).trim()
                            enregistrer()
                        }
                    },
                    enOnglet = true,
                    onOuvrirPersonne = { ficheHorsListe = true; onIdOuvert(it) },
                    outil = outilOuvert,
                    onOutil = { outilOuvert = it },
                    onPicker = { picker(it) },
                    personneDefautId = if (idOuvert != 0L) idOuvert else derniereOuverte
                )
                }
            } else if (onglet == 5) {
                // v0.101 : onglet Saisie : l'ecran scinde est dessine plus bas.
                Box(Modifier.fillMaxSize().padding(marges))
            } else if (onglet == 4) {
                // v0.95 (12) : le Carnet de sources s'affiche comme les autres
                // onglets (barre de navigation toujours visible).
                Box(Modifier.fillMaxSize().padding(marges)) {
                EcranSources(
                    personnes = personnes,
                    sources = sources,
                    citations = citations,
                    onCreerSource = creerSource,
                    onEnregistrerSource = enregistrerSource,
                    onSupprimerSource = supprimerSource,
                    onEnregistrerCitation = enregistrerCitation,
                    onSupprimerCitation = supprimerCitation,
                    onOuvrirPersonne = { id -> ficheHorsListe = true; onIdOuvert(id) },
                    notes = {
                        val modeleNotes = LocalModeleNotes.current
                        if (modeleNotes != null) EcranNotes(
                            modele = modeleNotes, personnes = personnes, pistes = pistes, sources = sources,
                            notesLibres = notesLibres, onNotesLibres = { sauverNotesLibres(it) }, onSauver = enregistrer,
                            onOuvrirPersonne = { id -> ficheHorsListe = true; onIdOuvert(id) },
                            onOuvrirRecherche = { ps ->
                                actionFicheEnAttente = actionPourCategorie(ps.categorie)
                                onIdOuvert(ps.personneId)
                            },
                            onOuvrirSources = { }
                        )
                    }
                )
                }
            } else {
                Box(Modifier.fillMaxSize().padding(marges)) {
                EcranJournal(
                    pistes = pistes,
                    personnes = personnes,
                    onSupprimer = { supprimerPiste(it) },
                    onOuvrirPersonne = { ficheHorsListe = true; onIdOuvert(it) },
                    onSauver = enregistrer,
                    onFusionner = { gardeId, supprimeId -> fusionner(gardeId, supprimeId) },
                    gardes = doublonsGardes,
                    onGarderDeux = { a, b -> garderDoublon(a, b) },
                    anomaliesIgnorees = anomaliesIgnorees,
                    onIgnorerAnomalie = { cle -> ignorerAnomalie(cle) },
                    onReafficherAnomalies = { reafficherAnomalies() },
                    notesLibres = notesLibres,
                    onNotesLibres = { sauverNotesLibres(it) },
                    onOuvrirRecherche = { ps ->
                        actionFicheEnAttente = actionPourCategorie(ps.categorie)
                        onIdOuvert(ps.personneId)
                    },
                    onCorrigerLieu = { id, champ, valeur -> corrigerLieu(id, champ, valeur) },
                    citations = citations,
                    idChoisie = arbreCentre,
                    onChoisirGeo = { onArbreCentre(it) },
                    onOuvrirGeo = { onIdOuvert(it); onArbreCentre(it) },
                    onOuvrirBio = { actionFicheEnAttente = "bio"; onIdOuvert(it); onArbreCentre(it) },
                    vueJournal = vueJournal,
                    onVueJournal = { vueJournal = it },
                    vueStat = vueStat,
                    onVueStat = { vueStat = it },
                    onAjouterTache = { ps -> (pistes as? MutableList<Piste>)?.add(ps); enregistrer() },
                    sources = sources,
                    onOuvrirSources = { choisirOnglet(4) }
                )
                }
            }

            if (exportDialogue) {
                AlertDialog(
                    onDismissRequest = { exportDialogue = false },
                    title = { Text("Exporter en GEDCOM") },
                    text = {
                        Column {
                            Text("Quelles personnes exporter ?")
                            Spacer(Modifier.height(8.dp))
                            Row {
                                FilterChip(
                                    selected = exportTout,
                                    onClick = { exportTout = true },
                                    label = { Text("Toutes (" + personnes.size.toString() + ")") }
                                )
                                Spacer(Modifier.width(8.dp))
                                FilterChip(
                                    selected = !exportTout,
                                    onClick = { exportTout = false },
                                    label = { Text("Une branche") }
                                )
                            }
                            if (!exportTout) {
                                val c = personneParId(personnes, exportBrancheId)
                                OutlinedButton(onClick = { pickerBranche = true }, Modifier.padding(top = 8.dp)) {
                                    Text(if (c == null) "Choisir la personne centrale" else "Branche de " + libelleUnique(c))
                                }
                            }
                            Text(
                                "Format GEDCOM :",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Row {
                                FilterChip(
                                    selected = formatGedcom == "5.5.1",
                                    onClick = { formatGedcom = "5.5.1" },
                                    label = { Text("5.5.1 (Heredis)") }
                                )
                                Spacer(Modifier.width(8.dp))
                                FilterChip(
                                    selected = formatGedcom == "7.0.18",
                                    onClick = { formatGedcom = "7.0.18" },
                                    label = { Text("7.0.18") }
                                )
                            }
                            Text(
                                "Le fichier .ged cr\u00E9\u00E9 est importable dans Heredis (GEDCOM 5.5.1) ou compatible GEDCOM 7.0.18.",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = exclureVivants, onCheckedChange = { exclureVivants = it })
                                Text("Exclure les personnes vivantes (sans d\u00E9c\u00E8s, n\u00E9es il y a moins de 100 ans)", style = MaterialTheme.typography.bodySmall)
                            }
                            // 12.2 : coche d'export chiffr\u00E9 (.gpged).
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = exportChiffre, onCheckedChange = { exportChiffre = it })
                                Text("Chiffrer le fichier (.gpged, phrase secr\u00E8te)", style = MaterialTheme.typography.bodySmall)
                            }
                            Text(
                                if (exportChiffre)
                                    "Le fichier .gpged sera chiffr\u00E9 : il ne s'ouvre que dans GeneaPoche (Importer un GEDCOM) avec la phrase secr\u00E8te, jamais dans Heredis."
                                else
                                    "\u26A0\uFE0F Le fichier GEDCOM est EN CLAIR, sans chiffrement : ne le partager qu'avec pr\u00E9caution.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            exportDialogue = false
                            // v0.43 : jamais de fichier cree par un export
                            // lance depuis une base vide.
                            if (personnes.isEmpty()) {
                                onMessage("La base est vide : rien \u00E0 exporter.")
                            } else if (!exportTout && exportBrancheId == 0L) {
                                onMessage("Choisir une personne centrale.")
                            } else if (exportChiffre) {
                                // 12.2 : phrase secr\u00E8te AVANT le choix du fichier.
                                gedChiffreBranche = !exportTout
                                demandePhraseGedcom = true
                            } else if (exportTout) {
                                picker(true)
                                lanceurGedcom.launch(nomFichierExport(versionPourExport, personnes.size, "ged"))
                            } else {
                                picker(true)
                                lanceurGedcomBranche.launch(nomFichierExport(versionPourExport, null, "ged", "branche"))
                            }
                        }) { Text("Exporter") }
                    },
                    dismissButton = {
                        TextButton(onClick = { exportDialogue = false }) { Text("Annuler") }
                    }
                )
            }
            if (pickerBranche) {
                AlertDialog(
                    onDismissRequest = { pickerBranche = false },
                    title = { Text("Branche de quelle personne ?") },
                    text = {
                        Column(Modifier.verticalScroll(rememberScrollState())) {
                            personnes.sortedBy { it.titre() }.forEach { c ->
                                Text(
                                    libelleUnique(c),
                                    Modifier.fillMaxWidth().clickable {
                                        exportBrancheId = c.id
                                        pickerBranche = false
                                    }.padding(vertical = 0.dp),
                                    fontSize = 13.sp, lineHeight = 16.sp
                                )
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { pickerBranche = false }) { Text("Fermer") }
                    }
                )
            }
            // v0.95 (12) : le bouton + ouvre un ecran SCINDE : en haut
            // l'image a transcrire (zoom + deplacement), en bas la saisie
            // (personne complete, actes, source).
            if (saisieOuverte) {
                var imageTranscription by remember { mutableStateOf<android.graphics.Bitmap?>(null) }
                var uriImage by remember { mutableStateOf<Uri?>(null) }
                var zoomImage by remember { mutableStateOf(1f) }
                var decaleImage by remember { mutableStateOf(Offset.Zero) }
                // v0.96 : rotation par pas de 90 degres + reglages
                // luminosite / contraste pour les registres peu lisibles.
                var angleImage by remember { mutableStateOf(0f) }
                var lumiereImage by remember { mutableStateOf(1f) }
                var contrasteImage by remember { mutableStateOf(1f) }
                var reglagesImage by remember { mutableStateOf(false) }
                val contexte = LocalContext.current
                val lanceurImage = rememberLauncherForActivityResult(
                    ActivityResultContracts.PickVisualMedia()
                ) { uri ->
                    picker(false)
                    uriImage = uri
                    // v0.96 : remise a zero des reglages a chaque nouvelle image.
                    zoomImage = 1f
                    decaleImage = Offset.Zero
                    angleImage = 0f
                    lumiereImage = 1f
                    contrasteImage = 1f
                    reglagesImage = false
                    imageSaisiePresente = uri != null
                }
                LaunchedEffect(uriImage) {
                    val u = uriImage
                    if (u == null) {
                        imageTranscription = null
                        return@LaunchedEffect
                    }
                    // v0.104 : decodage HORS du thread principal, taille bornee.
                    imageTranscription = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                        decoderImageReduite(contexte, u)
                    }
                }
                Column(Modifier.fillMaxSize().padding(marges).imePadding()) {
                    // v0.96 : le bandeau (Fermer / Image a transcrire) est
                    // masque des qu'une image est choisie ; des boutons
                    // compacts restent superposes a l'image (fermer,
                    // changer, pivoter, reglages).
                    // v0.101 : plus de bandeau : le bouton de choix de l'image est
                    // DANS la demi-zone blanche du haut.
                    // Zone HAUTE : l'image de reference. v0.96 : le zoom ne
                    // deborde JAMAIS de la demi-zone (clipToBounds) et la
                    // rotation + les reglages lumiere/contraste sont
                    // superposes a l'image.
                    // v0.105 : clavier ouvert -> l'image se reduit pour laisser la
                    // saisie (et le bouton Enregistrer) visible.
                    val clavierOuvert = WindowInsets.ime.getBottom(androidx.compose.ui.platform.LocalDensity.current) > 0
                    Box(
                        Modifier.weight(if (clavierOuvert) 0.35f else 1f).fillMaxWidth()
                            .clipToBounds()
                            .pointerInput(Unit) {
                                detectTransformGestures { _, pan, zoom, _ ->
                                    zoomImage = (zoomImage * zoom).coerceIn(1f, 8f)
                                    decaleImage += pan
                                }
                            }
                            .background(Color.White)
                    ) {
                        val bmp = imageTranscription
                        if (bmp == null) {
                            // v0.101 : demi-ecran COMPLETEMENT BLANC (transcription).
                            Column(
                                Modifier.align(Alignment.Center).padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                OutlinedButton(onClick = {
                                    picker(true)
                                    lanceurImage.launch(androidx.activity.result.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                }) { Text("Image \u00e0 transcrire") }
                                Text(
                                    "L'image (acte, capture d'\u00e9cran) reste affich\u00e9e ici, zoomable, pendant la saisie en bas.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                        } else {
                            // v0.96 : luminosite et contraste via une matrice
                            // de couleurs (sortie = contraste * (lumiere * v)
                            // + 255 * (0.5 - 0.5 * contraste)).
                            val s = lumiereImage * contrasteImage
                            val decalage = 255f * (0.5f - 0.5f * contrasteImage)
                            val imageCompose = remember(bmp) { bmp.asImageBitmap() }
                            val filtreImage = remember(s, decalage) {
                                androidx.compose.ui.graphics.ColorFilter.colorMatrix(
                                    androidx.compose.ui.graphics.ColorMatrix(
                                        floatArrayOf(
                                            s, 0f, 0f, 0f, decalage,
                                            0f, s, 0f, 0f, decalage,
                                            0f, 0f, s, 0f, decalage,
                                            0f, 0f, 0f, 1f, 0f
                                        )
                                    )
                                )
                            }
                            Image(
                                bitmap = imageCompose,
                                contentDescription = "Image \u00e0 transcrire",
                                colorFilter = filtreImage,
                                modifier = Modifier.fillMaxSize().graphicsLayer {
                                    scaleX = zoomImage; scaleY = zoomImage
                                    translationX = decaleImage.x; translationY = decaleImage.y
                                    rotationZ = angleImage
                                }
                            )
                            // Boutons compacts superposes (haut droite).
                            Row(
                                Modifier.align(Alignment.TopEnd).padding(4.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)) {
                                    TextButton(onClick = { angleImage += 90f }) {
                                        Text("Pivoter", fontSize = 11.sp, maxLines = 1)
                                    }
                                }
                                Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)) {
                                    TextButton(onClick = { reglagesImage = !reglagesImage }) {
                                        Text(if (reglagesImage) "Fin r\u00e9glages" else "R\u00e9glages", fontSize = 11.sp, maxLines = 1)
                                    }
                                }
                                Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)) {
                                    TextButton(onClick = {
                                        picker(true)
                                        lanceurImage.launch(androidx.activity.result.PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                    }) {
                                        Text("Changer", fontSize = 11.sp, maxLines = 1)
                                    }
                                }
                                Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)) {
                                    TextButton(onClick = { saisieType = null; imageSaisiePresente = false; onOnglet(0) }) {
                                        Text("\u2190 Fermer", fontSize = 11.sp, maxLines = 1)
                                    }
                                }
                            }
                            // Curseurs de reglage (bas de la zone image).
                            if (reglagesImage) {
                                Column(
                                    Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
                                        .padding(horizontal = 12.dp, vertical = 2.dp)
                                ) {
                                    Text("Lumi\u00e8re", fontSize = 11.sp)
                                    Slider(value = lumiereImage, onValueChange = { lumiereImage = it }, valueRange = 0.5f..2f)
                                    Text("Contraste", fontSize = 11.sp)
                                    Slider(value = contrasteImage, onValueChange = { contrasteImage = it }, valueRange = 0.5f..2f)
                                }
                            }
                        }
                    }
                    // Zone BASSE : la saisie.
                    Box(Modifier.weight(1f).fillMaxWidth()) {
                        if (editionOuverte) {
                            // v0.148 : Personne complete dans la demi-zone basse.
                            afficherEdition(true)
                        } else if (sourceSaisieOuverte) {
                            // v0.148 : Carnet de sources dans la demi-zone basse.
                            Column(Modifier.fillMaxSize()) {
                                TextButton(onClick = { sourceSaisieOuverte = false }) { Text("\u2190 Retour \u00e0 la saisie") }
                                Box(Modifier.weight(1f)) {
                                    EcranSources(
                                        personnes = personnes,
                                        sources = sources,
                                        citations = citations,
                                        onCreerSource = creerSource,
                                        onEnregistrerSource = enregistrerSource,
                                        onSupprimerSource = supprimerSource,
                                        onEnregistrerCitation = enregistrerCitation,
                                        onSupprimerCitation = supprimerCitation,
                                        onOuvrirPersonne = { id -> sourceSaisieOuverte = false; ficheHorsListe = true; onIdOuvert(id) }
                                    )
                                }
                            }
                        } else if (saisieType == null) {
                            Column(Modifier.fillMaxSize()) {
                                // v0.101 : Personne complete et Source au MEME gabarit
                                // que les actes (puces ci-dessous) : trois entrees, un style.
                                Row(
                                    Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = { onEditionCible(null); onEditionOuverte(true) },
                                        Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.Filled.Person, contentDescription = null, Modifier.size(16.dp))
                                        Text("  Personne compl\u00e8te", fontSize = 12.sp, maxLines = 1)
                                    }
                                    OutlinedButton(
                                        onClick = { sourceSaisieOuverte = true },
                                        Modifier.weight(1f)
                                    ) {
                                        Icon(painterResource(R.drawable.ic_sources), contentDescription = null, Modifier.size(16.dp))
                                        Text("  Source", fontSize = 12.sp, maxLines = 1)
                                    }
                                }
                                // v0.175 : saisie rapide (acte minimal en 30 secondes).
                                Row(
                                    Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = { acteRapideOuvert = true },
                                        Modifier.fillMaxWidth()
                                    ) {
                                        Text("  Acte rapide (30 secondes)", fontSize = 12.sp, maxLines = 1)
                                    }
                                }
                                if (acteRapideOuvert) {
                                    DialogueActeRapide(
                                        personnes = personnes,
                                        onEnregistrer = enregistrerActe,
                                        onFermer = { acteRapideOuvert = false }
                                    )
                                }
                                Box(Modifier.weight(1f)) {
                                    EcranSaisie(
                                        personnes = personnes,
                                        onOuvrir = { t, itu -> saisieType = t; saisieIntitulePre = itu; saisieParentEnfant = 0L },
                                        onEnfant = { idParent -> saisieType = "N"; saisieParentEnfant = idParent }
                                    )
                                }
                            }
                        } else {
                            EcranSaisieActe(
                                personnes = personnes,
                                onEnregistrer = enregistrerActe,
                                sources = sources,
                                citations = citations,
                                onCreerSource = creerSource,
                                initial = if (saisieParentEnfant == 0L && idOuvert != 0L && saisieType != "E") {
                                    personneParId(personnes, idOuvert)?.let { cand -> prefillActe(cand, personnes, saisieType, citations = citations) }
                                        ?: ActeSaisie(type = saisieType ?: "N")
                                } else {
                                    ActeSaisie(type = saisieType ?: "N", parentPourEnfant = saisieParentEnfant, intitule = saisieIntitulePre)
                                },
                                onFermer = { saisieType = null; saisieIntitulePre = "" }
                            )
                        }
                    }
                }
            }
            if (menuGedcom) {
                // G3-13 : ModalBottomSheet a la place du dialogue.
                ModalBottomSheet(
                    onDismissRequest = { menuGedcom = false }
                ) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 24.dp)
                            .padding(bottom = 32.dp)
                    ) {
                        Text("Param\u00E9trages", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(personnes.size.toString() + " personnes", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(2.dp))
                        Text("Version " + versionApplication(LocalContext.current), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        // v0.175 : rappel « derniere sauvegarde il y a N jours ».
                        val joursSauvegarde = if (derniereSauvegarde > 0L)
                            ((System.currentTimeMillis() - derniereSauvegarde) / 86400000L).toString() else ""
                        val sauvegardeAncienne = joursSauvegarde.isEmpty() || joursSauvegarde.toInt() >= 30
                        Text(
                            if (joursSauvegarde.isEmpty()) "Aucune sauvegarde .gpbak depuis cette installation."
                            else "Derni\u00e8re sauvegarde il y a " + joursSauvegarde + " jour" + (if (joursSauvegarde == "1") "" else "s") + ".",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = if (sauvegardeAncienne) FontWeight.Bold else null,
                            color = if (sauvegardeAncienne) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TitreSectionMenu("\u00C9changer (GEDCOM)")
                            TextButton(
                                onClick = { menuGedcom = false; exportDialogue = true },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Share, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Exporter (tout ou une branche)")
                                }
                            }
                            TextButton(
                                onClick = { menuGedcom = false; picker(true); lanceurImport.launch(arrayOf("*/*")) },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Importer un GEDCOM (comparer, puis fusionner ou remplacer)")
                                }
                            }
                        TitreSectionMenu("Sauvegardes")
                            TextButton(
                                onClick = { menuGedcom = false; phraseSecrete = ""; demandePhraseExport = true },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.AutoMirrored.Filled.List, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Sauvegarde chiffr\u00E9e (.gpbak)")
                                }
                            }
                            // 12.1 : sauvegarde automatique dans un dossier
                            // choisi + cl\u00E9 de r\u00E9cup\u00E9ration \u00E0 imprimer.
                            TextButton(
                                onClick = { menuGedcom = false; dialogueSauvegardeAuto = true },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.DateRange, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Sauvegarde automatique\u2026")
                                }
                            }
                            TextButton(
                                onClick = { menuGedcom = false; phraseSecrete = ""; demandePhraseImport = true },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Restaurer une sauvegarde (.gpbak)")
                                }
                            }
                            TextButton(
                                onClick = { menuGedcom = false; restaurerImport() },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Refresh, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Restaurer la base d'avant import")
                                }
                            }
                            TextButton(
                                onClick = { menuGedcom = false; restaurerSecours() },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Refresh, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Restaurer la copie de secours (.bak)")
                                }
                            }
                        TitreSectionMenu("S\u00E9curit\u00E9")
                            TextButton(
                                onClick = { menuGedcom = false; changerPin() },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Lock, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Changer le code PIN")
                                }
                            }
                            TextButton(
                                onClick = { menuGedcom = false; reglagesVerrouillage() },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Settings, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("D\u00E9lai de verrouillage")
                                }
                            }
                        TitreSectionMenu("Base")
                            TextButton(
                                onClick = { menuGedcom = false; choisirCujus() },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Person, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("D\u00E9finir le de cujus et son n\u00B0 Sosa")
                                }
                            }
                                        TitreSectionMenu("Aide")
                            TextButton(onClick = { menuGedcom = false; aidePremiersPas = true }, Modifier.fillMaxWidth()) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Info, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Premiers pas")
                                }
                            }
                            TextButton(onClick = { menuGedcom = false; aideHeredis = true }, Modifier.fillMaxWidth()) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Info, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("\u00C9quivalences avec Heredis")
                                }
                            }
                            TextButton(onClick = { menuGedcom = false; aideGlossaire = true }, Modifier.fillMaxWidth()) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Search, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Glossaire")
                                }
                            }
        // v0.229 : la trace du dernier incident passe en bas, rubrique Diagnostic (seulement s'il y en a une).
                        val ctxIncident = LocalContext.current
                        var incident by remember { mutableStateOf(Incidents.lire(ctxIncident)) }
                        if (incident != null) {
                            TitreSectionMenu("Diagnostic")
                            Text("Dernier incident (trace locale, sans donn\u00e9es g\u00e9n\u00e9alogiques) :", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                            androidx.compose.foundation.text.selection.SelectionContainer {
                                Text(incident!!.take(2500), style = MaterialTheme.typography.bodySmall, fontSize = 11.sp)
                            }
                            TextButton(onClick = { Incidents.effacer(ctxIncident); incident = null }) { Text("Effacer cette trace") }
                        }
                        TitreSectionMenu("Zone dangereuse")
                            TextButton(
                                onClick = { menuGedcom = false; confirmeVider = true },
                                Modifier.fillMaxWidth()
                            ) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Delete, contentDescription = null, Modifier.size(20.dp))
                                    Spacer(Modifier.width(8.dp))
                                    Text("Vider la base", color = CouleurRouge)
                                }
                            }
                        TextButton(onClick = { menuGedcom = false }, Modifier.fillMaxWidth()) { Text("Fermer") }
                    }
                }
            }
            if (aidePremiersPas) DialoguePremiersPas(onFermer = { aidePremiersPas = false })
            if (aideGlossaire) DialogueGlossaire(onFermer = { aideGlossaire = false })
            if (aideHeredis) DialogueEquivalencesHeredis(onFermer = { aideHeredis = false })
            // G1-08 : dialogue de phrase secrete (export/import .gpbak).
            if (demandePhraseExport || demandePhraseImport) {
                AlertDialog(
                    onDismissRequest = { demandePhraseExport = false; demandePhraseImport = false; phraseSecrete = "" },
                    title = { Text(if (demandePhraseExport) "Sauvegarde chiffr\u00E9e (.gpbak)" else "Restaurer une sauvegarde (.gpbak)") },
                    text = {
                        Column {
                            Text(
                                if (demandePhraseExport)
                                    "La sauvegarde contiendra toute la base (personnes et journal), chiffr\u00E9e par la phrase secr\u00E8te. Sans elle, le fichier est ind\u00E9chiffrable."
                                else
                                    "Choisir le fichier .gpbak : la base actuelle sera remplac\u00E9e par son contenu.",
                                style = MaterialTheme.typography.bodySmall
                            )
                            OutlinedTextField(
                                value = phraseSecrete,
                                onValueChange = { phraseSecrete = it },
                                label = { Text("Phrase secr\u00E8te (6 caract\u00E8res min.)") },
                                singleLine = true,
                                visualTransformation = PasswordVisualTransformation(),
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                phraseEnAttente = phraseSecrete
                                phraseSecrete = ""
                                if (demandePhraseExport) {
                                    demandePhraseExport = false
                                    picker(true)
                                    lanceurGpbakExport.launch(nomFichierExport(versionPourExport, personnes.size, "gpbak"))
                                } else {
                                    demandePhraseImport = false
                                    picker(true)
                                    lanceurGpbakImport.launch(arrayOf("*/*"))
                                }
                            },
                            enabled = phraseSecrete.length >= 6
                        ) { Text("Continuer") }
                    },
                    dismissButton = {
                        TextButton(onClick = { demandePhraseExport = false; demandePhraseImport = false; phraseSecrete = "" }) { Text("Annuler") }
                    }
                )
            }
            // 12.2 : export GEDCOM chiffr\u00E9 (.gpged) - phrase secr\u00E8te
            // demand\u00E9e AVANT le choix du fichier, comme pour un .gpbak.
            if (demandePhraseGedcom) {
                AlertDialog(
                    onDismissRequest = { demandePhraseGedcom = false; phraseSecreteGed = "" },
                    title = { Text("Export GEDCOM chiffr\u00E9 (.gpged)") },
                    text = {
                        Column {
                            Text(
                                "Le fichier .gpged sera chiffr\u00E9 avec cette phrase secr\u00E8te : il ne s'ouvre que dans GeneaPoche (Param\u00E9trages \u203a Importer un GEDCOM), jamais dans Heredis. Sans la phrase, il est ind\u00E9chiffrable.",
                                style = MaterialTheme.typography.bodySmall
                            )
                            OutlinedTextField(
                                value = phraseSecreteGed,
                                onValueChange = { phraseSecreteGed = it },
                                label = { Text("Phrase secr\u00E8te (6 caract\u00E8res min.)") },
                                singleLine = true,
                                visualTransformation = PasswordVisualTransformation(),
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                            )
                        }
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                gedPhraseEnAttente = phraseSecreteGed
                                phraseSecreteGed = ""
                                demandePhraseGedcom = false
                                picker(true)
                                if (gedChiffreBranche) lanceurGedcomBranche.launch(nomFichierExport(versionPourExport, null, "gpged", "branche")) else lanceurGedcom.launch(nomFichierExport(versionPourExport, personnes.size, "gpged"))
                            },
                            enabled = phraseSecreteGed.length >= 6
                        ) { Text("Continuer") }
                    },
                    dismissButton = {
                        TextButton(onClick = { demandePhraseGedcom = false; phraseSecreteGed = "" }) { Text("Annuler") }
                    }
                )
            }
            // 12.1 : sauvegarde automatique — copie .gpbak dans un dossier
            // choisi apr\u00E8s N modifications (sinon simple rappel), prot\u00E9g\u00E9e
            // par une CL\u00C9 DE R\u00C9CUP\u00C9RATION g\u00E9n\u00E9r\u00E9e par l'application,
            // affich\u00E9e ici et \u00E0 imprimer hors de l'appareil.
            if (dialogueSauvegardeAuto) {
                val pressePapiers = LocalClipboardManager.current
                AlertDialog(
                    onDismissRequest = { dialogueSauvegardeAuto = false },
                    title = { Text("Sauvegarde automatique") },
                    text = {
                        Column(Modifier.verticalScroll(rememberScrollState())) {
                            if (dossierSauvegarde.isEmpty()) {
                                Text(
                                    "Une sauvegarde chiffr\u00E9e (.gpbak) est copi\u00E9e automatiquement dans le dossier choisi apr\u00E8s N modifications enregistr\u00E9es. Sans dossier choisi, un simple rappel s'affiche.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Spacer(Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = seuilSaisi,
                                    onValueChange = { seuilSaisi = it.filter { c -> c.isDigit() }.take(3) },
                                    label = { Text("N modifications (5 \u00E0 500)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Spacer(Modifier.height(4.dp))
                                TextButton(
                                    onClick = {
                                        reglerSeuilSauvegarde(seuilSaisi.toIntOrNull() ?: 25)
                                        picker(true)
                                        lanceurDossierSauvegarde.launch(null)
                                    },
                                    Modifier.fillMaxWidth()
                                ) { Text("Choisir le dossier et activer") }
                            } else {
                                Text(
                                    "Sauvegardes automatiques ACTIV\u00C9ES : une copie .gpbak est cr\u00E9\u00E9e dans le dossier choisi apr\u00E8s " + seuilSauvegarde.toString() + " modifications.",
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = seuilSaisi,
                                    onValueChange = { seuilSaisi = it.filter { c -> c.isDigit() }.take(3) },
                                    label = { Text("N modifications (5 \u00E0 500)") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                TextButton(
                                    onClick = { reglerSeuilSauvegarde(seuilSaisi.toIntOrNull() ?: 25) },
                                    Modifier.fillMaxWidth()
                                ) { Text("Appliquer ce seuil") }
                                TextButton(
                                    onClick = { sauvegardeAutoOff() },
                                    Modifier.fillMaxWidth()
                                ) { Text("D\u00E9sactiver", color = CouleurRouge) }
                            }
                            if (cleRecuperation.isNotEmpty()) {
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    "Cl\u00E9 de r\u00E9cup\u00E9ration (\u00E0 imprimer, hors de l'appareil) :",
                                    fontWeight = FontWeight.Bold
                                )
                                Text(cleRecuperation, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                Text(
                                    "Sans cette cl\u00E9, les sauvegardes automatiques sont ind\u00E9chiffrables. Elle est aussi n\u00E9cessaire pour les restaurer sur un autre appareil.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                TextButton(onClick = { pressePapiers.setText(AnnotatedString(cleRecuperation)) }) {
                                    Text("Copier la cl\u00E9")
                                }
                            } else if (dossierSauvegarde.isNotEmpty()) {
                                Spacer(Modifier.height(8.dp))
                                TextButton(onClick = { afficherCleSauvegarde() }, Modifier.fillMaxWidth()) {
                                    Text("Afficher la cl\u00E9 de r\u00E9cup\u00E9ration")
                                }
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { dialogueSauvegardeAuto = false }) { Text("Fermer") }
                    }
                )
            }
            if (confirmeVider) {
                AlertDialog(
                    onDismissRequest = { confirmeVider = false },
                    title = { Text("Vider toute la base ?") },
                    text = {
                        Text("Toutes les personnes et tout le journal seront d\u00E9finitivement supprim\u00E9s. Confirmer seulement apr\u00E8s avoir export\u00E9 une sauvegarde GEDCOM.")
                    },
                    confirmButton = {
                        TextButton(onClick = {
                            confirmeVider = false
                            viderBase()
                        }) { Text("Oui, tout vider", color = CouleurRouge) }
                    },
                    dismissButton = {
                        TextButton(onClick = { confirmeVider = false }) { Text("Annuler") }
                    }
                )
            }
        }
    } else {
        val p = ouverte
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.weight(1f)) {
                // GÃ©nÃ©aPoche 9 (v0.50) : l'arbre et la ligne de vie se
                // synchronisent AUTOMATIQUEMENT avec la personne de la fiche
                // ouverte.
                LaunchedEffect(p.id) { onArbreCentre(p.id) }
                EcranPersonne(
            personnes = personnes,
            p = p,
            enregistrer = { enregistrer(); suiviActivite?.noterActivite(p.id, false) },
            onOuvrir = { onIdOuvert(it) },
            onRetour = { retourArriere() },
            actionInitiale = actionFicheEnAttente,
            onActionConsommee = { actionFicheEnAttente = null },
            pistes = pistes,
            onSupprimerPiste = { supprimerPiste(it) },
            onModifier = { onEditionCible(p); onEditionOuverte(true) },
            onSupprimer = { onConfirmSuppression(p) },
            onChoisir = { onPickerRole(it) },
            onRetirer = { role, enfantId -> delier(role, enfantId) },
            onDefinirCujus = { definirCujus(p) },
            onNouveauMariage = { nom, prenoms, date, commune, dept ->
                ajouterMariage(nom, prenoms, date, commune, dept)
            },
            onNouveauParent = { role, nom, prenoms -> nouveauParent(role, nom, prenoms) },
            onNouveauTemoin = { type, id, nom, prenoms -> nouveauTemoin(type, id, nom, prenoms) },
            onRetirerTemoin = { type, id -> retirerTemoin(type, id) },
            onBasculerSignature = { type, id -> basculerSignature(type, id) },
            onEtatFamilial = { cle, valeur -> marquerEtatFamilial(p, cle, valeur) },
            onEnregistrerActe = enregistrerActe,
            sources = sources,
            citations = citations,
            onEnregistrerCitation = enregistrerCitation,
            onSupprimerCitation = supprimerCitation,
            onCreerSource = creerSource,
            onNouvelEnfant = { nom, prenoms, sexe, date ->
                ajouterEnfant(nom, prenoms, sexe, date)
            },
            onBasculerEnregistre = { onBasculerEnregistre(it) },
            onValider = { section, valide -> validerInfo(p, section, valide) },
            onValiderIdentite = { etat -> validerIdentite(p, etat) },
            onEditerIdentite = { onEditionCible(p); onEditionOuverte(true) },
            onModifierEvenementLibre = { ev -> majEvenementLibre(p, ev) },
            onSupprimerEvenementLibre = { idEv -> supprimerEvenementLibre(p, idEv) },
            // G\u00E9n\u00E9aPoche 9 : plus de bouton Arbre sur la fiche ;
            // l'arbre et la ligne de vie suivent la fiche ouverte.
        )
            }
            // Menus de l'application TOUJOURS visibles en bas, meme fiche ouverte.
            // Choisir un onglet ferme la fiche et affiche l'onglet demande.
            SnackbarHost(etatSnackbar)
            BarreOnglets(onglet) { o -> if (o == 1) vueJournal = 3; if (saisieOuverte || o == 5) { saisieType = null; saisieParentEnfant = 0L; if (o != 5) { imageSaisiePresente = false; sourceSaisieOuverte = false; acteRapideOuvert = false; if (saisieOuverte) onEditionOuverte(false) } }; if (o == 0 && ficheHorsListe && idOuvert != 0L) { ficheHorsListe = false; onOnglet(0) } else { onOnglet(o); onIdOuvert(0L) } }
        }
    }

    // G3-19 : le message passe par le Snackbar (declare plus haut).

    if (editionOuverte && !(saisieOuverte && ouverte == null)) {
        afficherEdition(false)
    }

    if (pickerRole.isNotEmpty() && ouverte != null) {
        val p = ouverte
        val role = pickerRole
        val tousCandidats = candidatsPourRole(personnes, p, role)
        // v0.177 : recherche par nom ou prénom (liste trop longue avec 5 000 personnes).
        var filtreRole by remember(role) { mutableStateOf("") }
        val trouvesRole = remember(filtreRole, tousCandidats) { filtrerPersonnes(tousCandidats, filtreRole) }
        val candidats = trouvesRole.take(40)
        val titrePicker = when (role) {
            "pere" -> "Choisir le p\u00E8re"
            "mere" -> "Choisir la m\u00E8re"
            "conjoint" -> "Choisir le conjoint"
            "conjointsupp" -> "Ajouter un autre conjoint"
            else -> "Ajouter un enfant"
        }
        AlertDialog(
            onDismissRequest = { onPickerRole("") },
            title = { Text(titrePicker) },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    if (role == "enfant") {
                        OutlinedButton(onClick = {
                            onEditionCible(null)
                            onEditionOuverte(true)
                        }) {
                            Icon(Icons.Filled.Add, contentDescription = null)
                            Text("  Cr\u00E9er une nouvelle personne")
                        }
                        Text(
                            "Ou choisir une personne existante :",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                    if (tousCandidats.size > 8) {
                        OutlinedTextField(
                            value = filtreRole,
                            onValueChange = { filtreRole = it },
                            label = { Text("Rechercher (nom ou prénom)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    if (candidats.isEmpty() && tousCandidats.isNotEmpty()) {
                        Text("Aucune fiche ne correspond.")
                    } else if (candidats.isEmpty()) {
                        Text(
                            when (role) {
                                "pere" -> "Aucun homme disponible (sexe M). Le cr\u00E9er avec le bouton + de la liste, ou renseigner le sexe de sa fiche."
                                "mere" -> "Aucune femme disponible (sexe F). La cr\u00E9er avec le bouton + de la liste, ou renseigner le sexe de sa fiche."
                                else -> "Aucune autre personne disponible. La cr\u00E9er avec le bouton + de la liste."
                            }
                        )
                    } else {
                        if (trouvesRole.size > candidats.size) Text(
                            (trouvesRole.size - candidats.size).toString() + " autres fiches : pr\u00E9ciser la recherche.",
                            fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        candidats.forEach { c ->
                            // v0.79 : liste tres compacte, alignee a gauche,
                            // identifiant unique (titre + N. + D.).
                            Row(
                                Modifier.fillMaxWidth()
                                    .clickable { lier(role, c.id) }
                                    .padding(vertical = 0.dp)
                            ) {
                                Text(
                                    libelleUnique(c),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    fontSize = 13.sp,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { onPickerRole("") }) { Text("Annuler") }
            }
        )
    }

    if (confirmSuppression != null) {
        val cible = confirmSuppression
        AlertDialog(
            onDismissRequest = { onConfirmSuppression(null) },
            title = { Text("Supprimer ?") },
            text = { Text("Supprimer d\u00E9finitivement " + (cible?.titre() ?: "") + " ? Les liens de parent\u00E9 seront retir\u00E9s.") },
            confirmButton = {
                TextButton(onClick = {
                    cible?.let { supprimer(it) }
                    onConfirmSuppression(null)
                }) { Text("Supprimer") }
            },
            dismissButton = {
                TextButton(onClick = { onConfirmSuppression(null) }) { Text("Annuler") }
            }
        )
    }
    }
    }
}

// ---------------------------------------------------------------- Liste : carte personne

// Branche d'un grand-parent : lui, ses conjoints et TOUS ses descendants,
// quel que soit leur nom (les liens font la branche, pas le nom de famille).
fun brancheDe(rootId: Long, personnes: List<Personne>): Set<Long> {
    // v0.155 : ascendants ET descendants du grand-parent, SANS aucun conjoint.
    val res = mutableSetOf<Long>()
    val parId = personnes.associateBy { it.id }
    if (parId[rootId] == null) return res
    res.add(rootId)
    // Ascendants (pere / mere de proche en proche).
    var haut = listOf(rootId)
    while (haut.isNotEmpty()) {
        haut = haut.flatMap { id -> listOfNotNull(parId[id]?.pere, parId[id]?.mere) }
            .filter { it != 0L && it in parId && it !in res }.distinct()
        res.addAll(haut)
    }
    // Descendants (enfants par pere / mere).
    val enfantsDe = HashMap<Long, MutableList<Long>>()
    personnes.forEach { q ->
        if (q.pere != 0L) enfantsDe.getOrPut(q.pere) { mutableListOf() }.add(q.id)
        if (q.mere != 0L) enfantsDe.getOrPut(q.mere) { mutableListOf() }.add(q.id)
    }
    var front = listOf(rootId)
    val desc = mutableSetOf<Long>()
    while (front.isNotEmpty()) {
        val nouveaux = front.flatMap { enfantsDe[it].orEmpty() }.filter { it !in desc && it != rootId }.distinct()
        desc.addAll(nouveaux)
        front = nouveaux
    }
    res.addAll(desc)
    return res
}

@Composable
// v0.215 : plus de coche « identite certifiee » ; liste Sosa : nombre de recherches ouvertes ; listes AZ et Autres :
// indicateurs (renseignements n/N) et ni croix de suppression ni coche.
fun CartePersonne(p: Personne, onOuvrir: () -> Unit, onSupprimer: () -> Unit, recherchesOuvertes: Int = 0, sosa: Boolean = true) {
    // Tout l'encadre rose pale (femme) ou bleu pale (homme), neutre sinon.
    val couleurCarte = when (p.sexe) {
        "F" -> CouleurRosePale
        "M" -> CouleurBleuPale
        else -> CouleurNeutrePale
    }
    Card(
        Modifier.fillMaxWidth()
            .heightIn(min = 48.dp)
            .padding(horizontal = 12.dp, vertical = 4.dp)
            .clickable { onOuvrir() },
        colors = CardDefaults.cardColors(containerColor = couleurCarte)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Vignette : rond au NUMERO (Sosa ou d'Aboville) ; PASTILLE
            // VIDE si la personne n'est ni Sosa ni d'Aboville (G\u00E9n\u00E9aPoche 5).
            val vignette = p.numeroAffiche()
            val couleurAvatar = when (p.sexe) {
                "F" -> CouleurRose
                "M" -> CouleurBleu
                else -> CouleurNeutreDoux
            }
            Box(
                Modifier.size(40.dp).clip(CircleShape).background(couleurAvatar),
                contentAlignment = Alignment.Center
            ) {
                if (vignette.isNotEmpty()) {
                    Text(
                        vignette,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        fontSize = when {
                            vignette.length <= 3 -> 15.sp
                            vignette.length <= 5 -> 12.sp
                            else -> 12.sp
                        },
                        maxLines = 1
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    p.titre(),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                val n = dateAffichee(p.dateNaissance.trim())
                val m = dateAffichee(p.dateMariage.trim())
                val d = dateAffichee(p.dateDeces.trim())
                if (n.isNotEmpty() || m.isNotEmpty() || d.isNotEmpty()) {
                    val morceaux = mutableListOf<String>()
                    if (n.isNotEmpty()) morceaux.add("N. " + n)
                    if (m.isNotEmpty()) morceaux.add("M. " + m)
                    if (d.isNotEmpty() && decesAffichable(p)) morceaux.add("D. " + d)
                    Text(morceaux.joinToString("  \u2013  "), style = MaterialTheme.typography.bodySmall)
                }
            }
            // G\u00E9n\u00E9aPoche 5 : \u00E9tiquette des renseignements
            // (date + commune de N, M, D au maximum selon l'\u00E2ge),
            // rouge (0) \u00E0 vert (total).
            // v0.84 : indicateur IDENTIQUE \u00E0 la fiche - sur 6 (N, M, D)
            // pour tous, sur 4 (N, D) pour un d\u00E9c\u00E9d\u00E9 avant 25 ans,
            // sur 2 (N) pour un vivant de moins de 30 ans.
            // v0.214 : nombre de RECHERCHES OUVERTES de la personne (rien d'affiche s'il n'y en a pas).
            if (!sosa) {
                val (nInd, totalInd) = indicateurPersonne(p)
                Surface(shape = RoundedCornerShape(50), color = couleurCompteur(nInd, totalInd)) {
                    Text("  " + nInd.toString() + "/" + totalInd.toString() + "  ", color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(4.dp))
            }
            if (recherchesOuvertes > 0) Surface(
                shape = RoundedCornerShape(50),
                color = CouleurAccentBleu
            ) {
                Text(
                    "  " + recherchesOuvertes.toString() + (if (recherchesOuvertes > 1) " recherches" else " recherche") + "  ",
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
            // v0.69 : pastille rouge "Date !" si la fiche porte une date hors format
            // (ancien GEDCOM, champ libre) : a corriger au plus vite.
            if (datesInvalides(p).isNotEmpty()) {
                Surface(shape = RoundedCornerShape(50), color = CouleurRouge) {
                    Text(
                        "  Date !  ",
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
                Spacer(Modifier.width(8.dp))
            }
            Spacer(Modifier.width(8.dp))
            if (sosa) IconButton(onClick = onSupprimer, Modifier.size(32.dp)) {
                Icon(Icons.Filled.Close, contentDescription = "Supprimer", Modifier.size(16.dp))
            }
        }
    }
}
















