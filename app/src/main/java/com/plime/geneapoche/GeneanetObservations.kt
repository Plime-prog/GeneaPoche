package com.plime.geneapoche

// v0.190 : observations tirees des informations RECOPIEES A LA MAIN dans le bloc Geneanet.
// Aucun acces a Internet : on ne lit que le texte deja saisi. Rien n'est devine : une observation
// reprend la phrase telle qu'elle a ete recopiee, sans l'interpreter, et signale seulement les
// annees citees qui ne figurent nulle part sur la fiche de la personne (a verifier).

private val RX_ESPACES_MULTI_GN = Regex(" +")
private val RX_FIN_PHRASE_GN = Regex("(?<=[.;])\\s+")
private val RX_ANNEE_GN = Regex("\\b(1[0-9]{3}|20[0-2][0-9])\\b")
private val RX_DATE_GN = Regex("\\b\\d{1,2}[/.]\\d{1,2}[/.](1[0-9]{3}|20[0-2][0-9])\\b")

private val memoNormGn = MemoTexte<String>(max = 100000)

// v0.223 : memorise (memes noms et phrases normalises des millions de fois).
private fun normaliserGn(s: String): String = memoNormGn.lire(s) { normaliserGnCalcul(it) }!!

private fun normaliserGnCalcul(s: String): String {
    val sb = StringBuilder(" ")
    for (c in sansAccents(s).lowercase()) sb.append(if (c.isLetterOrDigit()) c else ' ')
    return sb.append(' ').toString().replace(RX_ESPACES_MULTI_GN, " ")
}

// Decoupe un texte recopie en phrases : une ligne = une phrase ; les lignes trop longues sont
// coupees aux points et points-virgules.
internal fun phrasesGeneanet(texte: String): List<String> =
    texte.lines().flatMap { l ->
        if (l.length <= 300) listOf(l) else l.split(RX_FIN_PHRASE_GN)
    }.map { it.trim() }.filter { it.length >= 6 }

// v0.200 : Vrai si la phrase cite la personne SANS AMBIGUITE : son nom, TOUS ses prenoms (mots entiers) et
// son annee de naissance. Sans annee de naissance sur la fiche, seule une identite (nom + prenoms)
// unique dans la base suffit (`unique`). Un seul prenom ne suffit plus : trop d'homonymes.
internal fun citePersonne(phraseNormalisee: String, p: Personne, unique: Boolean = false): Boolean {
    val nom = normaliserGn(p.nom).trim()
    val prenoms = normaliserGn(p.prenoms).trim().split(' ').filter { it.isNotEmpty() }
    if (nom.length < 2 || prenoms.isEmpty() || prenoms.any { it.length < 2 }) return false
    if (!phraseNormalisee.contains(" $nom ")) return false
    if (!prenoms.all { phraseNormalisee.contains(" $it ") }) return false
    val an = anneeDe(p.dateNaissance)
    return if (an != null) phraseNormalisee.contains(" $an ") else unique
}

private fun anneesDeLaFiche(p: Personne): Set<Int> {
    val s = mutableSetOf<Int>()
    listOf(p.dateNaissance, p.dateBapteme, p.dateMariage, p.dateDeces, p.dateSepulture).forEach { d -> anneeDe(d)?.let { s.add(it) } }
    p.evenementsLibres.forEach { ev -> anneeDe(ev.date)?.let { s.add(it) } }
    p.unions.forEach { u -> anneeDe(u.date)?.let { s.add(it) }; anneeDe(u.dateFin)?.let { s.add(it) } }
    return s
}

// v0.193 : une meme information donnee par plusieurs blocs Geneanet (arbres differents) n'est
// affichee QU'UNE FOIS : « Geneanet (Auteur 1, Auteur 2) … ». La fiche pointee reste celle qui porte les blocs.
private class ObsGn(val lieu: String, val corps: String, val ficheId: Long) {
    val auteurs = LinkedHashSet<String>()
}

