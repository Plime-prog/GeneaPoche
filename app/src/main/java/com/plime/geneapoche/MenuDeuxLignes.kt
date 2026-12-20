package com.plime.geneapoche

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.205 : menu de pastilles sur DEUX lignes (plus de defilement horizontal).
class EntreeMenu(val libelle: String, val selectionne: Boolean, val onClick: () -> Unit)

// Repartition en deux lignes : la premiere recoit la moitie (arrondie au-dessus) des entrees.
fun repartirDeuxLignes(n: Int): Pair<Int, Int> = ((n + 1) / 2) to (n / 2)

@Composable
fun MenuDeuxLignes(entrees: List<EntreeMenu>, modifier: Modifier = Modifier) {
    val (n1, _) = repartirDeuxLignes(entrees.size)
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(0.dp)) {
        listOf(entrees.take(n1), entrees.drop(n1)).filter { it.isNotEmpty() }.forEach { ligne ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                ligne.forEach { e ->
                    FilterChip(
                        selected = e.selectionne, onClick = e.onClick,
                        modifier = Modifier.weight((e.libelle.length + 5).toFloat()),
                        label = { Text(e.libelle, fontSize = 12.sp, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis) }
                    )
                }
            }
        }
    }
}
