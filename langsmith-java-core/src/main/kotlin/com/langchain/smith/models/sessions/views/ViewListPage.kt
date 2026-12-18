// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sessions.views

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.sessions.ViewService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see ViewService.list */
class ViewListPage
private constructor(
    private val service: ViewService,
    private val params: ViewListParams,
    private val response: ViewListPageResponse,
) : Page<FilterView> {

    /**
     * Delegates to [ViewListPageResponse], but gracefully handles missing data.
     *
     * @see ViewListPageResponse.items
     */
    override fun items(): List<FilterView> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [ViewListPageResponse], but gracefully handles missing data.
     *
     * @see ViewListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): ViewListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): ViewListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<FilterView> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ViewListParams = params

    /** The response that this page was parsed from. */
    fun response(): ViewListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ViewListPage].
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

    /** A builder for [ViewListPage]. */
    class Builder internal constructor() {

        private var service: ViewService? = null
        private var params: ViewListParams? = null
        private var response: ViewListPageResponse? = null

        @JvmSynthetic
        internal fun from(viewListPage: ViewListPage) = apply {
            service = viewListPage.service
            params = viewListPage.params
            response = viewListPage.response
        }

        fun service(service: ViewService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ViewListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ViewListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ViewListPage].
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
        fun build(): ViewListPage =
            ViewListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ViewListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "ViewListPage{service=$service, params=$params, response=$response}"
}
