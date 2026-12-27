package com.plime.geneapoche

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.158 : menu Personnes > Aboville. Chaque personne se DEPLIE sur place (pas de
// nouvelle page) : conjoints (Sosa en premier) puis enfants, chacun depliable de
// la meme facon. Pas d'encadres imbriques : un filet vertical par niveau.

// Conjoints d'une personne, le conjoint Sosa d'abord, sinon l'ordre des unions.
fun conjointsOrdonnes(p: Personne, personnes: List<Personne>): List<Personne> {
    val liste = p.tousConjoints().mapNotNull { personneParId(personnes, it) }
    return liste.filter { estSosa(it) } + liste.filter { !estSosa(it) }
}

// Contenu a deplier ? (au moins un conjoint ou un enfant)
fun aContenuDepliable(p: Personne, personnes: List<Personne>): Boolean =
    p.tousConjoints().isNotEmpty() || enfantsDe(p, personnes).isNotEmpty()

@Composable
fun NoeudAboville(
    p: Personne,
    personnes: List<Personne>,
    chemin: String,
    ouverts: Set<String>,
    onBascule: (String) -> Unit,
    onFiche: (Personne) -> Unit,
    niveau: Int = 0,
    recherches: Map<Long, Int> = emptyMap()
) {
    val enfants = enfantsDe(p, personnes)
    val conjoints = conjointsOrdonnes(p, personnes)
    val depliable = conjoints.isNotEmpty() || enfants.isNotEmpty()
    val ouvert = depliable && chemin in ouverts
    val teinte = when (p.sexe) { "F" -> CouleurRosePale; "M" -> CouleurBleuPale; else -> CouleurNeutrePale }
    Column(Modifier.fillMaxWidth()) {
        Row(
            Modifier.fillMaxWidth()
                .heightIn(min = 48.dp)
                .padding(vertical = 2.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(teinte)
                .clickable { if (depliable) onBascule(chemin) else onFiche(p) }
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(if (!depliable) "·" else if (ouvert) "▾" else "▸", Modifier.width(18.dp), color = MaterialTheme.colorScheme.primary, fontSize = 16.sp)
            val num = p.numeroAffiche()
            if (num.isNotEmpty()) {
                Box(Modifier.size(30.dp).clip(CircleShape).background(Color.White), contentAlignment = Alignment.Center) {
                    Text(num, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = if (num.length <= 3) 12.sp else 9.sp, maxLines = 1)
                }
                Spacer(Modifier.width(8.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(p.titre(), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                val n = anneeDe(p.dateNaissance)
                val d = anneeDe(p.dateDeces)
                val dates = (if (n != null) n.toString() else "") + (if (d != null) " – " + d else "")
                val detail = (if (dates.isNotBlank()) dates else "") + (if (enfants.isNotEmpty()) (if (dates.isNotBlank()) " · " else "") + enfants.size + " enfant" + (if (enfants.size > 1) "s" else "") else "")
                if (detail.isNotBlank()) Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            // v0.216 : nombre de RECHERCHES OUVERTES (rien si aucune) ; plus de coche d'identite ni d'indicateur n/6.
            val nbRec = recherches[p.id] ?: 0
            if (nbRec > 0) Surface(shape = RoundedCornerShape(50), color = Color(0xFF1565C0), modifier = Modifier.clickable { onFiche(p) }) {
                Text(
                    "  " + nbRec + (if (nbRec > 1) " recherches" else " recherche") + "  ",
                    color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold
                )
            }
            // v0.217 : ouverture de la FICHE, toujours tout a droite de la ligne (le toucher du nom replie / deplie).
            Box(
                Modifier.padding(start = 6.dp).size(40.dp).clip(CircleShape).background(Color.White).clickable { onFiche(p) },
                contentAlignment = Alignment.Center
            ) { Text("\u203A", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 24.sp) }
        }
        if (ouvert) {
            val filet = CouleurVert
            Column(
                Modifier.fillMaxWidth().padding(start = 10.dp)
                    .drawBehind { drawLine(filet, Offset(0f, 0f), Offset(0f, size.height), strokeWidth = 3f) }
                    .padding(start = 10.dp)
            ) {
                conjoints.forEach { c ->
                    Text(
                        "⚭ " + (if (c.sexe == "F") "Épouse" else if (c.sexe == "M") "Époux" else "Conjoint") + " : " + c.titre() +
                            (if (c.numeroBrut().isNotEmpty()) " (" + c.numeroBrut() + ")" else ""),
                        Modifier.fillMaxWidth().heightIn(min = 40.dp).clickable { onFiche(c) }.padding(vertical = 10.dp, horizontal = 4.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                if (enfants.isNotEmpty()) {
                    Text(
                        "Enfants (" + enfants.size + ")",
                        Modifier.padding(top = 2.dp, start = 4.dp),
                        style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold
                    )
                    enfants.forEach { e ->
                        NoeudAboville(e, personnes, chemin + "/" + e.id, ouverts, onBascule, onFiche, niveau + 1, recherches)
                    }
                }
            }
        }
    }
}
