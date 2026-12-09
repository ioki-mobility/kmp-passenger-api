package com.ioki.passenger.api

import com.ioki.passenger.api.models.ApiAuthenticatedUserResponse
import com.ioki.passenger.api.models.ApiRequestTokenRequest
import com.ioki.passenger.api.models.ApiVerificationChannelType
import com.ioki.passenger.api.result.Error
import com.ioki.passenger.api.result.SuccessData
import com.ioki.passenger.api.result.value
import com.ioki.result.Result
import com.ioki.result.failureOrNull
import com.ioki.result.map
import com.ioki.result.mapFailure
import com.ioki.result.successOrNull
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.toByteArray
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.utils.io.ByteReadChannel
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class IokiServiceTest {

    @Test
    fun `getUser returns user successfully`() = runTest {
        val httpResult = ByteReadChannel(text = authenticatedUser)
        val iokiService = IokiService(
            accessTokenProvider = FakeAccessTokenProvider(),
            iokiHttpClient = FakeHttpClient(HttpStatusCode.OK, httpResult),
        )

        val user = iokiService.getUser()

        user.shouldBeInstanceOf<Result.Success<SuccessData<ApiAuthenticatedUserResponse>>>()
    }

    @Test
    fun `getUser returns ResultSuccess that I can map and mapFailure`() = runTest {
        val httpResult = ByteReadChannel(text = authenticatedUser)
        val iokiService = IokiService(
            accessTokenProvider = FakeAccessTokenProvider(),
            iokiHttpClient = FakeHttpClient(HttpStatusCode.OK, httpResult),
        )

        val user = iokiService.getUser()
            .map { (user, _) -> user.firstName }
            .mapFailure {
                when (it) {
                    is Error.Api.Generic -> "Generic error. Call backend for help!"
                    is Error.Api.Intercepted -> "Intercepted, don't show an error message."
                    is Error.Connectivity -> "He's Dead, Jim."
                    is Error.Generic -> "Client error? Fix me!"
                }
            }

        user.successOrNull() shouldBe "John"
    }

    @Test
    fun `getUser returns ResultSuccess`() = runTest {
        val httpResult = ByteReadChannel(text = authenticatedUser)
        val iokiService = IokiService(
            accessTokenProvider = FakeAccessTokenProvider(),
            iokiHttpClient = FakeHttpClient(HttpStatusCode.OK, httpResult),
        )

        val user = iokiService.getUser()

        when (user) {
            is Result.Failure<Error> -> error("Shouldn't be an error!")
            is Result.Success<SuccessData<ApiAuthenticatedUserResponse>> -> {
                user.value.firstName shouldBe "John"
            }
        }
    }

    @Test
    fun `getUser returns ResultFailure that I can map and mapFailure`() = runTest {
        val httpResult = ByteReadChannel.Empty
        val iokiService = IokiService(
            accessTokenProvider = FakeAccessTokenProvider(),
            iokiHttpClient = FakeHttpClient(HttpStatusCode.Unauthorized, httpResult),
        )

        val user = iokiService.getUser()
            .map { (user, _) -> user.firstName }
            .mapFailure {
                when (it) {
                    is Error.Api.Generic -> "Api error. We might got an error? ${it.errors}"
                    is Error.Api.Intercepted -> "Intercepted, don't show an error message."
                    is Error.Connectivity -> "He's Dead, Jim."
                    is Error.Generic -> "Client error? Fix me!"
                }
            }

        user.failureOrNull() shouldBe "Api error. We might got an error? []"
    }

    @Test
    fun `getUser throws HttpTimeoutException`() = runTest {
        val httpResult = ByteReadChannel.Empty
        val iokiService = IokiService(
            accessTokenProvider = FakeAccessTokenProvider(),
            iokiHttpClient = FakeHttpClient(
                statusCode = HttpStatusCode.ServiceUnavailable,
                content = httpResult,
                throws = HttpRequestTimeoutException("", null, null),
            ),
        )

        val user = iokiService.getUser()

        user.shouldBeInstanceOf<Result.Failure<Error.Connectivity>>()
    }

    @Test
    fun `requestApiToken with claim request posts claim channel and code without authorization`() = runTest {
        val client = FakeHttpClient(HttpStatusCode.Created, ByteReadChannel(text = requestTokenResponse))
        val iokiService = IokiService(
            accessTokenProvider = FakeAccessTokenProvider(accessToken = "token"),
            iokiHttpClient = client,
        )

        val result = iokiService.requestApiToken(
            ApiRequestTokenRequest.Claim(
                claim = "+491601234567",
                channel = ApiVerificationChannelType.SMS,
                code = "123456",
            ),
        )

        result.successOrNull()?.value?.token shouldBe "new-token"
        val sentRequest = (client.engine as MockEngine).requestHistory.first()
        sentRequest.method shouldBe HttpMethod.Post
        sentRequest.url.encodedPath shouldBe "/api/passenger/request_tokens"
        sentRequest.headers[HttpHeaders.Authorization].shouldBeNull()
        sentRequest.body.toByteArray().decodeToString() shouldBe
            """{"data":{"claim":"+491601234567","channel":"sms","code":"123456"}}"""
    }

    @Test
    fun `requestApiToken with sso request posts code and verifier without authorization`() = runTest {
        val client = FakeHttpClient(HttpStatusCode.Created, ByteReadChannel(text = requestTokenResponse))
        val iokiService = IokiService(
            accessTokenProvider = FakeAccessTokenProvider(accessToken = "token"),
            iokiHttpClient = client,
        )

        val result = iokiService.requestApiToken(
            ApiRequestTokenRequest.Sso(code = "abc123", codeVerifier = "verifier456"),
        )

        result.successOrNull()?.value?.token shouldBe "new-token"
        val sentRequest = (client.engine as MockEngine).requestHistory.first()
        sentRequest.method shouldBe HttpMethod.Post
        sentRequest.url.encodedPath shouldBe "/api/passenger/request_tokens"
        sentRequest.headers[HttpHeaders.Authorization].shouldBeNull()
        sentRequest.body.toByteArray().decodeToString() shouldBe
            """{"data":{"code":"abc123","code_verifier":"verifier456"}}"""
    }
}

private class FakeAccessTokenProvider(override var accessToken: String? = "") : AccessTokenProvider

private val requestTokenResponse = """
{
  "data": {
    "type": "request_token",
    "id": "rqt_1",
    "token": "new-token",
    "user_id": "usr_1"
  }
}
"""

private val authenticatedUser = """
{
  "data": {
    "id": "abc123",
    "first_name": "John",
    "last_name": "Doe",
    "phone_number": "+4912345",
    "phone_number_verified": true,
    "registered": true,
    "email_address": "john.doe@ioki.com",
    "email_address_verified": true,
    "email_address_newsletter": false,
    "email_address_receipt": true,
    "analytics_tracking":false,
    "current_terms_accepted": true,
    "minimum_age_confirmed": true,
    "referring_user_set": true,
    "referral_code": "IAMYOURFRIEND",
    "remaining_referrals": 5,
    "version": 2,
    "allow_marketing": false,
    "logpay_customer_set": false,
    "logpay_support_details": {
      "email": "test.ioki@logpay.com",
      "subject": "Declined payment",
      "body": "Your account is suspended"
    },
    "unique_customer_id": "IOKI42"
  }
}
"""
