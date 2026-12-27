package com.plime.geneapoche

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------- Dialogue d'edition d'une personne
// Sert a la creation et a la modification (appui long sur un bloc de la fiche).
// Champs date/heure/lieu/departement separes pour chaque acte N/B/M/D/S.

@Composable
fun DialogueEdition(
    cible: Personne?,
    idNouvelle: Long,
    onValider: (Personne) -> Unit,
    onAnnuler: () -> Unit,
    onSupprimer: (() -> Unit)? = null,
    // v0.107 : a la CREATION, une personne existante est proposee
    // systematiquement (meme nom, prenoms tolérés, correspondance par les
    // DATES) ; la toucher ouvre sa fiche pour modification au lieu de
    // creer un doublon.
    personnes: List<Personne> = emptyList(),
    onOuvrirExistante: ((Personne) -> Unit)? = null,
    // v0.148 : true = affiche dans la demi-zone basse de la Saisie (l'image reste
    // visible au-dessus) au lieu d'une fenetre.
    enLigne: Boolean = false
) {
    var choixExistante by remember { mutableStateOf(false) }
    var nom by remember(cible?.id) { mutableStateOf(cible?.nom ?: "") }
    var prenoms by remember(cible?.id) { mutableStateOf(cible?.prenoms ?: "") }
    var sexe by remember(cible?.id) { mutableStateOf(cible?.sexe ?: "") }
    var profession by remember(cible?.id) { mutableStateOf(cible?.profession ?: "") }
    var dateNaissance by remember(cible?.id) { mutableStateOf(cible?.dateNaissance ?: "") }
    var heureNaissance by remember(cible?.id) { mutableStateOf(cible?.heureNaissance ?: "") }
    var lieuNaissance by remember(cible?.id) { mutableStateOf(cible?.lieuNaissance ?: "") }
    var deptNaissance by remember(cible?.id) { mutableStateOf(cible?.deptNaissance ?: "") }
    var dateBapteme by remember(cible?.id) { mutableStateOf(cible?.dateBapteme ?: "") }
    var heureBapteme by remember(cible?.id) { mutableStateOf(cible?.heureBapteme ?: "") }
    var lieuBapteme by remember(cible?.id) { mutableStateOf(cible?.lieuBapteme ?: "") }
    var deptBapteme by remember(cible?.id) { mutableStateOf(cible?.deptBapteme ?: "") }
    var dateMariage by remember(cible?.id) { mutableStateOf(cible?.dateMariage ?: "") }
    var heureMariage by remember(cible?.id) { mutableStateOf(cible?.heureMariage ?: "") }
    var lieuMariage by remember(cible?.id) { mutableStateOf(cible?.lieuMariage ?: "") }
    var deptMariage by remember(cible?.id) { mutableStateOf(cible?.deptMariage ?: "") }
    var dateDeces by remember(cible?.id) { mutableStateOf(cible?.dateDeces ?: "") }
    var heureDeces by remember(cible?.id) { mutableStateOf(cible?.heureDeces ?: "") }
    var lieuDeces by remember(cible?.id) { mutableStateOf(cible?.lieuDeces ?: "") }
    var deptDeces by remember(cible?.id) { mutableStateOf(cible?.deptDeces ?: "") }
    var dateSepulture by remember(cible?.id) { mutableStateOf(cible?.dateSepulture ?: "") }
    var heureSepulture by remember(cible?.id) { mutableStateOf(cible?.heureSepulture ?: "") }
    var lieuSepulture by remember(cible?.id) { mutableStateOf(cible?.lieuSepulture ?: "") }
    var deptSepulture by remember(cible?.id) { mutableStateOf(cible?.deptSepulture ?: "") }

    fun construire(): Personne {
        val base = cible?.copy() ?: Personne(id = idNouvelle)
        // Sosa et lateral ne sont jamais saisis : calcules a partir du de cujus.
        base.nom = normaliserNom(nom)
        base.prenoms = normaliserPrenoms(prenoms)
        base.sexe = sexe
        base.profession = profession.trim()
        base.dateNaissance = dateGreg(dateNaissance)
        base.heureNaissance = heureNaissance.trim()
        base.lieuNaissance = lieuNaissance.trim()
        base.deptNaissance = deptNaissance.trim()
        base.dateBapteme = dateGreg(dateBapteme)
        base.heureBapteme = heureBapteme.trim()
        base.lieuBapteme = lieuBapteme.trim()
        base.deptBapteme = deptBapteme.trim()
        base.dateMariage = dateGreg(dateMariage)
        base.heureMariage = heureMariage.trim()
        base.lieuMariage = lieuMariage.trim()
        base.deptMariage = deptMariage.trim()
        base.dateDeces = dateGreg(dateDeces)
        base.heureDeces = heureDeces.trim()
        base.lieuDeces = lieuDeces.trim()
        base.deptDeces = deptDeces.trim()
        base.dateSepulture = dateGreg(dateSepulture)
        base.heureSepulture = heureSepulture.trim()
        base.lieuSepulture = lieuSepulture.trim()
        base.deptSepulture = deptSepulture.trim()
        return base
    }

    val formulaireValide =
        (nom.isNotBlank() || prenoms.isNotBlank()) &&
        listOf(dateNaissance, dateBapteme, dateMariage, dateDeces, dateSepulture).all { dateValide(it) } &&
        listOf(heureNaissance, heureBapteme, heureMariage, heureDeces, heureSepulture).all { heureValide(it) }

    val titreEdition = if (cible == null) "Ajouter une personne" else "Modifier la personne"
    val corps: @Composable () -> Unit = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("Identit\u00E9", fontWeight = FontWeight.Bold)
                Text(
                    "N\u00B0 Sosa et d'Aboville : calcul\u00E9s automatiquement (menu GEDCOM \u2192 D\u00E9finir le de cujus).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Champ("Nom", nom, { nom = it })
                Champ("Pr\u00E9noms", prenoms, { prenoms = it })
                // v0.107 : "s'agit-il d'une personne existante ?" propose
                // systematiquement (nom saisi, prenoms tolérés, DATES).
                if (cible == null && onOuvrirExistante != null &&
                    candidatsCorrespondants(personnes, nom, prenoms, dateNaissance).isNotEmpty()
                ) {
                    OutlinedButton(onClick = { choixExistante = true }, modifier = Modifier.padding(top = 4.dp)) {
                        Text(
                            "D\u00E9j\u00E0 dans la base ? " + candidatsCorrespondants(personnes, nom, prenoms, dateNaissance).size.toString() + " fiche(s) possible(s)",
                            fontSize = 12.sp
                        )
                    }
                }
                // Sexe : F ou M seulement (pas de troisieme choix affiche).
                // Re-toucher la puce selectionnee remet le sexe non renseigne
                // (information manquante, deduite par la couleur verte).
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = sexe == "M", onClick = { sexe = if (sexe == "M") "" else "M" }, label = { Text("M") })
                    FilterChip(selected = sexe == "F", onClick = { sexe = if (sexe == "F") "" else "F" }, label = { Text("F") })
                }
                Champ("Profession", profession, { profession = it })

                Spacer(Modifier.height(10.dp))
                Text("Naissance", fontWeight = FontWeight.Bold)
                Champ("Date (JJ/MM/AAAA)", dateNaissance, { dateNaissance = it }, erreur = !dateValide(dateNaissance), aide = "jj/mm/aaaa, aaaa, date r\u00e9publicaine ou jj/mm/aaaa julien")
                Champ("Heure (HH:mm)", heureNaissance, { heureNaissance = it }, erreur = !heureValide(heureNaissance), aide = "hh:mm")
                Champ("Lieu (commune)", lieuNaissance, { lieuNaissance = it }, communes = true, onDept = { deptNaissance = it })

                Spacer(Modifier.height(10.dp))
                Text("Bapt\u00EAme", fontWeight = FontWeight.Bold)
                Champ("Date", dateBapteme, { dateBapteme = it }, erreur = !dateValide(dateBapteme), aide = "jj/mm/aaaa, aaaa, date r\u00e9publicaine ou jj/mm/aaaa julien")
                Champ("Heure", heureBapteme, { heureBapteme = it }, erreur = !heureValide(heureBapteme), aide = "hh:mm")
                Champ("Lieu", lieuBapteme, { lieuBapteme = it }, communes = true, onDept = { deptBapteme = it })

                Spacer(Modifier.height(10.dp))
                Text("Mariage", fontWeight = FontWeight.Bold)
                Champ("Date", dateMariage, { dateMariage = it }, erreur = !dateValide(dateMariage), aide = "jj/mm/aaaa, aaaa, date r\u00e9publicaine ou jj/mm/aaaa julien")
                Champ("Heure", heureMariage, { heureMariage = it }, erreur = !heureValide(heureMariage), aide = "hh:mm")
                Champ("Lieu", lieuMariage, { lieuMariage = it }, communes = true, onDept = { deptMariage = it })

                Spacer(Modifier.height(10.dp))
                Text("D\u00E9c\u00E8s", fontWeight = FontWeight.Bold)
                Champ("Date", dateDeces, { dateDeces = it }, erreur = !dateValide(dateDeces), aide = "jj/mm/aaaa, aaaa, date r\u00e9publicaine ou jj/mm/aaaa julien")
                Champ("Heure", heureDeces, { heureDeces = it }, erreur = !heureValide(heureDeces), aide = "hh:mm")
                Champ("Lieu", lieuDeces, { lieuDeces = it }, communes = true, onDept = { deptDeces = it })

                Spacer(Modifier.height(10.dp))
                Text("S\u00E9pulture", fontWeight = FontWeight.Bold)
                Champ("Date", dateSepulture, { dateSepulture = it }, erreur = !dateValide(dateSepulture), aide = "jj/mm/aaaa, aaaa, date r\u00e9publicaine ou jj/mm/aaaa julien")
                Champ("Heure", heureSepulture, { heureSepulture = it }, erreur = !heureValide(heureSepulture), aide = "hh:mm")
                Champ("Lieu", lieuSepulture, { lieuSepulture = it }, communes = true, onDept = { deptSepulture = it })
            }
    }
    val boutonEnregistrer: @Composable () -> Unit = {
        TextButton(
            onClick = { onValider(construire()) },
            enabled = formulaireValide
        ) { Text("Enregistrer") }
    }
    val boutonsAnnuler: @Composable () -> Unit = {
        Row {
            if (cible != null && onSupprimer != null) {
                TextButton(onClick = onSupprimer) {
                    Text("Supprimer", color = androidx.compose.ui.graphics.Color(0xFFB23A2E))
                }
            }
            TextButton(onClick = onAnnuler) { Text("Annuler") }
        }
    }
    if (enLigne) {
        Column(Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 4.dp)) {
            Text(titreEdition, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Box(Modifier.weight(1f).fillMaxWidth()) { corps() }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                boutonsAnnuler()
                boutonEnregistrer()
            }
        }
    } else {
        AlertDialog(
            onDismissRequest = onAnnuler,
            title = { Text(titreEdition) },
            text = { corps() },
            confirmButton = { boutonEnregistrer() },
            dismissButton = { boutonsAnnuler() }
        )
    }

    // v0.107 : fenetre des fiches existantes possibles (nom + DATES).
    if (choixExistante && onOuvrirExistante != null) {
        DialogueHomonymes(
            titre = "Personnes existantes",
            candidats = candidatsCorrespondants(personnes, nom, prenoms, dateNaissance),
            onChoisir = { q ->
                choixExistante = false
                onOuvrirExistante!!(q)
            },
            onFermer = { choixExistante = false }
        )
    }
}

