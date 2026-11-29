# Repères généalogiques (v0.154, vérifiés en v0.156)

> Chaque repère daté ou chiffré est documenté, avec ses sources, dans [`SOURCES-HISTOIRE.md`](SOURCES-HISTOIRE.md). Ce qui n'a pas pu être confirmé a été retiré.

GénéaPoche embarque, **en local et hors ligne**, deux sortes de repères pour comprendre la vie d'une personne. Rien n'est téléchargé ni envoyé.

## 1. Repères datés (genre « genea »)

Ajoutés à `EvenementsHistoriques` (`Histoire.kt`) : édit de février 1556, concile de Trente (1563), déclaration de 1639, ordonnance d'avril 1667, loi du 20 septembre 1792, loi Jourdan (1798), Code civil (1804), abolition du divorce (1816), recensements nominatifs (1836), lois de 1872, Naquet (1884), 1889, 1905, 1907, 1913, 1933, 1938, ordonnance du 21 avril 1944, lois de 1965, 1970, 1972, 1974, 1997, 2006. Les jours non attestés par une source sont laissés vides (mois seul).

Ils apparaissent dans l'outil **Histoire** (couleur verte) mais **pas** dans la Biographie ni dans la chronologie d'une personne.

## 2. Repères calculés (bloc replié « Repères généalogiques » de la fiche)

`reperesGenealogiquesDe(p, personnes)` (`ReperesGenealogiques.kt`) produit des phrases à partir des dates de la personne, sans rien enregistrer :

- **Majorité civile** : 21 ans, puis 18 ans (loi du 5 juillet 1974).
- **Mariage sous la majorité matrimoniale** : 30 ans (H) / 25 ans (F) avant 1792 ; 21 ans de 1792 à 1804 ; 25 ans (H) / 21 ans (F) de 1804 à 1907 ; 21 ans ensuite, 18 ans à partir de 1974. En dessous, le consentement des parents était requis.
- **Conscription (hommes)** : classe = année des 20 ans ; inscription et tirage au sort jusqu'à la loi du 21 mars 1905, service obligatoire ensuite.
- **Recensements nominatifs** : tous les 5 ans de 1836 à 1936 (1871 reporté à 1872, aucun en 1916).
- **Veuvage d'une femme** : délai de viduité (Code civil, art. 228 : dix mois révolus en 1804, 300 jours depuis 1919).

## Service militaire

Durée légale du service actif **en vigueur l'année des 20 ans** de l'homme, à titre indicatif (les classes exactes concernées par les lois de 1923, 1928 et 1935 ne sont pas confirmées ; dispenses et maintiens ont fait varier la durée réelle) : 5 ans (1798), 6 ans (1818), 7 ans (1832), 5 ans (Niel 1868, puis 1872 avec 1 an pour la moitié du contingent), 3 ans (1889), 2 ans (1905), 3 ans (1913), 18 mois (1923), 1 an (1928), 2 ans (1935), 12 mois (1946), 18 mois (1950), 16 mois (1965), 12 mois (1970), 10 mois (1992), fin en 1997. Pour 1870, 1914, 1939 et l'Algérie, la fiche indique l'âge au début de la guerre et sa durée, **sans** affirmer d'âge de mobilisation (sources divergentes).

## Limites

Les règles varient selon les époques, les coutumes et les régions ; ce sont des **indications**, à vérifier dans les sources. Les dates et âges calculés restent signalés comme tels. Les repères locaux par département (champ `depts`) sont possibles pour de futurs ajouts.
