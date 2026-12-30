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

**Téléchargement direct de la dernière version (v0.234)** : page [Releases](https://github.com/Plime-prog/GeneaPoche/releases/latest) — APK `GeneaPoche-v0.234-release.apk` (signé) ou `GeneaPoche-v0.234-debug.apk`. **Mise à jour depuis une version antérieure à la v0.140 : désinstaller une fois l'ancienne version après avoir exporté une sauvegarde `.gpbak` — voir `docs/SIGNATURE.md`.**

Sinon, depuis les sources :

1. Onglet **Actions** → dernier run vert → artefact **geneapoche-vX.Y-release** (APK signé) ou **geneapoche-vX.Y-debug** ; les versions taguées v* publient aussi l'APK release signé.
2. Décompresser le ZIP, installer l'APK sur le téléphone (autoriser les sources inconnues).

**Mise à jour : « Package non installé » (conflit de signature)** : depuis la **v0.140**, tous les APK (debug et release) sont signés par une **clé stable** embarquée dans le dépôt (vérifiée par la CI, voir `docs/SIGNATURE.md`) : les mises à jour s'installent par-dessus l'ancienne, sans désinstallation ni perte. **Exception : la v0.234 change de clé (release signé par une clé privée) : une seule désinstallation est nécessaire, après sauvegarde .gpbak.** La procédure ci-dessous concerne les mises à jour depuis une version antérieure à la v0.140 ou à la v0.234 (certificats différents) : (1) exporter une sauvegarde **.gpbak** avec phrase secrète et vérifier qu'elle n'est pas vide (par précaution, aussi un export GEDCOM) ; (2) désinstaller ; (3) installer le nouvel APK **release** ; (4) créer le PIN puis **importer la .gpbak** (personnes, sources, actes, images et journal sont restaurés).

3. Premier lancement : créer un code PIN (6 chiffres minimum ou phrase secrète). Ne l'oubliez pas.

## Développement

- Android Kotlin + Jetpack Compose, Material 3 (palette verte ; clair ou sombre selon le réglage du système).
- AGP 9.5.3, Kotlin 2.5.0, compileSdk 37.1, targetSdk 36, JDK 17, BOM Compose 2026.12.00.
- CI GitHub Actions : lint, tests unitaires JVM (728), APK debug et release signé à chaque push.
- Banc d'essai émulateur : [docs/BANC-EMULATEUR.md](docs/BANC-EMULATEUR.md).
- Reste à faire et limites connues : [docs/RESTE-A-FAIRE.md](docs/RESTE-A-FAIRE.md).
- Contribuer : voir [CONTRIBUTING.md](CONTRIBUTING.md). Historique détaillé des versions : [CHANGELOG.md](CHANGELOG.md).
- Licence : MIT (voir [LICENSE](LICENSE)).
