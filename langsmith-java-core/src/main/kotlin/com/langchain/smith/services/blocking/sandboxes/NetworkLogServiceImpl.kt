// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.sandboxes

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
import com.langchain.smith.models.sandboxes.networklogs.NetworkActivity
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogQueryParams
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogQueryResponse
import com.langchain.smith.models.sandboxes.networklogs.NetworkLogRetrieveParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class NetworkLogServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    NetworkLogService {

    private val withRawResponse: NetworkLogService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): NetworkLogService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): NetworkLogService =
        NetworkLogServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: NetworkLogRetrieveParams,
        requestOptions: RequestOptions,
    ): NetworkActivity =
        // get /api/v2/sandboxes/{sandbox_id}/network-logs/{activity_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun query(
        params: NetworkLogQueryParams,
        requestOptions: RequestOptions,
    ): NetworkLogQueryResponse =
        // post /api/v2/sandboxes/{sandbox_id}/network-logs/query
        withRawResponse().query(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        NetworkLogService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NetworkLogService.WithRawResponse =
            NetworkLogServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<NetworkActivity> =
            jsonHandler<NetworkActivity>(clientOptions.jsonMapper)

        override fun retrieve(
            params: NetworkLogRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NetworkActivity> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("activityId", params.activityId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v2",
                        "sandboxes",
                        params._pathParam(0),
                        "network-logs",
                        params._pathParam(1),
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

        private val queryHandler: Handler<NetworkLogQueryResponse> =
            jsonHandler<NetworkLogQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: NetworkLogQueryParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NetworkLogQueryResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v2",
                        "sandboxes",
                        params._pathParam(0),
                        "network-logs",
                        "query",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { queryHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
