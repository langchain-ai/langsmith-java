// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.usergroups.UserGroupCreateParams
import com.langchain.smith.models.usergroups.UserGroupUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class UserGroupServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val userGroupService = client.userGroups()

        val userGroup =
            userGroupService.create(
                UserGroupCreateParams.builder()
                    .name("x")
                    .description("description")
                    .parentUserGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        userGroup.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val userGroupService = client.userGroups()

        val userGroup = userGroupService.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        userGroup.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val userGroupService = client.userGroups()

        val userGroup =
            userGroupService.update(
                UserGroupUpdateParams.builder()
                    .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .description("description")
                    .idpGroupName("x")
                    .idpSyncEnabled(true)
                    .name("x")
                    .build()
            )

        userGroup.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val userGroupService = client.userGroups()

        val page = userGroupService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val userGroupService = client.userGroups()

        userGroupService.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }
}
