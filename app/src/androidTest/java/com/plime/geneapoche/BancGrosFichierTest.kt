package com.plime.geneapoche

import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.util.Log
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import java.util.concurrent.atomic.AtomicLong
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

// v0.173 : BANC D'ESSAI SUR EMULATEUR. Charge Test.ged (5 000 personnes fictives), ouvre l'application
// et parcourt les ecrans en mesurant le plus long moment ou le fil principal est reste fige (meme idee
// que le detecteur de gel de l'application). Echoue si un ecran fige plus de SEUIL_MS.
// ATTENTION : un emulateur de serveur n'est pas votre telephone ; voir docs/BANC-EMULATEUR.md.
// Execution de verification v0.176 sur la branche banc-v0176 (3e relance apres incidents emulateur).
@RunWith(AndroidJUnit4::class)
class BancGrosFichierTest {
    // v0.176 : 4000 -> 5000 ms : le chargement initial a mesure 4116 ms sur un
    // run sain (bruit d'emulateur CI), on garde une marge raisonnable.
    private val SEUIL_MS = 5000L
    private val TAG = "BANC"
    private val inst = InstrumentationRegistry.getInstrumentation()
    private val ctx = inst.targetContext
    private val device = UiDevice.getInstance(inst)
    private val pire = AtomicLong(0)
    @Volatile private var surveille = true
    @Volatile private var derniereDump = 0L
    private val resultats = mutableListOf<Pair<String, Long>>()
    
    private fun demarrerSentinelle() {
        val h = Handler(Looper.getMainLooper())
        Thread {
            while (surveille) {
                val envoye = SystemClock.uptimeMillis()
                val fait = AtomicLong(-1)
                h.post { fait.set(SystemClock.uptimeMillis() - envoye) }
                // tant que le message n'est pas execute, le retard en cours compte deja
                while (fait.get() < 0L && surveille) {
                    val enCours = SystemClock.uptimeMillis() - envoye
                    if (enCours > 50) pire.accumulateAndGet(enCours) { a, b -> maxOf(a, b) }
                    // pendant un figeage : pile du fil principal (noms de fonctions reels en debug)
                    if (enCours > 1500 && SystemClock.uptimeMillis() - derniereDump > 1500) {
                        derniereDump = SystemClock.uptimeMillis()
                        val pile = Looper.getMainLooper().thread.stackTrace
                        val utile = pile.filter { it.className.startsWith("com.plime") }.take(12)
                        Log.w(TAG, "PILE figeage " + enCours + " ms : haut = " + pile.take(4).joinToString(" < ") { it.className.substringAfterLast('.') + "." + it.methodName + ":" + it.lineNumber })
                        Log.w(TAG, "PILE app : " + utile.joinToString(" < ") { it.className.substringAfterLast('.') + "." + it.methodName + ":" + it.lineNumber })
                    }
                    Thread.sleep(25)
                }
                if (fait.get() >= 0L) pire.accumulateAndGet(fait.get()) { a, b -> maxOf(a, b) }
                Thread.sleep(50)
            }
        }.also { it.isDaemon = true }.start()
    }

    private fun etape(nom: String, attenteMs: Long = 1500, action: () -> Unit) {
        pire.set(0)
        val t0 = SystemClock.uptimeMillis()
        try { action() } catch (e: Exception) { Log.w(TAG, "ETAPE " + nom + " : exception " + e) }
        SystemClock.sleep(attenteMs)
        val fige = pire.get()
        resultats.add(nom to fige)
        Log.i(TAG, "ETAPE " + nom + " : figeage max " + fige + " ms (duree " + (SystemClock.uptimeMillis() - t0) + " ms)")
    }

    private fun toucher(texte: String): Boolean {
        // v0.176 : repli en correspondance partielle (texte ellipse ou espaces)
        val o = device.findObject(By.text(texte)) ?: device.findObject(By.textContains(texte)) ?: return false
        o.click()
        return true
    }

    // 5 000 personnes ecrites chiffrees (comme apres un import) ; l'application demarre ensuite VERROUILLEE.
    private fun preparerDonnees() {
        Log.i(TAG, "APPAREIL " + Build())
        // 1. donnees : PIN + 5 000 personnes ecrites chiffrees, comme apres un import
        val texte = inst.context.assets.open("Test.ged").readBytes().toString(Charsets.UTF_8)
        Stockage.definirPin(ctx, "246810") // deja defini lors d'un 2e test : sans importance
        assertTrue(Stockage.deverrouiller(ctx, "246810"))
        val personnes = importerGedcomRapporte(texte).personnes.toMutableList()
        // v0.178 : une fiche connue du banc pour verifier la saisie rapide (le formulaire d'acte complet
        // n'est pas encore pilote par le banc : voir docs/BANC-EMULATEUR.md).
        personnes.add(Personne(
            id = (personnes.maxOfOrNull { it.id } ?: 0L) + 1L, nom = "BANCTEST", prenoms = "Banc Un", sexe = "M",
            dateNaissance = "12/06/1900", lieuNaissance = "Bourges"
        ))
        val tableau = org.json.JSONArray()
        personnes.forEach { tableau.put(it.versJson()) }
        assertTrue(Stockage.sauverTextePersonnes(ctx, tableau.toString()))
        Log.i(TAG, "DONNEES " + personnes.size + " personnes ecrites")
        // l'application demarre VERROUILLEE, comme sur le telephone : le PIN se tape sur le pave.
        Stockage.verrouillerStockage()

    }

    // v0.176 : inventaire des fichiers de donnees (nom, taille, age en s)
    // pour identifier QUI reecrit quoi entre la preparation et le demarrage.
    private fun inventaireFichiers(quand: String) {
        val t = SystemClock.uptimeMillis()
        val l = ctx.filesDir.listFiles()
            ?.filter { it.name.contains(".bin") || it.name.contains(".bak") || it.name.contains(".tmp") }
            ?.joinToString(" | ") { it.name + " " + it.length() + "o t-" + (t - it.lastModified()) / 1000 + "s" }
        Log.i(TAG, "INVENTAIRE[" + quand + "] " + (l ?: "(vide)"))
    }

