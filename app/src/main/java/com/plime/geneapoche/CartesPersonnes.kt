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

// v0.238 : carte d'une personne et branche d'un grand-parent, extraites d'EcranApplication.kt (deplacement sans changement de code).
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
