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
    // v0.218 : « ~1873 » = vers 1873.
    val naissanceApprox: Boolean = false, val decesApprox: Boolean = false,
    // v0.193 : pour un conjoint, date et lieux du mariage ecrits sur la ligne « Marié(e) le … avec … ».
    val dateUnion: DateGn? = null, val lieuxUnion: List<String> = emptyList()
)

internal class NomAnnees(val nom: String, val naissance: Int?, val deces: Int?, val sexe: String, val naissanceApprox: Boolean = false, val decesApprox: Boolean = false)

private val MOTS_VIDES = setOf(
    "avec", "mari\u00E9", "mari\u00E9e", "\u00E9poux", "\u00E9pouse", "fils", "fille", "de", "d", "et", "le", "la", "n\u00E9", "n\u00E9e",
    "veuf", "veuve", "conjoint", "conjointe", "mariage", "union", "ou", "l\u00E9gitime", "naturel", "naturelle",
    "demi", "du", "des", "\u00E0", "x", "sosa", "homme", "femme"
)
private val PARTICULES = setOf("de", "du", "des", "la", "le", "les", "d", "di", "van", "von", "del")
private val RX_DEBUT_DATE = Regex("^[?~]?(\\d{3,4}|ca|vers|av|ap|avant|apr\u00E8s|dont)([-\u2013].*)?$|^[?~]$|^\\(\\d")
private val RX_PART_PAREN = Regex("(?i)^\\((le|la|les|de|du|des|d')\\)$")
private val RX_NOMBRE_SEUL_GN = Regex("^[?~]?\\d+([-\u2013]\\d+)?$")
private val RX_QUATRE_CHIFFRES_GN = Regex("\\d{4}")
private val RX_NAISS_SYMBOLE_GN = Regex("[\u00B0\u00BA]\\s*(~|ca\\.?\\s*|vers\\s*)?(\\d{4})", RegexOption.IGNORE_CASE)
private val RX_DECES_SYMBOLE_GN = Regex("[\u2020\u271D]\\s*(~|ca\\.?\\s*|vers\\s*)?(\\d{4})", RegexOption.IGNORE_CASE)
private val RX_VERS_GN = Regex("(?i)(~|\\bca\\b|\\bvers\\b)")
// v0.216 : un nombre entre parentheses est l'ANNEE DE NAISSANCE.
private val RX_ANNEE_PAREN_GN = Regex("^\\(\\s*[?~]?\\d{4}\\s*\\)[,;:]?$")

