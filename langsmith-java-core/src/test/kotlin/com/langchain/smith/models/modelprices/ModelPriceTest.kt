// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.modelprices

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ModelPriceTest {

    @Test
    fun create() {
        val modelPrice =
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

        assertThat(modelPrice.completionCost()).isEqualTo("completion_cost")
        assertThat(modelPrice.matchPattern()).isEqualTo("match_pattern")
        assertThat(modelPrice.name()).isEqualTo("name")
        assertThat(modelPrice.promptCost()).isEqualTo("prompt_cost")
        assertThat(modelPrice.id()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(modelPrice.completionCostDetails())
            .contains(
                ModelPrice.CompletionCostDetails.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(modelPrice.matchPath().getOrNull()).containsExactly("string")
        assertThat(modelPrice.modelConfigId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(modelPrice.organizationId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(modelPrice.promptCostDetails())
            .contains(
                ModelPrice.PromptCostDetails.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(modelPrice.promptTokensAbove()).contains(0L)
        assertThat(modelPrice.provider()).contains("provider")
        assertThat(modelPrice.scope()).contains(ModelPrice.Scope.BUILTIN)
        assertThat(modelPrice.startTime())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(modelPrice.tenantId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val modelPrice =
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

        val roundtrippedModelPrice =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(modelPrice),
                jacksonTypeRef<ModelPrice>(),
            )

        assertThat(roundtrippedModelPrice).isEqualTo(modelPrice)
    }
}
