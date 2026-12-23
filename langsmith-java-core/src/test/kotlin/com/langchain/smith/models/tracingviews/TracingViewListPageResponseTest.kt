// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.tracingviews

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TracingViewListPageResponseTest {

    @Test
    fun create() {
        val tracingViewListPageResponse =
            TracingViewListPageResponse.builder()
                .addItem(
                    TracingView.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .agentId("agent_id")
                        .compiled("compiled")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .runtimeVersion(0L)
                        .source("source")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(tracingViewListPageResponse.items())
            .containsExactly(
                TracingView.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .agentId("agent_id")
                    .compiled("compiled")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .name("name")
                    .runtimeVersion(0L)
                    .source("source")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(tracingViewListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tracingViewListPageResponse =
            TracingViewListPageResponse.builder()
                .addItem(
                    TracingView.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .agentId("agent_id")
                        .compiled("compiled")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .runtimeVersion(0L)
                        .source("source")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedTracingViewListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tracingViewListPageResponse),
                jacksonTypeRef<TracingViewListPageResponse>(),
            )

        assertThat(roundtrippedTracingViewListPageResponse).isEqualTo(tracingViewListPageResponse)
    }
}
