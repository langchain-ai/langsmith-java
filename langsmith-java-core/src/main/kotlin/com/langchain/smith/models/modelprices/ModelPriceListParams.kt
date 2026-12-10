// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.modelprices

import com.langchain.smith.core.Params
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List the model prices set for this organization.
 *
 * Returns only the organization's own entries, not the workspace or LangSmith default entries a
 * workspace also prices against; list those from a workspace with `GET /model-price-map`.
 */
class ModelPriceListParams
private constructor(
    private val cursor: String?,
    private val modelConfigId: List<String>?,
    private val pageSize: Long?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** `next_cursor` from the previous page. Treat as opaque. */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /**
     * Only return the prices of these saved model configurations. Without it, prices that belong to
     * a model configuration are left out.
     */
    fun modelConfigId(): Optional<List<String>> = Optional.ofNullable(modelConfigId)

    /** Maximum number of entries to return. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ModelPriceListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ModelPriceListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ModelPriceListParams]. */
    class Builder internal constructor() {

        private var cursor: String? = null
        private var modelConfigId: MutableList<String>? = null
        private var pageSize: Long? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(modelPriceListParams: ModelPriceListParams) = apply {
            cursor = modelPriceListParams.cursor
            modelConfigId = modelPriceListParams.modelConfigId?.toMutableList()
            pageSize = modelPriceListParams.pageSize
            additionalHeaders = modelPriceListParams.additionalHeaders.toBuilder()
            additionalQueryParams = modelPriceListParams.additionalQueryParams.toBuilder()
        }

        /** `next_cursor` from the previous page. Treat as opaque. */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /**
         * Only return the prices of these saved model configurations. Without it, prices that
         * belong to a model configuration are left out.
         */
        fun modelConfigId(modelConfigId: List<String>?) = apply {
            this.modelConfigId = modelConfigId?.toMutableList()
        }

        /** Alias for calling [Builder.modelConfigId] with `modelConfigId.orElse(null)`. */
        fun modelConfigId(modelConfigId: Optional<List<String>>) =
            modelConfigId(modelConfigId.getOrNull())

        /**
         * Adds a single [String] to [Builder.modelConfigId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addModelConfigId(modelConfigId: String) = apply {
            this.modelConfigId =
                (this.modelConfigId ?: mutableListOf()).apply { add(modelConfigId) }
        }

        /** Maximum number of entries to return. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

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
         * Returns an immutable instance of [ModelPriceListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ModelPriceListParams =
            ModelPriceListParams(
                cursor,
                modelConfigId?.toImmutable(),
                pageSize,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                cursor?.let { put("cursor", it) }
                modelConfigId?.forEach { put("model_config_id", it) }
                pageSize?.let { put("page_size", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ModelPriceListParams &&
            cursor == other.cursor &&
            modelConfigId == other.modelConfigId &&
            pageSize == other.pageSize &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(cursor, modelConfigId, pageSize, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ModelPriceListParams{cursor=$cursor, modelConfigId=$modelConfigId, pageSize=$pageSize, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
