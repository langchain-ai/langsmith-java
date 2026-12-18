// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.reviewers

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ReviewerCreateParamsTest {

    @Test
    fun create() {
        ReviewerCreateParams.builder()
            .queueId("queue_id")
            .identityId("identity_id")
            .shouldRedistribute(true)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ReviewerCreateParams.builder().queueId("queue_id").identityId("identity_id").build()

        assertThat(params._pathParam(0)).isEqualTo("queue_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ReviewerCreateParams.builder()
                .queueId("queue_id")
                .identityId("identity_id")
                .shouldRedistribute(true)
                .build()

        val body = params._body()

        assertThat(body.identityId()).isEqualTo("identity_id")
        assertThat(body.shouldRedistribute()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ReviewerCreateParams.builder().queueId("queue_id").identityId("identity_id").build()

        val body = params._body()

        assertThat(body.identityId()).isEqualTo("identity_id")
    }
}
