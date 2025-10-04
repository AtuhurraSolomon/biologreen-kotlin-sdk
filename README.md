# BioLogreen Kotlin SDK

The official Kotlin SDK for the BioLogreen Facial Authentication API.

This SDK provides a modern, concise, and idiomatic way for Kotlin developers to integrate face-based signup and login into their backend applications or native Android apps.

## Features

-   **Modern & Idiomatic:** Built with Kotlin-first principles.
-   **Asynchronous:** Uses Kotlin Coroutines (`suspend` functions) for non-blocking, efficient network calls.
-   **Type-Safe:** Leverages Kotlin's null safety and modern data classes.
-   **Reliable:** Built on industry-standard libraries like OkHttp and Moshi.
-   Handles API communication, JSON serialization, and error handling gracefully.

## Installation

This SDK is intended to be published to a Maven repository (like Maven Central). To include it in your project, add the following dependency to your `build.gradle.kts` file:

```kotlin
dependencies {
    implementation("io.github.atuhurrasolomon:biologreen-kotlin-sdk:1.0.0") // Use the latest version
}

Usage
All network-dependent methods are suspend functions and must be called from a coroutine or another suspend function.

Here is a basic example using runBlocking for a simple command-line application.

Kotlin

import com.biologreen.sdk.BioLogreenClient
import com.biologreen.sdk.data.FaceAuthResponse
import com.biologreen.sdk.exception.BioLogreenApiException
import kotlinx.coroutines.runBlocking
import java.io.File

fun main() = runBlocking { // Use a coroutine scope
    // 1. Create a client with a simple, clean constructor.
    // It's recommended to load your API key from environment variables.
    val client = BioLogreenClient(
        apiKey = "YOUR_SECRET_API_KEY",
        baseUrl = "http://localhost:8000/v1" // Optional, for local testing
    )

    try {
        // --- Example: Signing up a new user ---
        println("Attempting to sign up a new user...")
        val signupImage = File("path/to/user_signup_image.jpg")
        val customData = mapOf("plan" to "premium", "userId" to "user-123")

        val signupResponse: FaceAuthResponse = client.signupWithFace(signupImage, customData)

        println("Signup Successful!")
        println("New User ID: ${signupResponse.userId}")
        println("Is New User: ${signupResponse.isNewUser}")

        // --- Example: Logging in an existing user ---
        println("\nAttempting to log in the user...")
        val loginImage = File("path/to/user_login_image.jpg")

        val loginResponse: FaceAuthResponse = client.loginWithFace(loginImage)

        println("Login Successful!")
        println("User ID: ${loginResponse.userId}")

    } catch (e: BioLogreenApiException) {
        println("API Error: ${e.message} (Status Code: ${e.statusCode})")
    } catch (e: java.io.IOException) {
        println("Network or File Error: ${e.message}")
    }
}

API Reference

BioLogreenClient(apiKey: String, baseUrl: String)

Suspending Functions

These methods must be called from a coroutine (e.g., inside lifecycleScope.launch or another suspend fun).

suspend fun signupWithFace(imageFile: File, customFields: Map?): FaceAuthResponse: Registers a new user.

suspend fun loginWithFace(imageFile: File): FaceAuthResponse: Authenticates an existing user.

Contributing
Suggestions and contributions are welcome. Please open an issue or a pull request on the GitHub repository to suggest changes.

License
This SDK is licensed under the MIT License with The Commons Clause. See the LICENSE file for more details.