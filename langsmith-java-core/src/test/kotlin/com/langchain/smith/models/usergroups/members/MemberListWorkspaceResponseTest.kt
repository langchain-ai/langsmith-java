// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemberListWorkspaceResponseTest {

    @Test
    fun create() {
        val memberListWorkspaceResponse =
            MemberListWorkspaceResponse.builder()
                .createdAt("created_at")
                .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(memberListWorkspaceResponse.createdAt()).isEqualTo("created_at")
        assertThat(memberListWorkspaceResponse.identityId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(memberListWorkspaceResponse.workspaceId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val memberListWorkspaceResponse =
            MemberListWorkspaceResponse.builder()
                .createdAt("created_at")
                .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val roundtrippedMemberListWorkspaceResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memberListWorkspaceResponse),
                jacksonTypeRef<MemberListWorkspaceResponse>(),
            )

        assertThat(roundtrippedMemberListWorkspaceResponse).isEqualTo(memberListWorkspaceResponse)
    }
}
