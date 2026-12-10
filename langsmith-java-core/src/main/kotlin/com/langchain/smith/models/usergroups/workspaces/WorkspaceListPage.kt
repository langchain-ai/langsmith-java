// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.workspaces

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.usergroups.WorkspaceService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see WorkspaceService.list */
class WorkspaceListPage
private constructor(
    private val service: WorkspaceService,
    private val params: WorkspaceListParams,
    private val response: WorkspaceListPageResponse,
) : Page<UserGroupWorkspaceGrant> {

    /**
     * Delegates to [WorkspaceListPageResponse], but gracefully handles missing data.
     *
     * @see WorkspaceListPageResponse.items
     */
    override fun items(): List<UserGroupWorkspaceGrant> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [WorkspaceListPageResponse], but gracefully handles missing data.
     *
     * @see WorkspaceListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): WorkspaceListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): WorkspaceListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<UserGroupWorkspaceGrant> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): WorkspaceListParams = params

    /** The response that this page was parsed from. */
    fun response(): WorkspaceListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [WorkspaceListPage].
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

    /** A builder for [WorkspaceListPage]. */
    class Builder internal constructor() {

        private var service: WorkspaceService? = null
        private var params: WorkspaceListParams? = null
        private var response: WorkspaceListPageResponse? = null

        @JvmSynthetic
        internal fun from(workspaceListPage: WorkspaceListPage) = apply {
            service = workspaceListPage.service
            params = workspaceListPage.params
            response = workspaceListPage.response
        }

        fun service(service: WorkspaceService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: WorkspaceListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: WorkspaceListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [WorkspaceListPage].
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
        fun build(): WorkspaceListPage =
            WorkspaceListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WorkspaceListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "WorkspaceListPage{service=$service, params=$params, response=$response}"
}
