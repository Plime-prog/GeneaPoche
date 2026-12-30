package com.plime.geneapoche

// v0.151 : bloc "Observations" de la fiche : ce qui a ete DEDUIT ou cree
// d'apres d'autres fiches, avec la fiche dont l'acte a servi (lien tactile).

class Observation(val texte: String, val ficheId: Long)

private fun libelleActeObs(type: String): String = when (type) {
    "N" -> "naissance"
    "B" -> "bapt\u00EAme"
    "M" -> "mariage"
    "D" -> "d\u00E9c\u00E8s"
    "S" -> "s\u00E9pulture"
    else -> "acte"
}

// "Identité créée d'après l'acte de naissance de X le 01/02/1900".
fun origineCreation(type: String, nomConcerne: String, epouse: String, date: String): String =
    "Identit\u00E9 cr\u00E9\u00E9e d'apr\u00E8s l'acte de " + libelleActeObs(type) + " de " + nomConcerne + epouse +
        (if (date.isNotBlank()) " le " + date.trim() else "")

// v0.177 : une date corrigée dans la fiche source (ou dans la fiche elle-même) met à jour le texte :
// le texte mémorisé garde sa date d'origine, l'affichage la remplace par la date actuelle.
private val RX_DATE_OBS = Regex("\\b\\d{1,2}/\\d{1,2}/\\d{4}\\b")
private val RX_TYPE_OBS = Regex("acte de (naissance|bapt\u00EAme|mariage|d\u00E9c\u00E8s|s\u00E9pulture)")

private fun dateActuelle(f: Personne, type: String): String = when (type) {
    "naissance" -> f.dateNaissance
    "bapt\u00EAme" -> f.dateBapteme
    "mariage" -> f.dateMariage
    "d\u00E9c\u00E8s" -> f.dateDeces
    else -> f.dateSepulture
}.trim()

fun texteObservationActualise(texte: String, fiche: Personne?): String {
    if (fiche == null) return texte
    val type = RX_TYPE_OBS.find(texte)?.groupValues?.get(1) ?: return texte
    val dates = RX_DATE_OBS.findAll(texte).toList()
    if (dates.size != 1) return texte
    val actuelle = dateActuelle(fiche, type)
    if (!RX_DATE_OBS.matches(actuelle) || actuelle == dates[0].value) return texte
    return texte.replaceRange(dates[0].range, actuelle)
}

fun observationsDe(p: Personne, personnes: List<Personne>? = null): List<Observation> {
    val res = mutableListOf<Observation>()
    fun fiche(id: Long): Personne? = if (personnes == null || id == 0L) null else personneParId(personnes, id)
    if (p.creeDepuis.isNotBlank()) res.add(Observation(texteObservationActualise(p.creeDepuis.trim(), fiche(p.creeDepuisFiche)), if (p.creeDepuisFiche != p.id) p.creeDepuisFiche else 0L))
    if (p.naissanceCalculee.isNotBlank() && p.dateNaissance.isBlank()) {
        val ne = if (p.sexe == "F") "N\u00E9e" else if (p.sexe == "M") "N\u00E9" else "N\u00E9(e)"
        val src = p.naissanceCalculeeSource.trim()
        val an = anneeDe(p.naissanceCalculee)?.let { "vers $it" } ?: p.naissanceCalculee.trim()
        val fin = when {
            src.startsWith("estim") -> ", " + src
            src.isEmpty() -> ""
            else -> " d'apr\u00E8s " + src.removePrefix("calcul\u00e9e d'apr\u00e8s ").trim()
        }
        res.add(Observation(texteObservationActualise(ne + " " + an + fin + ".", fiche(p.naissanceCalculeeFiche)), if (p.naissanceCalculeeFiche != p.id) p.naissanceCalculeeFiche else 0L))
    }
    if (p.decesCalcule.isNotBlank() && p.dateDeces.isBlank()) {
        val dec = if (p.sexe == "F") "D\u00E9c\u00E9d\u00E9e" else if (p.sexe == "M") "D\u00E9c\u00E9d\u00E9" else "D\u00E9c\u00E8s"
        val src = p.decesCalculeSource.trim()
        res.add(Observation(dec + " " + p.decesCalcule.trim() + (if (src.isNotEmpty()) ", d'apr\u00E8s " + src else "") + ".",
            if (p.decesCalculeFiche != p.id) p.decesCalculeFiche else 0L))
    }
    // v0.190 : pistes tirees des informations recopiees de Geneanet (texte deja saisi, aucun reseau).
    if (personnes != null) res.addAll(observationsGeneanet(p, personnes))
    return res
}

// v0.177 : les « Notes » de la fiche ne doivent contenir que ce que vous avez écrit.
// L'export ajoute pour Heredis une note de synthèse « GénéaPoche - Naissance calculée : … » ;
// elle est redondante (les mêmes données repartent dans des balises propres à GénéaPoche) et,
// relue à l'import, elle s'ajoutait aux notes à chaque aller-retour (triplons).
private val PREFIXES_SYNTHESE = listOf("G\u00E9n\u00E9aPoche - ", "GeneaPoche - ", "G\u00E9n\u00E9aPoche - ")

// Vrai si la fiche porte déjà, dans ses champs, ce que dit la note de synthèse.
fun aDonneesSynthese(p: Personne): Boolean =
    listOf(
        p.situation, p.domicile, p.naissanceCalculee, p.declNDate, p.declNHeure, p.bLegitime,
        p.contratMariage, p.dispenses, p.declDDate, p.declDHeure, p.declarantNom, p.ceremonieSDate,
        p.cimetiere, p.concession, p.ministreCulte, p.mentionMDate, p.mentionDDate
    ).any { it.isNotBlank() }

// Retire les paragraphes identiques et, si la fiche contient déjà les données, les notes de synthèse.
fun nettoyerNotes(notes: String, retirerSynthese: Boolean): String {
    if (notes.isBlank()) return notes
    val vus = HashSet<String>()
    val gardes = ArrayList<String>()
    for (par in notes.split("\n\n")) {
        val t = par.trim()
        if (t.isEmpty()) continue
        if (retirerSynthese && PREFIXES_SYNTHESE.any { t.startsWith(it) }) continue
        if (vus.add(t)) gardes.add(par.trimEnd())
    }
    return gardes.joinToString("\n\n")
}
