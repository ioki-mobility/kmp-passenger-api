package com.ioki.passenger.api.test.models

import com.ioki.passenger.api.models.ApiRequestTokenRequest
import com.ioki.passenger.api.models.ApiVerificationChannelType

public fun createApiRequestTokenRequestClaim(
    claim: String = "",
    channel: ApiVerificationChannelType = ApiVerificationChannelType.UNSUPPORTED,
    code: String = "",
): ApiRequestTokenRequest.Claim = ApiRequestTokenRequest.Claim(claim = claim, channel = channel, code = code)

public fun createApiRequestTokenRequestSso(code: String = "", codeVerifier: String = ""): ApiRequestTokenRequest.Sso =
    ApiRequestTokenRequest.Sso(code = code, codeVerifier = codeVerifier)
