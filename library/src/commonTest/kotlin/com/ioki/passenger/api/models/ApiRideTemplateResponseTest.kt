package com.ioki.passenger.api.models

import com.ioki.passenger.api.test.models.createApiPassengerResponse
import com.ioki.passenger.api.test.models.createApiRideTemplateResponse
import kotlin.test.Test

internal class ApiRideTemplateResponseTest : IokiApiModelTest() {
    @Test
    fun serialization() {
        testJsonStringCanBeConvertedToModel(
            expectedModel = createApiRideTemplateResponse(
                options = listOf(
                    ApiOption(slug = "wheelchair", value = AnyValue.BooleanValue(false)),
                    ApiOption(slug = "bahncard", value = AnyValue.BooleanValue(false)),
                    ApiOption(slug = "walker", value = AnyValue.BooleanValue(true)),
                    ApiOption(slug = "public_transport_ticket", value = AnyValue.BooleanValue(true)),
                    ApiOption(slug = "blue_badge", value = AnyValue.BooleanValue(true)),
                ),
                passengers = listOf(
                    createApiPassengerResponse(
                        type = "adult",
                        firstName = "John",
                        lastName = "Smith",
                        options = listOf(
                            ApiOption(slug = "wheelchair", value = AnyValue.BooleanValue(false)),
                            ApiOption(slug = "bahncard", value = AnyValue.BooleanValue(false)),
                            ApiOption(slug = "walker", value = AnyValue.BooleanValue(true)),
                            ApiOption(slug = "public_transport_ticket", value = AnyValue.BooleanValue(true)),
                            ApiOption(slug = "blue_badge", value = AnyValue.BooleanValue(true)),
                        ),
                    ),
                ),
            ),
            jsonString = rideTemplateResponse,
        )
    }

    @Test
    fun serializationMinimal() {
        testJsonStringCanBeConvertedToModel(
            expectedModel = createApiRideTemplateResponse(),
            jsonString = rideTemplateResponseMinimal,
        )
    }
}

private val rideTemplateResponse =
    """
{
  "options": [
    {
      "slug": "wheelchair",
      "value": false
    },
    {
      "slug": "bahncard",
      "value": false
    },
    {
      "slug": "walker",
      "value": true
    },
    {
      "slug": "public_transport_ticket",
      "value": true
    },
    {
      "slug": "blue_badge",
      "value": true
    }
  ],
  "passengers": [
    {
      "type": "adult",
      "first_name": "John",
      "last_name": "Smith",
      "options": [
        {
          "slug": "wheelchair",
          "value": false
        },
        {
          "slug": "bahncard",
          "value": false
        },
        {
          "slug": "walker",
          "value": true
        },
        {
          "slug": "public_transport_ticket",
          "value": true
        },
        {
          "slug": "blue_badge",
          "value": true
        }
      ]
    }
  ]
}
"""

private val rideTemplateResponseMinimal =
    """
{
  "options": [],
  "passengers": []
}
"""
