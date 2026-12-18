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
import com.langchain.smith.core.Params
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Adds a workspace member, by identity ID, to the queue's assigned reviewers. Adding someone who is
 * already a reviewer changes nothing and still returns 201. Requires permission to update the
 * queue. When multi-reviewer queues are on for the workspace and the queue is a single queue, the
 * person must be an active workspace member who can update the queue and create feedback, or the
 * request fails with 400; if the queue's reviews per item is set, the new reviewer can be given
 * pending reviews nobody has opened (see should_redistribute).
 */
class ReviewerCreateParams
private constructor(
    private val queueId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun queueId(): Optional<String> = Optional.ofNullable(queueId)

    /**
     * Identity ID of the workspace member to add: the id in a queue's assigned_reviewers, not a
     * user ID.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun identityId(): String = body.identityId()

    /**
     * Give the new reviewer pending reviews nobody has opened. Defaults to true. Only applies when
     * the queue's reviews per item is a number.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun shouldRedistribute(): Optional<Boolean> = body.shouldRedistribute()

    /**
     * Returns the raw JSON value of [identityId].
     *
     * Unlike [identityId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _identityId(): JsonField<String> = body._identityId()

    /**
     * Returns the raw JSON value of [shouldRedistribute].
     *
     * Unlike [shouldRedistribute], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _shouldRedistribute(): JsonField<Boolean> = body._shouldRedistribute()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ReviewerCreateParams].
         *
         * The following fields are required:
         * ```java
         * .identityId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ReviewerCreateParams]. */
    class Builder internal constructor() {

        private var queueId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(reviewerCreateParams: ReviewerCreateParams) = apply {
            queueId = reviewerCreateParams.queueId
            body = reviewerCreateParams.body.toBuilder()
            additionalHeaders = reviewerCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = reviewerCreateParams.additionalQueryParams.toBuilder()
        }

        fun queueId(queueId: String?) = apply { this.queueId = queueId }

        /** Alias for calling [Builder.queueId] with `queueId.orElse(null)`. */
        fun queueId(queueId: Optional<String>) = queueId(queueId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [identityId]
         * - [shouldRedistribute]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Identity ID of the workspace member to add: the id in a queue's assigned_reviewers, not a
         * user ID.
         */
        fun identityId(identityId: String) = apply { body.identityId(identityId) }

        /**
         * Sets [Builder.identityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.identityId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun identityId(identityId: JsonField<String>) = apply { body.identityId(identityId) }

        /**
         * Give the new reviewer pending reviews nobody has opened. Defaults to true. Only applies
         * when the queue's reviews per item is a number.
         */
        fun shouldRedistribute(shouldRedistribute: Boolean) = apply {
            body.shouldRedistribute(shouldRedistribute)
        }

        /**
         * Sets [Builder.shouldRedistribute] to an arbitrary JSON value.
         *
         * You should usually call [Builder.shouldRedistribute] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun shouldRedistribute(shouldRedistribute: JsonField<Boolean>) = apply {
            body.shouldRedistribute(shouldRedistribute)
        }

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
         * Returns an immutable instance of [ReviewerCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .identityId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ReviewerCreateParams =
            ReviewerCreateParams(
                queueId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> queueId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val identityId: JsonField<String>,
        private val shouldRedistribute: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("identity_id")
            @ExcludeMissing
            identityId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("should_redistribute")
            @ExcludeMissing
            shouldRedistribute: JsonField<Boolean> = JsonMissing.of(),
        ) : this(identityId, shouldRedistribute, mutableMapOf())

        /**
         * Identity ID of the workspace member to add: the id in a queue's assigned_reviewers, not a
         * user ID.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun identityId(): String = identityId.getRequired("identity_id")

        /**
         * Give the new reviewer pending reviews nobody has opened. Defaults to true. Only applies
         * when the queue's reviews per item is a number.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun shouldRedistribute(): Optional<Boolean> =
            shouldRedistribute.getOptional("should_redistribute")

        /**
         * Returns the raw JSON value of [identityId].
         *
         * Unlike [identityId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("identity_id")
        @ExcludeMissing
        fun _identityId(): JsonField<String> = identityId

        /**
         * Returns the raw JSON value of [shouldRedistribute].
         *
         * Unlike [shouldRedistribute], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("should_redistribute")
        @ExcludeMissing
        fun _shouldRedistribute(): JsonField<Boolean> = shouldRedistribute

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .identityId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var identityId: JsonField<String>? = null
            private var shouldRedistribute: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                identityId = body.identityId
                shouldRedistribute = body.shouldRedistribute
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Identity ID of the workspace member to add: the id in a queue's assigned_reviewers,
             * not a user ID.
             */
            fun identityId(identityId: String) = identityId(JsonField.of(identityId))

            /**
             * Sets [Builder.identityId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.identityId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun identityId(identityId: JsonField<String>) = apply { this.identityId = identityId }

            /**
             * Give the new reviewer pending reviews nobody has opened. Defaults to true. Only
             * applies when the queue's reviews per item is a number.
             */
            fun shouldRedistribute(shouldRedistribute: Boolean) =
                shouldRedistribute(JsonField.of(shouldRedistribute))

            /**
             * Sets [Builder.shouldRedistribute] to an arbitrary JSON value.
             *
             * You should usually call [Builder.shouldRedistribute] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun shouldRedistribute(shouldRedistribute: JsonField<Boolean>) = apply {
                this.shouldRedistribute = shouldRedistribute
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
             *
             * The following fields are required:
             * ```java
             * .identityId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("identityId", identityId),
                    shouldRedistribute,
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

            identityId()
            shouldRedistribute()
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
            (if (identityId.asKnown().isPresent) 1 else 0) +
                (if (shouldRedistribute.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                identityId == other.identityId &&
                shouldRedistribute == other.shouldRedistribute &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(identityId, shouldRedistribute, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{identityId=$identityId, shouldRedistribute=$shouldRedistribute, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ReviewerCreateParams &&
            queueId == other.queueId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(queueId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ReviewerCreateParams{queueId=$queueId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
