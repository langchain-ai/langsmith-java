// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.usergroups.MemberService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see MemberService.list */
class MemberListPage
private constructor(
    private val service: MemberService,
    private val params: MemberListParams,
    private val response: MemberListPageResponse,
) : Page<MemberListResponse> {

    /**
     * Delegates to [MemberListPageResponse], but gracefully handles missing data.
     *
     * @see MemberListPageResponse.items
     */
    override fun items(): List<MemberListResponse> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [MemberListPageResponse], but gracefully handles missing data.
     *
     * @see MemberListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): MemberListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): MemberListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<MemberListResponse> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): MemberListParams = params

    /** The response that this page was parsed from. */
    fun response(): MemberListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MemberListPage].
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

    /** A builder for [MemberListPage]. */
    class Builder internal constructor() {

        private var service: MemberService? = null
        private var params: MemberListParams? = null
        private var response: MemberListPageResponse? = null

        @JvmSynthetic
        internal fun from(memberListPage: MemberListPage) = apply {
            service = memberListPage.service
            params = memberListPage.params
            response = memberListPage.response
        }

        fun service(service: MemberService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: MemberListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: MemberListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [MemberListPage].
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
        fun build(): MemberListPage =
            MemberListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MemberListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "MemberListPage{service=$service, params=$params, response=$response}"
}
