// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.runs.users

import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserQueryParamsTest {

    @Test
    fun create() {
        UserQueryParams.builder()
            .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .cursor("cursor")
            .filter("status:error")
            .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .pageSize(1L)
            .statsWaitMs(1L)
            .traceFilter("trace_filter")
            .build()
    }

    @Test
    fun body() {
        val params =
            UserQueryParams.builder()
                .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .cursor("cursor")
                .filter("status:error")
                .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .pageSize(1L)
                .statsWaitMs(1L)
                .traceFilter("trace_filter")
                .build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.cursor()).contains("cursor")
        assertThat(body.filter()).contains("status:error")
        assertThat(body.maxStartTime()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.minStartTime()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.pageSize()).contains(1L)
        assertThat(body.statsWaitMs()).contains(1L)
        assertThat(body.traceFilter()).contains("trace_filter")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            UserQueryParams.builder().projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").build()

        val body = params._body()

        assertThat(body.projectId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }
}
