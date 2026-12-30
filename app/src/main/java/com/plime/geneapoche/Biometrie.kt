package com.plime.geneapoche

import android.content.Context
import android.hardware.biometrics.BiometricManager
import android.hardware.biometrics.BiometricPrompt
import android.os.Build
import android.os.CancellationSignal
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyPermanentlyInvalidatedException
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.annotation.RequiresApi
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

// v0.186 : deverrouillage par EMPREINTE (doigt) pour ne pas ressaisir le PIN.
// Principe : le PIN est chiffre par une cle du coffre materiel Android (Keystore) qui ne sert
// QU'APRES une authentification biometrique (cle liee aux empreintes enregistrees : si elles
// changent, la cle est invalidee et le PIN reste exige). Le PIN et les donnees ne quittent jamais
// l'appareil ; aucun acces reseau. Android 11 ou plus ; sinon le PIN reste le seul moyen.
object Biometrie {
    private const val ALIAS = "geneapoche_bio_pin"
    private const val FICHIER = "geneapoche_biometrie"
    private const val CLE_CT = "ct"
    private const val CLE_IV = "iv"
    private const val CLE_REFUS = "refus"

    private fun prefs(ctx: Context) = ctx.applicationContext.getSharedPreferences(FICHIER, Context.MODE_PRIVATE)

    fun disponible(ctx: Context): Boolean {
        if (Build.VERSION.SDK_INT < 30) return false
        return try {
            disponibleApi30(ctx)
        } catch (e: Exception) {
            false
        }
    }

