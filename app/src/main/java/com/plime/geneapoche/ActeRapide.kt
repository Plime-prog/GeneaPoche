package com.plime.geneapoche

// v0.177 : logique pure de l'acte rapide (testable sans interface).

// Personnes correspondant à ce qui est tapé : tous les mots saisis doivent se retrouver
// (nom ou prénom, dans n'importe quel ordre, sans tenir compte des accents ni des majuscules).
// Les noms qui commencent par le texte saisi passent en premier.
fun candidatsActeRapide(personnes: List<Personne>, saisie: String, max: Int = 6): List<Personne> =
    if (saisie.isBlank()) emptyList() else filtrerPersonnes(personnes, saisie).take(max)

// Filtre commun à tous les sélecteurs de personne : nom ou prénom, dans n'importe quel ordre,
// sans tenir compte des accents ni des majuscules. Saisie vide : toutes les personnes (ordre d'origine).
fun filtrerPersonnes(personnes: List<Personne>, saisie: String): List<Personne> {
    val mots = sansAccents(saisie.trim()).lowercase().split(' ', '-', '\'').filter { it.isNotEmpty() }
    if (mots.isEmpty()) return personnes
    val trouves = personnes.filter { p ->
        val cible = sansAccents(p.prenoms + " " + p.nom).lowercase()
        mots.all { cible.contains(it) }
    }
    val premier = mots[0]
    return trouves.sortedBy { p ->
        val nom = sansAccents(p.nom).lowercase()
        val pre = sansAccents(p.prenoms).lowercase()
        if (nom.startsWith(premier)) 0 else if (pre.startsWith(premier)) 1 else 2
    }
}

// Date et lieu déjà saisis dans la fiche pour ce type d'acte (N, B, M, D, S) ; null pour « Autre ».
fun dejaSaisi(p: Personne, type: String): Pair<String, String>? = when (type) {
    "N" -> p.dateNaissance.trim() to p.lieuNaissance.trim()
    "B" -> p.dateBapteme.trim() to p.lieuBapteme.trim()
    "M" -> p.dateMariage.trim() to p.lieuMariage.trim()
    "D" -> p.dateDeces.trim() to p.lieuDeces.trim()
    "S" -> p.dateSepulture.trim() to p.lieuSepulture.trim()
    else -> null
}

fun intituleActeRapide(type: String): String = when (type) {
    "N" -> "Acte de naissance vu (\u00E0 compl\u00E9ter)"
    "M" -> "Acte de mariage vu (\u00E0 compl\u00E9ter)"
    "D" -> "Acte de d\u00E9c\u00E8s vu (\u00E0 compl\u00E9ter)"
    "S" -> "Acte de s\u00E9pulture vu (\u00E0 compl\u00E9ter)"
    "B" -> "Acte de bapt\u00EAme vu (\u00E0 compl\u00E9ter)"
    else -> "Acte vu (\u00E0 compl\u00E9ter)"
}

class DiagnosticActeRapide(val message: String, val bloquant: Boolean)

private fun memeLieu(a: String, b: String): Boolean {
    val x = sansAccents(communeLisible(a)).lowercase().trim()
    val y = sansAccents(communeLisible(b)).lowercase().trim()
    return x.isEmpty() || y.isEmpty() || x == y
}

// Contrôle de cohérence avant enregistrement : rien ne doit être saisi deux fois.
fun diagnosticActeRapide(p: Personne, type: String, date: String, lieu: String): DiagnosticActeRapide? {
    val d = normaliserDate(date).trim()
    val intitule = intituleActeRapide(type)
    if (d.isNotEmpty() && p.evenementsLibres.any { it.intitule == intitule && it.date.trim() == d && memeLieu(it.lieu, lieu) }) {
        return DiagnosticActeRapide("Cet acte rapide est d\u00E9j\u00E0 enregistr\u00E9 pour cette date.", true)
    }
    val existant = dejaSaisi(p, type) ?: return null
    if (existant.first.isEmpty() && existant.second.isEmpty()) return null
    val resume = (existant.first.ifEmpty { "date inconnue" }) +
        (if (existant.second.isNotEmpty()) " \u00E0 " + communeLisible(existant.second) else "")
    if (d.isNotEmpty() && d == existant.first && memeLieu(existant.second, lieu)) {
        return DiagnosticActeRapide("D\u00E9j\u00E0 saisi dans la fiche : $resume. Rien \u00E0 ajouter.", true)
    }
    if (d.isNotEmpty() && existant.first.isNotEmpty() && d != existant.first) {
        return DiagnosticActeRapide("La fiche indique d\u00E9j\u00E0 $resume. La date saisie diff\u00E8re : la corriger dans la fiche si l'acte la contredit.", true)
    }
    return DiagnosticActeRapide("D\u00E9j\u00E0 dans la fiche : $resume.", false)
}

// Département déjà saisi dans la fiche pour ce type d'acte.
fun deptDejaSaisi(p: Personne, type: String): String = when (type) {
    "N" -> p.deptNaissance
    "B" -> p.deptBapteme
    "M" -> p.deptMariage
    "D" -> p.deptDeces
    "S" -> p.deptSepulture
    else -> ""
}

