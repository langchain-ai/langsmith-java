// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.workspaces

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.WorkspaceService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see WorkspaceService.listV2 */
class WorkspaceListV2Page
private constructor(
    private val service: WorkspaceService,
    private val params: WorkspaceListV2Params,
    private val response: WorkspaceListV2PageResponse,
) : Page<WorkspaceListV2Response> {

    /**
     * Delegates to [WorkspaceListV2PageResponse], but gracefully handles missing data.
     *
     * @see WorkspaceListV2PageResponse.items
     */
    override fun items(): List<WorkspaceListV2Response> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [WorkspaceListV2PageResponse], but gracefully handles missing data.
     *
     * @see WorkspaceListV2PageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): WorkspaceListV2Params {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): WorkspaceListV2Page = service.listV2(nextPageParams())

    fun autoPager(): AutoPager<WorkspaceListV2Response> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): WorkspaceListV2Params = params

    /** The response that this page was parsed from. */
    fun response(): WorkspaceListV2PageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [WorkspaceListV2Page].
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

    /** A builder for [WorkspaceListV2Page]. */
    class Builder internal constructor() {

        private var service: WorkspaceService? = null
        private var params: WorkspaceListV2Params? = null
        private var response: WorkspaceListV2PageResponse? = null

        @JvmSynthetic
        internal fun from(workspaceListV2Page: WorkspaceListV2Page) = apply {
            service = workspaceListV2Page.service
            params = workspaceListV2Page.params
            response = workspaceListV2Page.response
        }

        fun service(service: WorkspaceService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: WorkspaceListV2Params) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: WorkspaceListV2PageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [WorkspaceListV2Page].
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
        fun build(): WorkspaceListV2Page =
            WorkspaceListV2Page(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WorkspaceListV2Page &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "WorkspaceListV2Page{service=$service, params=$params, response=$response}"
}
