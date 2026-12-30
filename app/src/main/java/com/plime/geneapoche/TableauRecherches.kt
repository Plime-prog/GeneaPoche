package com.plime.geneapoche

// v0.200 : tableau de bord des recherches (double entree : lignes = elements a rechercher pour UNE
// personne, colonnes = comment, ou, quand, resultat...). Logique PURE, sans Android.
// Chaque ligne est portee par une Piste du journal : une recherche existante (type « A », meme
// categorie que la suggestion du journal) quand il y en a une, sinon une piste de categorie « tab:... ».
// Toute saisie modifie donc la piste : journal, fiche et tableau restent synchronises.

class LigneTab(
    val cle: String,
    val libelle: String,
    val groupe: String,          // identite, naissance, bapteme, mariage, enfant, deces, sepulture, recensement
    val type: String = "",       // N B M D S pour une recherche d'acte, sinon ""
    val ajoutee: Boolean = false,
    val conjointId: Long = 0L,
    val enfantId: Long = 0L,
    val annee: Int = 0
)

// Valeurs affichees / editees d'une ligne.
data class ValeursLigne(
    val methode: String,
    val commune: String,
    val registre: String,
    val debut: String,
    val fin: String,
    val lien: String,
    val consultation: Long,
    val resultat: String,
    val statut: String,
    val priorite: Int,
    val note: String,
    val propose: Boolean       // vrai : rien n'est encore enregistre pour cette ligne (valeurs deduites)
)

object TableauRecherches {
    const val PREFIXE = "tab:"

    fun categorie(cle: String): String = PREFIXE + cle

    // Annees de recensement nominatif en France (tous les 5 ans de 1836 a 1936 ; 1871 reporte a 1872 ; pas de 1916).
    fun anneesRecensement(debutVie: Int, finVie: Int): List<Int> =
        (maxOf(debutVie, 1836)..minOf(finVie, 1936)).filter { it >= 1836 && (it - 1836) % 5 == 0 && it != 1916 }
            .map { if (it == 1871) 1872 else it }

