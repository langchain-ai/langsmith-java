// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserGroupCreateParamsTest {

    @Test
    fun create() {
        UserGroupCreateParams.builder()
            .name("x")
            .description("description")
            .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun body() {
        val params =
            UserGroupCreateParams.builder()
                .name("x")
                .description("description")
                .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("x")
        assertThat(body.description()).contains("description")
        assertThat(body.parentUserGroupId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.workspaceId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = UserGroupCreateParams.builder().name("x").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("x")
    }
}
