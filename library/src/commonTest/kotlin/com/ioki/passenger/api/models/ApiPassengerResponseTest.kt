package com.ioki.passenger.api.models

import com.ioki.passenger.api.test.models.createApiPassengerResponse
import kotlin.test.Test

internal class ApiPassengerResponseTest : IokiApiModelTest() {
    @Test
    fun serialization() {
        testJsonStringCanBeConvertedToModel(
            expectedModel = createApiPassengerResponse(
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
            jsonString = passengerResponse,
        )
    }

    @Test
    fun serializationMinimal() {
        testJsonStringCanBeConvertedToModel(
            expectedModel = createApiPassengerResponse(type = "adult"),
            jsonString = passengerResponseMinimal,
        )
    }
}

private val passengerResponse =
    """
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
"""

private val passengerResponseMinimal =
    """
{
  "type": "adult",
  "options": []
}
"""
