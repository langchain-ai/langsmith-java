// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadUpdateResponseTest {

    @Test
    fun create() {
        val threadUpdateResponse =
            ThreadUpdateResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agentId("11111111-1111-1111-1111-111111111111")
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .metadata(
                    ThreadUpdateResponse.Metadata.builder()
                        .isPinned(true)
                        .isTestRun(true)
                        .readStatus(true)
                        .sandboxRecreatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .title("Quarterly report draft")
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        assertThat(threadUpdateResponse.id()).contains("22222222-2222-2222-2222-222222222222")
        assertThat(threadUpdateResponse.agentId()).contains("11111111-1111-1111-1111-111111111111")
        assertThat(threadUpdateResponse.createdAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
        assertThat(threadUpdateResponse.metadata())
            .contains(
                ThreadUpdateResponse.Metadata.builder()
                    .isPinned(true)
                    .isTestRun(true)
                    .readStatus(true)
                    .sandboxRecreatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(threadUpdateResponse.title()).contains("Quarterly report draft")
        assertThat(threadUpdateResponse.updatedAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val threadUpdateResponse =
            ThreadUpdateResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agentId("11111111-1111-1111-1111-111111111111")
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .metadata(
                    ThreadUpdateResponse.Metadata.builder()
                        .isPinned(true)
                        .isTestRun(true)
                        .readStatus(true)
                        .sandboxRecreatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .title("Quarterly report draft")
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        val roundtrippedThreadUpdateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(threadUpdateResponse),
                jacksonTypeRef<ThreadUpdateResponse>(),
            )

        assertThat(roundtrippedThreadUpdateResponse).isEqualTo(threadUpdateResponse)
    }
}
