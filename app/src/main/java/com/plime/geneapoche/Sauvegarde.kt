package com.plime.geneapoche

import android.content.Context
import android.net.Uri
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

// G1-08 : sauvegarde exportable/importable, chiffree AES-256/GCM avec une
// PHRASE SECRETE (PBKDF2-HmacSHA256, 600 000 iterations depuis la v0.108 ; les
// fichiers plus anciens, a 210 000, restent lisibles : le nombre d'iterations
// est lu dans l'en-tete). Contient toute la
// base : personnes et journal (v0.83/12.0 : les actes ne sont plus stockes
// dans l'application ; les coches « Enregistré » vivent sur les fiches).
// Format .gpbak : [6 octets "GPBAK1"][16 octets sel][4 octets iterations]
// [12 octets IV][donnees chiffrees + tag GCM]. Aucune permission Internet.
// 12.2 : le meme chassis chiffre aussi un EXPORT GEDCOM (.gpged, magie
// "GPGED1") : le fichier ne s'ouvre que dans GeneaPoche, avec la phrase.
object Sauvegarde {
    // v0.108 : 600 000 iterations pour tout nouveau fichier (recommandation
    // OWASP pour PBKDF2-HmacSHA256). Le dechiffrement utilise TOUJOURS la valeur
    // lue dans l'en-tete du fichier (210 000 pour les fichiers d'avant v0.108).
    internal const val ITERATIONS = 600_000
    internal const val ITERATIONS_MIN = 100_000
    internal const val ITERATIONS_MAX = 2_000_000
    // v0.108 : taille maximale d'une sauvegarde importee (la base est en JSON,
    // sans images) : evite de charger un fichier arbitraire en memoire.
    internal const val TAILLE_MAX_IMPORT = 64L * 1024 * 1024
    private val MAGIQUE = "GPBAK1".toByteArray(Charsets.US_ASCII)
    // 12.2 : magie d'un export GEDCOM chiffre.
    val MAGIQUE_GPGED = "GPGED1".toByteArray(Charsets.US_ASCII)

    // 12.2 : reconnait un export GEDCOM chiffre (.gpged) parmi des octets.
    fun estGpged(octets: ByteArray): Boolean {
        if (octets.size < MAGIQUE_GPGED.size) return false
        for (i in MAGIQUE_GPGED.indices) {
            if (octets[i] != MAGIQUE_GPGED[i]) return false
        }
        return true
    }

    private fun cleDepuisPhrase(phrase: String, sel: ByteArray, iterations: Int): SecretKeySpec {
        val spec = PBEKeySpec(phrase.toCharArray(), sel, iterations, 256)
        val fabrique = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
        val hash = fabrique.generateSecret(spec).encoded
        java.util.Arrays.fill(spec.password, ' ')
        return SecretKeySpec(hash, "AES")
    }