// ---------------------------------------------------------------- Saisie d'un nouveau mariage
// Depuis la fiche : cree le bloc Mariage et le conjoint. La verification
// anti-doublon (nom + prenoms) et la synchronisation avec la fiche existante
// sont faites par l'appelant (MainActivity.ajouterMariage).

@Composable
fun DialogueNouveauMariage(
    onValider: (String, String, String, String, String) -> Unit,
    onAnnuler: () -> Unit,
    // v0.107 : fiches existantes proposees systematiquement (nom + DATES).
    personnes: List<Personne> = emptyList()
) {
    var nom by remember { mutableStateOf("") }
    var prenoms by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var commune by remember { mutableStateOf("") }
    var dept by remember { mutableStateOf("") }
    val candidatsMariage = candidatsCorrespondants(personnes, nom, prenoms, "")

    AlertDialog(
        onDismissRequest = onAnnuler,
        title = { Text("Saisir un mariage") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    "Si le conjoint existe d\u00E9j\u00E0 dans la base, sa fiche sera synchronis\u00E9e : aucun doublon ne sera cr\u00E9\u00E9.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Champ("Nom du conjoint", nom, { nom = it })
                Champ("Pr\u00E9noms du conjoint", prenoms, { prenoms = it })
                // v0.107 : "s'agit-il d'une personne existante ?" — meme avec
                // des prenoms differents, la correspondance lit les DATES.
                if (candidatsMariage.isNotEmpty()) {
                    Text(
                        "D\u00E9j\u00E0 dans la base ? Toucher la fiche :",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    candidatsMariage.forEach { q ->
                        Text(
                            libelleUnique(q),
                            Modifier.fillMaxWidth().clickable { nom = q.nom; prenoms = q.prenoms }.padding(vertical = 2.dp),
                            fontSize = 13.sp, lineHeight = 16.sp
                        )
                    }
                }
                Champ("Date du mariage (jj/mm/aaaa, aaaa ou 22 Germinal An II)", date, { date = it }, !dateValide(date), "jj/mm/aaaa, aaaa ou 22 Germinal An II")
                Champ("Commune", commune, { commune = it }, communes = true, onDept = { dept = it })
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onValider(nom.trim(), prenoms.trim(), date.trim(), commune.trim(), dept.trim())
                },
                // v0.91 : une date ancienne hors format ne BLOQUE plus
                // l'enregistrement (elle reste signalee dans le journal).
                enabled = (date.isNotBlank() || commune.isNotBlank() || nom.isNotBlank() || prenoms.isNotBlank())
            ) { Text("Enregistrer") }
        },
        dismissButton = {
            TextButton(onClick = onAnnuler) { Text("Annuler") }
        }
    )
}

