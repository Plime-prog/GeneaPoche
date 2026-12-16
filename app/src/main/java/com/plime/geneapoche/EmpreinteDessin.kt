package com.plime.geneapoche

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// v0.199 : empreinte de pouce dessinee (aucune image, aucun reseau) : nbCretes en arcs concentriques
// legerement irreguliers, plus serrees et ouvertes vers le bas comme sur un vrai pouce, avec un coeur en boucle.
@Composable
fun EmpreintePouce(couleur: Color, taille: Dp = 132.dp, modifier: Modifier = Modifier) {
    Canvas(modifier.size(taille)) {
        val w = size.width
        val h = size.height
        val trait = Stroke(width = w * 0.026f, cap = StrokeCap.Round)
        val cx = w * 0.5f
        val cy = h * 0.47f
        val nbCretes = 11
        for (i in 1..nbCretes) {
            val f = i / nbCretes.toFloat()
            val rx = w * 0.46f * f
            val ry = h * 0.50f * f
            // Les nbCretes exterieures sont interrompues en bas ; la derive varie d'une crête a l'autre.
            val ouverture = 18f + 6f * (i % 3)
            val debut = 90f + ouverture + (i % 2) * 4f
            val balayage = 360f - 2f * ouverture - (if (i > nbCretes - 3) 40f else 0f) - (i % 4) * 7f
            // Petite coupure interne sur une crête sur deux : aspect « vraie » empreinte.
            if (i % 2 == 0 && i in 4..8) {
                val moitie = balayage * 0.46f
                drawArc(couleur, debut, moitie, false, Offset(cx - rx, cy - ry), Size(rx * 2, ry * 2), style = trait)
                drawArc(couleur, debut + balayage * 0.54f, balayage - balayage * 0.54f, false, Offset(cx - rx, cy - ry), Size(rx * 2, ry * 2), style = trait)
            } else {
                drawArc(couleur, debut, balayage, false, Offset(cx - rx, cy - ry), Size(rx * 2, ry * 2), style = trait)
            }
        }
        // Coeur : petite boucle.
        drawArc(couleur, 200f, 300f, false, Offset(cx - w * 0.035f, cy - h * 0.045f), Size(w * 0.07f, h * 0.09f), style = trait)
    }
}
