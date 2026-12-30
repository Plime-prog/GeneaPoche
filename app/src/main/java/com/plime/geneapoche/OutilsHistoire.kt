package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.combinedClickable
import androidx.compose.ui.draw.drawBehind
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.height
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.drawText
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------- Outils historiques (v0.101)
// Calendriers historiques, "Que s'est-il passe cette annee ?", chronologie
// d'une famille (plusieurs personnes juxtaposees) et arbre du chemin de
// parente. Les donnees sont embarquees (Histoire.kt) : 100 % hors ligne.

@Composable
private fun TitreOutilH(titre: String, aide: String) {
    Text(titre, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
    Text(aide, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Spacer(Modifier.height(8.dp))
}

@Composable
private fun CarteH(titre: String, contenu: @Composable () -> Unit) {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, CouleurGrisBord)
    ) {
        Column(Modifier.fillMaxWidth().padding(10.dp)) {
            Text(titre, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 14.sp)
            Spacer(Modifier.height(4.dp))
            contenu()
        }
    }
}

private fun couleurGenre(g: String): Color = when (g) {
    "regime" -> CouleurAccentViolet
    "guerre" -> CouleurAccentRouge
    "loi" -> CouleurAccentBleu
    "genea" -> Color(0xFF00796B)
    else -> CouleurVert
}

private fun dateEvenement(e: EvenementHistorique): String =
    (if (e.jour > 0) e.jour.toString().padStart(2, '0') + "/" else "") +
        (if (e.mois > 0) e.mois.toString().padStart(2, '0') + "/" else "") + e.annee.toString()