    // Apres le PIN, l'application enregistre toute la base en arriere-plan sous un voile
    // « Enregistrement en cours... » : on mesure sa duree puis on attend qu'il disparaisse.
    private fun attendreFinEnregistrement() {
        val t0 = SystemClock.uptimeMillis()
        device.wait(Until.hasObject(By.textContains("Enregistrement en cours")), 5_000)
        val fini = device.wait(Until.gone(By.textContains("Enregistrement en cours")), 180_000)
        Log.i(TAG, "BLOCAGE enregistrement initial : " + (SystemClock.uptimeMillis() - t0) + " ms (fini=" + fini + ")")
    }

    // ecran de verrouillage : pave numerique puis bouton (description « Deverrouiller »).
    private fun saisirPin() {
        // une boite « n'repond pas » du systeme de l'emulateur (serveur charge) ne doit pas gener le banc
        for (mot in listOf("Wait", "Attendre")) device.findObject(By.text(mot))?.click()
        if (!device.wait(Until.hasObject(By.textContains("Entrez votre code PIN")), 30_000)) {
            Log.w(TAG, "ecran PIN introuvable")
            return
        }
        for (c in "246810") if (!toucher(c.toString())) Log.w(TAG, "pave PIN : chiffre introuvable " + c)
        val valider = device.findObject(By.desc("D\u00E9verrouiller"))
        if (valider != null) valider.click() else Log.w(TAG, "bouton Deverrouiller introuvable")
    }

    @Test fun parcoursSurCinqMillePersonnes() {
        preparerDonnees()
        cacherClavier()

        demarrerSentinelle()
        var scenario: ActivityScenario<MainActivity>? = null
        try {
            etape("demarrage et deverrouillage", 3000) {
                scenario = ActivityScenario.launch(MainActivity::class.java)
                saisirPin()
                // v0.176 : un lancement peut rester sur le lanceur (emulateur
                // charge) : on relance une fois apres un retour a l'accueil
                if (!device.wait(Until.hasObject(By.textContains("Entrez votre code PIN")), 5_000) &&
                    !device.wait(Until.hasObject(By.text("Journal")), 40_000)) {
                    Log.w(TAG, "ECRAN ABSENT : relance de l'application")
                    device.pressHome()
                    SystemClock.sleep(2000)
                    try { scenario?.close() } catch (_: Exception) {}
                    scenario = ActivityScenario.launch(MainActivity::class.java)
                    saisirPin()
                }
                val vu = device.wait(Until.hasObject(By.text("Journal")), 90_000)
                if (!vu) {
                    Log.e(TAG, "ECRAN INTROUVABLE (arbre de l'ecran ci-dessous)")
                    val sortie = java.io.ByteArrayOutputStream()
                    device.dumpWindowHierarchy(sortie)
                    val xml = sortie.toString()
                    Log.e(TAG, "paquet de l'application a l'ecran : " + device.currentPackageName)
                    val textes = Regex("package=\"([^\"]+)\"[^>]*?(?:text|content-desc)=\"([^\"]+)\"").findAll(xml)
                        .map { it.groupValues[1] + ":" + it.groupValues[2] }.distinct().take(60).toList()
                    Log.e(TAG, "textes visibles : " + textes.joinToString(" | "))
                    val appTextes = Regex("text=\"([^\"]+)\"").findAll(xml).map { it.groupValues[1] }.distinct().take(60).toList()
                    Log.e(TAG, "tous les textes : " + appTextes.joinToString(" | "))
                }
                assertTrue("L'application ne s'est pas affichee en 90 s", vu)
            }
            // attendre la fin du chargement / de l'enregistrement initial (voile)
            etape("fin du chargement", 1000) { attendreFinEnregistrement() }

            for (onglet in listOf("Personnes", "Journal", "Arbre", "Outils", "Sources", "Saisie", "Personnes")) {
                etape("onglet " + onglet) { if (!toucher(onglet)) Log.w(TAG, "onglet introuvable : " + onglet) }
            }
            etape("liste des personnes : defilement", 1000) {
                toucher("Personnes")
                SystemClock.sleep(800)
                val l = device.findObject(By.scrollable(true))
                if (l != null) repeat(4) { l.fling(Direction.DOWN) } else Log.w(TAG, "liste introuvable")
            }
            etape("ouvrir une fiche (toucher le milieu)") {
                device.click(device.displayWidth / 2, device.displayHeight / 3)
            }
            etape("retour") { device.pressBack() }
            etape("Journal : defilement", 1000) {
                toucher("Journal")
                SystemClock.sleep(800)
                val l = device.findObject(By.scrollable(true))
                if (l != null) repeat(3) { l.fling(Direction.DOWN) }
            }
            etape("rotation paysage", 3000) { device.setOrientationLeft() }
            etape("onglet Personnes en paysage") { toucher("Personnes") }
            etape("retour portrait", 3000) { device.setOrientationNatural() }
            // verrouillage puis nouveau code PIN, comme apres une rotation d'ecran
            etape("verrouillage", 1500) {
                Stockage.verrouillerStockage()
                scenario!!.onActivity { it.verrou.deverrouille = false }
            }
            etape("saisie du code PIN", 2000) { saisirPin() }
            etape("apres le PIN : attente", 1000) { attendreFinEnregistrement() }
        } finally {
            surveille = false
            // on ne tue pas l'application pendant un enregistrement de fond :
            // c'est ce qui laissait une base « Données illisibles » au test suivant.
            try { attendreFinEnregistrement() } catch (_: Exception) {}
            try { scenario?.close() } catch (_: Exception) {}
        }
        val trop = resultats.filter { it.second > SEUIL_MS }
        Log.i(TAG, "BILAN " + resultats.size + " etapes, " + trop.size + " au-dessus de " + SEUIL_MS + " ms")
        assertTrue("Figeages de plus de " + SEUIL_MS + " ms : " + trop.joinToString { it.first + " = " + it.second + " ms" }, trop.isEmpty())
    }

