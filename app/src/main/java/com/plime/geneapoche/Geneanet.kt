package com.plime.geneapoche

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONArray
import org.json.JSONObject

// v0.186 : informations recopiees A LA MAIN depuis Geneanet. Aucun acces a Internet : le lien est
// un simple texte (jamais ouvert, jamais cliquable) ; l'application reste entierement locale.
data class LienGeneanet(
    val id: Long,
    val auteur: String = "",
    val lien: String = "",
    val texte: String = ""
) {
    fun vide(): Boolean = auteur.isBlank() && lien.isBlank() && texte.isBlank()

    fun versJson(): JSONObject = JSONObject().put("id", id).put("auteur", auteur).put("lien", lien).put("texte", texte)

    companion object {
        fun depuisJson(o: JSONObject) = LienGeneanet(
            id = o.optLong("id", 0L), auteur = o.optString("auteur", ""),
            lien = o.optString("lien", ""), texte = o.optString("texte", "")
        )

        fun listeVersJson(l: List<LienGeneanet>): JSONArray = JSONArray().also { a -> l.forEach { a.put(it.versJson()) } }

        fun listeDepuisJson(a: JSONArray?): MutableList<LienGeneanet> {
            val r = mutableListOf<LienGeneanet>()
            if (a != null) for (i in 0 until a.length()) a.optJSONObject(i)?.let { r.add(depuisJson(it)) }
            return r
        }

        // Nouvel identifiant : horodatage, decale si deja pris.
        fun nouvelId(l: List<LienGeneanet>, base: Long): Long {
            var id = base
            while (l.any { it.id == id }) id += 1
            return id
        }

        // Fusion de deux fiches : union par identifiant, sans doublon de contenu.
        fun fusionner(garde: List<LienGeneanet>, autre: List<LienGeneanet>): List<LienGeneanet> =
            garde + autre.filter { a -> garde.none { it.id == a.id || (it.lien.isNotBlank() && it.lien == a.lien && it.texte == a.texte) } }
    }
}

// Resume d'une ligne pour l'en-tete replie.
fun resumeGeneanet(l: List<LienGeneanet>): String =
    l.size.toString() + (if (l.size > 1) " entrées" else " entrée")

// Bloc « Geneanet » de la fiche : replie, numerote ; invisible tant qu'il est vide (un petit bouton
// permet d'ajouter la premiere entree).
@Composable
fun BlocGeneanet(p: Personne, onSauver: () -> Unit) {
    var version by remember(p.id) { mutableStateOf(0) }
    val liste = remember(p.id, version) { p.geneanet.toList() }
    fun ajouter() {
        p.geneanet.add(LienGeneanet(LienGeneanet.nouvelId(p.geneanet, System.currentTimeMillis())))
        version++
        onSauver()
    }
    fun remplacer(l: LienGeneanet) {
        val i = p.geneanet.indexOfFirst { it.id == l.id }
        if (i >= 0 && p.geneanet[i] != l) { p.geneanet[i] = l; onSauver() }
    }
    if (liste.isEmpty()) {
        TextButton(onClick = { ajouter() }) { Text("+ Geneanet", color = CouleurVertFonce, fontWeight = FontWeight.Bold) }
        return
    }
    CadrePliable("Geneanet", resumeGeneanet(liste), cle = "gn" + p.id) {
        liste.forEachIndexed { i, l ->
            Surface(
                Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(8.dp), color = Color.White,
                border = BorderStroke(1.dp, CouleurGrisBord)
            ) {
                Column(Modifier.padding(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Geneanet n° " + (i + 1), Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 13.sp, color = CouleurVertFonce)
                        TextButton(onClick = {
                            p.geneanet.removeAll { it.id == l.id }
                            version++
                            onSauver()
                        }) { Text("Supprimer") }
                    }
                    ChampNoteAuto(
                        texte = l.auteur, cle = "ga" + l.id, onChange = { t -> remplacer((p.geneanet.firstOrNull { it.id == l.id } ?: l).copy(auteur = t.trim())) },
                        modifier = Modifier.fillMaxWidth(), libelle = "Auteur", uneLigne = true, delaiMs = 800L
                    )
                    ChampNoteAuto(
                        texte = l.lien, cle = "gl" + l.id, onChange = { t -> remplacer((p.geneanet.firstOrNull { it.id == l.id } ?: l).copy(lien = t.trim())) },
                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp), libelle = "Lien (collez l'adresse : elle n'est jamais ouverte)",
                        uneLigne = true, delaiMs = 800L
                    )
                    ChampNoteAuto(
                        texte = l.texte, cle = "gt" + l.id, onChange = { t -> remplacer((p.geneanet.firstOrNull { it.id == l.id } ?: l).copy(texte = t.trim())) },
                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp), libelle = "Informations recopiées de Geneanet",
                        style = MaterialTheme.typography.bodySmall, minLignes = 4, delaiMs = 1200L
                    )
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { ajouter() }) { Text("+ Ajouter une entrée") }
        }
    }
}
