// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sandboxes

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogQueryParams
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogRetrieveParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class NetworkLogServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val networkLogServiceAsync = client.sandboxes().networkLogs()

        val networkActivityFuture =
            networkLogServiceAsync.retrieve(
                NetworkLogRetrieveParams.builder()
                    .sandboxId("sandbox_id")
                    .activityId("activity_id")
                    .build()
            )

        val networkActivity = networkActivityFuture.get()
        networkActivity.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun query() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val networkLogServiceAsync = client.sandboxes().networkLogs()

        val responseFuture =
            networkLogServiceAsync.query(
                NetworkLogQueryParams.builder()
                    .sandboxId("sandbox_id")
                    .addAuthVerdict("string")
                    .cursor("cursor")
                    .destination("destination")
                    .addDestinationPort(0L)
                    .addDirection("string")
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addHttpStatus(0L)
                    .addMethod("string")
                    .addOutcome("string")
                    .pageSize(0L)
                    .parentActivityId("parent_activity_id")
                    .addPolicyVerdict("string")
                    .addProtocol("string")
                    .search("search")
                    .addServicePort(0L)
                    .since("since")
                    .addSource("string")
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addVisibility("string")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
