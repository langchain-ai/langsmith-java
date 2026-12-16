// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.fleet

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class OrgServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val orgService = client.fleet().orgs()

        val page = orgService.list()

        page.response().validate()
    }
}
