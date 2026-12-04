package com.ioki.passenger.api.test.models

import com.ioki.passenger.api.models.ApiCreatePayOnePaymentMethodRequest
import com.ioki.passenger.api.models.ApiPayOneType

public fun createApiCreatePayOnePaymentMethodRequest(
    type: ApiPayOneType = ApiPayOneType.UNSUPPORTED,
): ApiCreatePayOnePaymentMethodRequest = ApiCreatePayOnePaymentMethodRequest(
    type = type,
)
