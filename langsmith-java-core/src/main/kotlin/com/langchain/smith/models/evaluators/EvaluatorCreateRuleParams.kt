// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.evaluators

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.BaseDeserializer
import com.langchain.smith.core.BaseSerializer
import com.langchain.smith.core.Enum
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.Params
import com.langchain.smith.core.allMaxBy
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.getOrThrow
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Create a run rule (automation) on a tracing project or dataset.
 *
 * The rule picks runs by filter and sampling rate, then evaluates them, adds them to an annotation
 * queue or dataset, or sends them to webhooks. Set exactly one of session_id and dataset_id.
 * Requires the rules:create permission.
 */
class EvaluatorCreateRuleParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Name of the rule.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun displayName(): String = body.displayName()

    /**
     * Fraction of matching runs the rule processes, from 0 to 1. 1 processes every matching run; 0
     * processes none.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun samplingRate(): Double = body.samplingRate()

    /**
     * ID of an annotation queue to add matching runs to.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun addToAnnotationQueueId(): Optional<String> = body.addToAnnotationQueueId()

    /**
     * ID of a dataset to add matching runs to as examples.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun addToDatasetId(): Optional<String> = body.addToDatasetId()

    /**
     * Whether examples added to add_to_dataset_id use a run's corrected output when it has one.
     * Needs add_to_dataset_id.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun addToDatasetPreferCorrection(): Optional<Boolean> = body.addToDatasetPreferCorrection()

    /**
     * No longer supported. A non-empty list is rejected.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun alerts(): Optional<List<EvaluatorPagerdutyAlert>> = body.alerts()

    /**
     * Start time (RFC 3339) of a one-time backfill over runs that already exist. Unset processes
     * only runs that arrive after the rule is created. A backfill starts only when the rule is
     * created.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun backfillFrom(): Optional<OffsetDateTime> = body.backfillFrom()

    /**
     * An inline code evaluator for the rule, as a list of one item with code and language (python
     * or javascript).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun codeEvaluators(): Optional<List<CodeEvaluatorTopLevel>> = body.codeEvaluators()

    /**
     * Whether to create an annotation queue for aligning the evaluator with human judgments. Needs
     * an LLM evaluator.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createAlignmentQueue(): Optional<Boolean> = body.createAlignmentQueue()

    /**
     * ID of the dataset whose experiment runs the rule processes. Set exactly one of session_id and
     * dataset_id.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun datasetId(): Optional<String> = body.datasetId()

    /**
     * ID of an existing evaluator to attach to the rule, instead of an inline evaluator.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun evaluatorId(): Optional<String> = body.evaluatorId()

    /**
     * Version of the evaluator format. Ignored on create, where the server picks the version; on
     * update, unset keeps the stored version.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun evaluatorVersion(): Optional<Long> = body.evaluatorVersion()

    /**
     * An inline LLM-as-judge evaluator for the rule, as a list of one item with a structured key
     * (prompt, model, schema, variable_mapping). A rule has at most one evaluator across
     * evaluators, code_evaluators and evaluator_id.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun evaluators(): Optional<List<EvaluatorTopLevel>> = body.evaluators()

    /**
     * Whether traces the rule adds to an annotation queue upgrade to extended retention. Unset
     * means true, or false on a transient rule.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun extendAnnotationQueueTraceRetention(): Optional<Boolean> =
        body.extendAnnotationQueueTraceRetention()

    /**
     * Whether traces the rule adds to a dataset upgrade to extended retention. Unset means false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun extendDatasetTraceRetention(): Optional<Boolean> = body.extendDatasetTraceRetention()

    /**
     * Whether traces the evaluator scores upgrade to extended retention. Needs an evaluator; not
     * allowed on dataset rules. On a project rule with an evaluator, omitting it turns it on.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun extendEvaluatorTraceRetention(): Optional<Boolean> = body.extendEvaluatorTraceRetention()

    /**
     * Whether the rule upgrades matching traces to extended retention. With no evaluator or other
     * action set, that is all it does.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun extendOnly(): Optional<Boolean> = body.extendOnly()

    /**
     * Whether traces the rule sends to a webhook upgrade to extended retention. Unset means false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun extendWebhookTraceRetention(): Optional<Boolean> = body.extendWebhookTraceRetention()

    /**
     * Run filter in the LangSmith filter query language, for example eq(is_root, true). Only runs
     * that match are processed. Empty matches every run.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filter(): Optional<String> = body.filter()

    /**
     * Process whole threads (thread_id) or agent trajectories (trajectory_id) instead of each run.
     * Unset processes each run. Ignored on dataset rules.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun groupBy(): Optional<GroupBy> = body.groupBy()

    /**
     * Whether to give the evaluator and webhooks per-type token and cost details for each run. Not
     * for thread or trajectory rules.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeExtendedStats(): Optional<Boolean> = body.includeExtendedStats()

    /**
     * Whether the rule processes new runs. A disabled rule does nothing.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isEnabled(): Optional<Boolean> = body.isEnabled()

    /**
     * Whether to skip tracing the evaluator's own runs. Set to false to record each evaluation as a
     * trace.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isTracingDisabled(): Optional<Boolean> = body.isTracingDisabled()

    /**
     * How many examples from the corrections dataset to include in the evaluator prompt. Used with
     * use_corrections_dataset.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun numFewShotExamples(): Optional<Long> = body.numFewShotExamples()

    /**
     * ID of the tracing project whose runs the rule processes. Set exactly one of session_id and
     * dataset_id.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionId(): Optional<String> = body.sessionId()

    /**
     * Model spend cap for the rule's evaluator, with limit_usd and window (weekly).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun spendLimit(): Optional<SpendLimit> = body.spendLimit()

    /**
     * Filter applied to threads. Only for rules with group_by set to thread_id or trajectory_id.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun threadFilter(): Optional<String> = body.threadFilter()

    /**
     * Filter applied to the root run of each run's trace. Only runs whose trace root matches are
     * processed.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun traceFilter(): Optional<String> = body.traceFilter()

    /**
     * ID of an issue in the project that this rule's evaluator was created for. Records the
     * evaluator on the issue. Needs session_id.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tracerSessionIssueId(): Optional<String> = body.tracerSessionIssueId()

    /**
     * Whether the rule is a one-off backfill, deleted once it has processed the runs up to its
     * creation time.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isTransient(): Optional<Boolean> = body.isTransient()

    /**
     * Filter applied to the other runs in each run's trace. Only runs whose trace contains a
     * matching run are processed.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun treeFilter(): Optional<String> = body.treeFilter()

    /**
     * Whether to store human corrections of the evaluator's feedback in a corrections dataset and
     * use them as few-shot examples. Needs an LLM evaluator with a single feedback key.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun useCorrectionsDataset(): Optional<Boolean> = body.useCorrectionsDataset()

    /**
     * Webhooks to POST matching runs to, each with a url and optional headers.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhooks(): Optional<List<EvaluatorWebhook>> = body.webhooks()

    /**
     * Returns the raw JSON value of [displayName].
     *
     * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _displayName(): JsonField<String> = body._displayName()

    /**
     * Returns the raw JSON value of [samplingRate].
     *
     * Unlike [samplingRate], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _samplingRate(): JsonField<Double> = body._samplingRate()

    /**
     * Returns the raw JSON value of [addToAnnotationQueueId].
     *
     * Unlike [addToAnnotationQueueId], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _addToAnnotationQueueId(): JsonField<String> = body._addToAnnotationQueueId()

    /**
     * Returns the raw JSON value of [addToDatasetId].
     *
     * Unlike [addToDatasetId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _addToDatasetId(): JsonField<String> = body._addToDatasetId()

    /**
     * Returns the raw JSON value of [addToDatasetPreferCorrection].
     *
     * Unlike [addToDatasetPreferCorrection], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _addToDatasetPreferCorrection(): JsonField<Boolean> = body._addToDatasetPreferCorrection()

    /**
     * Returns the raw JSON value of [alerts].
     *
     * Unlike [alerts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _alerts(): JsonField<List<EvaluatorPagerdutyAlert>> = body._alerts()

    /**
     * Returns the raw JSON value of [backfillFrom].
     *
     * Unlike [backfillFrom], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _backfillFrom(): JsonField<OffsetDateTime> = body._backfillFrom()

    /**
     * Returns the raw JSON value of [codeEvaluators].
     *
     * Unlike [codeEvaluators], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _codeEvaluators(): JsonField<List<CodeEvaluatorTopLevel>> = body._codeEvaluators()

    /**
     * Returns the raw JSON value of [createAlignmentQueue].
     *
     * Unlike [createAlignmentQueue], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _createAlignmentQueue(): JsonField<Boolean> = body._createAlignmentQueue()

    /**
     * Returns the raw JSON value of [datasetId].
     *
     * Unlike [datasetId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _datasetId(): JsonField<String> = body._datasetId()

    /**
     * Returns the raw JSON value of [evaluatorId].
     *
     * Unlike [evaluatorId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _evaluatorId(): JsonField<String> = body._evaluatorId()

    /**
     * Returns the raw JSON value of [evaluatorVersion].
     *
     * Unlike [evaluatorVersion], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _evaluatorVersion(): JsonField<Long> = body._evaluatorVersion()

    /**
     * Returns the raw JSON value of [evaluators].
     *
     * Unlike [evaluators], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _evaluators(): JsonField<List<EvaluatorTopLevel>> = body._evaluators()

    /**
     * Returns the raw JSON value of [extendAnnotationQueueTraceRetention].
     *
     * Unlike [extendAnnotationQueueTraceRetention], this method doesn't throw if the JSON field has
     * an unexpected type.
     */
    fun _extendAnnotationQueueTraceRetention(): JsonField<Boolean> =
        body._extendAnnotationQueueTraceRetention()

    /**
     * Returns the raw JSON value of [extendDatasetTraceRetention].
     *
     * Unlike [extendDatasetTraceRetention], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _extendDatasetTraceRetention(): JsonField<Boolean> = body._extendDatasetTraceRetention()

    /**
     * Returns the raw JSON value of [extendEvaluatorTraceRetention].
     *
     * Unlike [extendEvaluatorTraceRetention], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _extendEvaluatorTraceRetention(): JsonField<Boolean> = body._extendEvaluatorTraceRetention()

    /**
     * Returns the raw JSON value of [extendOnly].
     *
     * Unlike [extendOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _extendOnly(): JsonField<Boolean> = body._extendOnly()

    /**
     * Returns the raw JSON value of [extendWebhookTraceRetention].
     *
     * Unlike [extendWebhookTraceRetention], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _extendWebhookTraceRetention(): JsonField<Boolean> = body._extendWebhookTraceRetention()

    /**
     * Returns the raw JSON value of [filter].
     *
     * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _filter(): JsonField<String> = body._filter()

    /**
     * Returns the raw JSON value of [groupBy].
     *
     * Unlike [groupBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _groupBy(): JsonField<GroupBy> = body._groupBy()

    /**
     * Returns the raw JSON value of [includeExtendedStats].
     *
     * Unlike [includeExtendedStats], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _includeExtendedStats(): JsonField<Boolean> = body._includeExtendedStats()

    /**
     * Returns the raw JSON value of [isEnabled].
     *
     * Unlike [isEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isEnabled(): JsonField<Boolean> = body._isEnabled()

    /**
     * Returns the raw JSON value of [isTracingDisabled].
     *
     * Unlike [isTracingDisabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _isTracingDisabled(): JsonField<Boolean> = body._isTracingDisabled()

    /**
     * Returns the raw JSON value of [numFewShotExamples].
     *
     * Unlike [numFewShotExamples], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _numFewShotExamples(): JsonField<Long> = body._numFewShotExamples()

    /**
     * Returns the raw JSON value of [sessionId].
     *
     * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sessionId(): JsonField<String> = body._sessionId()

    /**
     * Returns the raw JSON value of [spendLimit].
     *
     * Unlike [spendLimit], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _spendLimit(): JsonField<SpendLimit> = body._spendLimit()

    /**
     * Returns the raw JSON value of [threadFilter].
     *
     * Unlike [threadFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _threadFilter(): JsonField<String> = body._threadFilter()

    /**
     * Returns the raw JSON value of [traceFilter].
     *
     * Unlike [traceFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _traceFilter(): JsonField<String> = body._traceFilter()

    /**
     * Returns the raw JSON value of [tracerSessionIssueId].
     *
     * Unlike [tracerSessionIssueId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _tracerSessionIssueId(): JsonField<String> = body._tracerSessionIssueId()

    /**
     * Returns the raw JSON value of [isTransient].
     *
     * Unlike [isTransient], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isTransient(): JsonField<Boolean> = body._isTransient()

    /**
     * Returns the raw JSON value of [treeFilter].
     *
     * Unlike [treeFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _treeFilter(): JsonField<String> = body._treeFilter()

    /**
     * Returns the raw JSON value of [useCorrectionsDataset].
     *
     * Unlike [useCorrectionsDataset], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _useCorrectionsDataset(): JsonField<Boolean> = body._useCorrectionsDataset()

    /**
     * Returns the raw JSON value of [webhooks].
     *
     * Unlike [webhooks], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _webhooks(): JsonField<List<EvaluatorWebhook>> = body._webhooks()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [EvaluatorCreateRuleParams].
         *
         * The following fields are required:
         * ```java
         * .displayName()
         * .samplingRate()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [EvaluatorCreateRuleParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(evaluatorCreateRuleParams: EvaluatorCreateRuleParams) = apply {
            body = evaluatorCreateRuleParams.body.toBuilder()
            additionalHeaders = evaluatorCreateRuleParams.additionalHeaders.toBuilder()
            additionalQueryParams = evaluatorCreateRuleParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [displayName]
         * - [samplingRate]
         * - [addToAnnotationQueueId]
         * - [addToDatasetId]
         * - [addToDatasetPreferCorrection]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Name of the rule. */
        fun displayName(displayName: String) = apply { body.displayName(displayName) }

        /**
         * Sets [Builder.displayName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.displayName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun displayName(displayName: JsonField<String>) = apply { body.displayName(displayName) }

        /**
         * Fraction of matching runs the rule processes, from 0 to 1. 1 processes every matching
         * run; 0 processes none.
         */
        fun samplingRate(samplingRate: Double) = apply { body.samplingRate(samplingRate) }

        /**
         * Sets [Builder.samplingRate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.samplingRate] with a well-typed [Double] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun samplingRate(samplingRate: JsonField<Double>) = apply {
            body.samplingRate(samplingRate)
        }

        /** ID of an annotation queue to add matching runs to. */
        fun addToAnnotationQueueId(addToAnnotationQueueId: String?) = apply {
            body.addToAnnotationQueueId(addToAnnotationQueueId)
        }

        /**
         * Alias for calling [Builder.addToAnnotationQueueId] with
         * `addToAnnotationQueueId.orElse(null)`.
         */
        fun addToAnnotationQueueId(addToAnnotationQueueId: Optional<String>) =
            addToAnnotationQueueId(addToAnnotationQueueId.getOrNull())

        /**
         * Sets [Builder.addToAnnotationQueueId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addToAnnotationQueueId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun addToAnnotationQueueId(addToAnnotationQueueId: JsonField<String>) = apply {
            body.addToAnnotationQueueId(addToAnnotationQueueId)
        }

        /** ID of a dataset to add matching runs to as examples. */
        fun addToDatasetId(addToDatasetId: String?) = apply { body.addToDatasetId(addToDatasetId) }

        /** Alias for calling [Builder.addToDatasetId] with `addToDatasetId.orElse(null)`. */
        fun addToDatasetId(addToDatasetId: Optional<String>) =
            addToDatasetId(addToDatasetId.getOrNull())

        /**
         * Sets [Builder.addToDatasetId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addToDatasetId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun addToDatasetId(addToDatasetId: JsonField<String>) = apply {
            body.addToDatasetId(addToDatasetId)
        }

        /**
         * Whether examples added to add_to_dataset_id use a run's corrected output when it has one.
         * Needs add_to_dataset_id.
         */
        fun addToDatasetPreferCorrection(addToDatasetPreferCorrection: Boolean) = apply {
            body.addToDatasetPreferCorrection(addToDatasetPreferCorrection)
        }

        /**
         * Sets [Builder.addToDatasetPreferCorrection] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addToDatasetPreferCorrection] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun addToDatasetPreferCorrection(addToDatasetPreferCorrection: JsonField<Boolean>) = apply {
            body.addToDatasetPreferCorrection(addToDatasetPreferCorrection)
        }

        /** No longer supported. A non-empty list is rejected. */
        fun alerts(alerts: List<EvaluatorPagerdutyAlert>?) = apply { body.alerts(alerts) }

        /** Alias for calling [Builder.alerts] with `alerts.orElse(null)`. */
        fun alerts(alerts: Optional<List<EvaluatorPagerdutyAlert>>) = alerts(alerts.getOrNull())

        /**
         * Sets [Builder.alerts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.alerts] with a well-typed
         * `List<EvaluatorPagerdutyAlert>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun alerts(alerts: JsonField<List<EvaluatorPagerdutyAlert>>) = apply { body.alerts(alerts) }

        /**
         * Adds a single [EvaluatorPagerdutyAlert] to [alerts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAlert(alert: EvaluatorPagerdutyAlert) = apply { body.addAlert(alert) }

        /**
         * Start time (RFC 3339) of a one-time backfill over runs that already exist. Unset
         * processes only runs that arrive after the rule is created. A backfill starts only when
         * the rule is created.
         */
        fun backfillFrom(backfillFrom: OffsetDateTime?) = apply { body.backfillFrom(backfillFrom) }

        /** Alias for calling [Builder.backfillFrom] with `backfillFrom.orElse(null)`. */
        fun backfillFrom(backfillFrom: Optional<OffsetDateTime>) =
            backfillFrom(backfillFrom.getOrNull())

        /**
         * Sets [Builder.backfillFrom] to an arbitrary JSON value.
         *
         * You should usually call [Builder.backfillFrom] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun backfillFrom(backfillFrom: JsonField<OffsetDateTime>) = apply {
            body.backfillFrom(backfillFrom)
        }

        /**
         * An inline code evaluator for the rule, as a list of one item with code and language
         * (python or javascript).
         */
        fun codeEvaluators(codeEvaluators: List<CodeEvaluatorTopLevel>?) = apply {
            body.codeEvaluators(codeEvaluators)
        }

        /** Alias for calling [Builder.codeEvaluators] with `codeEvaluators.orElse(null)`. */
        fun codeEvaluators(codeEvaluators: Optional<List<CodeEvaluatorTopLevel>>) =
            codeEvaluators(codeEvaluators.getOrNull())

        /**
         * Sets [Builder.codeEvaluators] to an arbitrary JSON value.
         *
         * You should usually call [Builder.codeEvaluators] with a well-typed
         * `List<CodeEvaluatorTopLevel>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun codeEvaluators(codeEvaluators: JsonField<List<CodeEvaluatorTopLevel>>) = apply {
            body.codeEvaluators(codeEvaluators)
        }

        /**
         * Adds a single [CodeEvaluatorTopLevel] to [codeEvaluators].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCodeEvaluator(codeEvaluator: CodeEvaluatorTopLevel) = apply {
            body.addCodeEvaluator(codeEvaluator)
        }

        /**
         * Whether to create an annotation queue for aligning the evaluator with human judgments.
         * Needs an LLM evaluator.
         */
        fun createAlignmentQueue(createAlignmentQueue: Boolean) = apply {
            body.createAlignmentQueue(createAlignmentQueue)
        }

        /**
         * Sets [Builder.createAlignmentQueue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createAlignmentQueue] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createAlignmentQueue(createAlignmentQueue: JsonField<Boolean>) = apply {
            body.createAlignmentQueue(createAlignmentQueue)
        }

        /**
         * ID of the dataset whose experiment runs the rule processes. Set exactly one of session_id
         * and dataset_id.
         */
        fun datasetId(datasetId: String?) = apply { body.datasetId(datasetId) }

        /** Alias for calling [Builder.datasetId] with `datasetId.orElse(null)`. */
        fun datasetId(datasetId: Optional<String>) = datasetId(datasetId.getOrNull())

        /**
         * Sets [Builder.datasetId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.datasetId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun datasetId(datasetId: JsonField<String>) = apply { body.datasetId(datasetId) }

        /** ID of an existing evaluator to attach to the rule, instead of an inline evaluator. */
        fun evaluatorId(evaluatorId: String?) = apply { body.evaluatorId(evaluatorId) }

        /** Alias for calling [Builder.evaluatorId] with `evaluatorId.orElse(null)`. */
        fun evaluatorId(evaluatorId: Optional<String>) = evaluatorId(evaluatorId.getOrNull())

        /**
         * Sets [Builder.evaluatorId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evaluatorId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun evaluatorId(evaluatorId: JsonField<String>) = apply { body.evaluatorId(evaluatorId) }

        /**
         * Version of the evaluator format. Ignored on create, where the server picks the version;
         * on update, unset keeps the stored version.
         */
        fun evaluatorVersion(evaluatorVersion: Long?) = apply {
            body.evaluatorVersion(evaluatorVersion)
        }

        /**
         * Alias for [Builder.evaluatorVersion].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun evaluatorVersion(evaluatorVersion: Long) = evaluatorVersion(evaluatorVersion as Long?)

        /** Alias for calling [Builder.evaluatorVersion] with `evaluatorVersion.orElse(null)`. */
        fun evaluatorVersion(evaluatorVersion: Optional<Long>) =
            evaluatorVersion(evaluatorVersion.getOrNull())

        /**
         * Sets [Builder.evaluatorVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evaluatorVersion] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun evaluatorVersion(evaluatorVersion: JsonField<Long>) = apply {
            body.evaluatorVersion(evaluatorVersion)
        }

        /**
         * An inline LLM-as-judge evaluator for the rule, as a list of one item with a structured
         * key (prompt, model, schema, variable_mapping). A rule has at most one evaluator across
         * evaluators, code_evaluators and evaluator_id.
         */
        fun evaluators(evaluators: List<EvaluatorTopLevel>?) = apply { body.evaluators(evaluators) }

        /** Alias for calling [Builder.evaluators] with `evaluators.orElse(null)`. */
        fun evaluators(evaluators: Optional<List<EvaluatorTopLevel>>) =
            evaluators(evaluators.getOrNull())

        /**
         * Sets [Builder.evaluators] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evaluators] with a well-typed `List<EvaluatorTopLevel>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun evaluators(evaluators: JsonField<List<EvaluatorTopLevel>>) = apply {
            body.evaluators(evaluators)
        }

        /**
         * Adds a single [EvaluatorTopLevel] to [evaluators].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEvaluator(evaluator: EvaluatorTopLevel) = apply { body.addEvaluator(evaluator) }

        /**
         * Whether traces the rule adds to an annotation queue upgrade to extended retention. Unset
         * means true, or false on a transient rule.
         */
        fun extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention: Boolean?) =
            apply {
                body.extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention)
            }

        /**
         * Alias for [Builder.extendAnnotationQueueTraceRetention].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention: Boolean) =
            extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention as Boolean?)

        /**
         * Alias for calling [Builder.extendAnnotationQueueTraceRetention] with
         * `extendAnnotationQueueTraceRetention.orElse(null)`.
         */
        fun extendAnnotationQueueTraceRetention(
            extendAnnotationQueueTraceRetention: Optional<Boolean>
        ) = extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention.getOrNull())

        /**
         * Sets [Builder.extendAnnotationQueueTraceRetention] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extendAnnotationQueueTraceRetention] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun extendAnnotationQueueTraceRetention(
            extendAnnotationQueueTraceRetention: JsonField<Boolean>
        ) = apply { body.extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention) }

        /**
         * Whether traces the rule adds to a dataset upgrade to extended retention. Unset means
         * false.
         */
        fun extendDatasetTraceRetention(extendDatasetTraceRetention: Boolean?) = apply {
            body.extendDatasetTraceRetention(extendDatasetTraceRetention)
        }

        /**
         * Alias for [Builder.extendDatasetTraceRetention].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun extendDatasetTraceRetention(extendDatasetTraceRetention: Boolean) =
            extendDatasetTraceRetention(extendDatasetTraceRetention as Boolean?)

        /**
         * Alias for calling [Builder.extendDatasetTraceRetention] with
         * `extendDatasetTraceRetention.orElse(null)`.
         */
        fun extendDatasetTraceRetention(extendDatasetTraceRetention: Optional<Boolean>) =
            extendDatasetTraceRetention(extendDatasetTraceRetention.getOrNull())

        /**
         * Sets [Builder.extendDatasetTraceRetention] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extendDatasetTraceRetention] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun extendDatasetTraceRetention(extendDatasetTraceRetention: JsonField<Boolean>) = apply {
            body.extendDatasetTraceRetention(extendDatasetTraceRetention)
        }

        /**
         * Whether traces the evaluator scores upgrade to extended retention. Needs an evaluator;
         * not allowed on dataset rules. On a project rule with an evaluator, omitting it turns it
         * on.
         */
        fun extendEvaluatorTraceRetention(extendEvaluatorTraceRetention: Boolean) = apply {
            body.extendEvaluatorTraceRetention(extendEvaluatorTraceRetention)
        }

        /**
         * Sets [Builder.extendEvaluatorTraceRetention] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extendEvaluatorTraceRetention] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun extendEvaluatorTraceRetention(extendEvaluatorTraceRetention: JsonField<Boolean>) =
            apply {
                body.extendEvaluatorTraceRetention(extendEvaluatorTraceRetention)
            }

        /**
         * Whether the rule upgrades matching traces to extended retention. With no evaluator or
         * other action set, that is all it does.
         */
        fun extendOnly(extendOnly: Boolean) = apply { body.extendOnly(extendOnly) }

        /**
         * Sets [Builder.extendOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extendOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun extendOnly(extendOnly: JsonField<Boolean>) = apply { body.extendOnly(extendOnly) }

        /**
         * Whether traces the rule sends to a webhook upgrade to extended retention. Unset means
         * false.
         */
        fun extendWebhookTraceRetention(extendWebhookTraceRetention: Boolean?) = apply {
            body.extendWebhookTraceRetention(extendWebhookTraceRetention)
        }

        /**
         * Alias for [Builder.extendWebhookTraceRetention].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun extendWebhookTraceRetention(extendWebhookTraceRetention: Boolean) =
            extendWebhookTraceRetention(extendWebhookTraceRetention as Boolean?)

        /**
         * Alias for calling [Builder.extendWebhookTraceRetention] with
         * `extendWebhookTraceRetention.orElse(null)`.
         */
        fun extendWebhookTraceRetention(extendWebhookTraceRetention: Optional<Boolean>) =
            extendWebhookTraceRetention(extendWebhookTraceRetention.getOrNull())

        /**
         * Sets [Builder.extendWebhookTraceRetention] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extendWebhookTraceRetention] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun extendWebhookTraceRetention(extendWebhookTraceRetention: JsonField<Boolean>) = apply {
            body.extendWebhookTraceRetention(extendWebhookTraceRetention)
        }

        /**
         * Run filter in the LangSmith filter query language, for example eq(is_root, true). Only
         * runs that match are processed. Empty matches every run.
         */
        fun filter(filter: String?) = apply { body.filter(filter) }

        /** Alias for calling [Builder.filter] with `filter.orElse(null)`. */
        fun filter(filter: Optional<String>) = filter(filter.getOrNull())

        /**
         * Sets [Builder.filter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filter] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun filter(filter: JsonField<String>) = apply { body.filter(filter) }

        /**
         * Process whole threads (thread_id) or agent trajectories (trajectory_id) instead of each
         * run. Unset processes each run. Ignored on dataset rules.
         */
        fun groupBy(groupBy: GroupBy?) = apply { body.groupBy(groupBy) }

        /** Alias for calling [Builder.groupBy] with `groupBy.orElse(null)`. */
        fun groupBy(groupBy: Optional<GroupBy>) = groupBy(groupBy.getOrNull())

        /**
         * Sets [Builder.groupBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupBy] with a well-typed [GroupBy] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun groupBy(groupBy: JsonField<GroupBy>) = apply { body.groupBy(groupBy) }

        /**
         * Whether to give the evaluator and webhooks per-type token and cost details for each run.
         * Not for thread or trajectory rules.
         */
        fun includeExtendedStats(includeExtendedStats: Boolean) = apply {
            body.includeExtendedStats(includeExtendedStats)
        }

        /**
         * Sets [Builder.includeExtendedStats] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeExtendedStats] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun includeExtendedStats(includeExtendedStats: JsonField<Boolean>) = apply {
            body.includeExtendedStats(includeExtendedStats)
        }

        /** Whether the rule processes new runs. A disabled rule does nothing. */
        fun isEnabled(isEnabled: Boolean) = apply { body.isEnabled(isEnabled) }

        /**
         * Sets [Builder.isEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isEnabled] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isEnabled(isEnabled: JsonField<Boolean>) = apply { body.isEnabled(isEnabled) }

        /**
         * Whether to skip tracing the evaluator's own runs. Set to false to record each evaluation
         * as a trace.
         */
        fun isTracingDisabled(isTracingDisabled: Boolean) = apply {
            body.isTracingDisabled(isTracingDisabled)
        }

        /**
         * Sets [Builder.isTracingDisabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isTracingDisabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isTracingDisabled(isTracingDisabled: JsonField<Boolean>) = apply {
            body.isTracingDisabled(isTracingDisabled)
        }

        /**
         * How many examples from the corrections dataset to include in the evaluator prompt. Used
         * with use_corrections_dataset.
         */
        fun numFewShotExamples(numFewShotExamples: Long?) = apply {
            body.numFewShotExamples(numFewShotExamples)
        }

        /**
         * Alias for [Builder.numFewShotExamples].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun numFewShotExamples(numFewShotExamples: Long) =
            numFewShotExamples(numFewShotExamples as Long?)

        /**
         * Alias for calling [Builder.numFewShotExamples] with `numFewShotExamples.orElse(null)`.
         */
        fun numFewShotExamples(numFewShotExamples: Optional<Long>) =
            numFewShotExamples(numFewShotExamples.getOrNull())

        /**
         * Sets [Builder.numFewShotExamples] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numFewShotExamples] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun numFewShotExamples(numFewShotExamples: JsonField<Long>) = apply {
            body.numFewShotExamples(numFewShotExamples)
        }

        /**
         * ID of the tracing project whose runs the rule processes. Set exactly one of session_id
         * and dataset_id.
         */
        fun sessionId(sessionId: String?) = apply { body.sessionId(sessionId) }

        /** Alias for calling [Builder.sessionId] with `sessionId.orElse(null)`. */
        fun sessionId(sessionId: Optional<String>) = sessionId(sessionId.getOrNull())

        /**
         * Sets [Builder.sessionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sessionId(sessionId: JsonField<String>) = apply { body.sessionId(sessionId) }

        /** Model spend cap for the rule's evaluator, with limit_usd and window (weekly). */
        fun spendLimit(spendLimit: SpendLimit?) = apply { body.spendLimit(spendLimit) }

        /** Alias for calling [Builder.spendLimit] with `spendLimit.orElse(null)`. */
        fun spendLimit(spendLimit: Optional<SpendLimit>) = spendLimit(spendLimit.getOrNull())

        /**
         * Sets [Builder.spendLimit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.spendLimit] with a well-typed [SpendLimit] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun spendLimit(spendLimit: JsonField<SpendLimit>) = apply { body.spendLimit(spendLimit) }

        /**
         * Filter applied to threads. Only for rules with group_by set to thread_id or
         * trajectory_id.
         */
        fun threadFilter(threadFilter: String?) = apply { body.threadFilter(threadFilter) }

        /** Alias for calling [Builder.threadFilter] with `threadFilter.orElse(null)`. */
        fun threadFilter(threadFilter: Optional<String>) = threadFilter(threadFilter.getOrNull())

        /**
         * Sets [Builder.threadFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threadFilter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun threadFilter(threadFilter: JsonField<String>) = apply {
            body.threadFilter(threadFilter)
        }

        /**
         * Filter applied to the root run of each run's trace. Only runs whose trace root matches
         * are processed.
         */
        fun traceFilter(traceFilter: String?) = apply { body.traceFilter(traceFilter) }

        /** Alias for calling [Builder.traceFilter] with `traceFilter.orElse(null)`. */
        fun traceFilter(traceFilter: Optional<String>) = traceFilter(traceFilter.getOrNull())

        /**
         * Sets [Builder.traceFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.traceFilter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun traceFilter(traceFilter: JsonField<String>) = apply { body.traceFilter(traceFilter) }

        /**
         * ID of an issue in the project that this rule's evaluator was created for. Records the
         * evaluator on the issue. Needs session_id.
         */
        fun tracerSessionIssueId(tracerSessionIssueId: String?) = apply {
            body.tracerSessionIssueId(tracerSessionIssueId)
        }

        /**
         * Alias for calling [Builder.tracerSessionIssueId] with
         * `tracerSessionIssueId.orElse(null)`.
         */
        fun tracerSessionIssueId(tracerSessionIssueId: Optional<String>) =
            tracerSessionIssueId(tracerSessionIssueId.getOrNull())

        /**
         * Sets [Builder.tracerSessionIssueId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tracerSessionIssueId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun tracerSessionIssueId(tracerSessionIssueId: JsonField<String>) = apply {
            body.tracerSessionIssueId(tracerSessionIssueId)
        }

        /**
         * Whether the rule is a one-off backfill, deleted once it has processed the runs up to its
         * creation time.
         */
        fun isTransient(isTransient: Boolean) = apply { body.isTransient(isTransient) }

        /**
         * Sets [Builder.isTransient] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isTransient] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isTransient(isTransient: JsonField<Boolean>) = apply { body.isTransient(isTransient) }

        /**
         * Filter applied to the other runs in each run's trace. Only runs whose trace contains a
         * matching run are processed.
         */
        fun treeFilter(treeFilter: String?) = apply { body.treeFilter(treeFilter) }

        /** Alias for calling [Builder.treeFilter] with `treeFilter.orElse(null)`. */
        fun treeFilter(treeFilter: Optional<String>) = treeFilter(treeFilter.getOrNull())

        /**
         * Sets [Builder.treeFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.treeFilter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun treeFilter(treeFilter: JsonField<String>) = apply { body.treeFilter(treeFilter) }

        /**
         * Whether to store human corrections of the evaluator's feedback in a corrections dataset
         * and use them as few-shot examples. Needs an LLM evaluator with a single feedback key.
         */
        fun useCorrectionsDataset(useCorrectionsDataset: Boolean) = apply {
            body.useCorrectionsDataset(useCorrectionsDataset)
        }

        /**
         * Sets [Builder.useCorrectionsDataset] to an arbitrary JSON value.
         *
         * You should usually call [Builder.useCorrectionsDataset] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun useCorrectionsDataset(useCorrectionsDataset: JsonField<Boolean>) = apply {
            body.useCorrectionsDataset(useCorrectionsDataset)
        }

        /** Webhooks to POST matching runs to, each with a url and optional headers. */
        fun webhooks(webhooks: List<EvaluatorWebhook>?) = apply { body.webhooks(webhooks) }

        /** Alias for calling [Builder.webhooks] with `webhooks.orElse(null)`. */
        fun webhooks(webhooks: Optional<List<EvaluatorWebhook>>) = webhooks(webhooks.getOrNull())

        /**
         * Sets [Builder.webhooks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhooks] with a well-typed `List<EvaluatorWebhook>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun webhooks(webhooks: JsonField<List<EvaluatorWebhook>>) = apply {
            body.webhooks(webhooks)
        }

        /**
         * Adds a single [EvaluatorWebhook] to [webhooks].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addWebhook(webhook: EvaluatorWebhook) = apply { body.addWebhook(webhook) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [EvaluatorCreateRuleParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .displayName()
         * .samplingRate()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): EvaluatorCreateRuleParams =
            EvaluatorCreateRuleParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val displayName: JsonField<String>,
        private val samplingRate: JsonField<Double>,
        private val addToAnnotationQueueId: JsonField<String>,
        private val addToDatasetId: JsonField<String>,
        private val addToDatasetPreferCorrection: JsonField<Boolean>,
        private val alerts: JsonField<List<EvaluatorPagerdutyAlert>>,
        private val backfillFrom: JsonField<OffsetDateTime>,
        private val codeEvaluators: JsonField<List<CodeEvaluatorTopLevel>>,
        private val createAlignmentQueue: JsonField<Boolean>,
        private val datasetId: JsonField<String>,
        private val evaluatorId: JsonField<String>,
        private val evaluatorVersion: JsonField<Long>,
        private val evaluators: JsonField<List<EvaluatorTopLevel>>,
        private val extendAnnotationQueueTraceRetention: JsonField<Boolean>,
        private val extendDatasetTraceRetention: JsonField<Boolean>,
        private val extendEvaluatorTraceRetention: JsonField<Boolean>,
        private val extendOnly: JsonField<Boolean>,
        private val extendWebhookTraceRetention: JsonField<Boolean>,
        private val filter: JsonField<String>,
        private val groupBy: JsonField<GroupBy>,
        private val includeExtendedStats: JsonField<Boolean>,
        private val isEnabled: JsonField<Boolean>,
        private val isTracingDisabled: JsonField<Boolean>,
        private val numFewShotExamples: JsonField<Long>,
        private val sessionId: JsonField<String>,
        private val spendLimit: JsonField<SpendLimit>,
        private val threadFilter: JsonField<String>,
        private val traceFilter: JsonField<String>,
        private val tracerSessionIssueId: JsonField<String>,
        private val isTransient: JsonField<Boolean>,
        private val treeFilter: JsonField<String>,
        private val useCorrectionsDataset: JsonField<Boolean>,
        private val webhooks: JsonField<List<EvaluatorWebhook>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("display_name")
            @ExcludeMissing
            displayName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sampling_rate")
            @ExcludeMissing
            samplingRate: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("add_to_annotation_queue_id")
            @ExcludeMissing
            addToAnnotationQueueId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("add_to_dataset_id")
            @ExcludeMissing
            addToDatasetId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("add_to_dataset_prefer_correction")
            @ExcludeMissing
            addToDatasetPreferCorrection: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("alerts")
            @ExcludeMissing
            alerts: JsonField<List<EvaluatorPagerdutyAlert>> = JsonMissing.of(),
            @JsonProperty("backfill_from")
            @ExcludeMissing
            backfillFrom: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("code_evaluators")
            @ExcludeMissing
            codeEvaluators: JsonField<List<CodeEvaluatorTopLevel>> = JsonMissing.of(),
            @JsonProperty("create_alignment_queue")
            @ExcludeMissing
            createAlignmentQueue: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("dataset_id")
            @ExcludeMissing
            datasetId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluator_id")
            @ExcludeMissing
            evaluatorId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("evaluator_version")
            @ExcludeMissing
            evaluatorVersion: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("evaluators")
            @ExcludeMissing
            evaluators: JsonField<List<EvaluatorTopLevel>> = JsonMissing.of(),
            @JsonProperty("extend_annotation_queue_trace_retention")
            @ExcludeMissing
            extendAnnotationQueueTraceRetention: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("extend_dataset_trace_retention")
            @ExcludeMissing
            extendDatasetTraceRetention: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("extend_evaluator_trace_retention")
            @ExcludeMissing
            extendEvaluatorTraceRetention: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("extend_only")
            @ExcludeMissing
            extendOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("extend_webhook_trace_retention")
            @ExcludeMissing
            extendWebhookTraceRetention: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("filter") @ExcludeMissing filter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("group_by")
            @ExcludeMissing
            groupBy: JsonField<GroupBy> = JsonMissing.of(),
            @JsonProperty("include_extended_stats")
            @ExcludeMissing
            includeExtendedStats: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_enabled")
            @ExcludeMissing
            isEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_tracing_disabled")
            @ExcludeMissing
            isTracingDisabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("num_few_shot_examples")
            @ExcludeMissing
            numFewShotExamples: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("spend_limit")
            @ExcludeMissing
            spendLimit: JsonField<SpendLimit> = JsonMissing.of(),
            @JsonProperty("thread_filter")
            @ExcludeMissing
            threadFilter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("trace_filter")
            @ExcludeMissing
            traceFilter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tracer_session_issue_id")
            @ExcludeMissing
            tracerSessionIssueId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("transient")
            @ExcludeMissing
            isTransient: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("tree_filter")
            @ExcludeMissing
            treeFilter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("use_corrections_dataset")
            @ExcludeMissing
            useCorrectionsDataset: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("webhooks")
            @ExcludeMissing
            webhooks: JsonField<List<EvaluatorWebhook>> = JsonMissing.of(),
        ) : this(
            displayName,
            samplingRate,
            addToAnnotationQueueId,
            addToDatasetId,
            addToDatasetPreferCorrection,
            alerts,
            backfillFrom,
            codeEvaluators,
            createAlignmentQueue,
            datasetId,
            evaluatorId,
            evaluatorVersion,
            evaluators,
            extendAnnotationQueueTraceRetention,
            extendDatasetTraceRetention,
            extendEvaluatorTraceRetention,
            extendOnly,
            extendWebhookTraceRetention,
            filter,
            groupBy,
            includeExtendedStats,
            isEnabled,
            isTracingDisabled,
            numFewShotExamples,
            sessionId,
            spendLimit,
            threadFilter,
            traceFilter,
            tracerSessionIssueId,
            isTransient,
            treeFilter,
            useCorrectionsDataset,
            webhooks,
            mutableMapOf(),
        )

        /**
         * Name of the rule.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun displayName(): String = displayName.getRequired("display_name")

        /**
         * Fraction of matching runs the rule processes, from 0 to 1. 1 processes every matching
         * run; 0 processes none.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun samplingRate(): Double = samplingRate.getRequired("sampling_rate")

        /**
         * ID of an annotation queue to add matching runs to.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun addToAnnotationQueueId(): Optional<String> =
            addToAnnotationQueueId.getOptional("add_to_annotation_queue_id")

        /**
         * ID of a dataset to add matching runs to as examples.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun addToDatasetId(): Optional<String> = addToDatasetId.getOptional("add_to_dataset_id")

        /**
         * Whether examples added to add_to_dataset_id use a run's corrected output when it has one.
         * Needs add_to_dataset_id.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun addToDatasetPreferCorrection(): Optional<Boolean> =
            addToDatasetPreferCorrection.getOptional("add_to_dataset_prefer_correction")

        /**
         * No longer supported. A non-empty list is rejected.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun alerts(): Optional<List<EvaluatorPagerdutyAlert>> = alerts.getOptional("alerts")

        /**
         * Start time (RFC 3339) of a one-time backfill over runs that already exist. Unset
         * processes only runs that arrive after the rule is created. A backfill starts only when
         * the rule is created.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun backfillFrom(): Optional<OffsetDateTime> = backfillFrom.getOptional("backfill_from")

        /**
         * An inline code evaluator for the rule, as a list of one item with code and language
         * (python or javascript).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun codeEvaluators(): Optional<List<CodeEvaluatorTopLevel>> =
            codeEvaluators.getOptional("code_evaluators")

        /**
         * Whether to create an annotation queue for aligning the evaluator with human judgments.
         * Needs an LLM evaluator.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun createAlignmentQueue(): Optional<Boolean> =
            createAlignmentQueue.getOptional("create_alignment_queue")

        /**
         * ID of the dataset whose experiment runs the rule processes. Set exactly one of session_id
         * and dataset_id.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun datasetId(): Optional<String> = datasetId.getOptional("dataset_id")

        /**
         * ID of an existing evaluator to attach to the rule, instead of an inline evaluator.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun evaluatorId(): Optional<String> = evaluatorId.getOptional("evaluator_id")

        /**
         * Version of the evaluator format. Ignored on create, where the server picks the version;
         * on update, unset keeps the stored version.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun evaluatorVersion(): Optional<Long> = evaluatorVersion.getOptional("evaluator_version")

        /**
         * An inline LLM-as-judge evaluator for the rule, as a list of one item with a structured
         * key (prompt, model, schema, variable_mapping). A rule has at most one evaluator across
         * evaluators, code_evaluators and evaluator_id.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun evaluators(): Optional<List<EvaluatorTopLevel>> = evaluators.getOptional("evaluators")

        /**
         * Whether traces the rule adds to an annotation queue upgrade to extended retention. Unset
         * means true, or false on a transient rule.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun extendAnnotationQueueTraceRetention(): Optional<Boolean> =
            extendAnnotationQueueTraceRetention.getOptional(
                "extend_annotation_queue_trace_retention"
            )

        /**
         * Whether traces the rule adds to a dataset upgrade to extended retention. Unset means
         * false.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun extendDatasetTraceRetention(): Optional<Boolean> =
            extendDatasetTraceRetention.getOptional("extend_dataset_trace_retention")

        /**
         * Whether traces the evaluator scores upgrade to extended retention. Needs an evaluator;
         * not allowed on dataset rules. On a project rule with an evaluator, omitting it turns it
         * on.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun extendEvaluatorTraceRetention(): Optional<Boolean> =
            extendEvaluatorTraceRetention.getOptional("extend_evaluator_trace_retention")

        /**
         * Whether the rule upgrades matching traces to extended retention. With no evaluator or
         * other action set, that is all it does.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun extendOnly(): Optional<Boolean> = extendOnly.getOptional("extend_only")

        /**
         * Whether traces the rule sends to a webhook upgrade to extended retention. Unset means
         * false.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun extendWebhookTraceRetention(): Optional<Boolean> =
            extendWebhookTraceRetention.getOptional("extend_webhook_trace_retention")

        /**
         * Run filter in the LangSmith filter query language, for example eq(is_root, true). Only
         * runs that match are processed. Empty matches every run.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun filter(): Optional<String> = filter.getOptional("filter")

        /**
         * Process whole threads (thread_id) or agent trajectories (trajectory_id) instead of each
         * run. Unset processes each run. Ignored on dataset rules.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun groupBy(): Optional<GroupBy> = groupBy.getOptional("group_by")

        /**
         * Whether to give the evaluator and webhooks per-type token and cost details for each run.
         * Not for thread or trajectory rules.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeExtendedStats(): Optional<Boolean> =
            includeExtendedStats.getOptional("include_extended_stats")

        /**
         * Whether the rule processes new runs. A disabled rule does nothing.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isEnabled(): Optional<Boolean> = isEnabled.getOptional("is_enabled")

        /**
         * Whether to skip tracing the evaluator's own runs. Set to false to record each evaluation
         * as a trace.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isTracingDisabled(): Optional<Boolean> =
            isTracingDisabled.getOptional("is_tracing_disabled")

        /**
         * How many examples from the corrections dataset to include in the evaluator prompt. Used
         * with use_corrections_dataset.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun numFewShotExamples(): Optional<Long> =
            numFewShotExamples.getOptional("num_few_shot_examples")

        /**
         * ID of the tracing project whose runs the rule processes. Set exactly one of session_id
         * and dataset_id.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sessionId(): Optional<String> = sessionId.getOptional("session_id")

        /**
         * Model spend cap for the rule's evaluator, with limit_usd and window (weekly).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun spendLimit(): Optional<SpendLimit> = spendLimit.getOptional("spend_limit")

        /**
         * Filter applied to threads. Only for rules with group_by set to thread_id or
         * trajectory_id.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun threadFilter(): Optional<String> = threadFilter.getOptional("thread_filter")

        /**
         * Filter applied to the root run of each run's trace. Only runs whose trace root matches
         * are processed.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceFilter(): Optional<String> = traceFilter.getOptional("trace_filter")

        /**
         * ID of an issue in the project that this rule's evaluator was created for. Records the
         * evaluator on the issue. Needs session_id.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tracerSessionIssueId(): Optional<String> =
            tracerSessionIssueId.getOptional("tracer_session_issue_id")

        /**
         * Whether the rule is a one-off backfill, deleted once it has processed the runs up to its
         * creation time.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isTransient(): Optional<Boolean> = isTransient.getOptional("transient")

        /**
         * Filter applied to the other runs in each run's trace. Only runs whose trace contains a
         * matching run are processed.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun treeFilter(): Optional<String> = treeFilter.getOptional("tree_filter")

        /**
         * Whether to store human corrections of the evaluator's feedback in a corrections dataset
         * and use them as few-shot examples. Needs an LLM evaluator with a single feedback key.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun useCorrectionsDataset(): Optional<Boolean> =
            useCorrectionsDataset.getOptional("use_corrections_dataset")

        /**
         * Webhooks to POST matching runs to, each with a url and optional headers.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun webhooks(): Optional<List<EvaluatorWebhook>> = webhooks.getOptional("webhooks")

        /**
         * Returns the raw JSON value of [displayName].
         *
         * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("display_name")
        @ExcludeMissing
        fun _displayName(): JsonField<String> = displayName

        /**
         * Returns the raw JSON value of [samplingRate].
         *
         * Unlike [samplingRate], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sampling_rate")
        @ExcludeMissing
        fun _samplingRate(): JsonField<Double> = samplingRate

        /**
         * Returns the raw JSON value of [addToAnnotationQueueId].
         *
         * Unlike [addToAnnotationQueueId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("add_to_annotation_queue_id")
        @ExcludeMissing
        fun _addToAnnotationQueueId(): JsonField<String> = addToAnnotationQueueId

        /**
         * Returns the raw JSON value of [addToDatasetId].
         *
         * Unlike [addToDatasetId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("add_to_dataset_id")
        @ExcludeMissing
        fun _addToDatasetId(): JsonField<String> = addToDatasetId

        /**
         * Returns the raw JSON value of [addToDatasetPreferCorrection].
         *
         * Unlike [addToDatasetPreferCorrection], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("add_to_dataset_prefer_correction")
        @ExcludeMissing
        fun _addToDatasetPreferCorrection(): JsonField<Boolean> = addToDatasetPreferCorrection

        /**
         * Returns the raw JSON value of [alerts].
         *
         * Unlike [alerts], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("alerts")
        @ExcludeMissing
        fun _alerts(): JsonField<List<EvaluatorPagerdutyAlert>> = alerts

        /**
         * Returns the raw JSON value of [backfillFrom].
         *
         * Unlike [backfillFrom], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("backfill_from")
        @ExcludeMissing
        fun _backfillFrom(): JsonField<OffsetDateTime> = backfillFrom

        /**
         * Returns the raw JSON value of [codeEvaluators].
         *
         * Unlike [codeEvaluators], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("code_evaluators")
        @ExcludeMissing
        fun _codeEvaluators(): JsonField<List<CodeEvaluatorTopLevel>> = codeEvaluators

        /**
         * Returns the raw JSON value of [createAlignmentQueue].
         *
         * Unlike [createAlignmentQueue], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("create_alignment_queue")
        @ExcludeMissing
        fun _createAlignmentQueue(): JsonField<Boolean> = createAlignmentQueue

        /**
         * Returns the raw JSON value of [datasetId].
         *
         * Unlike [datasetId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("dataset_id") @ExcludeMissing fun _datasetId(): JsonField<String> = datasetId

        /**
         * Returns the raw JSON value of [evaluatorId].
         *
         * Unlike [evaluatorId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("evaluator_id")
        @ExcludeMissing
        fun _evaluatorId(): JsonField<String> = evaluatorId

        /**
         * Returns the raw JSON value of [evaluatorVersion].
         *
         * Unlike [evaluatorVersion], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("evaluator_version")
        @ExcludeMissing
        fun _evaluatorVersion(): JsonField<Long> = evaluatorVersion

        /**
         * Returns the raw JSON value of [evaluators].
         *
         * Unlike [evaluators], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("evaluators")
        @ExcludeMissing
        fun _evaluators(): JsonField<List<EvaluatorTopLevel>> = evaluators

        /**
         * Returns the raw JSON value of [extendAnnotationQueueTraceRetention].
         *
         * Unlike [extendAnnotationQueueTraceRetention], this method doesn't throw if the JSON field
         * has an unexpected type.
         */
        @JsonProperty("extend_annotation_queue_trace_retention")
        @ExcludeMissing
        fun _extendAnnotationQueueTraceRetention(): JsonField<Boolean> =
            extendAnnotationQueueTraceRetention

        /**
         * Returns the raw JSON value of [extendDatasetTraceRetention].
         *
         * Unlike [extendDatasetTraceRetention], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("extend_dataset_trace_retention")
        @ExcludeMissing
        fun _extendDatasetTraceRetention(): JsonField<Boolean> = extendDatasetTraceRetention

        /**
         * Returns the raw JSON value of [extendEvaluatorTraceRetention].
         *
         * Unlike [extendEvaluatorTraceRetention], this method doesn't throw if the JSON field has
         * an unexpected type.
         */
        @JsonProperty("extend_evaluator_trace_retention")
        @ExcludeMissing
        fun _extendEvaluatorTraceRetention(): JsonField<Boolean> = extendEvaluatorTraceRetention

        /**
         * Returns the raw JSON value of [extendOnly].
         *
         * Unlike [extendOnly], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("extend_only")
        @ExcludeMissing
        fun _extendOnly(): JsonField<Boolean> = extendOnly

        /**
         * Returns the raw JSON value of [extendWebhookTraceRetention].
         *
         * Unlike [extendWebhookTraceRetention], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("extend_webhook_trace_retention")
        @ExcludeMissing
        fun _extendWebhookTraceRetention(): JsonField<Boolean> = extendWebhookTraceRetention

        /**
         * Returns the raw JSON value of [filter].
         *
         * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filter") @ExcludeMissing fun _filter(): JsonField<String> = filter

        /**
         * Returns the raw JSON value of [groupBy].
         *
         * Unlike [groupBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("group_by") @ExcludeMissing fun _groupBy(): JsonField<GroupBy> = groupBy

        /**
         * Returns the raw JSON value of [includeExtendedStats].
         *
         * Unlike [includeExtendedStats], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("include_extended_stats")
        @ExcludeMissing
        fun _includeExtendedStats(): JsonField<Boolean> = includeExtendedStats

        /**
         * Returns the raw JSON value of [isEnabled].
         *
         * Unlike [isEnabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_enabled") @ExcludeMissing fun _isEnabled(): JsonField<Boolean> = isEnabled

        /**
         * Returns the raw JSON value of [isTracingDisabled].
         *
         * Unlike [isTracingDisabled], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("is_tracing_disabled")
        @ExcludeMissing
        fun _isTracingDisabled(): JsonField<Boolean> = isTracingDisabled

        /**
         * Returns the raw JSON value of [numFewShotExamples].
         *
         * Unlike [numFewShotExamples], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("num_few_shot_examples")
        @ExcludeMissing
        fun _numFewShotExamples(): JsonField<Long> = numFewShotExamples

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [spendLimit].
         *
         * Unlike [spendLimit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("spend_limit")
        @ExcludeMissing
        fun _spendLimit(): JsonField<SpendLimit> = spendLimit

        /**
         * Returns the raw JSON value of [threadFilter].
         *
         * Unlike [threadFilter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("thread_filter")
        @ExcludeMissing
        fun _threadFilter(): JsonField<String> = threadFilter

        /**
         * Returns the raw JSON value of [traceFilter].
         *
         * Unlike [traceFilter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("trace_filter")
        @ExcludeMissing
        fun _traceFilter(): JsonField<String> = traceFilter

        /**
         * Returns the raw JSON value of [tracerSessionIssueId].
         *
         * Unlike [tracerSessionIssueId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("tracer_session_issue_id")
        @ExcludeMissing
        fun _tracerSessionIssueId(): JsonField<String> = tracerSessionIssueId

        /**
         * Returns the raw JSON value of [isTransient].
         *
         * Unlike [isTransient], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("transient")
        @ExcludeMissing
        fun _isTransient(): JsonField<Boolean> = isTransient

        /**
         * Returns the raw JSON value of [treeFilter].
         *
         * Unlike [treeFilter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tree_filter")
        @ExcludeMissing
        fun _treeFilter(): JsonField<String> = treeFilter

        /**
         * Returns the raw JSON value of [useCorrectionsDataset].
         *
         * Unlike [useCorrectionsDataset], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("use_corrections_dataset")
        @ExcludeMissing
        fun _useCorrectionsDataset(): JsonField<Boolean> = useCorrectionsDataset

        /**
         * Returns the raw JSON value of [webhooks].
         *
         * Unlike [webhooks], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("webhooks")
        @ExcludeMissing
        fun _webhooks(): JsonField<List<EvaluatorWebhook>> = webhooks

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .displayName()
             * .samplingRate()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var displayName: JsonField<String>? = null
            private var samplingRate: JsonField<Double>? = null
            private var addToAnnotationQueueId: JsonField<String> = JsonMissing.of()
            private var addToDatasetId: JsonField<String> = JsonMissing.of()
            private var addToDatasetPreferCorrection: JsonField<Boolean> = JsonMissing.of()
            private var alerts: JsonField<MutableList<EvaluatorPagerdutyAlert>>? = null
            private var backfillFrom: JsonField<OffsetDateTime> = JsonMissing.of()
            private var codeEvaluators: JsonField<MutableList<CodeEvaluatorTopLevel>>? = null
            private var createAlignmentQueue: JsonField<Boolean> = JsonMissing.of()
            private var datasetId: JsonField<String> = JsonMissing.of()
            private var evaluatorId: JsonField<String> = JsonMissing.of()
            private var evaluatorVersion: JsonField<Long> = JsonMissing.of()
            private var evaluators: JsonField<MutableList<EvaluatorTopLevel>>? = null
            private var extendAnnotationQueueTraceRetention: JsonField<Boolean> = JsonMissing.of()
            private var extendDatasetTraceRetention: JsonField<Boolean> = JsonMissing.of()
            private var extendEvaluatorTraceRetention: JsonField<Boolean> = JsonMissing.of()
            private var extendOnly: JsonField<Boolean> = JsonMissing.of()
            private var extendWebhookTraceRetention: JsonField<Boolean> = JsonMissing.of()
            private var filter: JsonField<String> = JsonMissing.of()
            private var groupBy: JsonField<GroupBy> = JsonMissing.of()
            private var includeExtendedStats: JsonField<Boolean> = JsonMissing.of()
            private var isEnabled: JsonField<Boolean> = JsonMissing.of()
            private var isTracingDisabled: JsonField<Boolean> = JsonMissing.of()
            private var numFewShotExamples: JsonField<Long> = JsonMissing.of()
            private var sessionId: JsonField<String> = JsonMissing.of()
            private var spendLimit: JsonField<SpendLimit> = JsonMissing.of()
            private var threadFilter: JsonField<String> = JsonMissing.of()
            private var traceFilter: JsonField<String> = JsonMissing.of()
            private var tracerSessionIssueId: JsonField<String> = JsonMissing.of()
            private var isTransient: JsonField<Boolean> = JsonMissing.of()
            private var treeFilter: JsonField<String> = JsonMissing.of()
            private var useCorrectionsDataset: JsonField<Boolean> = JsonMissing.of()
            private var webhooks: JsonField<MutableList<EvaluatorWebhook>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                displayName = body.displayName
                samplingRate = body.samplingRate
                addToAnnotationQueueId = body.addToAnnotationQueueId
                addToDatasetId = body.addToDatasetId
                addToDatasetPreferCorrection = body.addToDatasetPreferCorrection
                alerts = body.alerts.map { it.toMutableList() }
                backfillFrom = body.backfillFrom
                codeEvaluators = body.codeEvaluators.map { it.toMutableList() }
                createAlignmentQueue = body.createAlignmentQueue
                datasetId = body.datasetId
                evaluatorId = body.evaluatorId
                evaluatorVersion = body.evaluatorVersion
                evaluators = body.evaluators.map { it.toMutableList() }
                extendAnnotationQueueTraceRetention = body.extendAnnotationQueueTraceRetention
                extendDatasetTraceRetention = body.extendDatasetTraceRetention
                extendEvaluatorTraceRetention = body.extendEvaluatorTraceRetention
                extendOnly = body.extendOnly
                extendWebhookTraceRetention = body.extendWebhookTraceRetention
                filter = body.filter
                groupBy = body.groupBy
                includeExtendedStats = body.includeExtendedStats
                isEnabled = body.isEnabled
                isTracingDisabled = body.isTracingDisabled
                numFewShotExamples = body.numFewShotExamples
                sessionId = body.sessionId
                spendLimit = body.spendLimit
                threadFilter = body.threadFilter
                traceFilter = body.traceFilter
                tracerSessionIssueId = body.tracerSessionIssueId
                isTransient = body.isTransient
                treeFilter = body.treeFilter
                useCorrectionsDataset = body.useCorrectionsDataset
                webhooks = body.webhooks.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Name of the rule. */
            fun displayName(displayName: String) = displayName(JsonField.of(displayName))

            /**
             * Sets [Builder.displayName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.displayName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun displayName(displayName: JsonField<String>) = apply {
                this.displayName = displayName
            }

            /**
             * Fraction of matching runs the rule processes, from 0 to 1. 1 processes every matching
             * run; 0 processes none.
             */
            fun samplingRate(samplingRate: Double) = samplingRate(JsonField.of(samplingRate))

            /**
             * Sets [Builder.samplingRate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.samplingRate] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun samplingRate(samplingRate: JsonField<Double>) = apply {
                this.samplingRate = samplingRate
            }

            /** ID of an annotation queue to add matching runs to. */
            fun addToAnnotationQueueId(addToAnnotationQueueId: String?) =
                addToAnnotationQueueId(JsonField.ofNullable(addToAnnotationQueueId))

            /**
             * Alias for calling [Builder.addToAnnotationQueueId] with
             * `addToAnnotationQueueId.orElse(null)`.
             */
            fun addToAnnotationQueueId(addToAnnotationQueueId: Optional<String>) =
                addToAnnotationQueueId(addToAnnotationQueueId.getOrNull())

            /**
             * Sets [Builder.addToAnnotationQueueId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.addToAnnotationQueueId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun addToAnnotationQueueId(addToAnnotationQueueId: JsonField<String>) = apply {
                this.addToAnnotationQueueId = addToAnnotationQueueId
            }

            /** ID of a dataset to add matching runs to as examples. */
            fun addToDatasetId(addToDatasetId: String?) =
                addToDatasetId(JsonField.ofNullable(addToDatasetId))

            /** Alias for calling [Builder.addToDatasetId] with `addToDatasetId.orElse(null)`. */
            fun addToDatasetId(addToDatasetId: Optional<String>) =
                addToDatasetId(addToDatasetId.getOrNull())

            /**
             * Sets [Builder.addToDatasetId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.addToDatasetId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun addToDatasetId(addToDatasetId: JsonField<String>) = apply {
                this.addToDatasetId = addToDatasetId
            }

            /**
             * Whether examples added to add_to_dataset_id use a run's corrected output when it has
             * one. Needs add_to_dataset_id.
             */
            fun addToDatasetPreferCorrection(addToDatasetPreferCorrection: Boolean) =
                addToDatasetPreferCorrection(JsonField.of(addToDatasetPreferCorrection))

            /**
             * Sets [Builder.addToDatasetPreferCorrection] to an arbitrary JSON value.
             *
             * You should usually call [Builder.addToDatasetPreferCorrection] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun addToDatasetPreferCorrection(addToDatasetPreferCorrection: JsonField<Boolean>) =
                apply {
                    this.addToDatasetPreferCorrection = addToDatasetPreferCorrection
                }

            /** No longer supported. A non-empty list is rejected. */
            fun alerts(alerts: List<EvaluatorPagerdutyAlert>?) =
                alerts(JsonField.ofNullable(alerts))

            /** Alias for calling [Builder.alerts] with `alerts.orElse(null)`. */
            fun alerts(alerts: Optional<List<EvaluatorPagerdutyAlert>>) = alerts(alerts.getOrNull())

            /**
             * Sets [Builder.alerts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.alerts] with a well-typed
             * `List<EvaluatorPagerdutyAlert>` value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun alerts(alerts: JsonField<List<EvaluatorPagerdutyAlert>>) = apply {
                this.alerts = alerts.map { it.toMutableList() }
            }

            /**
             * Adds a single [EvaluatorPagerdutyAlert] to [alerts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAlert(alert: EvaluatorPagerdutyAlert) = apply {
                alerts =
                    (alerts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("alerts", it).add(alert)
                    }
            }

            /**
             * Start time (RFC 3339) of a one-time backfill over runs that already exist. Unset
             * processes only runs that arrive after the rule is created. A backfill starts only
             * when the rule is created.
             */
            fun backfillFrom(backfillFrom: OffsetDateTime?) =
                backfillFrom(JsonField.ofNullable(backfillFrom))

            /** Alias for calling [Builder.backfillFrom] with `backfillFrom.orElse(null)`. */
            fun backfillFrom(backfillFrom: Optional<OffsetDateTime>) =
                backfillFrom(backfillFrom.getOrNull())

            /**
             * Sets [Builder.backfillFrom] to an arbitrary JSON value.
             *
             * You should usually call [Builder.backfillFrom] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun backfillFrom(backfillFrom: JsonField<OffsetDateTime>) = apply {
                this.backfillFrom = backfillFrom
            }

            /**
             * An inline code evaluator for the rule, as a list of one item with code and language
             * (python or javascript).
             */
            fun codeEvaluators(codeEvaluators: List<CodeEvaluatorTopLevel>?) =
                codeEvaluators(JsonField.ofNullable(codeEvaluators))

            /** Alias for calling [Builder.codeEvaluators] with `codeEvaluators.orElse(null)`. */
            fun codeEvaluators(codeEvaluators: Optional<List<CodeEvaluatorTopLevel>>) =
                codeEvaluators(codeEvaluators.getOrNull())

            /**
             * Sets [Builder.codeEvaluators] to an arbitrary JSON value.
             *
             * You should usually call [Builder.codeEvaluators] with a well-typed
             * `List<CodeEvaluatorTopLevel>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun codeEvaluators(codeEvaluators: JsonField<List<CodeEvaluatorTopLevel>>) = apply {
                this.codeEvaluators = codeEvaluators.map { it.toMutableList() }
            }

            /**
             * Adds a single [CodeEvaluatorTopLevel] to [codeEvaluators].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCodeEvaluator(codeEvaluator: CodeEvaluatorTopLevel) = apply {
                codeEvaluators =
                    (codeEvaluators ?: JsonField.of(mutableListOf())).also {
                        checkKnown("codeEvaluators", it).add(codeEvaluator)
                    }
            }

            /**
             * Whether to create an annotation queue for aligning the evaluator with human
             * judgments. Needs an LLM evaluator.
             */
            fun createAlignmentQueue(createAlignmentQueue: Boolean) =
                createAlignmentQueue(JsonField.of(createAlignmentQueue))

            /**
             * Sets [Builder.createAlignmentQueue] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createAlignmentQueue] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun createAlignmentQueue(createAlignmentQueue: JsonField<Boolean>) = apply {
                this.createAlignmentQueue = createAlignmentQueue
            }

            /**
             * ID of the dataset whose experiment runs the rule processes. Set exactly one of
             * session_id and dataset_id.
             */
            fun datasetId(datasetId: String?) = datasetId(JsonField.ofNullable(datasetId))

            /** Alias for calling [Builder.datasetId] with `datasetId.orElse(null)`. */
            fun datasetId(datasetId: Optional<String>) = datasetId(datasetId.getOrNull())

            /**
             * Sets [Builder.datasetId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.datasetId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun datasetId(datasetId: JsonField<String>) = apply { this.datasetId = datasetId }

            /**
             * ID of an existing evaluator to attach to the rule, instead of an inline evaluator.
             */
            fun evaluatorId(evaluatorId: String?) = evaluatorId(JsonField.ofNullable(evaluatorId))

            /** Alias for calling [Builder.evaluatorId] with `evaluatorId.orElse(null)`. */
            fun evaluatorId(evaluatorId: Optional<String>) = evaluatorId(evaluatorId.getOrNull())

            /**
             * Sets [Builder.evaluatorId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluatorId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun evaluatorId(evaluatorId: JsonField<String>) = apply {
                this.evaluatorId = evaluatorId
            }

            /**
             * Version of the evaluator format. Ignored on create, where the server picks the
             * version; on update, unset keeps the stored version.
             */
            fun evaluatorVersion(evaluatorVersion: Long?) =
                evaluatorVersion(JsonField.ofNullable(evaluatorVersion))

            /**
             * Alias for [Builder.evaluatorVersion].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun evaluatorVersion(evaluatorVersion: Long) =
                evaluatorVersion(evaluatorVersion as Long?)

            /**
             * Alias for calling [Builder.evaluatorVersion] with `evaluatorVersion.orElse(null)`.
             */
            fun evaluatorVersion(evaluatorVersion: Optional<Long>) =
                evaluatorVersion(evaluatorVersion.getOrNull())

            /**
             * Sets [Builder.evaluatorVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluatorVersion] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun evaluatorVersion(evaluatorVersion: JsonField<Long>) = apply {
                this.evaluatorVersion = evaluatorVersion
            }

            /**
             * An inline LLM-as-judge evaluator for the rule, as a list of one item with a
             * structured key (prompt, model, schema, variable_mapping). A rule has at most one
             * evaluator across evaluators, code_evaluators and evaluator_id.
             */
            fun evaluators(evaluators: List<EvaluatorTopLevel>?) =
                evaluators(JsonField.ofNullable(evaluators))

            /** Alias for calling [Builder.evaluators] with `evaluators.orElse(null)`. */
            fun evaluators(evaluators: Optional<List<EvaluatorTopLevel>>) =
                evaluators(evaluators.getOrNull())

            /**
             * Sets [Builder.evaluators] to an arbitrary JSON value.
             *
             * You should usually call [Builder.evaluators] with a well-typed
             * `List<EvaluatorTopLevel>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun evaluators(evaluators: JsonField<List<EvaluatorTopLevel>>) = apply {
                this.evaluators = evaluators.map { it.toMutableList() }
            }

            /**
             * Adds a single [EvaluatorTopLevel] to [evaluators].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEvaluator(evaluator: EvaluatorTopLevel) = apply {
                evaluators =
                    (evaluators ?: JsonField.of(mutableListOf())).also {
                        checkKnown("evaluators", it).add(evaluator)
                    }
            }

            /**
             * Whether traces the rule adds to an annotation queue upgrade to extended retention.
             * Unset means true, or false on a transient rule.
             */
            fun extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention: Boolean?) =
                extendAnnotationQueueTraceRetention(
                    JsonField.ofNullable(extendAnnotationQueueTraceRetention)
                )

            /**
             * Alias for [Builder.extendAnnotationQueueTraceRetention].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention: Boolean) =
                extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention as Boolean?)

            /**
             * Alias for calling [Builder.extendAnnotationQueueTraceRetention] with
             * `extendAnnotationQueueTraceRetention.orElse(null)`.
             */
            fun extendAnnotationQueueTraceRetention(
                extendAnnotationQueueTraceRetention: Optional<Boolean>
            ) = extendAnnotationQueueTraceRetention(extendAnnotationQueueTraceRetention.getOrNull())

            /**
             * Sets [Builder.extendAnnotationQueueTraceRetention] to an arbitrary JSON value.
             *
             * You should usually call [Builder.extendAnnotationQueueTraceRetention] with a
             * well-typed [Boolean] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun extendAnnotationQueueTraceRetention(
                extendAnnotationQueueTraceRetention: JsonField<Boolean>
            ) = apply {
                this.extendAnnotationQueueTraceRetention = extendAnnotationQueueTraceRetention
            }

            /**
             * Whether traces the rule adds to a dataset upgrade to extended retention. Unset means
             * false.
             */
            fun extendDatasetTraceRetention(extendDatasetTraceRetention: Boolean?) =
                extendDatasetTraceRetention(JsonField.ofNullable(extendDatasetTraceRetention))

            /**
             * Alias for [Builder.extendDatasetTraceRetention].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun extendDatasetTraceRetention(extendDatasetTraceRetention: Boolean) =
                extendDatasetTraceRetention(extendDatasetTraceRetention as Boolean?)

            /**
             * Alias for calling [Builder.extendDatasetTraceRetention] with
             * `extendDatasetTraceRetention.orElse(null)`.
             */
            fun extendDatasetTraceRetention(extendDatasetTraceRetention: Optional<Boolean>) =
                extendDatasetTraceRetention(extendDatasetTraceRetention.getOrNull())

            /**
             * Sets [Builder.extendDatasetTraceRetention] to an arbitrary JSON value.
             *
             * You should usually call [Builder.extendDatasetTraceRetention] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun extendDatasetTraceRetention(extendDatasetTraceRetention: JsonField<Boolean>) =
                apply {
                    this.extendDatasetTraceRetention = extendDatasetTraceRetention
                }

            /**
             * Whether traces the evaluator scores upgrade to extended retention. Needs an
             * evaluator; not allowed on dataset rules. On a project rule with an evaluator,
             * omitting it turns it on.
             */
            fun extendEvaluatorTraceRetention(extendEvaluatorTraceRetention: Boolean) =
                extendEvaluatorTraceRetention(JsonField.of(extendEvaluatorTraceRetention))

            /**
             * Sets [Builder.extendEvaluatorTraceRetention] to an arbitrary JSON value.
             *
             * You should usually call [Builder.extendEvaluatorTraceRetention] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun extendEvaluatorTraceRetention(extendEvaluatorTraceRetention: JsonField<Boolean>) =
                apply {
                    this.extendEvaluatorTraceRetention = extendEvaluatorTraceRetention
                }

            /**
             * Whether the rule upgrades matching traces to extended retention. With no evaluator or
             * other action set, that is all it does.
             */
            fun extendOnly(extendOnly: Boolean) = extendOnly(JsonField.of(extendOnly))

            /**
             * Sets [Builder.extendOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.extendOnly] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun extendOnly(extendOnly: JsonField<Boolean>) = apply { this.extendOnly = extendOnly }

            /**
             * Whether traces the rule sends to a webhook upgrade to extended retention. Unset means
             * false.
             */
            fun extendWebhookTraceRetention(extendWebhookTraceRetention: Boolean?) =
                extendWebhookTraceRetention(JsonField.ofNullable(extendWebhookTraceRetention))

            /**
             * Alias for [Builder.extendWebhookTraceRetention].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun extendWebhookTraceRetention(extendWebhookTraceRetention: Boolean) =
                extendWebhookTraceRetention(extendWebhookTraceRetention as Boolean?)

            /**
             * Alias for calling [Builder.extendWebhookTraceRetention] with
             * `extendWebhookTraceRetention.orElse(null)`.
             */
            fun extendWebhookTraceRetention(extendWebhookTraceRetention: Optional<Boolean>) =
                extendWebhookTraceRetention(extendWebhookTraceRetention.getOrNull())

            /**
             * Sets [Builder.extendWebhookTraceRetention] to an arbitrary JSON value.
             *
             * You should usually call [Builder.extendWebhookTraceRetention] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun extendWebhookTraceRetention(extendWebhookTraceRetention: JsonField<Boolean>) =
                apply {
                    this.extendWebhookTraceRetention = extendWebhookTraceRetention
                }

            /**
             * Run filter in the LangSmith filter query language, for example eq(is_root, true).
             * Only runs that match are processed. Empty matches every run.
             */
            fun filter(filter: String?) = filter(JsonField.ofNullable(filter))

            /** Alias for calling [Builder.filter] with `filter.orElse(null)`. */
            fun filter(filter: Optional<String>) = filter(filter.getOrNull())

            /**
             * Sets [Builder.filter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.filter] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun filter(filter: JsonField<String>) = apply { this.filter = filter }

            /**
             * Process whole threads (thread_id) or agent trajectories (trajectory_id) instead of
             * each run. Unset processes each run. Ignored on dataset rules.
             */
            fun groupBy(groupBy: GroupBy?) = groupBy(JsonField.ofNullable(groupBy))

            /** Alias for calling [Builder.groupBy] with `groupBy.orElse(null)`. */
            fun groupBy(groupBy: Optional<GroupBy>) = groupBy(groupBy.getOrNull())

            /**
             * Sets [Builder.groupBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.groupBy] with a well-typed [GroupBy] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun groupBy(groupBy: JsonField<GroupBy>) = apply { this.groupBy = groupBy }

            /**
             * Whether to give the evaluator and webhooks per-type token and cost details for each
             * run. Not for thread or trajectory rules.
             */
            fun includeExtendedStats(includeExtendedStats: Boolean) =
                includeExtendedStats(JsonField.of(includeExtendedStats))

            /**
             * Sets [Builder.includeExtendedStats] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeExtendedStats] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun includeExtendedStats(includeExtendedStats: JsonField<Boolean>) = apply {
                this.includeExtendedStats = includeExtendedStats
            }

            /** Whether the rule processes new runs. A disabled rule does nothing. */
            fun isEnabled(isEnabled: Boolean) = isEnabled(JsonField.of(isEnabled))

            /**
             * Sets [Builder.isEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isEnabled] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isEnabled(isEnabled: JsonField<Boolean>) = apply { this.isEnabled = isEnabled }

            /**
             * Whether to skip tracing the evaluator's own runs. Set to false to record each
             * evaluation as a trace.
             */
            fun isTracingDisabled(isTracingDisabled: Boolean) =
                isTracingDisabled(JsonField.of(isTracingDisabled))

            /**
             * Sets [Builder.isTracingDisabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isTracingDisabled] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isTracingDisabled(isTracingDisabled: JsonField<Boolean>) = apply {
                this.isTracingDisabled = isTracingDisabled
            }

            /**
             * How many examples from the corrections dataset to include in the evaluator prompt.
             * Used with use_corrections_dataset.
             */
            fun numFewShotExamples(numFewShotExamples: Long?) =
                numFewShotExamples(JsonField.ofNullable(numFewShotExamples))

            /**
             * Alias for [Builder.numFewShotExamples].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun numFewShotExamples(numFewShotExamples: Long) =
                numFewShotExamples(numFewShotExamples as Long?)

            /**
             * Alias for calling [Builder.numFewShotExamples] with
             * `numFewShotExamples.orElse(null)`.
             */
            fun numFewShotExamples(numFewShotExamples: Optional<Long>) =
                numFewShotExamples(numFewShotExamples.getOrNull())

            /**
             * Sets [Builder.numFewShotExamples] to an arbitrary JSON value.
             *
             * You should usually call [Builder.numFewShotExamples] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun numFewShotExamples(numFewShotExamples: JsonField<Long>) = apply {
                this.numFewShotExamples = numFewShotExamples
            }

            /**
             * ID of the tracing project whose runs the rule processes. Set exactly one of
             * session_id and dataset_id.
             */
            fun sessionId(sessionId: String?) = sessionId(JsonField.ofNullable(sessionId))

            /** Alias for calling [Builder.sessionId] with `sessionId.orElse(null)`. */
            fun sessionId(sessionId: Optional<String>) = sessionId(sessionId.getOrNull())

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            /** Model spend cap for the rule's evaluator, with limit_usd and window (weekly). */
            fun spendLimit(spendLimit: SpendLimit?) = spendLimit(JsonField.ofNullable(spendLimit))

            /** Alias for calling [Builder.spendLimit] with `spendLimit.orElse(null)`. */
            fun spendLimit(spendLimit: Optional<SpendLimit>) = spendLimit(spendLimit.getOrNull())

            /**
             * Sets [Builder.spendLimit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.spendLimit] with a well-typed [SpendLimit] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun spendLimit(spendLimit: JsonField<SpendLimit>) = apply {
                this.spendLimit = spendLimit
            }

            /**
             * Filter applied to threads. Only for rules with group_by set to thread_id or
             * trajectory_id.
             */
            fun threadFilter(threadFilter: String?) =
                threadFilter(JsonField.ofNullable(threadFilter))

            /** Alias for calling [Builder.threadFilter] with `threadFilter.orElse(null)`. */
            fun threadFilter(threadFilter: Optional<String>) =
                threadFilter(threadFilter.getOrNull())

            /**
             * Sets [Builder.threadFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.threadFilter] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun threadFilter(threadFilter: JsonField<String>) = apply {
                this.threadFilter = threadFilter
            }

            /**
             * Filter applied to the root run of each run's trace. Only runs whose trace root
             * matches are processed.
             */
            fun traceFilter(traceFilter: String?) = traceFilter(JsonField.ofNullable(traceFilter))

            /** Alias for calling [Builder.traceFilter] with `traceFilter.orElse(null)`. */
            fun traceFilter(traceFilter: Optional<String>) = traceFilter(traceFilter.getOrNull())

            /**
             * Sets [Builder.traceFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceFilter] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun traceFilter(traceFilter: JsonField<String>) = apply {
                this.traceFilter = traceFilter
            }

            /**
             * ID of an issue in the project that this rule's evaluator was created for. Records the
             * evaluator on the issue. Needs session_id.
             */
            fun tracerSessionIssueId(tracerSessionIssueId: String?) =
                tracerSessionIssueId(JsonField.ofNullable(tracerSessionIssueId))

            /**
             * Alias for calling [Builder.tracerSessionIssueId] with
             * `tracerSessionIssueId.orElse(null)`.
             */
            fun tracerSessionIssueId(tracerSessionIssueId: Optional<String>) =
                tracerSessionIssueId(tracerSessionIssueId.getOrNull())

            /**
             * Sets [Builder.tracerSessionIssueId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tracerSessionIssueId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun tracerSessionIssueId(tracerSessionIssueId: JsonField<String>) = apply {
                this.tracerSessionIssueId = tracerSessionIssueId
            }

            /**
             * Whether the rule is a one-off backfill, deleted once it has processed the runs up to
             * its creation time.
             */
            fun isTransient(isTransient: Boolean) = isTransient(JsonField.of(isTransient))

            /**
             * Sets [Builder.isTransient] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isTransient] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isTransient(isTransient: JsonField<Boolean>) = apply {
                this.isTransient = isTransient
            }

            /**
             * Filter applied to the other runs in each run's trace. Only runs whose trace contains
             * a matching run are processed.
             */
            fun treeFilter(treeFilter: String?) = treeFilter(JsonField.ofNullable(treeFilter))

            /** Alias for calling [Builder.treeFilter] with `treeFilter.orElse(null)`. */
            fun treeFilter(treeFilter: Optional<String>) = treeFilter(treeFilter.getOrNull())

            /**
             * Sets [Builder.treeFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.treeFilter] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun treeFilter(treeFilter: JsonField<String>) = apply { this.treeFilter = treeFilter }

            /**
             * Whether to store human corrections of the evaluator's feedback in a corrections
             * dataset and use them as few-shot examples. Needs an LLM evaluator with a single
             * feedback key.
             */
            fun useCorrectionsDataset(useCorrectionsDataset: Boolean) =
                useCorrectionsDataset(JsonField.of(useCorrectionsDataset))

            /**
             * Sets [Builder.useCorrectionsDataset] to an arbitrary JSON value.
             *
             * You should usually call [Builder.useCorrectionsDataset] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun useCorrectionsDataset(useCorrectionsDataset: JsonField<Boolean>) = apply {
                this.useCorrectionsDataset = useCorrectionsDataset
            }

            /** Webhooks to POST matching runs to, each with a url and optional headers. */
            fun webhooks(webhooks: List<EvaluatorWebhook>?) =
                webhooks(JsonField.ofNullable(webhooks))

            /** Alias for calling [Builder.webhooks] with `webhooks.orElse(null)`. */
            fun webhooks(webhooks: Optional<List<EvaluatorWebhook>>) =
                webhooks(webhooks.getOrNull())

            /**
             * Sets [Builder.webhooks] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhooks] with a well-typed `List<EvaluatorWebhook>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun webhooks(webhooks: JsonField<List<EvaluatorWebhook>>) = apply {
                this.webhooks = webhooks.map { it.toMutableList() }
            }

            /**
             * Adds a single [EvaluatorWebhook] to [webhooks].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWebhook(webhook: EvaluatorWebhook) = apply {
                webhooks =
                    (webhooks ?: JsonField.of(mutableListOf())).also {
                        checkKnown("webhooks", it).add(webhook)
                    }
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .displayName()
             * .samplingRate()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("displayName", displayName),
                    checkRequired("samplingRate", samplingRate),
                    addToAnnotationQueueId,
                    addToDatasetId,
                    addToDatasetPreferCorrection,
                    (alerts ?: JsonMissing.of()).map { it.toImmutable() },
                    backfillFrom,
                    (codeEvaluators ?: JsonMissing.of()).map { it.toImmutable() },
                    createAlignmentQueue,
                    datasetId,
                    evaluatorId,
                    evaluatorVersion,
                    (evaluators ?: JsonMissing.of()).map { it.toImmutable() },
                    extendAnnotationQueueTraceRetention,
                    extendDatasetTraceRetention,
                    extendEvaluatorTraceRetention,
                    extendOnly,
                    extendWebhookTraceRetention,
                    filter,
                    groupBy,
                    includeExtendedStats,
                    isEnabled,
                    isTracingDisabled,
                    numFewShotExamples,
                    sessionId,
                    spendLimit,
                    threadFilter,
                    traceFilter,
                    tracerSessionIssueId,
                    isTransient,
                    treeFilter,
                    useCorrectionsDataset,
                    (webhooks ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            displayName()
            samplingRate()
            addToAnnotationQueueId()
            addToDatasetId()
            addToDatasetPreferCorrection()
            alerts().ifPresent { it.forEach { it.validate() } }
            backfillFrom()
            codeEvaluators().ifPresent { it.forEach { it.validate() } }
            createAlignmentQueue()
            datasetId()
            evaluatorId()
            evaluatorVersion()
            evaluators().ifPresent { it.forEach { it.validate() } }
            extendAnnotationQueueTraceRetention()
            extendDatasetTraceRetention()
            extendEvaluatorTraceRetention()
            extendOnly()
            extendWebhookTraceRetention()
            filter()
            groupBy().ifPresent { it.validate() }
            includeExtendedStats()
            isEnabled()
            isTracingDisabled()
            numFewShotExamples()
            sessionId()
            spendLimit().ifPresent { it.validate() }
            threadFilter()
            traceFilter()
            tracerSessionIssueId()
            isTransient()
            treeFilter()
            useCorrectionsDataset()
            webhooks().ifPresent { it.forEach { it.validate() } }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LangChainInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (displayName.asKnown().isPresent) 1 else 0) +
                (if (samplingRate.asKnown().isPresent) 1 else 0) +
                (if (addToAnnotationQueueId.asKnown().isPresent) 1 else 0) +
                (if (addToDatasetId.asKnown().isPresent) 1 else 0) +
                (if (addToDatasetPreferCorrection.asKnown().isPresent) 1 else 0) +
                (alerts.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (backfillFrom.asKnown().isPresent) 1 else 0) +
                (codeEvaluators.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (createAlignmentQueue.asKnown().isPresent) 1 else 0) +
                (if (datasetId.asKnown().isPresent) 1 else 0) +
                (if (evaluatorId.asKnown().isPresent) 1 else 0) +
                (if (evaluatorVersion.asKnown().isPresent) 1 else 0) +
                (evaluators.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (extendAnnotationQueueTraceRetention.asKnown().isPresent) 1 else 0) +
                (if (extendDatasetTraceRetention.asKnown().isPresent) 1 else 0) +
                (if (extendEvaluatorTraceRetention.asKnown().isPresent) 1 else 0) +
                (if (extendOnly.asKnown().isPresent) 1 else 0) +
                (if (extendWebhookTraceRetention.asKnown().isPresent) 1 else 0) +
                (if (filter.asKnown().isPresent) 1 else 0) +
                (groupBy.asKnown().getOrNull()?.validity() ?: 0) +
                (if (includeExtendedStats.asKnown().isPresent) 1 else 0) +
                (if (isEnabled.asKnown().isPresent) 1 else 0) +
                (if (isTracingDisabled.asKnown().isPresent) 1 else 0) +
                (if (numFewShotExamples.asKnown().isPresent) 1 else 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                (spendLimit.asKnown().getOrNull()?.validity() ?: 0) +
                (if (threadFilter.asKnown().isPresent) 1 else 0) +
                (if (traceFilter.asKnown().isPresent) 1 else 0) +
                (if (tracerSessionIssueId.asKnown().isPresent) 1 else 0) +
                (if (isTransient.asKnown().isPresent) 1 else 0) +
                (if (treeFilter.asKnown().isPresent) 1 else 0) +
                (if (useCorrectionsDataset.asKnown().isPresent) 1 else 0) +
                (webhooks.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                displayName == other.displayName &&
                samplingRate == other.samplingRate &&
                addToAnnotationQueueId == other.addToAnnotationQueueId &&
                addToDatasetId == other.addToDatasetId &&
                addToDatasetPreferCorrection == other.addToDatasetPreferCorrection &&
                alerts == other.alerts &&
                backfillFrom == other.backfillFrom &&
                codeEvaluators == other.codeEvaluators &&
                createAlignmentQueue == other.createAlignmentQueue &&
                datasetId == other.datasetId &&
                evaluatorId == other.evaluatorId &&
                evaluatorVersion == other.evaluatorVersion &&
                evaluators == other.evaluators &&
                extendAnnotationQueueTraceRetention == other.extendAnnotationQueueTraceRetention &&
                extendDatasetTraceRetention == other.extendDatasetTraceRetention &&
                extendEvaluatorTraceRetention == other.extendEvaluatorTraceRetention &&
                extendOnly == other.extendOnly &&
                extendWebhookTraceRetention == other.extendWebhookTraceRetention &&
                filter == other.filter &&
                groupBy == other.groupBy &&
                includeExtendedStats == other.includeExtendedStats &&
                isEnabled == other.isEnabled &&
                isTracingDisabled == other.isTracingDisabled &&
                numFewShotExamples == other.numFewShotExamples &&
                sessionId == other.sessionId &&
                spendLimit == other.spendLimit &&
                threadFilter == other.threadFilter &&
                traceFilter == other.traceFilter &&
                tracerSessionIssueId == other.tracerSessionIssueId &&
                isTransient == other.isTransient &&
                treeFilter == other.treeFilter &&
                useCorrectionsDataset == other.useCorrectionsDataset &&
                webhooks == other.webhooks &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                displayName,
                samplingRate,
                addToAnnotationQueueId,
                addToDatasetId,
                addToDatasetPreferCorrection,
                alerts,
                backfillFrom,
                codeEvaluators,
                createAlignmentQueue,
                datasetId,
                evaluatorId,
                evaluatorVersion,
                evaluators,
                extendAnnotationQueueTraceRetention,
                extendDatasetTraceRetention,
                extendEvaluatorTraceRetention,
                extendOnly,
                extendWebhookTraceRetention,
                filter,
                groupBy,
                includeExtendedStats,
                isEnabled,
                isTracingDisabled,
                numFewShotExamples,
                sessionId,
                spendLimit,
                threadFilter,
                traceFilter,
                tracerSessionIssueId,
                isTransient,
                treeFilter,
                useCorrectionsDataset,
                webhooks,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{displayName=$displayName, samplingRate=$samplingRate, addToAnnotationQueueId=$addToAnnotationQueueId, addToDatasetId=$addToDatasetId, addToDatasetPreferCorrection=$addToDatasetPreferCorrection, alerts=$alerts, backfillFrom=$backfillFrom, codeEvaluators=$codeEvaluators, createAlignmentQueue=$createAlignmentQueue, datasetId=$datasetId, evaluatorId=$evaluatorId, evaluatorVersion=$evaluatorVersion, evaluators=$evaluators, extendAnnotationQueueTraceRetention=$extendAnnotationQueueTraceRetention, extendDatasetTraceRetention=$extendDatasetTraceRetention, extendEvaluatorTraceRetention=$extendEvaluatorTraceRetention, extendOnly=$extendOnly, extendWebhookTraceRetention=$extendWebhookTraceRetention, filter=$filter, groupBy=$groupBy, includeExtendedStats=$includeExtendedStats, isEnabled=$isEnabled, isTracingDisabled=$isTracingDisabled, numFewShotExamples=$numFewShotExamples, sessionId=$sessionId, spendLimit=$spendLimit, threadFilter=$threadFilter, traceFilter=$traceFilter, tracerSessionIssueId=$tracerSessionIssueId, isTransient=$isTransient, treeFilter=$treeFilter, useCorrectionsDataset=$useCorrectionsDataset, webhooks=$webhooks, additionalProperties=$additionalProperties}"
    }

    /**
     * Process whole threads (thread_id) or agent trajectories (trajectory_id) instead of each run.
     * Unset processes each run. Ignored on dataset rules.
     */
    class GroupBy @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val THREAD_ID = of("thread_id")

            @JvmField val TRAJECTORY_ID = of("trajectory_id")

            @JvmStatic fun of(value: String) = GroupBy(JsonField.of(value))
        }

        /** An enum containing [GroupBy]'s known values. */
        enum class Known {
            THREAD_ID,
            TRAJECTORY_ID,
        }

        /**
         * An enum containing [GroupBy]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [GroupBy] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            THREAD_ID,
            TRAJECTORY_ID,
            /** An enum member indicating that [GroupBy] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                THREAD_ID -> Value.THREAD_ID
                TRAJECTORY_ID -> Value.TRAJECTORY_ID
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws LangChainInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                THREAD_ID -> Known.THREAD_ID
                TRAJECTORY_ID -> Known.TRAJECTORY_ID
                else -> throw LangChainInvalidDataException("Unknown GroupBy: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                LangChainInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): GroupBy = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LangChainInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is GroupBy && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Model spend cap for the rule's evaluator, with limit_usd and window (weekly). */
    class SpendLimit
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val limitUsd: JsonField<LimitUsd>,
        private val window: JsonField<Window>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("limit_usd")
            @ExcludeMissing
            limitUsd: JsonField<LimitUsd> = JsonMissing.of(),
            @JsonProperty("window") @ExcludeMissing window: JsonField<Window> = JsonMissing.of(),
        ) : this(limitUsd, window, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun limitUsd(): LimitUsd = limitUsd.getRequired("limit_usd")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun window(): Window = window.getRequired("window")

        /**
         * Returns the raw JSON value of [limitUsd].
         *
         * Unlike [limitUsd], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limit_usd") @ExcludeMissing fun _limitUsd(): JsonField<LimitUsd> = limitUsd

        /**
         * Returns the raw JSON value of [window].
         *
         * Unlike [window], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("window") @ExcludeMissing fun _window(): JsonField<Window> = window

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [SpendLimit].
             *
             * The following fields are required:
             * ```java
             * .limitUsd()
             * .window()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SpendLimit]. */
        class Builder internal constructor() {

            private var limitUsd: JsonField<LimitUsd>? = null
            private var window: JsonField<Window>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(spendLimit: SpendLimit) = apply {
                limitUsd = spendLimit.limitUsd
                window = spendLimit.window
                additionalProperties = spendLimit.additionalProperties.toMutableMap()
            }

            fun limitUsd(limitUsd: LimitUsd) = limitUsd(JsonField.of(limitUsd))

            /**
             * Sets [Builder.limitUsd] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limitUsd] with a well-typed [LimitUsd] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun limitUsd(limitUsd: JsonField<LimitUsd>) = apply { this.limitUsd = limitUsd }

            /** Alias for calling [limitUsd] with `LimitUsd.ofNumber(number)`. */
            fun limitUsd(number: Double) = limitUsd(LimitUsd.ofNumber(number))

            /** Alias for calling [limitUsd] with `LimitUsd.ofString(string)`. */
            fun limitUsd(string: String) = limitUsd(LimitUsd.ofString(string))

            fun window(window: Window) = window(JsonField.of(window))

            /**
             * Sets [Builder.window] to an arbitrary JSON value.
             *
             * You should usually call [Builder.window] with a well-typed [Window] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun window(window: JsonField<Window>) = apply { this.window = window }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [SpendLimit].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .limitUsd()
             * .window()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SpendLimit =
                SpendLimit(
                    checkRequired("limitUsd", limitUsd),
                    checkRequired("window", window),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): SpendLimit = apply {
            if (validated) {
                return@apply
            }

            limitUsd().validate()
            window().validate()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LangChainInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (limitUsd.asKnown().getOrNull()?.validity() ?: 0) +
                (window.asKnown().getOrNull()?.validity() ?: 0)

        @JsonDeserialize(using = LimitUsd.Deserializer::class)
        @JsonSerialize(using = LimitUsd.Serializer::class)
        class LimitUsd
        private constructor(
            private val number: Double? = null,
            private val string: String? = null,
            private val _json: JsonValue? = null,
        ) {

            fun number(): Optional<Double> = Optional.ofNullable(number)

            fun string(): Optional<String> = Optional.ofNullable(string)

            fun isNumber(): Boolean = number != null

            fun isString(): Boolean = string != null

            fun asNumber(): Double = number.getOrThrow("number")

            fun asString(): String = string.getOrThrow("string")

            fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

            /**
             * Maps this instance's current variant to a value of type [T] using the given
             * [visitor].
             *
             * Note that this method is _not_ forwards compatible with new variants from the API,
             * unless [visitor] overrides [Visitor.unknown]. To handle variants not known to this
             * version of the SDK gracefully, consider overriding [Visitor.unknown]:
             * ```java
             * import com.langchain.smith.core.JsonValue;
             * import java.util.Optional;
             *
             * Optional<String> result = limitUsd.accept(new LimitUsd.Visitor<Optional<String>>() {
             *     @Override
             *     public Optional<String> visitNumber(Double number) {
             *         return Optional.of(number.toString());
             *     }
             *
             *     // ...
             *
             *     @Override
             *     public Optional<String> unknown(JsonValue json) {
             *         // Or inspect the `json`.
             *         return Optional.empty();
             *     }
             * });
             * ```
             *
             * @throws LangChainInvalidDataException if [Visitor.unknown] is not overridden in
             *   [visitor] and the current variant is unknown.
             */
            fun <T> accept(visitor: Visitor<T>): T =
                when {
                    number != null -> visitor.visitNumber(number)
                    string != null -> visitor.visitString(string)
                    else -> visitor.unknown(_json)
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): LimitUsd = apply {
                if (validated) {
                    return@apply
                }

                accept(
                    object : Visitor<Unit> {
                        override fun visitNumber(number: Double) {}

                        override fun visitString(string: String) {}
                    }
                )
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LangChainInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                accept(
                    object : Visitor<Int> {
                        override fun visitNumber(number: Double) = 1

                        override fun visitString(string: String) = 1

                        override fun unknown(json: JsonValue?) = 0
                    }
                )

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is LimitUsd && number == other.number && string == other.string
            }

            override fun hashCode(): Int = Objects.hash(number, string)

            override fun toString(): String =
                when {
                    number != null -> "LimitUsd{number=$number}"
                    string != null -> "LimitUsd{string=$string}"
                    _json != null -> "LimitUsd{_unknown=$_json}"
                    else -> throw IllegalStateException("Invalid LimitUsd")
                }

            companion object {

                @JvmStatic fun ofNumber(number: Double) = LimitUsd(number = number)

                @JvmStatic fun ofString(string: String) = LimitUsd(string = string)
            }

            /**
             * An interface that defines how to map each variant of [LimitUsd] to a value of type
             * [T].
             */
            interface Visitor<out T> {

                fun visitNumber(number: Double): T

                fun visitString(string: String): T

                /**
                 * Maps an unknown variant of [LimitUsd] to a value of type [T].
                 *
                 * An instance of [LimitUsd] can contain an unknown variant if it was deserialized
                 * from data that doesn't match any known variant. For example, if the SDK is on an
                 * older version than the API, then the API may respond with new variants that the
                 * SDK is unaware of.
                 *
                 * @throws LangChainInvalidDataException in the default implementation.
                 */
                fun unknown(json: JsonValue?): T {
                    throw LangChainInvalidDataException("Unknown LimitUsd: $json")
                }
            }

            internal class Deserializer : BaseDeserializer<LimitUsd>(LimitUsd::class) {

                override fun ObjectCodec.deserialize(node: JsonNode): LimitUsd {
                    val json = JsonValue.fromJsonNode(node)

                    val bestMatches =
                        sequenceOf(
                                tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                    LimitUsd(string = it, _json = json)
                                },
                                tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                    LimitUsd(number = it, _json = json)
                                },
                            )
                            .filterNotNull()
                            .allMaxBy { it.validity() }
                            .toList()
                    return when (bestMatches.size) {
                        // This can happen if what we're deserializing is completely incompatible
                        // with all the possible variants (e.g. deserializing from boolean).
                        0 -> LimitUsd(_json = json)
                        1 -> bestMatches.single()
                        // If there's more than one match with the highest validity, then use the
                        // first completely valid match, or simply the first match if none are
                        // completely valid.
                        else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                    }
                }
            }

            internal class Serializer : BaseSerializer<LimitUsd>(LimitUsd::class) {

                override fun serialize(
                    value: LimitUsd,
                    generator: JsonGenerator,
                    provider: SerializerProvider,
                ) {
                    when {
                        value.number != null -> generator.writeObject(value.number)
                        value.string != null -> generator.writeObject(value.string)
                        value._json != null -> generator.writeObject(value._json)
                        else -> throw IllegalStateException("Invalid LimitUsd")
                    }
                }
            }
        }

        class Window @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val WEEKLY = of("weekly")

                @JvmStatic fun of(value: String) = Window(JsonField.of(value))
            }

            /** An enum containing [Window]'s known values. */
            enum class Known {
                WEEKLY
            }

            /**
             * An enum containing [Window]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Window] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                WEEKLY,
                /**
                 * An enum member indicating that [Window] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    WEEKLY -> Value.WEEKLY
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LangChainInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    WEEKLY -> Known.WEEKLY
                    else -> throw LangChainInvalidDataException("Unknown Window: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    LangChainInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Window = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: LangChainInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Window && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SpendLimit &&
                limitUsd == other.limitUsd &&
                window == other.window &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(limitUsd, window, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SpendLimit{limitUsd=$limitUsd, window=$window, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EvaluatorCreateRuleParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "EvaluatorCreateRuleParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
