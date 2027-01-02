package com.plime.geneapoche

// v0.253 : MOTEUR UNIQUE de reconnaissance des personnes d'un GEDCOM deja presentes dans la base. Il sert a la fois a la
// comparaison avant import (ComparateurGedcom.kt) et a la fusion (ImportBase.kt) : l'apercu annonce donc exactement ce que
// la fusion fera.
//
// Regles (explicites, jamais implicites) :
//  - une personne n'est reconnue que si elle a un nom ET un prenom exploitables (pas « ? », « inconnu », etc.) ;
//  - noms egaux, prenoms compatibles (memes mots, ou meme premier prenom avec prenoms en plus), sans accents ni casse ;
//  - CONTRADICTION = jamais rapprochee : sexe connu different, annee de naissance connue differente, annee de deces
//    connue differente ;
//  - SURE : meme annee de naissance (toutes deux connues) OU au moins deux concordances parmi : lieu de naissance, annee
//    de deces, lieu de deces, parent de meme nom, conjoint de meme nom, enfant de meme nom ;
//  - un parent de NOM DIFFERENT de chaque cote rend la correspondance INCERTAINE meme a annee de naissance egale ;
//  - INCERTAINE : meme nom, aucune contradiction, mais pas assez de preuves : la personne n'est PAS fusionnee, elle est
//    ajoutee comme nouvelle fiche et signalee « a verifier » ;
//  - une personne de la base ne peut etre rapprochee que d'UNE personne du fichier.
// Limite connue : les variantes d'orthographe au-dela des accents, de la casse et des tirets (Marie/Mary, Martin/Martain)
// ne sont pas reconnues : elles donnent deux fiches, jamais une fusion abusive.

enum class NiveauCorrespondance { SURE, INCERTAINE }

class Correspondance(val base: Personne, val niveau: NiveauCorrespondance, val raisons: List<String>, val concordances: Int)

class Rapprochement(
    // identifiant de la personne du FICHIER -> correspondance retenue
    val sures: Map<Long, Correspondance>,
    val incertaines: Map<Long, Correspondance>
)

private val RX_NON_ALNUM = Regex("[^a-z0-9]+")
private val MOTS_SANS_NOM = setOf("inconnu", "inconnue", "x", "nn", "sn", "sans", "nom", "prenom", "anonyme")

internal fun motsNom(s: String): List<String> =
    sansAccents(s).lowercase().replace(RX_NON_ALNUM, " ").trim().split(" ").filter { it.isNotEmpty() }

internal fun nomsEgaux(a: String, b: String): Boolean = motsNom(a).let { it.isNotEmpty() && it == motsNom(b) }

internal fun prenomsCompatibles(a: String, b: String): Boolean {
    val x = motsNom(a); val y = motsNom(b)
    return x.isNotEmpty() && y.isNotEmpty() && x[0] == y[0] && (x.containsAll(y) || y.containsAll(x))
}

internal fun identiteExploitable(p: Personne): Boolean {
    val n = motsNom(p.nom); val pr = motsNom(p.prenoms)
    if (n.isEmpty() || pr.isEmpty()) return false
    return !n.all { it in MOTS_SANS_NOM } && !pr.all { it in MOTS_SANS_NOM }
}

private fun communeNorm(lieu: String): String = sansAccents(communeDuLieu(lieu.trim())).lowercase().trim()

private fun memeIdentite(a: Personne?, b: Personne?): Boolean =
    a != null && b != null && nomsEgaux(a.nom, b.nom) && prenomsCompatibles(a.prenoms, b.prenoms)

private fun cleCandidat(p: Personne): String = motsNom(p.nom).joinToString(" ") + "|" + (motsNom(p.prenoms).firstOrNull() ?: "")

