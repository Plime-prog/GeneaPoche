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
        val n = nn(p.nom); val pr = nn(p.prenoms).substringBefore(' ')
        personnes.any { q -> q.id != p.id && nn(q.nom) == n && nn(q.prenoms).substringBefore(' ') == pr }
    }
    fun auteurDe(e: LienGeneanet, i: Int) = e.auteur.ifBlank { "Geneanet n° " + (i + 1) }
    fun identite(c: CitationGn) = c.nom + (c.annee?.let { " (" + it + ")" } ?: "")
    for (o in personnes) {
        if (o.geneanet.isEmpty()) continue
        for ((i, e) in o.geneanet.withIndex()) {
            if (e.texte.isBlank()) continue
            val auteur = auteurDe(e, i)
            val lignesRelations = HashSet<String>()
            for (c in citationsGeneanet(e.texte)) {
                val brutes = candidatsGn(c, personnes)
                // La fratrie Geneanet liste aussi la personne elle-meme : on l'ignore.
                if (c.relation == RelGn.FRATRIE && brutes.any { it.id == o.id }) continue
                val cands = brutes.filter { it.id != o.id }
                if (o.id == p.id) {
                    // Cote proprietaire : personnes citees ABSENTES de la base, ou dont le lien manque.
                    if (cands.isEmpty()) {
                        res.add(Observation("Geneanet (" + auteur + ") cite " + identite(c) + " comme " + libelleRelGn(c.relation, c.sexe) + ", absent(e) de la base.", 0L))
                    } else if (cands.size == 1) {
                        val q = cands[0]
                        val etat = etatLienGn(c.relation, p, q, personnes)
                        if (etat != EtatLienGn.DEJA) res.add(Observation(
                            "Geneanet (" + auteur + ") cite " + q.titre() + " comme " + libelleRelGn(c.relation, q.sexe.ifBlank { c.sexe }) + " : " +
                                (if (etat == EtatLienGn.AUTRE) "la fiche indique un autre lien." else "lien absent de la base."), q.id))
                    } else {
                        res.add(Observation("Geneanet (" + auteur + ") cite " + identite(c) + " comme " + libelleRelGn(c.relation, c.sexe) + " : " + cands.size + " homonymes dans la base, \u00E0 choisir.", 0L))
                    }
                } else if (cands.any { it.id == p.id }) {
                    // Cote personne citee : la fiche d'ou vient le texte, la relation ecrite, l'etat du lien.
                    lignesRelations.add(c.ligne)
                    val etat = etatLienGn(c.relation, o, p, personnes)
                    val sb = StringBuilder("Geneanet (").append(auteur).append(", fiche de ").append(o.titre()).append(") cite ").append(p.titre())
                        .append(" comme ").append(libelleRelGn(c.relation, p.sexe.ifBlank { c.sexe })).append(" de ").append(o.titre()).append(" : ")
                        .append(when (etat) { EtatLienGn.DEJA -> "lien déjà dans la base."; EtatLienGn.AUTRE -> "la fiche indique un autre lien."; else -> "lien absent de la base." })
                    val an = c.annee
                    val nais = anneeDe(p.dateNaissance)
                    if (an != null && nais != null && an != nais) sb.append(" Naissance : Geneanet ").append(an).append(", fiche ").append(nais).append(".")
                    if (cands.size > 1) sb.append(" (homonymes dans la base : citation à confirmer)")
                    res.add(Observation(sb.toString(), o.id))
                }
            }
            if (o.id == p.id) continue
            var n = 0
            for (phrase in phrasesGeneanet(e.texte)) {
                if (n >= 5) break
                if (phrase in lignesRelations) continue
                if (!citePersonne(normaliserGn(phrase), p)) continue
                n++
                val extrait = if (phrase.length > 220) phrase.take(217).trimEnd() + "…" else phrase
                val dates = RX_DATE_GN.findAll(phrase).map { it.value }.toList()
                val annees = RX_ANNEE_GN.findAll(phrase).map { it.value.toInt() }.toSet()
                val absentes = annees.filter { it !in anneesFiche.value }.sorted()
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
