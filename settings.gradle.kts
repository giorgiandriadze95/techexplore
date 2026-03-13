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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Tech Explore"
include(":app")
include(":core:common")
include(":core:navigation")
include(":core:ui")
include(":features:login")
include(":features:child:childhome")
include(":features:parent:parenthome")
include(":core:network")
include(":features:parent:parentwishy")
