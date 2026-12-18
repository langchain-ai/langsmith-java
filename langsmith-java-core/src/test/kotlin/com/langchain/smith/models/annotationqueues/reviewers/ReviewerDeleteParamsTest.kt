// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.reviewers

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ReviewerDeleteParamsTest {

    @Test
    fun create() {
        ReviewerDeleteParams.builder().queueId("queue_id").identityId("identity_id").build()
    }

    @Test
    fun pathParams() {
        val params =
            ReviewerDeleteParams.builder().queueId("queue_id").identityId("identity_id").build()

        assertThat(params._pathParam(0)).isEqualTo("queue_id")
        assertThat(params._pathParam(1)).isEqualTo("identity_id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
