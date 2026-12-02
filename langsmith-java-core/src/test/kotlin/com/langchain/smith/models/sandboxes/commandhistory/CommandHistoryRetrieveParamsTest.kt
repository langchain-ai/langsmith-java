// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandHistoryRetrieveParamsTest {

    @Test
    fun create() {
        CommandHistoryRetrieveParams.builder()
            .sandboxId("sandbox_id")
            .commandId("command_id")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CommandHistoryRetrieveParams.builder()
                .sandboxId("sandbox_id")
                .commandId("command_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sandbox_id")
        assertThat(params._pathParam(1)).isEqualTo("command_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
