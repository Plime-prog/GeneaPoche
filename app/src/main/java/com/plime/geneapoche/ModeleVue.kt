package com.plime.geneapoche

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// ---------------------------------------------------------------- Modele de vue
// G2-07 : l'ETAT de l'application vit ICI, pas dans des remember() de
// l'ecran : le modele de vue SURVIT a la rotation et au changement de
// theme (les donnees, la fiche ouverte et la pile de navigation ne sont
// pas perdues). Au verrouillage, AppEcran vide ces memes listes (G1-14).

// G3-19 : instantane des liens d'une personne avant sa suppression,
// pour pouvoir annuler (Snackbar "Annuler").
class LienAvant(
    val id: Long,
    val pere: Long,
    val mere: Long,
    val conjoint: Long,
    val conjointsSupp: List<Long>,
    val enfants: List<Long>
)

// G3-19 : tout ce que la suppression d'une personne a retire, pour
// pouvoir la restaurer integralement (personne, liens, pistes ; depuis
// la v0.83 les actes ne sont plus stockes dans l'application).
class AnnulationSuppression(
    val personne: Personne,
    val pistes: List<Piste>,
    val liens: List<LienAvant>,
    // v0.90 : citations de la personne supprimee (restaurees par Annuler).
    val citations: List<Citation> = emptyList()
)

class ModeleVueGeneaPoche : ViewModel() {
    val personnes = mutableStateListOf<Personne>()
    val pistes = mutableStateListOf<Piste>()
    // v0.90 : carnet de sources (sources reutilisables et citations).
    val sources = mutableStateListOf<Source>()
    val citations = mutableStateListOf<Citation>()
    // Sources lues dans un GEDCOM en attente de confirmation d'import.
    var importSources by mutableStateOf<List<Source>>(emptyList())
    var importCitations by mutableStateOf<List<Citation>>(emptyList())
    // Pile de navigation des fiches : retour = fiche precedemment ouverte
    // (la liste n'apparait qu'une fois la pile vide).
    val pileFiches = mutableStateListOf<Long>()
    // Reponse utilisateur (la croix ne fonctionnait pas) : une recherche
    // supprimee manuellement NE REVIENT PAS ; sa cle (personne|categorie)
    // est ignoree jusqu a ce que la donnee redevienne manquante.
    val categoriesIgnorees = mutableStateListOf<String>()
    var charge by mutableStateOf(false)
    var message by mutableStateOf("")
    var idOuvert by mutableStateOf(0L)
    var onglet by mutableStateOf(1)
    var editionOuverte by mutableStateOf(false)
    var editionCible by mutableStateOf<Personne?>(null)
    var pickerRole by mutableStateOf("")
    var confirmSuppression by mutableStateOf<Personne?>(null)
    var acteAConfirmer by mutableStateOf<ActeSaisie?>(null)
    var arbreCentre by mutableStateOf(0L)
    var sosaCujus by mutableStateOf(1L)
    var cujusDialogue by mutableStateOf(false)
    var cujusPreselec by mutableStateOf<Personne?>(null)
    // G2-04 : ce que l import GEDCOM a ignore (affiche avant remplacement).
    var importConfirme by mutableStateOf<List<Personne>?>(null)
    var importRapport by mutableStateOf(listOf<String>())
    var cujusEdite by mutableStateOf<Personne?>(null)
    var cujasOuvert by mutableStateOf(false)
    // v0.152 : fiche ouverte au moment du verrouillage, rouverte apres le PIN.
    var ficheAvantVerrou by mutableStateOf(0L)
    // G1-04 : fichiers dont NI le contenu NI la copie .bak ne se lisent :
    // l'enregistrement est bloque jusqu'a restauration (ne rien ecraser).
    var fichiersIllisibles by mutableStateOf(listOf<String>())
    var avertissementLectureFerme by mutableStateOf(false)
    var dialoguePin by mutableStateOf(false)
    var dialogueDelai by mutableStateOf(false)
    // G2-06 : indicateur d'occupation (image, GEDCOM, sauvegarde).
    var occupation by mutableStateOf("")
    // v0.163 : vrai pendant un travail long en arriere-plan (enregistrement apres import) :
    // un voile bloque les touches pour qu'aucune modification ne se melange au travail.
    var blocage by mutableStateOf(false)
    // G3-19 : derniere suppression annulable (Snackbar "Annuler").
    var annulation by mutableStateOf<AnnulationSuppression?>(null)
    // v0.175 : action d'annulation d'un enregistrement (evenement libre,
    // saisie rapide) : executee par le bouton Annuler du Snackbar.
    var annulationEnregistrement by mutableStateOf<(() -> Unit)?>(null)
    // v0.175 : date (ms) de la derniere sauvegarde .gpbak (rappel).
    var derniereSauvegarde by mutableStateOf(0L)
}
