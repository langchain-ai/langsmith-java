// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.tracingviews.TracingView
import com.langchain.smith.models.tracingviews.TracingViewCreateParams
import com.langchain.smith.models.tracingviews.TracingViewDeleteParams
import com.langchain.smith.models.tracingviews.TracingViewListPage
import com.langchain.smith.models.tracingviews.TracingViewListParams
import com.langchain.smith.models.tracingviews.TracingViewRetrieveParams
import com.langchain.smith.models.tracingviews.TracingViewUpdateParams
import java.util.function.Consumer

interface TracingViewService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TracingViewService

    /**
     * Creates a tracing custom view in the workspace or in the agent selected by agent_id. The
     * request contains the editable component and the JavaScript compiled for the selected runtime.
     */
    fun create(params: TracingViewCreateParams): TracingView = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TracingViewCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TracingView

    /** Gets a saved workspace or agent view by ID. */
    fun retrieve(viewId: String): TracingView = retrieve(viewId, TracingViewRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        viewId: String,
        params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TracingView = retrieve(params.toBuilder().viewId(viewId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        viewId: String,
        params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
    ): TracingView = retrieve(viewId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TracingViewRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TracingView

    /** @see retrieve */
    fun retrieve(params: TracingViewRetrieveParams): TracingView =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(viewId: String, requestOptions: RequestOptions): TracingView =
        retrieve(viewId, TracingViewRetrieveParams.none(), requestOptions)

    /**
     * Updates a tracing custom view in the workspace or agent that owns it. Omitted fields keep
     * their current values. When editing the component, send the new source and its compiled
     * JavaScript together.
     */
    fun update(viewId: String): TracingView = update(viewId, TracingViewUpdateParams.none())

    /** @see update */
    fun update(
        viewId: String,
        params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TracingView = update(params.toBuilder().viewId(viewId).build(), requestOptions)

    /** @see update */
    fun update(
        viewId: String,
        params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
    ): TracingView = update(viewId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TracingViewUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TracingView

    /** @see update */
    fun update(params: TracingViewUpdateParams): TracingView = update(params, RequestOptions.none())

    /** @see update */
    fun update(viewId: String, requestOptions: RequestOptions): TracingView =
        update(viewId, TracingViewUpdateParams.none(), requestOptions)

    /**
     * Lists workspace tracing views. With agent_id, includes views owned by that agent and
     * workspace views the caller can read.
     */
    fun list(): TracingViewListPage = list(TracingViewListParams.none())

    /** @see list */
    fun list(
        params: TracingViewListParams = TracingViewListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TracingViewListPage

    /** @see list */
    fun list(params: TracingViewListParams = TracingViewListParams.none()): TracingViewListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): TracingViewListPage =
        list(TracingViewListParams.none(), requestOptions)

    /** Deletes a tracing custom view from the workspace or agent that owns it. */
    fun delete(viewId: String) = delete(viewId, TracingViewDeleteParams.none())

    /** @see delete */
    fun delete(
        viewId: String,
        params: TracingViewDeleteParams = TracingViewDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().viewId(viewId).build(), requestOptions)

    /** @see delete */
    fun delete(viewId: String, params: TracingViewDeleteParams = TracingViewDeleteParams.none()) =
        delete(viewId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: TracingViewDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(params: TracingViewDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(viewId: String, requestOptions: RequestOptions) =
        delete(viewId, TracingViewDeleteParams.none(), requestOptions)

    /**
     * A view of [TracingViewService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TracingViewService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/platform/tracing-views`, but is otherwise
         * the same as [TracingViewService.create].
         */
        @MustBeClosed
        fun create(params: TracingViewCreateParams): HttpResponseFor<TracingView> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: TracingViewCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TracingView>

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/tracing-views/{view_id}`, but is
         * otherwise the same as [TracingViewService.retrieve].
         */
        @MustBeClosed
        fun retrieve(viewId: String): HttpResponseFor<TracingView> =
            retrieve(viewId, TracingViewRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            viewId: String,
            params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TracingView> =
            retrieve(params.toBuilder().viewId(viewId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            viewId: String,
            params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
        ): HttpResponseFor<TracingView> = retrieve(viewId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: TracingViewRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TracingView>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: TracingViewRetrieveParams): HttpResponseFor<TracingView> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(viewId: String, requestOptions: RequestOptions): HttpResponseFor<TracingView> =
            retrieve(viewId, TracingViewRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/v1/platform/tracing-views/{view_id}`, but is
         * otherwise the same as [TracingViewService.update].
         */
        @MustBeClosed
        fun update(viewId: String): HttpResponseFor<TracingView> =
            update(viewId, TracingViewUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            viewId: String,
            params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TracingView> =
            update(params.toBuilder().viewId(viewId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            viewId: String,
            params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
        ): HttpResponseFor<TracingView> = update(viewId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: TracingViewUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TracingView>

        /** @see update */
        @MustBeClosed
        fun update(params: TracingViewUpdateParams): HttpResponseFor<TracingView> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(viewId: String, requestOptions: RequestOptions): HttpResponseFor<TracingView> =
            update(viewId, TracingViewUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/tracing-views`, but is otherwise
         * the same as [TracingViewService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<TracingViewListPage> = list(TracingViewListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: TracingViewListParams = TracingViewListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TracingViewListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: TracingViewListParams = TracingViewListParams.none()
        ): HttpResponseFor<TracingViewListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<TracingViewListPage> =
            list(TracingViewListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v1/platform/tracing-views/{view_id}`, but is
         * otherwise the same as [TracingViewService.delete].
         */
        @MustBeClosed
        fun delete(viewId: String): HttpResponse = delete(viewId, TracingViewDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            viewId: String,
            params: TracingViewDeleteParams = TracingViewDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().viewId(viewId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            viewId: String,
            params: TracingViewDeleteParams = TracingViewDeleteParams.none(),
        ): HttpResponse = delete(viewId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: TracingViewDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: TracingViewDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(viewId: String, requestOptions: RequestOptions): HttpResponse =
            delete(viewId, TracingViewDeleteParams.none(), requestOptions)
    }
}
