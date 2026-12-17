// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.core.JsonValue
import com.langchain.smith.models.evaluators.CodeEvaluatorTopLevel
import com.langchain.smith.models.evaluators.EvaluatorCreateDecisionModelParams
import com.langchain.smith.models.evaluators.EvaluatorCreateRuleParams
import com.langchain.smith.models.evaluators.EvaluatorCreateTrajectoryModelParams
import com.langchain.smith.models.evaluators.EvaluatorListParams
import com.langchain.smith.models.evaluators.EvaluatorPagerdutyAlert
import com.langchain.smith.models.evaluators.EvaluatorTopLevel
import com.langchain.smith.models.evaluators.EvaluatorWebhook
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class EvaluatorServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val evaluatorServiceAsync = client.evaluators()

        val evaluatorsFuture =
            evaluatorServiceAsync.list(
                EvaluatorListParams.builder()
                    .addId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .datasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluatorId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .includeBackfillProgress(true)
                    .nameContains("name_contains")
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addTagValueId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addTagValueId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .type(EvaluatorListParams.Type.SESSION)
                    .build()
            )

        val evaluators = evaluatorsFuture.get()
        evaluators.forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createDecisionModel() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val evaluatorServiceAsync = client.evaluators()

        val evaluatorFuture =
            evaluatorServiceAsync.createDecisionModel(
                EvaluatorCreateDecisionModelParams.builder()
                    .displayName("display_name")
                    .addPrompt(
                        listOf(
                            JsonValue.from(mapOf<String, Any>()),
                            JsonValue.from(mapOf<String, Any>()),
                        )
                    )
                    .questions(
                        EvaluatorCreateDecisionModelParams.Questions.builder()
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
                    .baseUrl("base_url")
                    .datasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .filter("filter")
                    .groupBy(EvaluatorCreateDecisionModelParams.GroupBy.THREAD_ID)
                    .maxRetries(0L)
                    .model("model")
                    .modelHeaders(
                        EvaluatorCreateDecisionModelParams.ModelHeaders.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .playgroundSettingsId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .provider(EvaluatorCreateDecisionModelParams.Provider.TYPESAFE)
                    .samplingRate(0.0)
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .templateFormat(EvaluatorCreateDecisionModelParams.TemplateFormat.MUSTACHE)
                    .timeoutSeconds(0L)
                    .variableMapping(
                        EvaluatorCreateDecisionModelParams.VariableMapping.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )

        val evaluator = evaluatorFuture.get()
        evaluator.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createRule() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val evaluatorServiceAsync = client.evaluators()

        val evaluatorFuture =
            evaluatorServiceAsync.createRule(
                EvaluatorCreateRuleParams.builder()
                    .displayName("display_name")
                    .samplingRate(0.0)
                    .addToAnnotationQueueId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addToDatasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addToDatasetPreferCorrection(true)
                    .addAlert(
                        EvaluatorPagerdutyAlert.builder()
                            .routingKey("routing_key")
                            .severity(EvaluatorPagerdutyAlert.Severity.CRITICAL)
                            .summary("summary")
                            .type(EvaluatorPagerdutyAlert.Type.PAGERDUTY)
                            .build()
                    )
                    .backfillFrom(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addCodeEvaluator(
                        CodeEvaluatorTopLevel.builder()
                            .code("code")
                            .advancedFeaturesEnabled(true)
                            .codeEvaluatorInput(CodeEvaluatorTopLevel.CodeEvaluatorInput.THREAD)
                            .language(CodeEvaluatorTopLevel.Language.PYTHON)
                            .requireAttachments(true)
                            .build()
                    )
                    .createAlignmentQueue(true)
                    .datasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluatorId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .evaluatorVersion(0L)
                    .addEvaluator(
                        EvaluatorTopLevel.builder()
                            .structured(
                                EvaluatorTopLevel.Structured.builder()
                                    .hubRef("hub_ref")
                                    .model(
                                        EvaluatorTopLevel.Structured.Model.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .playgroundSettingsId("playground_settings_id")
                                    .addPrompt(
                                        listOf(
                                            JsonValue.from(mapOf<String, Any>()),
                                            JsonValue.from(mapOf<String, Any>()),
                                        )
                                    )
                                    .schema(
                                        EvaluatorTopLevel.Structured.Schema.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                                            .build()
                                    )
                                    .templateFormat("template_format")
                                    .variableMapping(
                                        EvaluatorTopLevel.Structured.VariableMapping.builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .extendAnnotationQueueTraceRetention(true)
                    .extendDatasetTraceRetention(true)
                    .extendEvaluatorTraceRetention(true)
                    .extendOnly(true)
                    .extendWebhookTraceRetention(true)
                    .filter("filter")
                    .groupBy(EvaluatorCreateRuleParams.GroupBy.THREAD_ID)
                    .includeExtendedStats(true)
                    .isEnabled(true)
                    .isTracingDisabled(true)
                    .numFewShotExamples(0L)
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .spendLimit(
                        EvaluatorCreateRuleParams.SpendLimit.builder()
                            .limitUsd(1.0)
                            .window(EvaluatorCreateRuleParams.SpendLimit.Window.WEEKLY)
                            .build()
                    )
                    .threadFilter("thread_filter")
                    .traceFilter("trace_filter")
                    .tracerSessionIssueId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .isTransient(true)
                    .treeFilter("tree_filter")
                    .useCorrectionsDataset(true)
                    .addWebhook(
                        EvaluatorWebhook.builder()
                            .url("url")
                            .headers(
                                EvaluatorWebhook.Headers.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val evaluator = evaluatorFuture.get()
        evaluator.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createTrajectoryModel() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val evaluatorServiceAsync = client.evaluators()

        val evaluatorFuture =
            evaluatorServiceAsync.createTrajectoryModel(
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
            )

        val evaluator = evaluatorFuture.get()
        evaluator.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listV2() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val evaluatorServiceAsync = client.evaluators()

        val pageFuture = evaluatorServiceAsync.listV2()

        val page = pageFuture.get()
        page.response().validate()
    }
}
