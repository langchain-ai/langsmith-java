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
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class NetworkLogQueryResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val coverage: JsonField<Coverage>,
    private val items: JsonField<List<NetworkActivity>>,
    private val nextCursor: JsonField<String>,
    private val snapshotAt: JsonField<OffsetDateTime>,
    private val tailCursor: JsonField<String>,
    private val tailOverflow: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("coverage") @ExcludeMissing coverage: JsonField<Coverage> = JsonMissing.of(),
        @JsonProperty("items")
        @ExcludeMissing
        items: JsonField<List<NetworkActivity>> = JsonMissing.of(),
        @JsonProperty("next_cursor")
        @ExcludeMissing
        nextCursor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("snapshot_at")
        @ExcludeMissing
        snapshotAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("tail_cursor")
        @ExcludeMissing
        tailCursor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tail_overflow")
        @ExcludeMissing
        tailOverflow: JsonField<Boolean> = JsonMissing.of(),
    ) : this(coverage, items, nextCursor, snapshotAt, tailCursor, tailOverflow, mutableMapOf())

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun coverage(): Optional<Coverage> = coverage.getOptional("coverage")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun items(): Optional<List<NetworkActivity>> = items.getOptional("items")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nextCursor(): Optional<String> = nextCursor.getOptional("next_cursor")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun snapshotAt(): Optional<OffsetDateTime> = snapshotAt.getOptional("snapshot_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tailCursor(): Optional<String> = tailCursor.getOptional("tail_cursor")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tailOverflow(): Optional<Boolean> = tailOverflow.getOptional("tail_overflow")

    /**
     * Returns the raw JSON value of [coverage].
     *
     * Unlike [coverage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("coverage") @ExcludeMissing fun _coverage(): JsonField<Coverage> = coverage

    /**
     * Returns the raw JSON value of [items].
     *
     * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<NetworkActivity>> = items

    /**
     * Returns the raw JSON value of [nextCursor].
     *
     * Unlike [nextCursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_cursor") @ExcludeMissing fun _nextCursor(): JsonField<String> = nextCursor

    /**
     * Returns the raw JSON value of [snapshotAt].
     *
     * Unlike [snapshotAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("snapshot_at")
    @ExcludeMissing
    fun _snapshotAt(): JsonField<OffsetDateTime> = snapshotAt

    /**
     * Returns the raw JSON value of [tailCursor].
     *
     * Unlike [tailCursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tail_cursor") @ExcludeMissing fun _tailCursor(): JsonField<String> = tailCursor

    /**
     * Returns the raw JSON value of [tailOverflow].
     *
     * Unlike [tailOverflow], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tail_overflow")
    @ExcludeMissing
    fun _tailOverflow(): JsonField<Boolean> = tailOverflow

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

        /** Returns a mutable builder for constructing an instance of [NetworkLogQueryResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NetworkLogQueryResponse]. */
    class Builder internal constructor() {

        private var coverage: JsonField<Coverage> = JsonMissing.of()
        private var items: JsonField<MutableList<NetworkActivity>>? = null
        private var nextCursor: JsonField<String> = JsonMissing.of()
        private var snapshotAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var tailCursor: JsonField<String> = JsonMissing.of()
        private var tailOverflow: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(networkLogQueryResponse: NetworkLogQueryResponse) = apply {
            coverage = networkLogQueryResponse.coverage
            items = networkLogQueryResponse.items.map { it.toMutableList() }
            nextCursor = networkLogQueryResponse.nextCursor
            snapshotAt = networkLogQueryResponse.snapshotAt
            tailCursor = networkLogQueryResponse.tailCursor
            tailOverflow = networkLogQueryResponse.tailOverflow
            additionalProperties = networkLogQueryResponse.additionalProperties.toMutableMap()
        }

        fun coverage(coverage: Coverage) = coverage(JsonField.of(coverage))

        /**
         * Sets [Builder.coverage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.coverage] with a well-typed [Coverage] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun coverage(coverage: JsonField<Coverage>) = apply { this.coverage = coverage }

        fun items(items: List<NetworkActivity>) = items(JsonField.of(items))

        /**
         * Sets [Builder.items] to an arbitrary JSON value.
         *
         * You should usually call [Builder.items] with a well-typed `List<NetworkActivity>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun items(items: JsonField<List<NetworkActivity>>) = apply {
            this.items = items.map { it.toMutableList() }
        }

        /**
         * Adds a single [NetworkActivity] to [items].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addItem(item: NetworkActivity) = apply {
            items =
                (items ?: JsonField.of(mutableListOf())).also { checkKnown("items", it).add(item) }
        }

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

        fun snapshotAt(snapshotAt: OffsetDateTime) = snapshotAt(JsonField.of(snapshotAt))

        /**
         * Sets [Builder.snapshotAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.snapshotAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun snapshotAt(snapshotAt: JsonField<OffsetDateTime>) = apply {
            this.snapshotAt = snapshotAt
        }

        fun tailCursor(tailCursor: String) = tailCursor(JsonField.of(tailCursor))

        /**
         * Sets [Builder.tailCursor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tailCursor] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tailCursor(tailCursor: JsonField<String>) = apply { this.tailCursor = tailCursor }

        fun tailOverflow(tailOverflow: Boolean) = tailOverflow(JsonField.of(tailOverflow))

        /**
         * Sets [Builder.tailOverflow] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tailOverflow] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tailOverflow(tailOverflow: JsonField<Boolean>) = apply {
            this.tailOverflow = tailOverflow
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
         * Returns an immutable instance of [NetworkLogQueryResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): NetworkLogQueryResponse =
            NetworkLogQueryResponse(
                coverage,
                (items ?: JsonMissing.of()).map { it.toImmutable() },
                nextCursor,
                snapshotAt,
                tailCursor,
                tailOverflow,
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
    fun validate(): NetworkLogQueryResponse = apply {
        if (validated) {
            return@apply
        }

        coverage().ifPresent { it.validate() }
        items().ifPresent { it.forEach { it.validate() } }
        nextCursor()
        snapshotAt()
        tailCursor()
        tailOverflow()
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
        (coverage.asKnown().getOrNull()?.validity() ?: 0) +
            (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (nextCursor.asKnown().isPresent) 1 else 0) +
            (if (snapshotAt.asKnown().isPresent) 1 else 0) +
            (if (tailCursor.asKnown().isPresent) 1 else 0) +
            (if (tailOverflow.asKnown().isPresent) 1 else 0)

    class Coverage
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val acknowledgedDropped: JsonField<String>,
        private val reason: JsonField<String>,
        private val registeredSources: JsonField<List<String>>,
        private val retentionTruncated: JsonField<Boolean>,
        private val state: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("acknowledged_dropped")
            @ExcludeMissing
            acknowledgedDropped: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
            @JsonProperty("registered_sources")
            @ExcludeMissing
            registeredSources: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("retention_truncated")
            @ExcludeMissing
            retentionTruncated: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("state") @ExcludeMissing state: JsonField<String> = JsonMissing.of(),
        ) : this(
            acknowledgedDropped,
            reason,
            registeredSources,
            retentionTruncated,
            state,
            mutableMapOf(),
        )

        /**
         * This is persisted loss disposition only, not every missing observation.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun acknowledgedDropped(): Optional<String> =
            acknowledgedDropped.getOptional("acknowledged_dropped")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun reason(): Optional<String> = reason.getOptional("reason")

        /**
         * Registration does not establish that a source is healthy or complete.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun registeredSources(): Optional<List<String>> =
            registeredSources.getOptional("registered_sources")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun retentionTruncated(): Optional<Boolean> =
            retentionTruncated.getOptional("retention_truncated")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun state(): Optional<String> = state.getOptional("state")

        /**
         * Returns the raw JSON value of [acknowledgedDropped].
         *
         * Unlike [acknowledgedDropped], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("acknowledged_dropped")
        @ExcludeMissing
        fun _acknowledgedDropped(): JsonField<String> = acknowledgedDropped

        /**
         * Returns the raw JSON value of [reason].
         *
         * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

        /**
         * Returns the raw JSON value of [registeredSources].
         *
         * Unlike [registeredSources], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("registered_sources")
        @ExcludeMissing
        fun _registeredSources(): JsonField<List<String>> = registeredSources

        /**
         * Returns the raw JSON value of [retentionTruncated].
         *
         * Unlike [retentionTruncated], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("retention_truncated")
        @ExcludeMissing
        fun _retentionTruncated(): JsonField<Boolean> = retentionTruncated

        /**
         * Returns the raw JSON value of [state].
         *
         * Unlike [state], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("state") @ExcludeMissing fun _state(): JsonField<String> = state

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

            /** Returns a mutable builder for constructing an instance of [Coverage]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Coverage]. */
        class Builder internal constructor() {

            private var acknowledgedDropped: JsonField<String> = JsonMissing.of()
            private var reason: JsonField<String> = JsonMissing.of()
            private var registeredSources: JsonField<MutableList<String>>? = null
            private var retentionTruncated: JsonField<Boolean> = JsonMissing.of()
            private var state: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(coverage: Coverage) = apply {
                acknowledgedDropped = coverage.acknowledgedDropped
                reason = coverage.reason
                registeredSources = coverage.registeredSources.map { it.toMutableList() }
                retentionTruncated = coverage.retentionTruncated
                state = coverage.state
                additionalProperties = coverage.additionalProperties.toMutableMap()
            }

            /** This is persisted loss disposition only, not every missing observation. */
            fun acknowledgedDropped(acknowledgedDropped: String) =
                acknowledgedDropped(JsonField.of(acknowledgedDropped))

            /**
             * Sets [Builder.acknowledgedDropped] to an arbitrary JSON value.
             *
             * You should usually call [Builder.acknowledgedDropped] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun acknowledgedDropped(acknowledgedDropped: JsonField<String>) = apply {
                this.acknowledgedDropped = acknowledgedDropped
            }

            fun reason(reason: String) = reason(JsonField.of(reason))

            /**
             * Sets [Builder.reason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reason] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reason(reason: JsonField<String>) = apply { this.reason = reason }

            /** Registration does not establish that a source is healthy or complete. */
            fun registeredSources(registeredSources: List<String>) =
                registeredSources(JsonField.of(registeredSources))

            /**
             * Sets [Builder.registeredSources] to an arbitrary JSON value.
             *
             * You should usually call [Builder.registeredSources] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun registeredSources(registeredSources: JsonField<List<String>>) = apply {
                this.registeredSources = registeredSources.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [registeredSources].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRegisteredSource(registeredSource: String) = apply {
                registeredSources =
                    (registeredSources ?: JsonField.of(mutableListOf())).also {
                        checkKnown("registeredSources", it).add(registeredSource)
                    }
            }

            fun retentionTruncated(retentionTruncated: Boolean) =
                retentionTruncated(JsonField.of(retentionTruncated))

            /**
             * Sets [Builder.retentionTruncated] to an arbitrary JSON value.
             *
             * You should usually call [Builder.retentionTruncated] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun retentionTruncated(retentionTruncated: JsonField<Boolean>) = apply {
                this.retentionTruncated = retentionTruncated
            }

            fun state(state: String) = state(JsonField.of(state))

            /**
             * Sets [Builder.state] to an arbitrary JSON value.
             *
             * You should usually call [Builder.state] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun state(state: JsonField<String>) = apply { this.state = state }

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
             * Returns an immutable instance of [Coverage].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Coverage =
                Coverage(
                    acknowledgedDropped,
                    reason,
                    (registeredSources ?: JsonMissing.of()).map { it.toImmutable() },
                    retentionTruncated,
                    state,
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
        fun validate(): Coverage = apply {
            if (validated) {
                return@apply
            }

            acknowledgedDropped()
            reason()
            registeredSources()
            retentionTruncated()
            state()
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
            (if (acknowledgedDropped.asKnown().isPresent) 1 else 0) +
                (if (reason.asKnown().isPresent) 1 else 0) +
                (registeredSources.asKnown().getOrNull()?.size ?: 0) +
                (if (retentionTruncated.asKnown().isPresent) 1 else 0) +
                (if (state.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Coverage &&
                acknowledgedDropped == other.acknowledgedDropped &&
                reason == other.reason &&
                registeredSources == other.registeredSources &&
                retentionTruncated == other.retentionTruncated &&
                state == other.state &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                acknowledgedDropped,
                reason,
                registeredSources,
                retentionTruncated,
                state,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Coverage{acknowledgedDropped=$acknowledgedDropped, reason=$reason, registeredSources=$registeredSources, retentionTruncated=$retentionTruncated, state=$state, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NetworkLogQueryResponse &&
            coverage == other.coverage &&
            items == other.items &&
            nextCursor == other.nextCursor &&
            snapshotAt == other.snapshotAt &&
            tailCursor == other.tailCursor &&
            tailOverflow == other.tailOverflow &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            coverage,
            items,
            nextCursor,
            snapshotAt,
            tailCursor,
            tailOverflow,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "NetworkLogQueryResponse{coverage=$coverage, items=$items, nextCursor=$nextCursor, snapshotAt=$snapshotAt, tailCursor=$tailCursor, tailOverflow=$tailOverflow, additionalProperties=$additionalProperties}"
}
