// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.auditlogs

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class AuditLogListOperationsResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val operations: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("operations")
        @ExcludeMissing
        operations: JsonField<List<String>> = JsonMissing.of()
    ) : this(operations, mutableMapOf())

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun operations(): List<String> = operations.getRequired("operations")

    /**
     * Returns the raw JSON value of [operations].
     *
     * Unlike [operations], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("operations")
    @ExcludeMissing
    fun _operations(): JsonField<List<String>> = operations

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
         * Returns a mutable builder for constructing an instance of
         * [AuditLogListOperationsResponse].
         *
         * The following fields are required:
         * ```java
         * .operations()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AuditLogListOperationsResponse]. */
    class Builder internal constructor() {

        private var operations: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(auditLogListOperationsResponse: AuditLogListOperationsResponse) = apply {
            operations = auditLogListOperationsResponse.operations.map { it.toMutableList() }
            additionalProperties =
                auditLogListOperationsResponse.additionalProperties.toMutableMap()
        }

        fun operations(operations: List<String>) = operations(JsonField.of(operations))

        /**
         * Sets [Builder.operations] to an arbitrary JSON value.
         *
         * You should usually call [Builder.operations] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun operations(operations: JsonField<List<String>>) = apply {
            this.operations = operations.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [operations].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOperation(operation: String) = apply {
            operations =
                (operations ?: JsonField.of(mutableListOf())).also {
                    checkKnown("operations", it).add(operation)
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
         * Returns an immutable instance of [AuditLogListOperationsResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .operations()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AuditLogListOperationsResponse =
            AuditLogListOperationsResponse(
                checkRequired("operations", operations).map { it.toImmutable() },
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
    fun validate(): AuditLogListOperationsResponse = apply {
        if (validated) {
            return@apply
        }

        operations()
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
    @JvmSynthetic internal fun validity(): Int = (operations.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AuditLogListOperationsResponse &&
            operations == other.operations &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(operations, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AuditLogListOperationsResponse{operations=$operations, additionalProperties=$additionalProperties}"
}