    @RequiresApi(30)
    private fun disponibleApi30(ctx: Context): Boolean {
        val m = ctx.getSystemService(BiometricManager::class.java) ?: return false
        return m.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG) == BiometricManager.BIOMETRIC_SUCCESS
    }

    // Cause lisible d'une indisponibilite (null = disponible) : affichee dans le reglage.
    fun raisonIndisponible(ctx: Context): String? {
        if (Build.VERSION.SDK_INT < 30) return "Android 11 ou plus est n\u00E9cessaire."
        return try {
            raisonApi30(ctx)
        } catch (e: Exception) {
            "Lecteur d'empreinte inaccessible."
        }
    }

    @RequiresApi(30)
    private fun raisonApi30(ctx: Context): String? {
        val m = ctx.getSystemService(BiometricManager::class.java) ?: return "Service biom\u00E9trique absent."
        return when (m.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG)) {
            BiometricManager.BIOMETRIC_SUCCESS -> null
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> "Aucune empreinte n'est enregistr\u00E9e dans les r\u00E9glages d'Android (S\u00E9curit\u00E9 et confidentialit\u00E9 > Biom\u00E9trie)."
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> "Le lecteur d'empreinte est momentan\u00E9ment indisponible."
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE ->
                if (m.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK) == BiometricManager.BIOMETRIC_SUCCESS)
                    "Android classe ce lecteur comme \u00AB faible \u00BB : il ne peut pas prot\u00E9ger une cl\u00E9 de s\u00E9curit\u00E9."
                else "Aucun lecteur d'empreinte reconnu comme s\u00E9curis\u00E9."
            BiometricManager.BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED -> "Une mise \u00E0 jour de s\u00E9curit\u00E9 d'Android est n\u00E9cessaire."
            else -> "Empreinte non utilisable (code " + m.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG) + ")."
        }
    }

    fun active(ctx: Context): Boolean = prefs(ctx).contains(CLE_CT)

    // L'utilisateur a choisi « Ne plus proposer ».
    fun refusee(ctx: Context): Boolean = prefs(ctx).getBoolean(CLE_REFUS, false)

    fun definirRefus(ctx: Context, refus: Boolean) {
        prefs(ctx).edit().putBoolean(CLE_REFUS, refus).apply()
    }

    fun aProposer(ctx: Context): Boolean = !active(ctx) && !refusee(ctx) && disponible(ctx)

    fun desactiver(ctx: Context) {
        prefs(ctx).edit().remove(CLE_CT).remove(CLE_IV).apply()
        try {
            val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
            if (ks.containsAlias(ALIAS)) ks.deleteEntry(ALIAS)
        } catch (e: Exception) {
            // Cle deja absente : rien a faire.
        }
    }

    @RequiresApi(30)
    private fun creerCle(): SecretKey {
        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        gen.init(
            KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .setUserAuthenticationRequired(true)
                .setUserAuthenticationParameters(0, KeyProperties.AUTH_BIOMETRIC_STRONG)
                .setInvalidatedByBiometricEnrollment(true)
                .build()
        )
        return gen.generateKey()
    }

    private fun cleExistante(): SecretKey? {
        val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        return ks.getKey(ALIAS, null) as? SecretKey
    }

    @RequiresApi(30)
    private fun demander(
        ctx: Context, cipher: Cipher, sousTitre: String,
        onSucces: (Cipher) -> Unit, onEchec: (String) -> Unit
    ) {
        val executeur = ctx.mainExecutor
        val prompt = BiometricPrompt.Builder(ctx)
            .setTitle("G\u00E9n\u00E9aPoche")
            .setSubtitle(sousTitre)
            .setDescription("Poser le doigt sur le lecteur d'empreinte.")
            .setAllowedAuthenticators(BiometricManager.Authenticators.BIOMETRIC_STRONG)
            .setNegativeButton("Utiliser le code PIN", executeur) { _, _ -> onEchec("") }
            .build()
        prompt.authenticate(BiometricPrompt.CryptoObject(cipher), CancellationSignal(), executeur,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    val c = result.cryptoObject?.cipher
                    if (c == null) onEchec("Authentification biom\u00E9trique incompl\u00E8te.") else onSucces(c)
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence?) {
                    // Annulation par l'utilisateur ou lecteur indisponible : retour au PIN, sans bruit.
                    onEchec("")
                }
            })
    }

    // Active la biometrie : chiffre le PIN (deja verifie) apres une premiere authentification.
    fun activer(ctx: Context, pin: String, onFin: (Boolean) -> Unit) {
        if (Build.VERSION.SDK_INT < 30) { onFin(false); return }
        try {
            activerApi30(ctx, pin, onFin)
        } catch (e: Exception) {
            desactiver(ctx)
            onFin(false)
        }
    }

    @RequiresApi(30)
    private fun activerApi30(ctx: Context, pin: String, onFin: (Boolean) -> Unit) {
        desactiver(ctx)
        val cle = creerCle()
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, cle)
        demander(ctx, cipher, "Confirmer pour activer le d\u00E9verrouillage biom\u00E9trique", { c ->
            try {
                val ct = c.doFinal(pin.toByteArray(Charsets.UTF_8))
                prefs(ctx).edit()
                    .putString(CLE_CT, Base64.encodeToString(ct, Base64.NO_WRAP))
                    .putString(CLE_IV, Base64.encodeToString(c.iv, Base64.NO_WRAP))
                    .commit()
                onFin(true)
            } catch (e: Exception) {
                desactiver(ctx)
                onFin(false)
            }
        }, { _ ->
            desactiver(ctx)
            onFin(false)
        })
    }

    // Deverrouillage : appelle onPin avec le PIN dechiffre, ou onEchec (message vide = simple retour au PIN).
    fun deverrouiller(ctx: Context, onPin: (String) -> Unit, onEchec: (String) -> Unit) {
        if (Build.VERSION.SDK_INT < 30 || !active(ctx)) { onEchec(""); return }
        try {
            deverrouillerApi30(ctx, onPin, onEchec)
        } catch (e: KeyPermanentlyInvalidatedException) {
            desactiver(ctx)
            onEchec("Les empreintes ont chang\u00E9 : saisir le code PIN (la biom\u00E9trie sera repropos\u00E9e).")
        } catch (e: Exception) {
            desactiver(ctx)
            onEchec("Biom\u00E9trie indisponible : saisir le code PIN.")
        }
    }

    @RequiresApi(30)
    private fun deverrouillerApi30(ctx: Context, onPin: (String) -> Unit, onEchec: (String) -> Unit) {
        val p = prefs(ctx)
        val ct = Base64.decode(p.getString(CLE_CT, "") ?: "", Base64.NO_WRAP)
        val iv = Base64.decode(p.getString(CLE_IV, "") ?: "", Base64.NO_WRAP)
        val cle = cleExistante() ?: run { desactiver(ctx); onEchec("Biom\u00E9trie r\u00E9initialis\u00E9e : saisir le code PIN."); return }
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, cle, GCMParameterSpec(128, iv))
        demander(ctx, cipher, "D\u00E9verrouiller G\u00E9n\u00E9aPoche", { c ->
            try {
                onPin(String(c.doFinal(ct), Charsets.UTF_8))
            } catch (e: Exception) {
                desactiver(ctx)
                onEchec("Biom\u00E9trie r\u00E9initialis\u00E9e : saisir le code PIN.")
            }
        }, onEchec)
    }
}
