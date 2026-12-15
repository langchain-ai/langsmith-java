// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.workspaces.WorkspaceCreateParams
import com.langchain.smith.models.workspaces.WorkspaceListParams
import com.langchain.smith.models.workspaces.WorkspaceListV1Params
import com.langchain.smith.models.workspaces.WorkspaceRetrieveParams
import com.langchain.smith.models.workspaces.WorkspaceUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class WorkspaceServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.workspaces()

        val workspace =
            workspaceService.create(
                WorkspaceCreateParams.builder()
                    .displayName("display_name")
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .tenantHandle("tenant_handle")
                    .build()
            )

        workspace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.workspaces()

        val workspace =
            workspaceService.retrieve(
                WorkspaceRetrieveParams.builder()
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .dataPlaneId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .includeDeleted(true)
                    .build()
            )

        workspace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.workspaces()

        val workspace =
            workspaceService.update(
                WorkspaceUpdateParams.builder()
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .displayName("display_name")
                    .build()
            )

        workspace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.workspaces()

        val workspace = workspaceService.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        workspace.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listV1() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.workspaces()

        val response =
            workspaceService.listV1(
                WorkspaceListV1Params.builder()
                    .dataPlaneId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .includeDeleted(true)
                    .build()
            )

        response.forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listV2() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.workspaces()

        val page = workspaceService.listV2()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.workspaces()

        val workspaces =
            workspaceService.list(
                WorkspaceListParams.builder()
                    .dataPlaneId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .includeDeleted(true)
                    .build()
            )

        workspaces.forEach { it.validate() }
    }
}
