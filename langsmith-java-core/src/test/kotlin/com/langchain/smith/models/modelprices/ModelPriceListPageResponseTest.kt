// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.modelprices

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ModelPriceListPageResponseTest {

    @Test
    fun create() {
        val modelPriceListPageResponse =
            ModelPriceListPageResponse.builder()
                .addItem(
                    ModelPrice.builder()
                        .completionCost("completion_cost")
                        .matchPattern("match_pattern")
                        .name("name")
                        .promptCost("prompt_cost")
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .completionCostDetails(
                            ModelPrice.CompletionCostDetails.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .addMatchPath("string")
                        .modelConfigId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .promptCostDetails(
                            ModelPrice.PromptCostDetails.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .promptTokensAbove(0L)
                        .provider("provider")
                        .scope(ModelPrice.Scope.BUILTIN)
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .tenantId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(modelPriceListPageResponse.items())
            .containsExactly(
                ModelPrice.builder()
                    .completionCost("completion_cost")
                    .matchPattern("match_pattern")
                    .name("name")
                    .promptCost("prompt_cost")
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .completionCostDetails(
                        ModelPrice.CompletionCostDetails.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .addMatchPath("string")
                    .modelConfigId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .promptCostDetails(
                        ModelPrice.PromptCostDetails.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .promptTokensAbove(0L)
                    .provider("provider")
                    .scope(ModelPrice.Scope.BUILTIN)
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .tenantId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
        assertThat(modelPriceListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val modelPriceListPageResponse =
            ModelPriceListPageResponse.builder()
                .addItem(
                    ModelPrice.builder()
                        .completionCost("completion_cost")
                        .matchPattern("match_pattern")
                        .name("name")
                        .promptCost("prompt_cost")
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .completionCostDetails(
                            ModelPrice.CompletionCostDetails.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .addMatchPath("string")
                        .modelConfigId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .promptCostDetails(
                            ModelPrice.PromptCostDetails.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .promptTokensAbove(0L)
                        .provider("provider")
                        .scope(ModelPrice.Scope.BUILTIN)
                        .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .tenantId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedModelPriceListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(modelPriceListPageResponse),
                jacksonTypeRef<ModelPriceListPageResponse>(),
            )

        assertThat(roundtrippedModelPriceListPageResponse).isEqualTo(modelPriceListPageResponse)
    }
}
