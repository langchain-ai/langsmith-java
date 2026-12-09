// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sessions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionDeleteManyResponseTest {

    @Test
    fun create() {
        val sessionDeleteManyResponse =
            SessionDeleteManyResponse.builder()
                .addStatus(
                    SessionDeleteManyResponse.Status.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(SessionDeleteManyResponse.Status.InnerStatus.DELETED)
                        .description("description")
                        .build()
                )
                .build()

        assertThat(sessionDeleteManyResponse.statuses())
            .containsExactly(
                SessionDeleteManyResponse.Status.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .status(SessionDeleteManyResponse.Status.InnerStatus.DELETED)
                    .description("description")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sessionDeleteManyResponse =
            SessionDeleteManyResponse.builder()
                .addStatus(
                    SessionDeleteManyResponse.Status.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(SessionDeleteManyResponse.Status.InnerStatus.DELETED)
                        .description("description")
                        .build()
                )
                .build()

        val roundtrippedSessionDeleteManyResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sessionDeleteManyResponse),
                jacksonTypeRef<SessionDeleteManyResponse>(),
            )

        assertThat(roundtrippedSessionDeleteManyResponse).isEqualTo(sessionDeleteManyResponse)
    }
}
