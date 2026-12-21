package com.plime.geneapoche

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.staticCompositionLocalOf

// v0.199 : etat observable du registre des recherches negatives (voir RegistreNegatif.kt). Comme les
// carnets, le fichier est chiffre avec la cle maitre : charge au deverrouillage, vide au verrouillage,
// et rien n'est ecrit tant qu'il n'est pas charge.
class ModeleNegatives(private val ctx: Context?) {
    val liste = mutableStateListOf<RechercheNegative>()
    // v0.205 : liens des archives departementales (code du departement -> lien, simple texte).
    val archives = mutableStateMapOf<String, String>()
    // v0.206 : conversions d'anciennes communes saisies par l'utilisateur (avec leur source).
    val anciennes = mutableStateListOf<ConversionCommune>()
    // v0.207 : suivi local des ouvertures et modifications de fiches (fonction anti-routine du Journal).
    // v0.209 : blocs libres du menu Journal > En cours.
    val blocsEnCours = mutableStateListOf<BlocEnCours>()
    private var suivi: SuiviActivite? = null
    val activite: SuiviActivite get() = suivi ?: SuiviActivite.VIDE
    private var derniereEcritureActivite = 0L
    private var pret = false

    // Appele apres tout changement : l'application resynchronise le journal (recherches reproposees ou retirees).
    var surChangement: (() -> Unit)? = null

    fun lireFichier(): String = if (ctx != null) Stockage.lireNegatives(ctx) else ""

    fun appliquer(json: String) {
        liste.clear(); liste.addAll(RegistreNegatif.depuisJson(json))
        archives.clear(); archives.putAll(RegistreNegatif.archivesDepuisJson(json))
        anciennes.clear(); anciennes.addAll(RegistreNegatif.anciennesDepuisJson(json))
        blocsEnCours.clear(); blocsEnCours.addAll(RegistreNegatif.blocsDepuisJson(json))
        if (SUIVI_ACTIVITE_ACTIF) suivi = RegistreNegatif.activiteDepuisJson(json)
        pret = true
    }

    fun vider() { pret = false; liste.clear(); archives.clear(); anciennes.clear(); blocsEnCours.clear(); suivi = null }

    fun versJson(): String = RegistreNegatif.versJson(liste.toList(), archives.toMap(), anciennes.toList(), if (SUIVI_ACTIVITE_ACTIF) activite else SuiviActivite.VIDE, blocsEnCours.toList())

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

    // Enregistre (ou efface si vide) le lien d'un departement ; ne touche pas au journal.
    fun definirArchive(code: String, lien: String) {
        if (lien.isBlank()) archives.remove(code) else archives[code] = lien.trim()
        if (ctx != null && pret) Stockage.sauverNegatives(ctx, versJson())
    }

    // Ajoute une conversion (message d'erreur si incomplete) ; la suppression se fait par nom + code.
    fun ajouterConversion(c: ConversionCommune): String? {
        val e = AnciennesCommunes.valider(c.ancien, c.code, c.source)
        if (e != null) return e
        anciennes.removeAll { nn(it.ancien) == nn(c.ancien) && it.code == c.code }
        anciennes.add(c)
        if (ctx != null && pret) Stockage.sauverNegatives(ctx, versJson())
        return null
    }

    fun supprimerConversion(c: ConversionCommune) {
        if (anciennes.remove(c) && ctx != null && pret) Stockage.sauverNegatives(ctx, versJson())
    }

    // Note une ouverture (consultation = true) ou une modification de fiche ; ecriture au plus toutes les 20 s.
    fun noterActivite(id: Long, consultation: Boolean, maintenant: Long = System.currentTimeMillis()) {
        if (!SUIVI_ACTIVITE_ACTIF || id == 0L || !pret) return
        suivi = activite.avec(id, maintenant, consultation)
        if (ctx != null && maintenant - derniereEcritureActivite > 20_000L) {
            derniereEcritureActivite = maintenant
            Stockage.sauverNegatives(ctx, versJson())
        }
    }

    // Cree ou remplace un bloc libre (meme identifiant) et enregistre.
    fun definirBloc(b: BlocEnCours) {
        val i = blocsEnCours.indexOfFirst { it.id == b.id }
        if (i >= 0) blocsEnCours[i] = b else blocsEnCours.add(b)
        sauver()
    }

    fun supprimerBloc(id: Long) {
        if (blocsEnCours.removeAll { it.id == id }) sauver()
    }

    fun supprimer(id: Long) {
        if (liste.removeAll { it.id == id }) sauver()
    }

    fun fusionnerDepuis(json: String?) {
        if (json.isNullOrBlank()) return
        val f = RegistreNegatif.fusionner(liste.toList(), RegistreNegatif.depuisJson(json))
        liste.clear(); liste.addAll(f)
        val a = RegistreNegatif.fusionnerArchives(archives.toMap(), RegistreNegatif.archivesDepuisJson(json))
        archives.clear(); archives.putAll(a)
        val ac = AnciennesCommunes.fusionner(anciennes.toList(), RegistreNegatif.anciennesDepuisJson(json))
        anciennes.clear(); anciennes.addAll(ac)
        val bf = BlocsEnCours.fusionner(blocsEnCours.toList(), RegistreNegatif.blocsDepuisJson(json))
        blocsEnCours.clear(); blocsEnCours.addAll(bf)
        if (SUIVI_ACTIVITE_ACTIF) suivi = activite.fusionner(RegistreNegatif.activiteDepuisJson(json))
        sauver()
    }
}

val LocalModeleNegatives = staticCompositionLocalOf<ModeleNegatives?> { null }
