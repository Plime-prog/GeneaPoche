package com.plime.geneapoche

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// v0.230 : AIDE INTEGREE : \u00AB Premiers pas \u00BB (parcours d'un nouvel utilisateur) et GLOSSAIRE (termes de g\u00E9n\u00E9alogie et
// termes propres \u00E0 G\u00E9n\u00E9aPoche). Texte fixe, hors connexion. Chaque d\u00E9finition reprend ce que fait l'application
// (docs/NUMEROTATION.md, CHANGELOG) ; aucune date historique : les rep\u00E8res dat\u00E9s sont dans docs/SOURCES-HISTOIRE.md.

class TermeGlossaire(val terme: String, val definition: String)

val PREMIERS_PAS: List<Pair<String, String>> = listOf(
    "1. D\u00E9marrer" to "Base vide : trois fa\u00E7ons de commencer depuis l'onglet Personnes : cr\u00E9er la premi\u00E8re personne (le de cujus, n\u00B0 Sosa 1), importer un fichier GEDCOM (Heredis, Geneanet\u2026) ou restaurer une sauvegarde .gpbak. \u00C0 l'import, une comparaison pr\u00E9c\u00E8de la fusion.",
    "2. D\u00E9finir le de cujus" to "Param\u00E9trages (ic\u00F4ne en haut) > Base > \u00AB D\u00E9finir le de cujus et son n\u00B0 Sosa \u00BB. La num\u00E9rotation Sosa (ascendants) et d'Aboville (descendants) se calcule seule : rien ne se saisit \u00E0 la main.",
    "3. Saisir" to "Onglet Saisie : \u00AB Personne compl\u00E8te \u00BB, \u00AB Acte rapide \u00BB (quelques champs) ou \u00AB Source \u00BB. Les pastilles de fiabilit\u00E9 distinguent l'acte vu, l'information d\u00E9duite et l'information \u00E0 v\u00E9rifier.",
    "4. Se rep\u00E9rer" to "Onglet Journal : la Synth\u00E8se donne le diagnostic de la base ; \u00AB 5 du jour \u00BB propose chaque jour cinq pistes (1 observation Geneanet, 1 changement de branche, 3 autres recherches) ; \u00AB N\u00E9gatives \u00BB garde en m\u00E9moire les recherches sans r\u00E9sultat ; \u00AB Manques \u00BB liste ce qui manque, par rubrique.",
    "5. Visualiser" to "Onglet Arbre : arbre, \u00E9ventail, sablier, parent\u00E9, histoire, descendance et compl\u00E9tude (avec implexe et consanguinit\u00E9).",
    "6. Utiliser les outils" to "Onglet Outils : calendriers r\u00E9publicain et julien, calculs de dates, parent\u00E9, \u00AB En m\u00EAme temps \u00BB, communes et anciennes communes, archives d\u00E9partementales (liste de d\u00E9partements, sans lien), PDF. Tout fonctionne hors connexion.",
    "7. Prot\u00E9ger les donn\u00E9es" to "Conserver le code PIN et la cl\u00E9 de r\u00E9cup\u00E9ration (\u00E0 imprimer, hors de l'appareil) en lieu s\u00FBr. Faire r\u00E9guli\u00E8rement une sauvegarde chiffr\u00E9e (Param\u00E9trages > Sauvegardes) et la copier hors du t\u00E9l\u00E9phone. Les exports GEDCOM sont en clair, sauf l'export chiffr\u00E9 .gpged."
)

