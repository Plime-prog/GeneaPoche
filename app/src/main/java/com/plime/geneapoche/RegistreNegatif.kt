package com.plime.geneapoche

import org.json.JSONArray
import org.json.JSONObject
import java.text.Normalizer

// v0.199 : registre des recherches NEGATIVES. Partie PURE (sans Android) : modele, JSON, validation,
// couverture d'une suggestion du journal, fusion avec une sauvegarde.
// Une recherche negative dit : « commune X, annees A a B, actes de type T, registre R : consulte, rien trouve ».
// Le journal ne repropose plus une recherche entierement couverte par une telle entree.

const val TYPE_TOUS_ACTES = "*"

data class RechercheNegative(
    val id: Long,
    val date: Long = 0L,            // horodatage de l'enregistrement
    val commune: String = "",
    val debut: String = "",         // annee (4 chiffres) ou vide = sans borne
    val fin: String = "",
    val typeActe: String = TYPE_TOUS_ACTES, // N B M D S ou « * » (tous les actes)
    val registre: String = "",      // registre consulte (ex. « Etat civil, registre des naissances »)
    val personneId: Long = 0L,      // personne a l'origine de la recherche (0 = aucune)
    val note: String = ""
)

object RegistreNegatif {
    val TYPES = listOf("N", "B", "M", "D", "S", TYPE_TOUS_ACTES)

    fun nomType(t: String): String = when (t) {
        "N" -> "Naissances"
        "B" -> "Bapt\u00EAmes"
        "M" -> "Mariages"
        "D" -> "D\u00E9c\u00E8s"
        "S" -> "S\u00E9pultures"
        else -> "Tous les actes"
    }

    private fun sansAccents(s: String): String =
        Normalizer.normalize(s, Normalizer.Form.NFD).replace(Regex("\\p{Mn}+"), "").lowercase()

    // « Plouguerneau (29) », « plouguerneau », « PLOUGUERNEAU, Finistère » -> « plouguerneau ».
    // v0.215 : « Paris 10e, Paris » -> « paris » ; « Ferme du Bois, Plouguerneau, Finistère » -> « plouguerneau ».
    fun communeNormalisee(s: String): String {
        val segs = segmentsCommune(s)
        return segs.firstOrNull().orEmpty()
    }

    private val RX_ARRONDISSEMENT = Regex(" (\\d{1,2}) ?(er|e|eme|\u00E8me)$")

    // Segments d'une saisie, normalises : sans code, sans nom de departement ; la commune d'abord (le dernier
    // segment restant), puis les autres (precision), pour que chacun puisse etre compare aux communes connues.
    fun segmentsCommune(s: String): List<String> {
        val brut = s.split(",").map { sansAccents(it.replace(Regex("\\(.*?\\)"), " ")).replace(Regex("[^a-z0-9]+"), " ").trim() }
            .filter { it.isNotEmpty() && it.toIntOrNull() == null && !Regex("^(\\d{5}|2[ab]\\d{3})$").matches(it) }
        if (brut.isEmpty()) return emptyList()
        val sansDept = brut.filter { numeroParNomExact(it) == null }
        val ordre = if (sansDept.isEmpty()) brut else sansDept.reversed() + brut.filter { it !in sansDept }
        return ordre.map { it.replace(RX_ARRONDISSEMENT, "").trim() }.filter { it.isNotEmpty() }
    }

    // v0.213 : la commune saisie doit etre une commune CONNUE (ou etrangere / ancienne commune declaree) ;
    // `connues` = noms de communes proposes pour cette saisie. Renvoie un message, ou null si correcte.
    fun controleCommune(saisie: String, connues: List<String>, anciennes: List<String>, baseChargee: Boolean): String? {
        val segs = segmentsCommune(saisie)
        if (segs.isEmpty() || !baseChargee) return null
        if (lieuEtranger(saisie)) return null
        val kn = connues.map { communeNormalisee(it) }.toSet()
        val an = anciennes.map { communeNormalisee(it) }.toSet()
        if (segs.any { it in kn || it in an }) return null
        return "Commune inconnue : la choisir dans la liste propos\u00E9e (ou v\u00E9rifier l'orthographe)."
    }

