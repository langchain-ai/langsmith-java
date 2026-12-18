// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.runs.users

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.Enum
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class UserQueryResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val isPartial: JsonField<Boolean>,
    private val items: JsonField<List<Item>>,
    private val nextCursor: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("is_partial")
        @ExcludeMissing
        isPartial: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("items") @ExcludeMissing items: JsonField<List<Item>> = JsonMissing.of(),
        @JsonProperty("next_cursor")
        @ExcludeMissing
        nextCursor: JsonField<String> = JsonMissing.of(),
    ) : this(isPartial, items, nextCursor, mutableMapOf())

    /**
     * IsPartial is true when discovery reaches its work limit before filling the requested page. A
     * full page can have is_partial=false and a non-null next_cursor. Always use next_cursor to
     * determine whether to continue, including after an empty partial page. Available statistics
     * for returned users cover the entire requested window. Missing statistics are indicated by
     * each user's stats_status, not is_partial.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun isPartial(): Boolean = isPartial.getRequired("is_partial")

    /**
     * Users on this page, most recently active first.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun items(): List<Item> = items.getRequired("items")

    /**
     * Cursor for the next page, or null when there are no more users.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nextCursor(): Optional<String> = nextCursor.getOptional("next_cursor")

    /**
     * Returns the raw JSON value of [isPartial].
     *
     * Unlike [isPartial], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_partial") @ExcludeMissing fun _isPartial(): JsonField<Boolean> = isPartial

    /**
     * Returns the raw JSON value of [items].
     *
     * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<Item>> = items

    /**
     * Returns the raw JSON value of [nextCursor].
     *
     * Unlike [nextCursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_cursor") @ExcludeMissing fun _nextCursor(): JsonField<String> = nextCursor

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
         * Returns a mutable builder for constructing an instance of [UserQueryResponse].
         *
         * The following fields are required:
         * ```java
         * .isPartial()
         * .items()
         * .nextCursor()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UserQueryResponse]. */
    class Builder internal constructor() {

        private var isPartial: JsonField<Boolean>? = null
        private var items: JsonField<MutableList<Item>>? = null
        private var nextCursor: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(userQueryResponse: UserQueryResponse) = apply {
            isPartial = userQueryResponse.isPartial
            items = userQueryResponse.items.map { it.toMutableList() }
            nextCursor = userQueryResponse.nextCursor
            additionalProperties = userQueryResponse.additionalProperties.toMutableMap()
        }

        /**
         * IsPartial is true when discovery reaches its work limit before filling the requested
         * page. A full page can have is_partial=false and a non-null next_cursor. Always use
         * next_cursor to determine whether to continue, including after an empty partial page.
         * Available statistics for returned users cover the entire requested window. Missing
         * statistics are indicated by each user's stats_status, not is_partial.
         */
        fun isPartial(isPartial: Boolean) = isPartial(JsonField.of(isPartial))

        /**
         * Sets [Builder.isPartial] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPartial] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isPartial(isPartial: JsonField<Boolean>) = apply { this.isPartial = isPartial }

        /** Users on this page, most recently active first. */
        fun items(items: List<Item>) = items(JsonField.of(items))

        /**
         * Sets [Builder.items] to an arbitrary JSON value.
         *
         * You should usually call [Builder.items] with a well-typed `List<Item>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun items(items: JsonField<List<Item>>) = apply {
            this.items = items.map { it.toMutableList() }
        }

        /**
         * Adds a single [Item] to [items].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addItem(item: Item) = apply {
            items =
                (items ?: JsonField.of(mutableListOf())).also { checkKnown("items", it).add(item) }
        }

        /** Cursor for the next page, or null when there are no more users. */
        fun nextCursor(nextCursor: String?) = nextCursor(JsonField.ofNullable(nextCursor))

        /** Alias for calling [Builder.nextCursor] with `nextCursor.orElse(null)`. */
        fun nextCursor(nextCursor: Optional<String>) = nextCursor(nextCursor.getOrNull())

        /**
         * Sets [Builder.nextCursor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nextCursor] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun nextCursor(nextCursor: JsonField<String>) = apply { this.nextCursor = nextCursor }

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
         * Returns an immutable instance of [UserQueryResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .isPartial()
         * .items()
         * .nextCursor()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UserQueryResponse =
            UserQueryResponse(
                checkRequired("isPartial", isPartial),
                checkRequired("items", items).map { it.toImmutable() },
                checkRequired("nextCursor", nextCursor),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws LangChainInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): UserQueryResponse = apply {
        if (validated) {
            return@apply
        }

        isPartial()
        items().forEach { it.validate() }
        nextCursor()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (isPartial.asKnown().isPresent) 1 else 0) +
            (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (nextCursor.asKnown().isPresent) 1 else 0)

    class Item
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val errorCount: JsonField<Long>,
        private val lastSeen: JsonField<OffsetDateTime>,
        private val statsStatus: JsonField<StatsStatus>,
        private val traceCount: JsonField<Long>,
        private val userId: JsonField<String>,
        private val errorRate: JsonField<Double>,
        private val latencyP50Seconds: JsonField<Double>,
        private val latencyP99Seconds: JsonField<Double>,
        private val totalCost: JsonField<Double>,
        private val totalTokens: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("error_count")
            @ExcludeMissing
            errorCount: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("last_seen")
            @ExcludeMissing
            lastSeen: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("stats_status")
            @ExcludeMissing
            statsStatus: JsonField<StatsStatus> = JsonMissing.of(),
            @JsonProperty("trace_count")
            @ExcludeMissing
            traceCount: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("user_id") @ExcludeMissing userId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("error_rate")
            @ExcludeMissing
            errorRate: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("latency_p50_seconds")
            @ExcludeMissing
            latencyP50Seconds: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("latency_p99_seconds")
            @ExcludeMissing
            latencyP99Seconds: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("total_cost")
            @ExcludeMissing
            totalCost: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("total_tokens")
            @ExcludeMissing
            totalTokens: JsonField<Long> = JsonMissing.of(),
        ) : this(
            errorCount,
            lastSeen,
            statsStatus,
            traceCount,
            userId,
            errorRate,
            latencyP50Seconds,
            latencyP99Seconds,
            totalCost,
            totalTokens,
            mutableMapOf(),
        )

        /**
         * Number of finished root runs that failed. Null while statistics are pending, or when no
         * error rate is available.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun errorCount(): Optional<Long> = errorCount.getOptional("error_count")

        /**
         * Latest start time among matching root runs.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun lastSeen(): OffsetDateTime = lastSeen.getRequired("last_seen")

        /**
         * Whether statistics were returned: pending when none are available yet, or ready when they
         * were returned. Ready statistics may still lag recent activity. Query again with the same
         * activity window and filters to retrieve statistics that were pending.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun statsStatus(): StatsStatus = statsStatus.getRequired("stats_status")

        /**
         * Number of finished root runs; runs that have not finished are not counted. Null while
         * statistics are pending.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceCount(): Optional<Long> = traceCount.getOptional("trace_count")

        /**
         * Application-defined user identity from a root run's metadata.user_id, returned as a
         * string. Values need not be UUIDs.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun userId(): String = userId.getRequired("user_id")

        /**
         * Fraction of finished root runs that failed, from 0 to 1. Omitted while statistics are
         * pending or when the user has no finished root runs.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun errorRate(): Optional<Double> = errorRate.getOptional("error_rate")

        /**
         * Median latency of the user's root runs, in seconds. Omitted while statistics are pending
         * or when unavailable.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun latencyP50Seconds(): Optional<Double> =
            latencyP50Seconds.getOptional("latency_p50_seconds")

        /**
         * 99th percentile latency of the user's root runs, in seconds. Omitted while statistics are
         * pending or when unavailable.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun latencyP99Seconds(): Optional<Double> =
            latencyP99Seconds.getOptional("latency_p99_seconds")

        /**
         * Total cost in US dollars of the same runs as total_tokens. Omitted while statistics are
         * pending or when unavailable.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun totalCost(): Optional<Double> = totalCost.getOptional("total_cost")

        /**
         * Total tokens of the window's runs that carry this user's metadata.user_id. That is not
         * the total for the user's traces: a run tagged with a different user is not counted here,
         * and an untagged run counts for no user at all. Omitted while statistics are pending.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun totalTokens(): Optional<Long> = totalTokens.getOptional("total_tokens")

        /**
         * Returns the raw JSON value of [errorCount].
         *
         * Unlike [errorCount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("error_count") @ExcludeMissing fun _errorCount(): JsonField<Long> = errorCount

        /**
         * Returns the raw JSON value of [lastSeen].
         *
         * Unlike [lastSeen], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("last_seen")
        @ExcludeMissing
        fun _lastSeen(): JsonField<OffsetDateTime> = lastSeen

        /**
         * Returns the raw JSON value of [statsStatus].
         *
         * Unlike [statsStatus], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stats_status")
        @ExcludeMissing
        fun _statsStatus(): JsonField<StatsStatus> = statsStatus

        /**
         * Returns the raw JSON value of [traceCount].
         *
         * Unlike [traceCount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("trace_count") @ExcludeMissing fun _traceCount(): JsonField<Long> = traceCount

        /**
         * Returns the raw JSON value of [userId].
         *
         * Unlike [userId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

        /**
         * Returns the raw JSON value of [errorRate].
         *
         * Unlike [errorRate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("error_rate") @ExcludeMissing fun _errorRate(): JsonField<Double> = errorRate

        /**
         * Returns the raw JSON value of [latencyP50Seconds].
         *
         * Unlike [latencyP50Seconds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("latency_p50_seconds")
        @ExcludeMissing
        fun _latencyP50Seconds(): JsonField<Double> = latencyP50Seconds

        /**
         * Returns the raw JSON value of [latencyP99Seconds].
         *
         * Unlike [latencyP99Seconds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("latency_p99_seconds")
        @ExcludeMissing
        fun _latencyP99Seconds(): JsonField<Double> = latencyP99Seconds

        /**
         * Returns the raw JSON value of [totalCost].
         *
         * Unlike [totalCost], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("total_cost") @ExcludeMissing fun _totalCost(): JsonField<Double> = totalCost

        /**
         * Returns the raw JSON value of [totalTokens].
         *
         * Unlike [totalTokens], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("total_tokens")
        @ExcludeMissing
        fun _totalTokens(): JsonField<Long> = totalTokens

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
             * Returns a mutable builder for constructing an instance of [Item].
             *
             * The following fields are required:
             * ```java
             * .errorCount()
             * .lastSeen()
             * .statsStatus()
             * .traceCount()
             * .userId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Item]. */
        class Builder internal constructor() {

            private var errorCount: JsonField<Long>? = null
            private var lastSeen: JsonField<OffsetDateTime>? = null
            private var statsStatus: JsonField<StatsStatus>? = null
            private var traceCount: JsonField<Long>? = null
            private var userId: JsonField<String>? = null
            private var errorRate: JsonField<Double> = JsonMissing.of()
            private var latencyP50Seconds: JsonField<Double> = JsonMissing.of()
            private var latencyP99Seconds: JsonField<Double> = JsonMissing.of()
            private var totalCost: JsonField<Double> = JsonMissing.of()
            private var totalTokens: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(item: Item) = apply {
                errorCount = item.errorCount
                lastSeen = item.lastSeen
                statsStatus = item.statsStatus
                traceCount = item.traceCount
                userId = item.userId
                errorRate = item.errorRate
                latencyP50Seconds = item.latencyP50Seconds
                latencyP99Seconds = item.latencyP99Seconds
                totalCost = item.totalCost
                totalTokens = item.totalTokens
                additionalProperties = item.additionalProperties.toMutableMap()
            }

            /**
             * Number of finished root runs that failed. Null while statistics are pending, or when
             * no error rate is available.
             */
            fun errorCount(errorCount: Long?) = errorCount(JsonField.ofNullable(errorCount))

            /**
             * Alias for [Builder.errorCount].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun errorCount(errorCount: Long) = errorCount(errorCount as Long?)

            /** Alias for calling [Builder.errorCount] with `errorCount.orElse(null)`. */
            fun errorCount(errorCount: Optional<Long>) = errorCount(errorCount.getOrNull())

            /**
             * Sets [Builder.errorCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.errorCount] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun errorCount(errorCount: JsonField<Long>) = apply { this.errorCount = errorCount }

            /** Latest start time among matching root runs. */
            fun lastSeen(lastSeen: OffsetDateTime) = lastSeen(JsonField.of(lastSeen))

            /**
             * Sets [Builder.lastSeen] to an arbitrary JSON value.
             *
             * You should usually call [Builder.lastSeen] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun lastSeen(lastSeen: JsonField<OffsetDateTime>) = apply { this.lastSeen = lastSeen }

            /**
             * Whether statistics were returned: pending when none are available yet, or ready when
             * they were returned. Ready statistics may still lag recent activity. Query again with
             * the same activity window and filters to retrieve statistics that were pending.
             */
            fun statsStatus(statsStatus: StatsStatus) = statsStatus(JsonField.of(statsStatus))

            /**
             * Sets [Builder.statsStatus] to an arbitrary JSON value.
             *
             * You should usually call [Builder.statsStatus] with a well-typed [StatsStatus] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun statsStatus(statsStatus: JsonField<StatsStatus>) = apply {
                this.statsStatus = statsStatus
            }

            /**
             * Number of finished root runs; runs that have not finished are not counted. Null while
             * statistics are pending.
             */
            fun traceCount(traceCount: Long?) = traceCount(JsonField.ofNullable(traceCount))

            /**
             * Alias for [Builder.traceCount].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun traceCount(traceCount: Long) = traceCount(traceCount as Long?)

            /** Alias for calling [Builder.traceCount] with `traceCount.orElse(null)`. */
            fun traceCount(traceCount: Optional<Long>) = traceCount(traceCount.getOrNull())

            /**
             * Sets [Builder.traceCount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceCount] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun traceCount(traceCount: JsonField<Long>) = apply { this.traceCount = traceCount }

            /**
             * Application-defined user identity from a root run's metadata.user_id, returned as a
             * string. Values need not be UUIDs.
             */
            fun userId(userId: String) = userId(JsonField.of(userId))

            /**
             * Sets [Builder.userId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun userId(userId: JsonField<String>) = apply { this.userId = userId }

            /**
             * Fraction of finished root runs that failed, from 0 to 1. Omitted while statistics are
             * pending or when the user has no finished root runs.
             */
            fun errorRate(errorRate: Double) = errorRate(JsonField.of(errorRate))

            /**
             * Sets [Builder.errorRate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.errorRate] with a well-typed [Double] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun errorRate(errorRate: JsonField<Double>) = apply { this.errorRate = errorRate }

            /**
             * Median latency of the user's root runs, in seconds. Omitted while statistics are
             * pending or when unavailable.
             */
            fun latencyP50Seconds(latencyP50Seconds: Double) =
                latencyP50Seconds(JsonField.of(latencyP50Seconds))

            /**
             * Sets [Builder.latencyP50Seconds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.latencyP50Seconds] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun latencyP50Seconds(latencyP50Seconds: JsonField<Double>) = apply {
                this.latencyP50Seconds = latencyP50Seconds
            }

            /**
             * 99th percentile latency of the user's root runs, in seconds. Omitted while statistics
             * are pending or when unavailable.
             */
            fun latencyP99Seconds(latencyP99Seconds: Double) =
                latencyP99Seconds(JsonField.of(latencyP99Seconds))

            /**
             * Sets [Builder.latencyP99Seconds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.latencyP99Seconds] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun latencyP99Seconds(latencyP99Seconds: JsonField<Double>) = apply {
                this.latencyP99Seconds = latencyP99Seconds
            }

            /**
             * Total cost in US dollars of the same runs as total_tokens. Omitted while statistics
             * are pending or when unavailable.
             */
            fun totalCost(totalCost: Double) = totalCost(JsonField.of(totalCost))

            /**
             * Sets [Builder.totalCost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.totalCost] with a well-typed [Double] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun totalCost(totalCost: JsonField<Double>) = apply { this.totalCost = totalCost }

            /**
             * Total tokens of the window's runs that carry this user's metadata.user_id. That is
             * not the total for the user's traces: a run tagged with a different user is not
             * counted here, and an untagged run counts for no user at all. Omitted while statistics
             * are pending.
             */
            fun totalTokens(totalTokens: Long) = totalTokens(JsonField.of(totalTokens))

            /**
             * Sets [Builder.totalTokens] to an arbitrary JSON value.
             *
             * You should usually call [Builder.totalTokens] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun totalTokens(totalTokens: JsonField<Long>) = apply { this.totalTokens = totalTokens }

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
             * Returns an immutable instance of [Item].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .errorCount()
             * .lastSeen()
             * .statsStatus()
             * .traceCount()
             * .userId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Item =
                Item(
                    checkRequired("errorCount", errorCount),
                    checkRequired("lastSeen", lastSeen),
                    checkRequired("statsStatus", statsStatus),
                    checkRequired("traceCount", traceCount),
                    checkRequired("userId", userId),
                    errorRate,
                    latencyP50Seconds,
                    latencyP99Seconds,
                    totalCost,
                    totalTokens,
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
        fun validate(): Item = apply {
            if (validated) {
                return@apply
            }

            errorCount()
            lastSeen()
            statsStatus().validate()
            traceCount()
            userId()
            errorRate()
            latencyP50Seconds()
            latencyP99Seconds()
            totalCost()
            totalTokens()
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
            (if (errorCount.asKnown().isPresent) 1 else 0) +
                (if (lastSeen.asKnown().isPresent) 1 else 0) +
                (statsStatus.asKnown().getOrNull()?.validity() ?: 0) +
                (if (traceCount.asKnown().isPresent) 1 else 0) +
                (if (userId.asKnown().isPresent) 1 else 0) +
                (if (errorRate.asKnown().isPresent) 1 else 0) +
                (if (latencyP50Seconds.asKnown().isPresent) 1 else 0) +
                (if (latencyP99Seconds.asKnown().isPresent) 1 else 0) +
                (if (totalCost.asKnown().isPresent) 1 else 0) +
                (if (totalTokens.asKnown().isPresent) 1 else 0)

        /**
         * Whether statistics were returned: pending when none are available yet, or ready when they
         * were returned. Ready statistics may still lag recent activity. Query again with the same
         * activity window and filters to retrieve statistics that were pending.
         */
        class StatsStatus @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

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

                @JvmField val PENDING = of("pending")

                @JvmField val READY = of("ready")

                @JvmStatic fun of(value: String) = StatsStatus(JsonField.of(value))
            }

            /** An enum containing [StatsStatus]'s known values. */
            enum class Known {
                PENDING,
                READY,
            }

            /**
             * An enum containing [StatsStatus]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [StatsStatus] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                PENDING,
                READY,
                /**
                 * An enum member indicating that [StatsStatus] was instantiated with an unknown
                 * value.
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
                    PENDING -> Value.PENDING
                    READY -> Value.READY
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
                    PENDING -> Known.PENDING
                    READY -> Known.READY
                    else -> throw LangChainInvalidDataException("Unknown StatsStatus: $value")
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
            fun validate(): StatsStatus = apply {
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

                return other is StatsStatus && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Item &&
                errorCount == other.errorCount &&
                lastSeen == other.lastSeen &&
                statsStatus == other.statsStatus &&
                traceCount == other.traceCount &&
                userId == other.userId &&
                errorRate == other.errorRate &&
                latencyP50Seconds == other.latencyP50Seconds &&
                latencyP99Seconds == other.latencyP99Seconds &&
                totalCost == other.totalCost &&
                totalTokens == other.totalTokens &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                errorCount,
                lastSeen,
                statsStatus,
                traceCount,
                userId,
                errorRate,
                latencyP50Seconds,
                latencyP99Seconds,
                totalCost,
                totalTokens,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Item{errorCount=$errorCount, lastSeen=$lastSeen, statsStatus=$statsStatus, traceCount=$traceCount, userId=$userId, errorRate=$errorRate, latencyP50Seconds=$latencyP50Seconds, latencyP99Seconds=$latencyP99Seconds, totalCost=$totalCost, totalTokens=$totalTokens, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserQueryResponse &&
            isPartial == other.isPartial &&
            items == other.items &&
            nextCursor == other.nextCursor &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(isPartial, items, nextCursor, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UserQueryResponse{isPartial=$isPartial, items=$items, nextCursor=$nextCursor, additionalProperties=$additionalProperties}"
}
