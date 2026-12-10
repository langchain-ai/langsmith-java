// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserGroupListParamsTest {

    @Test
    fun create() {
        UserGroupListParams.builder()
            .cursor("cursor")
            .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .pageSize(1L)
            .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            UserGroupListParams.builder()
                .cursor("cursor")
                .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .pageSize(1L)
                .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("cursor", "cursor")
                    .put("identity_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("page_size", "1")
                    .put("parent_user_group_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("workspace_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = UserGroupListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
