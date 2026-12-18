// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.reviewers

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ReviewerCreateResponseTest {

    @Test
    fun create() {
        val reviewerCreateResponse =
            ReviewerCreateResponse.builder().identityId("identity_id").build()

        assertThat(reviewerCreateResponse.identityId()).contains("identity_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val reviewerCreateResponse =
            ReviewerCreateResponse.builder().identityId("identity_id").build()

        val roundtrippedReviewerCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(reviewerCreateResponse),
                jacksonTypeRef<ReviewerCreateResponse>(),
            )

        assertThat(roundtrippedReviewerCreateResponse).isEqualTo(reviewerCreateResponse)
    }
}
