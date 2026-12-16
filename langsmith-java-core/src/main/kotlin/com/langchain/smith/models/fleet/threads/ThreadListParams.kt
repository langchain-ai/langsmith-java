// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.fasterxml.jackson.annotation.JsonCreator
import com.langchain.smith.core.Enum
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.Params
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Returns one page of the caller's recent non-test threads, ordered by latest conversation
 * activity. Omit `agent_id` to list across all of the caller's agents (an inbox); pass it to scope
 * to a single agent. Results are always limited to threads owned by the caller. Returns a slim
 * summary per thread without full LangGraph thread state.
 *
 * Sort order is fixed to recency descending — `state_updated_at` desc nulls last, then `updated_at`
 * desc nulls last, then `created_at` desc. By default only non-test threads are returned
 * (`test_run=false`); pass `test_run=true` to list test-run threads instead. Pagination is
 * cursor-based; pass `next_cursor` from the previous response to fetch the next page.
 *
 * Each thread's `title` is sourced from `metadata.thread_title` (fallback
 * `metadata.first_message_preview`) and `last_message` from `metadata.last_message_preview`, both
 * written by the agent runtime at the end of each turn and lazily backfilled on thread open.
 * Neither requires reading `values`, keeping the list query cheap.
 *
 * Note: `is_pinned` is supported as a temporary filter while pinning lives in metadata; it will be
 * removed once pinning becomes a first-class field.
 */
