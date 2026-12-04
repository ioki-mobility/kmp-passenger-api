package com.ioki.passenger.api.models

import kotlinx.serialization.Serializable

@Serializable
public data class ApiRideTemplateResponse(val options: List<ApiOption>, val passengers: List<ApiPassengerResponse>)
