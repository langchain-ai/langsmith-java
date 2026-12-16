// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.orgs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class OrgListResponseTest {

    @Test
    fun create() {
        val orgListResponse =
            OrgListResponse.builder().id("id").displayName("display_name").isPersonal(true).build()

        assertThat(orgListResponse.id()).contains("id")
        assertThat(orgListResponse.displayName()).contains("display_name")
        assertThat(orgListResponse.isPersonal()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val orgListResponse =
            OrgListResponse.builder().id("id").displayName("display_name").isPersonal(true).build()

        val roundtrippedOrgListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(orgListResponse),
                jacksonTypeRef<OrgListResponse>(),
            )

        assertThat(roundtrippedOrgListResponse).isEqualTo(orgListResponse)
    }
}
