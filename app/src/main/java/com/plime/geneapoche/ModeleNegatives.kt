package com.plime.geneapoche

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.staticCompositionLocalOf

// v0.199 : etat observable du registre des recherches negatives (voir RegistreNegatif.kt). Comme les
// carnets, le fichier est chiffre avec la cle maitre : charge au deverrouillage, vide au verrouillage,
// et rien n'est ecrit tant qu'il n'est pas charge.
class ModeleNegatives(private val ctx: Context?) {
    val liste = mutableStateListOf<RechercheNegative>()
    private var pret = false

    // Appele apres tout changement : l'application resynchronise le journal (recherches reproposees ou retirees).
    var surChangement: (() -> Unit)? = null

    fun lireFichier(): String = if (ctx != null) Stockage.lireNegatives(ctx) else ""

    fun appliquer(json: String) {
        liste.clear(); liste.addAll(RegistreNegatif.depuisJson(json))
        pret = true
    }

    fun vider() { pret = false; liste.clear() }

    fun versJson(): String = RegistreNegatif.versJson(liste.toList())

    private fun sauver() {
        if (ctx != null && pret) Stockage.sauverNegatives(ctx, versJson())
        surChangement?.invoke()
    }

    // Renvoie un message d'erreur, ou null si l'entree est enregistree.
    fun ajouter(commune: String, debut: String, fin: String, type: String, registre: String, personneId: Long, note: String): String? {
        val e = RegistreNegatif.valider(commune, debut, fin, type)
        if (e != null) return e
        val id = (liste.maxOfOrNull { it.id } ?: 0L) + 1L
        liste.add(RechercheNegative(id, System.currentTimeMillis(), commune.trim(), debut.trim(), fin.trim(), type, registre.trim(), personneId, note.trim()))
        sauver()
        return null
    }

    fun supprimer(id: Long) {
        if (liste.removeAll { it.id == id }) sauver()
    }

    fun fusionnerDepuis(json: String?) {
        if (json.isNullOrBlank()) return
        val f = RegistreNegatif.fusionner(liste.toList(), RegistreNegatif.depuisJson(json))
        liste.clear(); liste.addAll(f)
        sauver()
    }
}

val LocalModeleNegatives = staticCompositionLocalOf<ModeleNegatives?> { null }
