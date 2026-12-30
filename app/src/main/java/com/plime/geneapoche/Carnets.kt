package com.plime.geneapoche

import org.json.JSONArray
import org.json.JSONObject
import java.text.Normalizer

// v0.185 : menu Notes (carnets, etiquettes, liens). Partie PURE (sans Android) : modele, JSON,
// fusion avec une sauvegarde, recherche et filtres. Les notes de fiche, de recherche et les notes
// libres du Journal ne sont PAS copiees ici : elles restent dans leur champ d'origine (source unique)
// et le menu Notes les affiche et les modifie sur place.

const val CARNET_DEFAUT = "G\u00E9n\u00E9ral"

const val LIEN_FICHE = "P"
const val LIEN_RECHERCHE = "R"
const val LIEN_ACTE = "A"
const val LIEN_SOURCE = "S"

// Lien d'une note : une fiche (id = personne), une recherche (id = piste), un acte (id = personne,
// `sous` = N naissance, B bapteme, M mariage, D deces, S sepulture) ou une source (id = source).
data class LienNote(val type: String, val id: Long, val sous: String = "")

data class Note(
    val id: Long,
    val titre: String = "",
    val texte: String = "",
    val carnet: String = CARNET_DEFAUT,
    val tags: List<String> = emptyList(),
    val liens: List<LienNote> = emptyList(),
    val creation: Long = 0L,
    val modification: Long = 0L,
    val epinglee: Boolean = false
)

class BlocCarnets(val carnets: List<String>, val notes: List<Note>)

// Etiquette normalisee : sans « # », en minuscules, espaces remplaces par un tiret.
fun normaliserTag(t: String): String =
    t.trim().trimStart('#').trim().replace(Regex("\\s+"), "-")

// Titre montre dans les listes : le titre, sinon la premiere ligne du texte.
fun titreAffiche(n: Note): String {
    if (n.titre.isNotBlank()) return n.titre.trim()
    val l = n.texte.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()
    return if (l.isEmpty()) "Note sans titre" else if (l.length > 60) l.take(60) + "\u2026" else l
}

// Apercu : le texte sans la premiere ligne si elle sert de titre.
fun apercuNote(n: Note): String {
    val lignes = n.texte.lineSequence().map { it.trim() }.filter { it.isNotEmpty() }.toList()
    val reste = if (n.titre.isBlank() && lignes.isNotEmpty()) lignes.drop(1) else lignes
    return reste.joinToString(" \u00B7 ")
}

private fun sansAccentsNote(s: String): String =
    Normalizer.normalize(s, Normalizer.Form.NFD).replace(Regex("\\p{Mn}+"), "").lowercase()

object Carnets {
    fun motsDeRecherche(requete: String): List<String> =
        sansAccentsNote(requete).split(Regex("\\s+")).filter { it.isNotEmpty() }

    fun contientTous(texte: String, mots: List<String>): Boolean {
        if (mots.isEmpty()) return true
        val h = sansAccentsNote(texte)
        return mots.all { it in h }
    }

    // Vrai si tous les mots de la requete (sans accents ni majuscules) sont dans le texte.
    fun texteCorrespond(requete: String, texte: String): Boolean = contientTous(texte, motsDeRecherche(requete))

    fun versJson(carnets: List<String>, notes: List<Note>): String {
        val racine = JSONObject()
        racine.put("version", 1)
        racine.put("carnets", JSONArray(carnets))
        val jn = JSONArray()
        notes.forEach { n ->
            val o = JSONObject()
            o.put("id", n.id)
            o.put("titre", n.titre)
            o.put("texte", n.texte)
            o.put("carnet", n.carnet)
            o.put("tags", JSONArray(n.tags))
            val jl = JSONArray()
            n.liens.forEach { l ->
                val x = JSONObject()
                x.put("t", l.type); x.put("i", l.id); x.put("s", l.sous)
                jl.put(x)
            }
            o.put("liens", jl)
            o.put("creation", n.creation)
            o.put("modification", n.modification)
            o.put("epinglee", n.epinglee)
            jn.put(o)
        }
        racine.put("notes", jn)
        return racine.toString()
    }

