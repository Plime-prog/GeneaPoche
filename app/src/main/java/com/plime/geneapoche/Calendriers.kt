package com.plime.geneapoche

import java.time.LocalDate

// ================================================================ v0.159
// Calendriers republicain et julien dans les ACTES (logique pure, testee en JVM).
//
// Format interne (inchange pour le republicain) :
//   republicain : "22 Germinal An II" (garde tel quel, conversion affichee)
//   julien      : "05/10/1700 julien" (garde tel quel, conversion affichee)
// Export GEDCOM (convention des logiciels dont Heredis) :
//   "2 DATE @#DFRENCH R@ 22 GERM 2"   "2 DATE @#DJULIAN@ 5 OCT 1700"
// Codes de mois du calendrier republicain : VEND BRUM FRIM NIVO PLUV VENT GERM
// FLOR PRAI MESS THER FRUC COMP (specification GEDCOM, gedcom.io/terms/v7/cal-FRENCH_R).

val MoisRepubliGedcom = listOf(
    "VEND", "BRUM", "FRIM", "NIVO", "PLUV", "VENT", "GERM", "FLOR", "PRAI", "MESS", "THER", "FRUC", "COMP"
)

private val RX_REPUBLI = Regex(
    "^(\\d{1,2})\\s+(\\p{L}+\\.?)\\s+(?:an\\s+)?(\\p{L}+|\\d{1,4})$",
    RegexOption.IGNORE_CASE
)

// Normalise les ecritures d'acte : "1er" -> "1", "2e", "3eme" ; "jour(s)
// complementaire(s)", "sans-culottides" -> "complementaire" ; "l'an" -> "an".
private val RX_ORD_REPUBLI = Regex("^(\\d{1,2})\\s*(?:er|re|e|\u00e8me|eme)\\b", RegexOption.IGNORE_CASE)
private val RX_LAN_REPUBLI = Regex("\\bl'\\s*an\\b", RegexOption.IGNORE_CASE)
private val RX_JOURS_COMPL = Regex("\\bjours?\\s+compl[\u00e9e]mentaires?\\b", RegexOption.IGNORE_CASE)
private val RX_SANS_CUL = Regex("\\bsans[- ]?culottides?\\b", RegexOption.IGNORE_CASE)
private val RX_COMPL = Regex("\\bcompl[\u00e9e]mentaires?\\b", RegexOption.IGNORE_CASE)
private val RX_ESP_REPUBLI = Regex("\\s+")

// Une date republicaine contient forcement des LETTRES (mois). Les dates ordinaires
// (jj/mm/aaaa, aaaa) sortent tout de suite : cette lecture est appelee a chaque
// affichage de date (correctif v0.160 : plus aucune compilation de regex par appel).
private fun contientLettre(s: String): Boolean {
    for (c in s) if (c.isLetter()) return true
    return false
}

// Normalise les ecritures d'acte : "1er" -> "1", "2e", "3eme" ; "jour(s)
// complementaire(s)", "sans-culottides" -> "complementaire" ; "l'an" -> "an".
private fun normaliserRepubli(s: String): String {
    var t = s.trim().replace('\u2019', '\'')
    t = RX_ORD_REPUBLI.replace(t, "$1")
    t = RX_LAN_REPUBLI.replace(t, "an")
    t = RX_JOURS_COMPL.replace(t, "complementaire")
    t = RX_SANS_CUL.replace(t, "complementaire")
    t = RX_COMPL.replace(t, "complementaire")
    return RX_ESP_REPUBLI.replace(t, " ")
}

// Mois republicain avec refus d'un debut AMBIGU ("ven" = vendemiaire ou ventose).
fun moisRepubliSur(s: String): Int? {
    val t = java.text.Normalizer.normalize(s.trim().lowercase(), java.text.Normalizer.Form.NFD)
        .replace(RX_MARQUES, "").replace(RX_NON_LETTRES, "")
    if (t.length < 3) return null
    val exact = MoisRepubli.indexOf(t)
    if (exact >= 0) return exact + 1
    val cand = MoisRepubli.withIndex().filter { it.value.startsWith(t) }
    if (cand.size == 1) return cand[0].index + 1
    if (cand.isEmpty() && (t.startsWith("com") || t.startsWith("san") || t.startsWith("jou"))) return 13
    return null
}

// Lit une date republicaine ("22 Germinal An II", "1er vendemiaire an 12",
// "3 jour complementaire an III", "5 vend. an XI"). Null si non reconnue
// ou hors des bornes reelles (an I a XIV, 6e jour complementaire seulement
// les ans sextiles III, VII, XI).
fun lireRepubli(s: String): DateRepublicaine? {
    if (!contientLettre(s)) return null
    val t = normaliserRepubli(s)
    if (t.isEmpty()) return null
    val m = RX_REPUBLI.find(t) ?: return null
    val jour = m.groupValues[1].toIntOrNull() ?: return null
    val mois = moisRepubliSur(m.groupValues[2]) ?: return null
    val an = anneeRepubli(m.groupValues[3]) ?: return null
    val r = DateRepublicaine(an, mois, jour)
    return if (republicainVersGregorien(r) != null) r else null
}

