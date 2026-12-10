// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.modelprices.ModelPrice
import com.langchain.smith.models.modelprices.ModelPriceCreateParams
import com.langchain.smith.models.modelprices.ModelPriceDeleteParams
import com.langchain.smith.models.modelprices.ModelPriceListPage
import com.langchain.smith.models.modelprices.ModelPriceListParams
import com.langchain.smith.models.modelprices.ModelPriceRetrieveParams
import com.langchain.smith.models.modelprices.ModelPriceUpdateParams
import java.util.function.Consumer

interface ModelPriceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ModelPriceService

    /**
     * Price a model for every workspace in the organization.
     *
     * To price one of the organization's saved model configurations instead, set `model_config_id`
     * and leave out `match_pattern`. The caller also needs `organization:manage-model-configs`.
     */
    fun create(params: ModelPriceCreateParams): ModelPrice = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ModelPriceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ModelPrice

    /** Get one model price this organization has set. */
    fun retrieve(id: String): ModelPrice = retrieve(id, ModelPriceRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ModelPrice = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
    ): ModelPrice = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ModelPriceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ModelPrice

    /** @see retrieve */
    fun retrieve(params: ModelPriceRetrieveParams): ModelPrice =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): ModelPrice =
        retrieve(id, ModelPriceRetrieveParams.none(), requestOptions)

    /**
     * Replace every field of a model price this organization has set.
     *
     * The request body is the full entry, not a partial update: omitted optional fields are reset
     * to their defaults. Costs already recorded on existing runs are not recomputed. A model
     * config's price keeps its `model_config_id`, and updating it also needs
     * `organization:manage-model-configs`.
     */
    fun update(id: String, params: ModelPriceUpdateParams): ModelPrice =
        update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        params: ModelPriceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ModelPrice = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(params: ModelPriceUpdateParams): ModelPrice = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ModelPriceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ModelPrice

    /**
     * List the model prices set for this organization.
     *
     * Returns only the organization's own entries, not the workspace or LangSmith default entries a
     * workspace also prices against; list those from a workspace with `GET /model-price-map`.
     */
    fun list(): ModelPriceListPage = list(ModelPriceListParams.none())

    /** @see list */
    fun list(
        params: ModelPriceListParams = ModelPriceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ModelPriceListPage

    /** @see list */
    fun list(params: ModelPriceListParams = ModelPriceListParams.none()): ModelPriceListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ModelPriceListPage =
        list(ModelPriceListParams.none(), requestOptions)

    /**
     * Delete an organization model price, whether or not it exists.
     *
     * Deleting a model config's price also needs `organization:manage-model-configs`.
     */
    fun delete(id: String) = delete(id, ModelPriceDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: ModelPriceDeleteParams = ModelPriceDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(id: String, params: ModelPriceDeleteParams = ModelPriceDeleteParams.none()) =
        delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ModelPriceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(params: ModelPriceDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions) =
        delete(id, ModelPriceDeleteParams.none(), requestOptions)

    /** A view of [ModelPriceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ModelPriceService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/orgs/current/model-price-map`, but is
         * otherwise the same as [ModelPriceService.create].
         */
        @MustBeClosed
        fun create(params: ModelPriceCreateParams): HttpResponseFor<ModelPrice> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ModelPriceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ModelPrice>

        /**
         * Returns a raw HTTP response for `get /api/v1/orgs/current/model-price-map/{id}`, but is
         * otherwise the same as [ModelPriceService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<ModelPrice> =
            retrieve(id, ModelPriceRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ModelPrice> = retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: ModelPriceRetrieveParams = ModelPriceRetrieveParams.none(),
        ): HttpResponseFor<ModelPrice> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ModelPriceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ModelPrice>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ModelPriceRetrieveParams): HttpResponseFor<ModelPrice> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<ModelPrice> =
            retrieve(id, ModelPriceRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /api/v1/orgs/current/model-price-map/{id}`, but is
         * otherwise the same as [ModelPriceService.update].
         */
        @MustBeClosed
        fun update(id: String, params: ModelPriceUpdateParams): HttpResponseFor<ModelPrice> =
            update(id, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: ModelPriceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ModelPrice> = update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: ModelPriceUpdateParams): HttpResponseFor<ModelPrice> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: ModelPriceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ModelPrice>

        /**
         * Returns a raw HTTP response for `get /api/v1/orgs/current/model-price-map`, but is
         * otherwise the same as [ModelPriceService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<ModelPriceListPage> = list(ModelPriceListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ModelPriceListParams = ModelPriceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ModelPriceListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ModelPriceListParams = ModelPriceListParams.none()
        ): HttpResponseFor<ModelPriceListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ModelPriceListPage> =
            list(ModelPriceListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v1/orgs/current/model-price-map/{id}`, but
         * is otherwise the same as [ModelPriceService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponse = delete(id, ModelPriceDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: ModelPriceDeleteParams = ModelPriceDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: ModelPriceDeleteParams = ModelPriceDeleteParams.none(),
        ): HttpResponse = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: ModelPriceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: ModelPriceDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(id: String, requestOptions: RequestOptions): HttpResponse =
            delete(id, ModelPriceDeleteParams.none(), requestOptions)
    }
}
