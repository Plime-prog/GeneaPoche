package com.plime.geneapoche

// ================================================================ v0.159 / v0.181
// TACHES : une piste de recherche (Piste) avec un statut et une priorite, plus une note.
// v0.181 : echeance et duree estimee supprimees (les champs restent lisibles dans les anciens
// fichiers mais ne sont plus ni affiches ni utilises). Logique PURE, testee en JVM.

// v0.209 : « Suspendue » (S) : une recherche supprimee peut etre recreee tant que la donnee manque ; suspendue,
// elle reste en place, ne se recree pas et n'est jamais proposee dans les « 5 du jour ».
val StatutsTache = listOf("A" to "À faire", "E" to "En cours", "B" to "En attente", "S" to "Suspendue")
val PrioritesTache = listOf(1 to "Haute", 2 to "Normale", 3 to "Basse")

fun libelleStatut(code: String): String = StatutsTache.firstOrNull { it.first == code }?.second ?: "À faire"

// Tache OUVERTE : non terminee.
fun tacheOuverte(t: Piste): Boolean = !t.faite

// Terminer une tache : meme marque que les recherches terminees.
fun terminerTache(t: Piste, maintenantMs: Long) {
    t.faite = true
    t.cloture = maintenantMs
}

// Ordre de travail : priorite (haute avant basse), puis numero croissant.
fun ordonnerTaches(taches: List<Piste>, personnes: List<Personne>): List<Piste> =
    taches.sortedWith { a, b ->
        if (a.priorite != b.priorite) return@sortedWith a.priorite - b.priorite
        comparerNumeros(numeroDePiste(a, personnes), numeroDePiste(b, personnes))
    }

// Filtres de la liste : statut (0 tous, 1 a faire, 2 en cours, 3 en attente) ET
// priorite (0 toutes, 1 haute, 2 normale, 3 basse). Seules les taches ouvertes comptent.
fun filtrerTaches(taches: List<Piste>, statut: Int, priorite: Int = 0): List<Piste> =
    taches.filter { tacheOuverte(it) }.filter {
        when (statut) {
            1 -> it.statut == "A"
            2 -> it.statut == "E"
            3 -> it.statut == "B"
            else -> true
        } && (priorite == 0 || it.priorite == priorite)
    }

// ---------------------------------------------------------------- priorites par defaut (v0.181)

// Cles de recherche qui portent sur un ACTE non enregistre.
fun cleActeNonEnregistre(cle: String): Boolean = cle.endsWith("_acte") || cle.endsWith("_enreg") || cle == "actes_enreg"

// Priorite attribuee a la CREATION d'une recherche : HAUTE (1) pour tout acte non enregistre
// et pour toute recherche concernant un Sosa, quelle que soit l'information cherchee ;
// NORMALE (2) sinon. Le choix de l'utilisateur n'est jamais ecrase ensuite.
// v0.209 : priorite selon le rang de la personne : haute pour les Sosa, normale pour les lateraux
// (numero d'Aboville sans Sosa), basse pour les autres.
fun prioriteSelonRang(p: Personne?): Int = when {
    p == null -> 3
    estSosa(p) -> 1
    p.numeroBrut().isNotEmpty() -> 2
    else -> 3
}

fun prioriteParDefaut(p: Personne?, cle: String): Int = prioriteSelonClassement(p, cle)

// Bascule UNIQUE (v0.209) de toutes les recherches ouvertes sur la priorite selon le rang. Renvoie le nombre de changements.
fun appliquerPrioritesSelonRang(pistes: List<Piste>, personnes: List<Personne>): Int {
    var n = 0
    val parId = personnes.associateBy { it.id }
    pistes.forEach { ps ->
        if (ps.faite) return@forEach
        val cible = prioriteSelonRang(parId[ps.personneId])
        if (ps.priorite != cible) { ps.priorite = cible; n++ }
    }
    return n
}

