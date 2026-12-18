// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.datasets.versions

import com.langchain.smith.core.AutoPagerAsync
import com.langchain.smith.core.PageAsync
import com.langchain.smith.core.checkRequired
import com.langchain.smith.models.datasets.DatasetVersion
import com.langchain.smith.services.async.datasets.VersionServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see VersionServiceAsync.listV2 */
class VersionListV2PageAsync
private constructor(
    private val service: VersionServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: VersionListV2Params,
    private val response: VersionListV2PageResponse,
) : PageAsync<DatasetVersion> {

    /**
     * Delegates to [VersionListV2PageResponse], but gracefully handles missing data.
     *
     * @see VersionListV2PageResponse.items
     */
    override fun items(): List<DatasetVersion> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [VersionListV2PageResponse], but gracefully handles missing data.
     *
     * @see VersionListV2PageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): VersionListV2Params {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<VersionListV2PageAsync> =
        service.listV2(nextPageParams())

    fun autoPager(): AutoPagerAsync<DatasetVersion> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): VersionListV2Params = params

    /** The response that this page was parsed from. */
    fun response(): VersionListV2PageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [VersionListV2PageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [VersionListV2PageAsync]. */
    class Builder internal constructor() {

        private var service: VersionServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: VersionListV2Params? = null
        private var response: VersionListV2PageResponse? = null

        @JvmSynthetic
        internal fun from(versionListV2PageAsync: VersionListV2PageAsync) = apply {
            service = versionListV2PageAsync.service
            streamHandlerExecutor = versionListV2PageAsync.streamHandlerExecutor
            params = versionListV2PageAsync.params
            response = versionListV2PageAsync.response
        }

        fun service(service: VersionServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: VersionListV2Params) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: VersionListV2PageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [VersionListV2PageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): VersionListV2PageAsync =
            VersionListV2PageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is VersionListV2PageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "VersionListV2PageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
