package com.ioki.passenger.api.test.models

import com.ioki.passenger.api.models.ApiOption
import com.ioki.passenger.api.models.ApiPassengerResponse
import com.ioki.passenger.api.models.ApiRideTemplateResponse

public fun createApiRideTemplateResponse(
    options: List<ApiOption> = emptyList(),
    passengers: List<ApiPassengerResponse> = emptyList(),
): ApiRideTemplateResponse = ApiRideTemplateResponse(
    options = options,
    passengers = passengers,
)
