// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.usergroups

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyAttachParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AccessPolicyServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val accessPolicyServiceAsync = client.userGroups().accessPolicies()

        val pageFuture = accessPolicyServiceAsync.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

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
        val accessPolicyServiceAsync = client.userGroups().accessPolicies()

        val future =
            accessPolicyServiceAsync.delete(
                AccessPolicyDeleteParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .accessPolicyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun attach() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val accessPolicyServiceAsync = client.userGroups().accessPolicies()

        val userGroupAccessPolicyFuture =
            accessPolicyServiceAsync.attach(
                AccessPolicyAttachParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .accessPolicyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val userGroupAccessPolicy = userGroupAccessPolicyFuture.get()
        userGroupAccessPolicy.validate()
    }
}
