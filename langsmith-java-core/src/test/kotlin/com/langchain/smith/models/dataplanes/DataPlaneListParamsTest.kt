// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DataPlaneListParamsTest {

    @Test
    fun create() {
        DataPlaneListParams.builder().view(DataPlaneListParams.View.FULL).build()
    }

    @Test
    fun queryParams() {
        val params = DataPlaneListParams.builder().view(DataPlaneListParams.View.FULL).build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("view", "FULL").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = DataPlaneListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
