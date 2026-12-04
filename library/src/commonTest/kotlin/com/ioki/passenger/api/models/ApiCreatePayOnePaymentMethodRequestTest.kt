package com.ioki.passenger.api.models

import kotlin.test.Test

internal class ApiCreatePayOnePaymentMethodRequestTest : IokiApiModelTest() {
    @Test
    fun serialization() {
        testModelCanBeConvertedToJsonString(
            apiCreatePayOnePaymentMethodRequestJson,
            ApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.CARD),
        )
        testJsonStringCanBeConvertedToModel(
            ApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.CARD),
            apiCreatePayOnePaymentMethodRequestJson,
        )
    }

    @Test
    fun serializationPaypal() {
        testModelCanBeConvertedToJsonString(
            apiCreatePayOnePaymentMethodRequestPaypalJson,
            ApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.PAYPAL),
        )
        testJsonStringCanBeConvertedToModel(
            ApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.PAYPAL),
            apiCreatePayOnePaymentMethodRequestPaypalJson,
        )
    }
}

private val apiCreatePayOnePaymentMethodRequestJson =
    """
    {
      "payment_method_type": "card"
    }
    """

private val apiCreatePayOnePaymentMethodRequestPaypalJson =
    """
    {
      "payment_method_type": "paypal"
    }
    """