// v0.209 : « 5 du jour » : on ne propose que les recherches des trois premieres generations (G0 a G2 :
// de cujus, parents, grands-parents) tant qu'il en reste ; une generation sans recherche ouverte est
// complete et on monte d'une generation. Sans aucun Sosa, la liste est rendue telle quelle.
// v0.210 : `minimum` = nombre de recherches (hors `exclure`) qu'il faut pouvoir proposer ; tant qu'il n'est pas
// atteint on monte d'une generation (les 4 recherches du jour sont ainsi toujours completees).
fun limiterParGeneration(pistes: List<Piste>, personnes: List<Personne>, depart: Int = 2, minimum: Int = 1, exclure: Set<Long> = emptySet()): List<Piste> {
    val parId = personnes.associateBy { it.id }
    val avecGen = pistes.mapNotNull { ps -> generationDe(parId[ps.personneId])?.let { ps to it } }
    if (avecGen.isEmpty()) return pistes
    val maxG = avecGen.maxOf { it.second }
    var g = depart
    while (g < maxG && avecGen.count { it.second <= g && it.first.id !in exclure } < maxOf(1, minimum)) g++
    return avecGen.filter { it.second <= g }.map { it.first }
}

// Mise a niveau UNIQUE des recherches deja creees (type « A », encore a la priorite normale,
// jamais modifiees : statut « a faire » et sans note). Renvoie le nombre de recherches changees.
fun appliquerPrioritesParDefaut(pistes: List<Piste>, personnes: List<Personne>): Int {
    var n = 0
    val parId = personnes.associateBy { it.id }
    pistes.forEach { ps ->
        if (ps.faite || ps.type != "A" || ps.priorite != 2 || ps.statut != "A" || ps.enCours.isNotBlank()) return@forEach
        if (prioriteParDefaut(parId[ps.personneId], ps.categorie) == 1) { ps.priorite = 1; n++ }
    }
    return n
}

// ---------------------------------------------------------------- generations (v0.181)

// Generation d'un Sosa (0 = de cujus, 1 = parents...) ; null si la personne n'a pas de numero Sosa.
fun generationDe(p: Personne?): Int? {
    if (p == null) return null
    val s = p.sosa.trim().toLongOrNull() ?: return null
    if (s <= 0L) return null
    return 63 - java.lang.Long.numberOfLeadingZeros(s)
}

// v0.213 : G4 = trisaïeux, G5 = quadrisaïeux ; au-delà, « Ancêtres ».
fun nomAncetres(g: Int): String = when (g) {
    4 -> "Trisaïeux"
    5 -> "Quadrisaïeux"
    else -> "Ancêtres"
}

fun titreGeneration(g: Int): String =
    "G" + g.toString() + " – " + (if (g <= 3) nomGenerationManques(g) else nomAncetres(g))

class GroupeGeneration(val titre: String, val taches: List<Piste>)

// Regroupe des taches (deja ordonnees) comme l'onglet Manques : une section par generation
// d'ancetres (G0 de cujus, G1 parents...), puis « Latéraux » (numero d'Aboville sans Sosa),
// puis « Sans numéro ». Les sections vides n'existent pas.
fun regrouperParGeneration(taches: List<Piste>, personnes: List<Personne>): List<GroupeGeneration> {
    val parId = personnes.associateBy { it.id }
    val parGen = sortedMapOf<Int, MutableList<Piste>>()
    val lateraux = mutableListOf<Piste>()
    val sansNumero = mutableListOf<Piste>()
    taches.forEach { t ->
        val p = parId[t.personneId]
        val g = generationDe(p)
        when {
            g != null -> parGen.getOrPut(g) { mutableListOf() }.add(t)
            p != null && p.numeroBrut().isNotEmpty() -> lateraux.add(t)
            else -> sansNumero.add(t)
        }
    }
    val res = mutableListOf<GroupeGeneration>()
    parGen.forEach { (g, l) -> res.add(GroupeGeneration(titreGeneration(g), l)) }
    if (lateraux.isNotEmpty()) res.add(GroupeGeneration("Latéraux", lateraux))
    if (sansNumero.isNotEmpty()) res.add(GroupeGeneration("Sans numéro", sansNumero))
    return res
}

// ---------------------------------------------------------------- 5 du jour (v0.181)

