import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm") version "1.9.21"
}

group = "com.biologreen.sdk"
version = "0.1.0"

repositories {
    mavenCentral()
}

dependencies {
    // Coroutines for modern asynchronous programming
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")

    // OkHttp for reliable HTTP requests
    implementation("com.squareup.okhttp3:okhttp:4.12.0")

    // Moshi for modern, Kotlin-first JSON serialization
    implementation("com.squareup.moshi:moshi-kotlin:1.15.0")
    
    // Testing dependencies (optional but good practice)
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

tasks.withType<KotlinCompile> {
    kotlinOptions.jvmTarget = "1.8"
}
