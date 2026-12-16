// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.fleet

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class OrgServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val orgServiceAsync = client.fleet().orgs()

        val pageFuture = orgServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }
}
