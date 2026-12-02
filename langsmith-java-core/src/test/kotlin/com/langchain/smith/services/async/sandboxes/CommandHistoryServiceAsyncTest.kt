// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sandboxes

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryQueryParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveOutputParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CommandHistoryServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val commandHistoryServiceAsync = client.sandboxes().commandHistory()

        val commandHistoryFuture =
            commandHistoryServiceAsync.retrieve(
                CommandHistoryRetrieveParams.builder()
                    .sandboxId("sandbox_id")
                    .commandId("command_id")
                    .build()
            )

        val commandHistory = commandHistoryFuture.get()
        commandHistory.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun query() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val commandHistoryServiceAsync = client.sandboxes().commandHistory()

        val responseFuture =
            commandHistoryServiceAsync.query(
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
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveOutput() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val commandHistoryServiceAsync = client.sandboxes().commandHistory()

        val responseFuture =
            commandHistoryServiceAsync.retrieveOutput(
                CommandHistoryRetrieveOutputParams.builder()
                    .sandboxId("sandbox_id")
                    .commandId("command_id")
                    .cursor("cursor")
                    .maxBytesPerStream(0L)
                    .maxEventsPerStream(0L)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
