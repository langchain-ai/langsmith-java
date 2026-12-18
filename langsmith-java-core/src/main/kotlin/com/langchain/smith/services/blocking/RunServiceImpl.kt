// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.client.AutoBatchIngestLimits
import com.langchain.smith.client.AutoBatchQueue
import com.langchain.smith.client.toAutoBatchIngestLimits
import com.langchain.smith.client.toRunMultipartFormData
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
import com.langchain.smith.core.http.zstd
import com.langchain.smith.core.prepare
import com.langchain.smith.errors.NotFoundException
import com.langchain.smith.models.info.InfoListResponse
import com.langchain.smith.models.runs.Run
import com.langchain.smith.models.runs.RunCreateParams
import com.langchain.smith.models.runs.RunCreateResponse
import com.langchain.smith.models.runs.RunGetUrlParams
import com.langchain.smith.models.runs.RunGetUrlResponse
import com.langchain.smith.models.runs.RunIngest
import com.langchain.smith.models.runs.RunIngestBatchParams
import com.langchain.smith.models.runs.RunIngestBatchResponse
import com.langchain.smith.models.runs.RunQueryPage
import com.langchain.smith.models.runs.RunQueryPageResponse
import com.langchain.smith.models.runs.RunQueryParams
import com.langchain.smith.models.runs.RunQueryV1Page
import com.langchain.smith.models.runs.RunQueryV1PageResponse
import com.langchain.smith.models.runs.RunQueryV1Params
import com.langchain.smith.models.runs.RunQueryV2Page
import com.langchain.smith.models.runs.RunQueryV2PageResponse
import com.langchain.smith.models.runs.RunQueryV2Params
import com.langchain.smith.models.runs.RunRetrieveParams
import com.langchain.smith.models.runs.RunRetrieveV1Params
import com.langchain.smith.models.runs.RunRetrieveV2Params
import com.langchain.smith.models.runs.RunSchema
import com.langchain.smith.models.runs.RunStatsParams
import com.langchain.smith.models.runs.RunStatsResponse
import com.langchain.smith.models.runs.RunUpdate2Params
import com.langchain.smith.models.runs.RunUpdate2Response
import com.langchain.smith.models.runs.RunUpdateParams
import com.langchain.smith.models.runs.RunUpdateResponse
import com.langchain.smith.services.blocking.runs.RuleService
import com.langchain.smith.services.blocking.runs.RuleServiceImpl
import com.langchain.smith.services.blocking.runs.ShareService
import com.langchain.smith.services.blocking.runs.ShareServiceImpl
import com.langchain.smith.services.blocking.runs.StreamingService
import com.langchain.smith.services.blocking.runs.StreamingServiceImpl
import com.langchain.smith.services.blocking.runs.UserService
import com.langchain.smith.services.blocking.runs.UserServiceImpl
import com.langchain.smith.services.isZstdCompressionEnabled
import com.langchain.smith.services.shouldDefaultRunCompressionEnabled
import java.util.concurrent.CompletableFuture
import java.util.concurrent.atomic.AtomicBoolean
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull
import org.slf4j.LoggerFactory

class RunServiceImpl internal constructor(private val clientOptions: ClientOptions) : RunService {

    private val serverInfo: InfoListResponse? by lazy { fetchServerInfo() }

    private val withRawResponse: WithRawResponseImpl by lazy {
        WithRawResponseImpl(clientOptions = clientOptions, getServerInfo = { serverInfo })
    }

    private val rules: RuleService by lazy { RuleServiceImpl(clientOptions) }
    private val multipartDisabled = AtomicBoolean(false)

    private val batchQueue: AutoBatchQueue by lazy {
        val limits = fetchAutoBatchIngestLimits()
        AutoBatchQueue(
            sendBatch = { params, requestOptions -> sendAutoBatch(params, requestOptions, limits) },
            batchSizeLimit = limits.batchSizeLimit,
            batchSizeLimitBytes = limits.batchSizeLimitBytes,
        )
    }

    private val streaming: StreamingService by lazy { StreamingServiceImpl(clientOptions) }

    private val share: ShareService by lazy { ShareServiceImpl(clientOptions) }

    private val users: UserService by lazy { UserServiceImpl(clientOptions) }

