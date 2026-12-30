package com.plime.geneapoche

import android.graphics.Color as CouleurAndroid
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import java.io.ByteArrayOutputStream

// v0.158 : PDF genere SUR LE TELEPHONE (android.graphics.pdf.PdfDocument), sans reseau :
// une fiche individuelle, un arbre de 4 a 6 generations, un petit livre de famille.
// Les personnes presumees vivantes peuvent etre masquees (reglage par defaut).

class EcrivainPdf(private val paysage: Boolean = false) {
    private val doc = PdfDocument()
    private var page: PdfDocument.Page? = null
    val largeur = if (paysage) 842 else 595
    val hauteur = if (paysage) 595 else 842
    val marge = 44f
    var y = marge
    private var numero = 0
    val canvas get() = page!!.canvas

    private fun peinture(taille: Float, gras: Boolean, couleur: Int) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = taille
        typeface = if (gras) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
        color = couleur
    }

    fun nouvellePage() {
        terminerPage()
        numero += 1
        page = doc.startPage(PdfDocument.PageInfo.Builder(largeur, hauteur, numero).create())
        y = marge
    }

    private fun terminerPage() {
        val p = page ?: return
        val pied = peinture(8f, false, CouleurAndroid.GRAY)
        p.canvas.drawText("G\u00E9n\u00E9aPoche \u2014 page " + numero, marge, hauteur - 20f, pied)
        doc.finishPage(p)
        page = null
    }

    // Texte a la ligne ; saut de page automatique.
    fun texte(s: String, taille: Float = 11f, gras: Boolean = false, couleur: Int = 0xFF222222.toInt(), retrait: Float = 0f, apres: Float = 4f) {
        if (page == null) nouvellePage()
        val pt = peinture(taille, gras, couleur)
        val interligne = taille * 1.3f
        val maxL = largeur - marge * 2 - retrait
        for (paragraphe in s.split("\n")) {
            var reste = paragraphe
            if (reste.isEmpty()) { y += interligne; continue }
            while (reste.isNotEmpty()) {
                val n = pt.breakText(reste, true, maxL, null).coerceAtLeast(1)
                var coupe = n
                if (n < reste.length) {
                    val esp = reste.lastIndexOf(' ', n)
                    if (esp > 0) coupe = esp
                }
                val ligne = reste.substring(0, coupe).trimEnd()
                if (y + interligne > hauteur - marge) nouvellePage()
                canvas.drawText(ligne, marge + retrait, y + taille, pt)
                y += interligne
                reste = reste.substring(coupe).trimStart()
            }
        }
        y += apres
    }

    fun espace(h: Float) { y += h }

    fun octets(): ByteArray {
        if (page == null && numero == 0) nouvellePage()
        terminerPage()
        val sortie = ByteArrayOutputStream()
        doc.writeTo(sortie)
        doc.close()
        return sortie.toByteArray()
    }

    fun dessinerTexte(s: String, x: Float, yy: Float, taille: Float, gras: Boolean = false, couleur: Int = 0xFF222222.toInt()) {
        canvas.drawText(s, x, yy, peinture(taille, gras, couleur))
    }

    fun largeurTexte(s: String, taille: Float, gras: Boolean = false): Float = peinture(taille, gras, 0).measureText(s)

    fun trait(x1: Float, y1: Float, x2: Float, y2: Float, couleur: Int = 0xFF2E7D32.toInt()) {
        canvas.drawLine(x1, y1, x2, y2, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = couleur; strokeWidth = 0.8f })
    }
}

private const val MASQUE = "(personne vivante)"

fun nomPdf(p: Personne?, masquer: Boolean): String =
    if (p == null) "" else if (masquer && presumeVivant(p)) MASQUE else p.titre()

private fun anneesPdf(p: Personne, masquer: Boolean): String {
    if (masquer && presumeVivant(p)) return ""
    val n = anneeDe(p.dateNaissance) ?: anneeDe(p.naissanceCalculee)
    val d = anneeDe(p.dateDeces)
    return if (n == null && d == null) "" else (n?.toString() ?: "?") + "\u2013" + (d?.toString() ?: "")
}

private fun ligneEv(nom: String, date: String, lieu: String): String? {
    val d = dateAffichee(date.trim())
    val l = if (lieu.isNotBlank()) lieuAffiche(lieu) else ""
    if (d.isEmpty() && l.isEmpty()) return null
    return nom + " : " + listOf(d, l).filter { it.isNotEmpty() }.joinToString(" \u00E0 ")
}

