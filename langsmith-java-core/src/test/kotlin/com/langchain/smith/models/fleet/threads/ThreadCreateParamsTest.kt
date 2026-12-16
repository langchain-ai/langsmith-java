// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.langchain.smith.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadCreateParamsTest {

    @Test
    fun create() {
        ThreadCreateParams.builder()
            .agentId("11111111-1111-1111-1111-111111111111")
            .ifExists(ThreadCreateParams.IfExists.DO_NOTHING)
            .metadata(
                ThreadCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
            .options(
                ThreadCreateParams.Options.builder()
                    .shouldProvisionSandbox(true)
                    .testRun(true)
                    .build()
            )
            .threadId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun body() {
        val params =
            ThreadCreateParams.builder()
                .agentId("11111111-1111-1111-1111-111111111111")
                .ifExists(ThreadCreateParams.IfExists.DO_NOTHING)
                .metadata(
                    ThreadCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .options(
                    ThreadCreateParams.Options.builder()
                        .shouldProvisionSandbox(true)
                        .testRun(true)
                        .build()
                )
                .threadId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val body = params._body()

        assertThat(body.agentId()).contains("11111111-1111-1111-1111-111111111111")
        assertThat(body.ifExists()).contains(ThreadCreateParams.IfExists.DO_NOTHING)
        assertThat(body.metadata())
            .contains(
                ThreadCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(body.options())
            .contains(
                ThreadCreateParams.Options.builder()
                    .shouldProvisionSandbox(true)
                    .testRun(true)
                    .build()
            )
        assertThat(body.threadId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = ThreadCreateParams.builder().build()

        val body = params._body()
    }
}
