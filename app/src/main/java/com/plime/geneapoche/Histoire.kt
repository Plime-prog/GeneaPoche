package com.plime.geneapoche

import java.time.LocalDate
import java.time.temporal.ChronoUnit

// ---------------------------------------------------------------- Histoire (v0.101)
// Petite base historique LOCALE (hors ligne) et fonctions pures pour la
// boite a outils : calendriers historiques, "que s'est-il passe cette
// annee", chronologie d'une famille, chemin de parente. A ENRICHIR.

// Evenement historique : mois / jour a 0 si inconnus ; `depts` vide = national,
// sinon liste des departements concernes (evenement LOCAL).
class EvenementHistorique(
    val annee: Int,
    val mois: Int,
    val jour: Int,
    val titre: String,
    val genre: String, // "regime", "guerre", "loi", "societe", "genea" (reperes genealogiques)
    val depts: Set<String> = emptySet()
) {
    val date: LocalDate? get() = if (mois in 1..12 && jour in 1..31) {
        try { LocalDate.of(annee, mois, jour) } catch (e: Exception) { null }
    } else null
}

// Periode (regime politique) : bornes incluses.
class PeriodeHistorique(val debut: LocalDate, val fin: LocalDate, val nom: String)

private fun ev(a: Int, m: Int, j: Int, t: String, g: String, vararg d: String) =
    EvenementHistorique(a, m, j, t, g, d.toSet())

