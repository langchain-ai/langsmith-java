// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.handlers.emptyHandler
import com.langchain.smith.core.handlers.errorBodyHandler
import com.langchain.smith.core.handlers.errorHandler
import com.langchain.smith.core.handlers.jsonHandler
import com.langchain.smith.core.http.HttpMethod
import com.langchain.smith.core.http.HttpRequest
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponse.Handler
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.core.http.json
import com.langchain.smith.core.http.parseable
import com.langchain.smith.core.prepare
import com.langchain.smith.models.modelprices.ModelPrice
import com.langchain.smith.models.modelprices.ModelPriceCreateParams
import com.langchain.smith.models.modelprices.ModelPriceDeleteParams
import com.langchain.smith.models.modelprices.ModelPriceListPage
import com.langchain.smith.models.modelprices.ModelPriceListPageResponse
import com.langchain.smith.models.modelprices.ModelPriceListParams
import com.langchain.smith.models.modelprices.ModelPriceRetrieveParams
import com.langchain.smith.models.modelprices.ModelPriceUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ModelPriceServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ModelPriceService {

    private val withRawResponse: ModelPriceService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ModelPriceService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ModelPriceService =
        ModelPriceServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ModelPriceCreateParams,
        requestOptions: RequestOptions,
    ): ModelPrice =
        // post /api/v1/orgs/current/model-price-map
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: ModelPriceRetrieveParams,
        requestOptions: RequestOptions,
    ): ModelPrice =
        // get /api/v1/orgs/current/model-price-map/{id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: ModelPriceUpdateParams,
        requestOptions: RequestOptions,
    ): ModelPrice =
        // put /api/v1/orgs/current/model-price-map/{id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: ModelPriceListParams,
        requestOptions: RequestOptions,
    ): ModelPriceListPage =
        // get /api/v1/orgs/current/model-price-map
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: ModelPriceDeleteParams, requestOptions: RequestOptions) {
        // delete /api/v1/orgs/current/model-price-map/{id}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ModelPriceService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ModelPriceService.WithRawResponse =
            ModelPriceServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ModelPrice> =
            jsonHandler<ModelPrice>(clientOptions.jsonMapper)

        override fun create(
            params: ModelPriceCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ModelPrice> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "orgs", "current", "model-price-map")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<ModelPrice> =
            jsonHandler<ModelPrice>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ModelPriceRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ModelPrice> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "orgs",
                        "current",
                        "model-price-map",
                        params._pathParam(0),
                    )
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateHandler: Handler<ModelPrice> =
            jsonHandler<ModelPrice>(clientOptions.jsonMapper)

        override fun update(
            params: ModelPriceUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ModelPrice> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "orgs",
                        "current",
                        "model-price-map",
                        params._pathParam(0),
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<ModelPriceListPageResponse> =
            jsonHandler<ModelPriceListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ModelPriceListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ModelPriceListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "orgs", "current", "model-price-map")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        ModelPriceListPage.builder()
                            .service(ModelPriceServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: ModelPriceDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "orgs",
                        "current",
                        "model-price-map",
                        params._pathParam(0),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }
    }
}
