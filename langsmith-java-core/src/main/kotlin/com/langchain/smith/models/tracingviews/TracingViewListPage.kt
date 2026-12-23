// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.tracingviews

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.TracingViewService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see TracingViewService.list */
class TracingViewListPage
private constructor(
    private val service: TracingViewService,
    private val params: TracingViewListParams,
    private val response: TracingViewListPageResponse,
) : Page<TracingView> {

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

    override fun nextPage(): TracingViewListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<TracingView> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): TracingViewListParams = params

    /** The response that this page was parsed from. */
    fun response(): TracingViewListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TracingViewListPage].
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

    /** A builder for [TracingViewListPage]. */
    class Builder internal constructor() {

        private var service: TracingViewService? = null
        private var params: TracingViewListParams? = null
        private var response: TracingViewListPageResponse? = null

        @JvmSynthetic
        internal fun from(tracingViewListPage: TracingViewListPage) = apply {
            service = tracingViewListPage.service
            params = tracingViewListPage.params
            response = tracingViewListPage.response
        }

        fun service(service: TracingViewService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: TracingViewListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: TracingViewListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [TracingViewListPage].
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
        fun build(): TracingViewListPage =
            TracingViewListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TracingViewListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "TracingViewListPage{service=$service, params=$params, response=$response}"
}
