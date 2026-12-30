package com.plime.geneapoche

// v0.154 : "Reperes genealogiques" d'une personne : phrases CALCULEES depuis ses
// dates (majorite, mariage sans consentement, conscription, recensements,
// veuvage), dans l'esprit des blogs de genealogie. Bloc replie dans la fiche :
// la chronologie reste legere. Tout est local ; aucune donnee n'est enregistree.

private fun anneeNaissanceRepere(p: Personne): Pair<Int, Boolean>? {
    anneeDe(p.dateNaissance)?.let { return it to false }
    if (p.naissanceCalculee.isNotBlank()) RX_ANNEE4.find(p.naissanceCalculee)?.value?.toIntOrNull()?.let { return it to true }
    return null
}

// Majorite matrimoniale (age sous lequel le consentement des parents est requis).
fun majoriteMatrimoniale(annee: Int, femme: Boolean): Int? = when {
    annee < 1556 -> null
    annee < 1792 -> if (femme) 25 else 30
    annee < 1804 -> 21
    annee < 1907 -> if (femme) 21 else 25
    annee < 1974 -> 21
    else -> 18
}

fun reperesGenealogiquesDe(p: Personne, personnes: List<Personne>): List<String> {
    val naiss = anneeNaissanceRepere(p) ?: return reperesVeuvage(p, personnes)
    val an = naiss.first
    val vers = if (naiss.second) "vers " else ""
    val femme = p.sexe == "F"
    val fin = anneeDe(p.dateDeces)
    val res = mutableListOf<String>()
    val prenom = p.prenoms.trim().split(" ").firstOrNull().orEmpty().ifBlank { "La personne" }
    val ne = if (femme) "N\u00E9e" else "N\u00E9"

    // Majorite civile.
    val majeur = when {
        an + 21 < 1792 -> null
        an + 21 <= 1974 -> an + 21 to 21
        an + 18 >= 1974 -> an + 18 to 18
        else -> 1974 to 18
    }
    if (majeur != null && (fin == null || fin >= majeur.first))
        res.add((if (femme) "Majeure" else "Majeur") + " en " + vers + majeur.first + " (" + majeur.second + " ans" +
            (if (majeur.second == 21) "" else ", loi du 5 juillet 1974") + ").")

    // Mariage : consentement des parents et emancipation.
    val anM = anneeDe(p.dateMariage)
    if (anM != null && anM >= 1556) {
        val age = anM - an
        val seuil = majoriteMatrimoniale(anM, femme)
        val minimum = if (anM >= 1804) (if (femme) 15 else 18) else 0
        if (seuil != null && age >= minimum && age < seuil) {
            res.add("\u00C0 son mariage (" + anM + "), " + prenom + " a " + (if (naiss.second) "environ " else "") + age +
                " ans : en dessous de la majorit\u00E9 matrimoniale (" + seuil + " ans), le consentement de ses parents \u00E9tait requis" +
                ".")
        }
    }

    // Conscription (hommes) : tirage au sort de 1798 a 1888, puis service obligatoire ;
    // duree LEGALE du service pour la classe (indicative) et guerres pendant sa vie.
    if (p.sexe == "M" && an + 20 in 1798..1996 && (fin == null || fin >= an + 20)) {
        val classe = an + 20
        val duree = dureeServiceMilitaire(classe)
        res.add(ne + " en " + vers + an + ", il appartient \u00E0 la classe " + classe +
            (if (classe < 1905) " : inscrit \u00E0 20 ans sur les listes de conscription, soumis au tirage au sort (supprim\u00E9 par la loi du 21 mars 1905)" else " : service militaire obligatoire") +
            (if (duree != null) " ; dur\u00E9e l\u00E9gale du service en vigueur cette ann\u00E9e-l\u00E0 : " + duree + " (indicatif)." else "."))
    }
    if (p.sexe == "M") {
        GuerresMobilisables.forEach { g ->
            val ageDebut = g.debut.year - an
            val vivant = fin == null || fin >= g.debut.year
            if (ageDebut in g.ageMin..g.ageMax && vivant) {
                res.add("Il avait " + (if (naiss.second) "environ " else "") + ageDebut + " ans au d\u00E9but de " + g.nom + " (" +
                    libelleDureeGuerre(g) + ")" + (if (g.nom.contains("Alg\u00E9rie")) " ; service port\u00E9 \u00E0 27 mois ou plus selon les sources, avec maintiens sous les drapeaux" else "") + ".")
            }
        }
    }

    // Recensements nominatifs (tous les 5 ans, 1836-1936) pendant sa vie.
    val debut = maxOf(an, 1836)
    val bout = minOf(fin ?: (an + 90), 1936)
    // 1871 a ete reporte a 1872 ; pas de recensement en 1916 (RFGenealogie, archives departementales).
    val recensements = (debut..bout).filter { it >= 1836 && (it - 1836) % 5 == 0 && it != 1916 }
        .map { if (it == 1871) 1872 else it }
    if (recensements.isNotEmpty()) {
        res.add("Peut figurer aux recensements nominatifs de " + recensements.first() +
            (if (recensements.size > 1) " \u00E0 " + recensements.last() + " (" + recensements.size + " en tout)" else "") + ".")
    }

    res.addAll(reperesVeuvage(p, personnes))
    return res
}

