// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.items

import com.fasterxml.jackson.annotation.JsonCreator
import com.langchain.smith.core.Enum
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.Params
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List RUN and THREAD items in a single annotation queue for one review status section, with opaque
 * cursor pagination. Optional item_type=RUN|THREAD filters the page. Optional
 * min_start_time/max_start_time bound the item's trace start time; items with no start time are
 * excluded when either bound is set. direction=backward returns the page before the supplied
 * cursor, or the last page of the list when no cursor is given. Items in a page are always in list
 * order; use previous_cursor to keep going backward. next_cursor marks the end of the page; pass it
 * with direction=forward to get the page after it. SDK auto-paging sends next_cursor with your
 * original direction, so to page backward, call list once per page and pass previous_cursor. open,
 * waiting_on_others and needs_my_review list oldest first; needs_others_review and archived list
 * newest first, so their last page holds the oldest items. The response contains item metadata
 * only, not expanded run or thread payloads. status=open returns every open item in the queue,
 * oldest first, whoever it waits on. status=waiting_on_others returns the active items outside the
 * caller's needs_my_review, oldest first, including items dealt only to other reviewers.
 * status=archived returns items whose queue review requirements have been satisfied, not merely
 * items the caller personally marked completed.
 */
class ItemListParams
private constructor(
    private val queueId: String?,
    private val status: Status,
    private val agreement: Agreement?,
    private val cursor: String?,
    private val direction: Direction?,
    private val hasUnresolvedKeys: Boolean?,
    private val itemType: ItemType?,
    private val maxStartTime: OffsetDateTime?,
    private val minStartTime: OffsetDateTime?,
    private val pageSize: Long?,
    private val sourceRuleId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun queueId(): Optional<String> = Optional.ofNullable(queueId)

    /**
     * Review section: open, waiting_on_others, needs_my_review, needs_others_review, or archived
     */
    fun status(): Status = status

    /**
     * Only completed items whose reviewers disagreed on at least one rubric key. Returns 501 unless
     * multi-reviewer queues are on for the workspace. Requires status=archived
     */
    fun agreement(): Optional<Agreement> = Optional.ofNullable(agreement)

    /** Opaque pagination cursor */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /** Pagination direction. backward without a cursor starts from the end of the list */
    fun direction(): Optional<Direction> = Optional.ofNullable(direction)

    /**
     * true: only completed items with a disagreed rubric key that has no final answer. false: every
     * other completed item. Returns 501 unless multi-reviewer queues are on for the workspace.
     * Requires status=archived
     */
    fun hasUnresolvedKeys(): Optional<Boolean> = Optional.ofNullable(hasUnresolvedKeys)

    /** Filter to RUN or THREAD */
    fun itemType(): Optional<ItemType> = Optional.ofNullable(itemType)

    /**
     * Only items whose trace start time is at or before this timestamp. Omit or send the zero time
     * for no bound
     */
    fun maxStartTime(): Optional<OffsetDateTime> = Optional.ofNullable(maxStartTime)

    /**
     * Only items whose trace start time is at or after this timestamp. Omit or send the zero time
     * for no bound
     */
    fun minStartTime(): Optional<OffsetDateTime> = Optional.ofNullable(minStartTime)

    /** Page size (max 100) */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Only items added by this automation rule */
    fun sourceRuleId(): Optional<String> = Optional.ofNullable(sourceRuleId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ItemListParams].
         *
         * The following fields are required:
         * ```java
         * .status()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ItemListParams]. */
    class Builder internal constructor() {

        private var queueId: String? = null
        private var status: Status? = null
        private var agreement: Agreement? = null
        private var cursor: String? = null
        private var direction: Direction? = null
        private var hasUnresolvedKeys: Boolean? = null
        private var itemType: ItemType? = null
        private var maxStartTime: OffsetDateTime? = null
        private var minStartTime: OffsetDateTime? = null
        private var pageSize: Long? = null
        private var sourceRuleId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(itemListParams: ItemListParams) = apply {
            queueId = itemListParams.queueId
            status = itemListParams.status
            agreement = itemListParams.agreement
            cursor = itemListParams.cursor
            direction = itemListParams.direction
            hasUnresolvedKeys = itemListParams.hasUnresolvedKeys
            itemType = itemListParams.itemType
            maxStartTime = itemListParams.maxStartTime
            minStartTime = itemListParams.minStartTime
            pageSize = itemListParams.pageSize
            sourceRuleId = itemListParams.sourceRuleId
            additionalHeaders = itemListParams.additionalHeaders.toBuilder()
            additionalQueryParams = itemListParams.additionalQueryParams.toBuilder()
        }

        fun queueId(queueId: String?) = apply { this.queueId = queueId }

        /** Alias for calling [Builder.queueId] with `queueId.orElse(null)`. */
        fun queueId(queueId: Optional<String>) = queueId(queueId.getOrNull())

        /**
         * Review section: open, waiting_on_others, needs_my_review, needs_others_review, or
         * archived
         */
        fun status(status: Status) = apply { this.status = status }

        /**
         * Only completed items whose reviewers disagreed on at least one rubric key. Returns 501
         * unless multi-reviewer queues are on for the workspace. Requires status=archived
         */
        fun agreement(agreement: Agreement?) = apply { this.agreement = agreement }

        /** Alias for calling [Builder.agreement] with `agreement.orElse(null)`. */
        fun agreement(agreement: Optional<Agreement>) = agreement(agreement.getOrNull())

        /** Opaque pagination cursor */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /** Pagination direction. backward without a cursor starts from the end of the list */
        fun direction(direction: Direction?) = apply { this.direction = direction }

        /** Alias for calling [Builder.direction] with `direction.orElse(null)`. */
        fun direction(direction: Optional<Direction>) = direction(direction.getOrNull())

        /**
         * true: only completed items with a disagreed rubric key that has no final answer. false:
         * every other completed item. Returns 501 unless multi-reviewer queues are on for the
         * workspace. Requires status=archived
         */
        fun hasUnresolvedKeys(hasUnresolvedKeys: Boolean?) = apply {
            this.hasUnresolvedKeys = hasUnresolvedKeys
        }

        /**
         * Alias for [Builder.hasUnresolvedKeys].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun hasUnresolvedKeys(hasUnresolvedKeys: Boolean) =
            hasUnresolvedKeys(hasUnresolvedKeys as Boolean?)

        /** Alias for calling [Builder.hasUnresolvedKeys] with `hasUnresolvedKeys.orElse(null)`. */
        fun hasUnresolvedKeys(hasUnresolvedKeys: Optional<Boolean>) =
            hasUnresolvedKeys(hasUnresolvedKeys.getOrNull())

        /** Filter to RUN or THREAD */
        fun itemType(itemType: ItemType?) = apply { this.itemType = itemType }

        /** Alias for calling [Builder.itemType] with `itemType.orElse(null)`. */
        fun itemType(itemType: Optional<ItemType>) = itemType(itemType.getOrNull())

        /**
         * Only items whose trace start time is at or before this timestamp. Omit or send the zero
         * time for no bound
         */
        fun maxStartTime(maxStartTime: OffsetDateTime?) = apply { this.maxStartTime = maxStartTime }

        /** Alias for calling [Builder.maxStartTime] with `maxStartTime.orElse(null)`. */
        fun maxStartTime(maxStartTime: Optional<OffsetDateTime>) =
            maxStartTime(maxStartTime.getOrNull())

        /**
         * Only items whose trace start time is at or after this timestamp. Omit or send the zero
         * time for no bound
         */
        fun minStartTime(minStartTime: OffsetDateTime?) = apply { this.minStartTime = minStartTime }

        /** Alias for calling [Builder.minStartTime] with `minStartTime.orElse(null)`. */
        fun minStartTime(minStartTime: Optional<OffsetDateTime>) =
            minStartTime(minStartTime.getOrNull())

        /** Page size (max 100) */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** Only items added by this automation rule */
        fun sourceRuleId(sourceRuleId: String?) = apply { this.sourceRuleId = sourceRuleId }

        /** Alias for calling [Builder.sourceRuleId] with `sourceRuleId.orElse(null)`. */
        fun sourceRuleId(sourceRuleId: Optional<String>) = sourceRuleId(sourceRuleId.getOrNull())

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
         * Returns an immutable instance of [ItemListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .status()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ItemListParams =
            ItemListParams(
                queueId,
                checkRequired("status", status),
                agreement,
                cursor,
                direction,
                hasUnresolvedKeys,
                itemType,
                maxStartTime,
                minStartTime,
                pageSize,
                sourceRuleId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> queueId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("status", status.toString())
                agreement?.let { put("agreement", it.toString()) }
                cursor?.let { put("cursor", it) }
                direction?.let { put("direction", it.toString()) }
                hasUnresolvedKeys?.let { put("has_unresolved_keys", it.toString()) }
                itemType?.let { put("item_type", it.toString()) }
                maxStartTime?.let {
                    put("max_start_time", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                minStartTime?.let {
                    put("min_start_time", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                pageSize?.let { put("page_size", it.toString()) }
                sourceRuleId?.let { put("source_rule_id", it) }
                putAll(additionalQueryParams)
            }
            .build()

    /**
     * Review section: open, waiting_on_others, needs_my_review, needs_others_review, or archived
     */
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

            @JvmField val OPEN = of("open")

            @JvmField val WAITING_ON_OTHERS = of("waiting_on_others")

            @JvmField val NEEDS_MY_REVIEW = of("needs_my_review")

            @JvmField val NEEDS_OTHERS_REVIEW = of("needs_others_review")

            @JvmField val ARCHIVED = of("archived")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            OPEN,
            WAITING_ON_OTHERS,
            NEEDS_MY_REVIEW,
            NEEDS_OTHERS_REVIEW,
            ARCHIVED,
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
            OPEN,
            WAITING_ON_OTHERS,
            NEEDS_MY_REVIEW,
            NEEDS_OTHERS_REVIEW,
            ARCHIVED,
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
                OPEN -> Value.OPEN
                WAITING_ON_OTHERS -> Value.WAITING_ON_OTHERS
                NEEDS_MY_REVIEW -> Value.NEEDS_MY_REVIEW
                NEEDS_OTHERS_REVIEW -> Value.NEEDS_OTHERS_REVIEW
                ARCHIVED -> Value.ARCHIVED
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
                OPEN -> Known.OPEN
                WAITING_ON_OTHERS -> Known.WAITING_ON_OTHERS
                NEEDS_MY_REVIEW -> Known.NEEDS_MY_REVIEW
                NEEDS_OTHERS_REVIEW -> Known.NEEDS_OTHERS_REVIEW
                ARCHIVED -> Known.ARCHIVED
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

    /**
     * Only completed items whose reviewers disagreed on at least one rubric key. Returns 501 unless
     * multi-reviewer queues are on for the workspace. Requires status=archived
     */
    class Agreement @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val DISAGREED = of("disagreed")

            @JvmStatic fun of(value: String) = Agreement(JsonField.of(value))
        }

        /** An enum containing [Agreement]'s known values. */
        enum class Known {
            DISAGREED
        }

        /**
         * An enum containing [Agreement]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Agreement] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DISAGREED,
            /**
             * An enum member indicating that [Agreement] was instantiated with an unknown value.
             */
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
                DISAGREED -> Value.DISAGREED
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
                DISAGREED -> Known.DISAGREED
                else -> throw LangChainInvalidDataException("Unknown Agreement: $value")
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
        fun validate(): Agreement = apply {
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

            return other is Agreement && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Pagination direction. backward without a cursor starts from the end of the list */
    class Direction @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val FORWARD = of("forward")

            @JvmField val BACKWARD = of("backward")

            @JvmStatic fun of(value: String) = Direction(JsonField.of(value))
        }

        /** An enum containing [Direction]'s known values. */
        enum class Known {
            FORWARD,
            BACKWARD,
        }

        /**
         * An enum containing [Direction]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Direction] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            FORWARD,
            BACKWARD,
            /**
             * An enum member indicating that [Direction] was instantiated with an unknown value.
             */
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
                FORWARD -> Value.FORWARD
                BACKWARD -> Value.BACKWARD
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
                FORWARD -> Known.FORWARD
                BACKWARD -> Known.BACKWARD
                else -> throw LangChainInvalidDataException("Unknown Direction: $value")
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
        fun validate(): Direction = apply {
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

            return other is Direction && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Filter to RUN or THREAD */
    class ItemType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val RUN = of("RUN")

            @JvmField val THREAD = of("THREAD")

            @JvmStatic fun of(value: String) = ItemType(JsonField.of(value))
        }

        /** An enum containing [ItemType]'s known values. */
        enum class Known {
            RUN,
            THREAD,
        }

        /**
         * An enum containing [ItemType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ItemType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RUN,
            THREAD,
            /** An enum member indicating that [ItemType] was instantiated with an unknown value. */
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
                RUN -> Value.RUN
                THREAD -> Value.THREAD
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
                RUN -> Known.RUN
                THREAD -> Known.THREAD
                else -> throw LangChainInvalidDataException("Unknown ItemType: $value")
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
        fun validate(): ItemType = apply {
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

            return other is ItemType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ItemListParams &&
            queueId == other.queueId &&
            status == other.status &&
            agreement == other.agreement &&
            cursor == other.cursor &&
            direction == other.direction &&
            hasUnresolvedKeys == other.hasUnresolvedKeys &&
            itemType == other.itemType &&
            maxStartTime == other.maxStartTime &&
            minStartTime == other.minStartTime &&
            pageSize == other.pageSize &&
            sourceRuleId == other.sourceRuleId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            queueId,
            status,
            agreement,
            cursor,
            direction,
            hasUnresolvedKeys,
            itemType,
            maxStartTime,
            minStartTime,
            pageSize,
            sourceRuleId,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "ItemListParams{queueId=$queueId, status=$status, agreement=$agreement, cursor=$cursor, direction=$direction, hasUnresolvedKeys=$hasUnresolvedKeys, itemType=$itemType, maxStartTime=$maxStartTime, minStartTime=$minStartTime, pageSize=$pageSize, sourceRuleId=$sourceRuleId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
