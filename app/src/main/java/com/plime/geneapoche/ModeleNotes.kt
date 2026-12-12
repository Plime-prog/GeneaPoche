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

    // v0.187 : les carnets sont chiffres avec la cle maitre, qui n'existe qu'APRES la saisie du PIN.
    // Ils sont donc charges au deverrouillage (charger) et vides au verrouillage (vider) ; tant qu'ils
    // ne sont pas charges, rien n'est enregistre (sinon un carnet vide ecraserait le fichier).
    private var pret = false

    init {
        if (CARNET_DEFAUT !in carnets) carnets.add(0, CARNET_DEFAUT)
    }

    // Lecture du fichier chiffre (a faire HORS du fil principal) puis application.
    fun lireFichier(): String = if (ctx != null) Stockage.lireCarnets(ctx) else ""

    fun appliquer(json: String) {
        val b = Carnets.depuisJson(json)
        carnets.clear(); carnets.addAll(b.carnets)
        notes.clear(); notes.addAll(b.notes)
        if (CARNET_DEFAUT !in carnets) carnets.add(0, CARNET_DEFAUT)
        pret = true
    }

    fun vider() {
        pret = false
        carnets.clear(); notes.clear()
        carnets.add(CARNET_DEFAUT)
        demande = null
    }

    fun versJson(): String = Carnets.versJson(carnets.toList(), notes.toList())

    private fun sauver() {
        if (ctx != null && pret) Stockage.sauverCarnets(ctx, versJson())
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
