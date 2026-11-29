# Numérotation dans GénéaPoche

- **Sosa-Stradonitz** (ascendants du de cujus) : père = 2n, mère = 2n+1.
- **d'Aboville** (descendants) : l'enfant k de la personne « x » porte « x.k », rangé par année de naissance.
- **Conjoints (v0.155)** : un conjoint non apparenté porte le numéro de son conjoint suivi d'une **lettre d'union**, `a` pour la 1re union, `b` pour la 2e, etc. Exemple : `6.2.4b` = 2e conjoint de la personne `6.2.4` (4e enfant du 2e enfant de l'ancêtre n° 6). Il est classé juste après son conjoint et avant les enfants de celui-ci. Aucune recherche n'est proposée pour lui.

## Ce système existe-t-il ailleurs ?

Pas exactement. Les systèmes classiques ne numérotent pas les conjoints par une lettre derrière le numéro :

- **Sosa-Stradonitz** donne un numéro Sosa au conjoint (celui de l'homme + 1 pour sa femme).
- **d'Aboville** ne numérote pas les conjoints ; dans certaines variantes une lettre (a, b…) distingue les **mariages** d'une même personne pour classer les enfants.
- **Beruck** est le seul à traiter explicitement les conjoints extérieurs à la famille (« alliés ») : le numéro de la moitié suivi de « & » et de l'initiale.

La convention `6.2.4b` est donc une adaptation proche de la variante à lettres de d'Aboville. Explication des systèmes de numérotation (Geneawiki) : https://fr.geneawiki.com/wiki/Numérotation


## v0.156

- La numérotation est recalculée à chaque ouverture de l'application (avant : seulement après une modification de liens).
- Les conjoints numérotés par lettre sont affichés sur les cartes et les fiches, mais **absents** de la liste d'Aboville et des Branches (ils restent dans A-Z et Autres).


## v0.157

Les menus « Aboville » et « Branches » de l'onglet Personnes sont supprimés : le menu Sosa donne accès, Sosa par Sosa, aux latéraux et descendants (numéros d'Aboville), conjoints exclus.


## v0.158

Le menu « Sosa » devient « Aboville » : chaque ancêtre se déplie sur place (conjoints puis enfants, récursivement).
