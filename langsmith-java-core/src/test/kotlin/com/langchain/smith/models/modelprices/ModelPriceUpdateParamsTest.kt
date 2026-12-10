// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.modelprices

import com.langchain.smith.core.JsonValue
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ModelPriceUpdateParamsTest {

    @Test
    fun create() {
        ModelPriceUpdateParams.builder()
            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .completionCost("0.000008")
            .name("gpt-4o (negotiated rate)")
            .promptCost("0.000002")
            .completionCostDetails(
                ModelPriceUpdateParams.CompletionCostDetails.builder()
                    .putAdditionalProperty("foo", JsonValue.from(0))
                    .build()
            )
            .addMatchPath("string")
            .matchPattern("^gpt-4o\$")
            .modelConfigId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .promptCostDetails(
                ModelPriceUpdateParams.PromptCostDetails.builder()
                    .putAdditionalProperty("cache_read", JsonValue.from("0.000001"))
                    .build()
            )
            .promptTokensAbove(0L)
            .provider("openai")
            .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ModelPriceUpdateParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .completionCost("0.000008")
                .name("gpt-4o (negotiated rate)")
                .promptCost("0.000002")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ModelPriceUpdateParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .completionCost("0.000008")
                .name("gpt-4o (negotiated rate)")
                .promptCost("0.000002")
                .completionCostDetails(
                    ModelPriceUpdateParams.CompletionCostDetails.builder()
                        .putAdditionalProperty("foo", JsonValue.from(0))
                        .build()
                )
                .addMatchPath("string")
                .matchPattern("^gpt-4o\$")
                .modelConfigId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .promptCostDetails(
                    ModelPriceUpdateParams.PromptCostDetails.builder()
                        .putAdditionalProperty("cache_read", JsonValue.from("0.000001"))
                        .build()
                )
                .promptTokensAbove(0L)
                .provider("openai")
                .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val body = params._body()

        assertThat(body.completionCost())
            .isEqualTo(ModelPriceUpdateParams.CompletionCost.ofString("0.000008"))
        assertThat(body.name()).isEqualTo("gpt-4o (negotiated rate)")
        assertThat(body.promptCost())
            .isEqualTo(ModelPriceUpdateParams.PromptCost.ofString("0.000002"))
        assertThat(body.completionCostDetails())
            .contains(
                ModelPriceUpdateParams.CompletionCostDetails.builder()
                    .putAdditionalProperty("foo", JsonValue.from(0))
                    .build()
            )
        assertThat(body.matchPath().getOrNull()).containsExactly("string")
        assertThat(body.matchPattern()).contains("^gpt-4o\$")
        assertThat(body.modelConfigId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.promptCostDetails())
            .contains(
                ModelPriceUpdateParams.PromptCostDetails.builder()
                    .putAdditionalProperty("cache_read", JsonValue.from("0.000001"))
                    .build()
            )
        assertThat(body.promptTokensAbove()).contains(0L)
        assertThat(body.provider()).contains("openai")
        assertThat(body.startTime()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ModelPriceUpdateParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .completionCost("0.000008")
                .name("gpt-4o (negotiated rate)")
                .promptCost("0.000002")
                .build()

        val body = params._body()

        assertThat(body.completionCost())
            .isEqualTo(ModelPriceUpdateParams.CompletionCost.ofString("0.000008"))
        assertThat(body.name()).isEqualTo("gpt-4o (negotiated rate)")
        assertThat(body.promptCost())
            .isEqualTo(ModelPriceUpdateParams.PromptCost.ofString("0.000002"))
    }
}