// Recherches admises dans les « 5 du jour » : ni recherche d'ascendants (« Rechercher son père /
// sa mère »), ni personne sans numero.
fun eligibleCinqDuJour(ps: Piste, personnes: List<Personne>): Boolean = niveauCinqDuJour(ps, personnes) > 0

// v0.248 (refonte « preuves », etape b) : NIVEAU d'une recherche pour les « 5 du jour ».
//  1 = confirmer les 6 indicateurs (dates et lieux de naissance, mariage, deces, y compris la recherche de l'acte)
//      d'un SOSA ;
//  2 = trouver les conjoints, les enfants, le pere et la mere d'un Sosa ;
//  3 = observation Geneanet (conservee, comme avant : personne numerotee non conjointe) ;
//  0 = jamais dans les « 5 du jour » : collateraux (toute personne sans numero Sosa), conjoints, et les recherches
//      accessoires (bapteme, sepulture, militaire, recensements...).
fun niveauCinqDuJour(ps: Piste, personnes: List<Personne>): Int {
    if (ps.faite || ps.statut == "S") return 0
    val p = personneParId(personnes, ps.personneId) ?: return 0
    val c = ps.categorie
    if (c.startsWith("obs:")) return if (p.numeroBrut().isNotEmpty() && !estConjointNumerote(p)) 3 else 0
    if (numeroSosa(p) == null) return 0
    return niveauCategorie(c)
}

// v0.252 : niveau d'une CATEGORIE de recherche (1 = 6 indicateurs et leurs actes, 2 = conjoints, enfants, parents,
// 3 = observation, 0 = accessoire). Le prefixe « tab: » des lignes du tableau de la fiche est ignore
// (avant : ces lignes n'etaient jamais reconnues).
fun niveauCategorie(categorie: String): Int {
    val c = categorie.removePrefix(TableauRecherches.PREFIXE)
    return when {
        c.startsWith("obs:") -> 3
        c.startsWith("naissance") || c.startsWith("mariage") || c.startsWith("deces") ||
            c == "acte_N" || c == "acte_D" || c.startsWith("acte_M") -> 1
        c.startsWith("conjoint") || c.startsWith("enfant") || c == "pere" || c == "mere" -> 2
        else -> 0
    }
}

// v0.252 : PRIORITE par defaut selon le nouveau classement : haute = 6 indicateurs d'un Sosa ; normale = conjoints,
// enfants, parents d'un Sosa (et observations) ; basse = accessoires, collateraux et autres personnes.
fun prioriteSelonClassement(p: Personne?, categorie: String): Int {
    if (p == null || !estSosa(p)) return 3
    return when (niveauCategorie(categorie)) { 1 -> 1; 2, 3 -> 2; else -> 3 }
}

// Bascule UNIQUE (v0.252) : recalcule la priorite des recherches ouvertes encore NON TOUCHEES par l'utilisateur
// (statut « a faire », sans note). Renvoie le nombre de changements.
fun appliquerPrioritesSelonClassement(pistes: List<Piste>, personnes: List<Personne>): Int {
    var n = 0
    val parId = personnes.associateBy { it.id }
    pistes.forEach { ps ->
        if (ps.faite || ps.statut != "A" || ps.enCours.isNotBlank()) return@forEach
        val cible = prioriteSelonClassement(parId[ps.personneId], ps.categorie)
        if (ps.priorite != cible) { ps.priorite = cible; n++ }
    }
    return n
}

// Les recherches de niveau 1 d'abord ; celles de niveau 2 ne viennent qu'en complement quand il y a moins de
// 5 recherches de niveau 1 ; les observations Geneanet sont toujours gardees.
fun restreindreParNiveau(eligibles: List<Piste>, personnes: List<Personne>): List<Piste> {
    val n1 = eligibles.filter { niveauCinqDuJour(it, personnes) == 1 }
    val n2 = eligibles.filter { niveauCinqDuJour(it, personnes) == 2 }
    val obs = eligibles.filter { niveauCinqDuJour(it, personnes) == 3 }
    return (if (n1.size >= 5) n1 else n1 + n2) + obs
}

// ---------------------------------------------------------------- sous-menus de « Toutes » (v0.184)

