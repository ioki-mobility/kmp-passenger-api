package com.ioki.passenger.api.models

import com.ioki.passenger.api.test.models.createApiRequestTokenRequestClaim
import com.ioki.passenger.api.test.models.createApiRequestTokenRequestSso
import kotlin.test.Test

internal class ApiRequestTokenRequestTest : IokiApiModelTest() {
    @Test
    fun serializationClaim() {
        testModelCanBeConvertedToJsonString(
            claimRequestTokenRequest,
            createApiRequestTokenRequestClaim(
                claim = "+491601234567",
                channel = ApiVerificationChannelType.SMS,
                code = "123456",
            ),
        )
    }

    @Test
    fun serializationSso() {
        testModelCanBeConvertedToJsonString(
            ssoRequestTokenRequest,
            createApiRequestTokenRequestSso(
                code = "abc123",
                codeVerifier = "verifier456",
            ),
        )
    }
}

private val claimRequestTokenRequest =
    """
{
  "claim": "+491601234567",
  "channel": "sms",
  "code": "123456"
}
"""

private val ssoRequestTokenRequest =
    """
{
  "code": "abc123",
  "code_verifier": "verifier456"
}
"""
