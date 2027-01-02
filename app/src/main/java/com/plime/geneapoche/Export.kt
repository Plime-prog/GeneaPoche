package com.plime.geneapoche

import java.util.Locale

// ---------------------------------------------------------------- Export / import GEDCOM 5.5.1

fun moisGedcom(m: Int): String = when (m) {
    1 -> "JAN"; 2 -> "FEB"; 3 -> "MAR"; 4 -> "APR"; 5 -> "MAY"; 6 -> "JUN"
    7 -> "JUL"; 8 -> "AUG"; 9 -> "SEP"; 10 -> "OCT"; 11 -> "NOV"; else -> "DEC"
}

// Convertit une date saisie en date GEDCOM :
// "27/10/1890" -> "27 OCT 1890", "vers 1890" -> "ABT 1890", "1890" -> "1890".
// G1-16 : une personne est vivante si elle n'a pas de deces connu ET
// (sans annee de naissance exploitable ou) nee il y a moins de 100 ans.
fun estVivante(p: Personne, anneeCourante: Int): Boolean {
    if (p.dateDeces.isNotBlank()) return false
    val annee = RX40.find(p.dateNaissance)?.value?.toIntOrNull() ?: return true
    return annee > anneeCourante - 100
}

fun dateGedcom(s: String): String? {
    val t = s.trim()
    if (t.isEmpty()) return null
    // v0.159 : dates republicaine et julienne avec echappement de calendrier.
    dateGedcomCalendrier(t)?.let { return it }
    // v0.128 : "vers 12/03/1850" gardait la date exacte et perdait "vers" ;
    // le format GEDCOM ne porte le qualificatif qu'avec une annee.
    RXE_1.find(t)?.let { m ->
        val q = when (m.groupValues[1].lowercase()) { "vers" -> "ABT"; "avant" -> "BEF"; else -> "AFT" }
        return q + " " + m.groupValues[2]
    }
    RX7.find(t)?.let { m ->
        val mois = m.groupValues[2].toIntOrNull() ?: return null
        val jour = m.groupValues[1].toIntOrNull() ?: return null
        val annee = m.groupValues[3].toIntOrNull() ?: return null
        // G2-01 : date verifiee avec java.time.LocalDate avant export ; une
        // date impossible (31/02, 29/02/1900) retombe sur l annee seule plus bas.
        val reelle = try {
            java.time.LocalDate.of(annee, mois, jour)
            true
        } catch (e: java.time.DateTimeException) {
            false
        }
        if (reelle) return jour.toString() + " " + moisGedcom(mois) + " " + m.groupValues[3]
    }
    RXE_2.find(t)?.let { m ->
        return "ABT " + m.groupValues[1]
    }
    RXE_3.find(t)?.let { m ->
        return "BEF " + m.groupValues[1]
    }
    RXE_4.find(t)?.let { m ->
        return "AFT " + m.groupValues[1]
    }
    RXE_5.find(t)?.let { m ->
        val nom = m.groupValues[2].lowercase(Locale.FRANCE)
        val index = when (nom) {
            "janvier" -> 1; "fevrier", "f\u00E9vrier" -> 2; "mars" -> 3; "avril" -> 4; "mai" -> 5
            "juin" -> 6; "juillet" -> 7; "aout", "ao\u00FBt" -> 8; "septembre" -> 9
            "octobre" -> 10; "novembre" -> 11; else -> 12
        }
        // G2-01 : date verifiee avec java.time.LocalDate avant export.
        if (index in 1..12) {
            val jourL = m.groupValues[1].toIntOrNull() ?: return null
            val anneeL = m.groupValues[3].toIntOrNull() ?: return null
            try {
                java.time.LocalDate.of(anneeL, index, jourL)
            } catch (e: java.time.DateTimeException) {
                return null
            }
            return jourL.toString() + " " + moisGedcom(index) + " " + m.groupValues[3]
        }
    }
    RX8.find(t)?.let { m ->
        return m.groupValues[1]
    }
    return null
}

// Heure GEDCOM ("2 TIME hh:mm") si l'heure est renseignee.
fun heureGedcom(s: String): String? {
    val m = RX41.find(s.trim()) ?: return null
    return m.groupValues[1] + ":" + m.groupValues[2]
}

// Ensemble des personnes lies a une personne donnee (parents, conjoints, enfants),
// pour exporter une branche complete.
fun brancheDe(personnes: List<Personne>, idCentre: Long): Set<Long> {
    val res = mutableSetOf<Long>()
    if (personneParId(personnes, idCentre) == null) return res
    val attente = ArrayDeque<Long>()
    attente.addLast(idCentre)
    res.add(idCentre)
    while (attente.isNotEmpty()) {
        val id = attente.removeFirst()
        val p = personneParId(personnes, id) ?: continue
        val proches = listOf(p.pere, p.mere, p.conjoint) + p.conjointsSupp + p.enfants
        proches.forEach { idP ->
            if (idP != 0L && !res.contains(idP) && personneParId(personnes, idP) != null) {
                res.add(idP)
                attente.addLast(idP)
            }
        }
    }
    return res
}

// Lieu normalise pour le GEDCOM (format Heredis) : "Roubaix, 59, Nord".
// Le numero de departement peut venir du champ dept, du lieu lui-meme ("Roubaix (59)"),
// ou du nom du departement ("Nord" -> 59).
fun lieuGedcom(commune: String, dept: String): String {
    // v0.90 : "France" n'est PAS stocke dans la base ; il est ajoute
    // uniquement ici, a l'export GEDCOM. Un lieu deja normalise (il
    // contient le code INSEE) part tel quel ; sinon l'ancien format
    // "Commune, numero, nom de departement" est reconstruit.
    val c = sansPays(commune)
    val parties = c.split(",").map { it.trim() }.filter { it.isNotEmpty() }
    // v0.215 : format d'export demande : « [precision, ] commune, nom du departement » (ni code INSEE, ni « France »).
    val code = parties.firstOrNull { RX16.matches(it) || RX17.matches(it) }
    if (code != null) return parties.filter { it != code }.joinToString(", ")
    val n = dept.trim().toIntOrNull() ?: numeroDepartement(dept) ?: numeroDepartement(c)
    if (n == null) return c
    val nom = NomsDepartements[n] ?: ""
    val sansNum = parties.filter { it.toIntOrNull() == null }
    if (sansNum.isNotEmpty() && nom.isNotEmpty() && sansNum.last().equals(nom, ignoreCase = true)) return sansNum.joinToString(", ")
    return (sansNum + nom).filter { it.isNotEmpty() }.joinToString(", ")
}

// v0.218 : PLAC compatible HEREDIS. Heredis lit (et ecrit) un lieu par CHAMPS POSITIONNELS, separes par des virgules
// sans espace, les champs vides restant vides : « Ville, Code postal, Departement, Region, Pays, Subdivision ».
// L'en-tete GEDCOM l'annonce (1 PLAC / 2 FORM ...). Le code INSEE de la commune est place dans le champ « Code postal »
// (usage courant des genealogistes francais : « Paris, 75056 ») ; la precision (ferme, hopital, rue) et l'arrondissement
// vont dans la « Subdivision » : « Paris 10e, 75056, Paris » -> « Paris,75056,Paris,,France,10e ».
const val FORME_PLAC_HEREDIS = "Ville, Code postal, D\u00E9partement, R\u00E9gion, Pays, Subdivision"

private val RX_ARRONDISSEMENT_LIEU = Regex("^(.+?)\\s+(\\d{1,2})\\s?(?:er|e|\u00E8me|eme)$", RegexOption.IGNORE_CASE)

private fun arrondissementNormalise(n: Int): String = if (n == 1) "1er" else n.toString() + "e"

fun lieuHeredis(lieu: String, dept: String): String? {
    val parties = sansPays(lieu).split(",").map { it.trim() }.filter { it.isNotEmpty() }
    if (parties.isEmpty() || lieuEtranger(lieu)) return null
    var ville: String
    var precisions: List<String>
    var code = ""
    var nomDept: String
    val i = parties.indexOfFirst { RX16.matches(it) || RX17.matches(it) }
    if (i >= 1) {
        ville = parties[i - 1]; precisions = parties.take(i - 1); code = parties[i]
        nomDept = parties.getOrNull(i + 1) ?: BaseCommunes.nomDept(code.take(2))
    } else {
        val n = dept.trim().toIntOrNull() ?: numeroDepartement(dept) ?: numeroDepartement(lieu) ?: return null
        nomDept = NomsDepartements[n] ?: return null
        val sansNum = parties.filter { it.toIntOrNull() == null }.toMutableList()
        if (sansNum.isNotEmpty() && sansNum.last().equals(nomDept, ignoreCase = true)) sansNum.removeAt(sansNum.size - 1)
        if (sansNum.isEmpty()) return null
        ville = sansNum.last(); precisions = sansNum.dropLast(1)
    }
    val subdivisions = precisions.toMutableList()
    RX_ARRONDISSEMENT_LIEU.find(ville)?.let { m ->
        ville = m.groupValues[1].trim()
        subdivisions.add(arrondissementNormalise(m.groupValues[2].toInt()))
    }
    val champ = { t: String -> t.replace(",", " ").trim() }
    return listOf(champ(ville), code, champ(nomDept), "", "France", subdivisions.joinToString(" - ") { champ(it) }).joinToString(",")
}

fun lieuPourExport(lieu: String, dept: String): String = lieuHeredis(lieu, dept) ?: lieuGedcom(lieu, dept)

