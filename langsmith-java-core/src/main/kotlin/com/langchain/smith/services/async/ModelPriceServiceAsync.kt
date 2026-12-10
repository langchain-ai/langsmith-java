// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.modelprices.ModelPrice
import com.langchain.smith.models.modelprices.ModelPriceCreateParams
import com.langchain.smith.models.modelprices.ModelPriceDeleteParams
import com.langchain.smith.models.modelprices.ModelPriceListPageAsync
import com.langchain.smith.models.modelprices.ModelPriceListParams
import com.langchain.smith.models.modelprices.ModelPriceRetrieveParams
import com.langchain.smith.models.modelprices.ModelPriceUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ModelPriceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ModelPriceServiceAsync

    /**
     * Price a model for every workspace in the organization.
     *
     * To price one of the organization's saved model configurations instead, set `model_config_id`
     * and leave out `match_pattern`. The caller also needs `organization:manage-model-configs`.
     */
    fun create(params: ModelPriceCreateParams): CompletableFuture<ModelPrice> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ModelPriceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ModelPrice>

    /** Get one model price this organization has set. */
    fun retrieve(id: String): CompletableFuture<ModelPrice> =
        retrieve(id, ModelPriceRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ModelPrice> = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
    ): CompletableFuture<ModelPrice> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ModelPriceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ModelPrice>

    /** @see retrieve */
    fun retrieve(params: ModelPriceRetrieveParams): CompletableFuture<ModelPrice> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<ModelPrice> =
        retrieve(id, ModelPriceRetrieveParams.none(), requestOptions)

    /**
     * Replace every field of a model price this organization has set.
     *
     * The request body is the full entry, not a partial update: omitted optional fields are reset
     * to their defaults. Costs already recorded on existing runs are not recomputed. A model
     * config's price keeps its `model_config_id`, and updating it also needs
     * `organization:manage-model-configs`.
     */
    fun update(id: String, params: ModelPriceUpdateParams): CompletableFuture<ModelPrice> =
        update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        params: ModelPriceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ModelPrice> = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(params: ModelPriceUpdateParams): CompletableFuture<ModelPrice> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ModelPriceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ModelPrice>

    /**
     * List the model prices set for this organization.
     *
     * Returns only the organization's own entries, not the workspace or LangSmith default entries a
     * workspace also prices against; list those from a workspace with `GET /model-price-map`.
     */
    fun list(): CompletableFuture<ModelPriceListPageAsync> = list(ModelPriceListParams.none())

    /** @see list */
    fun list(
        params: ModelPriceListParams = ModelPriceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ModelPriceListPageAsync>

    /** @see list */
    fun list(
        params: ModelPriceListParams = ModelPriceListParams.none()
    ): CompletableFuture<ModelPriceListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ModelPriceListPageAsync> =
        list(ModelPriceListParams.none(), requestOptions)

    /**
     * Delete an organization model price, whether or not it exists.
     *
     * Deleting a model config's price also needs `organization:manage-model-configs`.
     */
    fun delete(id: String): CompletableFuture<Void?> = delete(id, ModelPriceDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: ModelPriceDeleteParams = ModelPriceDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: ModelPriceDeleteParams = ModelPriceDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ModelPriceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: ModelPriceDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(id, ModelPriceDeleteParams.none(), requestOptions)

    /**
     * A view of [ModelPriceServiceAsync] that provides access to raw HTTP responses for each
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
        ): ModelPriceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/orgs/current/model-price-map`, but is
         * otherwise the same as [ModelPriceServiceAsync.create].
         */
        fun create(params: ModelPriceCreateParams): CompletableFuture<HttpResponseFor<ModelPrice>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ModelPriceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ModelPrice>>

        /**
         * Returns a raw HTTP response for `get /api/v1/orgs/current/model-price-map/{id}`, but is
         * otherwise the same as [ModelPriceServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<ModelPrice>> =
            retrieve(id, ModelPriceRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ModelPrice>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<ModelPrice>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ModelPriceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ModelPrice>>

        /** @see retrieve */
        fun retrieve(
            params: ModelPriceRetrieveParams
        ): CompletableFuture<HttpResponseFor<ModelPrice>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ModelPrice>> =
            retrieve(id, ModelPriceRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /api/v1/orgs/current/model-price-map/{id}`, but is
         * otherwise the same as [ModelPriceServiceAsync.update].
         */
        fun update(
            id: String,
            params: ModelPriceUpdateParams,
        ): CompletableFuture<HttpResponseFor<ModelPrice>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            params: ModelPriceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ModelPrice>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(params: ModelPriceUpdateParams): CompletableFuture<HttpResponseFor<ModelPrice>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ModelPriceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ModelPrice>>

        /**
         * Returns a raw HTTP response for `get /api/v1/orgs/current/model-price-map`, but is
         * otherwise the same as [ModelPriceServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ModelPriceListPageAsync>> =
            list(ModelPriceListParams.none())

        /** @see list */
        fun list(
            params: ModelPriceListParams = ModelPriceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ModelPriceListPageAsync>>

        /** @see list */
        fun list(
            params: ModelPriceListParams = ModelPriceListParams.none()
        ): CompletableFuture<HttpResponseFor<ModelPriceListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ModelPriceListPageAsync>> =
            list(ModelPriceListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v1/orgs/current/model-price-map/{id}`, but
         * is otherwise the same as [ModelPriceServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponse> =
            delete(id, ModelPriceDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: ModelPriceDeleteParams = ModelPriceDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: ModelPriceDeleteParams = ModelPriceDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ModelPriceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: ModelPriceDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(id, ModelPriceDeleteParams.none(), requestOptions)
    }
}
