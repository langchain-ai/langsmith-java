// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.agents

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentListParamsTest {

    @Test
    fun create() {
        AgentListParams.builder()
            .addId("string")
            .audience(AgentListParams.Audience.USER)
            .cursor("cursor")
            .include(AgentListParams.Include.OWNER)
            .isArchived(true)
            .name("name")
            .pageSize(0L)
            .sortBy(AgentListParams.SortBy.CREATED_AT)
            .sortOrder(AgentListParams.SortOrder.ASC)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AgentListParams.builder()
                .addId("string")
                .audience(AgentListParams.Audience.USER)
                .cursor("cursor")
                .include(AgentListParams.Include.OWNER)
                .isArchived(true)
                .name("name")
                .pageSize(0L)
                .sortBy(AgentListParams.SortBy.CREATED_AT)
                .sortOrder(AgentListParams.SortOrder.ASC)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("id", "string")
                    .put("audience", "user")
                    .put("cursor", "cursor")
                    .put("include", "owner")
                    .put("is_archived", "true")
                    .put("name", "name")
                    .put("page_size", "0")
                    .put("sort_by", "created_at")
                    .put("sort_order", "asc")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = AgentListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
