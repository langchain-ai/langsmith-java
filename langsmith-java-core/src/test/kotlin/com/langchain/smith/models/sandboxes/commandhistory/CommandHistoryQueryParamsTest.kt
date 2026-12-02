// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandHistoryQueryParamsTest {

    @Test
    fun create() {
        CommandHistoryQueryParams.builder()
            .sandboxId("sandbox_id")
            .cursor("cursor")
            .filters(
                CommandHistoryQueryParams.Filters.builder()
                    .searchContains("search_contains")
                    .startedAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .startedBefore(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addStatus(CommandHistoryQueryParams.Filters.Status.RUNNING)
                    .addTransport(CommandHistoryQueryParams.Filters.Transport.HTTP)
                    .build()
            )
            .pageSize(0L)
            .since("since")
            .build()
    }

    @Test
    fun pathParams() {
        val params = CommandHistoryQueryParams.builder().sandboxId("sandbox_id").build()

        assertThat(params._pathParam(0)).isEqualTo("sandbox_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            CommandHistoryQueryParams.builder()
                .sandboxId("sandbox_id")
                .cursor("cursor")
                .filters(
                    CommandHistoryQueryParams.Filters.builder()
                        .searchContains("search_contains")
                        .startedAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .startedBefore(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addStatus(CommandHistoryQueryParams.Filters.Status.RUNNING)
                        .addTransport(CommandHistoryQueryParams.Filters.Transport.HTTP)
                        .build()
                )
                .pageSize(0L)
                .since("since")
                .build()

        val body = params._body()

        assertThat(body.cursor()).contains("cursor")
        assertThat(body.filters())
            .contains(
                CommandHistoryQueryParams.Filters.builder()
                    .searchContains("search_contains")
                    .startedAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .startedBefore(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addStatus(CommandHistoryQueryParams.Filters.Status.RUNNING)
                    .addTransport(CommandHistoryQueryParams.Filters.Transport.HTTP)
                    .build()
            )
        assertThat(body.pageSize()).contains(0L)
        assertThat(body.since()).contains("since")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CommandHistoryQueryParams.builder().sandboxId("sandbox_id").build()

        val body = params._body()
    }
}
