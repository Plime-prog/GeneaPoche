# Audit de la fusion GEDCOM (v0.253)

*Audit du 2 janvier 2027. Objectif : la fusion ne détruit aucune information généalogique et ne crée aucun lien familial erroné. Le comportement réel a été examiné dans le code (pas seulement la validité syntaxique des fichiers obtenus).*

## 1. Chaîne examinée, fonction par fonction

| Fonction (fichier) | Rôle | Verdict v0.252 |
|---|---|---|
| `importerGedcomRapporte` (`Export.kt`) | lit le fichier, numérote les personnes 1 à n, construit les liens depuis les FAM | identifiants sûrs ; **défaut F1** (identifiant répété) |
| `IndexIdentites.trouver` (`ComparateurGedcom.kt`) | reconnaît une personne déjà présente | **défaut F2** (critique) |
| `fusionnerImportees` (`ImportBase.kt`) | complète, ajoute, remappe les liens | **défauts F3 à F6** |
| `comparerGedcom` | aperçu avant import | même règle que la fusion, donc mêmes défauts |
| `verifierLiens` (`Numerotation.kt`) | répare références orphelines, auto-références, doublons d'enfants, cycles | ne vérifie ni la réciprocité ni le double rattachement (**F5**) |
| `fusionnerSources` (`FusionSources.kt`) | sources et citations sans doublon | conforme (dépend de `idFinal`) |
| `MainActivity.fusionnerBase` | orchestre, enregistre | message « Aucun doublon » trompeur (F2) |

## 2. Défauts constatés et preuves

- **F1 — identifiant répété (perte)** : `indivs[xref] = ind` écrase silencieusement la première fiche quand deux fiches portent le même `@I1@`. *Corrigé* : la seconde est conservée sous une clé distincte.
- **F2 — rapprochement trop faible (fusion abusive, critique)** : la clé était `NOM|PRENOMS` en majuscules, sans normalisation des accents ni des tirets (doublons), et `anneesCompatibles` renvoyait vrai dès qu'une année manquait : deux homonymes sans date étaient fusionnés automatiquement ; des noms vides ou « inconnu » se rapprochaient entre eux ; aucun contrôle du sexe, du décès, des parents ; deux personnes du fichier pouvaient viser la même de la base (auto-parenté possible père/fils homonymes). *Corrigé* : `RapprochementGedcom.kt`.
- **F3 — conflits ignorés** : seuls les champs vides étaient complétés ; une valeur contradictoire du fichier disparaissait sans trace (département, heure, profession, sexe compris). *Corrigé* : valeur de la base conservée, valeur du fichier notée dans la fiche et signalée.
- **F4 — unions perdues** : pour une personne reconnue, seuls `conjoint` (si vide) était repris ; `conjointsSupp`, `unions` (date et lieu du mariage), témoins, signataires étaient perdus, et le nouveau conjoint ajouté pointait vers une personne qui ne le listait pas. *Corrigé*.
- **F5 — liens non réciproques** : `q.pere/mere` posés sans contrôle de cohérence ; enfant inscrit chez un parent seulement si `incoherenceParente` l'acceptait (asymétrie) ; un enfant reconnu pouvait être listé par deux pères. *Corrigé* : `rendreCoherentApresFusion`.
- **F6 — notes perdues** : la note du fichier n'était reprise que si celle de la base était vide. *Corrigé*.
- **F7 — limite résiduelle** : un fichier réimporté dont des personnes n'ont ni date ni famille commune est de nouveau signalé comme « homonyme possible » (jamais fusionné).

## 3. Règles du nouveau moteur

1. Identité exploitable : nom ET prénom non vides, ni « ? » ni « inconnu ».
2. Noms égaux et prénoms compatibles, sans accents, casse ni tirets.
3. Contradiction (sexe, année de naissance, année de décès connus et différents) : jamais rapprochée.
4. **Sûre** : même année de naissance, ou au moins deux concordances (lieu de naissance, année de décès, lieu de décès, parent, conjoint, enfant de même nom) ; un parent de nom différent des deux côtés rend la correspondance incertaine.
5. **Incertaine** : ajoutée comme fiche distincte, avec note et piste du Journal, jamais fusionnée.
6. Une personne de la base n'est rapprochée que d'une personne du fichier.
7. Lieu différent pour une personne sûre : conflit signalé, pas de rétrogradation.

## 4. Risques restants (honnêtes)

- Variantes d'orthographe au-delà des accents, de la casse et des tirets : deux fiches (fusion manuelle à faire), jamais de fusion abusive.
- Rien n'a été mesuré sur téléphone ni sur de gros fichiers réels ; à tester d'abord sur une copie (sauvegarde `.gpbak` avant import).
- La note `[Fusion GEDCOM]` est du texte libre : à relire puis supprimer une fois le conflit tranché.

## 5. Scénarios de non-régression (`FusionGedcomSolideTest`, `ComparateurGedcomTest`)

Identifiants identiques de personnes différentes ; homonymes sans date ; naissances différentes ; accents et tirets ; date sans lieu et lieu sans date ; valeur contradictoire ; fusion répétée ; sexe contradictoire ; second mariage avec réciprocité ; enfant sous deux familles ; père et fils homonymes sans date ; références orphelines ; base vide ; enfant plus âgé que son parent ; noms inexploitables.
