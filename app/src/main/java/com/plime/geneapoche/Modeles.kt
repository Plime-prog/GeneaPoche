package com.plime.geneapoche

import org.json.JSONArray
import org.json.JSONObject

// ---------------------------------------------------------------- Modele Personne
// Convention : id = 0 signifie "non renseigne" pour les references (pere, mere, conjoint).
// Sosa : numerotation Sosa-Stradonitz (de cujus = 1, pere = 2n, mere = 2n+1).
// Lateral : numerotation d'Aboville pour les descendants (ex "1.3").
// Etat : "" (neutre), "vert" (verifie), "rouge" (a verifier) par section de la fiche.
// Sections : identite, naissance, bapteme, mariage, deces, sepulture.

// ---------------------------------------------------- Noms et prenoms systematiques
// Nom de famille : TOUJOURS en majuscules ("dupont" -> "DUPONT").
// Prenoms : seule l'initiale de chaque element en majuscule, y compris
// apres un tiret ou une apostrophe ("marie-anne" -> "Marie-Anne",
// "JEAN BAPTISTE" -> "Jean Baptiste").
fun normaliserNom(s: String): String = s.trim().uppercase()

// v0.90 : "France" n'est plus stocké dans les lieux ; le pays est
// ajouté uniquement à l'export GEDCOM. Cette fonction retire un
// éventuel ", France" (ou "; France") résiduel des anciennes saisies.
fun sansPays(s: String): String =
    s.trim().replace(RX_FRANCE, "").trim()

// v0.91 : le champ "D\u00E9partement" n'est plus saisi ni affich\u00E9 nulle
// part ; il est DERIV\u00C9 du code INSEE du lieu ("17010" -> "17",
// "2A004" -> "2A") et conserv\u00E9 en stockage (statistiques futures,
// compatibilit\u00E9 des anciennes bases). Vide si le lieu n'a pas de code.
fun deptDuLieu(l: String): String {
    // v0.93 : insensible a la casse (codes de Corse "2a004" d'anciennes bases).
    val m = RXM_CP.find(l.trim()) ?: return ""
    return m.groupValues[2].take(2).uppercase()
}

// G\u00E9n\u00E9aPoche 5 : commune transcrite avec une initiale en MAJUSCULES
// (norme fran\u00E7aise) : chaque mot est en minuscules sauf sa premiere
// lettre, y compris apres un tiret ou une apostrophe
// ("le havre" -> "Le Havre", "LA ROCHE-SUR-YON" -> "La Roche-sur-Yon").
fun normaliserCommune(s: String): String {
    val t = s.trim().lowercase()
    if (t.isEmpty()) return ""
    val sb = StringBuilder()
    var capitale = true
    t.forEach { c ->
        if (c == ' ' || c == '-' || c == '\'') {
            capitale = true
            sb.append(c)
        } else if (capitale) {
            sb.append(c.uppercaseChar())
            capitale = false
        } else {
            sb.append(c)
        }
    }
    // v0.93 : le passage en minuscules a pu abimer un code INSEE de Corse
    // ("2A004" -> "2a004") : la lettre du departement est restauree en
    // MAJUSCULES, le code doit rester derivable en "2A".
    return RX5.replace(sb.toString()) { m -> m.value.uppercase() }
}

// G\u00E9n\u00E9aPoche 5 : d\u00E9partement au format NUM\u00C9RIQUE (norme GEDCOM),
// 2 ou 3 chiffres : "5" -> "05", "Nord" -> "59", "971" -> "971".
// Une valeur non identifiable est laiss\u00E9e telle quelle.
fun normaliserDept(s: String): String {
    val t = s.trim()
    if (t.isEmpty()) return ""
    val n = t.toIntOrNull()
    if (n != null) {
        if (NomsDepartements.containsKey(n)) {
            return if (n < 10) "0" + n.toString() else n.toString()
        }
        return t
    }
    val num = numeroDepartement(t)
    if (num != null) return num.toString()
    return t
}

