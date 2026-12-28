# Reste à faire — état au 28 décembre 2026 (v0.227 : esthétique, marges, icônes, couleurs)

*Récapitulatif honnête : ce qui est fait, ce qui reste, ce qui n'est pas vérifié. Mis à jour à chaque version. Révision complète du 10 décembre 2026 (code, CHANGELOG, documents, dépôt comparés un à un).*

## État en une phrase

**Versions stabilisées : v0.181 (Journal harmonisé), v0.182 (changement de PIN sans gel) et v0.183 (dépendances à jour), confirmées sur le téléphone (10 et 11 décembre 2026). Les v0.184 à v0.186 sont à essayer (v0.184 : mot recopié après « Entrée » confirmé corrigé ; v0.185 : bases > 1 000 personnes confirmées), puis les v0.190 à v0.198 (blocs Geneanet et Observations, PDF hors réseau, alerte d’erreur, états « Sans alliance » / « Sans postérité » fiabilisés), puis les v0.199 et v0.200 (registre des recherches négatives, tableau de bord des recherches), **testées et approuvées sur le téléphone (18 décembre 2026)**, puis les v0.201 à v0.207 (les retouches du système de recherche annoncées le 18 décembre : tableau de synthèse et 5 du jour refondues, Notes passées dans Sources, Outils > Archives, communes anciennes et « Étranger », onglet Manques, « changer de branche »), **à essayer sur le téléphone** ; la v0.208 (correctif de diagnostic de l’arrêt au démarrage de la v0.207 : suivi d’activité suspendu, trace affichée au lancement suivant), **testée, approuvée et stabilisée (21 décembre 2026)**. puis les v0.209 et v0.210 (menu Journal « En cours » et statut « Suspendue », fiche « Recherches » avec provenance prouvé / à prouver / manquant et identifiant unique), puis les v0.211 à v0.227 (cercle des Sosa 1 à 15, Outils > « En même temps », 5 du jour garantis, menus à icônes, lieux Heredis, uniformité visuelle et mode sombre, calculs beaucoup plus rapides, comparateur GEDCOM avant import, « Nettoyer la base », implexe et consanguinité, marges et icônes uniformes), **à essayer sur le téléphone**. En cours : aucune nouvelle version annoncée.** Tout nouveau chantier part de la v0.182 ; la v0.181 est la version de repli. 718 tests JVM (96 fichiers), CI verte, aucune permission INTERNET (seule permission : `USE_BIOMETRIC`).

## 1. Confirmé sur le téléphone (Samsung SM-A325F)

| Date | Quoi |
|---|---|
| 2 décembre | remariage (v0.168–0.169) : « cela fonctionne » |
| 9 décembre | bouton **Annuler** : fonctionne (le banc émulateur ne sait pas le voir : limite du banc seulement) |
| 10 décembre | saisie rapide (v0.178) et mariage rapide avec conjoint (v0.180) |
| 10 décembre | premier aller-retour de dates **républicaines** avec Heredis |
| 10 décembre | **Journal harmonisé (v0.181)** : « Recherches harmonisées, OK » ; version stabilisée |
| 10 décembre | **changement de PIN sans gel (v0.182)** : « La correction du code PIN fonctionne » |
| 11 décembre | **v0.183 (dépendances à jour)** : stabilisée |
| 21 décembre | **v0.208** (correctif de démarrage) : testée, approuvée et **stabilisée** |
| 18 décembre | **v0.199 et v0.200** (registre des recherches négatives, tableau de bord) : testées et approuvées |

Tout le reste (performances, gels de la v0.160 à la v0.174) reste **vérifié par la CI et l'émulateur seulement**, pas mesuré sur le téléphone (voir 5).

## 1 bis. Idées à venir (liste du propriétaire)

