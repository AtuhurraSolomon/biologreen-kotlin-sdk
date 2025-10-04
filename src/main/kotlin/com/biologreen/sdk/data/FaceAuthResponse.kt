package com.biologreen.sdk.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Represents the successful JSON response from the BioLogreen API.
 *
 * Using a data class provides useful methods like equals(), hashCode(), and toString() for free.
 * The @JsonClass annotation tells Moshi to generate an efficient adapter for this class.
 */
@JsonClass(generateAdapter = true)
data class FaceAuthResponse(
    @Json(name = "user_id")
    val userId: Int,

    @Json(name = "is_new_user")
    val isNewUser: Boolean,

    @Json(name = "custom_fields")
    val customFields: Map<String, Any>? = null
)
