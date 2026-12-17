// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.evaluators

import com.langchain.smith.core.JsonValue
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EvaluatorCreateRuleParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.displayName()).isEqualTo("display_name")
        assertThat(body.samplingRate()).isEqualTo(0.0)
        assertThat(body.addToAnnotationQueueId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.addToDatasetId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.addToDatasetPreferCorrection()).contains(true)
        assertThat(body.alerts().getOrNull())
            .containsExactly(
                EvaluatorPagerdutyAlert.builder()
                    .routingKey("routing_key")
                    .severity(EvaluatorPagerdutyAlert.Severity.CRITICAL)
                    .summary("summary")
                    .type(EvaluatorPagerdutyAlert.Type.PAGERDUTY)
                    .build()
            )
        assertThat(body.backfillFrom()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.codeEvaluators().getOrNull())
            .containsExactly(
                CodeEvaluatorTopLevel.builder()
                    .code("code")
                    .advancedFeaturesEnabled(true)
                    .codeEvaluatorInput(CodeEvaluatorTopLevel.CodeEvaluatorInput.THREAD)
                    .language(CodeEvaluatorTopLevel.Language.PYTHON)
                    .requireAttachments(true)
                    .build()
            )
        assertThat(body.createAlignmentQueue()).contains(true)
        assertThat(body.datasetId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.evaluatorId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.evaluatorVersion()).contains(0L)
        assertThat(body.evaluators().getOrNull())
            .containsExactly(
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
        assertThat(body.extendAnnotationQueueTraceRetention()).contains(true)
        assertThat(body.extendDatasetTraceRetention()).contains(true)
        assertThat(body.extendEvaluatorTraceRetention()).contains(true)
        assertThat(body.extendOnly()).contains(true)
        assertThat(body.extendWebhookTraceRetention()).contains(true)
        assertThat(body.filter()).contains("filter")
        assertThat(body.groupBy()).contains(EvaluatorCreateRuleParams.GroupBy.THREAD_ID)
        assertThat(body.includeExtendedStats()).contains(true)
        assertThat(body.isEnabled()).contains(true)
        assertThat(body.isTracingDisabled()).contains(true)
        assertThat(body.numFewShotExamples()).contains(0L)
        assertThat(body.sessionId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.spendLimit())
            .contains(
                EvaluatorCreateRuleParams.SpendLimit.builder()
                    .limitUsd(1.0)
                    .window(EvaluatorCreateRuleParams.SpendLimit.Window.WEEKLY)
                    .build()
            )
        assertThat(body.threadFilter()).contains("thread_filter")
        assertThat(body.traceFilter()).contains("trace_filter")
        assertThat(body.tracerSessionIssueId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.isTransient()).contains(true)
        assertThat(body.treeFilter()).contains("tree_filter")
        assertThat(body.useCorrectionsDataset()).contains(true)
        assertThat(body.webhooks().getOrNull())
            .containsExactly(
                EvaluatorWebhook.builder()
                    .url("url")
                    .headers(
                        EvaluatorWebhook.Headers.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            EvaluatorCreateRuleParams.builder()
                .displayName("display_name")
                .samplingRate(0.0)
                .build()

        val body = params._body()

        assertThat(body.displayName()).isEqualTo("display_name")
        assertThat(body.samplingRate()).isEqualTo(0.0)
    }
}
