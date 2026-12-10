// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.accesspolicies

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserGroupAccessPolicyTest {

    @Test
    fun create() {
        val userGroupAccessPolicy =
            UserGroupAccessPolicy.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .attachedAt("attached_at")
                .description("description")
                .effect(UserGroupAccessPolicy.Effect.ALLOW)
                .name("name")
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(userGroupAccessPolicy.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(userGroupAccessPolicy.attachedAt()).isEqualTo("attached_at")
        assertThat(userGroupAccessPolicy.description()).isEqualTo("description")
        assertThat(userGroupAccessPolicy.effect()).isEqualTo(UserGroupAccessPolicy.Effect.ALLOW)
        assertThat(userGroupAccessPolicy.name()).isEqualTo("name")
        assertThat(userGroupAccessPolicy.expiresAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(userGroupAccessPolicy.workspaceId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userGroupAccessPolicy =
            UserGroupAccessPolicy.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .attachedAt("attached_at")
                .description("description")
                .effect(UserGroupAccessPolicy.Effect.ALLOW)
                .name("name")
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val roundtrippedUserGroupAccessPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userGroupAccessPolicy),
                jacksonTypeRef<UserGroupAccessPolicy>(),
            )

        assertThat(roundtrippedUserGroupAccessPolicy).isEqualTo(userGroupAccessPolicy)
    }
}
