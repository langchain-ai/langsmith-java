// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.networklogs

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * GET with body payload — no resources created. Returns the network activities matching the query
 * passed as the request payload. Beta: these log reads may change in incompatible ways before
 * general availability. Search retained network metadata using bounded structured filters and a
 * snapshot cursor, newest first by start. Even a short or empty page may return next_cursor;
 * continue until next_cursor is null. Every response carries a tail_cursor; a request with since
 * set to it returns the activities that started or changed since, with tail_overflow when more
 * changed than page_size; reload the first page when tail_overflow is true. Readable while the
 * sandbox is stopped. Only retained traffic metadata is returned, not request or response bodies,
 * headers, URL paths, or query strings. Capture may be incomplete; an empty result does not prove
 * that no traffic occurred. Access requires the sandbox creator or sandboxes:exec.
 */
class NetworkLogQueryParams
private constructor(
    private val sandboxId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): Optional<String> = Optional.ofNullable(sandboxId)

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun authVerdicts(): Optional<List<String>> = body.authVerdicts()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cursor(): Optional<String> = body.cursor()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun destination(): Optional<String> = body.destination()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun destinationPorts(): Optional<List<Long>> = body.destinationPorts()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun directions(): Optional<List<String>> = body.directions()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun from(): Optional<OffsetDateTime> = body.from()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun httpStatuses(): Optional<List<Long>> = body.httpStatuses()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun methods(): Optional<List<String>> = body.methods()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outcomes(): Optional<List<String>> = body.outcomes()

    /**
     * Maximum activities per page.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun pageSize(): Optional<Long> = body.pageSize()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun parentActivityId(): Optional<String> = body.parentActivityId()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun policyVerdicts(): Optional<List<String>> = body.policyVerdicts()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun protocols(): Optional<List<String>> = body.protocols()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun search(): Optional<String> = body.search()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun servicePorts(): Optional<List<Long>> = body.servicePorts()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun since(): Optional<String> = body.since()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sources(): Optional<List<String>> = body.sources()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun to(): Optional<OffsetDateTime> = body.to()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun visibility(): Optional<List<String>> = body.visibility()

    /**
     * Returns the raw JSON value of [authVerdicts].
     *
     * Unlike [authVerdicts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _authVerdicts(): JsonField<List<String>> = body._authVerdicts()

    /**
     * Returns the raw JSON value of [cursor].
     *
     * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cursor(): JsonField<String> = body._cursor()

    /**
     * Returns the raw JSON value of [destination].
     *
     * Unlike [destination], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _destination(): JsonField<String> = body._destination()

    /**
     * Returns the raw JSON value of [destinationPorts].
     *
     * Unlike [destinationPorts], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _destinationPorts(): JsonField<List<Long>> = body._destinationPorts()

    /**
     * Returns the raw JSON value of [directions].
     *
     * Unlike [directions], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _directions(): JsonField<List<String>> = body._directions()

    /**
     * Returns the raw JSON value of [from].
     *
     * Unlike [from], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _from(): JsonField<OffsetDateTime> = body._from()

    /**
     * Returns the raw JSON value of [httpStatuses].
     *
     * Unlike [httpStatuses], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _httpStatuses(): JsonField<List<Long>> = body._httpStatuses()

    /**
     * Returns the raw JSON value of [methods].
     *
     * Unlike [methods], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _methods(): JsonField<List<String>> = body._methods()

    /**
     * Returns the raw JSON value of [outcomes].
     *
     * Unlike [outcomes], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _outcomes(): JsonField<List<String>> = body._outcomes()

    /**
     * Returns the raw JSON value of [pageSize].
     *
     * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _pageSize(): JsonField<Long> = body._pageSize()

    /**
     * Returns the raw JSON value of [parentActivityId].
     *
     * Unlike [parentActivityId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _parentActivityId(): JsonField<String> = body._parentActivityId()

    /**
     * Returns the raw JSON value of [policyVerdicts].
     *
     * Unlike [policyVerdicts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _policyVerdicts(): JsonField<List<String>> = body._policyVerdicts()

    /**
     * Returns the raw JSON value of [protocols].
     *
     * Unlike [protocols], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _protocols(): JsonField<List<String>> = body._protocols()

    /**
     * Returns the raw JSON value of [search].
     *
     * Unlike [search], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _search(): JsonField<String> = body._search()

    /**
     * Returns the raw JSON value of [servicePorts].
     *
     * Unlike [servicePorts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _servicePorts(): JsonField<List<Long>> = body._servicePorts()

    /**
     * Returns the raw JSON value of [since].
     *
     * Unlike [since], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _since(): JsonField<String> = body._since()

    /**
     * Returns the raw JSON value of [sources].
     *
     * Unlike [sources], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sources(): JsonField<List<String>> = body._sources()

    /**
     * Returns the raw JSON value of [to].
     *
     * Unlike [to], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _to(): JsonField<OffsetDateTime> = body._to()

    /**
     * Returns the raw JSON value of [visibility].
     *
     * Unlike [visibility], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _visibility(): JsonField<List<String>> = body._visibility()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): NetworkLogQueryParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [NetworkLogQueryParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NetworkLogQueryParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(networkLogQueryParams: NetworkLogQueryParams) = apply {
            sandboxId = networkLogQueryParams.sandboxId
            body = networkLogQueryParams.body.toBuilder()
            additionalHeaders = networkLogQueryParams.additionalHeaders.toBuilder()
            additionalQueryParams = networkLogQueryParams.additionalQueryParams.toBuilder()
        }

        fun sandboxId(sandboxId: String?) = apply { this.sandboxId = sandboxId }

        /** Alias for calling [Builder.sandboxId] with `sandboxId.orElse(null)`. */
        fun sandboxId(sandboxId: Optional<String>) = sandboxId(sandboxId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [authVerdicts]
         * - [cursor]
         * - [destination]
         * - [destinationPorts]
         * - [directions]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun authVerdicts(authVerdicts: List<String>) = apply { body.authVerdicts(authVerdicts) }

        /**
         * Sets [Builder.authVerdicts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authVerdicts] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun authVerdicts(authVerdicts: JsonField<List<String>>) = apply {
            body.authVerdicts(authVerdicts)
        }

        /**
         * Adds a single [String] to [authVerdicts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAuthVerdict(authVerdict: String) = apply { body.addAuthVerdict(authVerdict) }

        fun cursor(cursor: String) = apply { body.cursor(cursor) }

        /**
         * Sets [Builder.cursor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cursor] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun cursor(cursor: JsonField<String>) = apply { body.cursor(cursor) }

        fun destination(destination: String) = apply { body.destination(destination) }

        /**
         * Sets [Builder.destination] to an arbitrary JSON value.
         *
         * You should usually call [Builder.destination] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun destination(destination: JsonField<String>) = apply { body.destination(destination) }

        fun destinationPorts(destinationPorts: List<Long>) = apply {
            body.destinationPorts(destinationPorts)
        }

        /**
         * Sets [Builder.destinationPorts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.destinationPorts] with a well-typed `List<Long>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun destinationPorts(destinationPorts: JsonField<List<Long>>) = apply {
            body.destinationPorts(destinationPorts)
        }

        /**
         * Adds a single [Long] to [destinationPorts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDestinationPort(destinationPort: Long) = apply {
            body.addDestinationPort(destinationPort)
        }

        fun directions(directions: List<String>) = apply { body.directions(directions) }

        /**
         * Sets [Builder.directions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.directions] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun directions(directions: JsonField<List<String>>) = apply { body.directions(directions) }

        /**
         * Adds a single [String] to [directions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDirection(direction: String) = apply { body.addDirection(direction) }

        fun from(from: OffsetDateTime) = apply { body.from(from) }

        /**
         * Sets [Builder.from] to an arbitrary JSON value.
         *
         * You should usually call [Builder.from] with a well-typed [OffsetDateTime] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun from(from: JsonField<OffsetDateTime>) = apply { body.from(from) }

        fun httpStatuses(httpStatuses: List<Long>) = apply { body.httpStatuses(httpStatuses) }

        /**
         * Sets [Builder.httpStatuses] to an arbitrary JSON value.
         *
         * You should usually call [Builder.httpStatuses] with a well-typed `List<Long>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun httpStatuses(httpStatuses: JsonField<List<Long>>) = apply {
            body.httpStatuses(httpStatuses)
        }

        /**
         * Adds a single [Long] to [httpStatuses].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addHttpStatus(httpStatus: Long) = apply { body.addHttpStatus(httpStatus) }

        fun methods(methods: List<String>) = apply { body.methods(methods) }

        /**
         * Sets [Builder.methods] to an arbitrary JSON value.
         *
         * You should usually call [Builder.methods] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun methods(methods: JsonField<List<String>>) = apply { body.methods(methods) }

        /**
         * Adds a single [String] to [methods].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMethod(method: String) = apply { body.addMethod(method) }

        fun outcomes(outcomes: List<String>) = apply { body.outcomes(outcomes) }

        /**
         * Sets [Builder.outcomes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outcomes] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outcomes(outcomes: JsonField<List<String>>) = apply { body.outcomes(outcomes) }

        /**
         * Adds a single [String] to [outcomes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOutcome(outcome: String) = apply { body.addOutcome(outcome) }

        /** Maximum activities per page. */
        fun pageSize(pageSize: Long) = apply { body.pageSize(pageSize) }

        /**
         * Sets [Builder.pageSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pageSize] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun pageSize(pageSize: JsonField<Long>) = apply { body.pageSize(pageSize) }

        fun parentActivityId(parentActivityId: String) = apply {
            body.parentActivityId(parentActivityId)
        }

        /**
         * Sets [Builder.parentActivityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parentActivityId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun parentActivityId(parentActivityId: JsonField<String>) = apply {
            body.parentActivityId(parentActivityId)
        }

        fun policyVerdicts(policyVerdicts: List<String>) = apply {
            body.policyVerdicts(policyVerdicts)
        }

        /**
         * Sets [Builder.policyVerdicts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.policyVerdicts] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun policyVerdicts(policyVerdicts: JsonField<List<String>>) = apply {
            body.policyVerdicts(policyVerdicts)
        }

        /**
         * Adds a single [String] to [policyVerdicts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPolicyVerdict(policyVerdict: String) = apply { body.addPolicyVerdict(policyVerdict) }

        fun protocols(protocols: List<String>) = apply { body.protocols(protocols) }

        /**
         * Sets [Builder.protocols] to an arbitrary JSON value.
         *
         * You should usually call [Builder.protocols] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun protocols(protocols: JsonField<List<String>>) = apply { body.protocols(protocols) }

        /**
         * Adds a single [String] to [protocols].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProtocol(protocol: String) = apply { body.addProtocol(protocol) }

        fun search(search: String) = apply { body.search(search) }

        /**
         * Sets [Builder.search] to an arbitrary JSON value.
         *
         * You should usually call [Builder.search] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun search(search: JsonField<String>) = apply { body.search(search) }

        fun servicePorts(servicePorts: List<Long>) = apply { body.servicePorts(servicePorts) }

        /**
         * Sets [Builder.servicePorts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.servicePorts] with a well-typed `List<Long>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun servicePorts(servicePorts: JsonField<List<Long>>) = apply {
            body.servicePorts(servicePorts)
        }

        /**
         * Adds a single [Long] to [servicePorts].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addServicePort(servicePort: Long) = apply { body.addServicePort(servicePort) }

        fun since(since: String) = apply { body.since(since) }

        /**
         * Sets [Builder.since] to an arbitrary JSON value.
         *
         * You should usually call [Builder.since] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun since(since: JsonField<String>) = apply { body.since(since) }

        fun sources(sources: List<String>) = apply { body.sources(sources) }

        /**
         * Sets [Builder.sources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sources] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sources(sources: JsonField<List<String>>) = apply { body.sources(sources) }

        /**
         * Adds a single [String] to [sources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSource(source: String) = apply { body.addSource(source) }

        fun to(to: OffsetDateTime) = apply { body.to(to) }

        /**
         * Sets [Builder.to] to an arbitrary JSON value.
         *
         * You should usually call [Builder.to] with a well-typed [OffsetDateTime] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun to(to: JsonField<OffsetDateTime>) = apply { body.to(to) }

        fun visibility(visibility: List<String>) = apply { body.visibility(visibility) }

        /**
         * Sets [Builder.visibility] to an arbitrary JSON value.
         *
         * You should usually call [Builder.visibility] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun visibility(visibility: JsonField<List<String>>) = apply { body.visibility(visibility) }

        /**
         * Adds a single [String] to [Builder.visibility].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVisibility(visibility: String) = apply { body.addVisibility(visibility) }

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
         * Returns an immutable instance of [NetworkLogQueryParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): NetworkLogQueryParams =
            NetworkLogQueryParams(
                sandboxId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sandboxId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val authVerdicts: JsonField<List<String>>,
        private val cursor: JsonField<String>,
        private val destination: JsonField<String>,
        private val destinationPorts: JsonField<List<Long>>,
        private val directions: JsonField<List<String>>,
        private val from: JsonField<OffsetDateTime>,
        private val httpStatuses: JsonField<List<Long>>,
        private val methods: JsonField<List<String>>,
        private val outcomes: JsonField<List<String>>,
        private val pageSize: JsonField<Long>,
        private val parentActivityId: JsonField<String>,
        private val policyVerdicts: JsonField<List<String>>,
        private val protocols: JsonField<List<String>>,
        private val search: JsonField<String>,
        private val servicePorts: JsonField<List<Long>>,
        private val since: JsonField<String>,
        private val sources: JsonField<List<String>>,
        private val to: JsonField<OffsetDateTime>,
        private val visibility: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("auth_verdicts")
            @ExcludeMissing
            authVerdicts: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("cursor") @ExcludeMissing cursor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("destination")
            @ExcludeMissing
            destination: JsonField<String> = JsonMissing.of(),
            @JsonProperty("destination_ports")
            @ExcludeMissing
            destinationPorts: JsonField<List<Long>> = JsonMissing.of(),
            @JsonProperty("directions")
            @ExcludeMissing
            directions: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("from")
            @ExcludeMissing
            from: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("http_statuses")
            @ExcludeMissing
            httpStatuses: JsonField<List<Long>> = JsonMissing.of(),
            @JsonProperty("methods")
            @ExcludeMissing
            methods: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("outcomes")
            @ExcludeMissing
            outcomes: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("page_size") @ExcludeMissing pageSize: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("parent_activity_id")
            @ExcludeMissing
            parentActivityId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("policy_verdicts")
            @ExcludeMissing
            policyVerdicts: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("protocols")
            @ExcludeMissing
            protocols: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("search") @ExcludeMissing search: JsonField<String> = JsonMissing.of(),
            @JsonProperty("service_ports")
            @ExcludeMissing
            servicePorts: JsonField<List<Long>> = JsonMissing.of(),
            @JsonProperty("since") @ExcludeMissing since: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sources")
            @ExcludeMissing
            sources: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("to") @ExcludeMissing to: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("visibility")
            @ExcludeMissing
            visibility: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            authVerdicts,
            cursor,
            destination,
            destinationPorts,
            directions,
            from,
            httpStatuses,
            methods,
            outcomes,
            pageSize,
            parentActivityId,
            policyVerdicts,
            protocols,
            search,
            servicePorts,
            since,
            sources,
            to,
            visibility,
            mutableMapOf(),
        )

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun authVerdicts(): Optional<List<String>> = authVerdicts.getOptional("auth_verdicts")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun cursor(): Optional<String> = cursor.getOptional("cursor")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun destination(): Optional<String> = destination.getOptional("destination")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun destinationPorts(): Optional<List<Long>> =
            destinationPorts.getOptional("destination_ports")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun directions(): Optional<List<String>> = directions.getOptional("directions")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun from(): Optional<OffsetDateTime> = from.getOptional("from")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun httpStatuses(): Optional<List<Long>> = httpStatuses.getOptional("http_statuses")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun methods(): Optional<List<String>> = methods.getOptional("methods")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun outcomes(): Optional<List<String>> = outcomes.getOptional("outcomes")

        /**
         * Maximum activities per page.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun pageSize(): Optional<Long> = pageSize.getOptional("page_size")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun parentActivityId(): Optional<String> =
            parentActivityId.getOptional("parent_activity_id")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun policyVerdicts(): Optional<List<String>> = policyVerdicts.getOptional("policy_verdicts")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun protocols(): Optional<List<String>> = protocols.getOptional("protocols")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun search(): Optional<String> = search.getOptional("search")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun servicePorts(): Optional<List<Long>> = servicePorts.getOptional("service_ports")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun since(): Optional<String> = since.getOptional("since")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sources(): Optional<List<String>> = sources.getOptional("sources")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun to(): Optional<OffsetDateTime> = to.getOptional("to")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun visibility(): Optional<List<String>> = visibility.getOptional("visibility")

        /**
         * Returns the raw JSON value of [authVerdicts].
         *
         * Unlike [authVerdicts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("auth_verdicts")
        @ExcludeMissing
        fun _authVerdicts(): JsonField<List<String>> = authVerdicts

        /**
         * Returns the raw JSON value of [cursor].
         *
         * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cursor") @ExcludeMissing fun _cursor(): JsonField<String> = cursor

        /**
         * Returns the raw JSON value of [destination].
         *
         * Unlike [destination], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("destination")
        @ExcludeMissing
        fun _destination(): JsonField<String> = destination

        /**
         * Returns the raw JSON value of [destinationPorts].
         *
         * Unlike [destinationPorts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("destination_ports")
        @ExcludeMissing
        fun _destinationPorts(): JsonField<List<Long>> = destinationPorts

        /**
         * Returns the raw JSON value of [directions].
         *
         * Unlike [directions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("directions")
        @ExcludeMissing
        fun _directions(): JsonField<List<String>> = directions

        /**
         * Returns the raw JSON value of [from].
         *
         * Unlike [from], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("from") @ExcludeMissing fun _from(): JsonField<OffsetDateTime> = from

        /**
         * Returns the raw JSON value of [httpStatuses].
         *
         * Unlike [httpStatuses], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("http_statuses")
        @ExcludeMissing
        fun _httpStatuses(): JsonField<List<Long>> = httpStatuses

        /**
         * Returns the raw JSON value of [methods].
         *
         * Unlike [methods], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("methods") @ExcludeMissing fun _methods(): JsonField<List<String>> = methods

        /**
         * Returns the raw JSON value of [outcomes].
         *
         * Unlike [outcomes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("outcomes")
        @ExcludeMissing
        fun _outcomes(): JsonField<List<String>> = outcomes

        /**
         * Returns the raw JSON value of [pageSize].
         *
         * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("page_size") @ExcludeMissing fun _pageSize(): JsonField<Long> = pageSize

        /**
         * Returns the raw JSON value of [parentActivityId].
         *
         * Unlike [parentActivityId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("parent_activity_id")
        @ExcludeMissing
        fun _parentActivityId(): JsonField<String> = parentActivityId

        /**
         * Returns the raw JSON value of [policyVerdicts].
         *
         * Unlike [policyVerdicts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("policy_verdicts")
        @ExcludeMissing
        fun _policyVerdicts(): JsonField<List<String>> = policyVerdicts

        /**
         * Returns the raw JSON value of [protocols].
         *
         * Unlike [protocols], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("protocols")
        @ExcludeMissing
        fun _protocols(): JsonField<List<String>> = protocols

        /**
         * Returns the raw JSON value of [search].
         *
         * Unlike [search], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("search") @ExcludeMissing fun _search(): JsonField<String> = search

        /**
         * Returns the raw JSON value of [servicePorts].
         *
         * Unlike [servicePorts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("service_ports")
        @ExcludeMissing
        fun _servicePorts(): JsonField<List<Long>> = servicePorts

        /**
         * Returns the raw JSON value of [since].
         *
         * Unlike [since], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("since") @ExcludeMissing fun _since(): JsonField<String> = since

        /**
         * Returns the raw JSON value of [sources].
         *
         * Unlike [sources], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sources") @ExcludeMissing fun _sources(): JsonField<List<String>> = sources

        /**
         * Returns the raw JSON value of [to].
         *
         * Unlike [to], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("to") @ExcludeMissing fun _to(): JsonField<OffsetDateTime> = to

        /**
         * Returns the raw JSON value of [visibility].
         *
         * Unlike [visibility], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("visibility")
        @ExcludeMissing
        fun _visibility(): JsonField<List<String>> = visibility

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

            private var authVerdicts: JsonField<MutableList<String>>? = null
            private var cursor: JsonField<String> = JsonMissing.of()
            private var destination: JsonField<String> = JsonMissing.of()
            private var destinationPorts: JsonField<MutableList<Long>>? = null
            private var directions: JsonField<MutableList<String>>? = null
            private var from: JsonField<OffsetDateTime> = JsonMissing.of()
            private var httpStatuses: JsonField<MutableList<Long>>? = null
            private var methods: JsonField<MutableList<String>>? = null
            private var outcomes: JsonField<MutableList<String>>? = null
            private var pageSize: JsonField<Long> = JsonMissing.of()
            private var parentActivityId: JsonField<String> = JsonMissing.of()
            private var policyVerdicts: JsonField<MutableList<String>>? = null
            private var protocols: JsonField<MutableList<String>>? = null
            private var search: JsonField<String> = JsonMissing.of()
            private var servicePorts: JsonField<MutableList<Long>>? = null
            private var since: JsonField<String> = JsonMissing.of()
            private var sources: JsonField<MutableList<String>>? = null
            private var to: JsonField<OffsetDateTime> = JsonMissing.of()
            private var visibility: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                authVerdicts = body.authVerdicts.map { it.toMutableList() }
                cursor = body.cursor
                destination = body.destination
                destinationPorts = body.destinationPorts.map { it.toMutableList() }
                directions = body.directions.map { it.toMutableList() }
                from = body.from
                httpStatuses = body.httpStatuses.map { it.toMutableList() }
                methods = body.methods.map { it.toMutableList() }
                outcomes = body.outcomes.map { it.toMutableList() }
                pageSize = body.pageSize
                parentActivityId = body.parentActivityId
                policyVerdicts = body.policyVerdicts.map { it.toMutableList() }
                protocols = body.protocols.map { it.toMutableList() }
                search = body.search
                servicePorts = body.servicePorts.map { it.toMutableList() }
                since = body.since
                sources = body.sources.map { it.toMutableList() }
                to = body.to
                visibility = body.visibility.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun authVerdicts(authVerdicts: List<String>) = authVerdicts(JsonField.of(authVerdicts))

            /**
             * Sets [Builder.authVerdicts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authVerdicts] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authVerdicts(authVerdicts: JsonField<List<String>>) = apply {
                this.authVerdicts = authVerdicts.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [authVerdicts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAuthVerdict(authVerdict: String) = apply {
                authVerdicts =
                    (authVerdicts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("authVerdicts", it).add(authVerdict)
                    }
            }

            fun cursor(cursor: String) = cursor(JsonField.of(cursor))

            /**
             * Sets [Builder.cursor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cursor] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cursor(cursor: JsonField<String>) = apply { this.cursor = cursor }

            fun destination(destination: String) = destination(JsonField.of(destination))

            /**
             * Sets [Builder.destination] to an arbitrary JSON value.
             *
             * You should usually call [Builder.destination] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun destination(destination: JsonField<String>) = apply {
                this.destination = destination
            }

            fun destinationPorts(destinationPorts: List<Long>) =
                destinationPorts(JsonField.of(destinationPorts))

            /**
             * Sets [Builder.destinationPorts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.destinationPorts] with a well-typed `List<Long>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun destinationPorts(destinationPorts: JsonField<List<Long>>) = apply {
                this.destinationPorts = destinationPorts.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [destinationPorts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDestinationPort(destinationPort: Long) = apply {
                destinationPorts =
                    (destinationPorts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("destinationPorts", it).add(destinationPort)
                    }
            }

            fun directions(directions: List<String>) = directions(JsonField.of(directions))

            /**
             * Sets [Builder.directions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.directions] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun directions(directions: JsonField<List<String>>) = apply {
                this.directions = directions.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [directions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDirection(direction: String) = apply {
                directions =
                    (directions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("directions", it).add(direction)
                    }
            }

            fun from(from: OffsetDateTime) = from(JsonField.of(from))

            /**
             * Sets [Builder.from] to an arbitrary JSON value.
             *
             * You should usually call [Builder.from] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun from(from: JsonField<OffsetDateTime>) = apply { this.from = from }

            fun httpStatuses(httpStatuses: List<Long>) = httpStatuses(JsonField.of(httpStatuses))

            /**
             * Sets [Builder.httpStatuses] to an arbitrary JSON value.
             *
             * You should usually call [Builder.httpStatuses] with a well-typed `List<Long>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun httpStatuses(httpStatuses: JsonField<List<Long>>) = apply {
                this.httpStatuses = httpStatuses.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [httpStatuses].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addHttpStatus(httpStatus: Long) = apply {
                httpStatuses =
                    (httpStatuses ?: JsonField.of(mutableListOf())).also {
                        checkKnown("httpStatuses", it).add(httpStatus)
                    }
            }

            fun methods(methods: List<String>) = methods(JsonField.of(methods))

            /**
             * Sets [Builder.methods] to an arbitrary JSON value.
             *
             * You should usually call [Builder.methods] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun methods(methods: JsonField<List<String>>) = apply {
                this.methods = methods.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [methods].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addMethod(method: String) = apply {
                methods =
                    (methods ?: JsonField.of(mutableListOf())).also {
                        checkKnown("methods", it).add(method)
                    }
            }

            fun outcomes(outcomes: List<String>) = outcomes(JsonField.of(outcomes))

            /**
             * Sets [Builder.outcomes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outcomes] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outcomes(outcomes: JsonField<List<String>>) = apply {
                this.outcomes = outcomes.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [outcomes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addOutcome(outcome: String) = apply {
                outcomes =
                    (outcomes ?: JsonField.of(mutableListOf())).also {
                        checkKnown("outcomes", it).add(outcome)
                    }
            }

            /** Maximum activities per page. */
            fun pageSize(pageSize: Long) = pageSize(JsonField.of(pageSize))

            /**
             * Sets [Builder.pageSize] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pageSize] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pageSize(pageSize: JsonField<Long>) = apply { this.pageSize = pageSize }

            fun parentActivityId(parentActivityId: String) =
                parentActivityId(JsonField.of(parentActivityId))

            /**
             * Sets [Builder.parentActivityId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parentActivityId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parentActivityId(parentActivityId: JsonField<String>) = apply {
                this.parentActivityId = parentActivityId
            }

            fun policyVerdicts(policyVerdicts: List<String>) =
                policyVerdicts(JsonField.of(policyVerdicts))

            /**
             * Sets [Builder.policyVerdicts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.policyVerdicts] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun policyVerdicts(policyVerdicts: JsonField<List<String>>) = apply {
                this.policyVerdicts = policyVerdicts.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [policyVerdicts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPolicyVerdict(policyVerdict: String) = apply {
                policyVerdicts =
                    (policyVerdicts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("policyVerdicts", it).add(policyVerdict)
                    }
            }

            fun protocols(protocols: List<String>) = protocols(JsonField.of(protocols))

            /**
             * Sets [Builder.protocols] to an arbitrary JSON value.
             *
             * You should usually call [Builder.protocols] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun protocols(protocols: JsonField<List<String>>) = apply {
                this.protocols = protocols.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [protocols].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProtocol(protocol: String) = apply {
                protocols =
                    (protocols ?: JsonField.of(mutableListOf())).also {
                        checkKnown("protocols", it).add(protocol)
                    }
            }

            fun search(search: String) = search(JsonField.of(search))

            /**
             * Sets [Builder.search] to an arbitrary JSON value.
             *
             * You should usually call [Builder.search] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun search(search: JsonField<String>) = apply { this.search = search }

            fun servicePorts(servicePorts: List<Long>) = servicePorts(JsonField.of(servicePorts))

            /**
             * Sets [Builder.servicePorts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.servicePorts] with a well-typed `List<Long>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun servicePorts(servicePorts: JsonField<List<Long>>) = apply {
                this.servicePorts = servicePorts.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [servicePorts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addServicePort(servicePort: Long) = apply {
                servicePorts =
                    (servicePorts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("servicePorts", it).add(servicePort)
                    }
            }

            fun since(since: String) = since(JsonField.of(since))

            /**
             * Sets [Builder.since] to an arbitrary JSON value.
             *
             * You should usually call [Builder.since] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun since(since: JsonField<String>) = apply { this.since = since }

            fun sources(sources: List<String>) = sources(JsonField.of(sources))

            /**
             * Sets [Builder.sources] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sources] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sources(sources: JsonField<List<String>>) = apply {
                this.sources = sources.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [sources].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSource(source: String) = apply {
                sources =
                    (sources ?: JsonField.of(mutableListOf())).also {
                        checkKnown("sources", it).add(source)
                    }
            }

            fun to(to: OffsetDateTime) = to(JsonField.of(to))

            /**
             * Sets [Builder.to] to an arbitrary JSON value.
             *
             * You should usually call [Builder.to] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun to(to: JsonField<OffsetDateTime>) = apply { this.to = to }

            fun visibility(visibility: List<String>) = visibility(JsonField.of(visibility))

            /**
             * Sets [Builder.visibility] to an arbitrary JSON value.
             *
             * You should usually call [Builder.visibility] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun visibility(visibility: JsonField<List<String>>) = apply {
                this.visibility = visibility.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.visibility].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addVisibility(visibility: String) = apply {
                this.visibility =
                    (this.visibility ?: JsonField.of(mutableListOf())).also {
                        checkKnown("visibility", it).add(visibility)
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
             */
            fun build(): Body =
                Body(
                    (authVerdicts ?: JsonMissing.of()).map { it.toImmutable() },
                    cursor,
                    destination,
                    (destinationPorts ?: JsonMissing.of()).map { it.toImmutable() },
                    (directions ?: JsonMissing.of()).map { it.toImmutable() },
                    from,
                    (httpStatuses ?: JsonMissing.of()).map { it.toImmutable() },
                    (methods ?: JsonMissing.of()).map { it.toImmutable() },
                    (outcomes ?: JsonMissing.of()).map { it.toImmutable() },
                    pageSize,
                    parentActivityId,
                    (policyVerdicts ?: JsonMissing.of()).map { it.toImmutable() },
                    (protocols ?: JsonMissing.of()).map { it.toImmutable() },
                    search,
                    (servicePorts ?: JsonMissing.of()).map { it.toImmutable() },
                    since,
                    (sources ?: JsonMissing.of()).map { it.toImmutable() },
                    to,
                    (visibility ?: JsonMissing.of()).map { it.toImmutable() },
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

            authVerdicts()
            cursor()
            destination()
            destinationPorts()
            directions()
            from()
            httpStatuses()
            methods()
            outcomes()
            pageSize()
            parentActivityId()
            policyVerdicts()
            protocols()
            search()
            servicePorts()
            since()
            sources()
            to()
            visibility()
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
            (authVerdicts.asKnown().getOrNull()?.size ?: 0) +
                (if (cursor.asKnown().isPresent) 1 else 0) +
                (if (destination.asKnown().isPresent) 1 else 0) +
                (destinationPorts.asKnown().getOrNull()?.size ?: 0) +
                (directions.asKnown().getOrNull()?.size ?: 0) +
                (if (from.asKnown().isPresent) 1 else 0) +
                (httpStatuses.asKnown().getOrNull()?.size ?: 0) +
                (methods.asKnown().getOrNull()?.size ?: 0) +
                (outcomes.asKnown().getOrNull()?.size ?: 0) +
                (if (pageSize.asKnown().isPresent) 1 else 0) +
                (if (parentActivityId.asKnown().isPresent) 1 else 0) +
                (policyVerdicts.asKnown().getOrNull()?.size ?: 0) +
                (protocols.asKnown().getOrNull()?.size ?: 0) +
                (if (search.asKnown().isPresent) 1 else 0) +
                (servicePorts.asKnown().getOrNull()?.size ?: 0) +
                (if (since.asKnown().isPresent) 1 else 0) +
                (sources.asKnown().getOrNull()?.size ?: 0) +
                (if (to.asKnown().isPresent) 1 else 0) +
                (visibility.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                authVerdicts == other.authVerdicts &&
                cursor == other.cursor &&
                destination == other.destination &&
                destinationPorts == other.destinationPorts &&
                directions == other.directions &&
                from == other.from &&
                httpStatuses == other.httpStatuses &&
                methods == other.methods &&
                outcomes == other.outcomes &&
                pageSize == other.pageSize &&
                parentActivityId == other.parentActivityId &&
                policyVerdicts == other.policyVerdicts &&
                protocols == other.protocols &&
                search == other.search &&
                servicePorts == other.servicePorts &&
                since == other.since &&
                sources == other.sources &&
                to == other.to &&
                visibility == other.visibility &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                authVerdicts,
                cursor,
                destination,
                destinationPorts,
                directions,
                from,
                httpStatuses,
                methods,
                outcomes,
                pageSize,
                parentActivityId,
                policyVerdicts,
                protocols,
                search,
                servicePorts,
                since,
                sources,
                to,
                visibility,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{authVerdicts=$authVerdicts, cursor=$cursor, destination=$destination, destinationPorts=$destinationPorts, directions=$directions, from=$from, httpStatuses=$httpStatuses, methods=$methods, outcomes=$outcomes, pageSize=$pageSize, parentActivityId=$parentActivityId, policyVerdicts=$policyVerdicts, protocols=$protocols, search=$search, servicePorts=$servicePorts, since=$since, sources=$sources, to=$to, visibility=$visibility, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NetworkLogQueryParams &&
            sandboxId == other.sandboxId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sandboxId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "NetworkLogQueryParams{sandboxId=$sandboxId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
