// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.traces.TraceListRunsParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TraceServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun listRuns() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val traceService = client.traces()

        val page =
            traceService.listRuns(
                TraceListRunsParams.builder()
                    .traceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun query() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val traceService = client.traces()

        val page = traceService.query()

        page.response().validate()
    }
}
