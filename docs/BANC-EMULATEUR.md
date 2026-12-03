# Banc d'essai sur émulateur (v0.174)

*Ce que c'est, ce que ça prouve, ce que ça ne prouve pas.*

## Principe

Le workflow GitHub **« Banc émulateur »** (`.github/workflows/banc-emulateur.yml`) démarre un émulateur Android 13 (API 33) sur un serveur GitHub avec accélération matérielle (KVM), installe l'application de débogage et lance le test `BancGrosFichierTest` (dossier `app/src/androidTest`). Il se lance à la main (onglet **Actions** → « Banc emulateur » → *Run workflow*) ou sur toute branche dont le nom commence par `banc-`. Il est **séparé** du workflow des APK : il ne ralentit pas les versions.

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

## Deuxième parcours (v0.174) : gestes réels

`saisiesRecherchesEtEnregistrements` : recherche dans Personnes (nom puis lieu), Journal (Recherches, Priorités, Tâches, Manques, Stat., Synthèse), **tâches minutées** (5, 10, 20, 30, 60 min), ouverture d'une fiche, ajout d'enfant et d'événement, **suppression d'une personne** (appui long sur l'identité → Supprimer → confirmer), menu Saisie. Pendant un figeage de plus de 1,5 s, le banc journalise la **pile du fil principal** (lignes `PILE`) : c'est ainsi qu'a été trouvé le calcul du Journal qui bloquait après le PIN.

Pire figeage mesuré (téléphone virtuel) : démarrage 2,0 s, suppression 1,6 s, le reste < 0,8 s ; tâches minutées < 0,4 s.

## Ce que ça ne prouve PAS

- **Ce n'est pas votre Samsung SM-A325F.** Le processeur du serveur est différent (souvent plus rapide qu'un téléphone d'entrée de gamme) : un temps de 1,6 s ici peut valoir bien plus sur le téléphone. Le banc sert à **repérer les écrans qui deviennent lents**, pas à garantir un temps. Comparer toujours avec vos rapports de gel.
- **Couverture encore partielle** : l'enregistrement d'un enfant, d'un mariage, d'un acte ou d'une source n'est pas encore atteint de bout en bout (les boutons de ces formulaires n'ont pas tous été trouvés par le banc : les lignes `W BANC` du journal les listent), ni l'import de `Test.ged` par le sélecteur de fichiers. Le gel du remariage de la v0.171 n'aurait donc pas été détecté.
- Pas de surcouche constructeur (Samsung One UI), de clavier réel ni de gestes réels.
- Une tablette virtuelle reproduit la taille d'écran, pas un modèle précis.

## Pour l'étendre

Ajouter des étapes dans `BancGrosFichierTest.etape(...)`, ou une entrée dans la matrice du workflow (`appareil` = profil `avdmanager list device`, `api` = niveau Android).
