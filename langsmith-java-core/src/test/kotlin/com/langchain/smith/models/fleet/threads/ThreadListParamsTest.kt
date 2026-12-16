// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadListParamsTest {

    @Test
    fun create() {
        ThreadListParams.builder()
            .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .cursor("cursor")
            .addInclude(ThreadListParams.Include.AGENT)
            .isPinned(true)
            .pageSize(0L)
            .status(ThreadListParams.Status.IDLE)
            .testRun(true)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ThreadListParams.builder()
                .agentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .cursor("cursor")
                .addInclude(ThreadListParams.Include.AGENT)
                .isPinned(true)
                .pageSize(0L)
                .status(ThreadListParams.Status.IDLE)
                .testRun(true)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("agent_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("cursor", "cursor")
                    .put("include", "agent")
                    .put("is_pinned", "true")
                    .put("page_size", "0")
                    .put("status", "idle")
                    .put("test_run", "true")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ThreadListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
