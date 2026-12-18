// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.workspaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WorkspaceListV2ResponseTest {

    @Test
    fun create() {
        val workspaceListV2Response =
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

        assertThat(workspaceListV2Response.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(workspaceListV2Response.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(workspaceListV2Response.displayName()).isEqualTo("display_name")
        assertThat(workspaceListV2Response.isDeleted()).isEqualTo(true)
        assertThat(workspaceListV2Response.isPersonal()).isEqualTo(true)
        assertThat(workspaceListV2Response.dataPlaneFrontendEnabled()).contains(true)
        assertThat(workspaceListV2Response.dataPlaneName()).contains("data_plane_name")
        assertThat(workspaceListV2Response.dataPlaneRegion()).contains("data_plane_region")
        assertThat(workspaceListV2Response.dataPlaneUrl()).contains("data_plane_url")
        assertThat(workspaceListV2Response.organizationId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(workspaceListV2Response.permissions().getOrNull()).containsExactly("string")
        assertThat(workspaceListV2Response.readOnly()).contains(true)
        assertThat(workspaceListV2Response.roleId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(workspaceListV2Response.roleName()).contains("role_name")
        assertThat(workspaceListV2Response.tenantHandle()).contains("tenant_handle")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val workspaceListV2Response =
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

        val roundtrippedWorkspaceListV2Response =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(workspaceListV2Response),
                jacksonTypeRef<WorkspaceListV2Response>(),
            )

        assertThat(roundtrippedWorkspaceListV2Response).isEqualTo(workspaceListV2Response)
    }
}
