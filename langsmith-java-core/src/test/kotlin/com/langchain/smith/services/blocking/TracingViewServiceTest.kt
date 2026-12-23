// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.tracingviews.TracingViewCreateParams
import com.langchain.smith.models.tracingviews.TracingViewUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TracingViewServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val tracingViewService = client.tracingViews()

        val tracingView =
            tracingViewService.create(
                TracingViewCreateParams.builder()
                    .compiled("compiled")
                    .name("name")
                    .source("source")
                    .agentId("agent_id")
                    .runtimeVersion(0L)
                    .build()
            )

        tracingView.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val tracingViewService = client.tracingViews()

        val tracingView = tracingViewService.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        tracingView.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val tracingViewService = client.tracingViews()

        val tracingView =
            tracingViewService.update(
                TracingViewUpdateParams.builder()
                    .viewId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .compiled("compiled")
                    .name("name")
                    .runtimeVersion(0L)
                    .source("source")
                    .build()
            )

        tracingView.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val tracingViewService = client.tracingViews()

        val page = tracingViewService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val tracingViewService = client.tracingViews()

        tracingViewService.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }
}
