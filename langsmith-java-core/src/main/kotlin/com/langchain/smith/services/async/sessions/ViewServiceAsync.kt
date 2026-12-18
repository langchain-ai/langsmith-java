// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sessions

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sessions.views.ViewListPageAsync
import com.langchain.smith.models.sessions.views.ViewListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ViewServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ViewServiceAsync

    /**
     * Lists a project's saved views, newest first, a page at a time. Pass next_cursor from a
     * response as cursor to get the next page; it is null on the last page. Returns 404 if the
     * project is not in the workspace. Requires projects:read on the project.
     */
    fun list(sessionId: String): CompletableFuture<ViewListPageAsync> =
        list(sessionId, ViewListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: ViewListParams = ViewListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ViewListPageAsync> =
        list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(
        sessionId: String,
        params: ViewListParams = ViewListParams.none(),
    ): CompletableFuture<ViewListPageAsync> = list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ViewListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ViewListPageAsync>

    /** @see list */
    fun list(params: ViewListParams): CompletableFuture<ViewListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ViewListPageAsync> = list(sessionId, ViewListParams.none(), requestOptions)

    /** A view of [ViewServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ViewServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v2/sessions/{session_id}/views`, but is
         * otherwise the same as [ViewServiceAsync.list].
         */
        fun list(sessionId: String): CompletableFuture<HttpResponseFor<ViewListPageAsync>> =
            list(sessionId, ViewListParams.none())

        /** @see list */
        fun list(
            sessionId: String,
            params: ViewListParams = ViewListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ViewListPageAsync>> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        fun list(
            sessionId: String,
            params: ViewListParams = ViewListParams.none(),
        ): CompletableFuture<HttpResponseFor<ViewListPageAsync>> =
            list(sessionId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: ViewListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ViewListPageAsync>>

        /** @see list */
        fun list(params: ViewListParams): CompletableFuture<HttpResponseFor<ViewListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ViewListPageAsync>> =
            list(sessionId, ViewListParams.none(), requestOptions)
    }
}
