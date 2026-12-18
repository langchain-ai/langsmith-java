// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.workspaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WorkspaceListV1ResponseTest {

    @Test
    fun create() {
        val workspaceListV1Response =
            WorkspaceListV1Response.builder()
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

        assertThat(workspaceListV1Response.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(workspaceListV1Response.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(workspaceListV1Response.displayName()).isEqualTo("display_name")
        assertThat(workspaceListV1Response.isDeleted()).isEqualTo(true)
        assertThat(workspaceListV1Response.isPersonal()).isEqualTo(true)
        assertThat(workspaceListV1Response.dataPlaneFrontendEnabled()).contains(true)
        assertThat(workspaceListV1Response.dataPlaneName()).contains("data_plane_name")
        assertThat(workspaceListV1Response.dataPlaneRegion()).contains("data_plane_region")
        assertThat(workspaceListV1Response.dataPlaneUrl()).contains("data_plane_url")
        assertThat(workspaceListV1Response.organizationId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(workspaceListV1Response.permissions().getOrNull()).containsExactly("string")
        assertThat(workspaceListV1Response.readOnly()).contains(true)
        assertThat(workspaceListV1Response.roleId())
            .contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(workspaceListV1Response.roleName()).contains("role_name")
        assertThat(workspaceListV1Response.tenantHandle()).contains("tenant_handle")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val workspaceListV1Response =
            WorkspaceListV1Response.builder()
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

        val roundtrippedWorkspaceListV1Response =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(workspaceListV1Response),
                jacksonTypeRef<WorkspaceListV1Response>(),
            )

        assertThat(roundtrippedWorkspaceListV1Response).isEqualTo(workspaceListV1Response)
    }
}