val EvenementsHistoriques: List<EvenementHistorique> = listOf(
    ev(1539, 8, 0, "Ordonnance de Villers-Cotter\u00EAts (ao\u00FBt 1539) : registres de bapt\u00EAmes", "loi"),
    ev(1579, 5, 0, "Ordonnance de mai 1579 (dite de Blois, donn\u00E9e \u00E0 Paris) : renforce la tenue des registres", "loi"),
    ev(1685, 10, 18, "R\u00E9vocation de l'\u00E9dit de Nantes", "societe"),
    ev(1715, 9, 1, "Mort de Louis XIV", "regime"),
    ev(1789, 7, 14, "Prise de la Bastille \u2013 R\u00E9volution fran\u00E7aise", "regime"),
    ev(1789, 8, 4, "Abolition des privil\u00E8ges", "loi"),
    ev(1791, 9, 3, "Constitution de 1791 : monarchie constitutionnelle", "regime"),
    ev(1792, 4, 20, "Guerre contre l'Autriche", "guerre"),
    ev(1792, 9, 20, "Victoire de Valmy ; l'\u00E9tat civil devient la\u00EFque", "loi"),
    ev(1792, 9, 22, "Proclamation de la Premi\u00E8re R\u00E9publique (an I ; royaut\u00E9 abolie le 21 septembre)", "regime"),
    ev(1793, 1, 21, "Ex\u00E9cution de Louis XVI", "regime"),
    ev(1793, 3, 11, "D\u00E9but de la guerre de Vend\u00E9e", "guerre", "44", "49", "79", "85"),
    ev(1793, 11, 24, "Adoption du calendrier r\u00E9publicain (d\u00E9cret du 24 novembre ; principe vot\u00E9 le 5 octobre)", "loi"),
    ev(1794, 7, 27, "9 Thermidor : chute de Robespierre", "regime"),
    ev(1795, 10, 26, "Fin de la Convention : Directoire", "regime"),
    ev(1799, 11, 9, "18 Brumaire : Consulat", "regime"),
    ev(1804, 3, 21, "Code civil des Fran\u00E7ais", "loi"),
    ev(1804, 5, 18, "Napol\u00E9on empereur : Premier Empire", "regime"),
    ev(1805, 12, 2, "Bataille d'Austerlitz", "guerre"),
    ev(1806, 1, 1, "Retour au calendrier gr\u00E9gorien", "loi"),
    ev(1812, 6, 24, "Campagne de Russie", "guerre"),
    ev(1814, 4, 6, "Abdication de Napol\u00E9on : Restauration", "regime"),
    ev(1815, 3, 20, "Les Cent-Jours", "regime"),
    ev(1815, 6, 18, "Waterloo", "guerre"),
    ev(1830, 7, 27, "Trois Glorieuses : Monarchie de Juillet", "regime"),
    ev(1832, 3, 26, "D\u00E9but de l\u2019\u00E9pid\u00E9mie de chol\u00E9ra \u00E0 Paris", "societe", "75", "92", "93", "94"),
    ev(1848, 2, 24, "Seconde R\u00E9publique", "regime"),
    ev(1851, 12, 2, "Coup d'\u00C9tat de Louis-Napol\u00E9on", "regime"),
    ev(1852, 12, 2, "Second Empire", "regime"),
    ev(1870, 7, 19, "Guerre franco-prussienne", "guerre"),
    ev(1870, 9, 4, "Chute de l'Empire : Troisi\u00E8me R\u00E9publique", "regime"),
    ev(1871, 3, 18, "Commune de Paris", "regime", "75"),
    ev(1871, 5, 10, "Trait\u00E9 de Francfort : annexion de l'Alsace-Moselle", "guerre", "67", "68", "57"),
    ev(1882, 3, 28, "Lois Jules Ferry : \u00E9cole gratuite, la\u00EFque, obligatoire", "loi"),
    ev(1905, 12, 9, "S\u00E9paration des \u00C9glises et de l'\u00C9tat", "loi"),
    ev(1914, 8, 1, "D\u00E9cret de mobilisation g\u00E9n\u00E9rale (1er ao\u00FBt ; premier jour de mobilisation : 2 ao\u00FBt)", "guerre"),
    ev(1914, 8, 3, "Premi\u00E8re Guerre mondiale", "guerre"),
    ev(1916, 2, 21, "Bataille de Verdun", "guerre", "55"),
    ev(1918, 11, 11, "Armistice de 1918", "guerre"),
    ev(1936, 5, 3, "Victoire \u00E9lectorale du Front populaire (second tour des l\u00E9gislatives)", "societe"),
    ev(1939, 9, 3, "Seconde Guerre mondiale (d\u00E9claration de guerre)", "guerre"),
    ev(1940, 6, 22, "Armistice de 1940", "guerre"),
    ev(1940, 7, 10, "Vote des pleins pouvoirs \u00E0 P\u00E9tain ; \u00C9tat fran\u00E7ais institu\u00E9 le 11 juillet", "regime"),
    ev(1944, 6, 6, "D\u00E9barquement en Normandie", "guerre", "14", "50", "61"),
    ev(1944, 8, 25, "Lib\u00E9ration de Paris", "guerre", "75"),
    ev(1945, 5, 8, "Victoire du 8 mai 1945", "guerre"),
    ev(1946, 10, 27, "Quatri\u00E8me R\u00E9publique", "regime"),
    ev(1958, 10, 4, "Cinqui\u00E8me R\u00E9publique", "regime"),
    ev(1962, 3, 19, "Cessez-le-feu en Alg\u00E9rie", "guerre"),
    // v0.154 : reperes GENEALOGIQUES (genre "genea") : droit de la famille, etat civil,
    // conscription. Exclus de la Biographie (lecture legere) ; presents dans l'outil
    // Histoire et cites par les "Reperes genealogiques" de la fiche.
    ev(1556, 2, 0, "\u00C9dit d\u2019Henri II (f\u00E9vrier 1556) : mariage des mineurs sans consentement des parents interdit ; seuils de 30 ans (hommes) et 25 ans (femmes)", "genea"),
    ev(1563, 11, 11, "Concile de Trente (d\u00E9cret Tametsi) : mariage valide devant le cur\u00E9 et 2 ou 3 t\u00E9moins, bans publi\u00E9s", "genea"),
    ev(1639, 11, 26, "D\u00E9claration de Louis XIII : exh\u00E9r\u00E9dation possible des enfants mari\u00E9s sans avoir demand\u00E9 par \u00E9crit l\u2019avis de leurs parents (fils de plus de 30 ans, filles de plus de 25 ans)", "genea"),
    ev(1667, 4, 0, "Ordonnance de Saint-Germain-en-Laye (avril 1667) : registres tenus en double exemplaire, dont un d\u00E9pos\u00E9 au greffe ; signatures obligatoires", "genea"),
    ev(1792, 9, 20, "Loi du 20 septembre 1792 : \u00E9tat civil la\u00EFcis\u00E9 (tenu par les communes), divorce institu\u00E9 ; majorit\u00E9 matrimoniale \u00E0 21 ans", "genea"),
    ev(1798, 9, 5, "Loi Jourdan : conscription, jeunes de 20 \u00E0 25 ans inscrits, service de 5 ans, tirage au sort", "genea"),
    ev(1872, 7, 27, "Loi du 27 juillet 1872 : service de 5 ans, ramen\u00E9 \u00E0 1 an pour la moiti\u00E9 du contingent tir\u00E9e au sort ; remplacement supprim\u00E9", "genea"),
    ev(1804, 3, 21, "Code civil : majorit\u00E9 matrimoniale 25 ans (hommes) / 21 ans (femmes) ; \u00E2ge minimal du mariage 18 ans (hommes) / 15 ans (femmes) ; actes respectueux jusqu\u2019\u00E0 30 ans (hommes) / 25 ans (femmes)", "genea"),
    ev(1816, 5, 8, "Divorce aboli sous la Restauration (loi Bonald)", "genea"),
    ev(1860, 3, 24, "Trait\u00E9 de Turin : cession de Nice et de la Savoie (pl\u00E9biscite du 22 avril, annexion ent\u00E9rin\u00E9e le 12 juin)", "societe", "06", "73", "74"),
    ev(1836, 1, 1, "Recensements nominatifs de la population tous les 5 ans jusqu\u2019en 1936 (1871 report\u00E9 \u00E0 1872 ; pas de recensement en 1916)", "genea"),
    ev(1884, 7, 27, "Loi Naquet : le divorce est r\u00E9tabli (pour faute seulement)", "genea"),
    ev(1889, 7, 15, "Loi du 15 juillet 1889 : service militaire de 3 ans", "genea"),
    ev(1905, 3, 21, "Loi du 21 mars 1905 : service de 2 ans, fin du tirage au sort et des dispenses", "genea"),
    ev(1913, 8, 7, "Loi du 7 ao\u00FBt 1913 : service de 3 ans (loi des trois ans)", "genea"),
    ev(1907, 6, 21, "Loi du 21 juin 1907 : majorit\u00E9 matrimoniale \u00E0 21 ans pour les deux sexes ; l\u2019acte respectueux devient une notification du projet de mariage", "genea"),
    ev(1907, 7, 13, "Loi du 13 juillet 1907 : libre salaire de la femme mari\u00E9e", "genea"),
    ev(1933, 2, 2, "Loi du 2 f\u00E9vrier 1933 : suppression des actes respectueux ; majorit\u00E9 matrimoniale align\u00E9e sur la majorit\u00E9 civile", "genea"),
    ev(1938, 2, 18, "Loi du 18 f\u00E9vrier 1938 : la femme mari\u00E9e a le plein exercice de sa capacit\u00E9 civile (le mari reste chef de famille)", "genea"),
    ev(1944, 4, 21, "Ordonnance du 21 avril 1944 : les femmes sont \u00E9lectrices et \u00E9ligibles (premier vote : municipales du 29 avril 1945)", "genea"),
    ev(1965, 7, 13, "La femme mari\u00E9e peut travailler et ouvrir un compte sans l'autorisation de son mari", "genea"),
    ev(1970, 6, 4, "Loi du 4 juin 1970 : l\u2019autorit\u00E9 parentale (conjointe) remplace la puissance paternelle", "genea"),
    ev(1972, 1, 3, "Loi du 3 janvier 1972 : filiation l\u00E9gitime et naturelle ne sont plus distingu\u00E9es (sauf la part de l\u2019enfant adult\u00E9rin)", "genea"),
    ev(1974, 7, 5, "Majorit\u00E9 civile abaiss\u00E9e de 21 \u00E0 18 ans", "genea"),
    ev(1997, 10, 28, "Loi du 28 octobre 1997 : suspension de la conscription (service militaire supprim\u00E9 pour les hommes n\u00E9s apr\u00E8s le 31 d\u00E9cembre 1978)", "genea"),
    ev(2006, 4, 4, "\u00C2ge minimal du mariage port\u00E9 \u00E0 18 ans pour les deux sexes", "genea")
).sortedWith(compareBy({ it.annee }, { it.mois }, { it.jour }))

