// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.usergroups

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.usergroups.members.MemberAddParams
import com.langchain.smith.models.usergroups.members.MemberDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MemberServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val memberService = client.userGroups().members()

        val page = memberService.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val memberService = client.userGroups().members()

        memberService.delete(
            MemberDeleteParams.builder()
                .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .identityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()
        )
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun add() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val memberService = client.userGroups().members()

        val response =
            memberService.add(
                MemberAddParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addIdentityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listWorkspace() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val memberService = client.userGroups().members()

        val page = memberService.listWorkspace("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        page.response().validate()
    }
}
