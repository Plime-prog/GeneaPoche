package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.200 : Journal > Recherches > Tableau. Une personne, ses recherches en double entree.
// Tout est prerempli (gris italique = deduit de la fiche, pas encore enregistre) ; toute saisie
// modifie la recherche correspondante du journal : elle est donc partout dans l'application.

private val COLONNES: List<Pair<String, Dp>> = listOf(
    "Résultat" to 62.dp, "Acte" to 46.dp, "Comment ?" to 150.dp, "Commune" to 130.dp, "Registre" to 120.dp, "Période" to 90.dp,
    "Lien" to 110.dp, "Consultation" to 100.dp, "Statut" to 80.dp, "Priorité" to 90.dp, "Notes" to 170.dp
)
private val LARGEUR_LIBELLE = 120.dp
private val HAUTEUR_LIGNE = 27.dp
private val HAUTEUR_TITRE = 24.dp

@Composable
fun EcranTableauRecherches(
    pistes: List<Piste>,
    personnes: List<Personne>,
    sources: List<Source>,
    citations: List<Citation>,
    personneInitiale: Long,
    onAjouter: (Piste) -> Unit,
    onSauver: () -> Unit,
    onOuvrirPersonne: (Long) -> Unit,
    negatives: ModeleNegatives?,
    integre: Boolean = false
) {
    val ctx = LocalContext.current
    val anneeCourante = remember { java.time.LocalDate.now().year }
    var choisieId by remember(personneInitiale) { mutableStateOf(personneInitiale) }
    var recherchePers by remember { mutableStateOf(false) }
    var version by remember { mutableStateOf(0) }
    var edition by remember { mutableStateOf<LigneTab?>(null) }
    val p = personneParId(personnes, choisieId) ?: personnes.firstOrNull { estSosa(it) } ?: personnes.firstOrNull()
    if (p == null) {
        Text("Aucune personne pour le moment.", Modifier.padding(16.dp))
        return
    }
    val lignes = remember(p.id, personnes.size, pistes.size, version) { TableauRecherches.lignes(p, personnes, pistes, anneeCourante) }

    val defV = rememberScrollState()
    val defH = rememberScrollState()
    val hCorps = minOf(HAUTEUR_LIGNE * lignes.size, if (integre) 330.dp else 460.dp)
    val moins15 = TableauRecherches.moinsDe15(p, anneeCourante)
    Column(Modifier.fillMaxWidth().padding(horizontal = if (integre) 0.dp else 8.dp)) {
        if (!integre) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(p.titre(), Modifier.weight(1f), fontWeight = FontWeight.Bold, color = CouleurVertFonce, maxLines = 1, overflow = TextOverflow.Ellipsis)
                TextButton(onClick = { recherchePers = true }) { Text("Changer") }
                TextButton(onClick = { onOuvrirPersonne(p.id) }) { Text("Fiche") }
            }
        }
        Text(
            "Touchez une ligne pour la compléter. Gris : non consulté, vert : trouvé, rouge : rien. Synchronisé avec le journal.",
            fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        // Titres FIGES : seul le corps defile verticalement (les deux colonnes partagent le meme defilement).
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.width(LARGEUR_LIBELLE)) {
                Box(Modifier.height(HAUTEUR_TITRE).fillMaxWidth().background(CouleurVertFonce).padding(horizontal = 4.dp), contentAlignment = Alignment.CenterStart) {
                    Text("Élément", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
                Column(Modifier.height(hCorps).verticalScroll(defV)) {
                    lignes.forEach { l ->
                        val ps = TableauRecherches.piste(l, p, pistes)
                        val r = ps?.resultat.orEmpty()
                        Box(
                            Modifier.height(HAUTEUR_LIGNE).fillMaxWidth()
                                .border(BorderStroke(0.5.dp, CouleurGrisBord))
                                .background(couleurGroupe(l.groupe))
                                .clickable { edition = l }.padding(horizontal = 4.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Text(l.libelle, fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis, color = couleurResultat(r))
                        }
                    }
                }
            }
            Column(Modifier.weight(1f).horizontalScroll(defH)) {
                Row(Modifier.height(HAUTEUR_TITRE).background(CouleurVertFonce)) {
                    COLONNES.forEach { (nom, w) ->
                        Box(Modifier.width(w).height(HAUTEUR_TITRE).padding(horizontal = 4.dp), contentAlignment = Alignment.CenterStart) {
                            Text(nom, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp, maxLines = 1)
                        }
                    }
                }
                Column(Modifier.height(hCorps).verticalScroll(defV)) {
                    lignes.forEach { l ->
                        val ps = TableauRecherches.piste(l, p, pistes)
                        val v = TableauRecherches.valeurs(l, p, personnes, ps, sources, citations)
                        val gris = v.propose
                        val col = couleurResultat(v.resultat)
                        Row(Modifier.height(HAUTEUR_LIGNE).clickable { edition = l }) {
                            val la = TableauRecherches.ligneActe(l)
                            val acteR = la?.let { TableauRecherches.piste(it, p, pistes)?.resultat }.orEmpty()
                            val textes = listOf(
                                if (v.resultat.isEmpty()) "" else TableauRecherches.symboleResultat(v.resultat),
                                if (la == null) "" else if (acteR.isEmpty()) "" else TableauRecherches.symboleResultat(acteR),
                                v.methode.lines().filter { it.isNotBlank() }.joinToString(" · "),
                                communeLisible(v.commune), v.registre, periodeTexte(v.debut, v.fin), v.lien,
                                if (v.consultation > 0L) formaterDateHeure(v.consultation) else "",
                                if (ps == null) "" else libelleStatut(v.statut),
                                if (ps == null) "" else TableauRecherches.symbolePriorite(v.priorite),
                                v.note.trim().replace("\n", " ")
                            )
                            textes.forEachIndexed { i, tx ->
                                Cellule(COLONNES[i].second, tx, gris && i in 3..6, if (i == 1) couleurResultat(acteR) else col)
                            }
                        }
                    }
                }
            }
        }
        // Lignes ajoutables : mariages et enfants (pas avant 15 ans).
        if (!moins15) Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = {
                val cle = "mariage:x" + System.currentTimeMillis()
                onAjouter(nouvellePiste(ctx, p, cle, "Mariage supplémentaire"))
                version++; edition = LigneTab(cle, "Mariage supplémentaire", "mariage", "M", ajoutee = true)
            }) { Text("+ Mariage", fontSize = 12.sp) }
            TextButton(onClick = {
                val cle = "enfant:x" + System.currentTimeMillis()
                onAjouter(nouvellePiste(ctx, p, cle, "Enfant supplémentaire"))
                version++; edition = LigneTab(cle, "Enfant supplémentaire", "enfant", ajoutee = true)
            }) { Text("+ Enfant", fontSize = 12.sp) }
        }
    }

    if (recherchePers) ChoixPersonneTableau(personnes, onChoisir = { choisieId = it.id; recherchePers = false }, onFermer = { recherchePers = false })

    edition?.let { l ->
        val ps = TableauRecherches.piste(l, p, pistes)
        DialogueLigneTableau(
            ligne = l, p = p, personnes = personnes, ps = ps, sources = sources, citations = citations, negatives = negatives,
            acteInit = TableauRecherches.ligneActe(l)?.let { TableauRecherches.piste(it, p, pistes)?.resultat }.orEmpty(),
            avecActe = TableauRecherches.ligneActe(l) != null,
            onEnregistrer = { v, ajouterNegative, acteRes ->
                val maintenant = System.currentTimeMillis()
                val cible = ps ?: nouvellePiste(ctx, p, l.cle, l.libelle).also { onAjouter(it) }
                TableauRecherches.appliquer(cible, v, maintenant)
                if (ajouterNegative && v.resultat == "-" && l.type.isNotEmpty()) {
                    negatives?.ajouter(v.commune, v.debut, v.fin, l.type, v.registre, p.id, v.note)
                }
                TableauRecherches.ligneActe(l)?.let { la ->
                    val pa = TableauRecherches.piste(la, p, pistes)
                    if (pa != null || acteRes.isNotEmpty()) {
                        val ca = pa ?: nouvellePiste(ctx, p, la.cle, la.libelle).also { onAjouter(it) }
                        if (ca.resultat != acteRes) {
                            ca.resultat = acteRes
                            if (acteRes.isNotEmpty() && ca.consultation == 0L) ca.consultation = maintenant
                        }
                    }
                }
                onSauver(); version++; edition = null
            },
            onSupprimerLigne = if (l.ajoutee && ps != null) ({ onSupprimerLigneAjoutee(ps, pistes, onSauver); version++; edition = null }) else null,
            onFermer = { edition = null }
        )
    }
}