    fun estMineur(p: Personne, anneeCourante: Int): Boolean {
        val an = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee }) ?: return false
        val ad = anneeDe(p.dateDeces)
        return if (ad != null) ad - an < 18 else anneeCourante - an < 18
    }

    // Moins de 100 ans, sans deces connu : pas de ligne Deces / Sepulture.
    // v0.201 : pas de « + Mariage » ni « + Enfant » avant 15 ans.
    fun moinsDe15(p: Personne, anneeCourante: Int): Boolean {
        val an = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee }) ?: return false
        val ad = anneeDe(p.dateDeces)
        return (ad ?: anneeCourante) - an < 15
    }

    fun estContemporain(p: Personne, anneeCourante: Int): Boolean {
        if (anneeDe(p.dateDeces) != null) return false
        val an = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee }) ?: return false
        return anneeCourante - an < 100
    }

    fun lignes(p: Personne, personnes: List<Personne>, pistes: List<Piste>, anneeCourante: Int): List<LigneTab> {
        val res = mutableListOf<LigneTab>()
        val an = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee })
        val ad = anneeDe(p.dateDeces)
        val mineur = estMineur(p, anneeCourante)
        val propres = pistes.filter { it.personneId == p.id && it.categorie.startsWith(PREFIXE) }
        fun ajoutees(prefixe: String) = propres.map { it.categorie.removePrefix(PREFIXE) }.filter { it.startsWith(prefixe) }.distinct()

        res.add(LigneTab("identite", "Identit\u00E9", "identite"))
        res.add(LigneTab("naissance", "Naissance", "naissance", "N"))
        res.add(LigneTab("bapteme", "Bapt\u00EAme", "bapteme", "B"))

        // Mariages : une ligne par union, plus les lignes ajoutees. Ni mariage ni enfant pour un mineur
        // (sauf s'ils existent deja dans la fiche).
        val unions = unionsDe(p, personnes)
        val mariageUtile = !mineur || unions.isNotEmpty()
        if (mariageUtile && !(p.sansAllianceEffectif() && ajoutees("mariage:x").isEmpty())) {
            if (unions.isEmpty()) {
                res.add(LigneTab("mariage:0", "Mariage", "mariage", "M"))
            }
            unions.forEach { u ->
                val suite = (if (u.date.isNotBlank()) " (" + (anneeDe(u.date)?.toString() ?: u.date.trim()) + ")" else "")
                res.add(LigneTab("mariage:" + u.conjoint.id, "Mariage avec " + u.conjoint.titre() + suite, "mariage", "M", conjointId = u.conjoint.id))
            }
        }
        ajoutees("mariage:x").forEach { res.add(LigneTab(it, "Mariage suppl\u00E9mentaire", "mariage", "M", ajoutee = true)) }

        // Enfants : une ligne par enfant connu, plus les lignes ajoutees.
        val enfants = enfantsChrono(p.enfants.mapNotNull { personneParId(personnes, it) })
        if (enfants.isNotEmpty()) {
            enfants.forEach { e ->
                val a = anneeDe(e.dateNaissance.ifBlank { e.naissanceCalculee })
                res.add(LigneTab("enfant:" + e.id, "Enfant : " + e.titre() + (if (a != null) " (" + a + ")" else ""), "enfant", enfantId = e.id))
            }
        } else if (!mineur && !p.sansPosteriteEffectif()) {
            res.add(LigneTab("enfant:0", "Enfants", "enfant"))
        }
        ajoutees("enfant:x").forEach { res.add(LigneTab(it, "Enfant suppl\u00E9mentaire", "enfant", ajoutee = true)) }

        // v0.202 : service militaire, pour les hommes majeurs seulement.
        if (p.sexe == "M" && !mineur) res.add(LigneTab("militaire", "Militaire", "militaire"))

        // Deces et sepulture : pas pour un contemporain de moins de 100 ans.
        if (!estContemporain(p, anneeCourante)) {
            res.add(LigneTab("deces", "D\u00E9c\u00E8s", "deces", "D"))
            res.add(LigneTab("sepulture", "S\u00E9pulture", "sepulture", "S"))
        }

        // Recensements : seulement les annees de recensement referencees pendant la vie de la personne.
        if (an != null) {
            val fin = ad ?: minOf(an + 90, anneeCourante)
            anneesRecensement(an, fin).forEach { y ->
                res.add(LigneTab("recensement:$y", "Recensement $y", "recensement", annee = y))
            }
        }
        return res
    }

    // v0.202 : plus de ligne « Acte de … » : la colonne « Acte » du tableau porte la piste de l'acte correspondant.
    fun ligneActe(l: LigneTab): LigneTab? = when {
        l.ajoutee -> null
        l.cle == "naissance" -> LigneTab("acte_N", "Acte de N", "naissance", "N")
        l.cle == "bapteme" -> LigneTab("acte_B", "Acte de B", "bapteme", "B")
        l.cle == "deces" -> LigneTab("acte_D", "Acte de D", "deces", "D")
        l.cle == "sepulture" -> LigneTab("acte_S", "Acte de S", "sepulture", "S")
        l.cle.startsWith("mariage:") -> LigneTab("acte_M:" + l.cle.removePrefix("mariage:"), "Acte de M", "mariage", "M", conjointId = l.conjointId)
        else -> null
    }

    // Categories de suggestions du journal qui correspondent a une ligne (la piste existante est alors reutilisee).
    fun equivalents(l: LigneTab, p: Personne): List<String> = when {
        l.cle == "identite" -> listOf("sexe")
        l.cle == "naissance" -> listOf("naissance_date", "naissance_lieu")
        l.cle == "acte_N" -> listOf("naissance_acte", "naissance_enreg")
        l.cle == "bapteme" -> listOf("bapteme_date", "bapteme_lieu")
        l.cle == "acte_B" -> listOf("bapteme_acte", "bapteme_enreg")
        l.cle == "deces" -> listOf("deces_date", "deces_lieu")
        l.cle == "acte_D" -> listOf("deces_acte", "deces_enreg")
        l.cle == "sepulture" -> listOf("sepulture_date", "sepulture_lieu")
        l.cle == "acte_S" -> listOf("sepulture_acte", "sepulture_enreg")
        l.cle == "mariage:0" || l.cle == "mariage:" + p.conjoint -> listOf("conjoint", "mariage_date", "mariage_lieu")
        l.cle == "acte_M:0" || l.cle == "acte_M:" + p.conjoint -> listOf("mariage_acte", "mariage_enreg")
        l.cle == "enfant:0" -> listOf("enfants")
        else -> emptyList()
    }

    // Piste qui porte la ligne : celle du tableau (« tab:... »), sinon une recherche ouverte equivalente du journal.
    fun piste(l: LigneTab, p: Personne, pistes: List<Piste>): Piste? {
        val cat = categorie(l.cle)
        pistes.firstOrNull { it.personneId == p.id && it.categorie == cat }?.let { return it }
        val eq = equivalents(l, p)
        if (eq.isEmpty()) return null
        return pistes.firstOrNull { it.personneId == p.id && !it.faite && it.categorie in eq }
    }

    private fun anS(s: String): String = anneeDe(s)?.toString() ?: ""

    private fun defautCommune(l: LigneTab, p: Personne, personnes: List<Personne>): String = when {
        l.cle == "naissance" || l.cle == "acte_N" -> p.lieuNaissance
        l.cle == "bapteme" || l.cle == "acte_B" -> p.lieuBapteme.ifBlank { p.lieuNaissance }
        l.cle.startsWith("mariage:") || l.cle.startsWith("acte_M:") ->
            unionsDe(p, personnes).firstOrNull { it.conjoint.id == l.conjointId }?.lieu?.ifBlank { null } ?: p.lieuMariage
        l.cle.startsWith("enfant:") -> personneParId(personnes, l.enfantId)?.lieuNaissance.orEmpty()
        l.cle == "deces" || l.cle == "acte_D" -> p.lieuDeces
        l.cle == "sepulture" || l.cle == "acte_S" -> p.lieuSepulture.ifBlank { p.lieuDeces }
        l.groupe == "recensement" -> p.domicile.ifBlank { p.lieuNaissance }
        else -> ""
    }

    private fun defautPeriode(l: LigneTab, p: Personne, personnes: List<Personne>): Pair<String, String> {
        val n = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee })
        val d = anneeDe(p.dateDeces)
        return when {
            l.cle == "naissance" || l.cle == "acte_N" -> anS(p.dateNaissance.ifBlank { p.naissanceCalculee }).let { it to it }
            l.cle == "bapteme" || l.cle == "acte_B" -> (n?.toString() ?: "") to (n?.plus(1)?.toString() ?: "")
            l.cle.startsWith("mariage:") || l.cle.startsWith("acte_M:") -> {
                val u = unionsDe(p, personnes).firstOrNull { it.conjoint.id == l.conjointId }
                val am = anneeDe(u?.date ?: p.dateMariage)
                if (am != null) am.toString() to am.toString() else "" to ""
            }
            l.cle.startsWith("enfant:") -> anS(personneParId(personnes, l.enfantId)?.dateNaissance.orEmpty()).let { it to it }
            l.cle == "deces" || l.cle == "acte_D" || l.cle == "sepulture" || l.cle == "acte_S" ->
                if (d != null) d.toString() to d.toString() else "" to ""
            l.groupe == "recensement" -> l.annee.toString() to l.annee.toString()
            else -> "" to ""
        }
    }

    // v0.201 : seulement les donnees existantes (plus de registre « type » invente par defaut).
    private fun defautRegistre(l: LigneTab): String = if (l.groupe == "recensement") "Recensement " + l.annee else ""

    // « Comment ? » : Geneanet (un choix par bloc recopie) et sources de la personne ou de la commune.
    fun methodesProposees(p: Personne, sources: List<Source>, citations: List<Citation>, commune: String): List<String> {
        val res = LinkedHashSet<String>()
        // v0.204 : plus de choix « Geneanet » : seules les sources sont proposees.
        citationsDe(citations, p.id).mapNotNull { sourceParId(sources, it.sourceId) }.forEach { res.add(libelleSource(it)) }
        val c = RegistreNegatif.communeNormalisee(commune)
        if (c.isNotEmpty()) sources.filter { RegistreNegatif.communeNormalisee(it.commune) == c }.forEach { res.add(libelleSource(it)) }
        return res.toList()
    }

    // Liens (url ou cote) connus des sources citees dans « Comment ? ».
    // v0.204 : une source choisie remplit Registre, Du, Au et Lien.
    fun champsDeSource(s: Source): ValeursSource {
        val annees = Regex("\\d{4}").findAll(s.periode).map { it.value }.toList()
        val registre = listOf(s.titre.trim(), s.cote.trim()).filter { it.isNotEmpty() }.joinToString(" \u2013 ")
        return ValeursSource(registre, annees.firstOrNull().orEmpty(), if (annees.size > 1) annees.last() else annees.firstOrNull().orEmpty(), s.url.trim())
    }

    fun liensPropose(methode: String, sources: List<Source>, p: Personne? = null): List<String> {
        val lignes = methode.lines().map { it.trim() }.filter { it.isNotEmpty() }.toSet()
        val gn = if (p != null && lignes.any { it.startsWith("Geneanet") }) p.geneanet.map { it.lien.trim() }.filter { it.isNotEmpty() } else emptyList()
        return (gn + sources.filter { libelleSource(it) in lignes }.mapNotNull { it.url.trim().ifEmpty { null } }).distinct()
    }

    // v0.202 : le lien prerempli ne concerne que ce que l'on recherche : le lien Geneanet pour la ligne « Identité » ;
    // pour les autres lignes, une source de la commune recherchee (citee par la personne en priorite).
    fun lienParDefaut(groupe: String, p: Personne, sources: List<Source>, citations: List<Citation>, commune: String): String {
        if (groupe == "identite") return p.geneanet.map { it.lien.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()
        val c = RegistreNegatif.communeNormalisee(commune)
        if (c.isEmpty()) return ""
        val citees = citationsDe(citations, p.id).mapNotNull { sourceParId(sources, it.sourceId) }
        return (citees + sources).firstOrNull { RegistreNegatif.communeNormalisee(it.commune) == c && it.url.isNotBlank() }?.url?.trim().orEmpty()
    }

    // v0.204 : identite synchronisee avec la coche de la fiche ; un acte (citation) enregistre pour la personne
    // determine OBLIGATOIREMENT que l'identite est trouvee.
    fun identiteTrouvee(p: Personne, citations: List<Citation>): Boolean =
        p.identiteVerifiee == "coche" || citationsDe(citations, p.id).isNotEmpty() || (p.identiteVerifiee != "croix" && identiteCertifiee(p))

    fun resultatIdentite(p: Personne, citations: List<Citation>): String = when {
        identiteTrouvee(p, citations) -> "+"
        p.identiteVerifiee == "croix" -> "-"
        else -> ""
    }

    // Intitule court de la premiere colonne : Id, N, B, M, prenoms de l'enfant, Mil., D, S, annee de recensement.
    fun abrege(l: LigneTab, personnes: List<Personne>): String = when {
        l.cle == "identite" -> "Id"
        l.cle == "naissance" -> "N"
        l.cle == "bapteme" -> "B"
        l.cle.startsWith("mariage:") -> if (l.conjointId != 0L) "M " + (personneParId(personnes, l.conjointId)?.prenoms?.trim()?.split(" ")?.firstOrNull().orEmpty()) else "M"
        l.cle.startsWith("enfant:") -> if (l.enfantId != 0L) personneParId(personnes, l.enfantId)?.prenoms?.trim().orEmpty().ifBlank { "Enfant" } else if (l.ajoutee) "Enfant +" else "Enfants"
        l.cle == "militaire" -> "Mil."
        l.cle == "deces" -> "D"
        l.cle == "sepulture" -> "S"
        l.groupe == "recensement" -> l.annee.toString()
        else -> l.libelle
    }

    // Lien d'un enfant : celui de son acte de naissance (source citee par l'enfant).
    // v0.205 : le lien d'un enfant est celui de son ACTE DE NAISSANCE (citation d'une source de type « naissance »).
    fun lienEnfant(e: Personne, sources: List<Source>, citations: List<Citation>): String =
        citationsDe(citations, e.id).mapNotNull { sourceParId(sources, it.sourceId) }
            .filter { it.type == "naissance" }.map { it.url.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()

    // v0.205 : une croix rouge correspond a une recherche negative enregistree pour cette personne et ce type d'acte.
    fun negativeConfirmee(negatives: List<RechercheNegative>, personneId: Long, type: String): Boolean =
        type.isNotEmpty() && negatives.any { it.personneId == personneId && it.typeActe == type }

    // v0.205 : symbole d'un resultat ; une croix n'apparait que si elle est confirmee (identite ou recherche negative),
    // une coche que si le resultat « trouve » a ete saisi. Rien si rien n'est saisi.
    fun symboleConfirme(resultat: String, type: String, negatives: List<RechercheNegative>, personneId: Long): String = when {
        resultat == "+" -> "\u2714"
        resultat == "-" && (type.isEmpty() || negativeConfirmee(negatives, personneId, type)) -> "\u274C"
        else -> ""
    }

    // v0.206 : lignes repliables quand rien n'est saisi : « R » (recensements), « BS » (bapteme et sepulture).
    fun genreRepliable(l: LigneTab): String? = when {
        l.cle.startsWith("recensement:") -> "R"
        l.cle == "bapteme" || l.cle == "sepulture" -> "BS"
        else -> null
    }

    fun texteResume(genre: String, n: Int): String = when (genre) {
        "R" -> if (n > 1) "Recensements : $n lignes vides" else "Recensement : 1 ligne vide"
        else -> if (n > 1) "B, S : $n lignes vides" else "B ou S : 1 ligne vide"
    }

    // v0.206 : symboles des 8 premieres colonnes (Res., Acte, Com., Cne, Reg., Per., Lien, Cons.) : les coches
    // reprennent les valeurs de la ligne, SAISIES OU DEDUITES de la fiche (`v`) ; seules les croix restent
    // reservees aux recherches negatives enregistrees et le lien d'un enfant a son acte de naissance.
    fun symboles(l: LigneTab, p: Personne, personnes: List<Personne>, v: ValeursLigne, ligneActe: Piste?,
                 negatives: List<RechercheNegative>, sources: List<Source>, citations: List<Citation>): List<String> {
        fun rempli(tx: String?) = if (!tx.isNullOrBlank()) "\u2714" else ""
        val res = if (l.cle == "identite") (if (v.resultat == "+") "\u2714" else if (v.resultat == "-") "\u274C" else "")
                  else symboleConfirme(v.resultat, l.type, negatives, p.id)
        val la = ligneActe(l)
        val acte = if (la == null) "" else symboleConfirme(ligneActe?.resultat.orEmpty(), la.type, negatives, p.id)
        val lien = if (l.cle.startsWith("enfant:") && l.enfantId != 0L)
            rempli(personneParId(personnes, l.enfantId)?.let { lienEnfant(it, sources, citations) })
        else rempli(v.lien)
        return listOf(res, acte, rempli(v.methode), rempli(v.commune), rempli(v.registre),
            rempli(v.debut + v.fin), lien, if (v.consultation > 0L) "\u2714" else "")
    }

    fun valeurs(l: LigneTab, p: Personne, personnes: List<Personne>, ps: Piste?, sources: List<Source>, citations: List<Citation>): ValeursLigne {
        val commune = ps?.lieu?.ifBlank { null } ?: defautCommune(l, p, personnes)
        val (d0, f0) = defautPeriode(l, p, personnes)
        val debut = ps?.debut?.ifBlank { null } ?: d0
        val fin = ps?.fin?.ifBlank { null } ?: f0
        // v0.201 : « Comment ? » est VIDE par defaut (les propositions restent dans la fenetre de saisie).
        val methode = ps?.methode.orEmpty()
        val lien = ps?.lien?.ifBlank { null }
            ?: (if (l.cle.startsWith("enfant:") && l.enfantId != 0L) personneParId(personnes, l.enfantId)?.let { lienEnfant(it, sources, citations) }.orEmpty()
                else lienParDefaut(l.groupe, p, sources, citations, commune))
        return ValeursLigne(
            methode = methode, commune = commune,
            registre = ps?.registre?.ifBlank { null } ?: defautRegistre(l),
            debut = debut, fin = fin, lien = lien,
            consultation = ps?.consultation ?: 0L,
            resultat = if (l.cle == "identite") resultatIdentite(p, citations) else ps?.resultat.orEmpty(),
            statut = ps?.statut ?: "A", priorite = ps?.priorite ?: 2, note = ps?.enCours.orEmpty(),
            propose = ps == null
        )
    }

    // Applique les valeurs saisies a la piste. Renvoie vrai si la note a change.
    fun appliquer(ps: Piste, v: ValeursLigne, maintenant: Long): Boolean {
        ps.methode = v.methode.trim()
        ps.lieu = v.commune.trim()
        ps.registre = v.registre.trim()
        ps.debut = v.debut.trim()
        ps.fin = v.fin.trim()
        ps.lien = v.lien.trim()
        ps.consultation = v.consultation
        ps.resultat = v.resultat
        ps.statut = v.statut
        ps.priorite = v.priorite
        val noteChangee = ps.enCours != v.note
        if (noteChangee) { ps.enCours = v.note; ps.enCoursDate = maintenant }
        return noteChangee
    }

    // Controle de la saisie : message d'erreur, ou null.
    fun controler(v: ValeursLigne, avecCommune: Boolean): String? {
        if (v.debut.isNotBlank() && !Regex("^\\d{4}$").matches(v.debut.trim())) return "L'ann\u00E9e de d\u00E9but doit comporter 4 chiffres."
        if (v.fin.isNotBlank() && !Regex("^\\d{4}$").matches(v.fin.trim())) return "L'ann\u00E9e de fin doit comporter 4 chiffres."
        val d = v.debut.trim().toIntOrNull(); val f = v.fin.trim().toIntOrNull()
        if (d != null && f != null && d > f) return "L'ann\u00E9e de d\u00E9but doit pr\u00E9c\u00E9der l'ann\u00E9e de fin."
        if (avecCommune && v.commune.isNotBlank() && communeAVerifier(v.commune)) return "Commune non reconnue : la choisir dans la liste propos\u00E9e."
        return null
    }

    fun symboleResultat(r: String): String = when (r) { "+" -> "\u2714"; "-" -> "\u274C"; else -> "\u2013" }
}

data class ValeursSource(val registre: String, val debut: String, val fin: String, val lien: String)
