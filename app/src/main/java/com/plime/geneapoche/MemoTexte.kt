package com.plime.geneapoche

import java.util.concurrent.ConcurrentHashMap

// v0.161 : MEMOIRE des fonctions pures chaine -> resultat (dates, accents).
// Ces fonctions sont appelees des milliers de fois par image pendant l'affichage
// des listes (chacune cree des Matcher, couteux sur Android) : un meme texte n'est
// analyse qu'une fois. Resultat strictement identique (fonctions pures) ; la memoire
// est bornee (videe au-dela de MAX entrees).
class MemoTexte<V : Any>(private val max: Int = 20000) {
    private val table = ConcurrentHashMap<String, Any>()
    private val absent = Any()

    @Suppress("UNCHECKED_CAST")
    fun lire(cle: String, calcul: (String) -> V?): V? {
        if (cle.length > 200) return calcul(cle) // textes longs : pas de memoire
        val v = table[cle]
        if (v != null) return if (v === absent) null else v as V
        val r = calcul(cle)
        if (table.size >= max) table.clear()
        table[cle] = r ?: absent
        return r
    }
}