// ------------------------------------------------------------------ Fiche individuelle
fun pdfFicheLignes(p: Personne, personnes: List<Personne>, masquer: Boolean): List<Pair<String, String>> {
    val res = mutableListOf<Pair<String, String>>()
    if (masquer && presumeVivant(p)) {
        res.add("Information" to "Personne vivante : d\u00E9tails masqu\u00E9s.")
        return res
    }
    ligneEv("Naissance", p.dateNaissance, p.lieuNaissance)?.let { res.add("Naissance" to it.removePrefix("Naissance : ")) }
    ligneEv("Bapt\u00EAme", p.dateBapteme, p.lieuBapteme)?.let { res.add("Bapt\u00EAme" to it.removePrefix("Bapt\u00EAme : ")) }
    val unions = unionsDe(p, personnes)
    unions.forEachIndexed { i, u ->
        val avec = nomPdf(u.conjoint, masquer)
        val base = listOf(dateAffichee(u.date.trim()), if (u.lieu.isNotBlank()) lieuAffiche(u.lieu) else "").filter { it.isNotEmpty() }.joinToString(" \u00E0 ")
        val fin = when (u.fin) {
            "divorce" -> " ; divorce" + (if (u.dateFin.isNotBlank()) " le " + dateAffichee(u.dateFin) else "")
            "annulation" -> " ; annul\u00E9" + (if (u.dateFin.isNotBlank()) " le " + dateAffichee(u.dateFin) else "")
            else -> ""
        }
        res.add((if (unions.size > 1) "Union " + (i + 1) else "Mariage") to ("avec " + avec + (if (base.isNotBlank()) ", " + base else "") + fin))
    }
    ligneEv("D\u00E9c\u00E8s", p.dateDeces, p.lieuDeces)?.let { res.add("D\u00E9c\u00E8s" to it.removePrefix("D\u00E9c\u00E8s : ")) }
    ligneEv("S\u00E9pulture", p.dateSepulture, p.lieuSepulture)?.let { res.add("S\u00E9pulture" to it.removePrefix("S\u00E9pulture : ")) }
    if (p.profession.isNotBlank()) res.add("Profession" to p.profession.trim())
    val parents = listOfNotNull(personneParId(personnes, p.pere), personneParId(personnes, p.mere)).joinToString(" et ") { nomPdf(it, masquer) }
    if (parents.isNotEmpty()) res.add("Parents" to parents)
    val enfants = enfantsDe(p, personnes)
    if (enfants.isNotEmpty()) res.add("Enfants (" + enfants.size + ")" to enfants.joinToString(", ") { nomPdf(it, masquer) })
    return res
}

private fun ecrireFiche(e: EcrivainPdf, p: Personne, personnes: List<Personne>, masquer: Boolean, avecRecit: Boolean, titreTaille: Float = 18f) {
    val num = p.numeroAffiche()
    e.texte(nomPdf(p, masquer) + (if (num.isNotEmpty() && !(masquer && presumeVivant(p))) "  (n\u00B0 " + num + ")" else ""), titreTaille, true, 0xFF1B5E20.toInt(), apres = 6f)
    pdfFicheLignes(p, personnes, masquer).forEach { (k, v) ->
        e.texte(k + " : " + v, 10.5f, false, retrait = 8f, apres = 2f)
    }
    if (avecRecit && !(masquer && presumeVivant(p))) {
        val recit = recitBiographie(p, personnes)
        if (recit.isNotEmpty()) {
            e.espace(8f)
            e.texte("R\u00E9cit", 12f, true, 0xFF1B5E20.toInt())
            recit.forEach { e.texte(it, 10.5f, apres = 5f) }
        }
        val obs = observationsDe(p, personnes)
        if (obs.isNotEmpty()) {
            e.espace(6f)
            e.texte("Observations", 12f, true, 0xFF1B5E20.toInt())
            obs.forEach { e.texte("\u2022 " + it.texte, 9.5f, retrait = 6f, apres = 2f) }
        }
        if (p.notesLibres.isNotBlank()) {
            e.espace(6f)
            e.texte("Notes", 12f, true, 0xFF1B5E20.toInt())
            e.texte(p.notesLibres.trim(), 10f)
        }
    }
}

fun pdfFiche(p: Personne, personnes: List<Personne>, masquerVivants: Boolean = true): ByteArray {
    val e = EcrivainPdf()
    e.nouvellePage()
    ecrireFiche(e, p, personnes, masquerVivants, true)
    return e.octets()
}

// ------------------------------------------------------------------ Arbre (ascendants)
// Ancetre de rang Sosa k a partir du centre : pere = 2k, mere = 2k+1.
fun ancetresParRang(centre: Personne, personnes: List<Personne>, generations: Int): Map<Int, Personne> {
    val res = LinkedHashMap<Int, Personne>()
    fun monter(p: Personne, k: Int, g: Int) {
        res[k] = p
        if (g >= generations) return
        personneParId(personnes, p.pere)?.let { monter(it, 2 * k, g + 1) }
        personneParId(personnes, p.mere)?.let { monter(it, 2 * k + 1, g + 1) }
    }
    monter(centre, 1, 1)
    return res
}

