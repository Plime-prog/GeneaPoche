package com.plime.geneapoche

import org.json.JSONArray
import org.json.JSONObject

// v0.207 : suivi LOCAL de l'activite (ouvertures et modifications de fiches) et fonction ANTI-ROUTINE :
// le Journal propose de changer de branche (peu consultee, beaucoup de manques, abandonnee).
// Rien ne quitte l'appareil ; le suivi est conserve dans le fichier chiffre `negatives.bin` (donc dans le .gpbak).

// v0.208 : le suivi des ouvertures est SUSPENDU (arret au demarrage de la v0.207 sur certains telephones, cause en cours
// d'identification) ; les branches ne signalent alors que les manques. Remettre a true une fois la cause corrigee.
const val SUIVI_ACTIVITE_ACTIF = false

class ActivitePersonne(val derniere: Long, val nb: Int)

class SuiviActivite(val depuis: Long, val parPersonne: Map<Long, ActivitePersonne>) {
    fun versJson(): JSONObject {
        val a = JSONArray()
        parPersonne.toSortedMap().forEach { (id, v) -> a.put(JSONArray().put(id).put(v.derniere).put(v.nb)) }
        return JSONObject().put("depuis", depuis).put("p", a)
    }

    // Fusion (import d'une sauvegarde) : la date de debut la plus ancienne, le plus recent et le plus grand compte.
    fun fusionner(autre: SuiviActivite): SuiviActivite {
        val debut = listOf(depuis, autre.depuis).filter { it > 0L }.minOrNull() ?: 0L
        val m = parPersonne.toMutableMap()
        autre.parPersonne.forEach { (id, v) ->
            val x = m[id]
            m[id] = if (x == null) v else ActivitePersonne(maxOf(x.derniere, v.derniere), maxOf(x.nb, v.nb))
        }
        return SuiviActivite(debut, m)
    }

    fun avec(id: Long, maintenant: Long, consultation: Boolean): SuiviActivite {
        val m = parPersonne.toMutableMap()
        val x = m[id]
        m[id] = ActivitePersonne(maintenant, (x?.nb ?: 0) + if (consultation) 1 else 0)
        return SuiviActivite(if (depuis > 0L) depuis else maintenant, m)
    }

    companion object {
        val VIDE = SuiviActivite(0L, emptyMap())

        fun depuisJson(o: JSONObject?): SuiviActivite {
            if (o == null) return VIDE
            val m = HashMap<Long, ActivitePersonne>()
            val a = o.optJSONArray("p")
            if (a != null) for (i in 0 until a.length()) {
                val t = a.optJSONArray(i) ?: continue
                m[t.optLong(0)] = ActivitePersonne(t.optLong(1), t.optInt(2))
            }
            return SuiviActivite(o.optLong("depuis", 0L), m)
        }
    }
}

// ---------------------------------------------------------------- branches

// Une branche = lignee ascendante issue d'un ancetre numerote (arriere-grands-parents si possible,
// sinon grands-parents, sinon parents). Les personnes sans numero Sosa ne font partie d'aucune branche.
class Branche(val racine: Personne, val membres: List<Personne>) {
    val nom: String get() = "Branche " + racine.nom.trim().ifEmpty { "sans nom" } + " (Sosa " + racine.sosa.trim() + ")"
}

private fun longueurBinaire(n: Long): Int = 64 - java.lang.Long.numberOfLeadingZeros(n)

fun branchesAscendantes(personnes: List<Personne>): List<Branche> {
    val numeros = personnes.mapNotNull { p -> p.sosa.trim().toLongOrNull()?.takeIf { it > 0L }?.let { p to it } }
    if (numeros.isEmpty()) return emptyList()
    for (niveau in intArrayOf(3, 2, 1)) {
        val racines = numeros.filter { longueurBinaire(it.second) - 1 == niveau }
        if (racines.size >= 2 || (niveau == 1 && racines.isNotEmpty())) {
            return racines.sortedBy { it.second }.map { (r, n) ->
                val membres = numeros.filter { (_, s) ->
                    val l = longueurBinaire(s) - 1
                    l >= niveau && (s shr (l - niveau)) == n
                }.map { it.first }
                Branche(r, membres)
            }
        }
    }
    return emptyList()
}

enum class MotifBranche(val libelle: String) {
    PEU_CONSULTEE("peu consult\u00E9e"),
    MANQUES("beaucoup de donn\u00E9es manquantes"),
    ABANDONNEE("abandonn\u00E9e depuis longtemps")
}

class SuggestionBranche(val motif: MotifBranche, val branche: Branche, val detail: String, val cible: Personne)

const val JOURS_ABANDON = 90L
const val JOURS_SUIVI_MINIMUM = 30L
private const val JOUR_MS = 24L * 3600L * 1000L

fun pourcentManquesBranche(b: Branche): Int {
    var manque = 0; var attendu = 0
    b.membres.forEach { p -> val (n, t) = indicateurPersonne(p); manque += (t - n).coerceAtLeast(0); attendu += t }
    return if (attendu == 0) 0 else (manque * 100) / attendu
}

