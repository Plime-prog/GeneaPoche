package com.plime.geneapoche

// v0.191 : relations de parente lues dans le texte RECOPIE A LA MAIN dans le bloc Geneanet
// (parents, grands-parents, freres et soeurs, enfants, conjoints). Le texte n'est jamais interprete
// au-dela de ce qui y est ecrit : une personne n'est retenue que si une ligne ou une phrase la
// designe sans ambiguite (rubrique « Parents », « fils de X et de Y », « Marie avec X »...).
// Aucun acces a Internet.

enum class RelGn { PARENT, GRAND_PARENT, FRATRIE, ENFANT, CONJOINT }

// Personne citee dans le texte, avec la relation ecrite PAR RAPPORT au proprietaire de l'entree.
class CitationGn(val relation: RelGn, val prenoms: String, val nom: String, val annee: Int?, val ligne: String)

private val RX_ANNEE_REL = Regex("\\b(1[0-9]{3}|20[0-2][0-9])\\b")
private val MOTS_VIDES = setOf(
    "avec", "marie", "mariee", "epoux", "epouse", "fils", "fille", "de", "d", "et", "le", "la", "ne", "nee", "pere", "mere",
    "frere", "soeur", "veuf", "veuve", "conjoint", "conjointe", "mariage", "union", "ou", "legitime", "naturel", "naturelle",
    "demi", "du", "des", "a", "x"
)
private val RX_ROMAIN = Regex("^[IVXLC]+$")

private fun estNomFamille(t: String): Boolean {
    val lettres = t.filter { it.isLetter() }
    return lettres.length >= 2 && lettres.all { it.isUpperCase() } && !RX_ROMAIN.matches(lettres)
}
private fun estPrenom(t: String): Boolean {
    val l = t.filter { it.isLetter() }
    return l.length >= 2 && l[0].isUpperCase() && l.drop(1).any { it.isLowerCase() } && t.none { it.isDigit() }
}

// « Marie Yvonne STEPHAN 1785-1855 » -> (« Marie Yvonne », « STEPHAN », 1785). Null si pas de nom net.
internal fun extraireNomGn(brut: String): Triple<String, String, Int?>? {
    var s = brut.trim().trimStart('-', '•', '*', '·', ' ')
    val iAvec = Regex("(?i)\\bavec\\b").find(s)
    if (iAvec != null) s = s.substring(iAvec.range.last + 1).trim()
    val tokens = s.split(Regex("[\\s,;()]+")).filter { it.isNotEmpty() }
    var i = 0
    while (i < tokens.size && sansAccents(tokens[i]).lowercase().trimEnd('\'', '’') in MOTS_VIDES) i++
    // premiere suite « prenoms Capitalises » + « NOM EN MAJUSCULES »
    var j = i
    while (j < tokens.size) {
        var k = j
        while (k < tokens.size && estPrenom(tokens[k])) k++
        if (k > j && k < tokens.size && estNomFamille(tokens[k])) {
            var m = k
            while (m < tokens.size && (estNomFamille(tokens[m]) || (sansAccents(tokens[m]).lowercase() in setOf("de", "du", "des", "la", "le", "d", "di", "van", "von") && m + 1 < tokens.size && estNomFamille(tokens[m + 1])))) m++
            val prenoms = tokens.subList(j, k).joinToString(" ")
            val nom = tokens.subList(k, m).joinToString(" ")
            val reste = tokens.subList(m, tokens.size).joinToString(" ")
            val an = RX_ANNEE_REL.find(reste)?.value?.toInt()
            return Triple(prenoms, nom, an)
        }
        j = if (k > j) k else j + 1
    }
    return null
}

private fun enteteGn(ligne: String): Pair<Boolean, RelGn?>? {
    val n = sansAccents(ligne).lowercase().replace("\u0153", "oe").trim().trimStart('-', '•', '*', ' ').trimEnd(':', ' ')
    val nb = "( ?\\(\\d+\\))?"
    return when {
        Regex("parents?$nb").matches(n) -> Pair(true, RelGn.PARENT)
        Regex("grands?[- ]parents?( paternels?| maternels?)?$nb").matches(n) -> Pair(true, RelGn.GRAND_PARENT)
        Regex("arriere.*").matches(n) -> Pair(true, null)
        Regex("(demi[- ])?(freres? et soeurs?|freres|soeurs|fratrie)( .*)?$nb").matches(n) -> Pair(true, RelGn.FRATRIE)
        Regex("enfants?$nb|(mariages?|unions?) et enfants?$nb").matches(n) -> Pair(true, RelGn.ENFANT)
        Regex("(conjoints?|epoux|epouse|mariages?|unions?)$nb").matches(n) -> Pair(true, RelGn.CONJOINT)
        Regex("(sources?|notes?|biographie|evenements.*|chronologie|documents?|photos?|arbre.*|descendance.*|temoins?)$nb").matches(n) -> Pair(true, null)
        else -> null
    }
}

