plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-library`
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
    implementation(project(":logger"))
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.1")
}
