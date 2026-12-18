// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.annotationqueues

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ReviewerServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val reviewerService = client.annotationQueues().reviewers()

        val reviewer =
            reviewerService.create(
                ReviewerCreateParams.builder()
                    .queueId("queue_id")
                    .identityId("identity_id")
                    .shouldRedistribute(true)
                    .build()
            )

        reviewer.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val reviewerService = client.annotationQueues().reviewers()

        val page = reviewerService.list("queue_id")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val reviewerService = client.annotationQueues().reviewers()

        reviewerService.delete(
            ReviewerDeleteParams.builder().queueId("queue_id").identityId("identity_id").build()
        )
    }
}