// G\u00E9n\u00E9aPoche 5 : applique les deux normes (communes, d\u00E9partements)
// aux cinq \u00E9v\u00E9nements d'une personne. Appele a TOUTE construction
// (chargement, import, creation) ET a chaque enregistrement.
fun normaliserLieux(p: Personne) {
    // v0.177 : repare les notes deja polluees (synthese GeneaPoche repetee apres plusieurs aller-retours).
    if (p.notesLibres.isNotEmpty()) p.notesLibres = nettoyerNotes(p.notesLibres, aDonneesSynthese(p))
    // v0.71 : ZERO D'OFFICE sur les dates et heures des cinq evenements
    // et des evenements libres. Appele a toute construction et a chaque
    // enregistrement : les dates incompletes deja presentes dans la base
    // (ancien GEDCOM, champ libre) se reparent d'elles-memes, pour de bon.
    p.dateNaissance = normaliserDate(p.dateNaissance); p.heureNaissance = normaliserHeure(p.heureNaissance)
    p.dateBapteme = normaliserDate(p.dateBapteme); p.heureBapteme = normaliserHeure(p.heureBapteme)
    p.dateMariage = normaliserDate(p.dateMariage); p.heureMariage = normaliserHeure(p.heureMariage)
    p.dateDeces = normaliserDate(p.dateDeces); p.heureDeces = normaliserHeure(p.heureDeces)
    p.dateSepulture = normaliserDate(p.dateSepulture); p.heureSepulture = normaliserHeure(p.heureSepulture)
    p.evenementsLibres.forEach { ev ->
        ev.date = normaliserDate(ev.date); ev.heure = normaliserHeure(ev.heure)
        ev.lieu = sansPays(ev.lieu)
        ev.dept = deptDuLieu(ev.lieu).ifEmpty { normaliserDept(ev.dept) }
    }
    p.lieuNaissance = sansPays(normaliserCommune(p.lieuNaissance))
    p.deptNaissance = deptDuLieu(p.lieuNaissance).ifEmpty { normaliserDept(p.deptNaissance) }
    p.lieuBapteme = sansPays(normaliserCommune(p.lieuBapteme))
    p.deptBapteme = deptDuLieu(p.lieuBapteme).ifEmpty { normaliserDept(p.deptBapteme) }
    p.lieuMariage = sansPays(normaliserCommune(p.lieuMariage))
    p.deptMariage = deptDuLieu(p.lieuMariage).ifEmpty { normaliserDept(p.deptMariage) }
    p.lieuDeces = sansPays(normaliserCommune(p.lieuDeces))
    p.deptDeces = deptDuLieu(p.lieuDeces).ifEmpty { normaliserDept(p.deptDeces) }
    p.lieuSepulture = sansPays(normaliserCommune(p.lieuSepulture))
    p.deptSepulture = deptDuLieu(p.lieuSepulture).ifEmpty { normaliserDept(p.deptSepulture) }
}

fun normaliserPrenoms(s: String): String {
    val t = StringBuilder()
    var majuscule = true
    for (c in s.trim()) {
        if (c == ' ' || c == '-' || c == '\'') {
            t.append(c)
            majuscule = true
        } else {
            t.append(if (majuscule) c.uppercaseChar() else c.lowercaseChar())
            majuscule = false
        }
    }
    return t.toString()
}

// ---------------------------------------------------- Calendrier republicain
// Convertisseur calendrier republicain -> gregorien (annees I a XIV,
// du 22/09/1792 au 31/12/1805, bornes reelles observees a Paris).
// Mois : Vendemiaire, Brumaire, Frimaire, Nivose, Pluviose, Ventose,
// Germinal, Floreal, Prairial, Messidor, Thermidor, Fructidor, puis
// jours complementaires (1 a 6 selon l'an). Saisie acceptee :
// "22 Germinal An II", "22 germinal 2", "3 complementaire an III"...
// Renvoie "jj/mm/aaaa" gregorien, ou null si non convertible.
val MoisRepubli = listOf(
    "vendemiaire", "brumaire", "frimaire", "nivose", "pluviose", "ventose",
    "germinal", "floreal", "prairial", "messidor", "thermidor", "fructidor"
)
val RomainsRepubli = listOf(
    "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X",
    "XI", "XII", "XIII", "XIV"
)
// Debut gregorien (jour, mois, annee) de chaque annee republicaine :
// l'an debute a l'equinoxe d'automne observe a Paris (donnee historique).
val DebutAnRepubli = listOf(
    Triple(22, 9, 1792), Triple(22, 9, 1793), Triple(22, 9, 1794), Triple(23, 9, 1795),
    Triple(22, 9, 1796), Triple(22, 9, 1797), Triple(22, 9, 1798), Triple(23, 9, 1799),
    Triple(23, 9, 1800), Triple(23, 9, 1801), Triple(23, 9, 1802), Triple(24, 9, 1803),
    Triple(23, 9, 1804), Triple(23, 9, 1805)
)

fun anneeRepubli(s: String): Int? {
    val t = s.trim().uppercase()
    if (t.isEmpty()) return null
    RomainsRepubli.forEachIndexed { i, r -> if (t == r) return i + 1 }
    val n = t.toIntOrNull() ?: return null
    if (n in 1..14) return n
    // Saisie de l'annee gregorienne equivalente (1792 -> an I).
    if (n in 1792..1805) return n - 1791
    return null
}

fun moisRepubli(s: String): Int? {
    // v0.87 : les accents sont retires AVANT de filtrer (Vendemiaire,
    // Pluviose, Ventose, Floreal saisis avec leurs accents etaient refuses).
    val t = java.text.Normalizer.normalize(s.trim().lowercase(), java.text.Normalizer.Form.NFD)
        .replace(RX_MARQUES, "").replace(RX_NON_LETTRES, "")
    if (t.length < 3) return null
    MoisRepubli.forEachIndexed { i, m -> if (m.startsWith(t)) return i + 1 }
    // Jours complementaires (sansculottides) : "complementaire", "sansculottide".
    if (t.startsWith("com") || t.startsWith("san") || t.startsWith("jou")) return 13
    return null
}

private val memoRepub = MemoTexte<String>()

fun repubAGregorien(s: String): String? = memoRepub.lire(s) { repubAGregorienBrut(it) }

