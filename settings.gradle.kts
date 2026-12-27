pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()

        maven("https://maven.kikugie.dev/releases")
        maven("https://maven.kikugie.dev/snapshots")

        maven("https://maven.fabricmc.net")
    }
}

plugins {
    id("dev.kikugie.stonecutter") version providers.gradleProperty("stonecutter_version")
    id("dev.kikugie.loom-back-compat") version providers.gradleProperty("stonecutter_loom_version")
}

stonecutter {
    create(rootProject) {
        versions("26.2", "26.3", "26.4")
        vcsVersion = "26.3"
    }
}

dependencyResolutionManagement {
    versionCatalogs {
        create("libs")
    }
}

rootProject.name = "LegacySkyblock"