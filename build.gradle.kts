@file:Suppress("UnstableApiUsage")

import org.gradle.api.tasks.testing.logging.TestExceptionFormat.SHORT
import org.gradle.api.tasks.testing.logging.TestLogEvent.FAILED
import org.gradle.api.tasks.testing.logging.TestLogEvent.PASSED
import org.gradle.api.tasks.testing.logging.TestLogEvent.SKIPPED
import org.gradle.api.tasks.testing.logging.TestLogEvent.STANDARD_ERROR

plugins {
    id("io.micronaut.library") version "4.5.4"
}

version = "0.0.1"
group = "com.example"

dependencies {
    annotationProcessor(mn.micronaut.serde.processor)
    annotationProcessor(mn.micronaut.http.validation)
    annotationProcessor(mn.micronaut.validation.processor)

    implementation(mn.micronaut.http.client)
    implementation(mn.micronaut.security.jwt)
    implementation(mn.micronaut.security.oauth2)
    implementation(mn.micronaut.serde.jackson)
    implementation(mn.micronaut.validation)
    runtimeOnly(mn.logback.classic)
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            useJUnitJupiter()
            dependencies {
                implementation(mn.assertj.core)
                implementation(mn.mockito.junit.jupiter)
                runtimeOnly(mn.logback.classic)
            }
            targets {
                all {
                    testTask.configure {
                        jvmArgs("-XX:+EnableDynamicAgentLoading")
                        testLogging {
                            events(FAILED, SKIPPED, PASSED, STANDARD_ERROR)
                            showExceptions = true
                            showCauses = true
                            exceptionFormat = SHORT
                        }
                    }
                }
            }
        }
    }
}

micronaut {
    testRuntime("junit5")
    processing {
        incremental(true)
        annotations("com.example.*")
    }
}