private fun d(a: Int, m: Int, j: Int): LocalDate = LocalDate.of(a, m, j)

val PeriodesHistoriques: List<PeriodeHistorique> = listOf(
    PeriodeHistorique(d(1715, 9, 1), d(1789, 7, 13), "Ancien R\u00E9gime (Louis XV et Louis XVI)"),
    PeriodeHistorique(d(1789, 7, 14), d(1792, 9, 21), "R\u00E9volution fran\u00E7aise (monarchie constitutionnelle)"),
    PeriodeHistorique(d(1792, 9, 22), d(1795, 10, 25), "Premi\u00E8re R\u00E9publique \u2013 Convention"),
    PeriodeHistorique(d(1795, 10, 26), d(1799, 11, 8), "Premi\u00E8re R\u00E9publique \u2013 Directoire"),
    PeriodeHistorique(d(1799, 11, 9), d(1804, 5, 17), "Consulat"),
    PeriodeHistorique(d(1804, 5, 18), d(1814, 4, 5), "Premier Empire"),
    PeriodeHistorique(d(1814, 4, 6), d(1830, 7, 26), "Restauration"),
    PeriodeHistorique(d(1830, 7, 27), d(1848, 2, 23), "Monarchie de Juillet"),
    PeriodeHistorique(d(1848, 2, 24), d(1852, 12, 1), "Seconde R\u00E9publique"),
    PeriodeHistorique(d(1852, 12, 2), d(1870, 9, 3), "Second Empire"),
    PeriodeHistorique(d(1870, 9, 4), d(1940, 7, 10), "Troisi\u00E8me R\u00E9publique"),
    PeriodeHistorique(d(1940, 7, 11), d(1944, 8, 24), "\u00C9tat fran\u00E7ais (Vichy)"),
    PeriodeHistorique(d(1944, 8, 25), d(1946, 10, 26), "Gouvernement provisoire"),
    PeriodeHistorique(d(1946, 10, 27), d(1958, 10, 3), "Quatri\u00E8me R\u00E9publique"),
    PeriodeHistorique(d(1958, 10, 4), d(2100, 12, 31), "Cinqui\u00E8me R\u00E9publique")
)

