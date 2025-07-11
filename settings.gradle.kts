@file:Suppress("UnstableApiUsage")

rootProject.name = "micronaut-json-include-use-defaults"

val micronautVersion: String by settings

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
    versionCatalogs {
        create("mn") {
            from("io.micronaut.platform:micronaut-platform:${micronautVersion}")
        }
    }
}
