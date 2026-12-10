// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.UserGroupService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see UserGroupService.list */
class UserGroupListPage
private constructor(
    private val service: UserGroupService,
    private val params: UserGroupListParams,
    private val response: UserGroupListPageResponse,
) : Page<UserGroupListResponse> {

    /**
     * Delegates to [UserGroupListPageResponse], but gracefully handles missing data.
     *
     * @see UserGroupListPageResponse.items
     */
    override fun items(): List<UserGroupListResponse> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [UserGroupListPageResponse], but gracefully handles missing data.
     *
     * @see UserGroupListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): UserGroupListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): UserGroupListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<UserGroupListResponse> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): UserGroupListParams = params

    /** The response that this page was parsed from. */
    fun response(): UserGroupListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UserGroupListPage].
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

    /** A builder for [UserGroupListPage]. */
    class Builder internal constructor() {

        private var service: UserGroupService? = null
        private var params: UserGroupListParams? = null
        private var response: UserGroupListPageResponse? = null

        @JvmSynthetic
        internal fun from(userGroupListPage: UserGroupListPage) = apply {
            service = userGroupListPage.service
            params = userGroupListPage.params
            response = userGroupListPage.response
        }

        fun service(service: UserGroupService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: UserGroupListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: UserGroupListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [UserGroupListPage].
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
        fun build(): UserGroupListPage =
            UserGroupListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserGroupListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "UserGroupListPage{service=$service, params=$params, response=$response}"
}
