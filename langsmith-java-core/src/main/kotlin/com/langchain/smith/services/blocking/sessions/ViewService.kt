// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.sessions

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sessions.views.ViewListPage
import com.langchain.smith.models.sessions.views.ViewListParams
import java.util.function.Consumer

interface ViewService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ViewService

    /**
     * Lists a project's saved views, newest first, a page at a time. Pass next_cursor from a
     * response as cursor to get the next page; it is null on the last page. Returns 404 if the
     * project is not in the workspace. Requires projects:read on the project.
     */
    fun list(sessionId: String): ViewListPage = list(sessionId, ViewListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: ViewListParams = ViewListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ViewListPage = list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(sessionId: String, params: ViewListParams = ViewListParams.none()): ViewListPage =
        list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ViewListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ViewListPage

    /** @see list */
    fun list(params: ViewListParams): ViewListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(sessionId: String, requestOptions: RequestOptions): ViewListPage =
        list(sessionId, ViewListParams.none(), requestOptions)

    /** A view of [ViewService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ViewService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v2/sessions/{session_id}/views`, but is
         * otherwise the same as [ViewService.list].
         */
        @MustBeClosed
        fun list(sessionId: String): HttpResponseFor<ViewListPage> =
            list(sessionId, ViewListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: ViewListParams = ViewListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ViewListPage> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: ViewListParams = ViewListParams.none(),
        ): HttpResponseFor<ViewListPage> = list(sessionId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ViewListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ViewListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: ViewListParams): HttpResponseFor<ViewListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(sessionId: String, requestOptions: RequestOptions): HttpResponseFor<ViewListPage> =
            list(sessionId, ViewListParams.none(), requestOptions)
    }
}
