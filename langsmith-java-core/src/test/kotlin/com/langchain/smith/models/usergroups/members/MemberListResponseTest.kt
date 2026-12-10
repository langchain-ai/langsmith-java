// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemberListResponseTest {

    @Test
    fun create() {
        val memberListResponse =
            MemberListResponse.builder()
                .createdAt("created_at")
                .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(memberListResponse.createdAt()).isEqualTo("created_at")
        assertThat(memberListResponse.identityId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val memberListResponse =
            MemberListResponse.builder()
                .createdAt("created_at")
                .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val roundtrippedMemberListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memberListResponse),
                jacksonTypeRef<MemberListResponse>(),
            )

        assertThat(roundtrippedMemberListResponse).isEqualTo(memberListResponse)
    }
}
