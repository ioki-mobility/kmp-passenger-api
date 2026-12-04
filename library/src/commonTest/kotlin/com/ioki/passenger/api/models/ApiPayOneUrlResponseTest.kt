package com.ioki.passenger.api.models

import kotlin.test.Test

internal class ApiPayOneUrlResponseTest : IokiApiModelTest() {
    @Test
    fun serialization() {
        testJsonStringCanBeConvertedToModel(
            ApiPayOneUrlResponse(url = "https://www.saferpay.com/vt2/api/register/card/abc"),
            apiPayOneUrlResponseJson,
        )
    }
}

private val apiPayOneUrlResponseJson =
    """
    {
      "url": "https://www.saferpay.com/vt2/api/register/card/abc"
    }
    """
