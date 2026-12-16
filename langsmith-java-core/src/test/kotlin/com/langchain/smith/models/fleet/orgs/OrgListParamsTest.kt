// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.orgs

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrgListParamsTest {

    @Test
    fun create() {
        OrgListParams.builder().cursor("cursor").pageSize(0L).build()
    }

    @Test
    fun queryParams() {
        val params = OrgListParams.builder().cursor("cursor").pageSize(0L).build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("cursor", "cursor").put("page_size", "0").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = OrgListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
