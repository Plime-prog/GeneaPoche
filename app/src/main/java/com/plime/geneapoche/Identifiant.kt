package com.plime.geneapoche

// v0.210 : identifiant interne UNIQUE d'une personne (anti-homonymes) : NOM-PRENOMS-ANNEE DE NAISSANCE
// (« 0000 » si la naissance est inconnue). Calcul pur, sans stockage : il se deduit de la fiche, il n'est donc
// pas exporte (le GEDCOM n'est pas modifie). Deux fiches de meme identifiant sont des doublons possibles.
object Identifiant {
    private fun net(s: String): String {
        val d = java.text.Normalizer.normalize(s.trim(), java.text.Normalizer.Form.NFD)
        return d.filter { it.isLetterOrDigit() && it.code < 128 }.uppercase()
    }

    fun cle(p: Personne): String {
        val an = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee })
        return net(p.nom).ifEmpty { "SANSNOM" } + "-" + net(p.prenoms).ifEmpty { "SANSPRENOM" } + "-" + (an?.toString() ?: "0000")
    }

    // Fiches partageant l'identifiant de `p` (hors `p`).
    fun memeIdentifiant(p: Personne, personnes: List<Personne>): List<Personne> {
        val c = cle(p)
        return personnes.filter { it.id != p.id && cle(it) == c }
    }

    // Ensemble des « NOM Prenoms » portes par plusieurs fiches (homonymes) : a distinguer a l'affichage.
    fun homonymes(personnes: List<Personne>): Set<String> =
        personnes.groupBy { net(it.nom) + "-" + net(it.prenoms) }.filter { it.value.size > 1 }.keys

    fun cleHomonyme(p: Personne): String = net(p.nom) + "-" + net(p.prenoms)

    // Libelle qui distingue deux homonymes : annee de naissance, sinon numero, sinon identifiant de fiche.
    fun precision(p: Personne): String {
        val an = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee })
        return when {
            an != null -> "n\u00E9(e) en $an"
            p.numeroAffiche().isNotEmpty() -> "n\u00B0 " + p.numeroAffiche()
            else -> "fiche " + p.id
        }
    }
}
