package com.plime.geneapoche

// v0.191 : relations de parente lues dans le texte RECOPIE A LA MAIN dans le bloc Geneanet
// (parents, grands-parents, freres et soeurs, enfants, conjoints). Le texte n'est jamais interprete
// au-dela de ce qui y est ecrit : une personne n'est retenue que si une ligne ou une phrase la
// designe sans ambiguite (rubrique « Parents », « fils de X et de Y », « Marie avec X »...).
// Aucun acces a Internet.

enum class RelGn { PARENT, GRAND_PARENT, FRATRIE, ENFANT, CONJOINT }

// Personne citee dans le texte, avec la relation ecrite PAR RAPPORT au proprietaire de l'entree.
// `nom` = nom complet tel qu'ecrit (le « Gall (Le) » de Geneanet devient « Le Gall »).
class CitationGn(
    val relation: RelGn, val nom: String, val annee: Int?, val anneeDeces: Int?, val sexe: String, val ligne: String,
    // v0.193 : pour un conjoint, date et lieux du mariage ecrits sur la ligne « Marié(e) le … avec … ».
    val dateUnion: DateGn? = null, val lieuxUnion: List<String> = emptyList()
)

internal class NomAnnees(val nom: String, val naissance: Int?, val deces: Int?, val sexe: String)

private val MOTS_VIDES = setOf(
    "avec", "marié", "mariée", "époux", "épouse", "fils", "fille", "de", "d", "et", "le", "la", "né", "née",
    "veuf", "veuve", "conjoint", "conjointe", "mariage", "union", "ou", "légitime", "naturel", "naturelle",
    "demi", "du", "des", "à", "x", "sosa", "homme", "femme"
)
private val PARTICULES = setOf("de", "du", "des", "la", "le", "les", "d", "di", "van", "von", "del")
private val RX_DEBUT_DATE = Regex("^[?~]?(\\d{3,4}|ca|vers|av|ap|avant|après|dont)([-–].*)?$|^[?~]$|^\\(\\d")
private val RX_PART_PAREN = Regex("(?i)^\\((le|la|les|de|du|des|d')\\)$")
private val RX_QUATRE_CHIFFRES_GN = Regex("\\d{4}")

// Geneanet : « Homme sosa Pierre Henri BRUNO ?1727-1774 », « Jeanne Francoise Gall (Le) 1662-1714 ».
// La casse ne permet pas de distinguer prenoms et nom : on garde le nom COMPLET tel qu'ecrit ;
// c'est la base qui dit si cette personne existe (comparaison par mots).
internal fun extraireNomGn(brut: String, deuxMotsMini: Boolean = true): NomAnnees? {
    var s = brut.trim().trimStart('-', '•', '*', '·', ' ')
    val iAvec = Regex("(?i)\\bavec\\b").find(s)
    if (iAvec != null) s = s.substring(iAvec.range.last + 1).trim()
    val tokens = s.split(Regex("\\s+")).filter { it.isNotEmpty() }
    var i = 0
    var sexe = ""
    while (i < tokens.size) {
        val t = tokens[i].lowercase().trimEnd('\'', '’', ',')
        if (t == "homme") sexe = "M" else if (t == "femme") sexe = "F"
        else if (t !in MOTS_VIDES) break
        i++
    }
    val nom = mutableListOf<String>()
    while (i < tokens.size) {
        val t = tokens[i]
        if (RX_DEBUT_DATE.matches(t) || t.any { it.isDigit() }) break
        val enParen = RX_PART_PAREN.matches(t)
        val bas = t.trimEnd(',').lowercase()
        if (!enParen && !t[0].isUpperCase() && bas !in PARTICULES) break
        nom.add(t.trimEnd(','))
        i++
        if (t.endsWith(",")) break
    }
    if (nom.isNotEmpty() && RX_PART_PAREN.matches(nom.last()) && nom.size >= 2) {
        val part = nom.removeAt(nom.size - 1).trim('(', ')')
        nom.add(nom.size - 1, part.replaceFirstChar { it.uppercase() })
    }
    while (nom.isNotEmpty() && nom.last().lowercase() in PARTICULES) nom.removeAt(nom.size - 1)
    if (nom.isEmpty() || (deuxMotsMini && nom.size < 2) || !nom[0][0].isUpperCase()) return null
    val tail = tokens.subList(i, tokens.size).joinToString(" ").substringBefore("dont")
    val gauche = tail.substringBefore('-'); val droite = if (tail.contains('-')) tail.substringAfter('-') else ""
    val naiss = RX_QUATRE_CHIFFRES_GN.find(gauche)?.value?.toInt()
    val deces = RX_QUATRE_CHIFFRES_GN.find(droite)?.value?.toInt()
    return NomAnnees(nom.joinToString(" "), naiss, deces, sexe)
}

