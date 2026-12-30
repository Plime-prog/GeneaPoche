package com.plime.geneapoche

// v0.212 : Outils > « En même temps » (ex-« Année »). Logique PURE : qui vivait pendant une période, et comment ces
// personnes sont reliées (filiation, union). Aucune donnée inventée : une personne sans aucune date n'est jamais
// affichée (elle est seulement comptée), et une présence déduite d'une seule date est signalée.

const val DUREE_MAX_VIE = 100

// Annees de naissance et de décès : saisies, sinon calculées (estimee = au moins une date calculée).
class Presence(val naissance: Int?, val deces: Int?, val estimee: Boolean)

fun presenceDe(p: Personne): Presence {
    val nSaisie = anneeDe(p.dateNaissance)
    val dSaisi = anneeDe(p.dateDeces)
    val n = nSaisie ?: anneeDe(p.naissanceCalculee)
    val d = dSaisi ?: anneeDe(p.decesCalcule)
    return Presence(n, d, (nSaisie == null && n != null) || (dSaisi == null && d != null))
}

// Vrai / faux, ou null quand la personne n'a aucune date (rien ne peut être affirmé).
// Une seule date connue : on suppose une vie d'au plus DUREE_MAX_VIE ans (hypothèse signalée à l'écran).
fun vivantEntre(pr: Presence, a: Int, b: Int): Boolean? {
    val n = pr.naissance
    val d = pr.deces
    return when {
        n != null && d != null -> n <= b && d >= a
        n != null -> n <= b && n + DUREE_MAX_VIE >= a
        d != null -> d >= a && d - DUREE_MAX_VIE <= b
        else -> null
    }
}

// "1812–1887", "1812–?", "?–1887" ; « ~ » devant une année calculée.
fun libelleDates(p: Personne): String {
    val n = anneeDe(p.dateNaissance)
    val d = anneeDe(p.dateDeces)
    val nc = if (n == null) anneeDe(p.naissanceCalculee) else null
    val dc = if (d == null) anneeDe(p.decesCalcule) else null
    val gauche = n?.toString() ?: nc?.let { "~$it" } ?: "?"
    val droite = d?.toString() ?: dc?.let { "~$it" } ?: "?"
    return "$gauche\u2013$droite"
}

// Place d'une personne dans le schéma : rang 0 = la personne choisie, ses frères, sœurs et conjoints ;
// rang 1 à 3 = ascendants ; n = numéro relatif (1 = choisie, père 2n, mère 2n+1) ou 0 pour les « extras ».
class Participant(val personne: Personne, val relation: String, val rang: Int, val n: Int, val genreExtra: String = "")

fun rangDeN(n: Int): Int = 31 - Integer.numberOfLeadingZeros(n)

fun relationDeN(n: Int): String = when {
    n == 1 -> "personne choisie"
    n == 2 -> "p\u00E8re"
    n == 3 -> "m\u00E8re"
    n in 4..7 -> if (n % 2 == 0) (if (n <= 5) "grand-p\u00E8re paternel" else "grand-p\u00E8re maternel") else (if (n <= 5) "grand-m\u00E8re paternelle" else "grand-m\u00E8re maternelle")
    n in 8..15 -> if (n % 2 == 0) "arri\u00E8re-grand-p\u00E8re" else "arri\u00E8re-grand-m\u00E8re"
    else -> ""
}

private fun ascendantsPar(base: Personne, personnes: List<Personne>): Map<Int, Personne> {
    val res = LinkedHashMap<Int, Personne>()
    res[1] = base
    for (n in 1..7) {
        val q = res[n] ?: continue
        personneParId(personnes, q.pere)?.let { res[2 * n] = it }
        personneParId(personnes, q.mere)?.let { res[2 * n + 1] = it }
    }
    return res
}

// Parents jusqu'à 3 générations au-dessus de la personne choisie (15 places au plus) + éventuellement
// ses frères, sœurs et conjoints.
fun groupeAutour(base: Personne, personnes: List<Personne>, avecProches: Boolean, avecEnfants: Boolean = false): List<Participant> {
    val asc = ascendantsPar(base, personnes)
    val res = ArrayList<Participant>()
    asc.toSortedMap().forEach { (n, q) -> res.add(Participant(q, relationDeN(n), rangDeN(n), n)) }
    if (avecProches) {
        val parents = listOfNotNull(personneParId(personnes, base.pere), personneParId(personnes, base.mere))
        val freres = parents.flatMap { enfantsDe(it, personnes) }.distinctBy { it.id }.filter { it.id != base.id }
        freres.forEach { f ->
            res.add(Participant(f, if (f.sexe == "F") "s\u0153ur" else if (f.sexe == "M") "fr\u00E8re" else "fr\u00E8re ou s\u0153ur", 0, 0, "fratrie"))
        }
        base.tousConjoints().mapNotNull { personneParId(personnes, it) }.forEach { c ->
            res.add(Participant(c, if (c.sexe == "F") "\u00E9pouse" else if (c.sexe == "M") "\u00E9poux" else "conjoint(e)", 0, 0, "conjoint"))
        }
    }
    if (avecEnfants) {
        // v0.215 : les enfants de la personne choisie.
        enfantsDe(base, personnes).distinctBy { it.id }.forEach { e ->
            res.add(Participant(e, if (e.sexe == "F") "fille" else if (e.sexe == "M") "fils" else "enfant", 0, 0, "enfant"))
        }
    }
    return res
}

