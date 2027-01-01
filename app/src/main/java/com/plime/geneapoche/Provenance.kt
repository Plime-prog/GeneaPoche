package com.plime.geneapoche

// v0.210 : PROVENANCE de chaque information de la fiche (onglet « Recherches »).
// Regle du proprietaire : rien n'est certifie sans acte ni source. Une information est donc
//  - PROUVEE des qu'un acte ou une source est cite (citation du bon evenement, ou acte « enregistre ») ;
//  - A PROUVER sinon (provisoire : deduite, recopiee, creee depuis un autre acte ou saisie sans source) ;
//  - MANQUANTE quand rien n'est renseigne.
// Logique PURE (aucune permission, aucun reseau) : aucune donnee n'est inventee, seule l'origine connue est affichee.

class Preuve(val etat: Int, val valeur: String, val origine: String) {
    companion object {
        const val PROUVE = 0
        const val A_PROUVER = 1
        const val MANQUANT = 2
    }
}

class BilanPreuves(val prouvees: Int, val aProuver: Int, val manquantes: Int)

object Provenance {
    // Cible de citation correspondant a une ligne du tableau (« » : aucune).
    fun cible(l: LigneTab): String = when {
        l.cle == "identite" -> "P"
        l.cle == "naissance" -> "N"
        l.cle == "bapteme" -> "B"
        l.cle.startsWith("mariage:") -> "M"
        l.cle == "deces" -> "D"
        l.cle == "sepulture" -> "S"
        else -> ""
    }

    fun valeurEvenement(date: String, lieu: String): String =
        listOf(date.trim(), lieu.trim()).filter { it.isNotEmpty() }.joinToString(" · ")

    private fun texteCitation(c: Citation, sources: List<Source>): String {
        val s = sourceParId(sources, c.sourceId)?.let { libelleSource(it) } ?: "source citée"
        val d = detailCitation(c)
        return if (d.isEmpty()) s else "$s, $d"
    }

    // Origine d'une information NON prouvee : ce que l'on sait reellement de sa provenance.
    fun origineNonProuvee(p: Personne, nature: String): String = when {
        nature == "N" && p.dateNaissance.isBlank() && p.naissanceCalculee.isNotBlank() ->
            "déduite" + (if (p.naissanceCalculeeSource.isNotBlank()) " : " + p.naissanceCalculeeSource.trim() else " d'après d'autres fiches")
        nature == "D" && p.dateDeces.isBlank() && p.decesCalcule.isNotBlank() ->
            "déduite" + (if (p.decesCalculeSource.isNotBlank()) " : " + p.decesCalculeSource.trim() else " d'après d'autres fiches")
        nature == "P" && p.creeDepuis.isNotBlank() -> "créée depuis : " + p.creeDepuis.trim()
        p.geneanet.any { !it.vide() } -> "saisie sans source (une recopie Geneanet figure sur la fiche : à rapprocher d'un acte)"
        else -> "saisie sans source"
    }

    private fun approximation(date: String): String =
        if (date.isNotBlank() && !dateComplete(date)) " ; date approximative ou incomplète : à corriger" else ""

    private fun evenement(
        p: Personne, nature: String, date: String, lieu: String, citees: List<Citation>, enregistre: Boolean,
        sources: List<Source>, valeurDeduite: String = ""
    ): Preuve {
        val valeur = valeurEvenement(date, lieu).ifEmpty { if (valeurDeduite.isNotEmpty()) "$valeurDeduite (déduite)" else "" }
        val approx = approximation(date)
        return when {
            citees.isNotEmpty() -> Preuve(Preuve.PROUVE, valeur, "acte cité : " + texteCitation(citees.first(), sources) + approx)
            enregistre -> Preuve(Preuve.PROUVE, valeur, "acte enregistré (conservé hors de l'application)" + approx)
            valeur.isNotEmpty() -> Preuve(Preuve.A_PROUVER, valeur, origineNonProuvee(p, nature) + approx)
            else -> Preuve(Preuve.MANQUANT, "", "aucune information")
        }
    }

