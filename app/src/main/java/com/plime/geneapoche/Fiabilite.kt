package com.plime.geneapoche

// v0.156 : niveau de FIABILITE d'un evenement (pastille de la chronologie).
// Calcule localement depuis les donnees de la fiche, jamais enregistre :
//   ACTE_VU     : l'acte est coche "enregistre" ou une citation de source vise l'evenement ;
//   DEDUIT      : date calculee, estimee ou qualifiee (vers, avant, apres, entre...) ;
//   A_VERIFIER  : date saisie sans acte ni source, ou identite marquee a verifier.
enum class Fiabilite(val libelle: String) {
    ACTE_VU("acte vu"),
    DEDUIT("d\u00E9duit"),
    A_VERIFIER("\u00E0 v\u00E9rifier")
}

private val RX_QUALIFICATIF = Regex("(?i)\\b(vers|avant|apr[e\u00E8]s|environ|entre|circa|ca|ap\\.|av\\.)\\b|~|\\?")

fun fiabiliteEvenement(p: Personne, type: String, citations: List<Citation> = emptyList()): Fiabilite? {
    val date = champsEvenement(p, type).date.trim()
    if (date.isEmpty()) {
        return if (type == "N" && p.naissanceCalculee.isNotBlank()) Fiabilite.DEDUIT else null
    }
    if (p.identiteVerifiee == "croix") return Fiabilite.A_VERIFIER
    val acteVu = p.enregistreDe(type) || citations.any { it.personneId == p.id && it.cible == type }
    if (acteVu) return Fiabilite.ACTE_VU
    if (RX_QUALIFICATIF.containsMatchIn(date)) return Fiabilite.DEDUIT
    return Fiabilite.A_VERIFIER
}
