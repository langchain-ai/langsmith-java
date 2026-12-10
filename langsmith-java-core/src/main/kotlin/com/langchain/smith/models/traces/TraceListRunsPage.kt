// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.traces

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.models.runs.Run
import com.langchain.smith.services.blocking.TraceService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see TraceService.listRuns */
class TraceListRunsPage
private constructor(
    private val service: TraceService,
    private val params: TraceListRunsParams,
    private val response: TraceListRunsPageResponse,
) : Page<Run> {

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

    override fun nextPage(): TraceListRunsPage = service.listRuns(nextPageParams())

    fun autoPager(): AutoPager<Run> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): TraceListRunsParams = params

    /** The response that this page was parsed from. */
    fun response(): TraceListRunsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TraceListRunsPage].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TraceListRunsPage]. */
    class Builder internal constructor() {

        private var service: TraceService? = null
        private var params: TraceListRunsParams? = null
        private var response: TraceListRunsPageResponse? = null

        @JvmSynthetic
        internal fun from(traceListRunsPage: TraceListRunsPage) = apply {
            service = traceListRunsPage.service
            params = traceListRunsPage.params
            response = traceListRunsPage.response
        }

        fun service(service: TraceService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: TraceListRunsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: TraceListRunsPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [TraceListRunsPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TraceListRunsPage =
            TraceListRunsPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TraceListRunsPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "TraceListRunsPage{service=$service, params=$params, response=$response}"
}
