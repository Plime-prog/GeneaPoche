package com.plime.geneapoche

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.reflect.KMutableProperty1
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.rememberCoroutineScope
import java.io.ByteArrayOutputStream



// ---------------------------------------------------------------- Etat de verrouillage

// v0.172 : au-dela de ce nombre de personnes, l'enregistrement declenche par un toucher se fait en arriere-plan.
const val SEUIL_ENREGISTREMENT_DIFFERE = 1000

// v0.255 : message unique quand un import est demand\u00E9 sur une base non vide.
const val MESSAGE_IMPORT_BASE_NON_VIDE = "Import impossible : la base n'est pas vide. Exporter une sauvegarde .gpbak, puis vider la base (Param\u00E9trages, menu GEDCOM, Vider la base) avant d'importer un GEDCOM."

class Verrou {
    var deverrouille by mutableStateOf(false)
    var dernierArret by mutableStateOf(0L)
    // v0.43 : un selecteur de fichiers (GEDCOM, .gpbak) est ouvert : le
    // retour dans l app NE REVERROUILLE PAS, sinon la purge memoire (G1-14)
    // viderait la base et l export ecrirait un fichier a 0 personne.
    var pickerOuvert = false
}

// ---------------------------------------------------------------- Activite

// G3-17 : calculateWindowSizeClass est experimental pour l'instant.
@OptIn(androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi::class)
class MainActivity : ComponentActivity() {
    val verrou = Verrou()

    // G1-14 : verrouillage aussi a l'extinction de l'ecran.
    private val recepteurEcran = object : android.content.BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: android.content.Intent?) {
            if (intent?.action == android.content.Intent.ACTION_SCREEN_OFF) {
                verrou.deverrouille = false
                Stockage.verrouillerStockage()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        DiagnosticBlocage.definirActif(true)
    }

    override fun onPause() {
        DiagnosticBlocage.definirActif(false)
        super.onPause()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        // G3-05 : ecran de demarrage aux couleurs de l'application,
        // puis bascule vers Theme.GeneaPoche (postSplashScreenTheme).
        installSplashScreen()
        super.onCreate(savedInstanceState)
        // v0.215 : demarrage a froid = memoire d'ecrans vierge (elle ne sert qu'a traverser un verrouillage ou une rotation).
        if (savedInstanceState == null) MemoireEcrans.valeurs.clear()
        Incidents.installer(this)
        Incidents.afficherAuDemarrage(this) // v0.208 : trace de l'arret precedent
        DiagnosticBlocage.lireHistoriqueAnr(this)
        DiagnosticBlocage.demarrerSentinelle(this)
        // G3-03 : affichage bord a bord ; les ecrans gerent les marges
        // (barre d'etat, barre de navigation, clavier) via les insets.
        enableEdgeToEdge()
        // FLAG_SECURE : captures d'ecran et apercu dans les recents interdits
        window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)
        registerReceiver(recepteurEcran, android.content.IntentFilter(android.content.Intent.ACTION_SCREEN_OFF))
        setContent {
            // v0.223 : plus de menu de theme ; l'application suit toujours le mode du systeme.
            // G3-17 : classe de taille de fenetre pour la mise en page
            // adaptative (liste sur deux colonnes en paysage/tablette).
            val classeTaille = androidx.compose.material3.windowsizeclass.calculateWindowSizeClass(this)
            val sombre = androidx.compose.foundation.isSystemInDarkTheme()
            MaterialTheme(
                colorScheme = if (sombre) PaletteGeneaPocheSombre else PaletteGeneaPoche,
                shapes = FormesGeneaPoche,
                typography = TypographieGeneaPoche
            ) {
                AppEcran(this, verrou, classeTaille)
                // v0.195 : encadre rouge d'alerte par-dessus tout (figeage, arret brutal precedent, erreur signalee).
                androidx.compose.runtime.LaunchedEffect(Unit) { AlerteErreur.verifierAuDemarrage(this@MainActivity) }
                AlerteErreurUi()
            }
        }
    }

    override fun onStop() {
        super.onStop()
        verrou.dernierArret = System.currentTimeMillis()
    }

    override fun onStart() {
        super.onStart()
        // G1-14 : delai de reverrouillage reglable (immediat par defaut).
        val delai = Stockage.lireDelaiVerrouillage(this)
        val d = verrou.dernierArret
        if (!verrou.pickerOuvert &&
            (delai == 0L || (d > 0L && System.currentTimeMillis() - d > delai))
        ) {
            verrou.deverrouille = false
            // La cle maitre quitte la memoire des le verrouillage (G1-01).
            Stockage.verrouillerStockage()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            unregisterReceiver(recepteurEcran)
        } catch (e: Exception) {
            // deja desenregistre
        }
    }
}

// ---------------------------------------------------------------- Ecran principal