// Ordre alphab\u00E9tique (sans accents ni casse) : v\u00E9rifi\u00E9 par AidePremiersPasTest.
val GLOSSAIRE: List<TermeGlossaire> = listOf(
    TermeGlossaire("5 du jour", "Cinq pistes de recherche propos\u00E9es chaque jour dans le Journal : 1 observation Geneanet, 1 changement de branche et 3 autres recherches."),
    TermeGlossaire("Acte rapide", "Saisie d'un acte en quelques champs (environ 30 secondes) depuis l'onglet Saisie."),
    TermeGlossaire("Ascendant", "Anc\u00EAtre direct d'une personne : parent, grand-parent, arri\u00E8re-grand-parent\u2026"),
    TermeGlossaire("Bloc Geneanet", "Zone de la fiche o\u00F9 recopier \u00E0 la main un texte vu sur Geneanet (auteur, lien en simple texte, informations). L'application n'a aucun acc\u00E8s \u00E0 Internet : le lien n'est jamais ouvert."),
    TermeGlossaire("Calendrier r\u00E9publicain", "Calendrier dont les mois (vend\u00E9miaire, brumaire\u2026) et les ann\u00E9es (an II, an III\u2026) figurent dans les actes de l'\u00E9poque r\u00E9volutionnaire. L'outil Calendrier le convertit en calendrier gr\u00E9gorien et traite aussi les dates juliennes."),
    TermeGlossaire("Changer de branche", "Une des cinq pistes du \u00AB 5 du jour \u00BB : consacrer la recherche \u00E0 une autre branche."),
    TermeGlossaire("Collat\u00E9ral (ou lat\u00E9ral)", "Parent qui ne descend pas directement de la personne mais d'un anc\u00EAtre commun : fr\u00E8re, s\u0153ur, oncle, tante, cousin\u2026"),
    TermeGlossaire("Compl\u00E9tude", "\u00C9cran du menu Arbre : jauges des anc\u00EAtres connus par g\u00E9n\u00E9ration, parents encore \u00E0 rechercher, implexe et consanguinit\u00E9."),
    TermeGlossaire("Consanguinit\u00E9 (coefficient)", "Probabilit\u00E9 que les deux exemplaires d'un m\u00EAme g\u00E8ne d'une personne viennent d'un m\u00EAme anc\u00EAtre (coefficient de Wright). Exemples : 6,25 % pour l'enfant de cousins germains, 25 % pour l'enfant de fr\u00E8re et s\u0153ur. Calcul\u00E9 d'apr\u00E8s les seuls liens enregistr\u00E9s : un anc\u00EAtre commun encore inconnu n'est pas compt\u00E9."),
    TermeGlossaire("Cousin germain", "Enfant du fr\u00E8re ou de la s\u0153ur d'un parent. Deux cousins germains ont deux grands-parents en commun."),
    TermeGlossaire("d'Aboville (num\u00E9rotation)", "Num\u00E9rotation des descendants : l'enfant k de la personne \u00AB x \u00BB porte le num\u00E9ro \u00AB x.k \u00BB, rang\u00E9 par ann\u00E9e de naissance. Un conjoint non apparent\u00E9 porte le num\u00E9ro de son conjoint suivi d'une lettre d'union (6.2.4b : 2e conjoint de la personne 6.2.4)."),
    TermeGlossaire("De cujus", "Personne dont on \u00E9tablit l'ascendance : elle porte le n\u00B0 Sosa 1. Se d\u00E9finit dans Param\u00E9trages > Base."),
    TermeGlossaire("Descendant", "Personne issue d'une autre : enfant, petit-enfant, arri\u00E8re-petit-enfant\u2026"),
    TermeGlossaire("En cours", "Menu du Journal qui regroupe les recherches en cours."),
    TermeGlossaire("\u00C9ventail", "Vue du menu Arbre qui dispose les ascendants en \u00E9ventail sur trois g\u00E9n\u00E9rations."),
    TermeGlossaire("GEDCOM", "Format de fichier d'\u00E9change entre logiciels de g\u00E9n\u00E9alogie (version 5.5.1 ici), lu notamment par Heredis et Geneanet."),
    TermeGlossaire("Gpbak et gpged", "Fichiers chiffr\u00E9s par une phrase secr\u00E8te : .gpbak = sauvegarde compl\u00E8te de l'application ; .gpged = export GEDCOM chiffr\u00E9, qui ne s'ouvre que dans G\u00E9n\u00E9aPoche."),
    TermeGlossaire("Implexe", "Pr\u00E9sence d'un m\u00EAme anc\u00EAtre \u00E0 plusieurs places de l'arbre, \u00E0 la suite de mariages entre parents. Taux d'implexe = places r\u00E9p\u00E9t\u00E9es / places connues. Affich\u00E9 dans Arbre > Compl\u00E9tude."),
    TermeGlossaire("Manques", "Onglet de la fiche et menu du Journal qui listent ce qui manque, par rubrique et par g\u00E9n\u00E9ration."),
    TermeGlossaire("NBMDS", "Naissance, Bapt\u00EAme, Mariage, D\u00E9c\u00E8s, S\u00E9pulture : les cinq types d'actes suivis, rang\u00E9s dans l'ordre g\u00E9n\u00E9alogique."),
    TermeGlossaire("N\u00E9gatives (recherches)", "Registre des recherches sans r\u00E9sultat (commune, p\u00E9riode, type d'acte, registre consult\u00E9). Une recherche enti\u00E8rement couverte n'est plus repropos\u00E9e."),
    TermeGlossaire("Parent\u00E9 (chemin)", "Vue du menu Arbre et outil qui expliquent le lien entre deux personnes de la base (par exemple \u00AB cousine germaine \u00BB)."),
    TermeGlossaire("Pastilles de fiabilit\u00E9", "Pastilles de couleur qui distinguent l'acte vu, l'information d\u00E9duite et l'information \u00E0 v\u00E9rifier."),
    TermeGlossaire("Sablier", "Vue du menu Arbre : les anc\u00EAtres au-dessus de la personne centrale, ses descendants en dessous."),
    TermeGlossaire("Sosa-Stradonitz (num\u00E9rotation)", "Num\u00E9rotation des ascendants \u00E0 partir du de cujus (n\u00B0 1) : le p\u00E8re de la personne n porte le num\u00E9ro 2n et sa m\u00E8re le num\u00E9ro 2n+1."),
    TermeGlossaire("Synth\u00E8se", "Premier menu du Journal, avant Recherches, En cours et Stat.")
)