// Geneanet : « Homme sosa Pierre Henri BRUNO ?1727-1774 », « Jeanne Francoise Gall (Le) 1662-1714 ».
// La casse ne permet pas de distinguer prenoms et nom : on garde le nom COMPLET tel qu'ecrit ;
// c'est la base qui dit si cette personne existe (comparaison par mots).
internal fun extraireNomGn(brut: String, deuxMotsMini: Boolean = true): NomAnnees? {
    var s = brut.trim().trimStart('-', '\u2022', '*', '\u00B7', ' ')
    val iAvec = RX_AVEC_GN.find(s)
    if (iAvec != null) s = s.substring(iAvec.range.last + 1).trim()
    val tokens = s.split(RX_ESPACES_GN).filter { it.isNotEmpty() }
    var i = 0
    var sexe = ""
    var parenNaiss: Int? = null
    while (i < tokens.size) {
        val t = tokens[i].lowercase().trimEnd('\'', '\u2019', ',', ':', ';', '.')
        if (t == "homme") sexe = "M" else if (t == "femme") sexe = "F"
        else if (RX_ANNEE_PAREN_GN.matches(t) && (sexe.isNotEmpty() || i > 0)) { parenNaiss = RX_QUATRE_CHIFFRES_GN.find(t)?.value?.toInt() }
        else if (RX_NOMBRE_SEUL_GN.matches(t) && (sexe.isNotEmpty() || i > 0)) { /* v0.214 : numero (Sosa) ou annees apres « Homme/Femme » : jamais un prenom */ }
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
        // v0.213 : « Homme » / « Femme » (indication de sexe) n'est JAMAIS un prenom ni un nom.
        val mot = bas.trimEnd(':', ';', '.')
        if (mot == "homme" || mot == "femme") {
            if (sexe.isEmpty()) sexe = if (mot == "homme") "M" else "F"
            i++
            continue
        }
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
    // v0.218 : symboles de Geneanet : « °1854 » = ne en 1854 ; « †1869 » = decede en 1869 ; « ~1873 » = vers 1873.
    if (tail.any { it == '\u00B0' || it == '\u00BA' || it == '\u2020' || it == '\u271D' }) {
        val mN = RX_NAISS_SYMBOLE_GN.find(tail)
        val mD = RX_DECES_SYMBOLE_GN.find(tail)
        return NomAnnees(
            nom.joinToString(" "), mN?.groupValues?.get(2)?.toInt() ?: parenNaiss, mD?.groupValues?.get(2)?.toInt(), sexe,
            mN?.groupValues?.get(1)?.isNotEmpty() == true, mD?.groupValues?.get(1)?.isNotEmpty() == true
        )
    }
    val gauche = tail.substringBefore('-'); val droite = if (tail.contains('-')) tail.substringAfter('-') else ""
    val naiss = RX_QUATRE_CHIFFRES_GN.find(gauche)?.value?.toInt() ?: parenNaiss
    val deces = RX_QUATRE_CHIFFRES_GN.find(droite)?.value?.toInt()
    val approxN = RX_VERS_GN.containsMatchIn(gauche.substringBefore(RX_QUATRE_CHIFFRES_GN.find(gauche)?.value ?: "\u0000"))
    val approxD = RX_VERS_GN.containsMatchIn(droite.substringBefore(RX_QUATRE_CHIFFRES_GN.find(droite)?.value ?: "\u0000"))
    return NomAnnees(nom.joinToString(" "), naiss, deces, sexe, naiss != null && approxN, deces != null && approxD)
}

internal fun enteteEstRubrique(ligne: String): Boolean = enteteGn(ligne) != null

private val RX_AVEC_GN = Regex("(?i)\\bavec\\b")
private val RX_ESPACES_GN = Regex("\\s+")
private val RX_LE_SUITE_GN = Regex("(?i)\\ble\\s+(.*)$")
private val RX_AVEC_DEBUT_GN = Regex("(?i)^\\s*avec\\b")
private val RX_ET_GN = Regex("\\s+(?:et|&)\\s+")
private val RX_NON_ALNUM_GN = Regex("[^a-z0-9]+")

// v0.195 : expressions COMPILEES UNE FOIS (les compiler a chaque ligne figeait l'ecran sur une grosse base).
private class EnteteGnDef(val rx: Regex, val rel: RelGn?)
private const val NB_GN = "( ?\\(\\d+\\))?"
private val ENTETES_GN = listOf(
    EnteteGnDef(Regex("parents?$NB_GN"), RelGn.PARENT),
    EnteteGnDef(Regex("grands?[- ]parents?( paternels?| maternels?)?$NB_GN"), RelGn.GRAND_PARENT),
    EnteteGnDef(Regex("arriere.*"), null),
    // v0.215 : « Oncles et tantes » seuls : jamais des freres et soeurs.
    EnteteGnDef(Regex("(oncles?|tantes?|cousins?|cousines?|neveux?|nieces?)( et (oncles?|tantes?|cousins?|cousines?|neveux?|nieces?))*$NB_GN"), null),
    EnteteGnDef(Regex("((demi[- ])?freres?( et (demi[- ])?so[e]urs?)?|so[e]urs?|fratrie)( .*)?$NB_GN"), RelGn.FRATRIE),
    EnteteGnDef(Regex("enfants?$NB_GN|(mariages?|unions?) et enfants?$NB_GN"), RelGn.ENFANT),
    EnteteGnDef(Regex("(conjoints?|epoux|epouse|mariages?|unions?)$NB_GN"), RelGn.CONJOINT),
    EnteteGnDef(Regex("(sources?|notes?|biographie|evenements.*|chronologie|documents?|photos?|arbre.*|descendance.*|temoins?|sosa ?:.*)$NB_GN"), null)
)

private fun enteteGn(ligne: String): Pair<Boolean, RelGn?>? {
    val n = sansAccents(ligne).lowercase().replace("\u0153", "oe").replace("(s)", "").trim().trimStart('-', '\u2022', '*', ' ').trimEnd(':', ' ')
    for (d in ENTETES_GN) if (d.rx.matches(n)) return Pair(true, d.rel)
    return null
}

// v0.215 : « Grands parents paternels, oncles et tantes » : les DEUX premieres personnes sont les grands-parents ;
// les suivantes (oncles et tantes, enfants des grands-parents) ne sont ni grands-parents ni freres et soeurs.
private val RX_GP_ONCLES = Regex("(?i)^\\s*[-\u2022*]?\\s*grands?[- ]parents?.*(oncles?|tantes?)")

private val RX_MARIE_LIGNE = Regex("(?i)^\\s*(mari\u00E9|mari\u00E9e|pacs\u00E9|pacs\u00E9e|divorc\u00E9|divorc\u00E9e|fianc\u00E9|fianc\u00E9e|union libre)\\b")
private val RX_FILS_DE = Regex("(?i)\\b(?:fils|fille)\\s+(?:l\u00E9gitime\\s+|naturel(?:le)?\\s+)?de\\s+(.+?)\\s+et\\s+de\\s+(.+?)(?:[.;]|$|,\\s)")
private val RX_MARIE_AVEC = Regex("(?i)(?:\\b(?:mari\u00E9|mari\u00E9e|\u00E9poux|\u00E9pouse)\\b[^.;\\n]*?\\bavec|\\b(?:veuf|veuve)\\s+de)\\s+([^.;\\n,]+)")
private val RX_FRATRIE_DE = Regex("(?i)\\b(?:demi-)?(?:fr\u00E8re|s\u0153ur|so[e]ur)\\s+de\\s+([^.;\\n,]+)")
private val RX_PARENT_DE = Regex("(?i)\\b(?:p\u00E8re|m\u00E8re)\\s+de\\s+([^.;\\n,]+)")

private val CACHE_CITATIONS = object : LinkedHashMap<String, List<CitationGn>>(32, 0.75f, true) {
    // v0.223 : 64 textes seulement -> avec plus de 64 blocs Geneanet, l'analyse etait refaite sans cesse ET les memos du calcul
    // global (candidats par citation) ne servaient jamais, car chaque analyse rendait de NOUVEAUX objets.
    override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, List<CitationGn>>?) = size > 4000
}