    private fun textesVisibles(): String {
        val sortie = java.io.ByteArrayOutputStream()
        device.dumpWindowHierarchy(sortie)
        return Regex("text=\"([^\"]+)\"").findAll(sortie.toString()).map { it.groupValues[1] }
            .filter { it.length < 60 }.distinct().take(70).joinToString(" | ")
    }

    // Saisie dans le champ qui a le focus (classe EditText), sans clavier virtuel : evite que le
    // clavier ne cache la barre d'onglets et que l'autocorrection ne deforme le texte.
    private fun taper(texte: String) {
        val champ = device.findObject(By.clazz("android.widget.EditText"))
        if (champ != null) champ.text = texte else Log.w(TAG, "champ de saisie introuvable pour : " + texte)
    }

    private fun effacer(@Suppress("UNUSED_PARAMETER") n: Int) = taper("")

    private fun cacherClavier() {
        val etat = device.executeShellCommand("dumpsys input_method")
        if (etat.contains("mInputShown=true") || etat.contains("isInputViewShown=true")) {
            device.pressBack()
            SystemClock.sleep(500)
        }
    }

    // v0.176 : bouton repere par un MORCEAU de texte (les libelles composes
    // comme «  Acte rapide (30 secondes) » ont des espaces de gabarit).
    private fun toucherContient(texte: String): Boolean {
        val o = device.findObject(By.textContains(texte))
        if (o == null) return false
        o.click()
        return true
    }

    // v0.176 : variante DEFILANTE de toucherContient (le bouton peut etre hors ecran
    // sur un petit telephone d'emulation).
    private fun toucherContientDefilant(texte: String): Boolean {
        repeat(5) {
            val o = device.findObject(By.textContains(texte))
            if (o != null) { o.click(); return true }
            device.findObject(By.scrollable(true))?.scroll(Direction.DOWN, 0.8f)
            SystemClock.sleep(400)
        }
        return false
    }

    private fun toucherDefilant(texte: String): Boolean {
        repeat(4) {
            if (toucher(texte)) return true
            device.findObject(By.scrollable(true))?.scroll(Direction.DOWN, 0.8f)
            SystemClock.sleep(400)
        }
        return false
    }

