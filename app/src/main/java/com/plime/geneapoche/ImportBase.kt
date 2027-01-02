package com.plime.geneapoche

// v0.113+ : fusion intelligente d'un GEDCOM importe dans la base, extraite de
// AppEcran.fusionnerBase en fonction pure (testee sur JVM).
//
// Les personnes d'un fichier importe sont numerotees 1..n PAR LE LECTEUR, dans
// un espace d'identifiants qui n'a rien a voir avec celui de la base. Toute
// reference (pere, mere, conjoint, enfants, temoins, signataires) doit donc
// etre CONVERTIE : vers la personne deja presente quand elle est reconnue,
// sinon vers le nouvel identifiant attribue a la personne ajoutee.

// idFinal : identifiant du fichier -> identifiant dans la base apres fusion (v0.241, pour les sources).
// v0.253 : aVerifier = tout ce que la fusion n'a PAS tranche seule (conflits de valeurs, homonymes possibles non fusionnes,
// liens familiaux refuses) ; rien n'est perdu ni ecrase silencieusement.
class ResultatFusionImport(
    val completees: Int,
    val ajoutees: Int,
    val idFinal: Map<Long, Long> = emptyMap(),
    val aVerifier: List<String> = emptyList(),
    val conflits: Int = 0,
    val homonymesPossibles: Int = 0
)

private const val MARQUE = "[Fusion GEDCOM] "

// Ajoute une ligne a la note de la fiche, une seule fois (la fusion est idempotente).
private fun noterFusion(q: Personne, ligne: String) {
    val l = MARQUE + ligne
    if (q.notesLibres.contains(l)) return
    q.notesLibres = if (q.notesLibres.isBlank()) l else q.notesLibres.trimEnd() + "\n" + l
}

// Deux dates sont en CONFLIT si leurs annees different, ou si toutes deux sont completes (jour et mois) et differentes.
internal fun datesCompatibles(a: String, b: String): Boolean {
    val ya = anneeDe(a); val yb = anneeDe(b)
    if (ya != null && yb != null && ya != yb) return false
    val ga = dateGedcom(a); val gb = dateGedcom(b)
    if (ga != null && gb != null && ga.count { it == ' ' } >= 2 && gb.count { it == ' ' } >= 2) return ga.uppercase() == gb.uppercase()
    if (ga == null || gb == null) return a.trim().equals(b.trim(), ignoreCase = true) || (ya != null && ya == yb)
    return true
}

private fun texteNorm(s: String) = sansAccents(s).lowercase().trim()

// type : 0 texte, 1 date, 2 lieu
private class ChampFusion(val libelle: String, val type: Int, val lire: (Personne) -> String, val ecrire: (Personne, String) -> Unit)

private val CHAMPS_FUSION: List<ChampFusion> = listOf(
    ChampFusion("Sexe", 0, { it.sexe }, { p, v -> p.sexe = v }),
    ChampFusion("Naissance, date", 1, { it.dateNaissance }, { p, v -> p.dateNaissance = v }),
    ChampFusion("Naissance, heure", 0, { it.heureNaissance }, { p, v -> p.heureNaissance = v }),
    ChampFusion("Naissance, lieu", 2, { it.lieuNaissance }, { p, v -> p.lieuNaissance = v }),
    ChampFusion("Naissance, d\u00E9partement", 0, { it.deptNaissance }, { p, v -> p.deptNaissance = v }),
    ChampFusion("Bapt\u00EAme, date", 1, { it.dateBapteme }, { p, v -> p.dateBapteme = v }),
    ChampFusion("Bapt\u00EAme, heure", 0, { it.heureBapteme }, { p, v -> p.heureBapteme = v }),
    ChampFusion("Bapt\u00EAme, lieu", 2, { it.lieuBapteme }, { p, v -> p.lieuBapteme = v }),
    ChampFusion("Bapt\u00EAme, d\u00E9partement", 0, { it.deptBapteme }, { p, v -> p.deptBapteme = v }),
    ChampFusion("Mariage, date", 1, { it.dateMariage }, { p, v -> p.dateMariage = v }),
    ChampFusion("Mariage, heure", 0, { it.heureMariage }, { p, v -> p.heureMariage = v }),
    ChampFusion("Mariage, lieu", 2, { it.lieuMariage }, { p, v -> p.lieuMariage = v }),
    ChampFusion("Mariage, d\u00E9partement", 0, { it.deptMariage }, { p, v -> p.deptMariage = v }),
    ChampFusion("D\u00E9c\u00E8s, date", 1, { it.dateDeces }, { p, v -> p.dateDeces = v }),
    ChampFusion("D\u00E9c\u00E8s, heure", 0, { it.heureDeces }, { p, v -> p.heureDeces = v }),
    ChampFusion("D\u00E9c\u00E8s, lieu", 2, { it.lieuDeces }, { p, v -> p.lieuDeces = v }),
    ChampFusion("D\u00E9c\u00E8s, d\u00E9partement", 0, { it.deptDeces }, { p, v -> p.deptDeces = v }),
    ChampFusion("S\u00E9pulture, date", 1, { it.dateSepulture }, { p, v -> p.dateSepulture = v }),
    ChampFusion("S\u00E9pulture, heure", 0, { it.heureSepulture }, { p, v -> p.heureSepulture = v }),
    ChampFusion("S\u00E9pulture, lieu", 2, { it.lieuSepulture }, { p, v -> p.lieuSepulture = v }),
    ChampFusion("S\u00E9pulture, d\u00E9partement", 0, { it.deptSepulture }, { p, v -> p.deptSepulture = v }),
    ChampFusion("Profession", 0, { it.profession }, { p, v -> p.profession = v })
)

