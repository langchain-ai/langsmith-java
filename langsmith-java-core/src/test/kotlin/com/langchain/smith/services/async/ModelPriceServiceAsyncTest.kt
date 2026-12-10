// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.core.JsonValue
import com.langchain.smith.models.modelprices.ModelPriceCreateParams
import com.langchain.smith.models.modelprices.ModelPriceUpdateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ModelPriceServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val modelPriceServiceAsync = client.modelPrices()

        val modelPriceFuture =
            modelPriceServiceAsync.create(
                ModelPriceCreateParams.builder()
                    .completionCost("0.000008")
                    .name("gpt-4o (negotiated rate)")
                    .promptCost("0.000002")
                    .completionCostDetails(
                        ModelPriceCreateParams.CompletionCostDetails.builder()
                            .putAdditionalProperty("foo", JsonValue.from(0))
                            .build()
                    )
                    .addMatchPath("string")
                    .matchPattern("^gpt-4o\$")
                    .modelConfigId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .promptCostDetails(
                        ModelPriceCreateParams.PromptCostDetails.builder()
                            .putAdditionalProperty("cache_read", JsonValue.from("0.000001"))
                            .build()
                    )
                    .promptTokensAbove(0L)
                    .provider("openai")
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val modelPrice = modelPriceFuture.get()
        modelPrice.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val modelPriceServiceAsync = client.modelPrices()

        val modelPriceFuture =
            modelPriceServiceAsync.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val modelPrice = modelPriceFuture.get()
        modelPrice.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val modelPriceServiceAsync = client.modelPrices()

        val modelPriceFuture =
            modelPriceServiceAsync.update(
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
            )

        val modelPrice = modelPriceFuture.get()
        modelPrice.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val modelPriceServiceAsync = client.modelPrices()

        val pageFuture = modelPriceServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val modelPriceServiceAsync = client.modelPrices()

        val future = modelPriceServiceAsync.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = future.get()
    }
}