// v0.206 : `memo` (facultatif) partage entre les personnes d'un meme calcul global : candidats d'une citation,
// candidats lies et phrases normalisees ne dependent pas de la personne examinee ; le calcul passe de
// quadratique a quasi lineaire (Journal > Synthese : 10 s pour 182 personnes).
class MemoObsGn {
    val candidats = HashMap<CitationGn, List<Personne>>()
    val lies = HashMap<Pair<CitationGn, Long>, List<Personne>>()
    val phrases = HashMap<String, List<Pair<String, String>>>()
    var index: List<EntreeNomGn>? = null
    var avecGn: List<Personne>? = null
    // v0.223 : pour chaque fiche, les fiches portant un bloc Geneanet qui peut la concerner (ordre de la base).
    var inverse: HashMap<Long, MutableList<Personne>>? = null
    // v0.223 : effectifs d'identites (nom + prenoms [+ annee]) dans l'index : remplace un parcours de toute la base par personne.
    val effectifsIdentite: HashMap<String, Int> by lazy(LazyThreadSafetyMode.NONE) { HashMap() }
    val effectifsAnnee: HashMap<String, Int> by lazy(LazyThreadSafetyMode.NONE) { HashMap() }
    var effectifsPrets = false
    // v0.223 : par bloc Geneanet (id de la fiche, rang) : fiches pouvant etre designees par ses citations, et mots de son texte.
    val pertinences = HashMap<Pair<Long, Int>, PertinenceGn>()
}

class PertinenceGn(val ids: Set<Long>, val mots: Set<String>)

// Fiches designees par les citations d'un bloc (candidats ou personnes deja liees) et mots de son texte ; memorise par bloc.
private fun pertinenceGn(o: Personne, i: Int, e: LienGeneanet, personnes: List<Personne>, memo: MemoObsGn, index: List<EntreeNomGn>): PertinenceGn =
    memo.pertinences.getOrPut(Pair(o.id, i)) {
        val ids = HashSet<Long>()
        for (c in citationsGeneanet(e.texte)) {
            memo.candidats.getOrPut(c) { candidatsGn(c, personnes, index) }.forEach { ids.add(it.id) }
            memo.lies.getOrPut(Pair(c, o.id)) { candidatsLiesGn(c, o, personnes) }.forEach { ids.add(it.id) }
        }
        PertinenceGn(ids, normaliserGn(e.texte).split(' ').filter { it.isNotEmpty() }.toHashSet())
    }

// v0.223 : index INVERSE du calcul global. Avant, chaque personne reparcourait tous les blocs Geneanet de la base
// (5 000 x 400 couples) ; maintenant chaque bloc designe une fois les fiches qu'il concerne.
private fun preparerInverse(personnes: List<Personne>, memo: MemoObsGn) {
    val index = indexNomsGnMemo(personnes).also { memo.index = it }
    val sources = personnes.filter { it.geneanet.isNotEmpty() }.also { memo.avecGn = it }
    val parMot = HashMap<String, MutableList<Personne>>()
    for (q in personnes) {
        val mots = normaliserGn(q.nom).trim().split(' ').filter { it.isNotEmpty() }
        if (mots.isNotEmpty()) parMot.getOrPut(mots[0]) { mutableListOf() }.add(q)
    }
    val inverse = HashMap<Long, MutableList<Personne>>()
    for (o in sources) {
        for ((i, e) in o.geneanet.withIndex()) {
            if (e.texte.isBlank()) continue
            val pe = pertinenceGn(o, i, e, personnes, memo, index)
            val concernes = HashSet<Long>()
            concernes.add(o.id)
            concernes.addAll(pe.ids)
            for (t in pe.mots) parMot[t]?.forEach { q ->
                val mq = normaliserGn(q.nom).trim().split(' ').filter { it.isNotEmpty() }
                if (mq.all { it in pe.mots }) concernes.add(q.id)
            }
            for (id in concernes) {
                val l = inverse.getOrPut(id) { mutableListOf() }
                if (l.isEmpty() || l[l.size - 1] !== o) l.add(o)
            }
        }
    }
    memo.inverse = inverse
}