// G2-02 : texte GEDCOM SUR : tout "@" d'une valeur est DOUBLE ("@@"),
// sinon il serait interprete comme un pointeur a l'import.
fun texteGedcom(s: String): String = s.replace("@", "@@")

// G2-02 : une ligne GEDCOM ne doit jamais depasser 255 caracteres : les
// valeurs longues sont coupees en CONC (suite de la MEME ligne), au
// niveau de la valeur + 1.
fun ajouterValeur(lignes: MutableList<String>, niveau: Int, tag: String, valeur: String) {
    // v0.137 : une valeur VIDE (ligne vide dans une note) produisait une
    // liste chunked vide et faisait echouer TOUT l'export GEDCOM
    // (NoSuchElementException sur first()) : fichier 0 Ko.
    val morceaux = texteGedcom(valeur).chunked(200).ifEmpty { listOf("") }
    lignes.add(niveau.toString() + " " + tag + " " + morceaux.first())
    morceaux.drop(1).forEach { c ->
        lignes.add((niveau + 1).toString() + " CONC " + c)
    }
}

// G2-02 : note multi-lignes : premiere ligne en NOTE, suivantes en CONT,
// chaque ligne coupee en CONC si trop longue.
fun ajouterNote(lignes: MutableList<String>, niveau: Int, tag: String, texte: String) {
    // v0.137 : les lignes VIDES d'une note sont ignorees. Les notes
    // multiples sont recollees avec "\n\n" a l'import : des qu'une fiche
    // en avait au moins deux, l'export plantait avant d'ecrire le fichier.
    val morceaux = texte.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
    if (morceaux.isEmpty()) return
    ajouterValeur(lignes, niveau, tag, morceaux.first())
    morceaux.drop(1).forEach { suite ->
        ajouterValeur(lignes, niveau + 1, "CONT", suite)
    }
}

