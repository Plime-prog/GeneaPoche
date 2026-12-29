package com.plime.geneapoche

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// v0.229 : titre de rubrique du menu principal (Echanger, Sauvegardes, Securite, Base, Diagnostic, Zone dangereuse).
@Composable
fun TitreSectionMenu(texte: String) {
    Spacer(Modifier.height(8.dp))
    HorizontalDivider()
    Text(
        texte,
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
    )
}
