// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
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
import com.langchain.smith.core.prepareAsync
import com.langchain.smith.models.evaluators.Evaluator
import com.langchain.smith.models.evaluators.EvaluatorCreateDecisionModelParams
import com.langchain.smith.models.evaluators.EvaluatorCreateRuleParams
import com.langchain.smith.models.evaluators.EvaluatorCreateTrajectoryModelParams
import com.langchain.smith.models.evaluators.EvaluatorListParams
import com.langchain.smith.models.evaluators.EvaluatorListV2PageAsync
import com.langchain.smith.models.evaluators.EvaluatorListV2PageResponse
import com.langchain.smith.models.evaluators.EvaluatorListV2Params
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class EvaluatorServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    EvaluatorServiceAsync {

    private val withRawResponse: EvaluatorServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): EvaluatorServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): EvaluatorServiceAsync =
        EvaluatorServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    @Deprecated(
        "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
    )
    override fun list(
        params: EvaluatorListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<List<Evaluator>> =
        // get /api/v1/runs/rules
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun createDecisionModel(
        params: EvaluatorCreateDecisionModelParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Evaluator> =
        // post /api/v1/runs/rules/decision-models
        withRawResponse().createDecisionModel(params, requestOptions).thenApply { it.parse() }

    override fun createRule(
        params: EvaluatorCreateRuleParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Evaluator> =
        // post /api/v1/runs/rules
        withRawResponse().createRule(params, requestOptions).thenApply { it.parse() }

    override fun createTrajectoryModel(
        params: EvaluatorCreateTrajectoryModelParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Evaluator> =
        // post /api/v1/runs/rules/trajectory-models
        withRawResponse().createTrajectoryModel(params, requestOptions).thenApply { it.parse() }

    override fun listV2(
        params: EvaluatorListV2Params,
        requestOptions: RequestOptions,
    ): CompletableFuture<EvaluatorListV2PageAsync> =
        // get /api/v2/runs/rules
        withRawResponse().listV2(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EvaluatorServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EvaluatorServiceAsync.WithRawResponse =
            EvaluatorServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<List<Evaluator>> =
            jsonHandler<List<Evaluator>>(clientOptions.jsonMapper)

        @Deprecated(
            "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
        )
        override fun list(
            params: EvaluatorListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<List<Evaluator>>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "rules")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.forEach { it.validate() }
                                }
                            }
                    }
                }
        }

        private val createDecisionModelHandler: Handler<Evaluator> =
            jsonHandler<Evaluator>(clientOptions.jsonMapper)

        override fun createDecisionModel(
            params: EvaluatorCreateDecisionModelParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Evaluator>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "rules", "decision-models")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createDecisionModelHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val createRuleHandler: Handler<Evaluator> =
            jsonHandler<Evaluator>(clientOptions.jsonMapper)

        override fun createRule(
            params: EvaluatorCreateRuleParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Evaluator>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "rules")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createRuleHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val createTrajectoryModelHandler: Handler<Evaluator> =
            jsonHandler<Evaluator>(clientOptions.jsonMapper)

        override fun createTrajectoryModel(
            params: EvaluatorCreateTrajectoryModelParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Evaluator>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "rules", "trajectory-models")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createTrajectoryModelHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listV2Handler: Handler<EvaluatorListV2PageResponse> =
            jsonHandler<EvaluatorListV2PageResponse>(clientOptions.jsonMapper)

        override fun listV2(
            params: EvaluatorListV2Params,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EvaluatorListV2PageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "runs", "rules")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listV2Handler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                EvaluatorListV2PageAsync.builder()
                                    .service(EvaluatorServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .requestOptions(requestOptions)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }
    }
}
