# Historique des versions

## v0.255 — Fusion GEDCOM abandonnée : import sur base vide uniquement

- **Décision du propriétaire** (2 janvier 2027) après l'audit de la v0.253 (`docs/AUDIT-GEDCOM-DEFAUTS-V0253.md`, `docs/AUDIT-FUSION-GEDCOM.md`) : le bouton « Fusionner » et la comparaison avant import disparaissent.
- **Import GEDCOM** : possible **uniquement si la base est complètement vide** ; sinon message : exporter une sauvegarde `.gpbak`, vider la base, puis importer. Garde à la lecture (fichier clair ou chiffré) et au clic final.
- **Code de fusion conservé**, non branché (`ImportBase.kt`, `FusionSources.kt`, `RapprochementGedcom.kt`, `ComparateurGedcom.kt`), pour une reprise éventuelle. Avant toute reprise : corriger IB-01, IB-02, FS-01 à FS-03.
- Les défauts du lecteur GEDCOM (P-01 à P-10, PS-01 à PS-05) concernent aussi l'import sur base vide : ils restent à traiter un par un, avec tests, sans réécriture globale (voir `docs/RESTE-A-FAIRE.md`).
- Glossaire : « Fusion GEDCOM » remplacé par « Import GEDCOM ».

## v0.254 — Fusion GEDCOM : écran plus figé

- **Correction** (relevé du propriétaire, v0.253, gros fichier) : l'écran principal restait figé plus de 4 s pendant la fusion. Cause prouvée par la trace : une écriture disque de préférences (`commit`) **par personne ajoutée** pour attribuer son identifiant, sur le fil principal. Les identifiants sont maintenant réservés **par lots de 500** (une seule écriture par lot).
- Limite : l'enregistrement final de la base se fait toujours sur le fil principal ; une très grosse base peut encore ralentir brièvement.

## v0.253 — Fusion GEDCOM solide (audit et corrections)

- **Audit** complet de la fusion (voir `docs/AUDIT-FUSION-GEDCOM.md`) : défauts prouvés dans le code, puis corrigés.
- **Aucun homonyme fusionné sans preuve** : une personne du fichier n'est reconnue comme déjà présente que si nom et prénoms concordent (sans accents, casse ni tirets) ET qu'elle a la même année de naissance ou au moins deux concordances (lieux, parents, conjoint, enfants). Sexe, année de naissance ou de décès contradictoires : jamais rapprochée. Les cas douteux sont **ajoutés comme fiches distinctes**, avec une ligne dans la note et une piste du Journal (catégorie contrôle).
- **Aucune valeur écrasée ni perdue** : en cas de conflit, la valeur de la base est gardée, celle du fichier est notée dans la fiche (`[Fusion GEDCOM] …`) et signalée ; les dates plus précises et les notes du fichier sont conservées de la même façon. Fusion répétée : aucune ligne en double.
- **Liens familiaux** : seconds mariages et conjoints multiples (avec date et lieu d'union), témoins et signataires repris ; filiation en conflit jamais écrasée ; réciprocité parent/enfant et conjoint/conjoint garantie ; aucun enfant sous deux familles, aucune auto-parenté, aucune boucle, aucune référence orpheline.
- **Aperçu avant import** : même moteur que la fusion (nouveau statut « homonyme possible, non fusionné »).
- **Lecteur GEDCOM** : un identifiant `@I…@` répété n'écrase plus la première fiche.
- 16 tests (`FusionGedcomSolideTest`, `ComparateurGedcomTest`). Glossaire : terme « Fusion GEDCOM ».
- Limite : les variantes d'orthographe au-delà des accents, de la casse et des tirets (Marie/Mary) ne sont pas reconnues (deux fiches, jamais une fusion abusive) ; un fichier réimporté contenant des personnes sans date ni famille commune sera de nouveau signalé.

## v0.252 — Priorité selon le nouveau classement, menu Accessoires

- **Priorité par défaut** des recherches : **haute** = les 6 indicateurs d'un Sosa (y compris les actes) ; **normale** = conjoints, enfants, père et mère d'un Sosa, observations Geneanet ; **basse** = accessoires (baptême, sépulture, militaire, recensements), collatéraux et autres personnes. Bascule unique au premier démarrage sur les recherches ouvertes non touchées par l'utilisateur (statut « à faire », sans note) ; les priorités choisies ne changent pas.
- **Correction** : les lignes du tableau de la fiche (préfixe `tab:`) n'étaient pas reconnues par le classement des « 5 du jour » de la v0.248 (elles n'y figuraient jamais) ; elles le sont maintenant.
- **Journal > Recherches** : nouveau menu **Accessoires** (recherches de baptême, sépulture, militaire, recensements des Sosa ; recensements déjà sourcés exclus).
- `niveauCategorie`, `prioriteSelonClassement`, `appliquerPrioritesSelonClassement` (`Taches.kt`), `pistesAccessoires` (`BilanBase.kt`) ; 4 tests (`ClassementPrioritesTest`) ; 2 tests adaptés. Glossaire mis à jour.
- Statut : inchangé (« à faire », « en cours », « en attente » restent au choix de l'utilisateur). Totaux des Tâches : non modifiés (les tâches sont des éléments saisis par l'utilisateur, à ne pas mélanger avec les recherches) — à préciser par un exemple de désaccord.

## v0.251 — Refonte « preuves », étape (e) : citation dans la chronologie avec les renseignements de la source