fun construireGedcom(
    toutes: List<Personne>,
    sousEnsemble: Set<Long>? = null,
    version: String = "5.5.1",
    // v0.90 : carnet de sources. Un export partiel n'emporte que les sources
    // citees par les personnes exportees.
    sources: List<Source> = emptyList(),
    citations: List<Citation> = emptyList()
): String {
    val personnes = if (sousEnsemble == null) toutes else toutes.filter { sousEnsemble.contains(it.id) }
    val idsExportes = personnes.map { it.id }.toSet()
    val citationsExportees = citations.filter { idsExportes.contains(it.personneId) }
    val sourcesExportees = if (sousEnsemble == null) sources else {
        val utilisees = citationsExportees.map { it.sourceId }.toSet()
        sources.filter { utilisees.contains(it.id) }
    }
    val sourcesParId = sourcesExportees.associateBy { it.id }
    // v0.222 : citations regroupees par personne une seule fois (avant : tout le carnet reparcouru a chaque appel).
    val citationsParPersonne = citationsExportees.filter { sourcesParId.containsKey(it.sourceId) }.groupBy { it.personneId }
    fun citsPour(pid: Long, cible: String): List<Citation> =
        citationsParPersonne[pid]?.filter { it.cible == cible } ?: emptyList()
    fun cleCouple(a: Long, b: Long): Pair<Long, Long> = if (a < b) a to b else b to a
    fun xrefIndi(id: Long): String = "@I" + id.toString() + "@"
    fun xrefFam(c: Pair<Long, Long>): String = "@F" + c.first.toString() + "_" + c.second.toString() + "@"

    // Familles : couples (personne, conjoint) et couples (pere, mere), avec leurs enfants.
    val familles = mutableMapOf<Pair<Long, Long>, MutableList<Long>>()
    val parId = personnes.associateBy { it.id }
    // v0.127 : un enfant n'appartient qu'a SA famille. Avant, tous les enfants
    // d'une personne etaient ranges dans CHACUNE de ses familles (remariage) :
    // l'enfant du second lit apparaissait aussi chez le premier conjoint, et
    // le reimport lui donnait la mauvaise mere. Regle : parents connus tous les
    // deux -> seul leur couple (ajoute plus bas) ; un seul parent connu ->
    // couple du conjoint principal, sauf si l'autre parent est precise.
    fun enfantDeCeCouple(p: Personne, co: Long, e: Long): Boolean {
        val c = parId[e] ?: return true
        if (c.pere != 0L && c.mere != 0L) return false
        val autre = if (c.pere != 0L && c.pere != p.id) c.pere
            else if (c.mere != 0L && c.mere != p.id) c.mere else 0L
        if (autre != 0L) return autre == co
        // v0.137 : garde-fou (l appel garantit au moins un conjoint, mais un
        // appel futur ne le garantira pas forcement) : jamais de first() nu.
        return co == (p.tousConjoints().firstOrNull() ?: return false)
    }
    personnes.forEach { p ->
        p.tousConjoints().forEach { co ->
            if (parId.containsKey(co)) {
                val liste = familles.getOrPut(cleCouple(p.id, co)) { mutableListOf() }
                p.enfants.forEach { e -> if (enfantDeCeCouple(p, co, e) && !liste.contains(e)) liste.add(e) }
            }
        }
        if (p.pere != 0L && p.mere != 0L &&
            parId.containsKey(p.pere) && parId.containsKey(p.mere)
        ) {
            val liste = familles.getOrPut(cleCouple(p.pere, p.mere)) { mutableListOf() }
            if (!liste.contains(p.id)) liste.add(p.id)
        }
    }

    val lignes = mutableListOf<String>()
    lignes.add("0 HEAD")
    lignes.add("1 SOUR GENEAPOCHE")
    lignes.add("2 NAME GeneaPoche")
    lignes.add("2 VERS 0.253") // G2-02 : version REELLE de l'application ; un test verifie l'accord avec versionName
    lignes.add("1 CHAR UTF-8")
    lignes.add("1 LANG fr")
    // G\u00E9n\u00E9aPoche 3 : double format d'export. 5.5.1 pour Heredis ;
    // 7.0.18 (derni\u00E8re version du standard au 01/11/2026) sur demande.
    if (version.startsWith("7")) {
        lignes.add("1 GEDC")
        lignes.add("2 LINEAGE-LINKED")
        lignes.add("3 VERS 7.0.18")
    } else {
        lignes.add("1 GEDC")
        lignes.add("2 VERS 5.5.1")
        lignes.add("2 FORM LINEAGE-LINKED")
    }
    lignes.add("1 PLAC")
    lignes.add("2 FORM " + FORME_PLAC_HEREDIS)
    lignes.add("1 SUBM @SUB1@") // G2-02 : reference a l'enregistrement SOUMIS (exige par la norme)
    // G2-20 : SimpleDateFormat remplace par DateTimeFormatter (sur entre
    // threads, pas d API obsolete).
    lignes.add("1 DATE " + java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("d MMM yyyy", Locale.US)))

    // Un evenement de la personne (v0.83 : les sources GEDCOM venaient des
    // actes stockes, supprimes avec le chantier 12.0).
    fun evenement(p: Personne, tag: String, date: String, heure: String, lieu: String, dept: String, cible: String = "") {
        val d = dateGedcom(date)
        val l = lieuPourExport(lieu, dept)
        val h = heureGedcom(heure)
        val cits = if (cible.isEmpty()) emptyList() else citsPour(p.id, cible)
        if (d != null || l.isNotEmpty() || cits.isNotEmpty()) {
            lignes.add("1 " + tag)
            if (d != null) lignes.add("2 DATE " + d)
            if (h != null) lignes.add("2 TIME " + h)
            if (l.isNotEmpty()) lignes.add("2 PLAC " + texteGedcom(l))
            lignes.addAll(lignesCitations(2, cits, sourcesParId))
        }
    }

    personnes.forEach { p ->
        lignes.add("0 " + xrefIndi(p.id) + " INDI")
        lignes.add("1 NAME " + texteGedcom(p.prenoms.trim()) + " /" + texteGedcom(p.nom.trim()) + "/")
        if (p.sexe.isNotEmpty()) lignes.add("1 SEX " + p.sexe)
        evenement(p, "BIRT", p.dateNaissance, p.heureNaissance, p.lieuNaissance, p.deptNaissance, "N")
        evenement(p, "BAPM", p.dateBapteme, p.heureBapteme, p.lieuBapteme, p.deptBapteme, "B")
        evenement(p, "MARR", p.dateMariage, p.heureMariage, p.lieuMariage, p.deptMariage, "M")
        evenement(p, "DEAT", p.dateDeces, p.heureDeces, p.lieuDeces, p.deptDeces, "D")
        evenement(p, "BURI", p.dateSepulture, p.heureSepulture, p.lieuSepulture, p.deptSepulture, "S")
        // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements libres (intitul\u00E9 libre) de la
        // chronologie, export\u00E9s comme EVEN + TYPE (les deux formats).
        p.evenementsLibres.forEach { ev ->
            val dEv = dateGedcom(ev.date)
            val hEv = heureGedcom(ev.heure)
            val lEv = lieuPourExport(ev.lieu, ev.dept)
            val citsEv = citsPour(p.id, "E" + ev.id.toString())
            if (ev.intitule.trim().isNotEmpty() || dEv != null || lEv.isNotEmpty() || citsEv.isNotEmpty()) {
                lignes.add("1 EVEN")
                lignes.add("2 TYPE " + texteGedcom(ev.intitule.trim()))
                if (dEv != null) lignes.add("2 DATE " + dEv)
                if (hEv != null) lignes.add("2 TIME " + hEv)
                if (lEv.isNotEmpty()) lignes.add("2 PLAC " + texteGedcom(lEv))
                lignes.addAll(lignesCitations(2, citsEv, sourcesParId))
            }
        }
        if (p.profession.trim().isNotEmpty()) lignes.add("1 OCCU " + texteGedcom(p.profession.trim()))
        // v0.90 : sources de la personne elle-meme (identite).
        lignes.addAll(lignesCitations(1, citsPour(p.id, "P"), sourcesParId))
        if (p.sosa.trim().isNotEmpty()) lignes.add("1 RFN Sosa " + p.sosa.trim())
        // v0.89 : la certification d'identit\u00E9 (coche ou croix manuelle)
        // part dans un tag d\u00E9di\u00E9 et est relue \u00E0 l'import : elle survit
        // \u00E0 l'export/r\u00E9import GEDCOM ("auto" est recalcul\u00E9, jamais export\u00E9).
        if (p.identiteVerifiee == "coche" || p.identiteVerifiee == "croix") {
            lignes.add("1 _GPVERIF " + p.identiteVerifiee)
        }
        // v0.197 : etats etablis (survivent au round-trip Heredis).
        if (p.sansAlliance) lignes.add("1 _GPSANS 1")
        if (p.sansPosterite) lignes.add("1 _GPPOST 1")
        // v0.196 : les blocs Geneanet recopies a la main voyagent dans le .ged (une ligne privee par entree).
        p.geneanet.filter { !it.vide() }.forEach { l -> ajouterValeur(lignes, 1, "_GPGN", l.versGedcom()) }
        // v0.98 : ROUND-TRIP COMPLET. Tous les champs GénéaPoche partent
        // dans des tags privés _GP* (ignorés par Heredis et les autres
        // logiciels) et sont RELUS à l'import : un export suivi d'un
        // réimport ne perd plus AUCUNE donnée.
        fun idsGp(l: List<Long>, garderZero: Boolean = false): String =
            l.filter { (it != 0L && idsExportes.contains(it)) || (garderZero && it == 0L) }.joinToString(",")
        if (p.lateral.trim().isNotEmpty()) lignes.add("1 _GPLAT " + texteGedcom(p.lateral.trim()))
        if (p.situation.trim().isNotEmpty()) lignes.add("1 _GPSIT " + texteGedcom(p.situation.trim()))
        if (p.domicile.trim().isNotEmpty()) lignes.add("1 _GPDOM " + texteGedcom(p.domicile.trim()))
        if (p.naissanceCalculee.trim().isNotEmpty()) lignes.add("1 _GPNCA " + texteGedcom(p.naissanceCalculee.trim()))
        if (p.naissanceCalculeeSource.trim().isNotEmpty()) lignes.add("1 _GPNCS " + texteGedcom(p.naissanceCalculeeSource.trim()))
        if (p.naissanceCalculeeFiche != 0L) lignes.add("1 _GPNCF " + p.naissanceCalculeeFiche)
        if (p.creeDepuis.trim().isNotEmpty()) lignes.add("1 _GPCRD " + texteGedcom(p.creeDepuis.trim()))
        if (p.creeDepuisFiche != 0L) lignes.add("1 _GPCRF " + p.creeDepuisFiche)
        if (p.decesCalcule.trim().isNotEmpty()) lignes.add("1 _GPDCA " + texteGedcom(p.decesCalcule.trim()))
        if (p.decesCalculeSource.trim().isNotEmpty()) lignes.add("1 _GPDCS " + texteGedcom(p.decesCalculeSource.trim()))
        if (p.decesCalculeFiche != 0L) lignes.add("1 _GPDCF " + p.decesCalculeFiche)
        if (p.mentionMDate.trim().isNotEmpty()) lignes.add("1 _GPMM " + texteGedcom(p.mentionMDate.trim()))
        if (p.mentionMLieu.trim().isNotEmpty()) lignes.add("1 _GPML " + texteGedcom(p.mentionMLieu.trim()))
        if (p.mentionDDate.trim().isNotEmpty()) lignes.add("1 _GPDD " + texteGedcom(p.mentionDDate.trim()))
        if (p.mentionDLieu.trim().isNotEmpty()) lignes.add("1 _GPDL " + texteGedcom(p.mentionDLieu.trim()))
        val cochesEnr = listOf("N", "B", "M", "D", "S").filter { p.enregistreDe(it) }
        if (cochesEnr.isNotEmpty()) lignes.add("1 _GPENR " + cochesEnr.joinToString(""))
        if (!p.conjointEnVieDeces) lignes.add("1 _GPCED non")
        val etatsGp = listOf(
            "I" to p.etatIdentite, "N" to p.etatNaissance, "B" to p.etatBapteme,
            "M" to p.etatMariage, "D" to p.etatDeces, "S" to p.etatSepulture
        ).filter { it.second.isNotBlank() }
        if (etatsGp.isNotEmpty()) lignes.add("1 _GPETAT " + etatsGp.joinToString(",") { it.first + ":" + it.second })
        listOf("N" to p.temoinsN, "B" to p.temoinsB, "M" to p.temoinsM, "D" to p.temoinsD, "S" to p.temoinsS).forEach { (t, l) ->
            val s = idsGp(l)
            if (s.isNotEmpty()) lignes.add("1 _GPT" + t + " " + s)
        }
        listOf("N" to p.signatairesN, "B" to p.signatairesB, "M" to p.signatairesM, "D" to p.signatairesD, "S" to p.signatairesS).forEach { (t, l) ->
            val s = idsGp(l, garderZero = true)
            if (s.isNotEmpty()) lignes.add("1 _GPS" + t + " " + s)
        }
        if (p.blocsOuverts.isNotEmpty()) lignes.add("1 _GPBLO " + p.blocsOuverts.joinToString(","))
        // v0.98 : champs B/M/D/S validés.
        if (p.declNDate.trim().isNotEmpty()) lignes.add("1 _GPNDD " + texteGedcom(p.declNDate.trim()))
        if (p.declNHeure.trim().isNotEmpty()) lignes.add("1 _GPNTH " + texteGedcom(p.declNHeure.trim()))
        if (p.bLegitime.trim().isNotEmpty()) lignes.add("1 _GPBLG " + texteGedcom(p.bLegitime.trim()))
        if (p.contratMariage.trim().isNotEmpty()) lignes.add("1 _GPCON " + texteGedcom(p.contratMariage.trim()))
        if (p.dispenses.trim().isNotEmpty()) lignes.add("1 _GPDSP " + texteGedcom(p.dispenses.trim()))
        if (p.declDDate.trim().isNotEmpty()) lignes.add("1 _GPDDD " + texteGedcom(p.declDDate.trim()))
        if (p.declDHeure.trim().isNotEmpty()) lignes.add("1 _GPDTH " + texteGedcom(p.declDHeure.trim()))
        if (p.declarantNom.trim().isNotEmpty()) lignes.add("1 _GPDNR " + texteGedcom(p.declarantNom.trim()))
        if (p.declarantProfession.trim().isNotEmpty()) lignes.add("1 _GPDNP " + texteGedcom(p.declarantProfession.trim()))
        if (p.declarantDomicile.trim().isNotEmpty()) lignes.add("1 _GPDDM " + texteGedcom(p.declarantDomicile.trim()))
        // v0.148 : age et relation du declarant (le lien vers sa fiche n'est pas exporte).
        if (p.declarantAge.trim().isNotEmpty()) lignes.add("1 _GPDNA " + texteGedcom(p.declarantAge.trim()))
        if (p.declarantRelation.trim().isNotEmpty()) lignes.add("1 _GPDNL " + texteGedcom(p.declarantRelation.trim()))
        if (p.ceremonieSDate.trim().isNotEmpty()) lignes.add("1 _GPCER " + texteGedcom(p.ceremonieSDate.trim()))
        if (p.cimetiere.trim().isNotEmpty()) lignes.add("1 _GPCIM " + texteGedcom(p.cimetiere.trim()))
        if (p.concession.trim().isNotEmpty()) lignes.add("1 _GPCOC " + texteGedcom(p.concession.trim()))
        if (p.ministreCulte.trim().isNotEmpty()) lignes.add("1 _GPMIN " + texteGedcom(p.ministreCulte.trim()))
        // v0.98 : NOTE de synthèse pour Heredis (les données GénéaPoche que
        // Heredis ne connaît pas, en clair lisible).
        val noteGp = mutableListOf<String>()
        if (p.situation.trim().isNotEmpty()) noteGp.add("Situation : " + p.situation.trim())
        if (p.domicile.trim().isNotEmpty()) noteGp.add("Domicile : " + p.domicile.trim())
        if (p.naissanceCalculee.trim().isNotEmpty()) noteGp.add("Naissance calculée : " + p.naissanceCalculee.trim() + (if (p.naissanceCalculeeSource.trim().isNotEmpty()) " (" + p.naissanceCalculeeSource.trim() + ")" else ""))
        if (p.declNDate.trim().isNotEmpty() || p.declNHeure.trim().isNotEmpty()) noteGp.add("Déclaration de naissance : " + p.declNDate.trim() + (if (p.declNHeure.trim().isNotEmpty()) " à " + p.declNHeure.trim() else ""))
        if (p.bLegitime.trim().isNotEmpty()) noteGp.add("Baptême : enfant " + p.bLegitime.trim())
        if (p.contratMariage.trim().isNotEmpty()) noteGp.add("Contrat de mariage : " + p.contratMariage.trim())
        if (p.dispenses.trim().isNotEmpty()) noteGp.add("Dispenses : " + p.dispenses.trim())
        if (p.declDDate.trim().isNotEmpty() || p.declDHeure.trim().isNotEmpty()) noteGp.add("Déclaration de décès : " + p.declDDate.trim() + (if (p.declDHeure.trim().isNotEmpty()) " à " + p.declDHeure.trim() else ""))
        if (p.declarantNom.trim().isNotEmpty()) noteGp.add("Déclarant : " + p.declarantNom.trim() + (if (p.declarantProfession.trim().isNotEmpty()) ", " + p.declarantProfession.trim() else "") + (if (p.declarantDomicile.trim().isNotEmpty()) ", " + p.declarantDomicile.trim() else ""))
        if (p.ceremonieSDate.trim().isNotEmpty()) noteGp.add("Cérémonie : " + p.ceremonieSDate.trim())
        if (p.cimetiere.trim().isNotEmpty()) noteGp.add("Cimetière : " + p.cimetiere.trim())
        if (p.concession.trim().isNotEmpty()) noteGp.add("Concession : " + p.concession.trim())
        if (p.ministreCulte.trim().isNotEmpty()) noteGp.add("Ministre du culte : " + p.ministreCulte.trim())
        if (p.mentionMDate.trim().isNotEmpty()) noteGp.add("Mention marg. mariage : " + p.mentionMDate.trim() + (if (p.mentionMLieu.trim().isNotEmpty()) ", " + p.mentionMLieu.trim() else ""))
        if (p.mentionDDate.trim().isNotEmpty()) noteGp.add("Mention marg. décès : " + p.mentionDDate.trim() + (if (p.mentionDLieu.trim().isNotEmpty()) ", " + p.mentionDLieu.trim() else ""))
        if (noteGp.isNotEmpty()) ajouterNote(lignes, 1, "NOTE", "GénéaPoche - " + noteGp.joinToString(". "))
        // G2-02 : le bloc "sans titre" de la fiche part en NOTE (relue a l'import).
        if (p.notesLibres.trim().isNotEmpty()) ajouterNote(lignes, 1, "NOTE", p.notesLibres.trim())
        if (p.pere != 0L && p.mere != 0L &&
            familles.containsKey(cleCouple(p.pere, p.mere))
        ) {
            lignes.add("1 FAMC " + xrefFam(cleCouple(p.pere, p.mere)))
        }
        p.tousConjoints().forEach { co ->
            if (familles.containsKey(cleCouple(p.id, co))) {
                lignes.add("1 FAMS " + xrefFam(cleCouple(p.id, co)))
            }
        }
    }

    familles.forEach { (cle, enfants) ->
        lignes.add("0 " + xrefFam(cle) + " FAM")
        val a = parId[cle.first]
        val b = parId[cle.second]
        if (a != null && a.sexe == "F") {
            lignes.add("1 WIFE " + xrefIndi(cle.first))
            lignes.add("1 HUSB " + xrefIndi(cle.second))
        } else {
            lignes.add("1 HUSB " + xrefIndi(cle.first))
            lignes.add("1 WIFE " + xrefIndi(cle.second))
        }
        // v0.158 : union reelle du couple (date, lieu, fin), principale ou non, vue de l'un ou l'autre epoux.
        val uCouple = (a?.let { x -> unionsDe(x, personnes).firstOrNull { it.conjoint.id == cle.second } }
            ?: b?.let { y -> unionsDe(y, personnes).firstOrNull { it.conjoint.id == cle.first } })
        val dm = uCouple?.date?.takeIf { it.trim().isNotEmpty() }?.let { dateGedcom(it) }
        val hm = uCouple?.heure?.takeIf { it.trim().isNotEmpty() }?.let { heureGedcom(it) }
        val lm = uCouple?.takeIf { it.lieu.trim().isNotEmpty() }?.let { lieuPourExport(it.lieu, it.dept) } ?: ""
        // v0.90 : sources du mariage (celles des deux epoux, sans doublon).
        val citsMariage = mutableListOf<Citation>()
        listOf(cle.first, cle.second).forEach { pid ->
            citsPour(pid, "M").forEach { c ->
                if (citsMariage.none { it.sourceId == c.sourceId && detailCitation(it) == detailCitation(c) }) citsMariage.add(c)
            }
        }
        if (dm != null || lm.isNotEmpty() || citsMariage.isNotEmpty()) {
            lignes.add("1 MARR")
            if (dm != null) lignes.add("2 DATE " + dm)
            if (hm != null) lignes.add("2 TIME " + hm)
            if (lm.isNotEmpty()) lignes.add("2 PLAC " + lm)
            lignes.addAll(lignesCitations(2, citsMariage, sourcesParId))
        }
        // v0.158 : fin d'union (divorce, annulation).
        if (uCouple != null && (uCouple.fin == "divorce" || uCouple.fin == "annulation")) {
            lignes.add(if (uCouple.fin == "divorce") "1 DIV" else "1 ANUL")
            dateGedcom(uCouple.dateFin).takeIf { uCouple.dateFin.isNotBlank() }?.let { lignes.add("2 DATE " + it) }
        }
        enfants.forEach { e -> if (parId.containsKey(e)) lignes.add("1 CHIL " + xrefIndi(e)) }
    }

    // v0.90 : enregistrements SOUR puis REPO.
    lignes.addAll(lignesEnregistrementsSources(sourcesExportees))
    // G2-02 : enregistrement SUBM reference par le HEAD.
    lignes.add("0 @SUB1@ SUBM")
    lignes.add("1 NAME Utilisateur GeneaPoche")
    lignes.add("0 TRLR")
    return lignes.joinToString("\n") + "\n"
}

