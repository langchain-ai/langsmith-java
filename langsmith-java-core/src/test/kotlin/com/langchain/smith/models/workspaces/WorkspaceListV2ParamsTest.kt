// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.workspaces

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WorkspaceListV2ParamsTest {

    @Test
    fun create() {
        WorkspaceListV2Params.builder()
            .cursor("cursor")
            .includeDeleted(true)
            .pageSize(1L)
            .sortBy(WorkspaceListV2Params.SortBy.DISPLAY_NAME)
            .sortOrder(WorkspaceListV2Params.SortOrder.ASC)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            WorkspaceListV2Params.builder()
                .cursor("cursor")
                .includeDeleted(true)
                .pageSize(1L)
                .sortBy(WorkspaceListV2Params.SortBy.DISPLAY_NAME)
                .sortOrder(WorkspaceListV2Params.SortOrder.ASC)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("cursor", "cursor")
                    .put("include_deleted", "true")
                    .put("page_size", "1")
                    .put("sort_by", "display_name")
                    .put("sort_order", "asc")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = WorkspaceListV2Params.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
