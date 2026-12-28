package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import androidx.compose.runtime.produceState
import androidx.compose.runtime.key
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------- Journal de recherches
// EXHAUSTIVITE : toute information manquante (gris\u00E9e dans les fiches) est
// une recherche \u00E0 faire. D\u00E8s qu'une donn\u00E9e est saisie ou qu'une image est
// ajout\u00E9e, la recherche est archiv\u00E9e automatiquement (horodat\u00E9e).
// But : tous les actes N/M/D au minimum pour chacun, avec tous les enfants.

// Une recherche a faire, deduite d'une information manquante d'une personne.
data class Suggestion(
    val cle: String,        // cle technique (stockee dans la piste)
    val titre: String,      // texte complet affichable
    val type: String,       // code evenement : N B M D S P(pere) ME(mere) C(conjoint) A(autre)
    val lieu: String = "",
    val dept: String = "",
    val debut: String = "", // debut de la plage d'annees ciblee
    val fin: String = ""
)

// G2-03 : une SEULE fonction d'annee pour tout le code : anneeDe
// (Fiches.kt), qui gere les dates gregoriennes ET republicaines.
// Annee en cours (regle des 75 ans et des 100 ans, a la date du jour).
fun anneeCourante(): Int = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)

// La notion de deces ou de sepulture ne s'affiche (fiche, frise, boutons,
// journal, arbre) que si la personne peut avoir PLUS de 100 ans a la date du
// jour, ou si son deces est deja connu (date, lieu ou acte rattache).
fun decesAffichable(p: Personne): Boolean {
    if (p.dateDeces.isNotBlank() || p.heureDeces.isNotBlank() || p.lieuDeces.isNotBlank()) return true
    if (p.dateSepulture.isNotBlank() || p.heureSepulture.isNotBlank() || p.lieuSepulture.isNotBlank()) return true
    if (p.enregistreDe("D") || p.enregistreDe("S")) return true
    val n = anneeDe(p.dateNaissance) ?: return true
    return anneeCourante() - n >= 100
}

// Section d'etat (vert/rouge) correspondant a un type d'evenement.
fun sectionDe(type: String): String = when (type) {
    "N" -> "naissance"
    "B" -> "bapteme"
    "M" -> "mariage"
    "S" -> "sepulture"
    else -> "deces"
}

// Libelle d'une section pour une recherche du journal.
fun libelleSection(s: String): String = when (s) {
    "identite" -> "l'identit\u00E9 de"
    "naissance" -> "l'acte de naissance de"
    "bapteme" -> "l'acte de bapt\u00EAme de"
    "mariage" -> "l'acte de mariage de"
    "sepulture" -> "l'acte de s\u00E9pulture de"
    else -> "l'acte de d\u00E9c\u00E8s de"
}

// Annee visee par une recherche : fin de la plage estimee, sinon debut.
// Sert a appliquer la regle des 75 ans et a trier les recherches.
fun anneeCiblePiste(piste: Piste): Int? {
    return piste.fin.toIntOrNull() ?: piste.debut.toIntOrNull()
}

fun titreCourt(p: Personne): String {
    val t = p.titre().trim()
    return if (t.isEmpty()) "(sans nom)" else t
}

// ---------------------------------------------------------------- Alertes du jour
// G\u00E9n\u00E9aPoche 12 (12.3) : alertes locales. Un \u00E9v\u00E9nement (naissance,
// mariage, d\u00E9c\u00E8s) dont le JOUR et le MOIS tombent \u00E0 la date du jour,
// quelle que soit l'ann\u00E9e (anniversaire). Les dates r\u00E9publicaines sont
// converties pour retrouver le jour et le mois gr\u00E9goriens.
// Jour et mois d'une date "jj/mm/aaaa" (ou r\u00E9publicaine convertie) ;
// null si la date ne permet pas de conna\u00EEtre le jour et le mois.
fun jourMoisDe(date: String): Pair<Int, Int>? {
    val d = date.trim()
    if (d.isEmpty()) return null
    val regex = RXJ_JMA
    val m = regex.find(d)
    if (m != null) return Pair(m.groupValues[1].toInt(), m.groupValues[2].toInt())
    val g = repubAGregorien(d) ?: return null
    val mg = regex.find(g) ?: return null
    return Pair(mg.groupValues[1].toInt(), mg.groupValues[2].toInt())
}

data class AlerteJour(val personneId: Long, val texte: String)

// Alertes du jour : naissances, mariages et d\u00E9c\u00E8s tombant un jour comme
// aujourd'hui. R\u00E8gles de la fiche respect\u00E9es : vivant de moins de 30 ans =
// naissance seule ; d\u00E9c\u00E9d\u00E9 avant 25 ans = pas de mariage ; d\u00E9c\u00E8s
// signal\u00E9 seulement s'il est affichable (r\u00E8gle des 100 ans).
fun alertesDuJour(personnes: List<Personne>): List<AlerteJour> {
    val aujourdhui = java.time.LocalDate.now()
    val res = mutableListOf<AlerteJour>()
    for (p in personnes) {
        val jeunesse = vivantMoinsDe30(p) || decedeAvant25(p)
        fun ajoute(date: String, libelle: String) {
            val jm = jourMoisDe(date) ?: return
            if (jm.first != aujourdhui.dayOfMonth || jm.second != aujourdhui.monthValue) return
            val ans = anneeDe(date)?.let { aujourdhui.year - it }
            val suite = if (ans != null && ans > 0) " (il y a " + ans.toString() + " an(s))" else ""
            res.add(AlerteJour(p.id, libelle + " de " + titreCourt(p) + suite))
        }
        ajoute(p.dateNaissance, "N.")
        if (!jeunesse) ajoute(p.dateMariage, "Mariage")
        if (decesAffichable(p)) ajoute(p.dateDeces, "D\u00E9c\u00E8s")
    }
    return res
}

// ---------------------------------------------------------------- Anomalies

// Incoherence detectee entre les dates d'une personne (comparaisons d'annees).
data class Anomalie(val texte: String, val personneId: Long)

fun anomaliesPour(personnes: List<Personne>): List<Anomalie> {
    val l = mutableListOf<Anomalie>()
    fun nom(id: Long): String = personnes.firstOrNull { it.id == id }?.titre()?.trim() ?: "?"
    personnes.forEach { p ->
        val n = anneeDe(p.dateNaissance)
        val d = anneeDe(p.dateDeces)
        val m = anneeDe(p.dateMariage)
        val t = p.titre().trim().ifEmpty { "(sans nom)" }
        if (n != null && d != null && d < n) {
            l.add(Anomalie(t + " : d\u00E9c\u00E8s (" + d + ") avant la naissance (" + n + ").", p.id))
        }
        if (n != null && m != null && m < n) {
            l.add(Anomalie(t + " : mariage (" + m + ") avant la naissance (" + n + ").", p.id))
        }
        // G\u00E9n\u00E9aPoche 10 : la s\u00E9pulture est APR\u00C8S le d\u00E9c\u00E8s.
        val s = anneeDe(p.dateSepulture)
        if (d != null && s != null && s < d) {
            l.add(Anomalie(t + " : s\u00E9pulture (" + s + ") avant le d\u00E9c\u00E8s (" + d + ").", p.id))
        }
        if (n != null && d != null && d - n > 110) {
            l.add(Anomalie(t + " : " + (d - n) + " ans au d\u00E9c\u00E8s, \u00E0 v\u00E9rifier.", p.id))
        }
        if (n != null) {
            val pere = personnes.firstOrNull { it.id == p.pere }
            val mere = personnes.firstOrNull { it.id == p.mere }
            val np = pere?.let { anneeDe(it.dateNaissance) }
            val dp = pere?.let { anneeDe(it.dateDeces) }
            val nm = mere?.let { anneeDe(it.dateNaissance) }
            val dmm = mere?.let { anneeDe(it.dateDeces) }
            if (np != null && n - np > 80) {
                l.add(Anomalie(t + " : p\u00E8re \u00E2g\u00E9 de " + (n - np) + " ans \u00E0 la naissance.", p.id))
            }
            if (dp != null && dp < n) {
                l.add(Anomalie(t + " : p\u00E8re " + nom(p.pere) + " d\u00E9c\u00E9d\u00E9 (" + dp + ") avant la naissance de l'enfant (" + n + ").", p.id))
            }
            if (nm != null && n >= nm && n - nm < 13) {
                l.add(Anomalie(t + " : m\u00E8re \u00E2g\u00E9e de " + (n - nm) + " ans \u00E0 la naissance, \u00E0 v\u00E9rifier.", p.id))
            }
            // G\u00E9n\u00E9aPoche 10 : un enfant ne na\u00EEt JAMAIS avant ses parents.
            if (np != null && n < np) {
                l.add(Anomalie(t + " : n\u00E9(e) en " + n + ", AVANT son p\u00E8re (" + np + ").", p.id))
            }
            if (nm != null && n < nm) {
                l.add(Anomalie(t + " : n\u00E9(e) en " + n + ", AVANT sa m\u00E8re (" + nm + ").", p.id))
            }
            if (nm != null && n - nm > 55) {
                l.add(Anomalie(t + " : m\u00E8re \u00E2g\u00E9e de " + (n - nm) + " ans \u00E0 la naissance, \u00E0 v\u00E9rifier.", p.id))
            }
            if (dmm != null && dmm < n) {
                l.add(Anomalie(t + " : m\u00E8re " + nom(p.mere) + " d\u00E9c\u00E9d\u00E9e (" + dmm + ") avant la naissance de l'enfant (" + n + ").", p.id))
            }
        }
        if (m != null) {
            p.tousConjoints().forEach { co ->
                val c = personnes.firstOrNull { it.id == co }
                val nc = c?.let { anneeDe(it.dateNaissance) }
                if (nc != null && m < nc) {
                    l.add(Anomalie(t + " : conjoint " + nom(co) + " n\u00E9 en " + nc + ", mariage en " + m + " avant sa naissance.", p.id))
                }
            }
        }
    }
    return l
}