private val RX_MARIE_LIGNE = Regex("(?i)^\\s*(marié|mariée|pacsé|pacsée|divorcé|divorcée|fiancé|fiancée|union libre)\\b")
private val RX_FILS_DE = Regex("(?i)\\b(?:fils|fille)\\s+(?:légitime\\s+|naturel(?:le)?\\s+)?de\\s+(.+?)\\s+et\\s+de\\s+(.+?)(?:[.;]|$|,\\s)")
private val RX_MARIE_AVEC = Regex("(?i)(?:\\b(?:marié|mariée|époux|épouse)\\b[^.;\\n]*?\\bavec|\\b(?:veuf|veuve)\\s+de)\\s+([^.;\\n,]+)")
private val RX_FRATRIE_DE = Regex("(?i)\\b(?:demi-)?(?:frère|sœur|soeur)\\s+de\\s+([^.;\\n,]+)")
private val RX_PARENT_DE = Regex("(?i)\\b(?:père|mère)\\s+de\\s+([^.;\\n,]+)")

fun citationsGeneanet(texte: String): List<CitationGn> {
    val res = mutableListOf<CitationGn>()
    var section: RelGn? = null
    fun ajouter(rel: RelGn, fragment: String, ligne: String) {
        val nom = extraireNomGn(fragment) ?: return
        res.add(CitationGn(rel, nom.first, nom.second, nom.third, ligne))
    }
    for (brut in texte.lines()) {
        val ligne = brut.trim()
        if (ligne.isEmpty()) continue
        val ent = enteteGn(ligne)
        if (ent != null) { section = ent.second; continue }
        // phrases ecrites : « fils de X et de Y », « marie avec X », « frere de X », « pere de X »
        RX_FILS_DE.find(ligne)?.let { m -> ajouter(RelGn.PARENT, m.groupValues[1], ligne); ajouter(RelGn.PARENT, m.groupValues[2], ligne) }
        RX_MARIE_AVEC.find(ligne)?.let { m -> ajouter(RelGn.CONJOINT, m.groupValues[1], ligne) }
        RX_FRATRIE_DE.find(ligne)?.let { m -> ajouter(RelGn.FRATRIE, m.groupValues[1], ligne) }
        RX_PARENT_DE.find(ligne)?.let { m -> ajouter(RelGn.ENFANT, m.groupValues[1], ligne) }
        if (RX_MARIE_LIGNE.containsMatchIn(ligne)) { section = RelGn.CONJOINT; if (Regex("(?i)\\bavec\\b").containsMatchIn(ligne)) ajouter(RelGn.CONJOINT, ligne, ligne); continue }
        if (Regex("(?i)^\\s*avec\\b").containsMatchIn(ligne)) { ajouter(RelGn.CONJOINT, ligne, ligne); continue }
        // lignes de liste sous une rubrique (une ou deux personnes par ligne : « A 1712-1772 et B 1731-1772 »)
        val rel = section ?: continue
        if (ligne.length > 160) continue
        if (RX_FILS_DE.containsMatchIn(ligne) || RX_MARIE_AVEC.containsMatchIn(ligne) || RX_FRATRIE_DE.containsMatchIn(ligne) || RX_PARENT_DE.containsMatchIn(ligne)) continue
        for (morceau in ligne.split(Regex("\\s+(?:et|&)\\s+"))) ajouter(rel, morceau, ligne)
    }
    return res.distinctBy { Triple(it.relation, sansAccents(it.prenoms).lowercase() + "|" + sansAccents(it.nom).lowercase(), it.annee) }
}

internal fun nn(s: String): String = sansAccents(s).lowercase().replace(Regex("[^a-z0-9]+"), " ").trim()

// Fiches de la base portant ce prenom + ce nom (premier prenom, nom egal). Departage par l'annee de naissance.
fun candidatsGn(c: CitationGn, personnes: List<Personne>): List<Personne> {
    val nom = nn(c.nom); val prenom = nn(c.prenoms).substringBefore(' ')
    val tous = personnes.filter { nn(it.nom) == nom && nn(it.prenoms).substringBefore(' ') == prenom }
    if (tous.size > 1 && c.annee != null) {
        val memeAnnee = tous.filter { anneeDe(it.dateNaissance) == c.annee }
        if (memeAnnee.isNotEmpty()) return memeAnnee
    }
    return tous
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
