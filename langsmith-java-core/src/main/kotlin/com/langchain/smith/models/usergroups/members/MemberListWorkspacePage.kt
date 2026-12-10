// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.blocking.usergroups.MemberService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see MemberService.listWorkspace */
class MemberListWorkspacePage
private constructor(
    private val service: MemberService,
    private val params: MemberListWorkspaceParams,
    private val response: MemberListWorkspacePageResponse,
) : Page<MemberListWorkspaceResponse> {

    /**
     * Delegates to [MemberListWorkspacePageResponse], but gracefully handles missing data.
     *
     * @see MemberListWorkspacePageResponse.items
     */
    override fun items(): List<MemberListWorkspaceResponse> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [MemberListWorkspacePageResponse], but gracefully handles missing data.
     *
     * @see MemberListWorkspacePageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): MemberListWorkspaceParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): MemberListWorkspacePage = service.listWorkspace(nextPageParams())

    fun autoPager(): AutoPager<MemberListWorkspaceResponse> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): MemberListWorkspaceParams = params

    /** The response that this page was parsed from. */
    fun response(): MemberListWorkspacePageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MemberListWorkspacePage].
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

    /** A builder for [MemberListWorkspacePage]. */
    class Builder internal constructor() {

        private var service: MemberService? = null
        private var params: MemberListWorkspaceParams? = null
        private var response: MemberListWorkspacePageResponse? = null

        @JvmSynthetic
        internal fun from(memberListWorkspacePage: MemberListWorkspacePage) = apply {
            service = memberListWorkspacePage.service
            params = memberListWorkspacePage.params
            response = memberListWorkspacePage.response
        }

        fun service(service: MemberService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: MemberListWorkspaceParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: MemberListWorkspacePageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [MemberListWorkspacePage].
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
        fun build(): MemberListWorkspacePage =
            MemberListWorkspacePage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MemberListWorkspacePage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "MemberListWorkspacePage{service=$service, params=$params, response=$response}"
}
