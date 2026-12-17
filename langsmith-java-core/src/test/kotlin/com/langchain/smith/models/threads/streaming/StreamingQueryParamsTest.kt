// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.threads.streaming

import com.langchain.smith.core.http.Headers
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StreamingQueryParamsTest {

    @Test
    fun create() {
        StreamingQueryParams.builder()
            .accept("Accept")
            .aiSearch("A conversation about a refund request")
            .cursor("cursor")
            .filter("filter")
            .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .pageSize(20L)
            .projectId("0190a1b2-c3d4-7ef0-a5b6-6ea3a82e9328")
            .semFilter("x")
            .threadFilter("turn_count:>=3")
            .traceFilter("status:error")
            .treeFilter("tags:production")
            .build()
    }

    @Test
    fun headers() {
        val params =
            StreamingQueryParams.builder()
                .accept("Accept")
                .aiSearch("A conversation about a refund request")
                .cursor("cursor")
                .filter("filter")
                .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .pageSize(20L)
                .projectId("0190a1b2-c3d4-7ef0-a5b6-6ea3a82e9328")
                .semFilter("x")
                .threadFilter("turn_count:>=3")
                .traceFilter("status:error")
                .treeFilter("tags:production")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().put("Accept", "Accept").build())
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = StreamingQueryParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            StreamingQueryParams.builder()
                .accept("Accept")
                .aiSearch("A conversation about a refund request")
                .cursor("cursor")
                .filter("filter")
                .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .pageSize(20L)
                .projectId("0190a1b2-c3d4-7ef0-a5b6-6ea3a82e9328")
                .semFilter("x")
                .threadFilter("turn_count:>=3")
                .traceFilter("status:error")
                .treeFilter("tags:production")
                .build()

        val body = params._body()

        assertThat(body.aiSearch()).contains("A conversation about a refund request")
        assertThat(body.cursor()).contains("cursor")
        assertThat(body.filter()).contains("filter")
        assertThat(body.maxStartTime()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.minStartTime()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.pageSize()).contains(20L)
        assertThat(body.projectId()).contains("0190a1b2-c3d4-7ef0-a5b6-6ea3a82e9328")
        assertThat(body.semFilter()).contains("x")
        assertThat(body.threadFilter()).contains("turn_count:>=3")
        assertThat(body.traceFilter()).contains("status:error")
        assertThat(body.treeFilter()).contains("tags:production")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = StreamingQueryParams.builder().build()

        val body = params._body()
    }
}
