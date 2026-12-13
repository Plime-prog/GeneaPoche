package com.plime.geneapoche

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------- Arbre généalogique
// GénéaPoche 5 : retour à l'arbre à 4 GÉNÉRATIONS (l'arbre complet était
// trop lourd) :
//   - 8 arrière-grands-parents (rangée du haut) ;
//   - 4 grands-parents ;
//   - le père et la mère ;
//   - la personne centrale et son conjoint ;
//   - les enfants de la personne centrale (GénéaPoche 6).
// TOUCHER une carte : la personne touchée devient immédiatement le CENTRE
// de l'arbre (adaptation instantanée).
// APPUI LONG sur une carte : ouverture de la fiche.
// Navigation au doigt : pincement = zoom, glissement = déplacement.

// Trace les liaisons entre deux rangées : verticales depuis la rangée du
// haut, une barre horizontale au milieu, verticales vers la rangée du
// bas. Les positions sont des fractions de la largeur.
@Composable
fun LiaisonsArbre(
    verticalesHaut: List<Float>,
    barres: List<Pair<Float, Float>>,
    verticalesBas: List<Float>
) {
    Canvas(Modifier.fillMaxWidth().height(18.dp)) {
        val ep = 2.dp.toPx()
        val m = size.height / 2f
        verticalesHaut.forEach { f ->
            drawLine(CouleurLiaison, Offset(size.width * f, 0f), Offset(size.width * f, m), ep)
        }
        barres.forEach { p ->
            drawLine(CouleurLiaison, Offset(size.width * p.first, m), Offset(size.width * p.second, m), ep)
        }
        verticalesBas.forEach { f ->
            drawLine(CouleurLiaison, Offset(size.width * f, m), Offset(size.width * f, size.height), ep)
        }
    }
}

// Largeur d'une carte d'arbre en dp.
val UniteArbre = 84.dp