    fun preuve(
        l: LigneTab, p: Personne, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>, ps: Piste? = null
    ): Preuve {
        val miennes = citationsDe(citations, p.id)
        fun pour(cible: String) = miennes.filter { it.cible == cible }
        return when {
            l.cle == "identite" -> {
                val valeur = if (p.nom.isBlank() && p.prenoms.isBlank()) "" else p.titre()
                when {
                    miennes.isNotEmpty() -> Preuve(Preuve.PROUVE, valeur, "acte cité : " + texteCitation(miennes.first(), sources))
                    p.identiteVerifiee == "coche" && valeur.isNotEmpty() -> Preuve(Preuve.PROUVE, valeur, "identit\u00E9 valid\u00E9e sur la fiche")
                    valeur.isNotEmpty() -> Preuve(Preuve.A_PROUVER, valeur, origineNonProuvee(p, "P"))
                    else -> Preuve(Preuve.MANQUANT, "", "aucune information")
                }
            }
            l.cle == "naissance" -> evenement(p, "N", p.dateNaissance, p.lieuNaissance, pour("N"), p.enregistreN, sources, p.naissanceCalculee)
            l.cle == "bapteme" -> evenement(p, "B", p.dateBapteme, p.lieuBapteme, pour("B"), p.enregistreB, sources)
            l.cle == "deces" -> evenement(p, "D", p.dateDeces, p.lieuDeces, pour("D"), p.enregistreD, sources, p.decesCalcule)
            l.cle == "sepulture" -> evenement(p, "S", p.dateSepulture, p.lieuSepulture, pour("S"), p.enregistreS, sources)
            l.cle.startsWith("mariage:") && l.conjointId != 0L && !l.ajoutee -> {
                val u = unionsDe(p, personnes).firstOrNull { it.conjoint.id == l.conjointId }
                val c = personneParId(personnes, l.conjointId)
                val citees = pour("M") + (if (c != null) citationsDe(citations, c.id).filter { it.cible == "M" } else emptyList())
                val base = evenement(p, "M", u?.date ?: p.dateMariage, u?.lieu ?: p.lieuMariage, citees, p.enregistreM || (c?.enregistreM == true), sources)
                if (base.etat == Preuve.MANQUANT && c != null) Preuve(Preuve.A_PROUVER, "Union avec " + c.titre(), "union saisie sans date ni acte") else base
            }
            l.cle.startsWith("enfant:") && l.enfantId != 0L && !l.ajoutee -> {
                val e = personneParId(personnes, l.enfantId)
                if (e == null) Preuve(Preuve.MANQUANT, "", "aucune information") else {
                    val actes = citationsDe(citations, e.id).filter { it.cible == "N" || it.cible == "B" }
                    val valeur = e.titre()
                    when {
                        actes.isNotEmpty() -> Preuve(Preuve.PROUVE, valeur, "acte de naissance ou de baptême de l'enfant cité : " + texteCitation(actes.first(), sources))
                        e.enregistreN || e.enregistreB -> Preuve(Preuve.PROUVE, valeur, "acte de l'enfant enregistré (conservé hors de l'application)")
                        else -> Preuve(Preuve.A_PROUVER, valeur, "filiation saisie sans acte de l'enfant")
                    }
                }
            }
            l.cle.startsWith("recensement:") && citationRecensement(l.annee, p, sources, citations) != null -> {
                val c = citationRecensement(l.annee, p, sources, citations)!!
                val lieu = sourceParId(sources, c.sourceId)?.commune.orEmpty().trim()
                Preuve(Preuve.PROUVE, "Recensement " + l.annee + (if (lieu.isNotEmpty()) " \u00B7 " + lieu else ""), "recensement cit\u00E9 : " + texteCitation(c, sources))
            }
            ps != null && ps.resultat == "+" -> Preuve(Preuve.A_PROUVER, "", "trouv\u00E9 par la recherche : citer la source pour le certifier")
            else -> Preuve(Preuve.MANQUANT, "", "aucune information")
        }
    }

    // v0.250 : une citation d'une source de type « recensement » dont la periode couvre l'annee de la ligne
    // (1871 et 1872 : meme recensement, reporte). Une periode « 1896-1901 » couvre 1896 a 1901.
    fun citationRecensement(annee: Int, p: Personne, sources: List<Source>, citations: List<Citation>): Citation? =
        citationsDe(citations, p.id).firstOrNull { c ->
            val so = sourceParId(sources, c.sourceId)
            if (so == null || so.type != "recensement") false else {
                val ans = RX3.findAll(so.periode).map { it.value.toInt() }.toList()
                if (ans.isEmpty()) false else {
                    val bas = ans.min(); val haut = ans.max()
                    val cibles = if (annee == 1872 || annee == 1871) listOf(1871, 1872) else listOf(annee)
                    cibles.any { it in bas..haut }
                }
            }
        }

    // Recherche de recensement DEJA sourcee : ce n'est plus une recherche mais un resultat (voir la fiche).
    fun rechercheRecensementFaite(ps: Piste, personnes: List<Personne>, sources: List<Source>, citations: List<Citation>): Boolean {
        val pref = TableauRecherches.PREFIXE + "recensement:"
        if (!ps.categorie.startsWith(pref)) return false
        val annee = ps.categorie.removePrefix(pref).toIntOrNull() ?: return false
        val p = personneParId(personnes, ps.personneId) ?: return false
        return citationRecensement(annee, p, sources, citations) != null
    }

    fun bilan(preuves: List<Preuve>): BilanPreuves = BilanPreuves(
        preuves.count { it.etat == Preuve.PROUVE }, preuves.count { it.etat == Preuve.A_PROUVER }, preuves.count { it.etat == Preuve.MANQUANT }
    )
}
