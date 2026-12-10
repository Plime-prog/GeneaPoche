# Reste à faire — état au 10 décembre 2026 (v0.182)

*Récapitulatif honnête : ce qui est fait, ce qui reste, ce qui n'est pas vérifié. Mis à jour à chaque version.*

## Point complet du 7 décembre — après les bancs d'essai

**Acquis (vérifié par la CI et le banc émulateur, pas sur le téléphone)** : 448 tests JVM ; trois parcours du banc verts (#69) ; saisies de bout en bout contrôlées (acte rapide puis annulation, acte de naissance complet, source) ; gels de démarrage, de suppression et de déverrouillage corrigés ; relecture du français affiché (v0.175) ; aucune permission INTERNET.

**1. À faire par vous, sur le Samsung (personne d'autre ne peut le faire)**
- Installer la v0.182 (sauvegarde `.gpbak` d'abord) et signaler tout nouveau gel avec le rapport automatique.
- ~~Essayer la saisie rapide (v0.178) et le mariage rapide avec conjoint (v0.180)~~ **confirmé sur le téléphone le 10 décembre 2026**.
- ~~Saisir des actes républicains réels de l'an II à l'an XIII pour confirmer les dates~~ **premier aller-retour républicain avec Heredis confirmé le 10 décembre 2026** ; à poursuivre au fil des actes (julien pas encore essayé).
- Utiliser le journal harmonisé (v0.181) quelques semaines, puis lister les retouches souhaitées (aspect, 5 du jour, volume sur grande base).

**2. Banc émulateur — couverture à ajouter (par ordre d'utilité)**
1. Formulaire d'acte **complet** (essai du 8 décembre non abouti : la puce « Compléter » fonctionne, y compris sur le téléphone, mais les champs restent hors de la petite fenêtre du formulaire et le banc ne les atteint pas ; piste : `testTag` sur les champs) (mode « Compléter ») : naissance avec création de fiche, mariage, enfant ajouté. Le banc ne le pilote pas encore (voir `docs/BANC-EMULATEUR.md`). Aussi : exercer le bouton Annuler (essai du 8 décembre non abouti : le message est produit mais jamais vu à l'écran, même après la fin de l'enregistrement ; vérifié sur le téléphone le 9 décembre : Annuler fonctionne ; limite du banc seulement — voir `docs/BANC-EMULATEUR.md`).
2. Import de `Test.ged` par le sélecteur de fichiers.
3. Écrans Personnes, Statistiques et Arbre avec 5 000 personnes.
4. Petit écran, grande police, Android plus ancien (le banc tourne sur x86, pas sur le processeur du A32).
5. Indépendance de l'ordre des parcours (le second repart d'un état laissé par le premier).

**3. Performance (décision : ne rien changer pour l'instant)**
- L'enregistrement incrémental partout est écarté à votre demande ; rester vigilant au-delà de 1 000 personnes.
- Aucune mesure sur matériel réel : les chiffres viennent de la CI et de l'émulateur.

**4. Qualité du texte**
- Le garde-fou `TextesFrancaisTest` ne connaît que les fautes déjà corrigées ; tout nouveau texte doit être relu à la main (accents sur les majuscules, œ, conjugaison).

**5. Entretien**
- Branches jusqu'à la v0.170 supprimées le 10 décembre 2026 ; à partir de la v0.171, les branches `retours-v…` et `banc-*` restent conservées (règle du projet).
- Mettre à jour la documentation à chaque version (README, CHANGELOG, ARCHITECTURE, ce fichier).

**Fait le 8 décembre (v0.180)** : conjoint dans la saisie rapide d'un mariage (voir CHANGELOG). **Confirmé sur le téléphone le 10 décembre 2026** ; le banc émulateur ne l'exerce pas.

## 0. Banc d'essai émulateur (v0.174, étendu v0.176)

**État au 6 décembre** : v0.176 publiée. Le banc émulateur (#69) réussit ses trois parcours : acte rapide vérifié dans la chronologie puis annulé, acte de naissance complet (fiche créée), source créée et visible dans le carnet. L'application est inchangée par rapport à la v0.175 ; le banc a été rendu plus robuste (navigation, défilement, recherche au clavier, relance si le lancement échoue). Rien n'est mesuré sur le téléphone.

Existe : deux parcours sur 5 000 personnes (navigation, recherches, Journal, tâches minutées, suppression), téléphone et tablette virtuels (`docs/BANC-EMULATEUR.md`), et depuis la v0.176 un **troisième parcours qui vérifie les saisies de bout en bout** : acte rapide enregistré puis annulé, acte de naissance complet avec création de fiche (retrouvée dans Personnes), création d'une source (retrouvée dans le carnet). **À ajouter** : import par le sélecteur, petite taille d'écran, grande police, Android plus ancien, mariage complet par le formulaire d'acte, vérification du résultat de l'enfant ajouté au deuxième parcours ; ordre des deux premiers parcours (le second repart d'un écran déjà modifié).

## 1. Rien n'a été mesuré sur un téléphone

Toutes les mesures de performance (import de `Test.ged` : 5 000 personnes fictives, ≈ 2,5 s ; export ≈ 3,4 s ; mémoire +8 Mo) viennent de la CI (JVM), pas du Samsung SM-A325F. Les corrections de gel sont des **hypothèses tirées des traces** (obfusquées par R8, donc sans noms de fonctions).

## 2. Gels signalés — état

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

**Ouvert** : un « petit écran figé » vu après le test des recherches minutées (« Que faire en 10 minutes ce soir ? »), détails oubliés. Le banc (5/10/20/30/60 min) ne le reproduit pas sur émulateur (< 0,4 s) : à surveiller sur téléphone.

## 3. Limites connues avec une très grande base (5 000 personnes)

- Chaque enregistrement ultérieur (modifier une fiche, saisir un acte, cocher) reconstruit encore le JSON de **toute** la base sur le fil principal : lent à 5 000 personnes. Chantier possible : enregistrement incrémental ou asynchrone partout (« grandes bases »).
- Personnes, Statistiques et Arbre peuvent recalculer à chaque affichage : à vérifier écran par écran avec un rapport précis.
- La base réelle (146 personnes) n'est pas concernée par ces lenteurs.

## 4. Tâches et journal de recherches : harmonisation faite en v0.181 — confirmée, version stabilisée

Fait : une recherche est une tâche (même ligne, même menu), regroupement par génération, 5 du jour par défaut, suppression de « Que faire en dix minutes ce soir ? », de la durée et de l'échéance, filtre de priorité, notes, acte non enregistré = recherche (une seule recherche par personne s'il y a plusieurs actes, depuis la mise au point finale), priorité haute par défaut (actes non enregistrés, Sosas), commune contrôlée dans la recherche avancée. Voir CHANGELOG et `docs/TACHES-ET-CALENDRIERS.md`.

**Confirmé sur le téléphone par l'utilisateur (10 décembre 2026)** : « Recherches harmonisées, OK » ; **v0.181 stabilisée, à conserver** (version de repli de référence). Le « petit écran figé » après les recherches minutées est sans objet : ce menu a disparu.

**À revoir dans quelque temps, après usage** (retouches annoncées par l'utilisateur, sans détail pour l'instant) : aspect (couleurs, pastilles), lecture de « ascendants » pour les 5 du jour (retenue : les recherches « Rechercher son père / sa mère », pas les Sosas), volume de recherches sur une grande base.

**Changement du code PIN (v0.182) — confirmé sur le téléphone le 10 décembre 2026** : « La correction du code PIN fonctionne » (plus de blocage de l'écran).

## 5. Calendriers et historique

- Calendriers républicain (an I–XIV) et julien : audités et testés (voir `docs/TACHES-ET-CALENDRIERS.md`) ; **aller-retour républicain avec Heredis confirmé sur le téléphone le 10 décembre 2026** ; le julien reste à essayer sur un cas réel.
- Règle : aucune donnée historique sans source vérifiée.

## 6. Remariage (v0.168–0.169) — confirmé

Le formulaire « Ajouter un événement → Mariage » ouvre un mariage vierge pour une personne déjà mariée ; les remariages figurent dans la chronologie. Un mariage sans conjoint est refusé. **Confirmé sur le téléphone par l'utilisateur (2 décembre 2026)** : « cela fonctionne ».

## 7. Chantiers suspendus — point complet au 10 décembre 2026 (v0.182)

Version stabilisée de référence : **v0.181** (tout nouveau chantier part d'elle, repli possible).

1. **Anciens noms et fusions de communes** (annoncé v0.88, jamais commencé) : reconnaître les anciens noms et les fusions dans la saisie assistée ; la base assets/communes est le COG actuel seul.
2. **Refonte de la saisie par personne** (repoussée depuis la v0.15) : décider si l'écran scindé de la v0.95 la remplace.
3. **Accessibilité** : environ 30 icônes décoratives ont un « contentDescription » nul (liste établie en v0.99) ; à ajouter si des lecteurs d'écran doivent servir.
4. **« Dernier incident »** : la cause du gel d'origine (v0.147-0.148) n'a jamais été confirmée sur le téléphone ; regarder ce bloc à chaque mise à jour.
5. **PR Dependabot ouvertes (6)** : compose-compiler 2.5.0, uiautomator 2.4.1, gradle-wrapper 9.9.3, compose-bom 2026.11.01, AGP 9.5.3, setup-java 6.3.0 — une session dédiée (une PR à la fois, recette fragile).
6. **Grosses bases (5 000)** : enregistrement incrémental écarté (décision) ; Personnes/Statistiques/Arbre peuvent encore recalculer à chaque affichage — à vérifier écran par écran si une base de cette taille revient.
7. **Calendriers** : républicain confirmé avec Heredis (10/12) ; **julien jamais essayé sur un cas réel**.
8. **Nettoyage des branches : FAIT le 10 décembre 2026** — les 313 branches numérotées jusqu'à la v0.170 ont été supprimées par le propriétaire (la session n'a pas le droit de supprimer des branches). Il reste 50 branches : `main`, v0.171 à v0.182, `dependabot/*` et quelques branches sans numéro. Tags et releases intacts. Liste historique : `docs/BRANCHES-A-SUPPRIMER-2026-12-10.md`.

## 8. Entretien du dépôt
- Branches `retours-v…` conservées volontairement (règle du projet) ; les listes de suppression possibles sont dans `docs/BRANCHES-A-SUPPRIMER-*.md`.
- Nombre de tests : annoncé dans le README et `docs/ARCHITECTURE.md`, **vérifié par un test** (`DocumentationTestsTest`) : la CI devient rouge si le chiffre est faux.
- Vie privée : aucune permission INTERNET, aucun code réseau (test `AucuneConnexionTest`).

## 9. Avant d'installer une nouvelle version

Faire une sauvegarde `.gpbak` (avec phrase secrète) puis installer l'APK release.