// ---------------------------------------------------------------- Saisie d'un nouvel enfant
// Depuis la fiche : cree l'enfant et le rattache. Verification anti-doublon
// et synchronisation par l'appelant (MainActivity.ajouterEnfant).

@Composable
fun DialogueNouvelEnfant(
    onValider: (String, String, String, String) -> Unit,
    onAnnuler: () -> Unit,
    // v0.107 : fiches existantes proposees systematiquement (nom + DATES).
    personnes: List<Personne> = emptyList(),
    // v0.213 : le parent : seules les fiches d'age realiste sont proposees.
    parent: Personne? = null
) {
    var nom by remember { mutableStateOf("") }
    var prenoms by remember { mutableStateOf("") }
    var sexe by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    val candidatsEnfant = candidatsCorrespondants(personnes, nom, prenoms, date)
        .filter { parent == null || (it.id != parent.id && ageRealisteEnfant(parent, it)) }

    AlertDialog(
        onDismissRequest = onAnnuler,
        title = { Text("Saisir un enfant") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    "Si cet enfant existe d\u00E9j\u00E0 dans la base, sa fiche sera synchronis\u00E9e : aucun doublon ne sera cr\u00E9\u00E9.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Champ("Nom", nom, { nom = it })
                Champ("Pr\u00E9noms", prenoms, { prenoms = it })
                // v0.107 : "s'agit-il d'une personne existante ?" — la
                // correspondance est determinee par les DATES.
                if (candidatsEnfant.isNotEmpty()) {
                    Text(
                        "D\u00E9j\u00E0 dans la base ? Toucher la fiche :",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    candidatsEnfant.forEach { q ->
                        Text(
                            libelleUnique(q),
                            Modifier.fillMaxWidth().clickable { nom = q.nom; prenoms = q.prenoms; date = q.dateNaissance }.padding(vertical = 2.dp),
                            fontSize = 13.sp, lineHeight = 16.sp
                        )
                    }
                }
                // Sexe : Garcon ou Fille seulement (pas de troisieme choix affiche).
                // Re-toucher la puce selectionnee remet le sexe non renseigne.
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = sexe == "M", onClick = { sexe = if (sexe == "M") "" else "M" }, label = { Text("Gar\u00E7on") })
                    FilterChip(selected = sexe == "F", onClick = { sexe = if (sexe == "F") "" else "F" }, label = { Text("Fille") })
                }
                Champ("Naissance (jj/mm/aaaa, aaaa ou 22 Germinal An II)", date, { date = it }, !dateValide(date), "jj/mm/aaaa, aaaa ou 22 Germinal An II")
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onValider(nom.trim(), prenoms.trim(), sexe, date.trim()) },
                enabled = (nom.isNotBlank() || prenoms.isNotBlank()) && dateValide(date)
            ) { Text("Enregistrer") }
        },
        dismissButton = {
            TextButton(onClick = onAnnuler) { Text("Annuler") }
        }
    )
}

