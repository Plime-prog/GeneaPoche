# GénéaPoche

Application Android de généalogie de poche : recherches généalogiques en France (actes N/B/M/D/S), sans rien oublier.

## Présentation

Un outil léger, complet et **autonome** pour :
- **saisir vite** : au fil de l'eau (père, mère, époux/épouse, **tous** les enfants) ou par acte d'état civil, en mode **saisie rapide** puis « Compléter » pour les détails ;
- **savoir quoi chercher ensuite** : journal de recherches intelligent (5 du jour, En cours, Toutes, Négatives, Statistiques), où chaque recherche est une tâche avec statut, priorité et note ;
- **conserver les preuves** : captures d'écran et photos d'actes dans chaque bloc d'événement (chiffrées sur l'appareil), carnet de sources citées acte par acte ;
- **suivre ce qui est sûr** : pastilles vertes (vérifié) ou rouge doux (à vérifier) ;
- **échanger** : export/import **GEDCOM 5.5.1 compatible Heredis**, sans perte des champs propres à GénéaPoche.

Périmètre : France uniquement, actes N/B/M/D/S.

## Fonctions principales

- **Personnes** : fiche à trois onglets (Fiche, Biographie, Recherches) plus Manques ; événements Naissance, Baptême, Mariage, Décès, Sépulture dans l'ordre généalogique ; conjoints (unions multiples, remariages, divorces) et tous les enfants ; liste Sosa, d'Aboville, A–Z et recherche par nom ou lieu.
- **Saisie** : acte rapide (quelques champs, annulable) ou acte complet (témoins, officier, transcription, enfant déclarant…), avec contrôle de cohérence partout (enfant né avant son parent refusé, homonymes proposés, doublons signalés).
- **Numérotation automatique** : Sosa-Stradonitz et d'Aboville, jamais saisies à la main.
- **Journal de recherches** : Synthèse, « 5 du jour » (1 observation Geneanet, 1 changement de branche, 3 autres), Toutes, Manques, Négatives (recherches sans résultat enregistrées), En cours, Notes, Statistiques ; anomalies et doublons avec fusion guidée « Garder A / Garder B » sans perte.
- **Arbre** : arbre ascendant et descendant, éventail, sablier, parenté entre deux personnes, histoire, descendance, complétude (jauges par génération, implexe et consanguinité).
- **Sources et preuves** : carnet de sources citées acte par acte, captures et photos d'actes chiffrées sur l'appareil, pastilles de fiabilité (vérifié / déduit / à vérifier).
- **Boîte à outils** (100 % locale) : calendriers républicain et julien, calculateur de dates, repères historiques sourcés (`docs/SOURCES-HISTOIRE.md`), « En même temps », communes et anciennes communes, archives départementales (liste de départements, liens notés en simple texte, jamais ouverts), sorties PDF.
- **Échanges** : export et import **GEDCOM 5.5.1 compatible Heredis** sans perte des champs propres à GénéaPoche (balises `_GP*`), comparateur avant import, nettoyage de la base avec aperçu, sauvegarde `.gpbak` chiffrée.
- **Confort** : l'application suit le thème clair ou sombre du système ; mise en page adaptée aux tablettes et au mode paysage ; textes de l'application à l'infinitif.

## Dernières versions

