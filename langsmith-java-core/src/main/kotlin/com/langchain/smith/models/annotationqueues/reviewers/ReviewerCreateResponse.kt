// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.reviewers

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

class ReviewerCreateResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val identityId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("identity_id")
        @ExcludeMissing
        identityId: JsonField<String> = JsonMissing.of()
    ) : this(identityId, mutableMapOf())

    /**
     * Identity ID of the reviewer that was added.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun identityId(): Optional<String> = identityId.getOptional("identity_id")

    /**
     * Returns the raw JSON value of [identityId].
     *
     * Unlike [identityId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("identity_id") @ExcludeMissing fun _identityId(): JsonField<String> = identityId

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

        /** Returns a mutable builder for constructing an instance of [ReviewerCreateResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ReviewerCreateResponse]. */
    class Builder internal constructor() {

        private var identityId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(reviewerCreateResponse: ReviewerCreateResponse) = apply {
            identityId = reviewerCreateResponse.identityId
            additionalProperties = reviewerCreateResponse.additionalProperties.toMutableMap()
        }

        /** Identity ID of the reviewer that was added. */
        fun identityId(identityId: String) = identityId(JsonField.of(identityId))

        /**
         * Sets [Builder.identityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.identityId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun identityId(identityId: JsonField<String>) = apply { this.identityId = identityId }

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
         * Returns an immutable instance of [ReviewerCreateResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ReviewerCreateResponse =
            ReviewerCreateResponse(identityId, additionalProperties.toMutableMap())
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
    fun validate(): ReviewerCreateResponse = apply {
        if (validated) {
            return@apply
        }

        identityId()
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
    @JvmSynthetic internal fun validity(): Int = (if (identityId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ReviewerCreateResponse &&
            identityId == other.identityId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(identityId, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ReviewerCreateResponse{identityId=$identityId, additionalProperties=$additionalProperties}"
}
