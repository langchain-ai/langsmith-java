// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CommandHistoryQueryResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val items: JsonField<List<CommandHistory>>,
    private val nextCursor: JsonField<String>,
    private val tailCursor: JsonField<String>,
    private val tailOverflow: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("items")
        @ExcludeMissing
        items: JsonField<List<CommandHistory>> = JsonMissing.of(),
        @JsonProperty("next_cursor")
        @ExcludeMissing
        nextCursor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tail_cursor")
        @ExcludeMissing
        tailCursor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tail_overflow")
        @ExcludeMissing
        tailOverflow: JsonField<Boolean> = JsonMissing.of(),
    ) : this(items, nextCursor, tailCursor, tailOverflow, mutableMapOf())

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun items(): Optional<List<CommandHistory>> = items.getOptional("items")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nextCursor(): Optional<String> = nextCursor.getOptional("next_cursor")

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
     * Returns the raw JSON value of [items].
     *
     * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<CommandHistory>> = items

    /**
     * Returns the raw JSON value of [nextCursor].
     *
     * Unlike [nextCursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_cursor") @ExcludeMissing fun _nextCursor(): JsonField<String> = nextCursor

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

        /**
         * Returns a mutable builder for constructing an instance of [CommandHistoryQueryResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CommandHistoryQueryResponse]. */
    class Builder internal constructor() {

        private var items: JsonField<MutableList<CommandHistory>>? = null
        private var nextCursor: JsonField<String> = JsonMissing.of()
        private var tailCursor: JsonField<String> = JsonMissing.of()
        private var tailOverflow: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(commandHistoryQueryResponse: CommandHistoryQueryResponse) = apply {
            items = commandHistoryQueryResponse.items.map { it.toMutableList() }
            nextCursor = commandHistoryQueryResponse.nextCursor
            tailCursor = commandHistoryQueryResponse.tailCursor
            tailOverflow = commandHistoryQueryResponse.tailOverflow
            additionalProperties = commandHistoryQueryResponse.additionalProperties.toMutableMap()
        }

        fun items(items: List<CommandHistory>) = items(JsonField.of(items))

        /**
         * Sets [Builder.items] to an arbitrary JSON value.
         *
         * You should usually call [Builder.items] with a well-typed `List<CommandHistory>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun items(items: JsonField<List<CommandHistory>>) = apply {
            this.items = items.map { it.toMutableList() }
        }

        /**
         * Adds a single [CommandHistory] to [items].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addItem(item: CommandHistory) = apply {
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
         * Returns an immutable instance of [CommandHistoryQueryResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CommandHistoryQueryResponse =
            CommandHistoryQueryResponse(
                (items ?: JsonMissing.of()).map { it.toImmutable() },
                nextCursor,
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
    fun validate(): CommandHistoryQueryResponse = apply {
        if (validated) {
            return@apply
        }

        items().ifPresent { it.forEach { it.validate() } }
        nextCursor()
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
        (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (nextCursor.asKnown().isPresent) 1 else 0) +
            (if (tailCursor.asKnown().isPresent) 1 else 0) +
            (if (tailOverflow.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CommandHistoryQueryResponse &&
            items == other.items &&
            nextCursor == other.nextCursor &&
            tailCursor == other.tailCursor &&
            tailOverflow == other.tailOverflow &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(items, nextCursor, tailCursor, tailOverflow, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CommandHistoryQueryResponse{items=$items, nextCursor=$nextCursor, tailCursor=$tailCursor, tailOverflow=$tailOverflow, additionalProperties=$additionalProperties}"
}
