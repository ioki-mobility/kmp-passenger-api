package com.ioki.passenger.api

import com.ioki.passenger.api.models.ApiBody
import com.ioki.passenger.api.models.ApiClientInfoResponse
import com.ioki.passenger.api.models.ApiVerificationChannelType
import com.ioki.passenger.api.result.SuccessData
import com.ioki.result.Result
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import io.ktor.utils.io.ByteReadChannel
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class MapSuccessTest {

    private val apiClientInfoResponse = ApiClientInfoResponse(
        distributionUrl = "https://example.com/distribution",
        termsOfServiceUrl = "https://example.com/terms",
        privacyPolicyUrl = "https://example.com/privacy",
        imprintUrl = "https://example.com/imprint",
        phoneNumberRequired = true,
        emailAddressRequired = false,
        helpUrl = "https://example.com/help",
        supportEmail = "support@example.com",
        supportWebsiteUrl = "https://example.com/support",
        supportPhoneNumber = "+1234567890",
        smsPhoneNumber = "+0987654321",
        preferredVerificationChannel = ApiVerificationChannelType.EMAIL,
        signInVerificationChannels = listOf(ApiVerificationChannelType.SMS),
        signUpVerificationChannels = listOf(ApiVerificationChannelType.SMS, ApiVerificationChannelType.EMAIL),
        ssoChannels = emptyList(),
    )

    @Test
    fun `mapSuccess returns Result with ApiClientInfoResponse`() = runTest {
        val content = ByteReadChannel(
            text = """
                {
                  "data": {
                    "distribution_url": "https://example.com/distribution",
                    "terms_of_service_url": "https://example.com/terms",
                    "privacy_policy_url": "https://example.com/privacy",
                    "imprint_url": "https://example.com/imprint",
                    "phone_number_required": true,
                    "email_address_required": false,
                    "help_url": "https://example.com/help",
                    "support_email": "support@example.com",
                    "support_website_url": "https://example.com/support",
                    "support_phone_number": "+1234567890",
                    "sms_support_number": "+0987654321",
                    "preferred_verification_channel": "email",
                    "signin_verification_channels": ["sms"],
                    "signup_verification_channels": ["sms", "email"],
                    "sso_channels": []
                  },
                  "meta": {
                    "page": 1,
                    "last_page": true
                  }
                }
            """.trimIndent(),
        )
        val fakeHttpClient = FakeHttpClient(HttpStatusCode.OK, content)
        val response = fakeHttpClient.get("https://127.0.0.1")

        val result = mapSuccess<ApiBody<ApiClientInfoResponse>, ApiClientInfoResponse>(response)

        result.shouldBeInstanceOf<Result.Success<SuccessData<ApiClientInfoResponse>>>()
        result.data.value shouldBe apiClientInfoResponse
        result.data.meta shouldBe ApiBody.Meta(1, true)
    }

    @Test
    fun `mapSuccess returns Result with ApiClientInfoResponse without ApiBody`() = runTest {
        val content = ByteReadChannel(
            text = """
                {
                  "distribution_url": "https://example.com/distribution",
                  "terms_of_service_url": "https://example.com/terms",
                  "privacy_policy_url": "https://example.com/privacy",
                  "imprint_url": "https://example.com/imprint",
                  "phone_number_required": true,
                  "email_address_required": false,
                  "help_url": "https://example.com/help",
                  "support_email": "support@example.com",
                  "support_website_url": "https://example.com/support",
                  "support_phone_number": "+1234567890",
                  "sms_support_number": "+0987654321",
                  "preferred_verification_channel": "email",
                  "signin_verification_channels": ["sms"],
                  "signup_verification_channels": ["sms", "email"],
                  "sso_channels": []
                }
            """.trimIndent(),
        )
        val fakeHttpClient = FakeHttpClient(HttpStatusCode.OK, content)
        val response = fakeHttpClient.get("https://127.0.0.1")

        val result = mapSuccess<ApiClientInfoResponse, ApiClientInfoResponse>(response)

        result.shouldBeInstanceOf<Result.Success<SuccessData<ApiClientInfoResponse>>>()
        result.data.value shouldBe apiClientInfoResponse
        result.data.meta shouldBe null
    }

    @Test
    fun `mapSuccess throws exception`() = runTest {
        val content = ByteReadChannel(
            text = """
                {
                  "data": null,
                  "meta": {
                    "page": 1,
                    "last_page": true
                  }
                }
            """.trimIndent(),
        )
        val fakeHttpClient = FakeHttpClient(HttpStatusCode.OK, content)
        val response = fakeHttpClient.get("https://127.0.0.1")

        shouldThrow<IllegalArgumentException> {
            mapSuccess<ApiBody<ApiClientInfoResponse?>, ApiClientInfoResponse>(response)
        }
    }
}
