package com.biologreen.sdk.exception

import java.io.IOException

/**
 * A custom exception to represent specific errors returned from the BioLogreen API.
 *
 * @param message A descriptive error message from the API.
 * @param statusCode The HTTP status code of the failed response.
 */
class BioLogreenApiException(
    override val message: String,
    val statusCode: Int
) : IOException(message)