    // 12.2 : chiffre des octets quelconques (GEDCOM) avec une phrase secrete.
    // Format identique au .gpbak, seule la magie change.
    fun chiffrerOctets(phrase: String, donnees: ByteArray, magique: ByteArray = MAGIQUE): ByteArray? {
        return try {
            if (phrase.length < 6) return null
            val sel = ByteArray(16)
            SecureRandom().nextBytes(sel)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.ENCRYPT_MODE, cleDepuisPhrase(phrase, sel, ITERATIONS))
            val chiffre = cipher.iv + cipher.doFinal(donnees)
            val sortie = ByteArrayOutputStream()
            sortie.write(magique)
            sortie.write(sel)
            sortie.write(byteArrayOf((ITERATIONS ushr 24).toByte(), (ITERATIONS ushr 16).toByte(), (ITERATIONS ushr 8).toByte(), ITERATIONS.toByte()))
            sortie.write(chiffre)
            sortie.toByteArray()
        } catch (e: Exception) {
            null
        }
    }

    // 12.2 : dechiffre des octets (null si magie, phrase ou fichier invalide ;
    // le tag GCM echoue sur une phrase erronee, sans jamais rien produire).
    fun dechiffrerOctets(phrase: String, donnees: ByteArray, magique: ByteArray = MAGIQUE): ByteArray? {
        return try {
            if (phrase.length < 6) return null
            if (donnees.size < 6 + 16 + 4 + 13) return null
            for (i in magique.indices) {
                if (donnees[i] != magique[i]) return null
            }
            val sel = donnees.copyOfRange(6, 22)
            var iterations = 0
            for (i in 0 until 4) {
                iterations = (iterations shl 8) or (donnees[22 + i].toInt() and 0xFF)
            }
            if (iterations < ITERATIONS_MIN || iterations > ITERATIONS_MAX) return null
            val corps = donnees.copyOfRange(26, donnees.size)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, cleDepuisPhrase(phrase, sel, iterations), GCMParameterSpec(128, corps, 0, 12))
            cipher.doFinal(corps, 12, corps.size - 12)
        } catch (e: Exception) {
            null
        }
    }

    // Exporte toute la base (personnes + journal) chiffree par la phrase.
    fun exporter(
        ctx: Context, uri: Uri, phrase: String, personnes: List<Personne>, pistes: List<Piste>,
        // v0.90 : carnet de sources (absent des anciennes sauvegardes).
        sources: List<Source> = emptyList(), citations: List<Citation> = emptyList(),
        // v0.139 : bloc Notes de l'onglet Recherches.
        notes: String = "",
        // v0.185 : carnets de notes (JSON ; absent des anciennes sauvegardes).
        carnets: String = "",
        // v0.199 : registre des recherches negatives (JSON ; absent des anciennes sauvegardes).
        negatives: String = ""
    ): Boolean {
        return try {
            if (phrase.length < 6) return false
            val clair = jsonSauvegarde(personnes, pistes, sources, citations, notes, carnets, negatives).toByteArray(Charsets.UTF_8)
            val chiffre = chiffrerOctets(phrase, clair) ?: return false
            // v0.132 : ecriture verifiee (voir FichierExport), fichier vide supprime si echec.
            val erreur = FichierExport.ecrire(ctx, uri, chiffre)
            if (erreur != null) FichierExport.supprimerSiVide(ctx, uri)
            erreur == null
        } catch (e: Exception) {
            false
        }
    }

    // v0.139 : construction du contenu clair, separee pour etre testee sans Android.
    fun jsonSauvegarde(
        personnes: List<Personne>, pistes: List<Piste>, sources: List<Source>,
        citations: List<Citation>, notes: String, carnets: String = "", negatives: String = ""
    ): String {
        val racine = JSONObject()
        val jp = JSONArray()
        personnes.forEach { jp.put(it.versJson()) }
        val jj = JSONArray()
        pistes.forEach { jj.put(it.versJson()) }
        racine.put("personnes", jp)
        racine.put("journal", jj)
        racine.put("sources", sourcesVersJson(sources))
        racine.put("citations", citationsVersJson(citations))
        racine.put("notes", notes)
        if (carnets.isNotBlank()) racine.put("carnets", carnets)
        if (negatives.isNotBlank()) racine.put("negatives", negatives)
        return racine.toString()
    }

    // Notes apres une restauration : jamais de texte perdu.
    fun fusionnerNotes(actuelles: String, sauvegarde: String?): String {
        val s = sauvegarde?.trim().orEmpty()
        val a = actuelles.trim()
        return when {
            s.isEmpty() -> actuelles
            a.isEmpty() -> s
            a == s -> actuelles
            else -> actuelles.trimEnd() + "\n\n\u2014 Notes de la sauvegarde \u2014\n" + s
        }
    }

    class ContenuSauvegarde(
        val personnes: MutableList<Personne>,
        val pistes: MutableList<Piste>,
        // v0.83 : coches « Enregistré » déduites des ACTES stockés dans une
        // ANCIENNE sauvegarde (personneId -> types d'actes présents).
        val cochesActes: Map<Long, MutableSet<String>>,
        // v0.90 : carnet de sources (vide pour une sauvegarde plus ancienne).
        val sources: MutableList<Source> = mutableListOf(),
        val citations: MutableList<Citation> = mutableListOf(),
        // v0.139 : null = sauvegarde plus ancienne, sans bloc Notes.
        val notes: String? = null,
        // v0.185 : carnets de notes (JSON), null = sauvegarde plus ancienne.
        val carnets: String? = null,
        // v0.199 : registre des recherches negatives (JSON), null = sauvegarde plus ancienne.
        val negatives: String? = null
    )

    // v0.108 : lecture par flux avec plafond ; null si le flux depasse la limite.
    internal fun lireBorne(entree: java.io.InputStream, max: Long): ByteArray? {
        val tampon = ByteArrayOutputStream()
        val morceau = ByteArray(64 * 1024)
        var total = 0L
        while (true) {
            val n = entree.read(morceau)
            if (n < 0) break
            total += n
            if (total > max) return null
            tampon.write(morceau, 0, n)
        }
        return tampon.toByteArray()
    }

    // Importe un fichier .gpbak : null si fichier invalide OU phrase erronee
    // (le tag GCM echoue) - aucune liste partielle n'est jamais produite.
    // Les ANCIENNES sauvegardes (avec actes/images) restent lisibles : les
    // actes y sont convertis en coches, les images sont ignorees.
    fun importer(ctx: Context, uri: Uri, phrase: String): ContenuSauvegarde? {
        return try {
            if (phrase.length < 6) return null
            val octets = ctx.contentResolver.openInputStream(uri)?.use { s -> lireBorne(s, TAILLE_MAX_IMPORT) } ?: return null
            val clair = dechiffrerOctets(phrase, octets) ?: return null
            contenuDepuisJson(String(clair, Charsets.UTF_8))
        } catch (e: Exception) {
            null
        }
    }

    fun contenuDepuisJson(texte: String): ContenuSauvegarde? {
        return try {
            val racine = JSONObject(texte)
            val personnes = mutableListOf<Personne>()
            val jp = racine.getJSONArray("personnes")
            for (i in 0 until jp.length()) personnes.add(Personne.depuisJson(jp.getJSONObject(i)))
            val pistes = mutableListOf<Piste>()
            val jj = racine.getJSONArray("journal")
            for (i in 0 until jj.length()) pistes.add(Piste.depuisJson(jj.getJSONObject(i)))
            // v0.83 (12.0) : une ancienne sauvegarde contenait des actes
            // stocks ; chaque acte devient une coche « Enregistré » sur la
            // fiche de sa personne (une par type d'acte).
            val coches = mutableMapOf<Long, MutableSet<String>>()
            val ja = racine.optJSONArray("actes")
            if (ja != null) {
                for (i in 0 until ja.length()) {
                    val a = ja.getJSONObject(i)
                    val pid = a.optLong("personneId", 0L)
                    val type = a.optString("type", "")
                    if (pid != 0L && type.isNotEmpty()) {
                        coches.getOrPut(pid) { mutableSetOf() }.add(type)
                    }
                }
            }
            ContenuSauvegarde(
                personnes, pistes, coches,
                sourcesDepuisJson(racine.optJSONArray("sources")),
                citationsDepuisJson(racine.optJSONArray("citations")),
                if (racine.has("notes")) racine.optString("notes", "") else null,
                if (racine.has("carnets")) racine.optString("carnets", "") else null,
                if (racine.has("negatives")) racine.optString("negatives", "") else null
            )
        } catch (e: Exception) {
            null
        }
    }
}