// ---------------------------------------------------------------- Diagnostic de l'arbre
// G\u00E9n\u00E9aPoche 11 (11.2) : doublons, branches isol\u00E9es, identit\u00E9s \u00E0 certifier.

// Doublon possible : m\u00EAme nom ET m\u00EAmes pr\u00E9noms (normalis\u00E9s), fusion guid\u00E9e
// propos\u00E9e dans le journal.
data class Doublon(val idA: Long, val idB: Long, val nom: String)

// Cle stable d'une paire de doublons (ids tries), pour "garder les deux".
fun cleDoublon(idA: Long, idB: Long): String =
    minOf(idA, idB).toString() + "-" + maxOf(idA, idB).toString()

// v0.88 : comparaison insensible aux accents, a la casse et a la ponctuation.
private fun cleHomonyme(s: String): String =
    sansAccents(s).lowercase().replace(RX13, " ").trim()

// v0.200 : deux fiches ont la meme naissance : dates identiques, ou meme annee si l'une est incomplete.
fun memeNaissance(a: Personne, b: Personne): Boolean {
    val da = a.dateNaissance.trim(); val db = b.dateNaissance.trim()
    if (da.isEmpty() || db.isEmpty()) return false
    if (da == db) return true
    val ya = anneeDe(da); val yb = anneeDe(db)
    return ya != null && ya == yb && (!dateComplete(da) || !dateComplete(db))
}

fun doublonsPotentiels(personnes: List<Personne>, gardes: Set<String> = emptySet()): List<Doublon> {
    val l = mutableListOf<Doublon>()
    // v0.99 : plus de comparaison de toutes les paires O(n^2). Les personnes
    // sont groupees par cle de nom UNE FOIS (O(n)), puis seules les personnes
    // de MEME cle de nom sont comparees entre elles (groupes en pratique
    // minuscules) : le pire cas reste borne par la taille des groupes.
    val parNom = LinkedHashMap<String, MutableList<Pair<Personne, String>>>()
    personnes.forEach { p ->
        val nomP = cleHomonyme(p.nom)
        if (nomP.isEmpty()) return@forEach
        parNom.getOrPut(nomP) { mutableListOf() }.add(p to cleHomonyme(p.prenoms))
    }
    parNom.values.forEach { groupe ->
        if (groupe.size < 2) return@forEach
        for (i in groupe.indices) {
            val (p, prenomsP) = groupe[i]
            for (j in i + 1 until groupe.size) {
                val (q, prenomsQ) = groupe[j]
                // v0.200 : doublon = MEME nom, MEMES prenoms ET MEME date de naissance (deux dates inconnues
                // ne prouvent rien : trop d'homonymes). Date incomplete d'un cote : meme annee.
                if (prenomsP == prenomsQ && memeNaissance(p, q)) {
                    if (!gardes.contains(cleDoublon(p.id, q.id))) {
                        l.add(Doublon(p.id, q.id, p.titre()))
                    }
                }
            }
        }
    }
    return l
}

// Branche isol\u00E9e : personne sans aucun lien de parent\u00E9 dans la base
// (ni parents, ni conjoint, ni enfants, ni r\u00E9f\u00E9renc\u00E9e par quiconque).
fun brancheIsolee(p: Personne, personnes: List<Personne>): Boolean =
    p.pere == 0L && p.mere == 0L && p.conjoint == 0L &&
        p.conjointsSupp.isEmpty() && p.enfants.isEmpty() &&
        personnes.none {
            it.id != p.id && (it.pere == p.id || it.mere == p.id ||
                it.conjoint == p.id || it.conjointsSupp.contains(p.id) ||
                it.enfants.contains(p.id))
        }

// Libelles grammatiquement corrects pour chaque type d'evenement.
data class LibellesEv(
    val acte: String,
    val heure: String,
    val lieu: String,
    val dept: String
)

val LibellesNaissance = LibellesEv("l'acte de naissance", "l'heure de naissance", "le lieu de naissance", "le d\u00E9partement de naissance")
val LibellesBapteme = LibellesEv("l'acte de bapt\u00EAme", "l'heure du bapt\u00EAme", "le lieu du bapt\u00EAme", "le d\u00E9partement du bapt\u00EAme")
val LibellesMariage = LibellesEv("l'acte de mariage", "l'heure du mariage", "le lieu du mariage", "le d\u00E9partement du mariage")
val LibellesDeces = LibellesEv("l'acte de d\u00E9c\u00E8s", "l'heure du d\u00E9c\u00E8s", "le lieu du d\u00E9c\u00E8s", "le d\u00E9partement du d\u00E9c\u00E8s")
val LibellesSepulture = LibellesEv("l'acte de s\u00E9pulture", "l'heure de s\u00E9pulture", "le lieu de s\u00E9pulture", "le d\u00E9partement de s\u00E9pulture")

// v0.181 : acte ouvert dont la coche « Enregistre » n'est pas posee (voir suggestionsPour).
private data class ActePendant(
    val cleBase: String, val type: String, val lib: LibellesEv,
    val lieu: String, val dept: String, val debut: String, val fin: String
)

private fun nomActe(type: String): String = when (type) {
    "N" -> "naissance"
    "B" -> "bapt\u00EAme"
    "M" -> "mariage"
    "D" -> "d\u00E9c\u00E8s"
    "S" -> "s\u00E9pulture"
    else -> type
}