// ---------------------------------------------------------------- Import GEDCOM (Heredis, etc.)

// Convertit une date GEDCOM en date lisible :
// "27 OCT 1890" -> "27/10/1890", "ABT 1890" -> "vers 1890", "1890" -> "1890".
fun dateFrancaise(s: String): String {
    val t = s.trim()
    if (t.isEmpty()) return ""
    // v0.159 : "@#DFRENCH R@ 22 GERM 2" -> "22 Germinal An II" ; "@#DJULIAN@ 5 OCT 1700"
    // -> "05/10/1700 julien" ; l'echappement seul (GREGORIAN...) est retire.
    if (t.contains("@#D")) {
        val interne = dateGedcomCalendrierVersInterne(t)
        if (interne != null && (lireRepubli(interne) != null || lireJulien(interne) != null)) return interne
        if (interne != null) return dateFrancaise(interne)
    }
    val moisAnglais = mapOf(
        "JAN" to 1, "FEB" to 2, "MAR" to 3, "APR" to 4, "MAY" to 5, "JUN" to 6,
        "JUL" to 7, "AUG" to 8, "SEP" to 9, "OCT" to 10, "NOV" to 11, "DEC" to 12
    )
    // v0.128 : un QUALIFICATIF (ABT, EST, CAL, BEF, AFT, BET...) devant une date
    // complete ne doit pas disparaitre : "ABT 12 MAR 1850" donnait la date EXACTE
    // 12/03/1850. Le format interne ne porte le qualificatif qu'avec une annee :
    // on garde donc le qualificatif et l'annee ("vers 1850").
    val annees = RX40.findAll(t).map { it.value }.toList()
    if (annees.isNotEmpty()) {
        val q = RXE_QUALIF
            .find(t)?.groupValues?.get(1)?.uppercase()
        when (q) {
            "ABT", "ABOUT", "EST", "CAL" -> return "vers " + annees[0]
            "BEF", "BEFORE" -> return "avant " + annees[0]
            "AFT", "AFTER" -> return "apr\u00E8s " + annees[0]
            "BET", "BETWEEN" -> if (annees.size >= 2) return "entre " + annees[0] + " et " + annees[1]
        }
    }
    RX9.find(t.uppercase())?.let { m ->
        val mois = moisAnglais[m.groupValues[2]]
        // v0.71 : ZERO D'OFFICE aussi a l'import : "5 OCT 1890" doit revenir
        // en "05/10/1890" (jj/mm/aaaa), sinon le probleme reviendrait apres
        // chaque export/reimport.
        if (mois != null) return m.groupValues[1].padStart(2, '0') + "/" + mois.toString().padStart(2, '0') + "/" + m.groupValues[3]
    }
    RXE_6.find(t)?.let { m ->
        return "vers " + m.groupValues[1]
    }
    RXE_7.find(t)?.let { m ->
        return "avant " + m.groupValues[1]
    }
    RXE_8.find(t)?.let { m ->
        return "apr\u00e8s " + m.groupValues[1]
    }
    RXE_9.find(t)?.let { m ->
        return "entre " + m.groupValues[1] + " et " + m.groupValues[2]
    }
    RX28.find(t)?.let { m ->
        return m.groupValues[1]
    }
    RX8.find(t)?.let { m ->
        return m.groupValues[1]
    }
    return t
}

// v0.215 : numero d'un departement designe par son NOM EXACT (« Finistere », « Paris »), sans recherche dans un texte.
fun numeroParNomExact(nom: String): Int? {
    val t = sansAccents(nom.trim()).lowercase()
    if (t.isEmpty()) return null
    return NomsDepartements.entries.firstOrNull { sansAccents(it.value).lowercase() == t }?.key
}

