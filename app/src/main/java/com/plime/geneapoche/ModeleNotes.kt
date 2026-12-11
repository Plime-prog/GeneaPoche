package com.plime.geneapoche

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf

// v0.185 : etat des carnets de notes, partage par TOUTE l'application (Journal > Notes, fiche,
// recherche) : une modification est visible partout aussitot (listes d'etat Compose) et enregistree
// (fichier chiffre) a chaque changement.
class ModeleNotes(private val ctx: Context?) {
    val carnets = mutableStateListOf<String>()
    val notes = mutableStateListOf<Note>()

    // Note a ouvrir dans le menu Notes (demandee depuis une fiche ou une recherche) :
    // « N:<id> » (note de carnet), « F:<id> » (note de fiche), « R:<id> » (note de recherche), « J » (notes libres).
    var demande by mutableStateOf<String?>(null)

    init {
        if (ctx != null) {
            val b = Carnets.depuisJson(Stockage.lireCarnets(ctx))
            carnets.addAll(b.carnets)
            notes.addAll(b.notes)
        }
        if (CARNET_DEFAUT !in carnets) carnets.add(0, CARNET_DEFAUT)
    }

    fun versJson(): String = Carnets.versJson(carnets.toList(), notes.toList())

    private fun sauver() {
        if (ctx != null) Stockage.sauverCarnets(ctx, versJson())
    }

    fun creer(carnet: String = CARNET_DEFAUT, liens: List<LienNote> = emptyList()): Note {
        val maintenant = System.currentTimeMillis()
        val n = Note(
            id = Carnets.nouvelId(notes, maintenant),
            carnet = carnet.ifBlank { CARNET_DEFAUT },
            liens = liens, creation = maintenant, modification = maintenant
        )
        notes.add(n)
        sauver()
        return n
    }

    fun modifier(id: Long, f: (Note) -> Note) {
        val i = notes.indexOfFirst { it.id == id }
        if (i < 0) return
        val nouvelle = f(notes[i])
        if (nouvelle == notes[i]) return
        notes[i] = nouvelle.copy(modification = System.currentTimeMillis())
        sauver()
    }

    fun supprimer(id: Long) {
        if (notes.removeAll { it.id == id }) sauver()
    }

    fun ajouterCarnet(nom: String): Boolean {
        val n = nom.trim()
        if (n.isEmpty() || carnets.any { it.equals(n, ignoreCase = true) }) return false
        carnets.add(n)
        sauver()
        return true
    }

    fun renommerCarnet(ancien: String, nouveau: String): Boolean {
        val n = nouveau.trim()
        if (ancien == CARNET_DEFAUT || n.isEmpty() || carnets.any { it.equals(n, ignoreCase = true) }) return false
        val i = carnets.indexOf(ancien)
        if (i < 0) return false
        carnets[i] = n
        for (k in notes.indices) if (notes[k].carnet == ancien) notes[k] = notes[k].copy(carnet = n)
        sauver()
        return true
    }

    // Les notes d'un carnet supprime passent dans « Général » : aucune note n'est perdue.
    fun supprimerCarnet(nom: String) {
        if (nom == CARNET_DEFAUT || !carnets.remove(nom)) return
        for (k in notes.indices) if (notes[k].carnet == nom) notes[k] = notes[k].copy(carnet = CARNET_DEFAUT)
        sauver()
    }

    // Restauration d'une sauvegarde : fusion sans rien perdre.
    fun fusionnerDepuis(json: String?) {
        if (json.isNullOrBlank()) return
        val f = Carnets.fusionner(carnets.toList(), notes.toList(), Carnets.depuisJson(json))
        carnets.clear(); carnets.addAll(f.carnets)
        notes.clear(); notes.addAll(f.notes)
        if (CARNET_DEFAUT !in carnets) carnets.add(0, CARNET_DEFAUT)
        sauver()
    }
}

val LocalModeleNotes = staticCompositionLocalOf<ModeleNotes?> { null }

// Ouvre une note dans le menu Notes (cle : voir ModeleNotes.demande).
val LocalOuvrirNote = staticCompositionLocalOf<(String) -> Unit> { {} }
