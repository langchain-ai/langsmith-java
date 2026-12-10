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
import com.langchain.smith.models.usergroups.UserGroup
import com.langchain.smith.models.usergroups.UserGroupCreateParams
import com.langchain.smith.models.usergroups.UserGroupDeleteParams
import com.langchain.smith.models.usergroups.UserGroupListPage
import com.langchain.smith.models.usergroups.UserGroupListPageResponse
import com.langchain.smith.models.usergroups.UserGroupListParams
import com.langchain.smith.models.usergroups.UserGroupRetrieveParams
import com.langchain.smith.models.usergroups.UserGroupUpdateParams
import com.langchain.smith.services.blocking.usergroups.AccessPolicyService
import com.langchain.smith.services.blocking.usergroups.AccessPolicyServiceImpl
import com.langchain.smith.services.blocking.usergroups.MemberService
import com.langchain.smith.services.blocking.usergroups.MemberServiceImpl
import com.langchain.smith.services.blocking.usergroups.WorkspaceService
import com.langchain.smith.services.blocking.usergroups.WorkspaceServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class UserGroupServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    UserGroupService {

    private val withRawResponse: UserGroupService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val members: MemberService by lazy { MemberServiceImpl(clientOptions) }

    private val accessPolicies: AccessPolicyService by lazy {
        AccessPolicyServiceImpl(clientOptions)
    }

    private val workspaces: WorkspaceService by lazy { WorkspaceServiceImpl(clientOptions) }

    override fun withRawResponse(): UserGroupService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserGroupService =
        UserGroupServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun members(): MemberService = members

    override fun accessPolicies(): AccessPolicyService = accessPolicies

    override fun workspaces(): WorkspaceService = workspaces

    override fun create(params: UserGroupCreateParams, requestOptions: RequestOptions): UserGroup =
        // post /api/v1/platform/orgs/current/user-groups
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: UserGroupRetrieveParams,
        requestOptions: RequestOptions,
    ): UserGroup =
        // get /api/v1/platform/orgs/current/user-groups/{user_group_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(params: UserGroupUpdateParams, requestOptions: RequestOptions): UserGroup =
        // patch /api/v1/platform/orgs/current/user-groups/{user_group_id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: UserGroupListParams,
        requestOptions: RequestOptions,
    ): UserGroupListPage =
        // get /api/v1/platform/orgs/current/user-groups
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: UserGroupDeleteParams, requestOptions: RequestOptions) {
        // delete /api/v1/platform/orgs/current/user-groups/{user_group_id}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        UserGroupService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val members: MemberService.WithRawResponse by lazy {
            MemberServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val accessPolicies: AccessPolicyService.WithRawResponse by lazy {
            AccessPolicyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaces: WorkspaceService.WithRawResponse by lazy {
            WorkspaceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UserGroupService.WithRawResponse =
            UserGroupServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun members(): MemberService.WithRawResponse = members

        override fun accessPolicies(): AccessPolicyService.WithRawResponse = accessPolicies

        override fun workspaces(): WorkspaceService.WithRawResponse = workspaces

        private val createHandler: Handler<UserGroup> =
            jsonHandler<UserGroup>(clientOptions.jsonMapper)

        override fun create(
            params: UserGroupCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserGroup> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "platform", "orgs", "current", "user-groups")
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

        private val retrieveHandler: Handler<UserGroup> =
            jsonHandler<UserGroup>(clientOptions.jsonMapper)

        override fun retrieve(
            params: UserGroupRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserGroup> {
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

        private val updateHandler: Handler<UserGroup> =
            jsonHandler<UserGroup>(clientOptions.jsonMapper)

        override fun update(
            params: UserGroupUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserGroup> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userGroupId", params.userGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "v1",
                        "platform",
                        "orgs",
                        "current",
                        "user-groups",
                        params._pathParam(0),
                    )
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

        private val listHandler: Handler<UserGroupListPageResponse> =
            jsonHandler<UserGroupListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: UserGroupListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserGroupListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "v1", "platform", "orgs", "current", "user-groups")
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
                        UserGroupListPage.builder()
                            .service(UserGroupServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: UserGroupDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userGroupId", params.userGroupId().getOrNull())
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
