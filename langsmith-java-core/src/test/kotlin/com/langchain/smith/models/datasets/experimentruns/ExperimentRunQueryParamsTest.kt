// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.datasets.experimentruns

import com.langchain.smith.core.JsonValue
import com.langchain.smith.models.runs.RunSelectField
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExperimentRunQueryParamsTest {

    @Test
    fun create() {
        ExperimentRunQueryParams.builder()
            .datasetId("dataset_id")
            .comparativeExperimentId("comparative_experiment_id")
            .cursor("cursor")
            .exampleFilter(
                ExperimentRunQueryParams.ExampleFilter.builder()
                    .addOutput(
                        ExperimentRunQueryParams.ExampleFilter.Output.builder()
                            .key(
                                ExperimentRunQueryParams.ExampleFilter.Output.Key.builder()
                                    .operator(
                                        ExperimentRunQueryParams.ExampleFilter.Output.Key.Operator
                                            .EQ
                                    )
                                    .value(JsonValue.from(mapOf<String, Any>()))
                                    .build()
                            )
                            .value(
                                ExperimentRunQueryParams.ExampleFilter.Output.Value.builder()
                                    .operator(
                                        ExperimentRunQueryParams.ExampleFilter.Output.Value.Operator
                                            .CONTAINS
                                    )
                                    .value("x")
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
            .addExampleId("string")
            .addExperimentId("string")
            .filters(
                ExperimentRunQueryParams.Filters.builder()
                    .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                    .build()
            )
            .pageSize(0L)
            .addSelect(RunSelectField.ID)
            .sort(ExperimentRunQueryParams.Sort.builder().by("by").order("order").build())
            .build()
    }

    @Test
    fun pathParams() {
        val params = ExperimentRunQueryParams.builder().datasetId("dataset_id").build()

        assertThat(params._pathParam(0)).isEqualTo("dataset_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ExperimentRunQueryParams.builder()
                .datasetId("dataset_id")
                .comparativeExperimentId("comparative_experiment_id")
                .cursor("cursor")
                .exampleFilter(
                    ExperimentRunQueryParams.ExampleFilter.builder()
                        .addOutput(
                            ExperimentRunQueryParams.ExampleFilter.Output.builder()
                                .key(
                                    ExperimentRunQueryParams.ExampleFilter.Output.Key.builder()
                                        .operator(
                                            ExperimentRunQueryParams.ExampleFilter.Output.Key
                                                .Operator
                                                .EQ
                                        )
                                        .value(JsonValue.from(mapOf<String, Any>()))
                                        .build()
                                )
                                .value(
                                    ExperimentRunQueryParams.ExampleFilter.Output.Value.builder()
                                        .operator(
                                            ExperimentRunQueryParams.ExampleFilter.Output.Value
                                                .Operator
                                                .CONTAINS
                                        )
                                        .value("x")
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .addExampleId("string")
                .addExperimentId("string")
                .filters(
                    ExperimentRunQueryParams.Filters.builder()
                        .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                        .build()
                )
                .pageSize(0L)
                .addSelect(RunSelectField.ID)
                .sort(ExperimentRunQueryParams.Sort.builder().by("by").order("order").build())
                .build()

        val body = params._body()

        assertThat(body.comparativeExperimentId()).contains("comparative_experiment_id")
        assertThat(body.cursor()).contains("cursor")
        assertThat(body.exampleFilter())
            .contains(
                ExperimentRunQueryParams.ExampleFilter.builder()
                    .addOutput(
                        ExperimentRunQueryParams.ExampleFilter.Output.builder()
                            .key(
                                ExperimentRunQueryParams.ExampleFilter.Output.Key.builder()
                                    .operator(
                                        ExperimentRunQueryParams.ExampleFilter.Output.Key.Operator
                                            .EQ
                                    )
                                    .value(JsonValue.from(mapOf<String, Any>()))
                                    .build()
                            )
                            .value(
                                ExperimentRunQueryParams.ExampleFilter.Output.Value.builder()
                                    .operator(
                                        ExperimentRunQueryParams.ExampleFilter.Output.Value.Operator
                                            .CONTAINS
                                    )
                                    .value("x")
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(body.exampleIds().getOrNull()).containsExactly("string")
        assertThat(body.experimentIds().getOrNull()).containsExactly("string")
        assertThat(body.filters())
            .contains(
                ExperimentRunQueryParams.Filters.builder()
                    .putAdditionalProperty("foo", JsonValue.from(listOf("string")))
                    .build()
            )
        assertThat(body.pageSize()).contains(0L)
        assertThat(body.selects().getOrNull()).containsExactly(RunSelectField.ID)
        assertThat(body.sort())
            .contains(ExperimentRunQueryParams.Sort.builder().by("by").order("order").build())
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = ExperimentRunQueryParams.builder().datasetId("dataset_id").build()

        val body = params._body()
    }
}
