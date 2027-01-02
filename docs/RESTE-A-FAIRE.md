# Reste à faire — état au 30 décembre 2026 (v0.255 : fusion GEDCOM abandonnée, import sur base vide)

*Récapitulatif honnête : ce qui est fait, ce qui reste, ce qui n'est pas vérifié. Mis à jour à chaque version. Révision complète du 10 décembre 2026 (code, CHANGELOG, documents, dépôt comparés un à un).*

## État en une phrase

**La v0.227 est installée, validée et stabilisée par le propriétaire (28 décembre 2026) ; les versions v0.181 à v0.227 sont en service.** La v0.228 (nettoyage) est installée et validée par le propriétaire ; la v0.229 (premier lancement, menu en rubriques) est la version courante. Restent, côté fonctions : les boucles Heredis (calendrier julien, format des communes), qui exigent un fichier Heredis réel, puis les outils de la Boîte à outils. Tout nouveau chantier part de la dernière version ; la v0.227 est la version de repli. 780 tests JVM (105 fichiers), CI verte, aucune permission INTERNET (seule permission : `USE_BIOMETRIC`).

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
| 18 décembre | **v0.199 et v0.200** (registre des recherches négatives, tableau de bord) : testées et approuvées |
| 21 décembre | **v0.208** (correctif de démarrage) : testée, approuvée et **stabilisée** |
| 27 décembre | **v0.222 et v0.223** : « Vitesse récupérée » (calculs, « 5 du jour » Geneanet) |
| 28 décembre | **v0.224** (comparateur GEDCOM avant import) : « premier test vraiment concluant » ; **v0.225** (nettoyage) : validée, base déjà propre (un seul double espace corrigé) ; **v0.227** (esthétique) : validée et **stabilisée** |

Tout le reste (performances, gels de la v0.160 à la v0.174) reste **vérifié par la CI et l'émulateur seulement**, pas mesuré sur le téléphone (voir 5).

## 1 bis. Idées à venir (liste du propriétaire)

