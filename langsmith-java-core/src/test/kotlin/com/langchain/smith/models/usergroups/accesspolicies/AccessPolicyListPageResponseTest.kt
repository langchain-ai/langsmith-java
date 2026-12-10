// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.accesspolicies

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AccessPolicyListPageResponseTest {

    @Test
    fun create() {
        val accessPolicyListPageResponse =
            AccessPolicyListPageResponse.builder()
                .addItem(
                    UserGroupAccessPolicy.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .attachedAt("attached_at")
                        .description("description")
                        .effect(UserGroupAccessPolicy.Effect.ALLOW)
                        .name("name")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(accessPolicyListPageResponse.items())
            .containsExactly(
                UserGroupAccessPolicy.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .attachedAt("attached_at")
                    .description("description")
                    .effect(UserGroupAccessPolicy.Effect.ALLOW)
                    .name("name")
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
        assertThat(accessPolicyListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val accessPolicyListPageResponse =
            AccessPolicyListPageResponse.builder()
                .addItem(
                    UserGroupAccessPolicy.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .attachedAt("attached_at")
                        .description("description")
                        .effect(UserGroupAccessPolicy.Effect.ALLOW)
                        .name("name")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedAccessPolicyListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(accessPolicyListPageResponse),
                jacksonTypeRef<AccessPolicyListPageResponse>(),
            )

        assertThat(roundtrippedAccessPolicyListPageResponse).isEqualTo(accessPolicyListPageResponse)
    }
}
