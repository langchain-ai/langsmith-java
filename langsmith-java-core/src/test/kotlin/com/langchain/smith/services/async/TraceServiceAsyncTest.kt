// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.traces.TraceListRunsParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TraceServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun listRuns() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val traceServiceAsync = client.traces()

        val pageFuture =
            traceServiceAsync.listRuns(
                TraceListRunsParams.builder()
                    .traceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun query() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val traceServiceAsync = client.traces()

        val pageFuture = traceServiceAsync.query()

        val page = pageFuture.get()
        page.response().validate()
    }
}
