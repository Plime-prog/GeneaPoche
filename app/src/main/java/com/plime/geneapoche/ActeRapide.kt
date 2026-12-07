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
    "N" -> "Acte de naissance vu (à compléter)"
    "M" -> "Acte de mariage vu (à compléter)"
    "D" -> "Acte de décès vu (à compléter)"
    "S" -> "Acte de sépulture vu (à compléter)"
    "B" -> "Acte de baptême vu (à compléter)"
    else -> "Acte vu (à compléter)"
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
        return DiagnosticActeRapide("Cet acte rapide est déjà enregistré pour cette date.", true)
    }
    val existant = dejaSaisi(p, type) ?: return null
    if (existant.first.isEmpty() && existant.second.isEmpty()) return null
    val resume = (existant.first.ifEmpty { "date inconnue" }) +
        (if (existant.second.isNotEmpty()) " à " + communeLisible(existant.second) else "")
    if (d.isNotEmpty() && d == existant.first && memeLieu(existant.second, lieu)) {
        return DiagnosticActeRapide("Déjà saisi dans la fiche : $resume. Rien à ajouter.", true)
    }
    if (d.isNotEmpty() && existant.first.isNotEmpty() && d != existant.first) {
        return DiagnosticActeRapide("Attention : la fiche indique déjà $resume. Votre date diffère.", false)
    }
    return DiagnosticActeRapide("Déjà dans la fiche : $resume.", false)
}
