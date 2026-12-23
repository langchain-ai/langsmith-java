// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.tracingviews

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TracingViewListParamsTest {

    @Test
    fun create() {
        TracingViewListParams.builder().agentId("agent_id").cursor("cursor").pageSize(1L).build()
    }

    @Test
    fun queryParams() {
        val params =
            TracingViewListParams.builder()
                .agentId("agent_id")
                .cursor("cursor")
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("agent_id", "agent_id")
                    .put("cursor", "cursor")
                    .put("page_size", "1")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = TracingViewListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
