package com.biologreen.sdk

import com.biologreen.sdk.data.FaceAuthResponse
import com.biologreen.sdk.data.LoginRequest
import com.biologreen.sdk.data.SignupRequest
import com.biologreen.sdk.exception.BioLogreenApiException
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.IOException
import java.util.Base64

/**
 * The main client for interacting with the BioLogreen API.
 * This class is the primary entry point for the SDK.
 *
 * @property apiKey Your secret API key for authentication.
 * @property baseUrl The base URL for the BioLogreen API. Defaults to the production URL.
 */
class BioLogreenClient(
    private val apiKey: String,
    private val baseUrl: String = "https://api.biologreen.com/v1"
) {

    private val httpClient = OkHttpClient()
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    /**
     * Registers a new user by their face.
     *
     * @param imageFile The image file of the user's face.
     * @param customFields An optional map of custom data to store with the user.
     * @return A [FaceAuthResponse] containing the new user's details.
     * @throws BioLogreenApiException if the API returns an error.
     * @throws IOException if a network or file reading error occurs.
     */
    suspend fun signupWithFace(imageFile: File, customFields: Map<String, Any>? = null): FaceAuthResponse {
        val imageBase64 = imageFileToBase64(imageFile)
        val requestBody = SignupRequest(imageBase64, customFields)
        val adapter = moshi.adapter(SignupRequest::class.java)
        val jsonBody = adapter.toJson(requestBody)
        return _post("/auth/signup-face", jsonBody)
    }

    /**
     * Authenticates an existing user by their face.
     *
     * @param imageFile The image file of the user's face.
     * @return A [FaceAuthResponse] containing the matched user's details.
     * @throws BioLogreenApiException if the API returns an error (e.g., face not found).
     * @throws IOException if a network or file reading error occurs.
     */
    suspend fun loginWithFace(imageFile: File): FaceAuthResponse {
        val imageBase64 = imageFileToBase64(imageFile)
        val requestBody = LoginRequest(imageBase64)
        val adapter = moshi.adapter(LoginRequest::class.java)
        val jsonBody = adapter.toJson(requestBody)
        return _post("/auth/login-face", jsonBody)
    }

    private suspend fun _post(endpoint: String, jsonBody: String): FaceAuthResponse {
        val request = Request.Builder()
            .url(baseUrl + endpoint)
            .header("X-API-KEY", apiKey)
            .post(jsonBody.toRequestBody("application/json".toMediaType()))
            .build()

        // Use withContext to perform network I/O on a background thread.
        return withContext(Dispatchers.IO) {
            val response = httpClient.newCall(request).execute()
            val responseBodyString = response.body?.string()

            if (!response.isSuccessful || responseBodyString == null) {
                val errorDetail = parseErrorDetail(responseBodyString)
                throw BioLogreenApiException(errorDetail, response.code)
            }

            val successAdapter = moshi.adapter(FaceAuthResponse::class.java)
            successAdapter.fromJson(responseBodyString)
                ?: throw IOException("Failed to parse successful response from API.")
        }
    }

    private fun parseErrorDetail(responseBody: String?): String {
        if (responseBody == null) return "Failed to read error response."
        return try {
            val errorAdapter = moshi.adapter<Map<String, Any>>(Map::class.java)
            val errorMap = errorAdapter.fromJson(responseBody)
            errorMap?.get("detail")?.toString() ?: "An unknown API error occurred."
        } catch (e: Exception) {
            responseBody // Return the raw string if it's not a JSON object
        }
    }

    private suspend fun imageFileToBase64(imageFile: File): String = withContext(Dispatchers.IO) {
        val bytes = imageFile.readBytes()
        Base64.getEncoder().encodeToString(bytes)
    }
}
