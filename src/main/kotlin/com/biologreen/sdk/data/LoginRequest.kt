package com.biologreen.sdk.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Represents the JSON payload for a face login request.
 */
@JsonClass(generateAdapter = true)
data class LoginRequest(
    @Json(name = "image_base64")
    val imageBase64: String
)
