package com.plime.geneapoche

// v0.158 : UNIONS MULTIPLES. Avant, une personne n'avait qu'UN emplacement de mariage
// (dateMariage, lieuMariage...) : un remariage ecrasait le premier mariage ou se perdait.
// Desormais :
//  - les champs historiques (dateMariage...) decrivent l'union avec le conjoint PRINCIPAL ;
//  - chaque autre union (et la fin de toute union : divorce, annulation) est decrite par
//    une InfoUnion rangee dans Personne.unions, retrouvee par l'id du conjoint ;
//  - unionsDe() reunit les deux sources pour un affichage unique.

data class InfoUnion(
    var conjointId: Long,
    var date: String = "",
    var heure: String = "",
    var lieu: String = "",
    var dept: String = "",
    var fin: String = "",       // "", "divorce", "annulation" (le deces se deduit de la date de deces du conjoint)
    var dateFin: String = ""
)

fun Personne.infoUnion(id: Long, creer: Boolean = false): InfoUnion? {
    val e = unions.firstOrNull { it.conjointId == id }
    if (e != null || !creer) return e
    return InfoUnion(id).also { unions.add(it) }
}

data class UnionResolue(
    val conjoint: Personne,
    val principale: Boolean,
    val date: String,
    val heure: String,
    val lieu: String,
    val dept: String,
    val fin: String,
    val dateFin: String
)

private fun premier(vararg v: String): String = v.firstOrNull { it.isNotBlank() }.orEmpty()

// Unions de p, dans l'ordre chronologique si TOUTES les dates sont connues, sinon dans
// l'ordre des liens (principal d'abord).
fun unionsDe(p: Personne, personnes: List<Personne>): List<UnionResolue> {
    val liste = p.tousConjoints().mapNotNull { personneParId(personnes, it) }.map { c ->
        val ip = p.infoUnion(c.id)
        val ic = c.infoUnion(p.id)
        val lp = p.conjoint == c.id
        val lc = c.conjoint == p.id
        UnionResolue(
            conjoint = c, principale = lp,
            date = premier(ip?.date.orEmpty(), if (lp) p.dateMariage else "", ic?.date.orEmpty(), if (lc) c.dateMariage else ""),
            heure = premier(ip?.heure.orEmpty(), if (lp) p.heureMariage else "", ic?.heure.orEmpty(), if (lc) c.heureMariage else ""),
            lieu = premier(ip?.lieu.orEmpty(), if (lp) p.lieuMariage else "", ic?.lieu.orEmpty(), if (lc) c.lieuMariage else ""),
            dept = premier(ip?.dept.orEmpty(), if (lp) p.deptMariage else "", ic?.dept.orEmpty(), if (lc) c.deptMariage else ""),
            fin = premier(ip?.fin.orEmpty(), ic?.fin.orEmpty()),
            dateFin = premier(ip?.dateFin.orEmpty(), ic?.dateFin.orEmpty())
        )
    }
    return if (liste.size > 1 && liste.all { anneeDe(it.date) != null }) liste.sortedBy { anneeDe(it.date) } else liste
}

// Etat des champs de mariage d'une personne AVANT l'ecriture d'un acte de mariage.
class MariageSnap(val conjoint: Long, val date: String, val heure: String, val lieu: String, val dept: String)

fun snapMariage(p: Personne) = MariageSnap(p.conjoint, p.dateMariage, p.heureMariage, p.lieuMariage, p.deptMariage)

// Apres l'ecriture d'un acte de mariage de p avec [partenaire] : si p avait DEJA un autre
// conjoint principal, ses champs de mariage reprennent leur valeur d'avant (premier mariage
// intact) et ce qui vient d'etre saisi est range dans l'union avec [partenaire].
fun rangerRemariage(p: Personne, snap: MariageSnap, partenaire: Personne): Boolean {
    if (snap.conjoint == 0L || snap.conjoint == partenaire.id) return false
    val u = p.infoUnion(partenaire.id, true)!!
    if (p.dateMariage != snap.date) u.date = p.dateMariage
    if (p.heureMariage != snap.heure) u.heure = p.heureMariage
    if (p.lieuMariage != snap.lieu) u.lieu = p.lieuMariage
    if (p.deptMariage != snap.dept) u.dept = p.deptMariage
    p.dateMariage = snap.date; p.heureMariage = snap.heure; p.lieuMariage = snap.lieu; p.deptMariage = snap.dept
    return true
}

// Liste d'ids remplacee / supprimee (fusion, suppression d'une fiche).
fun oublierUnions(personnes: List<Personne>, id: Long) {
    personnes.forEach { q -> q.unions.removeAll { it.conjointId == id } }
}

fun remplacerUnions(personnes: List<Personne>, ancien: Long, nouveau: Long) {
    personnes.forEach { q ->
        q.unions.forEach { if (it.conjointId == ancien) it.conjointId = nouveau }
        val vus = HashSet<Long>()
        q.unions.removeAll { !vus.add(it.conjointId) }
    }
}