@Composable
fun EcranArbre(
    personnes: List<Personne>,
    idCentre: Long,
    onOuvrir: (Long) -> Unit,
    onCentrerSur: (Long) -> Unit
) {
    val centre = personneParId(personnes, idCentre)
    // Zoom (pincement) et déplacement (glissement).
    // GénéaPoche 5 : zoom et déplacement RÉINITIALISÉS à chaque nouvelle
    // personne centrale : l'arbre se régénère nettement sur 4 générations.
    var echelleZoom by remember(idCentre) { mutableStateOf(1f) }
    var deplacementZoom by remember(idCentre) { mutableStateOf(Offset.Zero) }
    // v0.98 : zoom REPARÉ. detectTransformGestures captait TOUS les
    // pointeurs (conflit avec le défilement vertical, zoom inopérant).
    // transformable ne réagit qu'au multi-touch et coexiste avec le scroll.
    val etatZoom = rememberTransformableState { zoom, pan, _ ->
        echelleZoom = (echelleZoom * zoom).coerceIn(0.25f, 3f)
        deplacementZoom += pan
    }
    Box(
        Modifier
            .fillMaxSize()
            .transformable(etatZoom)
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = echelleZoom
                    scaleY = echelleZoom
                    translationX = deplacementZoom.x
                    translationY = deplacementZoom.y
                }
                .verticalScroll(rememberScrollState())
                .padding(10.dp)
        ) {
            if (centre == null) {
                Spacer(Modifier.height(12.dp))
                Text("Aucune personne : ajoutez la première personne (de cujus, n° 1) depuis l'onglet Personnes.")
            } else {
                ArbreQuatre(centre = centre, personnes = personnes, onOuvrir = onOuvrir, onCentrerSur = onCentrerSur)
                Spacer(Modifier.height(24.dp))
                Text(
                    "Touchez une carte : elle devient le centre de l'arbre (vous restez dans l'arbre). Sa fiche s'ouvre en basculant vers l'onglet Personnes, ou par appui long. Pincez pour zoomer, glissez pour déplacer.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

// L'arbre à 4 générations d'une personne :
//   - rangée des 8 arrière-grands-parents (les cases restent vides si
//     inconnues, pour préserver l'alignement des couples) ;
//   - rangée des 4 grands-parents ;
//   - le couple des parents ;
//   - la personne centrale et son conjoint ;
//   - les enfants de la personne centrale (GénéaPoche 6).
@Composable
fun ArbreQuatre(
    centre: Personne,
    personnes: List<Personne>,
    onOuvrir: (Long) -> Unit,
    onCentrerSur: (Long) -> Unit
) {
    val pere = personneParId(personnes, centre.pere)
    val mere = personneParId(personnes, centre.mere)
    val conjoint = personneParId(personnes, centre.conjoint)

    // Les 4 grands-parents (cases nulles si inconnus).
    val gps = listOf(
        pere?.let { personneParId(personnes, it.pere) },
        pere?.let { personneParId(personnes, it.mere) },
        mere?.let { personneParId(personnes, it.pere) },
        mere?.let { personneParId(personnes, it.mere) }
    )
    // Les 8 arrière-grands-parents.
    val agps = gps.flatMap { g ->
        listOf(g?.let { personneParId(personnes, it.pere) }, g?.let { personneParId(personnes, it.mere) })
    }

    // Centres des cases d'une rangée de n cellules (grille régulière).
    fun centres(n: Int): List<Float> = (0 until n).map { (2 * it + 1).toFloat() / (2 * n) }
    // Barres d'union des couples d'une rangée de n cellules : la case 2j
    // est unie à la case 2j+1.
    fun barres(n: Int): List<Pair<Float, Float>> =
        (0 until n / 2).map { j -> (4 * j + 1).toFloat() / (2 * n) to (4 * j + 3).toFloat() / (2 * n) }

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        // ---- Arrière-grands-parents (rangée du haut).
        if (gps.any { it != null }) {
            Column(Modifier.width(UniteArbre * 8)) {
                Row(Modifier.fillMaxWidth()) {
                    agps.forEach { a ->
                        CarteMiniArbre(a, onOuvrir, onCentrerSur, modifier = Modifier.weight(1f))
                    }
                }
                LiaisonsArbre(centres(8), barres(8), centres(4))
            }
        }
        // ---- Grands-parents.
        if (pere != null || mere != null) {
            Column(Modifier.width(UniteArbre * 4)) {
                Row(Modifier.fillMaxWidth()) {
                    gps.forEach { g ->
                        CarteMiniArbre(g, onOuvrir, onCentrerSur, modifier = Modifier.weight(1f))
                    }
                }
                LiaisonsArbre(centres(4), barres(4), centres(2))
            }
        }
        // ---- Le couple des parents.
        if (pere != null || mere != null) {
            Column(Modifier.width(UniteArbre * 2)) {
                Row(Modifier.fillMaxWidth()) {
                    CarteMiniArbre(pere, onOuvrir, onCentrerSur, modifier = Modifier.weight(1f))
                    CarteMiniArbre(mere, onOuvrir, onCentrerSur, modifier = Modifier.weight(1f))
                }
                // Descente vers la carte centrale : à gauche du couple si
                // un conjoint est affiché, au centre sinon.
                LiaisonsArbre(centres(2), barres(2), listOf(if (conjoint == null) 0.5f else 0.25f))
            }
        }
        // ---- La personne centrale et son conjoint.
        Spacer(Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            CarteMiniArbre(
                centre, onOuvrir, onCentrerSur,
                centre = true,
                modifier = Modifier.width(74.dp)
            )
            if (conjoint != null) {
                Box(Modifier.width(14.dp).height(2.dp).background(CouleurLiaison))
                CarteMiniArbre(conjoint, onOuvrir, onCentrerSur, modifier = Modifier.width(74.dp))
            }
        }
        // ---- Les enfants de la personne centrale (GénéaPoche 6) :
        // rangée sous le couple central, liaisons en T.
        // v0.188 : ordre chronologique des naissances, de gauche a droite.
        val enfants = enfantsChrono(centre.enfants.map { personneParId(personnes, it) }.filterNotNull())
        if (enfants.isNotEmpty()) {
            val k = enfants.size
            Column(Modifier.width(UniteArbre * k)) {
                // Descente depuis le couple central (au centre de la
                // rangée) vers chaque enfant.
                LiaisonsArbre(
                    listOf(0.5f),
                    if (k > 1) listOf(centres(k).first() to centres(k).last()) else emptyList(),
                    centres(k)
                )
                Row(Modifier.fillMaxWidth()) {
                    enfants.forEach { e ->
                        CarteMiniArbre(e, onOuvrir, onCentrerSur, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

// Une carte de l'arbre. v0.96 : le symbole de sexe est remplacé par le
// numéro (Sosa, sinon d'Aboville) ; 4 lignes : NOM / Prénoms / N / D,
// tronquées, police 8 sp. v0.97 : lineHeight 10 sp explicite — le
// lineHeight par défaut (16 sp) faisait déborder les lignes N et D hors
// de la carte fixe 64.dp (elles n'apparaissaient pas). TOUCHER : centre
// l'arbre seulement ; APPUI LONG : ouvre la fiche.
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CarteMiniArbre(
    p: Personne?,
    onOuvrir: (Long) -> Unit,
    onCentrerSur: (Long) -> Unit,
    centre: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        modifier
            .padding(2.dp)
            .combinedClickable(
                onClick = {
                    // v0.97 : toucher une carte CENTERE SEULEMENT l'arbre
                    // (on reste dans l'arbre). La fiche s'ouvre quand on
                    // bascule vers l'onglet Personnes, ou par APPUI LONG.
                    if (p != null) {
                        onCentrerSur(p.id)
                    }
                },
                onClickLabel = "Centrer l'arbre sur cette personne",
                onLongClick = { if (p != null) onOuvrir(p.id) },
                onLongClickLabel = "Ouvrir la fiche"
            ),
        // v0.188 : un Sosa se reconnait au premier coup d'oeil (cadre vert fonce epais + numero en pastille).
        border = if (p != null && estSosa(p)) androidx.compose.foundation.BorderStroke(2.dp, CouleurVertFonce)
        else androidx.compose.foundation.BorderStroke(1.dp, CouleurBordVert),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = if (centre) MaterialTheme.colorScheme.primaryContainer
            else if (p == null) MaterialTheme.colorScheme.surfaceVariant
            else when (p.sexe) {
                "F" -> CouleurRosePale
                "M" -> CouleurBleuPale
                else -> MaterialTheme.colorScheme.surface
            }
        )
    ) {
        // v0.96 : 4 lignes (NOM / Prénoms / N / D), numéro en tête de la
        // première ligne (plus de symbole de sexe), police 8 sp, chaque
        // ligne tronquée. Le zoom de l'arbre agrandit le texte avec la
        // carte (graphicsLayer global de EcranArbre).
        Column(Modifier.fillMaxWidth().height(64.dp).padding(4.dp)) {
            if (p == null) {
                Text(
                    "Inconnu",
                    fontSize = 8.sp,
                    lineHeight = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val num = p.numeroAffiche()
                    if (num.isNotEmpty() && estSosa(p)) {
                        androidx.compose.material3.Surface(
                            shape = androidx.compose.foundation.shape.RoundedCornerShape(50),
                            color = CouleurVertFonce
                        ) {
                            Text(
                                num,
                                Modifier.padding(horizontal = 4.dp),
                                fontSize = 8.sp,
                                lineHeight = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = androidx.compose.ui.graphics.Color.White,
                                maxLines = 1
                            )
                        }
                        Spacer(Modifier.width(3.dp))
                    } else if (num.isNotEmpty()) {
                        Text(
                            num + " ",
                            fontSize = 8.sp,
                            lineHeight = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1
                        )
                    }
                    Text(
                        p.nom.trim(),
                        fontWeight = FontWeight.Bold,
                        fontSize = 8.sp,
                        lineHeight = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    p.prenoms.trim(),
                    fontSize = 8.sp,
                    lineHeight = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                val n = dateAffichee(p.dateNaissance.trim())
                if (n.isNotEmpty()) {
                    Text(
                        "N. " + n,
                        fontSize = 8.sp,
                        lineHeight = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                // Règle des 100 ans : décès affiché seulement si connu ou possible.
                val d = dateAffichee(p.dateDeces.trim())
                if (d.isNotEmpty() && decesAffichable(p)) {
                    Text(
                        "D. " + d,
                        fontSize = 8.sp,
                        lineHeight = 10.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}