    // Lecture tolerante : tout texte illisible donne un bloc vide.
    fun depuisJson(texte: String?): BlocCarnets {
        if (texte.isNullOrBlank()) return BlocCarnets(emptyList(), emptyList())
        return try {
            val racine = JSONObject(texte)
            val carnets = mutableListOf<String>()
            racine.optJSONArray("carnets")?.let { a ->
                for (i in 0 until a.length()) a.optString(i, "").trim().takeIf { it.isNotEmpty() }?.let { carnets.add(it) }
            }
            val notes = mutableListOf<Note>()
            racine.optJSONArray("notes")?.let { a ->
                for (i in 0 until a.length()) {
                    val o = a.optJSONObject(i) ?: continue
                    val tags = mutableListOf<String>()
                    o.optJSONArray("tags")?.let { t -> for (k in 0 until t.length()) normaliserTag(t.optString(k, "")).takeIf { it.isNotEmpty() }?.let { tags.add(it) } }
                    val liens = mutableListOf<LienNote>()
                    o.optJSONArray("liens")?.let { l ->
                        for (k in 0 until l.length()) {
                            val x = l.optJSONObject(k) ?: continue
                            liens.add(LienNote(x.optString("t", ""), x.optLong("i", 0L), x.optString("s", "")))
                        }
                    }
                    notes.add(
                        Note(
                            id = o.optLong("id", 0L),
                            titre = o.optString("titre", ""),
                            texte = o.optString("texte", ""),
                            carnet = o.optString("carnet", CARNET_DEFAUT).ifBlank { CARNET_DEFAUT },
                            tags = tags.distinctBy { it.lowercase() },
                            liens = liens,
                            creation = o.optLong("creation", 0L),
                            modification = o.optLong("modification", 0L),
                            epinglee = o.optBoolean("epinglee", false)
                        )
                    )
                }
            }
            BlocCarnets(carnets, notes)
        } catch (e: Exception) {
            BlocCarnets(emptyList(), emptyList())
        }
    }

    // Fusion avec une sauvegarde : union des carnets et des notes ; pour un meme identifiant,
    // la note la plus recemment modifiee est gardee. Rien n'est jamais perdu.
    fun fusionner(carnets: List<String>, notes: List<Note>, sauv: BlocCarnets): BlocCarnets {
        val c = (carnets + sauv.carnets).distinct()
        val parId = LinkedHashMap<Long, Note>()
        notes.forEach { parId[it.id] = it }
        sauv.notes.forEach { s ->
            val a = parId[s.id]
            if (a == null || s.modification > a.modification) parId[s.id] = s
        }
        val toutes = parId.values.toList()
        val tousCarnets = (c + toutes.map { it.carnet }).filter { it.isNotBlank() }.distinct()
        return BlocCarnets(tousCarnets, toutes)
    }

    // Epinglees d'abord, puis les plus recemment modifiees. `carnet` / `tag` nuls = pas de filtre.
    fun filtrer(notes: List<Note>, requete: String, carnet: String?, tag: String?): List<Note> {
        val mots = motsDeRecherche(requete)
        return notes.filter { n ->
            (carnet == null || n.carnet == carnet) &&
                (tag == null || n.tags.any { it.equals(tag, ignoreCase = true) }) &&
                (mots.isEmpty() || contientTous(n.titre + " " + n.texte + " " + n.tags.joinToString(" "), mots))
        }.sortedWith(compareByDescending<Note> { it.epinglee }.thenByDescending { it.modification })
    }

    // Etiquettes les plus utilisees (nombre decroissant puis ordre alphabetique).
    fun tagsPopulaires(notes: List<Note>): List<Pair<String, Int>> =
        notes.flatMap { it.tags }.groupBy { it.lowercase() }.values.map { g ->
            // v0.186 : la casse saisie est conservee ; on affiche l'ecriture la plus employee.
            val ecriture = g.groupingBy { it }.eachCount().entries.sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key }).first().key
            ecriture to g.size
        }.sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first.lowercase() })

    // Notes qui pointent vers une fiche (ses actes comptent aussi), une recherche ou une source.
    fun notesLiees(notes: List<Note>, type: String, id: Long): List<Note> =
        notes.filter { n ->
            n.liens.any { l -> l.id == id && (l.type == type || (type == LIEN_FICHE && l.type == LIEN_ACTE)) }
        }.sortedByDescending { it.modification }

    fun nouvelId(notes: List<Note>, maintenant: Long): Long {
        var id = maintenant
        val pris = notes.mapTo(HashSet()) { it.id }
        while (id in pris) id++
        return id
    }
}
