// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.networklogs

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NetworkLogRetrieveParamsTest {

    @Test
    fun create() {
        NetworkLogRetrieveParams.builder().sandboxId("sandbox_id").activityId("activity_id").build()
    }

    @Test
    fun pathParams() {
        val params =
            NetworkLogRetrieveParams.builder()
                .sandboxId("sandbox_id")
                .activityId("activity_id")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sandbox_id")
        assertThat(params._pathParam(1)).isEqualTo("activity_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
