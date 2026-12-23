package com.plime.geneapoche

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.draw.clip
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

private val COLONNES = listOf("Rés.", "Acte", "Com.", "Cne", "Reg.", "Pér.", "Lien", "Cons.", "St.", "Pr.")
private val LARGEUR_LIBELLE = 74.dp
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
    integre: Boolean = false,
    onIdentite: (String) -> Unit = {}
) {
    @Suppress("UNUSED_VARIABLE") val signalPistes = SignalPistes.version // v0.213 : se redessine des qu'une recherche change de statut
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

    var ouvrirRec by remember(p.id) { mutableStateOf(false) }
    var ouvrirBS by remember(p.id) { mutableStateOf(false) }
    val moins15 = TableauRecherches.moinsDe15(p, anneeCourante)
    Column(Modifier.fillMaxWidth().padding(horizontal = if (integre) 0.dp else 8.dp)) {
        if (!integre) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(p.titre(), Modifier.weight(1f), fontWeight = FontWeight.Bold, color = CouleurVertFonce, maxLines = 1, overflow = TextOverflow.Ellipsis)
                TextButton(onClick = { recherchePers = true }) { Text("Changer") }
                TextButton(onClick = { onOuvrirPersonne(p.id) }) { Text("Fiche") }
            }
        }
        // v0.205 : titre « Synthèse » avec +Mariage et +Enfant sur la même ligne (pas avant 15 ans).
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text("Synthèse", Modifier.weight(1f), fontWeight = FontWeight.Bold, color = CouleurVertFonce, style = MaterialTheme.typography.titleSmall)
            if (!moins15) {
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
        // v0.210 : plus de tableau en colonnes : une carte par element, avec sa PROVENANCE (voir Provenance.kt).
        val preuves = lignes.map { l -> l to Provenance.preuve(l, p, personnes, sources, citations, TableauRecherches.piste(l, p, pistes)) }
        val bilan = Provenance.bilan(preuves.map { it.second })
        Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf(
                Triple("✔ Prouvé", bilan.prouvees, couleurPreuve(Preuve.PROUVE)),
                Triple("⚠ À prouver", bilan.aProuver, couleurPreuve(Preuve.A_PROUVER)),
                Triple("○ Manquant", bilan.manquantes, couleurPreuve(Preuve.MANQUANT))
            ).forEach { (nom, n, c) ->
                Column(Modifier.weight(1f).clip(RoundedCornerShape(8.dp)).background(c.copy(alpha = 0.12f)).padding(vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(n.toString(), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = c)
                    Text(nom, fontSize = 11.sp, color = c)
                }
            }
        }
        Text(
            "Rien n'est certifié tant qu'aucun acte ni aucune source n'est cité. Toute information déduite, recopiée de Geneanet ou sans source reste provisoire : à prouver. Touchez une ligne pour noter la recherche.",
            fontSize = 11.sp, color = Color(0xFF616161), modifier = Modifier.padding(bottom = 6.dp)
        )
        val memeId = remember(p.id, personnes.size) { Identifiant.memeIdentifiant(p, personnes) }
        Text(
            "Identifiant interne : " + Identifiant.cle(p) + (if (memeId.isNotEmpty()) " — ⚠ même identifiant que " + memeId.take(3).joinToString(", ") { it.titre() + " (fiche " + it.id + ")" } + " : doublon possible" else ""),
            fontSize = 11.sp, color = if (memeId.isNotEmpty()) Color(0xFFE65100) else Color(0xFF616161), modifier = Modifier.padding(bottom = 6.dp)
        )
        // Recensements, bapteme (B) et sepulture (S) sans aucune information ni saisie : une seule ligne les signale.
        val vides = preuves.filter { it.second.etat == Preuve.MANQUANT && TableauRecherches.piste(it.first, p, pistes) == null }
        val nbRec = vides.count { TableauRecherches.genreRepliable(it.first) == "R" }
        val nbBS = vides.count { TableauRecherches.genreRepliable(it.first) == "BS" }
        var resumeRecVu = false
        var resumeBSVu = false
        preuves.forEach { (l, pr) ->
            val ps = TableauRecherches.piste(l, p, pistes)
            val genre = TableauRecherches.genreRepliable(l)
            if (genre != null && ps == null && pr.etat == Preuve.MANQUANT) {
                val ouvert = if (genre == "R") ouvrirRec else ouvrirBS
                val vu = if (genre == "R") resumeRecVu else resumeBSVu
                if (!vu) {
                    if (genre == "R") resumeRecVu = true else resumeBSVu = true
                    val texte = TableauRecherches.texteResume(genre, if (genre == "R") nbRec else nbBS) + (if (ouvert) "" else " : toucher pour afficher")
                    Text(
                        (if (ouvert) "▾ " else "▸ ") + texte, Modifier.fillMaxWidth().padding(vertical = 2.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFF5F5F5))
                            .clickable { if (genre == "R") ouvrirRec = !ouvrirRec else ouvrirBS = !ouvrirBS }.padding(10.dp),
                        fontSize = 12.sp, color = Color.Gray
                    )
                }
                if (!ouvert) return@forEach
            }
            val coul = couleurPreuve(pr.etat)
            Row(
                Modifier.fillMaxWidth().padding(vertical = 2.dp).clip(RoundedCornerShape(8.dp))
                    .border(BorderStroke(1.dp, CouleurBordVert), RoundedCornerShape(8.dp)).background(Color.White)
                    .clickable { edition = l }.height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.width(5.dp).fillMaxHeight().background(coul))
                Column(Modifier.weight(1f).padding(horizontal = 10.dp, vertical = 6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(l.libelle, Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        Text(libellePreuve(pr.etat), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = coul)
                    }
                    if (pr.valeur.isNotEmpty()) Text(pr.valeur, fontSize = 13.sp)
                    Text(
                        (if (pr.etat == Preuve.PROUVE) "Preuve : " else if (pr.etat == Preuve.A_PROUVER) "Provenance : " else "") + pr.origine,
                        fontSize = 11.sp, color = Color(0xFF616161)
                    )
                }
                if (ps != null && pr.etat != Preuve.PROUVE && epinglesVisibles(ps)) Row(Modifier.padding(end = 8.dp), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    Epingle(couleurStatut(ps.statut), 12.dp)
                    Epingle(couleurPriorite(ps.priorite), 12.dp)
                }
            }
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
                if (l.cle == "identite") onIdentite(when (v.resultat) { "+" -> "coche"; "-" -> "croix"; else -> "auto" })
                val cible = ps ?: nouvellePiste(ctx, p, l.cle, l.libelle).also { onAjouter(it) }
                TableauRecherches.appliquer(cible, v, maintenant)
                SignalPistes.bump()
                if (ajouterNegative && v.resultat == "-" && l.type.isNotEmpty()) {
                    negatives?.ajouter(v.commune, v.debut, v.fin, l.type, v.registre, p.id, v.note)
                }
                TableauRecherches.ligneActe(l)?.let { la ->
                    val pa = TableauRecherches.piste(la, p, pistes)
                    if (ajouterNegative && acteRes == "-") negatives?.ajouter(v.commune, v.debut, v.fin, la.type, v.registre, p.id, v.note)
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

private fun couleurPreuve(etat: Int): Color = when (etat) {
    Preuve.PROUVE -> CouleurVertFonce
    Preuve.A_PROUVER -> Color(0xFFE65100)
    else -> Color(0xFF757575)
}

private fun libellePreuve(etat: Int): String = when (etat) {
    Preuve.PROUVE -> "✔ Prouvé"
    Preuve.A_PROUVER -> "⚠ À prouver"
    else -> "○ Manquant"
}

private fun couleurResultat(r: String): Color = when (r) { "+" -> CouleurVertFonce; "-" -> CouleurRouge; else -> Color(0xFF757575) }


@Composable
fun ChoixPersonneTableau(personnes: List<Personne>, onChoisir: (Personne) -> Unit, onFermer: () -> Unit) {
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
                        (x.numeroAffiche().let { if (it.isNotEmpty()) "$it · " else "" }) + libelleUnique(x),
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

    // v0.204 : formulaire COMPACT, tous les champs dans le meme cadre (composant Champ : meme police, meme hauteur).
    val chipsResultat: @Composable (String, (String) -> Unit, Boolean) -> Unit = { valeur, change, avecHorodatage ->
        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            FilterChip(selected = valeur == "", onClick = { change("") }, label = { Text("– Non consulté", fontSize = 10.sp, maxLines = 1, softWrap = false) })
            FilterChip(selected = valeur == "+", onClick = { change("+"); if (avecHorodatage && consultation == 0L) consultation = System.currentTimeMillis() }, label = { Text("✔ Trouvé", fontSize = 10.sp, maxLines = 1, softWrap = false) })
            FilterChip(selected = valeur == "-", onClick = { change("-"); if (avecHorodatage && consultation == 0L) consultation = System.currentTimeMillis() }, label = { Text("❌ Rien", fontSize = 10.sp, maxLines = 1, softWrap = false) })
        }
    }
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text(ligne.libelle, fontSize = 14.sp, maxLines = 2) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text("Résultat", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                chipsResultat(resultat, { resultat = it }, true)
                if (resultat == "-" && ligne.type.isNotEmpty() && negatives != null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = ajouterNegative, onCheckedChange = { ajouterNegative = it })
                        Text("Ajouter au registre des recherches négatives", fontSize = 11.sp)
                    }
                }
                if (avecActe) {
                    Text("Acte", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    chipsResultat(acteRes, { acteRes = it }, false)
                }
                Champ("Comment ? (une méthode par ligne)", methode, { methode = it }, lignes = 2)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    propositions.forEach { pr ->
                        FilterChip(
                            selected = pr in methode.lines().map { it.trim() },
                            onClick = {
                                val lignesM = methode.lines().map { it.trim() }.filter { it.isNotEmpty() }
                                val retire = pr in lignesM
                                methode = if (retire) lignesM.filter { it != pr }.joinToString("\n") else (lignesM + pr).joinToString("\n")
                                // v0.204 : une source choisie remplit Registre, Du, Au et Lien.
                                if (!retire) sources.firstOrNull { libelleSource(it) == pr }?.let { s ->
                                    val c = TableauRecherches.champsDeSource(s)
                                    if (c.registre.isNotEmpty()) registre = c.registre
                                    if (c.debut.isNotEmpty()) debut = c.debut
                                    if (c.fin.isNotEmpty()) fin = c.fin
                                    if (c.lien.isNotEmpty()) lien = c.lien
                                }
                            },
                            label = { Text(pr, fontSize = 10.sp, maxLines = 1, softWrap = false) }
                        )
                    }
                }
                if (!sansCommune) {
                    Champ("Commune", commune, { commune = it; erreur = "" }, communes = true, onDept = {},
                        erreur = communeAVerifier(commune))
                    if (communeAVerifier(commune)) Text("Commune non reconnue : choisissez-la dans la liste proposée.", fontSize = 10.sp, color = CouleurRouge)
                }
                Champ("Registre (cote, série, tables…)", registre, { registre = it })
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Champ("Du (année)", debut, { debut = it.take(4); erreur = "" }, modifier = Modifier.weight(1f).padding(vertical = 1.dp),
                        clavier = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number))
                    Champ("Au (année)", fin, { fin = it.take(4); erreur = "" }, modifier = Modifier.weight(1f).padding(vertical = 1.dp),
                        clavier = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number))
                }
                Champ("Lien ou cote (texte)", lien, { lien = it })
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        if (consultation > 0L) "Consulté le " + formaterDateHeure(consultation) else "Jamais consulté",
                        Modifier.weight(1f), fontSize = 11.sp
                    )
                    TextButton(onClick = { consultation = System.currentTimeMillis() }) { Text("Maintenant", fontSize = 11.sp) }
                    if (consultation > 0L) TextButton(onClick = { consultation = 0L }) { Text("Effacer", fontSize = 11.sp) }
                }
                Text("Statut", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    StatutsTache.forEach { (code, nom) ->
                        FilterChip(selected = statut == code, onClick = { statut = code }, leadingIcon = { Epingle(couleurStatut(code), 10.dp) },
                            label = { Text(nom, fontSize = 10.sp, maxLines = 1, softWrap = false) })
                    }
                }
                Text("Priorité", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    PrioritesTache.forEach { (code, nom) ->
                        FilterChip(selected = priorite == code, onClick = { priorite = code }, leadingIcon = { Epingle(couleurPriorite(code), 10.dp) },
                            label = { Text(nom, fontSize = 10.sp, maxLines = 1, softWrap = false) })
                    }
                }
                Champ("Notes (liées à la recherche et à la fiche)", note, { note = it }, lignes = 2)
                if (erreur.isNotEmpty()) Text(erreur, color = CouleurRouge, fontSize = 11.sp)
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