// [nouvelId] fournit un identifiant neuf (en production : le compteur global).
fun fusionnerImportees(
    personnes: MutableList<Personne>,
    importees: List<Personne>,
    nouvelId: () -> Long
): ResultatFusionImport {
    val aVerifier = mutableListOf<String>()
    var conflits = 0
    val rapprochement = rapprocher(personnes, importees)
    val correspondances = mutableMapOf<Long, Long>()
    // Passe 1 : personnes SURES deja presentes : completion des champs VIDES ; toute valeur differente est CONSERVEE dans la
    // base et recopiee dans la note de la fiche (rien n'est perdu ni ecrase) et signalee.
    importees.forEach { imp ->
        val c = rapprochement.sures[imp.id] ?: return@forEach
        val doublon = c.base
        correspondances[imp.id] = doublon.id
        if (doublon.sosa.isBlank() && imp.sosa.isNotBlank()) doublon.sosa = imp.sosa
        CHAMPS_FUSION.forEach { ch ->
            val b = ch.lire(doublon); val f = ch.lire(imp)
            if (f.isBlank()) return@forEach
            if (b.isBlank()) { ch.ecrire(doublon, f); return@forEach }
            val different = when (ch.type) {
                1 -> !datesCompatibles(b, f)
                2 -> communeNorm(b) != communeNorm(f)
                else -> texteNorm(b) != texteNorm(f)
            }
            if (different) {
                conflits++
                noterFusion(doublon, ch.libelle + " dans le fichier : \u00AB " + f.trim() + " \u00BB (valeur conserv\u00E9e : \u00AB " + b.trim() + " \u00BB)")
                aVerifier.add("Conflit pour " + doublon.titre().trim() + " : " + ch.libelle + ", base \u00AB " + b.trim() + " \u00BB, fichier \u00AB " + f.trim() + " \u00BB (base conserv\u00E9e).")
            } else if (ch.type == 1 && b.trim().length < f.trim().length && anneeDe(b) == anneeDe(f)) {
                noterFusion(doublon, ch.libelle + " plus pr\u00E9cise dans le fichier : \u00AB " + f.trim() + " \u00BB (base : \u00AB " + b.trim() + " \u00BB)")
            }
        }
        // v0.198 : etats familiaux etablis repris de la fiche importee (sauf s'ils contredisent la base).
        if (imp.sansAlliance && doublon.conjoint == 0L && doublon.conjointsSupp.isEmpty()) doublon.sansAlliance = true
        if (imp.sansPosterite && doublon.enfants.isEmpty()) doublon.sansPosterite = true
        if (doublon.notesLibres.isBlank()) doublon.notesLibres = imp.notesLibres
        else if (imp.notesLibres.isNotBlank() && !doublon.notesLibres.contains(imp.notesLibres.trim())) {
            // v0.253 : la note du fichier n'est plus perdue quand la fiche en a deja une.
            noterFusion(doublon, "note du fichier : " + imp.notesLibres.trim())
        }
        // v0.196 : blocs Geneanet de la personne importee ajoutes s'ils n'existent pas deja (meme auteur + meme texte).
        imp.geneanet.forEach { gI ->
            if (doublon.geneanet.none { it.auteur.trim() == gI.auteur.trim() && it.texte.trim() == gI.texte.trim() }) {
                doublon.geneanet.add(gI.copy(id = LienGeneanet.nouvelId(doublon.geneanet, System.currentTimeMillis())))
            }
        }
        imp.evenementsLibres.forEach { evI ->
            if (doublon.evenementsLibres.none {
                it.intitule.trim().uppercase() == evI.intitule.trim().uppercase() &&
                it.date.trim() == evI.date.trim()
            }) {
                doublon.evenementsLibres.add(evI.copy(id = nouvelId()))
            }
        }
    }
    // Passe 2 : les personnes ABSENTES (et les homonymes INCERTAINS, jamais fusionnes) recoivent de nouveaux ids. Tous les ids
    // sont attribues AVANT l'ajout, pour que les liens entre personnes ajoutees puissent etre convertis des l'ajout.
    val idsNouvelles = mutableMapOf<Long, Long>()
    val absentes = importees.filter { !correspondances.containsKey(it.id) }
    absentes.forEach { imp -> idsNouvelles[imp.id] = nouvelId() }
    fun cible(idImp: Long): Long = correspondances[idImp] ?: idsNouvelles[idImp] ?: 0L
    // Liste de references convertie (listes NEUVES : aucune liste n'est partagee avec la personne importee). Une reference
    // inconnue disparait ; dans une liste de signataires, 0 reste 0 (« le pere »).
    fun convertir(l: List<Long>, zeroEstPere: Boolean = false): MutableList<Long> {
        val r = mutableListOf<Long>()
        for (v in l) {
            val c = if (v == 0L && zeroEstPere) 0L else cible(v)
            if ((c != 0L || (v == 0L && zeroEstPere)) && !r.contains(c)) r.add(c)
        }
        return r
    }
    var homonymes = 0
    val liensAjoutes = mutableListOf<Pair<Long, String>>() // (enfant, "pere" ou "mere") poses par la fusion
    absentes.forEach { imp ->
        val nouvelle = imp.copy(
            id = idsNouvelles.getValue(imp.id),
            pere = cible(imp.pere),
            mere = cible(imp.mere),
            conjoint = cible(imp.conjoint),
            conjointsSupp = convertir(imp.conjointsSupp),
            unions = imp.unions.mapNotNull { u -> cible(u.conjointId).takeIf { it != 0L }?.let { u.copy(conjointId = it) } }.toMutableList(),
            enfants = convertir(imp.enfants),
            temoinsN = convertir(imp.temoinsN), temoinsB = convertir(imp.temoinsB),
            temoinsM = convertir(imp.temoinsM), temoinsD = convertir(imp.temoinsD),
            temoinsS = convertir(imp.temoinsS),
            signatairesN = convertir(imp.signatairesN, true), signatairesB = convertir(imp.signatairesB, true),
            signatairesM = convertir(imp.signatairesM, true), signatairesD = convertir(imp.signatairesD, true),
            signatairesS = convertir(imp.signatairesS, true),
            blocsOuverts = imp.blocsOuverts.toMutableList(),
            evenementsLibres = imp.evenementsLibres.toMutableList(),
            geneanet = imp.geneanet.toMutableList()
        )
        val inc = rapprochement.incertaines[imp.id]
        if (inc != null) {
            homonymes++
            val raisons = inc.raisons.joinToString(", ")
            noterFusion(nouvelle, "homonyme possible de " + inc.base.titre().trim() + " (fiche d\u00E9j\u00E0 pr\u00E9sente) : non fusionn\u00E9, \u00E0 v\u00E9rifier (" + raisons + ")")
            aVerifier.add("Homonyme possible : " + nouvelle.titre().trim() + " du fichier n'a pas \u00E9t\u00E9 fusionn\u00E9 avec " + inc.base.titre().trim() + " (" + raisons + ").")
        }
        personnes.add(nouvelle)
        IndexPersonnes.invalider()
    }
    // Passe 3 : liens des personnes deja presentes (jamais d'ecrasement : un parent different est un CONFLIT signale).
    fun poserParent(q: Personne, imp: Personne, pere: Boolean) {
        val idParent = cible(if (pere) imp.pere else imp.mere)
        if (idParent == 0L || idParent == q.id) return
        val actuel = if (pere) q.pere else q.mere
        val nom = if (pere) "p\u00E8re" else "m\u00E8re"
        if (actuel == idParent) return
        if (actuel != 0L) {
            conflits++
            aVerifier.add("Lien de filiation en conflit pour " + q.titre().trim() + " : " + nom + " diff\u00E9rent dans le fichier (" + (personneParId(personnes, idParent)?.titre()?.trim() ?: "?") + "), base conserv\u00E9e.")
            return
        }
        val parent = personneParId(personnes, idParent)
        if (parent != null) {
            val inc = incoherenceParente(parent, q.dateNaissance)
            if (inc != null) { aVerifier.add("Lien non retenu pour " + q.titre().trim() + " (" + nom + ") : " + inc); return }
        }
        if (pere) q.pere = idParent else q.mere = idParent
        liensAjoutes.add(q.id to (if (pere) "pere" else "mere"))
    }
    importees.forEach { imp ->
        val q = personneParId(personnes, cible(imp.id)) ?: return@forEach
        if (correspondances.containsKey(imp.id)) {
            poserParent(q, imp, true)
            poserParent(q, imp, false)
            // v0.253 : TOUS les conjoints du fichier (et leur union : date, lieu, fin) sont repris, pas seulement le premier.
            imp.tousConjoints().forEach { sImp ->
                val c = cible(sImp)
                if (c == 0L || c == q.id) return@forEach
                if (q.conjoint == 0L) q.conjoint = c
                else if (q.conjoint != c && !q.conjointsSupp.contains(c)) q.conjointsSupp.add(c)
                val ui = imp.infoUnion(sImp)
                if (ui != null) {
                    val uq = q.infoUnion(c, true)!!
                    if (uq.date.isBlank()) uq.date = ui.date
                    if (uq.heure.isBlank()) uq.heure = ui.heure
                    if (uq.lieu.isBlank()) uq.lieu = ui.lieu
                    if (uq.dept.isBlank()) uq.dept = ui.dept
                    if (uq.fin.isBlank()) { uq.fin = ui.fin; if (uq.dateFin.isBlank()) uq.dateFin = ui.dateFin }
                }
            }
            // Temoins et signataires du fichier : ajoutes, sans doublon.
            for (t in listOf("N", "B", "M", "D", "S")) {
                convertir(imp.temoinsDe(t)).forEach { if (!q.temoinsDe(t).contains(it)) q.temoinsDe(t).add(it) }
                convertir(imp.signatairesDe(t), true).forEach { if (!q.signatairesDe(t).contains(it)) q.signatairesDe(t).add(it) }
            }
        } else {
            // Personne ajoutee : ses liens viennent d'etre convertis ; on controle l'age du parent et l'on note les liens poses.
            listOf(true, false).forEach { pere ->
                val idP = if (pere) q.pere else q.mere
                if (idP != 0L) {
                    val parent = personneParId(personnes, idP)
                    val inc = if (parent != null) incoherenceParente(parent, q.dateNaissance) else null
                    if (inc != null) {
                        aVerifier.add("Lien non retenu pour " + q.titre().trim() + " (" + (if (pere) "p\u00E8re" else "m\u00E8re") + ") : " + inc)
                        if (pere) q.pere = 0L else q.mere = 0L
                    } else liensAjoutes.add(q.id to (if (pere) "pere" else "mere"))
                }
            }
        }
    }
    val touchees = importees.map { cible(it.id) }.filter { it != 0L }.toSet()
    aVerifier.addAll(rendreCoherentApresFusion(personnes, touchees, liensAjoutes))
    return ResultatFusionImport(correspondances.size, absentes.size, importees.associate { it.id to cible(it.id) }, aVerifier.distinct(), conflits, homonymes)
}

