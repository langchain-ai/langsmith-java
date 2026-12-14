// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.items

import com.langchain.smith.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ItemListParamsTest {

    @Test
    fun create() {
        ItemListParams.builder()
            .queueId("queue_id")
            .status(ItemListParams.Status.OPEN)
            .agreement(ItemListParams.Agreement.DISAGREED)
            .cursor("cursor")
            .direction(ItemListParams.Direction.FORWARD)
            .hasUnresolvedKeys(true)
            .itemType(ItemListParams.ItemType.RUN)
            .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .pageSize(0L)
            .sourceRuleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ItemListParams.builder().queueId("queue_id").status(ItemListParams.Status.OPEN).build()

        assertThat(params._pathParam(0)).isEqualTo("queue_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ItemListParams.builder()
                .queueId("queue_id")
                .status(ItemListParams.Status.OPEN)
                .agreement(ItemListParams.Agreement.DISAGREED)
                .cursor("cursor")
                .direction(ItemListParams.Direction.FORWARD)
                .hasUnresolvedKeys(true)
                .itemType(ItemListParams.ItemType.RUN)
                .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .pageSize(0L)
                .sourceRuleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("status", "open")
                    .put("agreement", "disagreed")
                    .put("cursor", "cursor")
                    .put("direction", "forward")
                    .put("has_unresolved_keys", "true")
                    .put("item_type", "RUN")
                    .put("max_start_time", "2019-12-27T18:11:19.117Z")
                    .put("min_start_time", "2019-12-27T18:11:19.117Z")
                    .put("page_size", "0")
                    .put("source_rule_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            ItemListParams.builder().queueId("queue_id").status(ItemListParams.Status.OPEN).build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("status", "open").build())
    }
}
