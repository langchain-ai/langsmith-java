// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.threads.ThreadAggregateStatsParams
import com.langchain.smith.models.threads.ThreadAggregateStatsResponse
import com.langchain.smith.models.threads.ThreadListTracesPage
import com.langchain.smith.models.threads.ThreadListTracesParams
import com.langchain.smith.models.threads.ThreadQueryPage
import com.langchain.smith.models.threads.ThreadQueryParams
import com.langchain.smith.models.threads.ThreadStats
import com.langchain.smith.models.threads.ThreadStatsParams
import com.langchain.smith.services.blocking.threads.ShareService
import com.langchain.smith.services.blocking.threads.StreamingService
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

    fun streaming(): StreamingService

    fun share(): ShareService

    /**
     * GET with body payload — no resources created. Returns aggregate statistics for threads in a
     * tracing project. The response includes the thread counts, run counts, latency percentiles,
     * rates, token totals, and cost totals requested in `select`. Set `stride` to return the
     * statistics as a time series in `buckets`.
     *
     * Use `trace_filter` with v2 syntax. For example, `status:error` matches traces whose root run
     * has an error.
     *
     * **Self-hosted LangSmith.** If your deployment uses the legacy query backend, use
     * [legacy function-style filters](https://docs.langchain.com/langsmith/trace-query-syntax#filter-query-language)
     * in the `filter` field. The equivalent filter is `eq(status, "error")`.
     *
     * Self-hosted deployments require LangSmith `v0.17` or later.
     */
    fun aggregateStats(params: ThreadAggregateStatsParams): ThreadAggregateStatsResponse =
        aggregateStats(params, RequestOptions.none())

    /** @see aggregateStats */
    fun aggregateStats(
        params: ThreadAggregateStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadAggregateStatsResponse

    /**
     * Retrieve all traces belonging to a specific thread within a project.
     *
     * Self-hosted deployments require LangSmith `v0.16` or later.
     */
    fun listTraces(threadId: String, params: ThreadListTracesParams): ThreadListTracesPage =
        listTraces(threadId, params, RequestOptions.none())

    /** @see listTraces */
    fun listTraces(
        threadId: String,
        params: ThreadListTracesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadListTracesPage =
        listTraces(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see listTraces */
    fun listTraces(params: ThreadListTracesParams): ThreadListTracesPage =
        listTraces(params, RequestOptions.none())

    /** @see listTraces */
    fun listTraces(
        params: ThreadListTracesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadListTracesPage

    /**
     * GET with body payload — no resources created. Returns the threads in a tracing project
     * matching the query passed as the request payload. Results are filtered by the given time
     * range and optional filters, with cursor-based pagination.
     *
     * Use `trace_filter` to require a matching trace in the thread. It evaluates root-run fields
     * (for example, `status:error`) and supported trace-wide aggregates. For example,
     * `total_tokens:>100` uses the token total for that trace, not just its root run. Use
     * `tree_filter` (for example, `run_type:tool`) to require a matching run anywhere in the
     * thread. These filters can match in different traces within the same thread. Use
     * `thread_filter` for conditions on the complete thread summary, such as `turn_count:>2`. All
     * supplied filters must match.
     *
     * **Self-hosted LangSmith.** If your deployment uses the legacy query backend, use
     * [legacy function-style filters](https://docs.langchain.com/langsmith/trace-query-syntax#filter-query-language)
     * in `filter` and omit `trace_filter`, `tree_filter`, and `thread_filter`. V2 filters return
     * HTTP 501 on these deployments.
     *
     * `ai_search` cannot be combined with `sem_filter`. With full AI search enabled, `ai_search`
     * translates natural language into query filters and time bounds and cannot be combined with
     * explicit filter expressions. Otherwise, `ai_search` retains legacy semantic-only behavior.
     * Use `sem_filter` for semantic-only matching combined with structured filters. AI search
     * requires organization consent. When semantic matching is needed, `Accept: text/event-stream`
     * is required; requests without it return 406. AI search is unavailable on deployments that
     * route queries to the v1 backend and returns 501 there.
     *
     * Self-hosted deployments require LangSmith `v0.16` or later.
     */
    fun query(): ThreadQueryPage = query(ThreadQueryParams.none())

    /** @see query */
    fun query(
        params: ThreadQueryParams = ThreadQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadQueryPage

    /** @see query */
    fun query(params: ThreadQueryParams = ThreadQueryParams.none()): ThreadQueryPage =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(requestOptions: RequestOptions): ThreadQueryPage =
        query(ThreadQueryParams.none(), requestOptions)

    /**
     * Compute aggregate stats for a single thread (turn count, latency percentiles, token/cost
     * sums, and detail breakdowns) within a project.
     *
     * Self-hosted deployments require LangSmith `v0.16` or later.
     */
    fun stats(threadId: String, params: ThreadStatsParams): ThreadStats =
        stats(threadId, params, RequestOptions.none())

    /** @see stats */
    fun stats(
        threadId: String,
        params: ThreadStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadStats = stats(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see stats */
    fun stats(params: ThreadStatsParams): ThreadStats = stats(params, RequestOptions.none())

    /** @see stats */
    fun stats(
        params: ThreadStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ThreadStats

    /** A view of [ThreadService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ThreadService.WithRawResponse

        fun streaming(): StreamingService.WithRawResponse

        fun share(): ShareService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/threads/stats`, but is otherwise the same
         * as [ThreadService.aggregateStats].
         */
        @MustBeClosed
        fun aggregateStats(
            params: ThreadAggregateStatsParams
        ): HttpResponseFor<ThreadAggregateStatsResponse> =
            aggregateStats(params, RequestOptions.none())

        /** @see aggregateStats */
        @MustBeClosed
        fun aggregateStats(
            params: ThreadAggregateStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadAggregateStatsResponse>

        /**
         * Returns a raw HTTP response for `get /api/v2/threads/{thread_id}/traces`, but is
         * otherwise the same as [ThreadService.listTraces].
         */
        @MustBeClosed
        fun listTraces(
            threadId: String,
            params: ThreadListTracesParams,
        ): HttpResponseFor<ThreadListTracesPage> =
            listTraces(threadId, params, RequestOptions.none())

        /** @see listTraces */
        @MustBeClosed
        fun listTraces(
            threadId: String,
            params: ThreadListTracesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadListTracesPage> =
            listTraces(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see listTraces */
        @MustBeClosed
        fun listTraces(params: ThreadListTracesParams): HttpResponseFor<ThreadListTracesPage> =
            listTraces(params, RequestOptions.none())

        /** @see listTraces */
        @MustBeClosed
        fun listTraces(
            params: ThreadListTracesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadListTracesPage>

        /**
         * Returns a raw HTTP response for `post /api/v2/threads/query`, but is otherwise the same
         * as [ThreadService.query].
         */
        @MustBeClosed
        fun query(): HttpResponseFor<ThreadQueryPage> = query(ThreadQueryParams.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: ThreadQueryParams = ThreadQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadQueryPage>

        /** @see query */
        @MustBeClosed
        fun query(
            params: ThreadQueryParams = ThreadQueryParams.none()
        ): HttpResponseFor<ThreadQueryPage> = query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(requestOptions: RequestOptions): HttpResponseFor<ThreadQueryPage> =
            query(ThreadQueryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/threads/{thread_id}/stats`, but is otherwise
         * the same as [ThreadService.stats].
         */
        @MustBeClosed
        fun stats(threadId: String, params: ThreadStatsParams): HttpResponseFor<ThreadStats> =
            stats(threadId, params, RequestOptions.none())

        /** @see stats */
        @MustBeClosed
        fun stats(
            threadId: String,
            params: ThreadStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadStats> =
            stats(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see stats */
        @MustBeClosed
        fun stats(params: ThreadStatsParams): HttpResponseFor<ThreadStats> =
            stats(params, RequestOptions.none())

        /** @see stats */
        @MustBeClosed
        fun stats(
            params: ThreadStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ThreadStats>
    }
}
