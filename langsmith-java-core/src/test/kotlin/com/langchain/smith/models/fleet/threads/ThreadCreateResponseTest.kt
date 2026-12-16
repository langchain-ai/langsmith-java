// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadCreateResponseTest {

    @Test
    fun create() {
        val threadCreateResponse =
            ThreadCreateResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agentId("11111111-1111-1111-1111-111111111111")
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .metadata(
                    ThreadCreateResponse.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .sandbox(
                    ThreadCreateResponse.Sandbox.builder()
                        .sandboxSlug("sandbox-abc123")
                        .scope(ThreadCreateResponse.Sandbox.Scope.AGENT)
                        .status(ThreadCreateResponse.Sandbox.Status.READY)
                        .build()
                )
                .status(ThreadCreateResponse.Status.IDLE)
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        assertThat(threadCreateResponse.id()).contains("22222222-2222-2222-2222-222222222222")
        assertThat(threadCreateResponse.agentId()).contains("11111111-1111-1111-1111-111111111111")
        assertThat(threadCreateResponse.createdAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
        assertThat(threadCreateResponse.metadata())
            .contains(
                ThreadCreateResponse.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(threadCreateResponse.sandbox())
            .contains(
                ThreadCreateResponse.Sandbox.builder()
                    .sandboxSlug("sandbox-abc123")
                    .scope(ThreadCreateResponse.Sandbox.Scope.AGENT)
                    .status(ThreadCreateResponse.Sandbox.Status.READY)
                    .build()
            )
        assertThat(threadCreateResponse.status()).contains(ThreadCreateResponse.Status.IDLE)
        assertThat(threadCreateResponse.updatedAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val threadCreateResponse =
            ThreadCreateResponse.builder()
                .id("22222222-2222-2222-2222-222222222222")
                .agentId("11111111-1111-1111-1111-111111111111")
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .metadata(
                    ThreadCreateResponse.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .sandbox(
                    ThreadCreateResponse.Sandbox.builder()
                        .sandboxSlug("sandbox-abc123")
                        .scope(ThreadCreateResponse.Sandbox.Scope.AGENT)
                        .status(ThreadCreateResponse.Sandbox.Status.READY)
                        .build()
                )
                .status(ThreadCreateResponse.Status.IDLE)
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        val roundtrippedThreadCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(threadCreateResponse),
                jacksonTypeRef<ThreadCreateResponse>(),
            )

        assertThat(roundtrippedThreadCreateResponse).isEqualTo(threadCreateResponse)
    }
}
