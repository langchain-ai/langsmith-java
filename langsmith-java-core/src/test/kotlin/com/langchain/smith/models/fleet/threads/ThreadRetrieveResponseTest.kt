// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadRetrieveResponseTest {

    @Test
    fun create() {
        val threadRetrieveResponse =
            ThreadRetrieveResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agent(
                    ThreadRetrieveResponse.Agent.builder()
                        .id("11111111-1111-1111-1111-111111111111")
                        .name("Research Assistant")
                        .build()
                )
                .agentId("11111111-1111-1111-1111-111111111111")
                .config(
                    ThreadRetrieveResponse.Config.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .error(JsonValue.from(mapOf<String, Any>()))
                .hasInterrupts(false)
                .interrupts(
                    ThreadRetrieveResponse.Interrupts.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .metadata(
                    ThreadRetrieveResponse.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .sandbox(
                    ThreadRetrieveResponse.Sandbox.builder()
                        .sandboxSlug("sandbox-abc123")
                        .scope(ThreadRetrieveResponse.Sandbox.Scope.AGENT)
                        .status(ThreadRetrieveResponse.Sandbox.Status.READY)
                        .build()
                )
                .stateTooLarge(false)
                .stateUpdatedAt(OffsetDateTime.parse("2026-01-15T09:31:00Z"))
                .status(ThreadRetrieveResponse.Status.IDLE)
                .threadId("22222222-2222-2222-2222-222222222222")
                .title("Quarterly report draft")
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .values(
                    ThreadRetrieveResponse.Values.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .build()

        assertThat(threadRetrieveResponse.id()).contains("22222222-2222-2222-2222-222222222222")
        assertThat(threadRetrieveResponse.agent())
            .contains(
                ThreadRetrieveResponse.Agent.builder()
                    .id("11111111-1111-1111-1111-111111111111")
                    .name("Research Assistant")
                    .build()
            )
        assertThat(threadRetrieveResponse.agentId())
            .contains("11111111-1111-1111-1111-111111111111")
        assertThat(threadRetrieveResponse.config())
            .contains(
                ThreadRetrieveResponse.Config.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(threadRetrieveResponse.createdAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
        assertThat(threadRetrieveResponse._error()).isEqualTo(JsonValue.from(mapOf<String, Any>()))
        assertThat(threadRetrieveResponse.hasInterrupts()).contains(false)
        assertThat(threadRetrieveResponse.interrupts())
            .contains(
                ThreadRetrieveResponse.Interrupts.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(threadRetrieveResponse.metadata())
            .contains(
                ThreadRetrieveResponse.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(threadRetrieveResponse.sandbox())
            .contains(
                ThreadRetrieveResponse.Sandbox.builder()
                    .sandboxSlug("sandbox-abc123")
                    .scope(ThreadRetrieveResponse.Sandbox.Scope.AGENT)
                    .status(ThreadRetrieveResponse.Sandbox.Status.READY)
                    .build()
            )
        assertThat(threadRetrieveResponse.stateTooLarge()).contains(false)
        assertThat(threadRetrieveResponse.stateUpdatedAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:31:00Z"))
        assertThat(threadRetrieveResponse.status()).contains(ThreadRetrieveResponse.Status.IDLE)
        assertThat(threadRetrieveResponse.threadId())
            .contains("22222222-2222-2222-2222-222222222222")
        assertThat(threadRetrieveResponse.title()).contains("Quarterly report draft")
        assertThat(threadRetrieveResponse.updatedAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
        assertThat(threadRetrieveResponse.values())
            .contains(
                ThreadRetrieveResponse.Values.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val threadRetrieveResponse =
            ThreadRetrieveResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agent(
                    ThreadRetrieveResponse.Agent.builder()
                        .id("11111111-1111-1111-1111-111111111111")
                        .name("Research Assistant")
                        .build()
                )
                .agentId("11111111-1111-1111-1111-111111111111")
                .config(
                    ThreadRetrieveResponse.Config.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .error(JsonValue.from(mapOf<String, Any>()))
                .hasInterrupts(false)
                .interrupts(
                    ThreadRetrieveResponse.Interrupts.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .metadata(
                    ThreadRetrieveResponse.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .sandbox(
                    ThreadRetrieveResponse.Sandbox.builder()
                        .sandboxSlug("sandbox-abc123")
                        .scope(ThreadRetrieveResponse.Sandbox.Scope.AGENT)
                        .status(ThreadRetrieveResponse.Sandbox.Status.READY)
                        .build()
                )
                .stateTooLarge(false)
                .stateUpdatedAt(OffsetDateTime.parse("2026-01-15T09:31:00Z"))
                .status(ThreadRetrieveResponse.Status.IDLE)
                .threadId("22222222-2222-2222-2222-222222222222")
                .title("Quarterly report draft")
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .values(
                    ThreadRetrieveResponse.Values.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .build()

        val roundtrippedThreadRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(threadRetrieveResponse),
                jacksonTypeRef<ThreadRetrieveResponse>(),
            )

        assertThat(roundtrippedThreadRetrieveResponse).isEqualTo(threadRetrieveResponse)
    }
}
