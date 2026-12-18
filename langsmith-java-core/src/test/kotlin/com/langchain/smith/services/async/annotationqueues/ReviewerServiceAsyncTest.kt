// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.annotationqueues

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ReviewerServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val reviewerServiceAsync = client.annotationQueues().reviewers()

        val reviewerFuture =
            reviewerServiceAsync.create(
                ReviewerCreateParams.builder()
                    .queueId("queue_id")
                    .identityId("identity_id")
                    .shouldRedistribute(true)
                    .build()
            )

        val reviewer = reviewerFuture.get()
        reviewer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val reviewerServiceAsync = client.annotationQueues().reviewers()

        val pageFuture = reviewerServiceAsync.list("queue_id")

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
        val reviewerServiceAsync = client.annotationQueues().reviewers()

        val future =
            reviewerServiceAsync.delete(
                ReviewerDeleteParams.builder().queueId("queue_id").identityId("identity_id").build()
            )

        val response = future.get()
    }
}