// v0.155 : duree LEGALE du service actif selon la classe (annee des 20 ans). Indicatif :
// les lois, les dispenses et le tirage au sort ont fait varier la duree reelle.
fun dureeServiceMilitaire(classe: Int): String? = when {
    classe < 1798 -> null
    classe < 1818 -> "5 ans (loi Jourdan, 5 septembre 1798)"
    classe < 1832 -> "6 ans (loi de 1818)"
    classe < 1868 -> "7 ans (loi de 1832)"
    classe < 1872 -> "5 ans d'active, puis r\u00E9serve (loi Niel, 4 f\u00E9vrier 1868)"
    classe < 1889 -> "5 ans, ramen\u00E9s \u00E0 1 an pour la moiti\u00E9 du contingent d\u00E9sign\u00E9e par le tirage au sort (loi du 27 juillet 1872)"
    classe < 1905 -> "3 ans (loi de 1889)"
    classe < 1913 -> "2 ans (loi de 1905)"
    classe < 1923 -> "3 ans (loi de 1913)"
    classe < 1928 -> "18 mois (loi de 1923)"
    classe < 1935 -> "1 an (loi de 1928)"
    classe < 1946 -> "2 ans (service port\u00E9 de 18 mois \u00E0 2 ans en 1935)"
    classe < 1950 -> "12 mois"
    classe < 1965 -> "18 mois (loi du 30 novembre 1950)"
    classe < 1970 -> "16 mois (loi du 9 juillet 1965)"
    classe < 1992 -> "12 mois"
    classe <= 1996 -> "10 mois"
    else -> null
}

class GuerreMobilisable(val nom: String, val debut: java.time.LocalDate, val fin: java.time.LocalDate, val ageMin: Int, val ageMax: Int)

val GuerresMobilisables: List<GuerreMobilisable> = listOf(
    GuerreMobilisable("la guerre franco-prussienne", java.time.LocalDate.of(1870, 7, 19), java.time.LocalDate.of(1871, 1, 28), 18, 60),
    GuerreMobilisable("la Premi\u00E8re Guerre mondiale", java.time.LocalDate.of(1914, 8, 2), java.time.LocalDate.of(1918, 11, 11), 18, 60),
    GuerreMobilisable("la Seconde Guerre mondiale", java.time.LocalDate.of(1939, 9, 3), java.time.LocalDate.of(1945, 5, 8), 18, 60),
    GuerreMobilisable("la guerre d'Alg\u00E9rie", java.time.LocalDate.of(1954, 11, 1), java.time.LocalDate.of(1962, 3, 19), 18, 60)
)

// "du 2 ao\u00FBt 1914 au 11 novembre 1918, soit 4 ans et 3 mois".
fun libelleDureeGuerre(g: GuerreMobilisable): String {
    val per = java.time.Period.between(g.debut, g.fin.plusDays(1))
    val parts = mutableListOf<String>()
    if (per.years > 0) parts.add(per.years.toString() + (if (per.years > 1) " ans" else " an"))
    if (per.months > 0) parts.add(per.months.toString() + " mois")
    if (per.years == 0 && per.months == 0) parts.add(per.days.toString() + " jours")
    return "du " + g.debut.dayOfMonth + " " + MoisFr[g.debut.monthValue - 1] + " " + g.debut.year + " au " +
        g.fin.dayOfMonth + " " + MoisFr[g.fin.monthValue - 1] + " " + g.fin.year + ", soit " + parts.joinToString(" et ")
}

private val MoisFr = listOf("janvier", "f\u00E9vrier", "mars", "avril", "mai", "juin", "juillet", "ao\u00FBt", "septembre", "octobre", "novembre", "d\u00E9cembre")