// Evalue un couple (personne du fichier, personne de la base). null = contradiction ou noms differents.
internal fun evaluerCorrespondance(
    imp: Personne, q: Personne, parIdBase: (Long) -> Personne?, parIdFichier: (Long) -> Personne?
): Correspondance? {
    if (!nomsEgaux(imp.nom, q.nom) || !prenomsCompatibles(imp.prenoms, q.prenoms)) return null
    if (imp.sexe.isNotBlank() && q.sexe.isNotBlank() && imp.sexe.trim().uppercase() != q.sexe.trim().uppercase()) return null
    val nI = anneeDe(imp.dateNaissance); val nB = anneeDe(q.dateNaissance)
    if (nI != null && nB != null && nI != nB) return null
    val dI = anneeDe(imp.dateDeces); val dB = anneeDe(q.dateDeces)
    if (dI != null && dB != null && dI != dB) return null
    val raisons = mutableListOf<String>()
    var concordances = 0
    val anneeNaissance = nI != null && nB != null
    if (anneeNaissance) raisons.add("m\u00EAme ann\u00E9e de naissance (" + nI + ")")
    fun lieuxEgaux(a: String, b: String) = a.isNotBlank() && b.isNotBlank() && communeNorm(a) == communeNorm(b)
    if (lieuxEgaux(imp.lieuNaissance, q.lieuNaissance)) { concordances++; raisons.add("m\u00EAme lieu de naissance") }
    if (dI != null && dB != null) { concordances++; raisons.add("m\u00EAme ann\u00E9e de d\u00E9c\u00E8s") }
    if (lieuxEgaux(imp.lieuDeces, q.lieuDeces)) { concordances++; raisons.add("m\u00EAme lieu de d\u00E9c\u00E8s") }
    var contradictionFamille = false
    fun parents(idI: Long, idB: Long, qui: String) {
        val a = parIdFichier(idI); val b = parIdBase(idB)
        if (a == null || b == null) return
        if (memeIdentite(a, b)) { concordances++; raisons.add("m\u00EAme " + qui) } else { contradictionFamille = true; raisons.add(qui + " de nom diff\u00E9rent") }
    }
    parents(imp.pere, q.pere, "p\u00E8re")
    parents(imp.mere, q.mere, "m\u00E8re")
    val conjointsFichier = imp.tousConjoints().mapNotNull(parIdFichier)
    val conjointsBase = q.tousConjoints().mapNotNull(parIdBase)
    if (conjointsFichier.any { a -> conjointsBase.any { b -> memeIdentite(a, b) } }) { concordances++; raisons.add("m\u00EAme conjoint") }
    val enfantsFichier = imp.enfants.mapNotNull(parIdFichier)
    val enfantsBase = q.enfants.mapNotNull(parIdBase)
    if (enfantsFichier.any { a -> enfantsBase.any { b -> memeIdentite(a, b) } }) { concordances++; raisons.add("m\u00EAme enfant") }
    val sure = !contradictionFamille && (anneeNaissance || concordances >= 2)
    if (!sure && !contradictionFamille && raisons.isEmpty()) raisons.add("m\u00EAme nom et pr\u00E9nom, aucune autre preuve")
    return Correspondance(q, if (sure) NiveauCorrespondance.SURE else NiveauCorrespondance.INCERTAINE, raisons, concordances + (if (anneeNaissance) 3 else 0))
}

fun rapprocher(personnes: List<Personne>, importees: List<Personne>): Rapprochement {
    val parCle = HashMap<String, MutableList<Personne>>()
    for (q in personnes) if (identiteExploitable(q)) parCle.getOrPut(cleCandidat(q)) { mutableListOf() }.add(q)
    val baseParId = personnes.associateBy { it.id }
    val fichierParId = importees.associateBy { it.id }
    val meilleures = LinkedHashMap<Long, Correspondance>()
    for (imp in importees) {
        if (!identiteExploitable(imp)) continue
        val candidats = parCle[cleCandidat(imp)] ?: continue
        val evals = candidats.mapNotNull { evaluerCorrespondance(imp, it, { id -> baseParId[id] }, { id -> fichierParId[id] }) }
        val best = evals.sortedWith(compareBy<Correspondance> { it.niveau.ordinal }.thenByDescending { it.concordances }).firstOrNull()
        if (best != null) meilleures[imp.id] = best
    }
    val sures = LinkedHashMap<Long, Correspondance>()
    val incertaines = LinkedHashMap<Long, Correspondance>()
    val prises = HashSet<Long>()
    // Les correspondances SURES les mieux prouvees sont attribuees d'abord ; une personne de la base ne sert qu'une fois.
    meilleures.entries.filter { it.value.niveau == NiveauCorrespondance.SURE }
        .sortedByDescending { it.value.concordances }
        .forEach { (idImp, c) ->
            if (prises.add(c.base.id)) sures[idImp] = c
            else incertaines[idImp] = Correspondance(c.base, NiveauCorrespondance.INCERTAINE, c.raisons + "d\u00E9j\u00E0 rapproch\u00E9e d'une autre fiche du fichier", c.concordances)
        }
    meilleures.entries.filter { it.value.niveau == NiveauCorrespondance.INCERTAINE }.forEach { (idImp, c) -> incertaines[idImp] = c }
    return Rapprochement(sures, incertaines)
}
