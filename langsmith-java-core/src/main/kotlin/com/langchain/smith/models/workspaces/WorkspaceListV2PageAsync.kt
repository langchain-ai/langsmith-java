// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.workspaces

import com.langchain.smith.core.AutoPagerAsync
import com.langchain.smith.core.PageAsync
import com.langchain.smith.core.checkRequired
import com.langchain.smith.services.async.WorkspaceServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see WorkspaceServiceAsync.listV2 */
class WorkspaceListV2PageAsync
private constructor(
    private val service: WorkspaceServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: WorkspaceListV2Params,
    private val response: WorkspaceListV2PageResponse,
) : PageAsync<WorkspaceListV2Response> {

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

    override fun nextPage(): CompletableFuture<WorkspaceListV2PageAsync> =
        service.listV2(nextPageParams())

    fun autoPager(): AutoPagerAsync<WorkspaceListV2Response> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): WorkspaceListV2Params = params

    /** The response that this page was parsed from. */
    fun response(): WorkspaceListV2PageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [WorkspaceListV2PageAsync].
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

    /** A builder for [WorkspaceListV2PageAsync]. */
    class Builder internal constructor() {

        private var service: WorkspaceServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: WorkspaceListV2Params? = null
        private var response: WorkspaceListV2PageResponse? = null

        @JvmSynthetic
        internal fun from(workspaceListV2PageAsync: WorkspaceListV2PageAsync) = apply {
            service = workspaceListV2PageAsync.service
            streamHandlerExecutor = workspaceListV2PageAsync.streamHandlerExecutor
            params = workspaceListV2PageAsync.params
            response = workspaceListV2PageAsync.response
        }

        fun service(service: WorkspaceServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: WorkspaceListV2Params) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: WorkspaceListV2PageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [WorkspaceListV2PageAsync].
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
        fun build(): WorkspaceListV2PageAsync =
            WorkspaceListV2PageAsync(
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

        return other is WorkspaceListV2PageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "WorkspaceListV2PageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
