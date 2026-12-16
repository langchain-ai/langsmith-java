// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.agents

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentRetrieveParamsTest {

    @Test
    fun create() {
        AgentRetrieveParams.builder()
            .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .include(AgentRetrieveParams.Include.OWNER)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            AgentRetrieveParams.builder().agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            AgentRetrieveParams.builder()
                .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .include(AgentRetrieveParams.Include.OWNER)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("include", "owner").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            AgentRetrieveParams.builder().agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
