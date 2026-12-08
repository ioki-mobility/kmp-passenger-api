package com.ioki.passenger.api.test

import com.ioki.passenger.api.PayOneService
import com.ioki.passenger.api.models.ApiPayOneType
import com.ioki.passenger.api.models.ApiPayOneUrlResponse
import com.ioki.passenger.api.models.ApiPaymentMethodResponse
import com.ioki.passenger.api.result.ApiResult

public open class FakePayOneService : PayOneService {
    override suspend fun getPayOneUrl(paymentMethodType: ApiPayOneType): ApiResult<ApiPayOneUrlResponse> =
        error("Not overridden")

    override suspend fun createPayOnePaymentMethodFromGooglePayWallet(
        walletToken: String,
    ): ApiResult<ApiPaymentMethodResponse> = error("Not overridden")
}