private fun effectifs(memo: MemoObsGn, index: List<EntreeNomGn>) {
    if (memo.effectifsPrets) return
    for (q in index) {
        val k = q.nomCle + "|" + q.prenoms.joinToString(" ")
        memo.effectifsIdentite[k] = (memo.effectifsIdentite[k] ?: 0) + 1
        val ka = k + "|" + q.annee
        memo.effectifsAnnee[ka] = (memo.effectifsAnnee[ka] ?: 0) + 1
    }
    memo.effectifsPrets = true
}

fun observationsGeneanet(p: Personne, personnes: List<Personne>, memo: MemoObsGn? = null): List<Observation> {
    val groupes = LinkedHashMap<String, ObsGn>()
    fun ajouter(auteur: String, lieu: String, corps: String, ficheId: Long) {
        groupes.getOrPut(lieu + "\u0001" + corps + "\u0001" + ficheId) { ObsGn(lieu, corps, ficheId) }.auteurs.add(auteur)
    }
    val anneesFiche = lazy { anneesDeLaFiche(p) }
    // Les homonymes (meme prenom + meme nom) rendent la citation incertaine : on le dit.
    val index = lazy { if (memo != null) (memo.index ?: indexNomsGnMemo(personnes).also { memo.index = it }) else indexNomsGnMemo(personnes) }
    // v0.200 : homonyme = MEME nom, MEMES prenoms et MEME annee de naissance (ou deux fiches sans annee).
    val homonymes = lazy {
        val n = nn(p.nom).split(' ').filter { it.isNotEmpty() }; val pr = nn(p.prenoms).split(' ').filter { it.isNotEmpty() }
        val an = anneeDe(p.dateNaissance)
        if (memo != null) {
            effectifs(memo, index.value)
            val soi = if (pr.isNotEmpty() && n.isNotEmpty()) 1 else 0
            (memo.effectifsAnnee[n.joinToString(" ") + "|" + pr.joinToString(" ") + "|" + an] ?: 0) - soi > 0
        } else index.value.any { q -> q.p.id != p.id && q.nomMots == n && q.prenoms == pr && q.annee == an }
    }
    // Identite (nom + prenoms) sans autre fiche portant les memes : suffit quand la naissance est inconnue.
    val identiteUnique = lazy {
        val n = nn(p.nom).split(' ').filter { it.isNotEmpty() }; val pr = nn(p.prenoms).split(' ').filter { it.isNotEmpty() }
        if (memo != null) {
            effectifs(memo, index.value)
            val soi = if (pr.isNotEmpty() && n.isNotEmpty()) 1 else 0
            (memo.effectifsIdentite[n.joinToString(" ") + "|" + pr.joinToString(" ")] ?: 0) - soi <= 0
        } else index.value.none { q -> q.p.id != p.id && q.nomMots == n && q.prenoms == pr }
    }
    // v0.201 : la personne porte deja son propre lien Geneanet dans la base : les observations
    // tirees des blocs des AUTRES fiches ne sont plus affichees (elle a ses propres informations).
    val dejaGeneanet = p.geneanet.any { it.lien.isNotBlank() }
    fun auteurDe(e: LienGeneanet, i: Int) = e.auteur.ifBlank { "Geneanet n\u00B0 " + (i + 1) }
    fun identite(c: CitationGn) = c.nom + (c.annee?.let { " (" + (if (c.naissanceApprox) "vers " else "") + it + ")" } ?: "")
    // v0.223 : mots du nom de la personne examinee (pour ecarter vite les blocs qui ne la concernent pas).
    val motsNomP = lazy { normaliserGn(p.nom).trim().split(' ').filter { it.isNotEmpty() } }
    val inverse = memo?.inverse
    val sourcesGn = if (memo != null && inverse != null) (inverse[p.id] ?: emptyList())
        else if (memo != null) (memo.avecGn ?: personnes.filter { it.geneanet.isNotEmpty() }.also { memo.avecGn = it }) else personnes
    for (o in sourcesGn) {
        if (o.geneanet.isEmpty()) continue
        for ((i, e) in o.geneanet.withIndex()) {
            if (e.texte.isBlank()) continue
            // v0.223 : un bloc d'une AUTRE fiche ne peut rien donner pour p que si une de ses citations designe p (candidats ou
            // personnes deja liees) ou si tous les mots du nom de p y figurent (phrases recopiees). Meme resultat, sans parcourir
            // chaque citation pour chaque personne : le calcul global passait de plusieurs minutes a quelques secondes.
            if (memo != null && o.id != p.id) {
                val pe = pertinenceGn(o, i, e, personnes, memo, index.value)
                if (p.id !in pe.ids && !(motsNomP.value.isNotEmpty() && motsNomP.value.all { it in pe.mots })) continue
            }
            val auteur = auteurDe(e, i)
            val lignesRelations = HashSet<String>()
            if (o.id == p.id) {
                // En-tete : naissance, bapteme, deces, sepulture comparees a la fiche.
                for (ev in enteteGeneanet(e.texte)) {
                    val (fd, fl) = when (ev.libelle) {
                        "naissance" -> Pair(p.dateNaissance, p.lieuNaissance)
                        "bapt\u00EAme" -> Pair(p.dateBapteme, p.lieuBapteme)
                        "d\u00E9c\u00E8s" -> Pair(p.dateDeces, p.lieuDeces)
                        else -> Pair(p.dateSepulture, p.lieuSepulture)
                    }
                    val ecarts = ecartsEvtGn(fd, fl, ev)
                    if (ecarts.isNotEmpty()) ajouter(auteur, "", phraseEvtGn(ev, ecarts), 0L)
                }
            }
            for (c in citationsGeneanet(e.texte)) {
                val brutes = if (memo != null) memo.candidats.getOrPut(c) { candidatsGn(c, personnes, index.value) } else candidatsGn(c, personnes, index.value)
                // La fratrie Geneanet liste aussi la personne elle-meme : on l'ignore.
                if (c.relation == RelGn.FRATRIE && brutes.any { it.id == o.id }) continue
                // v0.194 : une personne deja liee dans la base par cette relation l'emporte (nom souple, annee libre).
                val lies = if (memo != null) memo.lies.getOrPut(Pair(c, o.id)) { candidatsLiesGn(c, o, personnes) } else candidatsLiesGn(c, o, personnes)
                val cands = if (lies.isNotEmpty()) lies else brutes.filter { it.id != o.id }
                if (o.id == p.id) {
                    // Cote proprietaire : personnes citees ABSENTES de la base, ou dont le lien manque.
                    if (cands.isEmpty()) {
                        ajouter(auteur, "", "cite " + identite(c) + " comme " + libelleRelGn(c.relation, c.sexe) + ", absent(e) de la base.", 0L)
                    } else if (cands.size == 1) {
                        val q = cands[0]
                        val etat = etatLienGn(c.relation, p, q, personnes)
                        if (etat != EtatLienGn.DEJA) ajouter(auteur, "",
                            "cite " + q.titre() + " comme " + libelleRelGn(c.relation, q.sexe.ifBlank { c.sexe }) + " : " +
                                (if (etat == EtatLienGn.AUTRE) "la fiche indique un autre lien." else "lien absent de la base."), q.id)
                        // Mariage : date et lieu compares a l'union de la fiche.
                        val dateU = c.dateUnion
                        if (c.relation == RelGn.CONJOINT && dateU != null && etat == EtatLienGn.DEJA) {
                            val u = unionsDe(p, personnes).firstOrNull { it.conjoint.id == q.id }
                            if (u != null) {
                                val ev = EvtGn("mariage", dateU, c.lieuxUnion)
                                val ecarts = ecartsEvtGn(u.date, u.lieu, ev, lieuxTous = true)
                                if (ecarts.isNotEmpty()) ajouter(auteur, "", phraseEvtGn(ev, ecarts, " avec " + q.titre()), q.id)
                            }
                        }
                    } else {
                        ajouter(auteur, "", "cite " + identite(c) + " comme " + libelleRelGn(c.relation, c.sexe) + " : " + cands.size + " homonymes dans la base, \u00E0 choisir.", 0L)
                    }
                } else if (!dejaGeneanet && cands.any { it.id == p.id }) {
                    // Cote personne citee : la fiche d'ou vient le texte, la relation ecrite, l'etat du lien.
                    lignesRelations.add(c.ligne)
                    val etat = etatLienGn(c.relation, o, p, personnes)
                    // v0.202 : seule l'information ABSENTE de la base est signalee : lien deja present et naissance
                    // identique => rien a afficher.
                    val anC = c.annee
                    val naisC = anneeDe(p.dateNaissance)
                    val ecartNaissance = anC != null && naisC != null && anC != naisC
                    if (etat == EtatLienGn.DEJA && !ecartNaissance) continue
                    val sb = StringBuilder("cite ").append(p.titre())
                        .append(" comme ").append(libelleRelGn(c.relation, p.sexe.ifBlank { c.sexe })).append(" de ").append(o.titre()).append(" : ")
                        .append(when (etat) { EtatLienGn.DEJA -> "lien d\u00E9j\u00E0 dans la base."; EtatLienGn.AUTRE -> "la fiche indique un autre lien."; else -> "lien absent de la base." })
                    val an = c.annee
                    val nais = anneeDe(p.dateNaissance)
                    if (an != null && nais != null && an != nais) sb.append(" Naissance : Geneanet ").append(an).append(", fiche ").append(nais).append(".")
                    if (cands.size > 1) sb.append(" (homonymes dans la base : citation \u00E0 confirmer)")
                    ajouter(auteur, ", fiche de " + o.titre(), sb.toString(), o.id)
                }
            }
            if (o.id == p.id || dejaGeneanet) continue
            var n = 0
            val phrasesN = if (memo != null) memo.phrases.getOrPut(e.texte) { phrasesGeneanet(e.texte).map { Pair(it, normaliserGn(it)) } }
                           else phrasesGeneanet(e.texte).map { Pair(it, normaliserGn(it)) }
            for ((phrase, phraseN) in phrasesN) {
                if (n >= 5) break
                if (phrase in lignesRelations) continue
                if (!citePersonne(phraseN, p, identiteUnique.value)) continue
                val extrait = if (phrase.length > 220) phrase.take(217).trimEnd() + "\u2026" else phrase
                val dates = RX_DATE_GN.findAll(phrase).map { it.value }.toList()
                val annees = RX_ANNEE_GN.findAll(phrase).map { it.value.toInt() }.toSet()
                val absentes = annees.filter { it !in anneesFiche.value }.sorted()
                // v0.202 : une phrase dont toutes les annees figurent deja sur la fiche n'apporte rien de nouveau.
                if (annees.isNotEmpty() && absentes.isEmpty()) continue
                n++
                val sb = StringBuilder(": \u00AB ").append(extrait).append(" \u00BB")
                if (absentes.isNotEmpty()) {
                    val vus = absentes.map { a -> dates.firstOrNull { it.endsWith(a.toString()) } ?: a.toString() }
                    sb.append(" \u2014 \u00E0 v\u00E9rifier : ").append(vus.joinToString(", ")).append(" ne figure pas sur cette fiche.")
                }
                if (homonymes.value) sb.append(" (homonyme dans la base : citation \u00E0 confirmer)")
                ajouter(auteur, ", recopi\u00E9 sur la fiche de " + o.titre(), sb.toString(), o.id)
            }
        }
    }
    return groupes.values.map { g ->
        Observation("Geneanet (" + g.auteurs.joinToString(", ") + g.lieu + ") " + g.corps.removePrefix(" "), g.ficheId)
    }
}

