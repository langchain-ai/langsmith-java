// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.fleet.orgs

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TenantServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val tenantService = client.fleet().orgs().tenants()

        val page = tenantService.list("org_id")

        page.response().validate()
    }
}