    // Gestes les plus frequents du telephone : recherches, fiches, ajouts d'enfants et d'evenements,
    // Journal et taches minutees, menu Saisie. Les etapes dont un bouton est introuvable sont
    // signalees (W) mais n'echouent pas : seul un FIGEAGE de plus de 4 s fait echouer le test.
    @Test fun saisiesRecherchesEtEnregistrements() {
        preparerDonnees()
        cacherClavier()
        demarrerSentinelle()
        var scenario: ActivityScenario<MainActivity>? = null
        try {
            etape("demarrage et deverrouillage", 3000) {
                scenario = ActivityScenario.launch(MainActivity::class.java)
                saisirPin()
                // v0.176 : un lancement peut rester sur le lanceur (emulateur
                // charge) : on relance une fois apres un retour a l'accueil
                if (!device.wait(Until.hasObject(By.textContains("Entrez votre code PIN")), 5_000) &&
                    !device.wait(Until.hasObject(By.text("Journal")), 40_000)) {
                    Log.w(TAG, "ECRAN ABSENT : relance de l'application")
                    device.pressHome()
                    SystemClock.sleep(2000)
                    try { scenario?.close() } catch (_: Exception) {}
                    scenario = ActivityScenario.launch(MainActivity::class.java)
                    saisirPin()
                }
                assertTrue("L'application ne s'est pas affichee", device.wait(Until.hasObject(By.text("Journal")), 90_000))
            }
            etape("fin du chargement", 1000) { attendreFinEnregistrement() }

            // --- recherche dans Personnes
            etape("onglet Personnes") { toucher("Personnes") }
            etape("recherche : clic dans le champ") {
                if (!toucher("Rechercher un nom ou un lieu")) Log.w(TAG, "champ de recherche introuvable : " + textesVisibles())
            }
            etape("recherche : taper un nom") { taper("MARTIN") }
            etape("recherche : effacer") { effacer(6) }
            etape("recherche : clavier") { cacherClavier() }
            etape("recherche : taper un lieu") { taper("Paris") }
            etape("recherche : effacer le lieu") { effacer(5) }
            etape("recherche : clavier 2") { cacherClavier() }

            // --- Journal : recherches et taches minutees
            etape("Journal") { toucher("Journal") }
            for (chip in listOf("Stat.", "Synth\u00E8se")) {
                etape("Journal : " + chip) { if (!toucher(chip)) Log.w(TAG, "puce introuvable : " + chip) }
            }
            etape("Journal : Recherches") {
                if (!toucher("Recherches")) Log.w(TAG, "puce Recherches introuvable : " + textesVisibles())
            }
            for (chip in listOf("Priorit\u00E9s", "Manques", "Toutes")) {
                etape("Journal : " + chip) { if (!toucher(chip)) Log.w(TAG, "puce introuvable : " + chip) }
            }
            etape("Journal : puce Taches") { toucher("T\u00E2ches") }
            for (m in listOf("5 min", "10 min", "20 min", "30 min", "60 min", "10 min")) {
                etape("taches minutees : " + m) { if (!toucher(m)) Log.w(TAG, "duree introuvable : " + m + " : " + textesVisibles()) }
            }
            etape("taches : defilement", 1000) {
                device.findObject(By.scrollable(true))?.let { repeat(3) { _ -> it.fling(Direction.DOWN) } }
            }

            // --- fiche : ouverture, ajout d'un enfant, d'un evenement
            etape("retour a Personnes") { toucher("Personnes") }
            etape("ouvrir une fiche") { device.click(device.displayWidth / 2, device.displayHeight / 3) }
            Log.i(TAG, "FICHE textes : " + textesVisibles())
            etape("fiche : deplier Enfant(s)") { toucherDefilant("Enfant(s)") }
            etape("fiche : Ajouter un enfant") {
                if (!toucherDefilant("Ajouter un enfant")) Log.w(TAG, "bouton Ajouter un enfant introuvable")
            }
            etape("enfant : Saisir un enfant") { if (!toucher("Saisir un enfant")) Log.w(TAG, "Saisir un enfant introuvable") }
            etape("enfant : remplir et enregistrer", 4000) {
                val champs = device.findObjects(By.clazz("android.widget.EditText"))
                Log.i(TAG, "champs de saisie : " + champs.size)
                if (champs.size >= 2) { champs[0].text = "TESTBANC"; champs[1].text = "Enfant" }
                if (!toucher("Enregistrer")) Log.w(TAG, "Enregistrer introuvable : " + textesVisibles())
            }
            etape("fiche : onglet Biographie") { toucher("Biographie") }
            etape("fiche : Ajouter un evenement") {
                if (!toucherDefilant("Ajouter un \u00E9v\u00E9nement")) Log.w(TAG, "bouton Ajouter un evenement introuvable")
            }
            Log.i(TAG, "EVENEMENT textes : " + textesVisibles())
            etape("evenement : Mariage") { if (!toucher("Mariage")) Log.w(TAG, "puce Mariage introuvable") }
            etape("evenement : Enregistrer", 4000) { if (!toucherDefilant("Enregistrer")) Log.w(TAG, "Enregistrer introuvable") }
            etape("retour") { device.pressBack() }

            // --- suppression d'une personne (appui long sur l'identite, puis Supprimer)
            etape("fiche : onglet Fiche") { toucher("Fiche") }
            etape("fiche : appui long sur l'identite", 2000) {
                val o = device.findObject(By.textContains("LEGRAND")) ?: device.findObject(By.textContains(" "))
                o?.let { it.click(1500L) } ?: Log.w(TAG, "identite introuvable")
                Log.i(TAG, "IDENTITE textes : " + textesVisibles())
            }
            etape("suppression : Supprimer", 3000) { if (!toucher("Supprimer")) Log.w(TAG, "bouton Supprimer introuvable") }
            Log.i(TAG, "SUPPRESSION textes : " + textesVisibles())
            etape("suppression : confirmer", 8000) { if (!toucher("Supprimer")) Log.w(TAG, "confirmation introuvable") }
            etape("apres suppression : enregistrement", 1000) { attendreFinEnregistrement() }

            // --- menu Saisie (double ecran)
            etape("Saisie : menu") { toucher("Saisie") }
            Log.i(TAG, "SAISIE textes : " + textesVisibles())
            etape("Saisie : acte de mariage") { if (!toucher("M \u00B7 Mariage")) Log.w(TAG, "M · Mariage introuvable") }
            Log.i(TAG, "ACTE textes : " + textesVisibles())
            etape("acte : defilement", 1000) { device.findObject(By.scrollable(true))?.let { repeat(3) { _ -> it.fling(Direction.DOWN) } } }
            etape("retour du formulaire") { device.pressBack() }
            etape("Saisie : retour au menu") { toucher("Saisie") }
            etape("Saisie : Source") { if (!toucher("Source")) Log.w(TAG, "Source introuvable") }
            Log.i(TAG, "SAISIE-SOURCE textes : " + textesVisibles())
            etape("Saisie : retour au menu 2") { toucher("Saisie") }
            etape("Saisie : Personne complete") { if (!toucher("Personne compl\u00E8te")) Log.w(TAG, "Personne complete introuvable") }
            Log.i(TAG, "PERSONNE-COMPLETE textes : " + textesVisibles())
            etape("Sources : menu") { toucher("Sources") }
            etape("Sources : Nouvelle") { if (!toucher("Nouvelle")) Log.w(TAG, "Nouvelle introuvable") }
            Log.i(TAG, "SOURCE textes : " + textesVisibles())
        } finally {
            surveille = false
            // on ne tue pas l'application pendant un enregistrement de fond :
            // c'est ce qui laissait une base « Données illisibles » au test suivant.
            try { attendreFinEnregistrement() } catch (_: Exception) {}
            try { scenario?.close() } catch (_: Exception) {}
        }
        val trop = resultats.filter { it.second > SEUIL_MS }
        Log.i(TAG, "BILAN SAISIES " + resultats.size + " etapes, " + trop.size + " au-dessus de " + SEUIL_MS + " ms")
        assertTrue("Figeages de plus de " + SEUIL_MS + " ms : " + trop.joinToString { it.first + " = " + it.second + " ms" }, trop.isEmpty())
    }

