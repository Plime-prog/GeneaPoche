package com.plime.geneapoche

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
    val texte: String = "",
    // v0.187 : horodatage de la derniere modification de la recopie (0 = jamais saisie).
    val date: Long = 0L
) {
    fun vide(): Boolean = auteur.isBlank() && lien.isBlank() && texte.isBlank()

    fun versJson(): JSONObject = JSONObject().put("id", id).put("auteur", auteur).put("lien", lien).put("texte", texte).put("date", date)

    // v0.196 : une entree sur UNE ligne GEDCOM privee « _GPGN » : id|date|auteur|lien|texte
    // (retours a la ligne, barres verticales et barres obliques inverses echappes).
    fun versGedcom(): String = listOf(id.toString(), date.toString(), echapperGn(auteur), echapperGn(lien), echapperGn(texte)).joinToString("|")

    companion object {
        private fun echapperGn(s: String): String =
            s.replace("\\", "\\\\").replace("|", "\\p").replace("\r", "").replace("\n", "\\n")

        private fun retablirGn(s: String): String {
            val sb = StringBuilder()
            var i = 0
            while (i < s.length) {
                val c = s[i]
                if (c == '\\' && i + 1 < s.length) {
                    when (s[i + 1]) {
                        'n' -> sb.append('\n')
                        'p' -> sb.append('|')
                        else -> sb.append(s[i + 1])
                    }
                    i += 2
                } else { sb.append(c); i++ }
            }
            return sb.toString()
        }

        fun depuisGedcom(valeur: String): LienGeneanet? {
            val parts = valeur.split("|")
            if (parts.size < 5) return null
            val l = LienGeneanet(
                id = parts[0].trim().toLongOrNull() ?: 0L, date = parts[1].trim().toLongOrNull() ?: 0L,
                auteur = retablirGn(parts[2]), lien = retablirGn(parts[3]), texte = retablirGn(parts.drop(4).joinToString("|"))
            )
            return if (l.vide()) null else l
        }

        fun depuisJson(o: JSONObject) = LienGeneanet(
            id = o.optLong("id", 0L), auteur = o.optString("auteur", ""),
            lien = o.optString("lien", ""), texte = o.optString("texte", ""), date = o.optLong("date", 0L)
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
    l.size.toString() + (if (l.size > 1) " entr\u00E9es" else " entr\u00E9e")

// Bloc « Geneanet » de la fiche : replie, numerote ; invisible tant qu'il est vide (un petit bouton
// permet d'ajouter la premiere entree).
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun BlocGeneanet(p: Personne, rafraichir: Int = 0, sansBoutonVide: Boolean = false, onSauver: () -> Unit) {
    var version by remember(p.id) { mutableStateOf(0) }
    // v0.187 : lu a CHAQUE composition (et non memorise) : un bloc replie puis redeplie
    // reprend le texte deja saisi.
    val liste = (version + rafraichir).let { p.geneanet.toList() }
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
        if (!sansBoutonVide) TextButton(onClick = { ajouter() }) { Text("+ Geneanet", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold) }
        return
    }
    CadrePliable("Geneanet", resumeGeneanet(liste), cle = "gn" + p.id) {
        // v0.188 : relu A L'INTERIEUR du contenu : le bloc replie puis redeploye (sans recomposer
        // BlocGeneanet) affichait l'ancienne copie `liste` et perdait le texte saisi.
        val courante = (version + rafraichir).let { p.geneanet.toList() }
        courante.forEachIndexed { i, l ->
            androidx.compose.runtime.key(l.id) {
                // v0.189 : entrees repliees par defaut, sans cadre ; une entree neuve (sans auteur) s'ouvre.
                var ouverte by remember(l.id) { mutableStateOf(l.vide()) }
                var nomEnEdition by remember(l.id) { mutableStateOf(l.vide()) }
                Column(Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (nomEnEdition) {
                            ChampNoteAuto(
                                texte = l.auteur, cle = "ga" + l.id,
                                onChange = { t -> remplacer((p.geneanet.firstOrNull { it.id == l.id } ?: l).copy(auteur = t.trim())) },
                                modifier = Modifier.weight(1f), libelle = "Nom de l'auteur", uneLigne = true, compact = true, delaiMs = 800L
                            )
                            TextButton(onClick = { nomEnEdition = false }) { Text("OK") }
                        } else {
                            Text(
                                l.auteur.ifBlank { "Geneanet n\u00B0 " + (i + 1) },
                                Modifier.weight(1f).heightIn(min = 40.dp)
                                    .combinedClickable(onClick = { ouverte = !ouverte }, onLongClick = { nomEnEdition = true })
                                    .padding(vertical = 12.dp),
                                maxLines = 1, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary
                            )
                            Text(if (ouverte) "\u25B2" else "\u25BC", Modifier.clickable { ouverte = !ouverte }.padding(8.dp), color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    if (ouverte) {
                        ChampNoteAuto(
                            texte = l.lien, cle = "gl" + l.id, onChange = { t -> remplacer((p.geneanet.firstOrNull { it.id == l.id } ?: l).copy(lien = t.trim())) },
                            modifier = Modifier.fillMaxWidth(), libelle = "Lien",
                            uneLigne = true, compact = true, delaiMs = 800L
                        )
                        ChampNoteAuto(
                            texte = l.texte, cle = "gt" + l.id, onChange = { t ->
                                val cur = p.geneanet.firstOrNull { it.id == l.id } ?: l
                                val nouveau = t.trim()
                                if (nouveau != cur.texte) remplacer(cur.copy(texte = nouveau, date = System.currentTimeMillis()))
                            },
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp), libelle = "Informations recopi\u00E9es de Geneanet",
                            style = MaterialTheme.typography.bodySmall, minLignes = 4, delaiMs = 1200L
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                if (l.date > 0L) "Recopi\u00E9 le " + formaterDateHeure(l.date) else "",
                                Modifier.weight(1f), fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            TextButton(onClick = {
                                p.geneanet.removeAll { it.id == l.id }
                                version++
                                onSauver()
                            }) { Text("Supprimer", color = CouleurRouge) }
                        }
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { ajouter() }) { Text("+ Ajouter une entr\u00E9e") }
        }
    }
}