// v0.90 : le code INSEE reste stocké (export GEDCOM) mais le champ
// l'affiche sans son segment ", 17010" : transformation visuelle
// réversible, le texte saisi n'est jamais modifié.
internal class SansCodeInsee : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val m = RX38.find(text.text)
        if (m == null) return TransformedText(text, OffsetMapping.Identity)
        val debut = m.range.first
        val longueur = m.value.length
        val affiche = text.text.substring(0, debut) + text.text.substring(debut + longueur)
        return TransformedText(AnnotatedString(affiche), object : OffsetMapping {
            override fun originalToTransformed(o: Int): Int =
                if (o <= debut) o else if (o >= debut + longueur) o - longueur else debut
            override fun transformedToOriginal(t: Int): Int =
                if (t <= debut) t else t + longueur
        })
    }
}

@Composable
fun Champ(
    libelle: String,
    valeur: String,
    onChange: (String) -> Unit,
    erreur: Boolean = false,
    aide: String = "",
    // v0.70 : champ ULTRA-COMPACT - cadre mince de ~36 dp au lieu du grand
    // OutlinedTextField (~64 dp) : la saisie tient enfin sur une page.
    modifier: Modifier = Modifier.fillMaxWidth().padding(vertical = 1.dp),
    // Chantier 12.4 (v0.88) : communes = suggestions du COG pendant la
    // frappe ; onDept reçoit le numéro du département de la commune choisie.
    communes: Boolean = false,
    onDept: ((String) -> Unit)? = null,
    // v0.189 : clavier numerique pour les annees des recherches.
    clavier: androidx.compose.foundation.text.KeyboardOptions = androidx.compose.foundation.text.KeyboardOptions.Default,
    // v0.193 : zones de texte (description, notes) dans le MEME cadre que les autres champs ; `lignes` = hauteur mini.
    lignes: Int = 1
) {
    // v0.105 : la liste de suggestions n'existe que champ ACTIF et lieu pas
    // encore choisi ; elle se replie au choix, a la perte du focus, et
    // quand le lieu porte deja son code INSEE.
    var champActif by remember { mutableStateOf(false) }
    Column(modifier) {
        Text(
            libelle,
            fontSize = 11.sp,
            color = if (erreur) CouleurRouge else MaterialTheme.colorScheme.onSurfaceVariant
        )
        BasicTextField(
            value = valeur,
            onValueChange = onChange,
            singleLine = lignes <= 1,
            minLines = lignes.coerceAtLeast(1),
            maxLines = if (lignes <= 1) 1 else 12,
            keyboardOptions = clavier,
            textStyle = TextStyle(fontSize = 14.sp),
            visualTransformation = if (communes) SansCodeInsee() else VisualTransformation.None,
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { champActif = it.isFocused }
                .border(
                    1.dp,
                    if (erreur) CouleurRouge else MaterialTheme.colorScheme.outline,
                    RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 8.dp, vertical = 5.dp)
        )
        if (aide.isNotEmpty()) {
            Text(
                aide,
                fontSize = 9.sp,
                color = if (erreur) CouleurRouge else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        // Chantier 12.4 (v0.88) : suggestions de communes sous le champ.
        if (communes) {
            val ctx = LocalContext.current
            var charge by remember { mutableStateOf(BaseCommunes.pret()) }
            LaunchedEffect(Unit) { BaseCommunes.charger(ctx); charge = true }
            val lieuComplet = lieuDejaChoisi(valeur)
            if (charge && champActif && lieuComplet) {
                Text(
                    "\u2715 Effacer la commune",
                    Modifier.clickable { onChange(""); onDept?.invoke("") }.padding(vertical = 4.dp),
                    fontSize = 11.sp, color = CouleurRouge
                )
            }
            if (charge && champActif && !lieuComplet) {
                val sugg = remember(valeur) { BaseCommunes.suggestions(partieSaisie(valeur)) }
                // v0.206 : anciennes communes (table de reference + conversions de l'utilisateur) et lieux a l'etranger.
                val modeleConv = LocalModeleNegatives.current
                val anciennes = AnciennesCommunes.chercher(partieSaisie(valeur), modeleConv?.anciennes?.toList().orEmpty())
                var etrangerOuvert by remember { mutableStateOf(false) }
                val saisieCommune = partieSaisie(valeur)
                if (sugg.isNotEmpty() || anciennes.isNotEmpty() || saisieCommune.length >= 2) {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
                    ) {
                        sugg.forEach { s ->
                            Text(
                                s.nom + " (" + BaseCommunes.nomDept(s.dept) + ")",
                                Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onChange(insererLieu(valeur, s))
                                        onDept?.invoke(BaseCommunes.numeroDept(s.dept))
                                    }
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                fontSize = 11.sp
                            )
                        }
                        anciennes.forEach { a ->
                            Text(
                                "Ancienne commune : " + a.ancien + " \u2192 " + a.actuel + " (" + BaseCommunes.nomDept(a.dept) + ")",
                                Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onChange(insererLieu(valeur, Commune(a.code, a.ancien, a.dept, "")))
                                        onDept?.invoke(BaseCommunes.numeroDept(a.dept))
                                    }
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                fontSize = 11.sp, color = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (saisieCommune.length >= 2) {
                            Text(
                                (if (etrangerOuvert) "\u25BE " else "\u25B8 ") + "\u00C9tranger : \u00AB " + saisieCommune + " \u00BB hors de France",
                                Modifier.fillMaxWidth().clickable { etrangerOuvert = !etrangerOuvert }.padding(horizontal = 8.dp, vertical = 4.dp),
                                fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary
                            )
                            if (etrangerOuvert) PaysEtrangers.forEach { pays ->
                                Text(
                                    pays,
                                    Modifier.fillMaxWidth().clickable {
                                        onChange(insererLieuEtranger(valeur, pays)); onDept?.invoke("")
                                    }.padding(start = 24.dp, top = 3.dp, bottom = 3.dp),
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


// ---------------------------------------------------------------- Edition d'un bloc d'evenement
// Date, heure, commune, departement et reference de la cote d'archives.
// La validation declenche le controle de coherence et la synchronisation
// cote MainActivity.

@Composable
fun DialogueEditionBloc(
    titre: String,
    dateInit: String,
    heureInit: String,
    communeInit: String,
    deptInit: String,
    refInit: String,
    onValider: (String, String, String, String, String) -> Unit,
    onAnnuler: () -> Unit
) {
    var date by remember(titre, dateInit, heureInit, communeInit, deptInit, refInit) { mutableStateOf(dateInit) }
    var heure by remember(titre, dateInit, heureInit, communeInit, deptInit, refInit) { mutableStateOf(heureInit) }
    var commune by remember(titre, dateInit, heureInit, communeInit, deptInit, refInit) { mutableStateOf(communeInit) }
    var dept by remember(titre, dateInit, heureInit, communeInit, deptInit, refInit) { mutableStateOf(deptInit) }
    var ref by remember(titre, dateInit, heureInit, communeInit, deptInit, refInit) { mutableStateOf(refInit) }

    AlertDialog(
        onDismissRequest = onAnnuler,
        title = { Text(titre) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text("Date (jj/mm/aaaa, aaaa ou 22 Germinal An II)") },
                        isError = !dateValide(date),
                        singleLine = true,
                        supportingText = { Text("jj/mm/aaaa, aaaa ou 22 Germinal An II", style = MaterialTheme.typography.bodySmall) },
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = heure,
                        onValueChange = { heure = it },
                        label = { Text("Heure (hh:mm)") },
                        isError = !heureValide(heure),
                        singleLine = true,
                        supportingText = { Text("hh:mm", style = MaterialTheme.typography.bodySmall) },
                        modifier = Modifier.weight(1f)
                    )
                }
                Champ("Commune", commune, { commune = it }, communes = true, onDept = { dept = it })
                Champ("R\u00E9f\u00E9rence (cote AD)", ref, { ref = it })
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onValider(date.trim(), heure.trim(), commune.trim(), normaliserDept(dept), ref.trim())
                },
                // v0.91 : corriger un acte dont la date ancienne est hors
                // format ne doit plus jamais bloquer l'enregistrement
                // (la date reste signalee en rouge et dans le journal).
                enabled = heureValide(heure)
            ) { Text("Enregistrer") }
        },
        dismissButton = {
            TextButton(onClick = onAnnuler) { Text("Annuler") }
        }
    )
}

// ---------------------------------------------------------------- Saisie d'un parent
// Depuis le bloc Naissance : cree le pere ou la mere. L'appelant verifie
// d'abord si une fiche identique existe (aucun doublon) et rattache l'enfant.

@Composable
fun DialogueNouveauParent(
    role: String,
    onValider: (String, String) -> Unit,
    onAnnuler: () -> Unit,
    // v0.107 : fiches existantes proposees systematiquement (nom + DATES).
    personnes: List<Personne> = emptyList(),
    enfant: Personne? = null
) {
    var nom by remember { mutableStateOf("") }
    var prenoms by remember { mutableStateOf("") }
    val titreDialogue = if (role == "pere") "Saisir le p\u00E8re" else "Saisir la m\u00E8re"
    // v0.201 : un pere = uniquement des hommes existants, une mere = uniquement des femmes.
    val sexeVoulu = if (role == "pere") "M" else "F"
    val candidatsParent = candidatsCorrespondants(personnes, nom, prenoms, "").filter { it.sexe == sexeVoulu && (enfant == null || plusAgeQue(it, enfant)) }

    AlertDialog(
        onDismissRequest = onAnnuler,
        title = { Text(titreDialogue) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    "Si cette personne existe d\u00E9j\u00E0 dans la base, sa fiche existante sera utilis\u00E9e : aucun doublon ne sera cr\u00E9\u00E9.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Champ("Nom", nom, { nom = it })
                Champ("Pr\u00E9noms", prenoms, { prenoms = it })
                // v0.107 : "s'agit-il d'une personne existante ?" — meme avec
                // des prenoms differents, la correspondance lit les DATES.
                if (candidatsParent.isNotEmpty()) {
                    Text(
                        "D\u00E9j\u00E0 dans la base ? Toucher la fiche :",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    candidatsParent.forEach { q ->
                        Text(
                            libelleUnique(q),
                            Modifier.fillMaxWidth().clickable { nom = q.nom; prenoms = q.prenoms }.padding(vertical = 2.dp),
                            fontSize = 13.sp, lineHeight = 16.sp
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onValider(nom.trim(), prenoms.trim()) },
                enabled = nom.isNotBlank() || prenoms.isNotBlank()
            ) { Text("Enregistrer") }
        },
        dismissButton = {
            TextButton(onClick = onAnnuler) { Text("Annuler") }
        }
    )
}

// ---------------------------------------------------------------- Choix ou creation d'un temoin
// Aucun temoin par defaut. On propose d'abord les fiches existantes qui
// correspondent (choix), et l'on ne propose la creation que si aucune fiche
// ne correspond exactement : pas de doublon dans la base.

@Composable
fun DialogueNouveauTemoin(
    personnes: List<Personne>,
    onChoisir: (Long) -> Unit,
    onCreer: (String, String) -> Unit,
    onAnnuler: () -> Unit
) {
    var nom by remember { mutableStateOf("") }
    var prenoms by remember { mutableStateOf("") }
    val motNom = nom.trim()
    val motPrenoms = prenoms.trim()

    // Fiches existantes dont le nom ou les prenoms contiennent la saisie.
    val correspondances = if (motNom.isEmpty() && motPrenoms.isEmpty()) {
        listOf()
    } else {
        personnes.filter { q ->
            // v0.124 : insensible a la casse ET aux accents.
            (motNom.isNotEmpty() && contientSansAccents(q.nom.trim(), motNom)) ||
                (motPrenoms.isNotEmpty() && contientSansAccents(q.prenoms.trim(), motPrenoms))
        }.take(6)
    }
    // Creation proposee seulement si aucune fiche ne correspond exactement.
    val correspondanceExacte = personnes.any { q ->
        cleNom(q.nom) == cleNom(motNom) && clePrenomsNom(q.prenoms) == clePrenomsNom(motPrenoms)
    }
    val creationPossible = (motNom.isNotEmpty() || motPrenoms.isNotEmpty()) && !correspondanceExacte

    AlertDialog(
        onDismissRequest = onAnnuler,
        title = { Text("Ajouter un t\u00E9moin") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Champ("Nom", nom, { nom = it })
                Champ("Pr\u00E9noms", prenoms, { prenoms = it })
                if (correspondances.isNotEmpty()) {
                    Text(
                        "Fiches existantes correspondantes :",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    correspondances.forEach { q ->
                        Text(
                            q.titre(),
                            Modifier.fillMaxWidth()
                                .clickable { onChoisir(q.id) }
                                .padding(vertical = 4.dp),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
                if (creationPossible) {
                    OutlinedButton(
                        onClick = { onCreer(nom.trim(), prenoms.trim()) },
                        modifier = Modifier.padding(top = 6.dp)
                    ) { Text("Cr\u00E9er la fiche") }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onAnnuler) { Text("Fermer") }
        }
    )
}