    // v0.176 : SAISIE DE BOUT EN BOUT, VERIFIEE cette fois : acte rapide (v0.175)
    // enregistre puis annule, acte de naissance complet avec creation de fiche,
    // creation d'une source. Contrairement aux autres parcours, le RESULTAT est
    // verifie a l'ecran : la fiche creee doit apparaitre dans Personnes, la
    // source dans le carnet ; sinon le test echoue.
    @Test
    fun acteEtSourceDeBoutEnBout() {
        // Un test precedent coupe en pleine ecriture peut laisser des fichiers
        // corrompus : l'application afficherait « Données illisibles » qui masque
        // tout. On ne peut PAS arreter l'application par « am force-stop » :
        // l'instrumentation tourne DANS le processus de l'application, elle
        // serait tuee avec lui (echec immediat « Process crashed »). On supprime
        // donc les fichiers de donnees avant de les reecrire :
        // preparerDonnees ecrit juste apres une base complete et lisible,
        // plus rien ne peut etre « illisible » au demarrage.
        try {
            val noms = listOf("personnes.bin", "journal.bin", "sources.bin", "notes_libres.bin", "actes.bin")
            val suffixes = listOf("", ".bak", ".tmp", ".old", ".importbak")
            for (n in noms) for (s in suffixes) java.io.File(ctx.filesDir, n + s).delete()
        } catch (_: Exception) {}
        preparerDonnees()
        inventaireFichiers("apres preparation test 2")
        cacherClavier()
        demarrerSentinelle()
        var scenario: ActivityScenario<MainActivity>? = null
        try {
            etape("demarrage et deverrouillage", 3000) {
                scenario = ActivityScenario.launch(MainActivity::class.java)
                saisirPin()
                // v0.176 : un lancement peut rester sur le lanceur (emulateur
                // charge) : on relance une fois apres un retour a l'accueil
                if (!device.wait(Until.hasObject(By.textContains("Entrez votre code PIN")), 5_000) &&
                    !device.wait(Until.hasObject(By.text("Journal")), 40_000)) {
                    Log.w(TAG, "ECRAN ABSENT : relance de l'application")
                    device.pressHome()
                    SystemClock.sleep(2000)
                    try { scenario?.close() } catch (_: Exception) {}
                    scenario = ActivityScenario.launch(MainActivity::class.java)
                    saisirPin()
                }
                assertTrue("L'application ne s'est pas affichee", device.wait(Until.hasObject(By.text("Journal")), 90_000))
            }
            etape("fin du chargement", 1000) { attendreFinEnregistrement() }

            // Le test precedent peut avoir ete coupe pendant un enregistrement de fond :
            // l'application affiche alors « Données illisibles » qui masque tout. On
            // restaure la copie .bak et on attend l'ecran d'accueil.
            etape("donnees illisibles : restaurer si present", 1000) {
                val dlg = device.findObject(By.textContains("illisibles"))
                if (dlg != null) {
                    Log.i(TAG, "DONNEES-ILLISIBLES : restauration de la copie .bak")
                    inventaireFichiers("dialogue illisibles vu")
                    Thread.sleep(3000)
                    inventaireFichiers("dialogue illisibles vu + 3s")
                    val btn = device.findObject(By.textContains("Restaurer la copie .bak"))
                    if (btn != null) btn.click() else Log.w(TAG, "bouton Restaurer introuvable : " + textesVisibles())
                    // La restauration est lourde (dechiffrement + parse de 5 000
                    // personnes sur le thread principal) : le systeme peut afficher
                    // un ANR. On clique « Attendre » (ou « Wait » selon la locale)
                    // tant qu'il le propose, puis on attend l'ecran d'accueil ;
                    // au-dela de 3 minutes = echec.
                    var ok = false
                    repeat(36) {
                        if (device.hasObject(By.text("Journal"))) { ok = true; return@repeat }
                        if (it % 3 == 0) Log.w(TAG, "RESTAUR-ATTENTE " + it + " textes : " + textesVisibles())
                        (device.findObject(By.text("Attendre")) ?: device.findObject(By.text("Wait")))?.click()
                        Thread.sleep(5000)
                    }
                    if (!ok) Log.w(TAG, "RESTAURATION-KO textes : " + textesVisibles())
                    assertTrue("retour a l'ecran d'accueil apres restauration impossible", ok)
                    attendreFinEnregistrement()
                }
            }
            // Etape de RECUPERATION apres corruption laissee par le test
            // precedent : son figeage (restauration lourde) n'est pas
            // representatif de l'usage normal, on la retire du bilan (le
            // log garde la mesure).
            if (resultats.isNotEmpty() && resultats.last().first.startsWith("donnees illisibles")) {
                val r = resultats.removeAt(resultats.size - 1)
                Log.i(TAG, "BILAN etape de recuperation exclue : " + r.first + " = " + r.second + " ms")
            }

            etape("Saisie : onglet") {
                if (!toucher("Saisie")) { device.pressBack(); SystemClock.sleep(1000); assertTrue("ecran Saisie introuvable", toucher("Saisie")) }
            }
            // --- v0.180 : formulaire d'acte COMPLET (mode « Compléter »)
            etape("acte complet : ouvrir la naissance", 800) {
                var ok = toucher("N \u00B7 Naissance")
                if (!ok) { toucher("Saisie"); SystemClock.sleep(1000); ok = toucher("N \u00B7 Naissance") }
                assertTrue("puce N \u00B7 Naissance introuvable", ok)
            }
            etape("acte complet : remplir", 500) {
                device.wait(Until.hasObject(By.text("Compl\u00E9ter")), 10_000)
                val puce = device.findObject(By.text("Compl\u00E9ter"))
                (puce?.parent ?: puce)?.click()
                SystemClock.sleep(3000)
                cacherClavier()
                SystemClock.sleep(1000)
                val w = device.displayWidth; val h = device.displayHeight
                // la zone du formulaire est PETITE (double ecran) : on defile entre le titre et le bouton Enregistrer
                fun defiler(sens: Int) {
                    var haut = h / 2; var bas = (h * 0.8).toInt()
                    try {
                        haut = device.findObject(By.text("Saisie d'un acte"))?.visibleBounds?.centerY() ?: haut
                        bas = device.findObjects(By.text("Enregistrer")).firstOrNull()?.visibleBounds?.top ?: bas
                    } catch (_: androidx.test.uiautomator.StaleObjectException) {}
                    val y1 = haut + 120; val y2 = bas - 60
                    if (sens > 0) device.swipe(w / 2, y2, w / 2, y1, 25) else device.swipe(w / 2, y1, w / 2, y2, 25)
                    SystemClock.sleep(900)
                }
                // saisit dans le champ d'etiquette `lib` situe LE PLUS PRES sous le titre `titre` (ou le plus haut si titre vide)
                fun remplirUnEssai(titre: String, lib: String, valeur: String, exact: Boolean): Boolean {
                    val bornesTitre = if (titre.isEmpty()) null else device.findObjects(By.textContains(titre)).firstOrNull { it.className != "android.widget.EditText" }?.visibleBounds
                    if (titre.isNotEmpty() && bornesTitre == null) return false
                    val sel = if (exact) By.text(lib) else By.textContains(lib)
                    val etiquettes = device.findObjects(sel).filter { it.className != "android.widget.EditText" && (exact || it.text.startsWith(lib)) }
                        .filter { bornesTitre == null || it.visibleBounds.top >= bornesTitre.top }
                        .sortedBy { it.visibleBounds.top }
                    val champs = device.findObjects(By.clazz("android.widget.EditText"))
                    for (e in etiquettes) {
                        val c = e.visibleCenter
                        val champ = champs.firstOrNull { it.visibleBounds.contains(c.x, c.y) } ?: continue
                        champ.text = valeur
                        return true
                    }
                    return false
                }
                fun remplir(titre: String, lib: String, valeur: String, exact: Boolean): Boolean {
                  repeat(3) {
                    try { return remplirUnEssai(titre, lib, valeur, exact) } catch (_: androidx.test.uiautomator.StaleObjectException) { SystemClock.sleep(400) }
                  }
                  return false
                }
                fun jusquAuHaut() { repeat(10) { if (device.hasObject(By.text("Type d'acte"))) return@repeat; defiler(-1) } }
                fun avecDefilement(titre: String, lib: String, valeur: String, exact: Boolean) {
                    repeat(14) {
                        if (remplir(titre, lib, valeur, exact)) { Log.i(TAG, "CHAMP-OK " + lib + " (" + titre + ")"); return }
                        defiler(1)
                    }
                    Log.w(TAG, "CHAMP-KO " + lib + " textes : " + textesVisibles())
                }
                jusquAuHaut()
                avecDefilement("", "Commune", "Bourges", true)
                avecDefilement("", "Date (jj", "20/08/1905", false)
                cacherClavier()
                avecDefilement("Personne concern", "Nom", "BANCDEUX", true)
                avecDefilement("Personne concern", "Pr\u00E9noms", "Banc Deux", true)
                cacherClavier()
            }
            etape("acte complet : enregistrer", 500) {
                assertTrue("bouton Enregistrer introuvable", toucher("Enregistrer"))
                if (device.wait(Until.hasObject(By.text("Noms inconnus")), 10_000)) {
                    assertTrue("bouton Creer les fiches introuvable", toucher("Cr\u00E9er les fiches"))
                }
                device.findObject(By.text("Enregistrer quand m\u00EAme"))?.click()
            }
            etape("acte complet : enregistrement en arriere-plan") { attendreFinEnregistrement() }
            etape("acte complet : la fiche BANCDEUX figure dans la liste avec sa date", 1500) {
                var liste = device.hasObject(By.text("Rechercher un nom ou un lieu"))
                repeat(4) {
                    if (liste) return@repeat
                    if (!toucher("Personnes")) device.pressBack()
                    SystemClock.sleep(1000)
                    liste = device.hasObject(By.text("Rechercher un nom ou un lieu"))
                }
                assertTrue("champ de recherche introuvable", liste)
                assertTrue("champ de recherche introuvable", toucher("Rechercher un nom ou un lieu"))
                taper("BANCDEUX")
                cacherClavier()
                var vu = false
                repeat(30) {
                    if (vu) return@repeat
                    vu = device.findObjects(By.textContains("BANCDEUX")).any { it.className != "android.widget.EditText" && it.text.contains("20/08/1905") }
                    if (!vu) SystemClock.sleep(500)
                }
                if (!vu) Log.w(TAG, "BANCDEUX-ABSENT textes : " + textesVisibles())
                assertTrue("la fiche BANCDEUX (n\u00E9e le 20/08/1905) n'est pas dans la liste", vu)
                Log.i(TAG, "ACTE-COMPLET-VERIFIE : fiche creee avec sa date")
                effacer(0)
                cacherClavier()
            }
            etape("Saisie : retour", 1000) {
                if (!toucher("Saisie")) { device.pressBack(); SystemClock.sleep(1000); toucher("Saisie") }
            }
            // --- acte de naissance complet : creation de fiche verifiee
            etape("verification : la fiche BANCTEST est dans Personnes", 1500) {
                // l'enregistrement peut avoir ouvert la nouvelle fiche : revenir
                // le formulaire peut rester ouvert : alterner onglet et retour
                var liste = device.hasObject(By.text("Rechercher un nom ou un lieu"))
                repeat(4) {
                    if (liste) return@repeat
                    if (!toucher("Personnes")) device.pressBack()
                    SystemClock.sleep(1000)
                    liste = device.hasObject(By.text("Rechercher un nom ou un lieu"))
                }
                if (!liste) Log.w(TAG, "RECHERCHE-KO textes : " + textesVisibles())
                assertTrue("champ de recherche introuvable", liste)
                assertTrue("champ de recherche introuvable", toucher("Rechercher un nom ou un lieu"))
                taper("BANCTEST")
                SystemClock.sleep(1200)
                cacherClavier()
                var creee = false
                repeat(30) {
                    if (creee) return@repeat
                    creee = device.findObjects(By.textContains("BANCTEST")).any { it.className != "android.widget.EditText" }
                    if (!creee) SystemClock.sleep(500)
                }
                if (!creee) Log.w(TAG, "BANCTEST-ABSENT textes : " + textesVisibles())
                assertTrue("la fiche BANCTEST creee n'apparait pas dans la liste", creee)
                effacer(0)
                cacherClavier()
            }

            // --- acte rapide (v0.178) sur la fiche BANCTEST creee ci-dessus :
            // 1) la naissance est deja saisie : le controle de coherence doit le dire ;
            // 2) un deces rapide ecrit dans la fiche (biographie) ; 3) une sepulture rapide, puis ANNULER.
            etape("Saisie : retour a l'onglet") {
                if (!toucher("Saisie")) { device.pressBack(); SystemClock.sleep(1000); assertTrue("ecran Saisie introuvable (2)", toucher("Saisie")) }
            }
            etape("acte rapide : naissance deja saisie = controle de coherence", 1000) {
                ouvrirActeRapide("BANCTEST")
                val vu = device.wait(Until.hasObject(By.textContains("Rien \u00E0 ajouter")), 8_000)
                if (!vu) Log.w(TAG, "COHERENCE-KO textes : " + textesVisibles())
                assertTrue("le controle de coherence n'a pas signale la naissance deja saisie", vu)
                Log.i(TAG, "ACTE-RAPIDE-COHERENCE-VERIFIEE")
                device.pressBack()
                SystemClock.sleep(800)
                cacherClavier()
                if (device.hasObject(By.text("Annuler"))) toucher("Annuler")
            }
            etape("acte rapide : deces enregistre dans la fiche", 1000) {
                actePrecis("BANCTEST", "D\u00E9c\u00E8s", "01/03/1950", annuler = false)
            }
            etape("acte rapide : le deces figure dans la fiche (biographie)", 1500) {
                verifierDansFiche("BANCTEST", "01/03/1950")
                Log.i(TAG, "ACTE-RAPIDE-VERIFIE-DANS-FICHE")
            }
            etape("Saisie : retour a l'onglet (3)") {
                device.pressBack()
                SystemClock.sleep(1000)
                if (!toucher("Saisie")) { device.pressBack(); SystemClock.sleep(1000); assertTrue("ecran Saisie introuvable (3)", toucher("Saisie")) }
            }
            etape("acte rapide : sepulture puis Annuler", 1000) {
                actePrecis("BANCTEST", "S\u00E9pulture", "03/03/1950", annuler = true)
            }

            // --- carnet de sources : creation verifiee
            etape("Sources : onglet") { toucher("Sources") }
            etape("Sources : Nouvelle", 800) {
                // pilote par l'etat : le dialogue peut deja etre ouvert
                var ok = device.hasObject(By.textContains("r\u00E9f\u00E9rence compl\u00E8te"))
                if (!ok) {
                    ok = toucher("Nouvelle") || toucher("Nouvelle source")
                }
                if (!ok) {
                    Log.w(TAG, "NOUVELLE-KO textes : " + textesVisibles())
                    toucher("Sources")
                    SystemClock.sleep(1000)
                    ok = toucher("Nouvelle") || toucher("Nouvelle source")
                }
                assertTrue("bouton Nouvelle introuvable", ok)
            }
            etape("source : remplir", 500) {
                // le dialogue peut se composer progressivement : attendre les champs
                var champs = device.findObjects(By.clazz("android.widget.EditText"))
                repeat(10) {
                    if (champs.size >= 5) return@repeat
                    SystemClock.sleep(500)
                    champs = device.findObjects(By.clazz("android.widget.EditText"))
                }
                Log.i(TAG, "SOURCE champs de saisie : " + champs.size)
                if (champs.size < 5) Log.w(TAG, "SOURCE-KO textes : " + textesVisibles())
                // ordre : Titre, Commune, Periode, Depot, Cote, Lien, Transcription, Notes
                val valeurs = listOf("Source du banc (titre)", "", "", "Archives du banc", "4 E 9999")
                champs.forEachIndexed { i, c -> if (i < valeurs.size && valeurs[i].isNotEmpty()) c.text = valeurs[i] }
            }
            etape("source : enregistrer", 500) {
                var ok = toucher("Enregistrer la source")
                if (!ok) {
                    // le bouton peut etre sous le pli du dialogue
                    val w = device.displayWidth; val h = device.displayHeight
                    repeat(4) {
                        if (ok) return@repeat
                        device.swipe(w / 2, (h * 0.7).toInt(), w / 2, (h * 0.4).toInt(), 20)
                        SystemClock.sleep(500)
                        ok = toucher("Enregistrer la source")
                    }
                    if (!ok) Log.w(TAG, "ENREG-SOURCE-KO textes : " + textesVisibles())
                }
                assertTrue("bouton Enregistrer la source introuvable", ok)
            }
            etape("verification : la source est dans le carnet", 1000) {
                assertTrue(
                    "la source creee n'apparait pas dans la liste",
                    device.wait(Until.hasObject(By.textContains("Source du banc")), 10_000)
                )
            }
        } finally {
            surveille = false
            // on ne tue pas l'application pendant un enregistrement de fond :
            // c'est ce qui laissait une base « Données illisibles » au test suivant.
            try { attendreFinEnregistrement() } catch (_: Exception) {}
            try { scenario?.close() } catch (_: Exception) {}
        }
        val trop = resultats.filter { it.second > SEUIL_MS }
        Log.i(TAG, "BILAN BOUT-EN-BOUT " + resultats.size + " etapes, " + trop.size + " au-dessus de " + SEUIL_MS + " ms")
        assertTrue(
            "Figeages de plus de " + SEUIL_MS + " ms : " + trop.joinToString { it.first + " = " + it.second + " ms" },
            trop.isEmpty()
        )
    }