- **Citation d'une source** : quatre nouveaux champs optionnels, **Âge**, **Profession**, **Situation familiale**, **Adresse** (renseignements donnés par la source sur la personne). Enregistrés dans la sauvegarde (anciennes sauvegardes lisibles) ; non exportés en GEDCOM.
- **Chronologie de la fiche** : toute citation de la personne (source datée par sa période) figure dans la chronologie, à la date de la source, avec ses renseignements (âge, profession, situation, adresse) ; avant, seuls les recensements y figuraient. Le rappel de source sous un événement affiche aussi ces renseignements.
- `renseignementsCitation` (`Sources.kt`), 4 tests (`CitationRenseignementsTest`). Glossaire : terme « Citation (d'une source) » ajouté.
- **Refonte « preuves » terminée** (a à e). Restent : statut et priorité des recherches selon le nouveau classement, menu Accessoires, totaux alignés sur Tâches.

## v0.250 — Refonte « preuves », étape (d) : un recensement sourcé est un résultat

- **Fiche (Recherches)** : dès qu'une source de type recensement, dont la période couvre l'année de la ligne (1871 et 1872 confondus, période « 1896-1901 » acceptée), est citée pour la personne, la ligne « Recensement AAAA » passe en **Prouvé**, avec la commune et la source ; ce n'est plus une recherche.
- **Journal** : une recherche de recensement déjà sourcée disparaît des listes de recherches ouvertes (Toutes, etc.).
- `Provenance.citationRecensement` et `rechercheRecensementFaite` ; 5 tests (`RecensementSourceTest`). Glossaire d'aide : non touché.
- **Robustesse** : au démarrage, le comptage des recherches à rappeler (`MainActivity`) est protégé contre une `ConcurrentModificationException` (observée une fois au banc, téléphone moyen, 5 001 personnes, déjà présente avant cette version : un plantage sans message à l'ouverture est possible sur un appareil réel, cause non prouvée pour les plantages des v0.237 et v0.242).
- Reste à faire de la refonte : (e) citation dans la chronologie avec âge, profession, situation, adresse ; statut/priorité selon le nouveau classement.

## v0.249 — Refonte « preuves », étape (c) : menus À confirmer, À trouver, Preuves

- **Journal > Recherches** : trois nouveaux menus pour les Sosa, sur les 6 indicateurs (dates et lieux de naissance, mariage, décès) : **À confirmer** (renseigné sans acte ni source : saisi, déduit ou recopié), **À trouver** (manquant), **Preuves** (acte ou source cités, avec la source). Chaque ligne indique l'origine de l'information ; toucher une personne ouvre sa fiche.
- **Totaux alignés** : le bloc de bilan (Prouvés / À prouver / Manquants) figure aussi en tête de « Manques », avec le même décompte que la Synthèse et la fiche.
- Nouveaux `detailsBase`, `sosaParEtat`, `EcranIndicateurs` (`BilanBase.kt`) ; tests ajoutés. Glossaire : terme « Preuves (menus…) ».
- Reste à faire de la refonte : statut et priorité des recherches selon le nouveau classement, (d) recensement, (e) citation dans la chronologie.

## v0.248 — Refonte « preuves », étape (b) : nouveau classement des « 5 du jour »

- Les recherches proposées concernent **uniquement les Sosa** : plus aucun collatéral, conjoint ni leurs parents ou enfants.
- **Niveau 1** : confirmer les 6 indicateurs (dates et lieux de naissance, mariage, décès), y compris la recherche de l'acte (les actes reviennent dans les « 5 du jour », retirés en v0.203). **Niveau 2** : trouver conjoints, enfants, père et mère des Sosa, seulement en complément s'il y a moins de 5 recherches de niveau 1 (la recherche du père et de la mère est de nouveau admise). Observations Geneanet conservées.
- **Accessoires exclus** : baptême, sépulture, militaire, recensements. Le repli quand il manque des recherches ne prend plus que des recherches de Sosa.
- Nouveaux `niveauCinqDuJour` et `restreindreParNiveau` (`Taches.kt`), tests `NiveauCinqDuJourTest`, trois anciens tests adaptés. Glossaire : « 5 du jour » mis à jour.
- Reste à faire de la refonte : (c) nouveaux menus et statut/priorité, (d) recensement, (e) citation dans la chronologie.

## v0.247 — Refonte « preuves », étape (a) : un seul décompte des 6 indicateurs

- **Synthèse** : nouveau bloc « Preuves des 6 indicateurs (Sosa) » : dates et lieux de naissance, mariage et décès de chaque Sosa, comptés Prouvés / À prouver / Manquants avec le même moteur que la fiche (`Provenance.kt`), et nombre de Sosa dont tous les indicateurs sont prouvés.
- Règles : indicateur Manquant si non renseigné ; Prouvé si l'événement est attesté par un acte ou une source cités ; sinon À prouver (saisi, déduit, recopié). Le décès n'est compté que s'il est attendu ; le mariage n'est pas compté pour une personne décédée avant 15 ans.
- Nouveau `BilanBase.kt` (fonctions pures + bloc d'affichage), tests `BilanBaseTest`. Glossaire : terme « Indicateurs (les 6) » ajouté.
- Suite de la refonte : (b) classement des « 5 du jour », (c) nouveaux menus, (d) recensement, (e) citation dans la chronologie.

## v0.246 — Sauvegarde automatique : correction de l'URI du dossier

- **Cause probable** : la création du fichier de sauvegarde recevait l'adresse de l'« arbre » du dossier choisi, alors que Android attend celle du « document » dossier (erreur « invalid URI »). Corrigé en convertissant l'adresse avant création.
- Le nom du fichier contient désormais l'heure complète (`GeneaPoche-sauvegarde-20261231-143052.gpbak`) : plus de collision entre deux sauvegardes d'une même minute.
- À confirmer sur téléphone (non reproductible ici) : activer la sauvegarde automatique dans le dossier Download puis vérifier la présence du fichier.
- Glossaire d'aide : non touché.

## v0.245 — Saisie d'un acte : listes de personnes réduites

- **Mariage** : les homonymes proposés pour le marié sont des hommes seulement (fiches sans sexe incluses).
- **Tous les actes** : les personnes proposées (choix d'une personne, homonymes, pères et mères, parents de la mariée, parrain et marraine, témoins) sont filtrées par la date de naissance : aucune personne née après l'année de l'acte, aucune de plus de 110 ans à cette date. Une date inconnue (acte ou naissance) ne retire jamais personne.
- Nouvelle fonction pure `plausiblesALActe` (`LogiqueActe.kt`), 4 tests (`PlausiblesALActeTest`).
- Glossaire d'aide : non touché.

## v0.244 — Noms des exports (reprise de la v0.242) et R8 sans optimisation

- **Export** : noms `v0244-210.gpbak`, `v0244-210.ged`, `v0244-210.gpged` ; branche : `v0244-branche.ged`. Code identique à celui de la v0.242 (`nomFichierExport`, 4 tests).
- **Release** : R8 conserve réduction et renommage (APK léger) mais n'optimise plus le code (`-dontoptimize` dans `proguard-rules.pro`). Hypothèse, non prouvée : les optimisations de R8 expliquent les plantages à l'ouverture des v0.237 et v0.242. Si la v0.244 plante encore, retour à la v0.243.
- Glossaire d'aide : non touché.

## v0.243 — Retour au code de la v0.241 (la v0.242 plantait à l'installation)

- Code **identique à la v0.241** (version validée), avec un numéro plus élevé. Seuls les workflows ont changé depuis : Gradle 9.9.4 partout (corrigé par le propriétaire).
- Le nommage des exports (v0.242) est retiré, dans l'attente de la cause du plantage.
- Glossaire d'aide : non touché.

## v0.242 — Noms des fichiers exportés : version et nombre de personnes

- **Export** (GEDCOM `.ged`, chiffré `.gpged`, sauvegarde `.gpbak`) : le nom proposé devient `v0242-210.gpbak` (version, puis nombre de personnes). Pour une branche : `v0242-branche.ged` (le nombre de personnes exportées n'est pas connu à ce stade).
- Nouvelle fonction pure `nomFichierExport` (`VersionApp.kt`), 4 tests (`NomFichierExportTest`).
- Glossaire d'aide : non touché (aucun terme ni écran modifié).

## v0.241 — Import GEDCOM en fusion : les sources et citations sont apportées

- **Fusion** : les sources du fichier importé s'ajoutent à la base (une source est reconnue, donc non dupliquée, si titre, cote et commune sont identiques, sans accents ni casse) ; leurs citations sont rattachées aux bonnes fiches, sans doublon (même source, personne, cible, page et numéro d'acte). Un second import du même fichier n'ajoute rien. Rien n'est modifié ni supprimé dans la base.
- Le message de fin d'import indique les sources et citations ajoutées.
- Nouveau `FusionSources.kt` (fonction pure) ; `fusionnerImportees` renvoie aussi la correspondance des identifiants. 5 tests (`FusionSourcesTest`).
- **Accessibilité** : abandonnée (décision du propriétaire, qui ne l'utilise pas ; la tentative de la v0.237 a été retirée).
- **Banc émulateur** : pause de 9 s avant le nettoyage des données (les enregistrements de fond du test précédent finissaient parfois après, d'où un « Données illisibles » sporadique sur la tablette).
- Seul `MainActivity.kt` est touché, de quelques lignes dans `fusionnerBase`.

## v0.240 — Retour au code de la v0.236 (version stabilisée)

- Constat du propriétaire : la v0.236 fonctionne ; la v0.237 plante dès le démarrage (avant tout écran), de même que la v0.238 et la v0.239 (qui reprenait le code de la v0.237). Le banc de test (APK debug) restait vert : la cause n'est pas établie.
- La v0.240 reprend **exactement** le code de la v0.236, avec un numéro supérieur, pour s'installer par-dessus sans perte.
- Seul le changement de la v0.237 (accessibilité : `MenuIcones.kt`, `Outils.kt`) est retiré, avec `AccessibiliteTest`. Il sera réintroduit et testé à part, sur APK release, avant toute autre évolution.
- **À ignorer** : les APK des v0.237, v0.238 et v0.239.

## v0.239 — Retour au code de la v0.237 (plantage au démarrage de la v0.238)

- La v0.238 (encodage `\uXXXX`, extraction d'`EtatApplication.kt` et `CartesPersonnes.kt`) a planté dès le démarrage, avant tout écran, sur le téléphone du propriétaire (APK release, installé par-dessus la v0.237). Cause non établie : le banc (APK debug) était vert.
- La v0.239 reprend **exactement** le code de la v0.237 (qui fonctionnait) avec un numéro de version supérieur, pour pouvoir s'installer par-dessus sans perte. Si elle démarre, la cause est dans les changements de la v0.238, qui seront réintroduits séparément (encodage seul, puis découpage seul) pour la trouver.
- **À ignorer** : l'APK de la v0.238.

## v0.238 — Maintenabilité : encodage uniforme et fichiers allégés

- **Encodage** : 421 lignes de 39 fichiers écrivaient leurs textes en UTF-8 brut ; elles passent en `\uXXXX` comme le reste (CONTRIBUTING.md). Le texte compilé est identique. Nouveau test `EncodageSourcesTest` : aucun caractère non ASCII hors commentaires.
- **Découpage sans changement de code** : `EcranApplication.kt` passe de 2 215 à 1 877 lignes ; `EtatApplication.kt` (état, actions, barre d'onglets) et `CartesPersonnes.kt` (carte d'une personne, branche d'un grand-parent) sont extraits tels quels.
- **Non fait, volontairement** : `MainActivity.kt` (2 789 lignes) n'est pas touché ; l'écran principal (`EcranApplication`, une seule fonction composable qui partage son état local) n'est pas fragmenté sans pouvoir le tester sur appareil. Plus gros fichiers au 30 décembre : MainActivity 2 789, EcranApplication 1 877, Fiches 1 840, SaisieActe 1 830, Journal 1 367.
- Aucune fonction modifiée.

## v0.237 — Accessibilité (TalkBack) et décision sur les icônes

- **Tuiles des menus Journal et Arbre** : rôle « onglet » et état « sélectionné » annoncés ; l'emoji décoratif n'est plus lu (seul le libellé l'est).
- **Boîte à outils** : lignes annoncées comme boutons, emoji et chevron muets, fil d'Ariane « Boîte à outils » annoncé comme bouton.
- **Vérification de l'audit** : les 28 `contentDescription = null` sont des icônes décoratives placées à côté d'un texte (le « null » évite une double annonce) ; tous les boutons-icônes ont une description. Un test (`AccessibiliteTest`) interdit désormais un `IconButton` sans description et garde les tuiles accessibles.
- **Icônes emoji** : conservées. Des icônes vectorielles demanderaient la bibliothèque `material-icons-extended` (l'application n'embarque que `material-icons-core`, d'où un APK léger de 2,66 Mo) ; l'accessibilité étant réglée, le gain est seulement esthétique. Décision à rouvrir si l'aspect varie trop selon le fabricant du téléphone.
- **Banc émulateur** : l'étape « Saisie : onglet » réessaie jusqu'à 8 fois (échec sporadique sur la tablette après une restauration de données, vu aussi en v0.231).
- Rien d'autre n'est modifié. Non vérifié sur un téléphone avec TalkBack.

## v0.236 — Équivalences avec Heredis

- **Paramétrages > Aide > Équivalences avec Heredis** : 17 correspondances entre le vocabulaire de Heredis (individu, union, événements majeurs et mineurs, témoins, sources, numérotations, implexe, éventail, GEDCOM…) et GénéaPoche. Ce qui n'existe pas est dit « Non disponible » : numérotation Pélissier, médias, individu confidentiel, recherche et sauvegarde en ligne.
- Colonne Heredis tirée de l'aide officielle de Heredis, colonne GénéaPoche vérifiée dans le code : sources et fichiers dans `docs/EQUIVALENCES-HEREDIS.md`.
- Deux tests ajoutés (`AidePremiersPasTest`). Aucune autre fonction modifiée.

## v0.235 — Guide d'installation

- Nouveau `docs/INSTALLATION.md` : télécharger le bon APK (release), autoriser l'installation, premier lancement (PIN, clé de récupération), mise à jour par-dessus, procédure de désinstallation avec sauvegarde `.gpbak`, vérification de la signature, dépannage.
- Section « Installation » du README simplifiée, avec renvoi au guide.
- À prévoir pour plus tard : proposer au propriétaire de créer lui-même sa clé de signature privée et ses secrets GitHub (les valeurs de la v0.234 sont passées par une conversation). Aucune fonction modifiée.

## v0.234 — Clé de signature privée effective

- La v0.233 a été publiée avec la clé du dépôt : le secret `KEYSTORE_BASE64` était vide. **À ne pas installer.** À partir de la v0.234, l'APK release est signé par la clé privée des secrets GitHub (une désinstallation, sauvegarde `.gpbak` avant).
- Aucune fonction modifiée. Détails dans `docs/SIGNATURE.md`.

## v0.233 — Clé de signature privée (APK release)

- L'APK **release** est désormais signé avec une clé privée conservée dans les secrets GitHub (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`), et non plus avec la clé publique du dépôt. Le changement de clé impose **une** désinstallation (sauvegarde `.gpbak` avant).
- L'APK **debug** reste signé avec la clé du dépôt : il ne se met pas à jour par-dessus un APK release, et inversement. Installer toujours le **release**.
- Aucune fonction modifiée. Détails dans `docs/SIGNATURE.md`.

## v0.232 — Fin des mises à jour Dependabot

- Les trois PR restantes ont été fusionnées par le propriétaire : Gradle 9.9.4 (#253), `actions/setup-java` 6.3.0 (#234), `gradle/actions/setup-gradle` 6.5.0 (#252). CI et banc émulateur verts sur la branche principale après ces fusions.
- Documents mis à jour (Gradle 9.9.4). Aucune fonction modifiée.

## v0.231 — Mises à jour de dépendances (Dependabot)

- **Traitées ici** : BOM Compose 2026.11.01 → 2026.12.00 (PR #235), `androidx.core:core-ktx` 1.19.1 → 1.20.0 (PR #269), `org.json:json` (tests JVM seulement) 20260814 → 20261213 (PR #254).
- **À fusionner par le propriétaire** (fichiers protégés : flux de travail et enveloppe Gradle) : #234 `setup-java` 6.3.0, #252 `setup-gradle` 6.5.0, #253 Gradle 9.9.4.
- Aucune fonction modifiée.

## v0.230 — Aide intégrée : Premiers pas et Glossaire

- **Paramétrages > Aide > Premiers pas** : sept étapes (démarrer, définir le de cujus, saisir, se repérer dans le Journal, visualiser, outils, protéger les données).
- **Paramétrages > Aide > Glossaire** : 26 termes (Sosa-Stradonitz, d'Aboville, « 5 du jour », implexe, consanguinité, Complétude, Négatives, Manques, .gpbak et .gpged…) avec recherche sans accents ni casse. Textes fixes, hors connexion, sans date historique.
- **Banc émulateur** : `preparerDonnees` supprime d'abord tous les fichiers de données (`carnets.bin` et `negatives.bin` manquaient à la liste du banc : chiffrés avec l'ancienne clé, ils s'affichaient « Données illisibles » au test suivant). Échec vu aussi sur la v0.229 : sans lien avec l'application.
- Nouveau fichier `AidePremiersPas.kt`, test `AidePremiersPasTest` (termes uniques et triés, aucune forme de vouvoiement). Suite de l'audit du 28 décembre 2026 (point 2, première partie ; reste la page « Équivalences avec Heredis »).

## v0.229 — Premier lancement et menu Paramétrages

- **Base vide (premier lancement)** : l'onglet Personnes propose trois boutons, « Créer la première personne », « Importer un fichier GEDCOM (Heredis, Geneanet…) » et « Restaurer une sauvegarde (.gpbak) », au lieu d'un simple texte. Un rappel indique que tout reste sur le téléphone, chiffré par le code PIN.
- **Menu Paramétrages** (icône en haut) en rubriques : Échanger (export, import), Sauvegardes (chiffrée, automatique, trois restaurations), Sécurité (code PIN, délai de verrouillage), Base (de cujus), Diagnostic (dernier incident, seulement s'il existe), Zone dangereuse (« Vider la base », tout en bas). Le titre devient « Paramétrages », comme l'icône.
- **Banc émulateur** : il appuie désormais sur « Wait » quand l'émulateur affiche « Pixel Launcher isn't responding » au démarrage (blocage vu aux v0.226, v0.227, v0.228 et deux fois en v0.229, sans lien avec l'application).
- Aucune autre fonction modifiée. Suite de l'audit du 28 décembre 2026 (points 3 et 7).

## v0.228 — Nettoyage complet (dépôt, code, documents) et audit

- **Texte erroné corrigé** : l'écran de création du code PIN affirmait que la recherche d'archives passait par le navigateur et lui transmettait la commune. C'était faux depuis la v0.33 ; la phrase dit maintenant que l'application n'a aucun accès à Internet.
- **Menu principal** : « Importer un GEDCOM (remplace la base) » devient « Importer un GEDCOM (comparer, puis fusionner ou remplacer) ».
- **Code mort supprimé** : 760 lignes de fonctions jamais appelées (ancien onglet Tâches, anciennes cartes du Journal, anciens dialogues d'édition, fonctions de calcul abandonnées).
- **Textes** : « ... » remplacé par « … » dans 27 messages.
- **Documents remis d'aplomb** : README (liste des fonctions réécrite, historique renvoyé au CHANGELOG), CONTRIBUTING (règles réelles : infinitif, charte, performance), ARCHITECTURE (nombre de lignes), RESTE-A-FAIRE (état, dépendances, branches, release courante). `docs/BRANCHES-A-SUPPRIMER-2026-12-10.md` supprimé (obsolète).
- **Garde-fou nouveau** : `CoherenceDocumentationTest` fait échouer la CI si la version, les nombres de fichiers, de tests ou de lignes, ou la date écrits dans les documents ne correspondent pas au code.
- **Audit** : `docs/AUDIT-2026-12-28.md` (priorités avant de proposer l'application à d'autres, liste des branches à supprimer).
- Aucune fonction nouvelle.

## v0.227 — Esthétique : marges, icônes, couleurs

- **Marges** : une seule échelle (2, 4, 8, 12, 16, 24 dp) dans tous les écrans ordinaires ; les valeurs intermédiaires (1, 3, 5, 6, 7, 9, 10, 14, 20 dp) sont ramenées à l'échelle (243 réglages). Les écrans à géométrie fixe (arbres, frise, éditeur, outils d'histoire) ne changent pas.
- **Icônes** : tailles ramenées à 16, 20, 24, 32 ou 40 dp (boutons-icônes de 32 dp au lieu de 30 dp, plus faciles à toucher).
- **Couleurs** : les cartes d'avertissement ambre du diagnostic et les accents bleu, violet, orange, rouge sont nommés une seule fois (`Esthetique.kt`) ; 33 couleurs écrites en dur remplacées.
- Un test interdit désormais les valeurs hors échelle. Pas de mode sombre à adapter : l'application suit le système.
- Rien n'a pu être vérifié à l'œil ici : l'effet est à juger sur le téléphone.

## v0.226 — Implexe et consanguinité

- **Écran Complétude de l'arbre** (centre de l'arbre) : taux d'implexe, places connues et ancêtres distincts par génération, liste des ancêtres présents plusieurs fois (toucher une ligne : la personne devient le centre).
- **Consanguinité** : coefficient de Wright de la personne centrale, calculé d'après les seuls liens père et mère enregistrés (enfant de cousins germains : 6,25 % ; de frère et sœur : 25 %). Les ancêtres inconnus ne sont pas supposés : la valeur réelle peut être plus élevée.
- Calcul hors du fil principal, avec garde contre les cycles et limite de durée.

## v0.225 — Opération nettoyage

- **« Nettoyer la base… »** (Synthèse du Journal) : ouvre un aperçu, sans rien modifier. Les seules corrections automatiques sont les espaces superflus (début, fin, doubles) dans les noms, prénoms, professions, dates et lieux, appliquées uniquement après validation.
- **À examiner à la main** (jamais modifié par le nettoyage) : doublons possibles, dates non reconnues, communes écrites de plusieurs façons, fiches sans aucun lien familial, fiches sans nom.
- Un champ modifié entre l'aperçu et l'application n'est pas touché.

## v0.224 — Comparateur GEDCOM avant import

- **Comparaison avant l'import** : la fenêtre de confirmation d'un fichier GEDCOM affiche maintenant combien de personnes sont nouvelles, déjà présentes (identiques, complétées par le fichier) ou en conflit, avec le nombre de liens familiaux nouveaux, de sources et de citations. Le bouton « Voir le détail » liste les conflits (valeur de la base et valeur du fichier), les champs apportés et les nouvelles personnes.
- Rien ne change dans la base tant que Fusionner ou Remplacer n'est pas choisi. En cas de conflit, la fusion conserve la valeur de la base (règle inchangée).
- **Fusion plus rapide** : la reconnaissance des personnes déjà présentes utilise un index au lieu de parcourir toute la base pour chaque personne importée.

## v0.223 — « 5 du jour » Geneanet rapides, menu du thème supprimé

- **Observations Geneanet (« 5 du jour », Synthèse)** : sur une base de 5 000 personnes dont 400 fiches portent un texte Geneanet, le calcul dépassait **60 secondes** (abandonné) sur un ordinateur ; il prend maintenant **environ 1,8 s** (même résultat : mêmes 311 observations). Causes corrigées : la mémoire des analyses de texte ne gardait que 64 blocs (tout était refait, et les mémos du calcul global ne servaient jamais) ; les expressions régulières des noms approchants étaient recompilées à chaque comparaison ; chaque personne reparcourait tous les blocs Geneanet de la base. Désormais : mémoire de 4 000 blocs, noms normalisés mémorisés, candidats regroupés par prénom, effectifs d'homonymes calculés une fois, et **index inverse** (chaque bloc désigne une fois les fiches qu'il concerne).
- **Bouton « Autres »** : il ne relance plus le calcul complet, il choisit seulement une autre ligne dans la liste déjà calculée.
- **Thème** : le menu « Thème : clair, sombre ou système » est supprimé ; l'application suit toujours le réglage du système (plus de mode clair imposé).
- **Mesures** (`ProfilCalculsTest`) : le test échoue si ce calcul dépasse 6 s.
- **Reste à faire** : liste remise en ordre de priorité (voir `docs/RESTE-A-FAIRE.md`).

## v0.222 — Correction de la lenteur des calculs

Mesures sur 5 000 personnes (ordinateur de l'intégration continue, avant → après) : export GEDCOM 5,9 s → 0,8 s ; import GEDCOM 4,7 s → 1,1 s ; réimport 3,9 s → 1,0 s ; statistiques 0,3 s (citations indexées). Sur téléphone, les durées sont plusieurs fois supérieures mais les gains sont du même ordre.

- **Export et import GEDCOM** : une recherche linéaire dans toute la base à chaque lien de famille (temps proportionnel au carré du nombre de personnes) est remplacée par un index ; les citations sont regroupées par personne une seule fois.
- **Écran Personnes** : les listes triées et filtrées (A-Z, Sosa, Autres, recherche, en-têtes de générations) sont mémorisées et ne sont recalculées que si les données changent ; avant, toute la base était retriée à chaque frappe ou dépli.
- **Journal** : le « hachage » de toutes les fiches à chaque redessin est remplacé par un simple numéro de version des données.
- **Démarrage** : le diagnostic annoncé au déverrouillage (anomalies, doublons, branches isolées, anniversaires) se calcule hors du fil principal ; il figeait l'écran.
- **Statistiques** : plus de balayage de tout le carnet de citations pour chaque personne. **Cohérence des dates** : analyses de dates mémorisées.
- **Test de mesure** (`ProfilCalculsTest`) : chronomètre seize calculs sur 5 000 personnes, désigne les fonctions lentes et échoue si l'import ou l'export redevient lent.
- Évolutions suspendues tant que la lenteur n'est pas confirmée réglée sur le téléphone.

## v0.221 — Suite : couleurs du thème sur tous les écrans

- **Titres, boutons texte et flèches** (vert foncé fixe) : ils prennent désormais la couleur d'accent du thème (Journal, Fiches, Sources, Notes, Recherches, Tâches, Outils, Saisie d'acte, Arbres…). En mode sombre, ils restent lisibles au lieu de vert foncé sur fond sombre.
- **Fonds et contours neutres** (beiges et verts pâles fixes, contours verts) : remplacés par les surfaces et contours du thème.
- **Inchangé volontairement** : cartes d'avertissement ambre, pastilles de couleur par type d'acte (Tableau), cartes de chaleur de la géographie, couleurs de priorité des tâches ; leur lisibilité en mode sombre reste à vérifier écran par écran.

## v0.220 — Tendances de décembre 2026 : lisibilité et thème

Retenu parmi les tendances relevées (textes plus grands et plus lisibles, palette sobre à un accent, mode sombre dès la conception, accessibilité, esprit Material 3 Expressive) ; écartés : effets de verre translucide, IA générative, interactions vocales (hors sujet pour une application hors ligne).

- **Texte** : corps de texte 15 sp (au lieu de 14) et petit texte 13 sp (au lieu de 12) dans la typographie de l'application.
- **Tuiles des menus** (Journal, Arbre, Boîte à outils) : couleurs prises dans le thème (elles suivent donc le mode sombre), icône 22 sp, libellé 12 sp, hauteur minimale 56 dp.
- **Fil d'Ariane** : 13 sp, couleur d'accent du thème, texte secondaire plus contrasté.
- **Garde-fou** : le test de charte interdit les couleurs brutes dans ces deux fichiers.
- **Reste à faire** : même conversion vers les couleurs du thème pour les autres écrans (Journal, Sources, Tableau…), marges et icônes.

## v0.219 — Première étape de l'uniformité visuelle

- **Coins** : deux rayons seulement (8 dp pour les petits éléments, 12 dp pour les cartes, tuiles et bandeaux) ; les thèmes Material suivent (8 / 8 / 12 / 16 / 24 dp).
- **Textes** : plus de 10 sp ni de 15 sp (11 sp minimum hors arbres et frise, où la géométrie est fixe ; 15 devient 14).
- **Gris** : quatre gris nommés (`Esthetique.kt`) au lieu de valeurs recopiées.
- **Garde-fou** : un test refuse les coins, tailles de texte et gris hors charte.
- **Reste à faire** : couleurs métier, marges, icônes et fil d'Ariane écran par écran (voir « Reste à faire »).

## v0.218 — Lieux Heredis, symboles Geneanet, textes à l'infinitif

- **Export GEDCOM des lieux** : format positionnel de Heredis (`Ville,Code,Département,,France,Subdivision`) avec l'en-tête `PLAC / FORM`. « Paris 10e, Paris » devient ville « Paris » + subdivision « 10e » ; une précision (« Ferme du Bois ») va en subdivision. L'import reconnaît ce format et reconstitue le lieu interne. Lieux étrangers : format habituel inchangé. **Hypothèse non vérifiée sur un vrai Heredis** : code INSEE placé dans la colonne « Code postal ».
- **Geneanet** : « †1869 » = décédé en 1869 ; « °1854 » = né en 1854 ; « ~1873 » = vers 1873 (affiché « vers 1873 » dans les observations).
- **Textes de l'application** : vouvoiement et impératifs remplacés partout par l'infinitif (« Saisissez » devient « Saisir ») ; un test vérifie qu'aucun ne revient.
- **Esthétique** : règle d'uniformité et grande révision ajoutées au skill de publication ; la révision visuelle de l'ensemble de l'application reste à faire par étapes.

## v0.217 — Code INSEE masqué, Sosa, Geneanet

- **Code INSEE** : plus aucun numéro de commune à l'écran (suggestions, champs, anciennes communes) ; il reste dans le lieu enregistré, pour la conversion et les allers-retours Heredis.
- **Personnes > Sosa** : bouton « › » à droite de chaque ligne pour ouvrir la fiche (le toucher du nom replie ou déplie).
- **Geneanet** : noms approchants avec ou sans accent, noms composés ou non, particules (Le, De, Du…) ignorées, finales ER / ERT / ERRE et AN / AND / ANT / EN / ENT.
- **Reste à faire** : le point « Évolution du patronyme » est supprimé.

## v0.216 — Menus à icônes, Sosa, Geneanet, frise

- **Journal et Arbre** : menus à tuiles avec icônes et fil d'Ariane (même principe que la Boîte à outils).
- **Sosa** (liste Personnes) : chaque ligne affiche son nombre de recherches ouvertes (rien si aucune) ; plus de coche ni de croix d'identité.
- **Geneanet** : un nombre entre parenthèses est l'année de naissance ; un nom de famille approchant (Dupont / Dupond, Lemaitre / Lemaistre) est le même nom.
- **Boîte à outils > Communes** : anciennes communes classées de A à Z, par lettre.
- **Journal > Manques** : G4 Trisaïeux, G5 Quadrisaïeux (la liste affichait « Ancêtres ») ; idem dans la vue Complétude de l'arbre.
- **Recherches négatives** : liste groupée par commune, chaque recherche réduite à son titre (le détail se déplie). **Recherches > En cours** : titre seul.
- **En même temps** : frise plus haute, repères légers des années et, après zoom, des mois.
- **Fiche > Chronologie** : appui long sur un recensement = modifier sa citation.
- **Idées à venir** : liste mise à jour (outils supplémentaires : paléographie, anciens métiers, etc.).

## v0.215 — Lieux, verrouillage, Recherches fusionnées, « En même temps » zoomable, Boîte à outils

- **Export des lieux** : « Paris 10e, Paris », « Ferme du Bois, Plouguerneau, Finistère » (précision, commune, département ; plus de code INSEE ni de « France »), relu à l'import. Le contrôle de la commune accepte une précision et le département.
- **Verrouillage** : après le déverrouillage, l'écran et la personne affichés avant le verrouillage reviennent. **Personnes** depuis l'arbre : ouvre la fiche de la personne centrale.
- **Fiche** : un recensement sourcé figure dans la chronologie ; « Recherches » : « À compléter » est fondu dans la Synthèse (bloc replié), le texte « Identifiant interne » est supprimé.
- **Sosa / AZ / Autres** : plus de coche d'identité ni de croix sur Sosa ; AZ et Autres affichent les indicateurs.
- **Geneanet** : « Grands parents…, oncles et tantes » n'est plus pris pour la fratrie ; bouton « Recherche » retiré de l'observation. **Manques** : « Trisaïeux », « Quadrisaïeux ».
- **Recherches négatives** : moteur de recherche, liste groupée par commune et dépliable. **En cours** : titre seul.
- **En même temps** : barre du temps plus large, « Sa vie » et « Enfants », période par appui long sur le titre, zoom au pincement (jusqu'aux jours), toucher un repère affiche date et détail.
- **Boîte à outils** : accueil en groupes avec icônes, fil d'Ariane.
- **Reste à faire** : items « révision du tableau », « révision des recherches négatives » et « suite de En même temps » retirés.

## v0.214 — 5 du jour garantis, chronologie, Communes, « En même temps » refondu

- **5 du jour** : les trois « autres » recherches sont toujours trouvées (repli par niveaux) ; l'actualisation remplace les cinq.
- **Personnes** : un seul bouton « Sosa (n) » (regroupement par génération) ; chaque ligne affiche son nombre de recherches ouvertes (rien s'il n'y en a pas).
- **Geneanet** : un numéro ou des années après « Homme » / « Femme » ne sont plus pris pour un prénom ; nouvelles observations « Années à vérifier » quand les années de Geneanet et celles de la base diffèrent de plus de 2 ans (jamais de correction automatique).
- **Chronologie** : date complète (jour, mois) pour les événements libres, enfants, parrainages et événements de famille ; un événement d'année seule vient après les événements datés de l'année. Un **recensement** (ou tout événement avec source) rappelle sa **citation**.
- **Outils > Communes** : classées par ordre alphabétique, regroupées par commune actuelle (dépliables) ; appui long pour modifier une conversion saisie.
- **En même temps** : menu « Sosa 1 à 15 » supprimé ; période modifiable à la main ; frise de repères (personnels, déduits, histoire) avec zoom et détail ; cases remplies selon la part de la période vécue ; toucher une case choisit la personne (appui long : fiche).

## v0.213 — 5 du jour recomposés, Personnes, corrections

- **5 du jour** : exactement 1 observation Geneanet + 1 changement de branche + 3 autres recherches ; l'actualisation remplace les cinq. Les textes longs se **déplient** (aussi dans les listes de recherches).
- **G4 Trisaïeux, G5 Quadrisaïeux** (titres de génération).
- **Épingles** : fin anneau blanc entre le contour et la couleur ; plus d'épingles une fois la recherche terminée (preuve apportée).
- **Chronologie** : ordre logique au sein d'une même année (décès d'un conjoint avant le décès, etc.).
- **Saisie d'un enfant** : seules les fiches d'âge réaliste sont proposées (parent né 13 à 55 ans, mère, ou 80 ans, père, avant l'enfant).
- **Personnes** : recherche par date ; Sosa regroupés par génération (dépliés par défaut, repliables) avec nombre de personnes et de recherches ouvertes ; toucher « Personnes » depuis un autre menu montre la fiche sélectionnée, le retoucher rouvre la liste Sosa.
- **Geneanet** : « Homme » et « Femme » ne sont plus pris pour des prénoms.
- **Recherche sans résultat** : la commune est contrôlée (suggestions de la base, refus d'une commune inconnue).
- **Choisir la personne** : date de naissance affichée partout. **En cours** : notes repliables. **Statut** modifié : tous les écrans se mettent à jour immédiatement.

## v0.212 — Outils > « En même temps » (période et population reliée)

- **Outils > Année devient « En même temps »** : au lieu d'une année, une **période** réglée par une barre du temps à deux curseurs (de la naissance au décès de la personne choisie par défaut : la dernière fiche ouverte ; décès inconnu : 80 ans après la naissance, signalé et modifiable). Boutons « Sa vie », « Naissance », « Tout ».
- **Schéma relié** : seules les personnes en vie pendant la période sont affichées, avec leurs liens (filiation en pyramide, père à gauche et mère à droite, union ⚭, conjoints sous la personne choisie). Population : la personne choisie + 3 générations d'ascendants (+ option frères, sœurs et conjoints), ou les Sosa 1 à 15. Toucher une carte ouvre la fiche. Une personne sans aucune date n'est jamais affichée (elle est comptée) ; avec une seule date, la vie est supposée d'au plus 100 ans (signalé) ; les années calculées portent « ~ ».
- Listes sous le schéma : **Présents** (relation, âge au début de la période), **Événements** (naissances, mariages, décès ; toucher un événement règle la période sur son année : « qui pouvait être témoin ? »), **Histoire** de la période (repères et changements de régime embarqués), et note de recherche.

## v0.211 — Cercle des Sosa 1 à 15, changement de branche lié, actualisation corrigée

- **Fiche > Recherches > À compléter** : « Acte de naissance non rattaché » n'apparaît plus quand l'acte de naissance est coché « Enregistré » ou quand une citation vise la naissance (avant, seul le type de la source comptait, pas la coche ni la cible de la citation).
- **Cercle des Sosa 1 à 15** : tant qu'une de ces personnes n'a pas toutes ses informations prouvées (identité, naissance, décès attendu, unions : acte ou source cités), le **changement de branche** et les **5 du jour** restent dans ce cercle.
- **Changement de branche** : la personne proposée est un Sosa lié du cercle (plus de descendant homonyme, par exemple Sosa 24 pour la branche du Sosa 12) ; le bouton indique le numéro Sosa (« Ouvrir Jean (Sosa 12) »).
- **5 du jour** : recherches des Sosa 1 à 15 tant que le cercle n'est pas entièrement prouvé ; ensuite on reprend les générations 1 à 4 puis on monte. **Actualisation** : la recherche de branche change maintenant aussi (elle ne restait jamais la même), en plus des autres recherches et de l'observation Geneanet.

## v0.210 — Fiche « Recherches » avec provenance, identifiant unique, 5 du jour complété

- **Fiche > Recherches** (remplace « Synthèse » et « Manques », réunis sur un seul onglet) : le tableau en colonnes est supprimé. Chaque élément (identité, naissance, baptême, mariages, enfants, décès, sépulture…) est une carte indiquant sa **provenance** : **✔ Prouvé** dès qu'un acte ou une source est cité (ou qu'un acte est « enregistré »), **⚠ À prouver** pour toute information déduite, recopiée de Geneanet, créée depuis un autre acte ou saisie sans source, **○ Manquant** sinon. Les dates approximatives ou incomplètes sont signalées « à corriger ». Toucher une carte ouvre la saisie de la recherche (inchangée). Le bloc « À compléter » (ex-Manques) est dessous.
- **Identifiant interne unique** (NOM-PRÉNOMS-ANNÉE DE NAISSANCE) affiché sur l'onglet, avec alerte si une autre fiche porte le même (doublon possible). Il se déduit de la fiche et n'est pas exporté.
- **Homonymes** : les observations Geneanet de deux homonymes ne sont plus confondues (déduplication et conversion en recherche par personne ; précision « né(e) en … » ajoutée).
- **Personnes > Sosa** : regroupement par génération (en-têtes avec le nombre d'ancêtres connus sur le nombre possible).
- **Journal > Synthèse** : « Changement de branche » (commentaire supprimé) ; « Observations Geneanet » dans un bloc avec le nombre d'observations et de personnes concernées.
- **5 du jour** : générations 1 à 3 tant qu'elles fournissent 4 recherches, sinon on monte (4 recherches + 1 observation Geneanet = 5) ; l'actualisation donne de nouveau 5 nouvelles recherches (elle élargit la génération si besoin).
- **En cours** : « Bloc libre » devient « Note » ; le titre (« Saisie libre ») se modifie par appui long.
- **Épingles** : plus hautes, aiguille fine, couleur dans la tête seulement.

## v0.209 — Menu « En cours », statut « Suspendue », priorités selon le rang

- **Journal > En cours** (nouveau menu, après Synthèse et Recherches) : les recherches au statut « En cours » y figurent automatiquement, et toute recherche passée « En cours » (ici ou dans sa fenêtre de modification) s'y affiche ; **« + Recherche existante »** en ajoute une (statut « En cours » aussitôt). **Blocs libres** de saisie : texte libre, **« + Personne existante »** (plusieurs possibles), toucher un nom ouvre la fiche. Les blocs sont conservés avec le registre chiffré et la sauvegarde `.gpbak`.
- **Statut « Suspendue »** ajouté partout (fenêtre de recherche, tableau, épingles et filtres du Journal) ; une recherche suspendue n'est jamais proposée dans le 5 du jour.
- **Suppression d'une recherche** : elle est définitive (sa note est recopiée dans les notes de la personne), mais la même recherche peut être recréée automatiquement tant que la donnée manque ; « Suspendue » permet de la garder sans qu'elle revienne.
- **5 du jour** : seules les recherches des trois premières générations (vous, parents, grands-parents, Sosa 1 à 7) tant qu'il en reste ; on monte d'une génération dès qu'elles sont terminées.
- **Priorités** : haute pour les Sosa, normale pour les latéraux, basse pour les autres (bascule unique au premier lancement, valeur par défaut des nouvelles recherches ; vos changements ultérieurs sont respectés).
- Épingles de couleur : couleur dans la tête uniquement. Fiche : onglet intitulé « Synthèse ».

## v0.208 — Correctif : arrêt au démarrage de la v0.207 (version de diagnostic)

- **Arrêt au démarrage de la v0.207** (APK release, certains téléphones) : le suivi local des ouvertures de fiches, ajouté en v0.207 et seul changement exécuté dès le démarrage, est **suspendu** (`SUIVI_ACTIVITE_ACTIF = false`) pour écarter cette piste. Le bloc « changer de branche » ne signale plus que les branches incomplètes tant que le suivi est suspendu ; l'onglet Manques est conservé.
- **Trace au démarrage** : si l'application s'est arrêtée brutalement, la trace locale (sans aucune donnée généalogique) s'affiche au lancement suivant avec un bouton « Copier la trace », pour identifier la cause exacte.

## v0.207 — Onglet Manques, fonction anti-routine

- **Fiche > Manques** : nouvel onglet qui recense, par rubrique (identité, naissance, filiation, union, enfants, décès, profession, sources), tout ce qui manque sur la personne, avec une jauge de complétude et le nombre de manques dans l'onglet.
- **Journal > Synthèse** : bloc « Et si vous changiez de branche ? » (branches ascendantes issues des arrière-grands-parents) : branche **peu consultée**, branche avec **beaucoup de données manquantes**, branche **abandonnée depuis longtemps** (plus de 90 jours sans activité).
- **Journal > 5 du jour** : une recherche ouverte d'une de ces branches passe automatiquement en tête (tournante selon le jour), repérée par « Changer de branche : … ».
- **Suivi local de l'activité** : ouvertures et modifications de fiches, enregistrées dans le fichier chiffré du registre des recherches négatives (donc dans la sauvegarde `.gpbak`) ; rien ne quitte l'appareil. Les motifs « peu consultée » et « abandonnée » n'apparaissent qu'après au moins 30 jours de suivi.

## v0.206 — Communes (Étranger, anciennes communes), synthèse repliable, Journal allégé

- **Commune** : « Étranger » sous le champ (choix du pays : « Mons, Belgique ») ; conversion des **anciennes communes** : la saisie propose « Ancienne commune : X → commune actuelle (code) » ; nouvel outil Outils > Communes (table de référence et conversions personnelles, **source obligatoire**). La table de référence ne contient que des fusions vérifiées avec leur source (aujourd'hui : les six communes réunies dans Annecy le 1er janvier 2017) ; rien n'est inventé, le reste se saisit avec sa source officielle.
- **Personnes** : le menu Aboville devient « Sosa » ; commentaire supprimé.
- **Fiche** : « + Note liée » propose les notes déjà existantes pour en rattacher une (plus de création).
- **Fiche > Recherches** : coches déduites de la fiche rétablies ; tableau encadré, sans bloc qui coupe le développement ; recensements, B et S sans saisie repliés en une ligne qui les signale.
- **Journal > Synthèse** : diagnostic accéléré (calculs en parallèle, observations Geneanet calculées à part et sans recalcul inutile) ; les observations Geneanet ne sont plus listées, seulement leur total.
- **Journal > Recherches** : « 5 du jour » en premier ; onglet Tâches et « Nouvelle tâche » supprimés ; dans « Toutes », six épingles (statut, priorité) filtrent directement.

## v0.205 — Synthèse sans recherches, Archives, menus sur deux lignes

- **Fiche > Recherches** : la liste des recherches n'est plus affichée ; seul le tableau « Synthèse » reste, avec « + Mariage » et « + Enfant » sur la ligne du titre.
- **Synthèse** : une coche pour toute saisie, rien si rien n'est saisi (plus de coche d'après les valeurs déduites de la fiche) ; le lien d'un enfant est celui de son acte de naissance ; une croix rouge ne s'affiche que pour une recherche négative enregistrée (ou une identité refusée) ; un acte « rien trouvé » enregistre aussi sa recherche négative.
- **Outils > Archives** : grille de tous les départements pour noter un lien par département (texte simple, jamais ouvert ; conservé chiffré dans la sauvegarde `.gpbak`).
- **Menus sur deux lignes** : Outils et Arbre (plus de défilement horizontal).
- **Notes** : le menu Notes quitte le Journal pour Sources (Sources | Notes).
- **Les 5 du jour** : l'actualisation renouvelle ensemble les 4 recherches et l'observation Geneanet.

## v0.204 — Les 5 du jour, tableau de synthèse compact

- **Les 5 du jour** : 1 observation Geneanet + 4 recherches, même présentation ; l'observation se convertit en recherche (aussi depuis la fiche et Journal > Synthèse) ; les actes non enregistrés ne sont plus des recherches.
- **Identité** : la ligne « Id » du tableau suit la coche de la fiche (et la modifie) ; un acte enregistré pour la personne détermine que l'identité est trouvée.
- **Tableau de synthèse** : sans commentaire, toutes les colonnes à l'écran, un symbole (✔ ❌) par cellule remplie, épingles de couleur pour St. et Pr. (aussi dans les recherches et leurs menus), intitulés abrégés (Id, N, B, M, prénoms des enfants, Mil., D, S, années), lien de l'acte de naissance pour chaque enfant.
- **Comment ?** : plus de choix Geneanet ; une source choisie remplit Registre, Du, Au et Lien.
- **Formulaire** : tous les champs dans le même cadre (police, hauteur), taille réduite.

## v0.203 — Journal allégé

- **Journal > Recherches** : menu « Tableau » supprimé (déplacé dans la fiche).
- **5 du jour** : commentaire supprimé ; plus de recherche d'actes ; ajout de 5 observations Geneanet du jour (celles qui manquent à la base).

## v0.202 — Tableau resserré, parents plus âgés, observations utiles

- **Fiche > Recherches > Synthèse** : ligne « Militaire » (hommes majeurs seulement) ; plus de lignes d'actes mais une colonne « Acte » ; « Résultat » en première colonne et premier champ de la fenêtre ; gris (non consulté), vert (trouvé), rouge (rien) ; le lien ne concerne que ce que l'on recherche (Geneanet pour « Identité », source de la commune recherchée sinon).
- **Ajouter un père / une mère** : seulement des hommes / des femmes plus âgés que la personne (année de naissance inconnue : proposé).
- **Observations Geneanet** (fiche et Journal > Synthèse) : seulement ce qui n'existe pas déjà dans la base.

## v0.201 — Fiche resserrée, tableau dans l'onglet Recherches

- **Déverrouillage** : « Saisir une phrase secrète au clavier » directement sous le pavé numérique ; l'empreinte seule, tout en bas, sans texte.
- **Fiche** : « + Geneanet », « + Source » et « + Note liée » sur une même ligne ; chaque bloc n'apparaît que s'il contient une information ; « Notes liées » liste les notes existantes dans un bloc encadré.
- **Chronologie** : décès de chaque conjoint, « Veuvage » quand l'union n'a pas pris fin par divorce ou annulation.
- **Notes > Ajouter un lien** : la date de naissance précède chaque personne (homonymes).
- **Ajouter un père / une mère** : seulement des hommes / seulement des femmes parmi les fiches existantes.
- **Fiche > Recherches** : bloc « Synthèse » = le tableau de bord de la v0.200 pour la personne ; titres figés, lignes deux fois plus basses, « Comment ? » vide par défaut, seules les données existantes sont affichées, pas de « + Mariage » ni « + Enfant » avant 15 ans, lien prérempli (Geneanet, sources), couleurs noir (non consulté), vert (trouvé), rouge (rien) ; « Non consulté / Trouvé / Rien » sur une seule ligne.
- **Observations** : si la fiche porte déjà son lien Geneanet, les observations tirées des autres fiches ne s'affichent plus ; **Journal > Synthèse** reprend toutes les observations Geneanet.
- **Corrigé** : erreur de lint (« + Source » du bloc vide).

## v0.200 — Tableau de bord des recherches et retouches

- **Nouveauté** : **Journal > Recherches > Tableau**. Pour la personne choisie, une ligne par élément utile (identité, naissance, acte de N, baptême, acte de B, mariages et actes de M, enfants, décès et acte de D, sépulture et acte de S, recensements) et des colonnes : comment (Geneanet, sources proposées), commune (contrôlée), registre, période, lien, consultation (horodatage), résultat ✔/❌, statut, priorité, notes. Tout est prérempli depuis la fiche (gris italique) et chaque saisie met à jour la recherche du journal : synchronisation partout. Lignes ajoutables pour les mariages et les enfants. Pas de mariage ni d'enfant pour les mineurs, pas de décès ni de sépulture pour les moins de 100 ans, recensements limités aux années référencées (1836-1936). Un résultat ❌ peut être ajouté au registre des recherches négatives.
- **Geneanet et doublons** : une personne n'est reconnue que par nom + tous les prénoms + année de naissance (ou identité unique si la naissance est inconnue) ; un doublon du journal exige même nom, mêmes prénoms et même naissance.
- **Fiche** : bloc vert figé en haut (naissance et décès) ; « + Source » seul quand il n'y a aucune source ; « Sans alliance » / « Sans postérité » remplacent « 0 union » / « 0 enfant » et ne sont proposés que sans union / sans enfant ; blocs Conjoint(s) et Enfant(s) masqués pour un enfant décédé jeune.
- **Biographie** : « Sa vie » raconte unions, divorces, veuvages et remariages avec dates et lieux ; les notions historiques ne s'affichent que si le bouton Histoire est actif ; la chronologie respecte l'ordre logique dans une même année et signale le veuvage.
- **Arbre / Aboville** : numéros Sosa sans cercle ; indicateurs à la place de « Fiche » ; les noms dépliés et le tri sont conservés au retour d'une fiche.
- **Saisie d'un recensement** : commune obligatoire et contrôlée.
- **Déverrouillage** : bouton d'empreinte réduit de moitié, tout en bas ; « Saisir une phrase secrète » au-dessus.
- **Recherches négatives** : la puce « Négatives » n'est plus à la verticale (rangée défilante).
- **Tests** : 50 nouveaux tests JVM ; total 591.

## v0.199 — Registre des recherches négatives

- **Nouveauté** : **Journal > Recherches > Négatives**. On y note une recherche effectuée sans résultat : commune, années (de… à…), type d'acte (naissances, baptêmes, mariages, décès, sépultures ou tous les actes), registre consulté, note. Le journal ne repropose plus une recherche **entièrement couverte** (même commune, même type d'acte, période visée comprise dans la période consultée) ; supprimer l'entrée la fait revenir.
- Sur chaque recherche du journal, bouton **« Rien trouvé : l'ajouter au registre »** (commune, période et type déjà remplis).
- Le registre est chiffré comme le reste, **inclus dans les sauvegardes .gpbak** (fusionné sans doublon à la restauration). Rien ne quitte le téléphone.
- **Fiche** : « Sans postérité » est déplacé dans le bloc **Enfant(s)** ; « Sans alliance » reste dans Conjoint(s).
- **Déverrouillage** : grand bouton rond avec une empreinte de pouce dessinée.
- **Tests** : 18 nouveaux tests JVM ; total 541.
- À confirmer sur téléphone (aspect de l'empreinte, dialogue, puces du Journal) ; sauvegarde `.gpbak` avant installation.

## v0.198 — Revue de la v0.197 : états établis fiabilisés

- **Correction** : après « Sans alliance » / « Sans postérité », les recherches correspondantes **restaient ouvertes** (notamment le mariage, resté dans la recherche groupée « Retrouver les actes non enregistrés »). Le mariage n'est plus évalué pour une personne sans alliance ; le journal de la fiche est resynchronisé aussitôt.
- **Correction** : un état devenu faux (un conjoint ou un enfant ajouté ensuite) est ignoré par le journal, n'affiche plus de ✓ et est effacé à l'enregistrement ; retirer ensuite le conjoint fait renaître la recherche.
- **Correction** : l'import d'une base (fusion avec une fiche déjà connue) reprend les états « sans alliance / sans postérité » sans jamais contredire la base.
- **Français** : messages de refus accentués et nettoyage d'un commentaire corrompu.
- **Tests** : 25 nouveaux tests JVM (refus/acceptation, recherches groupées, jeunes, indépendance entre personnes, nettoyage, GEDCOM aller-retour, fusion) ; total 523.
- À confirmer sur téléphone ; sauvegarde `.gpbak` avant installation.

## v0.197 — Sans alliance, sans postérité

- **Nouveauté** : sur la fiche, bloc Conjoint(s)/Enfants, deux états à cocher : **Sans alliance** et **Sans postérité**, pour clôturer explicitement une personne dont les recherches sont terminées (par exemple un Sosa sans union ni enfant connus).
- Les états ne se posent que si la fiche est vide du côté correspondant (pas de conjoint, pas d'enfant) : ils traduisent un constat de recherche, pas un oubli.
- **Journal** : les états posés font taire les suggestions correspondantes (conjoint, date de mariage, enfants) ; les recherches déjà ouvertes dans le journal sont archivées automatiquement à la passe suivante, comme les autres recherches devenues sans objet.
- **GEDCOM** : les deux états survivent au round-trip Heredis grâce aux balises privées `_GPSANS` / `_GPPOST` (ignorées par Heredis et les autres logiciels, réimportées sans perte, comme `_GPVERIF`).
- **Tests** : 3 nouveaux tests JVM (round-trip JSON, silence des suggestions) ; total 498.
- À confirmer sur téléphone (boutons visibles et libellés) après installation ; sauvegarde `.gpbak` avant installation, comme d'habitude.

## v0.196 — Blocs Geneanet conservés dans le .ged

- **Correction** : les blocs Geneanet n'étaient enregistrés que dans les données internes et les sauvegardes `.gpbak`, **pas dans le fichier .ged** : après une installation neuve et l'import d'un .ged, ils disparaissaient. Ils sont maintenant exportés dans le .ged (balise privée `_GPGN`, ignorée par Heredis et les autres logiciels) et relus à l'import, aussi lors d'une fusion dans une base existante (sans doublon).
- **Attention** : un .ged exporté avec une version précédente ne contient pas ces blocs. Pour les retrouver, importer la sauvegarde `.gpbak` (elle les contient) puis exporter un nouveau .ged.
- 3 nouveaux tests : 495 tests.

## v0.195 — Alerte d'erreur très visible, correction d'un figeage

- **Alerte rouge** : un encadré rouge à bordure blanche s'affiche **par-dessus tout le reste** (même par-dessus une boîte de dialogue ouverte) quand l'écran principal reste figé plus de 4 s, ou au lancement suivant un arrêt brutal de l'application. Il explique le risque, affiche le rapport technique (appareil, mémoire, pile ; aucune donnée généalogique) et propose « Copier le rapport » et « Fermer ». Rien n'est envoyé : tout reste sur l'appareil. Le rapport reste aussi dans Réglages > « Dernier incident ».
- **Cause du figeage rapporté** (Samsung SM-A325F, pile dans `Pattern.compile`) : l'analyse des textes Geneanet recompilait des expressions régulières pour chaque fiche de la base à chaque affichage d'une fiche (observations). Désormais compilées une fois, noms de la base indexés une fois, analyse mémorisée par texte.
- 1 nouveau test (garde-fou de vitesse sur 5 000 personnes) : 492 tests.

## v0.194 — Frères et sœurs de Geneanet déjà dans la base

- **Correction** : des frères et sœurs signalés « absents de la base » alors qu'ils existaient. Cause : la correspondance exigeait le même premier prénom et une année de naissance à 2 ans près, or Geneanet écrit souvent d'autres prénoms (« Anne Jacquette » pour « Jacquette ») et des années estimées (« ?1679 »).
- Désormais, une personne **déjà liée dans la base** par la relation citée (même père ou même mère pour la fratrie, parents, enfants, conjoints) est reconnue dès que tous les mots du nom et un de ses prénoms figurent dans le texte ; l'écart d'année est signalé à part (« Naissance : Geneanet 1679, fiche 1675 »).
- Si plusieurs frères et sœurs ont des prénoms voisins, le plus proche par l'année est retenu.
- 2 nouveaux tests : 491 tests.

## v0.193 — En-tête Geneanet, doublons, cadres des sources

- **En-tête Geneanet comparé à la fiche** : « Née le 28 juillet 1697 - Carhaix-Plouguer… », baptême, décès, inhumation, et « Mariée le … avec … » (comparé à l'union de la fiche). Les Observations signalent : date absente de la fiche, plus précise que la fiche, ou différente ; lieu absent ou différent. Rien n'est signalé si tout concorde.
- **Pas de doublons entre arbres** : une même information donnée par plusieurs blocs Geneanet s'affiche une seule fois, « Geneanet (Arbre A, Arbre B) : … ». Limite : regroupement des phrases identiques ; le toucher ouvre la fiche.
- **Sources > Nouvelle** : description du registre, notes (et, dans les citations, précision, extrait et notes) dans le même cadre que « Commune ».
- 6 nouveaux tests : 489 tests.

## v0.192 — Format réel des textes Geneanet

- Lecture adaptée à vos exemples réels : lignes « Homme sosa Pierre Henri BRUNO ?1727-1774 », « Femme Perrine Gléran ?1679- », « Jeanne Francoise Gall (Le) » (devient « Le Gall »), rubriques **Parents**, **Union(s) et enfant(s)**, **Frères et sœurs**, ligne « Mariée le … avec … dont ».
- La casse ne distinguant pas prénoms et nom, les personnes sont reconnues **par mots** (premier prénom + mots du nom) et départagées par les **années** : un père et un fils homonymes ne sont plus confondus, une naissance à plus de 2 ans d'écart est considérée comme une autre personne.
- Parents lus dans l'ordre père puis mère ; dans la fratrie, la personne elle-même est ignorée.
- 1 test de plus (réécriture des tests sur vos deux exemples) : 483 tests.

## v0.191 — Relations lues dans le texte Geneanet

- Le texte recopié dans le bloc Geneanet est lu pour les **relations** : rubriques *Parents*, *Grands-parents*, *Frères et sœurs*, *Enfants*, *Marié le… / Avec…*, et phrases du type « fils de X et de Y », « marié avec X », « frère de X », « père de X ».
- Dans les **Observations** de chaque personne citée : « cité comme père de X : lien déjà dans la base / absent de la base / la fiche indique un autre lien », avec l'année de naissance si elle diffère. Dans celles du propriétaire : les personnes citées **absentes de la base**, les liens manquants, les homonymes à choisir.
- Une personne n'est retenue que si une ligne la désigne nettement (prénom + NOM) ; rien n'est inventé, rien n'est enregistré, toujours **aucun accès à Internet**.
- Limite : le format exact des textes recopiés n'a pas pu être vérifié sur le site ; à ajuster avec des exemples réels.
- 7 nouveaux tests : 482 tests.

## v0.190 — Geneanet alimente les observations

- Les informations **recopiées à la main** dans le bloc Geneanet d'une fiche servent maintenant de pistes dans les **Observations** de chaque personne citée (par son premier prénom **et** son nom) : la phrase est reprise telle quelle, avec l'auteur et la fiche où elle a été recopiée (toucher ouvre cette fiche).
- Les **années citées qui ne figurent pas sur la fiche** de la personne sont signalées « à vérifier » ; un homonyme dans la base est signalé (« citation à confirmer »). Rien n'est interprété ni inventé, rien n'est enregistré : tout est recalculé à l'affichage.
- **Toujours aucun accès à Internet.**
- 6 nouveaux tests : 475 tests.

## v0.189 — Retouches

- **Fiche** : « Conjoint(s) » et « Unions » ne forment plus qu'un cadre. Chaque conjoint est une ligne que l'on touche pour ouvrir sa fiche ; dessous, le résumé de l'union (mariage, divorce…) et « Modifier » déplie l'éditeur de l'union. Le bloc « Unions » séparé (informations redondantes) disparaît.
- **Geneanet** : texte « Recopiez ici… » supprimé ; entrées repliées par défaut (une entrée neuve s'ouvre) ; plus de cadre ; **appui long sur le nom de l'auteur** pour le modifier.
- **De cujus** : la liste a un champ de recherche (prénom ou nom, sans tenir compte des accents).
- **Recherches avancées** et **Sources > Nouvelle** : tous les champs ont le même cadre que « Commune ».
- **Journal > Toutes > Enfants** : « G-1 – Génération des enfants du de cujus » (et « G-2 – Génération des petits-enfants du de cujus »).
- 3 nouveaux tests : 469 tests.

## v0.188 — Arbres, générations, sources

- **Arbres** (ascendant et descendant) : les enfants sont placés dans l'ordre chronologique des naissances, de gauche à droite ; un **Sosa** se reconnaît tout de suite (cadre vert foncé épais, numéro dans une pastille verte).
- **Arbre descendant** : zoom minimal adapté à la largeur de l'arbre.
- **Journal > Toutes** : « Enfants » (tous les numéros d'Aboville avec un point, sans Sosa, sans lettre) et « Conjoints » (numéro terminé par une lettre) sont regroupés par génération **comme les Sosa**, en montant : G-2, G-1, G0 (génération du de cujus), G1… Le premier nombre du numéro donne la génération Sosa, chaque point descend d'un cran : 2.3 = G0, 44.2.3 = G3, 226.4a = G6, 132.1.2.1b = G4. « Autres » n'affiche plus de point d'interrogation.
- **Sources** : le champ « Transcription » devient **« Description du registre »** (exemple de saisie fourni) ; description et notes sont maintenant **affichées dans le carnet de sources** (elles étaient enregistrées et exportées mais invisibles), et prises en compte par la recherche. Nouveaux types **« Registre des naissances / baptêmes / mariages / décès / sépultures »**, exportés comme l'événement GEDCOM correspondant ; les types existants ne sont ni renommés ni migrés.
- **Geneanet** : champs Auteur et Lien compacts (une ligne basse) ; le texte saisi est conservé quand on replie puis déplie le bloc (la liste était figée à l'ouverture de la fiche).
- 2 nouveaux tests : 466 tests.

## v0.187 — Retours sur la v0.186

- **Notes : correctif important.** Les carnets (et les notes libres du Journal) étaient lus avant la saisie du PIN, donc vides à chaque lancement ; le premier enregistrement écrasait alors le fichier : **c'est la cause de la disparition de votre carnet**. Ils sont maintenant lus après le déverrouillage. Pour retrouver un carnet perdu : restaurer la sauvegarde `.gpbak` qui le contenait (la restauration **fusionne**, sans rien effacer). Les carnets ne figurent pas dans un fichier `.ged` (GEDCOM ne les prévoit pas et ce fichier n'est pas chiffré).
- **Notes** : plus de bouton « Gérer » pour le carnet « Général ».
- **Biométrie** : empreinte du doigt uniquement (plus de mention du visage) ; si elle n'est pas proposée, le réglage du délai de verrouillage en donne la cause.
- **Geneanet** : le titre de l'entrée est le nom de l'auteur ; champ « Lien » d'une seule ligne ; recopie **horodatée** (« Recopié le … ») ; le texte saisi est conservé quand on replie puis déplie le bloc.
- **Arbre descendant** : zoom et déplacement bornés (l'arbre ne laisse plus de zone blanche), ajusté à la largeur au départ.
- **Recherches** : la recherche avancée filtre aussi la liste des recherches en dessous (mêmes personnes) et garde ses filtres quand on fait défiler ; les **conjoints** (ex. 14.1.2a) ont maintenant leurs recherches (sous-menu Conjoints), hors « 5 du jour ».
- **Suppression d'une fiche** : le retrait de ses recherches se faisait en coût quadratique (gel de plusieurs secondes avec des milliers de recherches, révélé par le banc après l'ajout des recherches de conjoints) ; il est maintenant linéaire.
- 2 nouveaux tests : 464 tests.

## v0.186 — Biométrie, Geneanet, arbre descendant

Demande du 12 décembre 2026 (« Mot recopié après Entrée : corrigé » confirmé ; bases de plus de 1 000 personnes : « très bien »).

- **Biométrie** : après un déverrouillage par PIN, l'application propose l'empreinte ou le visage (Android 11 ou plus). Le PIN est conservé chiffré dans le coffre de l'appareil, utilisable seulement après authentification biométrique ; si les empreintes changent ou si le PIN change, la biométrie est désactivée et reproposée. Le PIN reste toujours possible. Réglage dans le menu du délai de verrouillage. **Nouvelle permission `USE_BIOMETRIC`** (permission normale, sans lien avec le réseau) : `AucuneConnexionTest` la tolère seule et interdit toujours INTERNET.
- **Fiche : bloc « Geneanet »** (replié, entre Observations et Notes) : entrées numérotées avec **auteur**, **lien** (texte collé, jamais ouvert, jamais cliquable) et **informations recopiées**, enregistrées automatiquement. Fiche sans entrée : seul un petit bouton « + Geneanet ». Le logo et la police du site n'ont pas été repris (voir RESTE-A-FAIRE).
- **Arbre descendant** : bascule ⇅ « Ascendant / Descendant » dans l'onglet Arbre ; la personne centrale et son conjoint en haut, leurs enfants dessous, jusqu'à 2 à 5 générations (250 personnes au plus), mêmes gestes que l'arbre ascendant (toucher = centrer, appui long = fiche, pincer = zoom).
- **Journal > Toutes** : sous-menus **Sosa**, **Enfants** (numéros d'Aboville avec un point, sans lettre), **Conjoints** (numéro terminé par une lettre), **Autres** (aucune numérotation) ; générations toujours repliées au premier affichage.
- **Sources** : la transcription (et les autres champs) d'une source existante s'enregistre toute seule ; une nouvelle source garde son brouillon quand on change d'onglet. Cause : les champs n'étaient mémorisés qu'à l'écran.
- **Notes** : les étiquettes gardent leurs majuscules (« Dupont » et « dupont » restent une seule étiquette).
- 6 nouveaux tests (arbre descendant 2, Geneanet 3, source 1) et 2 tests modifiés : 462 tests. **Non essayé sur le téléphone.** Sauvegarde `.gpbak` avant installation.

## v0.185 — Menu Notes

Demande du 11 décembre 2026 : un compagnon de poche pour savoir où l'on en est et garder trace de ce qui a été trouvé.

- **Journal > Notes** (entre « Recherches » et « Stat. ») : carnets (« Général » par défaut ; créer, renommer, supprimer — les notes d'un carnet supprimé passent dans « Général »), **étiquettes** (réutilisables d'un toucher), recherche dans les titres, textes et étiquettes (sans accents), notes **épinglées**, aperçu, date relative.
- **Liens** d'une note vers des **fiches, recherches/tâches, actes (naissance, baptême, mariage, décès, sépulture) et sources** ; toucher un lien ouvre la cible (une source ouvre l'onglet Sources).
- **« Notes liées »** sur chaque fiche (les actes comptent) et dans le menu d'une recherche, avec « + Note liée » (note déjà reliée, ouverte aussitôt).
- **Tout au même endroit** : la note d'une fiche, la note d'une recherche et les notes libres du Journal apparaissent dans les carnets (« Fiches », « Recherches », « Journal ») et se modifient sur place ; c'est la même note partout, jamais une copie.
- **Enregistrement automatique** de tout texte (titre, corps, étiquettes, liens), à chaque changement.
- Les carnets sont chiffrés comme le reste, inclus dans la sauvegarde `.gpbak` (restauration par fusion, rien n'est perdu), et lisibles par les anciennes versions de la sauvegarde sans effet.
- 5 nouveaux tests (`CarnetsTest`) : 456 tests. **Non essayé sur le téléphone ; l'aspect n'a pas été vu (seulement compilé et testé).** Faire une sauvegarde `.gpbak` avant l'installation.

## v0.184 — Notes et recherches

Demande du 11 décembre 2026 (v0.183 stabilisée). Premier volet ; le menu **Notes** (carnets, étiquettes, liens) suit en v0.185.

- **Note d'une fiche** : le dernier mot saisi était recopié au début de la nouvelle ligne après « Entrée ». Je n'ai pas pu le vérifier sur un téléphone ; le champ de saisie est remplacé par le champ **à état** de Compose, qui conserve le mot en cours de composition du clavier au lieu de réécrire tout le texte à chaque lettre. **À confirmer sur le téléphone** : si le défaut persiste, c'est le clavier (texte prédictif de Samsung), pas l'application.
- **Enregistrement automatique** des notes (fiche et recherche/tâche) : plus de bouton « Enregistrer » ; le texte est enregistré après une courte pause dans la frappe et à la fermeture.
- **Journal > Toutes** : icône et texte « Actualiser le diagnostic » retirés (conservés dans la Synthèse) ; bloc des notes libres retiré (ce texte reste enregistré ; il sera dans le menu Notes) ; recherches en **quatre sous-menus** : Sosa, Aboville (descendants du de cujus, numéro « 1.x », hors Sosa), Latéraux (autres numéros d'Aboville), Autres (sans numéro) ; **générations repliées** à l'ouverture de chaque sous-menu, à déplier d'un toucher (Sosa : par génération ; Aboville : enfants, petits-enfants… ; Latéraux : par génération de l'ancêtre d'origine).
- **5 du jour** : le statut et la priorité ne se mettaient pas à jour tout de suite (la ligne n'était pas redessinée). Corrigé ; le menu d'une recherche applique maintenant statut et priorité immédiatement (bouton « Fermer »).
- 3 nouveaux tests (`SousMenusRecherchesTest`) : 451 tests. **Non essayé sur le téléphone.**

## v0.183 — Mise à jour des dépendances

Aucune fonction nouvelle ; reprise des PR Dependabot, une à la fois, chacune validée par la CI (compilation, lint, 448 tests) puis le banc émulateur.

- **AGP 9.5.1 → 9.5.3**, **BOM Compose 2026.09.00 → 2026.11.01**, **Kotlin et compilateur Compose 2.4.21 → 2.5.0**.
- Le BOM 2026.11.01 faisait échouer le build (`checkDebugAarMetadata`) : Compose 1.13 exige la plate-forme Android **37.1** ; `compileSdk` passe donc de 37 à 37.1. L'échec avait été diagnostiqué avec un message temporaire, retiré ensuite.
- **Gradle 9.8.2 → 9.9.3** : appliqué le 11 décembre 2026 par le propriétaire (workflows `apk.yml` et `banc-emulateur.yml`) puis PR Dependabot n° 208 (wrapper), sans nouvelle version : la session n'avait pas pu modifier ces fichiers (contrôle de sécurité de Claude Code). CI verte sur `main` (un premier essai avait échoué sur une erreur réseau 429 de Maven Central, relancé).
- **Non essayé sur le téléphone.** La v0.182 reste la version de référence ; en cas de souci, réinstaller la v0.182 après sauvegarde `.gpbak`.
- PR Dependabot #210, #185 et #184 remplacées par cette version (fermées). **Stabilisée par l'utilisateur le 11 décembre 2026.**

## Révision complète de la documentation — 10 décembre 2026 (sans changement de version)

Point complet sur la v0.182, version stabilisée : code, CHANGELOG, documents et dépôt comparés un à un.

- `docs/RESTE-A-FAIRE.md` réécrit : un seul état (confirmations sur téléphone datées, à faire par le propriétaire, 10 chantiers suspendus ou ouverts, couverture du banc, gels, règles, dépôt), doublons et passages périmés supprimés.
- Suites le même jour : tickets #75 et #76 fermés ; PR Dependabot `uiautomator` (#209) et `setup-java` (#174) fusionnées (CI et banc verts) ; quatre PR laissées ouvertes.
- **Oublis trouvés et notés** : import GEDCOM en fusion sans les sources (limite toujours vraie dans le code) ; tickets GitHub #75 et #76 obsolètes ; 6 PR Dependabot ouvertes ; cinq branches de l'audit du 15 novembre portant des commits non fusionnés, supprimées le 10 décembre (tags `v0.32`, `v0.33`, `v0.81`, `v0.95` présents ; `refonte-fiche-v33` non vérifiée).
- README : présentation du Journal mise à jour, mention d'un acte non enregistré corrigée (v0.181), confirmations sur téléphone, version de référence. `docs/ARCHITECTURE.md` : 75 fichiers, ~26 400 lignes, sections « Ajouts » remises dans l'ordre. `docs/BANC-EMULATEUR.md`, `docs/TACHES-ET-CALENDRIERS.md` : tâches minutées retirées. Références aux listes de branches supprimées corrigées.

## v0.182 — Changement de PIN sans figer l'écran

Signalement du 10 décembre (Samsung SM-A325F, Android 13, v0.180) : écran principal bloqué plus de 4 s après un changement de code PIN.

- Cause : `Stockage.changerPin` enchaîne trois calculs PBKDF2 de 600 000 itérations (vérification de l'ancien code, hachage du nouveau, enveloppe de la clé maître), exécutés sur le fil principal quand on touchait « Changer ».
- Correction : le calcul se fait maintenant hors du fil principal ; le bouton affiche « Calcul en cours… » et le dialogue ne peut pas être fermé pendant ce temps. Le chiffrement et les données ne changent pas.
- **Confirmé sur le téléphone par l'utilisateur (10 décembre 2026)** : « La correction du code PIN fonctionne ». Aucun test ajouté (448 tests).

## v0.181 — Harmonisation du Journal : recherches et tâches

Demande du 9 décembre : recherches et tâches n'ont pas été créées en même temps, d'où une impression de doublon.

- **Une recherche est une tâche** : mêmes ligne (barre et pastilles colorées : statut, priorité, note) et même menu (statut, priorité, note, ouvrir la fiche, faire la recherche, supprimer) dans **Toutes**, **5 du jour** et **Tâches**.
- **Regroupement par génération** (G0 de cujus, G1 parents… puis Latéraux et Sans numéro), comme dans Manques, sur les trois menus.
- **5 du jour** (ex-Priorités) devient le menu par défaut dès qu'on touche Journal ; il ne propose plus de recherche d'ascendants (« Rechercher son père / sa mère ») ni de personne sans numéro.
- **Tâches** : « Que faire en dix minutes ce soir ? », la durée estimée et l'échéance sont supprimés ; nouveau filtre de priorité (haute, normale, basse) ; statut : à faire, en cours, en attente ; zone de notes comme une recherche.
- **Un acte non enregistré est une recherche** (« Retrouver l'acte de … ») ; **priorité haute par défaut** pour tout acte non enregistré et pour toutes les recherches concernant un Sosa. Les recherches déjà existantes sont mises à niveau une seule fois (celles dont vous avez changé la priorité, le statut ou la note ne sont pas touchées).
- **Recherche avancée** : la commune est contrôlée (choix dans la liste des communes).
- **Manques** : inchangé.
- Vérifié par 7 nouveaux tests JVM (JournalHarmonisationTest, ActeNonEnregistreTest) et 3 tests des tâches adaptés. **Confirmé sur le téléphone par l'utilisateur (10 décembre 2026)** : « Recherches harmonisées, OK » ; **version stabilisée, à conserver** ; quelques retouches à revoir après usage.
- Plusieurs actes non enregistrés pour une même personne donnent UNE seule recherche (« Retrouver les actes non enregistrés de … »), pour ne pas tripler le nombre de recherches sur une grande base.

## v0.180 — Conjoint dans la saisie rapide d'un mariage

- Saisie rapide d'un mariage : champ facultatif « Conjoint(e) » (recherche par nom ou prénom, dans tous les ordres, sans accents). Le conjoint déjà lié à la fiche est proposé d'office.
- Le **marié** et la **mariée** se déduisent des sexes des deux fiches ; deux fiches du même sexe sont refusées avec un message clair.
- Les époux sont rattachés l'un à l'autre, avec date et lieu du mariage dans les deux fiches ; un mariage avec un nouveau conjoint est enregistré comme **remariage** (le premier mariage reste intact).
- Contrôle de cohérence : couple déjà lié avec la même date = refus (rien à ajouter) ; date différente = refus (corriger dans la fiche) ; remariage = simple avertissement.
- Le bouton **Annuler** rétablit aussi les liens d'union et la date des deux fiches.
- Vérifié par 5 tests JVM (`MariageRapideTest`) ; non essayé sur le téléphone.

## v0.179 — Recherche dans toutes les fiches

- Dans **Personnes**, la recherche porte désormais sur **toutes** les fiches, même si l'onglet « Aboville », « Autres » ou une lettre est sélectionné (avant : « Aucun résultat » pour une fiche sans numéro). Découvert par le banc émulateur.

## Banc émulateur — 8 décembre (sans nouvelle version de l'application)

- Le troisième parcours vérifie la **saisie rapide de la v0.178** sur téléphone et tablette virtuels : contrôle de cohérence, décès rapide visible dans la liste et la biographie, sépulture rapide, création d'une source. Exécutions vertes (branche `banc-v0178`).
- Constat : l'ancienne vérification de la « naissance complète » ne créait rien (faux positif) ; elle est remplacée par une fiche de test posée dans les données de départ. Détails et limites : `docs/BANC-EMULATEUR.md`.

## v0.178 — Saisie rapide = vrai acte

- La **saisie rapide** (naissance, mariage, décès, sépulture, baptême) n'enregistre plus un simple événement « vu (à compléter) » : elle remplit les champs de la fiche exactement comme l'acte complet (date, lieu, département). On retrouve donc l'information dans la fiche complète, la chronologie, la **biographie** (« Sa vie »), les listes, les statistiques, le PDF, le GEDCOM et le **formulaire d'acte complet** (pré-rempli).
- Le bouton **Annuler** rétablit les valeurs d'avant. Date et/ou lieu obligatoires ; une date différente de celle de la fiche est refusée (corrigez-la dans la fiche) ; le doublon exact reste refusé.
- « Autre » garde l'événement libre (profession, déménagement…).

## v0.177 — Retours du 7 décembre

- **Acte rapide** : la recherche de la personne filtre à chaque lettre (nom ou prénom, dans n'importe quel ordre, sans tenir compte des accents) et montre jusqu'à 6 fiches ; « Aucune personne de ce nom » si rien ne correspond, et l'enregistrement reste impossible sans fiche existante. Le lieu est une **commune contrôlée** (liste officielle, comme dans les actes). La date et le lieu **déjà saisis dans la fiche sont pré-remplis**, et un contrôle de cohérence signale ce qui existe déjà : doublon exact **refusé**, date différente **signalée**.
- **Notes de la fiche** : la note de synthèse « GénéaPoche - … » (destinée à Heredis) n'est plus recopiée dans les notes à l'import : fin des triplons après plusieurs export/import. Les notes déjà polluées sont **réparées au chargement** (les paragraphes que vous avez écrits sont conservés ; la synthèse n'est retirée que si la fiche contient déjà les données).
- **Observations** : restent un bloc distinct des notes, et une date corrigée dans la fiche source (ex. date de mariage) est reprise dans le texte affiché (fiche et PDF).
- **Choix d'une personne** (père, mère, conjoint, enfant, mari/mariée, témoin…) : recherche par **nom ou prénom** dans tous les ordres ; au-delà de 40 fiches, le nombre de fiches non affichées est indiqué.
- Réponses : le bouton **Annuler** apparaît quelques secondes dans la barre en bas de l'écran juste après un enregistrement ou une suppression.
- À revoir plus tard (demande du 7 décembre) : refonte des tâches, recherches, priorités, échéances et du journal de recherches ; le menu « recherches minutées » disparaîtra ou sera réaménagé. **Fait en v0.181.**

## v0.176 — Banc : les saisies de bout en bout sont vérifiées

- Troisième parcours du banc émulateur (`acteEtSourceDeBoutEnBout`, 5 000 personnes) : l'**acte rapide** de la v0.175 est enregistré puis **annulé** (messages « Événement enregistré » et « Événement annulé » vérifiés à l'écran) ; un **acte de naissance complet** est saisi dans le formulaire du menu Saisie, confirmé par « Créer les fiches » du dialogue « Noms inconnus », et **la fiche créée est recherchée dans Personnes** (le test échoue si elle n'apparaît pas) ; une **source** est créée (« Nouvelle » → « Enregistrer la source ») et **retrouvée dans le carnet**. Contrairement aux deux premiers parcours, le résultat est vérifié, pas seulement le geste.
- Application inchangée par ailleurs. Restent non couverts par le banc : l'import de `Test.ged` par le sélecteur de fichiers, la saisie d'un mariage complet par le formulaire d'acte, la vérification du résultat de l'enfant ajouté au deuxième parcours (voir `docs/RESTE-A-FAIRE.md` et `docs/BANC-EMULATEUR.md`).
## v0.175 — Révision du français affiché ; saisie rapide, annulation, rappel de sauvegarde

- **Reprise des ajouts du 2 décembre** présents sur la branche principale : bouton « Acte rapide (30 secondes) » (acte minimal marqué « à compléter »), bouton **Annuler** après un enregistrement ou une suppression, rappel « Dernière sauvegarde il y a N jours » dans le menu GEDCOM. Textes relus et corrects ; non essayés sur le téléphone.

- **Relecture complète** des quelque 2 300 textes affichés par l'application (menus, boutons, messages, aides, documents PDF, journal, histoire, parenté) : accents, ligatures, orthographe, accords.
- Fautes corrigées : « Concerne(e) » → « Concerné(e) » (fiches et saisie d'acte), « sa soeur » → « sa sœur », « indechiffrable » → « indéchiffrable », « remplaceée » → « remplacée », « l import » → « l'import », « côtes » → « cotes » (cotes d'archives), « Echec » → « Échec ».
- **Rapport de gel** : l'en-tête devient « FIGÉ (écran principal bloqué plus de 4 s) », avec « Mémoire utilisée » et « MÉMOIRE FAIBLE » correctement accentués.
- Nom du workflow « Banc émulateur » accentué dans GitHub.
- Les clés internes (données enregistrées, formats GEDCOM, expressions régulières) ne changent pas : aucune donnée existante n'est touchée.
- Nouveau test `TextesFrancaisTest` : refuse les fautes déjà corrigées dans les textes affichés (429 tests).

## v0.174 — Banc étendu aux gestes réels ; démarrage après le PIN allégé

- **Banc d'essai émulateur étendu** (5 000 personnes) : recherche dans Personnes, ouverture de fiche, ajout d'un enfant et d'un événement, **suppression d'une personne**, Journal (Recherches, Priorités, Tâches, Manques, Stat., Synthèse), **tâches minutées** (5/10/20/30/60 min), menu Saisie (actes), Sources. Pendant un figeage, le banc relève la **pile du fil principal** (noms de fonctions réels : l'APK de debug n'est pas obfusqué).
- **Trouvaille du banc** : après le PIN, `verifierLiensEtRapporter` et `completerJournal` (suggestions pour 5 000 personnes) tournaient encore sur le fil principal (≈ 2 s sur serveur, donc probablement bien plus sur téléphone). Ils s'exécutent désormais en arrière-plan, avec l'enregistrement initial, sous le voile.
- Mesures émulateur (pire figeage) : démarrage 2,0 s ; suppression d'une personne 1,6 s ; tâches minutées < 0,4 s ; recherche, Journal, rotation < 0,8 s. Un émulateur n'est pas votre téléphone.
- Les gestes de saisie complets (enregistrer un enfant, un mariage, un acte, une source) ne sont **pas encore** reproduits par le banc : les champs et boutons n'ont pas tous été atteints (voir `docs/BANC-EMULATEUR.md`).

## v0.173 — Banc d'essai sur émulateur (téléphone et tablette)

- Nouveau workflow « Banc émulateur » : démarre un émulateur Android 13 sur un serveur GitHub, charge les 5 000 personnes de `Test.ged`, tape le code PIN sur le vrai pavé, parcourt les onglets, les défilements, la rotation et le verrouillage, et **échoue si l'écran reste figé plus de 4 s**. Deux appareils : téléphone moyen et tablette. Voir `docs/BANC-EMULATEUR.md`.
- Premiers résultats : pire figeage 1,6 s (téléphone) et 2,5 s (tablette), au démarrage. Un émulateur n'est pas votre Samsung : indicatif seulement ; les saisies, enregistrements et suppressions ne sont pas encore couverts.
- L'application elle-même ne change pas ; les bibliothèques de test ne sont que dans l'APK de test, jamais dans les APK livrés.

## v0.172 — Correctif : gel à l'enregistrement d'un mariage / d'une fiche avec une grande base

- Rapport (saisie de deux remariages, Samsung SM-A325F, base de test de 5 000 personnes) : l'enregistrement déclenché par un toucher reconstruisait tout le JSON de la base **sur le fil principal** (trace : `JSONArray.toString`) et figeait l'écran plus de 4 s.
- Au-delà de **1 000 personnes**, tout enregistrement déclenché par un toucher se fait désormais **hors du fil principal**, sous le voile anti-touches, les enregistrements se suivant un par un. En dessous (votre base réelle : 146 personnes) rien ne change : enregistrement immédiat comme avant.
- Le résultat est « optimiste » en mode différé : un échec éventuel s'affiche ensuite dans le message habituel.
- Aucune mesure sur téléphone.

## v0.171 — Documentation et nombre de tests vérifié

- Nombre de tests mis à jour (README : 423 → 428 ; ARCHITECTURE : 315 → 428, 73 fichiers de code, 52 fichiers de test) et **vérifié automatiquement** : un test échoue si le chiffre du README ou de `docs/ARCHITECTURE.md` n'est plus exact.
- Nouveau `docs/RESTE-A-FAIRE.md` : gels traités par version (aucun vérifié sur téléphone), gel ouvert après les recherches minutées, limites avec 5 000 personnes, tâches à revoir.
- Aucun changement de comportement de l'application.

## v0.170 — Correctif : gel après le code PIN (liste des personnes) et à la suppression

- **Cause trouvée** (rapport : liste des personnes juste après avoir ressaisi le PIN suite à une rotation d'écran) : à **chaque déverrouillage**, l'application refaisait un enregistrement complet (renumérotation, dates approximatives, sérialisation JSON de toute la base) **sur le fil principal**. Avec 5 000 personnes, l'écran figeait plus de 4 s.
- Cet enregistrement tourne maintenant en arrière-plan, sous le voile qui bloque les touches (comme pour l'import). Même chose pour l'enregistrement qui suit la suppression d'une personne.
- Aucune mesure sur téléphone. Votre base réelle (146 personnes) n'est pas concernée au même degré.

## v0.169 — Correctifs : remariage dans la chronologie, gel à la suppression d'une personne

- **Chronologie** : les mariages suivants (remariages) n'apparaissaient pas ; chaque union supplémentaire a maintenant sa ligne « M – Remariage avec … », triée par date (touchez-la pour ouvrir la fiche du conjoint).
- **Gel à la suppression d'une personne** (rapport sur le Samsung SM-A325F, grande base) : cause trouvée dans le code : la mise à jour des pistes du Journal, déclenchée par chaque enregistrement complet, reparcourait **toute** la liste des pistes pour **chaque** personne (n × n) et recalculait les suggestions pour chaque piste. Les pistes sont désormais indexées une seule fois par personne. Aucune mesure sur téléphone.

## v0.168 — Correctif : saisie d'un second mariage (remariage) depuis « Ajouter un événement »

- Problème signalé : sur une personne déjà mariée, « Ajouter un événement » puis « Mariage » reprenait le conjoint, la date, le lieu et la source du **premier** mariage (et, pour une femme, ouvrait même la correction du premier mariage) : impossible de saisir un second mariage vierge.
- Corrigé : le formulaire s'ouvre maintenant **vide** (nouveau mariage) ; le conjoint à choisir ou saisir est celui du nouveau mariage. Le premier mariage reste intact (rangement de l'union déjà en place depuis la v0.158).
- Si l'on enregistre un second mariage **sans indiquer de conjoint**, l'enregistrement est refusé avec un message clair (il écraserait sinon la date du premier mariage). Un mariage ne peut pas exister sans conjoint dans GénéaPoche.
- Non testé sur téléphone ; tests unitaires ajoutés (V168Test).

## v0.167 — Correctif : le diagnostic du Journal se calcule en arrière-plan

- Rapport de gel (Samsung SM-A325F, 5 000 personnes) après la v0.166 : même zone (calculs de dates et d'expressions régulières pendant l'affichage). La v0.166 avait mémorisé le diagnostic, mais son **premier calcul** (anomalies, doublons par paires, anciennes saisies, isolées, anniversaires, trous) durait plusieurs secondes sur le téléphone, sur le fil principal.
- Corrigé : ce calcul se fait **en arrière-plan** ; la Synthèse affiche « Calcul du diagnostic en cours… » puis les résultats. Les autres vues (Recherches, Tâches, Manques) ne le déclenchent pas.
- Je n'ai toujours **aucune mesure sur téléphone** : la durée réelle sur le Samsung reste inconnue.

## v0.166 — Correctif : le Journal ne recalcule plus tout à chaque affichage

- Rapport de gel (Samsung SM-A325F, base de 5 000 personnes) : la pile s'arrête dans un calcul de dates (`LocalDate.of`) pendant l'affichage. Cause **trouvée dans le code** : l'écran Journal recalculait à **chaque recomposition**, et quelle que soit la sous-vue (même Tâches ou Manques), le tri de toutes les recherches, les anomalies, les anciennes saisies, les doublons (comparaison par paires), les personnes isolées, les identités non certifiées, les anniversaires du jour et les trous généalogiques.
- Corrigé : ces calculs sont **mémorisés** (recalculés si une fiche, une piste, « Actualiser » ou les anomalies ignorées changent) et **ne sont faits que dans la vue qui les affiche** (Synthèse : diagnostic ; Recherches : tri et groupes).
- Reste à vérifier sur téléphone : d'autres écrans (Personnes, Statistiques, Arbre) peuvent avoir le même défaut avec 5 000 personnes.

## v0.165 — Correctif : la liste des Tâches n'affiche plus des milliers de lignes d'un coup

- Rapport de gel (Samsung SM-A325F, base de 5 000 personnes) : la pile ne contient que des mesures de mise en page imbriquées, sans fonction de l'application identifiable (code masqué). Cause **probable, non prouvée** : une liste non paresseuse affichant des milliers de lignes. La sous-vue Tâches (v0.159) en était une : avec 5 000 personnes, plus de 5 000 pistes étaient mises en page d'un coup. Corrigé : 30 lignes à la fois, bouton « Afficher 30 de plus ».
- Si le gel persiste, dites sur quel écran vous étiez (Personnes, Journal › quelle vue, Arbre, Outils…) : sans cela, je ne peux pas désigner l'écran fautif.

## v0.164 — Correctif : gel pendant le tri par numéro (5 000 personnes)

- Nouveau rapport de gel (Samsung SM-A325F, après l'import de `Test.ged`) : la pile montre un tri (`Arrays.sort`) dont le comparateur lance une expression régulière. Cause : la clé de tri d'un numéro (`cleNumero`, une regex par segment) était recalculée **à chaque comparaison** ; trier des milliers de personnes par numéro faisait des centaines de milliers d'appels. Corrigé : la clé est mémorisée par numéro (`MemoTexte`). Résultat inchangé.
- Limites restantes à 5 000 personnes : l'écran Personnes recalcule encore ses listes à chaque affichage et chaque enregistrement réécrit toute la base. À améliorer si vous gardez de très grandes bases.

## v0.163 — Correctif : l'enregistrement après import ne fige plus l'écran

- Test sur téléphone (Samsung SM-A325F) avec `Test.ged` (5 000 personnes) : après la confirmation de l'import, l'écran se bloquait plus de 4 s, la pile montrant `JSONArray.toString`. Cause : le remplacement de la base (renumérotation, contrôle des liens, sérialisation JSON et écriture chiffrée de toutes les personnes) s'exécutait sur le fil principal. Corrigé : ce travail se fait **en arrière-plan**, derrière une fenêtre modale « Enregistrement de N personnes… » qui bloque les touches (et le retour) jusqu'à la fin.
- **Limite connue, non corrigée** : chaque modification ultérieure réenregistre toutes les personnes, sur le fil principal ; avec 5 000 personnes sur ce téléphone, un simple enregistrement peut encore durer plusieurs secondes. Une base réelle de quelques centaines de personnes n'est pas concernée. Piste : enregistrement incrémental ou asynchrone (à concevoir).

## v0.162 — Correctif : gel à l'import d'un gros fichier (expressions régulières recompilées)

- Test sur téléphone (Samsung SM-A325F) : après l'import de `Test.ged` (5 000 personnes), l'écran se bloque ; la pile montre `Pattern.compile` pendant un appui. Cause **trouvée dans le code** : plusieurs expressions régulières étaient **recompilées à chaque appel**, notamment à chaque lieu (une expression par département : 96 compilations par lieu), à chaque ligne et à chaque date du GEDCOM. Sur 5 000 personnes cela fait des centaines de milliers de compilations. Corrigé : toutes sont compilées une seule fois (`Export.kt`, `SourcesGedcom.kt`, `Archives.kt`, `Journal.kt`, `Modeles.kt`). Résultat inchangé.
- Le rapport de gel de la v0.161 est ce qui a permis de la trouver ; la v0.161 (mémorisation) reste utile mais ne suffisait pas.

## v0.161 — Correctif : gel de l'écran (analyse répétée des dates et des accents)

- Deuxième signalement de gel (Samsung SM-A325F) : l'écran principal reste occupé plus de 4 s à créer des expressions régulières pendant l'affichage. Les listes (dont Aboville) relisent les mêmes dates et les mêmes noms à chaque image. Les fonctions pures `sansAccents`, `lireDate`, `anneeDe`, `cleDate`, `dateAffichee`, `dateValide`, `dateComplete` et `repubAGregorien` **mémorisent** désormais leur résultat par texte (mémoire bornée, résultat identique). Cause exacte non prouvée : pas de profil précis sur le téléphone ; si le gel persiste, renvoyer le rapport.

## v0.160 — Correctif : gel de l'écran principal

- Signalement (Samsung SM-A325F, Android 13) : écran bloqué plus de 4 s, pile dans `Matcher.replaceAll`. Cause (introduite en v0.159) : la lecture des dates républicaines recompilait cinq expressions régulières **à chaque affichage de date**. Corrigé : expressions compilées une seule fois, et sortie immédiate pour les dates sans lettres (jj/mm/aaaa, aaaa) et pour les dates sans « julien ». Aucun changement de comportement.

## v0.159 — Tâches, calendriers républicain et julien, gros fichier

- **Journal › Recherches** : « 5 du jour » devient **Priorités** ; nouvelle sous-vue **Tâches** juste après (Toutes / Priorités / Tâches / Manques).
- **Tâches par personne** : une piste devient une tâche avec un **statut** (à faire, en cours, en attente), une **priorité** (haute, normale, basse), une **échéance** (jj/mm/aaaa) et une **durée estimée** (5, 10, 20, 30, 60 min), tous choisis par vous. Carte **« Que faire en 10 minutes ce soir ? »** (5, 10, 20, 30 ou 60 min) : prend, dans l'ordre de travail (en retard, priorité, échéance, numéro), les tâches ouvertes, non en attente et dotées d'une durée, qui tiennent dans le temps choisi. Filtres À faire / En cours / En attente / En retard, bouton « + Nouvelle tâche » (tâche libre sur une personne). Anciennes sauvegardes lues telles quelles (champs facultatifs). Voir `docs/TACHES-ET-CALENDRIERS.md`.
- **Calendriers républicain (an I à XIV) et julien dans les actes** — audit : la conversion et les débuts d'année étaient justes (vérifiés), mais **les dates républicaines disparaissaient de l'export GEDCOM** (champ vide) et un export Heredis `@#DFRENCH R@ …` n'était pas relu. Corrigé : export `@#DFRENCH R@ 22 GERM 2` et `@#DJULIAN@ 5 OCT 1700`, relecture identique ; saisies d'acte « 1er vendémiaire an II », « 3e jour complémentaire an VIII », « sans-culottides », « therm. », « l'an XII » acceptées ; un début ambigu (« ven ») est refusé ; **dates juliennes** saisissables (« 05/10/1700 julien »), conservées telles quelles et converties à l'affichage, au tri, pour l'âge et l'année.
- **Gros fichier** : `Test.ged` (faux arbre de 5 000 personnes, GEDCOM 5.5.1 UTF-8 au format Heredis, dates républicaines et juliennes comprises) généré par `outils/generer_test_ged.py` ; test JVM `GrosFichierTest` : import, renumérotation, diagnostics du Journal, export, réimport, avec mesures de temps et de mémoire. Résultat (CI, JVM de bureau) : import 4,0 s, export 7,7 s, mémoire du modèle +8 Mo, diagnostics du Journal sous la seconde ; l'export est le point à optimiser (voir `docs/TACHES-ET-CALENDRIERS.md`).

## v0.158 — Aboville dépliable, unions multiples, PDF

- **Personnes › Aboville** (ex-« Sosa ») : toucher un ancêtre déplie **sur place** ses conjoints (le conjoint Sosa d'abord) et ses enfants (compteur « Enfants (n) »), y compris l'enfant Sosa, répété ; chaque enfant se déplie de la même façon ; re-toucher replie. Un simple filet vertical par niveau, pas d'encadrés imbriqués ; bouton « Fiche » sur chaque ligne.
- **Unions multiples** : nouveau modèle `InfoUnion` (date, heure, lieu, département, fin d'union) par conjoint. Les champs de mariage historiques décrivent l'union avec le conjoint principal ; un remariage n'écrase plus le premier mariage (acte de mariage, ajout depuis la fiche, import GEDCOM). Bloc « Unions » dans la fiche, lignes Mariage / Remariage / Divorce dans la chronologie, `FAM` GEDCOM avec `MARR` et `DIV`/`ANUL` par couple.
- **Veuf / veuve** : repères union par union (veuf ou veuve seulement si le conjoint est mort avant la personne, divorce, remariage et délai écoulé, délai de viduité art. 228 comparé aux dates exactes).
- **PDF hors réseau** (Outils › PDF) : fiche individuelle, arbre sur 4 à 6 générations, petit livre de famille avec récits ; personnes vivantes masquées par défaut ; PDF généré sur le téléphone et enregistré à l'endroit choisi.

## v0.157 — Menu Personnes revu

- **Personnes** : le compteur global est supprimé ; trois menus : **Sosa (n)**, **A–Z (n)**, **Autres (n)**. Les menus Aboville et Branches sont supprimés.
- **Sosa** : toucher un Sosa affiche ses **latéraux et descendants** (d'Aboville sans les Sosa ni les conjoints) sans ouvrir sa fiche, sauf s'il n'en a aucun. Navigation niveau par niveau (bouton Retour, bouton « Sa fiche »), avec le nombre de personnes à chaque niveau et au total.
- **Recherches › Toutes** : trois menus **Sosa, Latéraux, Autres**, chacun avec son nombre.

## v0.156 — Sources vérifiées, fiabilité, Recherches

- **Recherches** : « 5 du jour » et « Manques » sont désormais des sous-vues de l'onglet Recherches du Journal (puces Toutes / 5 du jour / Manques) ; la puce Manques a quitté la Boîte à outils.
- **Numérotation** : elle n'était recalculée qu'à la modification des liens, donc jamais sur les données déjà saisies ; elle est maintenant recalculée à chaque ouverture (seuls les fichiers modifiés sont réécrits). Les lettres des conjoints (« 6.2.4b ») apparaissent sur les cartes et les fiches.
- **D'Aboville et Branches** : les conjoints n'y apparaissent plus (ils restent dans A-Z et Autres).
- **Service militaire et repères historiques vérifiés** sur sources (Hérodote, Assemblée nationale, APHG, Larousse, Universalis, Sénat, Chemins de mémoire, Criminocorpus, Harvard…) : voir `docs/SOURCES-HISTOIRE.md`. Corrections : calendrier républicain = 24 novembre 1793 ; droit de vote des femmes = ordonnance du 21 avril 1944 ; loi de 1889 ≠ fin du tirage au sort (1905) ; délai de viduité de 1804 = dix mois révolus (300 jours depuis 1919) ; ordonnance de Villers-Cotterêts et de 1579, 1556, 1667 sans jour inventé ; 1914 = décret du 1er août ; État français = 11 juillet 1940. Retirés faute de source : âges mobilisables, tables décennales datées, âges de mariage de 1792, émancipation par le mariage. Ajoutés : 1860 (Nice et Savoie, local), 1872, 1905, 1913, 1933.
- **Pastilles de fiabilité** sur les événements de la chronologie : vert « acte vu » (acte coché ou source rattachée), orange « déduit » (date calculée ou qualifiée), rouge « à vérifier » (date sans acte ni source).

## v0.155 — Manques par génération, conjoints, branches

- **Suivi des manques** (Outils › Manques) : pour chaque génération d'ascendants, « n sur 2^g » avec jauge, et pour chaque ancêtre ce qu'il reste à trouver (naissance, mariage, décès, père, mère) ; toucher ouvre la fiche.
- **Contrôle de cohérence** : il existe depuis la v0.88 (Journal › Diagnostic). Nouvelles règles : âge au décès supérieur à 110 ans, témoin décédé / pas encore né / de moins de 12 ans à la date de l'acte, déclarant décédé ou pas encore né.
- **Conjoints** : numérotés par lettre d'union derrière le numéro de leur conjoint (« 6.2.4b » = 2e conjoint de la personne 6.2.4), classés juste après lui ; aucune recherche proposée pour eux. Voir `docs/NUMEROTATION.md`.
- **Branches** : uniquement les ascendants et descendants des 4 grands-parents, sans les conjoints.
- **Repères militaires** : durée légale du service selon la classe (« 7 ans (loi de 1832) »…) et, pour les guerres où l'homme était mobilisable, son âge et la durée de la guerre (« du 2 août 1914 au 11 novembre 1918, soit 4 ans et 3 mois »).

## v0.154 — Repères généalogiques, âges, recherches

- **Chronologie** : l'âge d'un parent n'apparaît plus sur une ligne postérieure à son décès (ni au-delà de 105 ans) : « (décédé) » s'affiche à la place.
- **Recherches** : chaque note enregistrée (fiche, Journal, bloc Notes) est horodatée (« Enregistrée le 26/11/2026 21:48 »).
- **Personnes** : après avoir choisi une personne depuis le Journal, l'Arbre ou une Source, toucher Personnes affiche sa fiche individuelle.
- **Repères généalogiques** : une vingtaine de repères datés (droit de la famille, état civil, conscription) dans l'outil Histoire, hors Biographie ; un bloc replié « Repères généalogiques » dans la fiche, avec des phrases calculées (majorité, consentement des parents au mariage, tirage au sort, recensements, délai de viduité). Voir `docs/REPERES-GENEALOGIQUES.md`.
- Correction de la liste proposée : le divorce a été rétabli en 1884 (loi Naquet), pas en 1942.

## v0.153 — Dates de la descendance, âge proposé, figement

- **Descendance** : les enfants et petits-enfants d'un couple reçoivent une naissance approximative même si les parents n'ont eux-mêmes qu'une date estimée (de proche en proche). Chaque estimation reste signalée dans Observations.
- **Âge à l'acte** : proposé automatiquement pour la personne concernée et la mariée d'après leur naissance connue (exacte ou calculée), une fois la date de l'acte saisie. Le marié sans âge reçoit en outre une naissance estimée d'après son mariage.
- **Figement de l'écran principal** (rapport « Dernier incident », `Pattern.compile`) : les expressions régulières des chemins fréquents sont maintenant compilées une seule fois.

## v0.152 — Dates approximatives, ouverture et PIN

- **Dates approximatives automatiques** (dès l'enregistrement d'une fiche, d'un acte ou d'un enfant) : naissance « vers N » déduite de la naissance de la mère (+28 ans), du père (+32), du premier enfant (−28/−32) ou du mariage (−25) ; décès « après N » déduit du dernier événement connu (mariage, naissance d'un enfant, déclaration d'un décès, témoin d'un acte). **Jamais** à la place d'une date saisie ; une estimation disparaît dès qu'on saisit la date, et un âge lu sur un acte la remplace.
- Chaque date calculée est indiquée dans le bloc **Observations** (« Né vers 1878, estimée d'après la naissance de sa mère X (1850) », « Décédée après 1880, d'après la naissance de son enfant Y ») ; toucher la ligne ouvre la fiche source.
- **Ouverture** : après une installation ou une fermeture complète, toujours le **Journal** (la fiche du de cujus ne s'ouvre plus d'office) ; **après le déblocage par code PIN, retour à la dernière fiche ouverte.**
- Tests : dates approximatives. L'application reste strictement locale.

## v0.151 — Journal à l'ouverture, témoin, Observations

- **Ouverture** : après une installation ou une fermeture complète, l'application affiche toujours le **Journal** (la reprise de la dernière fiche est supprimée).
- **Témoin d'un acte** : « Témoin de l'acte de mariage de A et B » apparaît dans la **chronologie** de la fiche du témoin, et n'est plus dans le bloc Biographie (récit et frise).
- **Âge du témoin** : il est conservé quand on rouvre un acte (recalculé depuis la fiche du témoin) au lieu d'être remis à vide.
- **Fiche — bloc « Observations »** (au-dessus de « Notes ») : déductions et créations tirées d'autres fiches, par exemple « Né vers 1845 d'après l'acte de mariage de X et de Y du 10/05/1905 » ou « Identité créée d'après l'acte de naissance de X le 01/02/1900 ». **Toucher une ligne ouvre la fiche dont l'acte a servi.** Les fiches déjà calculées affichent la naissance calculée ; l'origine de création n'est connue que pour les fiches créées à partir de cette version.
- Tests : Observations, témoignages. L'application reste strictement locale.

## v0.150 — Homonymes, témoins et officier, première ouverture

- **Homonymes** : à l'enregistrement d'un acte, si un nom + prénoms correspond à **plusieurs fiches**, l'application le signale et demande laquelle choisir ou de créer une nouvelle fiche ; si **une seule** fiche existe mais que ses dates ne concordent pas (âge saisi incompatible, née après l'acte, décédée avant l'acte, trop jeune pour témoigner), elle prévient avant de rattacher. **Rien n'est rattaché sans choix explicite** (père, mère, mari, mariée, mère de la mariée, témoins, officier). « Créer une nouvelle fiche » est désormais effectif aussi pour les parents (il était ignoré avant).
- **Témoins et officier/prêtre** : bouton « Personne existante » systématique (personnes plausibles à la date de l'acte), **âge** et **résidence** sur tous les types d'acte, âge prérempli depuis la fiche ; l'âge calcule aussitôt une naissance approximative dans la fiche (déjà en place), et la **biographie** (récit et chronologie) ajoute « X, 45 ans, meunier, domicilié à Y, a été témoin de l'acte de mariage de A et B à C le D ». Limite : un officier ou un prêtre relié à un acte est présenté comme témoin dans cette phrase (le rôle n'est pas conservé sur la fiche).
- **Première ouverture** : le Journal s'affiche au premier lancement après une installation, une mise à jour ou un changement de jour ; ensuite l'application reprend le dernier écran.
- Tests : homonymes, témoignages, ouverture. L'application reste strictement locale.

## v0.149 — Mémoire de l'image, Stat. Géographie, Biographie

- **Blocage « ne répond pas »** (trace v0.148 : fil principal inactif, application suspendue par le système, piste mémoire) : l'image à transcrire est décodée à 2048 px au plus (≈ 16 Mo au lieu de ≈ 36 Mo) et l'application demande un tas mémoire élargi (`largeHeap`, sans aucune permission). Le diagnostic « Dernier incident » ajoute l'appareil, la RAM, le tas et l'état du ramasse-miettes. **Cause non prouvée** : à confirmer à l'usage.
- **Stat. Géographie** : seuls les départements utilisés sont affichés.
- **Biographie** : enfants cités dans l'ordre chronologique des naissances.
- Tests : départements utilisés, ordre des enfants, extraction de fils.
- **Signalé, non corrigé** : parents du marié dotés du mariage du fils après un acte de mariage — chemin d'écriture introuvable par relecture, reproduction demandée.

## v0.148 — Diagnostic des blocages, déclarant d'un décès, Saisie en demi-écran

- **Diagnostic (blocage « ne répond pas »)** : au démarrage, si Android a noté un blocage (Android 11+), sa pile est copiée dans « Dernier incident » (menu GEDCOM) ; si l'écran reste figé plus de 4 s, l'endroit du blocage y est noté. Noms de fonctions uniquement, aucune donnée généalogique, tout reste sur le téléphone. **Cause du blocage de la v0.147 non encore identifiée** : à envoyer si « Dernier incident » apparaît.
- **Saisie** : « Personne complète » et « Source » s'ouvrent maintenant dans la demi-zone basse, l'image restant visible et zoomable au-dessus (comme pour les actes).
- **Source** : la commune est contrôlée (suggestions du COG, rouge si non choisie dans la liste, non bloquant) ; **Enregistrer ferme la fiche et affiche la liste des sources** ; la commune s'affiche sans code INSEE.
- **Acte de décès — déclarant = personne existante** : bouton « Choisir » proposant toute personne ayant pu déclarer (exclut les personnes déjà décédées ou de moins de 15 ans à la date), classées par lien (enfants, conjoint, parents, fratrie, petits-enfants, gendres/brus, neveux) ; âge calculé, profession, domicile et relation préremplis (modifiables). Âge, relation et lien sont conservés sur l'acte.
- **Biographie** : « X, 45 ans, cultivateur, a déclaré le décès de Y, son père, à la mairie de C le D » (fiche du déclarant) et « Son décès a été déclaré par X… » (fiche du défunt).
- **Cohérence** : la date de naissance **approximative** du déclarant est calculée aussitôt depuis son âge ; une incohérence avec sa fiche est signalée.
- GEDCOM : âge et relation du déclarant exportés (`_GPDNA`, `_GPDNL`) ; le lien vers la fiche n'est conservé que dans la sauvegarde .gpbak.
- Tests : déclarant (relations, candidats, phrases), commune de source, extraction de pile.

## v0.147 — Ordre chronologique et Descendance alignée

- **Fiche** : conjoints triés par date de mariage, enfants par date de naissance (dates inconnues en fin de liste) ; même ordre dans la Biographie, le Sablier et la Descendance.
- **Arbre** : menu « Ligne de vie » supprimé.
- **Descendance** : nom + prénoms et années sur une seule ligne, années alignées à droite.
- **Confidentialité** : demande de lien Internet **abandonnée** ; l'application reste **100 % locale**, sans permission Internet ni aucune connexion.
- Tests : ordre chronologique.

## v0.146 — Descendance et Complétude (menu Arbre)

- **Descendance** : tous les descendants de la personne centrale en liste indentée ; flèche ▶/▼ pour déplier ou replier une branche, « Tout déplier / Tout replier », nombre d'enfants et années par ligne, nombre total de descendants. Toucher un nom = centrer, appui long = fiche. Garde-fou contre les boucles de données.
- **Complétude** : pour 8 générations d'ascendants, jauge « connus / possibles » (rouge, orange, vert) et liste des **parents à rechercher en priorité** (père ou mère manquants, générations proches d'abord) ; toucher une ligne centre l'arbre sur la personne. Un ancêtre présent plusieurs fois compte autant de fois.
- ~351 tests. **Non essayé sur appareil.**

## v0.145 — Trois nouvelles vues dans le menu Arbre

Inspirées de Gramps Web, Topola et des frises généalogiques (TimeNets) :
- **Sablier** : 3 générations d'ancêtres au-dessus, la personne et ses conjoints au centre, enfants puis petits-enfants (groupés par enfant) en dessous. Toucher = centrer, appui long = fiche, défilement dans les deux sens.
- **Parenté** : chemin entre la personne centrale et une personne choisie (« fils de », « père de », « époux de »…), ancêtre commun repéré, lien exprimé en clair (cousin germain, degré civil).
- **Frise historique** : la ligne de vie de la famille proche avec, au-dessus, les régimes politiques (Ancien Régime, Révolution, Empire…) et des repères historiques nationaux (points rouges, liste en bas). Le menu « Ligne de vie » reste inchangé.
- Retour arrière : chaque vue est un sous-écran de la pile. ~345 tests. **Non essayé sur appareil** : la lisibilité du Sablier et de la frise est à juger sur téléphone.

## v0.144 — Acte de mariage depuis une femme (vraie cause)

- **Cause trouvée** : « Ajouter un événement » ouvre le formulaire préempli en *naissance* (la femme dans le cadre du marié, ses parents comme parents du marié) ; choisir ensuite « Mariage » ne changeait que l'intitulé, sans échanger les blocs. Le choix de **Mariage** re-préremplit maintenant le formulaire : marié = son mari avec **ses** parents, mariée = elle avec **ses** parents. La date, l'heure et la commune déjà saisies sont conservées. (Les correctifs v0.142/0.143 ne couvraient que l'ouverture directe d'un mariage.)
- Version 0.144. Rien essayé sur appareil.

## v0.143 — Retour arrière partout, Éventail complet

- **Retour arrière** : cause trouvée — les sous-écrans (puces du Journal, Stat. Base/Géographie, département ou ville choisis, bloc des personnes déployé, outil de la Boîte à outils, vue de l'Arbre, source ouverte) étaient perdus dès qu'on ouvrait une fiche. Ils sont maintenant mémorisés et le sous-écran fait partie de la pile : Stat. › Géographie › ville › personne › retour retrouve la ville et la liste ; idem pour un outil de la Boîte à outils. Un changement de puce compte comme un écran (le retour l'annule).
- **Éventail** : conjoint et enfants sous l'éventail, comme l'arbre classique (toucher = centrer, appui long = fiche).
- **Acte de mariage depuis une femme** : le conjoint est maintenant retrouvé même si seul le mari porte le lien (import, lien à sens unique) et, à date de mariage égale, le bon conjoint est choisi ; une personne sans sexe renseigné dont le conjoint est un homme est traitée comme la mariée. *Je n'ai pas pu reproduire le défaut décrit (le test automatique donne bien : mariée = la femme, marié = son mari avec ses parents) : si cela persiste, merci de me dire précisément ce qui s'affiche dans chaque bloc.*
- ~340 tests ; version 0.143. Rien essayé sur appareil.

## v0.142 — Éventail, acte de mariage depuis une femme, Autres recherches

- **Acte de mariage depuis la fiche d'une femme** : cause réelle trouvée — depuis une fiche, le formulaire s'ouvre en « modification » et la correction de la v0.141 ne s'appliquait pas. Maintenant la femme est toujours la **mariée**, son conjoint le **marié** avec **ses** parents (Père/Mère du marié). Le choix du marié ne propose que des **hommes** (fiches sans sexe incluses) ; plus de puces M/F.
- **5 du jour** : l'intitulé du menu est rétabli. Le bouton (icône d'actualisation) « **Autres recherches** » propose **5 nouvelles recherches** (même effet que le renouvellement de minuit, de préférence différentes des précédentes).
- **Géographie** : « Voyage de la lignée » supprimé. (« Stat. » était déjà l'intitulé depuis la v0.141.)
- **Arbre → Éventail** : nouveau menu, demi-éventail des **ascendants** sur 3 générations (parents, grands-parents, arrière-grands-parents, comme l'arbre classique), père à gauche et mère à droite, rose/bleu selon le sexe, texte radial pour les anneaux extérieurs. Toucher = centrer ; appui long = fiche ; pincement = zoom. *Limites* : les enfants et conjoint ne figurent pas dans l'éventail ; texte réduit (années seules) ; lisibilité à juger sur téléphone — non essayé sur appareil.
- ~335 tests ; version 0.142.

## v0.141 — Navigation, recherches directes, acte de mariage, Stat.

- **Ouverture** : au tout premier lancement, le Journal s'affiche ; ensuite l'application rouvre l'onglet (et la fiche) ouverts avant la fermeture.
- **Retour arrière** : une flèche en haut de chaque écran principal et le bouton Retour du téléphone ramènent à l'écran précédemment ouvert (onglets, fiches, choix d'une personne, édition, menu Saisie ; pile de 40 écrans, sans doublon consécutif). *Limite* : les sous-vues internes de Sources, Outils et Arbre ne sont pas empilées.
- **Fiche** : une personne vivante (présumée) de moins de 100 ans compte **4 indicateurs** (naissance et mariage : date + lieu), non 6.
- **Recherches** : toucher une recherche (Journal, Autres recherches) ouvre la fiche **et déclenche directement** la bonne recherche (saisie de l'acte de naissance, du mariage…, choix du père/de la mère, ajout d'un enfant). Une date **incomplète** (année seule, vers, entre, avant, après) crée une recherche « Préciser la date exacte de… ».
- **Biographie** : deux blocs, « Père et mère » et « Conjoint ».
- **Acte de mariage** : titre « Marié », « Père du marié », « Mère du marié », étiquette verte supprimée, « Choisir une personne » conservé. On peut partir d'une **femme** : elle devient la mariée, son conjoint le marié avec **ses** parents (les informations n'étaient pas correctes/inversées) ; la signature « Mariée » suit.
- **Choisir une personne** : pères = hommes, mères = femmes dans les formulaires d'actes (fiches sans sexe conservées) ; mariée = femmes.
- **Autres recherches** (ex « 5 du jour ») : sélection tirée une fois par jour (renouvelée à minuit), **figée** ; une recherche terminée disparaît sans être remplacée (donc parfois moins de cinq).
- **Stat.** : nouvel intitulé. Géographie : aucune commune sélectionnée par défaut ; toucher un département n'affiche que **ses** communes ; les personnes concernées sont dans un bloc replié, à déployer, puis toucher une personne ouvre sa **biographie**.
- CI : le message exact des tests en échec est maintenant affiché.
- ~329 tests ; version 0.141. **Rien n'a été essayé sur appareil.** Interprétations à confirmer : « moins de 100 ans → 4 indicateurs » pour les personnes vivantes ; « Autres recherches » remplace le bouton Actualiser dans cette vue seulement. L'**éventail** de l'arbre est reporté à une version dédiée.

## v0.140 — Fin du « conflit de package » à l'installation (signature stable)

- **Cause constatée** : les APK v0.138 et v0.139 publiés portent des **certificats de signature différents** (empreintes vérifiées). Sans secrets de signature, la CI signait avec la clé « debug » du serveur, régénérée à chaque build ; Android refusait donc toute mise à jour par-dessus la version installée.
- **Correction** : une clé de signature stable (`app/geneapoche-signature.jks`) signe désormais les APK debug **et** release ; la CI vérifie avec `apksigner` que les deux portent ce certificat et échoue sinon. Voir `docs/SIGNATURE.md` (limite : clé non secrète, dépôt public).
- **À faire une seule fois en passant à la v0.140** : l'ancienne version doit être désinstallée (signature différente). **Avant**, exporter une sauvegarde `.gpbak` hors de l'application ; après installation, la restaurer. Les mises à jour suivantes s'installent par-dessus.
- 315 tests ; version 0.140.

## v0.139 — Le bloc Notes fait partie des sauvegardes .gpbak

- Le bloc **Notes** de l'onglet Recherches (v0.138) est maintenant écrit dans les sauvegardes `.gpbak` (manuelles et automatiques) et relu à la restauration. Une ancienne sauvegarde sans notes n'efface rien ; si des notes existent déjà, celles de la sauvegarde sont ajoutées à la suite sous « — Notes de la sauvegarde — » : aucun texte n'est jamais perdu.
- 315 tests (4 SauvegardeNotesTest) ; version 0.139. Non essayé sur appareil : faire une sauvegarde puis une restauration d'essai.

## v0.138 — Retours d'utilisation : versions, fiche, Recherches, chronologie

- **Version** : le titre « Ma généalogie dans ma poche » affiche la vraie version (il était figé à un ancien numéro) ; l'ancien « v0.107 » de l'écran Saisie d'un acte est supprimé.
- **Anomalie « sexe non renseigné »** : une fiche sans sexe est signalée à vérifier (niveau 2).
- **Père / mère existants** : la fenêtre « Choisir le père » ne propose que des hommes (sexe M), « Choisir la mère » que des femmes (sexe F). Une fiche sans sexe n'y apparaît pas : renseigner son sexe d'abord (la nouvelle anomalie la signale).
- **Fiche** : deux blocs distincts **Conjoint(s)** et **Enfant(s)**, chaque ligne avec une croix pour retirer le lien (après confirmation ; la fiche de la personne n'est jamais supprimée).
- **Recherches** : premier bloc « Notes » entièrement libre (chiffré, enregistré après une pause de frappe ; *pas encore inclus dans les sauvegardes .gpbak*) ; recherche avancée plus compacte ; **toutes** les recherches en liste compacte repliée (plus de plafond de 10 ni de règle des 75 ans ; touche pour déplier) ; un acte localisé mais non « enregistré » n'est plus une recherche (sans date connue, « Rechercher l'acte de … » reste proposé) ; nouvel onglet **5 du jour** : cinq recherches variées (une par personne, au plus deux du même genre), différentes chaque jour, stables toute la journée.
- **Chronologie** : défaut confirmé — dès que N, M ou D n'était pas daté, tous les actes passaient en tête et les autres événements (enfants, événements libres, famille) venaient après sans s'entremêler. Une seule règle maintenant : tout ce qui est daté est rangé par date ; un acte sans date prend sa place naturelle (N au début, B après N, M après B, D à la fin, S après D).
- 311 tests ; version 0.138. Non testé sur appareil : écrans de fiche, Recherches et 5 du jour à vérifier à la main (sauvegarde .gpbak avant).
## v0.137 — Export GEDCOM : l'échec sur des notes contenant des lignes vides est corrigé

- **Cause exacte du fichier à 0 ko retrouvée** : une note contenant des lignes vides (notes multiples importées recollées par une ligne vide, ou simple saut de ligne dans le bloc « sans titre ») faisait planter la construction du GEDCOM — aucune ligne n'était écrite et le message affichait seulement « Échec de l'export GEDCOM. », sans explication. C'était précisément le cas des bases reconstruites par import (v0.132 avait bien noté que rien n'était reproducible avec des données de test).
- Corrigé : les lignes vides d'une note sont ignorées à l'export ; une valeur vide ne peut plus faire échouer l'écriture.
- De plus, tout échec non anticipé affiche désormais le **type et le détail** de l'exception (chemins filtrés), finis les messages sans explication.
- 295 tests (287 + 3 ExportNoteVideTest + 5 MessageErreurTest) ; version 0.137.

## v0.136 — Export : la taille du fichier écrit est affichée

- Après un export GEDCOM réussi, le message indique maintenant la **taille réellement écrite** (ex. « 120 personnes, 85 Ko écrits et vérifiés »). Si le fichier apparaît à 0 Ko ailleurs alors que ce message annonce une taille, le défaut vient du stockage ou de l'application qui l'affiche, pas de GénéaPoche : utile pour cerner le signalement des « 0 Ko au-delà de 50 personnes », toujours non reproduit.
- Recherche faite : aucune limite de 50 dans le code, aucun partage par intention (pas de plafond de taille de ce côté).
- 287 tests ; version 0.136. **Retour d'essai (17 novembre) : export puis réimport réussis sur l'appareil de l'utilisateur.**

## v0.135 — Import GEDCOM : les sources d'un divorce (ou d'un autre événement de famille) ne sont plus perdues

- **Défaut confirmé par un test** : dans un GEDCOM externe, la source citée sous un divorce, des fiançailles ou une annulation de mariage était ignorée ; seules celles du mariage étaient lues. Elle est maintenant rattachée aux deux conjoints (en source générale, la fiche n'ayant pas de case « divorce » pour les citations).
- Vérifié sans défaut : citations de naissance, baptême, décès, sépulture, mariage et événements libres (résidence…).
- 286 tests ; version 0.135. Pas essayé avec un vrai fichier Heredis ni sur appareil : sauvegarde .gpbak avant import.

## v0.134 — Import GEDCOM : les notes ne sont plus perdues

- **Trois pertes confirmées par des tests** sur des fichiers GEDCOM d'autres logiciels : (1) les **notes partagées** (`1 NOTE @N1@` + enregistrement `0 @N1@ NOTE`) donnaient le texte brut « @N1@ » et la vraie note était ignorée ; (2) quand une personne avait **plusieurs notes**, seule la dernière était gardée ; (3) les **notes d'un événement** (sous naissance, décès, mariage…) étaient supprimées.
- Désormais : le texte des notes partagées est lu, toutes les notes sont conservées (séparées par une ligne vide) et une note d'événement est ajoutée à « Notes » avec son libellé (ex. « Naissance : né à la ferme du Moulin »). Une note partagée qui n'est rattachée à aucune fiche reste signalée dans le rapport d'import.
- 284 tests ; version 0.134. Pas encore essayé avec un vrai fichier Heredis ni sur appareil : faire une sauvegarde .gpbak avant d'importer un gros fichier.

## v0.133 — Le numéro de version s'affiche enfin (et figure dans les fichiers téléchargés)

- **Défaut corrigé** : le menu de l'application affichait « Version 0.107 » **écrit en dur** depuis la v0.107 : le vrai numéro n'apparaissait nulle part. Le numéro réel (`versionName` de l'APK installé) s'affiche maintenant en bas du menu **et sur l'écran de verrouillage** (visible sans déverrouiller). Un test interdit désormais tout numéro de version écrit en dur dans un texte affiché.
- **Fichiers téléchargés depuis les artefacts de la CI** (page Actions) : ils s'appelaient `app-debug.apk` / `app-release.apk` dans des ZIP nommés `geneapoche-apk` / `geneapoche-release-apk` ; le numéro n'y figurait pas. Ils s'appellent maintenant `GeneaPoche-v0.133-release.apk` (ZIP `geneapoche-v0.133-release`), comme les fichiers des Releases (inchangés).
- 279 tests ; version 0.133. Non vérifié sur appareil : à contrôler en ouvrant le menu (en haut à droite) puis en verrouillant l'application.

## v0.132 — Export : plus de fichier vide (0 Ko), sans aucune limite de taille

- **Signalement** : au-delà de 50 personnes, le fichier exporté faisait 0 Ko.
- **Ce que j'ai vérifié** : le code d'export **ne contient aucune limite** de nombre de personnes. Un test exporte désormais des bases de 1 à 3 000 personnes (arbre profond, très large, export partiel, tous formats, version chiffrée) : tout sort en entier. La cause n'est donc **pas** dans la fabrication du GEDCOM, mais dans l'écriture du fichier côté Android, que je n'ai **pas pu reproduire** sans appareil.
- **Ce qui pouvait produire un fichier de 0 Ko, corrigé** : (1) le sélecteur de fichiers crée le fichier **vide avant** l'export ; si le stockage choisi refusait le flux d'écriture, l'application affichait **« GEDCOM exporté »** sans rien avoir écrit ; (2) quitter l'écran ou verrouiller pendant l'export **annulait** le travail, fichier vide laissé ; (3) l'export lisait la liste des personnes **en direct** depuis un autre fil : un verrouillage ou une modification pendant l'export pouvait la perturber.
- **Désormais** : la base est **copiée** au lancement de l'export ; l'écriture est **non annulable**, **forcée sur disque**, **vérifiée** (taille relue) ; en cas d'échec un message clair s'affiche (« Export GEDCOM échoué : … ») et le **fichier vide est supprimé** au lieu d'être laissé à 0 Ko. La sauvegarde `.gpbak` utilise la même écriture fiable.
- **Si le problème persiste** : notez le message affiché et l'emplacement choisi (Téléchargements, Drive, carte SD…), et essayez « Téléchargements ». Non vérifié sur appareil. 277 tests ; version 0.132.

## v0.131 — GEDCOM : remariages et divorces ne sont plus perdus ni mal attribués

- **Perte corrigée à l'import (remariages)** : le modèle n'a qu'**un** emplacement de mariage par personne. Avec deux mariages, seul le premier fichier-famille lu était gardé ; la date et le lieu du **second** mariage disparaissaient en silence. Le second mariage est maintenant conservé comme événement libre « Mariage (avec Claire PETIT) » chez la personne concernée ; chaque conjoint garde la date de **sa** famille dans son emplacement. Un mariage décrit à la fois chez la personne et dans la famille n'est pas dupliqué.
- **Divorce et autres événements de famille** (`DIV`, annulation, fiançailles, bans, contrat et licence de mariage), que les logiciels écrivent dans la **famille**, étaient ignorés : ils sont maintenant donnés aux **deux conjoints** comme événements libres (« Divorce (avec Anne ROUX) », date, lieu).
- **Défaut corrigé à l'export** : la date de mariage d'une personne ayant plusieurs conjoints était écrite dans **toutes** ses familles (le premier mariage de Henri sortait aussi dans sa famille avec Claire). Elle n'est plus écrite que dans sa famille principale ; l'autre famille utilise la date de l'autre conjoint si elle existe.
- 5 nouveaux tests (`FamillesGedcomTest`) : divorce, remariage, absence de doublon, aller-retour de deux mariages, export. **Limite** : à la réexportation, ces événements sortent en `EVEN` + `TYPE` sous chaque personne (pas en balise de famille). Un divorce n'est pas encore un statut du couple dans l'application. 272 tests ; version 0.131. Non vérifié avec un vrai fichier Heredis ni sur appareil.

## v0.130 — Import GEDCOM : résidences, recensements, émigration… conservés

- **Perte de données évitée à l'import** : un fichier GEDCOM d'un autre logiciel contient souvent des événements datés autres que N/B/M/D/S (résidence `RESI`, recensement `CENS`, émigration/immigration, naturalisation, diplôme, études, retraite, testament, confirmation, première communion, ordination, adoption, bénédiction, crémation). Ils étaient **ignorés** (seulement comptés dans le rapport). Ils sont maintenant conservés comme **événements libres** de la chronologie de la personne, avec leur date, leur heure, leur lieu et leur département ; une balise `TYPE` précise le libellé (« Résidence (Caserne) »). Les dates approximatives gardent leur qualificatif (« vers 1912 »).
- Le comportement de `EVEN` + `TYPE` (événement générique) est inchangé. 5 nouveaux tests (`ImportEvenementsTest`).
- **Limites** : le divorce (`DIV`) est écrit par la plupart des logiciels dans la **famille**, pas chez la personne : il reste ignoré (à traiter dans une version ultérieure). À la réexportation, ces événements sortent en `EVEN` + `TYPE` (le libellé est conservé, pas la balise d'origine). 267 tests ; version 0.130. Non vérifié avec un vrai fichier Heredis ni sur appareil.

## v0.129 — Import GEDCOM externe : nom de naissance conservé, lieux avec département

- **Défaut corrigé** : un fichier GEDCOM peut donner **plusieurs noms** à une personne (nom de naissance, puis nom d'épouse ou surnom). Le **dernier** écrasait le premier : une femme importée avec `1 NAME Marie /DUPONT/` puis `1 NAME Marie /MARTIN/` (`2 TYPE married`) devenait « MARTIN » au lieu de son **nom de naissance** « DUPONT », ce qui est le pire résultat en généalogie française. Désormais le **premier NAME** (le principal selon GEDCOM 5.5.1) est conservé ; les suivants sont ignorés.
- **Lieux « Commune, Département, France »** (sans code postal, courant dans les exports) : le département n'était pas reconnu (le lieu restait entier avec un département vide, donc absent des statistiques et de la carte). Il est maintenant reconnu par son **nom** : « Roubaix, Nord, France » → commune « Roubaix », département 59.
- **Tests d'import externe** (`ImportGedcomExterneTest`, 7 tests, fichiers fictifs écrits à la main, fins de ligne Windows) : structure de base, lieu avec code postal, lignes mal formées et balises inconnues ignorées sans casser l'import, enfant inexistant sans lien orphelin, note `CONC`/`CONT` recollée, plusieurs conjoints (`FAMS` multiples) avec la bonne mère pour chaque enfant.
- Limite : un seul nom est conservé par personne (les autres noms ne sont pas gardés dans la fiche). 262 tests ; version 0.129. Non vérifié avec un vrai fichier Heredis ni sur appareil.

## v0.128 — Dates GEDCOM : « vers / avant / après » ne deviennent plus des dates exactes

- **Défaut corrigé (import)** : un fichier GEDCOM avec une date approximative **complète**, par exemple `ABT 12 MAR 1850` (« vers le 12 mars 1850 »), était lu comme la date **exacte** `12/03/1850` : le qualificatif disparaissait et une incertitude devenait une certitude. Même sort pour `BEF`, `AFT`, `BET … AND …` suivis d'un jour et d'un mois. Désormais le qualificatif est conservé avec l'année (le format interne ne porte « vers / avant / après / entre » qu'avec une année) : `vers 1850`, `avant 1900`, `après 1900`, `entre 1850 et 1851` ; `EST`, `CAL`, `ABOUT` valent « vers ». Les mois en minuscules (`27 oct 1890`) sont reconnus.
- **Même défaut corrigé à l'export** : une date saisie « vers 12/03/1850 » était exportée comme date exacte `12 MAR 1850` ; elle sort maintenant `ABT 1850`.
- **Compromis assumé** : le jour et le mois sont perdus quand il y a un qualificatif (on préfère « vers 1850 » à une fausse précision). Les dates exactes, `ABT 1890`, `BET 1850 AND 1860` sont inchangées.
- 6 nouveaux tests ; 255 tests ; version 0.128. Non vérifié avec un vrai fichier Heredis ni sur appareil.

## v0.127 — Export GEDCOM : enfants rangés dans la bonne famille (remariages)

- **Défaut corrigé (export GEDCOM)** : pour une personne ayant eu **plusieurs conjoints**, tous ses enfants étaient écrits dans **chacune** de ses familles. Un enfant du second mariage apparaissait donc aussi chez le premier conjoint ; à la lecture (dans GénéaPoche comme dans Heredis), il pouvait recevoir la **mauvaise mère** (ou le mauvais père) et être compté comme enfant de deux unions. Désormais chaque enfant n'est écrit que dans **sa** famille : celle de ses deux parents connus ; s'il n'a qu'un parent connu, chez le conjoint principal (une seule fois), ou chez l'autre parent s'il est précisé. Les fiches elles-mêmes n'étaient pas touchées : seul le **fichier exporté** l'était. **Si vous avez déjà exporté une famille recomposée vers Heredis, refaites l'export avec cette version.**
- **Version écrite dans l'en-tête GEDCOM** : le fichier annonçait « 0.107 » depuis la v0.107 ; elle suit maintenant la version réelle, et un test vérifie l'accord avec `versionName` (la dérive ne peut plus passer inaperçue).
- **Aller-retour GEDCOM testé de bout en bout** (`AllerRetourGedcomTest`, 11 tests) : champs, accents, date partielle, note multiligne avec « @ » et très longue (lignes ≤ 255 caractères), liens père/mère/conjoint/enfants cohérents sans lien orphelin, export partiel, double aller-retour stable, plusieurs conjoints.
- Limite : un enfant dont la fiche donne deux parents différents de ceux qui le listent comme enfant (donnée incohérente) n'est plus écrit chez le parent qui le listait ; la fiche de l'enfant reste exacte. Non vérifié dans Heredis ni sur appareil. 249 tests ; version 0.127.

## v0.126 — Blocage du code PIN : politique testée, déverrouillage robuste

- **Relecture** du déverrouillage (`Stockage.deverrouiller`, `EcranPin`) et du blocage après erreurs : la logique est saine (échec enregistré de façon synchrone, horloge `elapsedRealtime` insensible au changement d'heure, repli sur l'horloge murale après redémarrage, un seul essai à la fois).
- **Politique extraite et testée** (`BlocagePin.kt`, 7 tests, comportement identique) : 5 erreurs → 30 s, puis 2 min, 10 min, 1 h, puis 1 h sans fin ; compteur remis à zéro à chaque palier ; changer l'heure du téléphone sans redémarrer n'a aucun effet ; après redémarrage, repli sur l'horloge murale.
- **Durcissement de l'écran PIN** : une erreur technique inattendue pendant le déverrouillage (Keystore, mémoire…) faisait **fermer l'application** (exception non attrapée dans la coroutine) ou laissait l'écran figé. Elle affiche maintenant « Erreur technique… réessayez » sans compter comme un code faux ni bloquer l'écran. (Non reproduit sur appareil : correctif préventif, de lecture.)
- **Limite connue, inchangée** : après un redémarrage, remettre l'horloge du téléphone en avance annule le reste d'un blocage (repli sur l'horloge murale). Seule parade complète : un secret côté matériel, hors périmètre.
- 237 tests ; version 0.126. Non vérifié sur appareil.

## v0.125 — Fin des options de compatibilité AGP 9 dépréciées

- Le projet utilisait deux options de **retour en arrière** annoncées comme dépréciées par AGP 9 (`android.builtInKotlin=false`, `android.newDsl=false`), qui produisaient des avertissements à chaque build (et seront supprimées d'une future version d'AGP). Elles sont retirées : Kotlin est désormais celui **intégré à AGP** (plugin `org.jetbrains.kotlin.android` retiré du module) et la configuration utilise le **nouveau DSL**.
- Validation : lint, **230 tests JVM**, APK debug et release sur CI, **zéro avertissement de build** ; le code de l'application est inchangé. Le plugin de compilation Compose et la version de Kotlin (2.4.21) restent épinglés.
- Pas de fichier `lint.xml` ajouté : lint passe sans réglage particulier, un fichier de réglages à l'aveugle n'apporterait rien. Non essayé sur un appareil (même code, même R8 ; si un comportement diffère, la v0.124 est la version de repli).

## v0.124 — Recherche et anti-doublon insensibles aux accents

Suite de la v0.123 : revue de toutes les comparaisons de noms du code.

- **Recherche de la liste des personnes** : « lefevre » ne trouvait pas « Lefèvre » (comparaison sensible aux accents). Elle ignore désormais casse et accents (nom, prénoms, lieux).
- **Fenêtre « nouvelle fiche »** (fiches existantes proposées, et « création proposée seulement si aucune fiche ne correspond ») : même correction, et l'égalité exacte utilise la clé de nom commune (casse, accents, tirets, ordre des prénoms).
- **Anti-doublon à la création d'une fiche** (même nom, mêmes prénoms, même date de naissance) : utilisait une simple mise en majuscules ; utilise maintenant la même clé que la saisie d'acte, pour qu'« Anne-Marie » / « Anne Marie » ou « Lefèvre » / « Lefevre » soient reconnus.
- Revus **sans changement** : détection de doublons du journal (déjà sans accents), calendrier, tris. **Volontairement laissé** : la fusion d'un GEDCOM (`ImportBase.kt`) compare nom et prénoms en majuscules seulement ; un écart d'accent y crée un doublon à fusionner ensuite plutôt qu'une fusion à tort.
- Nouvelle fonction pure `contientSansAccents` (testée). 230 tests ; version 0.124. Non vérifié sur appareil.

## v0.123 — Découpage : garde-fou « fiches à créer » d'un acte extrait et testé

- Relevé du découpage de `MainActivity.kt` : l'interface (écrans, onglets) est **déjà** dans `EcranApplication.kt` et `DialoguesApp.kt` ; ce qui reste dans `AppEcran` (≈ 1 900 lignes) est de l'**état** et des **actions** qui le modifient. On ne peut plus déplacer de gros blocs mécaniquement : il faudrait créer un « porteur d'état » partagé, refonte risquée sans pouvoir tester sur appareil. On continue donc par **petites extractions de logique pure**.
- **Défaut corrigé, révélé par ces tests** : la clé de comparaison des noms (`cleNom`) transformait chaque accent en **espace** (« Lefèvre » → « LEFE VRE », « Françoise » → « FRAN OISE »), alors que son commentaire annonçait « insensible aux accents ». Conséquence : « Lefèvre » et « Lefevre » (ou « François » et « Francois ») n'étaient pas reconnus comme la même personne dans la saisie d'acte, la fusion et la détection de doublons (les accents en début ou fin de mot passaient). Désormais les accents sont supprimés ; les tirets et apostrophes restent des séparateurs. Les clés ne sont jamais enregistrées (comparaison au vol) : aucune donnée à migrer, seulement des rapprochements en plus.
- Extrait vers `LogiqueActe.kt` (corps identique, paramètre `personnes` explicite) : `nomDejaConnu` et `nomsNouveaux`, la fonction qui décide **quelles fiches l'enregistrement d'un acte va créer** et les fait confirmer. **9 tests** (casse, accents, ordre des prénoms, parents, mariée et ses parents, témoins avec rôle, champs ignorés hors mariage). Aucun défaut trouvé.
- 229 tests ; version 0.123.

## v0.122 — Mise à jour : Android Gradle Plugin 9.5.1

- Plugin Android (AGP) **9.2.0 → 9.5.1** (reprise de la PR Dependabot n° 60), seul, après la correction de Gradle en v0.121. Le code de l'application est identique à la v0.121 ; seule la chaîne de compilation change.
- Validation : lint, 220 tests JVM, APK debug sur CI, puis release (APK signé et debug). Non essayé sur un appareil : si un comportement inattendu apparaît, la v0.121 est la version de repli.
- Termine le backlog Dependabot (PR n° 2, 4, 56, 57, 58, 60 reprises).

## v0.121 — Gradle 9.8.2 réellement utilisé par la CI (correction de la v0.120)

- **Correction d'une affirmation inexacte de la v0.120** : j'y annonçais Gradle 9.8.2 « validé sur CI ». C'était faux : le fichier de la CI (`apk.yml`) installe et régénère le wrapper avec **9.4.1 en dur** (deux endroits par job), ce qui écrasait le fichier du dépôt. Les APK v0.120 ont donc été construits avec Gradle 9.4.1. Cette erreur a été découverte en essayant AGP 9.5.1, qui exige un Gradle plus récent (erreur `NoClassDefFoundError ... ProjectTypeBinding` au premier pas de build).
- Désormais la CI utilise **Gradle 9.8.2** (aux 4 endroits), identique au wrapper du dépôt. Le code de l'application est inchangé.
- AGP 9.5.1 sera tenté seul dans la version suivante.

## v0.120 — Mise à jour : Gradle 9.8.2

- Outil de build **Gradle 9.4.1 → 9.8.2** (wrapper et scripts `gradlew` / `gradlew.bat` régénérés, reprise de la PR Dependabot n° 4). Le code de l'application est identique à la v0.119 ; seule la chaîne de build change.
- Validation : lint, 220 tests JVM, APK debug sur CI, puis release produite avec ce Gradle (APK signé et debug). Non essayé sur un appareil. AGP 9.5.1 reste à traiter, seul, dans une version suivante.

## v0.119 — Mise à jour des actions GitHub de la CI

- `actions/checkout` 5.1.0 → **7.0.1**, `actions/setup-java` 5.0.0 → **6.2.0**, `gradle/actions/setup-gradle` 5.0.0 → **6.4.1** (reprise des PR Dependabot n° 56, 57, 58), toujours épinglées par empreinte (SHA) de commit.
- Ne touche **que la chaîne de build** : le code de l'application est identique à la v0.118. Validation : CI de la branche verte, puis release produite avec ces versions (APK signé et debug).

## v0.118 — Mise à jour : BOM Compose 2026.09.00

- Bibliothèques d'interface (Jetpack Compose) alignées sur le BOM **2026.09.00** (au lieu de 2026.08.00), reprenant la proposition automatique Dependabot n° 2. Aucun changement de code : lint, 220 tests JVM et compilation passent sur CI.
- Non vérifié sur un appareil. Les autres mises à jour en attente (AGP 9.5.1, Gradle 9.8.2, actions GitHub) restent à traiter **une par une**, une version chacune.

## v0.117 — Saisie d'acte de mariage : département de l'épouse normalisé

- Relecture complète de `enregistrerActe` (≈500 lignes, déjà en grande partie déléguée à des fonctions pures testées depuis la v0.99).
- **Petit défaut corrigé** : sur un acte de mariage, le département et la commune de l'**épouse** étaient copiés tels quels, alors que ceux de la personne principale sont normalisés (2 chiffres, espaces retirés) depuis la v0.73. Un « 8 » ou un lieu avec espace parasite pouvait donc ne pas correspondre aux statistiques et à la recherche par département. Même traitement désormais pour les deux époux.
- Pas d'autre défaut trouvé. Cette fonction reste dans `MainActivity.kt` (très liée à l'état de l'écran) : son extraction complète serait risquée sans pouvoir tester sur appareil ; non recommandée tant que ce n'est pas possible. Pas de test automatique pour cette retouche ; 220 tests ; version 0.117.

## v0.116 — Restauration d'une sauvegarde .gpbak : copie de sécurité de la base actuelle

- **Risque corrigé** (relecture de `restaurerSauvegardeBase`) : restaurer un fichier `.gpbak` **remplaçait directement** la base actuelle, sans aucune copie de sa version courante. Une sauvegarde ancienne (ou vide) choisie par erreur détruisait donc le travail récent sans retour possible.
- Désormais la base actuelle est copiée dans l'emplacement tournant « avant import » (5 emplacements) **avant** remplacement ; si cette copie échoue, la restauration est annulée et rien n'est modifié. Le message de réussite indique où retrouver la base précédente (menu « Restaurer la base d'avant import »).
- Relues sans changement : `restaurerSauvegardeImport` (essaie les 5 copies, saute les vides) et `restaurerSecoursBak`. Non modifiées volontairement : y ajouter une copie ferait tourner les emplacements et pourrait écraser la copie que l'on cherche à restaurer.
- Cette modification touche le stockage et l'interface (Android) : **pas de test automatique** possible ici, non vérifiée sur appareil. 220 tests ; version 0.116.

## v0.115 — Remplacement de la base : analyse, choix du de cujus testé

- Relecture de « Remplacer la base » (`remplacerBase`) : sauvegarde automatique préalable, carnet de sources remplacé par celui du fichier, compteur d'identifiants réaligné sur le maximum existant (`verifierLiensEtRapporter`), rapport d'intégrité consigné au journal. **Aucun défaut de données trouvé** (contrairement à la fusion, les identifiants du fichier deviennent ceux de la base : pas de conversion à faire).
- Seule partie pure extraite et testée (`choisirDeCujusApresImport`, 4 tests) : plus petit Sosa numérique du fichier, sinon première personne. Comportement identique. Le reste dépend de l'état de l'écran et du stockage : il reste dans `MainActivity.kt`, sans test automatique.
- 220 tests ; version 0.115.

## v0.114 — Import GEDCOM par fusion : liens des personnes ajoutées convertis et testés

- **Correctif (menu d'import, option « Fusionner »)** : d'après la lecture du code, les personnes **ajoutées** par une fusion étaient copiées avec leurs liens (père, mère, conjoint, enfants, témoins, signataires) restés dans la **numérotation du fichier importé** (1 à n), qui n'a aucun rapport avec celle de votre base : ces liens pouvaient désigner de **mauvaises personnes** de la base. La copie partageait en outre sa liste d'enfants avec la personne importée, modifiée pendant son propre parcours (risque d'erreur à l'import). Désormais tous les identifiants du fichier sont convertis : vers la personne déjà présente quand elle est reconnue, sinon vers son nouvel identifiant ; les références inconnues disparaissent ; les listes ne sont plus partagées.
- **Logique extraite et testée** (`ImportBase.kt`, 11 tests) : personnes présentes complétées sans jamais écraser, personnes absentes ajoutées avec liens convertis (collision volontaire des identifiants fichier/base), aucun lien vers une personne inexistante, re-fusion du même fichier sans doublon ni lien en double, date de naissance incompatible = pas un doublon. `MainActivity.kt` : 2 538 → 2 465 lignes.
- Reste de l'import (« Remplacer la base », lecture du fichier) inchangé ; 216 tests ; version 0.114.

## v0.113 — Suppression et fusion de fiches testées ; correctif des enfants en double après fusion

- **Correctif (fusion de doublons)** : lorsque le doublon et la fiche conservée figuraient tous deux dans une même liste (cas typique : les deux sont enfants du même parent, ou témoins du même acte), la liste du parent finissait avec **la même personne en double** après la fusion ; seules les listes de la fiche conservée étaient dédoublonnées. Toute liste qui citait le doublon est maintenant dédoublonnée après remplacement ; les doublons préexistants sans rapport avec la fusion ne sont pas touchés.
- **Logique extraite et testée** (`ActionsFiches.kt`, 15 tests) : capture des liens avant suppression, détachement des références, restauration par « Annuler » (aller-retour exact vérifié), et cœur de la fusion (champs vides recopiés sans jamais écraser, listes unies sans doublon, rôles repris seulement s'ils sont inconnus, références redirigées partout, témoins et signataires des cinq actes, test de charge sur 1 000 personnes). `MainActivity.kt` appelle ces fonctions : 2 607 → 2 538 lignes.
- Comportement inchangé hors le correctif ci-dessus ; 205 tests ; version 0.113.

## v0.112 — Découpage de `MainActivity.kt` (2e étape) et liste des branches à nettoyer

- **Aucun changement visible** : les deux dialogues « de cujus » (choix de la personne de référence, édition de son n° Sosa avec aperçu) quittent `MainActivity.kt` pour `DialoguesApp.kt`. Même principe que la v0.111 : état et actions passés en paramètres, textes et ordre des actions conservés ; l'action exécutée à l'ouverture (présélection) est transmise telle quelle.
- `MainActivity.kt` : 2 696 → 2 607 lignes (2 879 avant la v0.111).
- **Dépôt** : 186 branches sans travail perdu sont identifiées comme supprimables (déjà dans `main`, PR fusionnée, ou documentation seule) ; liste, raisons et restauration par SHA dans `docs/BRANCHES-A-SUPPRIMER-2026-11-15.md` (fichier supprimé du dépôt le 10 décembre 2026 ; consultable dans l'historique git). Suppression à exécuter par le propriétaire (non permise depuis l'environnement de l'assistant).
- 190 tests inchangés ; version 0.112.

## v0.111 — Découpage de `MainActivity.kt` (1re étape)

- **Aucun changement visible** : huit boîtes de dialogue de l'écran principal (changement de PIN, délai de verrouillage, thème, données illisibles, noms inconnus, import GEDCOM, GEDCOM chiffré, rappel de fichier exporté) sont **déplacées dans `DialoguesApp.kt`**. Chacune reçoit son état et ses actions en paramètres ; l'état reste possédé par l'écran principal. Textes, ordre des actions et comportements conservés (déplacement mécanique).
- `MainActivity.kt` passe de 2 879 à 2 696 lignes. La grosse fonction `AppEcran` reste à découper (≈ 55 fonctions d'actions locales, puis les écrans) : étapes suivantes.
- Pas de test automatique supplémentaire (interface) ; 190 tests inchangés ; version 0.111.

## v0.110 — Filet de sécurité : tests de l'écriture, de la récupération et de l'enveloppe de clé

- **Aucun changement visible** : cette version protège vos données en testant ce qui n'était pas testé. La logique de fichiers de `Stockage.kt` (écriture atomique, rotation de la copie `.bak`, lecture « tout ou rien », restauration) et l'enveloppe de la clé maître (PIN puis AndroidKeyStore) sont **extraites dans `FichiersSurs.kt`** sans dépendance Android ; `Stockage` ne fait plus que déléguer. Comportement identique à la v0.109.
- **Tests ajoutés** (`FichiersSursTest.kt`, `EnveloppeCleTest.kt`) : rotation des copies, principal corrompu → bascule sur la copie, deux fichiers corrompus signalés illisibles (rien n'est effacé), liste jamais partielle, coupure en cours d'écriture (`.tmp` incomplet ignoré), restauration, mauvais PIN / mauvaise clé / enveloppe altérée refusés, changement de PIN qui conserve la clé maître.
- **Reste non testé automatiquement** : le blocage progressif après erreurs de PIN et l'accès réel à AndroidKeyStore (dépendent d'Android) ; à vérifier sur téléphone.
- 190 tests ; version 0.110.

## v0.109 — Vitesse : onglet Personnes et diagnostic de l'arbre

- **Onglet Personnes plus fluide** : les deux tris complets de la base (A-Z et Aboville) étaient refaits **à chaque recomposition**, donc à chaque frappe dans la recherche, même quand le tri affiché (Sosa par défaut) ne s'en servait pas, avec une mise en majuscules à chaque comparaison. Ils sont désormais **calculés seulement quand le tri affiché les utilise**, et leurs clés (nom, prénoms, année, numéro découpé) sont **calculées une seule fois par personne** au lieu d'à chaque comparaison. L'ordre obtenu est strictement identique (tests d'équivalence avec l'ancien code sur des bases fictives).
- **Branches isolées en O(n)** : la détection (diagnostic à l'ouverture et encadré du Journal) comparait chaque personne à toutes les autres ; les identifiants cités sont maintenant collectés une seule fois. Même résultat (test d'équivalence avec `brancheIsolee`).
- **Dépendances** : androidx.core:core-ktx 1.19.1, org.json 20260814 (tests).
- Nouveau fichier `ListesPersonnes.kt` (fonctions pures). 165 tests (5 nouveaux : `ListesPersonnesTest.kt`) ; version 0.109.

## v0.108 — Audit technique : sauvegardes renforcées, documentation remise à jour

- **Correctif (sauvegardes .gpbak / exports .gpged)** : le nombre d'itérations PBKDF2 écrit dans l'en-tête du fichier était lu mais **ignoré au déchiffrement** (une constante servait de clé) : il était donc impossible de renforcer le chiffrement sans rendre les anciens fichiers illisibles. Le déchiffrement utilise désormais la valeur de l'en-tête.
- **Chiffrement renforcé** : tout nouveau fichier est dérivé avec **600 000 itérations** (au lieu de 210 000). Les sauvegardes et exports créés avant la v0.108 **restent lisibles** (test dédié).
- **Import de sauvegarde borné** : lecture par flux plafonnée à 64 Mo (comme le GEDCOM l'est déjà à 10 Mo), plus de lecture intégrale d'un fichier arbitraire en mémoire.
- **Documentation corrigée** : SECURITY.md et PRIVACY.md décrivaient encore une recherche d'archives par navigateur, supprimée depuis la v0.33 (l'application n'a aucune permission Internet) ; README (version, nombre de tests) mis à jour ; nouveau dossier `docs/` (architecture, bilan d'audit).
- 160 tests (12 nouveaux : `SauvegardeTest.kt`) ; version 0.108.

## v0.107 — 14 novembre 2026

- **Mariage ouvert depuis une fiche de femme** : elle devient la mariée (bug de préremplissage corrigé), le mari reste à choisir/saisir ; signataires permutés en conséquence.
- **Proposition systématique de fiche existante** (nom + dates, prénoms tolérés) : personne complète, saisie d'acte (concernée, mariée, parents, témoins, parrain/marraine), nouveau mariage/enfant/parent, édition de personne.
- **Événement allégé** (plus de conjoint ni parents) ; ajout de la **Situation militaire** (hommes : classe, matricule, régiment, grade, notes — rangés dans l'intitulé, GEDCOM sans perte) et du **Recensement de population**. — GénéaPoche

## v0.106 — Mariage : les époux sont rattachés, marié = homme, mariée = femme

- **Rattachement à l'arbre** : cause trouvée — l'acte de mariage renseignait la date et le lieu mais **ne liait jamais le marié et la mariée** (le conjoint n'était posé que par la mention marginale d'une naissance), si bien qu'une personne saisie par son mariage restait isolée de l'arbre. Les deux époux deviennent désormais **conjoints l'un de l'autre** (conjoint principal, ou conjoint supplémentaire en cas de remariage) ; la numérotation est recalculée à l'enregistrement.
- **Marié = homme, mariée = femme** : à la saisie d'un acte de mariage, le sexe du marié est imposé (puce « Marié (homme) »), le sélecteur de personne concernée n'offre que les hommes et celui de la mariée que les femmes ; un enregistrement avec une femme comme marié, ou un homme comme mariée, est refusé avec un message, avant toute création de fiche. La correction d'un mariage existant depuis une fiche n'est pas concernée. Sexes inconnus complétés (M / F).
- 145 tests ; version 0.106.

## v0.105 — Communes repliées, sélecteur de personne uniforme, correction et suppression d'actes

- **Champs Commune (partout)** : la liste de suggestions ne s'affiche que champ actif et lieu non encore choisi ; elle **se replie** au choix d'une commune, à la perte du focus, et quand le lieu porte déjà son code INSEE ; un lien « ✕ Effacer la commune » permet de repartir à zéro. Un seul composant : la correction vaut pour tous les champs Commune (acte, mentions marginales, témoins, domicile, cimetière, bloc d'événement…).
- **Personne concernée** : le menu devient le **sélecteur commun de l'application, avec recherche** (Personne concernée, Mariée, Conjoint de la mention marginale, Enfant déclarant, Enfant de quelle personne ?).
- **Actes** : cause trouvée de « l'acte revient comme avant » — le formulaire n'indiquait pas qu'il corrigeait un acte existant, donc un champ vidé ou corrigé n'écrasait pas la fiche. L'**édition est désormais transmise** (aussi depuis l'onglet Saisie quand l'acte existe déjà) ; la profession effacée est elle aussi enregistrée. Nouveau bouton **Supprimer cet acte** (confirmation) : efface date, heure, lieu et département de l'acte.
- **Enregistrement** : le bouton Enregistrer reste accessible clavier ouvert (la demi-image se réduit, marge clavier) ; quand il est grisé, **la raison s'affiche** (personne manquante, heure invalide).
- 142 tests ; version 0.105.

## v0.104 — Stabilité de la saisie (image à transcrire) et trace d'incident

- **Cause la plus probable du ralentissement puis de l'arrêt brutal** : l'image à transcrire (onglet Saisie) était décodée **sur le thread principal** avec une réduction fixe ×2 : une photo ou un scan de grande taille occupait des dizaines de Mo, figeait l'écran puis provoquait un manque de mémoire ou un « bitmap trop grand » (arrêt immédiat). Le décodage se fait désormais **hors du thread principal**, l'image est **ramenée à 3072 px maximum** (taille lue d'abord, nouvel essai plus réduit en cas de mémoire insuffisante, aucune exception ne remonte), et le filtre lumière/contraste n'est plus reconstruit à chaque recomposition.
- **Trace d'incident locale** : en cas d'arrêt brutal, la trace technique (sans aucune donnée généalogique) est conservée dans un fichier privé et s'affiche au lancement suivant dans le menu GEDCOM (« Dernier incident »), avec bouton Effacer ; elle permettra d'identifier la cause exacte si le problème persistait.
- Version 0.104.

## v0.103 — Fiche allégée en trois onglets : Fiche / Biographie / Recherches

- **Règle partout** : aucun événement familial (décès du conjoint, enfants, fratrie, parents, parrainages…) n'est affiché **avant la naissance ni après le décès** de la personne (fiche, biographie ; l'outil « Chronologie d'une famille » garde ses alertes d'incohérence, c'est son rôle).
- **Fiche** : **en-tête de synthèse** (années de vie, âge, naissance / mariage / décès avec lieux, métier, domicile, pastilles identité, renseignement, recherches) ; cadres **repliés par défaut** : Conjoint(s) et enfants (chaque ligne ouvre la fiche, bouton Ajouter un enfant), Sources, Notes ; les parents restent touchables.
- **Biographie** : tous les événements de l'ancienne fiche y sont déplacés, **toujours touchables** (blocs N/B/M/D/S, enfants, événements libres, ajout d'événement) ; **âge** sur les événements familiaux ; repères historiques insérés dans la chronologie (filtre Histoire) ; bloc Entourage (parents, conjoints) cliquable ; récit.
- **Recherches** : nouvel onglet qui reçoit les recherches de la fiche, chacune **repliée** (flèche pour la note).
- 140 tests ; version 0.103.

## v0.102 — Fiche en deux onglets : Fiche / Biographie

- **Personnes** : la fiche s'ouvre sur deux onglets, **Fiche** (inchangée : parents figés en tête, événements, sources, notes) et **Biographie**, une lecture sans les cadres de saisie.
- **Biographie** : bloc **Famille** (parents, époux/épouse, enfants) dont chaque ligne **se touche pour ouvrir la fiche** ; **récit en phrases** (naissance, parents, métier, mariage, enfants, décès et âge) suivi des rapprochements historiques ; **chronologie** mêlant la vie de la personne (âge à chaque événement), sa famille, les **événements historiques** de sa vie (nationaux et locaux selon son département) et les changements de régime, avec alertes d'incohérence. Le filtre **Histoire** les masque.
- Logique pure testée (3 tests, 138 au total) ; version 0.102.

## v0.101 — Saisie en onglet, menu Autres, boîte à outils historique

- **Personnes** : nouveau menu **Autres (n)** : toutes les personnes **sans numéro** (ni Sosa ni d'Aboville), classées A–Z ; la rangée de tris défile horizontalement.
- **Saisie = 6e onglet** (Personnes / Journal / Arbre / Outils / Sources / **Saisie**) : le bouton ➕ disparaît de tous les onglets. Sur l'onglet Saisie le **titre est masqué** (seule la barre des onglets reste) pour un maximum de place. L'écran reste **scindé haut / bas** : en haut un demi-écran **complètement blanc** destiné à l'image à transcrire (bouton « Image à transcrire » au centre, zoom, rotation, luminosité et contraste), en bas la saisie.
- **Entrées uniformisées** : « Personne complète » et « Source » ont le même gabarit (boutons de même taille) ; la Source ouvre le Carnet de sources par-dessus la saisie, sans perdre l'image ni le formulaire. Le retour système revient d'abord au menu des actes, puis à l'onglet Personnes. Toute saisie passe par la même procédure d'enregistrement : fiches, arbre, journal, sources et statistiques restent synchronisés.
- **Boîte à outils, 4 nouveaux outils** (hors ligne, résultat ajoutable à la note de recherche) :
  1. **Histoire** (calendriers historiques) : base locale d'une cinquantaine de repères (Villers-Cotterêts, Révolution, Républiques, Empires, Code civil, Waterloo, 1870, Commune, 1914-1918, 1939-1945…) et régimes politiques ; rapprochement avec une personne (« Paul est né 12 jours après « Proclamation de la Première République » », sinon « sous la Monarchie de Juillet »). Quelques événements **locaux** (Vendée, Alsace-Moselle, Verdun, Normandie…) liés aux départements.
  2. **Parenté : arbre du chemin** : sous le résultat du calculateur, le chemin qui relie les deux personnes (↑ fils de, ↓ père de, ⚭ époux de), ancêtres au bord gauche, ancêtre commun repéré.
  3. **Année** (« Que s'est-il passé cette année ? ») : changements de régime, repères historiques et locaux, naissances, mariages, décès, événements libres et âge des ancêtres ; toucher une ligne ouvre la fiche.
  4. **Famille** (chronologie) : la personne choisie (jusqu'à trois, **juxtaposées par année**) avec naissance, mariages, remariage, naissances et décès des enfants, décès du conjoint, événements libres, décès ; les **incohérences** apparaissent en rouge (événement avant la naissance ou après le décès, enfant né après le décès de la mère ou plus d'un an après celui du père).
- Nouveau code : `Histoire.kt` (fonctions pures), `OutilsHistoire.kt`. 135 tests unitaires JVM (nouveaux : `HistoireTest.kt`).
- **À enrichir** : la base historique est volontairement courte. **Reporté** : refonte plus profonde de la saisie (formulaires d'acte et fiche complète).
- Bumps v0.101 (gradle 101/« 0.101 »).

## v0.100 — Recherches : Journal en trois vues, recherche avancée, statistiques, naissance approximative visible

- **Naissance approximative (correctif)** : la date « vers aaaa » calculée d'après un âge était bien enregistrée mais invisible. Elle s'affiche maintenant **à la ligne Date de l'encadré N** (« vers 1879 (calculée) », en italique orange), la ligne d'origine « calculée d'après tel acte de telle personne » reste dans la zone N, et elle est utilisée pour l'âge « (~34 ans) » affiché dans la chronologie, pour le tri par ancienneté et pour les chronologies. Elle ne remplace jamais une date exacte.
- **Journal à trois chips** : **Synthèse / Recherches / Statistiques**, toujours visibles en haut. L'onglet « Stat. » disparaît de la barre inférieure (cinq onglets).
- **Synthèse** : tout le journal sauf les recherches (alertes, anniversaires, diagnostic, cohérence, anomalies), mêmes cadres et couleurs, plus un cadre **« Recherches en cours : N »** = nombre de **trous généalogiques** (somme des renseignements manquants des indicateurs n/6, n/4, n/2 de toute la base : date et lieu de N, M, D). Toucher le cadre ouvre les recherches.
- **Recherches** : toutes les recherches dans leur format actuel + **Recherche avancée (12.7)** : texte (nom, prénom, métier, lieu), lieu, **période** (année de/à), **statut de vérification** (certifiée / non), **acte manquant** (N, B, M, D, S, au moins un). Résultats **condensés** : une ligne par personne avec compteur n/6 et petit triangle à droite ; le toucher déplie un bloc (N, M, D, actes à compléter, statut, bouton « Ouvrir la fiche »).
- **Statistiques** : deux chips, **Base** et **Géographie** (l'écran existant). Base : « À compléter » (renseignements manquants, complétude), l'arbre en chiffres (individus, familles, ancêtres, descendants, générations, communes, patronymes, métiers), démographie (durée de vie moyenne, âge moyen au mariage, enfants par parent, période couverte, ancêtre le plus ancien, lieu le plus fréquent, patronymes et métiers les plus portés) et **qualité de la documentation** avec barres (dates de naissance documentées, lieux de naissance complets, décès documentés hors vivants présumés, mariages datés, **mariages avec une source**, personnes sourcées).
- Nouveau code : `Statistiques.kt` (fonctions pures), `EcranStatistiques.kt`, `RechercheAvancee.kt`. 127 tests unitaires JVM (nouveaux : `StatistiquesTest.kt`).
- **À suivre** : refonte du mode de saisie ; retrait du bouton ➕ sur tous les onglets, qui deviendra le 6e onglet « Saisie » (Personnes / Journal / Arbre / Outils / Sources / Saisie).
- Bumps v0.100 (gradle 100/« 0.100 »).

## v0.99 — Premier bilan : logique d'acte extraite et testée, index des personnes, saisie rapide, journal en 2 vues

- **Logique d'acte extraite (refactoring)** : nouveau fichier `LogiqueActe.kt` regroupant les fonctions pures de l'enregistrement d'un acte (`cleNom`, `clePrenomsNom`, `matchPersonneActe` — l'anti-doublon v0.77 —, `majChamp98`, `renseignerChampsActe`, `lierParentActe`). `enregistrerActe` dans MainActivity délègue désormais à ces fonctions ; le découpage complet par onglets continuera plus tard.
- **20 nouveaux tests JVM** (`TestsLogiqueActe.kt`) sur cette logique : clés de comparaison, anti-doublons, fill-if-blank / edition-efface, naissance calculée « vers aaaa », liaison parent avec cohérence. Le total passe de 90 à **110 tests unitaires**.
- **Correctif de cohérence** : `lierParentActe` refuse désormais l'incohérence parentale dans les DEUX sens (le lien enfant → parent n'est plus posé quand l'âge l'interdit, pas seulement l'entrée dans la liste enfants).
- **Index des personnes (performances)** : `personneParId` n'est plus une recherche linéaire (~120 appels dans le code) — nouvel `IndexPersonnes` (Map id → personne), invalidé à chaque mutation de la base (ajouts, suppressions, renumérotation).
- **Détection de doublons dé-O(n²)** : `doublonsPotentiels` groupe par clé de nom au lieu de comparer toutes les paires.
- **Test de charge** : base synthétique de 10 000 personnes — chaque personne est retrouvée par l'index, la détection de doublons reste mesurée en moins de 5 s (les vrais doublons restent détectés).
- **Saisie rapide (SaisieActe)** : bascule « Rapide » / « Compléter » — en Rapide, seuls les champs essentiels (type, commune/département, date/heure, personne concernée, conjoint, sources) ; les champs v0.98, mentions marginales, témoins/parrain-marraine et officier passent en « Compléter ».
- **Journal en 2 vues** : bascule « À faire » / « À vérifier » — les recherches prioritaires d'un côté, le diagnostic (« À corriger », anomalies, anomalies ignorées) de l'autre. La vue « Historique » suivra.
- **README réécrit, court et visuel** : liste à puces des fonctions principales, paragraphes de version condensés (les détails restent dans ce CHANGELOG), nombre de tests exact (118).
- **Mention marginale de mariage nominative** (acte de naissance, mode « Compléter ») : on précise le **nom et les prénoms** du conjoint ; la fiche existante est réutilisée (anti-doublon) ou créée, liée comme conjoint, et sa date/lieu de mariage sont complétés d'après la mention. La fiche rappelle « — avec Prénom Nom ».
- **Naissance approximative automatique, partout où un âge est saisi** : père, mère, témoins (N/B), et désormais la **personne concernée** (mariage, décès, sépulture) et la **mariée** (champ « Âge à l'acte »). La fiche reçoit « vers aaaa » avec, dans la zone N, la ligne « N. calculé : vers 1879 (calculée d'après l'acte de décès de Paul Durand) ». Jamais d'écriture si la date exacte existe (une ancienne date calculée devient alors obsolète et disparaît).
- **Contrôle de cohérence immédiat** : sous le champ Âge dès la saisie (écart de plus de 2 ans avec la date exacte de la fiche) et à l'enregistrement : deuxième âge contredisant une date déjà calculée, naissance calculée après le décès, mariage à moins de 12 ans. Le message d'incohérence est distinct (il n'est plus mêlé au message « SANS le lien de parenté »).
- **Correctif** : la ligne « N. calculé » n'est plus affichée quand la date de naissance exacte est connue.
- Tests : 118 tests unitaires JVM.
- Bumps v0.99 (gradle 99/« 0.99 »).

## v0.98 — GEDCOM sans perte, champs B/M/D/S, six corrections

- **GEDCOM sans perte (round-trip complet)** : tous les champs propres à GénéaPoche, actuels et à venir, sont écrits en balises privées `_GP*` (à la manière de `_GPVERIF`) et relus à l'import — un export puis un réimport ne perd plus rien : situation, domicile, naissance calculée + source, mentions marginales, coches « Enregistré », états de vérification (vert/rouge), témoins et signataires (avec remappage des identifiants), blocs ouverts, conjoint en vie/décédé. Toute future évolution de champ sera annoncée avec son traitement GEDCOM (conservé ou signalé comme à risque de perte).
- **NOTE de synthèse Heredis** : l'export ajoute sur chaque fiche une note « GénéaPoche - … » regroupant les renseignements transversaux (situation, domicile, naissance calculée), visibles dans Heredis.
- **Acte de naissance enrichi** : date et heure de la DÉCLARATION (distinctes de la naissance).
- **Acte de baptême** : légitime / naturel (chips), la ligne âge/situation/domicile des témoins s'applique aussi au parrain et à la marraine.
- **Acte de mariage** : contrat de mariage (nom de l'office) et dispenses.
- **Acte de décès** : date et heure de la DÉCLARATION, déclarant (nom, profession, domicile).
- **Acte de sépulture** : date de la cérémonie (distincte de l'inhumation), cimetière, concession, ministre du culte.
- **Fiches** : les nouveaux champs s'affichent dans les cartes d'événement (N, B, M, D, S) et sont pré-remplis à la saisie ; situation et domicile visibles dans la carte d'identité.
- **Source mémorisée à la ré-édition** : rouvrir un acte recharge la source, le n° d'acte, la vue et la fiabilité depuis la citation existante (plus de champs perdus).
- **Âge des parents mémorisé** : l'âge à l'acte du père et de la mère est recalculé depuis leur fiche au pré-remplissage.
- **« vers aaaa » généralisé** : l'âge donné par un acte (naissance, baptême, mariage, décès, sépulture, témoins) calcule « vers aaaa » sur toute fiche sans date de naissance (jamais écrasé si déjà renseigné).
- **Coche « Enregistré » vs journal** : cocher « Enregistré » retire bien la recherche de l'acte du journal, même sans date.
- **Zoom de l'arbre réparé** : retour au geste multi-touch dédié (transformable), compatible avec le défilement vertical.
- **Saisie assistée des communes** : tous les champs Domicile (parents, témoins, déclarant) proposent désormais les suggestions de communes (le bug « Douai » introuvable est corrigé).
- 14 nouveaux champs persistés, inclus dans le stockage chiffré, les sauvegardes .gpbak et le round-trip GEDCOM ; nouveau test unitaire de round-trip des balises _GP*.
- Bumps v0.98 (gradle 98/« 0.98 », export GEDCOM « 2 VERS 0.98 », badge de saisie « v0.98 », écran d'application).

## v0.97 — GénéaPoche 12 : arbre paisible, acte de naissance enrichi

- **Arbre : toucher une carte la centre seulement** — plus de bascule automatique vers la fiche ; la fiche s'ouvre en basculant vers l'onglet Personnes (la personne touchée y est ouverte) ou par **appui long** sur la carte, comme avant.
- **Étiquettes d'arbre : les lignes N. et D. redeviennent visibles** — le lineHeight par défaut (16 sp) rognait les deux dernières lignes de la carte de 64 dp ; corrigé (interligne adapté).
- **Acte de naissance enrichi** :
  - **Père, mère et témoins** : âge, situation et domicile ajoutés à la saisie et reportés sur les fiches.
  - **Mentions marginales Mariage et Décès** (actes récents) : date et lieu saisies, complétées automatiquement sur les fiches si les blocs correspondants sont vides.
- **Dates de naissance calculées** : quand l'acte donne un âge (1 à 120 ans) sans date de naissance connue, la fiche du père, de la mère ou du témoin reçoit « vers aaaa » (ex. « vers 1879 »), avec la mention **« N. calculé »** et la source (« d'après l'acte de naissance de … »). Effacé si une vraie date est saisie ensuite.
- **Fiches** : « né(e) vers 1879 (calculé) » dans le bloc Naissance ; mentions marginales affichées ; les baptêmes où la personne est **témoin** apparaissent dans la frise (« Témoin (naissance) », distinct de « Parrain ou marraine ») ; la saisie d'acte pré-remplit les nouveaux champs.
- 9 nouveaux champs persistés (situation, domicile, naissance calculée + source, mentions marginales) inclus dans le stockage chiffré, les sauvegardes .gpbak et l'export/import GEDCOM.
- Bumps v0.97 (gradle 97/« 0.97 », export GEDCOM « 2 VERS 0.97 », badge de saisie « v0.97 », écran d'application).

## v0.96 — GénéaPoche 12 : arbre refondu, saisie scindée maîtrisée

- **Statistiques raccourci en « Stat. »** dans la barre d'onglets.
- **Étiquettes d'arbre refondues** : le symbole Homme/Femme disparaît au profit du **n° de numérotation** (Sosa ou d'Aboville) en tête de carte, puis Nom (1re ligne), Prénoms (2e ligne), « N. date » (3e ligne), « D. date » (4e ligne, règle des 100 ans).
- **Troncature du nom et des prénoms** sur une ligne (…) ; police réduite à 8 sp, lisible sur téléphone.
- **Zoom et déplacement adaptés** : déplacer, pincer, zoomer — le texte s'adapte à la taille de l'étiquette.
- **Synchronisation arbre ↔ fiche** : toucher une carte la centre ET ouvre sa fiche dans l'onglet Personnes.
- **Écran scindé de saisie maîtrisé** : l'image reste bornée à la demi-zone haute (plus de débordement plein écran au zoom) ; le **bandeau du haut se masque dès qu'une image est choisie** pour agrandir la visualisation.
- **L'image ne vit que pendant la saisie** : elle est effacée dès que l'on change d'écran ou d'onglet (elle ne « fuyait » plus sur les autres écrans).
- **Pivoter** l'image par pas de 90° et **régler lumière et contraste** (curseurs) pour les registres peu lisibles ; réglages réinitialisés à chaque nouvelle image.
- Bumps v0.96 (gradle 96/« 0.96 », export GEDCOM « 2 VERS 0.96 », badge de saisie, écran d'application).

## v0.95 — GénéaPoche 12 : réorganisation (2) — saisie scindée

- **Tri « Sosa » par défaut** dans la liste Personnes : les puces Sosa et Aboville sont inversées (Sosa d'abord) et le tri à l'ouverture est Sosa.
- **L'onglet « Ligne de vie » disparaît de la barre** : arbre et ligne de vie sont réunis dans l'onglet « Arbre », avec un menu en haut (puces Arbre / Ligne de vie) comme le menu de la liste Personnes.
- **Ligne de vie : toucher une ligne recentre** la ligne de vie sur cette personne (plus de renvoi vers la fiche) ; la personne choisie est synchronisée partout (arbre, ligne de vie, statistiques).
- **Arbre : cadres uniformes** (hauteur fixe, même si des informations manquent), police réduite, tout sur une ligne avec troncature « … » ; intitulés Centre / Conjoint(e) / Enfant / Père / Mère / AGP / GP supprimés.
- **La Boîte à outils devient un onglet** (3e position) : elle quitte le bouton +.
- **Géographie devient « Statistiques »**, dernier onglet (6e).
- **Le bouton + ouvre un écran scindé** : en haut, l'image de l'acte à transcrire (choix dans la galerie, zoom 1-5×, déplacement au doigt — elle reste affichée pendant la saisie) ; en bas, la saisie (menu d'actes N/B/M/S/D/Événement/Enfant, « Personne complète », « Source »), champs compactés.
- **Carnet de sources compacté** : plus de fenêtre plein écran, affichage comme les autres onglets (barre de navigation toujours visible), champs et espacements réduits.
- Barre d'onglets : Personnes · Journal · Arbre · Outils · Sources · Statistiques.
- Bumps v0.95 (gradle 95/« 0.95 », export GEDCOM « 2 VERS 0.95 », badge de saisie, écran d'application).
## v0.94 — GénéaPoche 12 : réorganisation (post v0.93)

- **Tri « Sosa » dans la liste Personnes** : nouvelle puce à côté d'A-Z, d'Aboville et Branches — seuls les ancêtres de la ligne directe (n° Sosa renseigné et non nul), numéros croissants, même présentation que le tri d'Aboville.
- **L'onglet « Saisie » disparaît de la barre** : la saisie par acte (menu à 7 entrées N/B/M/S/D/Événement/Enfant, puis formulaire pré-rempli) s'ouvre désormais en plein écran depuis le bouton **+** ; le bouton retour du système ferme aussi la saisie.
- **Le bouton + ouvre un menu** : Nouvelle personne / Nouvel acte / Nouvelle source (ouvre le carnet) / Boîte à outils.
- **Boîte à outils déplacée** : elle quitte le menu des paramétrages et s'ouvre depuis le bouton +.
- **Nouvel onglet « Sources »** (dernier, après Géographie) : le Carnet de sources quitte les paramétrages pour son propre onglet, avec sa propre icône (livre).
- **Arbre : étiquettes de parenté homogènes** sur toutes les cartes du mini-arbre (AGP, GP, Père, Mère, Centre, Conjoint(e), Enfant) — elles étaient vides jusqu'ici ; « Inconnu » harmonisé en petit corps.
- Barre d'onglets : Personnes · Journal · Arbre · Ligne de vie · Géographie · Sources.
- Bumps v0.94 (gradle 94/« 0.94 », export GEDCOM « 2 VERS 0.94 », badge de saisie, écran d'application).
## v0.93 — Répartition géographique (12.5) : onglet Géographie, damier des départements, voyage de la lignée

- **Nouvel onglet « Géographie »** (6e onglet) : un damier des 98 départements (métropole, Corse 2A/2B, DOM 971-976), chaque case colorée selon le nombre d'ancêtres qui y ont vécu — du beige clair (aucun) au rouge foncé (le plus peuplé). Le nom du département et son effectif s'affichent au toucher.
- **Clic sur un département** : liste des personnes concernées (identifiant unique, cliquable vers la fiche), avec le lieu et l'événement qui les y rattache ; naissance comptée en premier.
- **Top 3 communes** de la lignée, en pastilles vertes cliquables vers les fiches.
- **« Voyage de la lignée »** : pour la personne ouverte, la succession chronologique de ses lieux (naissance, baptême, mariages, décès, sépulture, événements libres) — chaque changement de lieu est marqué d'une flèche rouge : les migrations se lisent d'un coup d'œil, génération après génération.
- **Aucune carte, aucun réseau** : tout est calculé localement depuis les lieux normalisés (code INSEE prioritaire, repli sur l'ancien format « Roubaix, 59, Nord » et sur le département stocké).
- **Correctif Corse (v0.88 → v0.92)** : les codes INSEE 2A/2B (ex « 2A004 ») étaient corrompus en minuscules (« 2a004 ») par la normalisation des communes — un ancêtre corse perdait son département. Les codes sont réparés et la lecture tolère les anciennes bases : la correction se fait toute seule à la prochaine ouverture.
- 5 nouveaux tests unitaires (répartition, repli ancien format, communes, ordre chronologique du voyage, noms des départements).
- Bumps v0.93 (gradle 93/« 0.93 », export GEDCOM « 2 VERS 0.93 », badge de saisie, écran d'application).

## v0.92 — Carnet de sources (Source réutilisable / Citation), compatible GEDCOM et Heredis

- **Fiche Source** réutilisable : titre, type (naissance, baptême, mariage, décès, sépulture, recensement, notarié, militaire, autre), commune, période, dépôt, cote, lien Internet **facultatif**, transcription, notes, niveau de fiabilité (0-3, échelle QUAY). Une source se décrit une fois.
- **Citation** : relie une source à une personne et à ce qu'elle documente (identité, naissance, baptême, mariage, décès, sépulture ou événement libre), avec n° d'acte, **vue n° sur le total de vues**, autre précision (f°, page), extrait, notes et fiabilité propre. Une source peut être citée par plusieurs personnes et plusieurs événements.
- **Écran « Carnet de sources »** (paramétrages) : recherche, création, fiche détaillée, liste des « personnes concernées » avec accès aux fiches, suppression avec avertissement du nombre de citations. **Bloc « Sources »** sur chaque fiche. **Formulaire d'acte** : choix de la source, n° d'acte, vue n° sur total ; la citation est créée (et mise à jour) à l'enregistrement, aussi pour la mariée sur un mariage.
- **GEDCOM 5.5.1 / Heredis** : enregistrements `SOUR` (TITL, REPO/CALN, DATA/EVEN/DATE/PLAC, TEXT, NOTE) et `REPO` ; citations `SOUR @Sn@` avec PAGE, QUAY, DATA/TEXT, NOTE sous INDI, NAME/BIRT/BAPM/DEAT/BURI/OCCU, événements libres et MARR. Champs propres à GénéaPoche en balises `_GP…` (ignorées par les autres logiciels, aller-retour sans perte pour GénéaPoche). Le lien Internet est écrit en ligne `URL : …` de la NOTE. L'import lit aussi les sources écrites par Heredis (NOTE par pointeur, REPO, SOUR en ligne, SOUR sous FAM).
- **Correctif** : à l'import GEDCOM, les notes sur plusieurs lignes (CONT/CONC) étaient perdues faute de l'option « le point couvre les retours à la ligne » dans l'expression de lecture.
- Sources et citations incluses dans le stockage chiffré, les sauvegardes `.gpbak`, la sauvegarde automatique, l'annulation d'une suppression de personne et la fusion de doublons (les citations suivent la fiche conservée).
- **Limite connue** : l'import GEDCOM en mode « fusion » n'apporte pas encore les sources.
- Bumps v0.92 (gradle 92/« 0.92 », export GEDCOM « 2 VERS 0.92 », badge de saisie, écran d'application). 14 nouveaux tests unitaires.

## v0.91 — Champ département supprimé

- **Plus de champ Département** : supprimé de la fiche, du conjoint, du bloc-événement, de l'événement libre et de la saisie d'acte. Le département reste **stocké** et est désormais **déduit automatiquement du code INSEE** (17010 → 17, 2A004 → 2A) à chaque enregistrement — l'information reste disponible pour de futures statistiques par département.
- **Saisie tolérante** : « Saint Denis » (avec espace) trouve désormais « Saint-Denis » — les clés de recherche ignorent tirets, espaces et ponctuation. Jusqu'à 8 suggestions, triées par pertinence (correspondance exacte d'abord).
- **Enregistrement débloqué** : un acte à date hors format (ex « 27/10/90 ») peut de nouveau être enregistré — les boutons Enregistrer n'exigent plus une date valide, seule l'heure reste contrôlée. Les corrections d'actes ne sont plus perdues.
- **Journal « À corriger »** : la proposition de lieu corrigée s'affiche en vert avant le clic ; plus de suggestion « Compléter le département ».

## v0.90 – Communes 2 : lieu-dit à la virgule, « France » retiré du stockage, code INSEE caché, journal « À corriger »

- **Lieu-dit à la virgule** : le lieu-dit ou la paroisse se sépare désormais de la commune par une simple virgule — « Le Moulin, arv » suggère Arvert et insère « Le Moulin, Arvert, 17010, Charente-Maritime » (les crochets et le tiret long restent acceptés).
- **« France » n'est plus stocké dans les lieux** : le pays est ajouté UNIQUEMENT à l'écriture du GEDCOM (« Arvert, 17010, Charente-Maritime, France ») — fini le « France » en double après un aller-retour export/import. Les anciens lieux contenant « France » sont nettoyés automatiquement à l'enregistrement.
- **Import GEDCOM** : un PLAC « Commune, code INSEE, département, France » est converti au format interne sans France, avec le département déduit du code INSEE ; le lieu-dit devant la commune est conservé.
- **Code INSEE caché partout** : fiche, chronologie, cartes d'événements, description d'acte, journal — « Arvert, 17010, Charente-Maritime » s'affiche « Arvert, Charente-Maritime ». En saisie aussi, une transformation visuelle masque le segment code sans jamais modifier la valeur stockée (il reste en base pour l'export GEDCOM).
