// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.workspaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WorkspaceListPageResponseTest {

    @Test
    fun create() {
        val workspaceListPageResponse =
            WorkspaceListPageResponse.builder()
                .addItem(
                    UserGroupWorkspaceGrant.builder()
                        .createdAt("created_at")
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .roleName("role_name")
                        .updatedAt("updated_at")
                        .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(workspaceListPageResponse.items())
            .containsExactly(
                UserGroupWorkspaceGrant.builder()
                    .createdAt("created_at")
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .roleName("role_name")
                    .updatedAt("updated_at")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
        assertThat(workspaceListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val workspaceListPageResponse =
            WorkspaceListPageResponse.builder()
                .addItem(
                    UserGroupWorkspaceGrant.builder()
                        .createdAt("created_at")
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .roleName("role_name")
                        .updatedAt("updated_at")
                        .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedWorkspaceListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(workspaceListPageResponse),
                jacksonTypeRef<WorkspaceListPageResponse>(),
            )

        assertThat(roundtrippedWorkspaceListPageResponse).isEqualTo(workspaceListPageResponse)
    }
}
