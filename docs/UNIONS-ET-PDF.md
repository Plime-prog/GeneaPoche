# Unions multiples et sortie PDF (v0.158)

## Unions
- Une personne peut avoir plusieurs conjoints. Les champs de mariage historiques (date, heure, lieu, département) décrivent l'union avec le **conjoint principal** (le premier lié).
- Chaque autre union est décrite par une `InfoUnion` (date, heure, lieu, département, fin = divorce / annulation + date) rangée sur la personne et retrouvée par l'identifiant du conjoint. Le veuvage n'est pas saisi : il se déduit de la date de décès du conjoint.
- Un acte de mariage ou un ajout de mariage depuis la fiche, pour une personne qui a déjà un autre conjoint principal, range la nouvelle union dans `unions` sans toucher au premier mariage.
- GEDCOM : une famille (`FAM`) par couple, avec `MARR` (date, heure, lieu) de l'union réelle et `DIV` ou `ANUL` ; à l'import, mêmes règles.
- Sauvegarde `.gpbak` / JSON : champ `unions` (anciens fichiers lus sans changement).

## Veuvage (repères de la fiche)
Veuf ou veuve seulement si le conjoint est mort avant la personne (ou si elle vit encore) et si l'union n'a pas pris fin par divorce. Si une union suivante est datée : délai écoulé (dates exactes) ou écart en années (années seules) ; pour une femme remariée de 1804 à 2004, comparaison avec le délai de viduité de l'art. 228 du Code civil (dix mois révolus en 1804, 300 jours depuis 1919, voir `SOURCES-HISTOIRE.md`).

## PDF
Outils › PDF. Généré sur le téléphone (API Android `PdfDocument`), jamais envoyé : l'application n'a aucun accès réseau. Trois sorties : fiche individuelle, arbre (4 à 6 générations, A4 paysage), petit livre de famille (page de titre, chapitres par génération, récit biographique, observations, notes). Les personnes présumées vivantes sont masquées par défaut.
