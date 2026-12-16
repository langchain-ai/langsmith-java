// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ThreadUpdateParamsTest {

    @Test
    fun create() {
        ThreadUpdateParams.builder()
            .threadId("thread_id")
            .metadata(
                ThreadUpdateParams.Metadata.builder()
                    .isPinned(true)
                    .isTestRun(true)
                    .readStatus(true)
                    .sandboxRecreatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
            .title("title")
            .build()
    }

    @Test
    fun pathParams() {
        val params = ThreadUpdateParams.builder().threadId("thread_id").build()

        assertThat(params._pathParam(0)).isEqualTo("thread_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ThreadUpdateParams.builder()
                .threadId("thread_id")
                .metadata(
                    ThreadUpdateParams.Metadata.builder()
                        .isPinned(true)
                        .isTestRun(true)
                        .readStatus(true)
                        .sandboxRecreatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .title("title")
                .build()

        val body = params._body()

        assertThat(body.metadata())
            .contains(
                ThreadUpdateParams.Metadata.builder()
                    .isPinned(true)
                    .isTestRun(true)
                    .readStatus(true)
                    .sandboxRecreatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(body.title()).contains("title")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = ThreadUpdateParams.builder().threadId("thread_id").build()

        val body = params._body()
    }
}
