// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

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

class DataPlaneListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val dataPlanes: JsonField<List<DataPlane>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data_planes")
        @ExcludeMissing
        dataPlanes: JsonField<List<DataPlane>> = JsonMissing.of()
    ) : this(dataPlanes, mutableMapOf())

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dataPlanes(): Optional<List<DataPlane>> = dataPlanes.getOptional("data_planes")

    /**
     * Returns the raw JSON value of [dataPlanes].
     *
     * Unlike [dataPlanes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data_planes")
    @ExcludeMissing
    fun _dataPlanes(): JsonField<List<DataPlane>> = dataPlanes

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

        /** Returns a mutable builder for constructing an instance of [DataPlaneListResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DataPlaneListResponse]. */
    class Builder internal constructor() {

        private var dataPlanes: JsonField<MutableList<DataPlane>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(dataPlaneListResponse: DataPlaneListResponse) = apply {
            dataPlanes = dataPlaneListResponse.dataPlanes.map { it.toMutableList() }
            additionalProperties = dataPlaneListResponse.additionalProperties.toMutableMap()
        }

        fun dataPlanes(dataPlanes: List<DataPlane>) = dataPlanes(JsonField.of(dataPlanes))

        /**
         * Sets [Builder.dataPlanes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dataPlanes] with a well-typed `List<DataPlane>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dataPlanes(dataPlanes: JsonField<List<DataPlane>>) = apply {
            this.dataPlanes = dataPlanes.map { it.toMutableList() }
        }

        /**
         * Adds a single [DataPlane] to [dataPlanes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDataPlane(dataPlane: DataPlane) = apply {
            dataPlanes =
                (dataPlanes ?: JsonField.of(mutableListOf())).also {
                    checkKnown("dataPlanes", it).add(dataPlane)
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
         * Returns an immutable instance of [DataPlaneListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): DataPlaneListResponse =
            DataPlaneListResponse(
                (dataPlanes ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): DataPlaneListResponse = apply {
        if (validated) {
            return@apply
        }

        dataPlanes().ifPresent { it.forEach { it.validate() } }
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
        (dataPlanes.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DataPlaneListResponse &&
            dataPlanes == other.dataPlanes &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(dataPlanes, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "DataPlaneListResponse{dataPlanes=$dataPlanes, additionalProperties=$additionalProperties}"
}