// Resultat memorise par texte (l'analyse est deterministe et la fiche est relue a chaque affichage).
fun citationsGeneanet(texte: String): List<CitationGn> = synchronized(CACHE_CITATIONS) {
    CACHE_CITATIONS.getOrPut(texte) { citationsGeneanetCalcul(texte) }
}

private fun citationsGeneanetCalcul(texte: String): List<CitationGn> {
    val res = mutableListOf<CitationGn>()
    var section: RelGn? = null
    var rangParent = 0
    var oncles = false
    var gpCompte = 0
    fun ajouter(rel: RelGn, fragment: String, ligne: String, ordre: Boolean = false, union: Pair<DateGn?, List<String>>? = null) {
        val n = extraireNomGn(fragment) ?: return
        var sexe = n.sexe
        // Geneanet range les parents ainsi : pere puis mere.
        if (rel == RelGn.PARENT && sexe == "" && ordre) { sexe = if (rangParent == 0) "M" else if (rangParent == 1) "F" else ""; rangParent++ }
        res.add(CitationGn(rel, n.nom, n.naissance, n.deces, sexe, ligne, n.naissanceApprox, n.decesApprox, union?.first, union?.second ?: emptyList()))
    }
    for (brut in texte.lines()) {
        val ligne = brut.trim()
        if (ligne.isEmpty()) continue
        if (RX_GP_ONCLES.containsMatchIn(sansAccents(ligne))) { section = RelGn.GRAND_PARENT; oncles = true; gpCompte = 0; rangParent = 0; continue }
        val ent = enteteGn(ligne)
        if (ent != null) { section = ent.second; rangParent = 0; oncles = false; continue }
        // « Mariee le 9 novembre 1719 (jeudi), Plouguer, ..., avec sosa Antoine BRUNO ca 1672-1752 dont » : les enfants suivent.
        if (RX_MARIE_LIGNE.containsMatchIn(ligne)) {
            if (RX_AVEC_GN.containsMatchIn(ligne)) {
                val apresLe = RX_LE_SUITE_GN.find(ligne)?.groupValues?.get(1)
                ajouter(RelGn.CONJOINT, ligne, ligne, union = apresLe?.let { dateEtLieuxGn(it) })
            }
            section = RelGn.ENFANT
            continue
        }
        if (RX_AVEC_DEBUT_GN.containsMatchIn(ligne)) { ajouter(RelGn.CONJOINT, ligne, ligne); continue }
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
        for (morceau in ligne.split(RX_ET_GN)) {
            if (oncles && rel == RelGn.GRAND_PARENT && gpCompte >= 2) break // oncles et tantes : ignores
            val avant = res.size
            ajouter(rel, morceau, ligne, ordre = true)
            if (oncles) gpCompte += res.size - avant
        }
    }
    return res.distinctBy { Triple(it.relation, nn(it.nom), it.annee) }
}

