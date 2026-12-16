// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.fleet

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.fleet.agents.AgentRetrieveParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AgentServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val agentServiceAsync = client.fleet().agents()

        val agentFuture =
            agentServiceAsync.retrieve(
                AgentRetrieveParams.builder()
                    .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .include(AgentRetrieveParams.Include.OWNER)
                    .build()
            )

        val agent = agentFuture.get()
        agent.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val agentServiceAsync = client.fleet().agents()

        val pageFuture = agentServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }
}