private fun communeNorm(lieu: String): String = sansAccents(communeDuLieu(lieu.trim())).lowercase().trim()

// v0.253 : COHERENCE FAMILIALE apres fusion, sur les personnes touchees : reciprocite parent/enfant et conjoint/conjoint,
// aucune reference a soi-meme, aucun enfant rattache a des parents incompatibles, aucun cycle cree par la fusion.
// Renvoie un message par lien refuse ou corrige.
fun rendreCoherentApresFusion(
    personnes: MutableList<Personne>, touchees: Set<Long>, liensAjoutes: List<Pair<Long, String>> = emptyList()
): List<String> {
    val msgs = mutableListOf<String>()
    val parId = personnes.associateBy { it.id }
    fun p(id: Long) = parId[id]
    val ordre = touchees.toList().mapNotNull { p(it) }
    ordre.forEach { t ->
        if (t.pere == t.id) t.pere = 0L
        if (t.mere == t.id) t.mere = 0L
        if (t.conjoint == t.id) t.conjoint = 0L
        t.conjointsSupp.removeAll { it == t.id }
        t.enfants.removeAll { it == t.id }
        if (t.pere != 0L && p(t.pere) == null) t.pere = 0L
        if (t.mere != 0L && p(t.mere) == null) t.mere = 0L
    }
    // Cycles poses par la fusion : le lien ajoute qui ferme la boucle est retire.
    liensAjoutes.forEach { (idEnf, champ) ->
        val e = p(idEnf) ?: return@forEach
        val debut = if (champ == "pere") e.pere else e.mere
        if (debut == 0L) return@forEach
        val vus = mutableSetOf<Long>()
        val pile = ArrayDeque<Long>(); pile.addLast(debut)
        var cycle = false
        while (pile.isNotEmpty() && vus.size < 5000) {
            val x = pile.removeLast()
            if (x == idEnf) { cycle = true; break }
            if (!vus.add(x)) continue
            p(x)?.let { if (it.pere != 0L) pile.addLast(it.pere); if (it.mere != 0L) pile.addLast(it.mere) }
        }
        if (cycle) {
            msgs.add("Lien de filiation refus\u00E9 (il cr\u00E9erait une boucle) : " + e.titre().trim() + ".")
            if (champ == "pere") e.pere = 0L else e.mere = 0L
        }
    }
    // Reciprocite parent -> enfant : chaque parent declare l'enfant.
    ordre.forEach { t ->
        listOf(t.pere, t.mere).filter { it != 0L }.forEach { idParent ->
            val par = p(idParent) ?: return@forEach
            if (!par.enfants.contains(t.id)) par.enfants.add(t.id)
        }
    }
    // Reciprocite enfant -> parent : un enfant liste sous un parent doit avoir ce parent ; sinon lien retenu seulement si la
    // place est libre et le sexe connu ; jamais d'enfant sous deux familles incompatibles.
    ordre.forEach { t ->
        t.enfants.toList().forEach { idEnf ->
            val e = p(idEnf)
            if (e == null) { t.enfants.remove(idEnf); return@forEach }
            if (e.pere == t.id || e.mere == t.id) return@forEach
            val sexe = t.sexe.trim().uppercase()
            val inc = incoherenceParente(t, e.dateNaissance)
            when {
                inc != null -> { t.enfants.remove(idEnf); msgs.add("Enfant non rattach\u00E9 : " + e.titre().trim() + " \u00E0 " + t.titre().trim() + " (" + inc + ")") }
                sexe == "F" && e.mere == 0L -> e.mere = t.id
                sexe == "M" && e.pere == 0L -> e.pere = t.id
                else -> {
                    t.enfants.remove(idEnf)
                    msgs.add("Enfant non rattach\u00E9 : " + e.titre().trim() + " est d\u00E9j\u00E0 rattach\u00E9 \u00E0 d'autres parents (ou sexe de " + t.titre().trim() + " inconnu) ; lien avec " + t.titre().trim() + " non retenu.")
                }
            }
        }
    }
    // Reciprocite des conjoints.
    ordre.forEach { t ->
        t.tousConjoints().forEach { idC ->
            val c = p(idC)
            if (c == null) { if (t.conjoint == idC) t.conjoint = 0L; t.conjointsSupp.remove(idC); return@forEach }
            if (!c.tousConjoints().contains(t.id)) {
                if (c.conjoint == 0L) c.conjoint = t.id else c.conjointsSupp.add(t.id)
            }
        }
    }
    IndexPersonnes.invalider()
    return msgs
}

// v0.115 : choix du de cujus apres un REMPLACEMENT de base (logique extraite
// de MainActivity.remplacerBase, comportement identique) : la personne au plus
// petit numero Sosa numerique du fichier, sinon la premiere de la liste.
fun choisirDeCujusApresImport(personnes: List<Personne>): Personne? {
    val avecSosa = personnes.filter { it.sosa.trim().toLongOrNull() != null }
    return avecSosa.minByOrNull { it.sosa.trim().toLong() } ?: personnes.firstOrNull()
}
