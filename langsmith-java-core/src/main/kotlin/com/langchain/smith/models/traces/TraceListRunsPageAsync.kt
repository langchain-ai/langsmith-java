// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.traces

import com.langchain.smith.core.AutoPagerAsync
import com.langchain.smith.core.PageAsync
import com.langchain.smith.core.checkRequired
import com.langchain.smith.models.runs.Run
import com.langchain.smith.services.async.TraceServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see TraceServiceAsync.listRuns */
class TraceListRunsPageAsync
private constructor(
    private val service: TraceServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: TraceListRunsParams,
    private val response: TraceListRunsPageResponse,
) : PageAsync<Run> {

    /**
     * Delegates to [TraceListRunsPageResponse], but gracefully handles missing data.
     *
     * @see TraceListRunsPageResponse.items
     */
    override fun items(): List<Run> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [TraceListRunsPageResponse], but gracefully handles missing data.
     *
     * @see TraceListRunsPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): TraceListRunsParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<TraceListRunsPageAsync> =
        service.listRuns(nextPageParams())

    fun autoPager(): AutoPagerAsync<Run> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): TraceListRunsParams = params

    /** The response that this page was parsed from. */
    fun response(): TraceListRunsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TraceListRunsPageAsync].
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

    /** A builder for [TraceListRunsPageAsync]. */
    class Builder internal constructor() {

        private var service: TraceServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: TraceListRunsParams? = null
        private var response: TraceListRunsPageResponse? = null

        @JvmSynthetic
        internal fun from(traceListRunsPageAsync: TraceListRunsPageAsync) = apply {
            service = traceListRunsPageAsync.service
            streamHandlerExecutor = traceListRunsPageAsync.streamHandlerExecutor
            params = traceListRunsPageAsync.params
            response = traceListRunsPageAsync.response
        }

        fun service(service: TraceServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: TraceListRunsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: TraceListRunsPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [TraceListRunsPageAsync].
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
        fun build(): TraceListRunsPageAsync =
            TraceListRunsPageAsync(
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

        return other is TraceListRunsPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "TraceListRunsPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
