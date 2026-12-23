// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.tracingviews.TracingView
import com.langchain.smith.models.tracingviews.TracingViewCreateParams
import com.langchain.smith.models.tracingviews.TracingViewDeleteParams
import com.langchain.smith.models.tracingviews.TracingViewListPageAsync
import com.langchain.smith.models.tracingviews.TracingViewListParams
import com.langchain.smith.models.tracingviews.TracingViewRetrieveParams
import com.langchain.smith.models.tracingviews.TracingViewUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface TracingViewServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TracingViewServiceAsync

    /**
     * Creates a tracing custom view in the workspace or in the agent selected by agent_id. The
     * request contains the editable component and the JavaScript compiled for the selected runtime.
     */
    fun create(params: TracingViewCreateParams): CompletableFuture<TracingView> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TracingViewCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TracingView>

    /** Gets a saved workspace or agent view by ID. */
    fun retrieve(viewId: String): CompletableFuture<TracingView> =
        retrieve(viewId, TracingViewRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        viewId: String,
        params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TracingView> =
        retrieve(params.toBuilder().viewId(viewId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        viewId: String,
        params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
    ): CompletableFuture<TracingView> = retrieve(viewId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TracingViewRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TracingView>

    /** @see retrieve */
    fun retrieve(params: TracingViewRetrieveParams): CompletableFuture<TracingView> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(viewId: String, requestOptions: RequestOptions): CompletableFuture<TracingView> =
        retrieve(viewId, TracingViewRetrieveParams.none(), requestOptions)

    /**
     * Updates a tracing custom view in the workspace or agent that owns it. Omitted fields keep
     * their current values. When editing the component, send the new source and its compiled
     * JavaScript together.
     */
    fun update(viewId: String): CompletableFuture<TracingView> =
        update(viewId, TracingViewUpdateParams.none())

    /** @see update */
    fun update(
        viewId: String,
        params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TracingView> =
        update(params.toBuilder().viewId(viewId).build(), requestOptions)

    /** @see update */
    fun update(
        viewId: String,
        params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
    ): CompletableFuture<TracingView> = update(viewId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TracingViewUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TracingView>

    /** @see update */
    fun update(params: TracingViewUpdateParams): CompletableFuture<TracingView> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(viewId: String, requestOptions: RequestOptions): CompletableFuture<TracingView> =
        update(viewId, TracingViewUpdateParams.none(), requestOptions)

    /**
     * Lists workspace tracing views. With agent_id, includes views owned by that agent and
     * workspace views the caller can read.
     */
    fun list(): CompletableFuture<TracingViewListPageAsync> = list(TracingViewListParams.none())

    /** @see list */
    fun list(
        params: TracingViewListParams = TracingViewListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TracingViewListPageAsync>

    /** @see list */
    fun list(
        params: TracingViewListParams = TracingViewListParams.none()
    ): CompletableFuture<TracingViewListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<TracingViewListPageAsync> =
        list(TracingViewListParams.none(), requestOptions)

    /** Deletes a tracing custom view from the workspace or agent that owns it. */
    fun delete(viewId: String): CompletableFuture<Void?> =
        delete(viewId, TracingViewDeleteParams.none())

    /** @see delete */
    fun delete(
        viewId: String,
        params: TracingViewDeleteParams = TracingViewDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().viewId(viewId).build(), requestOptions)

    /** @see delete */
    fun delete(
        viewId: String,
        params: TracingViewDeleteParams = TracingViewDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(viewId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: TracingViewDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: TracingViewDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(viewId: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(viewId, TracingViewDeleteParams.none(), requestOptions)

    /**
     * A view of [TracingViewServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TracingViewServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/platform/tracing-views`, but is otherwise
         * the same as [TracingViewServiceAsync.create].
         */
        fun create(
            params: TracingViewCreateParams
        ): CompletableFuture<HttpResponseFor<TracingView>> = create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: TracingViewCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TracingView>>

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/tracing-views/{view_id}`, but is
         * otherwise the same as [TracingViewServiceAsync.retrieve].
         */
        fun retrieve(viewId: String): CompletableFuture<HttpResponseFor<TracingView>> =
            retrieve(viewId, TracingViewRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            viewId: String,
            params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TracingView>> =
            retrieve(params.toBuilder().viewId(viewId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            viewId: String,
            params: TracingViewRetrieveParams = TracingViewRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<TracingView>> =
            retrieve(viewId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: TracingViewRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TracingView>>

        /** @see retrieve */
        fun retrieve(
            params: TracingViewRetrieveParams
        ): CompletableFuture<HttpResponseFor<TracingView>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            viewId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TracingView>> =
            retrieve(viewId, TracingViewRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/v1/platform/tracing-views/{view_id}`, but is
         * otherwise the same as [TracingViewServiceAsync.update].
         */
        fun update(viewId: String): CompletableFuture<HttpResponseFor<TracingView>> =
            update(viewId, TracingViewUpdateParams.none())

        /** @see update */
        fun update(
            viewId: String,
            params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TracingView>> =
            update(params.toBuilder().viewId(viewId).build(), requestOptions)

        /** @see update */
        fun update(
            viewId: String,
            params: TracingViewUpdateParams = TracingViewUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<TracingView>> =
            update(viewId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: TracingViewUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TracingView>>

        /** @see update */
        fun update(
            params: TracingViewUpdateParams
        ): CompletableFuture<HttpResponseFor<TracingView>> = update(params, RequestOptions.none())

        /** @see update */
        fun update(
            viewId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TracingView>> =
            update(viewId, TracingViewUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/tracing-views`, but is otherwise
         * the same as [TracingViewServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<TracingViewListPageAsync>> =
            list(TracingViewListParams.none())

        /** @see list */
        fun list(
            params: TracingViewListParams = TracingViewListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TracingViewListPageAsync>>

        /** @see list */
        fun list(
            params: TracingViewListParams = TracingViewListParams.none()
        ): CompletableFuture<HttpResponseFor<TracingViewListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<TracingViewListPageAsync>> =
            list(TracingViewListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v1/platform/tracing-views/{view_id}`, but is
         * otherwise the same as [TracingViewServiceAsync.delete].
         */
        fun delete(viewId: String): CompletableFuture<HttpResponse> =
            delete(viewId, TracingViewDeleteParams.none())

        /** @see delete */
        fun delete(
            viewId: String,
            params: TracingViewDeleteParams = TracingViewDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().viewId(viewId).build(), requestOptions)

        /** @see delete */
        fun delete(
            viewId: String,
            params: TracingViewDeleteParams = TracingViewDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(viewId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: TracingViewDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: TracingViewDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            viewId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            delete(viewId, TracingViewDeleteParams.none(), requestOptions)
    }
}
