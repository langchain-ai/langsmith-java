// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.orgs.tenants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TenantListPageResponseTest {

    @Test
    fun create() {
        val tenantListPageResponse =
            TenantListPageResponse.builder()
                .addItem(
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
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(tenantListPageResponse.items().getOrNull())
            .containsExactly(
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
            )
        assertThat(tenantListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tenantListPageResponse =
            TenantListPageResponse.builder()
                .addItem(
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
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedTenantListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tenantListPageResponse),
                jacksonTypeRef<TenantListPageResponse>(),
            )

        assertThat(roundtrippedTenantListPageResponse).isEqualTo(tenantListPageResponse)
    }
}
