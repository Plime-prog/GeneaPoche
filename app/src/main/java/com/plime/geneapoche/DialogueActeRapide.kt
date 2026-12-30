package com.plime.geneapoche

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// v0.175 : saisie rapide « contre la lassitude » : un acte minimal
// (type + personne + date + lieu) est enregistré en quelques secondes
// comme événement libre (type "E", chronologie de la personne), avec
// l'intitulé "à compléter". Aucun champ obligatoire de plus : la
// personne choisit le type, tape quelques lettres, choisit la fiche,
// tape la date, Enregistrer. L'acte définitif reste à saisir plus
// tard dans la fiche (aucun acte n'est stocké dans l'application,
// chantier 12.0). Réutilise enregistrerActe sans aucune modification.
@Composable
fun DialogueActeRapide(
    personnes: List<Personne>,
    onEnregistrer: (ActeSaisie) -> Unit,
    onFermer: () -> Unit
) {
    var type by remember { mutableStateOf("N") }
    var recherche by remember { mutableStateOf("") }
    var cible by remember { mutableStateOf<Personne?>(null) }
    var date by remember { mutableStateOf("") }
    var lieu by remember { mutableStateOf("") }
    var dept by remember { mutableStateOf("") }
    // v0.180 : mariage : conjoint(e) (fiche existante) ; marié et mariée sont déduits des sexes.
    var rechercheC by remember { mutableStateOf("") }
    var conjoint by remember { mutableStateOf<Personne?>(null) }
    val types = listOf(
        "N" to "Naissance", "M" to "Mariage", "D" to "D\u00E9c\u00E8s",
        "S" to "S\u00E9pulture", "B" to "Bapt\u00EAme", "E" to "Autre"
    )
    val candidats = remember(recherche, cible) {
        if (cible != null) emptyList() else candidatsActeRapide(personnes, recherche)
    }
    // Pré-remplissage : la date et le lieu déjà présents dans la fiche (jamais écrasés si vous avez tapé autre chose).
    var preDate by remember { mutableStateOf("") }
    var preLieu by remember { mutableStateOf("") }
    // Conjoint déjà lié à la fiche proposé d'office (modifiable).
    LaunchedEffect(cible, type) {
        conjoint = if (type == "M") cible?.let { conjointPourMariage(it, personnes) } else null
        rechercheC = conjoint?.let { (it.prenoms + " " + it.nom).trim() } ?: ""
    }
    val roles = if (type == "M") { val c0 = cible; val j0 = conjoint; if (c0 != null && j0 != null) rolesMariage(c0, j0) else null } else null
    LaunchedEffect(cible, type, conjoint) {
        val c0 = cible
        val j0 = conjoint
        val r0 = if (type == "M" && c0 != null && j0 != null) rolesMariage(c0, j0) else null
        val triple: Triple<String, String, String>? = when {
            type == "M" && c0 != null && j0 != null ->
                if (r0 != null && couplesLies(r0.marie, r0.mariee)) donneesMariage(r0.marie, r0.mariee) else Triple("", "", "")
            else -> c0?.let { x -> dejaSaisi(x, type)?.let { Triple(it.first, it.second, deptDejaSaisi(x, type)) } }
        }
        val nd = triple?.first ?: ""
        val nl = triple?.second ?: ""
        if (date.isBlank() || date == preDate) date = nd
        if (lieu.isBlank() || lieu == preLieu) lieu = nl
        dept = triple?.third ?: ""
        preDate = nd
        preLieu = nl
    }
    val sexesIncompatibles = type == "M" && cible != null && conjoint != null && roles == null
    val diag = if (type == "M" && roles != null) diagnosticMariageRapide(roles.marie, roles.mariee, date, lieu)
        else if (type == "M" && conjoint != null) null
        else cible?.let { diagnosticActeRapide(it, type, date, lieu) }
    val conjointNonChoisi = type == "M" && rechercheC.isNotBlank() && conjoint == null
    val candidatsC = remember(rechercheC, conjoint, cible) {
        if (type != "M" || conjoint != null || rechercheC.isBlank()) emptyList()
        else filtrerPersonnes(personnes.filter { it.id != cible?.id }, rechercheC).take(6)
    }
    val lieuInvalide = communeAVerifier(lieu)
    AlertDialog(
        onDismissRequest = onFermer,
        title = { Text("Acte rapide", fontWeight = FontWeight.Bold) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    "Acte vu, \u00E0 compl\u00E9ter plus tard dans la fiche",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    types.forEach { (c, l) ->
                        FilterChip(selected = type == c, onClick = { type = c }, label = { Text(l, fontSize = 12.sp, maxLines = 1) })
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = recherche,
                    onValueChange = { recherche = it; cible = null },
                    label = { Text("Personne concern\u00E9e") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                val c = cible
                if (c != null) {
                    Text("Choisie : " + libelleUnique(c), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                } else {
                    candidats.forEach { p ->
                        TextButton(onClick = { cible = p; recherche = (p.prenoms + " " + p.nom).trim() }) {
                            Text(libelleUnique(p), fontSize = 13.sp, maxLines = 1)
                        }
                    }
                    if (recherche.isNotBlank() && candidats.isEmpty()) {
                        Text(
                            "Aucune personne de ce nom : choisir une fiche existante.",
                            fontSize = 12.sp, color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                if (type == "M" && cible != null) {
                    Spacer(Modifier.height(4.dp))
                    OutlinedTextField(
                        value = rechercheC,
                        onValueChange = { rechercheC = it; conjoint = null },
                        label = { Text("Conjoint(e), facultatif") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    val j = conjoint
                    if (j != null) {
                        Text("Choisi(e) : " + libelleUnique(j), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    } else {
                        candidatsC.forEach { q ->
                            TextButton(onClick = { conjoint = q; rechercheC = (q.prenoms + " " + q.nom).trim() }) {
                                Text(libelleUnique(q), fontSize = 13.sp, maxLines = 1)
                            }
                        }
                        if (conjointNonChoisi && candidatsC.isEmpty()) {
                            Text(
                                "Aucune personne de ce nom : choisir une fiche existante ou vider ce champ.",
                                fontSize = 12.sp, color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                    if (sexesIncompatibles) {
                        Text(
                            "Les deux fiches sont du m\u00EAme sexe : un acte de mariage associe un homme et une femme.",
                            fontSize = 12.sp, color = MaterialTheme.colorScheme.error
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date (jj/mm/aaaa)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                Champ(
                    "Lieu (commune, facultatif)", lieu, { lieu = it },
                    erreur = lieuInvalide,
                    aide = if (lieuInvalide) "Choisir une commune dans la liste" else "",
                    communes = true, onDept = { dept = it }
                )
                if (diag != null) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        diag.message, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                        color = if (diag.bloquant) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val p = cible ?: return@TextButton
                    val d = normaliserDate(date.trim())
                    // v0.178 : naissance, mariage, décès, sépulture, baptême = vrai acte (fiche, biographie, chronologie…).
                    if (type == "E") {
                        onEnregistrer(ActeSaisie(type = "E", personneId = p.id, intitule = intituleActeRapide(type), date = d, commune = lieu.trim(), dept = dept))
                    } else if (type == "M" && roles != null) {
                        onEnregistrer(
                            ActeSaisie(
                                type = "M", personneId = roles.marie.id, date = d, commune = lieu.trim(), dept = dept, rapide = true,
                                marieeId = roles.mariee.id, marieeNom = roles.mariee.nom, marieePrenoms = roles.mariee.prenoms
                            )
                        )
                    } else {
                        onEnregistrer(ActeSaisie(type = type, personneId = p.id, date = d, commune = lieu.trim(), dept = dept, rapide = true))
                    }
                    onFermer()
                },
                enabled = cible != null && (date.isNotBlank() || lieu.isNotBlank()) && !lieuInvalide && diag?.bloquant != true && !sexesIncompatibles && !conjointNonChoisi
            ) { Text("Enregistrer") }
        },
        dismissButton = { TextButton(onClick = onFermer) { Text("Annuler") } }
    )
}
