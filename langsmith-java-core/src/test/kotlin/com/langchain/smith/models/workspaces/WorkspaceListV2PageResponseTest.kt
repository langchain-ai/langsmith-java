// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.workspaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WorkspaceListV2PageResponseTest {

    @Test
    fun create() {
        val workspaceListV2PageResponse =
            WorkspaceListV2PageResponse.builder()
                .addItem(
                    WorkspaceListV2Response.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .isDeleted(true)
                        .isPersonal(true)
                        .dataPlaneFrontendEnabled(true)
                        .dataPlaneName("data_plane_name")
                        .dataPlaneRegion("data_plane_region")
                        .dataPlaneUrl("data_plane_url")
                        .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addPermission("string")
                        .readOnly(true)
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .roleName("role_name")
                        .tenantHandle("tenant_handle")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(workspaceListV2PageResponse.items())
            .containsExactly(
                WorkspaceListV2Response.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .displayName("display_name")
                    .isDeleted(true)
                    .isPersonal(true)
                    .dataPlaneFrontendEnabled(true)
                    .dataPlaneName("data_plane_name")
                    .dataPlaneRegion("data_plane_region")
                    .dataPlaneUrl("data_plane_url")
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addPermission("string")
                    .readOnly(true)
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .roleName("role_name")
                    .tenantHandle("tenant_handle")
                    .build()
            )
        assertThat(workspaceListV2PageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val workspaceListV2PageResponse =
            WorkspaceListV2PageResponse.builder()
                .addItem(
                    WorkspaceListV2Response.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .displayName("display_name")
                        .isDeleted(true)
                        .isPersonal(true)
                        .dataPlaneFrontendEnabled(true)
                        .dataPlaneName("data_plane_name")
                        .dataPlaneRegion("data_plane_region")
                        .dataPlaneUrl("data_plane_url")
                        .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addPermission("string")
                        .readOnly(true)
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .roleName("role_name")
                        .tenantHandle("tenant_handle")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedWorkspaceListV2PageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(workspaceListV2PageResponse),
                jacksonTypeRef<WorkspaceListV2PageResponse>(),
            )

        assertThat(roundtrippedWorkspaceListV2PageResponse).isEqualTo(workspaceListV2PageResponse)
    }
}
