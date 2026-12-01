package com.ioki.passenger.api.models

import kotlin.test.Test

internal class ApiCreatePayonePaymentMethodRequestTest : IokiApiModelTest() {
    @Test
    fun serialization() {
        testModelCanBeConvertedToJsonString(
            apiCreatePayonePaymentMethodRequestJson,
            ApiCreatePayonePaymentMethodRequest(type = ApiPayoneType.CARD),
        )
        testJsonStringCanBeConvertedToModel(
            ApiCreatePayonePaymentMethodRequest(type = ApiPayoneType.CARD),
            apiCreatePayonePaymentMethodRequestJson,
        )
    }

    @Test
    fun serializationPaypal() {
        testModelCanBeConvertedToJsonString(
            apiCreatePayonePaymentMethodRequestPaypalJson,
            ApiCreatePayonePaymentMethodRequest(type = ApiPayoneType.PAYPAL),
        )
        testJsonStringCanBeConvertedToModel(
            ApiCreatePayonePaymentMethodRequest(type = ApiPayoneType.PAYPAL),
            apiCreatePayonePaymentMethodRequestPaypalJson,
        )
    }
}

private val apiCreatePayonePaymentMethodRequestJson =
    """
    {
      "payment_method_type": "card"
    }
    """

private val apiCreatePayonePaymentMethodRequestPaypalJson =
    """
    {
      "payment_method_type": "paypal"
    }
    """
