package com.plime.geneapoche

// v0.193 : comparaison de l'EN-TETE d'un texte Geneanet recopie (Né le…, Baptisé le…, Décédé le…,
// Inhumé le…, Marié le… avec…) avec la fiche : date et lieu. Aucun reseau ; rien n'est modifie.

class DateGn(val j: Int?, val m: Int?, val a: Int) {
    fun precision() = if (j != null) 3 else if (m != null) 2 else 1
    fun texte(): String = when {
        j != null && m != null -> "%02d/%02d/%04d".format(j, m, a)
        m != null -> "%02d/%04d".format(m, a)
        else -> a.toString()
    }
    fun preposition() = if (j != null || m != null) "le " else "en "
}

class EvtGn(val libelle: String, val date: DateGn?, val lieux: List<String>)

private val MOIS_GN = listOf("janvier", "f\u00E9vrier", "mars", "avril", "mai", "juin", "juillet", "ao\u00FBt", "septembre", "octobre", "novembre", "d\u00E9cembre")
private val RX_DATE_FR = Regex("(?i)^(?:(\\d{1,2})(?:er)?\\s+)?(janvier|f\u00E9vrier|mars|avril|mai|juin|juillet|ao\u00FBt|septembre|octobre|novembre|d\u00E9cembre)\\s+(\\d{4})")
private val RX_PAREN_DEBUT = Regex("^\\s*\\([^)]*\\)")
private val RX_JMA = Regex("(\\d{1,2})/(\\d{1,2})/(\\d{4})")
private val RX_MA = Regex("(\\d{1,2})/(\\d{4})")
private val RX_ANNEE_SEULE = Regex("^(\\d{4})\\b")
private val RX_CODE_COMMUNE = Regex("^[0-9][0-9AB]\\d{3}$")
private val RX_EVT = Regex("(?i)^\\s*(n\u00E9|n\u00E9e|n\u00E9\\(e\\)|baptis\u00E9|baptis\u00E9e|d\u00E9c\u00E9d\u00E9|d\u00E9c\u00E9d\u00E9e|inhum\u00E9|inhum\u00E9e|enterr\u00E9|enterr\u00E9e)\\s+(le|en)\\s+(.*)$")

// « 28 juillet 1697 (dimanche) - Carhaix-Plouguer, 29024, Finistère » -> (date, lieux)
internal fun dateEtLieuxGn(reste: String): Pair<DateGn?, List<String>> {
    val r = reste.trim().replace('\u2019', '\'')
    var date: DateGn? = null
    var apres = r
    val m = RX_DATE_FR.find(r)
    if (m != null) {
        date = DateGn(m.groupValues[1].toIntOrNull(), MOIS_GN.indexOfFirst { sansAccents(it) == sansAccents(m.groupValues[2].lowercase()) } + 1, m.groupValues[3].toInt())
        apres = r.substring(m.range.last + 1)
    } else {
        val y = RX_ANNEE_SEULE.find(r)
        if (y != null) { date = DateGn(null, null, y.groupValues[1].toInt()); apres = r.substring(y.range.last + 1) }
    }
    apres = apres.replace(RX_PAREN_DEBUT, "").trim()
    apres = apres.removePrefix("-").removePrefix(",").trim()
    apres = apres.substringBefore(" avec ").substringBefore(", \u00E0 l'\u00E2ge").substringBefore(" \u00E0 l'\u00E2ge").substringBefore(" dont").trim().trimEnd(',')
    val lieux = apres.split(",").map { it.trim() }.takeWhile { it.isNotEmpty() && !RX_CODE_COMMUNE.matches(it) }.take(3)
    return Pair(date, lieux)
}

