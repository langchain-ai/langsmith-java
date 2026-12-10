// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserGroupTest {

    @Test
    fun create() {
        val userGroup =
            UserGroup.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt("created_at")
                .description("description")
                .idpSyncEnabled(true)
                .name("name")
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .updatedAt("updated_at")
                .idpGroupName("idp_group_name")
                .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(userGroup.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroup.createdAt()).isEqualTo("created_at")
        assertThat(userGroup.description()).isEqualTo("description")
        assertThat(userGroup.idpSyncEnabled()).isEqualTo(true)
        assertThat(userGroup.name()).isEqualTo("name")
        assertThat(userGroup.organizationId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroup.updatedAt()).isEqualTo("updated_at")
        assertThat(userGroup.idpGroupName()).contains("idp_group_name")
        assertThat(userGroup.parentUserGroupId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroup.workspaceId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userGroup =
            UserGroup.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt("created_at")
                .description("description")
                .idpSyncEnabled(true)
                .name("name")
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .updatedAt("updated_at")
                .idpGroupName("idp_group_name")
                .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val roundtrippedUserGroup =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userGroup),
                jacksonTypeRef<UserGroup>(),
            )

        assertThat(roundtrippedUserGroup).isEqualTo(userGroup)
    }
}
