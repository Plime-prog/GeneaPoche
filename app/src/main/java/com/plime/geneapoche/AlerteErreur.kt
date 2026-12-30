package com.plime.geneapoche

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

// v0.195 : ALERTE D'ERREUR tres visible : encadre rouge par-dessus tout le reste.
// Declenchee (1) a l'instant ou l'ecran principal est reste fige plus de 4 s, (2) au lancement suivant
// un arret brutal non encore signale, (3) par AlerteErreur.signaler(...) pour toute erreur interceptee.
// Tout reste LOCAL : le rapport ne contient aucune donnee genealogique et ne part nulle part
// (le bouton « Copier » le met seulement dans le presse-papiers).
object AlerteErreur {
    private const val PREFS = "alerte_erreur"
    val courante = mutableStateOf<String?>(null)

    fun signaler(texte: String) { courante.value = texte }

    fun signaler(titre: String, e: Throwable) {
        courante.value = titre + "\n\n" + android.util.Log.getStackTraceString(e).take(2500)
    }

    // Au demarrage : un incident (arret brutal) enregistre apres la derniere alerte vue est signale.
    fun verifierAuDemarrage(ctx: Context) {
        try {
            val f = java.io.File(ctx.filesDir, "dernier_incident.txt")
            if (!f.exists()) return
            val vu = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getLong("vu", 0L)
            if (f.lastModified() <= vu) return
            val t = f.readText()
            val titre = if (t.startsWith("FIG")) "L'application est rest\u00E9e fig\u00E9e lors de la derni\u00E8re utilisation."
                else "L'application s'est arr\u00EAt\u00E9e brutalement lors de la derni\u00E8re utilisation."
            courante.value = titre + "\n\n" + t.take(2500)
        } catch (e: Throwable) {
        }
    }

    fun acquitter(ctx: Context) {
        try {
            val f = java.io.File(ctx.filesDir, "dernier_incident.txt")
            val stamp = if (f.exists()) f.lastModified() else System.currentTimeMillis()
            ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putLong("vu", maxOf(stamp, System.currentTimeMillis())).apply()
        } catch (e: Throwable) {
        }
        courante.value = null
    }
}

@Composable
fun AlerteErreurUi() {
    val texte = AlerteErreur.courante.value ?: return
    val ctx = LocalContext.current
    // Une fenetre (Dialog) creee en dernier s'affiche PAR-DESSUS toutes les autres, y compris les boites ouvertes.
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false, usePlatformDefaultWidth = false)
    ) {
        Surface(
            Modifier.fillMaxSize().padding(12.dp),
            color = CouleurAccentRouge,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(5.dp, Color.White)
        ) {
            Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("\u26A0 ERREUR DE L'APPLICATION", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Les donn\u00E9es sont enregistr\u00E9es au fil de la saisie, mais faire une sauvegarde .gpbak d\u00E8s que possible, " +
                        "puis relancer l'application si elle ne r\u00E9pond plus.",
                    color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold
                )
                Column(
                    Modifier.weight(1f).fillMaxWidth().background(Color(0x33000000), RoundedCornerShape(8.dp)).padding(12.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    SelectionContainer { Text(texte, color = Color.White, fontSize = 12.sp) }
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = {
                            try {
                                val cm = ctx.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                cm.setPrimaryClip(ClipData.newPlainText("Rapport d'erreur G\u00E9n\u00E9aPoche", texte))
                            } catch (e: Throwable) {
                            }
                        },
                        Modifier.weight(1f).heightIn(min = 52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = CouleurAccentRouge)
                    ) { Text("Copier le rapport", fontWeight = FontWeight.Bold) }
                    Button(
                        onClick = { AlerteErreur.acquitter(ctx) },
                        Modifier.weight(1f).heightIn(min = 52.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = CouleurAccentRouge)
                    ) { Text("Fermer", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}