// Lignes ajoutees : la piste « tab:... » est retiree de la liste (liste modifiable du journal).
private fun onSupprimerLigneAjoutee(ps: Piste, pistes: List<Piste>, onSauver: () -> Unit) {
    (pistes as? MutableList<Piste>)?.remove(ps)
    onSauver()
}

private fun nouvellePiste(ctx: android.content.Context, p: Personne, cle: String, libelle: String): Piste =
    Piste(
        id = Stockage.prochainId(ctx), texte = libelle + " de " + titreCourt(p), personneId = p.id,
        creation = System.currentTimeMillis(), type = "P", categorie = TableauRecherches.categorie(cle),
        priorite = prioriteParDefaut(p, "")
    )

private fun periodeTexte(d: String, f: String): String = when {
    d.isNotBlank() && f.isNotBlank() -> if (d.trim() == f.trim()) d.trim() else d.trim() + "–" + f.trim()
    d.isNotBlank() -> "dès " + d.trim()
    f.isNotBlank() -> "jusqu'en " + f.trim()
    else -> ""
}

private fun couleurGroupe(g: String): Color = when (g) {
    "identite" -> Color(0xFFF3E5F5)
    "naissance", "bapteme" -> Color(0xFFE3F2FD)
    "mariage" -> Color(0xFFFCE4EC)
    "enfant" -> Color(0xFFFFF8E1)
    "deces", "sepulture" -> Color(0xFFECEFF1)
    else -> Color(0xFFF1F8E9)
}

