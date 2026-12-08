package com.ioki.passenger.api.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class ApiCreatePayOnePaymentMethodRequest(
    @SerialName(value = "payment_method_type")
    val type: ApiPayOneType,
)
