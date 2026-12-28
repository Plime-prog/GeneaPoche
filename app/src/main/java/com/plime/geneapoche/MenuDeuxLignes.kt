package com.plime.geneapoche

// v0.205 : repartition des pastilles du menu sur DEUX lignes (logique testee ; l affichage passe par BarreIcones depuis la v0.216).
// La premiere ligne recoit la moitie (arrondie au-dessus) des entrees.
fun repartirDeuxLignes(n: Int): Pair<Int, Int> = ((n + 1) / 2) to (n / 2)
