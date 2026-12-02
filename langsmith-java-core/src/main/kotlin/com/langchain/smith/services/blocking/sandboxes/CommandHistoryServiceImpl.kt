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
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistory
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryQueryParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryQueryResponse
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveOutputParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveOutputResponse
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class CommandHistoryServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    CommandHistoryService {

    private val withRawResponse: CommandHistoryService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): CommandHistoryService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): CommandHistoryService =
        CommandHistoryServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: CommandHistoryRetrieveParams,
        requestOptions: RequestOptions,
    ): CommandHistory =
        // get /api/v2/sandboxes/{sandbox_id}/commands/{command_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun query(
        params: CommandHistoryQueryParams,
        requestOptions: RequestOptions,
    ): CommandHistoryQueryResponse =
        // post /api/v2/sandboxes/{sandbox_id}/commands/query
        withRawResponse().query(params, requestOptions).parse()

    override fun retrieveOutput(
        params: CommandHistoryRetrieveOutputParams,
        requestOptions: RequestOptions,
    ): CommandHistoryRetrieveOutputResponse =
        // get /api/v2/sandboxes/{sandbox_id}/commands/{command_id}/output
        withRawResponse().retrieveOutput(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CommandHistoryService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CommandHistoryService.WithRawResponse =
            CommandHistoryServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<CommandHistory> =
            jsonHandler<CommandHistory>(clientOptions.jsonMapper)

        override fun retrieve(
            params: CommandHistoryRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommandHistory> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("commandId", params.commandId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v2",
                        "sandboxes",
                        params._pathParam(0),
                        "commands",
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

        private val queryHandler: Handler<CommandHistoryQueryResponse> =
            jsonHandler<CommandHistoryQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: CommandHistoryQueryParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommandHistoryQueryResponse> {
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
                        "commands",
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

        private val retrieveOutputHandler: Handler<CommandHistoryRetrieveOutputResponse> =
            jsonHandler<CommandHistoryRetrieveOutputResponse>(clientOptions.jsonMapper)

        override fun retrieveOutput(
            params: CommandHistoryRetrieveOutputParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommandHistoryRetrieveOutputResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("commandId", params.commandId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v2",
                        "sandboxes",
                        params._pathParam(0),
                        "commands",
                        params._pathParam(1),
                        "output",
                    )
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveOutputHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