// v0.216 : un nom de famille APPROCHANT (variante d'orthographe : Dupont / Dupond / Duppont, Lemaitre / Lemaistre)
// est considere comme le meme nom : memes sons apres simplification, ou une seule lettre d'ecart (mots de 5 lettres et plus).
private val memoPhonNom = MemoTexte<String>(max = 100000)
private val RX_DOUBLE_GN = Regex("(.)\\1+")
private val RX_FIN_ER_GN = Regex("(ert|erre|er)$")
private val RX_FIN_AN_GN = Regex("(ant|and|ent|en|an)$")

// v0.223 : memorise et expressions precompilees (avant : quatre Regex construites a CHAQUE comparaison de noms).
internal fun phonNom(m: String): String = memoPhonNom.lire(m) { phonNomCalcul(it) }!!

private fun phonNomCalcul(m: String): String {
    var t = sansAccents(m).lowercase().replace("y", "i").replace("ph", "f").replace("th", "t").replace("ck", "k").replace("ai", "e").replace("ei", "e")
        .replace("w", "v").replace("h", "")
    t = t.replace(RX_DOUBLE_GN, "$1")
    t = t.trimEnd('s', 'x')
    // v0.217 : finales equivalentes : ER / ERT / ERRE ; AN / AND / ANT / EN / ENT.
    t = t.replace(RX_FIN_ER_GN, "er").replace(RX_FIN_AN_GN, "an")
    return t.trimEnd('t', 'd')
}

// v0.217 : particules ignorees dans la comparaison des noms (Le Roux = Roux, De La Fontaine = Fontaine).
private val PARTICULES_NOM_GN = setOf("le", "la", "les", "de", "du", "des", "d", "l", "von", "van")

internal fun sansParticules(mots: List<String>): List<String> = mots.filter { it !in PARTICULES_NOM_GN }

// Noms composes ou non, avec ou sans particule : au moins un mot du nom (hors particules) correspond, a une variante pres.
internal fun nomsCompatibles(nomMots: List<String>, mots: Collection<String>): Boolean {
    val a = sansParticules(nomMots)
    if (a.isEmpty()) return false
    val motsUtiles = mots.filter { m -> m !in PARTICULES_NOM_GN }
    return a.any { motDansNom(it, motsUtiles) }
}

private fun ecartUn(a: String, b: String): Boolean {
    if (Math.abs(a.length - b.length) > 1) return false
    var i = 0
    while (i < a.length && i < b.length && a[i] == b[i]) i++
    if (a.length == b.length) return a.substring(i + 1) == b.substring(i + 1)
    return if (a.length > b.length) a.substring(i + 1) == b.substring(i) else b.substring(i + 1) == a.substring(i)
}

internal fun nomApprochant(a: String, b: String): Boolean =
    a == b || phonNom(a) == phonNom(b) || (a.length >= 5 && b.length >= 5 && ecartUn(a, b))

internal fun motDansNom(m: String, mots: Collection<String>): Boolean = m in mots || mots.any { nomApprochant(m, it) }

internal fun nn(s: String): String = sansAccents(s).lowercase().replace(RX_NON_ALNUM_GN, " ").trim()

// Noms normalises de toute la base, calcules UNE FOIS par appel (et non par citation).
class EntreeNomGn(val p: Personne, val prenom: String, val nomMots: List<String>, val prenoms: List<String> = listOf(prenom), val annee: Int? = null) {
    // v0.223 : cle du nom (memos de comparaison).
    val nomCle: String by lazy(LazyThreadSafetyMode.NONE) { nomMots.joinToString(" ") }
}

