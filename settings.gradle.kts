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

rootProject.name = "EDiary"
include(":app")
include(":core:model")
include(":core:style")
include(":core:ui")
include(":data:repository")
include(":data:database")
include(":data:network")
include(":core:common")
include(":data:datastore")
include(":feature:home")
include(":feature:diaryScroll")
include(":feature:summary")
include(":feature:setting")
include(":feature:edit")
