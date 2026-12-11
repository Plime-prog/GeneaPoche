package com.plime.geneapoche

import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.drop

// v0.184 : champ de notes a ENREGISTREMENT AUTOMATIQUE (pas de bouton « Enregistrer »).
// Le texte est transmis `onChange` apres `delaiMs` sans frappe, et immediatement quand le champ
// quitte l'ecran (fermeture du dialogue, changement de fiche ou d'onglet).
// Il utilise le champ a ETAT (TextFieldState) de Compose : il garde la saisie en cours (mot en
// cours de composition du clavier) au lieu de la reecrire a chaque lettre, ce qui evite le mot
// recopie en debut de ligne apres « Entree » signale avec le champ a valeur (String).
@Composable
fun ChampNoteAuto(
    texte: String,
    cle: Any,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    libelle: String? = null,
    indice: String? = null,
    minLignes: Int = 3,
    uneLigne: Boolean = false,
    style: TextStyle = LocalTextStyle.current,
    delaiMs: Long = 800L
) {
    val etat = remember(cle) { TextFieldState(texte) }
    val dernierEnvoye = remember(cle) { arrayOf(texte) }
    val surChange by rememberUpdatedState(onChange)
    LaunchedEffect(etat) {
        snapshotFlow { etat.text.toString() }.drop(1).collectLatest { t ->
            delay(delaiMs)
            if (t != dernierEnvoye[0]) { dernierEnvoye[0] = t; surChange(t) }
        }
    }
    DisposableEffect(etat) {
        onDispose {
            val t = etat.text.toString()
            if (t != dernierEnvoye[0]) { dernierEnvoye[0] = t; surChange(t) }
        }
    }
    OutlinedTextField(
        state = etat,
        modifier = modifier,
        textStyle = style,
        label = if (libelle != null) { { Text(libelle) } } else null,
        placeholder = if (indice != null) { { Text(indice, style = style) } } else null,
        lineLimits = if (uneLigne) TextFieldLineLimits.SingleLine else TextFieldLineLimits.MultiLine(minHeightInLines = minLignes)
    )
}
