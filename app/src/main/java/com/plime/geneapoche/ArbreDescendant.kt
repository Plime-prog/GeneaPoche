package com.plime.geneapoche

import androidx.compose.foundation.background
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
        val ids = p.enfants.distinct().filter { it != p.id && it !in vus && personneParId(personnes, it) != null }
        val liste = mutableListOf<NoeudDesc>()
        var caches = 0
        if (niveau >= profondeur) caches = ids.size
        else for (id in ids) {
            if (total >= maxNoeuds || id in vus) { caches++; continue }
            val e = personneParId(personnes, id) ?: continue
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
        Text("Aucune personne : ajoutez la première personne (de cujus, n° 1) depuis l'onglet Personnes.", Modifier.padding(12.dp))
        return
    }
    var profondeur by rememberMemo("arbdesc_prof", 3)
    val racine = remember(centre, personnes, profondeur) { construireDescendance(centre, personnes, profondeur) }
    var echelle by remember(idCentre) { mutableStateOf(1f) }
    var decalage by remember(idCentre) { mutableStateOf(Offset.Zero) }
    val etatZoom = rememberTransformableState { zoom, pan, _ ->
        echelle = (echelle * zoom).coerceIn(0.25f, 3f)
        decalage += pan
    }
    Column(Modifier.fillMaxSize()) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Générations", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            listOf(2, 3, 4, 5).forEach { n ->
                FilterChip(selected = profondeur == n, onClick = { profondeur = n }, label = { Text(n.toString()) })
            }
        }
        Box(Modifier.weight(1f).fillMaxWidth().transformable(etatZoom)) {
            Column(
                Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = echelle; scaleY = echelle
                        translationX = decalage.x; translationY = decalage.y
                    }
                    .verticalScroll(rememberScrollState())
                    .horizontalScroll(rememberScrollState())
                    .padding(10.dp)
            ) {
                NoeudDescUi(racine, true, onOuvrir, onCentrerSur)
                Spacer(Modifier.height(16.dp))
                val n = compterNoeuds(racine)
                Text(
                    (if (racine.enfants.isEmpty() && racine.caches == 0) "Aucun enfant connu. " else n.toString() + " personne" + (if (n > 1) "s" else "") + " affichée" + (if (n > 1) "s" else "") + ". ") +
                        "Touchez une carte : elle devient le centre de l'arbre. Appui long : sa fiche. « +n » : enfants non affichés (augmentez les générations ou touchez la carte).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(24.dp))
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
        if (n.caches > 0) Text("+" + n.caches, fontSize = 10.sp, color = CouleurVertFonce, fontWeight = FontWeight.Bold)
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