    private fun annee(s: String): Int? = s.trim().takeIf { Regex("^\\d{4}$").matches(it) }?.toInt()

    // Message d'erreur en francais, ou null si l'entree est valide.
    fun valider(commune: String, debut: String, fin: String, type: String): String? {
        if (communeNormalisee(commune).isEmpty()) return "Indiquer la commune consult\u00E9e."
        if (type !in TYPES) return "Choisir le type d'acte."
        if (debut.isNotBlank() && annee(debut) == null) return "L'ann\u00E9e de d\u00E9but doit comporter 4 chiffres."
        if (fin.isNotBlank() && annee(fin) == null) return "L'ann\u00E9e de fin doit comporter 4 chiffres."
        val d = annee(debut); val f = annee(fin)
        if (d != null && f != null && d > f) return "L'ann\u00E9e de d\u00E9but doit pr\u00E9c\u00E9der l'ann\u00E9e de fin."
        return null
    }

    // Type d'acte d'une suggestion du journal (null = non concernee : parents, sexe, groupe d'actes...).
    fun typeDeSuggestion(cle: String): String? = when {
        cle.startsWith("naissance") -> "N"
        cle.startsWith("bapteme") -> "B"
        cle.startsWith("mariage") -> "M"
        cle.startsWith("deces") -> "D"
        cle.startsWith("sepulture") -> "S"
        else -> null
    }

    // Vrai si la recherche negative couvre ENTIEREMENT la recherche visee (meme commune, meme type,
    // periode visee incluse dans la periode consultee). Une periode visee sans borne n'est couverte
    // que par une recherche negative elle aussi sans borne de ce cote.
    fun couvre(n: RechercheNegative, lieu: String, type: String, debut: String, fin: String): Boolean {
        val c = communeNormalisee(lieu)
        if (c.isEmpty() || c != communeNormalisee(n.commune)) return false
        if (n.typeActe != TYPE_TOUS_ACTES && n.typeActe != type) return false
        val nd = annee(n.debut) ?: Int.MIN_VALUE
        val nf = annee(n.fin) ?: Int.MAX_VALUE
        val sd = annee(debut) ?: Int.MIN_VALUE
        val sf = annee(fin) ?: Int.MAX_VALUE
        return nd <= sd && sf <= nf
    }

    fun couverte(negatives: List<RechercheNegative>, s: Suggestion): Boolean {
        val t = typeDeSuggestion(s.cle) ?: return false
        return negatives.any { couvre(it, s.lieu, t, s.debut, s.fin) }
    }

    // Suggestions du journal moins celles deja recherchees sans resultat.
    fun suggestionsFiltrees(p: Personne, personnes: List<Personne>, negatives: List<RechercheNegative>): List<Suggestion> {
        val toutes = suggestionsPour(p, personnes)
        if (negatives.isEmpty()) return toutes
        return toutes.filterNot { couverte(negatives, it) }
    }

    fun libelle(n: RechercheNegative): String {
        val periode = when {
            n.debut.isNotBlank() && n.fin.isNotBlank() -> n.debut.trim() + "\u2013" + n.fin.trim()
            n.debut.isNotBlank() -> "depuis " + n.debut.trim()
            n.fin.isNotBlank() -> "jusqu'en " + n.fin.trim()
            else -> "toutes p\u00E9riodes"
        }
        return nomType(n.typeActe) + " \u00B7 " + n.commune.trim() + " \u00B7 " + periode
    }

    private fun cleDoublon(n: RechercheNegative): String =
        listOf(communeNormalisee(n.commune), n.debut.trim(), n.fin.trim(), n.typeActe, sansAccents(n.registre).trim()).joinToString("|")

