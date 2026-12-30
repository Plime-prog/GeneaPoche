# Équivalences avec Heredis

Page de l'application : Paramétrages > Aide > « Équivalences avec Heredis » (`AidePremiersPas.kt`, `EQUIVALENCES_HEREDIS`). Elle aide un généalogiste habitué à Heredis à retrouver ses repères. **Aucune fonction de Heredis n'y est décrite au-delà des sources ci-dessous ; ce que GénéaPoche ne fait pas est écrit « Non disponible ».**

## Sources Heredis (consultées le 30 décembre 2026)

- Aide Heredis, « Comment sont structurées des données Heredis » : individus, unions, événements (individuels et d'union), événements majeurs et mineurs, sources attachées à l'événement, témoins, médias, notes.
  https://help.heredis.com/wp-content/uploads/kalins-pdf/singles/comment-sont-structurees-des-donnees-heredis.pdf
- Aide Heredis, « Numérotation généalogique » : Sosa-Stradonitz calculée automatiquement par Heredis.
  https://help.heredis.com/wp-content/uploads/kalins-pdf/singles/numerotation-genealogique.pdf
- Manuel Heredis 2000 (table des matières) : implexe, numérotation d'Aboville, numérotation lettrée dite Pélissier.
  https://telechargement1.heredis.com/manuels/Manuel-Heredis-2000.pdf
- Aide Heredis, « Créer le premier individu » : événements majeurs et mineurs, confidentialité d'un individu pour les impressions, exports et publications.
  https://help.heredis.com/wp-content/uploads/kalins-pdf/singles/creer-le-premier-individu.pdf
- Manuel Heredis 7 (table des matières) : arbres en éventail ou en roue ; Manuel Heredis 12 : recherche d'ancêtres en ligne.

## Tableau

| Heredis | GénéaPoche | Vérifié dans |
|---|---|---|
| Individu | Fiche d'une personne | `Modeles.kt` (`Personne`) |
| Union | Unions multiples, lettre d'union | `Unions.kt`, `Numerotation.kt` |
| Événements majeurs | Actes N, B, M, D, S | `Modeles.kt` |
| Événements mineurs ou personnalisés | Événements libres + champ profession | `Modeles.kt` (`EvenementLibre`) |
| Témoins | Témoins et signataires par acte | `Modeles.kt` (`temoinsN`…`signatairesS`) |
| Sources d'un événement | Onglet Sources, fiabilité 0 à 3 | `Sources.kt` |
| Notes | Notes libres, menu Notes | `Modeles.kt`, `Carnets.kt` |
| Recherches à effectuer | Manques, « 5 du jour » | `ManquesFiche.kt`, `RecherchesDuJour.kt` |
| Sosa-Stradonitz, d'Aboville | Numérotations calculées | `Numerotation.kt` |
| Pélissier | Non disponible | aucune occurrence dans le code |
| Implexe | Complétude | `Implexe.kt` |
| Éventail, descendance | Arbre > Éventail, Descendance | `Eventail.kt`, `ArbreDescendant.kt` |
| Médias | Non disponible | `Personne` n'a aucun champ média |
| Individu confidentiel | Non disponible | aucun indicateur dans le code |
| Recherche et sauvegarde en ligne | Non disponible (aucun accès Internet) | `AucuneConnexionTest` |
| GEDCOM | Import comparé, export, balises `_GP` | `ComparateurGedcom.kt`, `Export.kt` |

## À compléter plus tard

Les boucles Heredis (calendrier julien, format des communes) restent à vérifier avec un fichier Heredis réel (voir `docs/RESTE-A-FAIRE.md`).