// v0.211 : avec `sosaMax`, la cible est un Sosa lie du cercle (jamais un descendant lointain homonyme).
private fun membresDuCercle(b: Branche, sosaMax: Long?): List<Personne> =
    if (sosaMax == null) b.membres
    else b.membres.filter { numeroSosa(it)?.let { n -> n <= sosaMax } == true }.ifEmpty { listOf(b.racine) }

private fun cibleDeBranche(b0: Branche, sosaMax: Long? = null): Personne {
    val b = if (sosaMax == null) b0 else Branche(b0.racine, membresDuCercle(b0, sosaMax))
    return cibleDeBrancheComplete(b)
}

private fun cibleDeBrancheComplete(b: Branche): Personne =
    b.membres.maxWithOrNull(compareBy<Personne>({ val (n, t) = indicateurPersonne(it); t - n }, { -(it.sosa.trim().toLongOrNull() ?: Long.MAX_VALUE) }))
        ?: b.racine

// Jusqu'a trois suggestions (une par motif au plus), sans jamais inventer : un motif n'apparait que si les
// donnees le justifient (suivi demarre depuis assez longtemps, comptes comparables).
fun suggererBranches(personnes: List<Personne>, suivi: SuiviActivite, maintenant: Long, sosaMax: Long? = null): List<SuggestionBranche> {
    val branches = branchesAscendantes(personnes)
    if (branches.size < 2) return emptyList()
    val res = ArrayList<SuggestionBranche>()
    val actif = suivi.depuis > 0L
    fun nb(b: Branche) = b.membres.sumOf { suivi.parPersonne[it.id]?.nb ?: 0 }
    fun derniere(b: Branche) = b.membres.maxOfOrNull { suivi.parPersonne[it.id]?.derniere ?: 0L } ?: 0L

    // 1. abandonnee : derniere activite trop ancienne, ou aucune activite depuis assez longtemps de suivi.
    if (actif) {
        val abandonnees = branches.filter { b ->
            val d = derniere(b)
            if (d > 0L) maintenant - d > JOURS_ABANDON * JOUR_MS
            else maintenant - suivi.depuis > JOURS_SUIVI_MINIMUM * JOUR_MS
        }
        abandonnees.minByOrNull { b -> derniere(b).takeIf { it > 0L } ?: suivi.depuis }?.let { b ->
            val d = derniere(b)
            val jours = ((maintenant - (if (d > 0L) d else suivi.depuis)) / JOUR_MS).toInt()
            res.add(SuggestionBranche(MotifBranche.ABANDONNEE, b,
                if (d > 0L) "aucune activit\u00E9 depuis $jours jours" else "jamais ouverte depuis le d\u00E9but du suivi ($jours jours)", cibleDeBranche(b, sosaMax)))
        }
    }
    // 2. peu consultee : parmi les branches, la moins ouverte, si les comptes sont significatifs.
    val total = branches.sumOf { nb(it) }
    if (actif && total >= 8) {
        val moyenne = total.toDouble() / branches.size
        branches.filter { nb(it) <= moyenne * 0.25 }.minByOrNull { nb(it) }?.let { b ->
            if (res.none { it.branche === b })
                res.add(SuggestionBranche(MotifBranche.PEU_CONSULTEE, b, nb(b).toString() + " ouverture(s) de fiche contre " + Math.round(moyenne) + " en moyenne par branche", cibleDeBranche(b, sosaMax)))
        }
    }
    // 3. donnees manquantes : la branche la plus incomplete (au moins 3 personnes, au moins la moitie manquante).
    branches.filter { it.membres.size >= 3 }.maxByOrNull { pourcentManquesBranche(it) }?.let { b ->
        val pc = pourcentManquesBranche(b)
        if (pc >= 50 && res.none { it.branche === b })
            res.add(SuggestionBranche(MotifBranche.MANQUES, b, "$pc % des renseignements attendus manquent", cibleDeBranche(b, sosaMax)))
    }
    return res
}

// Choix automatique, repete chaque jour : une suggestion qui a au moins une recherche ouverte
// (tournante selon le jour), et la recherche la plus prioritaire de cette branche.
fun rechercheDeBranchePourLeJour(
    suggestions: List<SuggestionBranche>, ouvertes: List<Piste>, personnes: List<Personne>, jour: Any,
    tirage: Int = 0, sosaMax: Long? = null
): Pair<SuggestionBranche, Piste>? {
    if (suggestions.isEmpty()) return null
    // v0.211 : le choix change a chaque actualisation (`tirage`) ; dans le cercle, seules les personnes Sosa <= sosaMax.
    val candidates = suggestions.flatMap { s ->
        val ids = membresDuCercle(s.branche, sosaMax).map { it.id }.toSet()
        ordonnerTaches(ouvertes.filter { it.personneId in ids }, personnes).take(3).map { s to it }
    }
    if (candidates.isEmpty()) return null
    return candidates[Math.floorMod(jour.toString().hashCode() + tirage, candidates.size)]
}