// ---------------------------------------------------------------- 1. Calendriers historiques
@Composable
fun OutilHistoire(personnes: List<Personne>, demanderNote: (String, Long) -> Unit) {
    var filtre by remember { mutableStateOf("") }
    var choix by remember { mutableStateOf(false) }
    var idP by remember { mutableStateOf(0L) }
    TitreOutilH(
        "Calendriers historiques",
        "Rep\u00E8res de l'Histoire embarqu\u00E9s (hors ligne), et rapprochement avec les dates des anc\u00EAtres."
    )
    // Rapprochement pour une personne.
    val p = personneParId(personnes, idP)
    OutlinedButton(onClick = { choix = true }, Modifier.fillMaxWidth()) {
        Text("Personne : " + (if (p != null) libelleUnique(p) else "choisir\u2026"))
    }
    if (choix) {
        DialogueChoixPersonne("Personne", personnes, { idP = it.id; choix = false }, { choix = false })
    }
    if (p != null) {
        val phrases = phrasesHistoriquesPersonne(p)
        Spacer(Modifier.height(6.dp))
        if (phrases.isEmpty()) {
            Text("Aucune date compl\u00E8te \u00E0 rapprocher (naissance, mariage, d\u00E9c\u00E8s).", style = MaterialTheme.typography.bodySmall)
        } else {
            phrases.forEach { Text(it, Modifier.padding(vertical = 2.dp), fontWeight = FontWeight.Bold) }
            Spacer(Modifier.height(6.dp))
            Button(onClick = { demanderNote(phrases.joinToString("\n"), p.id) }, Modifier.fillMaxWidth()) {
                Text("Ajouter ce r\u00E9sultat \u00E0 la note de recherche")
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    OutlinedTextField(
        value = filtre, onValueChange = { filtre = it },
        label = { Text("Filtrer (ann\u00E9e ou mot)") }, singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(6.dp))
    val f = sansAccents(filtre.trim()).lowercase()
    val liste = EvenementsHistoriques.filter {
        f.isEmpty() || it.annee.toString().contains(f) || sansAccents(it.titre).lowercase().contains(f)
    }
    if (f.isEmpty()) {
        Text("R\u00E9gimes politiques", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        PeriodesHistoriques.forEach { per ->
            Text(
                per.debut.year.toString() + " \u2013 " + (if (per.fin.year >= 2100) "aujourd'hui" else per.fin.year.toString()) + "  " + per.nom,
                fontSize = 13.sp, modifier = Modifier.padding(vertical = 1.dp)
            )
        }
        Spacer(Modifier.height(8.dp))
    }
    Text("\u00C9v\u00E9nements (" + liste.size.toString() + ")", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
    liste.forEach { e ->
        Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
            Text("\u25CF ", color = couleurGenre(e.genre), fontSize = 12.sp)
            Text(dateEvenement(e) + "  ", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Text(
                e.titre + (if (e.depts.isNotEmpty()) "  (local : " + e.depts.joinToString(", ") + ")" else ""),
                fontSize = 13.sp, modifier = Modifier.weight(1f)
            )
        }
    }
    if (liste.isEmpty()) Text("Aucun \u00E9v\u00E9nement.", style = MaterialTheme.typography.bodySmall)
    Text(
        "Base volontairement courte, \u00E0 enrichir.",
        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(top = 8.dp)
    )
}

// ---------------------------------------------------------------- 3. En même temps (v0.212, ex-« Année »)
private val LARG_CASE = 100f
private val LARG_CARTE = 92f
private val HAUT_CARTE = 46f
private val HAUT_RANG = 90f

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class, androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun OutilEnMemeTemps(
    personnes: List<Personne>,
    personneDefautId: Long,
    onOuvrir: (Long) -> Unit,
    demanderNote: (String, Long) -> Unit
) {
    var baseId by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(personneDefautId) }
    var mode by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(0) }
    var proches by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(true) }
    var enfants by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    var choix by remember { mutableStateOf(false) }
    // v0.215 : synchronisation avec le menu Personnes : la personne ouverte en dernier devient la personne choisie.
    androidx.compose.runtime.LaunchedEffect(personneDefautId) { if (personneDefautId != 0L) baseId = personneDefautId }
    TitreOutilH(
        "En m\u00EAme temps",
        "Qui vivait pendant une p\u00E9riode ? Les ascendants (trois g\u00E9n\u00E9rations) sont reli\u00E9s entre eux ; d\u00E9placer la barre du temps. Seules les personnes ayant au moins une date sont affich\u00E9es."
    )
    val base = personneParId(personnes, baseId)
    // Les variables de periode sont declarees plus bas : le bouton « Sa vie » les pilote via ce drapeau.
    var vieDemandee by remember { mutableStateOf(0) }
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        OutlinedButton(onClick = { choix = true }, Modifier.weight(1f)) {
            Text(base?.let { libelleUnique(it) } ?: "Choisir\u2026", maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
        }
        TextButton(onClick = { vieDemandee++ }) { Text("Sa vie") }
    }
    if (choix) DialogueChoixPersonne("Personne choisie", personnes, { sel -> baseId = sel.id; choix = false }, { choix = false })
    // v0.214 : plus de menu « Sosa 1 a 15 » : toujours « autour de la personne » ; les generations sont celles de la personne choisie.
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        androidx.compose.material3.FilterChip(selected = proches, onClick = { proches = !proches }, label = { Text("Fratrie et conjoints") })
        androidx.compose.material3.FilterChip(selected = enfants, onClick = { enfants = !enfants }, label = { Text("Enfants") })
    }
    val groupe = remember(personnes.size, baseId, mode, proches, enfants) {
        if (base != null) groupeAutour(base, personnes, proches, enfants) else emptyList()
    }
    if (groupe.isEmpty()) {
        Text(
            "Choisir une personne.",
            style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 6.dp)
        )
        return
    }
    val domaine = domaineAnnees(groupe.map { it.personne })
    if (domaine == null) {
        Text("Aucune de ces personnes n'a de date de naissance ou de d\u00E9c\u00E8s.", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 6.dp))
        return
    }
    val reference = base
    val defaut = reference?.let { periodeParDefaut(it) }
    // v0.215 : la barre du temps va au-dela de la vie de la personne (60 ans en arriere et en avant).
    val lo = minOf(domaine.first, defaut?.first ?: domaine.first) - 60
    val hi = maxOf(domaine.second, defaut?.second ?: domaine.second) + 60
    var debut by androidx.compose.runtime.saveable.rememberSaveable(baseId, mode) { mutableStateOf(defaut?.first ?: lo) }
    var fin by androidx.compose.runtime.saveable.rememberSaveable(baseId, mode) { mutableStateOf(defaut?.second ?: hi) }
    val a = debut.coerceIn(lo, hi)
    val b = fin.coerceIn(a, hi)
    androidx.compose.runtime.LaunchedEffect(vieDemandee) { if (vieDemandee > 0 && defaut != null) { debut = defaut.first; fin = defaut.second } }
    var periodeDialogue by remember { mutableStateOf(false) }
    Spacer(Modifier.height(4.dp))
    // v0.215 : appui long sur le titre = saisie manuelle de la periode (plus de champs visibles en permanence).
    Text(
        "P\u00E9riode : $a \u2013 $b", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.combinedClickable(onClick = {}, onLongClick = { periodeDialogue = true }, onLongClickLabel = "Modifier la p\u00E9riode")
    )
    Text("Appui long sur le titre : modifier la p\u00E9riode.", fontSize = 11.sp, color = Color.Gray)
    if (periodeDialogue) {
        var tA by remember { mutableStateOf(a.toString()) }
        var tB by remember { mutableStateOf(b.toString()) }
        AlertDialog(
            onDismissRequest = { periodeDialogue = false },
            title = { Text("P\u00E9riode") },
            text = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(tA, { tA = it.filter { c -> c.isDigit() }.take(4) }, label = { Text("D\u00E9but") }, singleLine = true, modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number))
                    OutlinedTextField(tB, { tB = it.filter { c -> c.isDigit() }.take(4) }, label = { Text("Fin") }, singleLine = true, modifier = Modifier.weight(1f),
                        keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number))
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val x = tA.toIntOrNull(); val y = tB.toIntOrNull()
                    if (x != null && y != null) { debut = minOf(x, y); fin = maxOf(x, y) }
                    periodeDialogue = false
                }) { Text("Valider") }
            },
            dismissButton = { TextButton(onClick = { periodeDialogue = false }) { Text("Annuler") } }
        )
    }
    androidx.compose.material3.RangeSlider(
        value = a.toFloat()..b.toFloat(),
        onValueChange = { r -> debut = Math.round(r.start); fin = Math.round(r.endInclusive) },
        valueRange = lo.toFloat()..hi.toFloat()
    )
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(lo.toString(), fontSize = 11.sp, color = Color.Gray)
        Text(hi.toString(), fontSize = 11.sp, color = Color.Gray)
    }
    // v0.214 : frise de reperes (tous les evenements, pas seulement la naissance).
    var histoireAffichee by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf(false) }
    val deptsFrise = remember(personnes.size) { personnes.map { deptDePersonne(it) }.filter { it.isNotEmpty() }.toSet() }
    val reperes = remember(baseId, personnes.size, histoireAffichee) {
        val l = ArrayList<Repere>()
        reference?.let { l.addAll(reperesPersonnels(it, personnes)) }
        if (histoireAffichee) {
            EvenementsHistoriques.filter { it.depts.isEmpty() || it.depts.any { d -> d in deptsFrise } }
                .forEach { l.add(Repere(it.annee, it.annee * 10000L + it.mois * 100L + it.jour, dateEvenement(it) + "  " + it.titre, "H")) }
            PeriodesHistoriques.forEach { l.add(Repere(it.debut.year, it.debut.year * 10000L + it.debut.monthValue * 100L + it.debut.dayOfMonth, "Changement de r\u00E9gime : " + it.nom + " (" + dateCourte(it.debut) + ")", "H")) }
        }
        l.sortedBy { it.cle }
    }
    var repereChoisi by remember(baseId) { mutableStateOf<Repere?>(null) }
    // v0.215 : zoom au pincement directement sur la frise (jusqu'aux jours) ; fenetre = centre + largeur en annees.
    var vueCentre by remember(baseId) { mutableStateOf((a + b) / 2f) }
    var vueLargeur by remember(baseId) { mutableStateOf(maxOf(1f, (hi - lo).toFloat())) }
    androidx.compose.runtime.LaunchedEffect(a, b) { vueCentre = (a + b) / 2f; vueLargeur = maxOf(1f, ((b - a) * 1.6f).coerceAtLeast(10f)) }
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
        androidx.compose.material3.FilterChip(selected = histoireAffichee, onClick = { histoireAffichee = !histoireAffichee }, label = { Text("Histoire") })
        Text("Pincer la frise pour zoomer", fontSize = 11.sp, color = Color.Gray)
    }
    FriseReperes(
        reperes, vueCentre, vueLargeur, a, b, repereChoisi,
        onVue = { c, l -> vueCentre = c; vueLargeur = l.coerceIn(0.05f, maxOf(1f, (hi - lo).toFloat())) }
    ) { repereChoisi = it }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("\u25CF personnel", fontSize = 11.sp, color = COULEUR_REPERE_P)
        Text("\u25CF d\u00E9duit", fontSize = 11.sp, color = COULEUR_REPERE_D)
        if (histoireAffichee) Text("\u25CF histoire", fontSize = 11.sp, color = COULEUR_REPERE_H)
    }
    repereChoisi?.let { rc ->
        Column(Modifier.fillMaxWidth().padding(vertical = 4.dp).border(BorderStroke(1.dp, CouleurGrisBord)).padding(6.dp)) {
            Text(
                (if (rc.genre == "D") "\u00C9v\u00E9nement d\u00E9duit : " else if (rc.genre == "H") "Histoire : " else "") + rc.texte,
                fontSize = 13.sp
            )
            Row {
                TextButton(onClick = { debut = rc.annee; fin = rc.annee }) { Text("P\u00E9riode = cette ann\u00E9e", fontSize = 12.sp) }
            }
        }
    }
    if (mode == 0 && reference != null && decesInconnu(reference) && defaut != null) {
        Text("D\u00E9c\u00E8s inconnu : la p\u00E9riode par d\u00E9faut s'arr\u00EAte 80 ans apr\u00E8s la naissance (modifiable).", fontSize = 11.sp, color = Color(0xFFE65100))
    }
    // Présents : au moins une date et vivants pendant la période.
    val verdicts = groupe.map { it to vivantEntre(presenceDe(it.personne), a, b) }
    val presents = verdicts.filter { it.second == true }.map { it.first }
    val sansDate = verdicts.count { it.second == null }
    Text(
        presents.size.toString() + " personne" + (if (presents.size > 1) "s" else "") + " en vie entre $a et $b" +
            (if (sansDate > 0) " (" + sansDate + " sans aucune date, non affich\u00E9e" + (if (sansDate > 1) "s" else "") + ")" else ""),
        fontSize = 12.sp, modifier = Modifier.padding(vertical = 4.dp)
    )
    SchemaEnMemeTemps(groupe, presents.map { it.personne.id }.toSet(), reference?.id ?: 0L, a, b, { baseId = it }, onOuvrir)
    Text(
        "Une seule date connue : la vie est suppos\u00E9e d'au plus $DUREE_MAX_VIE ans. \u00AB ~ \u00BB : ann\u00E9e calcul\u00E9e, non saisie ; \u00AB ? \u00BB : inconnue.",
        fontSize = 11.sp, color = CouleurGrisTexte, modifier = Modifier.padding(top = 4.dp)
    )
    if (presents.isNotEmpty()) CarteH("Pr\u00E9sents (" + presents.size + ")") {
        presents.sortedBy { presenceDe(it.personne).naissance ?: Int.MAX_VALUE }.forEach { m ->
            val pr = presenceDe(m.personne)
            val age = pr.naissance?.let { n -> if (n <= a) " \u00B7 " + (a - n).toString() + " ans en $a" else " \u00B7 na\u00EEt en $n" } ?: ""
            Text(
                m.personne.titre() + " (" + libelleDates(m.personne) + ") \u2013 " + m.relation + age,
                fontSize = 13.sp, modifier = Modifier.fillMaxWidth().clickable { onOuvrir(m.personne.id) }.padding(vertical = 3.dp)
            )
        }
    }
    val evts = evenementsPeriode(groupe.map { it.personne }, a, b)
    if (evts.isNotEmpty()) CarteH("\u00C9v\u00E9nements dans la p\u00E9riode (" + evts.size + ")") {
        Text("Toucher un \u00E9v\u00E9nement pour r\u00E9gler la p\u00E9riode sur son ann\u00E9e.", fontSize = 11.sp, color = CouleurGrisTexte)
        evts.take(40).forEach { e ->
            Text(
                e.annee.toString() + "  " + e.texte, fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth().clickable { debut = e.annee; fin = e.annee }.padding(vertical = 3.dp)
            )
        }
    }
    val depts = remember(personnes.size) { personnes.map { deptDePersonne(it) }.filter { it.isNotEmpty() }.toSet() }
    val histoire = EvenementsHistoriques.filter { it.annee in a..b && (it.depts.isEmpty() || it.depts.any { d -> d in depts }) }
    val regimes = PeriodesHistoriques.filter { it.debut.year in a..b }
    if (histoire.isNotEmpty() || regimes.isNotEmpty()) CarteH("Histoire") {
        regimes.forEach { Text("\u25CF Changement de r\u00E9gime : " + it.nom + " (" + dateCourte(it.debut) + ")", fontSize = 13.sp, color = couleurGenre("regime")) }
        histoire.take(30).forEach { e ->
            Text("\u25CF " + dateEvenement(e) + "  " + e.titre + (if (e.depts.isNotEmpty()) " (local)" else ""), fontSize = 13.sp, color = couleurGenre(e.genre))
        }
        if (histoire.size > 30) Text("\u2026 et " + (histoire.size - 30) + " autres", fontSize = 12.sp)
    }
    Spacer(Modifier.height(6.dp))
    val note = "En m\u00EAme temps, $a\u2013$b : " + presents.joinToString(" ; ") { it.personne.titre() + " (" + libelleDates(it.personne) + ")" }
    Button(onClick = { demanderNote(note, 0L) }, Modifier.fillMaxWidth()) { Text("Ajouter ce r\u00E9sultat \u00E0 la note de recherche") }
}

