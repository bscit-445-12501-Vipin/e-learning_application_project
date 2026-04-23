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

        //live streaming
        maven { url =uri("https://www.jitpack.io" )}
        maven { url =uri("https://storage.zego.im/maven") }
    }
}

rootProject.name = "ready4studyAdminPannel"
include(":app")
 