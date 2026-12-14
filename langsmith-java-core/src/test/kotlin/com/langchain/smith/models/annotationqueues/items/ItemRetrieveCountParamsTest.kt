// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.items

import com.langchain.smith.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ItemRetrieveCountParamsTest {

    @Test
    fun create() {
        ItemRetrieveCountParams.builder()
            .queueId("queue_id")
            .status("status")
            .agreement(ItemRetrieveCountParams.Agreement.DISAGREED)
            .endTime("end_time")
            .hasUnresolvedKeys(true)
            .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .sourceRuleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .startTime("start_time")
            .build()
    }

    @Test
    fun pathParams() {
        val params = ItemRetrieveCountParams.builder().queueId("queue_id").status("status").build()

        assertThat(params._pathParam(0)).isEqualTo("queue_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ItemRetrieveCountParams.builder()
                .queueId("queue_id")
                .status("status")
                .agreement(ItemRetrieveCountParams.Agreement.DISAGREED)
                .endTime("end_time")
                .hasUnresolvedKeys(true)
                .maxStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .minStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sourceRuleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .startTime("start_time")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("status", "status")
                    .put("agreement", "disagreed")
                    .put("end_time", "end_time")
                    .put("has_unresolved_keys", "true")
                    .put("max_start_time", "2019-12-27T18:11:19.117Z")
                    .put("min_start_time", "2019-12-27T18:11:19.117Z")
                    .put("source_rule_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("start_time", "start_time")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ItemRetrieveCountParams.builder().queueId("queue_id").status("status").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("status", "status").build())
    }
}
