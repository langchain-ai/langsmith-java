// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.threads

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ThreadUpdateResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val agentId: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val metadata: JsonField<Metadata>,
    private val title: JsonField<String>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agent_id") @ExcludeMissing agentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(id, agentId, createdAt, metadata, title, updatedAt, mutableMapOf())

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun agentId(): Optional<String> = agentId.getOptional("agent_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun title(): Optional<String> = title.getOptional("title")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [agentId].
     *
     * Unlike [agentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agent_id") @ExcludeMissing fun _agentId(): JsonField<String> = agentId

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [title].
     *
     * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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

        /** Returns a mutable builder for constructing an instance of [ThreadUpdateResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ThreadUpdateResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var agentId: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var metadata: JsonField<Metadata> = JsonMissing.of()
        private var title: JsonField<String> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(threadUpdateResponse: ThreadUpdateResponse) = apply {
            id = threadUpdateResponse.id
            agentId = threadUpdateResponse.agentId
            createdAt = threadUpdateResponse.createdAt
            metadata = threadUpdateResponse.metadata
            title = threadUpdateResponse.title
            updatedAt = threadUpdateResponse.updatedAt
            additionalProperties = threadUpdateResponse.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun agentId(agentId: String) = agentId(JsonField.of(agentId))

        /**
         * Sets [Builder.agentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agentId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun agentId(agentId: JsonField<String>) = apply { this.agentId = agentId }

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        fun title(title: String) = title(JsonField.of(title))

        /**
         * Sets [Builder.title] to an arbitrary JSON value.
         *
         * You should usually call [Builder.title] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun title(title: JsonField<String>) = apply { this.title = title }

        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [ThreadUpdateResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ThreadUpdateResponse =
            ThreadUpdateResponse(
                id,
                agentId,
                createdAt,
                metadata,
                title,
                updatedAt,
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
    fun validate(): ThreadUpdateResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        agentId()
        createdAt()
        metadata().ifPresent { it.validate() }
        title()
        updatedAt()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (agentId.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (if (title.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    class Metadata
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val isPinned: JsonField<Boolean>,
        private val isTestRun: JsonField<Boolean>,
        private val readStatus: JsonField<Boolean>,
        private val sandboxRecreatedAt: JsonField<OffsetDateTime>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("is_pinned")
            @ExcludeMissing
            isPinned: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_test_run")
            @ExcludeMissing
            isTestRun: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("read_status")
            @ExcludeMissing
            readStatus: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("sandbox_recreated_at")
            @ExcludeMissing
            sandboxRecreatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        ) : this(isPinned, isTestRun, readStatus, sandboxRecreatedAt, mutableMapOf())

        /**
         * Whether the thread is pinned.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isPinned(): Optional<Boolean> = isPinned.getOptional("is_pinned")

        /**
         * Whether the thread is a test run.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isTestRun(): Optional<Boolean> = isTestRun.getOptional("is_test_run")

        /**
         * Whether the thread has been read.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun readStatus(): Optional<Boolean> = readStatus.getOptional("read_status")

        /**
         * When the thread's sandbox was last recreated.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sandboxRecreatedAt(): Optional<OffsetDateTime> =
            sandboxRecreatedAt.getOptional("sandbox_recreated_at")

        /**
         * Returns the raw JSON value of [isPinned].
         *
         * Unlike [isPinned], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_pinned") @ExcludeMissing fun _isPinned(): JsonField<Boolean> = isPinned

        /**
         * Returns the raw JSON value of [isTestRun].
         *
         * Unlike [isTestRun], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_test_run")
        @ExcludeMissing
        fun _isTestRun(): JsonField<Boolean> = isTestRun

        /**
         * Returns the raw JSON value of [readStatus].
         *
         * Unlike [readStatus], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("read_status")
        @ExcludeMissing
        fun _readStatus(): JsonField<Boolean> = readStatus

        /**
         * Returns the raw JSON value of [sandboxRecreatedAt].
         *
         * Unlike [sandboxRecreatedAt], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("sandbox_recreated_at")
        @ExcludeMissing
        fun _sandboxRecreatedAt(): JsonField<OffsetDateTime> = sandboxRecreatedAt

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

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var isPinned: JsonField<Boolean> = JsonMissing.of()
            private var isTestRun: JsonField<Boolean> = JsonMissing.of()
            private var readStatus: JsonField<Boolean> = JsonMissing.of()
            private var sandboxRecreatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                isPinned = metadata.isPinned
                isTestRun = metadata.isTestRun
                readStatus = metadata.readStatus
                sandboxRecreatedAt = metadata.sandboxRecreatedAt
                additionalProperties = metadata.additionalProperties.toMutableMap()
            }

            /** Whether the thread is pinned. */
            fun isPinned(isPinned: Boolean) = isPinned(JsonField.of(isPinned))

            /**
             * Sets [Builder.isPinned] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isPinned] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isPinned(isPinned: JsonField<Boolean>) = apply { this.isPinned = isPinned }

            /** Whether the thread is a test run. */
            fun isTestRun(isTestRun: Boolean) = isTestRun(JsonField.of(isTestRun))

            /**
             * Sets [Builder.isTestRun] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isTestRun] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isTestRun(isTestRun: JsonField<Boolean>) = apply { this.isTestRun = isTestRun }

            /** Whether the thread has been read. */
            fun readStatus(readStatus: Boolean) = readStatus(JsonField.of(readStatus))

            /**
             * Sets [Builder.readStatus] to an arbitrary JSON value.
             *
             * You should usually call [Builder.readStatus] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun readStatus(readStatus: JsonField<Boolean>) = apply { this.readStatus = readStatus }

            /** When the thread's sandbox was last recreated. */
            fun sandboxRecreatedAt(sandboxRecreatedAt: OffsetDateTime) =
                sandboxRecreatedAt(JsonField.of(sandboxRecreatedAt))

            /**
             * Sets [Builder.sandboxRecreatedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sandboxRecreatedAt] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun sandboxRecreatedAt(sandboxRecreatedAt: JsonField<OffsetDateTime>) = apply {
                this.sandboxRecreatedAt = sandboxRecreatedAt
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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata =
                Metadata(
                    isPinned,
                    isTestRun,
                    readStatus,
                    sandboxRecreatedAt,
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
            }

            isPinned()
            isTestRun()
            readStatus()
            sandboxRecreatedAt()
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
            (if (isPinned.asKnown().isPresent) 1 else 0) +
                (if (isTestRun.asKnown().isPresent) 1 else 0) +
                (if (readStatus.asKnown().isPresent) 1 else 0) +
                (if (sandboxRecreatedAt.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata &&
                isPinned == other.isPinned &&
                isTestRun == other.isTestRun &&
                readStatus == other.readStatus &&
                sandboxRecreatedAt == other.sandboxRecreatedAt &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(isPinned, isTestRun, readStatus, sandboxRecreatedAt, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Metadata{isPinned=$isPinned, isTestRun=$isTestRun, readStatus=$readStatus, sandboxRecreatedAt=$sandboxRecreatedAt, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ThreadUpdateResponse &&
            id == other.id &&
            agentId == other.agentId &&
            createdAt == other.createdAt &&
            metadata == other.metadata &&
            title == other.title &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, agentId, createdAt, metadata, title, updatedAt, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ThreadUpdateResponse{id=$id, agentId=$agentId, createdAt=$createdAt, metadata=$metadata, title=$title, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
