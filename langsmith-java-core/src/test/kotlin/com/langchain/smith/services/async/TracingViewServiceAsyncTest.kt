// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.tracingviews.TracingViewCreateParams
import com.langchain.smith.models.tracingviews.TracingViewUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TracingViewServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val tracingViewServiceAsync = client.tracingViews()

        val tracingViewFuture =
            tracingViewServiceAsync.create(
                TracingViewCreateParams.builder()
                    .compiled("compiled")
                    .name("name")
                    .source("source")
                    .agentId("agent_id")
                    .runtimeVersion(0L)
                    .build()
            )

        val tracingView = tracingViewFuture.get()
        tracingView.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val tracingViewServiceAsync = client.tracingViews()

        val tracingViewFuture =
            tracingViewServiceAsync.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val tracingView = tracingViewFuture.get()
        tracingView.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val tracingViewServiceAsync = client.tracingViews()

        val tracingViewFuture =
            tracingViewServiceAsync.update(
                TracingViewUpdateParams.builder()
                    .viewId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .compiled("compiled")
                    .name("name")
                    .runtimeVersion(0L)
                    .source("source")
                    .build()
            )

        val tracingView = tracingViewFuture.get()
        tracingView.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val tracingViewServiceAsync = client.tracingViews()

        val pageFuture = tracingViewServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val tracingViewServiceAsync = client.tracingViews()

        val future = tracingViewServiceAsync.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = future.get()
    }
}