private fun couleurResultat(r: String): Color = when (r) { "+" -> CouleurVertFonce; "-" -> CouleurRouge; else -> Color(0xFF757575) }

@Composable
private fun Cellule(largeur: Dp, texte: String, propose: Boolean, couleur: Color = Color.Unspecified) {
    Box(
        Modifier.width(largeur).height(HAUTEUR_LIGNE).border(BorderStroke(0.5.dp, CouleurGrisBord)).padding(horizontal = 4.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            texte, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis,
            color = couleur,
            fontStyle = if (propose) androidx.compose.ui.text.font.FontStyle.Italic else androidx.compose.ui.text.font.FontStyle.Normal
        )
    }
}

@Composable
private fun ChoixPersonneTableau(personnes: List<Personne>, onChoisir: (Personne) -> Unit, onFermer: () -> Unit) {
    var q by remember { mutableStateOf("") }
    val cles = remember(personnes.size) { personnes.map { it to RegistreNegatif.communeNormalisee(it.titre()) } }
    val t = RegistreNegatif.communeNormalisee(q)
    val trouvees = if (t.isEmpty()) personnes.filter { estSosa(it) }.take(30) else cles.filter { it.second.contains(t) }.map { it.first }.take(30)
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text("Choisir la personne") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                OutlinedTextField(q, { q = it }, label = { Text("Nom ou prénom") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                trouvees.forEach { x ->
                    Text(
                        (x.numeroAffiche().let { if (it.isNotEmpty()) "$it · " else "" }) + x.titre(),
                        Modifier.fillMaxWidth().heightIn(min = 44.dp).clickable { onChoisir(x) }.padding(vertical = 10.dp)
                    )
                }
            }
        },
        confirmButton = {},
        dismissButton = { TextButton(onClick = onFermer) { Text("Fermer") } }
    )
}