private fun repubAGregorienBrut(s: String): String? {
    // v0.159 : lecture reprise dans Calendriers.kt (formes d'acte "1er", "jour
    // complementaire", "sans-culottides" ; ans II a XIII) et dates JULIENNES
    // ("05/10/1700 julien") converties de la meme facon.
    val r = lireRepubli(s)
    if (r != null) return republicainVersGregorien(r)?.let { dateCourte(it) }
    return julienAGregorien(s)
}

// Date systematique : une saisie republicaine est GARDEE TELLE QUELLE
// (l'affichage la complete de sa conversion gregorienne), toute autre
// valeur est conservee telle quelle (jj/mm/aaaa ou aaaa).
// v0.71 : toute date d'acte enregistree recoit le ZERO D'OFFICE :
// "5/7/1890" devient "05/07/1890" - le format jj/mm/aaaa tient apres
// sauvegarde, export et reimport GEDCOM.
fun dateGreg(s: String): String = normaliserDate(s.trim())

// G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nement \u00E0 intitul\u00E9 LIBRE (profession,
// d\u00E9m\u00E9nagement\u2026) rang\u00E9 dans la chronologie de la fiche.
data class EvenementLibre(
    var id: Long = 0L,
    var intitule: String = "",
    var date: String = "",
    var heure: String = "",
    var lieu: String = "",
    var dept: String = ""
) {
    fun versJson(): JSONObject {
        val o = JSONObject()
        o.put("id", id)
        o.put("intitule", intitule)
        o.put("date", date)
        o.put("heure", heure)
        o.put("lieu", lieu)
        o.put("dept", dept)
        return o
    }

    companion object {
        fun depuisJson(o: JSONObject): EvenementLibre = EvenementLibre(
            id = o.optLong("id", 0L),
            intitule = o.optString("intitule", ""),
            date = o.optString("date", ""),
            heure = o.optString("heure", ""),
            lieu = o.optString("lieu", ""),
            dept = o.optString("dept", "")
        )
    }
}

