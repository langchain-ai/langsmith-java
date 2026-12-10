// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.usergroups

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.usergroups.workspaces.WorkspaceCreateParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceDeleteParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceRetrieveParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class WorkspaceServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val workspaceServiceAsync = client.userGroups().workspaces()

        val userGroupWorkspaceGrantFuture =
            workspaceServiceAsync.create(
                WorkspaceCreateParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val userGroupWorkspaceGrant = userGroupWorkspaceGrantFuture.get()
        userGroupWorkspaceGrant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val workspaceServiceAsync = client.userGroups().workspaces()

        val userGroupWorkspaceGrantFuture =
            workspaceServiceAsync.retrieve(
                WorkspaceRetrieveParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val userGroupWorkspaceGrant = userGroupWorkspaceGrantFuture.get()
        userGroupWorkspaceGrant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val workspaceServiceAsync = client.userGroups().workspaces()

        val userGroupWorkspaceGrantFuture =
            workspaceServiceAsync.update(
                WorkspaceUpdateParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val userGroupWorkspaceGrant = userGroupWorkspaceGrantFuture.get()
        userGroupWorkspaceGrant.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val workspaceServiceAsync = client.userGroups().workspaces()

        val pageFuture = workspaceServiceAsync.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val workspaceServiceAsync = client.userGroups().workspaces()

        val future =
            workspaceServiceAsync.delete(
                WorkspaceDeleteParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val response = future.get()
    }
}
