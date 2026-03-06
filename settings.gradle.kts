pluginManagement {
    repositories {
        maven {
            url = uri("https://linphone.org/maven_repository")
        }
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven {
            url = uri("https://linphone.org/maven_repository")
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "VoipTester"
include(":app")
 