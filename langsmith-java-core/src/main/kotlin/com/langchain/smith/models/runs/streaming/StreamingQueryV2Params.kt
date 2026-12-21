// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.runs.streaming

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.Params
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import com.langchain.smith.models.runs.RunSelectField
import com.langchain.smith.models.runs.RunType
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * GET with body payload — no resources created. Returns the runs matching the query passed as the
 * request payload.
 *
 * Returns a paginated list of runs for the given projects within min/max start_time. Supports
 * filters, cursor pagination, and `selects` to select fields to return.
 *
 * Use `filter` to match each returned run, `trace_filter` to match its trace root, and
 * `tree_filter` to require a matching run anywhere in its trace. The supplied filters are combined
 * with AND.
 *
 * Use v2 filter syntax, such as `run_type:llm AND latency:>5`. For fields that support literal
 * equality, `field:value` matches exactly (for example, `name:agent`). Input and output values use
 * token matching: `input.text:hello` can match `hello world`. Use `>`, `>=`, `<`, or `<=` after the
 * colon for comparisons, and `AND`, `OR`, `NOT`, and parentheses to combine conditions. Quote
 * values containing spaces or colons, as in `name:"My agent"`. Use dotted paths for metadata, as in
 * `metadata.env:prod`.
 *
 * **Self-hosted LangSmith.** If your deployment uses the legacy query backend, use
 * [legacy function-style filters](https://docs.langchain.com/langsmith/trace-query-syntax#filter-query-language),
 * such as `eq(run_type, "llm")`. V2 filters return HTTP 501 on these deployments.
 *
 * `ai_search` cannot be combined with `sem_filter`. With full AI search enabled, `ai_search`
 * translates natural language into query filters and time bounds and cannot be combined with
 * explicit filter expressions. Otherwise, `ai_search` retains legacy semantic-only behavior. Use
 * `sem_filter` for semantic-only matching combined with structured filters. AI search requires
 * organization consent. When semantic matching is needed, `Accept: text/event-stream` is required;
 * requests without it return 406. AI search is unavailable on deployments that route queries to the
 * v1 backend and returns 501 there.
 *
 * Self-hosted deployments require LangSmith `v0.16` or later.
 */
class StreamingQueryV2Params
private constructor(
    private val accept: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun accept(): Optional<String> = Optional.ofNullable(accept)

    /**
     * `ai_search` translates natural language into structured filters, semantic criteria and time
     * bounds. Cannot be combined with sem_filter. With full AI search enabled, also cannot be
     * combined with explicit filter expressions; otherwise retains legacy semantic-only behavior.
     * Must contain nonempty text of at most 2000 UTF-8 bytes. Not supported on public dataset
     * queries.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun aiSearch(): Optional<String> = body.aiSearch()

    /**
     * `cursor` is the opaque string from a previous response's `next_cursor`. Treat it as opaque
     * and pass it back unmodified.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cursor(): Optional<String> = body.cursor()

    /**
     * `filter` narrows results to runs matching this LangSmith filter expression, evaluated against
     * each individual run. For example: run_type:llm AND latency:>5 or status:error. See
     * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filter(): Optional<String> = body.filter()

    /**
     * `has_error` filters to runs that errored (true) or completed without error (false).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun hasError(): Optional<Boolean> = body.hasError()

    /**
     * `ids` optionally limits the request to these run UUIDs.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ids(): Optional<List<String>> = body.ids()

    /**
     * `include_subtree_usage` enriches selected token and cost fields on root and intermediate runs
     * with subtree totals, and selected `first_token_time` with the earliest observed subtree
     * timestamp. Descendants contribute regardless of this request's filters or time bounds. Runs
     * without observed descendants retain their original values. Defaults to false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeSubtreeUsage(): Optional<Boolean> = body.includeSubtreeUsage()

    /**
     * `is_root` returns only root runs (true) or only non-root runs (false).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isRoot(): Optional<Boolean> = body.isRoot()

    /**
     * `max_feedback_modified_at` is the exclusive upper bound (RFC3339) on feedback `modified_at`,
     * applied to the feedback conditions in `filter`, `trace_filter`, or `tree_filter` (for example
     * feedback.correctness:*). Requires at least one feedback condition. Runs must still fall
     * within the `start_time` window.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxFeedbackModifiedAt(): Optional<OffsetDateTime> = body.maxFeedbackModifiedAt()

    /**
     * `max_start_time` is the exclusive upper bound for run `start_time` (RFC3339). Defaults to
     * now.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxStartTime(): Optional<OffsetDateTime> = body.maxStartTime()

    /**
     * `min_feedback_modified_at` is the inclusive lower bound (RFC3339) on feedback `modified_at`,
     * applied to the feedback conditions in `filter`, `trace_filter`, or `tree_filter` (for example
     * feedback.correctness:*). Requires at least one feedback condition. Runs must still fall
     * within the `start_time` window.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun minFeedbackModifiedAt(): Optional<OffsetDateTime> = body.minFeedbackModifiedAt()

    /**
     * `min_start_time` is the inclusive lower bound for run `start_time` (RFC3339). Defaults to 1
     * day ago. The window from `min_start_time` to `max_start_time` can span at most 401 days.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun minStartTime(): Optional<OffsetDateTime> = body.minStartTime()

    /**
     * `page_size` is the maximum number of runs to return in this response. Defaults to 100 when
     * omitted; must be between 1 and 1000 inclusive when set.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun pageSize(): Optional<Long> = body.pageSize()

    /**
     * `project_ids` lists tracing project UUIDs to query. Required unless `reference_dataset_id` is
     * set. Mutually exclusive with `reference_dataset_id` — set exactly one of them.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun projectIds(): Optional<List<String>> = body.projectIds()

    /**
     * `reference_dataset_id` resolves session IDs server-side from the dataset. Required unless
     * `project_ids` is set. Mutually exclusive with `project_ids` — set exactly one of them. When
     * provided and `min_start_time` is omitted, the server derives it from the earliest session
     * creation date.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun referenceDatasetId(): Optional<String> = body.referenceDatasetId()

    /**
     * `reference_examples` optionally limits to runs linked to these dataset example UUIDs.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun referenceExamples(): Optional<List<String>> = body.referenceExamples()

    /**
     * `run_type`, when set, restricts results to runs whose `run_type` equals this value.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun runType(): Optional<RunType> = body.runType()

    /**
     * `selects` lists which properties to include on each returned run. If omitted, only `id` is
     * returned. Properties not listed are omitted from each run object.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun selects(): Optional<List<RunSelectField>> = body.selects()

    /**
     * SemFilter evaluates a plain-language criterion against trajectory messages, AND-ed with
     * structured filters.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun semFilter(): Optional<String> = body.semFilter()

    /**
     * `trace_filter` narrows results to runs whose root trace matches this LangSmith filter
     * expression. Use this to filter by properties of the trace's root run — for example
     * status:success to include only traces that completed without error. See
     * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun traceFilter(): Optional<String> = body.traceFilter()

    /**
     * `trace_id` optionally limits results to runs belonging to this trace UUID.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun traceId(): Optional<String> = body.traceId()

    /**
     * `tree_filter` narrows results to runs that belong to a trace containing at least one run
     * matching this LangSmith filter expression anywhere in the run tree (not just the root). Use
     * this to find runs inside traces that involved a specific tool, tag, or model — for example
     * tags:production or name:my_tool. See
     * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun treeFilter(): Optional<String> = body.treeFilter()

    /**
     * Returns the raw JSON value of [aiSearch].
     *
     * Unlike [aiSearch], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _aiSearch(): JsonField<String> = body._aiSearch()

    /**
     * Returns the raw JSON value of [cursor].
     *
     * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cursor(): JsonField<String> = body._cursor()

    /**
     * Returns the raw JSON value of [filter].
     *
     * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _filter(): JsonField<String> = body._filter()

    /**
     * Returns the raw JSON value of [hasError].
     *
     * Unlike [hasError], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _hasError(): JsonField<Boolean> = body._hasError()

    /**
     * Returns the raw JSON value of [ids].
     *
     * Unlike [ids], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _ids(): JsonField<List<String>> = body._ids()

    /**
     * Returns the raw JSON value of [includeSubtreeUsage].
     *
     * Unlike [includeSubtreeUsage], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _includeSubtreeUsage(): JsonField<Boolean> = body._includeSubtreeUsage()

    /**
     * Returns the raw JSON value of [isRoot].
     *
     * Unlike [isRoot], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isRoot(): JsonField<Boolean> = body._isRoot()

    /**
     * Returns the raw JSON value of [maxFeedbackModifiedAt].
     *
     * Unlike [maxFeedbackModifiedAt], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _maxFeedbackModifiedAt(): JsonField<OffsetDateTime> = body._maxFeedbackModifiedAt()

    /**
     * Returns the raw JSON value of [maxStartTime].
     *
     * Unlike [maxStartTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _maxStartTime(): JsonField<OffsetDateTime> = body._maxStartTime()

    /**
     * Returns the raw JSON value of [minFeedbackModifiedAt].
     *
     * Unlike [minFeedbackModifiedAt], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _minFeedbackModifiedAt(): JsonField<OffsetDateTime> = body._minFeedbackModifiedAt()

    /**
     * Returns the raw JSON value of [minStartTime].
     *
     * Unlike [minStartTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _minStartTime(): JsonField<OffsetDateTime> = body._minStartTime()

    /**
     * Returns the raw JSON value of [pageSize].
     *
     * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _pageSize(): JsonField<Long> = body._pageSize()

    /**
     * Returns the raw JSON value of [projectIds].
     *
     * Unlike [projectIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _projectIds(): JsonField<List<String>> = body._projectIds()

    /**
     * Returns the raw JSON value of [referenceDatasetId].
     *
     * Unlike [referenceDatasetId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _referenceDatasetId(): JsonField<String> = body._referenceDatasetId()

    /**
     * Returns the raw JSON value of [referenceExamples].
     *
     * Unlike [referenceExamples], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _referenceExamples(): JsonField<List<String>> = body._referenceExamples()

    /**
     * Returns the raw JSON value of [runType].
     *
     * Unlike [runType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _runType(): JsonField<RunType> = body._runType()

    /**
     * Returns the raw JSON value of [selects].
     *
     * Unlike [selects], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _selects(): JsonField<List<RunSelectField>> = body._selects()

    /**
     * Returns the raw JSON value of [semFilter].
     *
     * Unlike [semFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _semFilter(): JsonField<String> = body._semFilter()

    /**
     * Returns the raw JSON value of [traceFilter].
     *
     * Unlike [traceFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _traceFilter(): JsonField<String> = body._traceFilter()

    /**
     * Returns the raw JSON value of [traceId].
     *
     * Unlike [traceId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _traceId(): JsonField<String> = body._traceId()

    /**
     * Returns the raw JSON value of [treeFilter].
     *
     * Unlike [treeFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _treeFilter(): JsonField<String> = body._treeFilter()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): StreamingQueryV2Params = builder().build()

        /** Returns a mutable builder for constructing an instance of [StreamingQueryV2Params]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [StreamingQueryV2Params]. */
    class Builder internal constructor() {

        private var accept: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(streamingQueryV2Params: StreamingQueryV2Params) = apply {
            accept = streamingQueryV2Params.accept
            body = streamingQueryV2Params.body.toBuilder()
            additionalHeaders = streamingQueryV2Params.additionalHeaders.toBuilder()
            additionalQueryParams = streamingQueryV2Params.additionalQueryParams.toBuilder()
        }

        fun accept(accept: String?) = apply { this.accept = accept }

        /** Alias for calling [Builder.accept] with `accept.orElse(null)`. */
        fun accept(accept: Optional<String>) = accept(accept.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [aiSearch]
         * - [cursor]
         * - [filter]
         * - [hasError]
         * - [ids]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * `ai_search` translates natural language into structured filters, semantic criteria and
         * time bounds. Cannot be combined with sem_filter. With full AI search enabled, also cannot
         * be combined with explicit filter expressions; otherwise retains legacy semantic-only
         * behavior. Must contain nonempty text of at most 2000 UTF-8 bytes. Not supported on public
         * dataset queries.
         */
        fun aiSearch(aiSearch: String) = apply { body.aiSearch(aiSearch) }

        /**
         * Sets [Builder.aiSearch] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiSearch] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun aiSearch(aiSearch: JsonField<String>) = apply { body.aiSearch(aiSearch) }

        /**
         * `cursor` is the opaque string from a previous response's `next_cursor`. Treat it as
         * opaque and pass it back unmodified.
         */
        fun cursor(cursor: String) = apply { body.cursor(cursor) }

        /**
         * Sets [Builder.cursor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cursor] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun cursor(cursor: JsonField<String>) = apply { body.cursor(cursor) }

        /**
         * `filter` narrows results to runs matching this LangSmith filter expression, evaluated
         * against each individual run. For example: run_type:llm AND latency:>5 or status:error.
         * See https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
         */
        fun filter(filter: String) = apply { body.filter(filter) }

        /**
         * Sets [Builder.filter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filter] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun filter(filter: JsonField<String>) = apply { body.filter(filter) }

        /** `has_error` filters to runs that errored (true) or completed without error (false). */
        fun hasError(hasError: Boolean) = apply { body.hasError(hasError) }

        /**
         * Sets [Builder.hasError] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasError] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun hasError(hasError: JsonField<Boolean>) = apply { body.hasError(hasError) }

        /** `ids` optionally limits the request to these run UUIDs. */
        fun ids(ids: List<String>) = apply { body.ids(ids) }

        /**
         * Sets [Builder.ids] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ids] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun ids(ids: JsonField<List<String>>) = apply { body.ids(ids) }

        /**
         * Adds a single [String] to [ids].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addId(id: String) = apply { body.addId(id) }

        /**
         * `include_subtree_usage` enriches selected token and cost fields on root and intermediate
         * runs with subtree totals, and selected `first_token_time` with the earliest observed
         * subtree timestamp. Descendants contribute regardless of this request's filters or time
         * bounds. Runs without observed descendants retain their original values. Defaults to
         * false.
         */
        fun includeSubtreeUsage(includeSubtreeUsage: Boolean) = apply {
            body.includeSubtreeUsage(includeSubtreeUsage)
        }

        /**
         * Sets [Builder.includeSubtreeUsage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeSubtreeUsage] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun includeSubtreeUsage(includeSubtreeUsage: JsonField<Boolean>) = apply {
            body.includeSubtreeUsage(includeSubtreeUsage)
        }

        /** `is_root` returns only root runs (true) or only non-root runs (false). */
        fun isRoot(isRoot: Boolean) = apply { body.isRoot(isRoot) }

        /**
         * Sets [Builder.isRoot] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isRoot] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun isRoot(isRoot: JsonField<Boolean>) = apply { body.isRoot(isRoot) }

        /**
         * `max_feedback_modified_at` is the exclusive upper bound (RFC3339) on feedback
         * `modified_at`, applied to the feedback conditions in `filter`, `trace_filter`, or
         * `tree_filter` (for example feedback.correctness:*). Requires at least one feedback
         * condition. Runs must still fall within the `start_time` window.
         */
        fun maxFeedbackModifiedAt(maxFeedbackModifiedAt: OffsetDateTime) = apply {
            body.maxFeedbackModifiedAt(maxFeedbackModifiedAt)
        }

        /**
         * Sets [Builder.maxFeedbackModifiedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxFeedbackModifiedAt] with a well-typed
         * [OffsetDateTime] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun maxFeedbackModifiedAt(maxFeedbackModifiedAt: JsonField<OffsetDateTime>) = apply {
            body.maxFeedbackModifiedAt(maxFeedbackModifiedAt)
        }

        /**
         * `max_start_time` is the exclusive upper bound for run `start_time` (RFC3339). Defaults to
         * now.
         */
        fun maxStartTime(maxStartTime: OffsetDateTime) = apply { body.maxStartTime(maxStartTime) }

        /**
         * Sets [Builder.maxStartTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxStartTime] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxStartTime(maxStartTime: JsonField<OffsetDateTime>) = apply {
            body.maxStartTime(maxStartTime)
        }

        /**
         * `min_feedback_modified_at` is the inclusive lower bound (RFC3339) on feedback
         * `modified_at`, applied to the feedback conditions in `filter`, `trace_filter`, or
         * `tree_filter` (for example feedback.correctness:*). Requires at least one feedback
         * condition. Runs must still fall within the `start_time` window.
         */
        fun minFeedbackModifiedAt(minFeedbackModifiedAt: OffsetDateTime) = apply {
            body.minFeedbackModifiedAt(minFeedbackModifiedAt)
        }

        /**
         * Sets [Builder.minFeedbackModifiedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minFeedbackModifiedAt] with a well-typed
         * [OffsetDateTime] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun minFeedbackModifiedAt(minFeedbackModifiedAt: JsonField<OffsetDateTime>) = apply {
            body.minFeedbackModifiedAt(minFeedbackModifiedAt)
        }

        /**
         * `min_start_time` is the inclusive lower bound for run `start_time` (RFC3339). Defaults to
         * 1 day ago. The window from `min_start_time` to `max_start_time` can span at most 401
         * days.
         */
        fun minStartTime(minStartTime: OffsetDateTime) = apply { body.minStartTime(minStartTime) }

        /**
         * Sets [Builder.minStartTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minStartTime] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun minStartTime(minStartTime: JsonField<OffsetDateTime>) = apply {
            body.minStartTime(minStartTime)
        }

        /**
         * `page_size` is the maximum number of runs to return in this response. Defaults to 100
         * when omitted; must be between 1 and 1000 inclusive when set.
         */
        fun pageSize(pageSize: Long) = apply { body.pageSize(pageSize) }

        /**
         * Sets [Builder.pageSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pageSize] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun pageSize(pageSize: JsonField<Long>) = apply { body.pageSize(pageSize) }

        /**
         * `project_ids` lists tracing project UUIDs to query. Required unless
         * `reference_dataset_id` is set. Mutually exclusive with `reference_dataset_id` — set
         * exactly one of them.
         */
        fun projectIds(projectIds: List<String>) = apply { body.projectIds(projectIds) }

        /**
         * Sets [Builder.projectIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun projectIds(projectIds: JsonField<List<String>>) = apply { body.projectIds(projectIds) }

        /**
         * Adds a single [String] to [projectIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProjectId(projectId: String) = apply { body.addProjectId(projectId) }

        /**
         * `reference_dataset_id` resolves session IDs server-side from the dataset. Required unless
         * `project_ids` is set. Mutually exclusive with `project_ids` — set exactly one of them.
         * When provided and `min_start_time` is omitted, the server derives it from the earliest
         * session creation date.
         */
        fun referenceDatasetId(referenceDatasetId: String) = apply {
            body.referenceDatasetId(referenceDatasetId)
        }

        /**
         * Sets [Builder.referenceDatasetId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.referenceDatasetId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun referenceDatasetId(referenceDatasetId: JsonField<String>) = apply {
            body.referenceDatasetId(referenceDatasetId)
        }

        /** `reference_examples` optionally limits to runs linked to these dataset example UUIDs. */
        fun referenceExamples(referenceExamples: List<String>) = apply {
            body.referenceExamples(referenceExamples)
        }

        /**
         * Sets [Builder.referenceExamples] to an arbitrary JSON value.
         *
         * You should usually call [Builder.referenceExamples] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun referenceExamples(referenceExamples: JsonField<List<String>>) = apply {
            body.referenceExamples(referenceExamples)
        }

        /**
         * Adds a single [String] to [referenceExamples].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addReferenceExample(referenceExample: String) = apply {
            body.addReferenceExample(referenceExample)
        }

        /** `run_type`, when set, restricts results to runs whose `run_type` equals this value. */
        fun runType(runType: RunType) = apply { body.runType(runType) }

        /**
         * Sets [Builder.runType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runType] with a well-typed [RunType] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun runType(runType: JsonField<RunType>) = apply { body.runType(runType) }

        /**
         * `selects` lists which properties to include on each returned run. If omitted, only `id`
         * is returned. Properties not listed are omitted from each run object.
         */
        fun selects(selects: List<RunSelectField>) = apply { body.selects(selects) }

        /**
         * Sets [Builder.selects] to an arbitrary JSON value.
         *
         * You should usually call [Builder.selects] with a well-typed `List<RunSelectField>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun selects(selects: JsonField<List<RunSelectField>>) = apply { body.selects(selects) }

        /**
         * Adds a single [RunSelectField] to [selects].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSelect(select: RunSelectField) = apply { body.addSelect(select) }

        /**
         * SemFilter evaluates a plain-language criterion against trajectory messages, AND-ed with
         * structured filters.
         */
        fun semFilter(semFilter: String) = apply { body.semFilter(semFilter) }

        /**
         * Sets [Builder.semFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.semFilter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun semFilter(semFilter: JsonField<String>) = apply { body.semFilter(semFilter) }

        /**
         * `trace_filter` narrows results to runs whose root trace matches this LangSmith filter
         * expression. Use this to filter by properties of the trace's root run — for example
         * status:success to include only traces that completed without error. See
         * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
         */
        fun traceFilter(traceFilter: String) = apply { body.traceFilter(traceFilter) }

        /**
         * Sets [Builder.traceFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.traceFilter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun traceFilter(traceFilter: JsonField<String>) = apply { body.traceFilter(traceFilter) }

        /** `trace_id` optionally limits results to runs belonging to this trace UUID. */
        fun traceId(traceId: String) = apply { body.traceId(traceId) }

        /**
         * Sets [Builder.traceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.traceId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun traceId(traceId: JsonField<String>) = apply { body.traceId(traceId) }

        /**
         * `tree_filter` narrows results to runs that belong to a trace containing at least one run
         * matching this LangSmith filter expression anywhere in the run tree (not just the root).
         * Use this to find runs inside traces that involved a specific tool, tag, or model — for
         * example tags:production or name:my_tool. See
         * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
         */
        fun treeFilter(treeFilter: String) = apply { body.treeFilter(treeFilter) }

        /**
         * Sets [Builder.treeFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.treeFilter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun treeFilter(treeFilter: JsonField<String>) = apply { body.treeFilter(treeFilter) }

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
         * Returns an immutable instance of [StreamingQueryV2Params].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): StreamingQueryV2Params =
            StreamingQueryV2Params(
                accept,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                accept?.let { put("Accept", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val aiSearch: JsonField<String>,
        private val cursor: JsonField<String>,
        private val filter: JsonField<String>,
        private val hasError: JsonField<Boolean>,
        private val ids: JsonField<List<String>>,
        private val includeSubtreeUsage: JsonField<Boolean>,
        private val isRoot: JsonField<Boolean>,
        private val maxFeedbackModifiedAt: JsonField<OffsetDateTime>,
        private val maxStartTime: JsonField<OffsetDateTime>,
        private val minFeedbackModifiedAt: JsonField<OffsetDateTime>,
        private val minStartTime: JsonField<OffsetDateTime>,
        private val pageSize: JsonField<Long>,
        private val projectIds: JsonField<List<String>>,
        private val referenceDatasetId: JsonField<String>,
        private val referenceExamples: JsonField<List<String>>,
        private val runType: JsonField<RunType>,
        private val selects: JsonField<List<RunSelectField>>,
        private val semFilter: JsonField<String>,
        private val traceFilter: JsonField<String>,
        private val traceId: JsonField<String>,
        private val treeFilter: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("ai_search")
            @ExcludeMissing
            aiSearch: JsonField<String> = JsonMissing.of(),
            @JsonProperty("cursor") @ExcludeMissing cursor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("filter") @ExcludeMissing filter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("has_error")
            @ExcludeMissing
            hasError: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("ids") @ExcludeMissing ids: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("include_subtree_usage")
            @ExcludeMissing
            includeSubtreeUsage: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_root") @ExcludeMissing isRoot: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("max_feedback_modified_at")
            @ExcludeMissing
            maxFeedbackModifiedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("max_start_time")
            @ExcludeMissing
            maxStartTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("min_feedback_modified_at")
            @ExcludeMissing
            minFeedbackModifiedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("min_start_time")
            @ExcludeMissing
            minStartTime: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("page_size") @ExcludeMissing pageSize: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("project_ids")
            @ExcludeMissing
            projectIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("reference_dataset_id")
            @ExcludeMissing
            referenceDatasetId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reference_examples")
            @ExcludeMissing
            referenceExamples: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("run_type")
            @ExcludeMissing
            runType: JsonField<RunType> = JsonMissing.of(),
            @JsonProperty("selects")
            @ExcludeMissing
            selects: JsonField<List<RunSelectField>> = JsonMissing.of(),
            @JsonProperty("sem_filter")
            @ExcludeMissing
            semFilter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("trace_filter")
            @ExcludeMissing
            traceFilter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("trace_id") @ExcludeMissing traceId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tree_filter")
            @ExcludeMissing
            treeFilter: JsonField<String> = JsonMissing.of(),
        ) : this(
            aiSearch,
            cursor,
            filter,
            hasError,
            ids,
            includeSubtreeUsage,
            isRoot,
            maxFeedbackModifiedAt,
            maxStartTime,
            minFeedbackModifiedAt,
            minStartTime,
            pageSize,
            projectIds,
            referenceDatasetId,
            referenceExamples,
            runType,
            selects,
            semFilter,
            traceFilter,
            traceId,
            treeFilter,
            mutableMapOf(),
        )

        /**
         * `ai_search` translates natural language into structured filters, semantic criteria and
         * time bounds. Cannot be combined with sem_filter. With full AI search enabled, also cannot
         * be combined with explicit filter expressions; otherwise retains legacy semantic-only
         * behavior. Must contain nonempty text of at most 2000 UTF-8 bytes. Not supported on public
         * dataset queries.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun aiSearch(): Optional<String> = aiSearch.getOptional("ai_search")

        /**
         * `cursor` is the opaque string from a previous response's `next_cursor`. Treat it as
         * opaque and pass it back unmodified.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun cursor(): Optional<String> = cursor.getOptional("cursor")

        /**
         * `filter` narrows results to runs matching this LangSmith filter expression, evaluated
         * against each individual run. For example: run_type:llm AND latency:>5 or status:error.
         * See https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun filter(): Optional<String> = filter.getOptional("filter")

        /**
         * `has_error` filters to runs that errored (true) or completed without error (false).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun hasError(): Optional<Boolean> = hasError.getOptional("has_error")

        /**
         * `ids` optionally limits the request to these run UUIDs.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun ids(): Optional<List<String>> = ids.getOptional("ids")

        /**
         * `include_subtree_usage` enriches selected token and cost fields on root and intermediate
         * runs with subtree totals, and selected `first_token_time` with the earliest observed
         * subtree timestamp. Descendants contribute regardless of this request's filters or time
         * bounds. Runs without observed descendants retain their original values. Defaults to
         * false.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeSubtreeUsage(): Optional<Boolean> =
            includeSubtreeUsage.getOptional("include_subtree_usage")

        /**
         * `is_root` returns only root runs (true) or only non-root runs (false).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isRoot(): Optional<Boolean> = isRoot.getOptional("is_root")

        /**
         * `max_feedback_modified_at` is the exclusive upper bound (RFC3339) on feedback
         * `modified_at`, applied to the feedback conditions in `filter`, `trace_filter`, or
         * `tree_filter` (for example feedback.correctness:*). Requires at least one feedback
         * condition. Runs must still fall within the `start_time` window.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun maxFeedbackModifiedAt(): Optional<OffsetDateTime> =
            maxFeedbackModifiedAt.getOptional("max_feedback_modified_at")

        /**
         * `max_start_time` is the exclusive upper bound for run `start_time` (RFC3339). Defaults to
         * now.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun maxStartTime(): Optional<OffsetDateTime> = maxStartTime.getOptional("max_start_time")

        /**
         * `min_feedback_modified_at` is the inclusive lower bound (RFC3339) on feedback
         * `modified_at`, applied to the feedback conditions in `filter`, `trace_filter`, or
         * `tree_filter` (for example feedback.correctness:*). Requires at least one feedback
         * condition. Runs must still fall within the `start_time` window.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun minFeedbackModifiedAt(): Optional<OffsetDateTime> =
            minFeedbackModifiedAt.getOptional("min_feedback_modified_at")

        /**
         * `min_start_time` is the inclusive lower bound for run `start_time` (RFC3339). Defaults to
         * 1 day ago. The window from `min_start_time` to `max_start_time` can span at most 401
         * days.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun minStartTime(): Optional<OffsetDateTime> = minStartTime.getOptional("min_start_time")

        /**
         * `page_size` is the maximum number of runs to return in this response. Defaults to 100
         * when omitted; must be between 1 and 1000 inclusive when set.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun pageSize(): Optional<Long> = pageSize.getOptional("page_size")

        /**
         * `project_ids` lists tracing project UUIDs to query. Required unless
         * `reference_dataset_id` is set. Mutually exclusive with `reference_dataset_id` — set
         * exactly one of them.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun projectIds(): Optional<List<String>> = projectIds.getOptional("project_ids")

        /**
         * `reference_dataset_id` resolves session IDs server-side from the dataset. Required unless
         * `project_ids` is set. Mutually exclusive with `project_ids` — set exactly one of them.
         * When provided and `min_start_time` is omitted, the server derives it from the earliest
         * session creation date.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun referenceDatasetId(): Optional<String> =
            referenceDatasetId.getOptional("reference_dataset_id")

        /**
         * `reference_examples` optionally limits to runs linked to these dataset example UUIDs.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun referenceExamples(): Optional<List<String>> =
            referenceExamples.getOptional("reference_examples")

        /**
         * `run_type`, when set, restricts results to runs whose `run_type` equals this value.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun runType(): Optional<RunType> = runType.getOptional("run_type")

        /**
         * `selects` lists which properties to include on each returned run. If omitted, only `id`
         * is returned. Properties not listed are omitted from each run object.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun selects(): Optional<List<RunSelectField>> = selects.getOptional("selects")

        /**
         * SemFilter evaluates a plain-language criterion against trajectory messages, AND-ed with
         * structured filters.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun semFilter(): Optional<String> = semFilter.getOptional("sem_filter")

        /**
         * `trace_filter` narrows results to runs whose root trace matches this LangSmith filter
         * expression. Use this to filter by properties of the trace's root run — for example
         * status:success to include only traces that completed without error. See
         * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceFilter(): Optional<String> = traceFilter.getOptional("trace_filter")

        /**
         * `trace_id` optionally limits results to runs belonging to this trace UUID.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceId(): Optional<String> = traceId.getOptional("trace_id")

        /**
         * `tree_filter` narrows results to runs that belong to a trace containing at least one run
         * matching this LangSmith filter expression anywhere in the run tree (not just the root).
         * Use this to find runs inside traces that involved a specific tool, tag, or model — for
         * example tags:production or name:my_tool. See
         * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun treeFilter(): Optional<String> = treeFilter.getOptional("tree_filter")

        /**
         * Returns the raw JSON value of [aiSearch].
         *
         * Unlike [aiSearch], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ai_search") @ExcludeMissing fun _aiSearch(): JsonField<String> = aiSearch

        /**
         * Returns the raw JSON value of [cursor].
         *
         * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cursor") @ExcludeMissing fun _cursor(): JsonField<String> = cursor

        /**
         * Returns the raw JSON value of [filter].
         *
         * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filter") @ExcludeMissing fun _filter(): JsonField<String> = filter

        /**
         * Returns the raw JSON value of [hasError].
         *
         * Unlike [hasError], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("has_error") @ExcludeMissing fun _hasError(): JsonField<Boolean> = hasError

        /**
         * Returns the raw JSON value of [ids].
         *
         * Unlike [ids], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ids") @ExcludeMissing fun _ids(): JsonField<List<String>> = ids

        /**
         * Returns the raw JSON value of [includeSubtreeUsage].
         *
         * Unlike [includeSubtreeUsage], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("include_subtree_usage")
        @ExcludeMissing
        fun _includeSubtreeUsage(): JsonField<Boolean> = includeSubtreeUsage

        /**
         * Returns the raw JSON value of [isRoot].
         *
         * Unlike [isRoot], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_root") @ExcludeMissing fun _isRoot(): JsonField<Boolean> = isRoot

        /**
         * Returns the raw JSON value of [maxFeedbackModifiedAt].
         *
         * Unlike [maxFeedbackModifiedAt], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("max_feedback_modified_at")
        @ExcludeMissing
        fun _maxFeedbackModifiedAt(): JsonField<OffsetDateTime> = maxFeedbackModifiedAt

        /**
         * Returns the raw JSON value of [maxStartTime].
         *
         * Unlike [maxStartTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("max_start_time")
        @ExcludeMissing
        fun _maxStartTime(): JsonField<OffsetDateTime> = maxStartTime

        /**
         * Returns the raw JSON value of [minFeedbackModifiedAt].
         *
         * Unlike [minFeedbackModifiedAt], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("min_feedback_modified_at")
        @ExcludeMissing
        fun _minFeedbackModifiedAt(): JsonField<OffsetDateTime> = minFeedbackModifiedAt

        /**
         * Returns the raw JSON value of [minStartTime].
         *
         * Unlike [minStartTime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("min_start_time")
        @ExcludeMissing
        fun _minStartTime(): JsonField<OffsetDateTime> = minStartTime

        /**
         * Returns the raw JSON value of [pageSize].
         *
         * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("page_size") @ExcludeMissing fun _pageSize(): JsonField<Long> = pageSize

        /**
         * Returns the raw JSON value of [projectIds].
         *
         * Unlike [projectIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_ids")
        @ExcludeMissing
        fun _projectIds(): JsonField<List<String>> = projectIds

        /**
         * Returns the raw JSON value of [referenceDatasetId].
         *
         * Unlike [referenceDatasetId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("reference_dataset_id")
        @ExcludeMissing
        fun _referenceDatasetId(): JsonField<String> = referenceDatasetId

        /**
         * Returns the raw JSON value of [referenceExamples].
         *
         * Unlike [referenceExamples], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("reference_examples")
        @ExcludeMissing
        fun _referenceExamples(): JsonField<List<String>> = referenceExamples

        /**
         * Returns the raw JSON value of [runType].
         *
         * Unlike [runType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("run_type") @ExcludeMissing fun _runType(): JsonField<RunType> = runType

        /**
         * Returns the raw JSON value of [selects].
         *
         * Unlike [selects], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("selects")
        @ExcludeMissing
        fun _selects(): JsonField<List<RunSelectField>> = selects

        /**
         * Returns the raw JSON value of [semFilter].
         *
         * Unlike [semFilter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sem_filter") @ExcludeMissing fun _semFilter(): JsonField<String> = semFilter

        /**
         * Returns the raw JSON value of [traceFilter].
         *
         * Unlike [traceFilter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("trace_filter")
        @ExcludeMissing
        fun _traceFilter(): JsonField<String> = traceFilter

        /**
         * Returns the raw JSON value of [traceId].
         *
         * Unlike [traceId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("trace_id") @ExcludeMissing fun _traceId(): JsonField<String> = traceId

        /**
         * Returns the raw JSON value of [treeFilter].
         *
         * Unlike [treeFilter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tree_filter")
        @ExcludeMissing
        fun _treeFilter(): JsonField<String> = treeFilter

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var aiSearch: JsonField<String> = JsonMissing.of()
            private var cursor: JsonField<String> = JsonMissing.of()
            private var filter: JsonField<String> = JsonMissing.of()
            private var hasError: JsonField<Boolean> = JsonMissing.of()
            private var ids: JsonField<MutableList<String>>? = null
            private var includeSubtreeUsage: JsonField<Boolean> = JsonMissing.of()
            private var isRoot: JsonField<Boolean> = JsonMissing.of()
            private var maxFeedbackModifiedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var maxStartTime: JsonField<OffsetDateTime> = JsonMissing.of()
            private var minFeedbackModifiedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var minStartTime: JsonField<OffsetDateTime> = JsonMissing.of()
            private var pageSize: JsonField<Long> = JsonMissing.of()
            private var projectIds: JsonField<MutableList<String>>? = null
            private var referenceDatasetId: JsonField<String> = JsonMissing.of()
            private var referenceExamples: JsonField<MutableList<String>>? = null
            private var runType: JsonField<RunType> = JsonMissing.of()
            private var selects: JsonField<MutableList<RunSelectField>>? = null
            private var semFilter: JsonField<String> = JsonMissing.of()
            private var traceFilter: JsonField<String> = JsonMissing.of()
            private var traceId: JsonField<String> = JsonMissing.of()
            private var treeFilter: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                aiSearch = body.aiSearch
                cursor = body.cursor
                filter = body.filter
                hasError = body.hasError
                ids = body.ids.map { it.toMutableList() }
                includeSubtreeUsage = body.includeSubtreeUsage
                isRoot = body.isRoot
                maxFeedbackModifiedAt = body.maxFeedbackModifiedAt
                maxStartTime = body.maxStartTime
                minFeedbackModifiedAt = body.minFeedbackModifiedAt
                minStartTime = body.minStartTime
                pageSize = body.pageSize
                projectIds = body.projectIds.map { it.toMutableList() }
                referenceDatasetId = body.referenceDatasetId
                referenceExamples = body.referenceExamples.map { it.toMutableList() }
                runType = body.runType
                selects = body.selects.map { it.toMutableList() }
                semFilter = body.semFilter
                traceFilter = body.traceFilter
                traceId = body.traceId
                treeFilter = body.treeFilter
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * `ai_search` translates natural language into structured filters, semantic criteria
             * and time bounds. Cannot be combined with sem_filter. With full AI search enabled,
             * also cannot be combined with explicit filter expressions; otherwise retains legacy
             * semantic-only behavior. Must contain nonempty text of at most 2000 UTF-8 bytes. Not
             * supported on public dataset queries.
             */
            fun aiSearch(aiSearch: String) = aiSearch(JsonField.of(aiSearch))

            /**
             * Sets [Builder.aiSearch] to an arbitrary JSON value.
             *
             * You should usually call [Builder.aiSearch] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun aiSearch(aiSearch: JsonField<String>) = apply { this.aiSearch = aiSearch }

            /**
             * `cursor` is the opaque string from a previous response's `next_cursor`. Treat it as
             * opaque and pass it back unmodified.
             */
            fun cursor(cursor: String) = cursor(JsonField.of(cursor))

            /**
             * Sets [Builder.cursor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cursor] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cursor(cursor: JsonField<String>) = apply { this.cursor = cursor }

            /**
             * `filter` narrows results to runs matching this LangSmith filter expression, evaluated
             * against each individual run. For example: run_type:llm AND latency:>5 or
             * status:error. See https://docs.langchain.com/langsmith/filter-traces#query-syntax for
             * syntax.
             */
            fun filter(filter: String) = filter(JsonField.of(filter))

            /**
             * Sets [Builder.filter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.filter] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun filter(filter: JsonField<String>) = apply { this.filter = filter }

            /**
             * `has_error` filters to runs that errored (true) or completed without error (false).
             */
            fun hasError(hasError: Boolean) = hasError(JsonField.of(hasError))

            /**
             * Sets [Builder.hasError] to an arbitrary JSON value.
             *
             * You should usually call [Builder.hasError] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun hasError(hasError: JsonField<Boolean>) = apply { this.hasError = hasError }

            /** `ids` optionally limits the request to these run UUIDs. */
            fun ids(ids: List<String>) = ids(JsonField.of(ids))

            /**
             * Sets [Builder.ids] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ids] with a well-typed `List<String>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ids(ids: JsonField<List<String>>) = apply {
                this.ids = ids.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [ids].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addId(id: String) = apply {
                ids = (ids ?: JsonField.of(mutableListOf())).also { checkKnown("ids", it).add(id) }
            }

            /**
             * `include_subtree_usage` enriches selected token and cost fields on root and
             * intermediate runs with subtree totals, and selected `first_token_time` with the
             * earliest observed subtree timestamp. Descendants contribute regardless of this
             * request's filters or time bounds. Runs without observed descendants retain their
             * original values. Defaults to false.
             */
            fun includeSubtreeUsage(includeSubtreeUsage: Boolean) =
                includeSubtreeUsage(JsonField.of(includeSubtreeUsage))

            /**
             * Sets [Builder.includeSubtreeUsage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeSubtreeUsage] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun includeSubtreeUsage(includeSubtreeUsage: JsonField<Boolean>) = apply {
                this.includeSubtreeUsage = includeSubtreeUsage
            }

            /** `is_root` returns only root runs (true) or only non-root runs (false). */
            fun isRoot(isRoot: Boolean) = isRoot(JsonField.of(isRoot))

            /**
             * Sets [Builder.isRoot] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isRoot] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isRoot(isRoot: JsonField<Boolean>) = apply { this.isRoot = isRoot }

            /**
             * `max_feedback_modified_at` is the exclusive upper bound (RFC3339) on feedback
             * `modified_at`, applied to the feedback conditions in `filter`, `trace_filter`, or
             * `tree_filter` (for example feedback.correctness:*). Requires at least one feedback
             * condition. Runs must still fall within the `start_time` window.
             */
            fun maxFeedbackModifiedAt(maxFeedbackModifiedAt: OffsetDateTime) =
                maxFeedbackModifiedAt(JsonField.of(maxFeedbackModifiedAt))

            /**
             * Sets [Builder.maxFeedbackModifiedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxFeedbackModifiedAt] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun maxFeedbackModifiedAt(maxFeedbackModifiedAt: JsonField<OffsetDateTime>) = apply {
                this.maxFeedbackModifiedAt = maxFeedbackModifiedAt
            }

            /**
             * `max_start_time` is the exclusive upper bound for run `start_time` (RFC3339).
             * Defaults to now.
             */
            fun maxStartTime(maxStartTime: OffsetDateTime) =
                maxStartTime(JsonField.of(maxStartTime))

            /**
             * Sets [Builder.maxStartTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxStartTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun maxStartTime(maxStartTime: JsonField<OffsetDateTime>) = apply {
                this.maxStartTime = maxStartTime
            }

            /**
             * `min_feedback_modified_at` is the inclusive lower bound (RFC3339) on feedback
             * `modified_at`, applied to the feedback conditions in `filter`, `trace_filter`, or
             * `tree_filter` (for example feedback.correctness:*). Requires at least one feedback
             * condition. Runs must still fall within the `start_time` window.
             */
            fun minFeedbackModifiedAt(minFeedbackModifiedAt: OffsetDateTime) =
                minFeedbackModifiedAt(JsonField.of(minFeedbackModifiedAt))

            /**
             * Sets [Builder.minFeedbackModifiedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.minFeedbackModifiedAt] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun minFeedbackModifiedAt(minFeedbackModifiedAt: JsonField<OffsetDateTime>) = apply {
                this.minFeedbackModifiedAt = minFeedbackModifiedAt
            }

            /**
             * `min_start_time` is the inclusive lower bound for run `start_time` (RFC3339).
             * Defaults to 1 day ago. The window from `min_start_time` to `max_start_time` can span
             * at most 401 days.
             */
            fun minStartTime(minStartTime: OffsetDateTime) =
                minStartTime(JsonField.of(minStartTime))

            /**
             * Sets [Builder.minStartTime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.minStartTime] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun minStartTime(minStartTime: JsonField<OffsetDateTime>) = apply {
                this.minStartTime = minStartTime
            }

            /**
             * `page_size` is the maximum number of runs to return in this response. Defaults to 100
             * when omitted; must be between 1 and 1000 inclusive when set.
             */
            fun pageSize(pageSize: Long) = pageSize(JsonField.of(pageSize))

            /**
             * Sets [Builder.pageSize] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pageSize] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pageSize(pageSize: JsonField<Long>) = apply { this.pageSize = pageSize }

            /**
             * `project_ids` lists tracing project UUIDs to query. Required unless
             * `reference_dataset_id` is set. Mutually exclusive with `reference_dataset_id` — set
             * exactly one of them.
             */
            fun projectIds(projectIds: List<String>) = projectIds(JsonField.of(projectIds))

            /**
             * Sets [Builder.projectIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectIds(projectIds: JsonField<List<String>>) = apply {
                this.projectIds = projectIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [projectIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProjectId(projectId: String) = apply {
                projectIds =
                    (projectIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("projectIds", it).add(projectId)
                    }
            }

            /**
             * `reference_dataset_id` resolves session IDs server-side from the dataset. Required
             * unless `project_ids` is set. Mutually exclusive with `project_ids` — set exactly one
             * of them. When provided and `min_start_time` is omitted, the server derives it from
             * the earliest session creation date.
             */
            fun referenceDatasetId(referenceDatasetId: String) =
                referenceDatasetId(JsonField.of(referenceDatasetId))

            /**
             * Sets [Builder.referenceDatasetId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.referenceDatasetId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun referenceDatasetId(referenceDatasetId: JsonField<String>) = apply {
                this.referenceDatasetId = referenceDatasetId
            }

            /**
             * `reference_examples` optionally limits to runs linked to these dataset example UUIDs.
             */
            fun referenceExamples(referenceExamples: List<String>) =
                referenceExamples(JsonField.of(referenceExamples))

            /**
             * Sets [Builder.referenceExamples] to an arbitrary JSON value.
             *
             * You should usually call [Builder.referenceExamples] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun referenceExamples(referenceExamples: JsonField<List<String>>) = apply {
                this.referenceExamples = referenceExamples.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [referenceExamples].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addReferenceExample(referenceExample: String) = apply {
                referenceExamples =
                    (referenceExamples ?: JsonField.of(mutableListOf())).also {
                        checkKnown("referenceExamples", it).add(referenceExample)
                    }
            }

            /**
             * `run_type`, when set, restricts results to runs whose `run_type` equals this value.
             */
            fun runType(runType: RunType) = runType(JsonField.of(runType))

            /**
             * Sets [Builder.runType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.runType] with a well-typed [RunType] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun runType(runType: JsonField<RunType>) = apply { this.runType = runType }

            /**
             * `selects` lists which properties to include on each returned run. If omitted, only
             * `id` is returned. Properties not listed are omitted from each run object.
             */
            fun selects(selects: List<RunSelectField>) = selects(JsonField.of(selects))

            /**
             * Sets [Builder.selects] to an arbitrary JSON value.
             *
             * You should usually call [Builder.selects] with a well-typed `List<RunSelectField>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun selects(selects: JsonField<List<RunSelectField>>) = apply {
                this.selects = selects.map { it.toMutableList() }
            }

            /**
             * Adds a single [RunSelectField] to [selects].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSelect(select: RunSelectField) = apply {
                selects =
                    (selects ?: JsonField.of(mutableListOf())).also {
                        checkKnown("selects", it).add(select)
                    }
            }

            /**
             * SemFilter evaluates a plain-language criterion against trajectory messages, AND-ed
             * with structured filters.
             */
            fun semFilter(semFilter: String) = semFilter(JsonField.of(semFilter))

            /**
             * Sets [Builder.semFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.semFilter] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun semFilter(semFilter: JsonField<String>) = apply { this.semFilter = semFilter }

            /**
             * `trace_filter` narrows results to runs whose root trace matches this LangSmith filter
             * expression. Use this to filter by properties of the trace's root run — for example
             * status:success to include only traces that completed without error. See
             * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
             */
            fun traceFilter(traceFilter: String) = traceFilter(JsonField.of(traceFilter))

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

            /** `trace_id` optionally limits results to runs belonging to this trace UUID. */
            fun traceId(traceId: String) = traceId(JsonField.of(traceId))

            /**
             * Sets [Builder.traceId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun traceId(traceId: JsonField<String>) = apply { this.traceId = traceId }

            /**
             * `tree_filter` narrows results to runs that belong to a trace containing at least one
             * run matching this LangSmith filter expression anywhere in the run tree (not just the
             * root). Use this to find runs inside traces that involved a specific tool, tag, or
             * model — for example tags:production or name:my_tool. See
             * https://docs.langchain.com/langsmith/filter-traces#query-syntax for syntax.
             */
            fun treeFilter(treeFilter: String) = treeFilter(JsonField.of(treeFilter))

            /**
             * Sets [Builder.treeFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.treeFilter] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun treeFilter(treeFilter: JsonField<String>) = apply { this.treeFilter = treeFilter }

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
             */
            fun build(): Body =
                Body(
                    aiSearch,
                    cursor,
                    filter,
                    hasError,
                    (ids ?: JsonMissing.of()).map { it.toImmutable() },
                    includeSubtreeUsage,
                    isRoot,
                    maxFeedbackModifiedAt,
                    maxStartTime,
                    minFeedbackModifiedAt,
                    minStartTime,
                    pageSize,
                    (projectIds ?: JsonMissing.of()).map { it.toImmutable() },
                    referenceDatasetId,
                    (referenceExamples ?: JsonMissing.of()).map { it.toImmutable() },
                    runType,
                    (selects ?: JsonMissing.of()).map { it.toImmutable() },
                    semFilter,
                    traceFilter,
                    traceId,
                    treeFilter,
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

            aiSearch()
            cursor()
            filter()
            hasError()
            ids()
            includeSubtreeUsage()
            isRoot()
            maxFeedbackModifiedAt()
            maxStartTime()
            minFeedbackModifiedAt()
            minStartTime()
            pageSize()
            projectIds()
            referenceDatasetId()
            referenceExamples()
            runType().ifPresent { it.validate() }
            selects().ifPresent { it.forEach { it.validate() } }
            semFilter()
            traceFilter()
            traceId()
            treeFilter()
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
            (if (aiSearch.asKnown().isPresent) 1 else 0) +
                (if (cursor.asKnown().isPresent) 1 else 0) +
                (if (filter.asKnown().isPresent) 1 else 0) +
                (if (hasError.asKnown().isPresent) 1 else 0) +
                (ids.asKnown().getOrNull()?.size ?: 0) +
                (if (includeSubtreeUsage.asKnown().isPresent) 1 else 0) +
                (if (isRoot.asKnown().isPresent) 1 else 0) +
                (if (maxFeedbackModifiedAt.asKnown().isPresent) 1 else 0) +
                (if (maxStartTime.asKnown().isPresent) 1 else 0) +
                (if (minFeedbackModifiedAt.asKnown().isPresent) 1 else 0) +
                (if (minStartTime.asKnown().isPresent) 1 else 0) +
                (if (pageSize.asKnown().isPresent) 1 else 0) +
                (projectIds.asKnown().getOrNull()?.size ?: 0) +
                (if (referenceDatasetId.asKnown().isPresent) 1 else 0) +
                (referenceExamples.asKnown().getOrNull()?.size ?: 0) +
                (runType.asKnown().getOrNull()?.validity() ?: 0) +
                (selects.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (semFilter.asKnown().isPresent) 1 else 0) +
                (if (traceFilter.asKnown().isPresent) 1 else 0) +
                (if (traceId.asKnown().isPresent) 1 else 0) +
                (if (treeFilter.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                aiSearch == other.aiSearch &&
                cursor == other.cursor &&
                filter == other.filter &&
                hasError == other.hasError &&
                ids == other.ids &&
                includeSubtreeUsage == other.includeSubtreeUsage &&
                isRoot == other.isRoot &&
                maxFeedbackModifiedAt == other.maxFeedbackModifiedAt &&
                maxStartTime == other.maxStartTime &&
                minFeedbackModifiedAt == other.minFeedbackModifiedAt &&
                minStartTime == other.minStartTime &&
                pageSize == other.pageSize &&
                projectIds == other.projectIds &&
                referenceDatasetId == other.referenceDatasetId &&
                referenceExamples == other.referenceExamples &&
                runType == other.runType &&
                selects == other.selects &&
                semFilter == other.semFilter &&
                traceFilter == other.traceFilter &&
                traceId == other.traceId &&
                treeFilter == other.treeFilter &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                aiSearch,
                cursor,
                filter,
                hasError,
                ids,
                includeSubtreeUsage,
                isRoot,
                maxFeedbackModifiedAt,
                maxStartTime,
                minFeedbackModifiedAt,
                minStartTime,
                pageSize,
                projectIds,
                referenceDatasetId,
                referenceExamples,
                runType,
                selects,
                semFilter,
                traceFilter,
                traceId,
                treeFilter,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{aiSearch=$aiSearch, cursor=$cursor, filter=$filter, hasError=$hasError, ids=$ids, includeSubtreeUsage=$includeSubtreeUsage, isRoot=$isRoot, maxFeedbackModifiedAt=$maxFeedbackModifiedAt, maxStartTime=$maxStartTime, minFeedbackModifiedAt=$minFeedbackModifiedAt, minStartTime=$minStartTime, pageSize=$pageSize, projectIds=$projectIds, referenceDatasetId=$referenceDatasetId, referenceExamples=$referenceExamples, runType=$runType, selects=$selects, semFilter=$semFilter, traceFilter=$traceFilter, traceId=$traceId, treeFilter=$treeFilter, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is StreamingQueryV2Params &&
            accept == other.accept &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(accept, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "StreamingQueryV2Params{accept=$accept, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
