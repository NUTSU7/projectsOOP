plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-library`
    kotlin("plugin.serialization") version "2.1.20"
}

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1")
}
