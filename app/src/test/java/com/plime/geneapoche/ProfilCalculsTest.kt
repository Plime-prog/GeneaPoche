package com.plime.geneapoche

import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

// v0.222 : lenteur des calculs. Mesure chaque grand calcul sur 5 000 personnes et echantillonne la pile
// du fil qui calcule (toutes les 2 ms) pour designer les fonctions qui consomment le temps.
// Sortie : lignes « MESURE_V159 » (reprises dans le journal de l'integration continue).
class ProfilCalculsTest {
    private var dernierMs = 0L

    private fun <T> profil(nom: String, f: () -> T): T {
        val cible = Thread.currentThread()
        val propres = HashMap<String, Int>()
        val inclusifs = HashMap<String, Int>()
        val fin = java.util.concurrent.atomic.AtomicBoolean(false)
        val echantillonneur = Thread {
            while (!fin.get()) {
                val pile = cible.stackTrace
                val miens = pile.filter { it.className.startsWith("com.plime.geneapoche") }
                if (miens.isNotEmpty()) {
                    val haut = miens[0]
                    val cle = haut.className.substringAfterLast('.') + "." + haut.methodName + ":" + haut.lineNumber
                    propres[cle] = (propres[cle] ?: 0) + 1
                    miens.map { it.className.substringAfterLast('.') + "." + it.methodName }.distinct().forEach { k ->
                        inclusifs[k] = (inclusifs[k] ?: 0) + 1
                    }
                }
                Thread.sleep(2)
            }
        }
        echantillonneur.isDaemon = true
        echantillonneur.start()
        val t0 = System.nanoTime()
        val r = f()
        val ms = (System.nanoTime() - t0) / 1_000_000L
        dernierMs = ms
        fin.set(true)
        echantillonneur.join()
        println("MESURE_V159 === " + nom + " : " + ms + " ms")
        if (ms >= 150) {
            propres.entries.sortedByDescending { it.value }.take(6).forEach { println("MESURE_V159    propre " + it.key + " x" + it.value) }
            inclusifs.entries.sortedByDescending { it.value }.take(8).forEach { println("MESURE_V159    inclus " + it.key + " x" + it.value) }
        }
        return r
    }


    // v0.223 : comme profil, mais le calcul tourne dans un fil a part et on l'abandonne apres limiteMs
    // (un calcul tres lent ne doit pas bloquer l'integration continue) ; le profil est imprime dans tous les cas.
    private fun <T> profilLimite(nom: String, limiteMs: Long, f: () -> T): T? {
        var resultat: T? = null
        var erreur: Throwable? = null
        val travail = Thread {
            try { resultat = f() } catch (e: Throwable) { erreur = e }
        }
        travail.isDaemon = true
        val propres = HashMap<String, Int>()
        val inclusifs = HashMap<String, Int>()
        val t0 = System.nanoTime()
        travail.start()
        while (travail.isAlive && (System.nanoTime() - t0) / 1_000_000L < limiteMs) {
            val miens = travail.stackTrace.filter { it.className.startsWith("com.plime.geneapoche") }
            if (miens.isNotEmpty()) {
                val h = miens[0]
                val cle = h.className.substringAfterLast('.') + "." + h.methodName + ":" + h.lineNumber
                propres[cle] = (propres[cle] ?: 0) + 1
                miens.map { it.className.substringAfterLast('.') + "." + it.methodName }.distinct().forEach { k -> inclusifs[k] = (inclusifs[k] ?: 0) + 1 }
            }
            Thread.sleep(3)
        }
        val ms = (System.nanoTime() - t0) / 1_000_000L
        dernierMs = ms
        println("MESURE_V159 === " + nom + " : " + ms + " ms" + (if (travail.isAlive) " (PAS TERMINE, abandonne)" else ""))
        propres.entries.sortedByDescending { it.value }.take(8).forEach { println("MESURE_V159 [" + nom.take(14) + "] propre " + it.key + " x" + it.value) }
        inclusifs.entries.sortedByDescending { it.value }.take(12).forEach { println("MESURE_V159 [" + nom.take(14) + "] inclus " + it.key + " x" + it.value) }
        return resultat
    }

