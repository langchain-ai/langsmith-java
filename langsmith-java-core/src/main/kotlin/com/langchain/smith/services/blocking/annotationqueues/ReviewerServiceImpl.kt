// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.annotationqueues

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
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateResponse
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerDeleteParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerListPage
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerListPageResponse
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerListParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ReviewerServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ReviewerService {

    private val withRawResponse: ReviewerService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ReviewerService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReviewerService =
        ReviewerServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ReviewerCreateParams,
        requestOptions: RequestOptions,
    ): ReviewerCreateResponse =
        // post /api/v1/platform/annotation-queues/{queue_id}/reviewers
        withRawResponse().create(params, requestOptions).parse()

    override fun list(
        params: ReviewerListParams,
        requestOptions: RequestOptions,
    ): ReviewerListPage =
        // get /api/v1/platform/annotation-queues/{queue_id}/reviewers
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: ReviewerDeleteParams, requestOptions: RequestOptions) {
        // delete /api/v1/platform/annotation-queues/{queue_id}/reviewers/{identity_id}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ReviewerService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ReviewerService.WithRawResponse =
            ReviewerServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<ReviewerCreateResponse> =
            jsonHandler<ReviewerCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: ReviewerCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ReviewerCreateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("queueId", params.queueId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "platform",
                        "annotation-queues",
                        params._pathParam(0),
                        "reviewers",
                    )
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

        private val listHandler: Handler<ReviewerListPageResponse> =
            jsonHandler<ReviewerListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ReviewerListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ReviewerListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("queueId", params.queueId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "platform",
                        "annotation-queues",
                        params._pathParam(0),
                        "reviewers",
                    )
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
                        ReviewerListPage.builder()
                            .service(ReviewerServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: ReviewerDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("identityId", params.identityId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "platform",
                        "annotation-queues",
                        params._pathParam(0),
                        "reviewers",
                        params._pathParam(1),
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
