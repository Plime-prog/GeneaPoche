package com.plime.geneapoche

// v0.226 : IMPLEXE et CONSANGUINITE d'une personne (en general le centre de l'arbre).
// Calculs purs, d'apres les seuls liens pere / mere enregistres : rien n'est suppose pour les ancetres inconnus.
//
// Implexe : un ancetre present plusieurs fois dans l'ascendance occupe plusieurs places de l'arbre. Pour chaque
// generation : places connues (un ancetre compte autant de fois qu'il apparait), ancetres distincts, et la
// difference (= places « repetees »). Taux d'implexe global = places repetees / places connues.
//
// Consanguinite : coefficient de Wright F de la personne = coefficient de parente de son pere et de sa mere
// (calcul recursif exact avec memoire, equivalent a la somme sur tous les chemins vers les ancetres communs).
// Exemples : enfant de cousins germains 1/16 (6,25 %) ; enfant de freres et soeurs 1/4 (25 %).

class GenerationImplexe(val generation: Int, val places: Int, val distincts: Int) {
    val repetees: Int get() = places - distincts
}

class AncetreRepete(val personne: Personne, val occurrences: Int)

class RapportImplexe(
    val generations: List<GenerationImplexe>,
    val placesTotal: Int,
    val distinctsTotal: Int,
    val repetes: List<AncetreRepete>,
    val consanguinite: Double?,
    val consanguiniteTronquee: Boolean
) {
    val tauxImplexe: Double get() = if (placesTotal == 0) 0.0 else (placesTotal - distinctsTotal).toDouble() / placesTotal
}

private class BudgetDepasse : RuntimeException()

private class CleParente(val a: Long, val b: Long) {
    override fun equals(other: Any?): Boolean = other is CleParente && other.a == a && other.b == b
    override fun hashCode(): Int = (a * 31 + b).hashCode()
}

class CalculParente(personnes: List<Personne>, private val budgetMax: Int = 3_000_000) {
    private val parId = HashMap<Long, Personne>()
    private val profondeurs = HashMap<Long, Int>()
    private val enCours = HashSet<Long>()
    private val parentes = HashMap<CleParente, Double>()
    private var pas = 0

    init { for (p in personnes) parId[p.id] = p }

    private fun connu(id: Long): Personne? = if (id == 0L) null else parId[id]

    // Longueur du plus long chemin vers un ancetre sans parent connu (garde contre les cycles).
    private fun profondeur(id: Long): Int {
        profondeurs[id]?.let { return it }
        val p = connu(id) ?: return 0
        if (!enCours.add(id)) return 0
        val pe = if (connu(p.pere) != null) profondeur(p.pere) + 1 else 0
        val me = if (connu(p.mere) != null) profondeur(p.mere) + 1 else 0
        enCours.remove(id)
        val d = maxOf(pe, me)
        profondeurs[id] = d
        return d
    }

    // Coefficient de parente de a et b (probabilite que deux genes pris au hasard soient identiques par descendance).
    private fun parente(a: Long, b: Long): Double {
        if (connu(a) == null || connu(b) == null) return 0.0
        if (++pas > budgetMax) throw BudgetDepasse()
        val cle = CleParente(minOf(a, b), maxOf(a, b))
        parentes[cle]?.let { return it }
        val r: Double
        if (a == b) {
            r = 0.5 * (1.0 + consanguinite(a))
        } else {
            val x = if (profondeur(a) >= profondeur(b)) a else b
            val autre = if (x == a) b else a
            val px = connu(x)!!
            r = if (connu(px.pere) == null && connu(px.mere) == null) 0.0
            else 0.5 * (parente(px.pere, autre) + parente(px.mere, autre))
        }
        parentes[cle] = r
        return r
    }

    private fun consanguinite(id: Long): Double {
        val p = connu(id) ?: return 0.0
        if (connu(p.pere) == null || connu(p.mere) == null) return 0.0
        return parente(p.pere, p.mere)
    }

    // null si le calcul depasse le budget (base tres enchevetree ou cycle).
    fun coefficient(id: Long): Double? = try { consanguinite(id) } catch (e: BudgetDepasse) { null }
}

fun coefficientConsanguinite(personnes: List<Personne>, id: Long): Double? = CalculParente(personnes).coefficient(id)

fun analyserImplexe(centre: Personne, personnes: List<Personne>, generations: Int = 12): RapportImplexe {
    val parId = HashMap<Long, Personne>()
    for (p in personnes) parId[p.id] = p
    val gens = ArrayList<GenerationImplexe>()
    val total = HashMap<Long, Int>()
    var courant: Map<Long, Int> = mapOf(centre.id to 1)
    for (g in 1..generations) {
        val suivant = HashMap<Long, Int>()
        for ((id, n) in courant) {
            val p = parId[id] ?: continue
            if (p.pere != 0L && parId.containsKey(p.pere)) suivant[p.pere] = (suivant[p.pere] ?: 0) + n
            if (p.mere != 0L && parId.containsKey(p.mere)) suivant[p.mere] = (suivant[p.mere] ?: 0) + n
        }
        if (suivant.isEmpty()) break
        gens.add(GenerationImplexe(g, suivant.values.sum(), suivant.size))
        for ((id, n) in suivant) total[id] = (total[id] ?: 0) + n
        courant = suivant
    }
    val repetes = total.entries.filter { it.value > 1 && parId.containsKey(it.key) }
        .sortedWith(compareByDescending<Map.Entry<Long, Int>> { it.value }.thenBy { it.key })
        .map { AncetreRepete(parId[it.key]!!, it.value) }
    val placesTotal = gens.sumOf { it.places }
    val calcul = CalculParente(personnes)
    val f = calcul.coefficient(centre.id)
    return RapportImplexe(gens, placesTotal, total.size, repetes, f, f == null)
}

fun pourcentageFrancais(x: Double): String {
    val dixiemes = Math.round(x * 1000.0)
    val entier = dixiemes / 10
    val dec = dixiemes % 10
    return if (dec == 0L) "$entier %" else "$entier,$dec %"
}
