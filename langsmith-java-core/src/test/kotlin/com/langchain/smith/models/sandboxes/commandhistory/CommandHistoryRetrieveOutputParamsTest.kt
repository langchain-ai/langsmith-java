// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandHistoryRetrieveOutputParamsTest {

    @Test
    fun create() {
        CommandHistoryRetrieveOutputParams.builder()
            .sandboxId("sandbox_id")
            .commandId("command_id")
            .cursor("cursor")
            .maxBytesPerStream(0L)
            .maxEventsPerStream(0L)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CommandHistoryRetrieveOutputParams.builder()
                .sandboxId("sandbox_id")
                .commandId("command_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sandbox_id")
        assertThat(params._pathParam(1)).isEqualTo("command_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            CommandHistoryRetrieveOutputParams.builder()
                .sandboxId("sandbox_id")
                .commandId("command_id")
                .cursor("cursor")
                .maxBytesPerStream(0L)
                .maxEventsPerStream(0L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("cursor", "cursor")
                    .put("max_bytes_per_stream", "0")
                    .put("max_events_per_stream", "0")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            CommandHistoryRetrieveOutputParams.builder()
                .sandboxId("sandbox_id")
                .commandId("command_id")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