class ThreadListParams
private constructor(
    private val agentId: String?,
    private val cursor: String?,
    private val include: List<Include>?,
    private val isPinned: Boolean?,
    private val pageSize: Long?,
    private val status: Status?,
    private val testRun: Boolean?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Agent UUID. Omit to list the caller's threads across all their agents. */
    fun agentId(): Optional<String> = Optional.ofNullable(agentId)

    /** Opaque pagination cursor returned by the previous list call. */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /**
     * Comma-separated relations to include. `agent` adds the current agent id and name.
     * `last_message` is deprecated and accepted for backward compatibility; last_message is always
     * returned when available.
     */
    fun include(): Optional<List<Include>> = Optional.ofNullable(include)

    /** Filter by pinned state. Temporary; will be removed once pinning is first-class. */
    fun isPinned(): Optional<Boolean> = Optional.ofNullable(isPinned)

    /** Items per page (1-100). Default 20. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Filter to a single thread status. */
    fun status(): Optional<Status> = Optional.ofNullable(status)

    /** Return test-run threads instead of non-test threads. Default false. */
    fun testRun(): Optional<Boolean> = Optional.ofNullable(testRun)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ThreadListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ThreadListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ThreadListParams]. */
    class Builder internal constructor() {

        private var agentId: String? = null
        private var cursor: String? = null
        private var include: MutableList<Include>? = null
        private var isPinned: Boolean? = null
        private var pageSize: Long? = null
        private var status: Status? = null
        private var testRun: Boolean? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(threadListParams: ThreadListParams) = apply {
            agentId = threadListParams.agentId
            cursor = threadListParams.cursor
            include = threadListParams.include?.toMutableList()
            isPinned = threadListParams.isPinned
            pageSize = threadListParams.pageSize
            status = threadListParams.status
            testRun = threadListParams.testRun
            additionalHeaders = threadListParams.additionalHeaders.toBuilder()
            additionalQueryParams = threadListParams.additionalQueryParams.toBuilder()
        }

        /** Agent UUID. Omit to list the caller's threads across all their agents. */
        fun agentId(agentId: String?) = apply { this.agentId = agentId }

        /** Alias for calling [Builder.agentId] with `agentId.orElse(null)`. */
        fun agentId(agentId: Optional<String>) = agentId(agentId.getOrNull())

        /** Opaque pagination cursor returned by the previous list call. */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /**
         * Comma-separated relations to include. `agent` adds the current agent id and name.
         * `last_message` is deprecated and accepted for backward compatibility; last_message is
         * always returned when available.
         */
        fun include(include: List<Include>?) = apply { this.include = include?.toMutableList() }

        /** Alias for calling [Builder.include] with `include.orElse(null)`. */
        fun include(include: Optional<List<Include>>) = include(include.getOrNull())

        /**
         * Adds a single [Include] to [Builder.include].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addInclude(include: Include) = apply {
            this.include = (this.include ?: mutableListOf()).apply { add(include) }
        }

        /** Filter by pinned state. Temporary; will be removed once pinning is first-class. */
        fun isPinned(isPinned: Boolean?) = apply { this.isPinned = isPinned }

        /**
         * Alias for [Builder.isPinned].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isPinned(isPinned: Boolean) = isPinned(isPinned as Boolean?)

        /** Alias for calling [Builder.isPinned] with `isPinned.orElse(null)`. */
        fun isPinned(isPinned: Optional<Boolean>) = isPinned(isPinned.getOrNull())

        /** Items per page (1-100). Default 20. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** Filter to a single thread status. */
        fun status(status: Status?) = apply { this.status = status }

        /** Alias for calling [Builder.status] with `status.orElse(null)`. */
        fun status(status: Optional<Status>) = status(status.getOrNull())

        /** Return test-run threads instead of non-test threads. Default false. */
        fun testRun(testRun: Boolean?) = apply { this.testRun = testRun }

        /**
         * Alias for [Builder.testRun].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun testRun(testRun: Boolean) = testRun(testRun as Boolean?)

        /** Alias for calling [Builder.testRun] with `testRun.orElse(null)`. */
        fun testRun(testRun: Optional<Boolean>) = testRun(testRun.getOrNull())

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
         * Returns an immutable instance of [ThreadListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ThreadListParams =
            ThreadListParams(
                agentId,
                cursor,
                include?.toImmutable(),
                isPinned,
                pageSize,
                status,
                testRun,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                agentId?.let { put("agent_id", it) }
                cursor?.let { put("cursor", it) }
                include?.forEach { put("include", it.toString()) }
                isPinned?.let { put("is_pinned", it.toString()) }
                pageSize?.let { put("page_size", it.toString()) }
                status?.let { put("status", it.toString()) }
                testRun?.let { put("test_run", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    class Include @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val AGENT = of("agent")

            @JvmField val LAST_MESSAGE = of("last_message")

            @JvmStatic fun of(value: String) = Include(JsonField.of(value))
        }

        /** An enum containing [Include]'s known values. */
        enum class Known {
            AGENT,
            LAST_MESSAGE,
        }

        /**
         * An enum containing [Include]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Include] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AGENT,
            LAST_MESSAGE,
            /** An enum member indicating that [Include] was instantiated with an unknown value. */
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
                AGENT -> Value.AGENT
                LAST_MESSAGE -> Value.LAST_MESSAGE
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
                AGENT -> Known.AGENT
                LAST_MESSAGE -> Known.LAST_MESSAGE
                else -> throw LangChainInvalidDataException("Unknown Include: $value")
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
        fun validate(): Include = apply {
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

            return other is Include && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Filter to a single thread status. */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val IDLE = of("idle")

            @JvmField val BUSY = of("busy")

            @JvmField val INTERRUPTED = of("interrupted")

            @JvmField val ERROR = of("error")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            IDLE,
            BUSY,
            INTERRUPTED,
            ERROR,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            IDLE,
            BUSY,
            INTERRUPTED,
            ERROR,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                IDLE -> Value.IDLE
                BUSY -> Value.BUSY
                INTERRUPTED -> Value.INTERRUPTED
                ERROR -> Value.ERROR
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
                IDLE -> Known.IDLE
                BUSY -> Known.BUSY
                INTERRUPTED -> Known.INTERRUPTED
                ERROR -> Known.ERROR
                else -> throw LangChainInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ThreadListParams &&
            agentId == other.agentId &&
            cursor == other.cursor &&
            include == other.include &&
            isPinned == other.isPinned &&
            pageSize == other.pageSize &&
            status == other.status &&
            testRun == other.testRun &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            agentId,
            cursor,
            include,
            isPinned,
            pageSize,
            status,
            testRun,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "ThreadListParams{agentId=$agentId, cursor=$cursor, include=$include, isPinned=$isPinned, pageSize=$pageSize, status=$status, testRun=$testRun, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
