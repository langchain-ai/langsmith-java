// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.orgs.tenants

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TenantListParamsTest {

    @Test
    fun create() {
        TenantListParams.builder().orgId("org_id").cursor("cursor").pageSize(0L).build()
    }

    @Test
    fun pathParams() {
        val params = TenantListParams.builder().orgId("org_id").build()

        assertThat(params._pathParam(0)).isEqualTo("org_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            TenantListParams.builder().orgId("org_id").cursor("cursor").pageSize(0L).build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("cursor", "cursor").put("page_size", "0").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = TenantListParams.builder().orgId("org_id").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
