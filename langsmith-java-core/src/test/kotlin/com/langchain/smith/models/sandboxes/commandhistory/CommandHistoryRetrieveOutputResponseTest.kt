// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandHistoryRetrieveOutputResponseTest {

    @Test
    fun create() {
        val commandHistoryRetrieveOutputResponse =
            CommandHistoryRetrieveOutputResponse.builder()
                .commandId("command_id")
                .cursor("cursor")
                .stderr(
                    CommandHistoryRetrieveOutputResponse.Stderr.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .dataOffsetBytes(0L)
                        .addEvent(
                            CommandHistoryRetrieveOutputResponse.Stderr.Event.builder()
                                .dataOffsetBytes(0L)
                                .sizeBytes(0L)
                                .stream(
                                    CommandHistoryRetrieveOutputResponse.Stderr.Event.Stream.STDOUT
                                )
                                .timestampMicros(0L)
                                .build()
                        )
                        .isEof(true)
                        .isTruncated(true)
                        .nextOffsetBytes(0L)
                        .requestedOffsetBytes(0L)
                        .totalSizeBytes(0L)
                        .build()
                )
                .stdout(
                    CommandHistoryRetrieveOutputResponse.Stdout.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .dataOffsetBytes(0L)
                        .addEvent(
                            CommandHistoryRetrieveOutputResponse.Stdout.Event.builder()
                                .dataOffsetBytes(0L)
                                .sizeBytes(0L)
                                .stream(
                                    CommandHistoryRetrieveOutputResponse.Stdout.Event.Stream.STDOUT
                                )
                                .timestampMicros(0L)
                                .build()
                        )
                        .isEof(true)
                        .isTruncated(true)
                        .nextOffsetBytes(0L)
                        .requestedOffsetBytes(0L)
                        .totalSizeBytes(0L)
                        .build()
                )
                .build()

        assertThat(commandHistoryRetrieveOutputResponse.commandId()).contains("command_id")
        assertThat(commandHistoryRetrieveOutputResponse.cursor()).contains("cursor")
        assertThat(commandHistoryRetrieveOutputResponse.stderr())
            .contains(
                CommandHistoryRetrieveOutputResponse.Stderr.builder()
                    .data("U3RhaW5sZXNzIHJvY2tz")
                    .dataOffsetBytes(0L)
                    .addEvent(
                        CommandHistoryRetrieveOutputResponse.Stderr.Event.builder()
                            .dataOffsetBytes(0L)
                            .sizeBytes(0L)
                            .stream(CommandHistoryRetrieveOutputResponse.Stderr.Event.Stream.STDOUT)
                            .timestampMicros(0L)
                            .build()
                    )
                    .isEof(true)
                    .isTruncated(true)
                    .nextOffsetBytes(0L)
                    .requestedOffsetBytes(0L)
                    .totalSizeBytes(0L)
                    .build()
            )
        assertThat(commandHistoryRetrieveOutputResponse.stdout())
            .contains(
                CommandHistoryRetrieveOutputResponse.Stdout.builder()
                    .data("U3RhaW5sZXNzIHJvY2tz")
                    .dataOffsetBytes(0L)
                    .addEvent(
                        CommandHistoryRetrieveOutputResponse.Stdout.Event.builder()
                            .dataOffsetBytes(0L)
                            .sizeBytes(0L)
                            .stream(CommandHistoryRetrieveOutputResponse.Stdout.Event.Stream.STDOUT)
                            .timestampMicros(0L)
                            .build()
                    )
                    .isEof(true)
                    .isTruncated(true)
                    .nextOffsetBytes(0L)
                    .requestedOffsetBytes(0L)
                    .totalSizeBytes(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val commandHistoryRetrieveOutputResponse =
            CommandHistoryRetrieveOutputResponse.builder()
                .commandId("command_id")
                .cursor("cursor")
                .stderr(
                    CommandHistoryRetrieveOutputResponse.Stderr.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .dataOffsetBytes(0L)
                        .addEvent(
                            CommandHistoryRetrieveOutputResponse.Stderr.Event.builder()
                                .dataOffsetBytes(0L)
                                .sizeBytes(0L)
                                .stream(
                                    CommandHistoryRetrieveOutputResponse.Stderr.Event.Stream.STDOUT
                                )
                                .timestampMicros(0L)
                                .build()
                        )
                        .isEof(true)
                        .isTruncated(true)
                        .nextOffsetBytes(0L)
                        .requestedOffsetBytes(0L)
                        .totalSizeBytes(0L)
                        .build()
                )
                .stdout(
                    CommandHistoryRetrieveOutputResponse.Stdout.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .dataOffsetBytes(0L)
                        .addEvent(
                            CommandHistoryRetrieveOutputResponse.Stdout.Event.builder()
                                .dataOffsetBytes(0L)
                                .sizeBytes(0L)
                                .stream(
                                    CommandHistoryRetrieveOutputResponse.Stdout.Event.Stream.STDOUT
                                )
                                .timestampMicros(0L)
                                .build()
                        )
                        .isEof(true)
                        .isTruncated(true)
                        .nextOffsetBytes(0L)
                        .requestedOffsetBytes(0L)
                        .totalSizeBytes(0L)
                        .build()
                )
                .build()

        val roundtrippedCommandHistoryRetrieveOutputResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(commandHistoryRetrieveOutputResponse),
                jacksonTypeRef<CommandHistoryRetrieveOutputResponse>(),
            )

        assertThat(roundtrippedCommandHistoryRetrieveOutputResponse)
            .isEqualTo(commandHistoryRetrieveOutputResponse)
    }
}