// Reponse utilisateur : un PLAC exporte par GeneaPoche ("Roubaix, 59, Nord")
// doit se REIMPORTER en commune + numero de departement separes, pas en
// un seul bloc avec une virgule et un mauvais departement.
fun couperLieu(plac: String): Pair<String, String> {
    // v0.90 : un PLAC importe se termine souvent par "France" : ce
    // segment est retire (le pays n'est pas stocke dans la base). Si un
    // code INSEE est present, le lieu interne garde le format
    // "Commune, code, nom de departement" et le numero de departement
    // est deduit du code ("17010" -> "17", "2A004" -> "2A").
    // v0.218 : lieu POSITIONNEL de Heredis (et de GeneaPoche) : Ville, Code, Departement, Region, Pays, Subdivision.
    val brut = plac.split(",").map { it.trim() }
    if (brut.size == 6 && brut[0].isNotEmpty() && (brut[4].isEmpty() || brut[4].equals("France", ignoreCase = true)) &&
        (brut[1].isEmpty() || RX16.matches(brut[1]) || RX17.matches(brut[1]))
    ) {
        var ville = brut[0]
        val sub = brut[5].split(" - ").map { it.trim() }.filter { it.isNotEmpty() }.toMutableList()
        val arr = sub.lastOrNull()?.takeIf { Regex("^\\d{1,2}(er|e)$", RegexOption.IGNORE_CASE).matches(it) }
        if (arr != null) { ville = ville + " " + arr; sub.removeAt(sub.size - 1) }
        val n = if (brut[1].isNotEmpty()) brut[1].take(2) else (numeroParNomExact(brut[2])?.let { normaliserDept(it.toString()) } ?: "")
        val nomD = brut[2].ifEmpty { if (n.isNotEmpty()) BaseCommunes.nomDept(n) else "" }
        val lieu = (if (brut[1].isEmpty()) sub + ville else sub + ville + brut[1] + nomD).filter { it.isNotEmpty() }.joinToString(", ")
        return lieu to n
    }
    var parties = plac.split(",").map { it.trim() }.filter { it.isNotEmpty() }
    if (parties.isNotEmpty() && parties.last().equals("France", ignoreCase = true)) {
        parties = parties.dropLast(1)
    }
    val i = parties.indexOfFirst { RX16.matches(it) || RX17.matches(it) }
    if (i >= 0) {
        val deptNum = parties[i].take(2)
        val nomDept = parties.drop(i + 1).firstOrNull() ?: BaseCommunes.nomDept(deptNum)
        val lieu = (parties.take(i) + parties[i] + nomDept).filter { it.isNotEmpty() }.joinToString(", ")
        return lieu to deptNum
    }
    if (parties.size >= 2 && parties[1].toIntOrNull() != null) {
        return parties[0] to parties[1]
    }
    // v0.128 : "Roubaix, Nord, France" (sans code postal) : le departement est
    // reconnu par son NOM dans les segments suivants ; la commune reste seule.
    if (parties.size >= 2) {
        // v0.215 : « Ferme du Bois, Plouguerneau, Finistere » : tout ce qui precede le NOM du departement reste le lieu.
        val n = numeroParNomExact(parties.last())
        if (n != null) return parties.dropLast(1).joinToString(", ") to normaliserDept(n.toString())
        val n2 = numeroDepartement(parties.drop(1).joinToString(", "))
        if (n2 != null) return parties[0] to normaliserDept(n2.toString())
    }
    return plac.trim() to ""
}

// v0.131 : evenements de FAMILLE d'un GEDCOM externe (ranges sous FAM, pas sous
// INDI), conserves comme evenements libres des deux conjoints.
val EVENEMENTS_FAMILLE_GEDCOM: Map<String, String> = mapOf(
    "DIV" to "Divorce", "ANUL" to "Annulation de mariage", "ENGA" to "Fian\u00E7ailles",
    "MARB" to "Bans de mariage", "MARC" to "Contrat de mariage", "MARL" to "Licence de mariage",
    "MARS" to "Contrat de mariage", "DIVF" to "D\u00E9p\u00F4t de divorce"
)

// v0.130 : evenements datables courants d'un fichier GEDCOM externe, conserves
// comme evenements libres (chronologie) au lieu d'etre ignores.
val EVENEMENTS_GEDCOM_LIBRES: Map<String, String> = mapOf(
    "RESI" to "R\u00E9sidence", "CENS" to "Recensement", "EMIG" to "\u00C9migration",
    "IMMI" to "Immigration", "NATU" to "Naturalisation", "GRAD" to "Dipl\u00F4me",
    "EDUC" to "\u00C9tudes", "RETI" to "Retraite", "PROB" to "Homologation de testament",
    "WILL" to "Testament", "CONF" to "Confirmation", "FCOM" to "Premi\u00E8re communion",
    "ORDN" to "Ordination", "ADOP" to "Adoption", "BLES" to "B\u00E9n\u00E9diction",
    "CREM" to "Cr\u00E9mation"
)

// Parseur d'un fichier GEDCOM 5.5.1 (Heredis, Geneatique...) :
// personnes (INDI), familles (FAM), dates N/BAPM/M/D/BURI, heures TIME, conjoints multiples.
// Aucun plafond de personnes depuis la G1-10 (decision de l auteur).
// G2-04 : resultat d import avec rapport de ce qui a ete ignore
// (aucune donnee personnelle n y figure, seulement des noms de balises).
data class ResultatImport(
    val personnes: List<Personne>,
    val ignores: List<String>,
    // v0.90 : sources et citations lues dans le GEDCOM (pointeurs SOUR).
    val sources: List<Source> = emptyList(),
    val citations: List<Citation> = emptyList()
)

// G2-04 : detecter l encodage d un fichier GEDCOM : BOM UTF-16 LE/BE ou
// UTF-8, sinon UTF-8 STRICT, avec repli ANSI (windows-1252).
fun decoderGedcom(octets: ByteArray): String {
    if (octets.size >= 2 && octets[0] == 0xFF.toByte() && octets[1] == 0xFE.toByte()) {
        return String(octets, 2, octets.size - 2, Charsets.UTF_16LE)
    }
    if (octets.size >= 2 && octets[0] == 0xFE.toByte() && octets[1] == 0xFF.toByte()) {
        return String(octets, 2, octets.size - 2, Charsets.UTF_16BE)
    }
    val corps = if (octets.size >= 3 && octets[0] == 0xEF.toByte() && octets[1] == 0xBB.toByte() && octets[2] == 0xBF.toByte()) {
        octets.copyOfRange(3, octets.size)
    } else octets
    return try {
        val dec = Charsets.UTF_8.newDecoder()
            .onMalformedInput(java.nio.charset.CodingErrorAction.REPORT)
            .onUnmappableCharacter(java.nio.charset.CodingErrorAction.REPORT)
        dec.decode(java.nio.ByteBuffer.wrap(corps)).toString()
    } catch (e: Exception) {
        String(corps, Charsets.ISO_8859_1)
    }
}

// G2-04 : recoller les suites CONC (meme ligne) et CONT (nouvelle ligne)
// AVANT l analyse : les valeurs coupees par l exportateur sont restituees.
fun recollerConcCont(brutes: List<String>): List<String> {
    val res = mutableListOf<String>()
    var cible = -1
    brutes.forEach { ligne ->
        val m = RX42.find(ligne.trim())
        if (m == null || cible < 0) {
            res.add(ligne)
            cible = res.size - 1
            return@forEach
        }
        if (m.groupValues[2] == "CONT") {
            res[cible] = res[cible] + "\n" + m.groupValues[3]
        } else {
            res[cible] = res[cible] + m.groupValues[3]
        }
    }
    return res
}

