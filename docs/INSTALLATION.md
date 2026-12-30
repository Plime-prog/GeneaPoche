# Guide d'installation de GénéaPoche

Pour un téléphone Android (version 8.0 ou plus récente). GénéaPoche n'est pas sur le Play Store : l'application s'installe à la main, à partir d'un fichier **APK**. Elle n'a aucun accès à Internet et ne demande aucune permission réseau : tout reste sur le téléphone.

## 1. Télécharger le bon fichier

1. Ouvrir la page des versions : https://github.com/Plime-prog/GeneaPoche/releases/latest
2. Dans « Assets », choisir **`GeneaPoche-vX.Y-release.apk`** (environ 2,7 Mo).
3. Ne pas prendre le fichier `-debug.apk` : il est signé par une autre clé et ne se met pas à jour par-dessus un APK release (ni l'inverse).

## 2. Autoriser l'installation

Android demande d'autoriser le navigateur (ou le gestionnaire de fichiers) à installer des applications inconnues. L'intitulé exact change selon la marque du téléphone : au premier essai, Android propose un bouton « Paramètres » ; il suffit d'y activer l'autorisation pour l'application utilisée, puis de revenir en arrière. Cette autorisation peut être retirée après l'installation.

## 3. Installer

Ouvrir le fichier téléchargé, puis appuyer sur « Installer ». Si Android signale une application non vérifiée, c'est normal pour un APK hors boutique : vérifier simplement que le fichier vient de la page Releases du dépôt ci-dessus.

## 4. Premier lancement

1. Créer un **code PIN** (6 chiffres minimum) ou une phrase secrète. Il chiffre les données : ne pas l'oublier.
2. Si la **sauvegarde automatique** est activée (fenêtre « Sauvegarde automatique… »), **imprimer la clé de récupération** affichée : elle sert à restaurer cette sauvegarde. La conserver hors du téléphone.
3. Sur une base vide, trois choix : créer la première personne, importer un fichier GEDCOM ou restaurer une sauvegarde `.gpbak`.
4. Ensuite : Paramétrages (icône en haut) > Aide > **Premiers pas**.

## 5. Mettre à jour

Avant toute mise à jour : Paramétrages > Sauvegardes, exporter une sauvegarde **.gpbak** et la copier **hors du téléphone**.

Télécharger le nouvel APK release et l'ouvrir : il s'installe par-dessus l'ancien, sans perte de données.

Si Android répond « Application non installée » ou « Conflit de package », la signature diffère de celle de la version installée. Procédure, une seule fois :

1. Exporter une sauvegarde `.gpbak` (avec phrase secrète) et la copier hors du téléphone.
2. Désinstaller GénéaPoche (les données de l'application sont effacées).
3. Installer l'APK release.
4. Créer un PIN, puis Paramétrages > Sauvegardes > « Restaurer une sauvegarde (.gpbak) ».
5. Vérifier que les personnes et les sources sont revenues.

C'est ce qui s'est produit pour le passage à la **v0.234** (changement de clé). À partir de là, les mises à jour s'installent par-dessus.

## 6. Pour les curieux : vérifier la signature

L'APK release est signé par une clé privée du propriétaire du dépôt. Depuis la v0.234, l'empreinte SHA-256 du certificat commence par `55:1D:10:AB` et se termine par `5F:CB`. Détails et historique : `docs/SIGNATURE.md`.

## 7. En cas de problème

- **Fichier téléchargé introuvable** : dossier « Téléchargements » du téléphone.
- **Installation bloquée** : revoir l'étape 2.
- **PIN oublié** : les données sont chiffrées par le PIN, il ne se récupère pas. Une sauvegarde `.gpbak` (avec sa phrase secrète) ou la sauvegarde automatique (avec sa clé de récupération) permet de repartir sur une installation neuve.
- **Autre souci** : noter le message exact et ouvrir un ticket sur la page du dépôt.
