// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.usergroups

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
import com.langchain.smith.core.prepareAsync
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyAttachParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyDeleteParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListPageAsync
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListPageResponse
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListParams
import com.langchain.smith.models.usergroups.accesspolicies.UserGroupAccessPolicy
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class AccessPolicyServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    AccessPolicyServiceAsync {

    private val withRawResponse: AccessPolicyServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AccessPolicyServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AccessPolicyServiceAsync =
        AccessPolicyServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: AccessPolicyListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AccessPolicyListPageAsync> =
        // get /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun delete(
        params: AccessPolicyDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // delete
        // /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies/{access_policy_id}
        withRawResponse().delete(params, requestOptions).thenAccept {}

    override fun attach(
        params: AccessPolicyAttachParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<UserGroupAccessPolicy> =
        // post /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies
        withRawResponse().attach(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AccessPolicyServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AccessPolicyServiceAsync.WithRawResponse =
            AccessPolicyServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<AccessPolicyListPageResponse> =
            jsonHandler<AccessPolicyListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: AccessPolicyListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AccessPolicyListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userGroupId", params.userGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "platform",
                        "orgs",
                        "current",
                        "user-groups",
                        params._pathParam(0),
                        "access-policies",
                    )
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
                                    it.validate()
                                }
                            }
                            .let {
                                AccessPolicyListPageAsync.builder()
                                    .service(AccessPolicyServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: AccessPolicyDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("accessPolicyId", params.accessPolicyId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "platform",
                        "orgs",
                        "current",
                        "user-groups",
                        params._pathParam(0),
                        "access-policies",
                        params._pathParam(1),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response.use { deleteHandler.handle(it) }
                    }
                }
        }

        private val attachHandler: Handler<UserGroupAccessPolicy> =
            jsonHandler<UserGroupAccessPolicy>(clientOptions.jsonMapper)

        override fun attach(
            params: AccessPolicyAttachParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UserGroupAccessPolicy>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userGroupId", params.userGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "platform",
                        "orgs",
                        "current",
                        "user-groups",
                        params._pathParam(0),
                        "access-policies",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { attachHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
