// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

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
import com.langchain.smith.core.http.multipartFormData
import com.langchain.smith.core.http.parseable
import com.langchain.smith.core.prepareAsync
import com.langchain.smith.models.datasets.Dataset
import com.langchain.smith.models.datasets.DatasetCloneParams
import com.langchain.smith.models.datasets.DatasetCloneResponse
import com.langchain.smith.models.datasets.DatasetCreateParams
import com.langchain.smith.models.datasets.DatasetDeleteParams
import com.langchain.smith.models.datasets.DatasetDeleteResponse
import com.langchain.smith.models.datasets.DatasetListPageAsync
import com.langchain.smith.models.datasets.DatasetListParams
import com.langchain.smith.models.datasets.DatasetListV1PageAsync
import com.langchain.smith.models.datasets.DatasetListV1Params
import com.langchain.smith.models.datasets.DatasetListV2PageAsync
import com.langchain.smith.models.datasets.DatasetListV2PageResponse
import com.langchain.smith.models.datasets.DatasetListV2Params
import com.langchain.smith.models.datasets.DatasetRetrieveCsvParams
import com.langchain.smith.models.datasets.DatasetRetrieveCsvResponse
import com.langchain.smith.models.datasets.DatasetRetrieveJsonlParams
import com.langchain.smith.models.datasets.DatasetRetrieveJsonlResponse
import com.langchain.smith.models.datasets.DatasetRetrieveOpenAIFtParams
import com.langchain.smith.models.datasets.DatasetRetrieveOpenAIFtResponse
import com.langchain.smith.models.datasets.DatasetRetrieveOpenAIParams
import com.langchain.smith.models.datasets.DatasetRetrieveOpenAIResponse
import com.langchain.smith.models.datasets.DatasetRetrieveParams
import com.langchain.smith.models.datasets.DatasetRetrieveVersionParams
import com.langchain.smith.models.datasets.DatasetUpdateParams
import com.langchain.smith.models.datasets.DatasetUpdateResponse
import com.langchain.smith.models.datasets.DatasetUpdateTagsParams
import com.langchain.smith.models.datasets.DatasetUploadParams
import com.langchain.smith.models.datasets.DatasetVersion
import com.langchain.smith.services.async.datasets.ComparativeServiceAsync
import com.langchain.smith.services.async.datasets.ComparativeServiceAsyncImpl
import com.langchain.smith.services.async.datasets.ExampleServiceAsync
import com.langchain.smith.services.async.datasets.ExampleServiceAsyncImpl
import com.langchain.smith.services.async.datasets.ExperimentRunServiceAsync
import com.langchain.smith.services.async.datasets.ExperimentRunServiceAsyncImpl
import com.langchain.smith.services.async.datasets.RunServiceAsync
import com.langchain.smith.services.async.datasets.RunServiceAsyncImpl
import com.langchain.smith.services.async.datasets.ShareServiceAsync
import com.langchain.smith.services.async.datasets.ShareServiceAsyncImpl
import com.langchain.smith.services.async.datasets.SplitServiceAsync
import com.langchain.smith.services.async.datasets.SplitServiceAsyncImpl
import com.langchain.smith.services.async.datasets.VersionServiceAsync
import com.langchain.smith.services.async.datasets.VersionServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class DatasetServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    DatasetServiceAsync {

    private val withRawResponse: DatasetServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val examples: ExampleServiceAsync by lazy { ExampleServiceAsyncImpl(clientOptions) }

    private val versions: VersionServiceAsync by lazy { VersionServiceAsyncImpl(clientOptions) }

    private val runs: RunServiceAsync by lazy { RunServiceAsyncImpl(clientOptions) }

    private val experimentRuns: ExperimentRunServiceAsync by lazy {
        ExperimentRunServiceAsyncImpl(clientOptions)
    }

    private val share: ShareServiceAsync by lazy { ShareServiceAsyncImpl(clientOptions) }

    private val comparative: ComparativeServiceAsync by lazy {
        ComparativeServiceAsyncImpl(clientOptions)
    }

    private val splits: SplitServiceAsync by lazy { SplitServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): DatasetServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DatasetServiceAsync =
        DatasetServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun examples(): ExampleServiceAsync = examples

    override fun versions(): VersionServiceAsync = versions

    override fun runs(): RunServiceAsync = runs

    override fun experimentRuns(): ExperimentRunServiceAsync = experimentRuns

    override fun share(): ShareServiceAsync = share

    override fun comparative(): ComparativeServiceAsync = comparative

    override fun splits(): SplitServiceAsync = splits

    override fun create(
        params: DatasetCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Dataset> =
        // post /api/v1/datasets
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun retrieve(
        params: DatasetRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Dataset> =
        // get /api/v1/datasets/{dataset_id}
        withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }

    override fun update(
        params: DatasetUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetUpdateResponse> =
        // patch /api/v1/datasets/{dataset_id}
        withRawResponse().update(params, requestOptions).thenApply { it.parse() }

    override fun delete(
        params: DatasetDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetDeleteResponse> =
        // delete /api/v1/datasets/{dataset_id}
        withRawResponse().delete(params, requestOptions).thenApply { it.parse() }

    override fun clone(
        params: DatasetCloneParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<List<DatasetCloneResponse>> =
        // post /api/v1/datasets/clone
        withRawResponse().clone(params, requestOptions).thenApply { it.parse() }

    @Deprecated("Use listV2 instead, which calls GET /api/v2/datasets and pages with a cursor.")
    override fun listV1(
        params: DatasetListV1Params,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetListV1PageAsync> =
        // get /api/v1/datasets
        withRawResponse().listV1(params, requestOptions).thenApply { it.parse() }

    override fun listV2(
        params: DatasetListV2Params,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetListV2PageAsync> =
        // get /api/v2/datasets
        withRawResponse().listV2(params, requestOptions).thenApply { it.parse() }

    override fun retrieveCsv(
        params: DatasetRetrieveCsvParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetRetrieveCsvResponse> =
        // get /api/v1/datasets/{dataset_id}/csv
        withRawResponse().retrieveCsv(params, requestOptions).thenApply { it.parse() }

    override fun retrieveJsonl(
        params: DatasetRetrieveJsonlParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetRetrieveJsonlResponse> =
        // get /api/v1/datasets/{dataset_id}/jsonl
        withRawResponse().retrieveJsonl(params, requestOptions).thenApply { it.parse() }

    override fun retrieveOpenAI(
        params: DatasetRetrieveOpenAIParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetRetrieveOpenAIResponse> =
        // get /api/v1/datasets/{dataset_id}/openai
        withRawResponse().retrieveOpenAI(params, requestOptions).thenApply { it.parse() }

    override fun retrieveOpenAIFt(
        params: DatasetRetrieveOpenAIFtParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetRetrieveOpenAIFtResponse> =
        // get /api/v1/datasets/{dataset_id}/openai_ft
        withRawResponse().retrieveOpenAIFt(params, requestOptions).thenApply { it.parse() }

    override fun retrieveVersion(
        params: DatasetRetrieveVersionParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetVersion> =
        // get /api/v1/datasets/{dataset_id}/version
        withRawResponse().retrieveVersion(params, requestOptions).thenApply { it.parse() }

    override fun updateTags(
        params: DatasetUpdateTagsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetVersion> =
        // put /api/v1/datasets/{dataset_id}/tags
        withRawResponse().updateTags(params, requestOptions).thenApply { it.parse() }

    override fun upload(
        params: DatasetUploadParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Dataset> =
        // post /api/v1/datasets/upload
        withRawResponse().upload(params, requestOptions).thenApply { it.parse() }

    override fun list(
        params: DatasetListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DatasetListPageAsync> =
        // get /api/v1/datasets
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DatasetServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val examples: ExampleServiceAsync.WithRawResponse by lazy {
            ExampleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val versions: VersionServiceAsync.WithRawResponse by lazy {
            VersionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val runs: RunServiceAsync.WithRawResponse by lazy {
            RunServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val experimentRuns: ExperimentRunServiceAsync.WithRawResponse by lazy {
            ExperimentRunServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val share: ShareServiceAsync.WithRawResponse by lazy {
            ShareServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val comparative: ComparativeServiceAsync.WithRawResponse by lazy {
            ComparativeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val splits: SplitServiceAsync.WithRawResponse by lazy {
            SplitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DatasetServiceAsync.WithRawResponse =
            DatasetServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun examples(): ExampleServiceAsync.WithRawResponse = examples

        override fun versions(): VersionServiceAsync.WithRawResponse = versions

        override fun runs(): RunServiceAsync.WithRawResponse = runs

        override fun experimentRuns(): ExperimentRunServiceAsync.WithRawResponse = experimentRuns

        override fun share(): ShareServiceAsync.WithRawResponse = share

        override fun comparative(): ComparativeServiceAsync.WithRawResponse = comparative

        override fun splits(): SplitServiceAsync.WithRawResponse = splits

        private val createHandler: Handler<Dataset> = jsonHandler<Dataset>(clientOptions.jsonMapper)

        override fun create(
            params: DatasetCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Dataset>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveHandler: Handler<Dataset> =
            jsonHandler<Dataset>(clientOptions.jsonMapper)

        override fun retrieve(
            params: DatasetRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Dataset>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<DatasetUpdateResponse> =
            jsonHandler<DatasetUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: DatasetUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetUpdateResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val deleteHandler: Handler<DatasetDeleteResponse> =
            jsonHandler<DatasetDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: DatasetDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetDeleteResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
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

        private val cloneHandler: Handler<List<DatasetCloneResponse>> =
            jsonHandler<List<DatasetCloneResponse>>(clientOptions.jsonMapper)

        override fun clone(
            params: DatasetCloneParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<List<DatasetCloneResponse>>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", "clone")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .applyDefaults(RequestOptions.builder().maxRetries(0).build())
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { cloneHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.forEach { it.validate() }
                                }
                            }
                    }
                }
        }

        private val listV1Handler: Handler<List<Dataset>> =
            jsonHandler<List<Dataset>>(clientOptions.jsonMapper)

        @Deprecated("Use listV2 instead, which calls GET /api/v2/datasets and pages with a cursor.")
        override fun listV1(
            params: DatasetListV1Params,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetListV1PageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listV1Handler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.forEach { it.validate() }
                                }
                            }
                            .let {
                                DatasetListV1PageAsync.builder()
                                    .service(DatasetServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .items(it)
                                    .build()
                            }
                    }
                }
        }

        private val listV2Handler: Handler<DatasetListV2PageResponse> =
            jsonHandler<DatasetListV2PageResponse>(clientOptions.jsonMapper)

        override fun listV2(
            params: DatasetListV2Params,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetListV2PageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "datasets")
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
                                DatasetListV2PageAsync.builder()
                                    .service(DatasetServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val retrieveCsvHandler: Handler<DatasetRetrieveCsvResponse> =
            jsonHandler<DatasetRetrieveCsvResponse>(clientOptions.jsonMapper)

        override fun retrieveCsv(
            params: DatasetRetrieveCsvParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetRetrieveCsvResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0), "csv")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveCsvHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveJsonlHandler: Handler<DatasetRetrieveJsonlResponse> =
            jsonHandler<DatasetRetrieveJsonlResponse>(clientOptions.jsonMapper)

        override fun retrieveJsonl(
            params: DatasetRetrieveJsonlParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetRetrieveJsonlResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0), "jsonl")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveJsonlHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveOpenAIHandler: Handler<DatasetRetrieveOpenAIResponse> =
            jsonHandler<DatasetRetrieveOpenAIResponse>(clientOptions.jsonMapper)

        override fun retrieveOpenAI(
            params: DatasetRetrieveOpenAIParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetRetrieveOpenAIResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0), "openai")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveOpenAIHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveOpenAIFtHandler: Handler<DatasetRetrieveOpenAIFtResponse> =
            jsonHandler<DatasetRetrieveOpenAIFtResponse>(clientOptions.jsonMapper)

        override fun retrieveOpenAIFt(
            params: DatasetRetrieveOpenAIFtParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetRetrieveOpenAIFtResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0), "openai_ft")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveOpenAIFtHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveVersionHandler: Handler<DatasetVersion> =
            jsonHandler<DatasetVersion>(clientOptions.jsonMapper)

        override fun retrieveVersion(
            params: DatasetRetrieveVersionParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetVersion>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0), "version")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveVersionHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateTagsHandler: Handler<DatasetVersion> =
            jsonHandler<DatasetVersion>(clientOptions.jsonMapper)

        override fun updateTags(
            params: DatasetUpdateTagsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetVersion>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("datasetId", params.datasetId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", params._pathParam(0), "tags")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateTagsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val uploadHandler: Handler<Dataset> = jsonHandler<Dataset>(clientOptions.jsonMapper)

        override fun upload(
            params: DatasetUploadParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Dataset>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets", "upload")
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { uploadHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<List<Dataset>> =
            jsonHandler<List<Dataset>>(clientOptions.jsonMapper)

        override fun list(
            params: DatasetListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DatasetListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "datasets")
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
                            .let {
                                DatasetListPageAsync.builder()
                                    .service(DatasetServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .items(it)
                                    .build()
                            }
                    }
                }
        }
    }
}
