package com.ioki.passenger.api.test.models

import com.ioki.passenger.api.models.ApiOption
import com.ioki.passenger.api.models.ApiPassengerResponse

public fun createApiPassengerResponse(
    type: String = "",
    options: List<ApiOption> = emptyList(),
    firstName: String? = null,
    lastName: String? = null,
): ApiPassengerResponse = ApiPassengerResponse(
    type = type,
    options = options,
    firstName = firstName,
    lastName = lastName,
)
