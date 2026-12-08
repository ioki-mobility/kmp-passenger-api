package com.ioki.passenger.api.models

import io.kotest.matchers.shouldBe
import kotlin.test.Test

internal class ApiPayOneTypeTest {
    internal class ApiPayOneTypeTestExtra {
        @Test
        fun allCasesAreTested() {
            ApiPayOneType.entries.size shouldBe ApiPayOneTypeSerializationTest.data().size
        }
    }

    internal class ApiPayOneTypeSerializationTest : IokiApiModelTest() {
        @Test
        fun testPayOneTypeSerialization() {
            data().forEach {
                val type = it[0] as ApiPayOneType
                val json = it[1] as String
                testJsonStringCanBeConvertedToModel(type, json)
            }
        }

        @Test
        fun unknownValueIsDeserializedAsUnsupported() {
            testJsonStringCanBeConvertedToModel(ApiPayOneType.UNSUPPORTED, "\"something_else\"")
        }

        companion object {
            fun data(): Collection<Array<Any>> = listOf(
                arrayOf(ApiPayOneType.CARD, "\"card\""),
                arrayOf(ApiPayOneType.PAYPAL, "\"paypal\""),
                arrayOf(ApiPayOneType.UNSUPPORTED, "\"unsupported\""),
            )
        }
    }
}
