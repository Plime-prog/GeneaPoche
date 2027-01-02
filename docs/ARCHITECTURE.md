# Architecture de GénéaPoche

*Mise à jour : 30 décembre 2026 (v0.255). Document de référence pour les contributeurs ; l'historique fonctionnel est dans [CHANGELOG.md](../CHANGELOG.md).*

## Vue d'ensemble

Application Android mono-module (`:app`), Kotlin + Jetpack Compose (Material 3). Une seule permission Android (`USE_BIOMETRIC`, empreinte/visage, sans réseau), aucune bibliothèque réseau ou de mesure. Données stockées localement, chiffrées. Code dans `app/src/main/java/com/plime/geneapoche/` (112 fichiers, ~34 200 lignes) ; tests JVM dans `app/src/test/…` (105 fichiers, 780 tests).

## Couches

| Couche | Fichiers principaux | Rôle |
|---|---|---|
| Modèles | `Modeles.kt`, `ModeleVue.kt` | `Personne`, `Piste` (journal), événements ; sérialisation JSON champ par champ (pas de réflexion, donc pas de règle R8 spécifique) |
| Stockage et sécurité | `Stockage.kt`, `FichiersSurs.kt`, `EcranPin.kt`, `Sauvegarde.kt` | Clé maître AES-256 liée au PIN (enveloppe et fichiers atomiques dans `FichiersSurs.kt`, testés sur JVM) (PBKDF2 600 000 + AndroidKeyStore), écritures atomiques avec `.bak`/`.tmp`, blocage progressif, sauvegardes `.gpbak` |
| Logique pure (testée) | `LogiqueActe.kt`, `Coherence.kt`, `Numerotation.kt`, `Parente.kt`, `CalculDates.kt`, `CalendrierRepublicain.kt`, `Histoire.kt`, `Statistiques.kt`, `RechercheAvancee.kt`, `Biographie.kt`, `ListesPersonnes.kt`, `ActionsFiches.kt`, `ImportBase.kt`, `Chronologie.kt` (ordre de la chronologie), `RecherchesDuJour.kt` (les 5 du jour) | Règles métier sans dépendance Android : à privilégier pour tout nouveau code |
| Échange | `Export.kt`, `SourcesGedcom.kt` | GEDCOM 5.5.1 (compatible Heredis), balises `_GP*` pour ne rien perdre |
| Interface | `MainActivity.kt`, `DialoguesApp.kt`, `EcranApplication.kt`, `Fiches.kt`, `SaisieActe.kt`, `Journal.kt`, `SourcesUi.kt`, `Edition.kt`, `Outils*.kt`, `Arbre.kt`, `Frise.kt`, … | Écrans Compose ; 6 onglets Personnes / Journal / Arbre / Outils / Sources / Saisie |
| Données embarquées | `app/src/main/assets/communes/` (102 fichiers) | Communes et codes INSEE, hors ligne |

## Format des fichiers chiffrés