    override fun withRawResponse(): RunService.WithRawResponse = withRawResponse

    override fun rules(): RuleService = rules

    private fun sendAutoBatch(
        params: RunIngestBatchParams,
        requestOptions: RequestOptions,
        limits: AutoBatchIngestLimits,
    ): CompletableFuture<Void?> =
        try {
            if (limits.useMultipartEndpoint && !multipartDisabled.get()) {
                val sentMultipart =
                    try {
                        // If the multipart endpoint is unavailable on this server, fall back to
                        // legacy JSON batch ingest and keep using it for future auto-batches.
                        withRawResponse.ingestMultipartBatch(params, requestOptions)
                    } catch (e: NotFoundException) {
                        multipartDisabled.set(true)
                        withRawResponse().ingestBatch(params, requestOptions).parse()
                        true
                    }
                if (!sentMultipart) {
                    withRawResponse().ingestBatch(params, requestOptions).parse()
                }
            } else {
                withRawResponse().ingestBatch(params, requestOptions).parse()
            }
            CompletableFuture.completedFuture(null)
        } catch (e: Exception) {
            CompletableFuture<Void?>().also { it.completeExceptionally(e) }
        }

    private fun fetchServerInfo(): InfoListResponse? =
        try {
            InfoServiceImpl(clientOptions).list()
        } catch (e: Exception) {
            logger.warn(
                "Failed to fetch LangSmith server info; using default batch limits and compression settings",
                e,
            )
            null
        }

