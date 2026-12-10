// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.langchain.smith.core.AutoPagerAsync
import com.langchain.smith.core.PageAsync
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.async.UserGroupServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see UserGroupServiceAsync.list */
class UserGroupListPageAsync
private constructor(
    private val service: UserGroupServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: UserGroupListParams,
    private val response: UserGroupListPageResponse,
) : PageAsync<UserGroupListResponse> {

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

    override fun nextPage(): CompletableFuture<UserGroupListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<UserGroupListResponse> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): UserGroupListParams = params

    /** The response that this page was parsed from. */
    fun response(): UserGroupListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UserGroupListPageAsync].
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

    /** A builder for [UserGroupListPageAsync]. */
    class Builder internal constructor() {

        private var service: UserGroupServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: UserGroupListParams? = null
        private var response: UserGroupListPageResponse? = null

        @JvmSynthetic
        internal fun from(userGroupListPageAsync: UserGroupListPageAsync) = apply {
            service = userGroupListPageAsync.service
            streamHandlerExecutor = userGroupListPageAsync.streamHandlerExecutor
            params = userGroupListPageAsync.params
            response = userGroupListPageAsync.response
        }

        fun service(service: UserGroupServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: UserGroupListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: UserGroupListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [UserGroupListPageAsync].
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
        fun build(): UserGroupListPageAsync =
            UserGroupListPageAsync(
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

        return other is UserGroupListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "UserGroupListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
