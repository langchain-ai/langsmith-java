// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemberListPageResponseTest {

    @Test
    fun create() {
        val memberListPageResponse =
            MemberListPageResponse.builder()
                .addItem(
                    MemberListResponse.builder()
                        .createdAt("created_at")
                        .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(memberListPageResponse.items())
            .containsExactly(
                MemberListResponse.builder()
                    .createdAt("created_at")
                    .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
        assertThat(memberListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val memberListPageResponse =
            MemberListPageResponse.builder()
                .addItem(
                    MemberListResponse.builder()
                        .createdAt("created_at")
                        .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedMemberListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memberListPageResponse),
                jacksonTypeRef<MemberListPageResponse>(),
            )

        assertThat(roundtrippedMemberListPageResponse).isEqualTo(memberListPageResponse)
    }
}
