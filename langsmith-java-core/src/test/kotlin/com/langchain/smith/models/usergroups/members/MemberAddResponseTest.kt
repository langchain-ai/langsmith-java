// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemberAddResponseTest {

    @Test
    fun create() {
        val memberAddResponse =
            MemberAddResponse.builder()
                .addStatus(
                    MemberAddResponse.Status.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(MemberAddResponse.Status.InnerStatus.CREATED)
                        .description("description")
                        .build()
                )
                .build()

        assertThat(memberAddResponse.statuses())
            .containsExactly(
                MemberAddResponse.Status.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .status(MemberAddResponse.Status.InnerStatus.CREATED)
                    .description("description")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val memberAddResponse =
            MemberAddResponse.builder()
                .addStatus(
                    MemberAddResponse.Status.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(MemberAddResponse.Status.InnerStatus.CREATED)
                        .description("description")
                        .build()
                )
                .build()

        val roundtrippedMemberAddResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(memberAddResponse),
                jacksonTypeRef<MemberAddResponse>(),
            )

        assertThat(roundtrippedMemberAddResponse).isEqualTo(memberAddResponse)
    }
}
