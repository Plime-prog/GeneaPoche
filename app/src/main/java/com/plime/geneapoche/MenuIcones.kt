package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.216 : menus des onglets Journal et Arbre « comme la Boite a outils » : tuiles ICONE + libelle, fil d'Ariane.
class EntreeIcone(val icone: String, val libelle: String, val selectionne: Boolean, val onClick: () -> Unit)

// Une ligne de tuiles de meme largeur (jusqu'a 5) ; au-dela, deux lignes.
@Composable
fun BarreIcones(entrees: List<EntreeIcone>, modifier: Modifier = Modifier) {
    val parLigne = if (entrees.size <= 5) entrees.size.coerceAtLeast(1) else (entrees.size + 1) / 2
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        entrees.chunked(parLigne).forEach { ligne ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                ligne.forEach { e ->
                    Surface(
                        modifier = Modifier.weight(1f).semantics { selected = e.selectionne }.clickable(role = Role.Tab) { e.onClick() },
                        shape = RoundedCornerShape(12.dp),
                        color = if (e.selectionne) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(if (e.selectionne) 2.dp else 1.dp, if (e.selectionne) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            Modifier.heightIn(min = 56.dp).padding(horizontal = 2.dp, vertical = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center
                        ) {
                            // v0.237 : l'emoji est decoratif : TalkBack ne lit que le libelle.
                            Text(e.icone, fontSize = 22.sp, modifier = Modifier.clearAndSetSemantics { })
                            Text(
                                e.libelle, fontSize = 12.sp, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center,
                                fontWeight = if (e.selectionne) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }
    }
}

// « Journal › Recherches › Manques » : le dernier element est en gras.
@Composable
fun FilAriane(vararg elements: String, modifier: Modifier = Modifier) {
    val accent = MaterialTheme.colorScheme.primary
    Text(
        androidx.compose.ui.text.buildAnnotatedString {
            elements.forEachIndexed { i, e ->
                if (i > 0) append("  \u203A  ")
                if (i == elements.size - 1) pushStyle(androidx.compose.ui.text.SpanStyle(fontWeight = FontWeight.Bold, color = accent))
                append(e)
                if (i == elements.size - 1) pop()
            }
        },
        modifier = modifier.padding(horizontal = 4.dp, vertical = 2.dp), fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}
