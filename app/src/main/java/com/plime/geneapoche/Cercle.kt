package com.plime.geneapoche

// v0.211 : « cercle » des Sosa 1 a 15 (les quatre premieres generations). Tant qu'une de ces personnes n'a pas
// toutes ses informations PROUVEES (voir Provenance.kt), le changement de branche et les « 5 du jour » restent
// dans ce cercle. Logique pure : aucune donnee n'est inventee.

const val SOSA_CERCLE = 15L

fun numeroSosa(p: Personne): Long? = p.sosa.trim().toLongOrNull()?.takeIf { it > 0L }

// Identite, naissance, deces (quand il est attendu) et chaque union : tous prouves par un acte ou une source cites.
fun personneProuvee(p: Personne, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>): Boolean {
    fun ok(l: LigneTab) = Provenance.preuve(l, p, personnes, sources, citations).etat == Preuve.PROUVE
    if (!ok(LigneTab("identite", "Identit\u00E9", "identite"))) return false
    if (!ok(LigneTab("naissance", "Naissance", "naissance", "N"))) return false
    if (decesAffichable(p) && !ok(LigneTab("deces", "D\u00E9c\u00E8s", "deces", "D"))) return false
    return unionsDe(p, personnes).all { u ->
        ok(LigneTab("mariage:" + u.conjoint.id, "Mariage", "mariage", "M", conjointId = u.conjoint.id))
    }
}

// Identifiants des personnes Sosa 1 a 15 si AU MOINS UNE n'est pas entierement prouvee ; sinon null (cercle clos).
fun cercleSosaOuvert(personnes: List<Personne>, sources: List<Source>, citations: List<Citation>): Set<Long>? {
    val cercle = personnes.filter { numeroSosa(it)?.let { n -> n <= SOSA_CERCLE } == true }
    if (cercle.isEmpty()) return null
    return if (cercle.all { personneProuvee(it, personnes, sources, citations) }) null else cercle.map { it.id }.toSet()
}

// Recherches du cercle ; si le cercle n'en offre aucune, toutes (rien ne reste vide).
fun pistesDuCercle(pistes: List<Piste>, cercle: Set<Long>?): List<Piste> {
    if (cercle == null) return pistes
    val dedans = pistes.filter { it.personneId in cercle }
    return dedans.ifEmpty { pistes }
}