internal fun enteteEstRubrique(ligne: String): Boolean = enteteGn(ligne) != null

private fun enteteGn(ligne: String): Pair<Boolean, RelGn?>? {
    val n = sansAccents(ligne).lowercase().replace("œ", "oe").replace("(s)", "").trim().trimStart('-', '•', '*', ' ').trimEnd(':', ' ')
    val nb = "( ?\\(\\d+\\))?"
    return when {
        Regex("parents?$nb").matches(n) -> Pair(true, RelGn.PARENT)
        Regex("grands?[- ]parents?( paternels?| maternels?)?$nb").matches(n) -> Pair(true, RelGn.GRAND_PARENT)
        Regex("arriere.*").matches(n) -> Pair(true, null)
        Regex("((demi[- ])?freres?( et (demi[- ])?so[e]urs?)?|so[e]urs?|fratrie)( .*)?$nb").matches(n) -> Pair(true, RelGn.FRATRIE)
        Regex("enfants?$nb|(mariages?|unions?) et enfants?$nb").matches(n) -> Pair(true, RelGn.ENFANT)
        Regex("(conjoints?|epoux|epouse|mariages?|unions?)$nb").matches(n) -> Pair(true, RelGn.CONJOINT)
        Regex("(sources?|notes?|biographie|evenements.*|chronologie|documents?|photos?|arbre.*|descendance.*|temoins?|sosa ?:.*)$nb").matches(n) -> Pair(true, null)
        else -> null
    }
}

private val RX_MARIE_LIGNE = Regex("(?i)^\\s*(marié|mariée|pacsé|pacsée|divorcé|divorcée|fiancé|fiancée|union libre)\\b")
private val RX_FILS_DE = Regex("(?i)\\b(?:fils|fille)\\s+(?:légitime\\s+|naturel(?:le)?\\s+)?de\\s+(.+?)\\s+et\\s+de\\s+(.+?)(?:[.;]|$|,\\s)")
private val RX_MARIE_AVEC = Regex("(?i)(?:\\b(?:marié|mariée|époux|épouse)\\b[^.;\\n]*?\\bavec|\\b(?:veuf|veuve)\\s+de)\\s+([^.;\\n,]+)")
private val RX_FRATRIE_DE = Regex("(?i)\\b(?:demi-)?(?:frère|sœur|so[e]ur)\\s+de\\s+([^.;\\n,]+)")
private val RX_PARENT_DE = Regex("(?i)\\b(?:père|mère)\\s+de\\s+([^.;\\n,]+)")

