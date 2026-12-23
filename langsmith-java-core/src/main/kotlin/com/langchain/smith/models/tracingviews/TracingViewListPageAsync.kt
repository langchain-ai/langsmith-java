// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.tracingviews

import com.langchain.smith.core.AutoPagerAsync
import com.langchain.smith.core.PageAsync
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.async.TracingViewServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see TracingViewServiceAsync.list */
class TracingViewListPageAsync
private constructor(
    private val service: TracingViewServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: TracingViewListParams,
    private val response: TracingViewListPageResponse,
) : PageAsync<TracingView> {

    /**
     * Delegates to [TracingViewListPageResponse], but gracefully handles missing data.
     *
     * @see TracingViewListPageResponse.items
     */
    override fun items(): List<TracingView> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [TracingViewListPageResponse], but gracefully handles missing data.
     *
     * @see TracingViewListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): TracingViewListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<TracingViewListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<TracingView> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): TracingViewListParams = params

    /** The response that this page was parsed from. */
    fun response(): TracingViewListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TracingViewListPageAsync].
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

    /** A builder for [TracingViewListPageAsync]. */
    class Builder internal constructor() {

        private var service: TracingViewServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: TracingViewListParams? = null
        private var response: TracingViewListPageResponse? = null

        @JvmSynthetic
        internal fun from(tracingViewListPageAsync: TracingViewListPageAsync) = apply {
            service = tracingViewListPageAsync.service
            streamHandlerExecutor = tracingViewListPageAsync.streamHandlerExecutor
            params = tracingViewListPageAsync.params
            response = tracingViewListPageAsync.response
        }

        fun service(service: TracingViewServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: TracingViewListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: TracingViewListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [TracingViewListPageAsync].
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
        fun build(): TracingViewListPageAsync =
            TracingViewListPageAsync(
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

        return other is TracingViewListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "TracingViewListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