data class Personne(
    val id: Long,
    var sosa: String = "",
    var lateral: String = "",
    var nom: String = "",
    var prenoms: String = "",
    var sexe: String = "",
    var profession: String = "",
    // Bloc sans titre de saisie libre sur la fiche (notes personnelles).
    var notesLibres: String = "",
    // G\u00E9n\u00E9aPoche 11 (11.0) : certification de l'identit\u00E9.
    // "auto" = coche si au moins 1 renseignement sur 6, croix sinon ;
    // "coche" / "croix" = choix manuel (possible m\u00EAme si incomplet).
    var identiteVerifiee: String = "auto",
    var dateNaissance: String = "",
    var heureNaissance: String = "",
    var lieuNaissance: String = "",
    var deptNaissance: String = "",
    var dateBapteme: String = "",
    var heureBapteme: String = "",
    var lieuBapteme: String = "",
    var deptBapteme: String = "",
    var dateMariage: String = "",
    var heureMariage: String = "",
    var lieuMariage: String = "",
    var deptMariage: String = "",
    var dateDeces: String = "",
    var heureDeces: String = "",
    var lieuDeces: String = "",
    var deptDeces: String = "",
    var dateSepulture: String = "",
    var heureSepulture: String = "",
    var lieuSepulture: String = "",
    var deptSepulture: String = "",
    // v0.97 : situation (matrimoniale) et domicile PORTES PAR UN ACTE
    // (naissance, mariage, deces) - renseignes a la saisie de l'acte.
    var situation: String = "",
    var domicile: String = "",
    // v0.97 : date de naissance CALCULEE automatiquement d'apres l'age lu
    // sur un acte (ex "vers 1879") + origine du calcul (affichee sur la fiche).
    var naissanceCalculee: String = "",
    var naissanceCalculeeSource: String = "",
    // v0.151 : fiche dont l'acte a servi au calcul + origine de la creation (bloc Observations).
    var naissanceCalculeeFiche: Long = 0L,
    var creeDepuis: String = "",
    var creeDepuisFiche: Long = 0L,
    // v0.152 : deces approximatif ("apres 1885") calcule d'apres d'autres fiches.
    var decesCalcule: String = "",
    var decesCalculeSource: String = "",
    var decesCalculeFiche: Long = 0L,
    // v0.97 : mentions marginales d'un acte de naissance (mariage, deces),
    // avec date et lieu.
    var mentionMDate: String = "",
    var mentionMLieu: String = "",
    var mentionDDate: String = "",
    var mentionDLieu: String = "",
    // v0.98 : champs valides B/M/D/S (actes recents et details).
    // N : jour et heure de la DECLARATION (distincts de la naissance).
    var declNDate: String = "",
    var declNHeure: String = "",
    // B : enfant legitime ou naturel.
    var bLegitime: String = "",
    // M : contrat de mariage (nom de l'office) et dispenses.
    var contratMariage: String = "",
    var dispenses: String = "",
    // D : declaration (date/heure), declarant (nom, profession, domicile).
    var declDDate: String = "",
    var declDHeure: String = "",
    var declarantNom: String = "",
    var declarantProfession: String = "",
    var declarantDomicile: String = "",
    // v0.148 : declarant = personne existante (id), son age a l'acte et sa relation
    // avec le defunt ("fils", "epouse"...).
    var declarantId: Long = 0L,
    var declarantAge: String = "",
    var declarantRelation: String = "",
    // S : ceremonie religieuse (distincte de l'inhumation), cimetiere,
    // concession, ministre du culte.
    var ceremonieSDate: String = "",
    var cimetiere: String = "",
    var concession: String = "",
    var ministreCulte: String = "",
    var etatIdentite: String = "",
    var etatNaissance: String = "",
    var etatBapteme: String = "",
    var etatMariage: String = "",
    var etatDeces: String = "",
    var etatSepulture: String = "",
    var pere: Long = 0L,
    var mere: Long = 0L,
    var conjoint: Long = 0L,
    var conjointsSupp: MutableList<Long> = mutableListOf(),
    // v0.158 : unions multiples (voir Unions.kt).
    var unions: MutableList<InfoUnion> = mutableListOf(),
    var enfants: MutableList<Long> = mutableListOf(),
    // Blocs facultatifs crees par l'utilisateur : "bapteme", "sepulture"
    var blocsOuverts: MutableList<String> = mutableListOf(),
    // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements \u00E0 intitul\u00E9 libre (profession,
    // d\u00E9m\u00E9nagement, etc.) rang\u00E9s dans la chronologie de la fiche.
    var evenementsLibres: MutableList<EvenementLibre> = mutableListOf(),
    // v0.186 : entrees recopiees a la main depuis Geneanet (auteur, lien en texte, informations).
    var geneanet: MutableList<LienGeneanet> = mutableListOf(),
    // Temoins de chaque acte (ids de fiches). Aucun par defaut.
    var temoinsN: MutableList<Long> = mutableListOf(),
    var temoinsB: MutableList<Long> = mutableListOf(),
    var temoinsM: MutableList<Long> = mutableListOf(),
    var temoinsD: MutableList<Long> = mutableListOf(),
    var temoinsS: MutableList<Long> = mutableListOf(),
    // Signataires de l'acte : 0L = le pere, sinon l'id d'un temoin.
    var signatairesN: MutableList<Long> = mutableListOf(),
    var signatairesB: MutableList<Long> = mutableListOf(),
    var signatairesM: MutableList<Long> = mutableListOf(),
    var signatairesD: MutableList<Long> = mutableListOf(),
    var signatairesS: MutableList<Long> = mutableListOf(),
    // v0.197 : etats etablis par la recherche : sans alliance (jamais mariee),
    // sans posterite (aucun enfant). Ils font taire les suggestions du journal.
    var sansAlliance: Boolean = false,
    var sansPosterite: Boolean = false
) {
    // Normalisation systematique a TOUTE construction (chargement, import,
    // creation) : nom en majuscules, prenoms a l'initiale pres, dates
    // republicaines GARDEES TELLES QUELLES (conversion gregorienne affichee,
    // jamais stockee).
    init {
        nom = normaliserNom(nom)
        prenoms = normaliserPrenoms(prenoms)
        // G\u00E9n\u00E9aPoche 5 : communes (initiale en majuscules) et
        // d\u00E9partements (format num\u00E9rique) normalis\u00E9s partout.
        normaliserLieux(this)
        dateNaissance = dateGreg(dateNaissance)
        dateBapteme = dateGreg(dateBapteme)
        dateMariage = dateGreg(dateMariage)
        dateDeces = dateGreg(dateDeces)
        dateSepulture = dateGreg(dateSepulture)
    }

    fun titre(): String {
        return listOf(nom.trim(), prenoms.trim())
            .filter { it.isNotEmpty() }
            .joinToString(" ")
    }

    // Numero affichable SANS etiquette : juste le numero ("12" ou "7.2").
    // Les mots Sosa et d'Aboville ne restent que dans les menus (de cujus, tri).
    fun numeroAffiche(): String {
        val s = sosa.trim()
        if (s.isNotEmpty()) return s
        return lateral.trim()
    }

    fun numeroBrut(): String {
        val s = sosa.trim()
        if (s.isNotEmpty()) return s
        return lateral.trim()
    }

    // Temoins et signataires selon le type d'acte (N/B/M/D/S).
    fun temoinsDe(type: String): MutableList<Long> = when (type) {
        "N" -> temoinsN
        "B" -> temoinsB
        "M" -> temoinsM
        "S" -> temoinsS
        else -> temoinsD
    }

    fun signatairesDe(type: String): MutableList<Long> = when (type) {
        "N" -> signatairesN
        "B" -> signatairesB
        "M" -> signatairesM
        "S" -> signatairesS
        else -> signatairesD
    }

    // v0.83 (12.0) : les actes ne sont plus stockés dans l'application ; une
    // coche « Enregistré » PAR TYPE d'événement signale un acte conservé
    // ailleurs. Le journal recherche son absence comme un acte manquant.
    var enregistreN: Boolean = false
    var enregistreB: Boolean = false
    var enregistreM: Boolean = false
    var enregistreS: Boolean = false
    var enregistreD: Boolean = false
    // v0.83 : état EN VIE / DÉCÉDÉ du conjoint au décès (persisté sur la
    // fiche, plus dans une transcription d'acte).
    var conjointEnVieDeces: Boolean = true

    fun enregistreDe(type: String): Boolean = when (type) {
        "N" -> enregistreN
        "B" -> enregistreB
        "M" -> enregistreM
        "S" -> enregistreS
        "D" -> enregistreD
        else -> false
    }

    fun definirEnregistre(type: String, valeur: Boolean) {
        when (type) {
            "N" -> enregistreN = valeur
            "B" -> enregistreB = valeur
            "M" -> enregistreM = valeur
            "S" -> enregistreS = valeur
            "D" -> enregistreD = valeur
        }
    }

    fun aVerifier(): Boolean {
        return etatIdentite == "rouge" || etatNaissance == "rouge" ||
            etatBapteme == "rouge" || etatMariage == "rouge" ||
            etatDeces == "rouge" || etatSepulture == "rouge"
    }

    fun etatDe(section: String): String = when (section) {
        "identite" -> etatIdentite
        "naissance" -> etatNaissance
        "bapteme" -> etatBapteme
        "mariage" -> etatMariage
        "sepulture" -> etatSepulture
        else -> etatDeces
    }

    fun changerEtat(section: String, valeur: String) {
        when (section) {
            "identite" -> etatIdentite = valeur
            "naissance" -> etatNaissance = valeur
            "bapteme" -> etatBapteme = valeur
            "mariage" -> etatMariage = valeur
            "sepulture" -> etatSepulture = valeur
            else -> etatDeces = valeur
        }
    }

    fun tousConjoints(): List<Long> {
        val res = mutableListOf<Long>()
        if (conjoint != 0L) res.add(conjoint)
        conjointsSupp.forEach { if (it != 0L && !res.contains(it)) res.add(it) }
        return res
    }

    fun versJson(): JSONObject {
        val o = JSONObject()
        o.put("id", id)
        o.put("sosa", sosa)
        o.put("lateral", lateral)
        o.put("nom", nom)
        o.put("prenoms", prenoms)
        o.put("sexe", sexe)
        o.put("profession", profession)
        o.put("notesLibres", notesLibres)
        o.put("identiteVerifiee", identiteVerifiee)
        o.put("sansAlliance", sansAlliance)
        o.put("sansPosterite", sansPosterite)
        o.put("dateNaissance", dateNaissance)
        o.put("heureNaissance", heureNaissance)
        o.put("lieuNaissance", lieuNaissance)
        o.put("deptNaissance", deptNaissance)
        o.put("dateBapteme", dateBapteme)
        o.put("heureBapteme", heureBapteme)
        o.put("lieuBapteme", lieuBapteme)
        o.put("deptBapteme", deptBapteme)
        o.put("dateMariage", dateMariage)
        o.put("heureMariage", heureMariage)
        o.put("lieuMariage", lieuMariage)
        o.put("deptMariage", deptMariage)
        o.put("dateDeces", dateDeces)
        o.put("heureDeces", heureDeces)
        o.put("lieuDeces", lieuDeces)
        o.put("deptDeces", deptDeces)
        o.put("dateSepulture", dateSepulture)
        o.put("heureSepulture", heureSepulture)
        o.put("lieuSepulture", lieuSepulture)
        o.put("deptSepulture", deptSepulture)
        o.put("situation", situation)
        o.put("domicile", domicile)
        o.put("naissanceCalculee", naissanceCalculee)
        o.put("naissanceCalculeeSource", naissanceCalculeeSource)
        o.put("naissanceCalculeeFiche", naissanceCalculeeFiche)
        o.put("creeDepuis", creeDepuis)
        o.put("creeDepuisFiche", creeDepuisFiche)
        o.put("decesCalcule", decesCalcule)
        o.put("decesCalculeSource", decesCalculeSource)
        o.put("decesCalculeFiche", decesCalculeFiche)
        o.put("mentionMDate", mentionMDate)
        o.put("mentionMLieu", mentionMLieu)
        o.put("mentionDDate", mentionDDate)
        o.put("mentionDLieu", mentionDLieu)
        // v0.98 : champs valides B/M/D/S.
        o.put("declNDate", declNDate)
        o.put("declNHeure", declNHeure)
        o.put("bLegitime", bLegitime)
        o.put("contratMariage", contratMariage)
        o.put("dispenses", dispenses)
        o.put("declDDate", declDDate)
        o.put("declDHeure", declDHeure)
        o.put("declarantNom", declarantNom)
        o.put("declarantProfession", declarantProfession)
        o.put("declarantDomicile", declarantDomicile)
        o.put("declarantId", declarantId)
        o.put("declarantAge", declarantAge)
        o.put("declarantRelation", declarantRelation)
        o.put("ceremonieSDate", ceremonieSDate)
        o.put("cimetiere", cimetiere)
        o.put("concession", concession)
        o.put("ministreCulte", ministreCulte)
        o.put("etatIdentite", etatIdentite)
        o.put("etatNaissance", etatNaissance)
        o.put("etatBapteme", etatBapteme)
        o.put("etatMariage", etatMariage)
        o.put("etatDeces", etatDeces)
        o.put("etatSepulture", etatSepulture)
        o.put("pere", pere)
        o.put("mere", mere)
        o.put("conjoint", conjoint)
        val supp = JSONArray()
        conjointsSupp.forEach { supp.put(it) }
        o.put("conjointsSupp", supp)
        val un = JSONArray()
        unions.forEach { u ->
            un.put(JSONObject().put("c", u.conjointId).put("d", u.date).put("h", u.heure).put("l", u.lieu)
                .put("p", u.dept).put("f", u.fin).put("df", u.dateFin))
        }
        o.put("unions", un)
        val tableau = JSONArray()
        enfants.forEach { tableau.put(it) }
        o.put("enfants", tableau)
        val blocs = JSONArray()
        blocsOuverts.forEach { blocs.put(it) }
        o.put("blocsOuverts", blocs)
        // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements libres de la chronologie.
        val evLibres = JSONArray()
        evenementsLibres.forEach { evLibres.put(it.versJson()) }
        o.put("evenementsLibres", evLibres)
        if (geneanet.isNotEmpty()) o.put("geneanet", LienGeneanet.listeVersJson(geneanet))
        fun ecrire(nom: String, liste: List<Long>) {
            val t = JSONArray()
            liste.forEach { t.put(it) }
            o.put(nom, t)
        }
        ecrire("temoinsN", temoinsN)
        ecrire("temoinsB", temoinsB)
        ecrire("temoinsM", temoinsM)
        ecrire("temoinsD", temoinsD)
        ecrire("temoinsS", temoinsS)
        ecrire("signatairesN", signatairesN)
        ecrire("signatairesB", signatairesB)
        ecrire("signatairesM", signatairesM)
        ecrire("signatairesD", signatairesD)
        ecrire("signatairesS", signatairesS)
        o.put("enregistreN", enregistreN)
        o.put("enregistreB", enregistreB)
        o.put("enregistreM", enregistreM)
        o.put("enregistreS", enregistreS)
        o.put("enregistreD", enregistreD)
        o.put("conjointEnVieDeces", conjointEnVieDeces)
        return o
    }

    companion object {
        // Lit un tableau JSON de nombres (temoins, signataires).
        fun lireLongs(o: JSONObject, cle: String): MutableList<Long> {
            val t = o.optJSONArray(cle) ?: return mutableListOf()
            val r = mutableListOf<Long>()
            for (i in 0 until t.length()) {
                r.add(t.optLong(i, 0L))
            }
            return r
        }

        fun depuisJson(o: JSONObject): Personne {
            val ancienneNaissance = o.optString("naissance", "")
            val ancienDeces = o.optString("deces", "")
            val p = Personne(
                id = o.optLong("id", 0L),
                sosa = o.optString("sosa", ""),
                lateral = o.optString("lateral", ""),
                nom = o.optString("nom", ""),
                prenoms = o.optString("prenoms", o.optString("prenom", "")),
                sexe = o.optString("sexe", ""),
                profession = o.optString("profession", ""),
                notesLibres = o.optString("notesLibres", ""),
                identiteVerifiee = o.optString("identiteVerifiee", "auto"),
                dateNaissance = o.optString("dateNaissance", ""),
                heureNaissance = o.optString("heureNaissance", ""),
                lieuNaissance = o.optString("lieuNaissance", ancienneNaissance),
                deptNaissance = o.optString("deptNaissance", ""),
                dateBapteme = o.optString("dateBapteme", ""),
                heureBapteme = o.optString("heureBapteme", ""),
                lieuBapteme = o.optString("lieuBapteme", ""),
                deptBapteme = o.optString("deptBapteme", ""),
                dateMariage = o.optString("dateMariage", ""),
                heureMariage = o.optString("heureMariage", ""),
                lieuMariage = o.optString("lieuMariage", ""),
                deptMariage = o.optString("deptMariage", ""),
                dateDeces = o.optString("dateDeces", ""),
                heureDeces = o.optString("heureDeces", ""),
                lieuDeces = o.optString("lieuDeces", ancienDeces),
                deptDeces = o.optString("deptDeces", ""),
                dateSepulture = o.optString("dateSepulture", ""),
                heureSepulture = o.optString("heureSepulture", ""),
                lieuSepulture = o.optString("lieuSepulture", ""),
                deptSepulture = o.optString("deptSepulture", ""),
                situation = o.optString("situation", ""),
                domicile = o.optString("domicile", ""),
                naissanceCalculee = o.optString("naissanceCalculee", ""),
                naissanceCalculeeSource = o.optString("naissanceCalculeeSource", ""),
                naissanceCalculeeFiche = o.optLong("naissanceCalculeeFiche", 0L),
                creeDepuis = o.optString("creeDepuis", ""),
                creeDepuisFiche = o.optLong("creeDepuisFiche", 0L),
                decesCalcule = o.optString("decesCalcule", ""),
                decesCalculeSource = o.optString("decesCalculeSource", ""),
                decesCalculeFiche = o.optLong("decesCalculeFiche", 0L),
                mentionMDate = o.optString("mentionMDate", ""),
                mentionMLieu = o.optString("mentionMLieu", ""),
                mentionDDate = o.optString("mentionDDate", ""),
                mentionDLieu = o.optString("mentionDLieu", ""),
                declNDate = o.optString("declNDate", ""),
                declNHeure = o.optString("declNHeure", ""),
                bLegitime = o.optString("bLegitime", ""),
                contratMariage = o.optString("contratMariage", ""),
                dispenses = o.optString("dispenses", ""),
                declDDate = o.optString("declDDate", ""),
                declDHeure = o.optString("declDHeure", ""),
                declarantNom = o.optString("declarantNom", ""),
                declarantProfession = o.optString("declarantProfession", ""),
                declarantDomicile = o.optString("declarantDomicile", ""),
                declarantId = o.optLong("declarantId", 0L),
                declarantAge = o.optString("declarantAge", ""),
                declarantRelation = o.optString("declarantRelation", ""),
                ceremonieSDate = o.optString("ceremonieSDate", ""),
                cimetiere = o.optString("cimetiere", ""),
                concession = o.optString("concession", ""),
                ministreCulte = o.optString("ministreCulte", ""),
                etatIdentite = o.optString("etatIdentite", ""),
                etatNaissance = o.optString("etatNaissance", ""),
                etatBapteme = o.optString("etatBapteme", ""),
                etatMariage = o.optString("etatMariage", ""),
                etatDeces = o.optString("etatDeces", ""),
                etatSepulture = o.optString("etatSepulture", ""),
                pere = o.optLong("pere", 0L),
                mere = o.optLong("mere", 0L),
                conjoint = o.optLong("conjoint", 0L),
                unions = mutableListOf<InfoUnion>().apply {
                    val un = o.optJSONArray("unions")
                    if (un != null) for (i in 0 until un.length()) {
                        val x = un.optJSONObject(i) ?: continue
                        val cid = x.optLong("c", 0L)
                        if (cid != 0L) add(InfoUnion(cid, x.optString("d", ""), x.optString("h", ""), x.optString("l", ""),
                            x.optString("p", ""), x.optString("f", ""), x.optString("df", "")))
                    }
                },
                conjointsSupp = mutableListOf<Long>().apply {
                    val supp = o.optJSONArray("conjointsSupp")
                    if (supp != null) {
                        for (i in 0 until supp.length()) {
                            val v = supp.optLong(i, 0L)
                            if (v != 0L) add(v)
                        }
                    }
                },
                enfants = mutableListOf<Long>().apply {
                    val tableau = o.optJSONArray("enfants")
                    if (tableau != null) {
                        for (i in 0 until tableau.length()) {
                            add(tableau.optLong(i, 0L))
                        }
                    }
                },
                blocsOuverts = mutableListOf<String>().apply {
                    val blocs = o.optJSONArray("blocsOuverts")
                    if (blocs != null) {
                        for (i in 0 until blocs.length()) {
                            add(blocs.optString(i, ""))
                        }
                    }
                },
                evenementsLibres = mutableListOf<EvenementLibre>().apply {
                    val evLibres = o.optJSONArray("evenementsLibres")
                    if (evLibres != null) {
                        for (i in 0 until evLibres.length()) {
                            val eo = evLibres.optJSONObject(i)
                            if (eo != null) add(EvenementLibre.depuisJson(eo))
                        }
                    }
                },
                geneanet = LienGeneanet.listeDepuisJson(o.optJSONArray("geneanet")),
                temoinsN = lireLongs(o, "temoinsN"),
                temoinsB = lireLongs(o, "temoinsB"),
                temoinsM = lireLongs(o, "temoinsM"),
                temoinsD = lireLongs(o, "temoinsD"),
                temoinsS = lireLongs(o, "temoinsS"),
                signatairesN = lireLongs(o, "signatairesN"),
                signatairesB = lireLongs(o, "signatairesB"),
                signatairesM = lireLongs(o, "signatairesM"),
                signatairesD = lireLongs(o, "signatairesD"),
                signatairesS = lireLongs(o, "signatairesS")
            )
            // v0.83 : coches « Enregistré » (corps de classe, pas constructeur).
            p.enregistreN = o.optBoolean("enregistreN", false)
            p.enregistreB = o.optBoolean("enregistreB", false)
            p.enregistreM = o.optBoolean("enregistreM", false)
            p.enregistreS = o.optBoolean("enregistreS", false)
            p.enregistreD = o.optBoolean("enregistreD", false)
            p.conjointEnVieDeces = o.optBoolean("conjointEnVieDeces", true)
            p.sansAlliance = o.optBoolean("sansAlliance", false)
            p.sansPosterite = o.optBoolean("sansPosterite", false)
            return p
        }
    }
}

