# Reste à faire — état au 6 décembre 2026 (v0.176)

*Récapitulatif honnête : ce qui est fait, ce qui reste, ce qui n'est pas vérifié. Mis à jour à chaque version.*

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

## 4. À revoir ensemble : les tâches et le journal de recherches (pas tout de suite)

Demande du 7 décembre : « Tâches, recherches, priorités, échéances à refondre. Cela ne me plaît pas. Tout le principe du journal de recherches n'est pas assez fonctionnel pour l'instant. » Le menu des recherches minutées (« Que faire en 10 minutes ce soir ? ») disparaîtra ou sera réaménagé : le « petit écran figé » associé n'est donc plus suivi. Rien n'est modifié en attendant le cahier des charges.

Annoncé par l'utilisateur : « nous reverrons les tâches » (statut, priorité, échéance, durée, carte « que faire en 10 minutes ce soir ? »). Rien n'est modifié en attendant ses retours. Voir `docs/TACHES-ET-CALENDRIERS.md`.

## 5. Calendriers et historique

- Calendriers républicain (an I–XIV) et julien : audités et testés (voir `docs/TACHES-ET-CALENDRIERS.md`) ; les cas réels du téléphone restent à confirmer par la saisie d'actes de l'an II à l'an XIII.
- Règle : aucune donnée historique sans source vérifiée.

## 6. Remariage (v0.168–0.169) — confirmé

Le formulaire « Ajouter un événement → Mariage » ouvre un mariage vierge pour une personne déjà mariée ; les remariages figurent dans la chronologie. Un mariage sans conjoint est refusé. **Confirmé sur le téléphone par l'utilisateur (2 décembre 2026)** : « cela fonctionne ».

## 7. Entretien du dépôt

- Branches `retours-v…` conservées volontairement (règle du projet) ; les listes de suppression possibles sont dans `docs/BRANCHES-A-SUPPRIMER-*.md`.
- Nombre de tests : annoncé dans le README et `docs/ARCHITECTURE.md`, **vérifié par un test** (`DocumentationTestsTest`) : la CI devient rouge si le chiffre est faux.
- Vie privée : aucune permission INTERNET, aucun code réseau (test `AucuneConnexionTest`).

## 8. Avant d'installer une nouvelle version

Faire une sauvegarde `.gpbak` (avec phrase secrète) puis installer l'APK release.