private fun cleRecherche(s: String): String = sansAccents(s).lowercase().trim()

fun filtrerGlossaire(requete: String): List<TermeGlossaire> {
    val q = cleRecherche(requete)
    if (q.isEmpty()) return GLOSSAIRE
    return GLOSSAIRE.filter { cleRecherche(it.terme).contains(q) || cleRecherche(it.definition).contains(q) }
}

@Composable
fun DialoguePremiersPas(onFermer: () -> Unit) {
    AlertDialog(
        onDismissRequest = { onFermer() },
        title = { Text("Premiers pas") },
        text = {
            Column(Modifier.heightIn(max = 440.dp).verticalScroll(rememberScrollState())) {
                for ((titre, texte) in PREMIERS_PAS) {
                    Text(titre, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 8.dp))
                    Text(texte, style = MaterialTheme.typography.bodyMedium)
                }
            }
        },
        confirmButton = { TextButton(onClick = { onFermer() }) { Text("Fermer") } }
    )
}

@Composable
fun DialogueGlossaire(onFermer: () -> Unit) {
    var requete by remember { mutableStateOf("") }
    val termes = filtrerGlossaire(requete)
    AlertDialog(
        onDismissRequest = { onFermer() },
        title = { Text("Glossaire") },
        text = {
            Column {
                OutlinedTextField(
                    value = requete,
                    onValueChange = { requete = it },
                    label = { Text("Rechercher un terme") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Column(Modifier.heightIn(max = 380.dp).verticalScroll(rememberScrollState())) {
                    if (termes.isEmpty()) Text("Aucun terme trouv\u00E9.", Modifier.padding(top = 8.dp))
                    for (t in termes) {
                        Text(t.terme, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 8.dp))
                        Text(t.definition, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = { onFermer() }) { Text("Fermer") } }
    )
}
