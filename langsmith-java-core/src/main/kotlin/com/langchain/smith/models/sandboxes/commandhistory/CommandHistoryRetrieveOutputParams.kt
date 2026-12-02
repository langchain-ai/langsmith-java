// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commandhistory

import com.langchain.smith.core.Params
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Beta: these log reads may change in incompatible ways before general availability. Return
 * retained stdout and stderr with timing spans, continuing from an opaque byte-position cursor.
 * Each stream's data is base64-encoded arbitrary bytes; offsets and sizes refer to decoded bytes.
 * Events describe spans within those bytes, with optional observation timestamps in Unix
 * microseconds. A truncated stream may skip bytes. is_eof describes the current captured output,
 * not command completion; more output may arrive later. Output remains readable while the sandbox
 * is stopped. Access requires the sandbox creator or sandboxes:exec.
 */
class CommandHistoryRetrieveOutputParams
private constructor(
    private val sandboxId: String,
    private val commandId: String?,
    private val cursor: String?,
    private val maxBytesPerStream: Long?,
    private val maxEventsPerStream: Long?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): String = sandboxId

    fun commandId(): Optional<String> = Optional.ofNullable(commandId)

    /** Output continuation cursor; omit to start at the beginning */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /** Maximum bytes returned per stream */
    fun maxBytesPerStream(): Optional<Long> = Optional.ofNullable(maxBytesPerStream)

    /** Maximum timing spans per stream */
    fun maxEventsPerStream(): Optional<Long> = Optional.ofNullable(maxEventsPerStream)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [CommandHistoryRetrieveOutputParams].
         *
         * The following fields are required:
         * ```java
         * .sandboxId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CommandHistoryRetrieveOutputParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var commandId: String? = null
        private var cursor: String? = null
        private var maxBytesPerStream: Long? = null
        private var maxEventsPerStream: Long? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(commandHistoryRetrieveOutputParams: CommandHistoryRetrieveOutputParams) =
            apply {
                sandboxId = commandHistoryRetrieveOutputParams.sandboxId
                commandId = commandHistoryRetrieveOutputParams.commandId
                cursor = commandHistoryRetrieveOutputParams.cursor
                maxBytesPerStream = commandHistoryRetrieveOutputParams.maxBytesPerStream
                maxEventsPerStream = commandHistoryRetrieveOutputParams.maxEventsPerStream
                additionalHeaders = commandHistoryRetrieveOutputParams.additionalHeaders.toBuilder()
                additionalQueryParams =
                    commandHistoryRetrieveOutputParams.additionalQueryParams.toBuilder()
            }

        fun sandboxId(sandboxId: String) = apply { this.sandboxId = sandboxId }

        fun commandId(commandId: String?) = apply { this.commandId = commandId }

        /** Alias for calling [Builder.commandId] with `commandId.orElse(null)`. */
        fun commandId(commandId: Optional<String>) = commandId(commandId.getOrNull())

        /** Output continuation cursor; omit to start at the beginning */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /** Maximum bytes returned per stream */
        fun maxBytesPerStream(maxBytesPerStream: Long?) = apply {
            this.maxBytesPerStream = maxBytesPerStream
        }

        /**
         * Alias for [Builder.maxBytesPerStream].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxBytesPerStream(maxBytesPerStream: Long) =
            maxBytesPerStream(maxBytesPerStream as Long?)

        /** Alias for calling [Builder.maxBytesPerStream] with `maxBytesPerStream.orElse(null)`. */
        fun maxBytesPerStream(maxBytesPerStream: Optional<Long>) =
            maxBytesPerStream(maxBytesPerStream.getOrNull())

        /** Maximum timing spans per stream */
        fun maxEventsPerStream(maxEventsPerStream: Long?) = apply {
            this.maxEventsPerStream = maxEventsPerStream
        }

        /**
         * Alias for [Builder.maxEventsPerStream].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxEventsPerStream(maxEventsPerStream: Long) =
            maxEventsPerStream(maxEventsPerStream as Long?)

        /**
         * Alias for calling [Builder.maxEventsPerStream] with `maxEventsPerStream.orElse(null)`.
         */
        fun maxEventsPerStream(maxEventsPerStream: Optional<Long>) =
            maxEventsPerStream(maxEventsPerStream.getOrNull())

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
         * Returns an immutable instance of [CommandHistoryRetrieveOutputParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .sandboxId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CommandHistoryRetrieveOutputParams =
            CommandHistoryRetrieveOutputParams(
                checkRequired("sandboxId", sandboxId),
                commandId,
                cursor,
                maxBytesPerStream,
                maxEventsPerStream,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sandboxId
            1 -> commandId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                cursor?.let { put("cursor", it) }
                maxBytesPerStream?.let { put("max_bytes_per_stream", it.toString()) }
                maxEventsPerStream?.let { put("max_events_per_stream", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CommandHistoryRetrieveOutputParams &&
            sandboxId == other.sandboxId &&
            commandId == other.commandId &&
            cursor == other.cursor &&
            maxBytesPerStream == other.maxBytesPerStream &&
            maxEventsPerStream == other.maxEventsPerStream &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            sandboxId,
            commandId,
            cursor,
            maxBytesPerStream,
            maxEventsPerStream,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "CommandHistoryRetrieveOutputParams{sandboxId=$sandboxId, commandId=$commandId, cursor=$cursor, maxBytesPerStream=$maxBytesPerStream, maxEventsPerStream=$maxEventsPerStream, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
