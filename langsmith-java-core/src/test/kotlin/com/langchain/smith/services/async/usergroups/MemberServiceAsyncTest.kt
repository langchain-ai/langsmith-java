// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.usergroups

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.usergroups.members.MemberAddParams
import com.langchain.smith.models.usergroups.members.MemberDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MemberServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val memberServiceAsync = client.userGroups().members()

        val pageFuture = memberServiceAsync.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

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
        val memberServiceAsync = client.userGroups().members()

        val future =
            memberServiceAsync.delete(
                MemberDeleteParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun add() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val memberServiceAsync = client.userGroups().members()

        val responseFuture =
            memberServiceAsync.add(
                MemberAddParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addIdentityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listWorkspace() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val memberServiceAsync = client.userGroups().members()

        val pageFuture = memberServiceAsync.listWorkspace("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val page = pageFuture.get()
        page.response().validate()
    }
}
