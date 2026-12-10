// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.accesspolicies

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.usergroups.AccessPolicyService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see AccessPolicyService.list */
class AccessPolicyListPage
private constructor(
    private val service: AccessPolicyService,
    private val params: AccessPolicyListParams,
    private val response: AccessPolicyListPageResponse,
) : Page<UserGroupAccessPolicy> {

    /**
     * Delegates to [AccessPolicyListPageResponse], but gracefully handles missing data.
     *
     * @see AccessPolicyListPageResponse.items
     */
    override fun items(): List<UserGroupAccessPolicy> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [AccessPolicyListPageResponse], but gracefully handles missing data.
     *
     * @see AccessPolicyListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): AccessPolicyListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): AccessPolicyListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<UserGroupAccessPolicy> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): AccessPolicyListParams = params

    /** The response that this page was parsed from. */
    fun response(): AccessPolicyListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AccessPolicyListPage].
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

    /** A builder for [AccessPolicyListPage]. */
    class Builder internal constructor() {

        private var service: AccessPolicyService? = null
        private var params: AccessPolicyListParams? = null
        private var response: AccessPolicyListPageResponse? = null

        @JvmSynthetic
        internal fun from(accessPolicyListPage: AccessPolicyListPage) = apply {
            service = accessPolicyListPage.service
            params = accessPolicyListPage.params
            response = accessPolicyListPage.response
        }

        fun service(service: AccessPolicyService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: AccessPolicyListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: AccessPolicyListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [AccessPolicyListPage].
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
        fun build(): AccessPolicyListPage =
            AccessPolicyListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AccessPolicyListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "AccessPolicyListPage{service=$service, params=$params, response=$response}"
}