fun importerGedcomRapporte(texte: String): ResultatImport {
    val ignoresRapport = mutableListOf<String>()
    val enregistrementsIgnores = mutableMapOf<String, Int>()
    val balisesIgnorees = mutableMapOf<String, Int>()
    fun ignorer(carte: MutableMap<String, Int>, cle: String) {
        carte[cle] = (carte[cle] ?: 0) + 1
    }
    val lignes = recollerConcCont(texte.split("\n").map { it.trimEnd('\r') })

    // v0.134 : notes partagees ("0 @N1@ NOTE texte") lues d'abord, pour que
    // les "1 NOTE @N1@" des fiches soient remplaces par leur texte.
    val notesPartagees = mutableMapOf<String, String>()
    val notesUtilisees = mutableSetOf<String>()
    lignes.forEach { l ->
        val mn = RXE_NOTE0.find(l.trim())
        if (mn != null) notesPartagees[mn.groupValues[1]] = mn.groupValues[2].replace("@@", "@")
    }
    fun texteNote(valeur: String): String {
        val v = valeur.trim()
        if (RX29.matches(v)) {
            notesUtilisees.add(v)
            return (notesPartagees[v] ?: "").trim()
        }
        return v.replace("@@", "@")
    }

    class Ind {
        var nom = ""
        var prenoms = ""
        var sexe = ""
        var occu = ""
        var rfn = ""
        // v0.89 : certification d'identit\u00E9 relue ("coche"/"croix").
        var verif = ""
        // v0.197 : etats etablis relus.
        var gpSans = false; var gpPost = false
        // v0.98 : round-trip complet - tous les champs _GP* relus.
        var gpLat = ""; var gpSit = ""; var gpDom = ""
        var gpNca = ""; var gpNcs = ""; var gpNcf = 0L; var gpCrd = ""; var gpCrf = 0L; var gpDca = ""; var gpDcs = ""; var gpDcf = 0L
        var gpMm = ""; var gpMl = ""; var gpDd = ""; var gpDl = ""
        var gpEnr = ""; var gpCed = true; var gpEtat = ""
        val gpTemoins = mutableMapOf<String, String>()
        val gpSignataires = mutableMapOf<String, String>()
        var gpBlo = ""
        val gpGn = mutableListOf<LienGeneanet>()
        var gpNdd = ""; var gpNth = ""; var gpBlg = ""
        var gpCon = ""; var gpDsp = ""
        var gpDdd = ""; var gpDth = ""; var gpDnr = ""; var gpDnp = ""; var gpDdm = ""; var gpDna = ""; var gpDnl = ""
        var gpCer = ""; var gpCim = ""; var gpCoc = ""; var gpMin = ""
        val notes = mutableListOf<String>()
        var nD = ""; var nH = ""; var nL = ""; var nDpt = ""
        var bD = ""; var bH = ""; var bL = ""; var bDpt = ""
        var mD = ""; var mH = ""; var mL = ""; var mDpt = ""
        var dD = ""; var dH = ""; var dL = ""; var dDpt = ""
        var sD = ""; var sH = ""; var sL = ""; var sDpt = ""
        // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements libres (EVEN + TYPE/DATE/TIME/PLAC).
        val evLibres = mutableListOf<EvenementLibre>()
        val fams = mutableListOf<String>()
        var famc = ""
    }
    class Fam {
        var husb = ""
        var wife = ""
        val chil = mutableListOf<String>()
        var marrD = ""
        var marrL = ""
        var marrDept = ""
        // v0.131 : evenements de la FAMILLE (divorce, fiancailles...), donnes aux deux conjoints.
        val evts = mutableListOf<EvenementLibre>()
    }

    val indivs = LinkedHashMap<String, Ind>()
    val famsMap = LinkedHashMap<String, Fam>()
    var indCourant: Ind? = null
    var famCourante: Fam? = null
    var blocActuel = "" // tag de niveau 1 en cours ("BIRT", "DEAT"...)
    var dateTampon = ""

    lignes.forEach { ligne ->
        val m = RXE_LIGNE.find(ligne) ?: return@forEach
        val niveau = m.groupValues[1].toIntOrNull() ?: return@forEach
        val contenu = m.groupValues[2].trim()
        if (niveau == 0) {
            blocActuel = ""
            if (RX30.containsMatchIn(contenu)) {
                val xref = RX43.find(contenu)?.groupValues?.get(1) ?: return@forEach
                val ind = Ind()
                // v0.253 : un identifiant @I..@ repete dans le fichier ne doit PAS ecraser la premiere fiche (perte de donnees) :
                // la seconde est conservee sous une cle distincte (les liens de famille visent la premiere).
                var cleInd = xref
                var rang = 2
                while (indivs.containsKey(cleInd)) { cleInd = xref + "#" + rang; rang += 1 }
                indivs[cleInd] = ind
                indCourant = ind
                famCourante = null
            } else if (RX31.containsMatchIn(contenu)) {
                val xref = RX43.find(contenu)?.groupValues?.get(1) ?: return@forEach
                val fam = Fam()
                famsMap[xref] = fam
                famCourante = fam
                indCourant = null
            } else {
                indCourant = null
                famCourante = null
                // G2-04 : comptage des enregistrements non importes (SOUR,
                // NOTE, REPO...) pour le rapport, sans perte silencieuse.
                val balise = RX44.find(contenu)?.groupValues?.get(2) ?: "?"
                if (balise != "HEAD" && balise != "TRLR" && balise != "SOUR" && balise != "REPO" && balise != "NOTE") ignorer(enregistrementsIgnores, balise)
            }
            return@forEach
        }
        val ind = indCourant
        val fam = famCourante
        if (niveau == 1) {
            blocActuel = contenu.split(" ").firstOrNull() ?: ""
            dateTampon = ""
            if (ind != null) {
                when (blocActuel) {
                    // v0.128 : le PREMIER NAME est le nom principal (GEDCOM 5.5.1) ; les
                    // suivants (nom d'epouse, surnom, alias) ne l'ecrasent plus : une
                    // femme redevenait "MARTIN" au lieu de son nom de naissance "DUPONT".
                    "NAME" -> if (ind.nom.isEmpty() && ind.prenoms.isEmpty()) {
                        val valeur = contenu.removePrefix("NAME").trim()
                        val nomFamille = RX45.find(valeur)?.groupValues?.get(1) ?: ""
                        val reste = valeur.replace(RX10, " ").trim()
                        ind.nom = nomFamille.trim()
                        ind.prenoms = reste.trim()
                    }
                    "SEX" -> ind.sexe = contenu.removePrefix("SEX").trim()
                    "OCCU" -> ind.occu = contenu.removePrefix("OCCU").trim()
                    "FAMS" -> ind.fams.add(contenu.removePrefix("FAMS").trim())
                    "FAMC" -> ind.famc = contenu.removePrefix("FAMC").trim()
                    // G2-02 : GeneaPoche exporte "RFN Sosa 12" ; le numero
                    // Sosa (ou d'Aboville) est desormais RELU a l'import.
                    "RFN" -> {
                        val numR = RX46.find(contenu.removePrefix("RFN"))?.value
                        if (numR != null) ind.rfn = numR
                    }
                    // v0.89 : certification d'identit\u00E9 (export GeneaPoche).
                    "_GPVERIF" -> ind.verif = contenu.removePrefix("_GPVERIF").trim()
                    "_GPSANS" -> ind.gpSans = true
                    "_GPPOST" -> ind.gpPost = true
                    // v0.196 : blocs Geneanet (une ligne par entree).
                    "_GPGN" -> LienGeneanet.depuisGedcom(contenu.removePrefix("_GPGN").trim().replace("@@", "@"))?.let { ind.gpGn.add(it) }
                    // v0.98 : round-trip complet des champs GeneaPoche.
                    "_GPLAT" -> ind.gpLat = contenu.removePrefix("_GPLAT").trim()
                    "_GPSIT" -> ind.gpSit = contenu.removePrefix("_GPSIT").trim()
                    "_GPDOM" -> ind.gpDom = contenu.removePrefix("_GPDOM").trim()
                    "_GPNCA" -> ind.gpNca = contenu.removePrefix("_GPNCA").trim()
                    "_GPNCS" -> ind.gpNcs = contenu.removePrefix("_GPNCS").trim()
                    "_GPNCF" -> ind.gpNcf = contenu.removePrefix("_GPNCF").trim().toLongOrNull() ?: 0L
                    "_GPCRD" -> ind.gpCrd = contenu.removePrefix("_GPCRD").trim()
                    "_GPDCA" -> ind.gpDca = contenu.removePrefix("_GPDCA").trim()
                    "_GPDCS" -> ind.gpDcs = contenu.removePrefix("_GPDCS").trim()
                    "_GPDCF" -> ind.gpDcf = contenu.removePrefix("_GPDCF").trim().toLongOrNull() ?: 0L
                    "_GPCRF" -> ind.gpCrf = contenu.removePrefix("_GPCRF").trim().toLongOrNull() ?: 0L
                    "_GPMM" -> ind.gpMm = contenu.removePrefix("_GPMM").trim()
                    "_GPML" -> ind.gpMl = contenu.removePrefix("_GPML").trim()
                    "_GPDD" -> ind.gpDd = contenu.removePrefix("_GPDD").trim()
                    "_GPDL" -> ind.gpDl = contenu.removePrefix("_GPDL").trim()
                    "_GPENR" -> ind.gpEnr = contenu.removePrefix("_GPENR").trim()
                    "_GPCED" -> ind.gpCed = contenu.removePrefix("_GPCED").trim() != "non"
                    "_GPETAT" -> ind.gpEtat = contenu.removePrefix("_GPETAT").trim()
                    "_GPTN" -> ind.gpTemoins["N"] = contenu.removePrefix("_GPTN").trim()
                    "_GPTB" -> ind.gpTemoins["B"] = contenu.removePrefix("_GPTB").trim()
                    "_GPTM" -> ind.gpTemoins["M"] = contenu.removePrefix("_GPTM").trim()
                    "_GPTD" -> ind.gpTemoins["D"] = contenu.removePrefix("_GPTD").trim()
                    "_GPTS" -> ind.gpTemoins["S"] = contenu.removePrefix("_GPTS").trim()
                    "_GPSN" -> ind.gpSignataires["N"] = contenu.removePrefix("_GPSN").trim()
                    "_GPSB" -> ind.gpSignataires["B"] = contenu.removePrefix("_GPSB").trim()
                    "_GPSM" -> ind.gpSignataires["M"] = contenu.removePrefix("_GPSM").trim()
                    "_GPSD" -> ind.gpSignataires["D"] = contenu.removePrefix("_GPSD").trim()
                    "_GPSS" -> ind.gpSignataires["S"] = contenu.removePrefix("_GPSS").trim()
                    "_GPBLO" -> ind.gpBlo = contenu.removePrefix("_GPBLO").trim()
                    "_GPNDD" -> ind.gpNdd = contenu.removePrefix("_GPNDD").trim()
                    "_GPNTH" -> ind.gpNth = contenu.removePrefix("_GPNTH").trim()
                    "_GPBLG" -> ind.gpBlg = contenu.removePrefix("_GPBLG").trim()
                    "_GPCON" -> ind.gpCon = contenu.removePrefix("_GPCON").trim()
                    "_GPDSP" -> ind.gpDsp = contenu.removePrefix("_GPDSP").trim()
                    "_GPDDD" -> ind.gpDdd = contenu.removePrefix("_GPDDD").trim()
                    "_GPDTH" -> ind.gpDth = contenu.removePrefix("_GPDTH").trim()
                    "_GPDNR" -> ind.gpDnr = contenu.removePrefix("_GPDNR").trim()
                    "_GPDNP" -> ind.gpDnp = contenu.removePrefix("_GPDNP").trim()
                    "_GPDDM" -> ind.gpDdm = contenu.removePrefix("_GPDDM").trim()
                    "_GPDNA" -> ind.gpDna = contenu.removePrefix("_GPDNA").trim()
                    "_GPDNL" -> ind.gpDnl = contenu.removePrefix("_GPDNL").trim()
                    "_GPCER" -> ind.gpCer = contenu.removePrefix("_GPCER").trim()
                    "_GPCIM" -> ind.gpCim = contenu.removePrefix("_GPCIM").trim()
                    "_GPCOC" -> ind.gpCoc = contenu.removePrefix("_GPCOC").trim()
                    "_GPMIN" -> ind.gpMin = contenu.removePrefix("_GPMIN").trim()
                    "NOTE" -> texteNote(contenu.removePrefix("NOTE")).let { if (it.isNotEmpty()) ind.notes.add(it) }
                    // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nement libre (intitul\u00E9 en 2 TYPE).
                    "EVEN" -> ind.evLibres.add(EvenementLibre())
                    in EVENEMENTS_GEDCOM_LIBRES.keys ->
                        ind.evLibres.add(EvenementLibre(intitule = EVENEMENTS_GEDCOM_LIBRES.getValue(blocActuel)))
                    else -> if (blocActuel !in listOf("BIRT", "BAPM", "CHR", "BAPT", "MARR", "DEAT", "BURI", "BUR", "SOUR")) {
                        ignorer(balisesIgnorees, blocActuel)
                    }
                }
            } else if (fam != null) {
                when (blocActuel) {
                    "HUSB" -> fam.husb = contenu.removePrefix("HUSB").trim()
                    "WIFE" -> fam.wife = contenu.removePrefix("WIFE").trim()
                    "CHIL" -> fam.chil.add(contenu.removePrefix("CHIL").trim())
                    "SOUR" -> {}
                    in EVENEMENTS_FAMILLE_GEDCOM.keys ->
                        fam.evts.add(EvenementLibre(intitule = EVENEMENTS_FAMILLE_GEDCOM.getValue(blocActuel)))
                    else -> ignorer(balisesIgnorees, blocActuel)
                }
            }
        } else if (niveau == 2) {
            val tag = contenu.split(" ").firstOrNull() ?: ""
            val valeur = contenu.removePrefix(tag).trim()
            if (ind != null && tag == "NOTE" && blocActuel != "NOTE") {
                // v0.134 : note rattachee a un evenement : gardee avec son libelle.
                val t = texteNote(valeur)
                val lib = when (blocActuel) {
                    "BIRT" -> "Naissance"
                    "BAPM", "CHR", "BAPT" -> "Bapt\u00EAme"
                    "MARR" -> "Mariage"
                    "DEAT" -> "D\u00E9c\u00E8s"
                    "BURI", "BUR" -> "S\u00E9pulture"
                    "EVEN" -> ind.evLibres.lastOrNull()?.intitule?.ifEmpty { "\u00C9v\u00E9nement" } ?: "\u00C9v\u00E9nement"
                    else -> EVENEMENTS_GEDCOM_LIBRES[blocActuel] ?: blocActuel
                }
                if (t.isNotEmpty()) ind.notes.add(lib + " : " + t)
            } else if (ind != null) {
                when (blocActuel) {
                    "BIRT" -> when (tag) {
                        "DATE" -> ind.nD = dateFrancaise(valeur)
                        "TIME" -> ind.nH = valeur
                        "PLAC" -> { val cd = couperLieu(valeur); ind.nL = cd.first; ind.nDpt = cd.second }
                    }
                    "BAPM", "CHR", "BAPT" -> when (tag) {
                        "DATE" -> ind.bD = dateFrancaise(valeur)
                        "TIME" -> ind.bH = valeur
                        "PLAC" -> { val cd = couperLieu(valeur); ind.bL = cd.first; ind.bDpt = cd.second }
                    }
                    "MARR" -> when (tag) {
                        "DATE" -> ind.mD = dateFrancaise(valeur)
                        "TIME" -> ind.mH = valeur
                        "PLAC" -> { val cd = couperLieu(valeur); ind.mL = cd.first; ind.mDpt = cd.second }
                    }
                    "DEAT" -> when (tag) {
                        "DATE" -> ind.dD = dateFrancaise(valeur)
                        "TIME" -> ind.dH = valeur
                        "PLAC" -> { val cd = couperLieu(valeur); ind.dL = cd.first; ind.dDpt = cd.second }
                    }
                    "BURI", "BUR" -> when (tag) {
                        "DATE" -> ind.sD = dateFrancaise(valeur)
                        "TIME" -> ind.sH = valeur
                        "PLAC" -> { val cd = couperLieu(valeur); ind.sL = cd.first; ind.sDpt = cd.second }
                    }
                    // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nement libre de la chronologie.
                    "EVEN", in EVENEMENTS_GEDCOM_LIBRES.keys -> {
                        val dernier = ind.evLibres.lastOrNull()
                        if (dernier != null) when (tag) {
                            // EVEN : TYPE = intitule ; autres balises : TYPE precise le libelle ("Residence (Caserne)")
                            "TYPE" -> dernier.intitule = if (blocActuel == "EVEN") valeur.replace("@@", "@")
                                else dernier.intitule + " (" + valeur.replace("@@", "@") + ")"
                            "DATE" -> dernier.date = dateFrancaise(valeur)
                            "TIME" -> dernier.heure = valeur
                            "PLAC" -> { val cd = couperLieu(valeur); dernier.lieu = cd.first; dernier.dept = cd.second }
                        }
                    }
                }
            } else if (fam != null && blocActuel == "MARR") {
                when (tag) {
                    "DATE" -> fam.marrD = dateFrancaise(valeur)
                    "PLAC" -> { val cd = couperLieu(valeur); fam.marrL = cd.first; fam.marrDept = cd.second }
                }
            } else if (fam != null && blocActuel in EVENEMENTS_FAMILLE_GEDCOM.keys) {
                val dernier = fam.evts.lastOrNull()
                if (dernier != null) when (tag) {
                    "DATE" -> dernier.date = dateFrancaise(valeur)
                    "TIME" -> dernier.heure = valeur
                    "PLAC" -> { val cd = couperLieu(valeur); dernier.lieu = cd.first; dernier.dept = cd.second }
                }
            }
        }
    }

    // Attribution des identifiants
    val ids = mutableMapOf<String, Long>()
    var prochain = 1L
    indivs.keys.forEach { x -> ids[x] = prochain; prochain += 1L }

    val personnes = mutableListOf<Personne>()
    indivs.forEach { (x, ind) ->
        val pc = Personne(
                id = ids[x] ?: 0L,
                nom = ind.nom,
                prenoms = ind.prenoms,
                sexe = ind.sexe,
                profession = ind.occu,
                sosa = ind.rfn,
                identiteVerifiee = if (ind.verif == "coche" || ind.verif == "croix") ind.verif else "auto",
                sansAlliance = ind.gpSans, sansPosterite = ind.gpPost,
                notesLibres = ind.notes.joinToString("\n\n"),
                dateNaissance = ind.nD, heureNaissance = ind.nH, lieuNaissance = ind.nL, deptNaissance = ind.nDpt,
                dateBapteme = ind.bD, heureBapteme = ind.bH, lieuBapteme = ind.bL, deptBapteme = ind.bDpt,
                dateMariage = ind.mD, heureMariage = ind.mH, lieuMariage = ind.mL, deptMariage = ind.mDpt,
                dateDeces = ind.dD, heureDeces = ind.dH, lieuDeces = ind.dL, deptDeces = ind.dDpt,
                dateSepulture = ind.sD, heureSepulture = ind.sH, lieuSepulture = ind.sL, deptSepulture = ind.sDpt,
                // v0.98 : round-trip complet (tags _GP* relus).
                lateral = ind.gpLat,
                situation = ind.gpSit.replace("@@", "@"),
                domicile = ind.gpDom.replace("@@", "@"),
                geneanet = ind.gpGn,
                naissanceCalculee = ind.gpNca.replace("@@", "@"),
                naissanceCalculeeSource = ind.gpNcs.replace("@@", "@"),
                creeDepuis = ind.gpCrd.replace("@@", "@"),
                mentionMDate = ind.gpMm.replace("@@", "@"),
                mentionMLieu = ind.gpMl.replace("@@", "@"),
                mentionDDate = ind.gpDd.replace("@@", "@"),
                mentionDLieu = ind.gpDl.replace("@@", "@"),
                declNDate = ind.gpNdd.replace("@@", "@"),
                declNHeure = ind.gpNth.replace("@@", "@"),
                bLegitime = ind.gpBlg.replace("@@", "@"),
                contratMariage = ind.gpCon.replace("@@", "@"),
                dispenses = ind.gpDsp.replace("@@", "@"),
                declDDate = ind.gpDdd.replace("@@", "@"),
                declDHeure = ind.gpDth.replace("@@", "@"),
                declarantNom = ind.gpDnr.replace("@@", "@"),
                declarantProfession = ind.gpDnp.replace("@@", "@"),
                declarantDomicile = ind.gpDdm.replace("@@", "@"),
                declarantAge = ind.gpDna.replace("@@", "@"),
                declarantRelation = ind.gpDnl.replace("@@", "@"),
                ceremonieSDate = ind.gpCer.replace("@@", "@"),
                cimetiere = ind.gpCim.replace("@@", "@"),
                concession = ind.gpCoc.replace("@@", "@"),
                ministreCulte = ind.gpMin.replace("@@", "@"),
                blocsOuverts = mutableListOf<String>().also { l ->
                    ind.gpBlo.split(",").forEach { s -> if (s.isNotBlank()) l.add(s.trim()) }
                },
                // G\u00E9n\u00E9aPoche 3 : \u00E9v\u00E9nements libres relus (ids s\u00E9quentiels).
                evenementsLibres = mutableListOf<EvenementLibre>().also { l ->
                    ind.evLibres.forEachIndexed { i, ev -> l.add(ev.copy(id = (i + 1).toLong())) }
                }
            )
        pc.conjointEnVieDeces = ind.gpCed
        personnes.add(pc)
    }

    fun idDe(x: String): Long = ids[x] ?: 0L
    // v0.222 : index des fiches importees (avant, une recherche lineaire par lien : O(n au carre)).
    val personneParIdImport = personnes.associateBy { it.id }

    // v0.98 : remappage des ids GeneaPoche exportes (@I<ancien>@ -> nouvel id)
    // pour les temoins et signataires ; lecture des etats et des coches.
    val anciensIds = mutableMapOf<Long, Long>()
    indivs.forEach { (x, _) ->
        val m = RX47.find(x)
        val n = ids[x]
        if (m != null && n != null) anciensIds[m.groupValues[1].toLong()] = n
    }
    fun idsRelus(txt: String, garderZero: Boolean): List<Long> =
        txt.split(",").mapNotNull { it.trim().toLongOrNull() }.mapNotNull { v ->
            if (v == 0L && garderZero) 0L else anciensIds[v]
        }.distinct()
    indivs.forEach { (x, ind) ->
        val pid = ids[x] ?: return@forEach
        val pc = personneParIdImport[pid] ?: return@forEach
        // v0.151 : fiches liees du bloc Observations (ids remappes).
        pc.naissanceCalculeeFiche = anciensIds[ind.gpNcf] ?: 0L
        pc.creeDepuisFiche = anciensIds[ind.gpCrf] ?: 0L
        pc.decesCalcule = ind.gpDca.replace("@@", "@")
        pc.decesCalculeSource = ind.gpDcs.replace("@@", "@")
        pc.decesCalculeFiche = anciensIds[ind.gpDcf] ?: 0L
        // v0.177 : la note de synthese (pour Heredis) ne revient pas dans les notes de la fiche.
        pc.notesLibres = nettoyerNotes(pc.notesLibres, aDonneesSynthese(pc))
        ind.gpTemoins.forEach { (t, v) ->
            val liste = pc.temoinsDe(t)
            liste.clear()
            idsRelus(v, false).forEach { if (!liste.contains(it)) liste.add(it) }
        }
        ind.gpSignataires.forEach { (t, v) ->
            val liste = pc.signatairesDe(t)
            liste.clear()
            idsRelus(v, true).forEach { if (!liste.contains(it)) liste.add(it) }
        }
        if (ind.gpEtat.isNotEmpty()) ind.gpEtat.split(",").forEach { e ->
            val morceaux = e.split(":")
            if (morceaux.size == 2) when (morceaux[0].trim()) {
                "I" -> pc.etatIdentite = morceaux[1].trim()
                "N" -> pc.etatNaissance = morceaux[1].trim()
                "B" -> pc.etatBapteme = morceaux[1].trim()
                "M" -> pc.etatMariage = morceaux[1].trim()
                "D" -> pc.etatDeces = morceaux[1].trim()
                "S" -> pc.etatSepulture = morceaux[1].trim()
            }
        }
        if (ind.gpEnr.isNotEmpty()) {
            "NBMSD".forEach { t -> pc.definirEnregistre(t.toString(), ind.gpEnr.contains(t)) }
        }
    }

    // Liens de famille
    famsMap.values.forEach { fam ->
        val h = idDe(fam.husb)
        val w = idDe(fam.wife)
        val ph = personneParIdImport[h]
        val pw = personneParIdImport[w]
        if (ph != null && pw != null) {
            if (ph.conjoint == 0L) ph.conjoint = w else if (!ph.conjointsSupp.contains(w) && ph.conjoint != w) ph.conjointsSupp.add(w)
            if (pw.conjoint == 0L) pw.conjoint = h else if (!pw.conjointsSupp.contains(h) && pw.conjoint != h) pw.conjointsSupp.add(h)
            // v0.158 : le mariage de la famille va dans les champs historiques si ce conjoint est le
            // principal de la personne, sinon dans son union (remariages conserves, plus d'evenement libre).
            fun libelle(autre: Personne) = (autre.prenoms + " " + autre.nom).trim()
            fun ajouter(pp: Personne, autre: Personne, ev: EvenementLibre) {
                val prochainId = (pp.evenementsLibres.maxOfOrNull { it.id } ?: 0L) + 1L
                val avec = libelle(autre)
                pp.evenementsLibres.add(ev.copy(id = prochainId, intitule = if (avec.isEmpty()) ev.intitule else ev.intitule + " (avec " + avec + ")"))
            }
            fun rangerMariage(x: Personne, y: Personne) {
                if (fam.marrD.isEmpty() && fam.marrL.isEmpty()) return
                if (x.conjoint == y.id) {
                    if (x.dateMariage.isEmpty() && fam.marrD.isNotEmpty()) x.dateMariage = fam.marrD
                    if (x.lieuMariage.isEmpty() && fam.marrL.isNotEmpty()) x.lieuMariage = fam.marrL
                    if (x.deptMariage.isEmpty() && fam.marrDept.isNotEmpty()) x.deptMariage = fam.marrDept
                } else {
                    val u = x.infoUnion(y.id, true)!!
                    if (u.date.isEmpty()) u.date = fam.marrD
                    if (u.lieu.isEmpty()) u.lieu = fam.marrL
                    if (u.dept.isEmpty()) u.dept = fam.marrDept
                }
            }
            rangerMariage(ph, pw)
            rangerMariage(pw, ph)
            fam.evts.forEach { ev ->
                if (ev.intitule == "Divorce" || ev.intitule == "Annulation de mariage") {
                    val fin = if (ev.intitule == "Divorce") "divorce" else "annulation"
                    ph.infoUnion(pw.id, true)!!.also { it.fin = fin; it.dateFin = ev.date }
                    pw.infoUnion(ph.id, true)!!.also { it.fin = fin; it.dateFin = ev.date }
                } else {
                    ajouter(ph, pw, ev)
                    ajouter(pw, ph, ev)
                }
            }
        }
        fam.chil.forEach { xc ->
            val c = idDe(xc)
            val pc = personneParIdImport[c] ?: return@forEach
            if (ph != null && pc.pere == 0L) pc.pere = ph.id
            if (pw != null && pc.mere == 0L) pc.mere = pw.id
            if (ph != null && !ph.enfants.contains(pc.id)) ph.enfants.add(pc.id)
            if (pw != null && !pw.enfants.contains(pc.id)) pw.enfants.add(pc.id)
        }
    }

    // G2-04 : rapport de ce qui a ete ignore (noms de balises seulement).
    // v0.134 : notes partagees non rattachees a une fiche : signalees comme avant.
    notesPartagees.keys.filter { it !in notesUtilisees }.forEach { ignorer(enregistrementsIgnores, "NOTE") }
    enregistrementsIgnores.forEach { (balise, n) ->
        ignoresRapport.add(n.toString() + " enregistrement(s) " + balise + " non import\u00E9(s)")
    }
    balisesIgnorees.forEach { (balise, n) ->
        ignoresRapport.add(n.toString() + " balise(s) " + balise + " non import\u00E9e(s)")
    }
    val lus = lireSourcesGedcom(lignes, ids)
    return ResultatImport(personnes, ignoresRapport, lus.sources, lus.citations)
}

