// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.traces.TraceListRunsPageAsync
import com.langchain.smith.models.traces.TraceListRunsParams
import com.langchain.smith.models.traces.TraceQueryPageAsync
import com.langchain.smith.models.traces.TraceQueryParams
import com.langchain.smith.services.async.traces.StreamingServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface TraceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TraceServiceAsync

    fun streaming(): StreamingServiceAsync

    /**
     * Returns runs for a trace ID within min/max start time. Optional `filter`; repeatable
     * `selects` to select fields to return.
     *
     * Without `page_size` or `cursor`, every run in the trace is returned in one response. Set
     * `page_size` to get pages of runs, then pass each response's `next_cursor` as `cursor` until
     * it is null.
     *
     * Self-hosted deployments require LangSmith `v0.16` or later.
     */
    fun listRuns(
        traceId: String,
        params: TraceListRunsParams,
    ): CompletableFuture<TraceListRunsPageAsync> = listRuns(traceId, params, RequestOptions.none())

    /** @see listRuns */
    fun listRuns(
        traceId: String,
        params: TraceListRunsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TraceListRunsPageAsync> =
        listRuns(params.toBuilder().traceId(traceId).build(), requestOptions)

    /** @see listRuns */
    fun listRuns(params: TraceListRunsParams): CompletableFuture<TraceListRunsPageAsync> =
        listRuns(params, RequestOptions.none())

    /** @see listRuns */
    fun listRuns(
        params: TraceListRunsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TraceListRunsPageAsync>

    /**
     * GET with body payload — no resources created. Returns the traces matching the query passed as
     * the request payload.
     *
     * Returns a paginated list of traces (root runs) for a single tracing project. Each item
     * carries the trace's root run plus optional trace-wide aggregates (`total_tokens`,
     * `total_cost`, `first_token_time`) under `trace_aggregates`, so clients never have to merge by
     * `trace_id`.
     *
     * Traces are scanned within a `start_time` window: `min_start_time` defaults to 24 hours before
     * the request, `max_start_time` defaults to the request time. Set either explicitly to widen or
     * narrow the window.
     *
     * Supports filters (`trace_filter`, `tree_filter`), cursor pagination (`cursor`), and field
     * projection (`selects`).
     *
     * Use `trace_filter` to match root-run fields and supported trace-wide aggregates. For example,
     * `total_tokens:>100` uses the token total for the entire trace, not just the root run. Use
     * `tree_filter` to require a matching run anywhere in the trace, including the root. If you
     * supply both, both must match. On deployments that support v2 filter syntax, for example, use
     * `status:error` in `trace_filter` and `run_type:tool` in `tree_filter` to find failed traces
     * that contain a tool run. On deployments that route queries to the legacy backend, v2 filter
     * expressions return HTTP 501. Use
     * [legacy function-style filters](https://docs.langchain.com/langsmith/trace-query-syntax#filter-query-language)
     * instead.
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
    fun query(): CompletableFuture<TraceQueryPageAsync> = query(TraceQueryParams.none())

    /** @see query */
    fun query(
        params: TraceQueryParams = TraceQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TraceQueryPageAsync>

    /** @see query */
    fun query(
        params: TraceQueryParams = TraceQueryParams.none()
    ): CompletableFuture<TraceQueryPageAsync> = query(params, RequestOptions.none())

    /** @see query */
    fun query(requestOptions: RequestOptions): CompletableFuture<TraceQueryPageAsync> =
        query(TraceQueryParams.none(), requestOptions)

    /** A view of [TraceServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TraceServiceAsync.WithRawResponse

        fun streaming(): StreamingServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v2/traces/{trace_id}/runs`, but is otherwise
         * the same as [TraceServiceAsync.listRuns].
         */
        fun listRuns(
            traceId: String,
            params: TraceListRunsParams,
        ): CompletableFuture<HttpResponseFor<TraceListRunsPageAsync>> =
            listRuns(traceId, params, RequestOptions.none())

        /** @see listRuns */
        fun listRuns(
            traceId: String,
            params: TraceListRunsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TraceListRunsPageAsync>> =
            listRuns(params.toBuilder().traceId(traceId).build(), requestOptions)

        /** @see listRuns */
        fun listRuns(
            params: TraceListRunsParams
        ): CompletableFuture<HttpResponseFor<TraceListRunsPageAsync>> =
            listRuns(params, RequestOptions.none())

        /** @see listRuns */
        fun listRuns(
            params: TraceListRunsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TraceListRunsPageAsync>>

        /**
         * Returns a raw HTTP response for `post /api/v2/traces/query`, but is otherwise the same as
         * [TraceServiceAsync.query].
         */
        fun query(): CompletableFuture<HttpResponseFor<TraceQueryPageAsync>> =
            query(TraceQueryParams.none())

        /** @see query */
        fun query(
            params: TraceQueryParams = TraceQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TraceQueryPageAsync>>

        /** @see query */
        fun query(
            params: TraceQueryParams = TraceQueryParams.none()
        ): CompletableFuture<HttpResponseFor<TraceQueryPageAsync>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<TraceQueryPageAsync>> =
            query(TraceQueryParams.none(), requestOptions)
    }
}
