// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.modelprices

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.ModelPriceService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see ModelPriceService.list */
class ModelPriceListPage
private constructor(
    private val service: ModelPriceService,
    private val params: ModelPriceListParams,
    private val response: ModelPriceListPageResponse,
) : Page<ModelPrice> {

    /**
     * Delegates to [ModelPriceListPageResponse], but gracefully handles missing data.
     *
     * @see ModelPriceListPageResponse.items
     */
    override fun items(): List<ModelPrice> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [ModelPriceListPageResponse], but gracefully handles missing data.
     *
     * @see ModelPriceListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): ModelPriceListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): ModelPriceListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<ModelPrice> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ModelPriceListParams = params

    /** The response that this page was parsed from. */
    fun response(): ModelPriceListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ModelPriceListPage].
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

    /** A builder for [ModelPriceListPage]. */
    class Builder internal constructor() {

        private var service: ModelPriceService? = null
        private var params: ModelPriceListParams? = null
        private var response: ModelPriceListPageResponse? = null

        @JvmSynthetic
        internal fun from(modelPriceListPage: ModelPriceListPage) = apply {
            service = modelPriceListPage.service
            params = modelPriceListPage.params
            response = modelPriceListPage.response
        }

        fun service(service: ModelPriceService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ModelPriceListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ModelPriceListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ModelPriceListPage].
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
        fun build(): ModelPriceListPage =
            ModelPriceListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ModelPriceListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "ModelPriceListPage{service=$service, params=$params, response=$response}"
}