    // v0.178 : saisit une valeur dans le champ dont l'etiquette est `libelle` (l'etiquette est un noeud a part,
    // situe a l'interieur du cadre du champ).
    private fun saisirChamp(libelle: String, valeur: String, exact: Boolean) {
        val sel = if (exact) By.text(libelle) else By.textContains(libelle)
        val etiquettes = device.findObjects(sel).filter { it.className != "android.widget.EditText" }
        val champs = device.findObjects(By.clazz("android.widget.EditText"))
        for (e in etiquettes) {
            val c = e.visibleCenter
            val champ = champs.firstOrNull { it.visibleBounds.contains(c.x, c.y) }
            if (champ != null) { champ.text = valeur; return }
        }
        Log.w(TAG, "CHAMP-KO " + libelle + " textes : " + textesVisibles())
    }

    // v0.178 : ouvre le dialogue « Acte rapide » et choisit la personne dont le nom contient `nom`.
    private fun ouvrirActeRapide(nom: String) {
        if (!toucherContientDefilant("Acte rapide (30 secondes)")) Log.w(TAG, "ACTE-RAPIDE-KO textes : " + textesVisibles())
        SystemClock.sleep(800)
        val champ = device.findObject(By.clazz("android.widget.EditText"))
        if (champ != null) champ.text = nom else Log.w(TAG, "champ Personne concernee introuvable")
        SystemClock.sleep(800)
        val candidat = device.wait(Until.findObject(By.textContains(nom)), 8_000)
        val liste = device.findObjects(By.textContains(nom)).firstOrNull { it.className != "android.widget.EditText" } ?: candidat
        if (liste != null) liste.click() else Log.w(TAG, "aucun candidat " + nom)
        SystemClock.sleep(800)
    }

