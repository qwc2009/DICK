pluginManagement {
    repositories {
        google()
        maven("https://maven.aliyun.com/repository/central")
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        maven("https://maven.aliyun.com/repository/central")
    }
}

rootProject.name = "MiuixGlassPrototype"
include(":app")
