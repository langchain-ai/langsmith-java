// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.sandboxes

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sandboxes.networklogs.NetworkActivity
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogQueryParams
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogQueryResponse
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogRetrieveParams
import java.util.function.Consumer

interface NetworkLogService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NetworkLogService

    /**
     * Beta: these log reads may change in incompatible ways before general availability. Return
     * retained metadata for one network activity. Readable while the sandbox is stopped. Only
     * retained traffic metadata is returned, not request or response bodies, headers, URL paths, or
     * query strings. Capture may be incomplete; an empty result does not prove that no traffic
     * occurred. Access requires the sandbox creator or sandboxes:exec.
     */
    fun retrieve(activityId: String, params: NetworkLogRetrieveParams): NetworkActivity =
        retrieve(activityId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        activityId: String,
        params: NetworkLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NetworkActivity = retrieve(params.toBuilder().activityId(activityId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: NetworkLogRetrieveParams): NetworkActivity =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NetworkLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NetworkActivity

    /**
     * GET with body payload — no resources created. Returns the network activities matching the
     * query passed as the request payload. Beta: these log reads may change in incompatible ways
     * before general availability. Search retained network metadata using bounded structured
     * filters and a snapshot cursor, newest first by start. Even a short or empty page may return
     * next_cursor; continue until next_cursor is null. Every response carries a tail_cursor; a
     * request with since set to it returns the activities that started or changed since, with
     * tail_overflow when more changed than page_size; reload the first page when tail_overflow is
     * true. Readable while the sandbox is stopped. Only retained traffic metadata is returned, not
     * request or response bodies, headers, URL paths, or query strings. Capture may be incomplete;
     * an empty result does not prove that no traffic occurred. Access requires the sandbox creator
     * or sandboxes:exec.
     */
    fun query(sandboxId: String): NetworkLogQueryResponse =
        query(sandboxId, NetworkLogQueryParams.none())

    /** @see query */
    fun query(
        sandboxId: String,
        params: NetworkLogQueryParams = NetworkLogQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NetworkLogQueryResponse =
        query(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see query */
    fun query(
        sandboxId: String,
        params: NetworkLogQueryParams = NetworkLogQueryParams.none(),
    ): NetworkLogQueryResponse = query(sandboxId, params, RequestOptions.none())

    /** @see query */
    fun query(
        params: NetworkLogQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NetworkLogQueryResponse

    /** @see query */
    fun query(params: NetworkLogQueryParams): NetworkLogQueryResponse =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(sandboxId: String, requestOptions: RequestOptions): NetworkLogQueryResponse =
        query(sandboxId, NetworkLogQueryParams.none(), requestOptions)

    /** A view of [NetworkLogService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NetworkLogService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /api/v2/sandboxes/{sandbox_id}/network-logs/{activity_id}`, but is otherwise the same as
         * [NetworkLogService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            activityId: String,
            params: NetworkLogRetrieveParams,
        ): HttpResponseFor<NetworkActivity> = retrieve(activityId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            activityId: String,
            params: NetworkLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NetworkActivity> =
            retrieve(params.toBuilder().activityId(activityId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: NetworkLogRetrieveParams): HttpResponseFor<NetworkActivity> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: NetworkLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NetworkActivity>

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/{sandbox_id}/network-logs/query`,
         * but is otherwise the same as [NetworkLogService.query].
         */
        @MustBeClosed
        fun query(sandboxId: String): HttpResponseFor<NetworkLogQueryResponse> =
            query(sandboxId, NetworkLogQueryParams.none())

        /** @see query */
        @MustBeClosed
        fun query(
            sandboxId: String,
            params: NetworkLogQueryParams = NetworkLogQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NetworkLogQueryResponse> =
            query(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see query */
        @MustBeClosed
        fun query(
            sandboxId: String,
            params: NetworkLogQueryParams = NetworkLogQueryParams.none(),
        ): HttpResponseFor<NetworkLogQueryResponse> =
            query(sandboxId, params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: NetworkLogQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NetworkLogQueryResponse>

        /** @see query */
        @MustBeClosed
        fun query(params: NetworkLogQueryParams): HttpResponseFor<NetworkLogQueryResponse> =
            query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NetworkLogQueryResponse> =
            query(sandboxId, NetworkLogQueryParams.none(), requestOptions)
    }
}
