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

    @Test
    fun serializationWithoutUrl() {
        testJsonStringCanBeConvertedToModel(
            ApiPayOneUrlResponse(url = null),
            apiPayOneUrlResponseWithoutUrlJson,
        )
    }
}

private val apiPayOneUrlResponseJson =
    """
    {
      "url": "https://www.saferpay.com/vt2/api/register/card/abc"
    }
    """

private val apiPayOneUrlResponseWithoutUrlJson =
    """
    {
      "url": null
    }
    """
