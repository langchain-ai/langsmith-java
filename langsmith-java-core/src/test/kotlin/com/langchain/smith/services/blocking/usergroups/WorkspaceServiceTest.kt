// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.usergroups

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.usergroups.workspaces.WorkspaceCreateParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceDeleteParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceRetrieveParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class WorkspaceServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.userGroups().workspaces()

        val userGroupWorkspaceGrant =
            workspaceService.create(
                WorkspaceCreateParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        userGroupWorkspaceGrant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.userGroups().workspaces()

        val userGroupWorkspaceGrant =
            workspaceService.retrieve(
                WorkspaceRetrieveParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        userGroupWorkspaceGrant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.userGroups().workspaces()

        val userGroupWorkspaceGrant =
            workspaceService.update(
                WorkspaceUpdateParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        userGroupWorkspaceGrant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.userGroups().workspaces()

        val page = workspaceService.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val workspaceService = client.userGroups().workspaces()

        workspaceService.delete(
            WorkspaceDeleteParams.builder()
                .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()
        )
    }
}
