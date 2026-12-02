// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandHistoryQueryResponseTest {

    @Test
    fun create() {
        val commandHistoryQueryResponse =
            CommandHistoryQueryResponse.builder()
                .addItem(
                    CommandHistory.builder()
                        .id("id")
                        .command("command")
                        .durationMs(0L)
                        .exitCode(0L)
                        .finishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .isCommandTruncated(true)
                        .isPty(true)
                        .addMatchSource(CommandHistory.MatchSource.COMMAND)
                        .outputCapture(CommandHistory.OutputCapture.NOT_CAPTURED)
                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(CommandHistory.Status.RUNNING)
                        .stderrSizeBytes(0L)
                        .stderrTruncatedBytes(0L)
                        .stdoutSizeBytes(0L)
                        .stdoutTruncatedBytes(0L)
                        .transport(CommandHistory.Transport.HTTP)
                        .build()
                )
                .nextCursor("next_cursor")
                .tailCursor("tail_cursor")
                .tailOverflow(true)
                .build()

        assertThat(commandHistoryQueryResponse.items().getOrNull())
            .containsExactly(
                CommandHistory.builder()
                    .id("id")
                    .command("command")
                    .durationMs(0L)
                    .exitCode(0L)
                    .finishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .isCommandTruncated(true)
                    .isPty(true)
                    .addMatchSource(CommandHistory.MatchSource.COMMAND)
                    .outputCapture(CommandHistory.OutputCapture.NOT_CAPTURED)
                    .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .status(CommandHistory.Status.RUNNING)
                    .stderrSizeBytes(0L)
                    .stderrTruncatedBytes(0L)
                    .stdoutSizeBytes(0L)
                    .stdoutTruncatedBytes(0L)
                    .transport(CommandHistory.Transport.HTTP)
                    .build()
            )
        assertThat(commandHistoryQueryResponse.nextCursor()).contains("next_cursor")
        assertThat(commandHistoryQueryResponse.tailCursor()).contains("tail_cursor")
        assertThat(commandHistoryQueryResponse.tailOverflow()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val commandHistoryQueryResponse =
            CommandHistoryQueryResponse.builder()
                .addItem(
                    CommandHistory.builder()
                        .id("id")
                        .command("command")
                        .durationMs(0L)
                        .exitCode(0L)
                        .finishedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .isCommandTruncated(true)
                        .isPty(true)
                        .addMatchSource(CommandHistory.MatchSource.COMMAND)
                        .outputCapture(CommandHistory.OutputCapture.NOT_CAPTURED)
                        .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(CommandHistory.Status.RUNNING)
                        .stderrSizeBytes(0L)
                        .stderrTruncatedBytes(0L)
                        .stdoutSizeBytes(0L)
                        .stdoutTruncatedBytes(0L)
                        .transport(CommandHistory.Transport.HTTP)
                        .build()
                )
                .nextCursor("next_cursor")
                .tailCursor("tail_cursor")
                .tailOverflow(true)
                .build()

        val roundtrippedCommandHistoryQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(commandHistoryQueryResponse),
                jacksonTypeRef<CommandHistoryQueryResponse>(),
            )

        assertThat(roundtrippedCommandHistoryQueryResponse).isEqualTo(commandHistoryQueryResponse)
    }
}
