package com.plime.geneapoche

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.186 : ARBRE DESCENDANT. La personne centrale (et son conjoint) en haut, ses enfants dessous,
// puis leurs enfants... jusqu'a `profondeur` generations. Meme cartes et memes gestes que l'arbre
// ascendant : toucher = centrer, appui long = ouvrir la fiche, pincer = zoomer.
class NoeudDesc(
    val p: Personne,
    val conjoint: Personne?,
    val enfants: List<NoeudDesc>,
    // Enfants non affiches (profondeur ou nombre de personnes atteint).
    val caches: Int
)

const val MAX_NOEUDS_ARBRE_DESC = 250

// Construit l'arbre (fonction pure, testee). Les cycles (donnees incoherentes) sont coupes.
fun construireDescendance(centre: Personne, personnes: List<Personne>, profondeur: Int, maxNoeuds: Int = MAX_NOEUDS_ARBRE_DESC): NoeudDesc {
    val vus = HashSet<Long>()
    var total = 0
    fun noeud(p: Personne, niveau: Int): NoeudDesc {
        vus.add(p.id)
        total++
        val conj = personneParId(personnes, p.conjoint)?.takeIf { it.id != p.id }
        // v0.188 : enfants dans l'ordre chronologique des naissances (gauche -> droite).
        val enfants = enfantsChrono(p.enfants.distinct().filter { it != p.id && it !in vus }.mapNotNull { personneParId(personnes, it) })
        val liste = mutableListOf<NoeudDesc>()
        var caches = 0
        if (niveau >= profondeur) caches = enfants.size
        else for (e in enfants) {
            if (total >= maxNoeuds || e.id in vus) { caches++; continue }
            liste.add(noeud(e, niveau + 1))
        }
        return NoeudDesc(p, conj, liste, caches)
    }
    return noeud(centre, 0)
}

fun compterNoeuds(n: NoeudDesc): Int = 1 + n.enfants.sumOf { compterNoeuds(it) }

@Composable
fun EcranArbreDescendant(
    personnes: List<Personne>,
    idCentre: Long,
    onOuvrir: (Long) -> Unit,
    onCentrerSur: (Long) -> Unit
) {
    val centre = personneParId(personnes, idCentre)
    if (centre == null) {
        Text("Aucune personne : ajouter la premi\u00E8re personne (de cujus, n\u00B0 1) depuis l'onglet Personnes.", Modifier.padding(12.dp))
        return
    }
    var profondeur by rememberMemo("arbdesc_prof", 3)
    val racine = remember(centre, personnes, profondeur) { construireDescendance(centre, personnes, profondeur) }
    // v0.187 : zoom (pincement) et deplacement (glissement) BORNES : l'arbre ne peut pas etre
    // tire hors de l'ecran, plus de grande zone blanche. Au depart (et a chaque nouveau centre) il
    // est ajuste a la largeur de l'ecran.
    var echelle by remember(idCentre, profondeur) { mutableStateOf(1f) }
    var decalage by remember(idCentre, profondeur) { mutableStateOf(Offset.Zero) }
    var zone by remember { mutableStateOf(IntSize.Zero) }
    var contenu by remember(idCentre, profondeur) { mutableStateOf(IntSize.Zero) }
    var echelleMin by remember(idCentre, profondeur) { mutableStateOf(0.25f) }

    fun borner(e: Float, d: Offset): Offset {
        val lw = contenu.width * e
        val lh = contenu.height * e
        val x = if (lw <= zone.width) (zone.width - lw) / 2f else d.x.coerceIn(zone.width - lw, 0f)
        val y = if (lh <= zone.height) 0f else d.y.coerceIn(zone.height - lh, 0f)
        return Offset(x, y)
    }
    androidx.compose.runtime.LaunchedEffect(contenu, zone) {
        if (contenu.width > 0 && zone.width > 0) {
            val e = minOf(1f, zone.width.toFloat() / contenu.width)
            echelleMin = minOf(0.25f, e)
            echelle = e
            decalage = borner(e, Offset.Zero)
        }
    }
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("G\u00E9n\u00E9rations", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            listOf(2, 3, 4, 5).forEach { n ->
                FilterChip(selected = profondeur == n, onClick = { profondeur = n }, label = { Text(n.toString()) })
            }
        }
        val n = compterNoeuds(racine)
        Text(
            (if (racine.enfants.isEmpty() && racine.caches == 0) "Aucun enfant connu. " else n.toString() + " personne" + (if (n > 1) "s" else "") + ". ") +
                "Toucher : centrer. Appui long : fiche. Pincer : zoom. \u00AB +n \u00BB : enfants non affich\u00E9s.",
            Modifier.padding(horizontal = 12.dp), fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Box(
            Modifier
                .weight(1f)
                .fillMaxWidth()
                .clipToBounds()
                .onSizeChanged { zone = it }
                .pointerInput(idCentre, profondeur) {
                    detectTransformGestures { centroide, pan, zoom, _ ->
                        val ancienne = echelle
                        val nouvelle = (ancienne * zoom).coerceIn(echelleMin, 3f)
                        // Le point sous les doigts reste sous les doigts.
                        val d = centroide - (centroide - decalage) * (nouvelle / ancienne) + pan
                        echelle = nouvelle
                        decalage = borner(nouvelle, d)
                    }
                }
        ) {
            Box(
                Modifier
                    .wrapContentSize(align = Alignment.TopStart, unbounded = true)
                    .onSizeChanged { contenu = it }
                    .graphicsLayer {
                        transformOrigin = TransformOrigin(0f, 0f)
                        scaleX = echelle; scaleY = echelle
                        translationX = decalage.x; translationY = decalage.y
                    }
                    .padding(10.dp)
            ) {
                NoeudDescUi(racine, true, onOuvrir, onCentrerSur)
            }
        }
    }
}

@Composable
private fun NoeudDescUi(n: NoeudDesc, racine: Boolean, onOuvrir: (Long) -> Unit, onCentrerSur: (Long) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            CarteMiniArbre(n.p, onOuvrir, onCentrerSur, centre = racine, modifier = Modifier.width(74.dp))
            if (n.conjoint != null) {
                Box(Modifier.width(10.dp).height(2.dp).background(CouleurLiaison))
                CarteMiniArbre(n.conjoint, onOuvrir, onCentrerSur, modifier = Modifier.width(74.dp))
            }
        }
        if (n.caches > 0) Text("+" + n.caches, fontSize = 10.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        if (n.enfants.isNotEmpty()) {
            Box(Modifier.width(2.dp).height(10.dp).background(CouleurLiaison))
            Row {
                n.enfants.forEachIndexed { i, e ->
                    val dernier = i == n.enfants.size - 1
                    Box(
                        Modifier.drawBehind {
                            val ep = 2.dp.toPx()
                            val m = size.width / 2f
                            drawLine(CouleurLiaison, Offset(if (i == 0) m else 0f, 0f), Offset(if (dernier) m else size.width, 0f), ep)
                            drawLine(CouleurLiaison, Offset(m, 0f), Offset(m, 10.dp.toPx()), ep)
                        }.padding(top = 10.dp)
                    ) { NoeudDescUi(e, false, onOuvrir, onCentrerSur) }
                }
            }
        }
    }
}
