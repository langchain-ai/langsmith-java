// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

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
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CommandHistoryRetrieveOutputResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val commandId: JsonField<String>,
    private val cursor: JsonField<String>,
    private val stderr: JsonField<Stderr>,
    private val stdout: JsonField<Stdout>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("command_id") @ExcludeMissing commandId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("cursor") @ExcludeMissing cursor: JsonField<String> = JsonMissing.of(),
        @JsonProperty("stderr") @ExcludeMissing stderr: JsonField<Stderr> = JsonMissing.of(),
        @JsonProperty("stdout") @ExcludeMissing stdout: JsonField<Stdout> = JsonMissing.of(),
    ) : this(commandId, cursor, stderr, stdout, mutableMapOf())

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun commandId(): Optional<String> = commandId.getOptional("command_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cursor(): Optional<String> = cursor.getOptional("cursor")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stderr(): Optional<Stderr> = stderr.getOptional("stderr")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stdout(): Optional<Stdout> = stdout.getOptional("stdout")

    /**
     * Returns the raw JSON value of [commandId].
     *
     * Unlike [commandId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("command_id") @ExcludeMissing fun _commandId(): JsonField<String> = commandId

    /**
     * Returns the raw JSON value of [cursor].
     *
     * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cursor") @ExcludeMissing fun _cursor(): JsonField<String> = cursor

    /**
     * Returns the raw JSON value of [stderr].
     *
     * Unlike [stderr], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stderr") @ExcludeMissing fun _stderr(): JsonField<Stderr> = stderr

    /**
     * Returns the raw JSON value of [stdout].
     *
     * Unlike [stdout], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stdout") @ExcludeMissing fun _stdout(): JsonField<Stdout> = stdout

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
         * [CommandHistoryRetrieveOutputResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CommandHistoryRetrieveOutputResponse]. */
    class Builder internal constructor() {

        private var commandId: JsonField<String> = JsonMissing.of()
        private var cursor: JsonField<String> = JsonMissing.of()
        private var stderr: JsonField<Stderr> = JsonMissing.of()
        private var stdout: JsonField<Stdout> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            commandHistoryRetrieveOutputResponse: CommandHistoryRetrieveOutputResponse
        ) = apply {
            commandId = commandHistoryRetrieveOutputResponse.commandId
            cursor = commandHistoryRetrieveOutputResponse.cursor
            stderr = commandHistoryRetrieveOutputResponse.stderr
            stdout = commandHistoryRetrieveOutputResponse.stdout
            additionalProperties =
                commandHistoryRetrieveOutputResponse.additionalProperties.toMutableMap()
        }

        fun commandId(commandId: String) = commandId(JsonField.of(commandId))

        /**
         * Sets [Builder.commandId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.commandId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun commandId(commandId: JsonField<String>) = apply { this.commandId = commandId }

        fun cursor(cursor: String) = cursor(JsonField.of(cursor))

        /**
         * Sets [Builder.cursor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cursor] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun cursor(cursor: JsonField<String>) = apply { this.cursor = cursor }

        fun stderr(stderr: Stderr) = stderr(JsonField.of(stderr))

        /**
         * Sets [Builder.stderr] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stderr] with a well-typed [Stderr] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun stderr(stderr: JsonField<Stderr>) = apply { this.stderr = stderr }

        fun stdout(stdout: Stdout) = stdout(JsonField.of(stdout))

        /**
         * Sets [Builder.stdout] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stdout] with a well-typed [Stdout] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun stdout(stdout: JsonField<Stdout>) = apply { this.stdout = stdout }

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
         * Returns an immutable instance of [CommandHistoryRetrieveOutputResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CommandHistoryRetrieveOutputResponse =
            CommandHistoryRetrieveOutputResponse(
                commandId,
                cursor,
                stderr,
                stdout,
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
    fun validate(): CommandHistoryRetrieveOutputResponse = apply {
        if (validated) {
            return@apply
        }

        commandId()
        cursor()
        stderr().ifPresent { it.validate() }
        stdout().ifPresent { it.validate() }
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
        (if (commandId.asKnown().isPresent) 1 else 0) +
            (if (cursor.asKnown().isPresent) 1 else 0) +
            (stderr.asKnown().getOrNull()?.validity() ?: 0) +
            (stdout.asKnown().getOrNull()?.validity() ?: 0)

    class Stderr
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val data: JsonField<String>,
        private val dataOffsetBytes: JsonField<Long>,
        private val events: JsonField<List<Event>>,
        private val isEof: JsonField<Boolean>,
        private val isTruncated: JsonField<Boolean>,
        private val nextOffsetBytes: JsonField<Long>,
        private val requestedOffsetBytes: JsonField<Long>,
        private val totalSizeBytes: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("data") @ExcludeMissing data: JsonField<String> = JsonMissing.of(),
            @JsonProperty("data_offset_bytes")
            @ExcludeMissing
            dataOffsetBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("events")
            @ExcludeMissing
            events: JsonField<List<Event>> = JsonMissing.of(),
            @JsonProperty("is_eof") @ExcludeMissing isEof: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_truncated")
            @ExcludeMissing
            isTruncated: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("next_offset_bytes")
            @ExcludeMissing
            nextOffsetBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("requested_offset_bytes")
            @ExcludeMissing
            requestedOffsetBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("total_size_bytes")
            @ExcludeMissing
            totalSizeBytes: JsonField<Long> = JsonMissing.of(),
        ) : this(
            data,
            dataOffsetBytes,
            events,
            isEof,
            isTruncated,
            nextOffsetBytes,
            requestedOffsetBytes,
            totalSizeBytes,
            mutableMapOf(),
        )

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun data(): Optional<String> = data.getOptional("data")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun dataOffsetBytes(): Optional<Long> = dataOffsetBytes.getOptional("data_offset_bytes")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun events(): Optional<List<Event>> = events.getOptional("events")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isEof(): Optional<Boolean> = isEof.getOptional("is_eof")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isTruncated(): Optional<Boolean> = isTruncated.getOptional("is_truncated")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun nextOffsetBytes(): Optional<Long> = nextOffsetBytes.getOptional("next_offset_bytes")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun requestedOffsetBytes(): Optional<Long> =
            requestedOffsetBytes.getOptional("requested_offset_bytes")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun totalSizeBytes(): Optional<Long> = totalSizeBytes.getOptional("total_size_bytes")

        /**
         * Returns the raw JSON value of [data].
         *
         * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<String> = data

        /**
         * Returns the raw JSON value of [dataOffsetBytes].
         *
         * Unlike [dataOffsetBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("data_offset_bytes")
        @ExcludeMissing
        fun _dataOffsetBytes(): JsonField<Long> = dataOffsetBytes

        /**
         * Returns the raw JSON value of [events].
         *
         * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("events") @ExcludeMissing fun _events(): JsonField<List<Event>> = events

        /**
         * Returns the raw JSON value of [isEof].
         *
         * Unlike [isEof], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_eof") @ExcludeMissing fun _isEof(): JsonField<Boolean> = isEof

        /**
         * Returns the raw JSON value of [isTruncated].
         *
         * Unlike [isTruncated], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_truncated")
        @ExcludeMissing
        fun _isTruncated(): JsonField<Boolean> = isTruncated

        /**
         * Returns the raw JSON value of [nextOffsetBytes].
         *
         * Unlike [nextOffsetBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("next_offset_bytes")
        @ExcludeMissing
        fun _nextOffsetBytes(): JsonField<Long> = nextOffsetBytes

        /**
         * Returns the raw JSON value of [requestedOffsetBytes].
         *
         * Unlike [requestedOffsetBytes], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("requested_offset_bytes")
        @ExcludeMissing
        fun _requestedOffsetBytes(): JsonField<Long> = requestedOffsetBytes

        /**
         * Returns the raw JSON value of [totalSizeBytes].
         *
         * Unlike [totalSizeBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("total_size_bytes")
        @ExcludeMissing
        fun _totalSizeBytes(): JsonField<Long> = totalSizeBytes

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

            /** Returns a mutable builder for constructing an instance of [Stderr]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Stderr]. */
        class Builder internal constructor() {

            private var data: JsonField<String> = JsonMissing.of()
            private var dataOffsetBytes: JsonField<Long> = JsonMissing.of()
            private var events: JsonField<MutableList<Event>>? = null
            private var isEof: JsonField<Boolean> = JsonMissing.of()
            private var isTruncated: JsonField<Boolean> = JsonMissing.of()
            private var nextOffsetBytes: JsonField<Long> = JsonMissing.of()
            private var requestedOffsetBytes: JsonField<Long> = JsonMissing.of()
            private var totalSizeBytes: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(stderr: Stderr) = apply {
                data = stderr.data
                dataOffsetBytes = stderr.dataOffsetBytes
                events = stderr.events.map { it.toMutableList() }
                isEof = stderr.isEof
                isTruncated = stderr.isTruncated
                nextOffsetBytes = stderr.nextOffsetBytes
                requestedOffsetBytes = stderr.requestedOffsetBytes
                totalSizeBytes = stderr.totalSizeBytes
                additionalProperties = stderr.additionalProperties.toMutableMap()
            }

            fun data(data: String) = data(JsonField.of(data))

            /**
             * Sets [Builder.data] to an arbitrary JSON value.
             *
             * You should usually call [Builder.data] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun data(data: JsonField<String>) = apply { this.data = data }

            fun dataOffsetBytes(dataOffsetBytes: Long) =
                dataOffsetBytes(JsonField.of(dataOffsetBytes))

            /**
             * Sets [Builder.dataOffsetBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dataOffsetBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun dataOffsetBytes(dataOffsetBytes: JsonField<Long>) = apply {
                this.dataOffsetBytes = dataOffsetBytes
            }

            fun events(events: List<Event>) = events(JsonField.of(events))

            /**
             * Sets [Builder.events] to an arbitrary JSON value.
             *
             * You should usually call [Builder.events] with a well-typed `List<Event>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun events(events: JsonField<List<Event>>) = apply {
                this.events = events.map { it.toMutableList() }
            }

            /**
             * Adds a single [Event] to [events].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEvent(event: Event) = apply {
                events =
                    (events ?: JsonField.of(mutableListOf())).also {
                        checkKnown("events", it).add(event)
                    }
            }

            fun isEof(isEof: Boolean) = isEof(JsonField.of(isEof))

            /**
             * Sets [Builder.isEof] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isEof] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isEof(isEof: JsonField<Boolean>) = apply { this.isEof = isEof }

            fun isTruncated(isTruncated: Boolean) = isTruncated(JsonField.of(isTruncated))

            /**
             * Sets [Builder.isTruncated] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isTruncated] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isTruncated(isTruncated: JsonField<Boolean>) = apply {
                this.isTruncated = isTruncated
            }

            fun nextOffsetBytes(nextOffsetBytes: Long) =
                nextOffsetBytes(JsonField.of(nextOffsetBytes))

            /**
             * Sets [Builder.nextOffsetBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nextOffsetBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun nextOffsetBytes(nextOffsetBytes: JsonField<Long>) = apply {
                this.nextOffsetBytes = nextOffsetBytes
            }

            fun requestedOffsetBytes(requestedOffsetBytes: Long) =
                requestedOffsetBytes(JsonField.of(requestedOffsetBytes))

            /**
             * Sets [Builder.requestedOffsetBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestedOffsetBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun requestedOffsetBytes(requestedOffsetBytes: JsonField<Long>) = apply {
                this.requestedOffsetBytes = requestedOffsetBytes
            }

            fun totalSizeBytes(totalSizeBytes: Long) = totalSizeBytes(JsonField.of(totalSizeBytes))

            /**
             * Sets [Builder.totalSizeBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.totalSizeBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun totalSizeBytes(totalSizeBytes: JsonField<Long>) = apply {
                this.totalSizeBytes = totalSizeBytes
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
             * Returns an immutable instance of [Stderr].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Stderr =
                Stderr(
                    data,
                    dataOffsetBytes,
                    (events ?: JsonMissing.of()).map { it.toImmutable() },
                    isEof,
                    isTruncated,
                    nextOffsetBytes,
                    requestedOffsetBytes,
                    totalSizeBytes,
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
        fun validate(): Stderr = apply {
            if (validated) {
                return@apply
            }

            data()
            dataOffsetBytes()
            events().ifPresent { it.forEach { it.validate() } }
            isEof()
            isTruncated()
            nextOffsetBytes()
            requestedOffsetBytes()
            totalSizeBytes()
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
            (if (data.asKnown().isPresent) 1 else 0) +
                (if (dataOffsetBytes.asKnown().isPresent) 1 else 0) +
                (events.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (isEof.asKnown().isPresent) 1 else 0) +
                (if (isTruncated.asKnown().isPresent) 1 else 0) +
                (if (nextOffsetBytes.asKnown().isPresent) 1 else 0) +
                (if (requestedOffsetBytes.asKnown().isPresent) 1 else 0) +
                (if (totalSizeBytes.asKnown().isPresent) 1 else 0)

        class Event
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val dataOffsetBytes: JsonField<Long>,
            private val sizeBytes: JsonField<Long>,
            private val stream: JsonField<Stream>,
            private val timestampMicros: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("data_offset_bytes")
                @ExcludeMissing
                dataOffsetBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("size_bytes")
                @ExcludeMissing
                sizeBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("stream")
                @ExcludeMissing
                stream: JsonField<Stream> = JsonMissing.of(),
                @JsonProperty("timestamp_micros")
                @ExcludeMissing
                timestampMicros: JsonField<Long> = JsonMissing.of(),
            ) : this(dataOffsetBytes, sizeBytes, stream, timestampMicros, mutableMapOf())

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun dataOffsetBytes(): Optional<Long> = dataOffsetBytes.getOptional("data_offset_bytes")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun sizeBytes(): Optional<Long> = sizeBytes.getOptional("size_bytes")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun stream(): Optional<Stream> = stream.getOptional("stream")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun timestampMicros(): Optional<Long> = timestampMicros.getOptional("timestamp_micros")

            /**
             * Returns the raw JSON value of [dataOffsetBytes].
             *
             * Unlike [dataOffsetBytes], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("data_offset_bytes")
            @ExcludeMissing
            fun _dataOffsetBytes(): JsonField<Long> = dataOffsetBytes

            /**
             * Returns the raw JSON value of [sizeBytes].
             *
             * Unlike [sizeBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("size_bytes")
            @ExcludeMissing
            fun _sizeBytes(): JsonField<Long> = sizeBytes

            /**
             * Returns the raw JSON value of [stream].
             *
             * Unlike [stream], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("stream") @ExcludeMissing fun _stream(): JsonField<Stream> = stream

            /**
             * Returns the raw JSON value of [timestampMicros].
             *
             * Unlike [timestampMicros], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("timestamp_micros")
            @ExcludeMissing
            fun _timestampMicros(): JsonField<Long> = timestampMicros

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

                /** Returns a mutable builder for constructing an instance of [Event]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Event]. */
            class Builder internal constructor() {

                private var dataOffsetBytes: JsonField<Long> = JsonMissing.of()
                private var sizeBytes: JsonField<Long> = JsonMissing.of()
                private var stream: JsonField<Stream> = JsonMissing.of()
                private var timestampMicros: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(event: Event) = apply {
                    dataOffsetBytes = event.dataOffsetBytes
                    sizeBytes = event.sizeBytes
                    stream = event.stream
                    timestampMicros = event.timestampMicros
                    additionalProperties = event.additionalProperties.toMutableMap()
                }

                fun dataOffsetBytes(dataOffsetBytes: Long) =
                    dataOffsetBytes(JsonField.of(dataOffsetBytes))

                /**
                 * Sets [Builder.dataOffsetBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dataOffsetBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun dataOffsetBytes(dataOffsetBytes: JsonField<Long>) = apply {
                    this.dataOffsetBytes = dataOffsetBytes
                }

                fun sizeBytes(sizeBytes: Long) = sizeBytes(JsonField.of(sizeBytes))

                /**
                 * Sets [Builder.sizeBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sizeBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sizeBytes(sizeBytes: JsonField<Long>) = apply { this.sizeBytes = sizeBytes }

                fun stream(stream: Stream) = stream(JsonField.of(stream))

                /**
                 * Sets [Builder.stream] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.stream] with a well-typed [Stream] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun stream(stream: JsonField<Stream>) = apply { this.stream = stream }

                fun timestampMicros(timestampMicros: Long) =
                    timestampMicros(JsonField.of(timestampMicros))

                /**
                 * Sets [Builder.timestampMicros] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.timestampMicros] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun timestampMicros(timestampMicros: JsonField<Long>) = apply {
                    this.timestampMicros = timestampMicros
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Event].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Event =
                    Event(
                        dataOffsetBytes,
                        sizeBytes,
                        stream,
                        timestampMicros,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): Event = apply {
                if (validated) {
                    return@apply
                }

                dataOffsetBytes()
                sizeBytes()
                stream().ifPresent { it.validate() }
                timestampMicros()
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
                (if (dataOffsetBytes.asKnown().isPresent) 1 else 0) +
                    (if (sizeBytes.asKnown().isPresent) 1 else 0) +
                    (stream.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (timestampMicros.asKnown().isPresent) 1 else 0)

            class Stream @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val STDOUT = of("STDOUT")

                    @JvmField val STDERR = of("STDERR")

                    @JvmStatic fun of(value: String) = Stream(JsonField.of(value))
                }

                /** An enum containing [Stream]'s known values. */
                enum class Known {
                    STDOUT,
                    STDERR,
                }

                /**
                 * An enum containing [Stream]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Stream] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    STDOUT,
                    STDERR,
                    /**
                     * An enum member indicating that [Stream] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        STDOUT -> Value.STDOUT
                        STDERR -> Value.STDERR
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        STDOUT -> Known.STDOUT
                        STDERR -> Known.STDERR
                        else -> throw LangChainInvalidDataException("Unknown Stream: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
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
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Stream = apply {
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

                    return other is Stream && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Event &&
                    dataOffsetBytes == other.dataOffsetBytes &&
                    sizeBytes == other.sizeBytes &&
                    stream == other.stream &&
                    timestampMicros == other.timestampMicros &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    dataOffsetBytes,
                    sizeBytes,
                    stream,
                    timestampMicros,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Event{dataOffsetBytes=$dataOffsetBytes, sizeBytes=$sizeBytes, stream=$stream, timestampMicros=$timestampMicros, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Stderr &&
                data == other.data &&
                dataOffsetBytes == other.dataOffsetBytes &&
                events == other.events &&
                isEof == other.isEof &&
                isTruncated == other.isTruncated &&
                nextOffsetBytes == other.nextOffsetBytes &&
                requestedOffsetBytes == other.requestedOffsetBytes &&
                totalSizeBytes == other.totalSizeBytes &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                data,
                dataOffsetBytes,
                events,
                isEof,
                isTruncated,
                nextOffsetBytes,
                requestedOffsetBytes,
                totalSizeBytes,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Stderr{data=$data, dataOffsetBytes=$dataOffsetBytes, events=$events, isEof=$isEof, isTruncated=$isTruncated, nextOffsetBytes=$nextOffsetBytes, requestedOffsetBytes=$requestedOffsetBytes, totalSizeBytes=$totalSizeBytes, additionalProperties=$additionalProperties}"
    }

    class Stdout
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val data: JsonField<String>,
        private val dataOffsetBytes: JsonField<Long>,
        private val events: JsonField<List<Event>>,
        private val isEof: JsonField<Boolean>,
        private val isTruncated: JsonField<Boolean>,
        private val nextOffsetBytes: JsonField<Long>,
        private val requestedOffsetBytes: JsonField<Long>,
        private val totalSizeBytes: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("data") @ExcludeMissing data: JsonField<String> = JsonMissing.of(),
            @JsonProperty("data_offset_bytes")
            @ExcludeMissing
            dataOffsetBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("events")
            @ExcludeMissing
            events: JsonField<List<Event>> = JsonMissing.of(),
            @JsonProperty("is_eof") @ExcludeMissing isEof: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_truncated")
            @ExcludeMissing
            isTruncated: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("next_offset_bytes")
            @ExcludeMissing
            nextOffsetBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("requested_offset_bytes")
            @ExcludeMissing
            requestedOffsetBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("total_size_bytes")
            @ExcludeMissing
            totalSizeBytes: JsonField<Long> = JsonMissing.of(),
        ) : this(
            data,
            dataOffsetBytes,
            events,
            isEof,
            isTruncated,
            nextOffsetBytes,
            requestedOffsetBytes,
            totalSizeBytes,
            mutableMapOf(),
        )

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun data(): Optional<String> = data.getOptional("data")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun dataOffsetBytes(): Optional<Long> = dataOffsetBytes.getOptional("data_offset_bytes")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun events(): Optional<List<Event>> = events.getOptional("events")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isEof(): Optional<Boolean> = isEof.getOptional("is_eof")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isTruncated(): Optional<Boolean> = isTruncated.getOptional("is_truncated")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun nextOffsetBytes(): Optional<Long> = nextOffsetBytes.getOptional("next_offset_bytes")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun requestedOffsetBytes(): Optional<Long> =
            requestedOffsetBytes.getOptional("requested_offset_bytes")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun totalSizeBytes(): Optional<Long> = totalSizeBytes.getOptional("total_size_bytes")

        /**
         * Returns the raw JSON value of [data].
         *
         * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<String> = data

        /**
         * Returns the raw JSON value of [dataOffsetBytes].
         *
         * Unlike [dataOffsetBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("data_offset_bytes")
        @ExcludeMissing
        fun _dataOffsetBytes(): JsonField<Long> = dataOffsetBytes

        /**
         * Returns the raw JSON value of [events].
         *
         * Unlike [events], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("events") @ExcludeMissing fun _events(): JsonField<List<Event>> = events

        /**
         * Returns the raw JSON value of [isEof].
         *
         * Unlike [isEof], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_eof") @ExcludeMissing fun _isEof(): JsonField<Boolean> = isEof

        /**
         * Returns the raw JSON value of [isTruncated].
         *
         * Unlike [isTruncated], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_truncated")
        @ExcludeMissing
        fun _isTruncated(): JsonField<Boolean> = isTruncated

        /**
         * Returns the raw JSON value of [nextOffsetBytes].
         *
         * Unlike [nextOffsetBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("next_offset_bytes")
        @ExcludeMissing
        fun _nextOffsetBytes(): JsonField<Long> = nextOffsetBytes

        /**
         * Returns the raw JSON value of [requestedOffsetBytes].
         *
         * Unlike [requestedOffsetBytes], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("requested_offset_bytes")
        @ExcludeMissing
        fun _requestedOffsetBytes(): JsonField<Long> = requestedOffsetBytes

        /**
         * Returns the raw JSON value of [totalSizeBytes].
         *
         * Unlike [totalSizeBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("total_size_bytes")
        @ExcludeMissing
        fun _totalSizeBytes(): JsonField<Long> = totalSizeBytes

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

            /** Returns a mutable builder for constructing an instance of [Stdout]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Stdout]. */
        class Builder internal constructor() {

            private var data: JsonField<String> = JsonMissing.of()
            private var dataOffsetBytes: JsonField<Long> = JsonMissing.of()
            private var events: JsonField<MutableList<Event>>? = null
            private var isEof: JsonField<Boolean> = JsonMissing.of()
            private var isTruncated: JsonField<Boolean> = JsonMissing.of()
            private var nextOffsetBytes: JsonField<Long> = JsonMissing.of()
            private var requestedOffsetBytes: JsonField<Long> = JsonMissing.of()
            private var totalSizeBytes: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(stdout: Stdout) = apply {
                data = stdout.data
                dataOffsetBytes = stdout.dataOffsetBytes
                events = stdout.events.map { it.toMutableList() }
                isEof = stdout.isEof
                isTruncated = stdout.isTruncated
                nextOffsetBytes = stdout.nextOffsetBytes
                requestedOffsetBytes = stdout.requestedOffsetBytes
                totalSizeBytes = stdout.totalSizeBytes
                additionalProperties = stdout.additionalProperties.toMutableMap()
            }

            fun data(data: String) = data(JsonField.of(data))

            /**
             * Sets [Builder.data] to an arbitrary JSON value.
             *
             * You should usually call [Builder.data] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun data(data: JsonField<String>) = apply { this.data = data }

            fun dataOffsetBytes(dataOffsetBytes: Long) =
                dataOffsetBytes(JsonField.of(dataOffsetBytes))

            /**
             * Sets [Builder.dataOffsetBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dataOffsetBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun dataOffsetBytes(dataOffsetBytes: JsonField<Long>) = apply {
                this.dataOffsetBytes = dataOffsetBytes
            }

            fun events(events: List<Event>) = events(JsonField.of(events))

            /**
             * Sets [Builder.events] to an arbitrary JSON value.
             *
             * You should usually call [Builder.events] with a well-typed `List<Event>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun events(events: JsonField<List<Event>>) = apply {
                this.events = events.map { it.toMutableList() }
            }

            /**
             * Adds a single [Event] to [events].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEvent(event: Event) = apply {
                events =
                    (events ?: JsonField.of(mutableListOf())).also {
                        checkKnown("events", it).add(event)
                    }
            }

            fun isEof(isEof: Boolean) = isEof(JsonField.of(isEof))

            /**
             * Sets [Builder.isEof] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isEof] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isEof(isEof: JsonField<Boolean>) = apply { this.isEof = isEof }

            fun isTruncated(isTruncated: Boolean) = isTruncated(JsonField.of(isTruncated))

            /**
             * Sets [Builder.isTruncated] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isTruncated] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isTruncated(isTruncated: JsonField<Boolean>) = apply {
                this.isTruncated = isTruncated
            }

            fun nextOffsetBytes(nextOffsetBytes: Long) =
                nextOffsetBytes(JsonField.of(nextOffsetBytes))

            /**
             * Sets [Builder.nextOffsetBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nextOffsetBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun nextOffsetBytes(nextOffsetBytes: JsonField<Long>) = apply {
                this.nextOffsetBytes = nextOffsetBytes
            }

            fun requestedOffsetBytes(requestedOffsetBytes: Long) =
                requestedOffsetBytes(JsonField.of(requestedOffsetBytes))

            /**
             * Sets [Builder.requestedOffsetBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestedOffsetBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun requestedOffsetBytes(requestedOffsetBytes: JsonField<Long>) = apply {
                this.requestedOffsetBytes = requestedOffsetBytes
            }

            fun totalSizeBytes(totalSizeBytes: Long) = totalSizeBytes(JsonField.of(totalSizeBytes))

            /**
             * Sets [Builder.totalSizeBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.totalSizeBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun totalSizeBytes(totalSizeBytes: JsonField<Long>) = apply {
                this.totalSizeBytes = totalSizeBytes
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
             * Returns an immutable instance of [Stdout].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Stdout =
                Stdout(
                    data,
                    dataOffsetBytes,
                    (events ?: JsonMissing.of()).map { it.toImmutable() },
                    isEof,
                    isTruncated,
                    nextOffsetBytes,
                    requestedOffsetBytes,
                    totalSizeBytes,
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
        fun validate(): Stdout = apply {
            if (validated) {
                return@apply
            }

            data()
            dataOffsetBytes()
            events().ifPresent { it.forEach { it.validate() } }
            isEof()
            isTruncated()
            nextOffsetBytes()
            requestedOffsetBytes()
            totalSizeBytes()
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
            (if (data.asKnown().isPresent) 1 else 0) +
                (if (dataOffsetBytes.asKnown().isPresent) 1 else 0) +
                (events.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (isEof.asKnown().isPresent) 1 else 0) +
                (if (isTruncated.asKnown().isPresent) 1 else 0) +
                (if (nextOffsetBytes.asKnown().isPresent) 1 else 0) +
                (if (requestedOffsetBytes.asKnown().isPresent) 1 else 0) +
                (if (totalSizeBytes.asKnown().isPresent) 1 else 0)

        class Event
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val dataOffsetBytes: JsonField<Long>,
            private val sizeBytes: JsonField<Long>,
            private val stream: JsonField<Stream>,
            private val timestampMicros: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("data_offset_bytes")
                @ExcludeMissing
                dataOffsetBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("size_bytes")
                @ExcludeMissing
                sizeBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("stream")
                @ExcludeMissing
                stream: JsonField<Stream> = JsonMissing.of(),
                @JsonProperty("timestamp_micros")
                @ExcludeMissing
                timestampMicros: JsonField<Long> = JsonMissing.of(),
            ) : this(dataOffsetBytes, sizeBytes, stream, timestampMicros, mutableMapOf())

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun dataOffsetBytes(): Optional<Long> = dataOffsetBytes.getOptional("data_offset_bytes")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun sizeBytes(): Optional<Long> = sizeBytes.getOptional("size_bytes")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun stream(): Optional<Stream> = stream.getOptional("stream")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun timestampMicros(): Optional<Long> = timestampMicros.getOptional("timestamp_micros")

            /**
             * Returns the raw JSON value of [dataOffsetBytes].
             *
             * Unlike [dataOffsetBytes], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("data_offset_bytes")
            @ExcludeMissing
            fun _dataOffsetBytes(): JsonField<Long> = dataOffsetBytes

            /**
             * Returns the raw JSON value of [sizeBytes].
             *
             * Unlike [sizeBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("size_bytes")
            @ExcludeMissing
            fun _sizeBytes(): JsonField<Long> = sizeBytes

            /**
             * Returns the raw JSON value of [stream].
             *
             * Unlike [stream], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("stream") @ExcludeMissing fun _stream(): JsonField<Stream> = stream

            /**
             * Returns the raw JSON value of [timestampMicros].
             *
             * Unlike [timestampMicros], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("timestamp_micros")
            @ExcludeMissing
            fun _timestampMicros(): JsonField<Long> = timestampMicros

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

                /** Returns a mutable builder for constructing an instance of [Event]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Event]. */
            class Builder internal constructor() {

                private var dataOffsetBytes: JsonField<Long> = JsonMissing.of()
                private var sizeBytes: JsonField<Long> = JsonMissing.of()
                private var stream: JsonField<Stream> = JsonMissing.of()
                private var timestampMicros: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(event: Event) = apply {
                    dataOffsetBytes = event.dataOffsetBytes
                    sizeBytes = event.sizeBytes
                    stream = event.stream
                    timestampMicros = event.timestampMicros
                    additionalProperties = event.additionalProperties.toMutableMap()
                }

                fun dataOffsetBytes(dataOffsetBytes: Long) =
                    dataOffsetBytes(JsonField.of(dataOffsetBytes))

                /**
                 * Sets [Builder.dataOffsetBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.dataOffsetBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun dataOffsetBytes(dataOffsetBytes: JsonField<Long>) = apply {
                    this.dataOffsetBytes = dataOffsetBytes
                }

                fun sizeBytes(sizeBytes: Long) = sizeBytes(JsonField.of(sizeBytes))

                /**
                 * Sets [Builder.sizeBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sizeBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sizeBytes(sizeBytes: JsonField<Long>) = apply { this.sizeBytes = sizeBytes }

                fun stream(stream: Stream) = stream(JsonField.of(stream))

                /**
                 * Sets [Builder.stream] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.stream] with a well-typed [Stream] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun stream(stream: JsonField<Stream>) = apply { this.stream = stream }

                fun timestampMicros(timestampMicros: Long) =
                    timestampMicros(JsonField.of(timestampMicros))

                /**
                 * Sets [Builder.timestampMicros] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.timestampMicros] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun timestampMicros(timestampMicros: JsonField<Long>) = apply {
                    this.timestampMicros = timestampMicros
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Event].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Event =
                    Event(
                        dataOffsetBytes,
                        sizeBytes,
                        stream,
                        timestampMicros,
                        additionalProperties.toMutableMap(),
                    )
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
            fun validate(): Event = apply {
                if (validated) {
                    return@apply
                }

                dataOffsetBytes()
                sizeBytes()
                stream().ifPresent { it.validate() }
                timestampMicros()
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
                (if (dataOffsetBytes.asKnown().isPresent) 1 else 0) +
                    (if (sizeBytes.asKnown().isPresent) 1 else 0) +
                    (stream.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (timestampMicros.asKnown().isPresent) 1 else 0)

            class Stream @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val STDOUT = of("STDOUT")

                    @JvmField val STDERR = of("STDERR")

                    @JvmStatic fun of(value: String) = Stream(JsonField.of(value))
                }

                /** An enum containing [Stream]'s known values. */
                enum class Known {
                    STDOUT,
                    STDERR,
                }

                /**
                 * An enum containing [Stream]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Stream] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    STDOUT,
                    STDERR,
                    /**
                     * An enum member indicating that [Stream] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        STDOUT -> Value.STDOUT
                        STDERR -> Value.STDERR
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        STDOUT -> Known.STDOUT
                        STDERR -> Known.STDERR
                        else -> throw LangChainInvalidDataException("Unknown Stream: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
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
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Stream = apply {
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

                    return other is Stream && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Event &&
                    dataOffsetBytes == other.dataOffsetBytes &&
                    sizeBytes == other.sizeBytes &&
                    stream == other.stream &&
                    timestampMicros == other.timestampMicros &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    dataOffsetBytes,
                    sizeBytes,
                    stream,
                    timestampMicros,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Event{dataOffsetBytes=$dataOffsetBytes, sizeBytes=$sizeBytes, stream=$stream, timestampMicros=$timestampMicros, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Stdout &&
                data == other.data &&
                dataOffsetBytes == other.dataOffsetBytes &&
                events == other.events &&
                isEof == other.isEof &&
                isTruncated == other.isTruncated &&
                nextOffsetBytes == other.nextOffsetBytes &&
                requestedOffsetBytes == other.requestedOffsetBytes &&
                totalSizeBytes == other.totalSizeBytes &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                data,
                dataOffsetBytes,
                events,
                isEof,
                isTruncated,
                nextOffsetBytes,
                requestedOffsetBytes,
                totalSizeBytes,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Stdout{data=$data, dataOffsetBytes=$dataOffsetBytes, events=$events, isEof=$isEof, isTruncated=$isTruncated, nextOffsetBytes=$nextOffsetBytes, requestedOffsetBytes=$requestedOffsetBytes, totalSizeBytes=$totalSizeBytes, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CommandHistoryRetrieveOutputResponse &&
            commandId == other.commandId &&
            cursor == other.cursor &&
            stderr == other.stderr &&
            stdout == other.stdout &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(commandId, cursor, stderr, stdout, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CommandHistoryRetrieveOutputResponse{commandId=$commandId, cursor=$cursor, stderr=$stderr, stdout=$stdout, additionalProperties=$additionalProperties}"
}