// ---------------------------------------------------------------- Modele Piste (journal de recherches)

// Compte-rendu horodate d'une recherche effectuee aux archives :
// "le JJ/MM/AAAA : rien trouve, jusqu'a la page X. Reprendre les TD de VILLE a partir de ANNEE."
data class Recherche(
    val date: Long = 0L,
    val resultat: String = "R", // "R" rien, "T" trouve
    val page: String = "",
    val repriseVille: String = "",
    val repriseAnnee: String = "",
    val note: String = ""
) {
    fun versJson(): JSONObject {
        val o = JSONObject()
        o.put("date", date)
        o.put("resultat", resultat)
        o.put("page", page)
        o.put("repriseVille", repriseVille)
        o.put("repriseAnnee", repriseAnnee)
        o.put("note", note)
        return o
    }

    companion object {
        fun depuisJson(o: JSONObject): Recherche = Recherche(
            date = o.optLong("date", 0L),
            resultat = o.optString("resultat", "R"),
            page = o.optString("page", ""),
            repriseVille = o.optString("repriseVille", ""),
            repriseAnnee = o.optString("repriseAnnee", ""),
            note = o.optString("note", "")
        )
    }
}

data class Piste(
    val id: Long,
    var texte: String = "",
    var personneId: Long = 0L,
    var creation: Long = 0L,
    var faite: Boolean = false,
    var cloture: Long = 0L,
    var type: String = "P", // "P" piste libre, "A" issue d'une suggestion
    var categorie: String = "", // categorie de suggestion ("N", "BP", "M", "D", "S", "P", "ME")
    var lieu: String = "",
    var dept: String = "",
    var debut: String = "",
    var fin: String = "",
    var enCours: String = "", // ce qui est en cours de recherche (bloc c)
    var enCoursDate: Long = 0L, // v0.154 : horodatage (ms) du dernier enregistrement de la note
    // v0.159 : TACHE = piste + statut, priorite, echeance et duree estimee.
    var statut: String = "A", // "A" a faire, "E" en cours, "B" en attente (bloquee)
    var priorite: Int = 2, // 1 haute, 2 normale, 3 basse
    var echeance: String = "", // jj/mm/aaaa (vide = sans echeance)
    var minutes: Int = 0, // duree estimee en minutes (0 = non estimee)
    // v0.200 : colonnes du tableau de bord des recherches.
    var methode: String = "", // « Comment ? » : une ou plusieurs lignes (Geneanet, source...)
    var registre: String = "", // registre consulte
    var lien: String = "", // lien ou cote (simple texte : l'application n'ouvre aucun lien)
    var consultation: Long = 0L, // horodatage (ms) de la derniere consultation
    var resultat: String = "", // "" non consulte, "+" trouve, "-" rien trouve
    var historique: MutableList<Recherche> = mutableListOf()
) {
    fun versJson(): JSONObject {
        val o = JSONObject()
        o.put("id", id)
        o.put("texte", texte)
        o.put("personneId", personneId)
        o.put("creation", creation)
        o.put("faite", faite)
        o.put("cloture", cloture)
        o.put("type", type)
        o.put("categorie", categorie)
        o.put("lieu", lieu)
        o.put("dept", dept)
        o.put("debut", debut)
        o.put("fin", fin)
        o.put("enCours", enCours)
        o.put("enCoursDate", enCoursDate)
        o.put("statut", statut)
        o.put("priorite", priorite)
        o.put("echeance", echeance)
        o.put("minutes", minutes)
        o.put("methode", methode)
        o.put("registre", registre)
        o.put("lien", lien)
        o.put("consultation", consultation)
        o.put("resultat", resultat)
        val tableau = JSONArray()
        historique.forEach { tableau.put(it.versJson()) }
        o.put("historique", tableau)
        return o
    }

    companion object {
        fun depuisJson(o: JSONObject): Piste = Piste(
            id = o.optLong("id", 0L),
            texte = o.optString("texte", ""),
            personneId = o.optLong("personneId", 0L),
            creation = o.optLong("creation", 0L),
            faite = o.optBoolean("faite", false),
            cloture = o.optLong("cloture", 0L),
            type = o.optString("type", "P"),
            categorie = o.optString("categorie", ""),
            lieu = o.optString("lieu", ""),
            dept = o.optString("dept", ""),
            debut = o.optString("debut", ""),
            fin = o.optString("fin", ""),
            enCours = o.optString("enCours", ""),
            enCoursDate = o.optLong("enCoursDate", 0L),
            statut = o.optString("statut", "A").ifEmpty { "A" },
            priorite = o.optInt("priorite", 2),
            echeance = o.optString("echeance", ""),
            minutes = o.optInt("minutes", 0),
            methode = o.optString("methode", ""),
            registre = o.optString("registre", ""),
            lien = o.optString("lien", ""),
            consultation = o.optLong("consultation", 0L),
            resultat = o.optString("resultat", ""),
            historique = mutableListOf<Recherche>().apply {
                val tableau = o.optJSONArray("historique")
                if (tableau != null) {
                    for (i in 0 until tableau.length()) {
                        add(Recherche.depuisJson(tableau.getJSONObject(i)))
                    }
                }
            }
        )
    }
}










private val RXM_CP = Regex("(^|, )(\\d{5}|2[AB]\\d{3})(,|$)", RegexOption.IGNORE_CASE)
