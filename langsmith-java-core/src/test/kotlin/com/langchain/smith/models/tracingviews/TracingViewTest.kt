// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.tracingviews

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TracingViewTest {

    @Test
    fun create() {
        val tracingView =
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

        assertThat(tracingView.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(tracingView.agentId()).contains("agent_id")
        assertThat(tracingView.compiled()).isEqualTo("compiled")
        assertThat(tracingView.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(tracingView.name()).isEqualTo("name")
        assertThat(tracingView.runtimeVersion()).isEqualTo(0L)
        assertThat(tracingView.source()).isEqualTo("source")
        assertThat(tracingView.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tracingView =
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

        val roundtrippedTracingView =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tracingView),
                jacksonTypeRef<TracingView>(),
            )

        assertThat(roundtrippedTracingView).isEqualTo(tracingView)
    }
}
