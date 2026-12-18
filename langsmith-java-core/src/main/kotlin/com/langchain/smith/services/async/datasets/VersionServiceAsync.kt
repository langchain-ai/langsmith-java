// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.datasets

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.datasets.versions.VersionListPageAsync
import com.langchain.smith.models.datasets.versions.VersionListParams
import com.langchain.smith.models.datasets.versions.VersionListV2PageAsync
import com.langchain.smith.models.datasets.versions.VersionListV2Params
import com.langchain.smith.models.datasets.versions.VersionRetrieveDiffParams
import com.langchain.smith.models.datasets.versions.VersionRetrieveDiffResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface VersionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): VersionServiceAsync

    /** Get dataset versions. */
    fun list(datasetId: String): CompletableFuture<VersionListPageAsync> =
        list(datasetId, VersionListParams.none())

    /** @see list */
    fun list(
        datasetId: String,
        params: VersionListParams = VersionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VersionListPageAsync> =
        list(params.toBuilder().datasetId(datasetId).build(), requestOptions)

    /** @see list */
    fun list(
        datasetId: String,
        params: VersionListParams = VersionListParams.none(),
    ): CompletableFuture<VersionListPageAsync> = list(datasetId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: VersionListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VersionListPageAsync>

    /** @see list */
    fun list(params: VersionListParams): CompletableFuture<VersionListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        datasetId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<VersionListPageAsync> =
        list(datasetId, VersionListParams.none(), requestOptions)

    /**
     * Returns one page of the versions of a dataset, newest first. A version is the state of the
     * dataset after a change to its examples; its as_of is the time of that change, and its tags
     * are the tags pointing at it. Pass the next_cursor of a response as cursor, with the same
     * search and example_id, to get the next page. next_cursor is null on the last page. Requires
     * permission to read the dataset.
     */
    fun listV2(datasetId: String): CompletableFuture<VersionListV2PageAsync> =
        listV2(datasetId, VersionListV2Params.none())

    /** @see listV2 */
    fun listV2(
        datasetId: String,
        params: VersionListV2Params = VersionListV2Params.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VersionListV2PageAsync> =
        listV2(params.toBuilder().datasetId(datasetId).build(), requestOptions)

    /** @see listV2 */
    fun listV2(
        datasetId: String,
        params: VersionListV2Params = VersionListV2Params.none(),
    ): CompletableFuture<VersionListV2PageAsync> = listV2(datasetId, params, RequestOptions.none())

    /** @see listV2 */
    fun listV2(
        params: VersionListV2Params,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VersionListV2PageAsync>

    /** @see listV2 */
    fun listV2(params: VersionListV2Params): CompletableFuture<VersionListV2PageAsync> =
        listV2(params, RequestOptions.none())

    /** @see listV2 */
    fun listV2(
        datasetId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<VersionListV2PageAsync> =
        listV2(datasetId, VersionListV2Params.none(), requestOptions)

    /** Get diff between two dataset versions. */
    fun retrieveDiff(
        datasetId: String,
        params: VersionRetrieveDiffParams,
    ): CompletableFuture<VersionRetrieveDiffResponse> =
        retrieveDiff(datasetId, params, RequestOptions.none())

    /** @see retrieveDiff */
    fun retrieveDiff(
        datasetId: String,
        params: VersionRetrieveDiffParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VersionRetrieveDiffResponse> =
        retrieveDiff(params.toBuilder().datasetId(datasetId).build(), requestOptions)

    /** @see retrieveDiff */
    fun retrieveDiff(
        params: VersionRetrieveDiffParams
    ): CompletableFuture<VersionRetrieveDiffResponse> = retrieveDiff(params, RequestOptions.none())

    /** @see retrieveDiff */
    fun retrieveDiff(
        params: VersionRetrieveDiffParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<VersionRetrieveDiffResponse>

    /**
     * A view of [VersionServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): VersionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v1/datasets/{dataset_id}/versions`, but is
         * otherwise the same as [VersionServiceAsync.list].
         */
        fun list(datasetId: String): CompletableFuture<HttpResponseFor<VersionListPageAsync>> =
            list(datasetId, VersionListParams.none())

        /** @see list */
        fun list(
            datasetId: String,
            params: VersionListParams = VersionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VersionListPageAsync>> =
            list(params.toBuilder().datasetId(datasetId).build(), requestOptions)

        /** @see list */
        fun list(
            datasetId: String,
            params: VersionListParams = VersionListParams.none(),
        ): CompletableFuture<HttpResponseFor<VersionListPageAsync>> =
            list(datasetId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: VersionListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VersionListPageAsync>>

        /** @see list */
        fun list(
            params: VersionListParams
        ): CompletableFuture<HttpResponseFor<VersionListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            datasetId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<VersionListPageAsync>> =
            list(datasetId, VersionListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/datasets/{dataset_id}/versions`, but is
         * otherwise the same as [VersionServiceAsync.listV2].
         */
        fun listV2(datasetId: String): CompletableFuture<HttpResponseFor<VersionListV2PageAsync>> =
            listV2(datasetId, VersionListV2Params.none())

        /** @see listV2 */
        fun listV2(
            datasetId: String,
            params: VersionListV2Params = VersionListV2Params.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VersionListV2PageAsync>> =
            listV2(params.toBuilder().datasetId(datasetId).build(), requestOptions)

        /** @see listV2 */
        fun listV2(
            datasetId: String,
            params: VersionListV2Params = VersionListV2Params.none(),
        ): CompletableFuture<HttpResponseFor<VersionListV2PageAsync>> =
            listV2(datasetId, params, RequestOptions.none())

        /** @see listV2 */
        fun listV2(
            params: VersionListV2Params,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VersionListV2PageAsync>>

        /** @see listV2 */
        fun listV2(
            params: VersionListV2Params
        ): CompletableFuture<HttpResponseFor<VersionListV2PageAsync>> =
            listV2(params, RequestOptions.none())

        /** @see listV2 */
        fun listV2(
            datasetId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<VersionListV2PageAsync>> =
            listV2(datasetId, VersionListV2Params.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/datasets/{dataset_id}/versions/diff`, but is
         * otherwise the same as [VersionServiceAsync.retrieveDiff].
         */
        fun retrieveDiff(
            datasetId: String,
            params: VersionRetrieveDiffParams,
        ): CompletableFuture<HttpResponseFor<VersionRetrieveDiffResponse>> =
            retrieveDiff(datasetId, params, RequestOptions.none())

        /** @see retrieveDiff */
        fun retrieveDiff(
            datasetId: String,
            params: VersionRetrieveDiffParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VersionRetrieveDiffResponse>> =
            retrieveDiff(params.toBuilder().datasetId(datasetId).build(), requestOptions)

        /** @see retrieveDiff */
        fun retrieveDiff(
            params: VersionRetrieveDiffParams
        ): CompletableFuture<HttpResponseFor<VersionRetrieveDiffResponse>> =
            retrieveDiff(params, RequestOptions.none())

        /** @see retrieveDiff */
        fun retrieveDiff(
            params: VersionRetrieveDiffParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<VersionRetrieveDiffResponse>>
    }
}
