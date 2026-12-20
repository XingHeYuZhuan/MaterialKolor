pluginManagement {
    repositories {
        maven { url = uri("https://maven.eazytec-cloud.com/nexus/repository/maven-public/") }
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        maven { url = uri("https://maven.eazytec-cloud.com/nexus/repository/maven-public/") }
    }
}

rootProject.name = "materialkolor-ohos"

include(":material-color-utilities")
include(":material-kolor-core")
include(":material-kolor-material3")