fun pdfArbre(centre: Personne, personnes: List<Personne>, generations: Int, masquerVivants: Boolean = true): ByteArray {
    val g = generations.coerceIn(2, 6)
    val e = EcrivainPdf(paysage = true)
    e.nouvellePage()
    val anc = ancetresParRang(centre, personnes, g)
    e.dessinerTexte("Arbre de " + nomPdf(centre, masquerVivants) + " \u2014 " + g + " g\u00E9n\u00E9rations", e.marge, e.marge, 13f, true, 0xFF1B5E20.toInt())
    val haut = e.marge + 14f
    val bas = e.hauteur - 30f
    val colL = (e.largeur - e.marge * 2) / g
    val taille = when (g) { 6 -> 6.2f; 5 -> 7.5f; 4 -> 9f; 3 -> 10.5f; else -> 11f }
    // Position verticale du centre de chaque case : la derniere colonne est regulierement
    // espacee ; chaque case d'une colonne precedente est entre ses deux parents.
    val nbDernier = 1 shl (g - 1)
    val pas = (bas - haut) / nbDernier
    fun centreY(k: Int, niveau: Int): Float {
        if (niveau == g) return haut + pas * ((k - nbDernier) + 0.5f)
        return (centreY(2 * k, niveau + 1) + centreY(2 * k + 1, niveau + 1)) / 2f
    }
    for (niveau in 1..g) {
        val premier = 1 shl (niveau - 1)
        for (k in premier until premier * 2) {
            val x = e.marge + (niveau - 1) * colL
            val cy = centreY(k, niveau)
            val p = anc[k]
            if (niveau < g) {
                val cy1 = centreY(2 * k, niveau + 1)
                val cy2 = centreY(2 * k + 1, niveau + 1)
                val xr = x + colL - 6f
                if (anc[2 * k] != null || anc[2 * k + 1] != null) {
                    e.trait(xr, cy, xr + 3f, cy)
                    e.trait(xr + 3f, cy1, xr + 3f, cy2)
                    if (anc[2 * k] != null) e.trait(xr + 3f, cy1, xr + 6f, cy1)
                    if (anc[2 * k + 1] != null) e.trait(xr + 3f, cy2, xr + 6f, cy2)
                }
            }
            if (p == null) continue
            val nom = nomPdf(p, masquerVivants)
            val ann = anneesPdf(p, masquerVivants)
            var l1 = nom
            val maxW = colL - 12f
            while (l1.length > 3 && e.largeurTexte(l1, taille, true) > maxW) l1 = l1.dropLast(1)
            if (l1.length < nom.length) l1 = l1.dropLast(1) + "\u2026"
            e.dessinerTexte(l1, x, cy - 1f, taille, true)
            if (ann.isNotEmpty()) e.dessinerTexte(ann, x, cy + taille, taille - 0.5f, false, 0xFF555555.toInt())
        }
    }
    return e.octets()
}

// ------------------------------------------------------------------ Petit livre de famille
fun pdfLivre(centre: Personne, personnes: List<Personne>, generations: Int, masquerVivants: Boolean = true): ByteArray {
    val g = generations.coerceIn(2, 6)
    val e = EcrivainPdf()
    e.nouvellePage()
    e.espace(200f)
    e.texte("Livre de famille", 30f, true, 0xFF1B5E20.toInt(), apres = 14f)
    e.texte("Ascendance de " + nomPdf(centre, masquerVivants), 18f, apres = 10f)
    e.texte(g.toString() + " g\u00E9n\u00E9rations \u2014 " + java.time.LocalDate.now().year, 12f, couleur = 0xFF555555.toInt())
    val anc = ancetresParRang(centre, personnes, g)
    for (niveau in 1..g) {
        val premier = 1 shl (niveau - 1)
        val dansNiveau = (premier until premier * 2).mapNotNull { k -> anc[k]?.let { k to it } }
        if (dansNiveau.isEmpty()) continue
        e.nouvellePage()
        e.texte("G\u00E9n\u00E9ration " + niveau, 22f, true, 0xFF1B5E20.toInt(), apres = 8f)
        dansNiveau.forEach { (k, p) ->
            e.espace(8f)
            e.texte("Sosa " + k, 9f, false, 0xFF777777.toInt(), apres = 1f)
            ecrireFiche(e, p, personnes, masquerVivants, true, 14f)
        }
    }
    return e.octets()
}
