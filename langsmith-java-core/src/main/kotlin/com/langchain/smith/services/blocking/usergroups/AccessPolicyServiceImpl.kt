// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.usergroups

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
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyAttachParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyDeleteParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListPage
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListPageResponse
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListParams
import com.langchain.smith.models.usergroups.accesspolicies.UserGroupAccessPolicy
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class AccessPolicyServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    AccessPolicyService {

    private val withRawResponse: AccessPolicyService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AccessPolicyService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AccessPolicyService =
        AccessPolicyServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: AccessPolicyListParams,
        requestOptions: RequestOptions,
    ): AccessPolicyListPage =
        // get /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: AccessPolicyDeleteParams, requestOptions: RequestOptions) {
        // delete
        // /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies/{access_policy_id}
        withRawResponse().delete(params, requestOptions)
    }

    override fun attach(
        params: AccessPolicyAttachParams,
        requestOptions: RequestOptions,
    ): UserGroupAccessPolicy =
        // post /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies
        withRawResponse().attach(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AccessPolicyService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AccessPolicyService.WithRawResponse =
            AccessPolicyServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<AccessPolicyListPageResponse> =
            jsonHandler<AccessPolicyListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: AccessPolicyListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AccessPolicyListPage> {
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
                        AccessPolicyListPage.builder()
                            .service(AccessPolicyServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: AccessPolicyDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }

        private val attachHandler: Handler<UserGroupAccessPolicy> =
            jsonHandler<UserGroupAccessPolicy>(clientOptions.jsonMapper)

        override fun attach(
            params: AccessPolicyAttachParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserGroupAccessPolicy> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
