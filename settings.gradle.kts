pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        // Miroir officiel Google de Maven Central : Maven Central (repo.maven.apache.org)
        // repond parfois 429 Too Many Requests aux runners GitHub (runs banc 27, 28, 30).
        maven("https://maven-central.storage-download.googleapis.com/maven2")
        mavenCentral()
    }
}

rootProject.name = "GeneaPoche"
include(":app")
