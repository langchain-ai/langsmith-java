// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.orgs.tenants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TenantListResponseTest {

    @Test
    fun create() {
        val tenantListResponse =
            TenantListResponse.builder()
                .id("id")
                .createdAt("created_at")
                .dataPlaneName("data_plane_name")
                .dataPlaneRegion("data_plane_region")
                .dataPlaneUrl("data_plane_url")
                .isPersonal(true)
                .name("name")
                .organizationId("organization_id")
                .addPermission("string")
                .tenantHandle("tenant_handle")
                .build()

        assertThat(tenantListResponse.id()).contains("id")
        assertThat(tenantListResponse.createdAt()).contains("created_at")
        assertThat(tenantListResponse.dataPlaneName()).contains("data_plane_name")
        assertThat(tenantListResponse.dataPlaneRegion()).contains("data_plane_region")
        assertThat(tenantListResponse.dataPlaneUrl()).contains("data_plane_url")
        assertThat(tenantListResponse.isPersonal()).contains(true)
        assertThat(tenantListResponse.name()).contains("name")
        assertThat(tenantListResponse.organizationId()).contains("organization_id")
        assertThat(tenantListResponse.permissions().getOrNull()).containsExactly("string")
        assertThat(tenantListResponse.tenantHandle()).contains("tenant_handle")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tenantListResponse =
            TenantListResponse.builder()
                .id("id")
                .createdAt("created_at")
                .dataPlaneName("data_plane_name")
                .dataPlaneRegion("data_plane_region")
                .dataPlaneUrl("data_plane_url")
                .isPersonal(true)
                .name("name")
                .organizationId("organization_id")
                .addPermission("string")
                .tenantHandle("tenant_handle")
                .build()

        val roundtrippedTenantListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tenantListResponse),
                jacksonTypeRef<TenantListResponse>(),
            )

        assertThat(roundtrippedTenantListResponse).isEqualTo(tenantListResponse)
    }
}