- **Stockage interne** : `[12 octets IV][données + tag GCM]`, clé maître en mémoire uniquement pendant le déverrouillage. Fichiers : `personnes.bin`, `journal.bin` (recherches), `sources.bin` (sources et citations), `actes.bin`, et depuis la v0.138 `notes_libres.bin` (bloc Notes de l'onglet Recherches ; inclus dans les sauvegardes `.gpbak` depuis la v0.139, clé `notes`).
- **Sauvegarde `.gpbak` / export `.gpged`** : `[6 octets magie "GPBAK1" ou "GPGED1"][16 octets sel][4 octets itérations, grand-boutiste][12 octets IV][données + tag GCM]`. Depuis la v0.108, les itérations de l'en-tête sont **réellement utilisées** au déchiffrement (bornes acceptées : 100 000 à 2 000 000) ; les nouveaux fichiers en portent 600 000.

## Construction et CI

- **Signature** : clé stable versionnée `app/geneapoche-signature.jks` (v0.140) pour debug et release ; secrets `KEYSTORE_*` prioritaires s'ils existent ; contrôle `apksigner` en CI ; détails et limites dans `docs/SIGNATURE.md`.
- AGP 9.5.3, Kotlin 2.5.0, compileSdk 37.1, targetSdk 36, minSdk 26, JDK 17, Gradle 9.9.4, BOM Compose 2026.12.00.
- Workflow `.github/workflows/apk.yml` : `lintDebug testDebugUnitTest assembleDebug assembleRelease`, artefacts debug et release ; actions épinglées par SHA.
- Le `gradle-wrapper.jar` n'est pas versionné : la CI le régénère (`gradle wrapper`). En local, lancer d'abord la même commande.
- **Release** : pousser une branche `release-X.Y` (ou un tag `vX.Y`) déclenche le job `release`, qui publie `GeneaPoche-vX.Y-release.apk` et `-debug.apk`. L'APK release est signé avec les secrets `KEYSTORE_*` s'ils existent, sinon avec la clé debug.
- Procédure de publication : mettre à jour `versionCode`/`versionName` dans `app/build.gradle.kts`, CHANGELOG, README ; PR vers `main` ; CI verte ; pousser `release-X.Y`.

## Conventions

Voir [CONTRIBUTING.md](../CONTRIBUTING.md). Rappels : jamais de permission, jamais de donnée réelle dans le dépôt, accents en `\uXXXX` dans les fichiers Kotlin.

## Performance : règles pratiques

- Ne jamais trier ni filtrer toute la base directement dans un composable : extraire une fonction pure (voir `ListesPersonnes.kt`), pré-calculer les clés de tri une fois par élément, et ne calculer que ce que l'affichage courant utilise (`by lazy`).
- Toute fonction de diagnostic qui compare chaque personne à toutes les autres doit être réécrite en collectant d'abord les identifiants dans un `HashSet` (O(n)).
- Un test d'équivalence avec l'ancienne implémentation doit accompagner toute optimisation.

## Découpage de MainActivity (en cours)

`AppEcran` (MainActivity.kt) concentre l'état et ≈ 55 fonctions d'actions locales (enregistrer, fusionner, importer, restaurer…) qui capturent cet état. Plan, par petites versions vérifiées en CI :
1. *(fait, v0.111)* dialogues autonomes → `DialoguesApp.kt` ;
2. *(fait, v0.112)* dialogues « de cujus » ;
3. actions → fonctions pures testables : *(fait, v0.113)* suppression avec Annuler et fusion de fiches (`ActionsFiches.kt`) ; *(fait, v0.114)* fusion d'un GEDCOM dans la base (`ImportBase.kt`) ; reste `remplacerBase`, la restauration depuis `.bak` et l'enregistrement d'acte ;
4. écrans (onglets) → fichiers dédiés recevant état et callbacks.
Règle : un déplacement mécanique par version, jamais de changement de logique en même temps.

> Note : la version de Gradle est fixée à **deux endroits** : `gradle/wrapper/gradle-wrapper.properties` et `.github/workflows/apk.yml` (la CI régénère le wrapper). Les changer ensemble.

> Build : Kotlin intégré à AGP (pas de plugin `kotlin.android`), nouveau DSL, `buildscript` épingle KGP/Compose 2.5.0 ; aucune option `android.*=false` de compatibilité (retirées en v0.125).

> Bilan d'étape complet (défauts trouvés, risques restants, actions du propriétaire) : [BILAN-2026-11-17.md](BILAN-2026-11-17.md).

## Ajouts v0.255

- **Fusion GEDCOM retirée de l'interface** (décision du propriétaire après audit de la v0.253, `docs/AUDIT-GEDCOM-DEFAUTS-V0253.md`) : `DialogueImportGedcom` ne propose plus que « Importer » ; `MainActivity` refuse tout import si `personnes` n'est pas vide (`MESSAGE_IMPORT_BASE_NON_VIDE`), aux deux points d'entrée (clair et chiffré) et au clic final. Plus de comparaison avant import.
- **Code conservé, non branché** pour une reprise éventuelle : `ImportBase.kt` (`fusionnerImportees`), `FusionSources.kt`, `RapprochementGedcom.kt`, `ComparateurGedcom.kt`, `MainActivity.fusionnerBase` ; leurs tests restent dans la CI. Toute reprise exige d'abord la correction des défauts IB-01, IB-02, FS-01 à FS-03 de l'audit.

## Ajouts v0.254

- `MainActivity.fusionnerBase` : identifiants attribués par lots de 500 (`Stockage.prochainIds`) ; avant, un `commit()` de préférences par personne ajoutée figeait l'écran plus de 4 s (relevé sur Samsung SM-A325F, v0.253).

## Ajouts v0.253

- `RapprochementGedcom.kt` : **moteur unique** de reconnaissance des personnes d'un GEDCOM déjà présentes (`rapprocher`, `evaluerCorrespondance`), partagé par `ImportBase.kt` (fusion) et `ComparateurGedcom.kt` (aperçu) ; remplace `IndexIdentites`. SÛRE = nom + prénoms compatibles (sans accents ni casse) et même année de naissance, ou au moins deux concordances ; contradiction (sexe, année de naissance, année de décès) = jamais rapprochée ; INCERTAINE = ajoutée comme fiche distincte et signalée.
- `ImportBase.kt` : `fusionnerImportees` réécrite (conflits conservés et notés `[Fusion GEDCOM]`, unions et conjoints multiples repris, témoins et signataires, filiation en conflit non écrasée) ; `rendreCoherentApresFusion` (réciprocité parent/enfant et conjoints, auto-références, références orphelines, cycles) ; `ResultatFusionImport` gagne `aVerifier`, `conflits`, `homonymesPossibles`. `MainActivity.fusionnerBase` crée des pistes « controle ».
- `Export.kt` (lecteur) : un identifiant `@I…@` répété n'écrase plus la première fiche. `FusionGedcomSolideTest`. Audit : [AUDIT-FUSION-GEDCOM.md](AUDIT-FUSION-GEDCOM.md).

## Ajouts v0.252

- `Taches.kt` : `niveauCategorie`, `prioriteSelonClassement`, `appliquerPrioritesSelonClassement` (bascule unique, drapeau `priorites_classement_v252` dans `Stockage.kt`) ; `BilanBase.kt` : `pistesAccessoires`, `EcranAccessoires` ; `Journal.kt` : vue 13 (Accessoires). `ClassementPrioritesTest`.

## Ajouts v0.251

- `Sources.kt` : `Citation` + âge, profession, situation, adresse (JSON rétrocompatible), `renseignementsCitation` ; `SourcesUi.kt` : champs dans `DialogueCitation` ; `Fiches.kt` : citations de la personne dans la chronologie. `CitationRenseignementsTest`.

## Ajouts v0.250

- `Provenance.kt` : `citationRecensement`, `rechercheRecensementFaite` ; ligne « recensement: » prouvée par une citation ; `Journal.kt` : `ouvertes` sans recensement déjà sourcé. `RecensementSourceTest`.

## Ajouts v0.249

- `BilanBase.kt` : `detailsBase` (détail des 6 indicateurs avec origine), `sosaParEtat`, `EcranIndicateurs` ; `Journal.kt` : vues 10 (À confirmer), 11 (À trouver), 12 (Preuves) sous Recherches, bilan aussi sur Manques.

## Ajouts v0.248

- `Taches.kt` : `niveauCinqDuJour` (1 = 6 indicateurs d'un Sosa, 2 = conjoints/enfants/parents d'un Sosa, 3 = observation Geneanet, 0 = exclu) et `restreindreParNiveau` ; `RecherchesDuJour.autresDuJour` : repli limité aux Sosa ; `Journal.kt` applique la restriction.

## Ajouts v0.247

- `BilanBase.kt` : `indicateursBase`, `bilanBaseSosa`, `BlocBilanBase` (Synthèse) ; moteur = `Provenance.preuve`. `BilanBaseTest`.

## Ajouts v0.246

- `MainActivity.sauvegardeAuto` : `buildDocumentUriUsingTree` avant `createDocument` ; nom horodaté à la seconde.

## Ajouts v0.245

- `LogiqueActe.kt` : `plausiblesALActe` (filtre par dates de naissance) ; `SaisieActe.kt` : `personnesPlausibles` alimente le sélecteur et les listes d'homonymes (marié : hommes seulement). `PlausiblesALActeTest`.

## Ajouts v0.244

- `VersionApp.kt` : `nomFichierExport` (repris de la v0.242). `proguard-rules.pro` : `-dontoptimize`.

## Ajouts v0.243

- Aucun : code identique à la v0.241 (retour après le plantage de la v0.242).

## Ajouts v0.242

- `nomFichierExport` (nommage des exports), retiré en v0.243.

## Ajouts v0.241

- `FusionSources.kt` : `fusionnerSources` (sources reconnues par titre + cote + commune, citations remappées et dédupliquées) ; `ResultatFusionImport.idFinal` (ImportBase.kt) ; appel dans `fusionnerBase` (MainActivity.kt). 5 tests.

## Ajouts v0.240

- Code identique à la v0.236 (stabilisée). Les changements d'accessibilité de la v0.237 (`MenuIcones.kt`, `Outils.kt`, `AccessibiliteTest`) sont retirés ; la v0.238 (découpage, encodage) est déjà annulée. Cause du plantage v0.237 non établie.

## Ajouts v0.239

- Retour au code de la v0.237 : `EtatApplication.kt`, `CartesPersonnes.kt` et `EncodageSourcesTest` (v0.238, ci-dessous) **n'existent plus** ; les textes en UTF-8 brut sont revenus. La v0.238 plantait au démarrage (cause à établir).

## Ajouts v0.238

- `EtatApplication.kt` (EnteteGen, BarreOnglets, EtatApplication, ActionsApplication) et `CartesPersonnes.kt` (brancheDe, CartePersonne) extraits d'`EcranApplication.kt` sans changement de code ; textes des sources écrits en `\uXXXX` partout (`EncodageSourcesTest`).

## Ajouts v0.237

- Accessibilité : `BarreIcones` (`MenuIcones.kt`) annonce rôle onglet et état sélectionné, emoji masqués (`clearAndSetSemantics`) ; Boîte à outils (`Outils.kt`) : rôle bouton, emoji muets. `AccessibiliteTest` (2 tests). Icônes emoji conservées (seul `material-icons-core` est embarqué).

## Ajouts v0.236

- `AidePremiersPas.kt` : `EQUIVALENCES_HEREDIS` (17 lignes) et `DialogueEquivalencesHeredis`, entrée dans Paramétrages > Aide ; `docs/EQUIVALENCES-HEREDIS.md` (sources et vérifications). 2 tests.

## Ajouts v0.235

- `docs/INSTALLATION.md` (guide d'installation) ; README, section Installation simplifiée. Aucun code modifié.

## Ajouts v0.234

- Signature : première version réellement signée par la clé privée des secrets (la v0.233, publiée avec un secret vide, est à ignorer). Aucun code modifié.

## Ajouts v0.233

- Signature : l'APK release est signé par la clé privée des secrets GitHub (flux `apk.yml`, inchangé) ; le debug garde la clé du dépôt. Aucun code modifié.

## Ajouts v0.232

- Gradle 9.9.4, `setup-java` 6.3.0, `setup-gradle` 6.5.0 (PR Dependabot fusionnées par le propriétaire). Aucun code modifié.

## Ajouts v0.231

- Dépendances : BOM Compose 2026.12.00, `core-ktx` 1.20.0, `org.json` 20261213 (tests). Aucun code modifié.

## Ajouts v0.230

- `AidePremiersPas.kt` (nouveau) : `PREMIERS_PAS` (7 étapes), `GLOSSAIRE` (26 termes triés sans accents ni casse), `filtrerGlossaire`, `DialoguePremiersPas`, `DialogueGlossaire`. Entrées « Premiers pas » et « Glossaire » dans la rubrique Aide du menu Paramétrages (`EcranApplication.kt`). Texte fixe, aucune date historique.

## Ajouts v0.229

- `MenuPrincipal.kt` (nouveau) : `TitreSectionMenu`. Le menu de l'icône Paramétrages (`EcranApplication.kt`, anciennement « GEDCOM (Heredis) ») est regroupé en rubriques : Échanger (export, import), Sauvegardes (.gpbak, automatique, trois restaurations), Sécurité (code PIN, délai de verrouillage), Base (de cujus), Diagnostic (dernier incident, affiché seulement s'il existe), Zone dangereuse (vider la base, en dernier).
- `BancGrosFichierTest` : `attendreTexte` et `fermerBoiteAnr` (appui sur « Wait » si la boîte « isn't responding » du lanceur de l'émulateur apparaît).
- Écran Personnes vide (premier lancement) : trois boutons, Créer la première personne, Importer un fichier GEDCOM, Restaurer une sauvegarde (.gpbak), avec un rappel de confidentialité.

## Ajouts v0.228

- Nettoyage : 760 lignes de code mort supprimées (fonctions jamais appelées : `OngletTaches`, `CarteRecherche`, `DialogueEditionBloc`, `DialogueNouveauTemoin`, `anomaliesPour`, etc.) ; `MenuDeuxLignes.kt` ne garde que `repartirDeuxLignes` (testée). Points de suspension ASCII remplacés par « … » dans les textes affichés.
- `CoherenceDocumentationTest` : la version (build, README, CHANGELOG, ARCHITECTURE, RESTE-A-FAIRE), le nombre de fichiers principaux et de test, le nombre de tests du RESTE-A-FAIRE, l'ordre de grandeur des lignes (±5 %) et la date de mise à jour doivent concorder avec le code (avant : seul le nombre de tests était vérifié).
- `EcranPin.kt` : phrase erronée (« la recherche d'archives passe par le navigateur ») retirée de l'écran de création du code ; l'application n'a aucun accès à Internet depuis la v0.33.

## Ajouts v0.227

- `Esthetique.kt` : échelle d'espacement commune (2, 4, 8, 12, 16, 24 dp) et d'icônes (16, 20, 24, 32, 40 dp), couleurs d'avertissement (`CouleurAvert*`) et d'accent (`CouleurAccent*`) nommées ; 243 marges, 24 tailles d'icônes et 33 couleurs brutes ramenées à ces valeurs (fichiers à géométrie fixe exclus : arbres, frise, édition, outils d'histoire). `EsthetiqueTest.espacementsIconesEtCouleursUniformes` interdit les valeurs hors échelle.

## Ajouts v0.226

- `Implexe.kt` (nouveau) : `analyserImplexe` (places connues, ancêtres distincts et répétés par génération, taux d'implexe, ancêtres présents plusieurs fois) ; `CalculParente` / `coefficientConsanguinite` (coefficient de Wright par récurrence sur la parenté père-mère, avec mémoire, garde contre les cycles et budget de calcul) ; `pourcentageFrancais`. Affichés dans `EcranCompletude` (VuesArbre2.kt), calcul hors du fil principal. Test : `ImplexeTest` (enfant de frère et sœur 25 %, de cousins germains 6,25 %, de père et fille 25 %).

## Ajouts v0.225

- `Nettoyage.kt` (nouveau) : `analyserNettoyage` (analyse pure) produit un `RapportNettoyage` : corrections d'espaces superflus (seules corrections automatiques, `appliquerNettoyage` ne touche un champ que s'il n'a pas changé depuis l'aperçu) et points à examiner à la main (doublons via `doublonsPotentiels`, dates non reconnues, communes écrites de plusieurs façons, fiches isolées ou sans nom). `DialogueNettoyage` (aperçu, calcul hors du fil principal) ouvert par « Nettoyer la base… » dans la Synthèse du Journal. Test : `NettoyageTest`.

## Ajouts v0.224

- `ComparateurGedcom.kt` (nouveau) : `comparerGedcom` compare le fichier à la base avec la règle de reconnaissance de la fusion (même nom, mêmes prénoms, années de naissance compatibles) et classe chaque personne en nouvelle, identique, complétée ou en conflit (valeur de la base conservée) ; `resumeComparaison` (phrase de synthèse), `DialogueDetailComparaison` (détail, 150 lignes au plus), `IndexIdentites` (recherche par clé, utilisée aussi par `fusionnerImportees`). Affichage dans `DialogueImportGedcom` avant le choix Fusionner ou Remplacer. Test : `ComparateurGedcomTest`.

## Ajouts v0.223

- `GeneanetObservations.kt` : `MemoObsGn` (index, effectifs d'identités, pertinences par bloc, index inverse `preparerInverse`), `GeneanetRelations.kt` : `parPrenomGn`, mémos de `phonNom` et de compatibilité des noms, mémoire de 4 000 blocs. `Journal.kt` : la liste complète des observations n'est recalculée que si les données changent. Menu du thème supprimé (`DialogueTheme`, `Stockage.lireTheme` retirés) : le thème suit le système.

## Ajouts v0.222

- `Export.kt` : index `parId` / `personneParIdImport` et citations regroupées par personne (plus de recherche linéaire par lien). `TachesUi.kt` : `VersionDonnees` (incrémenté à chaque enregistrement) ; `EcranApplication.kt` et `Journal.kt` mémorisent leurs listes sur cette version. `Coherence.kt` : `intervalleDe` mémorisé. `ProfilCalculsTest` : chronomètre et échantillonne les calculs (lignes `MESURE_V159` du journal de la CI).

## Ajouts v0.221

- Titres, boutons texte et contours : `MaterialTheme.colorScheme` (primary, outlineVariant, surfaceContainer*) au lieu de `CouleurVertFonce` et de beiges/verts fixes. Restent fixes : avertissements ambre, couleurs par type d'acte, géographie, priorités.

## Ajouts v0.220

- `Theme.kt` : corps 15 sp, petit texte 13 sp. `MenuIcones.kt` et `Outils.kt` : couleurs du thème (mode sombre), fil d'Ariane 13 sp. `EsthetiqueTest` interdit les couleurs brutes dans ces deux fichiers.

## Ajouts v0.219

- `Esthetique.kt` : gris nommés et charte visuelle (coins 8 / 12 dp, texte 11 sp minimum). `EsthetiqueTest` la garde.

## Ajouts v0.218

- `Export.kt` : `FORME_PLAC_HEREDIS`, `lieuHeredis` (PLAC positionnel, arrondissement en ville + subdivision), `lieuPourExport` (repli sur `lieuGedcom`), détection du format positionnel dans `couperLieu`.
- `GeneanetRelations.kt` / `GeneanetObservations.kt` : symboles °, †, ~ (`naissanceApprox`, `decesApprox`).
- Textes affichés à l'infinitif, gardés par `Revue218Test`.

## Ajouts v0.217

- `GeneanetRelations.kt` : `phonNom` (finales ER/ERT/ERRE et AN/AND/ANT/EN/ENT, accents), `sansParticules`, `nomsCompatibles` (particules ignorées, noms composés). `Edition.kt`, `ArchivesUi.kt`, `NegativesUi.kt` : le code INSEE n'est plus affiché (suggestions par département, `SansCodeInsee` sur le champ) mais reste dans le lieu interne. `ArbreAboville.kt` : bouton « › » de la fiche, à droite de la ligne.

## Ajouts v0.216

- `MenuIcones.kt` : `BarreIcones` (tuiles icône + libellé) et `FilAriane`, utilisés par Journal et Arbre. `GeneanetRelations.kt` : `nomApprochant` / `motDansNom` (variantes d'orthographe d'un nom de famille) et année de naissance entre parenthèses. `ArbreAboville.kt` : lignes Sosa avec le nombre de recherches ouvertes. `ArchivesUi.kt` : anciennes communes par lettre. `OutilsHistoire.kt` : repères d'années et de mois sur la frise.

## Ajouts v0.215

- `Export.kt` : `lieuGedcom` exporte « [précision, ] commune, département » (ni code INSEE ni « France ») ; `couperLieu` et `numeroParNomExact` relisent ce format. `RegistreNegatif.kt` : `segmentsCommune` (contrôle de la commune sur tous les segments).
- `MemoireEcrans.kt` / `EcranApplication.kt` : l'état d'écran survit au verrouillage ; `ManquesFiche.kt` : « Compléments à saisir » replié sous la Synthèse ; `Outils.kt` : accueil par groupes et fil d'Ariane ; `OutilsHistoire.kt` : zoom au pincement sur la frise.

## Ajouts v0.214

- `RecherchesDuJour.kt` : `autresDuJour` (les trois « autres » recherches, en niveaux de repli). `EnMemeTemps.kt` : `Repere`, `reperesPersonnels`, `genreRepere`, `fractionCommune` ; `OutilsHistoire.kt` : frise de repères, période modifiable, remplissage des cases.
- `GeneanetObservations.kt` : `incoherencesAnneesGeneanet` (années Geneanet / base). `Chronologie.kt` : année seule placée après les événements datés ; `Fiches.kt` : `cleDepuisLigne`, citation sous un événement libre.

## Ajouts v0.213

- `TachesUi.kt` : `TexteDeployable` (texte long dépliable), `SignalPistes` (signal global : un changement de statut ou de priorité redessine tous les écrans), `epinglesVisibles`, épingle à anneau blanc.
- `Taches.kt` : `nomAncetres` (G4 trisaïeux, G5 quadrisaïeux). `ListesPersonnes.kt` : `ageRealisteEnfant`. `RegistreNegatif.controleCommune`. `EcranApplication.kt` : `EnteteGen`, barre du bas (fiche puis liste Sosa).

## Ajouts v0.212

- `EnMemeTemps.kt` : logique pure de l'outil « En même temps » (`presenceDe`, `vivantEntre`, `groupeAutour`, `groupeSosa`, `periodeParDefaut`, `domaineAnnees`, `evenementsPeriode`, `abscisseAscendant`). `OutilsHistoire.kt` : `OutilEnMemeTemps` (RangeSlider + schéma Canvas/offsets) remplace `OutilAnnee` ; `EcranOutils` reçoit `personneDefautId` (dernière fiche ouverte).

## Ajouts v0.211

- `Cercle.kt` : cercle des Sosa 1 à 15 (`personneProuvee`, `cercleSosaOuvert`, `pistesDuCercle`) ; `Activite.kt` : `suggererBranches(…, sosaMax)` et `rechercheDeBranchePourLeJour(…, tirage, sosaMax)` ; `ManquesFiche.kt` : « Acte de naissance non rattaché » tient compte de la coche « Enregistré » et de la cible des citations.

## Ajouts v0.210

- `Provenance.kt` : `Preuve` (prouvé / à prouver / manquant), `Provenance.preuve` et `bilan` (logique pure : citation du bon événement ou acte « enregistré » = prouvé ; sinon origine connue : déduite, créée depuis, Geneanet présent, sans source). `TableauUi.kt` : cartes de provenance à la place du tableau en colonnes ; `OngletManques` ajouté dessous (onglet unique « Recherches »).
- `Identifiant.kt` : identifiant interne NOM-PRÉNOMS-ANNÉE, doublons, homonymes (non exporté). `toutesObservationsGeneanet` distingue les homonymes.
- `Taches.kt` : `limiterParGeneration(…, minimum, exclure)` ; `EnCours.kt` : `BlocEnCours.titre`.

## Ajouts v0.209

- `EnCours.kt` : `BlocEnCours`, `BlocsEnCours` (JSON, fusion), `recherchesEnCours`, `recherchesAjoutables`, écran `EcranEnCours` (vue 9 du Journal). Blocs stockés dans `ModeleNegatives.blocsEnCours` (clé JSON `encours` du registre, donc dans `.gpbak`).
- `Taches.kt` : statut « S » (Suspendue), `prioriteSelonRang`, `appliquerPrioritesSelonRang` (bascule unique, drapeau `prioritesRangMigrees`), `limiterParGeneration` (5 du jour).

## Ajouts v0.208

- `Activite.kt` : drapeau `SUIVI_ACTIVITE_ACTIF` (désactivé) ; `ModeleNegatives.suivi` nul tant qu'il est désactivé ; `Incidents.afficherAuDemarrage` (boîte de dialogue native avec la trace de l'arrêt précédent, appelée au début de `MainActivity.onCreate`).

## Ajouts v0.207

- `ManquesFiche.kt` : `sectionsManques` (calcul pur) et `OngletManques` (onglet 3 de la fiche). `Activite.kt` : `SuiviActivite` (ouvertures, modifications ; clé `activite` de `negatives.bin`), `branchesAscendantes`, `suggererBranches`, `rechercheDeBranchePourLeJour` (fonction anti-routine, bloc du Journal et tête des « 5 du jour »).
- `ModeleNegatives.noterActivite` (écriture au plus toutes les 20 s), appelée depuis `EcranApplication` (ouverture de fiche, enregistrement).

## Ajouts v0.206

- `AnciennesCommunes.kt` : `ConversionCommune`, table de référence vérifiée (source et date par entrée), conversions personnelles (clé `anciennes` de `negatives.bin`, donc dans le `.gpbak`), `PaysEtrangers`, `lieuEtranger`, `insererLieuEtranger` ; `Edition.kt` : suggestions « Ancienne commune » et « Étranger » ; `ArchivesUi.kt` : `OutilCommunes`.
- `GeneanetObservations.kt` : `MemoObsGn` (calcul global sans répétition) ; `Journal.kt` : diagnostic en parallèle, observations Geneanet à part (total seul), filtre par épingles (`filtrerParEpingles`, `PuceEpingle`), vue Tâches supprimée.
- `TableauUi.kt` / `TableauRecherches.kt` : `genreRepliable` / `texteResume` (lignes vides repliées), coches sur valeurs déduites. `NotesUi.kt` : `DialogueRattacherNote`.

## Ajouts v0.205

- `MenuDeuxLignes.kt` : menu de pastilles sur deux lignes (Outils, Arbre). `ArchivesUi.kt` : `OutilArchives`, grille des départements ; liens stockés dans `ModeleNegatives.archives` (clé `archives` du fichier `negatives.bin`, donc dans le `.gpbak`), jamais ouverts.
- `TableauRecherches.symboles` / `symboleConfirme` / `negativeConfirmee` : coches calculées sur la saisie uniquement ; `lienEnfant` = acte de naissance (source de type `naissance`). `TableauUi.kt` : titre « Synthèse » avec + Mariage / + Enfant. `Fiches.kt` : liste des recherches supprimée.
- `SourcesUi.kt` : paramètre `notes` (menu Sources | Notes) ; le Journal n'a plus de vue Notes (6 → 1).

## Ajouts v0.204

- `TachesUi.kt` : `Epingle` (statut et priorité, partout), `LigneObservation` et `recherchePourObservation` (catégorie `obs:`, conservée par `completerJournal`) ; `Journal.kt` : 4 recherches du jour affichées + 1 observation Geneanet ; `suggestionsPour` n'émet plus de recherche d'actes non enregistrés (`cleActeNonEnregistre`).
- `TableauRecherches.kt` : `identiteTrouvee` / `resultatIdentite` (coche de la fiche, ou citation enregistrée), `abrege`, `lienEnfant`, `champsDeSource` ; plus de choix Geneanet dans « Comment ? ». `TableauUi.kt` : tableau sans défilement horizontal, un symbole par cellule, formulaire en composants `Champ`.

## Ajouts v0.203

- `Journal.kt` : puce « Tableau » (vue 8) supprimée (une vue 8 mémorisée revient à « Toutes ») ; « 5 du jour » : commentaire retiré, carte « Observations Geneanet » (5 observations en rotation quotidienne, `toutesObservationsGeneanet`). `Taches.kt` : `eligibleCinqDuJour` écarte les recherches d'actes (`*_acte`).

## Ajouts v0.202

- `TableauRecherches.kt` : plus de lignes « Acte de … » ; `ligneActe(l)` donne la piste de l'acte, affichée dans la colonne « Acte » (`TableauUi.kt`, colonnes Résultat puis Acte en tête, Résultat aussi en premier champ du dialogue) ; ligne `militaire` (hommes majeurs) ; `lienParDefaut(groupe, …)` : Geneanet pour « Identité », sinon source de la commune recherchée.
- `ListesPersonnes.kt` : `plusAgeQue` (père / mère plus âgés que l'enfant, année inconnue tolérée), utilisé par `candidatsPourRole` et `DialogueNouveauParent`.
- `GeneanetObservations.kt` : une observation n'est gardée que si elle apporte une information absente de la base (lien déjà présent et même naissance, ou phrase dont toutes les années figurent sur la fiche : ignorées).

## Ajouts v0.201

- `Fiches.kt` : ligne unique « + Geneanet / + Source / + Note liée » (chaque bloc n'est affiché que s'il est renseigné ; `BlocGeneanet(rafraichir, sansBoutonVide)`, `BlocSourcesFiche(demandeAjout, sansBoutonVide)`, `BlocNotesLieesFiche` dans `NotesUi.kt`) ; `evenementsFamille` ajoute décès/veuvage des conjoints ; onglet Recherches : bloc « Synthèse » = `EcranTableauRecherches(integre = true)` (titres figés : deux colonnes partageant le même défilement vertical).
- `TableauRecherches.kt` : « Comment ? » vide par défaut, plus de registre ni de période inventés, `lienParDefaut` (Geneanet, puis source citée, puis source de la commune), `moinsDe15`.
- `GeneanetObservations.kt` : `dejaGeneanet` (la personne a son propre lien : observations des autres fiches masquées), `toutesObservationsGeneanet` (Journal > Synthèse). `Edition.kt` : `DialogueNouveauParent` ne propose que des hommes (père) ou des femmes (mère).

## Ajouts v0.200

- `TableauRecherches.kt` (pur) + `TableauUi.kt` : tableau de bord des recherches (Journal > Recherches > Tableau). Chaque ligne est portée par une `Piste` : la recherche du journal équivalente (même catégorie que la suggestion) ou une piste de catégorie `tab:...` (jamais retirée par `completerJournal`). `Piste` gagne `methode`, `registre`, `lien`, `consultation`, `resultat`. Un résultat « rien trouvé » peut alimenter le registre des recherches négatives.
- Identification par nom + prénoms + date de naissance : `citePersonne`, `candidatsGn`, `doublonsPotentiels` (`memeNaissance`).
- `Histoire.kt` : `ordonnerEvenements` / `rangChrono` (ordre logique dans une même année) ; `Biographie.kt` : `phrasesUnions` (divorce, veuvage, remariage). `BiographieUi.kt` : `decedeJeuneSansFamille`. `ArbreAboville.kt` : indicateurs ; `EcranApplication.kt` : états du tri et des nœuds dépliés conservés.

## Ajouts v0.199

- `RegistreNegatif.kt` (pur) : `RechercheNegative` (commune, période, type d'acte, registre), validation, `couvre` (même commune normalisée, même type ou « tous les actes », période visée incluse), `suggestionsFiltrees` (utilisée par `completerJournal`), JSON et fusion sans doublon. `ModeleNegatives.kt` : état observable, fichier chiffré `negatives.bin` (chargé au déverrouillage, vidé au verrouillage), clé `negatives` dans la sauvegarde `.gpbak`. `NegativesUi.kt` : écran Journal > Négatives et dialogue pré-rempli.
- Une recherche de type « acte » (naissance, baptême, mariage, décès, sépulture) sans lieu connu n'est jamais couverte ; les recherches groupées (`actes_enreg`), parents, enfants, conjoint ne sont pas concernées.
- `EcranPin.kt` + `EmpreinteDessin.kt` : bouton d'empreinte rond (empreinte de pouce dessinée) ; `BiographieUi.kt` : « Sans postérité » dans Enfant(s).

## Ajouts v0.198

- `Journal.kt` : `sansAllianceEffectif()` / `sansPosteriteEffectif()` (un état n'est valable que sans conjoint / sans enfant), `appliquerEtatFamilial` (règle de refus testable hors interface), `nettoyerEtatsFamiliaux` (efface les états périmés à chaque enregistrement). Le mariage n'est plus évalué du tout pour une personne « sans alliance » (il disparaît aussi de la recherche groupée `actes_enreg`).
- `MainActivity.marquerEtatFamilial` resynchronise le journal de la personne touchée (`personnesTouchees`) ; `ImportBase.kt` reprend les états de la fiche importée sans contredire la base.
- Tests : `EtatFamilialApprofondiTest` (25 tests).

## Ajouts v0.197

- Champs `Personne.sansAlliance` / `sansPosterite` (JSON, balises GEDCOM privées `_GPSANS` / `_GPPOST`), boutons dans la carte Conjoint(s) (`BiographieUi.kt`).

## Ajouts v0.196

- GEDCOM : blocs Geneanet exportés dans la balise privée `_GPGN` (`LienGeneanet.versGedcom` : `id|date|auteur|lien|texte`, échappements `\\`, `\p`, `\n`, découpe CONC) et relus par `importerGedcomRapporte` (`LienGeneanet.depuisGedcom`) ; `fusionnerImportees` ajoute les blocs absents (même auteur + même texte = doublon). Jusqu'à la v0.195 ils n'existaient que dans personnes.bin et les .gpbak.

## Ajouts v0.195

- `AlerteErreur.kt` (nouveau) : `AlerteErreur` (état global `courante`, `signaler`, `verifierAuDemarrage`, `acquitter`) et `AlerteErreurUi` (Dialog plein écran rouge à bordure blanche, par-dessus tout : rapport sélectionnable, « Copier le rapport », « Fermer »). Déclenchée par la sentinelle de figeage (`DiagnosticBlocage`), par un arrêt brutal non encore signalé au lancement, ou par `signaler(...)`. Monté dans `MainActivity.setContent`. Local : aucune donnée généalogique, rien n'est envoyé.
- Performance Geneanet : toutes les expressions régulières de `Geneanet*.kt` sont compilées une fois ; `indexNomsGn` / `indexNomsGnMemo` (noms normalisés de la base, calculés une fois) ; cache de `citationsGeneanet` par texte. Cause du figeage rapporté : `Pattern.compile` appelé par `nn()` pour chaque fiche de la base à chaque citation.

## Ajouts v0.194

- `GeneanetRelations.kt` : `candidatsLiesGn` : pour une relation citée, les personnes DÉJÀ liées dans la base (même père/mère, parents, enfants, conjoints) dont le nom correspond de façon souple (tous les mots du nom + un prénom quelconque, année libre) l'emportent sur la correspondance stricte (premier prénom + année à ±2 ans).

## Ajouts v0.193

- `GeneanetEntete.kt` (nouveau) : `enteteGeneanet` lit les lignes situées avant la première rubrique (Né/Baptisé/Décédé/Inhumé le/en…), `dateEtLieuxGn` (date française, lieux jusqu'au code commune), `etatDateGn` (vide / égale / plus précise / différente), `lieuConcordeGn`, `ecartsEvtGn`. Le mariage (ligne « Marié(e) le… avec… ») est comparé à l'union de la fiche (`unionsDe`).
- `GeneanetObservations.kt` : regroupement : même lieu + même corps de phrase = une seule observation « Geneanet (auteur 1, auteur 2) … ».
- `Edition.kt` : `Champ(lignes = n)` pour les zones de texte ; `SourcesUi.kt` : description, notes, précision et extrait utilisent `Champ`.

## Ajouts v0.192

- `GeneanetRelations.kt` réécrit pour le format réel de Geneanet : `extraireNomGn` garde le nom COMPLET tel qu'écrit (la casse ne distingue pas prénoms et nom), retire « Homme/Femme/sosa » (sexe retenu), met « Gall (Le) » en « Le Gall », lit les années (naissance, décès, « ?1727 », « ca 1660 ») ; `candidatsGn` compare par mots (premier prénom + mots du nom) et écarte les fiches dont la naissance diffère de plus de 2 ans (père et fils homonymes) ; parents : père puis mère ; rubrique « Union(s) et enfant(s) » avec « Mariée le … avec … dont ».
- `GeneanetObservations.kt` : la fratrie ignore la personne elle-même.

## Ajouts v0.191

- `GeneanetRelations.kt` (nouveau) : `citationsGeneanet(texte)` lit les rubriques (Parents, Grands-parents, Frères et sœurs, Enfants, Marié…/Avec…) et les phrases (« fils de X et de Y », « marié avec X », « frère de X », « père de X ») ; `extraireNomGn` (prénoms Capitalisés + NOM en majuscules + année) ; `candidatsGn` (prénom + nom, départage par l'année de naissance) ; `etatLienGn` compare à la base (déjà / absent / autre).
- `GeneanetObservations.kt` : côté fiche citée (lien déjà présent, absent ou différent, année de naissance différente) et côté fiche propriétaire (personnes citées absentes de la base, liens manquants, homonymes). Les lignes déjà interprétées ne sont plus répétées en extrait brut.

## Ajouts v0.190

- `GeneanetObservations.kt` (nouveau) : `observationsGeneanet(p, personnes)`, appelée par `observationsDe` : pour chaque entrée Geneanet des AUTRES fiches, chaque phrase qui cite `p` (premier prénom ET nom, mots entiers, sans accents) devient une observation (extrait, auteur, fiche d'origine cliquable) ; les années citées absentes de la fiche sont signalées « à vérifier » ; homonymes signalés. Calculé à l'affichage, rien n'est stocké ni deviné ; aucun réseau.

## Ajouts v0.189

- `UnionsUi.kt` : `BlocUnions` supprimé ; `resumeUnion` et `EditeurUnion` sont utilisés par `CarteUnionsEnfants` (BiographieUi.kt) : une seule ligne par conjoint, résumé de l'union dessous, éditeur replié.
- `Geneanet.kt` : entrées sans cadre, repliées par défaut (une entrée neuve s'ouvre), appui long sur le nom pour le modifier ; texte d'aide supprimé.
- `DialoguesApp.kt` : `DialogueChoixCujus` avec champ de recherche (`filtrerPersonnes`).
- `Edition.kt` : `Champ` accepte `clavier` ; recherches avancées et Sources > Nouvelle utilisent `Champ` (même cadre que « Commune »).
- `Taches.kt` : `titreGenerationLaterale` : « Génération des enfants / petits-enfants du de cujus ».

## Ajouts v0.188

- `Taches.kt` : `generationAboville` / `titreGenerationLaterale` : « Enfants » et « Conjoints » de « Toutes » sont groupés par génération comme les Sosa (premier nombre du numéro d'Aboville = génération Sosa, moins un cran par point ; lettre finale ignorée).
- `Sources.kt` / `SourcesGedcom.kt` : types `reg_naissance`, `reg_bapteme`, `reg_mariage`, `reg_deces`, `reg_sepulture` (« Registre des … ») exportés avec le même événement GEDCOM que l'acte (`tagTypeSource`) et relus à l'identique par `_GPTYPE` ; les types existants ne changent pas, aucune migration. Le champ `transcription` s'appelle « Description du registre » dans la saisie (nom de champ et format de sauvegarde inchangés) ; il est affiché, avec les notes, dans la liste du carnet de sources.
- `Arbre.kt` / `ArbreDescendant.kt` : enfants par `enfantsChrono` ; Sosa = cadre vert foncé épais + numéro en pastille.
- `ChampNoteAuto` : option `compact` (champ d'une ligne de 36 dp) ; `BlocGeneanet` relit la liste à l'intérieur du contenu replié/déployé.

## Ajouts v0.187

- **Correctif de fond** : `notesLibres` et `ModeleNotes` (carnets) sont chiffrés avec la clé maître, qui n'existe qu'après le PIN ; ils étaient lus à la composition initiale (donc vides au lancement, puis écrasés au premier enregistrement). Ils sont désormais lus dans `AppEcran` après le déverrouillage (`ModeleNotes.appliquer`) et vidés au verrouillage (`vider`) ; aucun enregistrement tant qu'ils ne sont pas chargés.
- `Biometrie.raisonIndisponible` : cause lisible affichée dans le réglage du délai de verrouillage.
- `Geneanet.kt` : horodatage de la recopie (`LienGeneanet.date`) ; la liste est relue à chaque composition (bloc replié puis redéplié).
- `ArbreDescendant.kt` : zoom/déplacement bornés (`detectTransformGestures`, ajustement à la largeur au départ).
- `RechercheAvancee` : filtres mémorisés (`rememberMemo`) et publiés (`onFiltre`) ; le Journal filtre « Toutes » sur les mêmes personnes.
- `suggestionsPour` : plus d'exclusion des conjoints (sous-menu Conjoints) ; `eligibleCinqDuJour` les écarte.

## Ajouts v0.186

- `Biometrie.kt` : déverrouillage biométrique (Android 11+). Le PIN est chiffré (AES-GCM) par une clé du Keystore **liée à l'authentification biométrique** (`setUserAuthenticationRequired`, invalidée si les empreintes changent) ; stocké dans `geneapoche_biometrie` (chiffré), jamais en clair. Proposé après un déverrouillage par PIN (`EcranPin`) ; désactivé à tout changement de PIN (`Stockage.changerPin`). Seule permission : `USE_BIOMETRIC` (`AucuneConnexionTest` l'impose et interdit INTERNET).
- `Geneanet.kt` : `LienGeneanet` (auteur, lien **en texte seulement**, informations recopiées), champ `Personne.geneanet`, bloc `BlocGeneanet` entre Observations et Notes (enregistrement automatique ; fusion de fiches par union).
- `ArbreDescendant.kt` : `construireDescendance` (pure, testée : profondeur, cycles, plafond de 250 personnes) et `EcranArbreDescendant` (`vueArbre == 8`, bascule ⇅ dans `EcranApplication`).
- `Taches.kt` : sous-menus de « Toutes » Sosa / Enfants (numéro d'Aboville avec un point) / Conjoints (numéro terminé par une lettre) / Autres.
- `Carnets.kt` : étiquettes qui conservent la casse saisie (comparaison et regroupement sans tenir compte de la casse).
- `SourcesUi.kt` : une source existante s'enregistre automatiquement (800 ms, et à la sortie) ; une nouvelle source garde son brouillon en mémoire (`champSource`).

## Ajouts v0.185

- `Carnets.kt` (pur, testé) : `Note` (titre, texte, carnet, étiquettes, liens `LienNote` fiche/recherche/acte/source, dates, épinglée), sérialisation JSON tolérante, recherche sans accents, filtres, fusion sans perte (la plus récente l'emporte), `notesLiees`.
- `ModeleNotes.kt` : état Compose partagé (`carnets`, `notes`, `demande`), enregistré à chaque changement dans `carnets.bin` (chiffré, copie `.bak`) ; fourni à toute l'application par `LocalModeleNotes` / `LocalOuvrirNote`.
- `NotesUi.kt` : `EcranNotes` (Journal > Notes, vue 6), éditeur, sélecteur de lien, `BlocNotesLiees` (fiche, recherche). Les notes de fiche (`Personne.notesLibres`), de recherche (`Piste.enCours`) et les notes libres du Journal ne sont **pas copiées** : elles sont affichées et modifiées sur place (une seule source).
- Sauvegarde `.gpbak` : clé `carnets` (absente des anciennes sauvegardes) ; restauration par fusion.

## Ajouts v0.184

- `ChampNoteAuto.kt` : champ de notes à **enregistrement automatique** (`TextFieldState`, enregistre après 800 ms sans frappe et à la fermeture) ; utilisé par la note d'une fiche (1,2 s) et la note d'une recherche/tâche. Le champ à état garde la composition du clavier (mot recopié après « Entrée »).
- `Taches.kt` : `categorieRecherche` (Sosa / Aboville hors Sosa = numéro « 1.x » / Latéraux = autre numéro d'Aboville / Autres), `sousGroupes` (générations de Sosa, D1 Enfants…, « Branches de G… »).
- `TachesUi.kt` : `LigneTache(version)` (la ligne se redessine quand statut/priorité changent), `EnteteGroupeDeployable`, `DialogueTache` sans bouton Enregistrer (statut et priorité immédiats, note automatique, bouton Fermer).
- `Journal.kt` : « Toutes » en quatre sous-menus, groupes repliés par défaut ; bloc de notes libres retiré de « Toutes » ; « Actualiser le diagnostic » réservé à la Synthèse.

## Ajouts v0.183

- Dépendances : AGP 9.5.1 → 9.5.3 ; BOM Compose 2026.09.00 → 2026.11.01 (Compose 1.13 exige la plate-forme **Android 37.1** : `compileSdk { version = release(37) { minorApiLevel = 1 } }`) ; Kotlin (`kotlin-gradle-plugin`) et `compose-compiler-gradle-plugin` 2.4.21 → 2.5.0, à garder **identiques**. **Gradle 9.8.2 → 9.9.3** appliqué le 11 décembre 2026, sans nouvelle version : fixé dans `apk.yml`, `banc-emulateur.yml` et le wrapper, à changer ensemble.yml`, `banc-emulateur.yml` et le wrapper).
- Aucun changement de code de l'application.

## Ajouts v0.182

*Confirmé sur téléphone le 10 décembre 2026 ; les v0.181 (Journal harmonisé) et v0.182 sont les versions stabilisées de référence.*

- `DialogueChangerPin` : `Stockage.changerPin` (3 PBKDF2) appelé dans `withContext(Dispatchers.Default)`, bouton désactivé pendant le calcul.

## Ajouts v0.181

- `Taches.kt` (réécrit) : `ordonnerTaches` (priorité puis numéro), `filtrerTaches` (statut et priorité), `prioriteParDefaut` / `appliquerPrioritesParDefaut` (actes non enregistrés et Sosas en priorité haute ; mise à niveau unique, drapeau `Stockage.prioritesMigrees`), `generationDe` / `regrouperParGeneration` / `titreGeneration` (G0 de cujus, G1 parents… puis « Latéraux » et « Sans numéro », comme Manques), `eligibleCinqDuJour`. Supprimés : `etatEcheance`, `libelleEcheance`, `tachesPourDuree`, `DureesTache` (les champs `echeance` et `minutes` de `Piste` restent dans le JSON pour lire les anciens fichiers, mais ne sont plus utilisés).
- `TachesUi.kt` (réécrit) : `LigneTache` (barre et pastilles colorées par priorité et statut), `DialogueTache` (statut, priorité, note, fiche, recherche de l'acte), `EnteteGeneration`, `OngletTaches` (filtres statut et priorité, regroupement par génération). `Journal.kt` : « Toutes » et « 5 du jour » utilisent la même ligne et le même menu ; `LigneRechercheCompacte` / `CarteRecherche` ne sont plus appelées.
- `suggestionsPour` : clé `*_enreg` (« Retrouver l'acte de … ») pour un acte ouvert non enregistré, ou `actes_enreg` (une seule recherche par personne) s'il y en a plusieurs ; priorité haute à la création (`MainActivity.completerJournal`).
- `EcranApplication` : menu par défaut du Journal = 5 du jour (vue 3), à l'ouverture et à chaque appui sur Journal. `RechercheAvancee` : champ Commune contrôlé (`Champ(communes = true)`, `communeAVerifier`).

## Ajouts v0.180

- Mariage rapide avec conjoint : `rolesMariage` (marié/mariée selon les sexes, refus si même sexe), `diagnosticMariageRapide` (couple déjà lié : doublon ou date différente bloquants ; remariage signalé), `donneesMariage` (pré-remplissage), `EtatUnion` / `restaurerEtatUnion` (annulation des liens d'union et du sexe). `ActeSaisie.marieeId` est renseigné par `DialogueActeRapide` ; `enregistrerActe` (branche rapide) mémorise et restaure les deux fiches. Aucun changement de MainActivity au-delà de cette branche.

## Ajouts v0.179

- Liste des personnes : `recherche` non vide ⇒ toutes les fiches (plus de « Aucun résultat » dans l'onglet Aboville pour une fiche sans numéro), constaté par le banc.

## Ajouts v0.178

- Saisie rapide N/B/M/D/S : `ActeSaisie.rapide` ; `enregistrerActe` délègue au même chemin que l'acte complet (champs date, heure, lieu, département de la fiche) puis pose l'annulation (`instantaneActe`, `restaurerInstantaneActe`). Plus d'événement libre « vu (à compléter) » sauf pour « Autre ». Une date différente de celle de la fiche est refusée (correction par la fiche).

## Ajouts v0.177

- `ActeRapide.kt` : logique pure de l'acte rapide (`candidatsActeRapide`, `filtrerPersonnes` — nom ou prénom, tout ordre, sans accents ; `diagnosticActeRapide` — doublons et incohérences ; `dejaSaisi` — pré-remplissage). `DialogueActeRapide.kt` utilise le champ « commune » contrôlé (`Champ(communes = true)`).
- `Observations.kt` : `nettoyerNotes`, `aDonneesSynthese` (note de synthèse « GénéaPoche - … » retirée à l'import et au chargement quand les données sont déjà dans la fiche, paragraphes identiques fusionnés) ; `observationsDe(p, personnes)` met à jour les dates citées.
- Sélecteurs : `DialogueChoixPersonne` et le choix père/mère/conjoint/enfant filtrent avec `filtrerPersonnes`.
- Tests : `ActeRapideTest` (5), `NotesAllerRetourTest` (3).

## Ajouts v0.175

- Ajouts du 2 décembre repris tels quels : `DialogueActeRapide.kt` (acte minimal), bouton Annuler après enregistrement (Snackbar, `EtatApplication`), date de la dernière sauvegarde `.gpbak` (`Stockage`).

- `TextesFrancaisTest` : garde-fou qui refuse, dans les textes affichés (littéraux de `app/src/main`), les fautes déjà corrigées (« Echec », « soeur », « Concerne(e) », « Memoire »…). Les clés internes (données, GEDCOM, expressions régulières) ne sont pas touchées.
- Corrections de texte : `Fiches`, `SaisieActe`, `MainActivity`, `EcranApplication`, `DialoguesApp`, `Journal`, `ImageReduite` (rapport de gel : « FIGÉ (écran principal bloqué plus de 4 s) »).

## Ajouts v0.174

- `MainActivity.kt` : `verifierLiensEtRapporter` + `completerJournal` + `enregistrer` du déverrouillage s'exécutent ensemble sur `Dispatchers.Default`. `BancGrosFichierTest` : second test (saisies, recherches, suppression, Journal, tâches) et pile du fil principal pendant un figeage.

## Ajouts v0.173

- `app/src/androidTest/…/BancGrosFichierTest.kt` + `.github/workflows/banc-emulateur.yml` : banc d'essai émulateur (voir `docs/BANC-EMULATEUR.md`). Dépendances `androidTestImplementation` uniquement.

## Ajouts v0.172

- `MainActivity.enregistrer` : au-delà de `SEUIL_ENREGISTREMENT_DIFFERE` (1 000 personnes) et depuis le fil principal, l'enregistrement s'exécute sur `Dispatchers.Default` (verrou `Mutex`, voile `modele.blocage` à compteur) ; sinon `enregistrerDirect` est appelé tel quel.

## Ajouts v0.171

- Documentation : `docs/RESTE-A-FAIRE.md` ; `DocumentationTestsTest` vérifie que le nombre de tests écrit dans le README (« tests unitaires JVM (N) ») et ici (« N fichiers, N tests ») est exact.

## Ajouts v0.170

- `MainActivity.kt` : l'`enregistrer()` du déverrouillage et celui de `supprimer` s'exécutent sur `Dispatchers.Default` sous `modele.blocage`.

## Ajouts v0.169

- `Fiches.kt` : entrées `um:<conjoint>` de la chronologie (unions non principales via `unionsDe`). `MainActivity.completerJournal` : pistes indexées par personne (plus de n × n).

## Ajouts v0.168

- `Fiches.kt` : `aDejaUneUnion` et `prefillNouveauMariage` (formulaire de remariage vierge, sans conjoint ni données du premier mariage). `SaisieActe.kt` : le chip « Mariage » d'un nouvel événement les utilise ; `MainActivity.enregistrerActe` refuse un second mariage sans conjoint.

## Ajouts v0.167

- `DiagnosticJournal` calculé par `produceState` sur `Dispatchers.Default` (clés : empreinte des personnes, Actualiser, anomalies ignorées, gardes, jour) ; lecture seule des listes, exception → résultat vide.

## Ajouts v0.166

- `EcranJournal` : `empreinte` (hash des personnes) et `empreintePistes` servent de clés à des `remember` ; diagnostic (anomalies, saisies, doublons, isolées, identités, anniversaires, trous) calculé seulement en vue Synthèse (`vueJournal == 0`), tri et groupes des recherches seulement en vues 1 et 3. Règle : aucun calcul O(n) ou O(n²) dans le corps d'un composable sans `remember`.

## Ajouts v0.165

- `OngletTaches` : affichage limité (`limite`, 30 par paquet) car la colonne est défilante non paresseuse. Règle : toute liste potentiellement longue dans une `Column(verticalScroll)` doit être plafonnée ou passer en `LazyColumn`.

## Ajouts v0.164

- `cleNumero` mémorisée par numéro (`MemoTexte`, 50 000 entrées). Règle : une clé de tri coûteuse se calcule une fois par élément ou se mémorise, jamais dans le comparateur.

## Ajouts v0.163

- `MainActivity.remplacerBase` lance `remplacerBaseDirect` sur `Dispatchers.Default` ; `ModeleVue.blocage` affiche un `Dialog` modal (touches et retour bloqués). Les écritures d'état Compose depuis l'arrière-plan passent par le snapshot global. `enregistrer()` reste synchrone pour les modifications courantes (limite connue sur 5 000 personnes).

## Ajouts v0.162

- Règle : **aucune `Regex(...)` ni `toRegex()` dans le corps d'une fonction appelée en boucle** ; toujours un `val` de niveau fichier (ou `by lazy`). Corrigé dans `Export.kt` (`RXE_*`), `SourcesGedcom.kt` (`RXS_*`), `Archives.kt` (`RegexNomsDepartements`), `Journal.kt` (`RXJ_*`), `Modeles.kt` (`RXM_CP`).

## Ajouts v0.161

- `MemoTexte.kt` : mémoire bornée (20 000 entrées, textes ≤ 200 caractères) des fonctions pures chaîne → résultat ; utilisée par `sansAccents`, `lireDate`, `dateAffichee`, `dateValide`, `dateComplete`, `anneeDe`, `cleDate`, `repubAGregorien` (versions `…Brut` privées).

## Ajouts v0.159

- *(Remplacé en v0.181 : l'échéance, la durée et « que faire en N minutes » n'existent plus ; voir « Ajouts v0.181 ».)* `Taches.kt` (logique pure) : statuts, priorités, `etatEcheance`, `ordonnerTaches`, `tachesPourDuree` (« que faire en N minutes »), `filtrerTaches`, `terminerTache`. `Piste` gagne `statut`, `priorite`, `echeance`, `minutes` (JSON facultatif, défauts « A », 2, vide, 0). `TachesUi.kt` : `OngletTaches`. `Journal.kt` : vue 5 = Tâches, vue 3 renommée Priorités.
- `Calendriers.kt` : `lireRepubli`, `moisRepubliSur`, `lireJulien`, `julienVersGregorien`, `dateGedcomCalendrier`, `dateGedcomCalendrierVersInterne`. `repubAGregorien` (Modeles.kt) lit le républicain puis le julien ; tout le code qui convertissait déjà (tri, âge, année, affichage) gère donc le julien. `dateGedcom` / `dateFrancaise` (Export.kt) écrivent et relisent les échappements `@#DFRENCH R@` / `@#DJULIAN@`.
- `GrosFichierTest` + `app/src/test/resources/Test.ged` (généré par `outils/generer_test_ged.py`).
- Détail : `docs/TACHES-ET-CALENDRIERS.md`.

## Ajouts v0.158

- `ArbreAboville.kt` : `NoeudAboville` (liste dépliable récursive, état = chemins ouverts), `conjointsOrdonnes`.
- `Unions.kt` : `InfoUnion`, `unionsDe`, `snapMariage`/`rangerRemariage`, `oublierUnions`/`remplacerUnions` ; `Personne.unions` (JSON `unions`), fusion et suppression de fiches mises à jour ; `lierConjointsActe` : principal pour chacun s'il n'en a pas.
- `UnionsUi.kt` : bloc « Unions » de la fiche. `Histoire.kt` (`chronologieFamille`) : une ligne par union.
- `Export.kt` : `FAM` avec `MARR` de l'union réelle et `DIV`/`ANUL` ; import : mariage rangé dans les champs historiques ou dans l'union, divorce/annulation en fin d'union.
- `ReperesGenealogiques.kt` : `reperesVeuvage`.
- `Pdf.kt` (`EcrivainPdf` sur `android.graphics.pdf.PdfDocument`, `pdfFiche`, `pdfArbre`, `pdfLivre`, `ancetresParRang`) et `PdfUi.kt` (Outils › PDF). Aucun accès réseau.

## Ajouts v0.157

- `ListeSosa.kt` : `listeSosa`, `enfantsAffiches` (enfants non Sosa, non conjoints, ordre d'Aboville), `nombreDescendantsAffiches`, `groupeRecherche` (0 Sosa, 1 latéraux, 2 autres).
- `EcranApplication.kt` (onglet Personnes) : tris Sosa (pile de navigation `pileSosa`), A–Z, Autres ; Aboville et Branches retirés (`brancheDe` reste utilisé par les tests).
- `Journal.kt` : Recherches › Toutes filtrée par `groupeRech`.

## Ajouts v0.156

- `Fiabilite.kt` : `fiabiliteEvenement(p, type, citations)` (ACTE_VU / DEDUIT / A_VERIFIER), affichée dans la chronologie de la fiche (Fiches.kt).
- `Journal.kt` : vues du Journal 1 = Recherches › Toutes, 3 = 5 du jour, 4 = Manques (`OutilManques`) ; la puce « Manques » a été retirée d'Outils.
- `MainActivity.kt` : `enregistrer()` est appelé une fois après le chargement pour renuméroter les données existantes.
- `EcranApplication.kt` : `parAboville` exclut `estConjointNumerote` ; l'onglet « Autres » les garde.
- Données historiques vérifiées : `docs/SOURCES-HISTOIRE.md`.

## Ajouts v0.155

- `ManquesGeneration.kt` : `manquesParGeneration` (BFS des ascendants du de cujus, 2^n ancêtres attendus, ce qui manque par ancêtre) et outil « Manques » (Outils, chip 6).
- `Coherence.kt` : nouvelles règles `deces-trop-age`, `temoin-decede`, `temoin-pas-ne`, `temoin-trop-jeune`, `declarant-decede`, `declarant-pas-ne` (`NoeudCoh.actesTemoins`, `declarantId`). Le contrôle de cohérence lui-même existe depuis v0.88 (Journal → Diagnostic).
- `Numerotation.kt` : `renumeroter` numérote les conjoints des personnes numérotées par le numéro + lettre d'union (`lettreUnion`) ; `cleNumero` les place juste après leur conjoint ; `estConjointNumerote` exclut ces personnes de `suggestionsPour` (aucune recherche). Voir `docs/NUMEROTATION.md`.
- `brancheDe` (onglet Personnes › Branches) : ascendants et descendants du grand-parent, sans conjoints.
- `ReperesGenealogiques.kt` : `dureeServiceMilitaire(classe)`, `GuerresMobilisables`, durée des guerres. Toujours aucun accès réseau.

## Ajouts v0.154

- `ageDePersonne` renvoie « (décédé) » pour un événement postérieur au décès (hors 60 jours, sépulture) ou si l'âge dépasse 105 ans.
- `Piste.enCoursDate` et `Stockage.lireDateNotesLibres` : les notes de l'onglet Recherches sont horodatées (« Enregistrée le … »).
- `ficheHorsListe` (EcranApplication) : une fiche ouverte depuis le Journal, l'Arbre ou une Source reste affichée quand on touche Personnes.
- Genre `genea` dans `EvenementsHistoriques` (exclu de la Biographie, de la frise et des rapprochements) ; `ReperesGenealogiques.kt` calcule les repères de la fiche. Détail : `docs/REPERES-GENEALOGIQUES.md`. Toujours aucun accès réseau.

## Ajouts v0.153

- `Regexes.kt` : toutes les expressions régulières des chemins fréquents (dates, noms, `sansAccents`, lieux) sont compilées UNE fois (`RX…`). Correctif du figement de l'écran principal (trace : `Pattern.compile` dans la composition).
- `DatesApproximatives.kt` : la naissance d'un enfant peut se déduire d'un parent lui-même estimé (passes répétées jusqu'à stabilité, 10 maximum) ; la descendance d'un couple marié reçoit donc ses dates de proche en proche. Descendre (parent → enfant) accepte une estimation ; remonter (enfant → parent) exige une naissance sûre, ce qui évite les boucles.
- `ageProposeALActe` : l'âge à l'acte (concerné, mariée) est proposé d'après la naissance connue (exacte ou calculée) dès que la date de l'acte est saisie.

## Ajouts v0.152

- `DatesApproximatives.kt` : `completerDatesApproximatives(personnes)` (appelée à chaque `enregistrer()`, une passe en O(n)) déduit une naissance « vers N » (mère +28 ans, père +32, premier enfant −28/−32, mariage −25) et un décès « après N » (dernier événement connu : mariage, naissance d'un enfant, déclaration d'un décès, témoin d'un acte). Jamais d'écrasement d'une date saisie ; une estimation (`naissanceCalculeeSource` commençant par « estimée ») disparaît dès qu'une date est saisie et est remplacée par un calcul d'âge d'acte (`naissanceDepuisAge`). Nouveaux champs `decesCalcule`/`Source`/`Fiche` (JSON, GEDCOM `_GPDCA/_GPDCS/_GPDCF`). Affichage dans le bloc Observations.
- Ouverture : plus d'ouverture automatique du de cujus (Journal au démarrage) ; `ModeleVueGeneaPoche.ficheAvantVerrou` rouvre la dernière fiche après un verrouillage puis le PIN.

## Ajouts v0.151

- Le Journal s'affiche à chaque ouverture : plus aucun écran n'est mémorisé ni restauré (`lireEcran`, `sauverEcran`, `reprendreEcran` supprimés).
- Témoin d'un acte : `temoignagesDe` alimente la **chronologie** de la fiche (`evenementsFamille`), plus le récit ni la frise de la Biographie. Le préremplissage d'un acte (`prefillActe`) recalcule l'âge du témoin depuis sa fiche.
- Bloc « Observations » (`Observations.kt`) : `observationsDe(p)` reconstruit les lignes « Identité créée d'après l'acte de… » (`creeDepuis`, `creeDepuisFiche`) et « Né vers N d'après l'acte de… » (`naissanceCalculee`, `naissanceCalculeeSource`, `naissanceCalculeeFiche`). Toucher une ligne ouvre la fiche dont l'acte a servi. Champs en JSON et GEDCOM (`_GPNCF`, `_GPCRD`, `_GPCRF`, ids remappés à l'import). Tout reste local.

## Ajouts v0.150

- `LogiqueActe.kt` : `fichesRattachables`, `incompatibleAvecActe`, `alertesHomonymes` (pures, testées) ; `ActeSaisie.nouveauxForces` / `mMarieeId`, `TemoinSaisie.id`. Le formulaire d'acte ouvre `DialogueHomonymes` (avec explication) avant `onEnregistrer`.
- `Temoignage.kt` : `temoignagesDe`, `phraseTemoin`, `libelleTemoin` (récit de la biographie et chronologie).
- `VersionApp.kt` : `reprendreEcran` (Journal au premier lancement après installation, mise à jour ou changement de jour) ; `Stockage.lireEcran/sauverEcran` mémorisent jour et version.
- Principe maintenu : application strictement locale, aucune permission.

## Ajouts v0.149

- `decoderImageReduite` : 2048 px par défaut ; `android:largeHeap` ; `resumeMemoire`, `extraireFils` dans `DiagnosticBlocage`.
- `departementsUtilises` (Geographie.kt) : damier limité aux départements présents.
- Biographie : enfants via `enfantsChrono`.

## Ajouts v0.148

- `Declaration.kt` : `relationDeclarant`, `candidatsDeclarant`, `peutDeclarer`, `ageDeclarantAuto`, phrases de biographie (fonctions pures testées). `Personne` gagne `declarantId`, `declarantAge`, `declarantRelation` (JSON ; GEDCOM `_GPDNA`/`_GPDNL`).
- `ImageReduite.kt` : `DiagnosticBlocage` (lecture de `ApplicationExitInfo` ANR + sentinelle du fil principal, écriture locale dans `dernier_incident.txt`), `extraireFilPrincipal`.
- `Edition.kt` : `DialogueEdition(enLigne = true)` ; `EcranApplication` affiche Personne complète et Carnet de sources dans la demi-zone basse de la Saisie.
- Principe maintenu : application strictement locale, aucune permission.

## Ajouts v0.147

- `OrdreChrono.kt` : `conjointsChrono`, `enfantsChrono`, `dateMariageEntre` (fonctions pures testées) ; `enfantsDe` s'appuie dessus.
- Principe maintenu : application **uniquement locale**, manifeste sans permission INTERNET ; aucun code réseau (pas de WebView). Toute demande d'affichage de site a été refusée pour protéger les données.

## Ajouts v0.146
- `VuesArbre2.kt` : `EcranDescendance` (`lignesDescendance`, `tousDescendants`, branches dépliées mémorisées par `rememberMemo`) et `EcranCompletude` (`completudeAscendance`, `ancetresManquants`). Menu Arbre : sous-écrans 6 et 7.

## Ajouts v0.145
- `VuesArbre.kt` : `EcranSablier` (3 générations d'ancêtres via `ancetresEventail`, conjoints, enfants et petits-enfants via `enfantsDe`/`descendantsSablier`) et `EcranParenteVue` (chemin entre la personne centrale et une personne choisie : `calculerParente` + `cheminParente`).
- `Frise.kt` : `EcranFrise(histoire = true)` = « Frise historique » (bandeau des régimes `PeriodesHistoriques`, repères `reperesHistoriques`). Menu Arbre : Arbre / Ligne de vie / Éventail / Sablier / Parenté / Frise historique (sous-écrans 0 à 5 dans la pile de retour).

## Ajouts v0.144
- `SaisieActe.kt` : le choix du type « Mariage » dans le formulaire (ouvert via « Ajouter un événement », donc préempli en naissance) re-préremplit le formulaire avec `prefillActe(..., "M")` quand la personne est une femme (échange marié/mariée).

## Ajouts v0.143
- Pile de retour : le code d'un écran contient maintenant le **sous-écran** ((onglet*100+sous)*10^10+fiche) ; sous-écrans hissés dans `EcranApplication` (`vueJournal`, `vueStat`, `outilOuvert`, `vueArbre`). `MemoireEcrans.kt` (`rememberMemo`) conserve département/commune/bloc déployé (Géographie) et la source ouverte (Sources) quand l'écran quitte la composition.
- `conjointPourMariage` (Fiches.kt) : conjoint tolérant (liens à sens unique, date de mariage commune) ; une personne sans sexe dont le conjoint est un homme est traitée comme mariée.
- `Eventail.kt` : conjoint et enfants (cartes `CarteMiniArbre`) sous l'éventail.

## Ajouts v0.142
- `Eventail.kt` : demi-éventail dessiné en Canvas (anneaux de 2, 4, 8 secteurs = mêmes 3 générations d'ascendants que l'arbre) ; fonctions pures `ancetresEventail`, `secteurEventail` (détection du secteur touché), `anneesCourtes` ; toucher = centrer, appui long = fiche. Menu Arbre : Arbre / Ligne de vie / Éventail.
- `prefillActe` : le mariage ouvert depuis une femme place toujours la femme en mariée (même en modification) ; `autresRecherches` : nouveau tirage de 5 recherches.

## Ajouts v0.141
- `Navigation.kt` : pile d'écrans (codes d'onglet/fiche), `ajouterEcran`/`depilerEcran` ; `EcranApplication` unifie `retourArriere()` (flèche + BackHandler) ; dernier écran mémorisé via `Stockage.lireEcran/sauverEcran`.
- `RecherchesDuJour.kt` : `actionPourCategorie` (recherche → action sur la fiche, transmise par `actionInitiale` à `EcranPersonne`), `selectionDuJour` (sélection figée, mémorisée par `Stockage.lireAutresRecherches`).
- `ListesPersonnes.kt` : `pourSexe` ; `Fiches.kt` : `prefillActe` d'un mariage pour une femme = mariée + son conjoint marié.
- `EcranGeographie.kt` : communes du département touché, bloc des personnes replié ; `onOuvrirBio` ouvre la biographie.