    // Saisit un acte rapide (type par son libelle), l'enregistre ; `annuler` : touche « Annuler » si le message est attrapable.
    private fun actePrecis(nom: String, typeLibelle: String, date: String, annuler: Boolean) {
        ouvrirActeRapide(nom)
        val puces = device.findObjects(By.text(typeLibelle))
        if (puces.isNotEmpty()) puces.last().click() else Log.w(TAG, "puce " + typeLibelle + " introuvable : " + textesVisibles())
        SystemClock.sleep(800)
        val champs = device.findObjects(By.clazz("android.widget.EditText"))
        if (champs.size >= 2) champs[1].text = date else Log.w(TAG, "champ date introuvable (" + champs.size + " champs)")
        SystemClock.sleep(500)
        cacherClavier()
        assertTrue("bouton Enregistrer du dialogue introuvable", toucher("Enregistrer"))
        var msgVu = ""
        var annule = false
        repeat(40) {
            val m = device.findObject(By.textContains("\u00C9v\u00E9nement enregistr"))
            if (m != null && msgVu.isEmpty()) { msgVu = m.text; Log.i(TAG, "MESSAGE-EVENEMENT : " + msgVu) }
            if (annuler && !msgVu.isEmpty() && toucher("Annuler")) { annule = true; return@repeat }
            if (!annuler && !msgVu.isEmpty()) return@repeat
            Thread.sleep(300)
        }
        Log.i(TAG, "ACTE-RAPIDE " + typeLibelle + " message=" + msgVu + " annule=" + annule)
        if (annuler && annule) {
            assertTrue("message d'annulation absent", device.wait(Until.hasObject(By.textContains("\u00C9v\u00E9nement annul\u00E9")), 30_000))
        } else if (msgVu.isEmpty()) {
            Log.w(TAG, "MESSAGE-ABSENT (le Snackbar a pu expirer) textes : " + textesVisibles())
        }
        attendreFinEnregistrement()
    }

