// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import com.langchain.smith.core.AutoPagerAsync
import com.langchain.smith.core.PageAsync
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.async.usergroups.MemberServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see MemberServiceAsync.listWorkspace */
class MemberListWorkspacePageAsync
private constructor(
    private val service: MemberServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: MemberListWorkspaceParams,
    private val response: MemberListWorkspacePageResponse,
) : PageAsync<MemberListWorkspaceResponse> {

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

    override fun nextPage(): CompletableFuture<MemberListWorkspacePageAsync> =
        service.listWorkspace(nextPageParams())

    fun autoPager(): AutoPagerAsync<MemberListWorkspaceResponse> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): MemberListWorkspaceParams = params

    /** The response that this page was parsed from. */
    fun response(): MemberListWorkspacePageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MemberListWorkspacePageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MemberListWorkspacePageAsync]. */
    class Builder internal constructor() {

        private var service: MemberServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: MemberListWorkspaceParams? = null
        private var response: MemberListWorkspacePageResponse? = null

        @JvmSynthetic
        internal fun from(memberListWorkspacePageAsync: MemberListWorkspacePageAsync) = apply {
            service = memberListWorkspacePageAsync.service
            streamHandlerExecutor = memberListWorkspacePageAsync.streamHandlerExecutor
            params = memberListWorkspacePageAsync.params
            response = memberListWorkspacePageAsync.response
        }

        fun service(service: MemberServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: MemberListWorkspaceParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: MemberListWorkspacePageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [MemberListWorkspacePageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MemberListWorkspacePageAsync =
            MemberListWorkspacePageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MemberListWorkspacePageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "MemberListWorkspacePageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