fun citationsGeneanet(texte: String): List<CitationGn> {
    val res = mutableListOf<CitationGn>()
    var section: RelGn? = null
    var rangParent = 0
    fun ajouter(rel: RelGn, fragment: String, ligne: String, ordre: Boolean = false, union: Pair<DateGn?, List<String>>? = null) {
        val n = extraireNomGn(fragment) ?: return
        var sexe = n.sexe
        // Geneanet range les parents ainsi : pere puis mere.
        if (rel == RelGn.PARENT && sexe == "" && ordre) { sexe = if (rangParent == 0) "M" else if (rangParent == 1) "F" else ""; rangParent++ }
        res.add(CitationGn(rel, n.nom, n.naissance, n.deces, sexe, ligne, union?.first, union?.second ?: emptyList()))
    }
    for (brut in texte.lines()) {
        val ligne = brut.trim()
        if (ligne.isEmpty()) continue
        val ent = enteteGn(ligne)
        if (ent != null) { section = ent.second; rangParent = 0; continue }
        // « Mariee le 9 novembre 1719 (jeudi), Plouguer, ..., avec sosa Antoine BRUNO ca 1672-1752 dont » : les enfants suivent.
        if (RX_MARIE_LIGNE.containsMatchIn(ligne)) {
            if (Regex("(?i)\\bavec\\b").containsMatchIn(ligne)) {
                val apresLe = Regex("(?i)\\ble\\s+(.*)$").find(ligne)?.groupValues?.get(1)
                ajouter(RelGn.CONJOINT, ligne, ligne, union = apresLe?.let { dateEtLieuxGn(it) })
            }
            section = RelGn.ENFANT
            continue
        }
        if (Regex("(?i)^\\s*avec\\b").containsMatchIn(ligne)) { ajouter(RelGn.CONJOINT, ligne, ligne); continue }
        // phrases ecrites : « fils de X et de Y », « marie avec X », « frere de X », « pere de X »
        var phrase = false
        RX_FILS_DE.find(ligne)?.let { m -> phrase = true; ajouter(RelGn.PARENT, m.groupValues[1], ligne); ajouter(RelGn.PARENT, m.groupValues[2], ligne) }
        RX_MARIE_AVEC.find(ligne)?.let { m -> phrase = true; ajouter(RelGn.CONJOINT, m.groupValues[1], ligne) }
        RX_FRATRIE_DE.find(ligne)?.let { m -> phrase = true; ajouter(RelGn.FRATRIE, m.groupValues[1], ligne) }
        RX_PARENT_DE.find(ligne)?.let { m -> phrase = true; ajouter(RelGn.ENFANT, m.groupValues[1], ligne) }
        if (phrase) continue
        // lignes de liste sous une rubrique : « Homme sosa Pierre BRUNO 1727-1774 », « A 1712-1772 et B 1731-1772 »
        val rel = section ?: continue
        if (ligne.length > 160) continue
        for (morceau in ligne.split(Regex("\\s+(?:et|&)\\s+"))) ajouter(rel, morceau, ligne, ordre = true)
    }
    return res.distinctBy { Triple(it.relation, nn(it.nom), it.annee) }
}

internal fun nn(s: String): String = sansAccents(s).lowercase().replace(Regex("[^a-z0-9]+"), " ").trim()

// Fiches de la base dont le premier prenom ET tous les mots du nom figurent dans le nom ecrit (par mots,
// sans accents ni casse). Departage par les annees : meme naissance (ou a 2 ans pres) ; sinon ecartee.
fun candidatsGn(c: CitationGn, personnes: List<Personne>): List<Personne> {
    val mots = nn(c.nom).split(' ').toSet()
    val premier = nn(c.nom).substringBefore(' ')
    val tous = personnes.filter { q ->
        val pr = nn(q.prenoms).substringBefore(' '); val nm = nn(q.nom).split(' ').filter { it.isNotEmpty() }
        // le premier mot ecrit est le premier prenom ; un sexe connu des deux cotes doit concorder
        pr.isNotEmpty() && nm.isNotEmpty() && pr == premier && nm.all { it in mots } &&
            !(c.sexe != "" && q.sexe != "" && c.sexe != q.sexe)
    }
    val gardes = tous.filter { q ->
        val nq = anneeDe(q.dateNaissance); val dq = anneeDe(q.dateDeces)
        when {
            c.annee != null && nq != null -> Math.abs(nq - c.annee) <= 2
            c.anneeDeces != null && dq != null -> Math.abs(dq - c.anneeDeces) <= 2
            else -> true
        }
    }
    if (gardes.size > 1 && c.annee != null) {
        val exacts = gardes.filter { anneeDe(it.dateNaissance) == c.annee }
        if (exacts.isNotEmpty()) return exacts
    }
    return gardes
}

