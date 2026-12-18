// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sessions.views

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ViewListPageResponseTest {

    @Test
    fun create() {
        val viewListPageResponse =
            ViewListPageResponse.builder()
                .addItem(
                    FilterView.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .duration("duration")
                        .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .filterString("filter_string")
                        .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .syntaxVersion(0L)
                        .threadFilterString("thread_filter_string")
                        .traceFilterString("trace_filter_string")
                        .treeFilterString("tree_filter_string")
                        .type(FilterView.Type.RUNS)
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(viewListPageResponse.items())
            .containsExactly(
                FilterView.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .displayName("display_name")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .description("description")
                    .duration("duration")
                    .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .filterString("filter_string")
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .syntaxVersion(0L)
                    .threadFilterString("thread_filter_string")
                    .traceFilterString("trace_filter_string")
                    .treeFilterString("tree_filter_string")
                    .type(FilterView.Type.RUNS)
                    .build()
            )
        assertThat(viewListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val viewListPageResponse =
            ViewListPageResponse.builder()
                .addItem(
                    FilterView.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .duration("duration")
                        .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .filterString("filter_string")
                        .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .syntaxVersion(0L)
                        .threadFilterString("thread_filter_string")
                        .traceFilterString("trace_filter_string")
                        .treeFilterString("tree_filter_string")
                        .type(FilterView.Type.RUNS)
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedViewListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(viewListPageResponse),
                jacksonTypeRef<ViewListPageResponse>(),
            )

        assertThat(roundtrippedViewListPageResponse).isEqualTo(viewListPageResponse)
    }
}
