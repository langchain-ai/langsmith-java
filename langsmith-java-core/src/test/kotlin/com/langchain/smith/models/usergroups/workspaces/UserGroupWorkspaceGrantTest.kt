// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.workspaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserGroupWorkspaceGrantTest {

    @Test
    fun create() {
        val userGroupWorkspaceGrant =
            UserGroupWorkspaceGrant.builder()
                .createdAt("created_at")
                .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .roleName("role_name")
                .updatedAt("updated_at")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(userGroupWorkspaceGrant.createdAt()).isEqualTo("created_at")
        assertThat(userGroupWorkspaceGrant.roleId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroupWorkspaceGrant.roleName()).isEqualTo("role_name")
        assertThat(userGroupWorkspaceGrant.updatedAt()).isEqualTo("updated_at")
        assertThat(userGroupWorkspaceGrant.workspaceId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userGroupWorkspaceGrant =
            UserGroupWorkspaceGrant.builder()
                .createdAt("created_at")
                .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .roleName("role_name")
                .updatedAt("updated_at")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val roundtrippedUserGroupWorkspaceGrant =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userGroupWorkspaceGrant),
                jacksonTypeRef<UserGroupWorkspaceGrant>(),
            )

        assertThat(roundtrippedUserGroupWorkspaceGrant).isEqualTo(userGroupWorkspaceGrant)
    }
}
