// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.evaluators

import com.langchain.smith.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EvaluatorCreateTrajectoryModelParamsTest {

    @Test
    fun create() {
        EvaluatorCreateTrajectoryModelParams.builder()
            .displayName("display_name")
            .questions(
                EvaluatorCreateTrajectoryModelParams.Questions.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "instructions" to "instructions",
                                "type" to "noul",
                                "levels" to listOf("string"),
                                "no" to "no",
                                "options" to listOf("string"),
                                "yes" to "yes",
                            )
                        ),
                    )
                    .build()
            )
            .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .filter("filter")
            .samplingRate(0.0)
            .build()
    }

    @Test
    fun body() {
        val params =
            EvaluatorCreateTrajectoryModelParams.builder()
                .displayName("display_name")
                .questions(
                    EvaluatorCreateTrajectoryModelParams.Questions.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "instructions" to "instructions",
                                    "type" to "noul",
                                    "levels" to listOf("string"),
                                    "no" to "no",
                                    "options" to listOf("string"),
                                    "yes" to "yes",
                                )
                            ),
                        )
                        .build()
                )
                .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .filter("filter")
                .samplingRate(0.0)
                .build()

        val body = params._body()

        assertThat(body.displayName()).isEqualTo("display_name")
        assertThat(body.questions())
            .isEqualTo(
                EvaluatorCreateTrajectoryModelParams.Questions.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "instructions" to "instructions",
                                "type" to "noul",
                                "levels" to listOf("string"),
                                "no" to "no",
                                "options" to listOf("string"),
                                "yes" to "yes",
                            )
                        ),
                    )
                    .build()
            )
        assertThat(body.sessionId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.filter()).contains("filter")
        assertThat(body.samplingRate()).contains(0.0)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            EvaluatorCreateTrajectoryModelParams.builder()
                .displayName("display_name")
                .questions(
                    EvaluatorCreateTrajectoryModelParams.Questions.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf("instructions" to "instructions", "type" to "noul")
                            ),
                        )
                        .build()
                )
                .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val body = params._body()

        assertThat(body.displayName()).isEqualTo("display_name")
        assertThat(body.questions())
            .isEqualTo(
                EvaluatorCreateTrajectoryModelParams.Questions.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(mapOf("instructions" to "instructions", "type" to "noul")),
                    )
                    .build()
            )
        assertThat(body.sessionId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }
}
