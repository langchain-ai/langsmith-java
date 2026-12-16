// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadListResponseTest {

    @Test
    fun create() {
        val threadListResponse =
            ThreadListResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agent(
                    ThreadListResponse.Agent.builder()
                        .id("11111111-1111-1111-1111-111111111111")
                        .name("Research Assistant")
                        .build()
                )
                .agentId("11111111-1111-1111-1111-111111111111")
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .hasInterrupts(false)
                .lastMessage(
                    ThreadListResponse.LastMessage.builder()
                        .content("Sure, I can help with that.")
                        .type(ThreadListResponse.LastMessage.Type.AI)
                        .build()
                )
                .metadata(
                    ThreadListResponse.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .stateUpdatedAt(OffsetDateTime.parse("2026-01-15T09:31:00Z"))
                .status(ThreadListResponse.Status.IDLE)
                .title("Quarterly report draft")
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        assertThat(threadListResponse.id()).contains("22222222-2222-2222-2222-222222222222")
        assertThat(threadListResponse.agent())
            .contains(
                ThreadListResponse.Agent.builder()
                    .id("11111111-1111-1111-1111-111111111111")
                    .name("Research Assistant")
                    .build()
            )
        assertThat(threadListResponse.agentId()).contains("11111111-1111-1111-1111-111111111111")
        assertThat(threadListResponse.createdAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
        assertThat(threadListResponse.hasInterrupts()).contains(false)
        assertThat(threadListResponse.lastMessage())
            .contains(
                ThreadListResponse.LastMessage.builder()
                    .content("Sure, I can help with that.")
                    .type(ThreadListResponse.LastMessage.Type.AI)
                    .build()
            )
        assertThat(threadListResponse.metadata())
            .contains(
                ThreadListResponse.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(threadListResponse.stateUpdatedAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:31:00Z"))
        assertThat(threadListResponse.status()).contains(ThreadListResponse.Status.IDLE)
        assertThat(threadListResponse.title()).contains("Quarterly report draft")
        assertThat(threadListResponse.updatedAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val threadListResponse =
            ThreadListResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agent(
                    ThreadListResponse.Agent.builder()
                        .id("11111111-1111-1111-1111-111111111111")
                        .name("Research Assistant")
                        .build()
                )
                .agentId("11111111-1111-1111-1111-111111111111")
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .hasInterrupts(false)
                .lastMessage(
                    ThreadListResponse.LastMessage.builder()
                        .content("Sure, I can help with that.")
                        .type(ThreadListResponse.LastMessage.Type.AI)
                        .build()
                )
                .metadata(
                    ThreadListResponse.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .stateUpdatedAt(OffsetDateTime.parse("2026-01-15T09:31:00Z"))
                .status(ThreadListResponse.Status.IDLE)
                .title("Quarterly report draft")
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        val roundtrippedThreadListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(threadListResponse),
                jacksonTypeRef<ThreadListResponse>(),
            )

        assertThat(roundtrippedThreadListResponse).isEqualTo(threadListResponse)
    }
}
