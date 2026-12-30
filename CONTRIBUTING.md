# Contribuer à GénéaPoche

## Règles communes

- Traiter les sujets dans l'ordre : la sécurité et les données avant la robustesse, la robustesse avant le design.
- **Aucune donnée personnelle réelle** dans le dépôt, les captures, les tests ou les tickets : uniquement des données fictives.
- **Application strictement locale, confidentialité maximale** : aucune permission Android autre que `USE_BIOMETRIC`, jamais INTERNET, aucune bibliothèque qui mesure, journalise ou transmet des données (le test `AucuneConnexionTest` le vérifie). L'application ne peut ouvrir aucun lien.
- **Données historiques** : aucune donnée sans source officielle citée (`docs/SOURCES-HISTOIRE.md`). Une information déduite, recopiée de Geneanet ou sans source reste provisoire et à confirmer ; dès qu'un acte ou une source est cité, elle est certifiée.
- Chaque changement garde le workflow APK **au vert** (lint, tests unitaires, debug et release) et indique le risque corrigé et la façon de le tester sur téléphone.
- Les points marqués **Migration** touchent au format des données : tester d'abord la mise à jour depuis la version précédente avec une base fictive, en gardant les anciens fichiers jusqu'à validation.
- Un point est terminé quand son **critère de test** est vérifié, pas quand le code compile.

## Textes de l'application

- Tous les textes affichés sont à l'**infinitif ou nominaux** (« Saisir le code PIN », jamais « Saisissez ») : pas de vouvoiement ni d'impératif (`Revue218Test`).
- Français soigné : accents sur les majuscules, « œ », « … » (et non trois points), pas de « soeur », « Echec », « Ecran » (`TextesFrancaisTest` ne connaît que les fautes déjà corrigées : relire à la main).
- Les chaînes sont écrites dans le code Kotlin (pas dans `strings.xml`), accents en séquences `\uXXXX` partout hors commentaires (garde : `EncodageSourcesTest`).

## Charte visuelle (`Esthetique.kt`, garde-fou `EsthetiqueTest`)

- Coins 8 ou 12 dp (3 et 4 dp pour les barres, pastille à 50 %) ; textes de 11 sp (légende) à 24 sp, jamais en dessous de 11 sp hors fichiers à géométrie fixe.
- Espacements : 2, 4, 8, 12, 16, 24 dp ; icônes : 16, 20, 24, 32, 40 dp.
- Couleurs : celles du thème (`MaterialTheme.colorScheme`) ; gris, avertissement et accents nommés dans `Esthetique.kt`. Pas de mode sombre à concevoir à part : l'application suit le système.

## Style de code

- Kotlin + Jetpack Compose. Fichiers souvent longs en pratique : ne pas toucher à `MainActivity.kt` au-delà du nécessaire (voir `docs/ARCHITECTURE.md`).
- Encodage UTF-8 (voir `.editorconfig`).
- Performance : pas de recherche linéaire dans une boucle (utiliser une table par identifiant), fonctions pures de texte mémorisées, listes mémorisées avec `VersionDonnees`, travail lourd hors du fil principal.
- Zéro avertissement du compilateur attendu (icônes AutoMirrored, pas de `SimpleDateFormat` statique, pas d'API dépréciée).

## Avant de pousser

1. `./gradlew lintDebug testDebugUnitTest assembleDebug assembleRelease` doit passer (ou la CI).
2. Mettre à jour **à chaque version** : `CHANGELOG.md`, `README.md`, `docs/ARCHITECTURE.md`, `docs/RESTE-A-FAIRE.md`, le numéro de version (`app/build.gradle.kts` et `Export.kt`) ; `DocumentationTestsTest` et `CoherenceDocumentationTest` font échouer la CI si un chiffre est faux.
3. Vérifier que la CI est verte avant de pousser le commit suivant.
4. Message de commit : description du point traité.

## Signaler un problème

- Vulnérabilité : voir [SECURITY.md](SECURITY.md) (signalement privé, jamais de ticket public).
- Bug : ticket GitHub avec des données fictives uniquement et les étapes pour le reproduire.