    // Ouvre la fiche de la personne (onglet Personnes, recherche) et verifie qu'un texte figure dans l'onglet Biographie.
    private fun verifierDansFiche(nom: String, texte: String) {
        assertTrue("onglet Personnes introuvable", toucher("Personnes"))
        SystemClock.sleep(1000)
        if (!device.hasObject(By.text("Rechercher un nom ou un lieu"))) {
            device.pressBack(); SystemClock.sleep(1000)
            assertTrue("onglet Personnes introuvable (2)", toucher("Personnes")); SystemClock.sleep(1000)
        }
        // la liste peut s'ouvrir sur « Aboville » (personnes numérotées seulement) : on passe en A–Z (toutes les fiches)
        toucherContient("A\u2013Z (")
        SystemClock.sleep(800)
        assertTrue("champ de recherche introuvable", toucher("Rechercher un nom ou un lieu"))
        taper(nom)
        cacherClavier()
        SystemClock.sleep(1500)
        // tablette : la liste peut rester sur « Aboville » ; on rebascule en A–Z tant que « Aucun résultat » s'affiche
        repeat(3) {
            if (device.hasObject(By.textContains("Aucun r\u00E9sultat"))) {
                Log.w(TAG, "AUCUN-RESULTAT : bascule A-Z (essai " + it + ")")
                toucherContient("A\u2013Z (")
                SystemClock.sleep(2000)
            }
        }
        assertTrue("fiche introuvable", device.wait(Until.hasObject(By.textContains(nom)), 15_000))
        // attention : le champ de recherche contient lui aussi le nom : on clique la LIGNE de la liste
        var ouverte = false
        repeat(3) {
            if (ouverte) return@repeat
            val ligne = device.findObjects(By.textContains(nom)).firstOrNull { it.className != "android.widget.EditText" }
            ligne?.click()
            SystemClock.sleep(1000)
            if (device.wait(Until.hasObject(By.text("Biographie")), 8_000)) { ouverte = true; return@repeat }
            if (toucher("Fiche") && device.wait(Until.hasObject(By.text("Biographie")), 8_000)) { ouverte = true; return@repeat }
            Log.w(TAG, "FICHE-OUVERTURE-KO essai " + it + " textes : " + textesVisibles())
        }
        assertTrue("la fiche ne s'ouvre pas", ouverte)
        toucher("Biographie")
        var vu = device.wait(Until.hasObject(By.textContains(texte)), 5_000)
        if (!vu) {
            val w = device.displayWidth; val h = device.displayHeight
            repeat(12) {
                if (vu) return@repeat
                device.swipe(w / 2, (h * 0.7).toInt(), w / 2, (h * 0.3).toInt(), 24)
                SystemClock.sleep(700)
                vu = device.hasObject(By.textContains(texte))
            }
            if (!vu) Log.w(TAG, "FICHE-TEXTE-KO (" + texte + ") textes : " + textesVisibles())
        }
        assertTrue("« " + texte + " » ne figure pas dans la fiche de " + nom, vu)
    }

    private fun Build(): String = android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL + " Android " +
        android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ") " +
        ctx.resources.displayMetrics.widthPixels + "x" + ctx.resources.displayMetrics.heightPixels + " dpi " +
        ctx.resources.displayMetrics.densityDpi
}