    @Test fun profilDesGrandsCalculs() {
        val texte = javaClass.classLoader!!.getResourceAsStream("Test.ged")!!.readBytes().toString(Charsets.UTF_8)
        val res = profil("P import GEDCOM") { importerGedcomRapporte(texte) }
        assertTrue("import GEDCOM trop lent : " + dernierMs + " ms (avant v0.222 : plus de 4 000 ms)", dernierMs < 3500)
        val personnes = res.personnes.toMutableList()
        assertNotNull(personnes)
        val cujus = personnes.first { it.sosa.trim() == "1" }
        profil("P renumerotation") { renumeroter(personnes, cujus.id) }
        profil("P empreinte (hash des fiches)") { personnes.fold(personnes.size) { h, p -> h * 31 + p.hashCode() } }
        profil("P anomalies de l'arbre") { anomaliesDeLArbre(personnes, emptySet()) }
        profil("P doublons potentiels") { doublonsPotentiels(personnes) }
        profil("P erreurs de saisie") { erreursSaisie(personnes) }
        profil("P verifierLiens") { verifierLiens(personnes.toMutableList()) }
        profil("P statistiques") { statsBase(personnes, emptyList()) }
        profil("P manques par generation") { manquesParGeneration(personnes) }
        profil("P couples") { couplesDe(personnes) }
        profil("P cercle Sosa") { cercleSosaOuvert(personnes, emptyList(), emptyList()) }
        profil("P observations Geneanet") { toutesObservationsGeneanet(personnes) }
        profil("P recherche avancee") { filtrerPersonnes(personnes, FiltresRecherche(texte = "MARTIN")) }
        profil("P suggestions de recherche") { personnes.sumOf { suggestionsPour(it, personnes).size } }
        profil("P export GEDCOM") { construireGedcom(personnes) }
        assertTrue("export GEDCOM trop lent : " + dernierMs + " ms (avant v0.222 : plus de 4 000 ms)", dernierMs < 3000)
        val ged = construireGedcom(personnes)
        profil("P reimport GEDCOM") { importerGedcomRapporte(ged) }
    }

    private fun an(p: Personne): String = Regex("\\d{4}").find(p.dateNaissance)?.value ?: ""
    private fun ligne(p: Personne, sexeLib: String): String = sexeLib + " " + p.prenoms + " " + p.nom.uppercase() + " " + an(p) + "-"

    // v0.223 : 5 du jour avec Geneanet : 400 fiches portent un texte recopie (parents, union, enfants).
    @Test fun profilDesObservationsGeneanetSurGrosseBase() {
        val texte = javaClass.classLoader!!.getResourceAsStream("Test.ged")!!.readBytes().toString(Charsets.UTF_8)
        val personnes = importerGedcomRapporte(texte).personnes.toMutableList()
        val parId = personnes.associateBy { it.id }
        var n = 0
        for (p in personnes) {
            if (n >= 400) break
            val pere = parId[p.pere]; val mere = parId[p.mere]
            if (pere == null || mere == null) continue
            val sb = StringBuilder()
            sb.append(p.prenoms).append(" ").append(p.nom.uppercase()).append("\nN\u00E9 le ").append(p.dateNaissance).append("\nParents\n")
            sb.append(ligne(pere, "sosa")).append("\n").append(ligne(mere, "sosa")).append("\nUnion(s) et enfant(s)\n")
            p.enfants.take(4).forEach { e -> parId[e]?.let { sb.append(ligne(it, "Homme")).append("\n") } }
            sb.append("Fr\u00E8res et s\u0153urs\n")
            personnes.filter { it.pere == p.pere && it.id != p.id }.take(4).forEach { sb.append(ligne(it, "Femme")).append("\n") }
            p.geneanet.add(LienGeneanet(p.id, auteur = "A", texte = sb.toString()))
            n++
        }
        println("MESURE_V159 fiches avec texte Geneanet : " + n)
        val toutes = profilLimite("G toutes les observations Geneanet", 60000) { toutesObservationsGeneanet(personnes) }
        println("MESURE_V159 observations trouvees : " + toutes?.size)
        val t1 = System.nanoTime()
        val encore = toutesObservationsGeneanet(personnes)
        val msPur = (System.nanoTime() - t1) / 1_000_000L
        println("MESURE_V159 G toutes les observations Geneanet SANS echantillonnage : " + msPur + " ms (" + encore.size + " observations)")
        assertTrue("5 du jour Geneanet trop lent : " + msPur + " ms", msPur < 6000)
        profilLimite("G incoherences d'annees Geneanet", 30000) { incoherencesAnneesGeneanet(personnes) }
        val q = personnes.first { it.geneanet.isEmpty() }
        profilLimite("G observations d'une seule fiche", 20000) { observationsGeneanet(q, personnes) }
        profilLimite("G observations de 20 fiches", 20000) { personnes.take(20).sumOf { observationsGeneanet(it, personnes).size } }
    }
}
