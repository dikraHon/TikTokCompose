pluginManagement {
    repositories {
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
        google()
        mavenCentral()
    }
}

rootProject.name = "TikTokCompose"
include(":app")
include(":keyboardDikra")
include(":showCodeAndroidDikra")
include(":riveExample")
include(":hazeEffects")
include(":daggerVisualizer")
include(":domain")
include(":data")
include(":core")
include(":navigation")
include(":feature:movies")
include(":feature:menu")
include(":feature:moviedetails")
include(":feature:daggervisualizer")
include(":di")
include(":shimmerSkeleton")