// ------------------------------------------------------------ calendrier julien

private val RX_JULIEN_NUM = Regex(
    "^(\\d{1,2})[./\\- ](\\d{1,2})[./\\- ](\\d{4})\\s*\\(?\\s*(?:julien|jul\\.?)\\s*\\)?$",
    RegexOption.IGNORE_CASE
)
private val RX_JULIEN_LETTRES = Regex(
    "^(\\d{1,2})(?:er)?\\s+(\\p{L}+\\.?)\\s+(\\d{4})\\s*\\(?\\s*(?:julien|jul\\.?)\\s*\\)?$",
    RegexOption.IGNORE_CASE
)

data class DateJulienne(val jour: Int, val mois: Int, val an: Int)

fun lireJulien(s: String): DateJulienne? {
    if (s.length < 9 || !s.contains("jul", ignoreCase = true)) return null
    val t = s.trim()
    var j: Int; var mo: Int; var a: Int
    val n = RX_JULIEN_NUM.find(t)
    if (n != null) {
        j = n.groupValues[1].toInt(); mo = n.groupValues[2].toInt(); a = n.groupValues[3].toInt()
    } else {
        val l = RX_JULIEN_LETTRES.find(t) ?: return null
        j = l.groupValues[1].toInt()
        mo = moisGregorienEnLettres(l.groupValues[2]) ?: return null
        a = l.groupValues[3].toInt()
    }
    if (a < 1 || mo !in 1..12 || j < 1) return null
    val max = when (mo) {
        2 -> if (julienBissextile(a)) 29 else 28
        4, 6, 9, 11 -> 30
        else -> 31
    }
    return if (j <= max) DateJulienne(j, mo, a) else null
}

// Date julienne -> date gregorienne proleptique (jour julien).
fun julienVersGregorien(d: DateJulienne): LocalDate {
    val a = (14 - d.mois) / 12
    val y = d.an + 4800 - a
    val m = d.mois + 12 * a - 3
    val jdn = d.jour + (153 * m + 2) / 5 + 365L * y + y / 4 - 32083L
    return LocalDate.ofEpochDay(jdn - 2440588L)
}

// "05/10/1700 julien" -> "16/10/1700" (jj/mm/aaaa gregorien), ou null.
fun julienAGregorien(s: String): String? =
    lireJulien(s)?.let { dateCourte(julienVersGregorien(it)) }

// Forme interne canonique : "05/10/1700 julien".
fun libelleJulien(d: DateJulienne): String =
    d.jour.toString().padStart(2, '0') + "/" + d.mois.toString().padStart(2, '0') + "/" +
        d.an.toString().padStart(4, '0') + " julien"

// ------------------------------------------------------------ GEDCOM

// Date d'acte -> date GEDCOM AVEC echappement de calendrier, ou null si la
// date est gregorienne ordinaire (geree par dateGedcom).
fun dateGedcomCalendrier(s: String): String? {
    lireJulien(s)?.let {
        return "@#DJULIAN@ " + it.jour + " " + moisGedcom(it.mois) + " " + it.an
    }
    lireRepubli(s)?.let {
        return "@#DFRENCH R@ " + it.jour + " " + MoisRepubliGedcom[it.mois - 1] + " " + it.an
    }
    return null
}

private val RX_ESCAPE = Regex("@#D([A-Z ]+)@\\s*", RegexOption.IGNORE_CASE)
private val RX_JMA_GED = Regex("^(\\d{1,2})\\s+([A-Z]{3,4})\\s+(\\d{1,4})$", RegexOption.IGNORE_CASE)

// Relit une date GEDCOM portant un echappement de calendrier. Renvoie la date
// interne ("22 Germinal An II", "05/10/1700 julien", ou la date nettoyee de son
// echappement) ; null si la date n'a pas d'echappement.
fun dateGedcomCalendrierVersInterne(s: String): String? {
    val t = s.trim()
    val e = RX_ESCAPE.find(t) ?: return null
    val cal = e.groupValues[1].uppercase().trim()
    val reste = t.removeRange(e.range).trim()
    val m = RX_JMA_GED.find(reste)
    if (m != null) {
        val j = m.groupValues[1].toInt()
        val code = m.groupValues[2].uppercase()
        val an = m.groupValues[3].toInt()
        if (cal == "FRENCH R") {
            val i = MoisRepubliGedcom.indexOf(code)
            if (i >= 0) {
                val txt = if (i == 12) j.toString() + " complementaire an " + anRomain(an)
                else j.toString() + " " + MoisRepubliAffiches[i] + " an " + anRomain(an)
                if (lireRepubli(txt) != null) return txt
            }
        } else if (cal == "JULIAN") {
            val i = listOf("JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC").indexOf(code)
            if (i >= 0) {
                val d = DateJulienne(j, i + 1, an)
                if (lireJulien(libelleJulien(d)) != null) return libelleJulien(d)
            }
        }
    }
    return reste
}