fun periodeDe(date: LocalDate): PeriodeHistorique? =
    PeriodesHistoriques.firstOrNull { !date.isBefore(it.debut) && !date.isAfter(it.fin) }

// Evenements d'une annee (nationaux + locaux si `dept` correspond), tries.
fun evenementsDeLAnnee(annee: Int, dept: String = ""): List<EvenementHistorique> =
    EvenementsHistoriques.filter { it.annee == annee && (it.depts.isEmpty() || (dept.isNotEmpty() && dept in it.depts)) }

// Changements de regime d'une annee (debut de periode).
fun regimesDeLAnnee(annee: Int): List<PeriodeHistorique> =
    PeriodesHistoriques.filter { it.debut.year == annee }

// "12 jours apres" / "3 jours avant" / "le jour de".
fun libelleEcart(jours: Long): String = when {
    jours == 0L -> "le jour de"
    jours > 0 -> (if (jours == 1L) "1 jour" else jours.toString() + " jours") + " apr\u00E8s"
    else -> (if (jours == -1L) "1 jour" else (-jours).toString() + " jours") + " avant"
}

// Rapprochements d'une date avec l'histoire : evenement NATIONAL ou local
// le plus proche dans la fenetre (+/- `fenetre` jours) puis periode.
// Renvoie par exemple "12 jours apr\u00E8s Proclamation de la Premi\u00E8re R\u00E9publique".
fun rapprochementHistorique(date: LocalDate, dept: String = "", fenetre: Long = 60L): String? {
    var meilleur: EvenementHistorique? = null
    var ecart = Long.MAX_VALUE
    EvenementsHistoriques.forEach { e ->
        val ed = e.date ?: return@forEach
        if (e.genre == "genea") return@forEach
        if (e.depts.isNotEmpty() && (dept.isEmpty() || dept !in e.depts)) return@forEach
        val j = ChronoUnit.DAYS.between(ed, date)
        if (Math.abs(j) <= fenetre && Math.abs(j) < Math.abs(ecart)) {
            meilleur = e
            ecart = j
        }
    }
    val m = meilleur ?: return null
    return libelleEcart(ecart) + " : " + m.titre
}