// Sosa 1 à 15 de toute la base (les trois premières générations d'ascendants du de cujus).
fun groupeSosa(personnes: List<Personne>): List<Participant> {
    val racine = personnes.firstOrNull { numeroSosa(it) == 1L } ?: return emptyList()
    return ascendantsPar(racine, personnes).toSortedMap().map { (n, q) -> Participant(q, relationDeN(n), rangDeN(n), n) }
}

// Années extrêmes couvertes par le groupe (null si aucune date).
fun domaineAnnees(membres: List<Personne>): Pair<Int, Int>? {
    var lo: Int? = null
    var hi: Int? = null
    val maxi = anneeCourante()
    membres.forEach { p ->
        val pr = presenceDe(p)
        val debut = pr.naissance ?: pr.deces?.minus(DUREE_MAX_VIE)
        val fin = pr.deces ?: pr.naissance?.plus(DUREE_MAX_VIE)?.coerceAtMost(maxi)
        if (debut != null && (lo == null || debut < lo!!)) lo = debut
        if (fin != null && (hi == null || fin > hi!!)) hi = fin
    }
    val a = lo ?: return null
    val b = hi ?: return null
    return if (b > a) a to b else a to a + 1
}

// De la naissance au décès de la personne choisie ; décès inconnu : 80 ans (signalé à l'écran).
fun periodeParDefaut(p: Personne): Pair<Int, Int>? {
    val pr = presenceDe(p)
    val n = pr.naissance
    val d = pr.deces
    return when {
        n != null && d != null -> n to maxOf(n, d)
        n != null -> n to minOf(n + 80, anneeCourante())
        d != null -> (d - 80) to d
        else -> null
    }
}

fun decesInconnu(p: Personne): Boolean = presenceDe(p).deces == null

class EvtPeriode(val annee: Int, val genre: String, val texte: String, val personneId: Long)

// Naissances, mariages et décès des personnes retenues pendant la période (un mariage n'est listé qu'une fois).
fun evenementsPeriode(membres: List<Personne>, a: Int, b: Int): List<EvtPeriode> {
    val res = ArrayList<EvtPeriode>()
    val ids = membres.map { it.id }.toSet()
    val unions = HashSet<Pair<Long, Long>>()
    membres.forEach { p ->
        val pr = presenceDe(p)
        pr.naissance?.takeIf { it in a..b }?.let { res.add(EvtPeriode(it, "N", "Naissance de " + p.titre(), p.id)) }
        pr.deces?.takeIf { it in a..b }?.let { res.add(EvtPeriode(it, "D", "D\u00E9c\u00E8s de " + p.titre(), p.id)) }
        val m = anneeDe(p.dateMariage)
        if (m != null && m in a..b) {
            val c = p.conjoint
            val cle = if (c != 0L && c in ids) Pair(minOf(p.id, c), maxOf(p.id, c)) else Pair(p.id, 0L)
            if (unions.add(cle)) {
                val conj = personneParId(membres, c)
                res.add(EvtPeriode(m, "M", "Mariage de " + p.titre() + (if (conj != null) " et " + conj.titre() else ""), p.id))
            }
        }
    }
    return res.sortedWith(compareBy({ it.annee }, { it.genre }))
}

// Abscisse (en unités quelconques) du centre d'un ascendant de numéro relatif n dans un schéma de largeur totale `largeur`.
fun abscisseAscendant(n: Int, largeur: Float): Float {
    val r = rangDeN(n)
    val places = 1 shl r
    return largeur * ((n - places) + 0.5f) / places
}

// v0.214 : repere d'une frise : un evenement de la personne choisie.
// genre : "P" = evenement personnel (saisi), "D" = evenement deduit (date calculee, ou evenement tire d'un proche :
// enfant, conjoint), "H" = fait ou periode historique (ajoute par l'ecran).
class Repere(val annee: Int, val cle: Long, val texte: String, val genre: String)

fun genreRepere(libelle: String): String = when {
    libelle.contains("calcul") -> "D"
    libelle.startsWith("Naissance ") || libelle.startsWith("Veuvage") -> "D"
    libelle.startsWith("D\u00E9c\u00E8s ") -> "D"
    else -> "P"
}

fun reperesPersonnels(p: Personne, personnes: List<Personne>): List<Repere> =
    chronologieFamille(p, personnes, true).map { e ->
        Repere(e.annee, e.cle, e.libelle + (if (e.alerte.isNotEmpty()) " (" + e.alerte + ")" else ""), genreRepere(e.libelle))
    }

// Part de la periode [a, b] passee en vie : 0 a 1. Sert a REMPLIR la case d'une personne selon les curseurs :
// vie de 1850 a 1880 sur une periode 1850-1910 = 30 ans sur 60 = 0,5. Une seule date connue : vie d'au plus 100 ans.
// Aucune date : 0 (la case n'est de toute facon pas affichee).
fun fractionCommune(pr: Presence, a: Int, b: Int): Float {
    val n = pr.naissance
    val d = pr.deces
    val debut = n ?: d?.minus(DUREE_MAX_VIE) ?: return 0f
    val fin = d ?: n?.plus(DUREE_MAX_VIE) ?: return 0f
    if (b <= a) return if (debut <= a && fin >= a) 1f else 0f
    val commun = minOf(fin, b) - maxOf(debut, a)
    return if (commun <= 0) 0f else minOf(1f, commun.toFloat() / (b - a).toFloat())
}