// TOUTES les informations manquantes d'une personne. Naissance, mariage et
// deces pour tous ; baptismes et sepultures seulement si le bloc est ouvert.
fun suggestionsPour(p: Personne, personnes: List<Personne>): List<Suggestion> {
    val res = mutableListOf<Suggestion>()
    // v0.187 : les conjoints (numero a lettre, ex. 14.1.2a) ont maintenant leurs recherches
    // (sous-menu « Conjoints » de « Toutes ») ; les « 5 du jour » les laissent de cote.

    fun suffixe(lieu: String, dept: String): String {
        var s = ""
        if (lieu.isNotBlank()) s = " \u00E0 " + lieuAffiche(lieu)
        return s
    }

    fun ajouter(cle: String, titre: String, type: String, lieu: String = "", dept: String = "", debut: String = "", fin: String = "") {
        // v0.204 : les actes non enregistres ne sont plus des recherches.
        if (cleActeNonEnregistre(cle)) return
        res.add(Suggestion(cle, titre, type, lieu, dept, debut, fin))
    }

    val pendants = mutableListOf<ActePendant>()

    // --- Un evenement : date, heure, lieu, departement, copie de l'acte.
    // debut/fin : plage d'annees visee (regle des 75 ans et tri du journal).
    fun evenement(cleBase: String, type: String, lib: LibellesEv, ch: EvChamps, ouvert: Boolean, debut: String = "", fin: String = "") {
        if (!ouvert) return
        if (ch.date.isBlank()) {
            // v0.98 : meme SANS date connue, l'acte non coche reste une
            // recherche ; des que la coche "Enregistre" est posee, PLUS
            // AUCUNE suggestion pour cet acte (la coche retire la recherche).
            // v0.138 : sans date connue, l'acte lui-meme est a retrouver ;
            // la coche "Enregistre" ne cree plus de recherche.
            ajouter(cleBase + "_acte", "Rechercher " + lib.acte + " de " + titreCourt(p), type, ch.lieu.trim(), ch.dept.trim(), debut, fin)
            return
        }
        // v0.141 : une date INCOMPLETE (annee seule, mois seul, vers, entre, avant,
        // apres) est une date a rechercher.
        if (!dateComplete(ch.date)) {
            ajouter(cleBase + "_date", "Pr\u00E9ciser la date exacte de " + lib.acte + " de " + titreCourt(p), type, ch.lieu.trim(), ch.dept.trim(), debut, fin)
        }
        // v0.181 : un acte NON ENREGISTRE (coche « Enregistre » absente) est une recherche : retrouver
        // l'acte lui-meme. Priorite haute par defaut (voir prioriteParDefaut). Les actes en attente sont
        // regroupes apres les evenements (UNE recherche par personne s'il y en a plusieurs).
        if (!p.enregistreDe(type)) {
            pendants.add(ActePendant(cleBase, type, lib, ch.lieu.trim(), ch.dept.trim(), debut, fin))
        }
        // Acte localise : chaque champ manquant est une recherche a part entiere.
        // (L'HEURE manquante ne cree PAS de recherche : information annexe.)
        if (ch.lieu.isBlank()) {
            ajouter(cleBase + "_lieu", "Compl\u00E9ter " + lib.lieu + " de " + titreCourt(p), type, "", "", debut, fin)
        }
        // v0.91 : plus de recherche "Compl\u00E9ter le d\u00E9partement" : le
        // d\u00E9partement est d\u00E9riv\u00E9 du code INSEE, il n'est plus saisi.
        // v0.138 : un acte localise mais non "enregistre" n'est PLUS une
        // recherche (la coche reste visible sur la fiche).
    }

    // Plages d'annees visees par chaque evenement (pour la regle des 75 ans).
    val anneeN = anneeDe(p.dateNaissance)
    val strN = anneeN?.toString() ?: ""
    val anneeM = anneeDe(p.dateMariage)
    val mDebut = anneeM?.toString() ?: (if (anneeN != null) (anneeN + 20).toString() else "")
    val mFin = anneeM?.toString() ?: (if (anneeN != null) (anneeN + 45).toString() else "")
    val anneeD = anneeDe(p.dateDeces)
    val dDebut = anneeD?.toString() ?: (if (anneeN != null) (anneeN + 50).toString() else "")
    val dFin = anneeD?.toString() ?: (if (anneeN != null) (anneeN + 95).toString() else "")
    val decesPossible = decesAffichable(p)
    // v0.84 : pas de recherche de mariage/enfants pour les jeunes.
    val jeunesse = vivantMoinsDe30(p) || decedeAvant25(p)

    evenement("naissance", "N", LibellesNaissance, champsEvenement(p, "N"), true, strN, strN)
    evenement("bapteme", "B", LibellesBapteme, champsEvenement(p, "B"), p.blocsOuverts.contains("bapteme") || p.dateBapteme.isNotBlank() || p.heureBapteme.isNotBlank() || p.lieuBapteme.isNotBlank(), strN, strN)
    // v0.198 : « sans alliance » retire AUSSI le mariage de l'acte groupe « actes_enreg ».
    evenement("mariage", "M", LibellesMariage, champsEvenement(p, "M"), !jeunesse && !p.sansAllianceEffectif(), mDebut, mFin)
    // Deces et sepulture : uniquement si la personne peut avoir plus de 100 ans.
    evenement("deces", "D", LibellesDeces, champsEvenement(p, "D"), decesPossible, dDebut, dFin)
    evenement("sepulture", "S", LibellesSepulture, champsEvenement(p, "S"), decesPossible && (p.blocsOuverts.contains("sepulture") || p.dateSepulture.isNotBlank() || p.heureSepulture.isNotBlank() || p.lieuSepulture.isNotBlank()), dDebut, dFin)

    // v0.181 : actes non enregistres. Un seul : « Retrouver l'acte de ... » ; plusieurs : une seule
    // recherche pour la personne (sur une grande base, une recherche par acte triplait le nombre de
    // recherches et figeait un telephone modeste).
    if (pendants.size == 1) {
        val a = pendants[0]
        ajouter(a.cleBase + "_enreg", "Retrouver " + a.lib.acte + " de " + titreCourt(p), a.type, a.lieu, a.dept, a.debut, a.fin)
    } else if (pendants.size > 1) {
        val noms = pendants.joinToString(", ") { nomActe(it.type) }
        val a = pendants[0]
        ajouter("actes_enreg", "Retrouver les actes non enregistr\u00E9s de " + titreCourt(p) + " (" + noms + ")", a.type, a.lieu, a.dept, a.debut, a.fin)
    }

    // --- Identite (plus de recherche sur la profession : demande utilisateur)
    if (p.sexe.isBlank()) {
        ajouter("sexe", "Pr\u00E9ciser le sexe de " + titreCourt(p), "A")
    }

    // --- Parents : plage d'annees deduite de la naissance de l'enfant
    val lieuN = p.lieuNaissance.trim()
    val deptN = p.deptNaissance.trim()
    if (p.pere == 0L && p.nom.isNotBlank()) {
        val debut = anneeN?.let { (it - 45).toString() } ?: ""
        val fin = anneeN?.let { (it - 20).toString() } ?: ""
        ajouter("pere", "Rechercher son p\u00E8re : un " + p.nom.trim() + (if (debut.isNotEmpty()) { " n\u00E9 entre " + debut + " et " + fin } else { "" }) + suffixe(lieuN, deptN), "P", lieuN, deptN, debut, fin)
    }
    if (p.mere == 0L) {
        val debut = anneeN?.let { (it - 40).toString() } ?: ""
        val fin = anneeN?.let { (it - 15).toString() } ?: ""
        ajouter("mere", "Rechercher sa m\u00E8re" + (if (debut.isNotEmpty()) { " : n\u00E9e entre " + debut + " et " + fin } else { "" }) + suffixe(lieuN, deptN), "ME", lieuN, deptN, debut, fin)
    }

    // v0.84 : ni recherche de conjoint ni d'enfants pour un vivant de
    // moins de 30 ans, ni pour une personne decedee avant 25 ans.
    if (!jeunesse) {
        if (p.conjoint == 0L && p.conjointsSupp.isEmpty() && !p.sansAllianceEffectif()) {
            ajouter("conjoint", "Rechercher le conjoint de " + titreCourt(p), "C", "", "", mDebut, mFin)
        }
        if (p.enfants.isEmpty() && !p.sansPosteriteEffectif()) {
            val anneeM = anneeDe(p.dateMariage)
            val debut = anneeM?.toString() ?: ""
            val fin = anneeM?.let { (it + 25).toString() } ?: ""
            ajouter("enfants", "Rechercher les enfants de " + titreCourt(p) + (if (debut.isNotEmpty()) { " (apr\u00E8s le mariage de " + debut + ")" } else { "" }), "A", debut = debut, fin = fin)
        }
    }

    return res
}

// Recalcule le texte d'une recherche a partir de l'etat actuel des donnees
// (les donnees saisies entre-temps sont immediatement refl\u00E9t\u00E9es).
fun textePisteActuel(piste: Piste, personnes: List<Personne>): String {
    if (piste.type != "A" || piste.categorie.isEmpty()) return piste.texte
    val pers = personneParId(personnes, piste.personneId) ?: return piste.texte
    val suggestion = suggestionsPour(pers, personnes).firstOrNull { it.cle == piste.categorie }
    return suggestion?.titre ?: piste.texte
}

// Libelle d'une note archivee.
fun libelleRecherche(r: Recherche): String {
    return when (r.resultat) {
        "T" -> "TROUV\u00C9 \u2013 " + r.note
        "X" -> r.note
        else -> "Rien trouv\u00E9" +
            (if (r.page.isNotBlank()) { " jusqu'\u00E0 la page " + r.page } else { "" }) +
            (if (r.repriseVille.isNotBlank()) { ", TD de " + r.repriseVille } else { "" }) +
            (if (r.repriseAnnee.isNotBlank()) { ", reprendre \u00E0 partir de " + r.repriseAnnee } else { "" }) +
            (if (r.note.isNotBlank()) { " \u2013 " + r.note } else { "" })
    }
}

// ---------------------------------------------------------------- Ecran Journal
// Regroupe les recherches par personne, avec compteurs et acces a la fiche.

// Numero de la personne concernee par une piste (pour le tri du journal).
fun comparerNumeros(a: List<Int>, b: List<Int>): Int {
    val n = minOf(a.size, b.size)
    for (i in 0 until n) {
        val r = a[i].compareTo(b[i])
        if (r != 0) return r
    }
    return a.size.compareTo(b.size)
}

fun numeroDePiste(piste: Piste, personnes: List<Personne>): List<Int> {
    val p = personneParId(personnes, piste.personneId) ?: return listOf(Int.MAX_VALUE)
    return cleNumero(p)
}

// v0.90 : "À corriger" — TOUT ce qui est corrigeable dans les ANCIENNES
// saisies : lieu non conforme (sans code INSEE, éventuellement avec un
// "France" résiduel) et dates invalides. La proposition est la
// normalisation automatique quand la partie "commune" du lieu matche
// UNE seule commune de la base ; vide sinon (ressaisie à la main).
data class ErreurSaisie(
    val personneId: Long,
    val champ: String,      // "naissance", "deces", "evl:3"... "" = dates
    val libelle: String,    // "Prénom Nom" ou "événement : ..."
    val valeur: String,     // valeur actuelle
    val proposition: String, // correction proposée, "" si aucune
    val dates: Boolean = false
)

// v0.91 : proposition robuste - la partie "commune" doit ressembler a
// un NOM (pas un numero de departement restant d'une ancienne saisie),
// et le lieu-dit devant est conserve SANS les anciens segments techniques
// (numero ou nom de departement seuls), sinon la correction insere la
// commune derriere des restes qui n'ont rien a voir.
private fun propositionLieu(l: String): String {
    if (!BaseCommunes.pret()) return ""
    val partie = partieSaisie(l).trim()
    if (partie.length < 2) return ""
    // La partie tapee doit contenir des lettres (un "59" ou "Nord" seul
    // n'est pas une commune).
    if (!RX15.containsMatchIn(partie)) return ""
    val s = BaseCommunes.suggestions(partie, 2)
    if (s.size != 1) return ""
    // Lieu-dit = ce qui precede, nettoye des anciens segments dept.
    val i = l.lastIndexOf(',')
    var prefixe = (if (i >= 0) l.substring(0, i) else "").trim().trimEnd(',', ';')
    val m = RX52.find(prefixe)
    if (m != null) prefixe = prefixe.substring(0, m.range.first).trim().trimEnd(',', ';')
    // ...et un nom de d\u00E9partement seul \u00E0 la fin ("Roubaix, Nord").
    val segs = prefixe.split(',').map { it.trim() }.filter { it.isNotEmpty() }
    if (segs.size >= 2 && numeroDepartement(segs.last()) != null) prefixe = segs.dropLast(1).joinToString(", ")
    return (if (prefixe.isNotEmpty()) prefixe + ", " else "") +
        s.first().nom + ", " + s.first().code + ", " + BaseCommunes.nomDept(s.first().dept)
}

fun erreursSaisie(personnes: List<Personne>): List<ErreurSaisie> {
    val res = mutableListOf<ErreurSaisie>()
    val normalise = RXJ_CP
    for (p in personnes) {
        val champs = listOf(
            "naissance" to p.lieuNaissance,
            "bapteme" to p.lieuBapteme,
            "mariage" to p.lieuMariage,
            "deces" to p.lieuDeces,
            "sepulture" to p.lieuSepulture
        )
        for ((champ, valeur) in champs) {
            val l = valeur.trim()
            if (l.isNotEmpty() && !normalise.containsMatchIn(l)) {
                res.add(ErreurSaisie(p.id, champ, p.titre().trim(), l, propositionLieu(l)))
            }
        }
        p.evenementsLibres.forEach { ev ->
            val l = ev.lieu.trim()
            if (l.isNotEmpty() && !normalise.containsMatchIn(l)) {
                res.add(ErreurSaisie(p.id, "evl:" + ev.id, "événement : " + ev.intitule.trim(), l, propositionLieu(l)))
            }
        }
        val datesKO = datesInvalides(p)
        if (datesKO.isNotEmpty()) {
            res.add(ErreurSaisie(p.id, "", p.titre().trim(), datesKO.joinToString(", "), "", dates = true))
        }
    }
    return res
}

