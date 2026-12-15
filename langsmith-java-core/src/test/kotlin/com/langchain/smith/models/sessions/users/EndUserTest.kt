// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sessions.users

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EndUserTest {

    @Test
    fun create() {
        val endUser =
            EndUser.builder()
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .traits(JsonValue.from(mapOf<String, Any>()))
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .userId("user_id")
                .build()

        assertThat(endUser.createdAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(endUser._traits()).isEqualTo(JsonValue.from(mapOf<String, Any>()))
        assertThat(endUser.updatedAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(endUser.userId()).isEqualTo("user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val endUser =
            EndUser.builder()
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .traits(JsonValue.from(mapOf<String, Any>()))
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .userId("user_id")
                .build()

        val roundtrippedEndUser =
            jsonMapper.readValue(jsonMapper.writeValueAsString(endUser), jacksonTypeRef<EndUser>())

        assertThat(roundtrippedEndUser).isEqualTo(endUser)
    }
}