const val CAT_SOSA = 0
const val CAT_ENFANTS = 1
const val CAT_CONJOINTS = 2
const val CAT_AUTRES = 3

val SousMenusRecherches = listOf(CAT_SOSA to "Sosa", CAT_ENFANTS to "Enfants", CAT_CONJOINTS to "Conjoints", CAT_AUTRES to "Autres")

// v0.186 : Sosa = ascendants numérotés ; Enfants = numéros d'Aboville avec un point (« 1.2 », « 6.1 »),
// sans lettre finale ; Conjoints = numéro terminé par une lettre (« 1.2a ») ; Autres = aucune numérotation.
fun categorieRecherche(p: Personne?): Int {
    if (p == null) return CAT_AUTRES
    val s = p.sosa.trim().toLongOrNull()
    if (s != null && s > 0L) return CAT_SOSA
    val l = p.lateral.trim()
    if (l.isEmpty()) return CAT_AUTRES
    if (l.last().isLetter()) return CAT_CONJOINTS
    return if (l.contains('.')) CAT_ENFANTS else CAT_AUTRES
}

// v0.188 : generation d'un numero d'Aboville (sans lettre finale) : generation Sosa de son premier
// nombre moins le nombre de points. null si le premier nombre n'est pas un entier positif.
fun generationAboville(numero: String): Int? {
    val racine = numero.trim().substringBefore('.').toLongOrNull() ?: return null
    if (racine <= 0L) return null
    return (63 - java.lang.Long.numberOfLeadingZeros(racine)) - profondeurAboville(numero)
}

fun titreGenerationLaterale(g: Int): String = when {
    g == 0 -> "G0 – Génération du de cujus"
    g == 1 -> "G1 – Génération des parents"
    g == 2 -> "G2 – Génération des grands-parents"
    g == 3 -> "G3 – Génération des arrière-grands-parents"
    g == 4 -> "G4 – Génération des trisaïeux"
    g == 5 -> "G5 – Génération des quadrisaïeux"
    g > 5 -> "G" + g.toString() + " – Génération des ancêtres"
    g == -1 -> "G-1 – Génération des enfants du de cujus"
    g == -2 -> "G-2 – Génération des petits-enfants du de cujus"
    else -> "G" + g.toString() + " – Descendants du de cujus"
}

// Profondeur d'un numéro d'Aboville : « 1.2 » = 1 (enfant), « 1.2.3 » = 2 (petit-enfant).
fun profondeurAboville(numero: String): Int = numero.trim().count { it == '.' }

// Regroupe les tâches (déjà ordonnées) d'UN sous-menu : Sosa par génération ; Enfants et Conjoints
// par génération de descendants ; Autres en un seul groupe.
fun sousGroupes(categorie: Int, taches: List<Piste>, personnes: List<Personne>): List<GroupeGeneration> {
    if (taches.isEmpty()) return emptyList()
    val parId = personnes.associateBy { it.id }
    return when (categorie) {
        CAT_SOSA -> regrouperParGeneration(taches, personnes)
        CAT_ENFANTS, CAT_CONJOINTS -> {
            // v0.188 : memes generations « en montant » que les Sosa (G0, G1, G2...), calculees
            // depuis le premier nombre du numero d'Aboville : 2.3 = G0 (frere ou soeur du de cujus),
            // 44.2.3 = G3, 1.2 = G-1 (enfant du de cujus).
            val m = sortedMapOf<Int, MutableList<Piste>>()
            val inconnues = mutableListOf<Piste>()
            taches.forEach { t ->
                val l = parId[t.personneId]?.lateral?.trim().orEmpty().trimEnd { it.isLetter() }
                val g = generationAboville(l)
                if (g == null) inconnues.add(t) else m.getOrPut(g) { mutableListOf() }.add(t)
            }
            val res = m.map { (g, l) -> GroupeGeneration(titreGenerationLaterale(g), l) }.toMutableList()
            if (inconnues.isNotEmpty()) res.add(GroupeGeneration("Autres numéros", inconnues))
            res
        }
        else -> listOf(GroupeGeneration("Sans numéro", taches))
    }
}