- **v0.255** : fusion GEDCOM abandonnée ; import GEDCOM réservé à une base vide.
- **v0.254** : fusion GEDCOM sans blocage de l'écran (identifiants attribués par lots).
- **v0.253** : fusion GEDCOM solide (aucun homonyme fusionné sans preuve, conflits conservés et notés, liens familiaux réciproques).
- **v0.252** : priorités selon le nouveau classement ; menu Accessoires.
- **v0.251** : citation avec âge, profession, situation familiale, adresse ; citation dans la chronologie.
- **v0.250** : un recensement sourcé devient un résultat (plus une recherche).
- **v0.249** : Journal > Recherches : menus À confirmer, À trouver, Preuves (Sosa, 6 indicateurs).
- **v0.248** : « 5 du jour » : Sosa seulement, confirmer les 6 indicateurs d'abord.
- **v0.247** : Synthèse, bilan des 6 indicateurs (Prouvé / À prouver / Manquant) des Sosa.
- **v0.246** : sauvegarde automatique, adresse du dossier corrigée.
- **v0.245** : saisie d'un acte, listes de personnes réduites (marié = homme, dates de naissance plausibles).
- **v0.244** : noms des exports avec version et nombre de personnes ; R8 sans optimisation.
- **v0.243** : retour au code de la v0.241 (la v0.242 plantait à l'installation).
- **v0.242** : noms des fichiers exportés (annulée par la v0.243).
- **v0.241** : l'import GEDCOM en fusion apporte aussi les sources et citations.
- **v0.240** : retour au code de la v0.236, version stabilisée (les v0.237 à v0.239 plantaient au démarrage ; à ignorer).
- **v0.239** : retour au code de la v0.237 (sans effet : le plantage venait déjà de la v0.237).
- **v0.238** : encodage uniforme et fichiers allégés (annulée par la v0.241).
- **v0.237** : accessibilité TalkBack des menus et de la Boîte à outils.
- **v0.236** : équivalences avec Heredis (Paramétrages > Aide ; `docs/EQUIVALENCES-HEREDIS.md`).
- **v0.235** : guide d'installation (`docs/INSTALLATION.md`).
- **v0.234** : APK release signé par une clé privée (une désinstallation, sauvegarde .gpbak avant ; la v0.233, restée à l'ancienne clé, est à ignorer).
- **v0.232** : fin des mises à jour Dependabot (Gradle 9.9.4, actions GitHub).
- **v0.231** : mises à jour de dépendances (BOM Compose, core-ktx, org.json).
- **v0.230** : aide intégrée (Paramétrages > Aide : Premiers pas et Glossaire).
- **v0.229** : premier lancement (créer, importer ou restaurer depuis l'écran vide) et menu Paramétrages en rubriques (Échanger, Sauvegardes, Sécurité, Base, Diagnostic).
- **v0.228** : nettoyage du dépôt et des documents, texte erroné de l'écran de création du code PIN corrigé, code mort supprimé (760 lignes), test de cohérence des documents.
- **v0.227** : esthétique : échelle d'espacement et de taille d'icônes uniforme, couleurs d'avertissement et d'accent nommées.
- **v0.226** : implexe et consanguinité (coefficient de Wright) dans l'écran Complétude de l'arbre.
- **v0.225** : opération nettoyage (aperçu, puis correction des espaces superflus ; doublons, dates, communes et fiches isolées signalés).
- **v0.224** : comparateur GEDCOM avant import, import plus rapide.
- **v0.223** : « 5 du jour » Geneanet beaucoup plus rapides, menu du thème supprimé.

Historique détaillé version par version : [CHANGELOG.md](CHANGELOG.md). Architecture et bilan technique : [docs/](docs/) (bilans datés : [docs/BILAN-2026-11-17.md](docs/BILAN-2026-11-17.md), [docs/AUDIT-2026-11-15.md](docs/AUDIT-2026-11-15.md) ; état actuel : [docs/RESTE-A-FAIRE.md](docs/RESTE-A-FAIRE.md)).

## Modèle de sécurité — exact, avec ses limites

- **Application 100 % locale : aucune connexion Internet, nulle part** (vérifié automatiquement à chaque build).
- **Aucune permission Internet** dans le manifeste (seule permission : `USE_BIOMETRIC`, pour l'empreinte ou le visage, sans lien avec le réseau) : l'application elle-même ne transmet rien.
- ✅ **Zéro Internet** : plus aucun lien ni recherche vers les archives départementales (supprimés en v0.33) ; le seul échange externe reste le fichier GEDCOM.
- Stockage local **chiffré AES-256/GCM** avec une **clé maître aléatoire de 256 bits liée au code PIN** (double enveloppe PBKDF2 + AndroidKeyStore) : sans le PIN, aucune donnée ne se déchiffre.
- **Code PIN** : PBKDF2-HmacSHA256 (600 000 itérations), codes triviaux refusés, phrase secrète possible, blocage progressif après 5 erreurs (30 s / 2 min / 10 min / 1 h) insensible au changement de l'heure.
- **FLAG_SECURE** : captures d'écran et aperçu dans les applications récentes interdits.
- **Reverrouillage** automatique (délai réglable, immédiat par défaut) et à l'extinction de l'écran ; purge de la mémoire au verrouillage.
- **Sauvegarde .gpbak chiffrée** exportable/importable avec phrase secrète (PBKDF2 600 000 itérations depuis la v0.108) ; écritures atomiques et durables.

**Limites, en toute honnêteté :**
- ⚠️ Les exports GEDCOM et images sont en clair, à manipuler avec prudence.
- ⚠️ Sans le code PIN, la base est indéchiffrable : **aucune récupération possible**.

Détails dans [SECURITY.md](SECURITY.md) et [PRIVACY.md](PRIVACY.md) (politique de confidentialité en français).

## Installation

Guide pas à pas : [docs/INSTALLATION.md](docs/INSTALLATION.md).

En bref, dernière version (v0.255) : page [Releases](https://github.com/Plime-prog/GeneaPoche/releases/latest), télécharger `GeneaPoche-v0.255-release.apk` (ne pas prendre `GeneaPoche-v0.255-debug.apk`, signé par une autre clé), autoriser l'installation d'applications inconnues, installer, puis créer un code PIN (6 chiffres minimum ou phrase secrète ; à ne pas oublier). Les mises à jour s'installent par-dessus. Si Android refuse (« Application non installée »), exporter une sauvegarde **.gpbak** hors du téléphone, désinstaller, réinstaller l'APK release puis restaurer la sauvegarde ; c'était le cas pour le passage à la v0.234 (voir `docs/SIGNATURE.md`).

## Développement

- Android Kotlin + Jetpack Compose, Material 3 (palette verte ; clair ou sombre selon le réglage du système).
- AGP 9.5.3, Kotlin 2.5.0, compileSdk 37.1, targetSdk 36, JDK 17, BOM Compose 2026.12.00.
- CI GitHub Actions : lint, tests unitaires JVM (780), APK debug et release signé à chaque push.
- Banc d'essai émulateur : [docs/BANC-EMULATEUR.md](docs/BANC-EMULATEUR.md).
- Reste à faire et limites connues : [docs/RESTE-A-FAIRE.md](docs/RESTE-A-FAIRE.md).
- Contribuer : voir [CONTRIBUTING.md](CONTRIBUTING.md). Historique détaillé des versions : [CHANGELOG.md](CHANGELOG.md).
- Licence : MIT (voir [LICENSE](LICENSE)).
