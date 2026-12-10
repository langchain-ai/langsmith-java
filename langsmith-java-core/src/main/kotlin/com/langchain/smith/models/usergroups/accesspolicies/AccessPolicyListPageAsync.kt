// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.accesspolicies

import com.langchain.smith.core.AutoPagerAsync
import com.langchain.smith.core.PageAsync
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.async.usergroups.AccessPolicyServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see AccessPolicyServiceAsync.list */
class AccessPolicyListPageAsync
private constructor(
    private val service: AccessPolicyServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: AccessPolicyListParams,
    private val response: AccessPolicyListPageResponse,
) : PageAsync<UserGroupAccessPolicy> {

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

    override fun nextPage(): CompletableFuture<AccessPolicyListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<UserGroupAccessPolicy> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): AccessPolicyListParams = params

    /** The response that this page was parsed from. */
    fun response(): AccessPolicyListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AccessPolicyListPageAsync].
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

    /** A builder for [AccessPolicyListPageAsync]. */
    class Builder internal constructor() {

        private var service: AccessPolicyServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: AccessPolicyListParams? = null
        private var response: AccessPolicyListPageResponse? = null

        @JvmSynthetic
        internal fun from(accessPolicyListPageAsync: AccessPolicyListPageAsync) = apply {
            service = accessPolicyListPageAsync.service
            streamHandlerExecutor = accessPolicyListPageAsync.streamHandlerExecutor
            params = accessPolicyListPageAsync.params
            response = accessPolicyListPageAsync.response
        }

        fun service(service: AccessPolicyServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: AccessPolicyListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: AccessPolicyListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [AccessPolicyListPageAsync].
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
        fun build(): AccessPolicyListPageAsync =
            AccessPolicyListPageAsync(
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

        return other is AccessPolicyListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "AccessPolicyListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
