// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commands

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandCreateResponseTest {

    @Test
    fun create() {
        val commandCreateResponse =
            CommandCreateResponse.builder()
                .commandId("command_id")
                .created(true)
                .pid(0L)
                .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .status(CommandCreateResponse.Status.RUNNING)
                .exitCode(0L)
                .build()

        assertThat(commandCreateResponse.commandId()).isEqualTo("command_id")
        assertThat(commandCreateResponse.created()).isEqualTo(true)
        assertThat(commandCreateResponse.pid()).isEqualTo(0L)
        assertThat(commandCreateResponse.startedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(commandCreateResponse.status()).isEqualTo(CommandCreateResponse.Status.RUNNING)
        assertThat(commandCreateResponse.exitCode()).contains(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val commandCreateResponse =
            CommandCreateResponse.builder()
                .commandId("command_id")
                .created(true)
                .pid(0L)
                .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .status(CommandCreateResponse.Status.RUNNING)
                .exitCode(0L)
                .build()

        val roundtrippedCommandCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(commandCreateResponse),
                jacksonTypeRef<CommandCreateResponse>(),
            )

        assertThat(roundtrippedCommandCreateResponse).isEqualTo(commandCreateResponse)
    }
}