// v0.201 : toutes les observations Geneanet de la base (Journal > Synthese), une ligne par observation,
// precedee de la personne concernee ; la fiche ouverte au toucher est celle qui porte l'information.
fun toutesObservationsGeneanet(personnes: List<Personne>): List<Pair<Long, String>> {
    val textes = personnes.flatMap { o -> o.geneanet.map { it.texte } }.filter { it.isNotBlank() }
    if (textes.isEmpty()) return emptyList()
    val gros = nn(textes.joinToString(" "))
    val res = ArrayList<Pair<Long, String>>()
    val vus = HashSet<String>()
    val memo = MemoObsGn()
    preparerInverse(personnes, memo)
    // v0.210 : deux homonymes ne doivent jamais etre confondus : leur ligne porte une precision et la deduplication est PAR PERSONNE.
    val homo = Identifiant.homonymes(personnes)
    for (q in personnes) {
        // Une personne n'est examinee que si son nom figure quelque part dans les textes recopies (calcul borne).
        val nom = nn(q.nom).trim()
        if (nom.isEmpty() || !gros.contains(nom)) continue
        if (memo.inverse?.get(q.id).isNullOrEmpty()) continue // aucun bloc Geneanet ne peut la concerner
        // Calcule UNE fois par personne (et non par observation) : ce calcul tourne des le demarrage.
        val titreQ = q.titre() + (if (homo.isNotEmpty() && Identifiant.cleHomonyme(q) in homo) " (" + Identifiant.precision(q) + ")" else "")
        for (ob in observationsGeneanet(q, personnes, memo)) {
            val ligne = titreQ + " : " + ob.texte
            if (vus.add(q.id.toString() + "|" + ligne)) res.add(Pair(if (ob.ficheId != 0L) ob.ficheId else q.id, ligne))
        }
    }
    // v0.214 : nouvelles recherches : annees de naissance / de deces ecrites dans Geneanet et annees de la base incoherentes.
    for ((id, ligne) in incoherencesAnneesGeneanet(personnes)) if (vus.add("an|" + id + "|" + ligne)) res.add(Pair(id, ligne))
    return res
}

