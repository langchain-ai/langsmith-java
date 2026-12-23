// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.tracingviews

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TracingViewUpdateParamsTest {

    @Test
    fun create() {
        TracingViewUpdateParams.builder()
            .viewId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .compiled("compiled")
            .name("name")
            .runtimeVersion(0L)
            .source("source")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            TracingViewUpdateParams.builder().viewId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            TracingViewUpdateParams.builder()
                .viewId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .compiled("compiled")
                .name("name")
                .runtimeVersion(0L)
                .source("source")
                .build()

        val body = params._body()

        assertThat(body.compiled()).contains("compiled")
        assertThat(body.name()).contains("name")
        assertThat(body.runtimeVersion()).contains(0L)
        assertThat(body.source()).contains("source")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TracingViewUpdateParams.builder().viewId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").build()

        val body = params._body()
    }
}