fun importerGedcom(texte: String): List<Personne> = importerGedcomRapporte(texte).personnes









// v0.162 : expressions compilees UNE SEULE FOIS (avant : recompilees a chaque date lue ou ecrite,
// soit des dizaines de milliers de compilations a l'import d'un gros fichier).
private val RXE_1 = Regex("^(vers|avant|apr\\u00E8s|apres)\\s+.*?(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_2 = Regex("vers\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_3 = Regex("avant\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_4 = Regex("apr\\u00E8s\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_5 = Regex("(\\d{1,2})\\s*(janvier|fevrier|f\\u00E9vrier|mars|avril|mai|juin|juillet|aout|ao\\u00FBt|septembre|octobre|novembre|decembre|d\\u00E9cembre)\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_6 = Regex("ABT\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_7 = Regex("BEF\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_8 = Regex("AFT\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_9 = Regex("BET\\s+(\\d{4})\\s+AND\\s+(\\d{4})", RegexOption.IGNORE_CASE)
private val RXE_QUALIF = Regex("^(ABT|ABOUT|EST|CAL|BEF|BEFORE|AFT|AFTER|BET|BETWEEN)\\b", RegexOption.IGNORE_CASE)
private val RXE_NOTE0 = Regex("^0\\s+(@[^@]+@)\\s+NOTE(?:\\s(.*))?$", RegexOption.DOT_MATCHES_ALL)
private val RXE_LIGNE = Regex("^(\\d+)\\s+(.*)$", RegexOption.DOT_MATCHES_ALL)
