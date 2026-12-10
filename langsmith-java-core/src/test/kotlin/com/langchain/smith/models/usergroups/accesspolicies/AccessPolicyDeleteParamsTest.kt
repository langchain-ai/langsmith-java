// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.accesspolicies

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AccessPolicyDeleteParamsTest {

    @Test
    fun create() {
        AccessPolicyDeleteParams.builder()
            .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .accessPolicyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            AccessPolicyDeleteParams.builder()
                .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .accessPolicyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(params._pathParam(1)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            AccessPolicyDeleteParams.builder()
                .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .accessPolicyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("workspace_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            AccessPolicyDeleteParams.builder()
                .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .accessPolicyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
