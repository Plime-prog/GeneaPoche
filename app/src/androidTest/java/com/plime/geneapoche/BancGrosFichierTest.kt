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
@RunWith(AndroidJUnit4::class)
class BancGrosFichierTest {
    private val SEUIL_MS = 4000L
    private val TAG = "BANC"
    private val inst = InstrumentationRegistry.getInstrumentation()
    private val ctx = inst.targetContext
    private val device = UiDevice.getInstance(inst)
    private val pire = AtomicLong(0)
    @Volatile private var surveille = true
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
        val o = device.findObject(By.text(texte)) ?: return false
        o.click()
        return true
    }

    // ecran de verrouillage : pave numerique puis bouton (description « Deverrouiller »).
    private fun saisirPin() {
        if (!device.wait(Until.hasObject(By.textContains("Entrez votre code PIN")), 30_000)) {
            Log.w(TAG, "ecran PIN introuvable")
            return
        }
        for (c in "246810") if (!toucher(c.toString())) Log.w(TAG, "pave PIN : chiffre introuvable " + c)
        val valider = device.findObject(By.desc("D\u00E9verrouiller"))
        if (valider != null) valider.click() else Log.w(TAG, "bouton Deverrouiller introuvable")
    }

    @Test fun parcoursSurCinqMillePersonnes() {
        val modele = Build()
        Log.i(TAG, "APPAREIL " + modele)
        // 1. donnees : PIN + 5 000 personnes ecrites chiffrees, comme apres un import
        val texte = inst.context.assets.open("Test.ged").readBytes().toString(Charsets.UTF_8)
        assertTrue(Stockage.definirPin(ctx, "246810"))
        assertTrue(Stockage.deverrouiller(ctx, "246810"))
        val personnes = importerGedcomRapporte(texte).personnes
        val tableau = org.json.JSONArray()
        personnes.forEach { tableau.put(it.versJson()) }
        assertTrue(Stockage.sauverTextePersonnes(ctx, tableau.toString()))
        Log.i(TAG, "DONNEES " + personnes.size + " personnes ecrites")
        // l'application demarre VERROUILLEE, comme sur le telephone : le PIN se tape sur le pave.
        Stockage.verrouillerStockage()

        demarrerSentinelle()
        var scenario: ActivityScenario<MainActivity>? = null
        try {
            etape("demarrage et deverrouillage", 3000) {
                scenario = ActivityScenario.launch(MainActivity::class.java)
                saisirPin()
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
            etape("fin du chargement", 1000) { SystemClock.sleep(8000) }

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
            etape("apres le PIN : attente", 1000) { SystemClock.sleep(10_000) }
        } finally {
            surveille = false
            try { scenario?.close() } catch (_: Exception) {}
        }
        val trop = resultats.filter { it.second > SEUIL_MS }
        Log.i(TAG, "BILAN " + resultats.size + " etapes, " + trop.size + " au-dessus de " + SEUIL_MS + " ms")
        assertTrue("Figeages de plus de " + SEUIL_MS + " ms : " + trop.joinToString { it.first + " = " + it.second + " ms" }, trop.isEmpty())
    }

    private fun Build(): String = android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL + " Android " +
        android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ") " +
        ctx.resources.displayMetrics.widthPixels + "x" + ctx.resources.displayMetrics.heightPixels + " dpi " +
        ctx.resources.displayMetrics.densityDpi
}
