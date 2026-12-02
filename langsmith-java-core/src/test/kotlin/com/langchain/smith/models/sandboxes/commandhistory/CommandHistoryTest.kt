// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandHistoryTest {

    @Test
    fun create() {
        val commandHistory =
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

        assertThat(commandHistory.id()).contains("id")
        assertThat(commandHistory.command()).contains("command")
        assertThat(commandHistory.durationMs()).contains(0L)
        assertThat(commandHistory.exitCode()).contains(0L)
        assertThat(commandHistory.finishedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(commandHistory.isCommandTruncated()).contains(true)
        assertThat(commandHistory.isPty()).contains(true)
        assertThat(commandHistory.matchSources().getOrNull())
            .containsExactly(CommandHistory.MatchSource.COMMAND)
        assertThat(commandHistory.outputCapture())
            .contains(CommandHistory.OutputCapture.NOT_CAPTURED)
        assertThat(commandHistory.startedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(commandHistory.status()).contains(CommandHistory.Status.RUNNING)
        assertThat(commandHistory.stderrSizeBytes()).contains(0L)
        assertThat(commandHistory.stderrTruncatedBytes()).contains(0L)
        assertThat(commandHistory.stdoutSizeBytes()).contains(0L)
        assertThat(commandHistory.stdoutTruncatedBytes()).contains(0L)
        assertThat(commandHistory.transport()).contains(CommandHistory.Transport.HTTP)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val commandHistory =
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

        val roundtrippedCommandHistory =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(commandHistory),
                jacksonTypeRef<CommandHistory>(),
            )

        assertThat(roundtrippedCommandHistory).isEqualTo(commandHistory)
    }
}