    private fun fetchAutoBatchIngestLimits(): AutoBatchIngestLimits =
        serverInfo?.batchIngestConfig()?.getOrNull().toAutoBatchIngestLimits()

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): RunService =
        RunServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun streaming(): StreamingService = streaming

    override fun share(): ShareService = share

    override fun users(): UserService = users

    override fun create(
        params: RunCreateParams,
        requestOptions: RequestOptions,
    ): RunCreateResponse {
        if (clientOptions.autoBatchTracing) {
            batchQueue.post(
                params.runIngest(),
                params._headers(),
                params._queryParams(),
                requestOptions,
            )
            return RunCreateResponse.builder().build()
        } else {
            return withRawResponse().create(params, requestOptions).parse()
        }
    }

    override fun retrieve(params: RunRetrieveParams, requestOptions: RequestOptions): RunSchema =
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(params: RunUpdateParams, requestOptions: RequestOptions) {
        if (shouldUpdateSynchronously(params)) {
            updateSynchronously(params, requestOptions)
            return
        }

        val runId = checkRequired("runId", params.runId().getOrNull())

        batchQueue.patch(
            params.runIngest().toBuilder().id(runId).build(),
            params._headers(),
            params._queryParams(),
            requestOptions,
        )
    }

    override fun flush() {
        batchQueue.flush()
    }

    private fun shouldUpdateSynchronously(params: RunUpdateParams): Boolean =
        !clientOptions.autoBatchTracing || !params.runId().isPresent

    private fun updateSynchronously(params: RunUpdateParams, requestOptions: RequestOptions) {
        withRawResponse().update(params, requestOptions).parse()
    }

    internal fun shutdown() {
        batchQueue.shutdown()
    }

    private companion object {
        private val logger = LoggerFactory.getLogger(RunServiceImpl::class.java)
    }

    override fun getUrl(
        params: RunGetUrlParams,
        requestOptions: RequestOptions,
    ): RunGetUrlResponse =
        // get /api/v2/runs/{run_id}/url
        withRawResponse().getUrl(params, requestOptions).parse()

    override fun ingestBatch(
        params: RunIngestBatchParams,
        requestOptions: RequestOptions,
    ): RunIngestBatchResponse =
        // post /api/v1/runs/batch
        withRawResponse().ingestBatch(params, requestOptions).parse()

    override fun multipartIngest(
        create: List<RunIngest>,
        update: List<RunIngest>,
        requestOptions: RequestOptions,
    ): Void? = withRawResponse().multipartIngest(create, update, requestOptions).parse()

    @Deprecated(
        "Deprecated: use queryV2 instead, which calls /api/v2/runs/query. See https://docs.langchain.com/langsmith/smithdb-sdk-migration-query-runs#runs-query for the migration guide. Will be removed after Feb 15, 2027."
    )
    override fun queryV1(params: RunQueryV1Params, requestOptions: RequestOptions): RunQueryV1Page =
        // post /api/v1/runs/query
        withRawResponse().queryV1(params, requestOptions).parse()

    override fun queryV2(params: RunQueryV2Params, requestOptions: RequestOptions): RunQueryV2Page =
        // post /api/v2/runs/query
        withRawResponse().queryV2(params, requestOptions).parse()

    @Deprecated(
        "Deprecated: use retrieveV2 instead, which calls /api/v2/runs/{run_id}. See https://docs.langchain.com/langsmith/smithdb-sdk-migration-runs#runs-retrieve for the migration guide. Will be removed after Feb 15, 2027."
    )
    override fun retrieveV1(
        params: RunRetrieveV1Params,
        requestOptions: RequestOptions,
    ): RunSchema =
        // get /api/v1/runs/{run_id}
        withRawResponse().retrieveV1(params, requestOptions).parse()

    override fun retrieveV2(params: RunRetrieveV2Params, requestOptions: RequestOptions): Run =
        // get /api/v2/runs/{run_id}
        withRawResponse().retrieveV2(params, requestOptions).parse()

    override fun stats(params: RunStatsParams, requestOptions: RequestOptions): RunStatsResponse =
        // post /api/v1/runs/stats
        withRawResponse().stats(params, requestOptions).parse()

    override fun update2(
        params: RunUpdate2Params,
        requestOptions: RequestOptions,
    ): RunUpdate2Response =
        // patch /api/v1/runs/{run_id}
        withRawResponse().update2(params, requestOptions).parse()

    override fun query(params: RunQueryParams, requestOptions: RequestOptions): RunQueryPage =
        // post /api/v1/runs/query
        withRawResponse().query(params, requestOptions).parse()

    class WithRawResponseImpl
    internal constructor(
        private val clientOptions: ClientOptions,
        private val getServerInfo: () -> InfoListResponse? = { null },
    ) : RunService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val zstdCompressionEnabled: Boolean by lazy { fetchZstdCompressionEnabled() }

        private fun fetchZstdCompressionEnabled(): Boolean {
            if (!shouldDefaultRunCompressionEnabled()) {
                return false
            }
            return try {
                getServerInfo()?.let(::isZstdCompressionEnabled)
                    ?: shouldDefaultRunCompressionEnabled()
            } catch (_: Exception) {
                shouldDefaultRunCompressionEnabled()
            }
        }

        private val rules: RuleService.WithRawResponse by lazy {
            RuleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun rules(): RuleService.WithRawResponse = rules

        private val streaming: StreamingService.WithRawResponse by lazy {
            StreamingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val share: ShareService.WithRawResponse by lazy {
            ShareServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val users: UserService.WithRawResponse by lazy {
            UserServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RunService.WithRawResponse =
            RunServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun streaming(): StreamingService.WithRawResponse = streaming

        override fun share(): ShareService.WithRawResponse = share

        override fun users(): UserService.WithRawResponse = users

        private val createHandler: Handler<RunCreateResponse> =
            jsonHandler<RunCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: RunCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs")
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

        private val updateHandler: Handler<RunUpdateResponse> =
            jsonHandler<RunUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: RunUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunUpdateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("runId", params.runId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", params._pathParam(0))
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

        private val getUrlHandler: Handler<RunGetUrlResponse> =
            jsonHandler<RunGetUrlResponse>(clientOptions.jsonMapper)

        override fun getUrl(
            params: RunGetUrlParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunGetUrlResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("runId", params.runId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "runs", params._pathParam(0), "url")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getUrlHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val ingestBatchHandler: Handler<RunIngestBatchResponse> =
            jsonHandler<RunIngestBatchResponse>(clientOptions.jsonMapper)

        override fun ingestBatch(
            params: RunIngestBatchParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunIngestBatchResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "batch")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { ingestBatchHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        override fun multipartIngest(
            create: List<RunIngest>,
            update: List<RunIngest>,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Void?> {
            val params = RunIngestBatchParams.builder().post(create).patch(update).build()
            val body =
                params.toRunMultipartFormData(clientOptions.jsonMapper)
                    ?: throw IllegalArgumentException(
                        "Multipart ingest requires every run to include id, traceId, and dottedOrder"
                    )
            val request = multipartRequest(params, body).prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable { response.use { null } }
        }

        internal fun ingestMultipartBatch(
            params: RunIngestBatchParams,
            requestOptions: RequestOptions,
        ): Boolean {
            val body = params.toRunMultipartFormData(clientOptions.jsonMapper)
            if (body == null) {
                // Some queued runs do not have the fields required by multipart ingest; fall
                // back to legacy JSON batch ingest for this batch only.
                return false
            }
            val request = multipartRequest(params, body).prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            errorHandler.handle(response).use {}
            return true
        }

        private fun multipartRequest(
            params: RunIngestBatchParams,
            body: com.langchain.smith.core.http.HttpRequestBody,
        ): HttpRequest {
            val requestBuilder =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.configuredBaseUrl())
                    .addPathSegments("runs", "multipart")
            if (zstdCompressionEnabled) {
                requestBuilder.putHeader("Content-Encoding", "zstd").body(zstd(body))
            } else {
                requestBuilder.body(body)
            }
            logger.debug(
                "Sending LangSmith run batch to multipart ingest endpoint (zstd compression: {})",
                if (zstdCompressionEnabled) "enabled" else "disabled",
            )
            return requestBuilder.build()
        }

        private val queryV1Handler: Handler<RunQueryV1PageResponse> =
            jsonHandler<RunQueryV1PageResponse>(clientOptions.jsonMapper)

        @Deprecated(
            "Deprecated: use queryV2 instead, which calls /api/v2/runs/query. See https://docs.langchain.com/langsmith/smithdb-sdk-migration-query-runs#runs-query for the migration guide. Will be removed after Feb 15, 2027."
        )
        override fun queryV1(
            params: RunQueryV1Params,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunQueryV1Page> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "query")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { queryV1Handler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        RunQueryV1Page.builder()
                            .service(RunServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val queryV2Handler: Handler<RunQueryV2PageResponse> =
            jsonHandler<RunQueryV2PageResponse>(clientOptions.jsonMapper)

        override fun queryV2(
            params: RunQueryV2Params,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunQueryV2Page> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "runs", "query")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { queryV2Handler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        RunQueryV2Page.builder()
                            .service(RunServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val retrieveV1Handler: Handler<RunSchema> =
            jsonHandler<RunSchema>(clientOptions.jsonMapper)

        @Deprecated(
            "Deprecated: use retrieveV2 instead, which calls /api/v2/runs/{run_id}. See https://docs.langchain.com/langsmith/smithdb-sdk-migration-runs#runs-retrieve for the migration guide. Will be removed after Feb 15, 2027."
        )
        override fun retrieveV1(
            params: RunRetrieveV1Params,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunSchema> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("runId", params.runId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveV1Handler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveV2Handler: Handler<Run> = jsonHandler<Run>(clientOptions.jsonMapper)

        override fun retrieveV2(
            params: RunRetrieveV2Params,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Run> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("runId", params.runId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v2", "runs", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveV2Handler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val statsHandler: Handler<RunStatsResponse> =
            jsonHandler<RunStatsResponse>(clientOptions.jsonMapper)

        override fun stats(
            params: RunStatsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunStatsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "stats")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { statsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val update2Handler: Handler<RunUpdate2Response> =
            jsonHandler<RunUpdate2Response>(clientOptions.jsonMapper)

        override fun update2(
            params: RunUpdate2Params,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunUpdate2Response> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("runId", params.runId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { update2Handler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<RunSchema> =
            jsonHandler<RunSchema>(clientOptions.jsonMapper)

        override fun retrieve(
            params: RunRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunSchema> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("runId", params.runId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", params._pathParam(0))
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

        private val queryHandler: Handler<RunQueryPageResponse> =
            jsonHandler<RunQueryPageResponse>(clientOptions.jsonMapper)

        override fun query(
            params: RunQueryParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RunQueryPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "runs", "query")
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
                    .let {
                        RunQueryPage.builder()
                            .service(RunServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }
    }
}
