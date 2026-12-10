// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserGroupListPageResponseTest {

    @Test
    fun create() {
        val userGroupListPageResponse =
            UserGroupListPageResponse.builder()
                .addItem(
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
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(userGroupListPageResponse.items())
            .containsExactly(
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
            )
        assertThat(userGroupListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userGroupListPageResponse =
            UserGroupListPageResponse.builder()
                .addItem(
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
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedUserGroupListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userGroupListPageResponse),
                jacksonTypeRef<UserGroupListPageResponse>(),
            )

        assertThat(roundtrippedUserGroupListPageResponse).isEqualTo(userGroupListPageResponse)
    }
}