private val RX_DATE_EXACTE = Regex("^\\s*(\\d{1,2})/(\\d{1,2})/(\\d{4})\\s*$")

private fun dateExacteRepere(s: String): java.time.LocalDate? {
    val m = RX_DATE_EXACTE.find(s) ?: return null
    return try {
        java.time.LocalDate.of(m.groupValues[3].toInt(), m.groupValues[2].toInt(), m.groupValues[1].toInt())
    } catch (e: Exception) { null }
}

// v0.158 : veuvage et remariages, union par union (modele d'unions multiples).
//  - veuf / veuve : le conjoint est decede AVANT la personne (ou la personne vit encore),
//    et l'union n'a pas pris fin par divorce ou annulation ;
//  - divorce / annulation : fin d'union saisie ;
//  - remariage apres veuvage : delai ecoule si les dates sont exactes ; pour une femme,
//    comparaison avec le delai de viduite (Code civil, art. 228 : dix mois revolus en 1804,
//    300 jours depuis 1919) quand le remariage est de 1804 a 2004.
fun reperesVeuvage(p: Personne, personnes: List<Personne>): List<String> {
    val res = mutableListOf<String>()
    val femme = p.sexe == "F"
    val unions = unionsDe(p, personnes)
    val decesP = anneeDe(p.dateDeces)
    unions.forEachIndexed { i, u ->
        val c = u.conjoint
        val decesC = anneeDe(c.dateDeces)
        if (u.fin == "divorce" || u.fin == "annulation") {
            val quand = if (u.dateFin.isNotBlank()) " le " + dateAffichee(u.dateFin) else ""
            res.add((if (u.fin == "divorce") (if (femme) "Divorc\u00E9e" else "Divorc\u00E9") else "Mariage annul\u00E9") + " d'avec " + c.titre() + quand + ".")
        } else if (decesC != null && (decesP == null || decesC <= decesP)) {
            res.add((if (femme) "Veuve" else "Veuf") + " en " + decesC + " de " + c.titre() + (if (unions.size > 1) " (union " + (i + 1) + ")" else "") + ".")
        }
        val suivante = unions.getOrNull(i + 1) ?: return@forEachIndexed
        if (suivante.date.isBlank()) return@forEachIndexed
        val finPrecedente = when {
            u.fin == "divorce" || u.fin == "annulation" -> u.dateFin
            decesC != null -> c.dateDeces
            else -> ""
        }
        if (finPrecedente.isBlank()) return@forEachIndexed
        val d1 = dateExacteRepere(finPrecedente)
        val d2 = dateExacteRepere(suivante.date)
        val nom = suivante.conjoint.titre()
        val cause = if (u.fin == "divorce" || u.fin == "annulation") "la fin de l'union" else "le d\u00E9c\u00E8s de " + c.titre()
        if (d1 != null && d2 != null) {
            val jours = java.time.temporal.ChronoUnit.DAYS.between(d1, d2)
            if (jours < 0) {
                res.add("Remariage avec " + nom + " AVANT " + cause + " : dates \u00E0 v\u00E9rifier.")
            } else {
                val mois = java.time.temporal.ChronoUnit.MONTHS.between(d1, d2)
                var txt = (if (femme) "Remari\u00E9e" else "Remari\u00E9") + " avec " + nom + " " + (if (mois >= 24) (mois / 12).toString() + " ans" else if (mois >= 1) mois.toString() + " mois" else jours.toString() + " jours") + " apr\u00E8s " + cause
                val an2 = d2.year
                if (femme && an2 in 1804..2004) {
                    val trop = if (an2 >= 1919) jours < 300 else d1.plusMonths(10).isAfter(d2)
                    txt += if (trop) " : avant la fin du d\u00E9lai de viduit\u00E9 (art. 228), dates \u00E0 v\u00E9rifier" else " : d\u00E9lai de viduit\u00E9 respect\u00E9 (art. 228)"
                }
                res.add(txt + ".")
            }
        } else {
            val a1 = anneeDe(finPrecedente)
            val a2 = anneeDe(suivante.date)
            if (a1 != null && a2 != null) {
                res.add((if (femme) "Remari\u00E9e" else "Remari\u00E9") + " avec " + nom + " en " + a2 + ", " + (a2 - a1) + " an(s) apr\u00E8s " + cause + " (ann\u00E9es seules).")
            }
        }
    }
    return res
}
