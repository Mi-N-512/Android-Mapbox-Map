pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }


    plugins {
        id("com.android.application") version "8.8.2"
        id("org.jetbrains.kotlin.android") version "1.7.20"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("https://api.mapbox.com/downloads/v2/releases/maven")
        }
    }
}

rootProject.name = "Android-Mapbox-Map"
include(":app")
