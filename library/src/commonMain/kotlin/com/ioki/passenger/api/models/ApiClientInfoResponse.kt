package com.ioki.passenger.api.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class ApiClientInfoResponse(
    @SerialName(value = "distribution_url") val distributionUrl: String,
    @SerialName(value = "terms_of_service_url") val termsOfServiceUrl: String,
    @SerialName(value = "privacy_policy_url") val privacyPolicyUrl: String,
    @SerialName(value = "imprint_url") val imprintUrl: String?,
    @SerialName(value = "phone_number_required") val phoneNumberRequired: Boolean,
    @SerialName(value = "email_address_required") val emailAddressRequired: Boolean,
    @SerialName(value = "help_url") val helpUrl: String?,
    @SerialName(value = "support_email") val supportEmail: String?,
    @SerialName(value = "support_website_url") val supportWebsiteUrl: String?,
    @SerialName(value = "support_phone_number") val supportPhoneNumber: String?,
    @SerialName(value = "sms_support_number") val smsPhoneNumber: String?,
    @SerialName(value = "preferred_verification_channel")
    val preferredVerificationChannel: ApiVerificationChannelType?,
    @SerialName(value = "signin_verification_channels")
    val signInVerificationChannels: List<ApiVerificationChannelType>,
    @SerialName(value = "signup_verification_channels")
    val signUpVerificationChannels: List<ApiVerificationChannelType>,
    @SerialName(value = "sso_channels") val ssoChannels: List<SsoChannel>,
) {
    @Serializable
    public data class SsoChannel(
        val slug: String,
        @SerialName(value = "localized_label") val localizedLabel: String,
        val url: String,
    )
}
