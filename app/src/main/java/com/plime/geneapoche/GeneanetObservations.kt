package com.plime.geneapoche

// v0.190 : observations tirees des informations RECOPIEES A LA MAIN dans le bloc Geneanet.
// Aucun acces a Internet : on ne lit que le texte deja saisi. Rien n'est devine : une observation
// reprend la phrase telle qu'elle a ete recopiee, sans l'interpreter, et signale seulement les
// annees citees qui ne figurent nulle part sur la fiche de la personne (a verifier).

private val RX_ANNEE_GN = Regex("\\b(1[0-9]{3}|20[0-2][0-9])\\b")
private val RX_DATE_GN = Regex("\\b\\d{1,2}[/.]\\d{1,2}[/.](1[0-9]{3}|20[0-2][0-9])\\b")

private fun normaliserGn(s: String): String {
    val sb = StringBuilder(" ")
    for (c in sansAccents(s).lowercase()) sb.append(if (c.isLetterOrDigit()) c else ' ')
    return sb.append(' ').toString().replace(Regex(" +"), " ")
}

// Decoupe un texte recopie en phrases : une ligne = une phrase ; les lignes trop longues sont
// coupees aux points et points-virgules.
internal fun phrasesGeneanet(texte: String): List<String> =
    texte.lines().flatMap { l ->
        if (l.length <= 300) listOf(l) else l.split(Regex("(?<=[.;])\\s+"))
    }.map { it.trim() }.filter { it.length >= 6 }

// Vrai si la phrase cite la personne : son premier prenom ET son nom, comme mots entiers.
internal fun citePersonne(phraseNormalisee: String, p: Personne): Boolean {
    val nom = normaliserGn(p.nom).trim()
    val prenom = normaliserGn(p.prenoms).trim().substringBefore(' ')
    if (nom.length < 2 || prenom.length < 2) return false
    return phraseNormalisee.contains(" $nom ") && phraseNormalisee.contains(" $prenom ")
}

private fun anneesDeLaFiche(p: Personne): Set<Int> {
    val s = mutableSetOf<Int>()
    listOf(p.dateNaissance, p.dateBapteme, p.dateMariage, p.dateDeces, p.dateSepulture).forEach { d -> anneeDe(d)?.let { s.add(it) } }
    p.evenementsLibres.forEach { ev -> anneeDe(ev.date)?.let { s.add(it) } }
    p.unions.forEach { u -> anneeDe(u.date)?.let { s.add(it) }; anneeDe(u.dateFin)?.let { s.add(it) } }
    return s
}

fun observationsGeneanet(p: Personne, personnes: List<Personne>): List<Observation> {
    val res = mutableListOf<Observation>()
    val anneesFiche = lazy { anneesDeLaFiche(p) }
    // Les homonymes (meme prenom + meme nom) rendent la citation incertaine : on le dit.
    val homonymes = lazy {
        val n = normaliserGn(p.nom).trim(); val pr = normaliserGn(p.prenoms).trim().substringBefore(' ')
        personnes.any { q ->
            q.id != p.id && normaliserGn(q.nom).trim() == n && normaliserGn(q.prenoms).trim().substringBefore(' ') == pr
        }
    }
    for (o in personnes) {
        if (o.id == p.id || o.geneanet.isEmpty()) continue
        for ((i, e) in o.geneanet.withIndex()) {
            if (e.texte.isBlank()) continue
            var n = 0
            for (phrase in phrasesGeneanet(e.texte)) {
                if (n >= 5) break
                if (!citePersonne(normaliserGn(phrase), p)) continue
                n++
                val extrait = if (phrase.length > 220) phrase.take(217).trimEnd() + "…" else phrase
                val dates = RX_DATE_GN.findAll(phrase).map { it.value }.toList()
                val annees = RX_ANNEE_GN.findAll(phrase).map { it.value.toInt() }.toSet()
                val absentes = annees.filter { it !in anneesFiche.value }.sorted()
                val auteur = e.auteur.ifBlank { "Geneanet n° " + (i + 1) }
                val sb = StringBuilder("Geneanet (").append(auteur).append(", recopié sur la fiche de ").append(o.titre()).append(") : « ").append(extrait).append(" »")
                if (absentes.isNotEmpty()) {
                    val vus = absentes.map { a -> dates.firstOrNull { it.endsWith(a.toString()) } ?: a.toString() }
                    sb.append(" — à vérifier : ").append(vus.joinToString(", ")).append(" ne figure pas sur cette fiche.")
                }
                if (homonymes.value) sb.append(" (homonyme dans la base : citation à confirmer)")
                res.add(Observation(sb.toString(), o.id))
            }
        }
    }
    return res
}
