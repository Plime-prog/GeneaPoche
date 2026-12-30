package com.plime.geneapoche

import org.json.JSONArray
import org.json.JSONObject

// v0.206 : conversion des ANCIENNES COMMUNES (fusionnees, rattachees) vers la commune actuelle.
// Regle absolue : aucune invention. La table de reference ne contient que des fusions verifiees dans une
// source officielle ou reprenant l'INSEE (nom de la source et date indiques pour chaque entree) ; le reste
// est saisi par l'utilisateur dans Outils > Communes, avec SA source. Rien ne se telecharge : aucun reseau.

data class ConversionCommune(
    val ancien: String,       // nom de l'ancienne commune, tel qu'on l'ecrit dans un acte
    val actuel: String,       // nom de la commune actuelle
    val code: String,         // code INSEE de la commune actuelle (COG)
    val date: String,         // date de la fusion (texte libre : 1er janvier 2017)
    val source: String,       // source de l'information
    val deReference: Boolean = false
) {
    val dept: String get() = if (code.startsWith("2A") || code.startsWith("2B")) code.take(2) else if (code.length >= 3 && code.startsWith("97")) code.take(3) else code.take(2)
}

object AnciennesCommunes {
    private const val SOURCE_ANNECY = "INSEE (code officiel g\u00E9ographique, commune 74010) ; liste des six communes : Geneawiki, page \u00AB 74010 - Annecy \u00BB"

    // Fusion verifiee : le 1er janvier 2017, six communes forment la commune nouvelle d'Annecy (74010) :
    // Annecy (devenue commune deleguee), Annecy-le-Vieux, Cran-Gevrier, Meythet, Pringy et Seynod.
    val reference: List<ConversionCommune> = listOf(
        "Annecy-le-Vieux", "Cran-Gevrier", "Meythet", "Pringy", "Seynod"
    ).map { ConversionCommune(it, "Annecy", "74010", "1er janvier 2017", SOURCE_ANNECY, true) }

    private fun cle(s: String) = nn(s)

    // Conversions dont le nom commence par la saisie (3 lettres au moins), personnelles d'abord.
    fun chercher(saisie: String, personnelles: Collection<ConversionCommune>, max: Int = 4): List<ConversionCommune> {
        val q = cle(saisie)
        if (q.length < 3) return emptyList()
        val tous = personnelles.toList() + reference.filter { r -> personnelles.none { cle(it.ancien) == cle(r.ancien) && it.code == r.code } }
        val exactes = tous.filter { cle(it.ancien) == q }
        val debut = tous.filter { cle(it.ancien).startsWith(q) && cle(it.ancien) != q }
        return (exactes + debut).take(max)
    }

    fun valider(ancien: String, code: String, source: String): String? = when {
        ancien.isBlank() -> "Nom de l'ancienne commune manquant."
        code.isBlank() -> "Choisir la commune actuelle dans la liste."
        source.isBlank() -> "Indiquer la source de l'information (rien ne s'enregistre sans source)."
        else -> null
    }

    fun versJson(l: Collection<ConversionCommune>): JSONArray {
        val a = JSONArray()
        l.filter { !it.deReference }.forEach {
            a.put(JSONObject().put("ancien", it.ancien).put("actuel", it.actuel).put("code", it.code).put("date", it.date).put("source", it.source))
        }
        return a
    }

    fun depuisJson(a: JSONArray?): List<ConversionCommune> {
        if (a == null) return emptyList()
        val res = ArrayList<ConversionCommune>()
        for (i in 0 until a.length()) {
            val o = a.optJSONObject(i) ?: continue
            val c = ConversionCommune(o.optString("ancien").trim(), o.optString("actuel").trim(), o.optString("code").trim(),
                o.optString("date").trim(), o.optString("source").trim())
            if (c.ancien.isNotEmpty() && c.code.isNotEmpty()) res.add(c)
        }
        return res
    }

    fun fusionner(base: List<ConversionCommune>, importees: List<ConversionCommune>): List<ConversionCommune> {
        val res = base.toMutableList()
        importees.forEach { c -> if (res.none { cle(it.ancien) == cle(c.ancien) && it.code == c.code }) res.add(c) }
        return res
    }
}

// Lieux a l'etranger : « Lieu, Pays » ; le pays est l'un des noms ci-dessous ou un pays saisi librement.
val PaysEtrangers = listOf(
    "Allemagne", "Alg\u00E9rie", "Belgique", "Canada", "Espagne", "\u00C9tats-Unis", "Italie", "Luxembourg",
    "Maroc", "Pays-Bas", "Pologne", "Portugal", "Royaume-Uni", "Suisse", "Tunisie"
)

// Vrai si le lieu se termine par un pays de la liste (« Mons, Belgique »).
fun lieuEtranger(v: String): Boolean {
    val parties = v.split(",").map { it.trim() }
    if (parties.size < 2) return false
    val dernier = parties.last()
    return PaysEtrangers.any { it.equals(dernier, ignoreCase = true) }
}

// Insere « Commune, Pays » derriere le lieu-dit eventuel, a la place de la commune en cours de frappe.
fun insererLieuEtranger(v: String, pays: String): String {
    val nom = partieSaisie(v)
    if (nom.isBlank()) return v
    val co = v.indexOfLast { it == ',' }
    val prefixe = if (co >= 0) v.substring(0, co + 1).trim() + " " else ""
    return prefixe + nom + ", " + pays
}