- ~~« En même temps »~~ : fait en v0.212 (Outils > En même temps, période et schéma relié).
- **Liste priorisée (v0.255)** — 1 = le plus urgent :
  00. **LECTEUR GEDCOM : défauts relevés par l'audit de la v0.253 (`docs/AUDIT-GEDCOM-DEFAUTS-V0253.md`)** — à corriger un par un, avec un test chacun, sans réécriture globale : P-01 (XREF FAM répété), P-02 et P-03 (FAMC, familles multiples), PS-01 (XREF SOUR répété), puis P-04, P-08, PS-04, PS-05, P-09, puis P-05 à P-07, P-10, PS-02, PS-03. La fusion (IB-01, IB-02, FS-01 à FS-03) reste abandonnée ; son code est conservé.
  0. **REFONTE « PREUVES » (priorité absolue, validée par le propriétaire le 31 décembre 2026) — LIVRÉE de la v0.247 à la v0.252 ; il ne reste que l'alignement des totaux des Tâches (un exemple de désaccord est nécessaire)** : les 6 indicateurs = dates et lieux de Naissance, Mariage, Décès ; tout doit être confirmé (saisi, déduit ou recopié de Geneanet = À prouver tant qu'aucun acte ou source n'est cité). Un seul moteur (`Provenance.kt`) pour tous les écrans. Livraison, une version chacune : (a) ~~bilan unique des 6 indicateurs dans la Synthèse~~ fait en v0.247 ; (b) ~~nouveau classement des « 5 du jour »~~ fait en v0.248 (1. confirmer les 6 indicateurs des Sosa, 2. conjoints, enfants et parents des Sosa, 3. accessoires : baptême, sépulture, militaire, recensements ; aucun collatéral ni leurs parents/enfants) ; (c) ~~menus À confirmer, À trouver, Preuves et bilan sur Manques~~ faits en v0.249 ; reste : statut et priorité des recherches selon le nouveau classement, menu Accessoires, totaux alignés sur Tâches ; (d) ~~recensement : source saisie = résultat~~ fait en v0.250 ; (e) ~~citation d'une source visible dans la chronologie~~ fait en v0.251, avec âge, profession, situation familiale et adresse si renseignés. Conserver et enrichir les observations Geneanet et déductions, avec leur provenance.
  0 bis. Livrés le 31 décembre 2026 : ~~noms d'export~~ (v0.244), ~~R8 sans optimisation~~ (v0.244, corrige les plantages à l'ouverture), ~~listes de personnes réduites dans la saisie d'acte~~ (v0.245), ~~sauvegarde automatique~~ (v0.246, validée par le propriétaire).
  1. ~~Lenteur des calculs (v0.222 et v0.223)~~ : réglée, confirmée par le propriétaire (27 décembre 2026).
  2. ~~Comparateur GEDCOM avant import~~ : fait en v0.224 (résumé et détail dans la confirmation d'import).
  3. ~~Opération nettoyage~~ : fait en v0.225 (aperçu, correction des espaces ; doublons, dates, communes et fiches isolées signalés à la main). Suite possible : correction guidée des variantes de communes.
  3 bis. **À proposer au propriétaire** : générer lui-même, sur son ordinateur, sa propre clé de signature privée et recréer les quatre secrets GitHub (la clé de la v0.234 a été produite dans une conversation ; acceptable pour un usage personnel, à refaire avant toute diffusion à des tiers : une désinstallation de plus).
  4. **Boucle Heredis avec calendrier julien** (cas réel jamais essayé ; il faut un fichier Heredis réel).
  5. **Vérifier le format de lieu Heredis** (v0.218 : code INSEE dans la colonne « Code postal », non vérifié sur un vrai Heredis).
  6. ~~Implexe et consanguinité~~ : fait en v0.226 (écran Complétude de l'arbre).
  7. ~~Révision de l'esthétique~~ : marges, icônes et couleurs d'avertissement faites en v0.227 (reste possible : couleurs métier par type d'acte, à regrouper).
  8. Étape Skill puis Assistant IA.
  9. Outils supplémentaires de la Boîte à outils : archives, paléographie, anciens métiers, militaires, histoire locale, cartographie, conversion d'anciennes unités, aide aux abréviations d'actes, aide aux termes anciens, calcul de distances historiques, outils pour les actes notariaux.

## 2. À faire par vous (personne d'autre ne peut le faire)

- Installer chaque nouvelle version après une sauvegarde `.gpbak` et signaler tout gel avec le rapport automatique (« Dernier incident »).
- **Fournir un fichier Heredis réel** (même petit, avec quelques dates anciennes, dont une date julienne si possible) : il débloque la boucle Heredis du calendrier julien et la vérification du format des lieux de la v0.218 (code INSEE en colonne « Code postal », non vérifié).
- Poursuivre les actes républicains au fil des saisies (an II à an XIII) et **essayer un cas julien réel** (jamais essayé).
- Noter les irritants rencontrés à l'usage (menus mal placés, textes inutiles, erreurs de synchronisation) : ils alimentent la v0.229 (voir `docs/AUDIT-2026-12-28.md`).
- Supprimer les branches inutiles (commande dans `docs/AUDIT-2026-12-28.md`) : la session n'en a pas le droit.

## 3. Chantiers suspendus ou ouverts — point complet

1. **Anciens noms et fusions de communes** : en partie fait (v0.206 : Outils > Communes, saisie manuelle avec source obligatoire, « Étranger » ; seules cinq communes de référence sont préchargées : les fusions du 1er janvier 2017 vers Annecy) ; la saisie assistée ne reconnaît pas encore tous les anciens noms (la base `assets/communes/` est le COG actuel).
2. **Refonte de la saisie par personne** (repoussée depuis la v0.15) : décider si l'écran scindé de la v0.95 la remplace.
3. ~~Import GEDCOM en mode fusion sans les sources~~ : fait en v0.241 (`FusionSources.kt`). À vérifier sur un vrai fichier Heredis ou Geneanet.
4. **Accessibilité (abandonnée, décision du propriétaire du 30 décembre 2026)** : environ 30 icônes décoratives ont un `contentDescription` nul (liste établie en v0.99) ; à compléter si des lecteurs d'écran doivent servir.
5. **« Dernier incident »** : la cause du gel d'origine (v0.147–0.148) n'a jamais été confirmée sur le téléphone ; regarder ce bloc à chaque mise à jour.
6. **Grosses bases (5 000 personnes)** : enregistrement incrémental écarté (décision du propriétaire) ; Personnes, Statistiques et Arbre peuvent encore recalculer à chaque affichage, à vérifier écran par écran si une base de cette taille revient. La base réelle (146 personnes) n'est pas concernée.
7. **Dépendances** : v0.183 (AGP 9.5.3, Kotlin et compilateur Compose 2.5.0, BOM Compose 2026.12.00 depuis la v0.231, `core-ktx` 1.20.0, compileSdk 37.1), Gradle 9.9.4. **Aucune PR Dependabot ouverte au 30 décembre 2026** (les six ont été traitées : #235, #254 et #269 par la v0.231 ; #234, #252 et #253 fusionnées par le propriétaire). Les fichiers `gradle-wrapper.properties` et `.github/workflows/*` sont modifiés par le propriétaire.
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

- **Branches** : 145 branches au 28 décembre 2026 (`release-0.171` à `release-0.228`, `v0199` à `v0228`, `retours-*`, `banc-*`, `docs-*`, `dependabot/*`…). Les tags et les releases conservent tout : **seules `main` et les branches `dependabot/*` ouvertes méritent d'être gardées**. Commande et liste dans `docs/AUDIT-2026-12-28.md` ; la suppression se fait par le propriétaire (la session n'en a pas le droit).
- **Tags et releases** : intacts (un tag et deux APK par version ; dernière release publiée : v0.227).
- **Règle de publication** : pousser `release-0.NNN` seulement après la fusion de la PR ; deux APK attendus (release ≈ 2,7 Mo, debug ≈ 16 Mo).
- **Documents** : `CoherenceDocumentationTest` et `DocumentationTestsTest` font échouer la CI si les versions, nombres de fichiers, de tests ou de lignes écrits dans les documents ne sont plus exacts.

## 8. Avant d'installer une nouvelle version

Faire une sauvegarde `.gpbak` (avec phrase secrète) puis installer l'APK release.
