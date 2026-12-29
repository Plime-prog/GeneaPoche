# Banc d'essai sur émulateur (v0.173, étendu v0.174 et v0.176)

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

`saisiesRecherchesEtEnregistrements` : recherche dans Personnes (nom puis lieu), Journal (Recherches, 5 du jour, Tâches, Manques, Stat., Synthèse), **filtres de statut et de priorité des Tâches** (depuis la v0.181 ; les tâches minutées ont disparu), ouverture d'une fiche, ajout d'enfant et d'événement, **suppression d'une personne** (appui long sur l'identité → Supprimer → confirmer), menu Saisie. Pendant un figeage de plus de 1,5 s, le banc journalise la **pile du fil principal** (lignes `PILE`) : c'est ainsi qu'a été trouvé le calcul du Journal qui bloquait après le PIN.

Pire figeage mesuré (téléphone virtuel) : démarrage 2,0 s, suppression 1,6 s, le reste < 0,8 s ; filtres des Tâches : figeage < 0,5 s.

## Troisième parcours (v0.176) : saisies vérifiées de bout en bout

`acteEtSourceDeBoutEnBout` : ouvre « Acte rapide (30 secondes) », choisit une personne (recherche « MARTIN »), enregistre et **vérifie le message** « Événement enregistré », touche **Annuler** puis vérifie « Événement annulé » (la saisie rapide et l'annulation de la v0.175 sont donc testées par le banc) ; saisit ensuite un **acte de naissance complet** du menu Saisie (Bourges, 12/06/1900, nom BANCTEST), confirme « Créer les fiches » dans le dialogue « Noms inconnus », puis **recherche la fiche BANCTEST dans Personnes** (le test échoue si elle n'apparaît pas) ; crée enfin une **source** (« Nouvelle » → titre, dépôt, cote → « Enregistrer la source ») et vérifie qu'elle figure dans le carnet. Chaque étape reste soumise au seuil de gel de 4 s.

## Troisième parcours, mis à jour pour la v0.178 (8 décembre)

Sur la fiche **BANCTEST** (posée dans les données de départ : née le 12/06/1900 à Bourges), le banc vérifie, sur téléphone et tablette virtuels :
1. **contrôle de cohérence** : « Acte rapide » + naissance → le message « Rien à ajouter » (déjà saisi) s'affiche ;
2. **décès rapide** (01/03/1950) → la date apparaît dans la **liste** (« N. 12/06/1900 – D. 01/03/1950 ») et dans l'onglet **Biographie** de la fiche ;
3. **sépulture rapide** (03/03/1950) ; le banc touche « Annuler » si le message est encore à l'écran ;
4. création d'une **source** et présence dans le carnet.

Limites constatées par ce banc : le message « Événement enregistré » et son bouton **Annuler** disparaissent avant que le banc puisse les toucher (l'enregistrement de fond dure ~5 s sur 5 000 personnes) : l'annulation n'est donc **pas** exercée ici, seulement testée en JVM (`ActeRapideTest`). Le formulaire d'acte complet (naissance avec création de fiche) n'est **pas** piloté : il s'ouvre en mode « Rapide » et demande de choisir une personne ; l'ancienne vérification passait sans rien créer (elle prenait le texte du champ de recherche pour la fiche). Le banc a aussi montré que la liste des personnes peut rester sur l'onglet « Aboville » (fiches numérotées seulement) : la recherche d'une fiche sans numéro y donne « Aucun résultat » tant qu'on n'a pas touché « A–Z ».

## Essai du formulaire d'acte complet (8 décembre) : non abouti

Plusieurs exécutions successives (branches `banc-v0180` et `banc-v0180b`) ont tenté de piloter le formulaire « N · Naissance » en mode **Compléter** pour créer la personne « BANCDEUX ». Constat final : la puce « Compléter » **fonctionne** (il faut cliquer son nœud parent ; l'état passe bien à « coché », et l'utilisateur confirme l'affichage correct sur le téléphone). Le défaut est donc **du côté du banc** : l'écran de saisie est un double écran dont le formulaire occupe une petite fenêtre qui défile en interne ; les champs d'identité (Nom, Prénoms sous « Personne concernée »), la Date et la Commune restent hors de la zone visible, et le défilement par gestes de l'outil de test ne les atteint pas de façon fiable (nœuds périmés, premier « Nom » trouvé = celui du père ou de l'officier, clavier qui réduit encore la fenêtre). Dernière exécution : 4 champs sur 4 introuvables, étape de plus de 2 minutes, fiche absente. Aucune modification de l'application ; l'étape n'est pas conservée dans le banc. Piste : exposer des étiquettes d'accessibilité (`testTag`) sur ces champs, ce qui demanderait de toucher au code de l'application.

## Ce que ça ne prouve PAS

- **Ce n'est pas votre Samsung SM-A325F.** Le processeur du serveur est différent (souvent plus rapide qu'un téléphone d'entrée de gamme) : un temps de 1,6 s ici peut valoir bien plus sur le téléphone. Le banc sert à **repérer les écrans qui deviennent lents**, pas à garantir un temps. Comparer toujours avec vos rapports de gel.
- **Couverture des saisies** : depuis la v0.176, le troisième parcours (`acteEtSourceDeBoutEnBout`) enregistre et **vérifie** un acte rapide (avec annulation), un acte de naissance complet (fiche créée puis retrouvée dans Personnes) et une source (retrouvée dans le carnet). Restent non couverts : l'import de `Test.ged` par le sélecteur de fichiers, la saisie d'un mariage complet par le formulaire d'acte, et la vérification du résultat de l'enfant ajouté au deuxième parcours (l'enregistrement existe, pas la vérification).
- Pas de surcouche constructeur (Samsung One UI), de clavier réel ni de gestes réels.
- Une tablette virtuelle reproduit la taille d'écran, pas un modèle précis.

## Pour l'étendre

Ajouter des étapes dans `BancGrosFichierTest.etape(...)`, ou une entrée dans la matrice du workflow (`appareil` = profil `avdmanager list device`, `api` = niveau Android).

## Essai du bouton Annuler (8 décembre) : non abouti, piste ouverte

Plusieurs exécutions (branche `banc-annuler`, avec traces temporaires dans l'application, retirées ensuite) ont cherché à toucher « Annuler » après une sépulture rapide. Constats **établis par les traces** :

- le message « Événement enregistré : Acte de sépulture du 03/03/1950 » **est bien produit** et l'annulation est bien disponible (`annulable=true`) ;
- il est produit **pendant** la fenêtre « Enregistrement en cours… » (`blocage=true`) ;
- sur la tablette comme sur le téléphone virtuel, le banc ne l'a **jamais vu** à l'écran, même en le guettant 90 secondes ; le seul message affiché ensuite est « Diagnostic de l'arbre : 7898 point(s) à examiner », en fin de parcours.

Un correctif d'essai (afficher les messages seulement après la fin de l'enregistrement, et 10 s au lieu de 4 s) n'a **pas** permis de le voir non plus ; il n'a donc pas été conservé, faute de preuve qu'il améliore quoi que ce soit. Cause non établie côté banc. **Vérifié sur le téléphone le 9 décembre : le bouton « Annuler » fonctionne** (l'application n'est donc pas en cause ; l'émulateur sur 5 000 personnes, où chaque enregistrement bloque l'écran plusieurs secondes, empêche le banc de voir le message). L'annulation reste couverte par les tests JVM et par l'essai sur le téléphone.

## Boîte « Pixel Launcher isn't responding » (v0.229)

Sur l'émulateur chargé, le lanceur du système (et non GénéaPoche) affiche parfois « Pixel Launcher isn't responding » au démarrage ; le banc ne trouvait alors pas l'écran (journal : `ECRAN INTROUVABLE`, `paquet de l'application a l'ecran : android`, textes `Close app | Wait`). Constaté aux v0.226, v0.227, v0.228 et v0.229 ; un nouvel essai passait. Depuis la v0.229, `BancGrosFichierTest.attendreTexte` appuie sur « Wait » et continue d'attendre. Si le même échec revient, c'est que la boîte porte un autre texte : lire la ligne `tous les textes` du journal.
