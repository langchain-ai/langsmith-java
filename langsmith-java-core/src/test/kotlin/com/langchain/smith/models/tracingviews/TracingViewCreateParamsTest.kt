// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.tracingviews

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TracingViewCreateParamsTest {

    @Test
    fun create() {
        TracingViewCreateParams.builder()
            .compiled("compiled")
            .name("name")
            .source("source")
            .agentId("agent_id")
            .runtimeVersion(0L)
            .build()
    }

    @Test
    fun body() {
        val params =
            TracingViewCreateParams.builder()
                .compiled("compiled")
                .name("name")
                .source("source")
                .agentId("agent_id")
                .runtimeVersion(0L)
                .build()

        val body = params._body()

        assertThat(body.compiled()).isEqualTo("compiled")
        assertThat(body.name()).isEqualTo("name")
        assertThat(body.source()).isEqualTo("source")
        assertThat(body.agentId()).contains("agent_id")
        assertThat(body.runtimeVersion()).contains(0L)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TracingViewCreateParams.builder()
                .compiled("compiled")
                .name("name")
                .source("source")
                .build()

        val body = params._body()

        assertThat(body.compiled()).isEqualTo("compiled")
        assertThat(body.name()).isEqualTo("name")
        assertThat(body.source()).isEqualTo("source")
    }
}
