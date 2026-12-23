// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.datasets.experimentruns

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.Enum
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.Params
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import com.langchain.smith.models.runs.RunSelectField
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Returns a paginated page of dataset examples with runs from the requested experiments. Response
 * uses the canonical `{items, next_cursor}` envelope.
 *
 * `example_filter` restricts the page to examples whose reference outputs match all of its
 * conditions, matched like a run's output key filter, for example `{"outputs":
 * [{"key": {"operator": "eq", "value": "shouldDelegate"}, "value": {"operator": "contains", "value": "true"}}]}`.
 * It uses only the first 1000 matching examples, by example ID. It returns 400 when the dataset is
 * too large to filter, and 503 when the filter takes too long to evaluate.
 *
 * Self-hosted deployments require LangSmith `v0.16` or later.
 */
class ExperimentRunQueryParams
private constructor(
    private val datasetId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun datasetId(): Optional<String> = Optional.ofNullable(datasetId)

    /**
     * `comparative_experiment_id` scopes pairwise-annotation feedback (optional).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun comparativeExperimentId(): Optional<String> = body.comparativeExperimentId()

    /**
     * `cursor` is the opaque string from a previous response's `next_cursor`. Absent for the first
     * page.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cursor(): Optional<String> = body.cursor()

    /**
     * `example_filter` restricts the page to dataset examples whose reference outputs match all of
     * its conditions, evaluated at the experiments' dataset version (optional). Examples without
     * runs in the requested experiments are left out. Combined with `example_ids`, only examples in
     * both are returned. Only the first 1000 matching examples, by example ID, are used.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun exampleFilter(): Optional<ExampleFilter> = body.exampleFilter()

    /**
     * `example_ids` optionally restricts the page to these dataset example UUIDs (max 1000).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun exampleIds(): Optional<List<String>> = body.exampleIds()

    /**
     * `experiment_ids` lists the experiment (tracing session) UUIDs to query. Required, non-empty.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun experimentIds(): Optional<List<String>> = body.experimentIds()

    /**
     * `filters` maps a project (session) UUID string to a list of filter expressions (optional).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filters(): Optional<Filters> = body.filters()

    /**
     * `page_size` is the maximum number of examples to return. Defaults to 20, max 100.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun pageSize(): Optional<Long> = body.pageSize()

    /**
     * `selects` lists which run properties to include. Omitted => only `id`. Tokens mirror
     * /v2/runs/query.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun selects(): Optional<List<RunSelectField>> = body.selects()

    /**
     * `sort` controls feedback-score sorting (single project only).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sort(): Optional<Sort> = body.sort()

    /**
     * Returns the raw JSON value of [comparativeExperimentId].
     *
     * Unlike [comparativeExperimentId], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _comparativeExperimentId(): JsonField<String> = body._comparativeExperimentId()

    /**
     * Returns the raw JSON value of [cursor].
     *
     * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cursor(): JsonField<String> = body._cursor()

    /**
     * Returns the raw JSON value of [exampleFilter].
     *
     * Unlike [exampleFilter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _exampleFilter(): JsonField<ExampleFilter> = body._exampleFilter()

    /**
     * Returns the raw JSON value of [exampleIds].
     *
     * Unlike [exampleIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _exampleIds(): JsonField<List<String>> = body._exampleIds()

    /**
     * Returns the raw JSON value of [experimentIds].
     *
     * Unlike [experimentIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _experimentIds(): JsonField<List<String>> = body._experimentIds()

    /**
     * Returns the raw JSON value of [filters].
     *
     * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _filters(): JsonField<Filters> = body._filters()

    /**
     * Returns the raw JSON value of [pageSize].
     *
     * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _pageSize(): JsonField<Long> = body._pageSize()

    /**
     * Returns the raw JSON value of [selects].
     *
     * Unlike [selects], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _selects(): JsonField<List<RunSelectField>> = body._selects()

    /**
     * Returns the raw JSON value of [sort].
     *
     * Unlike [sort], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sort(): JsonField<Sort> = body._sort()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ExperimentRunQueryParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ExperimentRunQueryParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ExperimentRunQueryParams]. */
    class Builder internal constructor() {

        private var datasetId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(experimentRunQueryParams: ExperimentRunQueryParams) = apply {
            datasetId = experimentRunQueryParams.datasetId
            body = experimentRunQueryParams.body.toBuilder()
            additionalHeaders = experimentRunQueryParams.additionalHeaders.toBuilder()
            additionalQueryParams = experimentRunQueryParams.additionalQueryParams.toBuilder()
        }

        fun datasetId(datasetId: String?) = apply { this.datasetId = datasetId }

        /** Alias for calling [Builder.datasetId] with `datasetId.orElse(null)`. */
        fun datasetId(datasetId: Optional<String>) = datasetId(datasetId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [comparativeExperimentId]
         * - [cursor]
         * - [exampleFilter]
         * - [exampleIds]
         * - [experimentIds]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** `comparative_experiment_id` scopes pairwise-annotation feedback (optional). */
        fun comparativeExperimentId(comparativeExperimentId: String) = apply {
            body.comparativeExperimentId(comparativeExperimentId)
        }

        /**
         * Sets [Builder.comparativeExperimentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.comparativeExperimentId] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun comparativeExperimentId(comparativeExperimentId: JsonField<String>) = apply {
            body.comparativeExperimentId(comparativeExperimentId)
        }

        /**
         * `cursor` is the opaque string from a previous response's `next_cursor`. Absent for the
         * first page.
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
         * `example_filter` restricts the page to dataset examples whose reference outputs match all
         * of its conditions, evaluated at the experiments' dataset version (optional). Examples
         * without runs in the requested experiments are left out. Combined with `example_ids`, only
         * examples in both are returned. Only the first 1000 matching examples, by example ID, are
         * used.
         */
        fun exampleFilter(exampleFilter: ExampleFilter) = apply {
            body.exampleFilter(exampleFilter)
        }

        /**
         * Sets [Builder.exampleFilter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.exampleFilter] with a well-typed [ExampleFilter] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun exampleFilter(exampleFilter: JsonField<ExampleFilter>) = apply {
            body.exampleFilter(exampleFilter)
        }

        /**
         * `example_ids` optionally restricts the page to these dataset example UUIDs (max 1000).
         */
        fun exampleIds(exampleIds: List<String>) = apply { body.exampleIds(exampleIds) }

        /**
         * Sets [Builder.exampleIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.exampleIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun exampleIds(exampleIds: JsonField<List<String>>) = apply { body.exampleIds(exampleIds) }

        /**
         * Adds a single [String] to [exampleIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addExampleId(exampleId: String) = apply { body.addExampleId(exampleId) }

        /**
         * `experiment_ids` lists the experiment (tracing session) UUIDs to query. Required,
         * non-empty.
         */
        fun experimentIds(experimentIds: List<String>) = apply { body.experimentIds(experimentIds) }

        /**
         * Sets [Builder.experimentIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.experimentIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun experimentIds(experimentIds: JsonField<List<String>>) = apply {
            body.experimentIds(experimentIds)
        }

        /**
         * Adds a single [String] to [experimentIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addExperimentId(experimentId: String) = apply { body.addExperimentId(experimentId) }

        /**
         * `filters` maps a project (session) UUID string to a list of filter expressions
         * (optional).
         */
        fun filters(filters: Filters) = apply { body.filters(filters) }

        /**
         * Sets [Builder.filters] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filters] with a well-typed [Filters] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun filters(filters: JsonField<Filters>) = apply { body.filters(filters) }

        /** `page_size` is the maximum number of examples to return. Defaults to 20, max 100. */
        fun pageSize(pageSize: Long) = apply { body.pageSize(pageSize) }

        /**
         * Sets [Builder.pageSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pageSize] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun pageSize(pageSize: JsonField<Long>) = apply { body.pageSize(pageSize) }

        /**
         * `selects` lists which run properties to include. Omitted => only `id`. Tokens mirror
         * /v2/runs/query.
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

        /** `sort` controls feedback-score sorting (single project only). */
        fun sort(sort: Sort) = apply { body.sort(sort) }

        /**
         * Sets [Builder.sort] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sort] with a well-typed [Sort] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun sort(sort: JsonField<Sort>) = apply { body.sort(sort) }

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
         * Returns an immutable instance of [ExperimentRunQueryParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ExperimentRunQueryParams =
            ExperimentRunQueryParams(
                datasetId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> datasetId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val comparativeExperimentId: JsonField<String>,
        private val cursor: JsonField<String>,
        private val exampleFilter: JsonField<ExampleFilter>,
        private val exampleIds: JsonField<List<String>>,
        private val experimentIds: JsonField<List<String>>,
        private val filters: JsonField<Filters>,
        private val pageSize: JsonField<Long>,
        private val selects: JsonField<List<RunSelectField>>,
        private val sort: JsonField<Sort>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("comparative_experiment_id")
            @ExcludeMissing
            comparativeExperimentId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("cursor") @ExcludeMissing cursor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("example_filter")
            @ExcludeMissing
            exampleFilter: JsonField<ExampleFilter> = JsonMissing.of(),
            @JsonProperty("example_ids")
            @ExcludeMissing
            exampleIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("experiment_ids")
            @ExcludeMissing
            experimentIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("filters") @ExcludeMissing filters: JsonField<Filters> = JsonMissing.of(),
            @JsonProperty("page_size") @ExcludeMissing pageSize: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("selects")
            @ExcludeMissing
            selects: JsonField<List<RunSelectField>> = JsonMissing.of(),
            @JsonProperty("sort") @ExcludeMissing sort: JsonField<Sort> = JsonMissing.of(),
        ) : this(
            comparativeExperimentId,
            cursor,
            exampleFilter,
            exampleIds,
            experimentIds,
            filters,
            pageSize,
            selects,
            sort,
            mutableMapOf(),
        )

        /**
         * `comparative_experiment_id` scopes pairwise-annotation feedback (optional).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun comparativeExperimentId(): Optional<String> =
            comparativeExperimentId.getOptional("comparative_experiment_id")

        /**
         * `cursor` is the opaque string from a previous response's `next_cursor`. Absent for the
         * first page.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun cursor(): Optional<String> = cursor.getOptional("cursor")

        /**
         * `example_filter` restricts the page to dataset examples whose reference outputs match all
         * of its conditions, evaluated at the experiments' dataset version (optional). Examples
         * without runs in the requested experiments are left out. Combined with `example_ids`, only
         * examples in both are returned. Only the first 1000 matching examples, by example ID, are
         * used.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun exampleFilter(): Optional<ExampleFilter> = exampleFilter.getOptional("example_filter")

        /**
         * `example_ids` optionally restricts the page to these dataset example UUIDs (max 1000).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun exampleIds(): Optional<List<String>> = exampleIds.getOptional("example_ids")

        /**
         * `experiment_ids` lists the experiment (tracing session) UUIDs to query. Required,
         * non-empty.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun experimentIds(): Optional<List<String>> = experimentIds.getOptional("experiment_ids")

        /**
         * `filters` maps a project (session) UUID string to a list of filter expressions
         * (optional).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun filters(): Optional<Filters> = filters.getOptional("filters")

        /**
         * `page_size` is the maximum number of examples to return. Defaults to 20, max 100.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun pageSize(): Optional<Long> = pageSize.getOptional("page_size")

        /**
         * `selects` lists which run properties to include. Omitted => only `id`. Tokens mirror
         * /v2/runs/query.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun selects(): Optional<List<RunSelectField>> = selects.getOptional("selects")

        /**
         * `sort` controls feedback-score sorting (single project only).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sort(): Optional<Sort> = sort.getOptional("sort")

        /**
         * Returns the raw JSON value of [comparativeExperimentId].
         *
         * Unlike [comparativeExperimentId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("comparative_experiment_id")
        @ExcludeMissing
        fun _comparativeExperimentId(): JsonField<String> = comparativeExperimentId

        /**
         * Returns the raw JSON value of [cursor].
         *
         * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cursor") @ExcludeMissing fun _cursor(): JsonField<String> = cursor

        /**
         * Returns the raw JSON value of [exampleFilter].
         *
         * Unlike [exampleFilter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("example_filter")
        @ExcludeMissing
        fun _exampleFilter(): JsonField<ExampleFilter> = exampleFilter

        /**
         * Returns the raw JSON value of [exampleIds].
         *
         * Unlike [exampleIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("example_ids")
        @ExcludeMissing
        fun _exampleIds(): JsonField<List<String>> = exampleIds

        /**
         * Returns the raw JSON value of [experimentIds].
         *
         * Unlike [experimentIds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("experiment_ids")
        @ExcludeMissing
        fun _experimentIds(): JsonField<List<String>> = experimentIds

        /**
         * Returns the raw JSON value of [filters].
         *
         * Unlike [filters], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filters") @ExcludeMissing fun _filters(): JsonField<Filters> = filters

        /**
         * Returns the raw JSON value of [pageSize].
         *
         * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("page_size") @ExcludeMissing fun _pageSize(): JsonField<Long> = pageSize

        /**
         * Returns the raw JSON value of [selects].
         *
         * Unlike [selects], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("selects")
        @ExcludeMissing
        fun _selects(): JsonField<List<RunSelectField>> = selects

        /**
         * Returns the raw JSON value of [sort].
         *
         * Unlike [sort], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sort") @ExcludeMissing fun _sort(): JsonField<Sort> = sort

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

            private var comparativeExperimentId: JsonField<String> = JsonMissing.of()
            private var cursor: JsonField<String> = JsonMissing.of()
            private var exampleFilter: JsonField<ExampleFilter> = JsonMissing.of()
            private var exampleIds: JsonField<MutableList<String>>? = null
            private var experimentIds: JsonField<MutableList<String>>? = null
            private var filters: JsonField<Filters> = JsonMissing.of()
            private var pageSize: JsonField<Long> = JsonMissing.of()
            private var selects: JsonField<MutableList<RunSelectField>>? = null
            private var sort: JsonField<Sort> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                comparativeExperimentId = body.comparativeExperimentId
                cursor = body.cursor
                exampleFilter = body.exampleFilter
                exampleIds = body.exampleIds.map { it.toMutableList() }
                experimentIds = body.experimentIds.map { it.toMutableList() }
                filters = body.filters
                pageSize = body.pageSize
                selects = body.selects.map { it.toMutableList() }
                sort = body.sort
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** `comparative_experiment_id` scopes pairwise-annotation feedback (optional). */
            fun comparativeExperimentId(comparativeExperimentId: String) =
                comparativeExperimentId(JsonField.of(comparativeExperimentId))

            /**
             * Sets [Builder.comparativeExperimentId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.comparativeExperimentId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun comparativeExperimentId(comparativeExperimentId: JsonField<String>) = apply {
                this.comparativeExperimentId = comparativeExperimentId
            }

            /**
             * `cursor` is the opaque string from a previous response's `next_cursor`. Absent for
             * the first page.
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
             * `example_filter` restricts the page to dataset examples whose reference outputs match
             * all of its conditions, evaluated at the experiments' dataset version (optional).
             * Examples without runs in the requested experiments are left out. Combined with
             * `example_ids`, only examples in both are returned. Only the first 1000 matching
             * examples, by example ID, are used.
             */
            fun exampleFilter(exampleFilter: ExampleFilter) =
                exampleFilter(JsonField.of(exampleFilter))

            /**
             * Sets [Builder.exampleFilter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.exampleFilter] with a well-typed [ExampleFilter]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun exampleFilter(exampleFilter: JsonField<ExampleFilter>) = apply {
                this.exampleFilter = exampleFilter
            }

            /**
             * `example_ids` optionally restricts the page to these dataset example UUIDs (max
             * 1000).
             */
            fun exampleIds(exampleIds: List<String>) = exampleIds(JsonField.of(exampleIds))

            /**
             * Sets [Builder.exampleIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.exampleIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun exampleIds(exampleIds: JsonField<List<String>>) = apply {
                this.exampleIds = exampleIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [exampleIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExampleId(exampleId: String) = apply {
                exampleIds =
                    (exampleIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("exampleIds", it).add(exampleId)
                    }
            }

            /**
             * `experiment_ids` lists the experiment (tracing session) UUIDs to query. Required,
             * non-empty.
             */
            fun experimentIds(experimentIds: List<String>) =
                experimentIds(JsonField.of(experimentIds))

            /**
             * Sets [Builder.experimentIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.experimentIds] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun experimentIds(experimentIds: JsonField<List<String>>) = apply {
                this.experimentIds = experimentIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [experimentIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExperimentId(experimentId: String) = apply {
                experimentIds =
                    (experimentIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("experimentIds", it).add(experimentId)
                    }
            }

            /**
             * `filters` maps a project (session) UUID string to a list of filter expressions
             * (optional).
             */
            fun filters(filters: Filters) = filters(JsonField.of(filters))

            /**
             * Sets [Builder.filters] to an arbitrary JSON value.
             *
             * You should usually call [Builder.filters] with a well-typed [Filters] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun filters(filters: JsonField<Filters>) = apply { this.filters = filters }

            /** `page_size` is the maximum number of examples to return. Defaults to 20, max 100. */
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
             * `selects` lists which run properties to include. Omitted => only `id`. Tokens mirror
             * /v2/runs/query.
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

            /** `sort` controls feedback-score sorting (single project only). */
            fun sort(sort: Sort) = sort(JsonField.of(sort))

            /**
             * Sets [Builder.sort] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sort] with a well-typed [Sort] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun sort(sort: JsonField<Sort>) = apply { this.sort = sort }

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
                    comparativeExperimentId,
                    cursor,
                    exampleFilter,
                    (exampleIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (experimentIds ?: JsonMissing.of()).map { it.toImmutable() },
                    filters,
                    pageSize,
                    (selects ?: JsonMissing.of()).map { it.toImmutable() },
                    sort,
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

            comparativeExperimentId()
            cursor()
            exampleFilter().ifPresent { it.validate() }
            exampleIds()
            experimentIds()
            filters().ifPresent { it.validate() }
            pageSize()
            selects().ifPresent { it.forEach { it.validate() } }
            sort().ifPresent { it.validate() }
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
            (if (comparativeExperimentId.asKnown().isPresent) 1 else 0) +
                (if (cursor.asKnown().isPresent) 1 else 0) +
                (exampleFilter.asKnown().getOrNull()?.validity() ?: 0) +
                (exampleIds.asKnown().getOrNull()?.size ?: 0) +
                (experimentIds.asKnown().getOrNull()?.size ?: 0) +
                (filters.asKnown().getOrNull()?.validity() ?: 0) +
                (if (pageSize.asKnown().isPresent) 1 else 0) +
                (selects.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (sort.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                comparativeExperimentId == other.comparativeExperimentId &&
                cursor == other.cursor &&
                exampleFilter == other.exampleFilter &&
                exampleIds == other.exampleIds &&
                experimentIds == other.experimentIds &&
                filters == other.filters &&
                pageSize == other.pageSize &&
                selects == other.selects &&
                sort == other.sort &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                comparativeExperimentId,
                cursor,
                exampleFilter,
                exampleIds,
                experimentIds,
                filters,
                pageSize,
                selects,
                sort,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{comparativeExperimentId=$comparativeExperimentId, cursor=$cursor, exampleFilter=$exampleFilter, exampleIds=$exampleIds, experimentIds=$experimentIds, filters=$filters, pageSize=$pageSize, selects=$selects, sort=$sort, additionalProperties=$additionalProperties}"
    }

    /**
     * `example_filter` restricts the page to dataset examples whose reference outputs match all of
     * its conditions, evaluated at the experiments' dataset version (optional). Examples without
     * runs in the requested experiments are left out. Combined with `example_ids`, only examples in
     * both are returned. Only the first 1000 matching examples, by example ID, are used.
     */
    class ExampleFilter
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val outputs: JsonField<List<Output>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("outputs")
            @ExcludeMissing
            outputs: JsonField<List<Output>> = JsonMissing.of()
        ) : this(outputs, mutableMapOf())

        /**
         * `outputs` lists 1 to 20 conditions on the example's reference outputs. An example is kept
         * only when it matches all of them.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun outputs(): List<Output> = outputs.getRequired("outputs")

        /**
         * Returns the raw JSON value of [outputs].
         *
         * Unlike [outputs], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("outputs") @ExcludeMissing fun _outputs(): JsonField<List<Output>> = outputs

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
             * Returns a mutable builder for constructing an instance of [ExampleFilter].
             *
             * The following fields are required:
             * ```java
             * .outputs()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ExampleFilter]. */
        class Builder internal constructor() {

            private var outputs: JsonField<MutableList<Output>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(exampleFilter: ExampleFilter) = apply {
                outputs = exampleFilter.outputs.map { it.toMutableList() }
                additionalProperties = exampleFilter.additionalProperties.toMutableMap()
            }

            /**
             * `outputs` lists 1 to 20 conditions on the example's reference outputs. An example is
             * kept only when it matches all of them.
             */
            fun outputs(outputs: List<Output>) = outputs(JsonField.of(outputs))

            /**
             * Sets [Builder.outputs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outputs] with a well-typed `List<Output>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outputs(outputs: JsonField<List<Output>>) = apply {
                this.outputs = outputs.map { it.toMutableList() }
            }

            /**
             * Adds a single [Output] to [outputs].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addOutput(output: Output) = apply {
                outputs =
                    (outputs ?: JsonField.of(mutableListOf())).also {
                        checkKnown("outputs", it).add(output)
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
             * Returns an immutable instance of [ExampleFilter].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .outputs()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ExampleFilter =
                ExampleFilter(
                    checkRequired("outputs", outputs).map { it.toImmutable() },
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
        fun validate(): ExampleFilter = apply {
            if (validated) {
                return@apply
            }

            outputs().forEach { it.validate() }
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
            (outputs.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        class Output
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val key: JsonField<Key>,
            private val value: JsonField<Value>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("key") @ExcludeMissing key: JsonField<Key> = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<Value> = JsonMissing.of(),
            ) : this(key, value, mutableMapOf())

            /**
             * `key` matches the key path. A condition with only `key` keeps examples that have a
             * matching key.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun key(): Optional<Key> = key.getOptional("key")

            /**
             * `value` matches the value text. `contains` keeps examples with a value that contains
             * the text, under a matching key when `key` is given. `not_contains` keeps examples
             * where no value contains the text; with `key`, the example must have a matching key
             * and no value under it may contain the text, so `{"labels": ["sales", "support"]}`
             * fails "labels does not contain support".
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun value(): Optional<Value> = value.getOptional("value")

            /**
             * Returns the raw JSON value of [key].
             *
             * Unlike [key], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<Key> = key

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Value> = value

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

                /** Returns a mutable builder for constructing an instance of [Output]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Output]. */
            class Builder internal constructor() {

                private var key: JsonField<Key> = JsonMissing.of()
                private var value: JsonField<Value> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(output: Output) = apply {
                    key = output.key
                    value = output.value
                    additionalProperties = output.additionalProperties.toMutableMap()
                }

                /**
                 * `key` matches the key path. A condition with only `key` keeps examples that have
                 * a matching key.
                 */
                fun key(key: Key) = key(JsonField.of(key))

                /**
                 * Sets [Builder.key] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.key] with a well-typed [Key] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun key(key: JsonField<Key>) = apply { this.key = key }

                /**
                 * `value` matches the value text. `contains` keeps examples with a value that
                 * contains the text, under a matching key when `key` is given. `not_contains` keeps
                 * examples where no value contains the text; with `key`, the example must have a
                 * matching key and no value under it may contain the text, so `{"labels":
                 * ["sales", "support"]}` fails "labels does not contain support".
                 */
                fun value(value: Value) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [Value] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<Value>) = apply { this.value = value }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Output].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Output = Output(key, value, additionalProperties.toMutableMap())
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
            fun validate(): Output = apply {
                if (validated) {
                    return@apply
                }

                key().ifPresent { it.validate() }
                value().ifPresent { it.validate() }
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
                (key.asKnown().getOrNull()?.validity() ?: 0) +
                    (value.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * `key` matches the key path. A condition with only `key` keeps examples that have a
             * matching key.
             */
            class Key
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val operator: JsonField<Operator>,
                private val value: JsonValue,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("operator")
                    @ExcludeMissing
                    operator: JsonField<Operator> = JsonMissing.of(),
                    @JsonProperty("value") @ExcludeMissing value: JsonValue = JsonMissing.of(),
                ) : this(operator, value, mutableMapOf())

                /**
                 * `operator` is how the key path is compared with `value`: `eq` is the same path,
                 * `neq` a different path, `contains` and `not_contains` test whether the path
                 * contains `value`, and `in` is any of the paths in `value`.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun operator(): Operator = operator.getRequired("operator")

                /**
                 * `value` is a key path of 1 to 256 characters, such as `shouldDelegate` or
                 * `answer.text`. For `in`, it is an array of 1 to 100 key paths.
                 *
                 * This arbitrary value can be deserialized into a custom type using the `convert`
                 * method:
                 * ```java
                 * MyClass myObject = key.value().convert(MyClass.class);
                 * ```
                 */
                @JsonProperty("value") @ExcludeMissing fun _value(): JsonValue = value

                /**
                 * Returns the raw JSON value of [operator].
                 *
                 * Unlike [operator], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("operator")
                @ExcludeMissing
                fun _operator(): JsonField<Operator> = operator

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
                     * Returns a mutable builder for constructing an instance of [Key].
                     *
                     * The following fields are required:
                     * ```java
                     * .operator()
                     * .value()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Key]. */
                class Builder internal constructor() {

                    private var operator: JsonField<Operator>? = null
                    private var value: JsonValue? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(key: Key) = apply {
                        operator = key.operator
                        value = key.value
                        additionalProperties = key.additionalProperties.toMutableMap()
                    }

                    /**
                     * `operator` is how the key path is compared with `value`: `eq` is the same
                     * path, `neq` a different path, `contains` and `not_contains` test whether the
                     * path contains `value`, and `in` is any of the paths in `value`.
                     */
                    fun operator(operator: Operator) = operator(JsonField.of(operator))

                    /**
                     * Sets [Builder.operator] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.operator] with a well-typed [Operator] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun operator(operator: JsonField<Operator>) = apply { this.operator = operator }

                    /**
                     * `value` is a key path of 1 to 256 characters, such as `shouldDelegate` or
                     * `answer.text`. For `in`, it is an array of 1 to 100 key paths.
                     */
                    fun value(value: JsonValue) = apply { this.value = value }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Key].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .operator()
                     * .value()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Key =
                        Key(
                            checkRequired("operator", operator),
                            checkRequired("value", value),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Key = apply {
                    if (validated) {
                        return@apply
                    }

                    operator().validate()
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
                internal fun validity(): Int = (operator.asKnown().getOrNull()?.validity() ?: 0)

                /**
                 * `operator` is how the key path is compared with `value`: `eq` is the same path,
                 * `neq` a different path, `contains` and `not_contains` test whether the path
                 * contains `value`, and `in` is any of the paths in `value`.
                 */
                class Operator
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val EQ = of("eq")

                        @JvmField val NEQ = of("neq")

                        @JvmField val CONTAINS = of("contains")

                        @JvmField val NOT_CONTAINS = of("not_contains")

                        @JvmField val IN = of("in")

                        @JvmStatic fun of(value: String) = Operator(JsonField.of(value))
                    }

                    /** An enum containing [Operator]'s known values. */
                    enum class Known {
                        EQ,
                        NEQ,
                        CONTAINS,
                        NOT_CONTAINS,
                        IN,
                    }

                    /**
                     * An enum containing [Operator]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Operator] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        EQ,
                        NEQ,
                        CONTAINS,
                        NOT_CONTAINS,
                        IN,
                        /**
                         * An enum member indicating that [Operator] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            EQ -> Value.EQ
                            NEQ -> Value.NEQ
                            CONTAINS -> Value.CONTAINS
                            NOT_CONTAINS -> Value.NOT_CONTAINS
                            IN -> Value.IN
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LangChainInvalidDataException if this class instance's value is a not
                     *   a known member.
                     */
                    fun known(): Known =
                        when (this) {
                            EQ -> Known.EQ
                            NEQ -> Known.NEQ
                            CONTAINS -> Known.CONTAINS
                            NOT_CONTAINS -> Known.NOT_CONTAINS
                            IN -> Known.IN
                            else -> throw LangChainInvalidDataException("Unknown Operator: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LangChainInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LangChainInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Operator = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Operator && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Key &&
                        operator == other.operator &&
                        value == other.value &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(operator, value, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Key{operator=$operator, value=$value, additionalProperties=$additionalProperties}"
            }

            /**
             * `value` matches the value text. `contains` keeps examples with a value that contains
             * the text, under a matching key when `key` is given. `not_contains` keeps examples
             * where no value contains the text; with `key`, the example must have a matching key
             * and no value under it may contain the text, so `{"labels": ["sales", "support"]}`
             * fails "labels does not contain support".
             */
            class Value
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val operator: JsonField<Operator>,
                private val value: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("operator")
                    @ExcludeMissing
                    operator: JsonField<Operator> = JsonMissing.of(),
                    @JsonProperty("value")
                    @ExcludeMissing
                    value: JsonField<String> = JsonMissing.of(),
                ) : this(operator, value, mutableMapOf())

                /**
                 * `operator` is `contains` or `not_contains`.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun operator(): Operator = operator.getRequired("operator")

                /**
                 * `value` is the text to look for, 1 to 512 characters. A string value is searched
                 * without its quotes; other values are searched as JSON, such as `true` or `42`.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun value(): String = value.getRequired("value")

                /**
                 * Returns the raw JSON value of [operator].
                 *
                 * Unlike [operator], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("operator")
                @ExcludeMissing
                fun _operator(): JsonField<Operator> = operator

                /**
                 * Returns the raw JSON value of [value].
                 *
                 * Unlike [value], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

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
                     * Returns a mutable builder for constructing an instance of [Value].
                     *
                     * The following fields are required:
                     * ```java
                     * .operator()
                     * .value()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Value]. */
                class Builder internal constructor() {

                    private var operator: JsonField<Operator>? = null
                    private var value: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(value: Value) = apply {
                        operator = value.operator
                        this.value = value.value
                        additionalProperties = value.additionalProperties.toMutableMap()
                    }

                    /** `operator` is `contains` or `not_contains`. */
                    fun operator(operator: Operator) = operator(JsonField.of(operator))

                    /**
                     * Sets [Builder.operator] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.operator] with a well-typed [Operator] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun operator(operator: JsonField<Operator>) = apply { this.operator = operator }

                    /**
                     * `value` is the text to look for, 1 to 512 characters. A string value is
                     * searched without its quotes; other values are searched as JSON, such as
                     * `true` or `42`.
                     */
                    fun value(value: String) = value(JsonField.of(value))

                    /**
                     * Sets [Builder.value] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.value] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun value(value: JsonField<String>) = apply { this.value = value }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Value].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .operator()
                     * .value()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Value =
                        Value(
                            checkRequired("operator", operator),
                            checkRequired("value", value),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Value = apply {
                    if (validated) {
                        return@apply
                    }

                    operator().validate()
                    value()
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
                    (operator.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (value.asKnown().isPresent) 1 else 0)

                /** `operator` is `contains` or `not_contains`. */
                class Operator
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val CONTAINS = of("contains")

                        @JvmField val NOT_CONTAINS = of("not_contains")

                        @JvmStatic fun of(value: String) = Operator(JsonField.of(value))
                    }

                    /** An enum containing [Operator]'s known values. */
                    enum class Known {
                        CONTAINS,
                        NOT_CONTAINS,
                    }

                    /**
                     * An enum containing [Operator]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Operator] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        CONTAINS,
                        NOT_CONTAINS,
                        /**
                         * An enum member indicating that [Operator] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            CONTAINS -> Value.CONTAINS
                            NOT_CONTAINS -> Value.NOT_CONTAINS
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LangChainInvalidDataException if this class instance's value is a not
                     *   a known member.
                     */
                    fun known(): Known =
                        when (this) {
                            CONTAINS -> Known.CONTAINS
                            NOT_CONTAINS -> Known.NOT_CONTAINS
                            else -> throw LangChainInvalidDataException("Unknown Operator: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LangChainInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LangChainInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Operator = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Operator && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Value &&
                        operator == other.operator &&
                        value == other.value &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(operator, value, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Value{operator=$operator, value=$value, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Output &&
                    key == other.key &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(key, value, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Output{key=$key, value=$value, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ExampleFilter &&
                outputs == other.outputs &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(outputs, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ExampleFilter{outputs=$outputs, additionalProperties=$additionalProperties}"
    }

    /**
     * `filters` maps a project (session) UUID string to a list of filter expressions (optional).
     */
    class Filters
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Filters]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Filters]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(filters: Filters) = apply {
                additionalProperties = filters.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Filters].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Filters = Filters(additionalProperties.toImmutable())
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
        fun validate(): Filters = apply {
            if (validated) {
                return@apply
            }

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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Filters && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Filters{additionalProperties=$additionalProperties}"
    }

    /** `sort` controls feedback-score sorting (single project only). */
    class Sort
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val by: JsonField<String>,
        private val order: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("by") @ExcludeMissing by: JsonField<String> = JsonMissing.of(),
            @JsonProperty("order") @ExcludeMissing order: JsonField<String> = JsonMissing.of(),
        ) : this(by, order, mutableMapOf())

        /**
         * `by` is the feedback selector, e.g. `feedback.correctness` (the `feedback.` prefix is
         * optional).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun by(): Optional<String> = by.getOptional("by")

        /**
         * `order` is `ASC` or `DESC` (defaults to `DESC`).
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun order(): Optional<String> = order.getOptional("order")

        /**
         * Returns the raw JSON value of [by].
         *
         * Unlike [by], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("by") @ExcludeMissing fun _by(): JsonField<String> = by

        /**
         * Returns the raw JSON value of [order].
         *
         * Unlike [order], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("order") @ExcludeMissing fun _order(): JsonField<String> = order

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

            /** Returns a mutable builder for constructing an instance of [Sort]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Sort]. */
        class Builder internal constructor() {

            private var by: JsonField<String> = JsonMissing.of()
            private var order: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sort: Sort) = apply {
                by = sort.by
                order = sort.order
                additionalProperties = sort.additionalProperties.toMutableMap()
            }

            /**
             * `by` is the feedback selector, e.g. `feedback.correctness` (the `feedback.` prefix is
             * optional).
             */
            fun by(by: String) = by(JsonField.of(by))

            /**
             * Sets [Builder.by] to an arbitrary JSON value.
             *
             * You should usually call [Builder.by] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun by(by: JsonField<String>) = apply { this.by = by }

            /** `order` is `ASC` or `DESC` (defaults to `DESC`). */
            fun order(order: String) = order(JsonField.of(order))

            /**
             * Sets [Builder.order] to an arbitrary JSON value.
             *
             * You should usually call [Builder.order] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun order(order: JsonField<String>) = apply { this.order = order }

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
             * Returns an immutable instance of [Sort].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Sort = Sort(by, order, additionalProperties.toMutableMap())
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
        fun validate(): Sort = apply {
            if (validated) {
                return@apply
            }

            by()
            order()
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
            (if (by.asKnown().isPresent) 1 else 0) + (if (order.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Sort &&
                by == other.by &&
                order == other.order &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(by, order, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Sort{by=$by, order=$order, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExperimentRunQueryParams &&
            datasetId == other.datasetId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(datasetId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ExperimentRunQueryParams{datasetId=$datasetId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
