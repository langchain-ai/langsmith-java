// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.workspaces

import com.langchain.smith.core.Params
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Get all workspaces visible to this auth in the current org. Does not create a new workspace/org.
 *
 * Deprecated: use GET /api/v2/workspaces, which returns an object with items and next_cursor. Pass
 * next_cursor as cursor until it is null. The include_deleted option is supported on both versions.
 */
@Deprecated(
    "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
)
class WorkspaceListV1Params
private constructor(
    private val dataPlaneId: String?,
    private val includeDeleted: Boolean?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun dataPlaneId(): Optional<String> = Optional.ofNullable(dataPlaneId)

    fun includeDeleted(): Optional<Boolean> = Optional.ofNullable(includeDeleted)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): WorkspaceListV1Params = builder().build()

        /** Returns a mutable builder for constructing an instance of [WorkspaceListV1Params]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [WorkspaceListV1Params]. */
    class Builder internal constructor() {

        private var dataPlaneId: String? = null
        private var includeDeleted: Boolean? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(workspaceListV1Params: WorkspaceListV1Params) = apply {
            dataPlaneId = workspaceListV1Params.dataPlaneId
            includeDeleted = workspaceListV1Params.includeDeleted
            additionalHeaders = workspaceListV1Params.additionalHeaders.toBuilder()
            additionalQueryParams = workspaceListV1Params.additionalQueryParams.toBuilder()
        }

        fun dataPlaneId(dataPlaneId: String?) = apply { this.dataPlaneId = dataPlaneId }

        /** Alias for calling [Builder.dataPlaneId] with `dataPlaneId.orElse(null)`. */
        fun dataPlaneId(dataPlaneId: Optional<String>) = dataPlaneId(dataPlaneId.getOrNull())

        fun includeDeleted(includeDeleted: Boolean?) = apply {
            this.includeDeleted = includeDeleted
        }

        /**
         * Alias for [Builder.includeDeleted].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeDeleted(includeDeleted: Boolean) = includeDeleted(includeDeleted as Boolean?)

        /** Alias for calling [Builder.includeDeleted] with `includeDeleted.orElse(null)`. */
        fun includeDeleted(includeDeleted: Optional<Boolean>) =
            includeDeleted(includeDeleted.getOrNull())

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
         * Returns an immutable instance of [WorkspaceListV1Params].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): WorkspaceListV1Params =
            WorkspaceListV1Params(
                dataPlaneId,
                includeDeleted,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                dataPlaneId?.let { put("data_plane_id", it) }
                includeDeleted?.let { put("include_deleted", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WorkspaceListV1Params &&
            dataPlaneId == other.dataPlaneId &&
            includeDeleted == other.includeDeleted &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(dataPlaneId, includeDeleted, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "WorkspaceListV1Params{dataPlaneId=$dataPlaneId, includeDeleted=$includeDeleted, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
