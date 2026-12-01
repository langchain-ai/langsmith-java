// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.checkRequired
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
import com.langchain.smith.models.dataplanes.DataPlane
import com.langchain.smith.models.dataplanes.DataPlaneCreateParams
import com.langchain.smith.models.dataplanes.DataPlaneDeleteParams
import com.langchain.smith.models.dataplanes.DataPlaneListParams
import com.langchain.smith.models.dataplanes.DataPlaneListResponse
import com.langchain.smith.models.dataplanes.DataPlaneRetrieveParams
import com.langchain.smith.models.dataplanes.DataPlaneUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class DataPlaneServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    DataPlaneService {

    private val withRawResponse: DataPlaneService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): DataPlaneService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DataPlaneService =
        DataPlaneServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(params: DataPlaneCreateParams, requestOptions: RequestOptions): DataPlane =
        // post /orgs/current/data-planes
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: DataPlaneRetrieveParams,
        requestOptions: RequestOptions,
    ): DataPlane =
        // get /orgs/current/data-planes/{id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(params: DataPlaneUpdateParams, requestOptions: RequestOptions): DataPlane =
        // patch /orgs/current/data-planes/{id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: DataPlaneListParams,
        requestOptions: RequestOptions,
    ): DataPlaneListResponse =
        // get /orgs/current/data-planes
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: DataPlaneDeleteParams, requestOptions: RequestOptions): DataPlane =
        // delete /orgs/current/data-planes/{id}
        withRawResponse().delete(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DataPlaneService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DataPlaneService.WithRawResponse =
            DataPlaneServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<DataPlane> =
            jsonHandler<DataPlane>(clientOptions.jsonMapper)

        override fun create(
            params: DataPlaneCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DataPlane> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("orgs", "current", "data-planes")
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

        private val retrieveHandler: Handler<DataPlane> =
            jsonHandler<DataPlane>(clientOptions.jsonMapper)

        override fun retrieve(
            params: DataPlaneRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DataPlane> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("orgs", "current", "data-planes", params._pathParam(0))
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

        private val updateHandler: Handler<DataPlane> =
            jsonHandler<DataPlane>(clientOptions.jsonMapper)

        override fun update(
            params: DataPlaneUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DataPlane> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("orgs", "current", "data-planes", params._pathParam(0))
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

        private val listHandler: Handler<DataPlaneListResponse> =
            jsonHandler<DataPlaneListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: DataPlaneListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DataPlaneListResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("orgs", "current", "data-planes")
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
            }
        }

        private val deleteHandler: Handler<DataPlane> =
            jsonHandler<DataPlane>(clientOptions.jsonMapper)

        override fun delete(
            params: DataPlaneDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DataPlane> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("orgs", "current", "data-planes", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { deleteHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