// Phrases d'une personne : "Paul est n\u00E9 12 jours apr\u00E8s ...", "n\u00E9 sous la Monarchie de Juillet".
fun phrasesHistoriquesPersonne(p: Personne): List<String> {
    val res = mutableListOf<String>()
    val dept = deptDePersonne(p)
    val prenom = p.prenoms.trim().split(" ").firstOrNull().orEmpty().ifEmpty { p.nom.trim() }
    fun un(date: String, lieuDept: String, verbe: String) {
        val ld = lireDate(date) ?: return
        val r = rapprochementHistorique(ld, lieuDept.ifEmpty { dept })
        if (r != null) {
            res.add(prenom + " " + verbe + " " + r.replaceFirst(" : ", " \u00AB ") + " \u00BB.")
        } else {
            val per = periodeDe(ld)
            if (per != null) res.add(prenom + " " + verbe + " sous : " + per.nom + ".")
        }
    }
    un(p.dateNaissance, p.deptNaissance, if (p.sexe == "F") "est n\u00E9e" else "est n\u00E9")
    un(p.dateMariage, p.deptMariage, if (p.sexe == "F") "s'est mari\u00E9e" else "s'est mari\u00E9")
    un(p.dateDeces, p.deptDeces, if (p.sexe == "F") "est d\u00E9c\u00E9d\u00E9e" else "est d\u00E9c\u00E9d\u00E9")
    return res
}

// ---------------------------------------------------------------- Que s'est-il passe cette annee ?

class LigneAnnee(val genre: String, val texte: String, val personneId: Long)

// Vivants (avec age), naissances, mariages, deces de l'annee.
fun ligneAnnee(personnes: List<Personne>, annee: Int): List<LigneAnnee> {
    val res = mutableListOf<LigneAnnee>()
    personnes.forEach { p ->
        val n = anneeDe(p.dateNaissance.ifBlank { p.naissanceCalculee })
        val dc = anneeDe(p.dateDeces)
        val m = anneeDe(p.dateMariage)
        if (n == annee) res.add(LigneAnnee("N", "Naissance de " + p.titre(), p.id))
        if (m == annee) res.add(LigneAnnee("M", "Mariage de " + p.titre(), p.id))
        if (dc == annee) res.add(LigneAnnee("D", "D\u00E9c\u00E8s de " + p.titre(), p.id))
        p.evenementsLibres.forEach { e ->
            if (anneeDe(e.date) == annee) {
                res.add(LigneAnnee("E", e.intitule.trim().ifEmpty { "\u00C9v\u00E9nement" } + " \u2013 " + p.titre(), p.id))
            }
        }
        // Age des ancetres vivants cette annee-la (naissance connue, pas de deces avant).
        if (n != null && n < annee && (dc == null || dc > annee) && annee - n <= 110) {
            res.add(LigneAnnee("A", p.titre() + " : " + (annee - n).toString() + " ans" + (if (p.dateNaissance.isBlank()) " (~)" else ""), p.id))
        }
    }
    return res
}

// ---------------------------------------------------------------- Chronologie d'une famille

// Une ligne : annee (tri), mois/jour (0 si inconnus), libelle, alerte eventuelle.
class EvtFamille(
    val annee: Int,
    val mois: Int,
    val jour: Int,
    val libelle: String,
    val alerte: String = ""
) {
    val cle: Long get() = annee * 10000L + mois * 100L + jour
}

private fun parties(s: String): Triple<Int, Int, Int>? {
    val an = anneeDe(s) ?: return null
    val ld = lireDate(s)
    return if (ld != null) Triple(ld.year, ld.monthValue, ld.dayOfMonth) else Triple(an, 0, 0)
}

