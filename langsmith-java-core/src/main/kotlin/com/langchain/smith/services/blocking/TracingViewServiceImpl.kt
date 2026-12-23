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
import com.langchain.smith.models.tracingviews.TracingView
import com.langchain.smith.models.tracingviews.TracingViewCreateParams
import com.langchain.smith.models.tracingviews.TracingViewDeleteParams
import com.langchain.smith.models.tracingviews.TracingViewListPage
import com.langchain.smith.models.tracingviews.TracingViewListPageResponse
import com.langchain.smith.models.tracingviews.TracingViewListParams
import com.langchain.smith.models.tracingviews.TracingViewRetrieveParams
import com.langchain.smith.models.tracingviews.TracingViewUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class TracingViewServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    TracingViewService {

    private val withRawResponse: TracingViewService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): TracingViewService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TracingViewService =
        TracingViewServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: TracingViewCreateParams,
        requestOptions: RequestOptions,
    ): TracingView =
        // post /api/v1/platform/tracing-views
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: TracingViewRetrieveParams,
        requestOptions: RequestOptions,
    ): TracingView =
        // get /api/v1/platform/tracing-views/{view_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: TracingViewUpdateParams,
        requestOptions: RequestOptions,
    ): TracingView =
        // patch /api/v1/platform/tracing-views/{view_id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: TracingViewListParams,
        requestOptions: RequestOptions,
    ): TracingViewListPage =
        // get /api/v1/platform/tracing-views
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: TracingViewDeleteParams, requestOptions: RequestOptions) {
        // delete /api/v1/platform/tracing-views/{view_id}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TracingViewService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TracingViewService.WithRawResponse =
            TracingViewServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<TracingView> =
            jsonHandler<TracingView>(clientOptions.jsonMapper)

        override fun create(
            params: TracingViewCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TracingView> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "platform", "tracing-views")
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

        private val retrieveHandler: Handler<TracingView> =
            jsonHandler<TracingView>(clientOptions.jsonMapper)

        override fun retrieve(
            params: TracingViewRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TracingView> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("viewId", params.viewId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "platform", "tracing-views", params._pathParam(0))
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

        private val updateHandler: Handler<TracingView> =
            jsonHandler<TracingView>(clientOptions.jsonMapper)

        override fun update(
            params: TracingViewUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TracingView> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("viewId", params.viewId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "platform", "tracing-views", params._pathParam(0))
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

        private val listHandler: Handler<TracingViewListPageResponse> =
            jsonHandler<TracingViewListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: TracingViewListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TracingViewListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "platform", "tracing-views")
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
                        TracingViewListPage.builder()
                            .service(TracingViewServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: TracingViewDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("viewId", params.viewId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "platform", "tracing-views", params._pathParam(0))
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