@Composable
private fun DialogueLigneTableau(
    ligne: LigneTab,
    p: Personne,
    personnes: List<Personne>,
    ps: Piste?,
    sources: List<Source>,
    citations: List<Citation>,
    negatives: ModeleNegatives?,
    acteInit: String,
    avecActe: Boolean,
    onEnregistrer: (ValeursLigne, Boolean, String) -> Unit,
    onSupprimerLigne: (() -> Unit)?,
    onFermer: () -> Unit
) {
    val init = remember(ligne.cle, ps?.id) { TableauRecherches.valeurs(ligne, p, personnes, ps, sources, citations) }
    var methode by remember { mutableStateOf(init.methode) }
    var commune by remember { mutableStateOf(init.commune) }
    var registre by remember { mutableStateOf(init.registre) }
    var debut by remember { mutableStateOf(init.debut) }
    var fin by remember { mutableStateOf(init.fin) }
    var lien by remember { mutableStateOf(init.lien) }
    var consultation by remember { mutableStateOf(init.consultation) }
    var resultat by remember { mutableStateOf(init.resultat) }
    var statut by remember { mutableStateOf(init.statut) }
    var priorite by remember { mutableStateOf(init.priorite) }
    var note by remember { mutableStateOf(init.note) }
    var acteRes by remember { mutableStateOf(acteInit) }
    var ajouterNegative by remember { mutableStateOf(true) }
    var erreur by remember { mutableStateOf("") }
    val propositions = remember(commune) { TableauRecherches.methodesProposees(p, sources, citations, commune) }
    val sansCommune = ligne.groupe == "identite"

    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text(ligne.libelle, fontSize = 16.sp) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Résultat", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    FilterChip(selected = resultat == "", onClick = { resultat = "" }, label = { Text("– Non consulté", fontSize = 11.sp, maxLines = 1, softWrap = false) })
                    FilterChip(selected = resultat == "+", onClick = { resultat = "+"; if (consultation == 0L) consultation = System.currentTimeMillis() }, label = { Text("✔ Trouvé", fontSize = 11.sp, maxLines = 1, softWrap = false) })
                    FilterChip(selected = resultat == "-", onClick = { resultat = "-"; if (consultation == 0L) consultation = System.currentTimeMillis() }, label = { Text("❌ Rien", fontSize = 11.sp, maxLines = 1, softWrap = false) })
                }
                if (resultat == "-" && ligne.type.isNotEmpty() && negatives != null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = ajouterNegative, onCheckedChange = { ajouterNegative = it })
                        Text("Ajouter au registre des recherches négatives", fontSize = 12.sp)
                    }
                }
                if (avecActe) {
                    Text("Acte", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        FilterChip(selected = acteRes == "", onClick = { acteRes = "" }, label = { Text("– Non consulté", fontSize = 11.sp, maxLines = 1, softWrap = false) })
                        FilterChip(selected = acteRes == "+", onClick = { acteRes = "+" }, label = { Text("✔ Trouvé", fontSize = 11.sp, maxLines = 1, softWrap = false) })
                        FilterChip(selected = acteRes == "-", onClick = { acteRes = "-" }, label = { Text("❌ Rien", fontSize = 11.sp, maxLines = 1, softWrap = false) })
                    }
                }
                Text("Comment ?", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                OutlinedTextField(methode, { methode = it }, minLines = 2, placeholder = { Text("Une méthode par ligne") }, modifier = Modifier.fillMaxWidth())
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    propositions.forEach { pr ->
                        FilterChip(
                            selected = pr in methode.lines().map { it.trim() },
                            onClick = {
                                val lignesM = methode.lines().map { it.trim() }.filter { it.isNotEmpty() }
                                methode = if (pr in lignesM) lignesM.filter { it != pr }.joinToString("\n") else (lignesM + pr).joinToString("\n")
                                if (lien.isBlank()) lien = TableauRecherches.liensPropose(methode, sources, p).firstOrNull().orEmpty()
                            },
                            label = { Text(pr, maxLines = 1, softWrap = false) }
                        )
                    }
                }
                if (!sansCommune) {
                    Champ("Commune", commune, { commune = it; erreur = "" }, communes = true, onDept = {},
                        erreur = communeAVerifier(commune))
                    if (communeAVerifier(commune)) Text("Commune non reconnue : choisissez-la dans la liste proposée.", fontSize = 11.sp, color = CouleurRouge)
                }
                OutlinedTextField(registre, { registre = it }, label = { Text("Registre (cote, série, tables…)") }, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(debut, { debut = it.take(4); erreur = "" }, label = { Text("Du (année)") }, singleLine = true, modifier = Modifier.weight(1f))
                    OutlinedTextField(fin, { fin = it.take(4); erreur = "" }, label = { Text("Au (année)") }, singleLine = true, modifier = Modifier.weight(1f))
                }
                OutlinedTextField(lien, { lien = it }, label = { Text("Lien ou cote (texte)") }, modifier = Modifier.fillMaxWidth())
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        if (consultation > 0L) "Consulté le " + formaterDateHeure(consultation) else "Jamais consulté",
                        Modifier.weight(1f), fontSize = 12.sp
                    )
                    TextButton(onClick = { consultation = System.currentTimeMillis() }) { Text("Consulté maintenant") }
                    if (consultation > 0L) TextButton(onClick = { consultation = 0L }) { Text("Effacer") }
                }
                Text("Statut", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatutsTache.forEach { (code, nom) -> FilterChip(selected = statut == code, onClick = { statut = code }, label = { Text(nom, fontSize = 11.sp, maxLines = 1, softWrap = false) }) }
                }
                Text("Priorité", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    PrioritesTache.forEach { (code, nom) -> FilterChip(selected = priorite == code, onClick = { priorite = code }, label = { Text(nom, fontSize = 11.sp, maxLines = 1, softWrap = false) }) }
                }
                OutlinedTextField(note, { note = it }, label = { Text("Notes (liées à la recherche et à la fiche)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                if (erreur.isNotEmpty()) Text(erreur, color = CouleurRouge, fontSize = 12.sp)
                if (onSupprimerLigne != null) TextButton(onClick = onSupprimerLigne) { Text("Supprimer cette ligne", color = CouleurRouge) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val v = ValeursLigne(methode, commune, registre, debut, fin, lien, consultation, resultat, statut, priorite, note, false)
                val e = TableauRecherches.controler(v, !sansCommune)
                if (e != null) erreur = e else onEnregistrer(v, ajouterNegative, acteRes)
            }) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onFermer) { Text("Annuler") } }
    )
}
