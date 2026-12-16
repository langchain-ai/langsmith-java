// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.fleet

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.fleet.threads.ThreadActivateSandboxParams
import com.langchain.smith.models.fleet.threads.ThreadActivateSandboxResponse
import com.langchain.smith.models.fleet.threads.ThreadCreateParams
import com.langchain.smith.models.fleet.threads.ThreadCreateResponse
import com.langchain.smith.models.fleet.threads.ThreadListPage
import com.langchain.smith.models.fleet.threads.ThreadListParams
import com.langchain.smith.models.fleet.threads.ThreadRetrieveParams
import com.langchain.smith.models.fleet.threads.ThreadRetrieveResponse
import com.langchain.smith.models.fleet.threads.ThreadUpdateParams
import com.langchain.smith.models.fleet.threads.ThreadUpdateResponse
import java.util.function.Consumer

interface ThreadService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ThreadService

    /**
     * Create a thread, optionally bound to an agent. Subsequent runs are started on it via `POST
     * /v1/fleet/threads/{thread_id}/runs/stream`.
     */
    fun create(): ThreadCreateResponse = create(ThreadCreateParams.none())

    /** @see create */
    fun create(
        params: ThreadCreateParams = ThreadCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadCreateResponse

    /** @see create */
    fun create(params: ThreadCreateParams = ThreadCreateParams.none()): ThreadCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): ThreadCreateResponse =
        create(ThreadCreateParams.none(), requestOptions)

    /**
     * Returns thread metadata, status, and runtime state for the given thread id. A thread whose
     * state grew past the size other endpoints will relay is still returned in full, with
     * `state_too_large` set — writes to it will fail, so treat it as read-only. Past 32 MiB the
     * state cannot be relayed at all and the request returns 422. When present, `sandbox.status`
     * reflects the sandbox's current status.
     */
    fun retrieve(threadId: String): ThreadRetrieveResponse =
        retrieve(threadId, ThreadRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        threadId: String,
        params: ThreadRetrieveParams = ThreadRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadRetrieveResponse =
        retrieve(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        threadId: String,
        params: ThreadRetrieveParams = ThreadRetrieveParams.none(),
    ): ThreadRetrieveResponse = retrieve(threadId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ThreadRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadRetrieveResponse

    /** @see retrieve */
    fun retrieve(params: ThreadRetrieveParams): ThreadRetrieveResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(threadId: String, requestOptions: RequestOptions): ThreadRetrieveResponse =
        retrieve(threadId, ThreadRetrieveParams.none(), requestOptions)

    /**
     * Updates thread fields such as title and metadata. Omitted fields are unchanged; null values
     * clear fields where supported.
     */
    fun update(threadId: String): ThreadUpdateResponse = update(threadId, ThreadUpdateParams.none())

    /** @see update */
    fun update(
        threadId: String,
        params: ThreadUpdateParams = ThreadUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadUpdateResponse = update(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see update */
    fun update(
        threadId: String,
        params: ThreadUpdateParams = ThreadUpdateParams.none(),
    ): ThreadUpdateResponse = update(threadId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ThreadUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadUpdateResponse

    /** @see update */
    fun update(params: ThreadUpdateParams): ThreadUpdateResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(threadId: String, requestOptions: RequestOptions): ThreadUpdateResponse =
        update(threadId, ThreadUpdateParams.none(), requestOptions)

    /**
     * Returns one page of the caller's recent non-test threads, ordered by latest conversation
     * activity. Omit `agent_id` to list across all of the caller's agents (an inbox); pass it to
     * scope to a single agent. Results are always limited to threads owned by the caller. Returns a
     * slim summary per thread without full LangGraph thread state.
     *
     * Sort order is fixed to recency descending — `state_updated_at` desc nulls last, then
     * `updated_at` desc nulls last, then `created_at` desc. By default only non-test threads are
     * returned (`test_run=false`); pass `test_run=true` to list test-run threads instead.
     * Pagination is cursor-based; pass `next_cursor` from the previous response to fetch the next
     * page.
     *
     * Each thread's `title` is sourced from `metadata.thread_title` (fallback
     * `metadata.first_message_preview`) and `last_message` from `metadata.last_message_preview`,
     * both written by the agent runtime at the end of each turn and lazily backfilled on thread
     * open. Neither requires reading `values`, keeping the list query cheap.
     *
     * Note: `is_pinned` is supported as a temporary filter while pinning lives in metadata; it will
     * be removed once pinning becomes a first-class field.
     */
    fun list(): ThreadListPage = list(ThreadListParams.none())

    /** @see list */
    fun list(
        params: ThreadListParams = ThreadListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadListPage

    /** @see list */
    fun list(params: ThreadListParams = ThreadListParams.none()): ThreadListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ThreadListPage =
        list(ThreadListParams.none(), requestOptions)

    /**
     * Starts or resumes the sandbox referenced by the thread and returns when it is ready. The
     * operation is idempotent. The thread must include sandbox.sandbox_slug.
     */
    fun activateSandbox(threadId: String): ThreadActivateSandboxResponse =
        activateSandbox(threadId, ThreadActivateSandboxParams.none())

    /** @see activateSandbox */
    fun activateSandbox(
        threadId: String,
        params: ThreadActivateSandboxParams = ThreadActivateSandboxParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadActivateSandboxResponse =
        activateSandbox(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see activateSandbox */
    fun activateSandbox(
        threadId: String,
        params: ThreadActivateSandboxParams = ThreadActivateSandboxParams.none(),
    ): ThreadActivateSandboxResponse = activateSandbox(threadId, params, RequestOptions.none())

    /** @see activateSandbox */
    fun activateSandbox(
        params: ThreadActivateSandboxParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadActivateSandboxResponse

    /** @see activateSandbox */
    fun activateSandbox(params: ThreadActivateSandboxParams): ThreadActivateSandboxResponse =
        activateSandbox(params, RequestOptions.none())

    /** @see activateSandbox */
    fun activateSandbox(
        threadId: String,
        requestOptions: RequestOptions,
    ): ThreadActivateSandboxResponse =
        activateSandbox(threadId, ThreadActivateSandboxParams.none(), requestOptions)

    /** A view of [ThreadService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ThreadService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/fleet/threads`, but is otherwise the same as
         * [ThreadService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<ThreadCreateResponse> = create(ThreadCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ThreadCreateParams = ThreadCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadCreateResponse>

        /** @see create */
        @MustBeClosed
        fun create(
            params: ThreadCreateParams = ThreadCreateParams.none()
        ): HttpResponseFor<ThreadCreateResponse> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<ThreadCreateResponse> =
            create(ThreadCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/fleet/threads/{thread_id}`, but is otherwise the
         * same as [ThreadService.retrieve].
         */
        @MustBeClosed
        fun retrieve(threadId: String): HttpResponseFor<ThreadRetrieveResponse> =
            retrieve(threadId, ThreadRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            threadId: String,
            params: ThreadRetrieveParams = ThreadRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadRetrieveResponse> =
            retrieve(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            threadId: String,
            params: ThreadRetrieveParams = ThreadRetrieveParams.none(),
        ): HttpResponseFor<ThreadRetrieveResponse> =
            retrieve(threadId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ThreadRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ThreadRetrieveParams): HttpResponseFor<ThreadRetrieveResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            threadId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ThreadRetrieveResponse> =
            retrieve(threadId, ThreadRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /v1/fleet/threads/{thread_id}`, but is otherwise
         * the same as [ThreadService.update].
         */
        @MustBeClosed
        fun update(threadId: String): HttpResponseFor<ThreadUpdateResponse> =
            update(threadId, ThreadUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            threadId: String,
            params: ThreadUpdateParams = ThreadUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadUpdateResponse> =
            update(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            threadId: String,
            params: ThreadUpdateParams = ThreadUpdateParams.none(),
        ): HttpResponseFor<ThreadUpdateResponse> = update(threadId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: ThreadUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadUpdateResponse>

        /** @see update */
        @MustBeClosed
        fun update(params: ThreadUpdateParams): HttpResponseFor<ThreadUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            threadId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ThreadUpdateResponse> =
            update(threadId, ThreadUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/fleet/threads`, but is otherwise the same as
         * [ThreadService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<ThreadListPage> = list(ThreadListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ThreadListParams = ThreadListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ThreadListParams = ThreadListParams.none()
        ): HttpResponseFor<ThreadListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ThreadListPage> =
            list(ThreadListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/fleet/threads/{thread_id}/sandbox-activation`,
         * but is otherwise the same as [ThreadService.activateSandbox].
         */
        @MustBeClosed
        fun activateSandbox(threadId: String): HttpResponseFor<ThreadActivateSandboxResponse> =
            activateSandbox(threadId, ThreadActivateSandboxParams.none())

        /** @see activateSandbox */
        @MustBeClosed
        fun activateSandbox(
            threadId: String,
            params: ThreadActivateSandboxParams = ThreadActivateSandboxParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadActivateSandboxResponse> =
            activateSandbox(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see activateSandbox */
        @MustBeClosed
        fun activateSandbox(
            threadId: String,
            params: ThreadActivateSandboxParams = ThreadActivateSandboxParams.none(),
        ): HttpResponseFor<ThreadActivateSandboxResponse> =
            activateSandbox(threadId, params, RequestOptions.none())

        /** @see activateSandbox */
        @MustBeClosed
        fun activateSandbox(
            params: ThreadActivateSandboxParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadActivateSandboxResponse>

        /** @see activateSandbox */
        @MustBeClosed
        fun activateSandbox(
            params: ThreadActivateSandboxParams
        ): HttpResponseFor<ThreadActivateSandboxResponse> =
            activateSandbox(params, RequestOptions.none())

        /** @see activateSandbox */
        @MustBeClosed
        fun activateSandbox(
            threadId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ThreadActivateSandboxResponse> =
            activateSandbox(threadId, ThreadActivateSandboxParams.none(), requestOptions)
    }
}