// v0.167 : resultats du diagnostic de la Synthese (calcules en arriere-plan).
class DiagnosticJournal(
    val anomalies: List<AnomalieAVerifier>,
    val aCorriger: List<ErreurSaisie>,
    val doublons: List<Doublon>,
    val isolees: List<Personne>,
    val nonCertifiees: List<Personne>,
    val anniversaires: List<AlerteJour>,
    val trous: Pair<Int, Int>,
    // v0.201 : toutes les observations tirees des blocs Geneanet (id de fiche, texte).
    val obsGeneanet: List<Pair<Long, String>> = emptyList()
)

@Composable
fun EcranJournal(
    pistes: List<Piste>,
    personnes: List<Personne>,
    onSupprimer: (Piste) -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    onSauver: () -> Unit,
    // G\u00E9n\u00E9aPoche 11 (11.2) : fusion guid\u00E9e d'un doublon (garder A / garder B).
    onFusionner: (Long, Long) -> Unit = { _, _ -> },
    // v0.78 : paires "gard\u00E9es les deux" (d\u00E9cision d\u00E9finitive de l'utilisateur).
    gardes: Set<String> = emptySet(),
    onGarderDeux: (Long, Long) -> Unit = { _, _ -> },
    // v0.88 : "Anomalies \u00E0 v\u00E9rifier" (Ignorer / Corriger / Examiner).
    anomaliesIgnorees: Set<String> = emptySet(),
    onIgnorerAnomalie: (String) -> Unit = {},
    onReafficherAnomalies: () -> Unit = {},
    // v0.138 : bloc Notes libre de la vue Recherches.
    notesLibres: String = "",
    onNotesLibres: (String) -> Unit = {},
    // v0.141 : une recherche ouvre DIRECTEMENT la bonne recherche (saisie de l'acte,
    // choix du parent...) et non la fiche seule.
    onOuvrirRecherche: (Piste) -> Unit = { onOuvrirPersonne(it.personneId) },
    // v0.90 : corriger en un clic un lieu des anciennes saisies
    // (personneId, champ, nouvelle valeur).
    onCorrigerLieu: (Long, String, String) -> Unit = { _, _, _ -> },
    // v0.100 : l'onglet Statistiques (ex-Geographie) devient un menu du Journal.
    citations: List<Citation> = emptyList(),
    idChoisie: Long = 0L,
    onChoisirGeo: (Long) -> Unit = {},
    onOuvrirGeo: (Long) -> Unit = {},
    onOuvrirBio: (Long) -> Unit = onOuvrirGeo,
    vueJournal: Int = 0,
    onVueJournal: (Int) -> Unit = {},
    vueStat: Int = 0,
    onVueStat: (Int) -> Unit = {},
    // v0.159 : creation d'une tache libre (sous-vue Taches).
    onAjouterTache: (Piste) -> Unit = {},
    // v0.185 : menu Notes (sources pour les liens ; ouverture de l'onglet Sources).
    sources: List<Source> = emptyList(),
    onOuvrirSources: () -> Unit = {}
) {
    // GeneaPoche 12 : bouton d'actualisation du diagnostic A LA DEMANDE.
    // key(rafraichir) force le recalcul complet des listes du diagnostic
    // (les corrections de fiche modifient des champs SANS invalidation
    // automatique de la composition).
    var rafraichir by remember { mutableStateOf(0) }
    // v0.100 : trois vues \u2014 0 = Synthese (alertes, anniversaires, diagnostic,
    // coherence, anomalies), 1 = Recherches, 2 = Statistiques (Base / Geographie).
    // v0.143 : puces du Journal et vue Stat. pilotees par l'application (pile de retour).
    // v0.90 : la base des communes doit \u00EAtre charg\u00E9e pour proposer les
    // corrections automatiques de lieux.
    val ctxJournal = LocalContext.current
    LaunchedEffect(Unit) { BaseCommunes.charger(ctxJournal) }
    key(rafraichir) {
    // v0.166 : ces calculs (tri des recherches, anomalies, doublons, isolees, anniversaires...) etaient
    // refaits a CHAQUE recomposition, quelle que soit la sous-vue ; avec 5 000 personnes cela bloquait
    // l'ecran. Ils sont maintenant MEMORISES (recalcules si une fiche, une piste, le bouton Actualiser
    // ou les anomalies ignorees changent) et ne sont calcules que dans la vue qui les affiche.
    // v0.222 : avant, hachage du contenu de TOUTES les fiches a chaque redessin (environ 40 ms sur un PC pour 5 000 fiches,
    // plusieurs fois plus sur un telephone). La version des donnees (incrementee a chaque enregistrement) suffit.
    val empreinte = VersionDonnees.version * 31 + personnes.size
    // v0.181 : `tickPistes` force le recalcul apres une modification (statut, priorite, note) depuis le menu commun.
    var tickPistes by remember { mutableStateOf(0) }
    var tacheEditee by remember { mutableStateOf<Piste?>(null) }
    val empreintePistes = pistes.fold(pistes.size) { h, ps -> h * 31 + (if (ps.faite) 1 else 0) + ps.id.toInt() } + (tickPistes + SignalPistes.version) * 7919
    val ouvertes = remember(empreintePistes) { pistes.filter { !it.faite } }
    val vueSynthese = vueJournal == 0
    val vueRecherches = vueJournal == 1 || vueJournal == 3
    // v0.181 : « Toutes » = toutes les recherches ouvertes, par priorite puis numero, regroupees par
    // generation (comme l'onglet Manques) ; meme ligne et meme menu que « Tâches » et « 5 du jour ».
    // v0.184 : quatre sous-menus (Sosa, Enfants, Conjoints, Autres) ; generations repliees
    // au premier affichage de chaque sous-menu, a deplier.
    var sousToutes by remember { mutableStateOf(CAT_SOSA) }
    val groupesOuverts = remember { mutableStateMapOf<String, Boolean>() }
    // v0.187 : la recherche avancee filtre AUSSI la liste ci-dessous (memes personnes).
    var filtreIds by remember { mutableStateOf<Set<Long>?>(null) }
    // v0.206 : filtre direct par epingles (statut et priorite) sous les sous-menus de « Toutes ».
    var filtreStatutJ by remember { mutableStateOf<String?>(null) }
    var filtrePrioriteJ by remember { mutableStateOf<Int?>(null) }
    val parCategorie: Map<Int, List<Piste>> = if (vueJournal == 1) remember(empreinte, empreintePistes, filtreIds, filtreStatutJ, filtrePrioriteJ) {
        val parId = personnes.associateBy { it.id }
        val f = filtreIds
        val base = filtrerParEpingles(ouvertes, filtreStatutJ, filtrePrioriteJ)
        ordonnerTaches(if (f == null) base else base.filter { it.personneId in f }, personnes).groupBy { categorieRecherche(parId[it.personneId]) }
    } else emptyMap()
    val groupesToutes: List<GroupeGeneration> = if (vueJournal == 1) remember(empreinte, empreintePistes, sousToutes, filtreIds, filtreStatutJ, filtrePrioriteJ) {
        sousGroupes(sousToutes, parCategorie[sousToutes].orEmpty(), personnes)
    } else emptyList()
    val nbToutes = parCategorie.values.sumOf { it.size }
    // v0.181 : les « 5 du jour » ne retiennent ni recherche d'ascendants ni personne sans numero.
    // v0.210 : generations 1 a 3 tant qu'elles fournissent au moins 4 recherches, sinon on monte (4 + 1 observation = 5).
    // v0.211 : tant qu'un Sosa de 1 a 15 n'est pas entierement PROUVE, tout reste dans ce cercle (3 premieres generations).
    val cercleSosa: Set<Long>? = if (vueSynthese || vueJournal == 3) remember(empreinte, citations.size, sources.size) {
        try { cercleSosaOuvert(personnes, sources, citations) } catch (e: Exception) { null }
    } else null
    val eligiblesCinq = if (vueJournal == 3) remember(empreinte, empreintePistes, cercleSosa) {
        pistesDuCercle(ouvertes.filter { eligibleCinqDuJour(it, personnes) }, cercleSosa)
    } else emptyList()
    val ouvertesCinq = if (vueJournal == 3) remember(eligiblesCinq, cercleSosa) {
        if (cercleSosa != null) eligiblesCinq else limiterParGeneration(eligiblesCinq, personnes, 3, 4)
    } else emptyList()
    // v0.167 : meme memorise, mais calcule HORS du fil principal (premier calcul de plusieurs
    // secondes sur un telephone avec 5 000 personnes) ; la synthese affiche « Calcul en cours »
    // jusqu'au resultat. Une erreur de concurrence (fiche modifiee pendant le calcul) donne un
    // resultat vide, recalcule a la modification suivante.
    val jourDiag = jourLocal()
    val diag: DiagnosticJournal? = if (vueSynthese) {
        produceState<DiagnosticJournal?>(null, empreinte, rafraichir, anomaliesIgnorees, gardes, jourDiag) {
            value = withContext(Dispatchers.Default) {
                try {
                    // v0.206 : les sept calculs independants tournent en parallele.
                    coroutineScope {
                        val dAnomalies = async { anomaliesDeLArbre(personnes, anomaliesIgnorees) }
                        val dErreurs = async { erreursSaisie(personnes) }
                        val dDoublons = async { doublonsPotentiels(personnes, gardes) }
                        val dIsolees = async { personnesIsolees(personnes) }
                        val dNonCert = async { personnes.filterNot { identiteCertifiee(it) } }
                        val dAlertes = async { alertesDuJour(personnes) }
                        val dTrous = async { trousGenealogiques(personnes) }
                        DiagnosticJournal(dAnomalies.await(), dErreurs.await(), dDoublons.await(), dIsolees.await(),
                            dNonCert.await(), dAlertes.await(), dTrous.await())
                    }
                } catch (e: Exception) {
                    DiagnosticJournal(emptyList(), emptyList(), emptyList(), emptyList(), emptyList(), emptyList(), Pair(0, 0))
                }
            }
        }.value
    } else null
    androidx.compose.runtime.LaunchedEffect(vueJournal) { if (vueJournal == 8 || vueJournal == 6 || vueJournal == 5) onVueJournal(1) } // v0.205 : les Notes sont dans Sources
    var tirageAutres by remember { mutableStateOf(0) }
    // v0.204 : UNE observation Geneanet du jour (les autres : 4 recherches) ; convertie en recherche, elle ne revient plus.
    // v0.203 : 5 observations Geneanet pour les « 5 du jour » (calcul hors du fil principal).
    val obsDuJour: List<Pair<Long, String>> = if (vueJournal == 3) {
        val dejaConverties = remember(pistes.size, tickPistes) { pistes.filter { it.categorie.startsWith("obs:") }.map { it.personneId to it.texte }.toSet() }
        // v0.223 : le calcul de TOUTES les observations (le plus long) n'est refait que si les donnees changent ;
        // « Autres » (tirageAutres) ne fait plus que choisir une autre ligne dans la liste deja calculee.
        val toutesObs: List<Pair<Long, String>>? = produceState<List<Pair<Long, String>>?>(null, empreinte, rafraichir) {
            value = withContext(Dispatchers.Default) {
                try { toutesObservationsGeneanet(personnes) } catch (e: Exception) { emptyList() }
            }
        }.value
        remember(toutesObs, dejaConverties, jourDiag, tirageAutres) {
            val toutes = (toutesObs ?: emptyList()).filter { (it.first to it.second) !in dejaConverties }
            if (toutes.isEmpty()) emptyList() else listOf(toutes[Math.floorMod(jourDiag.hashCode() + tirageAutres, toutes.size)])
        }
    } else emptyList()
    val anomalies = diag?.anomalies ?: emptyList()
    val aCorriger = diag?.aCorriger ?: emptyList()
    val doublons = diag?.doublons ?: emptyList()
    val isolees = diag?.isolees ?: emptyList()
    val nonCertifiees = diag?.nonCertifiees ?: emptyList()
    val anniversaires = diag?.anniversaires ?: emptyList()
    // v0.206 : les observations Geneanet se calculent a part (le diagnostic s'affiche sans les attendre) ;
    // la Synthese n'en donne que le TOTAL (le detail est dans la fiche et dans « 5 du jour »).
    // v0.207 : fonction ANTI-ROUTINE : branches peu consultees, tres incompletes ou abandonnees.
    val suiviBranches = LocalModeleNegatives.current?.activite ?: SuiviActivite.VIDE
    val suggBranches: List<SuggestionBranche> = if (vueSynthese || vueJournal == 3) remember(empreinte, jourLocal(), cercleSosa) {
        try { suggererBranches(personnes, suiviBranches, System.currentTimeMillis(), if (cercleSosa != null) SOSA_CERCLE else null) } catch (e: Exception) { emptyList() }
    } else emptyList()
    val obsGeneanet: List<Pair<Long, String>> = if (vueSynthese) {
        produceState<List<Pair<Long, String>>>(emptyList(), empreinte, rafraichir, jourDiag) {
            value = withContext(Dispatchers.Default) { try { toutesObservationsGeneanet(personnes) } catch (e: Exception) { emptyList() } }
        }.value.filter { o -> pistes.none { it.categorie.startsWith("obs:") && it.texte == o.second && it.personneId == o.first } }
    } else emptyList()
    // GeneaPoche 12 : BUG CORRIGE - les identites non certifiees comptaient
    // AUSSI dans l'encadre : il ne doit pas disparaitre tant qu'il reste
    // quelque chose a examiner (anomalie, doublon, branche isolee, identite).
    val diagnostic = anomalies.isNotEmpty() || doublons.isNotEmpty() ||
        isolees.isNotEmpty() || nonCertifiees.isNotEmpty()
    // G\u00E9n\u00E9aPoche 11 : fusion guid\u00E9e en attente de confirmation.
    var fusionEnCours by remember { mutableStateOf<Pair<Long, Long>?>(null) }
    var anomalieExaminee by remember { mutableStateOf<AnomalieAVerifier?>(null) }
    var toutesLesAnomalies by remember { mutableStateOf(false) }
    fun nomDe(id: Long): String = personnes.firstOrNull { it.id == id }?.titre() ?: "?"

    // v0.100 : les trois chips restent TOUJOURS en haut, hors de la liste.
    Column(Modifier.fillMaxSize()) {
    // v0.216 : menu a icones et fil d'Ariane (meme principe que la Boite a outils).
    val dansRecherches = vueJournal == 1 || vueJournal == 3 || vueJournal == 4 || vueJournal == 7
    BarreIcones(
        listOf(
            EntreeIcone("\uD83D\uDCCB", "Synth\u00E8se", vueJournal == 0) { onVueJournal(0) },
            EntreeIcone("\uD83D\uDD0D", "Recherches", dansRecherches) { onVueJournal(3) },
            EntreeIcone("\uD83D\uDD04", "En cours", vueJournal == 9) { onVueJournal(9) },
            EntreeIcone("\uD83D\uDCC8", "Stat.", vueJournal == 2) { onVueJournal(2) }
        ),
        Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
    )
    // v0.156 : "5 du jour" et "Manques" sont des sous-vues de Recherches.
    if (dansRecherches) {
        BarreIcones(
            listOf(
                EntreeIcone("\uD83D\uDCC5", "5 du jour", vueJournal == 3) { onVueJournal(3) },
                EntreeIcone("\uD83D\uDCDA", "Toutes", vueJournal == 1) { onVueJournal(1) },
                EntreeIcone("\uD83E\uDDE9", "Manques", vueJournal == 4) { onVueJournal(4) },
                EntreeIcone("\uD83D\uDEAB", "N\u00E9gatives", vueJournal == 7) { onVueJournal(7) }
            ),
            Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
    FilAriane(
        "Journal",
        *when (vueJournal) {
            0 -> arrayOf("Synth\u00E8se")
            1 -> arrayOf("Recherches", "Toutes")
            3 -> arrayOf("Recherches", "5 du jour")
            4 -> arrayOf("Recherches", "Manques")
            7 -> arrayOf("Recherches", "N\u00E9gatives")
            9 -> arrayOf("En cours")
            2 -> arrayOf("Statistiques")
            else -> arrayOf<String>()
        }
    )
    if (vueJournal == 9) {
        EcranEnCours(
            pistes = pistes, personnes = personnes, tickPistes = tickPistes,
            onOuvrirPersonne = onOuvrirPersonne, onModifier = { tacheEditee = it }, onSauver = onSauver,
            modifier = Modifier.weight(1f)
        )
    } else
    if (vueJournal == 7) {
        val modeleNeg = LocalModeleNegatives.current
        Column(Modifier.weight(1f)) {
            if (modeleNeg != null) EcranNegatives(modeleNeg, personnes)
        }
    } else
    if (vueJournal == 4) {
        Column(Modifier.weight(1f).fillMaxWidth().padding(horizontal = 12.dp).verticalScroll(rememberScrollState())) {
            OutilManques(personnes, onOuvrirPersonne)
            Spacer(Modifier.height(24.dp))
        }
    } else
    if (vueJournal == 2) {
        EcranStatistiques(
            personnes = personnes,
            citations = citations,
            idChoisie = idChoisie,
            onOuvrir = onOuvrirGeo,
            onOuvrirBio = onOuvrirBio,
            vue = vueStat,
            onVue = onVueStat,
            onChoisir = onChoisirGeo
        )
    } else {
    // Selection "Autres recherches" figee jusqu'a minuit : une recherche terminee
    // disparait sans etre remplacee ; renouvellement complet a 00:00. (On ne
    // memorise rien tant que les recherches ne sont pas chargees.)
    val ctxJour = LocalContext.current
    val selection: List<Long> = if (vueJournal == 3) {
        remember(jourLocal(), ouvertesCinq.isNotEmpty(), tirageAutres) {
            val j = jourLocal()
            val (jm, im) = Stockage.lireAutresRecherches(ctxJour)
            if (ouvertesCinq.isEmpty()) im.takeIf { jm == j } ?: emptyList()
            else {
                val s = selectionDuJour(jm, im, ouvertesCinq, j)
                if (s.first != jm) Stockage.sauverAutresRecherches(ctxJour, s.first, s.second)
                s.second
            }
        }
    } else emptyList()
    LazyColumn(Modifier.weight(1f).padding(horizontal = 12.dp)) {
        // GeneaPoche 12 : actualisation du diagnostic a la demande
        // (v0.141 : remplacee par "Autres recherches" dans la vue du jour).
        if (vueJournal == 3) item {
            // v0.142 : bouton "Autres recherches" = 5 NOUVELLES recherches
            // (meme fonction que le renouvellement de minuit).
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {
                    val j = jourLocal()
                    // v0.210 : 5 NOUVELLES recherches : la generation s'elargit si les autres manquent.
                    val reserve = if (cercleSosa != null) eligiblesCinq else limiterParGeneration(eligiblesCinq, personnes, 3, 4, selection.toSet())
                    val n = autresRecherches(reserve.filter { !it.categorie.startsWith("obs:") }, j, selection)
                    Stockage.sauverAutresRecherches(ctxJour, j, n)
                    tirageAutres++
                }, Modifier.size(30.dp)) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Autres recherches", Modifier.size(16.dp))
                }
                Text(
                    "Autres recherches",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        // v0.225 : operation nettoyage (apercu avant toute modification).
        if (vueJournal == 0) item {
            var nettoyageOuvert by remember { mutableStateOf(false) }
            TextButton(onClick = { nettoyageOuvert = true }) { Text("Nettoyer la base\u2026", fontSize = 12.sp) }
            if (nettoyageOuvert) DialogueNettoyage(personnes, gardes, onAppliquer = { onSauver() }, onFermer = { nettoyageOuvert = false })
        }
        // v0.184 : l'actualisation du diagnostic ne reste que dans la Synthese.
        if (vueJournal == 0) item {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { rafraichir++ }, Modifier.size(30.dp)) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Actualiser le diagnostic", Modifier.size(16.dp))
                }
                Text(
                    "Actualiser le diagnostic",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (vueJournal == 0) {
        // v0.100 : recherches en cours = TROUS GENEALOGIQUES, c'est-a-dire la
        // somme des renseignements manquants des indicateurs n/6 (date et
        // lieu de N, M, D) de toute la base.
        item {
            val (trous, attendus) = diag?.trous ?: Pair(0, 0)
            Card(
                Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onVueJournal(1) },
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, if (trous == 0) MaterialTheme.colorScheme.outlineVariant else Color(0xFFE6A23C))
            ) {
                Column(Modifier.fillMaxWidth().padding(12.dp)) {
                    Text(
                        "Recherches en cours : " + trous.toString(),
                        fontWeight = FontWeight.Bold,
                        color = if (trous == 0) CouleurVertFonce else Color(0xFF9C5A00)
                    )
                    Text(
                        if (attendus == 0) "Aucune personne pour le moment."
                        else if (trous == 0) "Tous les renseignements attendus sont l\u00E0 (" + attendus.toString() + ")."
                        else "renseignement(s) manquant(s) sur " + attendus.toString() + " attendus (date et lieu de N, M, D). Toucher pour voir les recherches.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
        // v0.90 : "\u00C0 corriger" - anciennes saisies non conformes (lieux
        // sans code INSEE, dates invalides), normalisables en un clic
        // quand la commune matche une seule entr\u00E9e de la base.
        if (aCorriger.isNotEmpty()) {
            item {
                Card(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    border = BorderStroke(1.dp, Color(0xFFE6A23C))
                ) {
                    Column(Modifier.fillMaxWidth().padding(12.dp)) {
                        Text(
                            "\u00C0 corriger : " + aCorriger.size.toString() + " saisie(s) d'ancienne version",
                            fontWeight = FontWeight.Bold, color = Color(0xFF9C5A00)
                        )
                        aCorriger.take(20).forEach { e ->
                            Row(Modifier.fillMaxWidth().padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        e.libelle + (if (e.dates) " : dates invalides (" + e.valeur + ")" else " : lieu non conforme"),
                                        style = MaterialTheme.typography.bodySmall, color = Color(0xFF6B4A12)
                                    )
                                    if (!e.dates && e.valeur.isNotEmpty()) {
                                        Text(e.valeur, style = MaterialTheme.typography.bodySmall, color = Color(0xFF6B4A12))
                                    }
                                    // v0.91 : la valeur qui sera enregistree
                                    // est montree AVANT le clic.
                                    if (e.proposition.isNotEmpty()) {
                                        Text(
                                            "\u2192 " + e.proposition,
                                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                if (e.proposition.isNotEmpty()) {
                                    // v0.91 : rafraichir++ force la liste
                                    // "A corriger" a se recalculer aussitot.
                                    TextButton(onClick = { onCorrigerLieu(e.personneId, e.champ, e.proposition); rafraichir++ }) {
                                        Text("Corriger")
                                    }
                                }
                                TextButton(onClick = { onOuvrirPersonne(e.personneId) }) {
                                    Text("Fiche")
                                }
                            }
                        }
                    }
                }
            }
        }
        // G\u00E9n\u00E9aPoche 12 (12.3) : anniversaires du jour (alertes locales),
        // chaque ligne cliquable ouvre la fiche.
        if (anniversaires.isNotEmpty()) {
            item {
                Card(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = CouleurVertPale),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.fillMaxWidth().padding(12.dp)) {
                        Text(
                            "Ce jour : " + anniversaires.size.toString() + " \u00E9v\u00E9nement(s)",
                            fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                        )
                        anniversaires.forEach { al ->
                            Text(
                                al.texte,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .clickable { onOuvrirPersonne(al.personneId) }
                            )
                        }
                    }
                }
            }
        }
        if (anomaliesIgnorees.isNotEmpty()) {
            item {
                TextButton(onClick = onReafficherAnomalies) {
                    Text("R\u00E9afficher les anomalies ignor\u00E9es", fontSize = 12.sp)
                }
            }
        }
        if (vueSynthese && diag == null) {
            item {
                Text(
                    "Calcul du diagnostic en cours\u2026",
                    Modifier.padding(8.dp), style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (vueSynthese && suggBranches.isNotEmpty()) {
            item(key = "anti-routine") {
                Card(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
                    border = BorderStroke(1.dp, CouleurBordVert)
                ) {
                    Column(Modifier.fillMaxWidth().padding(12.dp)) {
                        Text("Changement de branche", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        suggBranches.forEach { s ->
                            Row(Modifier.fillMaxWidth().padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(s.branche.nom, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                    Text(s.motif.libelle.replaceFirstChar { it.uppercase() } + " : " + s.detail, fontSize = 12.sp)
                                }
                                TextButton(onClick = { onOuvrirPersonne(s.cible.id) }) { Text("Ouvrir " + s.cible.prenoms.trim().substringBefore(' ').ifEmpty { s.cible.nom } + (if (s.cible.sosa.isNotBlank()) " (Sosa " + s.cible.sosa.trim() + ")" else ""), fontSize = 12.sp, maxLines = 1) }
                            }
                        }
                    }
                }
            }
        }
        if (vueSynthese && obsGeneanet.isNotEmpty()) {
            item(key = "obs-geneanet") {
                // v0.210 : un bloc, avec le nombre d'observations et le nombre de personnes concernees.
                val nbPers = obsGeneanet.map { it.first }.distinct().size
                Card(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, CouleurBordVert)
                ) {
                    Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("Observations Geneanet", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(
                                nbPers.toString() + (if (nbPers > 1) " personnes concernées" else " personne concernée"),
                                fontSize = 12.sp, color = GrisManquant
                            )
                        }
                        Text(
                            obsGeneanet.size.toString(), fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold,
                            modifier = Modifier.background(CouleurVertFonce, RoundedCornerShape(12.dp)).padding(horizontal = 8.dp, vertical = 1.dp)
                        )
                    }
                }
            }
        }
        if (diagnostic) {
            item {
                Card(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                    border = BorderStroke(1.dp, Color(0xFFE6A23C))
                ) {
                    Column(Modifier.fillMaxWidth().padding(12.dp)) {
                        Text(
                            "Diagnostic de l'arbre : " +
                                (anomalies.size + doublons.size + isolees.size + nonCertifiees.size).toString() +
                                " point(s) \u00E0 examiner",
                            fontWeight = FontWeight.Bold, color = Color(0xFF9C5A00)
                        )
                        if (anomalies.isNotEmpty()) {
                            Text(
                                "Anomalies \u00E0 v\u00E9rifier : " + anomalies.size,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF9C5A00),
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            Text(
                                "Ce ne sont pas des erreurs : l'appr\u00E9ciation reste \u00E0 faire.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF6B4A12)
                            )
                            val visibles = if (toutesLesAnomalies) anomalies else anomalies.take(5)
                            visibles.forEach { an ->
                                Text(
                                    "\u26A0\uFE0F " + an.texte,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF4A3000),
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                                Row {
                                    TextButton(onClick = { onIgnorerAnomalie(an.cle) }) {
                                        Text("Ignorer", fontSize = 12.sp)
                                    }
                                    TextButton(onClick = { onOuvrirPersonne(an.personneId) }) {
                                        Text("Corriger", fontSize = 12.sp)
                                    }
                                    TextButton(onClick = { anomalieExaminee = an }) {
                                        Text("Examiner", fontSize = 12.sp)
                                    }
                                }
                            }
                            if (anomalies.size > 5) {
                                TextButton(onClick = { toutesLesAnomalies = !toutesLesAnomalies }) {
                                    Text(
                                        if (toutesLesAnomalies) "Afficher moins"
                                        else "Afficher les " + (anomalies.size - 5).toString() + " autre(s)",
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                        // Doublons : fusion guid\u00E9e (garder l'une des deux fiches).
                        if (doublons.isNotEmpty()) {
                            Text(
                                "Doublons : " + doublons.size,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF9C5A00),
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            doublons.take(4).forEach { d ->
                                // v0.78 : N et D des DEUX fiches pour comparer
                                // avant de fusionner ou de garder les deux.
                                fun ligneND(id: Long): String {
                                    val q = personnes.firstOrNull { it.id == id }
                                    val n = dateAffichee(q?.dateNaissance?.trim() ?: "")
                                    val dd = if (q != null && decesAffichable(q)) dateAffichee(q.dateDeces.trim()) else ""
                                    return (q?.titre() ?: "?") +
                                        " \u2013 N. " + (if (n.isNotEmpty()) n else "?") +
                                        " \u2013 D. " + (if (dd.isNotEmpty()) dd else "?")
                                }
                                Text(
                                    "M\u00EAme nom : " + d.nom,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                                Text(
                                    "1. " + ligneND(d.idA),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(start = 10.dp).clickable { onOuvrirPersonne(d.idA) }
                                )
                                Text(
                                    "2. " + ligneND(d.idB),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(start = 10.dp).clickable { onOuvrirPersonne(d.idB) }
                                )
                                Row {
                                    TextButton(onClick = { fusionEnCours = d.idA to d.idB }) {
                                        Text("Fusionner (garder 1)", fontSize = 12.sp)
                                    }
                                    TextButton(onClick = { fusionEnCours = d.idB to d.idA }) {
                                        Text("Fusionner (garder 2)", fontSize = 12.sp)
                                    }
                                    TextButton(onClick = { onGarderDeux(d.idA, d.idB) }) {
                                        Text("Garder les deux", fontSize = 12.sp)
                                    }
                                }
                            }
                            if (doublons.size > 4) {
                                Text(
                                    "+ " + (doublons.size - 4) + " autre(s) doublon(s).",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        // Branches isol\u00E9es : personne sans aucun lien.
                        if (isolees.isNotEmpty()) {
                            Text(
                                "Branches isol\u00E9es : " + isolees.size + " personne(s) sans lien",
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF9C5A00),
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            isolees.take(4).forEach { iso ->
                                Text(
                                    iso.titre() + " (aucun lien de parent\u00E9)",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(top = 4.dp)
                                        .clickable { onOuvrirPersonne(iso.id) }
                                )
                            }
                            if (isolees.size > 4) {
                                Text(
                                    "+ " + (isolees.size - 4) + " autre(s).",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        // G\u00E9n\u00E9aPoche 11 (11.0) : identit\u00E9s non certifi\u00E9es
                        // (la coche sert aussi aux recherches).
                        if (nonCertifiees.isNotEmpty()) {
                            Text(
                                "Identit\u00E9 non certifi\u00E9e : " + nonCertifiees.size + " personne(s)",
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF9C5A00),
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            nonCertifiees.take(4).forEach { nc ->
                                Text(
                                    nc.titre() + " \u2013 \u00E0 certifier depuis sa fiche",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(top = 4.dp)
                                        .clickable { onOuvrirPersonne(nc.id) }
                                )
                            }
                            if (nonCertifiees.size > 4) {
                                Text(
                                    "+ " + (nonCertifiees.size - 4) + " autre(s).",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        } // fin vue "Synthese"
        if (vueJournal == 1) {
        // v0.184 : le bloc de notes libres est retire d'ici (les notes seront dans le menu Notes).
        // v0.100 (12.7) : recherche avancee (periode, lieu, statut, acte manquant).
        item { RechercheAvancee(personnes = personnes, onOuvrirPersonne = onOuvrirPersonne, onFiltre = { filtreIds = it }) }
        if (nbToutes == 0) {
            item {
                Card(
                    Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(Modifier.fillMaxWidth().padding(12.dp)) {
                        Text("Tout est renseign\u00E9 !", fontWeight = FontWeight.Bold)
                        Text("Aucune recherche \u00E0 faire pour le moment.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        } else {
            item {
                Text(
                    "Toutes les recherches : " + nbToutes.toString(),
                    Modifier.padding(top = 6.dp, bottom = 2.dp),
                    fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                )
            }
        }
        if (ouvertes.isNotEmpty()) item(key = "epinglesfiltre") {
            Row(Modifier.fillMaxWidth().padding(top = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                StatutsTache.forEach { (code, nom) ->
                    PuceEpingle(couleurStatut(code), nom, filtreStatutJ == code) { filtreStatutJ = if (filtreStatutJ == code) null else code }
                }
                Text("|", color = Color.Gray)
                PrioritesTache.forEach { (p, nom) ->
                    PuceEpingle(couleurPriorite(p), nom, filtrePrioriteJ == p) { filtrePrioriteJ = if (filtrePrioriteJ == p) null else p }
                }
            }
        }
        if (ouvertes.isNotEmpty()) item(key = "sousmenus") {
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                SousMenusRecherches.forEach { (cat, nom) ->
                    FilterChip(
                        selected = sousToutes == cat, onClick = { sousToutes = cat },
                        label = { Text(nom + " (" + (parCategorie[cat]?.size ?: 0).toString() + ")") }
                    )
                }
            }
        }
        groupesToutes.forEach { g ->
            val cleG = sousToutes.toString() + "|" + g.titre
            // « Autres » n'a qu'un groupe sans titre utile : il reste deploye.
            val ouvert = sousToutes == CAT_AUTRES || groupesOuverts[cleG] == true
            if (sousToutes != CAT_AUTRES) item(key = "gen" + cleG) {
                EnteteGroupeDeployable(g.titre, g.taches.size, ouvert) { groupesOuverts[cleG] = !ouvert }
            }
            if (ouvert) g.taches.forEach { ps ->
                item(key = "ouverte" + ps.id.toString()) {
                    LigneTache(ps, personnes, tickPistes) { tacheEditee = it }
                }
            }
        }
        } // fin vue "Recherches"
        if (vueJournal == 3) {
            val jour = jourLocal()
            // v0.207 : une recherche d'une branche a secouer (peu consultee, incomplete, abandonnee) passe en tete.
            val brancheJour = rechercheDeBranchePourLeJour(suggBranches, ouvertesCinq, personnes, jour, tirageAutres, if (cercleSosa != null) SOSA_CERCLE else null)
            // v0.213 : EXACTEMENT 1 observation Geneanet + 1 changement de branche + 3 AUTRES recherches
            // (ni Geneanet ni branche) ; si la selection figee en compte moins de 3, on complete.
            val idBranche = brancheJour?.second?.id
            val autresTrois = autresDuJour(eligiblesCinq, ouvertes, personnes, selection, idBranche, jour, tirageAutres, if (brancheJour == null) 4 else 3)
            val cinq = listOfNotNull(brancheJour?.second) + autresTrois
            item {
                Column(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                    Text("Les 5 du jour", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }
            }
            if (cinq.isEmpty()) {
                item { Text("Plus de recherche pour aujourd'hui : \u00E0 demain !", Modifier.padding(8.dp)) }
            }
            // v0.204 : UNE observation Geneanet, meme presentation que les recherches ; « Recherche » la convertit.
            obsDuJour.forEach { (id, tx) ->
                item(key = "obsjour") {
                    LigneObservation(tx, personneParId(personnes, id)?.numeroAffiche().orEmpty(), { onOuvrirPersonne(id) }) {
                        onAjouterTache(recherchePourObservation(ctxJour, id, tx))
                        tickPistes++
                    }
                }
            }
            cinq.forEach { ps ->
                item(key = "jour" + ps.id.toString()) {
                    Column(Modifier.fillMaxWidth()) {
                        Text(
                            if (brancheJour != null && ps.id == brancheJour.second.id) "Changer de branche : " + brancheJour.first.branche.nom + " (" + brancheJour.first.motif.libelle + ")" else accrocheRecherche(ps),
                            Modifier.padding(top = 6.dp),
                            fontSize = 12.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold
                        )
                        LigneTache(ps, personnes, tickPistes) { tacheEditee = it }
                    }
                }
            }
        }

        // Une recherche effectuee est supprimee sans archive ni historique.

        item { Spacer(Modifier.height(24.dp)) }
    }
    }
    }

    // v0.181 : menu commun (statut, priorite, note) des recherches et taches.
    tacheEditee?.let { t ->
        DialogueTache(
            t = t, personnes = personnes,
            onFermer = { tacheEditee = null },
            onModifie = { tickPistes++ },
            onOuvrirPersonne = onOuvrirPersonne,
            onOuvrirRecherche = onOuvrirRecherche,
            onSauver = onSauver,
            onSupprimer = onSupprimer
        )
    }

    // G\u00E9n\u00E9aPoche 11 (11.2) : confirmation de la fusion guid\u00E9e.
    anomalieExaminee?.let { an ->
        AlertDialog(
            onDismissRequest = { anomalieExaminee = null },
            title = { Text("Anomalie \u00E0 v\u00E9rifier") },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    Text("\u26A0\uFE0F " + an.texte)
                    Spacer(Modifier.height(8.dp))
                    Text(an.explication, style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(8.dp))
                    Text("Dates saisies", fontWeight = FontWeight.Bold)
                    an.details.forEach { ligne ->
                        Text(ligne, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 2.dp))
                    }
                    Spacer(Modifier.height(4.dp))
                    an.concernes.forEach { id ->
                        TextButton(onClick = { anomalieExaminee = null; onOuvrirPersonne(id) }) {
                            Text("Ouvrir la fiche : " + nomDe(id))
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { onIgnorerAnomalie(an.cle); anomalieExaminee = null }) { Text("Ignorer") }
            },
            dismissButton = { TextButton(onClick = { anomalieExaminee = null }) { Text("Fermer") } }
        )
    }
    if (fusionEnCours != null) {
        val gardeId = fusionEnCours!!.first
        val supprimeId = fusionEnCours!!.second
        AlertDialog(
            onDismissRequest = { fusionEnCours = null },
            title = { Text("Fusionner les deux fiches ?") },
            text = {
                Text(
                    "Toutes les informations et tous les liens de " + nomDe(supprimeId) +
                        " seront report\u00E9s sur " + nomDe(gardeId) +
                        " (aucune donn\u00E9e d\u00E9j\u00E0 pr\u00E9sente ne sera \u00E9cras\u00E9e), puis la fiche " +
                        nomDe(supprimeId) + " dispara\u00EEtra."
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    fusionEnCours = null
                    onFusionner(gardeId, supprimeId)
                }) { Text("Fusionner", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { fusionEnCours = null }) { Text("Annuler") }
            }
        )
    }
    }
}

// ---------------------------------------------------------------- Carte d'une recherche
// Rappel, fiche de la personne, icone de recherche Internet (AD), zone de
// texte libre pour la recherche en cours. Pas de validation.

@Composable
fun CarteRecherche(
    piste: Piste,
    personnes: List<Personne>,
    onSupprimer: (Piste) -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    onSauver: () -> Unit,
    onOuvrirRecherche: (Piste) -> Unit = { onOuvrirPersonne(it.personneId) }
) {
    val pers = personneParId(personnes, piste.personneId)
    val texte = textePisteActuel(piste, personnes)
    // Num\u00E9ro d'Aboville de la personne (ou Sosa) : rappel\u00E9 sur la pastille.
    val numeroAboville = pers?.numeroAffiche()?.ifEmpty { "?" } ?: "?"
    // Type d acte vise par la recherche : N, M, D (B, S aussi).
    val lettreEvenement = when {
        piste.categorie.startsWith("naissance") -> "N"
        piste.categorie.startsWith("mariage") -> "M"
        piste.categorie.startsWith("deces") -> "D"
        piste.categorie.startsWith("bapteme") -> "B"
        piste.categorie.startsWith("sepulture") -> "S"
        else -> ""
    }

    Card(
        Modifier.fillMaxWidth().padding(vertical = 3.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(Modifier.fillMaxWidth().padding(10.dp)) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                // Reponse utilisateur : pastille = numero + type d acte (NMD)
                Box(
                    Modifier
                        .background(CouleurVert, RoundedCornerShape(50))
                        .padding(horizontal = 8.dp, vertical = 7.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        numeroAboville + (if (lettreEvenement.isNotEmpty()) " " + lettreEvenement else ""),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (numeroAboville.length <= 3) 12.sp else 9.sp,
                        maxLines = 1
                    )
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    texte,
                    Modifier.weight(1f).clickable { onOuvrirRecherche(piste) },
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
                IconButton(onClick = { onSupprimer(piste) }, Modifier.size(30.dp)) {
                    Icon(Icons.Filled.Delete, contentDescription = "Supprimer", Modifier.size(16.dp))
                }
            }

            // Personne concernee : appui sur le nom = fiche (plus de bouton).
            if (pers != null) {
                Text(
                    titreCourt(pers) + " \u2013 " + pers.numeroAffiche(),
                    Modifier.fillMaxWidth().clickable { onOuvrirRecherche(piste) },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1
                )
            }

            // Zone de saisie libre unique pour la recherche en cours
            // GénéaPoche 9 : note LIÉE à la piste (piste.enCours),
            // exactement celle de la fiche.
            // v0.49 : etat local, la liaison directe piste.enCours ne rafraichissait pas le cadre.
            var noteJournal by remember(piste.id) { mutableStateOf(piste.enCours) }
            OutlinedTextField(
                value = noteJournal,
                onValueChange = { noteJournal = it },
                label = { Text("Recherche : pages, cotes, notes...") },
                minLines = 2,
                modifier = Modifier.fillMaxWidth()
            )
            Row(Modifier.fillMaxWidth()) {
                TextButton(onClick = {
                    if (noteJournal != piste.enCours) { piste.enCours = noteJournal; piste.enCoursDate = System.currentTimeMillis() }
                    onSauver()
                }) {
                    Text("Enregistrer la note")
                }
            }
            // v0.154 : ce qui est enregistre est horodate.
            if (piste.enCoursDate > 0L) Text(
                "Enregistr\u00E9e le " + formaterDateHeure(piste.enCoursDate),
                fontSize = 11.sp, color = Color.Gray
            )
            // v0.199 : recherche faite sans resultat -> registre des recherches negatives (champs preremplis).
            val modeleNeg = LocalModeleNegatives.current
            if (modeleNeg != null && lettreEvenement.isNotEmpty()) {
                var dialogueNeg by remember(piste.id) { mutableStateOf(false) }
                TextButton(onClick = { dialogueNeg = true }) { Text("Rien trouv\u00E9 : l'ajouter au registre") }
                if (dialogueNeg) DialogueNegative(
                    modeleNeg,
                    PreRemplissageNegatif(piste.lieu, piste.debut, piste.fin, lettreEvenement, piste.personneId),
                    onFermer = { dialogueNeg = false }
                )
            }
        }
    }
}







// ---------------------------------------------------------------- v0.138
// Bloc "Notes" : texte completement libre, enregistre (chiffre) apres une
// courte pause de frappe et a la sortie de l'ecran.
@Composable
fun BlocNotesLibres(texte: String, onChange: (String) -> Unit) {
    var local by remember { mutableStateOf(texte) }
    val ctxNotes = androidx.compose.ui.platform.LocalContext.current
    var horodate by remember { mutableStateOf(Stockage.lireDateNotesLibres(ctxNotes)) }
    val dernier = androidx.compose.runtime.rememberUpdatedState(local)
    val surChange = androidx.compose.runtime.rememberUpdatedState(onChange)
    val enregistre = androidx.compose.runtime.rememberUpdatedState(texte)
    LaunchedEffect(local) {
        kotlinx.coroutines.delay(700)
        if (local != enregistre.value) { surChange.value(local); horodate = Stockage.lireDateNotesLibres(ctxNotes) }
    }
    androidx.compose.runtime.DisposableEffect(Unit) {
        onDispose { if (dernier.value != enregistre.value) surChange.value(dernier.value) }
    }
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, CouleurGrisBord)
    ) {
        Column(Modifier.fillMaxWidth().padding(10.dp)) {
            Text("Notes", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            OutlinedTextField(
                value = local,
                onValueChange = { local = it },
                placeholder = { Text("Pistes, id\u00E9es, rappels\u2026 \u00E9crire librement.") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
            )
            // v0.154 : ce qui est enregistre est horodate.
            if (horodate > 0L) Text("Enregistr\u00E9 le " + formaterDateHeure(horodate), fontSize = 11.sp, color = Color.Gray)
        }
    }
}

// Une recherche sur une ligne ; le toucher deplie la carte complete.
@Composable
fun LigneRechercheCompacte(
    piste: Piste,
    personnes: List<Personne>,
    onSupprimer: (Piste) -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    onSauver: () -> Unit,
    onOuvrirRecherche: (Piste) -> Unit = { onOuvrirPersonne(it.personneId) }
) {
    var ouverte by remember(piste.id) { mutableStateOf(false) }
    val pers = personneParId(personnes, piste.personneId)
    val numero = pers?.numeroAffiche()?.ifEmpty { "?" } ?: "?"
    Column(Modifier.fillMaxWidth()) {
        Surface(
            Modifier.fillMaxWidth().padding(top = 3.dp),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surfaceContainer
        ) {
            Row(
                Modifier.fillMaxWidth().heightIn(min = 44.dp).clickable { ouverte = !ouverte }.padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(numero, Modifier.width(44.dp), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(textePisteActuel(piste, personnes), Modifier.weight(1f), fontSize = 13.sp, maxLines = 2)
                Text(if (ouverte) "\u25BC" else "\u25B6", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
            }
        }
        if (ouverte) {
            CarteRecherche(
                piste = piste, personnes = personnes, onSupprimer = onSupprimer,
                onOuvrirPersonne = onOuvrirPersonne, onSauver = onSauver,
                onOuvrirRecherche = onOuvrirRecherche
            )
        }
    }
}

private val RXJ_JMA = Regex("^(\\d{1,2})/(\\d{1,2})/(\\d{4})$")
private val RXJ_CP = Regex(", (\\d{5}|2[AB]\\d{3})(,|$)")


// v0.198 : etats familiaux etablis. Un etat « sans alliance » / « sans posterite » n'a de sens que
// tant qu'aucun conjoint / aucun enfant n'est enregistre : sinon il est perime et ignore.
fun Personne.sansAllianceEffectif(): Boolean = sansAlliance && conjoint == 0L && conjointsSupp.isEmpty()
fun Personne.sansPosteriteEffectif(): Boolean = sansPosterite && enfants.isEmpty()

// Applique un etat familial (cle « alliance » ou « posterite »). Renvoie un message de refus, ou null si
// l'etat a ete applique. Retirer un etat (valeur = false) est toujours permis.
fun appliquerEtatFamilial(p: Personne, cle: String, valeur: Boolean): String? {
    when (cle) {
        "alliance" -> {
            if (valeur && (p.conjoint != 0L || p.conjointsSupp.isNotEmpty())) {
                return "Retirer d\u2019abord le conjoint pour marquer \u00AB sans alliance \u00BB."
            }
            p.sansAlliance = valeur
        }
        "posterite" -> {
            if (valeur && p.enfants.isNotEmpty()) {
                return "Retirer d\u2019abord les enfants pour marquer \u00AB sans post\u00E9rit\u00E9 \u00BB."
            }
            p.sansPosterite = valeur
        }
        else -> return "\u00C9tat familial inconnu."
    }
    return null
}

// Efface les etats perimes (conjoint ou enfant ajoute apres coup). Renvoie le nombre de fiches corrigees.
fun nettoyerEtatsFamiliaux(personnes: List<Personne>): Int {
    var n = 0
    for (p in personnes) {
        var change = false
        if (p.sansAlliance && !p.sansAllianceEffectif()) { p.sansAlliance = false; change = true }
        if (p.sansPosterite && !p.sansPosteriteEffectif()) { p.sansPosterite = false; change = true }
        if (change) n++
    }
    return n
}