@Composable
fun AppEcran(
    ctx: Context,
    verrou: Verrou,
    classeTaille: androidx.compose.material3.windowsizeclass.WindowSizeClass
) {
    // G2-07 : l'ETAT de l'application vit dans le modele de vue, qui SURVIT
    // a la rotation et au changement de theme ; les alias locaux ci-dessous
    // gardent les memes noms que le reste du code utilise deja.
    val modele: ModeleVueGeneaPoche = viewModel()
    val personnes = modele.personnes
    val pistes = modele.pistes
    val sources = modele.sources
    val citations = modele.citations
    val pileFiches = modele.pileFiches
    // v0.78 : paires de doublons "gardees les deux" (decision definitive,
    // persistee) : elles restent hors du diagnostic de l'arbre.
    var doublonsGardes by remember { mutableStateOf(Stockage.lireDoublonsGardes(ctx)) }
    // v0.88 : anomalies a verifier que l'utilisateur a choisi d'ignorer.
    var anomaliesIgnorees by remember { mutableStateOf(Stockage.lireAnomaliesIgnorees(ctx)) }
    // v0.138 : bloc Notes libre (onglet Recherches).
    var notesLibres by remember { mutableStateOf("") } // v0.187 : lu apres le deverrouillage
    // v0.185 : carnets de notes (menu Journal > Notes), partages par toute l'application.
    val modeleNotes = remember { ModeleNotes(ctx) }
    // v0.199 : registre des recherches negatives (chiffre, charge au deverrouillage).
    val modeleNegatives = remember { ModeleNegatives(ctx) }
    // G\u00E9n\u00E9aPoche 12 (12.1) : sauvegarde automatique .gpbak dans un
    // dossier choisi apr\u00E8s N modifications + cl\u00E9 de r\u00E9cup\u00E9ration.
    var dossierSauvegarde by remember { mutableStateOf(Stockage.lireDossierSauvegarde(ctx)) }
    var seuilSauvegarde by remember { mutableStateOf(Stockage.lireSeuilSauvegarde(ctx)) }
    var cleRecuperation by remember { mutableStateOf("") }
    // G\u00E9n\u00E9aPoche 12 (12.2) : import d'un GEDCOM chiffr\u00E9 (.gpged) et
    // rappel de suppression du dernier fichier export\u00E9/partag\u00E9.
    var importChiffreUri by remember { mutableStateOf<Uri?>(null) }
    var phraseImportChiffre by remember { mutableStateOf("") }
    var rappelPartageFerme by remember { mutableStateOf(false) }
    val categoriesIgnorees = modele.categoriesIgnorees
    var charge by modele::charge
    var aPin by remember { mutableStateOf(false) }
    var message by modele::message
    // v0.175 : date de la derniere sauvegarde .gpbak (rappel du menu GEDCOM).
    modele.derniereSauvegarde = Stockage.lireDerniereSauvegarde(ctx)
    var idOuvert by modele::idOuvert
    var onglet by modele::onglet
    var editionOuverte by modele::editionOuverte
    var editionCible by modele::editionCible
    var pickerRole by modele::pickerRole
    var confirmSuppression by modele::confirmSuppression
    var acteAConfirmer by modele::acteAConfirmer
    var arbreCentre by modele::arbreCentre
    var sosaCujus by modele::sosaCujus
    var cujusDialogue by modele::cujusDialogue
    var cujusPreselec by modele::cujusPreselec
    var importConfirme by modele::importConfirme
    var importRapport by modele::importRapport
    var cujusEdite by modele::cujusEdite
    var cujasOuvert by modele::cujasOuvert
    var fichiersIllisibles by modele::fichiersIllisibles
    var avertissementLectureFerme by modele::avertissementLectureFerme
    var dialoguePin by modele::dialoguePin
    var dialogueDelai by modele::dialogueDelai
    // G3-02 : dialogue de choix du theme (clair / sombre / systeme).
    var occupation by modele::occupation
    val scopeTravail = rememberCoroutineScope()

    // G5 : cache des derniers textes JSON ecrits sur disque. enregistrer()
    // compare le texte courant au cache et ne reecrit (chiffrement AES, ecriture
    // durable, relecture, rotation .bak) QUE les fichiers reellement changes :
    // une simple coche de temoin ne recalcule plus rien et ne reecrit rien.
    val derniersJson = remember { mutableMapOf<String, String>() }

    // Recopie structurelle des listes : force Compose a rafraichir l'affichage
    // meme quand une Personne est modifiee en place (correctif mise a jour immediate).
    fun rafraichirTout() {
        val cp = personnes.toList()
        personnes.clear()
            IndexPersonnes.invalider()
        personnes.addAll(cp)
            IndexPersonnes.invalider()
        val cq = pistes.toList()
        pistes.clear()
        pistes.addAll(cq)
        val cs = sources.toList()
        sources.clear()
        sources.addAll(cs)
        val cc = citations.toList()
        citations.clear()
        citations.addAll(cc)
    }

    // v0.90 : remplace le carnet de sources par le contenu lu au stockage.
    fun appliquerCatalogue(rs: Stockage.ResultatLecture<Any>) {
        sources.clear()
        citations.clear()
        rs.liste.forEach { e ->
            if (e is Source) sources.add(e) else if (e is Citation) citations.add(e)
        }
    }

    // G1-13 : une recherche resolsee portant une note ne disparait jamais sans
    // filet : la note est recopiee dans les notes libres de la personne.
    // Seules les recherches SANS note sont supprimees sans question.
    fun conserverNote(piste: Piste) {
        val note = piste.enCours.trim()
        if (note.isEmpty()) return
        val pers = personneParId(personnes, piste.personneId) ?: return
        pers.notesLibres = (if (pers.notesLibres.isBlank()) note else pers.notesLibres + "\n" + note).trim()
    }

    // Synchronise le journal avec les donnees manquantes (grisees dans les fiches) :
    // une recherche dont la donnee est maintenant presente (saisie ou image) est
    // SUPPRIMEE (plus aucun archivage, plus aucun historique) ; chaque donnee
    // manquante sans recherche ouverte en obtient une.
    fun completerJournal(personnesTouchees: Set<Long>? = null) {
        if (!charge) return
        val maintenant = System.currentTimeMillis()
        val aRetirer = mutableListOf<Piste>()
        val suggestionsMemo = HashMap<Long, Set<String>>()  // v0.169 : une fois par personne
        val negs = modeleNegatives.liste.toList()  // v0.199 : recherches deja faites sans resultat
        pistes.filter { !it.faite }.forEach { ps ->
            // G2-17 : les rapports d'integrite restent dans le journal
            // jusqu'a leur suppression manuelle.
            if (ps.categorie == "controle") return@forEach
            // v0.200 : les lignes du tableau de bord des recherches (categorie « tab:... ») ne sont jamais retirees.
            if (ps.categorie.startsWith(TableauRecherches.PREFIXE) || ps.categorie.startsWith("obs:")) return@forEach
            // G5 : synchronisation limitee aux personnes touchees quand
            // l'appelant le precise (une coche ne rescanne pas toute la base).
            if (personnesTouchees != null && ps.personneId !in personnesTouchees) return@forEach
            val pers = personneParId(personnes, ps.personneId)
            // Les pistes de validation (coche negative d'une information)
            // restent ouvertes jusqu'a re-validation manuelle.
            if (ps.categorie.startsWith("verif_") && pers != null) return@forEach
            val encoreManquante = pers != null &&
                suggestionsMemo.getOrPut(pers.id) { RegistreNegatif.suggestionsFiltrees(pers, personnes, negs).map { it.cle }.toHashSet() }
                    .contains(ps.categorie)
            if (pers == null || !encoreManquante) {
                aRetirer.add(ps)
            }
        }
        aRetirer.forEach { conserverNote(it) }
        pistes.removeAll(aRetirer)
        // G5 : creation PAR LOT (une seule ecriture de preferences pour tous
        // les identifiants, au lieu d'un commit par piste sur le thread UI).
        val aCreer = mutableListOf<Pair<Long, Suggestion>>()
        // v0.169 : categories deja ouvertes, indexees UNE fois par personne (avant : la liste des
        // pistes etait reparcourue pour chaque personne = n x n, gel a la suppression d'une
        // personne dans une grande base).
        val categoriesParPersonne = HashMap<Long, MutableSet<String>>()
        for (ps in pistes.toList()) if (!ps.faite) categoriesParPersonne.getOrPut(ps.personneId) { HashSet() }.add(ps.categorie)
        personnes.filter { personnesTouchees == null || it.id in personnesTouchees!! }.forEach { p ->
            val existantes: Set<String> = categoriesParPersonne[p.id] ?: emptySet()
            RegistreNegatif.suggestionsFiltrees(p, personnes, negs).forEach { s ->
                if (categoriesIgnorees.contains(p.id.toString() + "|" + s.cle)) return@forEach
                if (s.cle !in existantes) aCreer.add(p.id to s)
            }
        }
        val ids = if (aCreer.isEmpty()) listOf() else Stockage.prochainIds(ctx, aCreer.size)
        aCreer.forEachIndexed { i, (personneId, s) ->
            pistes.add(
                Piste(
                    id = ids[i],
                    texte = s.titre,
                    personneId = personneId,
                    creation = maintenant,
                    type = "A",
                    categorie = s.cle,
                    priorite = prioriteParDefaut(personneParId(personnes, personneId), s.cle),
                    lieu = s.lieu,
                    dept = s.dept,
                    debut = s.debut,
                    fin = s.fin
                )
            )
        }
        // v0.181 : mise a niveau UNIQUE des priorites des recherches deja creees (actes non enregistres et
        // Sosas en priorite haute) ; les priorites choisies par l'utilisateur ne sont jamais touchees.
        if (personnesTouchees == null && !Stockage.prioritesMigrees(ctx)) {
            appliquerPrioritesParDefaut(pistes, personnes)
            Stockage.marquerPrioritesMigrees(ctx)
        }
        // v0.209 : bascule unique de toutes les priorites selon le rang (Sosa haute, lateraux normale, autres basse).
        if (personnesTouchees == null && !Stockage.prioritesRangMigrees(ctx)) {
            appliquerPrioritesSelonRang(pistes, personnes)
            Stockage.marquerPrioritesRangMigrees(ctx)
        }
        // v0.252 : bascule unique selon le nouveau classement (6 indicateurs des Sosa en haute, accessoires et
        // collateraux en basse) ; les recherches deja modifiees par l'utilisateur ne sont pas touchees.
        if (personnesTouchees == null && !Stockage.prioritesClassementMigrees(ctx)) {
            appliquerPrioritesSelonClassement(pistes, personnes)
            Stockage.marquerPrioritesClassementMigrees(ctx)
        }
    }

    // G\u00E9n\u00E9aPoche 12 (12.1) : sauvegarde automatique. La copie .gpbak
    // est chiffr\u00E9e par la CL\u00C9 DE R\u00C9CUP\u00C9RATION g\u00E9n\u00E9r\u00E9e par
    // l'application (20 caract\u00E8res sans caract\u00E8res ambigus), affich\u00E9e
    // une fois \u00E0 l'activation et \u00E0 imprimer hors de l'appareil.
    fun genererCleRecuperation(): String {
        val alphabet = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
        val alea = java.security.SecureRandom()
        return (0 until 4).map {
            (0 until 5).map { alphabet[alea.nextInt(alphabet.length)] }.joinToString("")
        }.joinToString("-")
    }

    // Copie .gpbak automatique dans le dossier choisi (DocumentsContract :
    // l'URI du dossier b\u00E9n\u00E9ficie d'une permission persistable, aucune
    // autorisation manifeste). Lanc\u00E9e \u00E0 l'activation et au franchissement
    // du seuil de N modifications.
    fun sauvegardeAuto() {
        val dossierTxt = dossierSauvegarde
        if (dossierTxt.isEmpty()) return
        val phrase = Stockage.lirePhraseSauvegarde(ctx)
        if (phrase.isEmpty()) return
        val persC = personnes.toList()
        val pisC = pistes.toList()
        val srcC = sources.toList()
        val citC = citations.toList()
        val notesC = notesLibres
        val carnetsC = modeleNotes.versJson()
        val negativesC = modeleNegatives.versJson()
        occupation = "Sauvegarde automatique\u2026"
        scopeTravail.launch(Dispatchers.IO) {
            try {
                val arbre = Uri.parse(dossierTxt)
                // v0.246 : createDocument attend l'URI d'un DOCUMENT (le dossier), pas
                // celle de l'ARBRE donnee par le selecteur de dossier (« invalid URI »).
                val parent = if (android.provider.DocumentsContract.isTreeUri(arbre)) {
                    android.provider.DocumentsContract.buildDocumentUriUsingTree(
                        arbre, android.provider.DocumentsContract.getTreeDocumentId(arbre)
                    )
                } else arbre
                // v0.246 : heure complete (secondes) : deux sauvegardes d'une meme minute ne se heurtent plus.
                val horodatage = java.time.LocalDateTime.now()
                    .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"))
                val uri = android.provider.DocumentsContract.createDocument(
                    ctx.contentResolver, parent, "application/octet-stream",
                    "GeneaPoche-sauvegarde-" + horodatage + ".gpbak"
                )
                var ok = false
                if (uri != null) {
                    ok = Sauvegarde.exporter(ctx, uri, phrase, persC, pisC, srcC, citC, notesC, carnetsC, negativesC)
                }
                withContext(Dispatchers.Main) {
                    Stockage.razCompteurSauvegarde(ctx)
                    // v0.175 : la sauvegarde automatique compte aussi dans le rappel.
                    if (ok) { Stockage.noterDerniereSauvegarde(ctx); modele.derniereSauvegarde = System.currentTimeMillis() }
                    message = if (ok)
                        "Sauvegarde automatique cr\u00E9\u00E9e dans le dossier choisi (restauration : cl\u00E9 de r\u00E9cup\u00E9ration)."
                    else
                        "\u00C9chec de la sauvegarde automatique (dossier inaccessible ?)."
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec de la sauvegarde automatique.") }
            } finally {
                withContext(Dispatchers.Main) { occupation = "" }
            }
        }
    }

    // Activation depuis le dialogue : permission persistable sur le dossier,
    // g\u00E9n\u00E9ration de la cl\u00E9 de r\u00E9cup\u00E9ration si elle n'existe pas encore,
    // puis PREMI\u00C8RE sauvegarde imm\u00E9diate (l'utilisateur voit que \u00E7a marche).
    fun activerSauvegardeAuto(uri: Uri) {
        try {
            ctx.contentResolver.takePersistableUriPermission(
                uri,
                android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION or
                    android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            )
        } catch (e: Exception) {
            // Permission d\u00E9j\u00E0 prise ou non persistable : on continue.
        }
        Stockage.ecrireDossierSauvegarde(ctx, uri.toString())
        dossierSauvegarde = uri.toString()
        var phrase = Stockage.lirePhraseSauvegarde(ctx)
        if (phrase.isEmpty()) {
            phrase = genererCleRecuperation()
            if (!Stockage.ecrirePhraseSauvegarde(ctx, phrase)) {
                message = "\u00C9chec de la cr\u00E9ation de la cl\u00E9 de r\u00E9cup\u00E9ration."
                return
            }
            cleRecuperation = phrase
            message = "Sauvegarde automatique activ\u00E9e : IMPRIMER la cl\u00E9 de r\u00E9cup\u00E9ration affich\u00E9e."
        }
        Stockage.razCompteurSauvegarde(ctx)
        sauvegardeAuto()
    }

    fun desactiverSauvegardeAuto() {
        Stockage.effacerDossierSauvegarde(ctx)
        dossierSauvegarde = ""
        cleRecuperation = ""
        message = "Sauvegarde automatique d\u00E9sactiv\u00E9e (la cl\u00E9 de r\u00E9cup\u00E9ration reste valable pour les fichiers d\u00E9j\u00E0 cr\u00E9\u00E9s)."
    }

    fun reglerSeuilSauvegarde(n: Int) {
        val v = n.coerceIn(5, 500)
        Stockage.ecrireSeuilSauvegarde(ctx, v)
        seuilSauvegarde = v
    }

    fun enregistrerDirect(recalculNumerotation: Boolean = true, personnesTouchees: Set<Long>? = null): Boolean {
        // G1-04 : donnees illisibles -> AUCUNE sauvegarde, ne rien ecraser.
        if (fichiersIllisibles.isNotEmpty()) {
            message = "Donn\u00E9es illisibles : enregistrement bloqu\u00E9 (restaurer la copie .bak)."
            return false
        }
        // G\u00E9n\u00E9aPoche 5 : communes et d\u00E9partements normalis\u00E9s
        // syst\u00E9matiquement \u00E0 chaque enregistrement (saisie, \u00E9dition,
        // import : aucune \u00E9chapatoire).
        personnes.forEach { normaliserLieux(it) }
        // v0.152 : dates approximatives de naissance et de deces deduites des autres fiches.
        completerDatesApproximatives(personnes)
        // Numerotation Sosa / d'Aboville recalculee seulement quand la
        // structure des liens peut avoir change (creation, rattachement,
        // suppression) : une simple coche n'est plus un recalcul complet (G5).
        if (recalculNumerotation) {
            val cujusId = Stockage.lireIdCujus(ctx).takeIf { id -> personnes.any { it.id == id } }
                ?: personnes.firstOrNull { it.sosa.trim() == sosaCujus.toString() }?.id
                ?: personnes.firstOrNull()?.id
                ?: 0L
            renumeroter(personnes, cujusId, sosaCujus)
        }
        nettoyerEtatsFamiliaux(personnes)  // v0.198 : etats perimes (conjoint/enfant ajoute apres coup)
        completerJournal(personnesTouchees)
        // G5 : serialisation puis comparaison au cache : seuls les fichiers
        // dont le texte a change sont rechiffres et reecrits sur le disque.
        fun texteJson(serialiser: (org.json.JSONArray) -> Unit): String? {
            return try {
                val tableau = org.json.JSONArray()
                serialiser(tableau)
                tableau.toString()
            } catch (e: Exception) {
                null
            }
        }
        // 12.1 : vrai seulement si un fichier a REELLEMENT ete reecrit
        // (le compteur de modifications ne compte pas les coches sans ecriture).
        var ecritFichier = false
        fun ecrireSiChange(cle: String, texte: String?, ecrire: (String) -> Boolean): Boolean {
            if (texte == null) return false
            if (derniersJson[cle] == texte) return true
            val ok = ecrire(texte)
            if (ok) {
                derniersJson[cle] = texte
                ecritFichier = true
            }
            return ok
        }
        val ok1 = ecrireSiChange(
            "personnes",
            texteJson { t -> personnes.forEach { t.put(it.versJson()) } }
        ) { Stockage.sauverTextePersonnes(ctx, it) }
        val ok2 = ecrireSiChange(
            "journal",
            texteJson { t -> pistes.forEach { t.put(it.versJson()) } }
        ) { Stockage.sauverTexteJournal(ctx, it) }
        // v0.90 : carnet de sources ; les citations dont la personne ou la
        // source n'existe plus sont purgees a l'ecriture.
        val ok3 = ecrireSiChange(
            "sources",
            try {
                catalogueVersTexte(
                    sources.toList(),
                    citationsValides(citations.toList(), sources.toList(), personnes.toList())
                )
            } catch (e: Exception) {
                null
            }
        ) { Stockage.sauverTexteSources(ctx, it) }
        rafraichirTout()
        // G2-05 : message distinct selon le fichier en echec.
        message = when {
            ok1 && ok2 && ok3 -> ""
            !ok1 -> "\u00C9chec de l'enregistrement des personnes."
            !ok2 -> "\u00C9chec de l'enregistrement du journal."
            !ok3 -> "\u00C9chec de l'enregistrement des sources."
            else -> ""
        }
        // 12.1 : compteur de modifications -> sauvegarde automatique .gpbak
        // dans le dossier choisi, ou simple rappel si aucun dossier.
        if (ok1 && ok2 && ok3 && ecritFichier) {
            Stockage.incrementerCompteurSauvegarde(ctx)
            if (Stockage.lireCompteurSauvegarde(ctx) >= Stockage.lireSeuilSauvegarde(ctx)) {
                if (dossierSauvegarde.isNotEmpty()) {
                    sauvegardeAuto()
                } else {
                    Stockage.razCompteurSauvegarde(ctx)
                    message = "Modifications enregistr\u00E9es : penser \u00E0 faire une sauvegarde chiffr\u00E9e (.gpbak, param\u00E9trages)."
                }
            }
        }
        return ok1 && ok2 && ok3
    }

    // v0.172 : avec une GRANDE base (plus de 1 000 personnes), un enregistrement declenche par un
    // toucher (saisie d'un mariage, d'une fiche...) reconstruisait tout le JSON sur le fil principal et
    // figeait l'ecran plus de 4 s. Il se fait maintenant hors du fil principal, sous le voile anti-touches,
    // les enregistrements se suivant un par un (verrou). Une base normale (146 personnes) garde
    // l'enregistrement immediat d'avant, sans aucun changement. En mode differe, le resultat est
    // optimiste (true) : un echec s'affiche ensuite dans le message habituel.
    val verrouEnregistrement = remember { Mutex() }
    val enregistrementsEnCours = remember { java.util.concurrent.atomic.AtomicInteger(0) }

    fun enregistrer(recalculNumerotation: Boolean = true, personnesTouchees: Set<Long>? = null): Boolean {
        VersionDonnees.bump()
        val surFilPrincipal = android.os.Looper.myLooper() == android.os.Looper.getMainLooper()
        if (!surFilPrincipal || personnes.size <= SEUIL_ENREGISTREMENT_DIFFERE) {
            return enregistrerDirect(recalculNumerotation, personnesTouchees)
        }
        enregistrementsEnCours.incrementAndGet()
        modele.blocage = true
        scopeTravail.launch(Dispatchers.Default) {
            try {
                verrouEnregistrement.withLock { enregistrerDirect(recalculNumerotation, personnesTouchees) }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec de l'enregistrement.") }
            } finally {
                withContext(Dispatchers.Main) {
                    if (enregistrementsEnCours.decrementAndGet() <= 0) modele.blocage = false
                    VersionDonnees.bump()
                }
            }
        }
        return true
    }

    // G2-17 : controle d'integrite des liens familiaux (chargement, import,
    // restauration). Les anomalies sont reparees par verifierLiens() et le
    // RAPPORT est consigne dans le journal de recherches (categorie
    // "controle", supprimable a la main, jamais purge automatiquement).
    // G2-18 : le compteur d'identifiants est aligne sur le maximum existant
    // (import, restauration) et les images chiffrees orphelines sont purges.
    fun verifierLiensEtRapporter() {
        val maxId = maxOf(
            personnes.maxOfOrNull { it.id } ?: 0L,
            pistes.maxOfOrNull { it.id } ?: 0L,
            maxIdCatalogue(sources.toList(), citations.toList())
        )
        Stockage.alignerCompteur(ctx, maxId)
        var rapports = verifierLiens(personnes)
        rapports.forEach { r ->
            val nouvelId = Stockage.prochainId(ctx)
            pistes.add(
                Piste(
                    id = nouvelId,
                    texte = r,
                    creation = System.currentTimeMillis(),
                    type = "A",
                    categorie = "controle"
                )
            )
        }
    }

    // G1-04 : restauration explicite depuis la copie .bak des fichiers
    // illisibles, puis rechargement complet. L'enregistrement redevient
    // possible seulement si tout est de nouveau lisible.
    fun restaurerDepuisBak() {
        fichiersIllisibles.forEach { nom -> Stockage.restaurerBak(ctx, nom) }
        derniersJson.clear()
        personnes.clear()
            IndexPersonnes.invalider()
        pistes.clear()
        val rp = Stockage.charger(ctx)
        val rj = Stockage.chargerJournal(ctx)
        val rs = Stockage.chargerSources(ctx)
        personnes.addAll(rp.liste)
            IndexPersonnes.invalider()
        pistes.addAll(rj.liste)
        appliquerCatalogue(rs)
        fichiersIllisibles = listOf(rp, rj, rs).filter { it.illisible }.map { it.nom }
        if (fichiersIllisibles.isEmpty()) {
            verifierLiensEtRapporter()
            completerJournal()
            message = "Base restaur\u00E9e depuis la copie .bak."
        } else {
            message = "Restauration impossible : aucune copie .bak lisible."
        }
        rafraichirTout()
    }

    fun supprimer(p: Personne) {
        // G3-19 : capture complete avant suppression, pour le Snackbar
        // "Annuler" (la restauration remet tout, images chiffrees comprise).
        val liensAvant = capturerLiensAvant(personnes, p.id)
        val pistesRetirees = pistes.filter { it.personneId == p.id }.toList()
        // v0.90 : les citations de la personne partent avec elle (Annuler les rend).
        val citationsRetirees = citations.filter { it.personneId == p.id }.toList()
        modele.annulation = AnnulationSuppression(
            personne = p,
            pistes = pistesRetirees,
            liens = liensAvant,
            citations = citationsRetirees
        )
        citations.removeAll(citationsRetirees)
        personnes.remove(p)
            IndexPersonnes.invalider()
        detacherReferences(personnes, p.id)
        // G2-19 : les pistes de la personne supprimee disparaissent avec
        // elle (aucune reference orpheline ne subsiste dans le journal).
        pistes.retirerSi { it.personneId == p.id }
        pileFiches.removeAll { it == p.id }
        if (idOuvert == p.id) idOuvert = 0L
        // v0.170 : l'enregistrement complet se fait hors du fil principal (voile anti-touches).
        modele.blocage = true
        scopeTravail.launch(Dispatchers.Default) {
            try {
                enregistrer()
            } finally {
                withContext(Dispatchers.Main) { modele.blocage = false }
            }
        }
        // G3-19 : la chaine exacte declenche le bouton "Annuler" du Snackbar.
        message = "Personne supprim\u00E9e."
    }

    // G3-19 : restaure integralement la personne supprimee si l'utilisateur
    // touche "Annuler" dans le Snackbar (meme identifiants : le compteur
    // G2-18 est strictement croissant, aucun conflit possible).
    fun annulerSuppression() {
        val a = modele.annulation ?: return
        personnes.add(a.personne)
            IndexPersonnes.invalider()
        restaurerLiens(personnes, a.liens)
        pistes.addAll(a.pistes)
        citations.addAll(a.citations)
        modele.annulation = null
        enregistrer()
        message = "Suppression annul\u00E9e."
    }

    // v0.175 : bouton Annuler apres un enregistrement (evenement libre,
    // saisie rapide) : la fonction d'annulation est posee par
    // enregistrerActe et executee ici via le Snackbar.
    fun annulerEnregistrement() {
        val f = modele.annulationEnregistrement ?: return
        modele.annulationEnregistrement = null
        f()
    }

    fun lier(role: String, cibleId: Long) {
        val p = personneParId(personnes, idOuvert) ?: return
        val cible = personneParId(personnes, cibleId) ?: return
        when (role) {
            // Aucun numero n'est affecte a la main ici : la numerotation
            // Sosa / d'Aboville est recalculee en entier par enregistrer()
            // -> renumeroter() (sources uniques, mise a jour immediate).
            "pere" -> p.pere = cibleId
            "mere" -> p.mere = cibleId
            "conjoint" -> {
                p.conjoint = cibleId
                cible.conjoint = p.id
            }
            "conjointsupp" -> {
                if (cibleId != p.conjoint && !p.conjointsSupp.contains(cibleId)) {
                    p.conjointsSupp.add(cibleId)
                }
                if (p.id != cible.conjoint && !cible.conjointsSupp.contains(p.id)) {
                    cible.conjointsSupp.add(p.id)
                }
            }
            "enfant" -> {
                // G\u00E9n\u00E9aPoche 10 : COH\u00C9RENCE, l'enfant ne na\u00EEt pas avant son parent.
                // GeneaPoche 11 : UNE SEULE regle (incoherenceParente),
                // le conjoint connu est teste au meme titre.
                incoherenceParente(p, cible.dateNaissance)?.let { message = it; pickerRole = ""; return }
                val conjointL = personneParId(personnes, p.conjoint)
                if (conjointL != null) incoherenceParente(conjointL, cible.dateNaissance)?.let { message = it; pickerRole = ""; return }
                p.enfants.add(cibleId)
                if (p.sexe == "F") {
                    if (cible.mere == 0L) cible.mere = p.id
                    if (cible.pere == 0L && p.conjoint != 0L) cible.pere = p.conjoint
                } else {
                    if (cible.pere == 0L) cible.pere = p.id
                    if (cible.mere == 0L && p.conjoint != 0L) cible.mere = p.conjoint
                }
            }
        }
        enregistrer()
        pickerRole = ""
    }

    // Saisie d'un nouveau mariage depuis la fiche : cree/ouvre le bloc
    // Mariage, renseigne date et lieu, puis rattache le conjoint.
    // CONTROLE ANTI-DOUBLON : si le nom + pr\u00E9noms matchent une fiche
    // existante (insensible \u00E0 la casse), elle est synchronis\u00E9e, jamais
    // recr\u00E9\u00E9e ; si le conjoint est d\u00E9j\u00E0 li\u00E9, rien ne se duplique.
    // v0.61 : cle de comparaison d'un nom - insensible a la casse, aux
    // accents et aux separateurs (espace, tiret, apostrophe). FINI les
    // doublons crees par une simple correction d'orthographe.
    // v0.99 : delegue aux fonctions pures de LogiqueActe.kt (testees sur JVM).
    fun cle(s: String): String = cleNom(s)

    // Prenoms compares SANS ORDRE ("Marie Jeanne" = "Jeanne Marie").
    fun clePrenoms(s: String): String = clePrenomsNom(s)

    fun ajouterMariage(nom: String, prenoms: String, date: String, commune: String, dept: String) {
        val p = personneParId(personnes, idOuvert) ?: return
        val snapP = snapMariage(p)  // v0.158
        if (!p.blocsOuverts.contains("mariage")) p.blocsOuverts.add("mariage")
        if (p.dateMariage.isBlank() && date.isNotBlank()) p.dateMariage = dateGreg(date)
        if (p.lieuMariage.isBlank() && commune.isNotBlank()) p.lieuMariage = commune
        if (p.deptMariage.isBlank() && dept.isNotBlank()) p.deptMariage = dept
        val n = nom.trim()
        val pr = prenoms.trim()
        if (n.isEmpty() && pr.isEmpty()) {
            enregistrer()
            return
        }
        val existante = personnes.firstOrNull { q ->
            q.id != p.id &&
            cle(q.nom) == cle(n) &&
            clePrenoms(q.prenoms) == clePrenoms(pr)
        }
        var cible: Personne
        if (existante != null) {
            if (existante.id == p.conjoint || p.conjointsSupp.contains(existante.id)) {
                message = "Ce conjoint est d\u00E9j\u00E0 li\u00E9 \u00E0 " + p.titre() + " : fiche synchronis\u00E9e, aucun doublon cr\u00E9\u00E9."
                enregistrer()
                return
            }
            cible = existante
        } else {
            val nouvelle = Personne(
                id = Stockage.prochainId(ctx),
                nom = n,
                prenoms = pr,
                sexe = if (p.sexe == "M") "F" else if (p.sexe == "F") "M" else ""
            )
            personnes.add(nouvelle)
            IndexPersonnes.invalider()
            cible = nouvelle
        }
        // v0.158 : principal pour chacun s'il n'en a pas, supplementaire sinon ; les champs de
        // mariage d'une personne qui a deja un autre conjoint principal vont dans l'union.
        if (p.conjoint == 0L) p.conjoint = cible.id
        else if (!p.conjointsSupp.contains(cible.id) && p.conjoint != cible.id) p.conjointsSupp.add(cible.id)
        if (cible.conjoint == 0L) cible.conjoint = p.id
        else if (!cible.conjointsSupp.contains(p.id) && cible.conjoint != p.id) cible.conjointsSupp.add(p.id)
        rangerRemariage(p, snapP, cible)
        val uP = p.infoUnion(cible.id)
        val dMar = if (p.conjoint == cible.id) p.dateMariage else uP?.date.orEmpty()
        val lMar = if (p.conjoint == cible.id) p.lieuMariage else uP?.lieu.orEmpty()
        val pMar = if (p.conjoint == cible.id) p.deptMariage else uP?.dept.orEmpty()
        if (cible.conjoint == p.id) {
            if (cible.dateMariage.isBlank() && dMar.isNotBlank()) cible.dateMariage = dMar
            if (cible.lieuMariage.isBlank() && lMar.isNotBlank()) cible.lieuMariage = lMar
            if (cible.deptMariage.isBlank() && pMar.isNotBlank()) cible.deptMariage = pMar
        } else if (dMar.isNotBlank() || lMar.isNotBlank()) {
            val uc = cible.infoUnion(p.id, true)!!
            if (uc.date.isBlank()) uc.date = dMar
            if (uc.lieu.isBlank()) uc.lieu = lMar
            if (uc.dept.isBlank()) uc.dept = pMar
        }
        enregistrer()
    }

    // Saisie d'un nouvel enfant depuis la fiche : CONTROLE ANTI-DOUBLON
    // (nom + pr\u00E9noms, insensible \u00E0 la casse) et synchronisation avec la
    // fiche existante, sinon cr\u00E9ation et rattachement p\u00E8re/m\u00E8re.
    fun ajouterEnfant(nom: String, prenoms: String, sexe: String, dateNaissance: String) {
        val p = personneParId(personnes, idOuvert) ?: return
        val n = nom.trim()
        val pr = prenoms.trim()
        if (n.isEmpty() && pr.isEmpty()) return
        val existant = personnes.firstOrNull { q ->
            q.id != p.id &&
            cle(q.nom) == cle(n) &&
            clePrenoms(q.prenoms) == clePrenoms(pr) &&
            // v0.77 : vrai doublon = aussi la même date de naissance ; une
            // date différente = homonyme, une nouvelle fiche est créée.
            (q.dateNaissance.isBlank() || dateNaissance.isBlank() ||
                dateGreg(dateNaissance) == q.dateNaissance)
        }
        // GeneaPoche 11 (bug enfant ne avant parent) : coherence verifiee
        // AVANT toute creation - aucun refus ne laisse de fiche orpheline,
        // l'enfant EXISTANT deja date avant le parent est refuse aussi,
        // et le CONJOINT connu est teste au meme titre que la personne.
        val dateEff = existant?.dateNaissance?.takeIf { it.isNotBlank() } ?: dateGreg(dateNaissance)
        incoherenceParente(p, dateEff)?.let { message = it; return }
        val autreParentAj = personneParId(personnes, p.conjoint)
        if (autreParentAj != null) incoherenceParente(autreParentAj, dateEff)?.let { message = it; return }
        val enfant: Personne
        if (existant != null) {
            if (p.enfants.contains(existant.id)) {
                message = "Cet enfant est d\u00E9j\u00E0 li\u00E9 \u00E0 " + p.titre() + " : fiche synchronis\u00E9e, aucun doublon cr\u00E9\u00E9."
                return
            }
            enfant = existant
        } else {
            enfant = Personne(
                id = Stockage.prochainId(ctx),
                nom = n,
                prenoms = pr,
                sexe = sexe
            )
            personnes.add(enfant)
            IndexPersonnes.invalider()
        }
        if (enfant.dateNaissance.isBlank() && dateNaissance.isNotBlank()) enfant.dateNaissance = dateGreg(dateNaissance)
        if (!p.enfants.contains(enfant.id)) p.enfants.add(enfant.id)
        if (p.sexe == "F") {
            if (enfant.mere == 0L) enfant.mere = p.id
            if (enfant.pere == 0L && p.conjoint != 0L) enfant.pere = p.conjoint
        } else {
            if (enfant.pere == 0L) enfant.pere = p.id
            if (enfant.mere == 0L && p.conjoint != 0L) enfant.mere = p.conjoint
        }
        // L'autre parent (conjoint connu) voit aussi l'enfant dans sa fiche.
        val autre = personneParId(personnes, if (p.sexe == "F") enfant.pere else enfant.mere)
        if (autre != null && autre.id != p.id && !autre.enfants.contains(enfant.id)) {
            autre.enfants.add(enfant.id)
        }
        enregistrer()
    }

    fun delier(role: String, enfantId: Long) {
        val p = personneParId(personnes, idOuvert) ?: return
        when (role) {
            "pere" -> {
                personneParId(personnes, p.pere)?.enfants?.remove(p.id)
                p.pere = 0L
            }
            "mere" -> {
                personneParId(personnes, p.mere)?.enfants?.remove(p.id)
                p.mere = 0L
            }
            "conjoint" -> {
                val c = personneParId(personnes, p.conjoint)
                p.conjoint = 0L
                if (c != null) c.conjoint = 0L
            }
            "conjointsupp" -> {
                p.conjointsSupp.remove(enfantId)
                personneParId(personnes, enfantId)?.conjointsSupp?.remove(p.id)
            }
            "enfant" -> {
                p.enfants.remove(enfantId)
                personneParId(personnes, enfantId)?.let { e ->
                    if (e.pere == p.id) e.pere = 0L
                    if (e.mere == p.id) e.mere = 0L
                }
            }
        }
        enregistrer()
    }

    // v0.199 : tout changement du registre des recherches negatives resynchronise le journal.
    modeleNegatives.surChangement = { enregistrer(false) }

    // v0.197 / v0.198 : etats etablis « sans alliance » / « sans posterite » ; les recherches
    // correspondantes encore ouvertes disparaissent aussitot (journal resynchronise pour cette personne).
    fun marquerEtatFamilial(p: Personne, cle: String, valeur: Boolean) {
        val refus = appliquerEtatFamilial(p, cle, valeur)
        if (refus != null) {
            message = refus
            return
        }
        enregistrer(recalculNumerotation = false, personnesTouchees = setOf(p.id))
    }

    // Saisie d'un parent depuis le bloc Naissance : anti-doublon strict sur
    // nom + prenoms (insensible a la casse) ; si la fiche existe, on la lie,
    // sinon on la cree. L'enfant est ajoute a la liste des enfants du parent,
    // puis tout est resynchronise (numeros, journal) par enregistrer().
    fun nouveauParent(role: String, nom: String, prenoms: String) {
        val p = personneParId(personnes, idOuvert) ?: return
        val n = nom.trim()
        val pr = prenoms.trim()
        if (n.isEmpty() && pr.isEmpty()) return
        val existante = personnes.firstOrNull { q ->
            cle(q.nom) == cle(n) &&
            clePrenoms(q.prenoms) == clePrenoms(pr)
        }
        // GeneaPoche 11 : coherence AVANT rattachement (et avant toute
        // creation de fiche) - un parent ne apres son enfant est refuse.
        if (existante != null) incoherenceParente(existante, p.dateNaissance)?.let { message = it; return }
        var cible: Personne
        if (existante != null) {
            cible = existante
        } else {
            val nouvelle = Personne(
                id = Stockage.prochainId(ctx),
                nom = n,
                prenoms = pr,
                sexe = if (role == "pere") "M" else "F"
            )
            personnes.add(nouvelle)
            IndexPersonnes.invalider()
            cible = nouvelle
        }
        if (cible.id == p.id) {
            message = "La fiche ne peut pas \u00EAtre son propre parent."
            enregistrer()
            return
        }
        if (role == "pere") p.pere = cible.id else p.mere = cible.id
        if (!cible.enfants.contains(p.id)) cible.enfants.add(p.id)
        enregistrer()
    }

    // Ajout d'un temoin a un bloc d'evenement : id != 0 = fiche choisie dans
    // la liste ; sinon recherche anti-doublon puis creation si necessaire.
    fun nouveauTemoin(type: String, id: Long, nom: String, prenoms: String) {
        val p = personneParId(personnes, idOuvert) ?: return
        val n = nom.trim()
        val pr = prenoms.trim()
        var cible: Personne?
        if (id != 0L) {
            cible = personneParId(personnes, id)
        } else if (n.isEmpty() && pr.isEmpty()) {
            return
        } else {
            cible = personnes.firstOrNull { q ->
                cle(q.nom) == cle(n) &&
                clePrenoms(q.prenoms) == clePrenoms(pr)
            }
        }
        if (cible == null) {
            val nouvelle = Personne(
                id = Stockage.prochainId(ctx),
                nom = n,
                prenoms = pr
            )
            personnes.add(nouvelle)
            IndexPersonnes.invalider()
            cible = nouvelle
        }
        if (cible.id == p.id) {
            message = "Une personne ne peut pas \u00EAtre t\u00E9moin de son propre acte."
            enregistrer()
            return
        }
        if (!p.temoinsDe(type).contains(cible.id)) p.temoinsDe(type).add(cible.id)
        enregistrer()
    }

    // Retire un temoin (et sa coche de signature) d'un bloc d'evenement.
    fun retirerTemoin(type: String, id: Long) {
        val p = personneParId(personnes, idOuvert) ?: return
        p.temoinsDe(type).remove(id)
        p.signatairesDe(type).remove(id)
        // G5 : pas de renumerotation ni de rescan complet pour une coche.
        enregistrer(false, setOf(idOuvert))
    }

    // Coche/decoche la signature d'une personne sur un acte (0L = le pere).
    fun basculerSignature(type: String, id: Long) {
        val p = personneParId(personnes, idOuvert) ?: return
        val liste = p.signatairesDe(type)
        if (liste.contains(id)) liste.remove(id) else liste.add(id)
        // G5 : pas de renumerotation ni de rescan complet pour une coche.
        enregistrer(false, setOf(idOuvert))
    }

    // Modification d'un bloc d'evenement depuis son dialogue d'edition :
    // date, heure, commune, departement et reference de la cote AD.
    // Tout est resynchronise (numeros, coherence, journal) par enregistrer().
    fun majEvenement(type: String, date: String, heure: String, commune: String, dept: String, ref: String) {
        val p = personneParId(personnes, idOuvert) ?: return
        when (type) {
            "N" -> { p.dateNaissance = dateGreg(date); p.heureNaissance = heure; p.lieuNaissance = commune; p.deptNaissance = dept }
            "B" -> { p.dateBapteme = dateGreg(date); p.heureBapteme = heure; p.lieuBapteme = commune; p.deptBapteme = dept }
            "M" -> { p.dateMariage = dateGreg(date); p.heureMariage = heure; p.lieuMariage = commune; p.deptMariage = dept }
            "D" -> { p.dateDeces = dateGreg(date); p.heureDeces = heure; p.lieuDeces = commune; p.deptDeces = dept }
            "S" -> { p.dateSepulture = dateGreg(date); p.heureSepulture = heure; p.lieuSepulture = commune; p.deptSepulture = dept }
        }
        // Date saisie dans le bloc : la coche de l'evenement passe au vert
        // directement (plus besoin de cocher a la main).
        if (date.isNotBlank()) p.changerEtat(sectionDe(type), "vert")
        // G5 : seul le bloc d'evenement a change : numerotation et journal
        // limites a cette personne.
        enregistrer(false, setOf(p.id))
    }

    // Chantier 12.0 : coche "Enregistr\u00E9" par type d'acte sur la fiche
    // (l'acte est conserv\u00E9 ailleurs, plus rien n'est stock\u00E9 dans l'app).
    fun basculerEnregistre(type: String) {
        val p = personneParId(personnes, idOuvert) ?: return
        p.definirEnregistre(type, !p.enregistreDe(type))
        // Miroir : la mari\u00E9e porte la m\u00EAme coche de mariage.
        if (type == "M") {
            personneParId(personnes, p.conjoint)?.let { q -> q.definirEnregistre("M", p.enregistreDe("M")) }
        }
        enregistrer(false, setOf(p.id))
    }

    fun supprimerPiste(piste: Piste) {
        if (piste.categorie.isNotEmpty()) {
            val cle = piste.personneId.toString() + "|" + piste.categorie
            if (!categoriesIgnorees.contains(cle)) categoriesIgnorees.add(cle)
        }
        pistes.remove(piste)
        // G5 : seule la liste des pistes a change.
        enregistrer(false)
    }

    // Coche de validation d'une information (identite ou acte) : une coche
    // NEGATIVE cree automatiquement une recherche dans le journal ; une coche
    // positive l'archive.
    fun validerInfo(p: Personne, section: String, valide: Boolean) {
        p.changerEtat(section, if (valide) "vert" else "rouge")
        val cle = "verif_" + section
        val maintenant = System.currentTimeMillis()
        if (!valide) {
            val existe = pistes.any { !it.faite && it.personneId == p.id && it.categorie == cle }
            if (!existe) {
                pistes.add(
                    Piste(
                        id = Stockage.prochainId(ctx),
                        texte = "V\u00E9rifier " + libelleSection(section) + " " + titreCourt(p),
                        personneId = p.id,
                        creation = maintenant,
                        type = "P",
                        categorie = cle
                    )
                )
            }
        } else {
            // Coche positive : la recherche de verification correspondante est
            // supprimee (plus d'archivage, plus d'historique) ; G1-13 : sa note
            // eventuelle est conservee dans les notes libres de la personne.
            pistes.filter { !it.faite && it.personneId == p.id && it.categorie == cle }.forEach { conserverNote(it) }
            pistes.retirerSi { !it.faite && it.personneId == p.id && it.categorie == cle }
        }
        // G5 : numerotation et journal limites a cette personne.
        enregistrer(false, setOf(p.id))
    }

    // G\u00E9n\u00E9aPoche 11 (11.0) : coche de certification de l'identit\u00E9.
    // Etats : "auto" (1/6 minimum = coche, sinon croix), "coche", "croix".
    fun validerIdentite(p: Personne, etat: String) {
        p.identiteVerifiee = etat
        enregistrer(false, setOf(p.id))
        message = when (etat) {
            "coche" -> "Identit\u00E9 certifi\u00E9e : " + p.titre()
            "croix" -> "Identit\u00E9 marqu\u00E9e \u00E0 v\u00E9rifier : " + p.titre()
            else -> "Certification automatique (coche si 1/6 minimum) : " + p.titre()
        }
    }

    // G\u00E9n\u00E9aPoche 11 (11.2) : FUSION GUID\u00C9E d'un doublon. Toutes les
    // informations et tous les liens de [supprime] sont report\u00E9s sur
    // [garde] (sans jamais \u00E9craser une donn\u00E9e d\u00E9j\u00E0 pr\u00E9sente), puis la
    // fiche [supprime] dispara\u00EEt de la base.
    fun fusionnerPersonnes(gardeId: Long, supprimeId: Long) {
        if (gardeId == supprimeId) return
        val garde = personnes.firstOrNull { it.id == gardeId } ?: return
        val supprime = personnes.firstOrNull { it.id == supprimeId } ?: return
        // 1 a 4 : champs, listes, roles, references partout dans la base
        // (logique pure, testee : voir ActionsFiches.kt).
        fusionnerFiches(personnes, garde, supprime)
        // 5. Recherches du doublon : rattachees a garde.
        pistes.filter { it.personneId == supprimeId }.forEach { it.personneId = gardeId }
        // v0.90 : les citations (sources) du doublon passent a la fiche conservee.
        val citationsApresFusion = citations.toMutableList()
        transfererCitations(citationsApresFusion, supprimeId, gardeId)
        citations.clear()
        citations.addAll(citationsApresFusion)
        // 6. Suppression effective du doublon.
        personnes.remove(supprime)
            IndexPersonnes.invalider()
        pileFiches.removeAll { it == supprimeId }
        if (idOuvert == supprimeId) idOuvert = gardeId
        if (arbreCentre == supprimeId) arbreCentre = gardeId
        if (Stockage.lireIdCujus(ctx) == supprimeId) {
            Stockage.definirCujus(ctx, gardeId, sosaCujus)
        }
        enregistrer()
        message = "Fusion effectu\u00E9e : " + supprime.titre() + " a \u00E9t\u00E9 regroup\u00E9(e) avec " + garde.titre() + "."
    }

    // v0.90 : correction en un clic d'un lieu d'ancienne saisie depuis le
    // journal : la valeur normalis\u00E9e "Commune, code INSEE, d\u00E9partement"
    // remplace l'ancienne, et le champ "D\u00E9partement" suit le code INSEE.
    fun corrigerLieu(personneId: Long, champ: String, valeur: String) {
        val p = personnes.firstOrNull { it.id == personneId } ?: return
        val code = RX36.find(valeur)?.value ?: ""
        val num = if (code.isNotEmpty()) code.take(2) else ""
        when (champ) {
            "naissance" -> { p.lieuNaissance = valeur; p.deptNaissance = num }
            "bapteme" -> { p.lieuBapteme = valeur; p.deptBapteme = num }
            "mariage" -> { p.lieuMariage = valeur; p.deptMariage = num }
            "deces" -> { p.lieuDeces = valeur; p.deptDeces = num }
            "sepulture" -> { p.lieuSepulture = valeur; p.deptSepulture = num }
            else -> if (champ.startsWith("evl:")) {
                val idEv = champ.removePrefix("evl:").toLongOrNull()
                p.evenementsLibres.firstOrNull { it.id == idEv }?.let { ev ->
                    ev.lieu = valeur; ev.dept = num
                }
            }
        }
        enregistrer(false, setOf(personneId))
        message = "Lieu normalis\u00E9."
    }

    // Definit le de cujus et son n Sosa (pas forcement 1) : toute la numerotation
    // Sosa et d'Aboville en decoule automatiquement.
    fun definirCujus(p: Personne, sosa: Long) {
        val s = if (sosa >= 1L) sosa else 1L
        renumeroter(personnes, p.id, s)
        sosaCujus = s
        Stockage.definirCujus(ctx, p.id, s)
        arbreCentre = p.id
        // Retour visible : la numerotation a ete recalculee et enregistree.
        if (enregistrer()) {
            message = "De cujus : " + p.titre() + " (Sosa " + s.toString() + "). Num\u00E9rotation recalcul\u00E9e et enregistr\u00E9e."
        }
    }

    // Identifiant du de cujus : memorise en preferences, sinon par n Sosa, sinon 1re personne.
    fun idDuCujus(): Long {
        val idMemorise = Stockage.lireIdCujus(ctx)
        if (personnes.any { it.id == idMemorise }) return idMemorise
        return personnes.firstOrNull { it.sosa.trim() == sosaCujus.toString() }?.id
            ?: personnes.firstOrNull()?.id
            ?: 0L
    }

    fun exporterGedcom(uri: Uri, sousEnsemble: Set<Long>?, exclureVivants: Boolean = false, format: String = "5.5.1", phrase: String = "") {
        // G2-06 : export HORS du thread principal, indicateur a l'ecran.
        occupation = "Export GEDCOM en cours\u2026"
        // v0.132 : COPIE de la base prise tout de suite, sur le thread principal. Avant,
        // l'export lisait la liste vivante depuis un autre thread : un verrouillage ou
        // une modification pendant l'export pouvait la vider ou la perturber.
        val baseCopie = personnes.toList()
        val sourcesCopie = sources.toList()
        val citationsCopie = citations.toList()
        scopeTravail.launch(Dispatchers.IO) {
            try {
                // G1-16 : option exclure les personnes vivantes (sans deces
                // connu, nees il y a moins de 100 ans).
                val annee = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)
                val exportables = if (exclureVivants) baseCopie.filter { !estVivante(it, annee) } else baseCopie
                val sous = if (exclureVivants && sousEnsemble != null) sousEnsemble.filter { id -> exportables.any { it.id == id } }.toSet() else sousEnsemble
                val texte = construireGedcom(exportables, sous, format, sourcesCopie, citationsCopie)
                val n = if (sous == null) exportables.size else texte.split("\n").count { it.endsWith(" INDI") }
                // v0.41 : JAMAIS de fichier GEDCOM vide (base vide, branche
                // vide ou vivants exclus qui retirent tout) : export refuse.
                if (n == 0) {
                    FichierExport.supprimerSiVide(ctx, uri)
                    withContext(Dispatchers.Main) { message = "Aucune personne \u00E0 exporter : export refus\u00E9, aucun fichier cr\u00E9\u00E9 (base vide, ou liste effac\u00E9e de la m\u00E9moire par un verrouillage pendant le choix du fichier : d\u00E9verrouiller puis recommencer)." }
                    return@launch
                }
                // 12.2 : export chiffr\u00E9 (.gpged) si une phrase secr\u00E8te est
                // fournie ; le fichier ne s'ouvre que dans GeneaPoche.
                val octetsSortie = if (phrase.isNotEmpty()) {
                    Sauvegarde.chiffrerOctets(phrase, texte.toByteArray(Charsets.UTF_8), Sauvegarde.MAGIQUE_GPGED)
                } else {
                    texte.toByteArray(Charsets.UTF_8)
                }
                if (octetsSortie == null) {
                    FichierExport.supprimerSiVide(ctx, uri)
                    withContext(Dispatchers.Main) { message = "\u00C9chec du chiffrement : export annul\u00E9, aucun fichier cr\u00E9\u00E9." }
                    return@launch
                }
                // v0.132 : ecriture NON annulable (quitter l'ecran pendant l'export laissait
                // un fichier de 0 Ko), verifiee, avec message d'erreur clair en cas d'echec.
                val erreurEcriture = withContext(kotlinx.coroutines.NonCancellable) {
                    FichierExport.ecrire(ctx, uri, octetsSortie).also { if (it != null) FichierExport.supprimerSiVide(ctx, uri) }
                }
                if (erreurEcriture != null) {
                    withContext(Dispatchers.Main) { message = "Export GEDCOM \u00E9chou\u00E9 : " + erreurEcriture }
                    return@launch
                }
                // v0.39 : avertissement si le fichier contient moins de
                // personnes que la base (branche, vivants exclus...).
                val alerte = if (n < baseCopie.size) " ATTENTION : seulement " + n.toString() + " sur " + baseCopie.size.toString() + " personnes de la base." else ""
                // 12.2 : rappel de suppression du fichier partag\u00E9 (GEDCOM
                // clair ou .gpged chiffr\u00E9).
                Stockage.noterFichierPartage(ctx, uri.lastPathSegment?.substringAfterLast('/') ?: "fichier export\u00E9")
                // R1 : etat Compose JAMAIS modifie depuis le thread IO.
                withContext(Dispatchers.Main) {
                    message = if (phrase.isNotEmpty())
                        "GEDCOM chiffr\u00E9 export\u00E9 (" + n.toString() + " personnes, " + tailleLisible(octetsSortie.size.toLong()) + ") : fichier .gpged ouvrable uniquement dans GeneaPoche (Importer un GEDCOM) avec la phrase secr\u00E8te. Une fois le fichier envoy\u00E9, penser \u00E0 le supprimer."
                    else
                        "GEDCOM export\u00E9 (" + n.toString() + " personnes, " + tailleLisible(octetsSortie.size.toLong()) + " \u00E9crits et v\u00E9rifi\u00E9s) : importable dans Heredis." + (if (exclureVivants) " Personnes vivantes exclues." else "") + alerte + " Une fois le fichier envoy\u00E9, penser \u00E0 le supprimer."
                }
            } catch (e: Exception) {
                // v0.132 : pas de fichier vide laisse par le selecteur (meme si annule).
                withContext(kotlinx.coroutines.NonCancellable) { FichierExport.supprimerSiVide(ctx, uri) }
                // G2-05 : message distinct selon le type d'echec.
                // v0.137 : le TYPE d'exception est ajoute entre parentheses :
                // l'ancien message generique ne permettait aucun diagnostic
                // (echec d'export avec fichier 0 Ko, cause invisible).
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec de l'export GEDCOM.") }
            } finally {
                withContext(Dispatchers.Main) { occupation = "" }
            }
        }
    }

    fun lireGedcom(uri: Uri) {
        // G2-06 : lecture et analyse HORS du thread principal.
        occupation = "Import GEDCOM en cours\u2026"
        scopeTravail.launch(Dispatchers.IO) {
            try {
                // G1-17 : taille limite (10 Mo) et lecture par flux borne,
                // jamais de readText() sans limite sur un fichier arbitraire.
                val taille = try {
                    ctx.contentResolver.openAssetFileDescriptor(uri, "r")?.use { it.length } ?: -1L
                } catch (e: Exception) { -1L }
                if (taille > 10_000_000L) {
                    withContext(Dispatchers.Main) { message = "Fichier trop volumineux (plus de 10 Mo) : import refus\u00E9." }
                    return@launch
                }
                // G2-04 : lecture par octets born\u00E9e puis d\u00E9tection de l encodage
                // (BOM UTF-16 LE/BE, UTF-8 strict, repli ANSI) avant l analyse.
                val octets = ctx.contentResolver.openInputStream(uri)?.use { entree ->
                    val tampon = ByteArrayOutputStream()
                    val morceau = ByteArray(64 * 1024)
                    while (true) {
                        val n = entree.read(morceau)
                        if (n <= 0) break
                        tampon.write(morceau, 0, n)
                        if (tampon.size() > 10_000_000) return@use null
                    }
                    tampon.toByteArray()
                }
                if (octets == null) {
                    withContext(Dispatchers.Main) { message = "Fichier GEDCOM illisible (ou trop volumineux)." }
                    return@launch
                }
                // v0.43 : un fichier de 0 octet est presque toujours un ancien
                // export refuse ou ecrase a vide : message explicite.
                if (octets.isEmpty()) {
                    withContext(Dispatchers.Main) { message = "Fichier vide (0 octet) : ancien export refus\u00E9 ou vide. Relancer un export depuis la base." }
                    return@launch
                }
                // 12.2 : export GEDCOM chiffr\u00E9 (.gpged) : la phrase secr\u00E8te
                // est demand\u00E9e avant l'analyse du contenu.
                if (Sauvegarde.estGpged(octets)) {
                    withContext(Dispatchers.Main) { importChiffreUri = uri }
                    return@launch
                }
                val resultat = importerGedcomRapporte(decoderGedcom(octets))
                if (resultat.personnes.isEmpty()) {
                    withContext(Dispatchers.Main) { message = "Aucune personne trouv\u00E9e dans ce GEDCOM." }
                    return@launch
                }
                // R1 : etat Compose modifie uniquement sur le thread principal.
                withContext(Dispatchers.Main) {
                    // v0.255 : import r\u00E9serv\u00E9 \u00E0 une base COMPL\u00C8TEMENT VIDE (fusion abandonn\u00E9e apr\u00E8s audit v0.253).
                    if (personnes.isNotEmpty()) { message = MESSAGE_IMPORT_BASE_NON_VIDE; return@withContext }
                    importConfirme = resultat.personnes
                    importRapport = resultat.ignores
                    modele.importSources = resultat.sources
                    modele.importCitations = resultat.citations
                }
            } catch (e: Exception) {
                // G2-05 : message distinct selon le type d'echec.
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec de la lecture du GEDCOM.") }
            } finally {
                withContext(Dispatchers.Main) { occupation = "" }
            }
        }
    }

    // 12.2 : ouverture d'un GEDCOM chiffr\u00E9 (.gpged) avec la phrase secr\u00E8te
    // choisie \u00E0 l'export. Phrase erronee = rien n'est import\u00E9.
    fun lireGedcomChiffre(uri: Uri, phrase: String) {
        if (phrase.isEmpty()) return
        occupation = "Import GEDCOM chiffr\u00E9 en cours\u2026"
        scopeTravail.launch(Dispatchers.IO) {
            try {
                val octets = ctx.contentResolver.openInputStream(uri)?.use { entree ->
                    val tampon = ByteArrayOutputStream()
                    val morceau = ByteArray(64 * 1024)
                    while (true) {
                        val n = entree.read(morceau)
                        if (n <= 0) break
                        tampon.write(morceau, 0, n)
                        if (tampon.size() > 10_000_000) return@use null
                    }
                    tampon.toByteArray()
                }
                if (octets == null || !Sauvegarde.estGpged(octets)) {
                    withContext(Dispatchers.Main) { message = "Fichier .gpged illisible." }
                    return@launch
                }
                val clair = Sauvegarde.dechiffrerOctets(phrase, octets, Sauvegarde.MAGIQUE_GPGED)
                if (clair == null) {
                    withContext(Dispatchers.Main) { message = "Phrase secr\u00E8te erron\u00E9e (ou fichier .gpged invalide) : import annul\u00E9." }
                    return@launch
                }
                val resultat = importerGedcomRapporte(decoderGedcom(clair))
                if (resultat.personnes.isEmpty()) {
                    withContext(Dispatchers.Main) { message = "Aucune personne trouv\u00E9e dans ce GEDCOM." }
                    return@launch
                }
                withContext(Dispatchers.Main) {
                    // v0.255 : import r\u00E9serv\u00E9 \u00E0 une base COMPL\u00C8TEMENT VIDE (fusion abandonn\u00E9e apr\u00E8s audit v0.253).
                    if (personnes.isNotEmpty()) { message = MESSAGE_IMPORT_BASE_NON_VIDE; return@withContext }
                    importConfirme = resultat.personnes
                    importRapport = resultat.ignores
                    modele.importSources = resultat.sources
                    modele.importCitations = resultat.citations
                }
            } catch (e: Exception) {
                // G2-05 : message distinct selon le type d'echec.
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec de la lecture du GEDCOM.") }
            } finally {
                withContext(Dispatchers.Main) { occupation = "" }
            }
        }
    }

    fun remplacerBaseDirect(importees: List<Personne>) {
        // G1-09 : sauvegarde automatique de la base avant remplacement.
        Stockage.sauvegardeAvantImport(ctx)
        personnes.clear()
            IndexPersonnes.invalider()
        personnes.addAll(importees)
            IndexPersonnes.invalider()
        pistes.clear()
        // v0.90 : le carnet de sources devient celui du GEDCOM importe
        // (les identifiants de fiches ont change : les anciennes citations
        // ne designeraient plus les bonnes personnes).
        sources.clear()
        sources.addAll(modele.importSources)
        citations.clear()
        citations.addAll(modele.importCitations)
        modele.importSources = emptyList()
        modele.importCitations = emptyList()
        pileFiches.clear()
        // De cujus apres import : la personne au plus petit n Sosa du fichier, sinon la 1re.
        val premier = choisirDeCujusApresImport(personnes)
        if (premier != null) {
            if (premier.sosa.isBlank()) {
                renumeroter(personnes, premier.id, 1L)
            }
            sosaCujus = premier.sosa.trim().toLongOrNull() ?: 1L
            Stockage.definirCujus(ctx, premier.id, sosaCujus)
        }
        arbreCentre = premier?.id ?: 0L
        // G2-17 : liens de l'import verifies, rapports consignes au journal.
        verifierLiensEtRapporter()
        derniersJson.clear()
        enregistrer()
        message = importees.size.toString() + " personnes import\u00E9es. Sauvegarde de la base pr\u00E9c\u00E9dente conserv\u00E9e (menu \u00AB Restaurer la base d'avant import \u00BB)."
    }

    // v0.163 : le remplacement de la base (renumerotation, controle des liens, serialisation JSON et
    // ecriture chiffree de TOUTES les personnes) se fait HORS du fil principal, sous un voile qui bloque
    // les touches : avec 5 000 personnes, le faire sur le fil principal figeait l'ecran plus de 4 s.
    fun remplacerBase(importees: List<Personne>) {
        occupation = "Enregistrement de " + importees.size + " personnes\u2026 (ne plus toucher l'\u00E9cran)"
        modele.blocage = true
        scopeTravail.launch(Dispatchers.Default) {
            try {
                remplacerBaseDirect(importees)
            } catch (e: Exception) {
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec du remplacement de la base.") }
            } finally {
                withContext(Dispatchers.Main) {
                    occupation = ""
                    modele.blocage = false
                }
            }
        }
    }

    // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements libres de la chronologie (intitul\u00E9
    // libre), modifi\u00E9s ou supprim\u00E9s depuis la fiche.
    fun modifierEvenementLibre(p: Personne, ev: EvenementLibre) {
        val i = p.evenementsLibres.indexOfFirst { it.id == ev.id }
        if (i >= 0) p.evenementsLibres[i] = ev else p.evenementsLibres.add(ev)
        enregistrer(false, setOf(p.id))
    }

    fun supprimerEvenementLibre(p: Personne, idEv: Long) {
        p.evenementsLibres.removeAll { it.id == idEv }
        enregistrer(false, setOf(p.id))
    }

    // G\u00E9n\u00E9aPoche 3 : import par FUSION intelligente. Les personnes
    // d\u00E9j\u00E0 pr\u00E9sentes (reconnues par RapprochementGedcom.kt : nom, pr\u00E9noms ET preuve
    // suffisante ; les homonymes douteux ne sont JAMAIS fusionn\u00E9s) sont COMPL\u00C9T\u00C9ES champ par champ
    // (jamais \u00E9cras\u00E9es) ; les autres sont ajout\u00E9es avec de nouveaux ids ;
    // tous les liens (p\u00E8re, m\u00E8re, conjoint, enfants) sont remapp\u00E9s.
    fun fusionnerBase(importees: List<Personne>) {
        // Logique pure et testee : voir ImportBase.kt (fusionnerImportees).
        // v0.254 : identifiants par LOTS de 500 (une seule ecriture de preferences par lot) ; avant, un commit disque par
        // personne ajoutee bloquait l'ecran principal plus de 4 s sur un gros fichier. Des identifiants inutilises sont sans effet.
        var lot = ArrayDeque<Long>()
        val idParLot: () -> Long = {
            if (lot.isEmpty()) lot = ArrayDeque(Stockage.prochainIds(ctx, 500))
            lot.removeFirst()
        }
        val res = fusionnerImportees(personnes, importees, idParLot)
        // v0.241 : sources et citations du fichier apportees aussi (sans doublon).
        val resSources = fusionnerSources(sources, citations, modele.importSources, modele.importCitations, res.idFinal, idParLot)
        modele.importSources = emptyList()
        modele.importCitations = emptyList()
        verifierLiensEtRapporter()
        // v0.253 : tout ce que la fusion n'a pas tranche seule (conflits, homonymes possibles, liens refuses) va au journal
        // (categorie "controle"), jamais perdu ni ecrase en silence.
        res.aVerifier.take(40).forEach { ligne ->
            pistes.add(Piste(id = Stockage.prochainId(ctx), texte = "Fusion GEDCOM : " + ligne, creation = System.currentTimeMillis(), type = "A", categorie = "controle"))
        }
        if (res.aVerifier.size > 40) {
            pistes.add(Piste(id = Stockage.prochainId(ctx), texte = "Fusion GEDCOM : " + (res.aVerifier.size - 40).toString() + " autre(s) point(s) \u00E0 v\u00E9rifier ; les valeurs du fichier sont aussi dans la note de chaque fiche concern\u00E9e.", creation = System.currentTimeMillis(), type = "A", categorie = "controle"))
        }
        enregistrer()
        val aControler = if (res.aVerifier.isEmpty()) "" else " \u00C0 v\u00E9rifier : " + res.conflits.toString() + " conflit(s), " + res.homonymesPossibles.toString() + " homonyme(s) possible(s) non fusionn\u00E9(s) (journal, cat\u00E9gorie contr\u00F4le)."
        message = "Fusion termin\u00E9e : " + res.completees.toString() + " personne(s) compl\u00E9t\u00E9e(s), " + res.ajoutees.toString() + " ajout\u00E9e(s)." + aControler + (if (resSources.sourcesAjoutees + resSources.citationsAjoutees > 0) " Sources : " + resSources.sourcesAjoutees.toString() + " ajout\u00E9e(s), " + resSources.citationsAjoutees.toString() + " citation(s)." else "")
    }

    // Vide entierement la base (personnes et journal), apres confirmation.
    fun viderBase() {
        personnes.clear()
            IndexPersonnes.invalider()
        pistes.clear()
        sources.clear()
        citations.clear()
        idOuvert = 0L
        pileFiches.clear()
        arbreCentre = 0L
        Stockage.definirCujus(ctx, 0L, 1L)
        sosaCujus = 1L
        derniersJson.clear()
        enregistrer()
        message = "Base vid\u00E9e."
    }

    // G1-08 : sauvegarde chiffree exportable (.gpbak) protegee par phrase secrete.
    fun sauvegarderBase(uri: Uri, phrase: String) {
        // G2-06 : chiffrement PBKDF2 HORS du thread principal.
        occupation = "Sauvegarde .gpbak en cours\u2026"
        val notesC = notesLibres
        val carnetsC = modeleNotes.versJson()
        val negativesC = modeleNegatives.versJson()
        scopeTravail.launch(Dispatchers.IO) {
            try {
                if (Sauvegarde.exporter(ctx, uri, phrase, personnes, pistes, sources.toList(), citations.toList(), notesC, carnetsC, negativesC)) {
                    // 12.2 : rappel de suppression du fichier partag\u00E9.
                    Stockage.noterFichierPartage(ctx, uri.lastPathSegment?.substringAfterLast('/') ?: "sauvegarde .gpbak")
                    withContext(Dispatchers.Main) {
                        // v0.175 : rappel « derniere sauvegarde il y a N jours ».
                        Stockage.noterDerniereSauvegarde(ctx)
                        modele.derniereSauvegarde = System.currentTimeMillis()
                        message = "Sauvegarde .gpbak cr\u00E9\u00E9e : la conserver et noter la phrase secr\u00E8te."
                    }
                } else {
                    withContext(Dispatchers.Main) { message = "\u00C9chec de la sauvegarde .gpbak (v\u00E9rifier le fichier et la phrase)." }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec de la sauvegarde .gpbak.") }
            } finally {
                withContext(Dispatchers.Main) { occupation = "" }
            }
        }
    }

    // G1-08 : restauration d'une sauvegarde .gpbak (phrase secrete exige).
    fun restaurerSauvegardeBase(uri: Uri, phrase: String) {
        // G2-06 : dechiffrement HORS du thread principal.
        occupation = "Restauration .gpbak en cours\u2026"
        scopeTravail.launch(Dispatchers.IO) {
            try {
                val contenu = Sauvegarde.importer(ctx, uri, phrase)
                if (contenu == null) {
                    withContext(Dispatchers.Main) { message = "Sauvegarde illisible : v\u00E9rifier le fichier et la phrase secr\u00E8te." }
                    return@launch
                }
                // v0.116 : copie de securite de la base ACTUELLE avant de la
                // remplacer (comme pour un import GEDCOM) ; si elle echoue,
                // rien n'est modifie.
                if (!Stockage.sauvegardeAvantImport(ctx)) {
                    withContext(Dispatchers.Main) { message = "Copie de s\u00E9curit\u00E9 impossible : la restauration est annul\u00E9e, rien n'a \u00E9t\u00E9 modifi\u00E9." }
                    return@launch
                }
                // R1 : toute mutation d'etat Compose et toute sauvegarde se
                // font sur le thread principal.
                withContext(Dispatchers.Main) {
                    personnes.clear()
            IndexPersonnes.invalider()
                    personnes.addAll(contenu.personnes)
            IndexPersonnes.invalider()
                    pistes.clear()
                    pistes.addAll(contenu.pistes)
                    sources.clear()
                    sources.addAll(contenu.sources)
                    citations.clear()
                    citations.addAll(contenu.citations)
                    // v0.139 : bloc Notes de la sauvegarde, fusionne sans rien perdre.
                    val notesFusionnees = Sauvegarde.fusionnerNotes(notesLibres, contenu.notes)
                    if (notesFusionnees != notesLibres && Stockage.sauverNotesLibres(ctx, notesFusionnees)) {
                        notesLibres = notesFusionnees
                    }
                    // v0.185 : carnets de notes de la sauvegarde, fusionnes sans rien perdre.
                    modeleNotes.fusionnerDepuis(contenu.carnets)
                    modeleNegatives.fusionnerDepuis(contenu.negatives)
                    // Chantier 12.0 : les anciennes sauvegardes contenaient des
                    // actes stockes ; leurs coches "Enregistre" sont posees sur
                    // les fiches correspondantes (une par type d'acte).
                    contenu.cochesActes.forEach { (pid, types) ->
                        personneParId(personnes, pid)?.let { q ->
                            types.forEach { q.definirEnregistre(it, true) }
                        }
                    }
                    pileFiches.clear()
                    idOuvert = 0L
                    derniersJson.clear()
                    val premier = personnes.filter { it.sosa.trim().toLongOrNull() != null }.minByOrNull { it.sosa.trim().toLong() }
                    if (premier != null) {
                        sosaCujus = premier.sosa.trim().toLongOrNull() ?: 1L
                        Stockage.definirCujus(ctx, premier.id, sosaCujus)
                        arbreCentre = premier.id
                    }
                    verifierLiensEtRapporter()
                    if (enregistrer()) {
                        message = "Sauvegarde restaur\u00E9e : " + contenu.personnes.size.toString() + " personnes. Base pr\u00E9c\u00E9dente conserv\u00E9e (menu \u00AB Restaurer la base d'avant import \u00BB)."
                    } else {
                        // Echec d'ecriture : on ne detruit rien.
                        message = "\u00C9chec de l'enregistrement apr\u00E8s restauration : rien n'a \u00E9t\u00E9 supprim\u00E9."
                    }
                }
            } catch (e: Exception) {
                // G2-05 : message distinct selon le type d'echec.
                withContext(Dispatchers.Main) { message = messageErreur(e, "\u00C9chec de la restauration .gpbak.") }
            } finally {
                withContext(Dispatchers.Main) { occupation = "" }
            }
        }
    }

    // G1-09 : restauration de la base sauvegardee automatiquement avant un import GEDCOM.
    fun restaurerSauvegardeImport() {
        // v0.41 : RESCUE - les 5 sauvegardes d'avant import sont essayees de
        // la plus recente a la plus ancienne ; la premiere qui rend une base
        // NON VIDE est gardee (une sauvegarde vide est sautee).
        val slots = Stockage.slotsImport(ctx)
        if (slots.isEmpty() && !Stockage.aSauvegardeImport(ctx)) {
            message = "Aucune sauvegarde d'import disponible."
            return
        }
        for (s in slots) {
            if (!Stockage.restaurerSauvegardeImportSlot(ctx, s)) continue
            val essai = Stockage.charger(ctx)
            if (essai.liste.isEmpty()) continue
            derniersJson.clear()
            personnes.clear()
            IndexPersonnes.invalider()
            pistes.clear()
            val rp = essai
            val rj = Stockage.chargerJournal(ctx)
            val rs = Stockage.chargerSources(ctx)
            personnes.addAll(rp.liste)
            IndexPersonnes.invalider()
            pistes.addAll(rj.liste)
            appliquerCatalogue(rs)
            fichiersIllisibles = listOf(rp, rj, rs).filter { it.illisible }.map { it.nom }
            pileFiches.clear()
            idOuvert = 0L
            verifierLiensEtRapporter()
            message = "Base d'avant import restaur\u00E9e : " + personnes.size.toString() + " personne(s) (sauvegarde n\u00B0" + s.toString() + ")."
            rafraichirTout()
            return
        }
        // Aucun slot exploitable : repli sur l'ancienne sauvegarde plate.
        if (Stockage.aSauvegardeImport(ctx) && Stockage.restaurerSauvegardeImport(ctx)) {
            derniersJson.clear()
            personnes.clear()
            IndexPersonnes.invalider()
            pistes.clear()
            val rp = Stockage.charger(ctx)
            val rj = Stockage.chargerJournal(ctx)
            val rs = Stockage.chargerSources(ctx)
            personnes.addAll(rp.liste)
            IndexPersonnes.invalider()
            pistes.addAll(rj.liste)
            appliquerCatalogue(rs)
            fichiersIllisibles = listOf(rp, rj, rs).filter { it.illisible }.map { it.nom }
            pileFiches.clear()
            idOuvert = 0L
            verifierLiensEtRapporter()
            message = if (personnes.isEmpty()) "Aucune sauvegarde ne contient de personnes." else "Base d'avant import restaur\u00E9e : " + personnes.size.toString() + " personne(s)."
            rafraichirTout()
            return
        }
        message = "Aucune sauvegarde exploitable."
    }

    // v0.42 : RESCUE .bak - restaure les copies de rotation des deux
    // fichiers (personnes/journal), dernier recours apres une base
    // videe, meme si les fichiers actuels sont lisibles. Sans effet si la
    // copie .bak est vide aussi : rien n'est perdu en l'essayant.
    fun restaurerSecoursBak() {
        listOf("personnes.bin", "journal.bin", "sources.bin").forEach { nom ->
            Stockage.restaurerBak(ctx, nom)
        }
        derniersJson.clear()
        personnes.clear()
            IndexPersonnes.invalider()
        pistes.clear()
        val rp = Stockage.charger(ctx)
        val rj = Stockage.chargerJournal(ctx)
        val rs = Stockage.chargerSources(ctx)
        personnes.addAll(rp.liste)
            IndexPersonnes.invalider()
        pistes.addAll(rj.liste)
        appliquerCatalogue(rs)
        fichiersIllisibles = listOf(rp, rj, rs).filter { it.illisible }.map { it.nom }
        if (personnes.isEmpty()) {
            message = "La copie de secours ne contient aucune personne non plus."
        } else {
            verifierLiensEtRapporter()
            completerJournal()
            message = "Base restaur\u00E9e depuis la copie de secours : " + personnes.size.toString() + " personne(s)."
        }
        rafraichirTout()
    }

    // ------------------------------------------------------------ Saisie par acte
    // Transcription d'un acte N/B/M/D/S : alimente la fiche Personne (dates, lieux,
    // professions, liens pere/mere/conjoint), cree les personnes absentes, et la
    // numerotation est recalculee automatiquement par enregistrer().
    // Les temoins et signataires sont memorises dans le contenu de l'acte.

    // v0.123 : logique pure et testee dans LogiqueActe.kt (nomDejaConnu / nomsNouveaux).
    fun nomDejaConnu(nomSaisi: String, prenomsSaisis: String): Boolean =
        com.plime.geneapoche.nomDejaConnu(personnes, nomSaisi, prenomsSaisis)

    fun nomsNouveaux(a: ActeSaisie): List<String> = com.plime.geneapoche.nomsNouveaux(personnes, a)

    // Synchronisation avec les fiches existantes, ou proposition de creation.
    fun enregistrerActe(a: ActeSaisie, confirme: Boolean = false) {
        // v0.178 : saisie rapide d'un acte N/B/M/D/S = le meme enregistrement que l'acte complet
        // (champs de la fiche, biographie, chronologie, formulaire complet), avec Annuler.
        if (a.rapide && a.type != "E") {
            val cibleR = personneParId(personnes, a.personneId)
            if (cibleR == null) {
                message = "Acte non enregistr\u00E9 : personne concern\u00E9e non identifi\u00E9e."
                return
            }
            // v0.180 : mariage rapide : la fiche du conjoint (mariee) est aussi concernee (liens d'union, date, lieu).
            val conjR = if (a.type == "M") personneParId(personnes, a.marieeId) else null
            val concernesR = listOfNotNull(cibleR, conjR)
            val avant = concernesR.map { instantaneActe(it, a.type) to etatUnion(it) }
            enregistrerActe(a.copy(rapide = false), true)
            val apres = concernesR.map { instantaneActe(it, a.type) to etatUnion(it) }
            if (avant != apres) {
                val typeR = a.type
                modele.annulationEnregistrement = {
                    concernesR.forEachIndexed { i, q ->
                        restaurerInstantaneActe(q, typeR, avant[i].first)
                        restaurerEtatUnion(q, avant[i].second)
                    }
                    IndexPersonnes.invalider()
                    enregistrer(false, concernesR.map { it.id }.toSet())
                    message = "\u00C9v\u00E9nement annul\u00E9."
                }
                message = "\u00C9v\u00E9nement enregistr\u00E9 : " + intituleActeRapide(a.type).substringBefore(" vu") +
                    (if (a.date.isNotBlank()) " du " + a.date.trim() else "")
            }
            return
        }
        // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nement \u00E0 intitul\u00E9 LIBRE (menu Saisie ou
        // fiche) : aucun acte cr\u00E9\u00E9, l'\u00E9v\u00E9nement est rang\u00E9 dans la
        // chronologie de la personne (evenementsLibres), tri\u00E9 par date.
        if (a.type == "E") {
            val cible = personneParId(personnes, a.personneId)
            if (cible == null) {
                message = "\u00C9v\u00E9nement non enregistr\u00E9 : personne concern\u00E9e non identifi\u00E9e."
                return
            }
            val idEv = if (a.acteId != 0L) a.acteId else Stockage.prochainId(ctx)
            val ev = EvenementLibre(
                id = idEv,
                intitule = a.intitule.trim(),
                date = a.date.trim(), heure = a.heure.trim(),
                lieu = a.commune.trim(), dept = a.dept.trim()
            )
            val i = cible.evenementsLibres.indexOfFirst { it.id == idEv }
            if (i >= 0) cible.evenementsLibres[i] = ev else cible.evenementsLibres.add(ev)
            enregistrer(false, setOf(cible.id))
            // v0.175 : bouton Annuler (Snackbar) apres un enregistrement :
            // retire l'evenement qui vient d'etre ajoute (saisie rapide et
            // evenements libres). L'edition d'un evenement existant n'est
            // pas annulable par ce bouton (v1).
            if (i < 0) {
                val cibleAnnul = cible
                modele.annulationEnregistrement = {
                    cibleAnnul.evenementsLibres.removeAll { it.id == idEv }
                    enregistrer(false, setOf(cibleAnnul.id))
                    message = "\u00C9v\u00E9nement annul\u00E9."
                }
            } else {
                modele.annulationEnregistrement = null
            }
            message = "\u00C9v\u00E9nement enregistr\u00E9 : " + a.intitule.trim().ifEmpty { "sans intitul\u00E9" }
            return
        }
        // v0.106 : acte de mariage = un marie (homme) et une mariee (femme).
        // Controle AVANT toute creation de fiche ; une correction d'un acte
        // existant depuis une fiche (edition) n'est pas concernee.
        if (a.type == "M" && !a.editionFiche) {
            val exMarie = personneParId(personnes, a.personneId)
                ?: matchPersonneActe(personnes, a.nom, a.prenoms, "")
            val exMariee = personneParId(personnes, a.marieeId)
                ?: matchPersonneActe(personnes, a.marieeNom, a.marieePrenoms, "")
            // v0.168 : second mariage sans conjoint -> refus clair (sinon il ECRASERAIT le premier).
            if (exMarie != null && exMariee == null && a.marieeNom.isBlank() && a.marieePrenoms.isBlank() &&
                aDejaUneUnion(exMarie, personnes)) {
                message = "Second mariage non enregistr\u00E9 : indiquer ou choisir la mari\u00E9e (ou le mari\u00E9) " +
                    "de ce nouveau mariage. Le premier mariage reste inchang\u00E9."
                return
            }
            val refusSexe = refusSexeMariage(exMarie?.sexe ?: a.sexe, exMariee?.sexe ?: "")
            if (refusSexe != null) {
                message = refusSexe
                return
            }
        }
        val nouveaux = nomsNouveaux(a)
        if (nouveaux.isNotEmpty() && !confirme) {
            acteAConfirmer = a
            return
        }
        acteAConfirmer = null
        var crees = 0
        val creesListe = mutableListOf<Personne>()

        // G\u00E9n\u00E9aPoche 10 : appui long sur un bloc = EDITION des champs de
        // la fiche (chantier 12.0 : plus aucun acte stock\u00E9 \u00E0 mettre \u00E0 jour).
        val edition = a.editionFiche

        // Trouve une personne existante (par id ou nom+premoms), sinon la cree.
        fun trouverOuCreer(id: Long, nomSaisi: String, prenomsSaisis: String, sexeDefaut: String,
            dateNaiss: String = "", forcer: Boolean = false): Personne? {
            personneParId(personnes, id)?.let { return it }
            val n = nomSaisi.trim()
            val pr = prenomsSaisis.trim()
            if (n.isEmpty() && pr.isEmpty()) return null
            // v0.77 : un VRAI doublon = même nom, mêmes prénoms ET même
            // date de naissance. Une date différente (ou le drapeau "Créer
            // une nouvelle fiche") = homonyme : une nouvelle fiche est créée.
            // v0.99 : matching delegue a la fonction pure matchPersonneActe.
            if (!forcer) matchPersonneActe(personnes, n, pr, dateNaiss)?.let { return it }
            val np = Personne(
                id = Stockage.prochainId(ctx),
                nom = n, prenoms = pr, sexe = if (sexeDefaut.isNotEmpty()) sexeDefaut else ""
            )
            personnes.add(np)
            IndexPersonnes.invalider()
            crees += 1
            creesListe.add(np)
            return np
        }

        // v0.99 : incoherences detectees entre un age saisi et la fiche.
        var incoherenceAge = ""
        // Renseigne les champs du parent : toute valeur saisie non vide
        // REMPLACE celle de la fiche (v0.60 : synchronisation totale).
        fun renseigner(c: Personne?, ne: String, lieu: String, dept: String, prof: String, dec: String, lieuDec: String,
            age: String = "", situation: String = "", domicile: String = "", sourceCalcul: String = "") {
            // v0.99 : delegue a la fonction pure renseignerChampsActe ; un
            // message d'incoherence d'age est conserve pour le message final.
            val inc = renseignerChampsActe(c, ne, lieu, dept, prof, dec, lieuDec, a.date, edition,
                age, situation, domicile, sourceCalcul)
            if (inc != null) incoherenceAge = (if (incoherenceAge.isBlank()) "" else incoherenceAge + " ") + inc
        }

        fun lierParent(enfant: Personne, parent: Personne?, estMere: Boolean) {
            // v0.99 : delegue a la fonction pure lierParentActe.
            lierParentActe(enfant, parent, estMere)
        }

        val p = trouverOuCreer(a.personneId, a.nom, a.prenoms, a.sexe, if (a.type == "N") a.date else "", a.persNouvelle || "pers" in a.nouveauxForces)
        if (p == null) {
            message = "Acte non enregistr\u00E9 : personne concern\u00E9e non identifi\u00E9e."
            return
        }


        // v0.151 : texte "et de Y" des actes de mariage (bloc Observations).
        fun epouseActe(): String =
            if (a.type == "M" && (a.marieeNom.isNotBlank() || a.marieePrenoms.isNotBlank()))
                " et de " + (a.marieePrenoms.trim() + " " + a.marieeNom.trim()).trim() else ""
        // v0.60 : synchronisation TOTALE - le formulaire est la reference
        // pour tout champ non vide, identite comprise.
        // v0.65 : tout changement d'IDENTITE est signal\u00E9 dans le message
        // final (un m\u00E9lange de champs ne peut plus passer inaper\u00E7u).
        var identiteTxt = ""
        if (a.nom.isNotBlank() && cle(p.nom) != cle(a.nom.trim()))
            identiteTxt += "Nom modifi\u00E9 : " + p.nom + " \u2192 " + a.nom.trim() + ". "
        if (a.prenoms.isNotBlank() && clePrenoms(p.prenoms) != clePrenoms(a.prenoms.trim()))
            identiteTxt += "Pr\u00E9noms modifi\u00E9s : " + p.prenoms + " \u2192 " + a.prenoms.trim() + ". "
        if (a.profession.isNotBlank() && p.profession.trim() != a.profession.trim())
            identiteTxt += "Profession modifi\u00E9e : " + p.profession + " \u2192 " + a.profession.trim() + ". "
        if (a.nom.isNotBlank()) p.nom = a.nom.trim()
        if (a.prenoms.isNotBlank()) p.prenoms = a.prenoms.trim()
        val snapMarie = snapMariage(p)  // v0.158 : premier mariage protege en cas de remariage
        // Date, heure et lieu de l'acte selon son type (fiche de la personne concernee).
        // Nouvel acte : ne remplit que les champs encore vides. Edition : le
        // formulaire pre-rempli devient la reference (champ vide = efface).
        // v0.73 : bug CORRIGE - en edition, une COMMUNE ou un
        // DEPARTEMENT vide EFFACE la valeur de la fiche (la correction
        // reste desormais enregistree) ; le departement est normalise
        // partout (2 chiffres).
        when (a.type) {
            "N" -> {
                if (edition || a.date.isNotBlank()) p.dateNaissance = dateGreg(a.date)
                if (edition || a.heure.isNotBlank()) p.heureNaissance = a.heure
                if (edition || a.commune.isNotBlank()) p.lieuNaissance = a.commune.trim()
                if (edition || a.dept.isNotBlank()) p.deptNaissance = normaliserDept(a.dept)
            }
            "B" -> {
                if (edition || a.date.isNotBlank()) p.dateBapteme = dateGreg(a.date)
                if (edition || a.heure.isNotBlank()) p.heureBapteme = a.heure
                if (edition || a.commune.isNotBlank()) p.lieuBapteme = a.commune.trim()
                if (edition || a.dept.isNotBlank()) p.deptBapteme = normaliserDept(a.dept)
            }
            "M" -> {
                if (edition || a.date.isNotBlank()) p.dateMariage = dateGreg(a.date)
                if (edition || a.heure.isNotBlank()) p.heureMariage = a.heure
                if (edition || a.commune.isNotBlank()) p.lieuMariage = a.commune.trim()
                if (edition || a.dept.isNotBlank()) p.deptMariage = normaliserDept(a.dept)
            }
            "D" -> {
                if (edition || a.date.isNotBlank()) p.dateDeces = dateGreg(a.date)
                if (edition || a.heure.isNotBlank()) p.heureDeces = a.heure
                if (edition || a.commune.isNotBlank()) p.lieuDeces = a.commune.trim()
                if (edition || a.dept.isNotBlank()) p.deptDeces = normaliserDept(a.dept)
            }
            "S" -> {
                if (edition || a.date.isNotBlank()) p.dateSepulture = dateGreg(a.date)
                if (edition || a.heure.isNotBlank()) p.heureSepulture = a.heure
                if (edition || a.commune.isNotBlank()) p.lieuSepulture = a.commune.trim()
                if (edition || a.dept.isNotBlank()) p.deptSepulture = normaliserDept(a.dept)
            }
        }
        if (edition || a.profession.isNotBlank()) p.profession = a.profession.trim()

        // v0.98 : nouveaux champs B/M/D/S. Nouvel acte : remplis s'ils sont
        // encore vides sur la fiche ; EDITION : le formulaire est la
        // reference (un champ laisse vide EFFACE la valeur de la fiche).
        // v0.99 : delegue a la fonction pure majChamp98 (LogiqueActe.kt).
        fun maj98(actuel: String, saisi: String, greg: Boolean = false): String =
            majChamp98(actuel, saisi, edition, greg)
        p.declNDate = maj98(p.declNDate, a.declNDate, greg = true)
        p.declNHeure = maj98(p.declNHeure, a.declNHeure)
        p.bLegitime = maj98(p.bLegitime, a.bLegitime)
        p.contratMariage = maj98(p.contratMariage, a.contratMariage)
        p.dispenses = maj98(p.dispenses, a.dispenses)
        p.declDDate = maj98(p.declDDate, a.declDDate, greg = true)
        p.declDHeure = maj98(p.declDHeure, a.declDHeure)
        p.declarantNom = maj98(p.declarantNom, a.declarantNom)
        p.declarantProfession = maj98(p.declarantProfession, a.declarantProfession)
        p.declarantDomicile = maj98(p.declarantDomicile, a.declarantDomicile)
        // v0.148 : age et relation du declarant ; lien vers sa fiche (formulaire = reference).
        p.declarantAge = maj98(p.declarantAge, a.declarantAge)
        p.declarantRelation = maj98(p.declarantRelation, a.declarantRelation)
        if (a.type == "D") {
            if (a.declarantEnfantId != 0L || edition) p.declarantId = a.declarantEnfantId
            // La fiche du declarant resservit : naissance approximative aussitot
            // calculee depuis son age, controle de coherence, profession/domicile manquants.
            val decl = personneParId(personnes, p.declarantId)
            if (decl != null && decl.id != p.id) {
                val dateDecl = a.declDDate.ifBlank { a.date }
                val incohD = naissanceDepuisAge(decl, dateDecl, a.declarantAge, "l'acte de d\u00E9c\u00E8s de " + p.titre(), p.id)
                if (incohD != null) incoherenceAge = (if (incoherenceAge.isBlank()) "" else incoherenceAge + " ") + incohD
                if (decl.profession.isBlank() && a.declarantProfession.isNotBlank()) decl.profession = a.declarantProfession
                if (decl.domicile.isBlank() && a.declarantDomicile.isNotBlank()) decl.domicile = a.declarantDomicile
            }
        }
        p.ceremonieSDate = maj98(p.ceremonieSDate, a.ceremonieSDate, greg = true)
        p.cimetiere = maj98(p.cimetiere, a.cimetiere)
        p.concession = maj98(p.concession, a.concession)
        p.ministreCulte = maj98(p.ministreCulte, a.ministreCulte)

        // v0.97 : mentions marginales d'un acte de naissance (remplies si
        // vides) ; elles completent aussi le MARIAGE / DECES de la fiche
        // quand ces dates sont encore inconnues.
        if (a.type == "N") {
            if (a.mentionMDate.isNotBlank()) {
                if (p.mentionMDate.isBlank()) p.mentionMDate = dateGreg(a.mentionMDate)
                if (p.mentionMLieu.isBlank()) p.mentionMLieu = a.mentionMLieu.trim()
                if (p.dateMariage.isBlank() && dateValide(p.mentionMDate)) {
                    p.dateMariage = p.mentionMDate
                    if (p.lieuMariage.isBlank()) p.lieuMariage = p.mentionMLieu.trim()
                }
            }
            if (a.mentionDDate.isNotBlank()) {
                if (p.mentionDDate.isBlank()) p.mentionDDate = dateGreg(a.mentionDDate)
                if (p.mentionDLieu.isBlank()) p.mentionDLieu = a.mentionDLieu.trim()
                if (p.dateDeces.isBlank() && dateValide(p.mentionDDate)) {
                    p.dateDeces = p.mentionDDate
                    if (p.lieuDeces.isBlank()) p.lieuDeces = p.mentionDLieu.trim()
                }
            }
            // v0.99 : la mention marginale de MARIAGE est NOMINATIVE : nom
            // et prenoms saisis dans le formulaire (ou fiche choisie) ->
            // fiche existante reutilisee (anti-doublon) ou creee, liee
            // comme conjoint, et son mariage est complete d'apres la mention.
            if (a.mentionMNom.isNotBlank() || a.mentionMPrenoms.isNotBlank()) {
                val conjM = trouverOuCreer(0L, a.mentionMNom, a.mentionMPrenoms,
                    if (p.sexe == "F") "M" else "F", "", false)
                if (conjM != null && conjM.id != p.id) {
                    if (p.conjoint == 0L && conjM.conjoint == 0L) {
                        p.conjoint = conjM.id
                        conjM.conjoint = p.id
                    } else if (!p.conjointsSupp.contains(conjM.id) && !conjM.conjointsSupp.contains(p.id)) {
                        p.conjointsSupp.add(conjM.id)
                    }
                    if (p.mentionMDate.isNotBlank() && conjM.dateMariage.isBlank() && dateValide(p.mentionMDate)) {
                        conjM.dateMariage = p.mentionMDate
                        if (conjM.lieuMariage.isBlank()) conjM.lieuMariage = p.mentionMLieu.trim()
                    }
                }
            }
        }

        // G\u00E9n\u00E9aPoche 3 : "Enfant" du menu Saisie : la naissance est
        // rattach\u00E9e au parent choisi (et \u00E0 son conjoint). Aucun doublon.
        // GeneaPoche 12 : BUG CORRIGE - le refus de lien ne peut plus etre
        // ecrase par le message final "Acte enregistre" (trompeur) : le
        // refus est memorise et rappele a la fin de l'enregistrement.
        var refusLienTxt = ""
        if (a.type == "N" && a.parentPourEnfant != 0L) {
            val parentChoisi = personneParId(personnes, a.parentPourEnfant)
            if (parentChoisi != null && parentChoisi.id != p.id) {
                // G\u00E9n\u00E9aPoche 10 : COH\u00C9RENCE, l'enfant ne na\u00EEt pas avant son parent.
                // GeneaPoche 11 : UNE SEULE regle (incoherenceParente),
                // le conjoint du parent est teste au meme titre.
                val refusN = incoherenceParente(parentChoisi, p.dateNaissance)
                    ?: personneParId(personnes, parentChoisi.conjoint)?.let { co -> incoherenceParente(co, p.dateNaissance) }
                if (refusN != null) {
                    refusLienTxt = refusN
                } else {
                    if (parentChoisi.sexe == "F") {
                        if (p.mere == 0L) p.mere = parentChoisi.id
                    } else {
                        if (p.pere == 0L) p.pere = parentChoisi.id
                    }
                    if (!parentChoisi.enfants.contains(p.id)) parentChoisi.enfants.add(p.id)
                    val conjointDuParent = personneParId(personnes, parentChoisi.conjoint)
                    if (conjointDuParent != null && !conjointDuParent.enfants.contains(p.id) && incoherenceParente(conjointDuParent, p.dateNaissance) == null) {
                        conjointDuParent.enfants.add(p.id)
                    }
                }
            }
        }

        // Pere et mere de la personne concernee.
        // v0.65 : l'identifiant du parent li\u00E9 n'est gard\u00E9 QUE si le nom
        // saisi est rest\u00E9 le sien : un homonyme ne d\u00E9route plus le lien,
        // une correction de nom ne force plus l'ancienne fiche.
        val pereLie = personneParId(personnes, p.pere)
        val idPere = if (pereLie != null && a.pereNom.isNotBlank() &&
            cle(pereLie.nom) == cle(a.pereNom) &&
            clePrenoms(pereLie.prenoms) == clePrenoms(a.perePrenoms)) pereLie.id else 0L
        val pere = trouverOuCreer(idPere, a.pereNom, a.perePrenoms, "M", a.pereNe, "pere" in a.nouveauxForces)
        renseigner(pere, a.pereNe, a.pereLieu, a.pereDept, a.pereProf, a.pereDeces, a.pereLieuDeces,
            a.pereAge, a.pereSituation, a.pereDomicile, "l'acte de naissance de " + p.titre())
        lierParent(p, pere, false)
        val mereLie = personneParId(personnes, p.mere)
        val idMere = if (mereLie != null && a.mereNom.isNotBlank() &&
            cle(mereLie.nom) == cle(a.mereNom) &&
            clePrenoms(mereLie.prenoms) == clePrenoms(a.merePrenoms)) mereLie.id else 0L
        val mere = trouverOuCreer(idMere, a.mereNom, a.merePrenoms, "F", a.mereNe, "mere" in a.nouveauxForces)
        renseigner(mere, a.mereNe, a.mereLieu, a.mereDept, a.mereProf, a.mereDeces, a.mereLieuDeces,
            a.mereAge, a.mereSituation, a.mereDomicile, "l'acte de naissance de " + p.titre())
        lierParent(p, mere, true)

        // v0.60 : le nom saisi pour un parent est TOUJOURS la reference :
        // s'il correspond a une AUTRE fiche que le lien actuel, le lien de
        // parente est REMPLACE (reparation des liens errones, ex une mere
        // pointant sur la belle-mere). En EDITION seulement, un nom laisse
        // vide RETIRE le lien. La coherence des dates est respectee.
        // v0.64 : plus AUCUN remplacement de lien silencieux. Un refus
        // (incoherenceParente) est EXPLIQUE a l'utilisateur, un remplacement
        // ou un retrait est CONFIRME en clair dans le message final.
        var retourLiens = ""
        var refusParentTxt = ""
        val ancienPere = personneParId(personnes, p.pere)
        if (pere == null) {
            // v0.65 : le lien n'est retir\u00E9 que si un nom rempli \u00E0
            // l'ouverture a \u00E9t\u00E9 vid\u00E9 (action explicite).
            if (edition && a.pereNomInit.isNotBlank()) {
                ancienPere?.enfants?.remove(p.id)
                p.pere = 0L
                retourLiens += "Lien du p\u00E8re retir\u00E9. "
            }
        } else if (pere.id != p.pere) {
            val motifP = incoherenceParente(pere, p.dateNaissance)
            if (motifP == null) {
                ancienPere?.enfants?.remove(p.id)
                p.pere = pere.id
                retourLiens += "P\u00E8re de la fiche remplac\u00E9 : " + (ancienPere?.titre() ?: "aucun") + " \u2192 " + pere.titre() + ". "
            } else {
                refusParentTxt += "P\u00E8re NON remplac\u00E9 : " + motifP + " "
            }
        }
        val ancienneMere = personneParId(personnes, p.mere)
        if (mere == null) {
            // v0.65 : le lien n'est retir\u00E9 que si un nom rempli \u00E0
            // l'ouverture a \u00E9t\u00E9 vid\u00E9 (action explicite).
            if (edition && a.mereNomInit.isNotBlank()) {
                ancienneMere?.enfants?.remove(p.id)
                p.mere = 0L
                retourLiens += "Lien de la m\u00E8re retir\u00E9. "
            }
        } else if (mere.id != p.mere) {
            val motifM = incoherenceParente(mere, p.dateNaissance)
            if (motifM == null) {
                ancienneMere?.enfants?.remove(p.id)
                p.mere = mere.id
                retourLiens += "M\u00E8re de la fiche remplac\u00E9e : " + (ancienneMere?.titre() ?: "aucune") + " \u2192 " + mere.titre() + ". "
            } else {
                refusParentTxt += "M\u00E8re NON remplac\u00E9e : " + motifM + " "
            }
        }

        // v0.99 : age de la personne concernee (mariage, deces, sepulture) :
        // date de naissance approximative + controle de coherence.
        if (a.ageConcerne.isNotBlank() && a.type != "N") {
            val lib = when (a.type) {
                "M" -> "l'acte de mariage"
                "B" -> "l'acte de bapt\u00eame"
                "D" -> "l'acte de d\u00e9c\u00e8s"
                else -> "l'acte de s\u00e9pulture"
            }
            val inc = naissanceDepuisAge(p, a.date, a.ageConcerne, lib + " de " + p.titre() + epouseActe(), p.id)
            if (inc != null) incoherenceAge = (if (incoherenceAge.isBlank()) "" else incoherenceAge + " ") + inc
        }

        // Mariee et ses parents (mariage uniquement).
        var mariee: Personne? = null
        if (a.type == "M") {
            mariee = trouverOuCreer(a.marieeId, a.marieeNom, a.marieePrenoms, "F", "", "mariee" in a.nouveauxForces)
            if (mariee != null) {
                val snapMariee = snapMariage(mariee)
                if (a.date.isNotBlank()) mariee.dateMariage = dateGreg(a.date)
                if (a.heure.isNotBlank()) mariee.heureMariage = a.heure
                if (a.commune.isNotBlank()) mariee.lieuMariage = a.commune.trim()
                if (a.dept.isNotBlank()) mariee.deptMariage = normaliserDept(a.dept)
                if (!edition) {
                    // v0.158 : un remariage va dans l'union, pas par-dessus le premier mariage.
                    rangerRemariage(mariee, snapMariee, p)
                    rangerRemariage(p, snapMarie, mariee)
                }
                if (a.marieeProf.isNotBlank()) mariee.profession = a.marieeProf.trim()
                if (a.marieeAge.isNotBlank()) {
                    val inc = naissanceDepuisAge(mariee, a.date, a.marieeAge, "l'acte de mariage de " + p.titre() + epouseActe(), p.id)
                    if (inc != null) incoherenceAge = (if (incoherenceAge.isBlank()) "" else incoherenceAge + " ") + inc
                }
                val mMar = trouverOuCreer(a.mMarieeId, a.mMarieeNom, a.mMarieePrenoms, "F", "", "mMariee" in a.nouveauxForces)
                renseigner(mMar, a.mMarieeNe, a.mMarieeLieu, a.mMarieeDept, a.mMarieeProf, a.mMarieeDeces, a.mMarieeLieuDeces)
                lierParent(mariee, mMar, true)
            }
        }

        // Contenu memorise dans l'acte : description, ages, temoins, signataires.
        fun descriptionParent(nomComplet: String, ne: String, lieu: String, dept: String, prof: String, dec: String, lieuDec: String): String {
            if (nomComplet.isBlank()) return ""
            val m = mutableListOf<String>()
            m.add(nomComplet.trim())
            if (ne.isNotBlank()) {
                val age = ageActe(a.date, ne)
                m.add("n\u00E9(e) le " + dateAffichee(ne) + (if (age.isNotEmpty()) " (" + age + " \u00E0 l'acte)" else ""))
            }
            if (lieu.isNotBlank()) m.add("\u00E0 " + lieuAffiche(lieu))
            if (prof.isNotBlank()) m.add(prof.trim())
            if (dec.isNotBlank()) m.add("d\u00E9c\u00E9d\u00E9(e) le " + dateAffichee(dec) + (if (lieuDec.isNotBlank()) " \u00E0 " + lieuAffiche(lieuDec) else ""))
            return m.joinToString(", ")
        }

        // Chantier 12.0 : plus AUCUN acte stocke dans l'app. La coche
        // "Enregistre" du formulaire est PERSISTEE par type sur la fiche
        // (miroir sur la mariee pour un mariage).
        // v0.106 : les EPOUX sont RATTACHES l'un a l'autre (le marie et la
        // mariee de l'acte deviennent conjoints), sexes completes si inconnus.
        if (a.type == "M" && mariee != null) {
            lierConjointsActe(p, mariee)
            if (p.sexe.isBlank() && !edition) p.sexe = "M"
            if (mariee.sexe.isBlank() && !edition) mariee.sexe = "F"
        }
        p.definirEnregistre(a.type, a.enregistre)
        if (mariee != null) mariee.definirEnregistre(a.type, a.enregistre)
        // v0.92 : source choisie sur le formulaire = CITATION (numero d'acte,
        // vue n sur le total) rattachee a la personne (et a la mariee).
        if (a.sourceId != 0L && sourceParId(sources, a.sourceId) != null) {
            val cibleCit = if (a.type == "N" || a.type == "B" || a.type == "M" || a.type == "D" || a.type == "S") a.type else "P"
            val concernes = listOfNotNull(p, mariee)
            for (pc in concernes) {
                val ex = citations.firstOrNull { it.sourceId == a.sourceId && it.personneId == pc.id && it.cible == cibleCit }
                if (ex != null) {
                    ex.numeroActe = a.numeroActe
                    ex.vue = a.vue
                    ex.vueTotal = a.vueTotal
                    ex.fiabilite = a.fiabiliteSource
                } else {
                    citations.add(
                        Citation(
                            id = Stockage.prochainId(ctx), sourceId = a.sourceId, personneId = pc.id,
                            cible = cibleCit, numeroActe = a.numeroActe, vue = a.vue,
                            vueTotal = a.vueTotal, fiabilite = a.fiabiliteSource
                        )
                    )
                }
            }
        }
        // v0.80 : sur un DECES ou une SEPULTURE, le conjoint est EN VIE
        // (declarant possible) ou DECEDE AVANT (veuf/veuve) : le choix du
        // formulaire est PERSISTE sur la fiche (chantier 12.0 : plus de
        // transcription d'acte pour le porter).
        if (a.type == "D" || a.type == "S") {
            p.conjointEnVieDeces = a.conjointEnVie
            if (!a.conjointEnVie) {
                // v0.80 : un conjoint DECEDE AVANT sans date de deces connue
                // recoit "avant aaaa" sur sa fiche (qualification valide).
                val conjFiche = personneParId(personnes, a.marieeId)
                val anneeConj = anneeDe(a.date)
                if (conjFiche != null && conjFiche.dateDeces.isBlank() && anneeConj != null) {
                    conjFiche.dateDeces = "avant " + anneeConj.toString()
                }
            }
        }

        // v0.73 : COHERENCE - chaque temoin (parrain, marraine, pretre,
        // officier, temoin) est rattache a une FICHE : la personne
        // existante est reutilisee, sinon une fiche est creee, et le lien
        // temoin de l'acte est enregistre.
        val fichesTemoins = mutableListOf<Personne>()
        a.temoins.filter { it.nom.isNotBlank() }.forEach { t ->
            val ficheT = trouverOuCreer(t.id, t.nom, t.prenoms, "", "", t.nouveau) ?: return@forEach
            fichesTemoins.add(ficheT)
            if (t.profession.isNotBlank() && ficheT.profession.isBlank()) ficheT.profession = t.profession.trim()
            // v0.97 : situation, domicile et date de naissance CALCULEE du
            // temoin d'apres son age a l'acte.
            if (t.situation.isNotBlank()) ficheT.situation = t.situation.trim()
            if (t.domicile.isNotBlank()) ficheT.domicile = t.domicile.trim()
            // v0.99 : date de naissance approximative du temoin PARTOUT ou
            // un age est saisi (tous les types d'acte, plus seulement N),
            // avec controle de coherence rappele au message final.
            val libActe = when (a.type) {
                "N" -> "l'acte de naissance"
                "B" -> "l'acte de bapt\u00eame"
                "M" -> "l'acte de mariage"
                "D" -> "l'acte de d\u00e9c\u00e8s"
                else -> "l'acte de s\u00e9pulture"
            }
            val incohT = naissanceDepuisAge(ficheT, a.date, t.age, libActe + " de " + p.titre() + epouseActe(), p.id)
            if (incohT != null) incoherenceAge = (if (incoherenceAge.isBlank()) "" else incoherenceAge + " ") + incohT
            if (!p.temoinsDe(a.type).contains(ficheT.id)) p.temoinsDe(a.type).add(ficheT.id)
            if (a.type == "M" && mariee != null && !mariee.temoinsDe(a.type).contains(ficheT.id)) {
                mariee.temoinsDe(a.type).add(ficheT.id)
            }
        }

        // FIX v0.83 (chantier 12.0) : les coches "Signe" du formulaire
        // DISPARAISSAIENT apres enregistrement (seul l'enfant declarant
        // d'un deces etait persiste). Chaque libelle de signataire est
        // desormais converti en id de fiche et ECRIT dans la liste des
        // signataires du type d'acte ; le formulaire est la reference :
        // une coche retiree fait disparaitre le signataire.
        fun idSignataire(l: String): Long? = when {
            l == "P\u00E8re" -> 0L
            l == "Concern\u00e9(e)" -> p.id
            l == "M\u00E8re" -> mere?.id
            l == "Mari\u00E9e" || l == "Conjoint(e)" -> mariee?.id
            l == "P\u00E8re de la mari\u00E9e" -> mariee?.let { personneParId(personnes, it.pere) }?.id
            l == "M\u00E8re de la mari\u00E9e" -> mariee?.let { personneParId(personnes, it.mere) }?.id
            l == "Enfant d\u00E9clarant" -> if (a.declarantEnfantId != 0L) a.declarantEnfantId else null
            l == "Pr\u00EAtre" || l == "Officier d'\u00E9tat civil" -> {
                val i = a.temoins.indexOfFirst { it.role == l }
                if (i >= 0) fichesTemoins.getOrNull(i)?.id else null
            }
            // v0.73 : sur un bapteme, parrain et marraine signent.
            l == "Parrain" -> fichesTemoins.getOrNull(0)?.id
            l == "Marraine" -> fichesTemoins.getOrNull(1)?.id
            l.startsWith("T\u00E9moin ") ->
                l.removePrefix("T\u00E9moin ").toIntOrNull()?.let { fichesTemoins.getOrNull(it - 1)?.id }
            else -> null
        }
        val listeS = p.signatairesDe(a.type)
        listeS.clear()
        a.signataires.mapNotNull { idSignataire(it) }.distinct().forEach { listeS.add(it) }
        // Enfant declarant d'un deces : mene en tete s'il n'est pas deja la.
        if (a.type == "D" && a.declarantEnfantId != 0L && !listeS.contains(a.declarantEnfantId)) {
            listeS.add(a.declarantEnfantId)
        }
        // Miroir : la mariee porte les memes signataires de mariage.
        if (a.type == "M" && mariee != null) {
            val listeM = mariee.signatairesDe("M")
            listeM.clear()
            listeS.forEach { listeM.add(it) }
        }

        // v0.151 : provenance des fiches creees par cet acte (bloc Observations).
        creesListe.forEach { np ->
            np.creeDepuis = origineCreation(a.type, (a.prenoms.trim() + " " + a.nom.trim()).trim(), epouseActe(), a.date)
            np.creeDepuisFiche = p.id
        }
        enregistrer()
        // v0.98 : le journal est resynchronise IMMEDIATEMENT pour les
        // personnes touchees : la coche "Enregistre" retire (ou remet)
        // la recherche sans attendre le prochain scan complet.
        completerJournal(setOf(p.id) + listOfNotNull(mariee?.id).toSet() + fichesTemoins.map { it.id }.toSet())
        // GeneaPoche 12 : message final EXACT - le lien refuse est rappele
        // (l'acte est conserve, SANS le lien de parente).
        // v0.64 : message COMPLET - refus parentPourEnfant, refus ou
        // remplacement de lien pere/mere, puis le resume de l'acte.
        val resumeActe =
            (if (edition) "Acte modifi\u00E9 : " else "Acte enregistr\u00E9 : ") + libelleType(a.type) +
                (if (crees > 0) " ; " + crees.toString() + " personne(s) cr\u00E9\u00E9e(s)" else "")
        message =
            (if (refusLienTxt.isNotEmpty()) refusLienTxt + " L'acte reste enregistr\u00E9, SANS le lien de parent\u00E9. " else "") +
            refusParentTxt +
            (if (incoherenceAge.isNotBlank()) incoherenceAge.trim() + " " else "") +
            identiteTxt +
            (if (retourLiens.isNotEmpty()) retourLiens.trim() + " " else "") +
            resumeActe
    }

    // Chargement uniquement apres deverrouillage (rien ne s'affiche sans PIN).
    // G1-04/G1-05/G1-06 : lecture tout-ou-rien avec repli sur la copie .bak ;
    // tout fichier illisible BLOQUE l'enregistrement (rien n'est ecrase).
    LaunchedEffect(verrou.deverrouille) {
        if (verrou.deverrouille && !charge) {
            // G2-06 : dechiffrement HORS du thread principal.
            occupation = "Chargement des donn\u00E9es\u2026"
            val charges = withContext(Dispatchers.IO) {
                Triple(Stockage.charger(ctx), Stockage.chargerJournal(ctx), Stockage.chargerSources(ctx))
            }
            // v0.187 : notes libres et carnets (chiffres) ne se lisent qu'APRES le deverrouillage.
            val notesCarnets = withContext(Dispatchers.IO) {
                Triple(Stockage.lireNotesLibres(ctx), modeleNotes.lireFichier(), modeleNegatives.lireFichier())
            }
            notesLibres = notesCarnets.first
            modeleNotes.appliquer(notesCarnets.second)
            modeleNegatives.appliquer(notesCarnets.third)
            val rp = charges.first
            val rj = charges.second
            val rs = charges.third
            personnes.addAll(rp.liste)
            IndexPersonnes.invalider()
            pistes.addAll(rj.liste)
            appliquerCatalogue(rs)
            sosaCujus = Stockage.lireSosaCujus(ctx)
            fichiersIllisibles = listOf(rp, rj, rs).filter { it.illisible }.map { it.nom }
            // Chantier 12.0 : MIGRATION - les actes stockes (v0.82 et
            // avant) ne le sont plus ; on lit actes.bin UNE DERNIERE FOIS
            // pour poser la coche "Enregistr\u00E9" correspondante sur chaque
            // fiche, puis le stockage des actes est purg\u00E9 definitivement.
            val texteActes = withContext(Dispatchers.IO) {
                Stockage.lireTexteActesLegacy(ctx)
            }
            if (texteActes != null) {
                try {
                    val tableau = org.json.JSONArray(texteActes)
                    for (i in 0 until tableau.length()) {
                        val acte = tableau.optJSONObject(i) ?: continue
                        val pid = acte.optLong("personneId")
                        val type = acte.optString("type")
                        personneParId(personnes, pid)?.let { q -> q.definirEnregistre(type, true) }
                    }
                } catch (e: Exception) {
                    // JSON illisible : la migration est sautee, les coches
                    // seront posees a la main (rien n'est perdu ailleurs).
                }
                withContext(Dispatchers.IO) { Stockage.purgerActes(ctx) }
                enregistrer()
            }
            // v0.151 : a chaque ouverture (installation ou fermeture complete),
            // l'application affiche le Journal : aucun ecran n'est restaure.
            charge = true
            occupation = ""
            if (fichiersIllisibles.isEmpty()) {
                // G5 : le cache part du contenu exact du disque : le premier
                // enregistrement ne reecrit que ce qui a vraiment change.
                // v0.81 : la reconstruction des JSON tourne HORS du thread
                // principal (avec un instantane des listes, aucune mutation
                // concurrente) : le premier ecran s'affiche sans attendre,
                // la preparation du journal suit des que le calcul est fini.
                try {
                    val instantaneP = personnes.toList()
                    val instantaneJ = pistes.toList()
                    val (chaineP, chaineJ) = withContext(Dispatchers.Default) {
                        val tp = org.json.JSONArray(); instantaneP.forEach { tp.put(it.versJson()) }
                        val tj = org.json.JSONArray(); instantaneJ.forEach { tj.put(it.versJson()) }
                        Pair(tp.toString(), tj.toString())
                    }
                    derniersJson["personnes"] = chaineP
                    derniersJson["journal"] = chaineJ
                } catch (e: Exception) {
                    derniersJson.clear()
                }
                // v0.174 : le banc d'essai emulateur (pile du fil principal) a montre que
                // verifierLiensEtRapporter + completerJournal (suggestions de 5 000 personnes) bloquaient
                // l'ecran 2 s sur serveur apres le PIN : ils tournent maintenant hors du fil principal.
                if (personnes.isEmpty()) {
                    verifierLiensEtRapporter()
                    completerJournal()
                }
                // v0.156 : renumerotation a l'ouverture (Sosa, d'Aboville, lettres des
                // conjoints) : les donnees deja saisies recoivent les nouveaux numeros ;
                // seuls les fichiers reellement modifies sont reecrits.
                // v0.170 : cet enregistrement complet (a CHAQUE deverrouillage, donc aussi apres une
                // rotation d'ecran + PIN) figeait l'ecran plus de 4 s avec 5 000 personnes : il se fait
                // maintenant hors du fil principal, sous le voile qui bloque les touches.
                if (personnes.isNotEmpty()) {
                    modele.blocage = true
                    try {
                        withContext(Dispatchers.Default) {
                            verifierLiensEtRapporter()
                            completerJournal()
                            enregistrer()
                        }
                    } catch (e: Exception) {
                        message = messageErreur(e, "\u00C9chec de l'enregistrement initial.")
                    } finally {
                        modele.blocage = false
                    }
                }
            }
        }
        // G1-14 : au verrouillage, PLUS AUCUNE donnee ne reste en memoire
        // (personnes, journal, fiche ouverte, pile de navigation).
        if (!verrou.deverrouille && charge) {
            personnes.clear()
            IndexPersonnes.invalider()
            pistes.clear()
            sources.clear()
            citations.clear()
            pileFiches.clear()
            notesLibres = ""
            modeleNotes.vider()
            modeleNegatives.vider()
            // v0.152 : le dernier ecran est retrouve apres le deverrouillage.
            if (idOuvert != 0L) modele.ficheAvantVerrou = idOuvert
            idOuvert = 0L
            charge = false
        }
    }
    LaunchedEffect(Unit) { aPin = Stockage.aPin(ctx) }

    // v0.152 : apres un verrouillage puis le PIN, retour a la derniere fiche ouverte.
    LaunchedEffect(charge, verrou.deverrouille) {
        if (charge && verrou.deverrouille && modele.ficheAvantVerrou != 0L) {
            val f = modele.ficheAvantVerrou
            modele.ficheAvantVerrou = 0L
            if (personneParId(personnes, f) != null) idOuvert = f
        }
    }

    // Diagnostics annonces au premier deverrouillage
    LaunchedEffect(charge, verrou.deverrouille) {
        if (charge && verrou.deverrouille && !cujasOuvert) {
            cujasOuvert = true
            // v0.152 : plus d'ouverture automatique du de cujus (cold start = Journal).
            // GeneaPoche 12 : diagnostic de l'arbre annonce a l'ouverture de
            // l'application (anomalies + doublons + branches isolees).
            // v0.222 : calcul HORS du fil principal (il figeait l'ecran plusieurs secondes au demarrage
            // sur une grosse base). Une erreur de concurrence (fiche modifiee pendant le calcul) = pas d'annonce.
            val nbDiag = try {
                kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) {
                    anomaliesDeLArbre(personnes, anomaliesIgnorees).size +
                        doublonsPotentiels(personnes, doublonsGardes).size +
                        personnesIsolees(personnes).size
                }
            } catch (e: Exception) { 0 }
            if (nbDiag > 0) {
                message = "Diagnostic de l'arbre : " + nbDiag.toString() +
                    " point(s) \u00E0 examiner (onglet Journal)."
            }
            // G\u00E9n\u00E9aPoche 11 (11.1) : rappels de recherches \u00E0 faire,
            // annonc\u00E9s \u00E0 l'ouverture comme le diagnostic (r\u00E8gle des 75 ans).
            val limiteAlertes = anneeCourante() - 75
            // v0.250 : parcours protege : une modification de la liste des recherches pendant le comptage
            // (banc, telephone moyen : ConcurrentModificationException au demarrage) ne doit plus fermer l'application.
            val nbRech = try {
                pistes.toList().count { ps ->
                    !ps.faite && (anneeCiblePiste(ps) == null || anneeCiblePiste(ps)!! <= limiteAlertes)
                }
            } catch (e: ConcurrentModificationException) { 0 }
            if (nbRech > 0) {
                val alerte = "Rappels : " + nbRech.toString() +
                    " recherche(s) prioritaire(s) \u00E0 faire (onglet Journal)."
                message = if (nbDiag > 0) message + " " + alerte else alerte
            }
            // G\u00E9n\u00E9aPoche 12 (12.3) : alertes locales - anniversaires du jour
            // (naissance, mariage, d\u00E9c\u00E8s un jour comme aujourd'hui).
            val nbAnniv = try {
                kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.Default) { alertesDuJour(personnes).size }
            } catch (e: Exception) { 0 }
            if (nbAnniv > 0) {
                val alerteJour = "Ce jour : " + nbAnniv.toString() +
                    " \u00E9v\u00E9nement(s) d'anc\u00EAtre(s) (onglet Journal)."
                message = if (message.isNotEmpty()) message + " " + alerteJour else alerteJour
            }
        }
    }

    // ------------------------------------------------------------ Porte PIN

    if (!aPin) {
        DialogueCreationPin(onCree = { pin ->
            if (Stockage.definirPin(ctx, pin)) {
                aPin = true
                verrou.deverrouille = true
            } else {
                message = "\u00C9chec de la cr\u00E9ation du PIN."
            }
        })
    } else if (!verrou.deverrouille) {
        EcranPin(
            ctx = ctx,
            onDeverrouille = {
                Stockage.reinitialiserEchecs(ctx)
                verrou.deverrouille = true
            }
        )
    } else {
        Box {
        CompositionLocalProvider(
            LocalModeleNotes provides modeleNotes,
            LocalModeleNegatives provides modeleNegatives,
            LocalOuvrirNote provides { cle: String -> modeleNotes.demande = cle }
        ) {
        EcranApplication(
            etat = EtatApplication(
                personnes = personnes,
                cujus = personneParId(personnes, idDuCujus()),
                pistes = pistes,
                charge = charge,
                message = message,
                idOuvert = idOuvert,
                onglet = onglet,
                editionOuverte = editionOuverte,
                editionCible = editionCible,
                pickerRole = pickerRole,
                confirmSuppression = confirmSuppression,
                arbreCentre = if (arbreCentre != 0L) arbreCentre else idDuCujus(),
                // G3-17 : largeur etendue (tablette/paysage).
                deuxColonnes = classeTaille.widthSizeClass != androidx.compose.material3.windowsizeclass.WindowWidthSizeClass.Compact,
                // G3-19 : une suppression peut etre annulee.
                annulationPossible = modele.annulation != null,
                // v0.175 : un enregistrement peut etre annule.
                annulationEnregistrementPossible = modele.annulationEnregistrement != null,
                // v0.175 : date de la derniere sauvegarde (rappel).
                derniereSauvegarde = modele.derniereSauvegarde,
                // v0.78 : paires de doublons "gardees les deux".
                doublonsGardes = doublonsGardes,
                anomaliesIgnorees = anomaliesIgnorees,
                notesLibres = notesLibres,
                // 12.1 : etat de la sauvegarde automatique.
                dossierSauvegarde = dossierSauvegarde,
                seuilSauvegarde = seuilSauvegarde,
                cleRecuperation = cleRecuperation,
                sources = sources.toList(),
                citations = citations.toList()
            ),
            actions = ActionsApplication(
                onMessage = { message = it },
                onIdOuvert = { id ->
                    // Empile la fiche courante avant d'en ouvrir une autre
                    // (retour arriere = depilement).
                    if (id != 0L && idOuvert != 0L) pileFiches.add(idOuvert)
                    idOuvert = id
                },
                onRetourFiche = {
                    idOuvert = if (pileFiches.isNotEmpty()) pileFiches.removeAt(pileFiches.size - 1) else 0L
                },
                onOnglet = { onglet = it },
                onEditionOuverte = { editionOuverte = it },
                onEditionCible = { editionCible = it },
                onPickerRole = { pickerRole = it },
                onConfirmSuppression = { confirmSuppression = it },
                enregistrer = { enregistrer() },
                supprimer = { supprimer(it) },
                lier = { role, id -> lier(role, id) },
                delier = { role, id -> delier(role, id) },
                ajouterMariage = { nom, prenoms, date, commune, dept ->
                    ajouterMariage(nom, prenoms, date, commune, dept)
                },
                nouveauParent = { role, nom, prenoms -> nouveauParent(role, nom, prenoms) },
                nouveauTemoin = { type, id, nom, prenoms -> nouveauTemoin(type, id, nom, prenoms) },
                retirerTemoin = { type, id -> retirerTemoin(type, id) },
                basculerSignature = { type, id -> basculerSignature(type, id) },
                marquerEtatFamilial = { p2, cle, valeur -> marquerEtatFamilial(p2, cle, valeur) },
                majEvenement = { type, d, h, co, de, rf -> majEvenement(type, d, h, co, de, rf) },
                // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements libres de la chronologie.
                majEvenementLibre = { pers, ev -> modifierEvenementLibre(pers, ev) },
                supprimerEvenementLibre = { pers, idEv -> supprimerEvenementLibre(pers, idEv) },
                ajouterEnfant = { nom, prenoms, sexe, date ->
                    ajouterEnfant(nom, prenoms, sexe, date)
                },
                definirCujus = { cujusPreselec = it; cujusDialogue = true },
                choisirCujus = { cujusPreselec = null; cujusDialogue = true },
                renumeroter = { renumeroter(personnes, it, sosaCujus) },
                supprimerPiste = { supprimerPiste(it) },
                onBasculerEnregistre = { basculerEnregistre(it) },
                onArbreCentre = { arbreCentre = it },
                exporterGedcom = { uri, sel, ev, fmt, ph -> exporterGedcom(uri, sel, ev, fmt, ph) },
                importerGedcom = { uri -> lireGedcom(uri) },
                viderBase = { viderBase() },
                enregistrerActe = { a -> enregistrerActe(a) },
                sauvegarderBase = { uri, ph -> sauvegarderBase(uri, ph) },
                restaurerSauvegarde = { uri, ph -> restaurerSauvegardeBase(uri, ph) },
                restaurerImport = { restaurerSauvegardeImport() },
                restaurerSecours = { restaurerSecoursBak() },
                picker = { actif -> verrou.pickerOuvert = actif },
                changerPin = { dialoguePin = true },
                reglagesVerrouillage = { dialogueDelai = true },
                prochainId = { Stockage.prochainId(ctx) },
                creerSource = { src ->
                    val nid = Stockage.prochainId(ctx)
                    val neuve = src.copie()
                    sources.add(Source(nid, neuve.titre, neuve.type, neuve.commune, neuve.dept, neuve.periode,
                        neuve.depot, neuve.cote, neuve.url, neuve.transcription, neuve.notes, neuve.fiabilite))
                    enregistrer()
                    nid
                },
                enregistrerSource = { src ->
                    val i = sources.indexOfFirst { it.id == src.id }
                    if (i >= 0) sources[i] = src.copie() else sources.add(src.copie())
                    enregistrer()
                },
                supprimerSource = { id ->
                    sources.retirerSi { it.id == id }
                    citations.retirerSi { it.sourceId == id }
                    enregistrer()
                },
                enregistrerCitation = { c ->
                    if (c.id == 0L) {
                        citations.add(Citation(Stockage.prochainId(ctx), c.sourceId, c.personneId, c.cible, c.page,
                            c.numeroActe, c.vue, c.vueTotal, c.extrait, c.notes, c.fiabilite,
                            c.age, c.profession, c.situation, c.adresse))
                    } else {
                        val i = citations.indexOfFirst { it.id == c.id }
                        if (i >= 0) citations[i] = c.copie() else citations.add(c.copie())
                    }
                    enregistrer()
                },
                supprimerCitation = { id ->
                    citations.retirerSi { it.id == id }
                    enregistrer()
                },
                validerInfo = { pers, section, valide -> validerInfo(pers, section, valide) },
                // G\u00E9n\u00E9aPoche 11 : coche de certification + fusion guid\u00E9e.
                validerIdentite = { pers, etat -> validerIdentite(pers, etat) },
                fusionner = { gardeId, supprimeId -> fusionnerPersonnes(gardeId, supprimeId) },
                // v0.78 : garder les deux fiches d'une paire (definitif).
                garderDoublon = { a, b ->
                    Stockage.garderDoublon(ctx, a, b)
                    doublonsGardes = doublonsGardes + cleDoublon(a, b)
                },
                // v0.88 : Ignorer une anomalie a verifier / les reafficher.
                ignorerAnomalie = { cle ->
                    Stockage.ignorerAnomalie(ctx, cle)
                    anomaliesIgnorees = anomaliesIgnorees + cle
                },
                reafficherAnomalies = {
                    Stockage.reafficherAnomalies(ctx)
                    anomaliesIgnorees = emptySet()
                },
                sauverNotesLibres = { texte ->
                    if (Stockage.sauverNotesLibres(ctx, texte)) notesLibres = texte
                    else message = "Notes non enregistr\u00E9es : espace ou stockage indisponible."
                },
                // v0.90 : correction d'un lieu d'ancienne saisie (journal).
                corrigerLieu = { id, champ, valeur -> corrigerLieu(id, champ, valeur) },
                // 12.1 : sauvegarde automatique + cle de recuperation.
                sauvegardeAuto = { uri -> activerSauvegardeAuto(uri) },
                sauvegardeAutoOff = { desactiverSauvegardeAuto() },
                reglerSeuilSauvegarde = { reglerSeuilSauvegarde(it) },
                afficherCleSauvegarde = { cleRecuperation = Stockage.lirePhraseSauvegarde(ctx) },
                // G3-19 : annulation d'une suppression via le Snackbar.
                onAnnulerSuppression = { annulerSuppression() },
                // v0.175 : annulation d'un enregistrement via le Snackbar.
                onAnnulerEnregistrement = { annulerEnregistrement() },
                onPurgerAnnulation = { modele.annulation = null }
            )
        )
        }
        // v0.163 : fenetre modale (touches et retour bloques) pendant un travail long en arriere-plan.
        if (modele.blocage) {
            androidx.compose.ui.window.Dialog(
                onDismissRequest = {},
                properties = androidx.compose.ui.window.DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
            ) {
                Surface(shape = RoundedCornerShape(12.dp), color = Color.White) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        CircularProgressIndicator(Modifier.size(24.dp), strokeWidth = 3.dp)
                        Spacer(Modifier.width(12.dp))
                        Text(occupation.ifEmpty { "Enregistrement en cours\u2026" })
                    }
                }
            }
        }
        // G2-06 : indicateur d'occupation (image, GEDCOM, sauvegarde).
        if (occupation.isNotEmpty()) {
            Surface(
                Modifier.fillMaxWidth(),
                color = CouleurVertPale
            ) {
                Row(
                    Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                    Text(occupation, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
        }
    }

    // G1-15 : changement de code PIN (l'ancien est exige).
    if (dialoguePin) {
        DialogueChangerPin(ctx, onMessage = { message = it }, onFermer = { dialoguePin = false })
    }

    // G1-14 : delai de reverrouillage reglable.
    if (dialogueDelai) {
        DialogueDelaiVerrouillage(ctx, onMessage = { message = it }, onFermer = { dialogueDelai = false })
    }

    // G3-02 : choix du theme, memorise : Syst\u00E8me (suit le mode sombre du
    // t\u00E9l\u00E9phone), Clair ou Sombre. Appliqu\u00E9 imm\u00E9diatement.

    // G1-04 : donnees illisibles -> affichage + restauration depuis la copie .bak
    if (fichiersIllisibles.isNotEmpty() && !avertissementLectureFerme) {
        DialogueDonneesIllisibles(
            nombre = fichiersIllisibles.size,
            onRestaurer = { restaurerDepuisBak() },
            onFermer = { avertissementLectureFerme = true }
        )
    }

    // Confirmation : noms saisis inconnus -> creer de nouvelles fiches
    // (numerotation deduite automatiquement) ou annuler.
    acteAConfirmer?.let { a ->
        DialogueNomsInconnus(
            nouveaux = nomsNouveaux(a),
            onCreer = {
                acteAConfirmer = null
                enregistrerActe(a, true)
            },
            onAnnuler = { acteAConfirmer = null }
        )
    }

    // Dialogue : choix du de cujus (liste des personnes avec leur numero).
    // Toucher une personne ouvre le dialogue d'edition de son n Sosa.
    if (cujusDialogue) {
        DialogueChoixCujus(
            personnes = personnes,
            idCujus = idDuCujus(),
            onOuverture = {
                val pre = cujusPreselec
                if (cujusDialogue && pre != null) {
                    cujusEdite = pre
                    cujusPreselec = null
                }
            },
            onChoisir = { cujusEdite = it },
            onFermer = { cujusDialogue = false }
        )
    }

    // Dialogue d'edition du n Sosa du de cujus choisi : APERCU PUR pendant la
    // saisie (aucune donnee n'est modifiee avant Enregistrer), puis recalcule
    // complet + sauvegarde a l'enregistrement, avec message de confirmation.
    cujusEdite?.let { cible ->
        DialogueEditionCujus(
            cible = cible,
            sosaCujus = sosaCujus,
            onEnregistrer = { n ->
                definirCujus(cible, n)
                cujusEdite = null
                cujusDialogue = false
            },
            onAnnuler = { cujusEdite = null }
        )
    }

    importConfirme?.let { importees ->
        // v0.255 : plus de comparaison ni de fusion (code conserv\u00E9, non branch\u00E9) ; import seulement si la base est vide.
        DialogueImportGedcom(
            nbActuel = personnes.size,
            nbImportees = importees.size,
            rapport = importRapport,
            onFusionner = { },
            onRemplacer = {
                if (personnes.isEmpty()) remplacerBase(importees) else message = MESSAGE_IMPORT_BASE_NON_VIDE
                importConfirme = null
            },
            onAnnuler = { importConfirme = null }
        )
    }

    // 12.2 : phrase secr\u00E8te d'un GEDCOM chiffr\u00E9 (.gpged) import\u00E9.
    if (importChiffreUri != null) {
        DialogueImportChiffre(
            phrase = phraseImportChiffre,
            onPhrase = { phraseImportChiffre = it },
            onOuvrir = {
                val uriChiffree = importChiffreUri
                val ph = phraseImportChiffre
                importChiffreUri = null
                phraseImportChiffre = ""
                if (uriChiffree != null) lireGedcomChiffre(uriChiffree, ph)
            },
            onAnnuler = {
                importChiffreUri = null
                phraseImportChiffre = ""
            }
        )
    }

    // 12.2 : rappel de suppression du dernier fichier export\u00E9/partag\u00E9,
    // \u00E0 chaque ouverture tant qu'il n'est pas confirm\u00E9 supprim\u00E9.
    if (!rappelPartageFerme) {
        val rappelPartage = Stockage.lireFichierPartage(ctx)
        if (verrou.deverrouille && rappelPartage != null) {
            DialogueRappelPartage(
                nomFichier = rappelPartage.first,
                dateMs = rappelPartage.second,
                onSupprime = {
                    Stockage.effacerFichierPartage(ctx)
                    rappelPartageFerme = true
                },
                onPlusTard = { rappelPartageFerme = true }
            )
        }
    }
}