// Valeurs de la fiche touchées par une saisie rapide (date, heure, lieu, département), pour l'annulation.
fun instantaneActe(p: Personne, type: String): List<String> = when (type) {
    "N" -> listOf(p.dateNaissance, p.heureNaissance, p.lieuNaissance, p.deptNaissance)
    "B" -> listOf(p.dateBapteme, p.heureBapteme, p.lieuBapteme, p.deptBapteme)
    "M" -> listOf(p.dateMariage, p.heureMariage, p.lieuMariage, p.deptMariage)
    "D" -> listOf(p.dateDeces, p.heureDeces, p.lieuDeces, p.deptDeces)
    "S" -> listOf(p.dateSepulture, p.heureSepulture, p.lieuSepulture, p.deptSepulture)
    else -> emptyList()
}

fun restaurerInstantaneActe(p: Personne, type: String, v: List<String>) {
    if (v.size != 4) return
    when (type) {
        "N" -> { p.dateNaissance = v[0]; p.heureNaissance = v[1]; p.lieuNaissance = v[2]; p.deptNaissance = v[3] }
        "B" -> { p.dateBapteme = v[0]; p.heureBapteme = v[1]; p.lieuBapteme = v[2]; p.deptBapteme = v[3] }
        "M" -> { p.dateMariage = v[0]; p.heureMariage = v[1]; p.lieuMariage = v[2]; p.deptMariage = v[3] }
        "D" -> { p.dateDeces = v[0]; p.heureDeces = v[1]; p.lieuDeces = v[2]; p.deptDeces = v[3] }
        "S" -> { p.dateSepulture = v[0]; p.heureSepulture = v[1]; p.lieuSepulture = v[2]; p.deptSepulture = v[3] }
    }
}

// ---------------------------------------------------------------- Mariage : conjoint (v0.180)

// Marié (homme) et mariée (femme) d'un acte de mariage, déduits des sexes des deux fiches.
class RolesMariage(val marie: Personne, val mariee: Personne)

// null si les deux fiches sont du même sexe connu (l'acte ne peut pas être enregistré).
fun rolesMariage(p: Personne, c: Personne): RolesMariage? {
    val sp = p.sexe.trim()
    val sc = c.sexe.trim()
    if (sp.isNotEmpty() && sp == sc) return null
    return if (sp == "F" || sc == "M") RolesMariage(c, p) else RolesMariage(p, c)
}

fun couplesLies(a: Personne, b: Personne): Boolean =
    b.id in a.tousConjoints() || a.id in b.tousConjoints()

// Date, lieu et département du mariage de ce couple, tels qu'ils figurent dans la fiche du marié.
fun donneesMariage(marie: Personne, mariee: Personne): Triple<String, String, String> {
    if (marie.conjoint == mariee.id) return Triple(marie.dateMariage.trim(), marie.lieuMariage.trim(), marie.deptMariage)
    val u = marie.unions.firstOrNull { it.conjointId == mariee.id }
    return if (u != null) Triple(u.date.trim(), u.lieu.trim(), u.dept) else Triple("", "", "")
}

// Contrôle de cohérence d'un mariage rapide entre deux fiches choisies.
fun diagnosticMariageRapide(marie: Personne, mariee: Personne, date: String, lieu: String): DiagnosticActeRapide? {
    val d = normaliserDate(date).trim()
    if (couplesLies(marie, mariee)) {
        val (dEx, lEx, _) = donneesMariage(marie, mariee)
        if (dEx.isEmpty() && lEx.isEmpty()) return null
        val resume = (dEx.ifEmpty { "date inconnue" }) + (if (lEx.isNotEmpty()) " \u00E0 " + communeLisible(lEx) else "")
        if (d.isNotEmpty() && d == dEx && memeLieu(lEx, lieu)) {
            return DiagnosticActeRapide("D\u00E9j\u00E0 saisi dans les fiches : $resume. Rien \u00E0 ajouter.", true)
        }
        if (d.isNotEmpty() && dEx.isNotEmpty() && d != dEx) {
            return DiagnosticActeRapide("Les fiches indiquent d\u00E9j\u00E0 $resume pour ce couple. La date saisie diff\u00E8re : la corriger dans la fiche si l'acte la contredit.", true)
        }
        return DiagnosticActeRapide("D\u00E9j\u00E0 dans les fiches : $resume.", false)
    }
    val autre = if (marie.tousConjoints().isNotEmpty()) marie else if (mariee.tousConjoints().isNotEmpty()) mariee else null
    if (autre != null) {
        return DiagnosticActeRapide(
            (autre.prenoms + " " + autre.nom).trim() + " a d\u00E9j\u00E0 une union : ce mariage sera ajout\u00E9 comme remariage.", false
        )
    }
    return null
}

// Liens d'union et sexe d'une fiche, pour annuler une saisie rapide de mariage.
data class EtatUnion(val conjoint: Long, val supp: List<Long>, val unions: List<InfoUnion>, val sexe: String)

fun etatUnion(p: Personne) = EtatUnion(p.conjoint, p.conjointsSupp.toList(), p.unions.map { it.copy() }, p.sexe)

fun restaurerEtatUnion(p: Personne, e: EtatUnion) {
    p.conjoint = e.conjoint
    p.conjointsSupp = e.supp.toMutableList()
    p.unions = e.unions.map { it.copy() }.toMutableList()
    p.sexe = e.sexe
}
