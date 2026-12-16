// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.fleet

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.fleet.agents.AgentRetrieveParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AgentServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val agentService = client.fleet().agents()

        val agent =
            agentService.retrieve(
                AgentRetrieveParams.builder()
                    .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .include(AgentRetrieveParams.Include.OWNER)
                    .build()
            )

        agent.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val agentService = client.fleet().agents()

        val page = agentService.list()

        page.response().validate()
    }
}
