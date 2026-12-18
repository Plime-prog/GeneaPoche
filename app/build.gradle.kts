plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.plime.geneapoche"
    compileSdk {
        version = release(37) { minorApiLevel = 1 }
    }

    defaultConfig {
        applicationId = "com.plime.geneapoche"
        minSdk = 26
        targetSdk = 36
        versionCode = 200
        versionName = "0.200"
        // v0.173 : banc d'essai sur emulateur (voir docs/BANC-EMULATEUR.md), hors APK livres.
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // DIAGNOSTIC TEMPORAIRE v0.200 : rapport texte du lint (relu par la CI, retire ensuite).
    lint {
        textReport = true
        textOutput = file("build/reports/lint-diag.txt")
    }

    signingConfigs {
        // v0.140 : cle de signature STABLE (depot) pour la signature par defaut.
        // Avant, la cle "debug" etait regeneree a chaque build de la CI : chaque
        // version avait une signature differente et Android refusait la mise a
        // jour (« conflit de package »). Les secrets GP_KEYSTORE restent prioritaires
        // pour la version release. Cle volontairement non secrete : appli
        // personnelle hors boutique ; voir docs/SIGNATURE.md.
        getByName("debug") {
            storeFile = file("geneapoche-signature.jks")
            storePassword = "geneapoche"
            keyAlias = "geneapoche"
            keyPassword = "geneapoche"
        }
        if (System.getenv("GP_KEYSTORE") != null) {
            create("release") {
                storeFile = file(System.getenv("GP_KEYSTORE")!!)
                storePassword = System.getenv("GP_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("GP_KEY_ALIAS")
                keyPassword = System.getenv("GP_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            // G2-13 : R8 actif en release (minification + retrait des
            // ressources inutilisees), regles minimales dans proguard-rules.pro.
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            // G1-03 : cle de signature dans les secrets GitHub (GP_KEYSTORE...).
            // Tant que les secrets n existent pas, repli sur la cle debug (APK installable, non debuggable).
            signingConfig = if (System.getenv("GP_KEYSTORE") != null) {
                signingConfigs.getByName("release")
            } else {
                signingConfigs.getByName("debug")
            }
        }
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2026.11.01")
    implementation(composeBom)
    // G2-14 : dependances alignees sur le BOM Compose 2026.11.01 (bump Dependabot).
    implementation("androidx.core:core-ktx:1.19.1")
    implementation("androidx.activity:activity-compose:1.10.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.9.4")
    // G2-07 : viewModel() pour porter l etat (survit a la rotation).
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    // G3-17 : classes de taille de fenetre (paysage, tablettes).
    implementation("androidx.compose.material3:material3-window-size-class")
    implementation("androidx.compose.material:material-icons-core")
    // G3-05 : ecran de demarrage aux couleurs de l application.
    implementation("androidx.core:core-splashscreen:1.2.0")
    // G2-10 : tests unitaires JVM.
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20260814")
    // v0.173 : banc d'essai emulateur (uniquement dans l'APK de test, jamais dans l'application).
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test.uiautomator:uiautomator:2.4.1")
}

// DIAGNOSTIC TEMPORAIRE v0.200 : recopie le rapport lint dans les resultats de test (affiches par la CI).
val diagLint = tasks.register("diagLint") {
    doLast {
        val f = file("build/reports/lint-diag.txt")
        val sortie = file("build/test-results/diag-lint.txt")
        sortie.parentFile.mkdirs()
        val dir = file("build/reports")
        val lignes = mutableListOf<String>()
        dir.walkTopDown().take(0).forEach { lignes.add("FICHIER " + it.relativeTo(dir).path + " " + it.length()) }
        val xml = file("build/reports/lint-results-debug.xml")
        if (false) xml.readLines().filter { it.contains("severity=\"Error\"") || it.contains("message=") || it.contains("file=") }.take(40).forEach { lignes.add(it.trim().take(300)) }
        val tx = file("build/reports/lint-results-debug.txt")
        if (tx.exists()) {
            val l = tx.readLines()
            l.forEachIndexed { i, t -> if (t.contains("Error:") || t.contains("errors,")) { lignes.add("ERR " + t.trim().take(300)); if (i + 1 < l.size) lignes.add("ERR2 " + l[i + 1].trim().take(200)) } }
            l.takeLast(3).forEach { lignes.add("FIN " + it.trim().take(200)) }
        }
        sortie.writeText(lignes.joinToString("\n") { "MESURE_V159 LINT " + it })
    }
}
tasks.matching { it.name == "lintDebug" }.configureEach { finalizedBy(diagLint) }
