# Tâches, calendriers républicain et julien, gros fichier (v0.159)

## Tâches par personne

Une **tâche** est une piste de recherche (`Piste`) à laquelle on ajoute :

| Champ | Valeurs | Remarque |
|---|---|---|
| statut | à faire, en cours, en attente | « en attente » = bloquée, jamais proposée le soir |
| priorité | haute, normale, basse | |
| échéance | jj/mm/aaaa (facultative) | « en retard » si dépassée |
| durée estimée | 5, 10, 20, 30, 60 min, ou « ? » | choisie par vous : rien n'est deviné |

Où : **Journal › Recherches › Tâches** (après **Priorités**, ex-« 5 du jour »).

**Ordre de travail** : en retard d'abord, puis priorité (haute avant basse), puis échéance la plus proche (sans échéance en dernier), puis numéro (Sosa, d'Aboville).

**« Que faire en N minutes ce soir ? »** : parmi les tâches ouvertes, non « en attente » et **dotées d'une durée ≤ N**, on prend dans l'ordre de travail celles qui tiennent encore dans le temps restant ; une tâche trop longue est sautée, la suivante peut passer. Sans durée estimée, une tâche n'est jamais proposée (la carte l'explique).

**Terminer** : une tâche libre (« + Nouvelle tâche ») se termine ou se supprime. Une recherche issue du Journal (lacune de la fiche) ne se « termine » pas à la main : elle disparaît quand l'information est renseignée (sinon la même suggestion serait recréée).

Sauvegardes : les nouveaux champs sont facultatifs dans le JSON ; une base ancienne se lit avec statut « à faire », priorité normale, sans échéance ni durée.

## Calendriers républicain et julien — audit des actes de l'an II à l'an XIII

**Ce que l'application faisait déjà (vérifié)**
- Saisie « 22 Germinal An II » (mois en lettres, an en chiffres romains ou arabes), conversion en grégorien affichée entre parenthèses, tri chronologique, âge, année, cohérence.
- Débuts d'année an I à an XIV identiques à la table de Wikipédia (1er vendémiaire : 22/09/1792, 22/09/1793, 22/09/1794, 23/09/1795, 22/09/1796, 22/09/1797, 22/09/1798, 23/09/1799, 23/09/1800, 23/09/1801, 23/09/1802, 24/09/1803, 23/09/1804, 23/09/1805) ; ans de 366 jours : III, VII, XI ; fin au 10 nivôse an XIV = 31/12/1805, le grégorien reprenant le 1er janvier 1806.
- Outil Calendrier (Outils) : conversion dans les deux sens et date julienne correspondante.

**Ce qui manquait (corrigé en v0.159)**
1. **Export GEDCOM** : une date républicaine n'avait aucune forme GEDCOM, le champ `DATE` était **supprimé** de l'export. Maintenant `@#DFRENCH R@ 22 GERM 2` (codes `VEND BRUM FRIM NIVO PLUV VENT GERM FLOR PRAI MESS THER FRUC COMP`).
2. **Import** : `@#DFRENCH R@ …` (forme de Heredis) n'était pas relu, et `@#DJULIAN@ 5 OCT 1700` était lu comme une date **grégorienne** (11 jours de décalage). Maintenant relus en « 22 Germinal An II » et « 05/10/1700 julien ».
3. **Écritures d'acte** refusées : « 1er vendémiaire », « 3e jour complémentaire », « jour complémentaire », « sans-culottides », « l'an XII ». Acceptées ; abréviations (« therm. ») acceptées ; un début ambigu (« ven » : vendémiaire ou ventôse) est **refusé**.
4. **Julien** : aucune saisie possible dans un acte. Maintenant « jj/mm/aaaa julien » ou « 5 octobre 1700 julien », forme interne `05/10/1700 julien`, conversion grégorienne affichée ; l'année utilisée pour le tri et les repères est l'année **grégorienne** (25/12/1700 julien = 05/01/1701).

**Limites connues**
- Une date républicaine incomplète (« vendémiaire an II », « an III ») n'est pas convertie.
- Les qualificatifs devant une date calendrier (`ABT @#DJULIAN@ 1700`) perdent le calendrier ; l'année est gardée.
- Les registres paroissiaux d'une même année peuvent mêler calendriers selon les lieux : la date du registre est saisie telle qu'écrite, jamais « corrigée » par l'application. Dates d'adoption du grégorien : à saisir selon l'acte (France : décembre 1582).

**Sources** : table des débuts d'année (Wikipédia, « Calendrier républicain français » — pages An I à XIV) ; codes de mois GEDCOM (gedcom.io, `cal-FRENCH_R`) ; adoption par la Convention le 24 novembre 1793 et abolition au 1er janvier 1806 (Hérodote.net ; napoleon.org pour le 1er janvier 1806).

## Gros fichier : Test.ged

`outils/generer_test_ged.py` produit `Test.ged` (graine fixe : fichier identique à chaque exécution) :
- 5 000 personnes **fictives** (noms et dates tirés au hasard), 1 799 familles, 10 générations d'ascendants (Sosa 1 à 1023) plus collatéraux et descendants ; remariages, divorces (après 1884), notes avec `CONT`/`CONC`, sources.
- GEDCOM 5.5.1, UTF-8, `LINEAGE-LINKED` ; communes **réelles** avec code INSEE (`Commune, code, Département, France`) ; dates républicaines (à partir du 24/11/1793) et juliennes (naissances en Russie) avec échappement de calendrier.
- Se relit tel quel dans l'application (Outils › Import) ; copie dans `app/src/test/resources/Test.ged`.

`GrosFichierTest` (JUnit) : import, renumérotation, anomalies, doublons, anciennes saisies, personnes isolées, trous généalogiques, alertes, suggestions, export, réimport (aucune date ne bouge) ; temps et tas JVM écrits dans la sortie (« MESURE_V159 »). **Les chiffres du tas JVM sont indicatifs : Android compte autrement ; seul un essai sur le téléphone fait foi.**

### Mesures (exécution de la CI GitHub, JVM de bureau, 29 novembre 2026)

| Opération (5 000 personnes, 86 748 lignes, 1 594 Ko) | Résultat |
|---|---|
| Import GEDCOM | 4,0 s |
| Renumérotation | 0,2 s |
| Anomalies de l'arbre / doublons / anciennes saisies / isolées / trous / alertes | 0,47 s / 0,93 s / 0,06 s / 0,01 s / 0,08 s / 0,09 s |
| Suggestions de recherche (toutes les personnes, 5 484 pistes) | 0,15 s |
| Export GEDCOM (1 781 Ko) | **7,7 s** |
| Réimport de l'export | 4,0 s |
| Tas JVM : avant / après import (modèle gardé en mémoire) | 9 Mo / 17 Mo (**+8 Mo**) |
| Dates lues | 557 républicaines, 39 juliennes, aucune date invalide |

Lecture honnête : la mémoire du modèle est modeste ; le point lent est l'**export** (7,7 s sur un poste de CI, recherches linéaires répétées dans la liste des personnes), à améliorer. Sur un téléphone, les temps seront plus longs (non mesurés).