// Schéma : ascendants en pyramide (père à gauche, mère à droite) reliés à leurs enfants, unions marquées ⚭.
@Composable
@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
private fun SchemaEnMemeTemps(groupe: List<Participant>, visibles: Set<Long>, centreId: Long, a: Int, b: Int, onChoisir: (Long) -> Unit, onOuvrir: (Long) -> Unit) {
    val maxRang = groupe.maxOf { it.rang }
    val ligne0 = groupe.filter { it.rang == 0 }.sortedBy { if (it.genreExtra == "fratrie") 0 else if (it.genreExtra == "") 1 else 2 }
    val places = maxOf(1 shl maxRang, ligne0.size)
    val largeur = places * LARG_CASE
    val hauteur = (maxRang + 1) * HAUT_RANG + 14f
    fun x(m: Participant): Float =
        if (m.rang == 0) {
            val i = ligne0.indexOf(m)
            largeur / 2f + (i - (ligne0.size - 1) / 2f) * LARG_CASE
        } else abscisseAscendant(m.n, largeur)
    fun y(m: Participant): Float = (maxRang - m.rang) * HAUT_RANG
    val parN = groupe.filter { it.n > 0 }.associateBy { it.n }
    val dessinees = groupe.filter { it.personne.id in visibles }
    val gris = Color(0xFF8D8D8D)
    androidx.compose.foundation.layout.Box(
        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
    ) {
        androidx.compose.foundation.layout.Box(Modifier.width(largeur.dp).height(hauteur.dp)) {
            androidx.compose.foundation.Canvas(Modifier.width(largeur.dp).height(hauteur.dp)) {
                val d = density
                fun trait(x1: Float, y1: Float, x2: Float, y2: Float) =
                    drawLine(gris, androidx.compose.ui.geometry.Offset(x1 * d, y1 * d), androidx.compose.ui.geometry.Offset(x2 * d, y2 * d), strokeWidth = 1.6f * d)
                val ecart = HAUT_RANG - HAUT_CARTE
                // filiation : enfants (rang 0 = choisie et fratrie, ou ascendants) vers le couple parental
                groupe.filter { (it.rang == 0 && it.genreExtra != "conjoint") || (it.n in 1..7) }.forEach { c ->
                    if (c.personne.id !in visibles) return@forEach
                    val nParent = if (c.rang == 0) 1 else c.n
                    val pere = parN[2 * nParent]?.takeIf { it.personne.id in visibles }
                    val mere = parN[2 * nParent + 1]?.takeIf { it.personne.id in visibles }
                    if (pere == null && mere == null) return@forEach
                    val xc = x(c)
                    val hautEnfant = y(c)
                    val basParent = (pere ?: mere)!!.let { y(it) + HAUT_CARTE }
                    val jy = basParent + ecart * 0.35f
                    val my = basParent + ecart * 0.7f
                    val xs = listOfNotNull(pere, mere).map { x(it) }
                    xs.forEach { trait(it, basParent, it, jy) }
                    if (xs.size == 2) trait(xs[0], jy, xs[1], jy)
                    val xm = xs.sum() / xs.size
                    trait(xm, jy, xm, my)
                    trait(xm, my, xc, my)
                    trait(xc, my, xc, hautEnfant)
                }
                // unions : la personne choisie et ses conjoints (crochet sous les cartes)
                val centre = groupe.firstOrNull { it.rang == 0 && it.genreExtra == "" && it.personne.id == centreId }
                if (centre != null && centre.personne.id in visibles) {
                    groupe.filter { it.genreExtra == "conjoint" && it.personne.id in visibles }.forEach { c ->
                        val bas = y(centre) + HAUT_CARTE
                        trait(x(centre), bas, x(centre), bas + 7f)
                        trait(x(centre), bas + 7f, x(c), bas + 7f)
                        trait(x(c), bas + 7f, x(c), bas)
                    }
                }
            }
            // ⚭ au centre de chaque couple parental dont les deux membres sont présents
            parN.keys.filter { it % 2 == 0 && it in 2..14 }.forEach { nPere ->
                val pere = parN[nPere]; val mere = parN[nPere + 1]
                if (pere != null && mere != null && pere.personne.id in visibles && mere.personne.id in visibles) {
                    Text(
                        "\u26AD", fontSize = 12.sp, color = CouleurGrisTexte,
                        modifier = Modifier.offset(x = ((x(pere) + x(mere)) / 2f - 6f).dp, y = (y(pere) + HAUT_CARTE + (HAUT_RANG - HAUT_CARTE) * 0.35f - 9f).dp)
                    )
                }
            }
            dessinees.forEach { m ->
                val estCentre = m.personne.id == centreId && m.rang == 0 && m.genreExtra == ""
                Column(
                    Modifier
                        .offset(x = (x(m) - LARG_CARTE / 2f).dp, y = y(m).dp)
                        .width(LARG_CARTE.dp).height(HAUT_CARTE.dp)
                        .clip(androidx.compose.foundation.shape.RoundedCornerShape(8.dp))
                        .background(Color.White)
                        // v0.214 : remplissage = part de la periode [a, b] vecue par la personne (suit les curseurs).
                        .drawBehind {
                            val f = fractionCommune(presenceDe(m.personne), a, b)
                            if (f > 0f) drawRect(if (estCentre) Color(0xFF81C784) else Color(0xFFC8E6C9), size = androidx.compose.ui.geometry.Size(size.width * f, size.height))
                        }
                        .border(BorderStroke(if (estCentre) 2.dp else 1.dp, if (estCentre) CouleurVertFonce else CouleurGrisBord), androidx.compose.foundation.shape.RoundedCornerShape(8.dp))
                        // toucher = choisir cette personne ; appui long = ouvrir sa fiche
                        .combinedClickable(onClick = { onChoisir(m.personne.id) }, onLongClick = { onOuvrir(m.personne.id) })
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(m.personne.titre(), fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 2, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis, lineHeight = 11.sp)
                    Text(libelleDates(m.personne), fontSize = 11.sp, color = CouleurGrisTexte, maxLines = 1)
                }
            }
        }
    }
}

