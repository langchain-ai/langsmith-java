// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemberListWorkspacePageResponseTest {

    @Test
    fun create() {
        val memberListWorkspacePageResponse =
            MemberListWorkspacePageResponse.builder()
                .addItem(
                    MemberListWorkspaceResponse.builder()
                        .createdAt("created_at")
                        .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(memberListWorkspacePageResponse.items())
            .containsExactly(
                MemberListWorkspaceResponse.builder()
                    .createdAt("created_at")
                    .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
        assertThat(memberListWorkspacePageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val memberListWorkspacePageResponse =
            MemberListWorkspacePageResponse.builder()
                .addItem(
                    MemberListWorkspaceResponse.builder()
                        .createdAt("created_at")
                        .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedMemberListWorkspacePageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memberListWorkspacePageResponse),
                jacksonTypeRef<MemberListWorkspacePageResponse>(),
            )

        assertThat(roundtrippedMemberListWorkspacePageResponse)
            .isEqualTo(memberListWorkspacePageResponse)
    }
}
