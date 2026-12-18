// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.runs

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.runs.users.UserQueryParams
import com.langchain.smith.models.runs.users.UserQueryResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface UserServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync

    /**
     * GET with body payload — no resources created. Returns users ordered by their most recent
     * matching finished root run, with cursor pagination. Costs and token usage aggregate the
     * window's runs that carry the user's metadata.user_id. The activity window defaults to seven
     * days and must not exceed 31 days. Continuation keeps a fixed activity window but does not
     * provide a snapshot; concurrent activity changes can cause skipped or repeated users. Users
     * whose statistics are not yet available have stats_status=pending and null trace_count and
     * error_count. Query again with the same project_id, filters, min_start_time and max_start_time
     * (set max_start_time explicitly, because it otherwise defaults to the current time) to
     * retrieve statistics; stats_status=ready means statistics were returned, but they may still
     * lag recent activity. Other unavailable metrics are omitted. Backend query failures still
     * return an error.
     */
    fun query(params: UserQueryParams): CompletableFuture<UserQueryResponse> =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: UserQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserQueryResponse>

    /** A view of [UserServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/runs/users/query`, but is otherwise the
         * same as [UserServiceAsync.query].
         */
        fun query(params: UserQueryParams): CompletableFuture<HttpResponseFor<UserQueryResponse>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            params: UserQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserQueryResponse>>
    }
}
