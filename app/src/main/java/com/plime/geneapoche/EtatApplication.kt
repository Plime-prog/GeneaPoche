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

// v0.238 : etat, actions et barre d'onglets, extraits d'EcranApplication.kt (deplacement sans changement de code).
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

