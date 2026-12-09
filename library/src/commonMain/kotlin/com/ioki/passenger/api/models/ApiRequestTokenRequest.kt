package com.ioki.passenger.api.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

public sealed interface ApiRequestTokenRequest {
    @Serializable
    public data class Claim(val claim: String, val channel: ApiVerificationChannelType, val code: String) :
        ApiRequestTokenRequest

    @Serializable
    public data class Sso(val code: String, @SerialName(value = "code_verifier") val codeVerifier: String) :
        ApiRequestTokenRequest
}
