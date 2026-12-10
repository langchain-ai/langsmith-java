// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserGroupListResponseTest {

    @Test
    fun create() {
        val userGroupListResponse =
            UserGroupListResponse.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt("created_at")
                .description("description")
                .idpSyncEnabled(true)
                .name("name")
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .updatedAt("updated_at")
                .idpGroupName("idp_group_name")
                .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .roleName("role_name")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(userGroupListResponse.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroupListResponse.createdAt()).isEqualTo("created_at")
        assertThat(userGroupListResponse.description()).isEqualTo("description")
        assertThat(userGroupListResponse.idpSyncEnabled()).isEqualTo(true)
        assertThat(userGroupListResponse.name()).isEqualTo("name")
        assertThat(userGroupListResponse.organizationId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroupListResponse.updatedAt()).isEqualTo("updated_at")
        assertThat(userGroupListResponse.idpGroupName()).contains("idp_group_name")
        assertThat(userGroupListResponse.parentUserGroupId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroupListResponse.roleId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroupListResponse.roleName()).contains("role_name")
        assertThat(userGroupListResponse.workspaceId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userGroupListResponse =
            UserGroupListResponse.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt("created_at")
                .description("description")
                .idpSyncEnabled(true)
                .name("name")
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .updatedAt("updated_at")
                .idpGroupName("idp_group_name")
                .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .roleName("role_name")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val roundtrippedUserGroupListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userGroupListResponse),
                jacksonTypeRef<UserGroupListResponse>(),
            )

        assertThat(roundtrippedUserGroupListResponse).isEqualTo(userGroupListResponse)
    }
}
