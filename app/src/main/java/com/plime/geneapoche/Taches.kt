package com.plime.geneapoche

import java.time.LocalDate

// ================================================================ v0.159
// TACHES par personne : une piste de recherche (Piste) avec un statut, une
// priorite, une echeance et une duree estimee. Logique PURE, testee en JVM.
// Rien n'est devine : statut, priorite, echeance et duree sont CHOISIS par
// l'utilisateur ; une piste sans duree n'entre pas dans « que faire en N minutes ».

val StatutsTache = listOf("A" to "À faire", "E" to "En cours", "B" to "En attente")
val PrioritesTache = listOf(1 to "Haute", 2 to "Normale", 3 to "Basse")
val DureesTache = listOf(5, 10, 20, 30, 60)

fun libelleStatut(code: String): String = StatutsTache.firstOrNull { it.first == code }?.second ?: "À faire"
fun libellePriorite(p: Int): String = PrioritesTache.firstOrNull { it.first == p }?.second ?: "Normale"

// Echeance lue (jj/mm/aaaa gregorien) ; null si vide ou invalide.
fun echeanceDe(t: Piste): LocalDate? = lireEcheance(t.echeance)

// "5/12/2026", "05.12.2026" ou "05/12/2026" -> date reelle, sinon null.
fun lireEcheance(s: String): LocalDate? {
    val m = RX20.find(s.trim()) ?: return null
    return try {
        LocalDate.of(m.groupValues[3].toInt(), m.groupValues[2].toInt(), m.groupValues[1].toInt())
    } catch (e: java.time.DateTimeException) {
        null
    }
}

// Forme enregistree : jj/mm/aaaa ; une saisie invalide est gardee telle quelle.
fun normaliserEcheance(s: String): String = lireEcheance(s)?.let { dateCourte(it) } ?: s.trim()

enum class EtatEcheance { SANS, EN_RETARD, AUJOURDHUI, CETTE_SEMAINE, PLUS_TARD }

fun etatEcheance(t: Piste, aujourdhui: LocalDate): EtatEcheance {
    val e = echeanceDe(t) ?: return EtatEcheance.SANS
    return when {
        e.isBefore(aujourdhui) -> EtatEcheance.EN_RETARD
        e == aujourdhui -> EtatEcheance.AUJOURDHUI
        !e.isAfter(aujourdhui.plusDays(7)) -> EtatEcheance.CETTE_SEMAINE
        else -> EtatEcheance.PLUS_TARD
    }
}

fun libelleEcheance(t: Piste, aujourdhui: LocalDate): String {
    val e = echeanceDe(t) ?: return ""
    val jours = java.time.temporal.ChronoUnit.DAYS.between(aujourdhui, e)
    val date = dateCourte(e)
    return when {
        jours < 0L -> "en retard de " + (-jours).toString() + (if (jours == -1L) " jour" else " jours") + " (" + date + ")"
        jours == 0L -> "aujourd'hui"
        jours == 1L -> "demain"
        else -> "dans " + jours.toString() + " jours (" + date + ")"
    }
}

// Tache OUVERTE : non terminee.
fun tacheOuverte(t: Piste): Boolean = !t.faite

// Ordre de travail : en retard d'abord, puis priorite (haute avant basse), puis
// echeance la plus proche (sans echeance en dernier), puis numero croissant.
fun ordonnerTaches(taches: List<Piste>, personnes: List<Personne>, aujourdhui: LocalDate): List<Piste> =
    taches.sortedWith { a, b ->
        val ra = if (etatEcheance(a, aujourdhui) == EtatEcheance.EN_RETARD) 0 else 1
        val rb = if (etatEcheance(b, aujourdhui) == EtatEcheance.EN_RETARD) 0 else 1
        if (ra != rb) return@sortedWith ra - rb
        if (a.priorite != b.priorite) return@sortedWith a.priorite - b.priorite
        val ea = echeanceDe(a)
        val eb = echeanceDe(b)
        if (ea != eb) {
            if (ea == null) return@sortedWith 1
            if (eb == null) return@sortedWith -1
            return@sortedWith ea.compareTo(eb)
        }
        comparerNumeros(numeroDePiste(a, personnes), numeroDePiste(b, personnes))
    }

// « Que faire en N minutes ce soir ? » : parmi les taches OUVERTES, ni « en
// attente » ni sans duree estimee, on prend dans l'ordre de travail celles qui
// TIENNENT encore dans le temps restant (une tache trop longue est sautee,
// la suivante peut passer). Renvoie la selection et le total de minutes.
fun tachesPourDuree(
    taches: List<Piste>, personnes: List<Personne>, aujourdhui: LocalDate, budgetMinutes: Int
): Pair<List<Piste>, Int> {
    val candidates = ordonnerTaches(
        taches.filter { tacheOuverte(it) && it.statut != "B" && it.minutes in 1..budgetMinutes },
        personnes, aujourdhui
    )
    val choisies = mutableListOf<Piste>()
    var total = 0
    for (t in candidates) {
        if (total + t.minutes <= budgetMinutes) {
            choisies.add(t)
            total += t.minutes
        }
    }
    return choisies to total
}

// Filtres de la liste : 0 toutes, 1 a faire, 2 en cours, 3 en attente, 4 en retard.
fun filtrerTaches(taches: List<Piste>, filtre: Int, aujourdhui: LocalDate): List<Piste> =
    taches.filter { tacheOuverte(it) }.filter {
        when (filtre) {
            1 -> it.statut == "A"
            2 -> it.statut == "E"
            3 -> it.statut == "B"
            4 -> etatEcheance(it, aujourdhui) == EtatEcheance.EN_RETARD
            else -> true
        }
    }

// Echeance saisie valide : vide, ou date COMPLETE jj/mm/aaaa reelle.
fun echeanceSaisieValide(s: String): Boolean {
    if (s.trim().isEmpty()) return true
    return lireEcheance(s) != null
}

// Terminer une tache : meme marque que les recherches terminees.
fun terminerTache(t: Piste, maintenantMs: Long) {
    t.faite = true
    t.cloture = maintenantMs
}
