package com.biologreen.sdk.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Represents the JSON payload for a face signup request.
 *
 * This will be serialized and sent as the body of the POST request.
 */
@JsonClass(generateAdapter = true)
data class SignupRequest(
    @Json(name = "image_base64")
    val imageBase64: String,

    @Json(name = "custom_fields")
    val customFields: Map<String, Any>? = null
)