- ~~« En même temps »~~ : fait en v0.212 (Outils > En même temps, période et schéma relié).
- **Liste priorisée (v0.227)** — 1 = le plus urgent :
  1. **Vérifier sur le téléphone que la lenteur est réglée (v0.222 et v0.223)** : ouvrir la Synthèse, « 5 du jour » et « Autres », la liste Personnes, un export GEDCOM. Si un écran reste lent, indiquer lequel et l'action.
  2. ~~Comparateur GEDCOM avant import~~ : fait en v0.224 (résumé et détail dans la confirmation d'import).
  3. ~~Opération nettoyage~~ : fait en v0.225 (aperçu, correction des espaces ; doublons, dates, communes et fiches isolées signalés à la main). Suite possible : correction guidée des variantes de communes.
  4. **Boucle Heredis avec calendrier julien** (cas réel jamais essayé ; il faut un fichier Heredis réel).
  5. **Vérifier le format de lieu Heredis** (v0.218 : code INSEE dans la colonne « Code postal », non vérifié sur un vrai Heredis).
  6. ~~Implexe et consanguinité~~ : fait en v0.226 (écran Complétude de l'arbre).
  7. ~~Révision de l'esthétique~~ : marges, icônes et couleurs d'avertissement faites en v0.227 (reste possible : couleurs métier par type d'acte, à regrouper).
  8. Étape Skill puis Assistant IA.
  9. Outils supplémentaires de la Boîte à outils : archives, paléographie, anciens métiers, militaires, histoire locale, cartographie, conversion d'anciennes unités, aide aux abréviations d'actes, aide aux termes anciens, calcul de distances historiques, outils pour les actes notariaux.

## 2. À faire par vous (personne d'autre ne peut le faire)

- Installer chaque nouvelle version après une sauvegarde `.gpbak` et signaler tout gel avec le rapport automatique (« Dernier incident »).
- **Essayer les v0.201 à v0.225** : installer la v0.208 après une sauvegarde `.gpbak` (elle remplace la v0.207, qui pouvait s’arrêter au démarrage) ; si un arrêt s’est produit, la trace s’affiche au lancement suivant avec « Copier la trace ». Puis parcourir : fiche > onglet **Manques** (v0.207), bloc « Et si vous changiez de branche ? » dans Journal > Synthèse, **Étranger** et anciennes communes + Outils > Communes (v0.206), Outils > **Archives** et Notes dans Sources (v0.205), tableau de synthèse et **5 du jour** refondues (v0.204-0.205). Puis **lister les retouches souhaitées** après usage : aspect (couleurs, pastilles), volume de recherches sur une grande base. **v0.209** : menu Journal > En cours (recherches au statut « En cours », blocs libres, « + Personne existante »), statut **Suspendue**, priorités selon le rang. **v0.210** : fiche > Recherches (cartes de provenance ✔ / ⚠ / ○, identifiant unique avec alerte de doublon, Sosa par génération, 5 du jour complété). **v0.211-0.214** : cercle des Sosa 1 à 15, Outils > « En même temps » (période et population reliée), 5 du jour garantis (1 observation Geneanet + 1 changement de branche + 3 recherches). **v0.215-0.218** : « En même temps » zoomable, menus à tuiles à icônes avec fil d’Ariane, verrouillage qui rend l’écran affiché, export des lieux au format Heredis (code INSEE masqué à l’écran), textes à l’infinitif. **v0.219-0.223** : uniformité visuelle (coins, tailles, gris nommés, couleurs du thème partout, mode sombre suivi du système) et calculs beaucoup plus rapides (export et import GEDCOM environ 5 fois plus vite, « 5 du jour » Geneanet de 60 s à 1,8 s sur 5 000 personnes). **v0.224** : comparateur GEDCOM avant import (nouvelles, complétées, conflits, détail). **v0.225** : « Nettoyer la base… » (aperçu, seules les espaces superflus corrigés après validation ; doublons, dates et communes signalés à examiner à la main).
- Poursuivre les actes républicains au fil des saisies (an II à an XIII) et **essayer un cas julien réel** (jamais essayé).
- **Essayer la v0.197 et la v0.198** : sur une fiche vide de conjoint (ou d’enfant), poser « Sans alliance » (ou « Sans postérité ») : les recherches correspondantes doivent se clôturer aussitôt (y compris dans la recherche groupée des actes non enregistrés). Ajouter ensuite un conjoint ou un enfant : l’état doit être ignoré (pas de ✓) puis effacé à l’enregistrement suivant ; retirer le conjoint fait revenir la recherche. Fusionner un .ged portant ces états : ils doivent être repris sans contredire la base. Puis la v0.196 : exporter un .ged depuis une base portant des blocs Geneanet, réinstaller (ou vider les données), importer ce .ged : les blocs doivent revenir. Les .ged exportés avant la v0.196 n'en contiennent pas (restaurer le .gpbak). Puis la v0.195 : ouvrir une fiche portant un texte Geneanet sur la grosse base (plus de figeage) ; l'alerte rouge s'affichera au prochain figeage ou arrêt brutal. Piste : `signaler(...)` n'est pas encore branchée sur les erreurs d'enregistrement/d'import interceptées. Puis la v0.194 : fiche avec un texte Geneanet dont les frères et sœurs existent déjà dans la base (plus de « absent de la base » à tort). Si un cas persiste, envoyer la ligne Geneanet et la fiche correspondante (prénoms, nom, naissance, parents). Puis la v0.193 : fiche avec un texte Geneanet (naissance/décès/mariage différents ou absents de la fiche), deux blocs Geneanet donnant la même information (une seule ligne), Sources > Nouvelle (cadres). Limite : les doublons ne sont regroupés que si les phrases sont identiques ; le lien tactile ouvre la fiche, pas un bloc précis. Puis la v0.192 : sur une fiche portant un texte Geneanet réel (Parents, Union(s) et enfant(s), Frères et sœurs), regarder les Observations des parents, frères, enfants et celles de la fiche (personnes absentes de la base). Piste non faite : comparer aussi la naissance/décès/mariage de l'en-tête Geneanet avec la fiche. Puis la v0.191 : sur une fiche portant un texte Geneanet recopié (avec ses rubriques Parents / Frères et sœurs / Enfants…), ouvrir les Observations de la fiche et de ses parents/frères ; envoyer 2 ou 3 textes recopiés réels pour ajuster la lecture (le format exact n'a pu être vérifié : pas d'accès au site depuis l'atelier). Puis la v0.190 : recopier dans Geneanet (fiche A) une phrase citant « Prénom NOM » d'une autre fiche B ; ouvrir B > Observations : la phrase apparaît, toucher mène à A. Limite : seules les personnes citées avec prénom ET nom sont repérées (pas « son père », pas les noms abrégés). Puis la v0.189 : fiche (Conjoint(s) et unions fondus : toucher un conjoint ouvre sa fiche, « Modifier » l'union), Geneanet (entrées repliées, appui long sur le nom), de cujus avec recherche, cadres harmonisés (recherches avancées, Sources > Nouvelle), « G-1 – Génération des enfants du de cujus ». Puis la v0.188 : Sosa en pastille et enfants chronologiques dans les arbres, Toutes > Enfants/Conjoints par génération, Sources (Description du registre affichée, types Registre des …), bloc Geneanet (champs compacts, texte conservé). Puis la v0.187 : : carnets conservés après redémarrage (restaurer le `.gpbak` pour récupérer l'ancien), empreinte (cause affichée si absente), bloc Geneanet, arbre descendant, filtre de recherche avancée, conjoints. Puis la v0.186 : : biométrie (proposition après le PIN, puis déverrouillage ; réglage dans « délai de verrouillage »), bloc Geneanet de la fiche, arbre descendant (⇅), sous-menus Sosa/Enfants/Conjoints/Autres, transcription d'une source, étiquettes avec majuscules. **Geneanet : le logo et la police du site n'ont pas été repris** (marque tierce, pas d'accès réseau pour les récupérer) ; si vous le souhaitez, fournir un fichier de logo dont vous avez le droit d'usage.
- **Essayer la v0.185** : Journal > Notes (carnets, étiquettes, liens, « Notes liées » sur une fiche et une recherche, notes de fiche/recherche/Journal au même endroit) ; **l'aspect n'a pas été vu**, retouches probables. Puis la v0.184 : après une sauvegarde `.gpbak` : notes de fiche (Entrée, enregistrement automatique), Journal > Toutes (quatre sous-menus), 5 du jour (statut et priorité immédiats). Si le mot recopié après « Entrée » persiste, le clavier Samsung en est la cause (désactiver le texte prédictif) et il faudra un contournement.

## 3. Chantiers suspendus ou ouverts — point complet

1. **Anciens noms et fusions de communes** (annoncé v0.88, jamais commencé) : la base `assets/communes/` est le COG actuel seul ; reconnaître les anciens noms dans la saisie assistée.
2. **Refonte de la saisie par personne** (repoussée depuis la v0.15) : décider si l'écran scindé de la v0.95 la remplace.
3. **Import GEDCOM en mode fusion : les sources ne sont pas apportées** (limite connue depuis la v0.89, toujours vraie dans le code : `ImportBase.kt` ne traite que les personnes). L'import par remplacement de la base, lui, les conserve.
4. **Accessibilité** : environ 30 icônes décoratives ont un `contentDescription` nul (liste établie en v0.99) ; à compléter si des lecteurs d'écran doivent servir.
5. **« Dernier incident »** : la cause du gel d'origine (v0.147–0.148) n'a jamais été confirmée sur le téléphone ; regarder ce bloc à chaque mise à jour.
6. **Grosses bases (5 000 personnes)** : enregistrement incrémental écarté (décision du propriétaire) ; Personnes, Statistiques et Arbre peuvent encore recalculer à chaque affichage, à vérifier écran par écran si une base de cette taille revient. La base réelle (146 personnes) n'est pas concernée.
7. **Dépendances — v0.183 (mise à jour faite, confirmée sur téléphone le 11 décembre 2026)** : AGP 9.5.3, Kotlin et compilateur Compose 2.5.0, BOM Compose 2026.11.01, compileSdk 37.1 ; CI et banc verts. **Gradle 9.9.3 appliqué le 11 décembre 2026** (workflows modifiés par le propriétaire, PR #208 fusionnée ; CI verte). Plus aucune PR Dependabot de dépendance ouverte ; #210, #185 et #184 fermées (remplacées par la v0.183). Fusionnées le 10 décembre : `uiautomator` 2.4.1 (#209) et `setup-java` 6.3.0 (#174).
8. **Tickets GitHub #75 et #76** : fermés le 10 décembre 2026 (branche `release-0.81` supprimée).
9. **Cinq branches de l'audit du 15 novembre portaient des commits jamais fusionnés** (`refonte-fiche-v33`, `release-0.32`, `release-0.33`, `release-0.81`, `release-0.95`) ; elles ont été supprimées avec les autres le 10 décembre. Les tags `v0.32`, `v0.33`, `v0.81` et `v0.95` existent et conservent très probablement ces commits ; pour `refonte-fiche-v33`, **non vérifié**. Versions très anciennes, sans conséquence pour la v0.182.
10. **Décomposition de `MainActivity.kt`** (voir `docs/ARCHITECTURE.md`) : en pause ; reste `remplacerBase`, la restauration depuis `.bak` et l'enregistrement d'acte. Règle : ne pas y toucher au-delà du nécessaire.

## 4. Banc émulateur — couverture à ajouter (par ordre d'utilité)

Le banc (`docs/BANC-EMULATEUR.md`) existe depuis la v0.173 : téléphone et tablette virtuels, 5 000 personnes, trois parcours (navigation et recherches ; gestes réels dont la suppression d'une personne ; saisies de bout en bout : acte rapide puis annulation, acte de naissance complet, source). Il a révélé de vrais gels (v0.174, v0.181) mais **un émulateur n'est pas votre Samsung**. À ajouter :
1. Formulaire d'acte **complet** (mode « Compléter ») : naissance avec création de fiche, mariage, enfant ajouté. Essais du 8 décembre non aboutis : les champs restent hors de la petite fenêtre du formulaire ; piste : `testTag` sur les champs (changement du code de l'application, **à n'entreprendre qu'avec votre accord**).
2. Import de `Test.ged` par le sélecteur de fichiers.
3. Écrans Personnes, Statistiques et Arbre avec 5 000 personnes.
4. Petit écran, grande police, Android plus ancien (le banc tourne sur x86, pas sur le processeur du A32).
5. Indépendance de l'ordre des parcours.
6. Message « Événement enregistré » et bouton Annuler : limite connue du banc (le message est produit mais jamais vu à l'écran).

## 5. Gels signalés — état

Toutes les mesures de performance (import de `Test.ged` : 5 000 personnes fictives, ≈ 2,5 s ; export ≈ 3,4 s ; mémoire +8 Mo) viennent de la CI (JVM) et de l'émulateur, pas du Samsung. Les corrections de gel sont des **hypothèses tirées des traces** (obfusquées par R8, donc sans noms de fonctions).

| Version | Cause trouvée / corrigée | Vérifié sur téléphone ? |
|---|---|---|
| 0.160–0.162 | expressions régulières recompilées à chaque appel (dates, GEDCOM, départements) | non |
| 0.163 | enregistrement de toute la base sur le fil principal après un import | non |
| 0.164 | expression régulière dans un comparateur de tri | non |
| 0.165 | liste des tâches non paginée | non |
| 0.166–0.167 | Journal recalculé à chaque affichage ; diagnostic en arrière-plan | non |
| 0.169 | pistes parcourues personne par personne (n × n) lors d'un enregistrement | non |
| 0.174 | vérification des liens + journal + enregistrement initial après le PIN hors du fil principal (trouvé par le banc émulateur) | non |
| 0.172 | enregistrement après un toucher (mariage, fiche) hors du fil principal au-delà de 1 000 personnes | non |
| 0.170 | enregistrement complet à chaque déverrouillage (rotation d'écran + PIN) et à la suppression, déplacé hors du fil principal | non |
| 0.181 (mise au point finale) | Journal harmonisé : une recherche par acte non enregistré triplait le nombre de recherches (5 484 → 16 749 sur 5 000 personnes) et figeait l'émulateur téléphone de 8 à 15 s à la suppression d'une personne ; **une seule recherche par personne** depuis | banc vert (téléphone et tablette) ; Journal confirmé sur le téléphone (10/12) |
| 0.182 | changement du code PIN : trois PBKDF2 de 600 000 itérations sur le fil principal (signalé sur le Samsung, v0.180) ; calcul en arrière-plan | **oui, confirmé le 10 décembre 2026** |

Le « petit écran figé » vu après les recherches minutées est **sans objet** : ce menu a disparu en v0.181.

## 6. Décisions et règles

- **Enregistrement incrémental partout : écarté** à votre demande ; rester vigilant au-delà de 1 000 personnes (l'enregistrement complet se fait hors du fil principal depuis la v0.172).
- **Vie privée** : aucune permission INTERNET, aucun code réseau (test `AucuneConnexionTest`).
- **Données historiques** : aucune donnée sans source vérifiée (`docs/SOURCES-HISTOIRE.md`).
- **Texte** : le garde-fou `TextesFrancaisTest` ne connaît que les fautes déjà corrigées ; tout nouveau texte doit être relu à la main (accents sur les majuscules, œ, conjugaison).
- **Documentation** : mise à jour à chaque version (README, CHANGELOG, ARCHITECTURE, ce fichier). Le nombre de tests est **vérifié par un test** (`DocumentationTestsTest`) : la CI devient rouge si le chiffre est faux.
- **Version de Gradle** : fixée à deux endroits (`gradle/wrapper/gradle-wrapper.properties` et `.github/workflows/apk.yml`), à changer ensemble.

## 7. Entretien du dépôt

- **Branches** : les 313 branches numérotées jusqu'à la v0.170 ont été supprimées le 10 décembre 2026 (liste historique : `docs/BRANCHES-A-SUPPRIMER-2026-12-10.md`). Il reste une cinquantaine de branches : `main`, v0.171 à v0.225 (`release-0.NNN`, `retours-v…`, `banc-*`), `dependabot/*` et quelques branches sans numéro. Règle : conserver les branches à partir de la v0.171 ; la suppression se fait par le propriétaire (la session n'en a pas le droit). Les listes du 15 et du 20 novembre ont été supprimées du dépôt.
- **Tags et releases** : intacts (plus de 150 tags ; dernière release v0.225).
- **Règle de publication** : pousser `release-0.NNN` seulement après la fusion de la PR ; deux APK attendus (release ≈ 2,29 Mo, debug ≈ 13,9 Mo).

## 8. Avant d'installer une nouvelle version

Faire une sauvegarde `.gpbak` (avec phrase secrète) puis installer l'APK release.
