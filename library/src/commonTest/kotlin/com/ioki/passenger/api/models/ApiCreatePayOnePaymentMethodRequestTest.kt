package com.ioki.passenger.api.models

import com.ioki.passenger.api.test.models.createApiCreatePayOnePaymentMethodRequest
import kotlin.test.Test

internal class ApiCreatePayOnePaymentMethodRequestTest : IokiApiModelTest() {
    @Test
    fun serialization() {
        testModelCanBeConvertedToJsonString(
            apiCreatePayOnePaymentMethodRequestJson,
            createApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.CARD),
        )
        testJsonStringCanBeConvertedToModel(
            createApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.CARD),
            apiCreatePayOnePaymentMethodRequestJson,
        )
    }

    @Test
    fun serializationPaypal() {
        testModelCanBeConvertedToJsonString(
            apiCreatePayOnePaymentMethodRequestPaypalJson,
            createApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.PAYPAL),
        )
        testJsonStringCanBeConvertedToModel(
            createApiCreatePayOnePaymentMethodRequest(type = ApiPayOneType.PAYPAL),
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