// Evenements de l'en-tete : lignes situees AVANT la premiere rubrique (Parents, Union(s)…).
fun enteteGeneanet(texte: String): List<EvtGn> {
    val res = mutableListOf<EvtGn>()
    for (brut in texte.lines()) {
        val l = brut.trim()
        if (l.isEmpty()) continue
        if (enteteEstRubrique(l) && !l.lowercase().startsWith("sosa")) break
        val m = RX_EVT.find(l) ?: continue
        val mot = m.groupValues[1].lowercase()
        val lib = when {
            mot.startsWith("n\u00E9") -> "naissance"
            mot.startsWith("baptis") -> "bapt\u00EAme"
            mot.startsWith("d\u00E9c") -> "d\u00E9c\u00E8s"
            else -> "s\u00E9pulture"
        }
        val (d, lieux) = dateEtLieuxGn(m.groupValues[3])
        if (d != null) res.add(EvtGn(lib, d, lieux))
    }
    return res
}

enum class EtatDateGn { EGAL, VIDE, PRECISE, DIFF, INCONNU }

internal fun dateFicheGn(s: String): DateGn? {
    val t = s.trim()
    RX_JMA.find(t)?.let { return DateGn(it.groupValues[1].toInt(), it.groupValues[2].toInt(), it.groupValues[3].toInt()) }
    RX_MA.find(t)?.let { return DateGn(null, it.groupValues[1].toInt(), it.groupValues[2].toInt()) }
    return anneeDe(t)?.let { DateGn(null, null, it) }
}

fun etatDateGn(fiche: String, gn: DateGn): EtatDateGn {
    if (fiche.isBlank()) return EtatDateGn.VIDE
    val f = dateFicheGn(fiche) ?: return EtatDateGn.INCONNU
    if (f.a != gn.a) return EtatDateGn.DIFF
    if (f.m != null && gn.m != null && f.m != gn.m) return EtatDateGn.DIFF
    if (f.j != null && gn.j != null && f.j != gn.j) return EtatDateGn.DIFF
    return if (gn.precision() > f.precision()) EtatDateGn.PRECISE else EtatDateGn.EGAL
}

// Meme lieu si le nom de la fiche (sans code) contient un des noms Geneanet, ou l'inverse.
// `tous` : le lieu-dit et la commune sont tous deux acceptes (mariage) ; sinon seule la commune.
fun lieuConcordeGn(fiche: String, lieux: List<String>, tous: Boolean): Boolean {
    val fn = nn(fiche).split(' ').filter { w -> w.any { !it.isDigit() } }.joinToString(" ")
    if (fn.isEmpty()) return false
    val cands = (if (tous) lieux else lieux.take(1)).map { nn(it) }.filter { it.isNotEmpty() }
    return cands.any { fn.contains(it) || it.contains(fn) }
}

// Texte des ecarts entre un evenement Geneanet et la fiche ; vide si rien a signaler.
fun ecartsEvtGn(ficheDate: String, ficheLieu: String, e: EvtGn, lieuxTous: Boolean = false): String {
    val d = e.date ?: return ""
    val rem = mutableListOf<String>()
    when (etatDateGn(ficheDate, d)) {
        EtatDateGn.VIDE -> rem.add("date absente de la fiche")
        EtatDateGn.PRECISE -> rem.add("date plus pr\u00E9cise que la fiche (\u00AB " + ficheDate.trim() + " \u00BB)")
        EtatDateGn.DIFF -> rem.add("date diff\u00E9rente de la fiche (\u00AB " + ficheDate.trim() + " \u00BB)")
        else -> {}
    }
    if (e.lieux.isNotEmpty()) {
        if (ficheLieu.isBlank()) rem.add("lieu absent de la fiche")
        else if (!lieuConcordeGn(ficheLieu, e.lieux, lieuxTous)) rem.add("lieu diff\u00E9rent de la fiche (\u00AB " + ficheLieu.trim() + " \u00BB)")
    }
    return rem.joinToString(" ; ")
}

internal fun phraseEvtGn(e: EvtGn, ecarts: String, complement: String = ""): String =
    ": " + e.libelle + complement + " " + (e.date?.preposition() ?: "") + (e.date?.texte() ?: "") +
        (if (e.lieux.isNotEmpty()) " \u00E0 " + e.lieux.joinToString(", ") else "") + " (" + ecarts + ")."
