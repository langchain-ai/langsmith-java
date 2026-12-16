// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadListPageResponseTest {

    @Test
    fun create() {
        val threadListPageResponse =
            ThreadListPageResponse.builder()
                .addItem(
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
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(threadListPageResponse.items().getOrNull())
            .containsExactly(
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
            )
        assertThat(threadListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val threadListPageResponse =
            ThreadListPageResponse.builder()
                .addItem(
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
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedThreadListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(threadListPageResponse),
                jacksonTypeRef<ThreadListPageResponse>(),
            )

        assertThat(roundtrippedThreadListPageResponse).isEqualTo(threadListPageResponse)
    }
}