// Evenements d'une personne : naissance, mariages (avec le conjoint),
// naissances et deces des enfants, deces du conjoint, evenements libres,
// deces. Signale les incoherences evidentes (apres son deces, avant sa naissance).
fun chronologieFamille(p: Personne, personnes: List<Personne>, masquerHorsVie: Boolean = false): List<EvtFamille> {
    val res = mutableListOf<EvtFamille>()
    val parId = personnes.associateBy { it.id }
    val nais = parties(p.dateNaissance.ifBlank { p.naissanceCalculee })
    val dece = parties(p.dateDeces)
    // ctl : 0 = aucun controle ; 1 = evenement de la personne (ni avant sa
    // naissance ni apres son deces) ; 2 = naissance d'un enfant (pas apres le
    // deces de la mere, ni plus d'un an apres celui du pere).
    fun ajoute(s: String, libelle: String, ctl: Int = 0, famille: Boolean = false) {
        val t = parties(s) ?: return
        // v0.103 : aucun evenement familial avant la naissance ni apres le deces.
        if (masquerHorsVie && famille && ((nais != null && t.first < nais.first) || (dece != null && t.first > dece.first))) return
        var alerte = ""
        if (ctl == 1 && nais != null && t.first < nais.first) alerte = "avant sa naissance"
        if (ctl == 1 && dece != null && t.first > dece.first) alerte = "apr\u00E8s son d\u00E9c\u00E8s"
        if (ctl == 2 && dece != null && t.first > dece.first + (if (p.sexe == "F") 0 else 1)) {
            alerte = "enfant n\u00E9 apr\u00E8s le d\u00E9c\u00E8s du parent"
        }
        res.add(EvtFamille(t.first, t.second, t.third, libelle, alerte))
    }
    if (p.dateNaissance.isNotBlank()) ajoute(p.dateNaissance, "Naissance")
    else if (p.naissanceCalculee.isNotBlank()) ajoute(p.naissanceCalculee, "Naissance (vers, calcul\u00E9e)")
    ajoute(p.dateBapteme, "Bapt\u00EAme", 1)
    // v0.158 : une ligne par UNION (mariage, remariage, divorce), plus le deces de chaque conjoint.
    val unions = unionsDe(p, personnes)
    if (unions.isEmpty() && p.dateMariage.isNotBlank()) ajoute(p.dateMariage, "Mariage", 1)
    unions.forEachIndexed { i, u ->
        val c = u.conjoint
        val rang = if (unions.size > 1) " (" + (if (i == 0) "1er" else (i + 1).toString() + "e") + ")" else ""
        if (u.date.isNotBlank()) ajoute(u.date, (if (i == 0) "Mariage" else "Remariage") + " avec " + c.titre() + rang, 1)
        if ((u.fin == "divorce" || u.fin == "annulation") && u.dateFin.isNotBlank())
            ajoute(u.dateFin, (if (u.fin == "divorce") "Divorce" else "Annulation du mariage") + " avec " + c.titre(), 1)
        // v0.200 : veuvage = conjoint decede sans divorce ni annulation : ligne « Veuvage : deces de ... ».
        val finParDeces = u.fin != "divorce" && u.fin != "annulation"
        if (c.dateDeces.isNotBlank()) ajoute(
            c.dateDeces,
            (if (finParDeces) "Veuvage : d\u00E9c\u00E8s " else "D\u00E9c\u00E8s ") + "de " + (if (c.sexe == "F") "l'\u00E9pouse " else "l'\u00E9poux ") + c.titre(),
            0, true
        )
    }
    p.enfants.mapNotNull { parId[it] }.forEach { e ->
        val qui = if (e.sexe == "F") "de la fille " else if (e.sexe == "M") "du fils " else "de l'enfant "
        ajoute(e.dateNaissance.ifBlank { e.naissanceCalculee }, "Naissance " + qui + e.titre(), 2, true)
        ajoute(e.dateDeces, "D\u00E9c\u00E8s " + qui + e.titre(), 0, true)
    }
    p.evenementsLibres.forEach { e -> ajoute(e.date, e.intitule.trim().ifEmpty { "\u00C9v\u00E9nement" }, 1) }
    ajoute(p.dateSepulture, "S\u00E9pulture")
    if (p.dateDeces.isNotBlank()) ajoute(p.dateDeces, "D\u00E9c\u00E8s")
    return ordonnerEvenements(res)
}

// v0.200 : rang logique d'un evenement au sein d'une MEME annee (naissance avant bapteme, avant mariage,
// avant naissance des enfants, avant deces, avant sepulture...).
fun rangChrono(libelle: String): Int = when {
    libelle == "Naissance" || libelle.startsWith("Naissance (") -> 0
    libelle == "Bapt\u00EAme" -> 1
    libelle.startsWith("Mariage") || libelle.startsWith("Remariage") -> 3
    libelle.startsWith("Naissance ") -> 4
    libelle.startsWith("Divorce") || libelle.startsWith("Annulation") -> 5
    libelle.startsWith("D\u00E9c\u00E8s de la fille") || libelle.startsWith("D\u00E9c\u00E8s du fils") || libelle.startsWith("D\u00E9c\u00E8s de l'enfant") -> 6
    libelle.startsWith("Veuvage") || libelle.startsWith("D\u00E9c\u00E8s de l'\u00E9p") -> 7 // v0.213 : deces d'un conjoint
    libelle.startsWith("Bapt\u00EAme ") -> 2
    libelle == "D\u00E9c\u00E8s" -> 9
    libelle == "S\u00E9pulture" -> 10
    else -> 5
}