// v0.214 : pour chaque citation Geneanet qui designe SANS AMBIGUITE une fiche de la base (meme premier prenom,
// tous les mots du nom et tous les prenoms), compare les annees ecrites dans Geneanet a celles de la fiche.
// Un ecart de plus de 2 ans donne une recherche : « Années à vérifier ». Jamais de correction automatique.
fun incoherencesAnneesGeneanet(personnes: List<Personne>): List<Pair<Long, String>> {
    val sources = personnes.filter { o -> o.geneanet.any { it.texte.isNotBlank() } }
    if (sources.isEmpty()) return emptyList()
    val index = indexNomsGnMemo(personnes)
    val res = ArrayList<Pair<Long, String>>()
    val vus = HashSet<String>()
    for (o in sources) for (e in o.geneanet) {
        if (e.texte.isBlank()) continue
        for (c in citationsGeneanet(e.texte)) {
            if (c.annee == null && c.anneeDeces == null) continue
            val mots = nn(c.nom).split(' ').toSet()
            val premier = nn(c.nom).substringBefore(' ')
            val tous = parPrenomGn(index).getOrElse(premier) { emptyList() }.filter { x -> nomsCompatibles(x.nomMots, mots) && x.prenoms.all { it in mots } }
            if (tous.size != 1) continue
            val q = tous[0].p
            val nq = anneeDe(q.dateNaissance); val dq = anneeDe(q.dateDeces)
            val morceaux = ArrayList<String>()
            if (c.annee != null && nq != null && Math.abs(nq - c.annee) > 2) morceaux.add("naissance : Geneanet " + (if (c.naissanceApprox) "vers " else "") + c.annee + ", base " + nq)
            if (c.anneeDeces != null && dq != null && Math.abs(dq - c.anneeDeces) > 2) morceaux.add("d\u00E9c\u00E8s : Geneanet " + (if (c.decesApprox) "vers " else "") + c.anneeDeces + ", base " + dq)
            if (morceaux.isEmpty()) continue
            val ligne = q.titre() + " : Ann\u00E9es \u00E0 v\u00E9rifier (" + morceaux.joinToString(" ; ") + ") d'apr\u00E8s la fiche de " + o.titre() + "."
            if (vus.add(q.id.toString() + "|" + ligne)) res.add(Pair(q.id, ligne))
        }
    }
    return res
}
