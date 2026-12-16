// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.orgs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrgListPageResponseTest {

    @Test
    fun create() {
        val orgListPageResponse =
            OrgListPageResponse.builder()
                .addItem(
                    OrgListResponse.builder()
                        .id("id")
                        .displayName("display_name")
                        .isPersonal(true)
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(orgListPageResponse.items().getOrNull())
            .containsExactly(
                OrgListResponse.builder()
                    .id("id")
                    .displayName("display_name")
                    .isPersonal(true)
                    .build()
            )
        assertThat(orgListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val orgListPageResponse =
            OrgListPageResponse.builder()
                .addItem(
                    OrgListResponse.builder()
                        .id("id")
                        .displayName("display_name")
                        .isPersonal(true)
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedOrgListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(orgListPageResponse),
                jacksonTypeRef<OrgListPageResponse>(),
            )

        assertThat(roundtrippedOrgListPageResponse).isEqualTo(orgListPageResponse)
    }
}
