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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CommandHistory
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val command: JsonField<String>,
    private val durationMs: JsonField<Long>,
    private val exitCode: JsonField<Long>,
    private val finishedAt: JsonField<OffsetDateTime>,
    private val isCommandTruncated: JsonField<Boolean>,
    private val isPty: JsonField<Boolean>,
    private val matchSources: JsonField<List<MatchSource>>,
    private val outputCapture: JsonField<OutputCapture>,
    private val startedAt: JsonField<OffsetDateTime>,
    private val status: JsonField<Status>,
    private val stderrSizeBytes: JsonField<Long>,
    private val stderrTruncatedBytes: JsonField<Long>,
    private val stdoutSizeBytes: JsonField<Long>,
    private val stdoutTruncatedBytes: JsonField<Long>,
    private val transport: JsonField<Transport>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("command") @ExcludeMissing command: JsonField<String> = JsonMissing.of(),
        @JsonProperty("duration_ms") @ExcludeMissing durationMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("exit_code") @ExcludeMissing exitCode: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("finished_at")
        @ExcludeMissing
        finishedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("is_command_truncated")
        @ExcludeMissing
        isCommandTruncated: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("is_pty") @ExcludeMissing isPty: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("match_sources")
        @ExcludeMissing
        matchSources: JsonField<List<MatchSource>> = JsonMissing.of(),
        @JsonProperty("output_capture")
        @ExcludeMissing
        outputCapture: JsonField<OutputCapture> = JsonMissing.of(),
        @JsonProperty("started_at")
        @ExcludeMissing
        startedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("stderr_size_bytes")
        @ExcludeMissing
        stderrSizeBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("stderr_truncated_bytes")
        @ExcludeMissing
        stderrTruncatedBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("stdout_size_bytes")
        @ExcludeMissing
        stdoutSizeBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("stdout_truncated_bytes")
        @ExcludeMissing
        stdoutTruncatedBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("transport")
        @ExcludeMissing
        transport: JsonField<Transport> = JsonMissing.of(),
    ) : this(
        id,
        command,
        durationMs,
        exitCode,
        finishedAt,
        isCommandTruncated,
        isPty,
        matchSources,
        outputCapture,
        startedAt,
        status,
        stderrSizeBytes,
        stderrTruncatedBytes,
        stdoutSizeBytes,
        stdoutTruncatedBytes,
        transport,
        mutableMapOf(),
    )

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun command(): Optional<String> = command.getOptional("command")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun durationMs(): Optional<Long> = durationMs.getOptional("duration_ms")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun exitCode(): Optional<Long> = exitCode.getOptional("exit_code")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun finishedAt(): Optional<OffsetDateTime> = finishedAt.getOptional("finished_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isCommandTruncated(): Optional<Boolean> =
        isCommandTruncated.getOptional("is_command_truncated")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isPty(): Optional<Boolean> = isPty.getOptional("is_pty")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun matchSources(): Optional<List<MatchSource>> = matchSources.getOptional("match_sources")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outputCapture(): Optional<OutputCapture> = outputCapture.getOptional("output_capture")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startedAt(): Optional<OffsetDateTime> = startedAt.getOptional("started_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stderrSizeBytes(): Optional<Long> = stderrSizeBytes.getOptional("stderr_size_bytes")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stderrTruncatedBytes(): Optional<Long> =
        stderrTruncatedBytes.getOptional("stderr_truncated_bytes")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stdoutSizeBytes(): Optional<Long> = stdoutSizeBytes.getOptional("stdout_size_bytes")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun stdoutTruncatedBytes(): Optional<Long> =
        stdoutTruncatedBytes.getOptional("stdout_truncated_bytes")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transport(): Optional<Transport> = transport.getOptional("transport")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [command].
     *
     * Unlike [command], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("command") @ExcludeMissing fun _command(): JsonField<String> = command

    /**
     * Returns the raw JSON value of [durationMs].
     *
     * Unlike [durationMs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("duration_ms") @ExcludeMissing fun _durationMs(): JsonField<Long> = durationMs

    /**
     * Returns the raw JSON value of [exitCode].
     *
     * Unlike [exitCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("exit_code") @ExcludeMissing fun _exitCode(): JsonField<Long> = exitCode

    /**
     * Returns the raw JSON value of [finishedAt].
     *
     * Unlike [finishedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("finished_at")
    @ExcludeMissing
    fun _finishedAt(): JsonField<OffsetDateTime> = finishedAt

    /**
     * Returns the raw JSON value of [isCommandTruncated].
     *
     * Unlike [isCommandTruncated], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("is_command_truncated")
    @ExcludeMissing
    fun _isCommandTruncated(): JsonField<Boolean> = isCommandTruncated

    /**
     * Returns the raw JSON value of [isPty].
     *
     * Unlike [isPty], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_pty") @ExcludeMissing fun _isPty(): JsonField<Boolean> = isPty

    /**
     * Returns the raw JSON value of [matchSources].
     *
     * Unlike [matchSources], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("match_sources")
    @ExcludeMissing
    fun _matchSources(): JsonField<List<MatchSource>> = matchSources

    /**
     * Returns the raw JSON value of [outputCapture].
     *
     * Unlike [outputCapture], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("output_capture")
    @ExcludeMissing
    fun _outputCapture(): JsonField<OutputCapture> = outputCapture

    /**
     * Returns the raw JSON value of [startedAt].
     *
     * Unlike [startedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("started_at")
    @ExcludeMissing
    fun _startedAt(): JsonField<OffsetDateTime> = startedAt

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [stderrSizeBytes].
     *
     * Unlike [stderrSizeBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stderr_size_bytes")
    @ExcludeMissing
    fun _stderrSizeBytes(): JsonField<Long> = stderrSizeBytes

    /**
     * Returns the raw JSON value of [stderrTruncatedBytes].
     *
     * Unlike [stderrTruncatedBytes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("stderr_truncated_bytes")
    @ExcludeMissing
    fun _stderrTruncatedBytes(): JsonField<Long> = stderrTruncatedBytes

    /**
     * Returns the raw JSON value of [stdoutSizeBytes].
     *
     * Unlike [stdoutSizeBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stdout_size_bytes")
    @ExcludeMissing
    fun _stdoutSizeBytes(): JsonField<Long> = stdoutSizeBytes

    /**
     * Returns the raw JSON value of [stdoutTruncatedBytes].
     *
     * Unlike [stdoutTruncatedBytes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("stdout_truncated_bytes")
    @ExcludeMissing
    fun _stdoutTruncatedBytes(): JsonField<Long> = stdoutTruncatedBytes

    /**
     * Returns the raw JSON value of [transport].
     *
     * Unlike [transport], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("transport") @ExcludeMissing fun _transport(): JsonField<Transport> = transport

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

        /** Returns a mutable builder for constructing an instance of [CommandHistory]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CommandHistory]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var command: JsonField<String> = JsonMissing.of()
        private var durationMs: JsonField<Long> = JsonMissing.of()
        private var exitCode: JsonField<Long> = JsonMissing.of()
        private var finishedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var isCommandTruncated: JsonField<Boolean> = JsonMissing.of()
        private var isPty: JsonField<Boolean> = JsonMissing.of()
        private var matchSources: JsonField<MutableList<MatchSource>>? = null
        private var outputCapture: JsonField<OutputCapture> = JsonMissing.of()
        private var startedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var stderrSizeBytes: JsonField<Long> = JsonMissing.of()
        private var stderrTruncatedBytes: JsonField<Long> = JsonMissing.of()
        private var stdoutSizeBytes: JsonField<Long> = JsonMissing.of()
        private var stdoutTruncatedBytes: JsonField<Long> = JsonMissing.of()
        private var transport: JsonField<Transport> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(commandHistory: CommandHistory) = apply {
            id = commandHistory.id
            command = commandHistory.command
            durationMs = commandHistory.durationMs
            exitCode = commandHistory.exitCode
            finishedAt = commandHistory.finishedAt
            isCommandTruncated = commandHistory.isCommandTruncated
            isPty = commandHistory.isPty
            matchSources = commandHistory.matchSources.map { it.toMutableList() }
            outputCapture = commandHistory.outputCapture
            startedAt = commandHistory.startedAt
            status = commandHistory.status
            stderrSizeBytes = commandHistory.stderrSizeBytes
            stderrTruncatedBytes = commandHistory.stderrTruncatedBytes
            stdoutSizeBytes = commandHistory.stdoutSizeBytes
            stdoutTruncatedBytes = commandHistory.stdoutTruncatedBytes
            transport = commandHistory.transport
            additionalProperties = commandHistory.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun command(command: String) = command(JsonField.of(command))

        /**
         * Sets [Builder.command] to an arbitrary JSON value.
         *
         * You should usually call [Builder.command] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun command(command: JsonField<String>) = apply { this.command = command }

        fun durationMs(durationMs: Long) = durationMs(JsonField.of(durationMs))

        /**
         * Sets [Builder.durationMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.durationMs] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun durationMs(durationMs: JsonField<Long>) = apply { this.durationMs = durationMs }

        fun exitCode(exitCode: Long) = exitCode(JsonField.of(exitCode))

        /**
         * Sets [Builder.exitCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.exitCode] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun exitCode(exitCode: JsonField<Long>) = apply { this.exitCode = exitCode }

        fun finishedAt(finishedAt: OffsetDateTime) = finishedAt(JsonField.of(finishedAt))

        /**
         * Sets [Builder.finishedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.finishedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun finishedAt(finishedAt: JsonField<OffsetDateTime>) = apply {
            this.finishedAt = finishedAt
        }

        fun isCommandTruncated(isCommandTruncated: Boolean) =
            isCommandTruncated(JsonField.of(isCommandTruncated))

        /**
         * Sets [Builder.isCommandTruncated] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isCommandTruncated] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isCommandTruncated(isCommandTruncated: JsonField<Boolean>) = apply {
            this.isCommandTruncated = isCommandTruncated
        }

        fun isPty(isPty: Boolean) = isPty(JsonField.of(isPty))

        /**
         * Sets [Builder.isPty] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPty] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun isPty(isPty: JsonField<Boolean>) = apply { this.isPty = isPty }

        fun matchSources(matchSources: List<MatchSource>) = matchSources(JsonField.of(matchSources))

        /**
         * Sets [Builder.matchSources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.matchSources] with a well-typed `List<MatchSource>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun matchSources(matchSources: JsonField<List<MatchSource>>) = apply {
            this.matchSources = matchSources.map { it.toMutableList() }
        }

        /**
         * Adds a single [MatchSource] to [matchSources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMatchSource(matchSource: MatchSource) = apply {
            matchSources =
                (matchSources ?: JsonField.of(mutableListOf())).also {
                    checkKnown("matchSources", it).add(matchSource)
                }
        }

        fun outputCapture(outputCapture: OutputCapture) = outputCapture(JsonField.of(outputCapture))

        /**
         * Sets [Builder.outputCapture] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outputCapture] with a well-typed [OutputCapture] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun outputCapture(outputCapture: JsonField<OutputCapture>) = apply {
            this.outputCapture = outputCapture
        }

        fun startedAt(startedAt: OffsetDateTime) = startedAt(JsonField.of(startedAt))

        /**
         * Sets [Builder.startedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startedAt(startedAt: JsonField<OffsetDateTime>) = apply { this.startedAt = startedAt }

        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        fun stderrSizeBytes(stderrSizeBytes: Long) = stderrSizeBytes(JsonField.of(stderrSizeBytes))

        /**
         * Sets [Builder.stderrSizeBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stderrSizeBytes] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun stderrSizeBytes(stderrSizeBytes: JsonField<Long>) = apply {
            this.stderrSizeBytes = stderrSizeBytes
        }

        fun stderrTruncatedBytes(stderrTruncatedBytes: Long) =
            stderrTruncatedBytes(JsonField.of(stderrTruncatedBytes))

        /**
         * Sets [Builder.stderrTruncatedBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stderrTruncatedBytes] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stderrTruncatedBytes(stderrTruncatedBytes: JsonField<Long>) = apply {
            this.stderrTruncatedBytes = stderrTruncatedBytes
        }

        fun stdoutSizeBytes(stdoutSizeBytes: Long) = stdoutSizeBytes(JsonField.of(stdoutSizeBytes))

        /**
         * Sets [Builder.stdoutSizeBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stdoutSizeBytes] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun stdoutSizeBytes(stdoutSizeBytes: JsonField<Long>) = apply {
            this.stdoutSizeBytes = stdoutSizeBytes
        }

        fun stdoutTruncatedBytes(stdoutTruncatedBytes: Long) =
            stdoutTruncatedBytes(JsonField.of(stdoutTruncatedBytes))

        /**
         * Sets [Builder.stdoutTruncatedBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stdoutTruncatedBytes] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun stdoutTruncatedBytes(stdoutTruncatedBytes: JsonField<Long>) = apply {
            this.stdoutTruncatedBytes = stdoutTruncatedBytes
        }

        fun transport(transport: Transport) = transport(JsonField.of(transport))

        /**
         * Sets [Builder.transport] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transport] with a well-typed [Transport] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun transport(transport: JsonField<Transport>) = apply { this.transport = transport }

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
         * Returns an immutable instance of [CommandHistory].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): CommandHistory =
            CommandHistory(
                id,
                command,
                durationMs,
                exitCode,
                finishedAt,
                isCommandTruncated,
                isPty,
                (matchSources ?: JsonMissing.of()).map { it.toImmutable() },
                outputCapture,
                startedAt,
                status,
                stderrSizeBytes,
                stderrTruncatedBytes,
                stdoutSizeBytes,
                stdoutTruncatedBytes,
                transport,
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
    fun validate(): CommandHistory = apply {
        if (validated) {
            return@apply
        }

        id()
        command()
        durationMs()
        exitCode()
        finishedAt()
        isCommandTruncated()
        isPty()
        matchSources().ifPresent { it.forEach { it.validate() } }
        outputCapture().ifPresent { it.validate() }
        startedAt()
        status().ifPresent { it.validate() }
        stderrSizeBytes()
        stderrTruncatedBytes()
        stdoutSizeBytes()
        stdoutTruncatedBytes()
        transport().ifPresent { it.validate() }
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
            (if (command.asKnown().isPresent) 1 else 0) +
            (if (durationMs.asKnown().isPresent) 1 else 0) +
            (if (exitCode.asKnown().isPresent) 1 else 0) +
            (if (finishedAt.asKnown().isPresent) 1 else 0) +
            (if (isCommandTruncated.asKnown().isPresent) 1 else 0) +
            (if (isPty.asKnown().isPresent) 1 else 0) +
            (matchSources.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (outputCapture.asKnown().getOrNull()?.validity() ?: 0) +
            (if (startedAt.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (stderrSizeBytes.asKnown().isPresent) 1 else 0) +
            (if (stderrTruncatedBytes.asKnown().isPresent) 1 else 0) +
            (if (stdoutSizeBytes.asKnown().isPresent) 1 else 0) +
            (if (stdoutTruncatedBytes.asKnown().isPresent) 1 else 0) +
            (transport.asKnown().getOrNull()?.validity() ?: 0)

    class MatchSource @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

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

            @JvmField val COMMAND = of("COMMAND")

            @JvmField val STDOUT = of("STDOUT")

            @JvmField val STDERR = of("STDERR")

            @JvmStatic fun of(value: String) = MatchSource(JsonField.of(value))
        }

        /** An enum containing [MatchSource]'s known values. */
        enum class Known {
            COMMAND,
            STDOUT,
            STDERR,
        }

        /**
         * An enum containing [MatchSource]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [MatchSource] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            COMMAND,
            STDOUT,
            STDERR,
            /**
             * An enum member indicating that [MatchSource] was instantiated with an unknown value.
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
                COMMAND -> Value.COMMAND
                STDOUT -> Value.STDOUT
                STDERR -> Value.STDERR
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
                COMMAND -> Known.COMMAND
                STDOUT -> Known.STDOUT
                STDERR -> Known.STDERR
                else -> throw LangChainInvalidDataException("Unknown MatchSource: $value")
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
        fun validate(): MatchSource = apply {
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

            return other is MatchSource && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class OutputCapture @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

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

            @JvmField val NOT_CAPTURED = of("NOT_CAPTURED")

            @JvmField val PARTIAL = of("PARTIAL")

            @JvmField val COMPLETE = of("COMPLETE")

            @JvmStatic fun of(value: String) = OutputCapture(JsonField.of(value))
        }

        /** An enum containing [OutputCapture]'s known values. */
        enum class Known {
            NOT_CAPTURED,
            PARTIAL,
            COMPLETE,
        }

        /**
         * An enum containing [OutputCapture]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [OutputCapture] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            NOT_CAPTURED,
            PARTIAL,
            COMPLETE,
            /**
             * An enum member indicating that [OutputCapture] was instantiated with an unknown
             * value.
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
                NOT_CAPTURED -> Value.NOT_CAPTURED
                PARTIAL -> Value.PARTIAL
                COMPLETE -> Value.COMPLETE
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
                NOT_CAPTURED -> Known.NOT_CAPTURED
                PARTIAL -> Known.PARTIAL
                COMPLETE -> Known.COMPLETE
                else -> throw LangChainInvalidDataException("Unknown OutputCapture: $value")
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
        fun validate(): OutputCapture = apply {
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

            return other is OutputCapture && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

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

            @JvmField val RUNNING = of("RUNNING")

            @JvmField val SUCCEEDED = of("SUCCEEDED")

            @JvmField val FAILED = of("FAILED")

            @JvmField val UNKNOWN = of("UNKNOWN")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            RUNNING,
            SUCCEEDED,
            FAILED,
            UNKNOWN,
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
            RUNNING,
            SUCCEEDED,
            FAILED,
            UNKNOWN,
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
                RUNNING -> Value.RUNNING
                SUCCEEDED -> Value.SUCCEEDED
                FAILED -> Value.FAILED
                UNKNOWN -> Value.UNKNOWN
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
                RUNNING -> Known.RUNNING
                SUCCEEDED -> Known.SUCCEEDED
                FAILED -> Known.FAILED
                UNKNOWN -> Known.UNKNOWN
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

    class Transport @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val HTTP = of("HTTP")

            @JvmField val SSE = of("SSE")

            @JvmField val WEBSOCKET = of("WEBSOCKET")

            @JvmStatic fun of(value: String) = Transport(JsonField.of(value))
        }

        /** An enum containing [Transport]'s known values. */
        enum class Known {
            HTTP,
            SSE,
            WEBSOCKET,
        }

        /**
         * An enum containing [Transport]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Transport] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            HTTP,
            SSE,
            WEBSOCKET,
            /**
             * An enum member indicating that [Transport] was instantiated with an unknown value.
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
                HTTP -> Value.HTTP
                SSE -> Value.SSE
                WEBSOCKET -> Value.WEBSOCKET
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
                HTTP -> Known.HTTP
                SSE -> Known.SSE
                WEBSOCKET -> Known.WEBSOCKET
                else -> throw LangChainInvalidDataException("Unknown Transport: $value")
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
        fun validate(): Transport = apply {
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

            return other is Transport && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CommandHistory &&
            id == other.id &&
            command == other.command &&
            durationMs == other.durationMs &&
            exitCode == other.exitCode &&
            finishedAt == other.finishedAt &&
            isCommandTruncated == other.isCommandTruncated &&
            isPty == other.isPty &&
            matchSources == other.matchSources &&
            outputCapture == other.outputCapture &&
            startedAt == other.startedAt &&
            status == other.status &&
            stderrSizeBytes == other.stderrSizeBytes &&
            stderrTruncatedBytes == other.stderrTruncatedBytes &&
            stdoutSizeBytes == other.stdoutSizeBytes &&
            stdoutTruncatedBytes == other.stdoutTruncatedBytes &&
            transport == other.transport &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            command,
            durationMs,
            exitCode,
            finishedAt,
            isCommandTruncated,
            isPty,
            matchSources,
            outputCapture,
            startedAt,
            status,
            stderrSizeBytes,
            stderrTruncatedBytes,
            stdoutSizeBytes,
            stdoutTruncatedBytes,
            transport,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CommandHistory{id=$id, command=$command, durationMs=$durationMs, exitCode=$exitCode, finishedAt=$finishedAt, isCommandTruncated=$isCommandTruncated, isPty=$isPty, matchSources=$matchSources, outputCapture=$outputCapture, startedAt=$startedAt, status=$status, stderrSizeBytes=$stderrSizeBytes, stderrTruncatedBytes=$stderrTruncatedBytes, stdoutSizeBytes=$stdoutSizeBytes, stdoutTruncatedBytes=$stdoutTruncatedBytes, transport=$transport, additionalProperties=$additionalProperties}"
}
