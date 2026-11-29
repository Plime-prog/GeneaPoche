package com.plime.geneapoche

// v0.157 : menu Personnes > Sosa. Toucher un Sosa affiche ses LATERAUX et
// DESCENDANTS (d'Aboville sans les Sosa ni les conjoints), niveau par niveau.

fun estSosa(p: Personne): Boolean = p.sosa.trim().isNotEmpty() && p.sosa.trim() != "0"

// Personnes Sosa, par numero croissant.
fun listeSosa(personnes: List<Personne>): List<Personne> =
    personnes.filter { estSosa(it) }.sortedBy { it.sosa.trim().toLongOrNull() ?: Long.MAX_VALUE }

// Enfants directs a afficher : ni Sosa, ni conjoint a numero-lettre ; ordre d'Aboville.
fun enfantsAffiches(p: Personne, personnes: List<Personne>): List<Personne> =
    trierParAboville(enfantsDe(p, personnes).filter { !estSosa(it) && !estConjointNumerote(it) })

// Nombre de personnes (tous niveaux) sous p, sans Sosa ni conjoints, sans doublon.
fun nombreDescendantsAffiches(p: Personne, personnes: List<Personne>): Int {
    val vus = HashSet<Long>()
    val file = ArrayDeque<Personne>()
    file.add(p)
    while (file.isNotEmpty()) {
        val c = file.removeFirst()
        for (e in enfantsAffiches(c, personnes)) if (vus.add(e.id)) file.add(e)
    }
    return vus.size
}

// v0.157 : groupe d'une recherche selon la personne visee : 0 Sosa, 1 lateraux
// (numero d'Aboville sans Sosa), 2 autres (sans numero).
fun groupeRecherche(p: Personne?): Int = when {
    p == null -> 2
    estSosa(p) -> 0
    p.numeroBrut().isNotEmpty() -> 1
    else -> 2
}
