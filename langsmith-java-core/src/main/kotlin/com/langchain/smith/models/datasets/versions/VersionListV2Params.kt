// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.datasets.versions

import com.langchain.smith.core.Params
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Returns one page of the versions of a dataset, newest first. A version is the state of the
 * dataset after a change to its examples; its as_of is the time of that change, and its tags are
 * the tags pointing at it. Pass the next_cursor of a response as cursor, with the same search and
 * example_id, to get the next page. next_cursor is null on the last page. Requires permission to
 * read the dataset.
 */
class VersionListV2Params
private constructor(
    private val datasetId: String?,
    private val cursor: String?,
    private val exampleId: String?,
    private val pageSize: Long?,
    private val search: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun datasetId(): Optional<String> = Optional.ofNullable(datasetId)

    /** The next_cursor of the previous response. Omit it for the first page. */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /** Return only versions in which the example with this ID was created, changed, or deleted. */
    fun exampleId(): Optional<String> = Optional.ofNullable(exampleId)

    /** Maximum number of versions to return. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Return only versions with a tag that contains this text, ignoring case. */
    fun search(): Optional<String> = Optional.ofNullable(search)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): VersionListV2Params = builder().build()

        /** Returns a mutable builder for constructing an instance of [VersionListV2Params]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [VersionListV2Params]. */
    class Builder internal constructor() {

        private var datasetId: String? = null
        private var cursor: String? = null
        private var exampleId: String? = null
        private var pageSize: Long? = null
        private var search: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(versionListV2Params: VersionListV2Params) = apply {
            datasetId = versionListV2Params.datasetId
            cursor = versionListV2Params.cursor
            exampleId = versionListV2Params.exampleId
            pageSize = versionListV2Params.pageSize
            search = versionListV2Params.search
            additionalHeaders = versionListV2Params.additionalHeaders.toBuilder()
            additionalQueryParams = versionListV2Params.additionalQueryParams.toBuilder()
        }

        fun datasetId(datasetId: String?) = apply { this.datasetId = datasetId }

        /** Alias for calling [Builder.datasetId] with `datasetId.orElse(null)`. */
        fun datasetId(datasetId: Optional<String>) = datasetId(datasetId.getOrNull())

        /** The next_cursor of the previous response. Omit it for the first page. */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /**
         * Return only versions in which the example with this ID was created, changed, or deleted.
         */
        fun exampleId(exampleId: String?) = apply { this.exampleId = exampleId }

        /** Alias for calling [Builder.exampleId] with `exampleId.orElse(null)`. */
        fun exampleId(exampleId: Optional<String>) = exampleId(exampleId.getOrNull())

        /** Maximum number of versions to return. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** Return only versions with a tag that contains this text, ignoring case. */
        fun search(search: String?) = apply { this.search = search }

        /** Alias for calling [Builder.search] with `search.orElse(null)`. */
        fun search(search: Optional<String>) = search(search.getOrNull())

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
         * Returns an immutable instance of [VersionListV2Params].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): VersionListV2Params =
            VersionListV2Params(
                datasetId,
                cursor,
                exampleId,
                pageSize,
                search,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> datasetId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                cursor?.let { put("cursor", it) }
                exampleId?.let { put("example_id", it) }
                pageSize?.let { put("page_size", it.toString()) }
                search?.let { put("search", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is VersionListV2Params &&
            datasetId == other.datasetId &&
            cursor == other.cursor &&
            exampleId == other.exampleId &&
            pageSize == other.pageSize &&
            search == other.search &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            datasetId,
            cursor,
            exampleId,
            pageSize,
            search,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "VersionListV2Params{datasetId=$datasetId, cursor=$cursor, exampleId=$exampleId, pageSize=$pageSize, search=$search, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