// v0.223 : index regroupe par premier prenom (avant : toute la base parcourue pour chaque citation) ; recalcule si l'index change.
private var groupesIndex: List<EntreeNomGn>? = null
private var groupesPrenom: Map<String, List<EntreeNomGn>> = emptyMap()

internal fun parPrenomGn(index: List<EntreeNomGn>): Map<String, List<EntreeNomGn>> = synchronized(CACHE_CITATIONS) {
    if (groupesIndex !== index) { groupesPrenom = index.groupBy { it.prenom }; groupesIndex = index }
    groupesPrenom
}

private val memoNomsCompatibles = MemoTexte<Boolean>(max = 200000)

fun indexNomsGn(personnes: List<Personne>): List<EntreeNomGn> = personnes.mapNotNull { q ->
    val pr = nn(q.prenoms).substringBefore(' ')
    val nm = nn(q.nom).split(' ').filter { it.isNotEmpty() }
    if (pr.isEmpty() || nm.isEmpty()) null
    else EntreeNomGn(q, pr, nm, nn(q.prenoms).split(' ').filter { it.isNotEmpty() }, anneeDe(q.dateNaissance))
}

private var memoSignature = 0
private var memoIndex: List<EntreeNomGn>? = null

// Index memorise : reconstruit seulement si un nom, un prenom ou le nombre de fiches a change
// (l'export PDF demande les observations de chaque fiche ; sans cela l'index serait refait a chaque fois).
fun indexNomsGnMemo(personnes: List<Personne>): List<EntreeNomGn> = synchronized(CACHE_CITATIONS) {
    var sig = personnes.size
    for (q in personnes) sig = sig * 31 + q.nom.hashCode() * 17 + q.prenoms.hashCode() + System.identityHashCode(q)
    val m = memoIndex
    if (m != null && sig == memoSignature && m.size <= personnes.size) return m
    val neuf = indexNomsGn(personnes)
    memoIndex = neuf; memoSignature = sig
    neuf
}

// Fiches de la base dont le premier prenom est le premier mot ecrit et dont tous les mots du nom figurent
// dans le nom ecrit (par mots, sans accents ni casse). Departage par les annees : meme naissance (ou a 2 ans
// pres) ; sinon ecartee.
fun candidatsGn(c: CitationGn, personnes: List<Personne>, index: List<EntreeNomGn>? = null): List<Personne> {
    val mots = nn(c.nom).split(' ').toSet()
    val premier = nn(c.nom).substringBefore(' ')
    val motsCle = mots.sorted().joinToString(" ")
    val tous = parPrenomGn(index ?: indexNomsGn(personnes)).getOrElse(premier) { emptyList() }.filter { e ->
        // v0.200 : identification = nom + TOUS les prenoms (ou, a defaut, la meme annee de naissance).
        e.prenom == premier && (memoNomsCompatibles.lire(e.nomCle + "|" + motsCle) { nomsCompatibles(e.nomMots, mots) } == true) &&
            (e.prenoms.all { it in mots } || (c.annee != null && e.annee != null && c.annee == e.annee)) &&
            !(c.sexe != "" && e.p.sexe != "" && c.sexe != e.p.sexe)
    }.map { it.p }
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
        nm.isNotEmpty() && nomsCompatibles(nm, mots) && prenoms.any { it in mots } &&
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
    RelGn.PARENT -> if (sexe == "M") "p\u00E8re" else if (sexe == "F") "m\u00E8re" else "parent"
    RelGn.GRAND_PARENT -> if (sexe == "M") "grand-p\u00E8re" else if (sexe == "F") "grand-m\u00E8re" else "grand-parent"
    RelGn.FRATRIE -> if (sexe == "M") "fr\u00E8re" else if (sexe == "F") "s\u0153ur" else "fr\u00E8re ou s\u0153ur"
    RelGn.ENFANT -> if (sexe == "M") "fils" else if (sexe == "F") "fille" else "enfant"
    RelGn.CONJOINT -> if (sexe == "M") "\u00E9poux" else if (sexe == "F") "\u00E9pouse" else "conjoint(e)"
}