// Ordre chronologique : par date quand le mois est connu ; un evenement dont le mois est inconnu
// prend sa place selon son rang logique dans l'annee (jamais avant la naissance, jamais apres le deces...).
fun ordonnerEvenements(liste: List<EvtFamille>): List<EvtFamille> {
    val res = ArrayList<EvtFamille>(liste.size)
    liste.groupBy { it.annee }.toSortedMap().values.forEach { an ->
        // v0.213 : meme jour (ou jour inconnu) : rang logique ; le jour connu prime sur le jour inconnu seulement s'il est different.
        val dates = an.filter { it.mois > 0 }.sortedWith(compareBy({ it.mois }, { it.jour }, { rangChrono(it.libelle) }, { it.libelle }))
        val sans = an.filter { it.mois <= 0 }.sortedWith(compareBy({ rangChrono(it.libelle) }, { it.libelle }))
        val out = dates.toMutableList()
        sans.forEach { s ->
            val i = out.indexOfFirst { it.mois > 0 && rangChrono(it.libelle) > rangChrono(s.libelle) }
            if (i < 0) out.add(s) else out.add(i, s)
        }
        res.addAll(out)
    }
    return res
}

// ---------------------------------------------------------------- Chemin de parente

// Une etape du chemin : la personne et le lien avec la PRECEDENTE
// ("" pour la premiere) : "parent" (la precedente est enfant de celle-ci),
// "enfant", "conjoint".
class EtapeChemin(val personneId: Long, val lien: String)

// Plus court chemin entre x et y par les liens de sang (parents/enfants) ;
// a defaut, en autorisant les conjoints. Liste vide : aucun chemin.
fun cheminParente(x: Long, y: Long, personnes: List<Personne>): List<EtapeChemin> {
    val parId = personnes.associateBy { it.id }
    if (parId[x] == null || parId[y] == null) return emptyList()
    if (x == y) return listOf(EtapeChemin(x, ""))
    // Enfants de chaque personne (liste de la fiche + liens pere/mere des enfants).
    val enfantsDe = HashMap<Long, MutableSet<Long>>()
    personnes.forEach { q ->
        q.enfants.forEach { e -> enfantsDe.getOrPut(q.id) { LinkedHashSet() }.add(e) }
        if (q.pere != 0L) enfantsDe.getOrPut(q.pere) { LinkedHashSet() }.add(q.id)
        if (q.mere != 0L) enfantsDe.getOrPut(q.mere) { LinkedHashSet() }.add(q.id)
    }
    fun voisins(id: Long, conjoints: Boolean): List<Pair<Long, String>> {
        val p = parId[id] ?: return emptyList()
        val res = mutableListOf<Pair<Long, String>>()
        if (p.pere != 0L) res.add(Pair(p.pere, "parent"))
        if (p.mere != 0L) res.add(Pair(p.mere, "parent"))
        (enfantsDe[id] ?: emptySet<Long>()).forEach { res.add(Pair(it, "enfant")) }
        if (conjoints) p.tousConjoints().forEach { res.add(Pair(it, "conjoint")) }
        return res.filter { parId.containsKey(it.first) }
    }
    for (avecConjoints in listOf(false, true)) {
        val precedent = HashMap<Long, Pair<Long, String>>()
        val vus = HashSet<Long>()
        val file = ArrayDeque<Long>()
        file.addLast(x)
        vus.add(x)
        while (file.isNotEmpty()) {
            val cur = file.removeFirst()
            if (cur == y) break
            voisins(cur, avecConjoints).forEach { (v, lien) ->
                if (vus.add(v)) {
                    precedent[v] = Pair(cur, lien)
                    file.addLast(v)
                }
            }
        }
        if (y in vus) {
            val chemin = ArrayList<EtapeChemin>()
            var cur = y
            while (cur != x) {
                val (pr, lien) = precedent[cur] ?: break
                chemin.add(EtapeChemin(cur, lien))
                cur = pr
            }
            chemin.add(EtapeChemin(x, ""))
            chemin.reverse()
            return chemin
        }
    }
    return emptyList()
}
