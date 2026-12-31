package com.plime.geneapoche

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

// v0.133 : numero de version REEL de l'application installee (versionName du
// build). Remplace le texte "Version 0.107" ecrit en dur, reste affiche depuis
// la v0.107 quelle que soit la version installee.
@Suppress("DEPRECATION")
fun versionApplication(ctx: Context): String = try {
    val info = if (Build.VERSION.SDK_INT >= 33) {
        ctx.packageManager.getPackageInfo(ctx.packageName, PackageManager.PackageInfoFlags.of(0L))
    } else {
        ctx.packageManager.getPackageInfo(ctx.packageName, 0)
    }
    info.versionName ?: "?"
} catch (e: Exception) {
    "?"
}

// v0.242 : nom des fichiers exportes = version + nombre de personnes
// (exemple : "0.236" et 210 personnes -> "v0236-210.gpbak"). Pour une branche,
// le nombre de personnes exportees n'est pas connu a ce stade : suffixe
// "-branche" a la place (exemple : "v0236-branche.ged").
fun nomFichierExport(version: String, nbPersonnes: Int?, extension: String, suffixe: String? = null): String {
    val v = "v" + version.filter { it.isDigit() }.ifEmpty { "0" }
    val milieu = if (nbPersonnes != null) "-" + nbPersonnes else ""
    val fin = if (suffixe != null) "-" + suffixe else ""
    return v + milieu + fin + "." + extension
}