// ---------------------------------------------------------------- 4. Chronologie d'une famille
@Composable
fun OutilFamille(personnes: List<Personne>, demanderNote: (String, Long) -> Unit) {
    var ids by remember { mutableStateOf(listOf(0L, 0L, 0L)) }
    var choix by remember { mutableStateOf(-1) }
    TitreOutilH(
        "Chronologie d'une famille",
        "Choisir une personne (puis jusqu'\u00E0 deux autres) : leurs \u00E9v\u00E9nements sont juxtapos\u00E9s par ann\u00E9e, les incoh\u00E9rences apparaissent en rouge."
    )
    for (i in 0..2) {
        val p = personneParId(personnes, ids[i])
        OutlinedButton(onClick = { choix = i }, Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
            Text("Personne " + (i + 1).toString() + (if (i > 0) " (facultative)" else "") + " : " + (if (p != null) libelleUnique(p) else "choisir\u2026"))
        }
    }
    if (choix >= 0) {
        DialogueChoixPersonne(
            "Personne " + (choix + 1).toString(), personnes,
            { sel -> ids = ids.toMutableList().also { it[choix] = sel.id }; choix = -1 },
            { choix = -1 }
        )
    }
    val choisies = ids.mapNotNull { personneParId(personnes, it) }
    if (choisies.isEmpty()) return
    val chronos = choisies.map { chronologieFamille(it, personnes) }
    val annees = chronos.flatMap { c -> c.map { it.annee } }.toSortedSet().toList()
    Spacer(Modifier.height(8.dp))
    // En-tetes
    Row(Modifier.fillMaxWidth()) {
        Spacer(Modifier.width(44.dp))
        choisies.forEach { p ->
            Text(p.titre(), Modifier.weight(1f).padding(horizontal = 2.dp), fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
        }
    }
    var nbAlertes = 0
    var note = "Chronologie : " + choisies.joinToString(" / ") { it.titre() }
    annees.forEachIndexed { idx, a ->
        if (idx > 0) {
            Row(Modifier.fillMaxWidth()) {
                Text("\u2502", Modifier.width(44.dp), color = CouleurGrisClair, fontSize = 12.sp)
            }
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
            Text(a.toString(), Modifier.width(44.dp), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            chronos.forEach { c ->
                Column(Modifier.weight(1f).padding(horizontal = 2.dp)) {
                    c.filter { it.annee == a }.forEach { e ->
                        val rouge = e.alerte.isNotEmpty()
                        if (rouge) nbAlertes++
                        Text(
                            (if (rouge) "\u26A0 " else "") + e.libelle + (if (rouge) " (" + e.alerte + ")" else ""),
                            fontSize = 12.sp,
                            color = if (rouge) CouleurRouge else Color.Unspecified
                        )
                    }
                }
            }
        }
    }
    chronos.forEachIndexed { i, c ->
        note += "\n" + choisies[i].titre() + " :"
        c.forEach { e -> note += "\n  " + e.annee.toString() + " " + e.libelle + (if (e.alerte.isNotEmpty()) " [" + e.alerte + "]" else "") }
    }
    Spacer(Modifier.height(8.dp))
    Text(
        if (nbAlertes == 0) "Aucune incoh\u00E9rence \u00E9vidente d\u00E9tect\u00E9e." else nbAlertes.toString() + " incoh\u00E9rence(s) \u00E0 v\u00E9rifier.",
        fontWeight = FontWeight.Bold, color = if (nbAlertes == 0) CouleurVertFonce else CouleurRouge
    )
    Spacer(Modifier.height(6.dp))
    Button(onClick = { demanderNote(note, choisies[0].id) }, Modifier.fillMaxWidth()) {
        Text("Ajouter ce r\u00E9sultat \u00E0 la note de recherche")
    }
}

// ---------------------------------------------------------------- 2. Arbre du chemin de parente
// Affiche le chemin entre deux personnes : les anc\u00EAtres au bord gauche,
// les descendants de plus en plus d\u00E9cal\u00E9s vers la droite.
@Composable
fun CheminParenteArbre(personnes: List<Personne>, x: Long, y: Long, communs: List<Long>) {
    val chemin = remember(personnes.size, x, y) { cheminParente(x, y, personnes) }
    if (chemin.size < 2) return
    // Niveau cumule : +1 en montant vers un parent, -1 en descendant.
    val niveaux = ArrayList<Int>()
    var n = 0
    chemin.forEachIndexed { i, e ->
        if (i > 0) {
            if (e.lien == "parent") n++ else if (e.lien == "enfant") n--
        }
        niveaux.add(n)
    }
    val maxN = niveaux.maxOrNull() ?: 0
    CarteH("Chemin de parent\u00E9") {
        chemin.forEachIndexed { i, e ->
            val p = personneParId(personnes, e.personneId)
            val decalage = ((maxN - niveaux[i]) * 18).dp
            if (i > 0) {
                val prec = personneParId(personnes, chemin[i - 1].personneId)
                val lien = when (e.lien) {
                    "parent" -> if (prec?.sexe == "F") "\u2191 fille de" else if (prec?.sexe == "M") "\u2191 fils de" else "\u2191 enfant de"
                    "enfant" -> if (prec?.sexe == "F") "\u2193 m\u00E8re de" else if (prec?.sexe == "M") "\u2193 p\u00E8re de" else "\u2193 parent de"
                    else -> if (prec?.sexe == "F") "\u26AD \u00E9pouse de" else if (prec?.sexe == "M") "\u26AD \u00E9poux de" else "\u26AD conjoint de"
                }
                val decPrec = ((maxN - niveaux[i - 1]) * 18).dp
                Row(Modifier.fillMaxWidth().padding(start = if (decPrec < decalage) decPrec else decalage)) {
                    Text("\u2502 ", color = CouleurGrisClair)
                    Text(lien, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Row(Modifier.fillMaxWidth().padding(start = decalage), verticalAlignment = Alignment.CenterVertically) {
                Text("\u25CF ", color = if (e.personneId in communs) CouleurRouge else CouleurVertFonce, fontSize = 12.sp)
                Text(p?.titre() ?: "?", fontSize = 13.sp, fontWeight = if (i == 0 || i == chemin.size - 1) FontWeight.Bold else FontWeight.Normal)
                if (e.personneId in communs) Text("  (anc\u00EAtre commun)", fontSize = 11.sp, color = CouleurRouge)
            }
        }
    }
}

// v0.214 : couleurs des reperes.
private val COULEUR_REPERE_P = CouleurVert
private val COULEUR_REPERE_D = CouleurAccentOrange
private val COULEUR_REPERE_H = CouleurAccentViolet

// Frise : un petit repere par evenement ; la periode [a, b] est ombree ; pincement = zoom (jusqu'aux jours), glissement = deplacement ;
// toucher le repere le plus proche le selectionne (date et detail affiches dessous).
private fun anneeFlottante(r: Repere): Float {
    val an = (r.cle / 10000L).toInt()
    val mois = ((r.cle / 100L) % 100L).toInt()
    val jour = (r.cle % 100L).toInt()
    return an + (if (mois in 1..12) (mois - 1) / 12f else 0f) + (if (jour in 1..31) (jour - 1) / 372f else 0f)
}

private fun etiquetteFenetre(x: Float, largeur: Float): String {
    val an = Math.floor(x.toDouble()).toInt()
    val reste = x - an
    return when {
        largeur > 8f -> an.toString()
        largeur > 0.8f -> String.format(java.util.Locale.FRANCE, "%02d/%d", (reste * 12).toInt() + 1, an)
        else -> String.format(java.util.Locale.FRANCE, "%02d/%02d/%d", (reste * 372 % 31).toInt() + 1, (reste * 12).toInt() + 1, an)
    }
}

@Composable
private fun FriseReperes(
    reperes: List<Repere>, centre: Float, largeurVue: Float, a: Int, b: Int, choisi: Repere?,
    onVue: (Float, Float) -> Unit, onChoisir: (Repere?) -> Unit
) {
    val debut = centre - largeurVue / 2f
    val fin = centre + largeurVue / 2f
    val visibles = reperes.filter { anneeFlottante(it) in debut..fin }
    val vueActuelle = androidx.compose.runtime.rememberUpdatedState(Triple(centre, largeurVue, visibles))
    val mesureur = androidx.compose.ui.text.rememberTextMeasurer()
    androidx.compose.foundation.Canvas(
        Modifier.fillMaxWidth().height(76.dp)
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    val (c, l, _) = vueActuelle.value
                    val nl = l / zoom
                    val dx = -pan.x / size.width.toFloat() * nl
                    onVue(c + dx, nl)
                }
            }
            .pointerInput(Unit) {
                detectTapGestures { o ->
                    val (c, l, vis) = vueActuelle.value
                    val d0 = c - l / 2f
                    val largeur = size.width.toFloat()
                    val cible = vis.minByOrNull { Math.abs(((anneeFlottante(it) - d0) / l) * largeur - o.x) }
                    if (cible != null && Math.abs(((anneeFlottante(cible) - d0) / l) * largeur - o.x) <= 28f) onChoisir(cible) else onChoisir(null)
                }
            }
    ) {
        val w = size.width
        val h = size.height
        fun px(an: Float) = ((an - debut) / largeurVue).coerceIn(0f, 1f) * w
        drawRect(CouleurGrisBord, androidx.compose.ui.geometry.Offset(0f, h / 2f - 1f), androidx.compose.ui.geometry.Size(w, 2f))
        // v0.216 : reperes LEGERS du temps : annees (ou 5, 10, 50 ans) et, apres zoom, mois.
        val pasAn = when { largeurVue > 300f -> 50; largeurVue > 120f -> 20; largeurVue > 50f -> 10; largeurVue > 24f -> 5; largeurVue > 10f -> 2; else -> 1 }
        val styleEt = androidx.compose.ui.text.TextStyle(fontSize = 9.sp, color = Color(0xFF9E9E9E))
        var an0 = (Math.floor(debut.toDouble() / pasAn).toInt()) * pasAn
        while (an0 <= fin) {
            val x = px(an0.toFloat())
            if (an0 >= debut) {
                drawLine(Color(0x22000000), androidx.compose.ui.geometry.Offset(x, 0f), androidx.compose.ui.geometry.Offset(x, h), strokeWidth = 1f)
                drawText(mesureur, an0.toString(), androidx.compose.ui.geometry.Offset(x + 2f, h - 14.sp.toPx()), style = styleEt)
            }
            if (largeurVue <= 3f) {
                for (mo in 1..11) {
                    val xm = px(an0 + mo / 12f)
                    if (an0 + mo / 12f in debut..fin) {
                        drawLine(Color(0x14000000), androidx.compose.ui.geometry.Offset(xm, h * 0.55f), androidx.compose.ui.geometry.Offset(xm, h), strokeWidth = 1f)
                        if (largeurVue <= 1.5f) drawText(mesureur, mo.toString().padStart(2, '0'), androidx.compose.ui.geometry.Offset(xm + 2f, h * 0.55f), style = styleEt)
                    }
                }
            }
            an0 += pasAn
        }
        drawRect(Color(0x3381C784), androidx.compose.ui.geometry.Offset(px(a.toFloat()), 4f), androidx.compose.ui.geometry.Size(maxOf(2f, px(b + 1f) - px(a.toFloat())), h - 8f))
        visibles.forEach { r ->
            val col = when (r.genre) { "H" -> COULEUR_REPERE_H; "D" -> COULEUR_REPERE_D; else -> COULEUR_REPERE_P }
            val y = if (r.genre == "H") h * 0.62f else h * 0.28f
            val sel = choisi != null && choisi.cle == r.cle && choisi.texte == r.texte
            drawCircle(col, radius = if (sel) 9f else 4f, center = androidx.compose.ui.geometry.Offset(px(anneeFlottante(r)), y))
        }
    }
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(etiquetteFenetre(debut, largeurVue), fontSize = 11.sp, color = Color.Gray)
        Text(etiquetteFenetre(fin, largeurVue), fontSize = 11.sp, color = Color.Gray)
    }
}