// v0.194 : personnes DEJA liees dans la base selon la relation citee (frere/soeur = meme pere ou meme mere,
// parent, enfant, conjoint...) dont le nom correspond de facon SOUPLE : tous les mots du nom ET au moins un
// prenom figurent dans le nom ecrit, quelle que soit l'annee (les « ?1679 » de Geneanet sont des estimations).
// Un lien deja present dans la base prouve la correspondance ; l'ecart d'annee est signale a part.
fun candidatsLiesGn(c: CitationGn, o: Personne, personnes: List<Personne>): List<Personne> {
    fun par(id: Long) = if (id == 0L) null else personneParId(personnes, id)
    val lies: List<Personne> = when (c.relation) {
        RelGn.PARENT -> listOfNotNull(par(o.pere), par(o.mere))
        RelGn.GRAND_PARENT -> listOfNotNull(par(o.pere), par(o.mere)).flatMap { listOfNotNull(par(it.pere), par(it.mere)) }
        RelGn.FRATRIE -> personnes.filter { q -> q.id != o.id && ((o.pere != 0L && q.pere == o.pere) || (o.mere != 0L && q.mere == o.mere)) }
        RelGn.ENFANT -> enfantsDe(o, personnes)
        RelGn.CONJOINT -> personnes.filter { q -> q.id != o.id && (q.id in o.tousConjoints() || o.id in q.tousConjoints()) }
    }
    val mots = nn(c.nom).split(' ').toSet()
    val ok = lies.filter { q ->
        val nm = nn(q.nom).split(' ').filter { it.isNotEmpty() }
        val prenoms = nn(q.prenoms).split(' ').filter { it.isNotEmpty() }
        nm.isNotEmpty() && nm.all { it in mots } && prenoms.any { it in mots } &&
            !(c.sexe != "" && q.sexe != "" && c.sexe != q.sexe)
    }.distinctBy { it.id }
    if (ok.size > 1 && c.annee != null) {
        // plusieurs freres/soeurs aux prenoms voisins : le plus proche par l'annee de naissance
        val avecAnnee = ok.mapNotNull { q -> anneeDe(q.dateNaissance)?.let { q to Math.abs(it - c.annee) } }
        val mini = avecAnnee.minOfOrNull { it.second }
        if (mini != null) return avecAnnee.filter { it.second == mini }.map { it.first }
    }
    return ok
}

enum class EtatLienGn { DEJA, ABSENT, AUTRE }

fun etatLienGn(rel: RelGn, o: Personne, q: Personne, personnes: List<Personne>): EtatLienGn {
    fun par(id: Long) = if (id == 0L) null else personneParId(personnes, id)
    return when (rel) {
        RelGn.PARENT -> when {
            o.pere == q.id || o.mere == q.id -> EtatLienGn.DEJA
            (q.sexe == "M" && o.pere != 0L) || (q.sexe == "F" && o.mere != 0L) -> EtatLienGn.AUTRE
            else -> EtatLienGn.ABSENT
        }
        RelGn.GRAND_PARENT -> {
            val gp = listOfNotNull(par(o.pere), par(o.mere)).flatMap { listOf(it.pere, it.mere) }
            if (q.id in gp) EtatLienGn.DEJA else EtatLienGn.ABSENT
        }
        RelGn.FRATRIE -> if ((o.pere != 0L && o.pere == q.pere) || (o.mere != 0L && o.mere == q.mere)) EtatLienGn.DEJA else EtatLienGn.ABSENT
        RelGn.ENFANT -> if (q.pere == o.id || q.mere == o.id || q.id in o.enfants) EtatLienGn.DEJA else EtatLienGn.ABSENT
        RelGn.CONJOINT -> if (q.id in o.tousConjoints() || o.id in q.tousConjoints()) EtatLienGn.DEJA else EtatLienGn.ABSENT
    }
}

fun libelleRelGn(rel: RelGn, sexe: String): String = when (rel) {
    RelGn.PARENT -> if (sexe == "M") "père" else if (sexe == "F") "mère" else "parent"
    RelGn.GRAND_PARENT -> if (sexe == "M") "grand-père" else if (sexe == "F") "grand-mère" else "grand-parent"
    RelGn.FRATRIE -> if (sexe == "M") "frère" else if (sexe == "F") "sœur" else "frère ou sœur"
    RelGn.ENFANT -> if (sexe == "M") "fils" else if (sexe == "F") "fille" else "enfant"
    RelGn.CONJOINT -> if (sexe == "M") "époux" else if (sexe == "F") "épouse" else "conjoint(e)"
}
