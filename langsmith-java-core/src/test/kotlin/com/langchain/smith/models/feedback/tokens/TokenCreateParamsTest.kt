// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.feedback.tokens

import com.langchain.smith.models.sessions.TimedeltaInput
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenCreateParamsTest {

    @Test
    fun create() {
        TokenCreateParams.builder()
            .body(
                FeedbackIngestTokenCreateSchema.builder()
                    .feedbackKey("feedback_key")
                    .runId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiresIn(TimedeltaInput.builder().days(0L).hours(0L).minutes(0L).build())
                    .feedbackConfig(
                        FeedbackIngestTokenCreateSchema.FeedbackConfig.builder()
                            .type(FeedbackIngestTokenCreateSchema.FeedbackConfig.Type.CONTINUOUS)
                            .allowsMultipleCategories(true)
                            .addCategory(
                                FeedbackIngestTokenCreateSchema.FeedbackConfig.Category.builder()
                                    .value(0.0)
                                    .label("x")
                                    .build()
                            )
                            .max(0.0)
                            .min(0.0)
                            .build()
                    )
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            TokenCreateParams.builder()
                .body(
                    FeedbackIngestTokenCreateSchema.builder()
                        .feedbackKey("feedback_key")
                        .runId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresIn(TimedeltaInput.builder().days(0L).hours(0L).minutes(0L).build())
                        .feedbackConfig(
                            FeedbackIngestTokenCreateSchema.FeedbackConfig.builder()
                                .type(
                                    FeedbackIngestTokenCreateSchema.FeedbackConfig.Type.CONTINUOUS
                                )
                                .allowsMultipleCategories(true)
                                .addCategory(
                                    FeedbackIngestTokenCreateSchema.FeedbackConfig.Category
                                        .builder()
                                        .value(0.0)
                                        .label("x")
                                        .build()
                                )
                                .max(0.0)
                                .min(0.0)
                                .build()
                        )
                        .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                TokenCreateParams.Body.ofFeedbackIngestTokenCreateSchema(
                    FeedbackIngestTokenCreateSchema.builder()
                        .feedbackKey("feedback_key")
                        .runId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresIn(TimedeltaInput.builder().days(0L).hours(0L).minutes(0L).build())
                        .feedbackConfig(
                            FeedbackIngestTokenCreateSchema.FeedbackConfig.builder()
                                .type(
                                    FeedbackIngestTokenCreateSchema.FeedbackConfig.Type.CONTINUOUS
                                )
                                .allowsMultipleCategories(true)
                                .addCategory(
                                    FeedbackIngestTokenCreateSchema.FeedbackConfig.Category
                                        .builder()
                                        .value(0.0)
                                        .label("x")
                                        .build()
                                )
                                .max(0.0)
                                .min(0.0)
                                .build()
                        )
                        .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TokenCreateParams.builder()
                .body(
                    FeedbackIngestTokenCreateSchema.builder()
                        .feedbackKey("feedback_key")
                        .runId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                TokenCreateParams.Body.ofFeedbackIngestTokenCreateSchema(
                    FeedbackIngestTokenCreateSchema.builder()
                        .feedbackKey("feedback_key")
                        .runId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
            )
    }
}