    fun versJson(liste: List<RechercheNegative>, archives: Map<String, String> = emptyMap(), anciennes: List<ConversionCommune> = emptyList(), activite: SuiviActivite = SuiviActivite.VIDE, blocs: List<BlocEnCours> = emptyList()): String {
        val a = JSONArray()
        liste.forEach {
            val o = JSONObject()
            o.put("id", it.id); o.put("date", it.date); o.put("commune", it.commune)
            o.put("debut", it.debut); o.put("fin", it.fin); o.put("type", it.typeActe)
            o.put("registre", it.registre); o.put("personneId", it.personneId); o.put("note", it.note)
            a.put(o)
        }
        val ar = JSONObject()
        archives.toSortedMap().forEach { (k, v) -> if (v.isNotBlank()) ar.put(k, v.trim()) }
        val res = JSONObject().put("v", 1).put("negatives", a)
        if (ar.length() > 0) res.put("archives", ar)
        val an = AnciennesCommunes.versJson(anciennes)
        if (an.length() > 0) res.put("anciennes", an)
        if (activite.depuis > 0L) res.put("activite", activite.versJson())
        if (blocs.isNotEmpty()) res.put("encours", BlocsEnCours.versJson(blocs))
        return res.toString()
    }

    // v0.205 : liens des archives departementales (texte simple, jamais ouvert), cle = code du departement.
    fun archivesDepuisJson(json: String?): Map<String, String> {
        if (json.isNullOrBlank()) return emptyMap()
        return try {
            val o = JSONObject(json).optJSONObject("archives") ?: return emptyMap()
            o.keys().asSequence().mapNotNull { k -> o.optString(k, "").trim().let { v -> if (v.isEmpty()) null else k to v } }.toMap()
        } catch (e: Exception) {
            emptyMap()
        }
    }

    fun activiteDepuisJson(json: String?): SuiviActivite {
        if (json.isNullOrBlank()) return SuiviActivite.VIDE
        return try { SuiviActivite.depuisJson(JSONObject(json).optJSONObject("activite")) } catch (e: Exception) { SuiviActivite.VIDE }
    }

    fun blocsDepuisJson(json: String?): List<BlocEnCours> {
        if (json.isNullOrBlank()) return emptyList()
        return try { BlocsEnCours.depuisJson(JSONObject(json).optJSONArray("encours")) } catch (e: Exception) { emptyList() }
    }

    fun anciennesDepuisJson(json: String?): List<ConversionCommune> {
        if (json.isNullOrBlank()) return emptyList()
        return try { AnciennesCommunes.depuisJson(JSONObject(json).optJSONArray("anciennes")) } catch (e: Exception) { emptyList() }
    }

    // Fusion sans rien perdre : le lien deja present est conserve, les autres sont ajoutes.
    fun fusionnerArchives(base: Map<String, String>, importees: Map<String, String>): Map<String, String> {
        val res = base.toMutableMap()
        importees.forEach { (k, v) -> if (res[k].isNullOrBlank()) res[k] = v }
        return res
    }

    fun depuisJson(json: String?): List<RechercheNegative> {
        if (json.isNullOrBlank()) return emptyList()
        return try {
            val a = JSONObject(json).optJSONArray("negatives") ?: return emptyList()
            (0 until a.length()).mapNotNull { i ->
                val o = a.optJSONObject(i) ?: return@mapNotNull null
                val n = RechercheNegative(
                    id = o.optLong("id", 0L), date = o.optLong("date", 0L), commune = o.optString("commune", ""),
                    debut = o.optString("debut", ""), fin = o.optString("fin", ""),
                    typeActe = o.optString("type", TYPE_TOUS_ACTES).ifBlank { TYPE_TOUS_ACTES },
                    registre = o.optString("registre", ""), personneId = o.optLong("personneId", 0L),
                    note = o.optString("note", "")
                )
                if (communeNormalisee(n.commune).isEmpty()) null else n
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    // Fusion sans rien perdre ni doubler : une entree identique (commune, periode, type, registre) n'est pas rajoutee.
    fun fusionner(base: List<RechercheNegative>, importees: List<RechercheNegative>): List<RechercheNegative> {
        val res = base.toMutableList()
        val vus = res.map { cleDoublon(it) }.toHashSet()
        var prochain = (res.maxOfOrNull { it.id } ?: 0L) + 1L
        importees.forEach { n ->
            if (vus.add(cleDoublon(n))) {
                val id = if (res.any { it.id == n.id } || n.id <= 0L) prochain++ else n.id
                if (id >= prochain) prochain = id + 1
                res.add(n.copy(id = id))
            }
        }
        return res
    }
}
