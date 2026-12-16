// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadRetrieveParamsTest {

    @Test
    fun create() {
        ThreadRetrieveParams.builder()
            .threadId("thread_id")
            .addInclude(ThreadRetrieveParams.Include.AGENT)
            .addSelect("string")
            .build()
    }

    @Test
    fun pathParams() {
        val params = ThreadRetrieveParams.builder().threadId("thread_id").build()

        assertThat(params._pathParam(0)).isEqualTo("thread_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ThreadRetrieveParams.builder()
                .threadId("thread_id")
                .addInclude(ThreadRetrieveParams.Include.AGENT)
                .addSelect("string")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("include", "agent").put("select", "string").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ThreadRetrieveParams.builder().threadId("thread_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
