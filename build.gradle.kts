import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import com.vanniktech.maven.publish.SonatypeHost

plugins {
    kotlin("jvm") version "1.9.21"
    id("com.vanniktech.maven.publish") version "0.29.0" // Use the latest version; check https://github.com/vanniktech/gradle-maven-publish-plugin/releases for updates
}

group = "io.github.atuhurrasolomon"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.moshi:moshi-kotlin:1.15.0")
    testImplementation(kotlin("test"))
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
}

tasks.withType<KotlinCompile> {
    kotlinOptions.jvmTarget = "17"
}

mavenPublishing {
    coordinates(group.toString(), "biologreen-kotlin-sdk", version.toString())

    // Configure publishing to the new Sonatype Central Portal
    publishToMavenCentral(SonatypeHost.CENTRAL_PORTAL, automaticRelease = true) // Set automaticRelease = true for auto-publish after validation; set to false for manual approval via the portal UI

    // Enable signing (required for Maven Central)
    signAllPublications()

    // Add the required metadata for Maven Central
    pom {
        name.set("BioLogreen Kotlin SDK")
        description.set("The official Kotlin SDK for the Bio-Logreen Facial Authentication API.")
        url.set("https://github.com/AtuhurraSolomon/biologreen-kotlin-sdk")
        inceptionYear.set("2024") // Adjust if needed
        licenses {
            license {
                name.set("The MIT License")
                url.set("http://www.opensource.org/licenses/mit-license.php")
            }
        }
        developers {
            developer {
                id.set("atuhurrasolomon")
                name.set("Atuhurra Solomon")
                email.set("atuhurrasolomon47@gmail.com")
            }
        }
        scm {
            url.set("https://github.com/AtuhurraSolomon/biologreen-kotlin-sdk")
            connection.set("scm:git:git://github.com/AtuhurraSolomon/biologreen-kotlin-sdk.git")
            developerConnection.set("scm:git:ssh://github.com/AtuhurraSolomon/biologreen-kotlin-sdk.git")
        }
    }
}

tasks.test {
    useJUnitPlatform()
}

tasks.wrapper {
    gradleVersion = "8.14.3" // Use a recent stable version
    distributionType = Wrapper.DistributionType.ALL
}