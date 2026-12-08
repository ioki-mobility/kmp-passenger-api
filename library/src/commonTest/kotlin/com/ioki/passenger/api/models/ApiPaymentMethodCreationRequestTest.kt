package com.ioki.passenger.api.models

import kotlin.test.Test

internal class ApiPaymentMethodCreationRequestTest : IokiApiModelTest() {
    @Test
    fun serializationMinimal() {
        val model =
            ApiPaymentMethodCreationRequest(
                paymentMethodType = "stripe",
                attached = true,
                details = ApiPaymentMethodCreationRequest.Details(
                    stripePaymentMethodId = null,
                    braintreeNonce = null,
                    paypalSecureElement = null,
                    wallet = null,
                    walletToken = null,
                ),
            )
        testJsonStringCanBeConvertedToModel(model, paymentMethodCreationRequestMinimal)
        testModelCanBeConvertedToJsonString(paymentMethodCreationRequestMinimal, model)
    }

    @Test
    fun serialization() {
        val model =
            ApiPaymentMethodCreationRequest(
                paymentMethodType = "stripe",
                attached = true,
                details = ApiPaymentMethodCreationRequest.Details(
                    stripePaymentMethodId = "stripe_method_id",
                    braintreeNonce = "braintree_nonce",
                    paypalSecureElement = "paypal_secure_element",
                    wallet = null,
                    walletToken = null,
                ),
            )
        testJsonStringCanBeConvertedToModel(model, paymentMethodCreationRequest)
        testModelCanBeConvertedToJsonString(paymentMethodCreationRequest, model)
    }

    @Test
    fun serializationPayOneGooglePay() {
        val model =
            ApiPaymentMethodCreationRequest(
                paymentMethodType = "payone",
                attached = false,
                details = ApiPaymentMethodCreationRequest.Details(
                    stripePaymentMethodId = null,
                    braintreeNonce = null,
                    paypalSecureElement = null,
                    wallet = "google_pay",
                    walletToken = "{\"signature\":\"abc\"}",
                ),
            )
        testJsonStringCanBeConvertedToModel(model, paymentMethodCreationRequestPayOneGooglePay)
        testModelCanBeConvertedToJsonString(paymentMethodCreationRequestPayOneGooglePay, model)
    }
}

private val paymentMethodCreationRequestMinimal =
    """
{
  "payment_method_type": "stripe",
  "attached": true,
  "details": {
  }
}
"""

private val paymentMethodCreationRequest =
    """
{
  "payment_method_type": "stripe",
  "attached": true,
  "details": {
    "stripe_payment_method_id": "stripe_method_id",
    "braintree_nonce": "braintree_nonce",
    "paypal_secure_element": "paypal_secure_element"
  }
}
"""

private val paymentMethodCreationRequestPayOneGooglePay =
    """
{
  "payment_method_type": "payone",
  "attached": false,
  "details": {
    "wallet": "google_pay",
    "wallet_token": "{\"signature\":\"abc\"}"
  }
}
"""
