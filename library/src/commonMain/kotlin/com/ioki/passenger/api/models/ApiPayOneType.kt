package com.ioki.passenger.api.models

import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

@Serializable(with = ApiPayOneTypeSerializer::class)
public enum class ApiPayOneType {
    @SerialName(value = "card")
    CARD,

    @SerialName(value = "paypal")
    PAYPAL,
    UNSUPPORTED,
}

internal object ApiPayOneTypeSerializer : KSerializer<ApiPayOneType> {
    override val descriptor = String.serializer().descriptor

    override fun serialize(encoder: Encoder, value: ApiPayOneType) {
        encoder.encodeString(
            when (value) {
                ApiPayOneType.CARD -> "card"
                ApiPayOneType.PAYPAL -> "paypal"
                ApiPayOneType.UNSUPPORTED -> "unsupported"
            },
        )
    }

    override fun deserialize(decoder: Decoder): ApiPayOneType = when (decoder.decodeString()) {
        "card" -> ApiPayOneType.CARD
        "paypal" -> ApiPayOneType.PAYPAL
        else -> ApiPayOneType.UNSUPPORTED
    }
}
