# Banc d'essai sur émulateur (v0.173)

*Ce que c'est, ce que ça prouve, ce que ça ne prouve pas.*

## Principe

Le workflow GitHub **« Banc emulateur »** (`.github/workflows/banc-emulateur.yml`) démarre un émulateur Android 13 (API 33) sur un serveur GitHub avec accélération matérielle (KVM), installe l'application de débogage et lance le test `BancGrosFichierTest` (dossier `app/src/androidTest`). Il se lance à la main (onglet **Actions** → « Banc emulateur » → *Run workflow*) ou sur toute branche dont le nom commence par `banc-`. Il est **séparé** du workflow des APK : il ne ralentit pas les versions.

## Ce que fait le test

1. Écrit chiffrées dans l'application les **5 000 personnes fictives** de `Test.ged` (comme après un import) et pose un code PIN de test.
2. Démarre l'application **verrouillée**, tape le code PIN sur le vrai pavé numérique.
3. Parcourt : les 6 onglets, le défilement de la liste des personnes et du Journal, l'ouverture d'une fiche, le retour, la **rotation** paysage puis portrait, le **verrouillage** suivi d'une nouvelle saisie du PIN.
4. Mesure, pour chaque étape, le **plus long moment où l'écran principal est resté figé** (un message envoyé toutes les 50 ms au fil principal ; son retard est le gel). **Le test échoue au-dessus de 4 s**, comme le détecteur de gel de l'application.

Deux appareils virtuels : **téléphone moyen** (Pixel 4a, 1080 × 2138) et **tablette** (Pixel C, 2560 × 1680).

Le résultat se lit dans l'onglet *Résumé* de l'exécution (étape par étape) et dans l'artefact `banc-…` (journal complet).

## Premiers résultats (v0.172 + banc, émulateur x86 sur serveur)

| Appareil | Pire figeage | Où |
|---|---|---|
| Téléphone moyen | 1,6 s | démarrage et déverrouillage |
| Tablette | 2,5 s | démarrage et déverrouillage |

Toutes les autres étapes sont sous 1 s. Aucun dépassement des 4 s.

## Ce que ça ne prouve PAS

- **Ce n'est pas votre Samsung SM-A325F.** Le processeur du serveur est différent (souvent plus rapide qu'un téléphone d'entrée de gamme) : un temps de 1,6 s ici peut valoir bien plus sur le téléphone. Le banc sert à **repérer les écrans qui deviennent lents**, pas à garantir un temps. Comparer toujours avec vos rapports de gel.
- **Couverture limitée** : le parcours ne **saisit ni n'enregistre** encore de fiche, de mariage ou de tâche, ni ne supprime une personne, ni n'importe `Test.ged` par le sélecteur de fichiers. Les gels signalés au remariage et à la suppression ne sont donc **pas** reproduits par ce banc. À ajouter ensuite.
- Pas de surcouche constructeur (Samsung One UI), de clavier réel ni de gestes réels.
- Une tablette virtuelle reproduit la taille d'écran, pas un modèle précis.

## Pour l'étendre

Ajouter des étapes dans `BancGrosFichierTest.etape(...)`, ou une entrée dans la matrice du workflow (`appareil` = profil `avdmanager list device`, `api` = niveau Android).
