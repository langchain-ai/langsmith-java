// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.usergroups

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyAttachParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyDeleteParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListPageAsync
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListParams
import com.langchain.smith.models.usergroups.accesspolicies.UserGroupAccessPolicy
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface AccessPolicyServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AccessPolicyServiceAsync

    /**
     * Lists the access policies attached to a user group. A page carries next_cursor, which is the
     * value to send back as cursor for the next page, and null once the last page has been read. A
     * cursor this endpoint did not issue for this user group starts again at the first page. An
     * organization scoped user group needs organization:user-groups:read. A workspace scoped user
     * group needs workspaces:user-groups:read in its workspace.
     */
    fun list(userGroupId: String): CompletableFuture<AccessPolicyListPageAsync> =
        list(userGroupId, AccessPolicyListParams.none())

    /** @see list */
    fun list(
        userGroupId: String,
        params: AccessPolicyListParams = AccessPolicyListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AccessPolicyListPageAsync> =
        list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see list */
    fun list(
        userGroupId: String,
        params: AccessPolicyListParams = AccessPolicyListParams.none(),
    ): CompletableFuture<AccessPolicyListPageAsync> =
        list(userGroupId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: AccessPolicyListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AccessPolicyListPageAsync>

    /** @see list */
    fun list(params: AccessPolicyListParams): CompletableFuture<AccessPolicyListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        userGroupId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<AccessPolicyListPageAsync> =
        list(userGroupId, AccessPolicyListParams.none(), requestOptions)

    /**
     * Detaches an access policy from a user group. A workspace scoped user group's policy is
     * detached from its workspace. An organization-wide user group's policy is detached from the
     * workspace_id given, or from every workspace the user group has access to when it is omitted.
     * Returns 204 also when the policy was not attached. Needs the same permissions as attaching
     * the policy.
     */
    fun delete(accessPolicyId: String, params: AccessPolicyDeleteParams): CompletableFuture<Void?> =
        delete(accessPolicyId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        accessPolicyId: String,
        params: AccessPolicyDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().accessPolicyId(accessPolicyId).build(), requestOptions)

    /** @see delete */
    fun delete(params: AccessPolicyDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: AccessPolicyDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * Attaches an existing access policy in the organization to a user group. A workspace scoped
     * user group's policy applies in its workspace. An organization-wide user group's policy
     * applies in the workspace_id given, or in every workspace the user group has access to when it
     * is omitted. Returns 201 when the policy is attached, or 200 when it was already attached. A
     * workspace scoped user group needs workspaces:user-groups:manage-policies in its workspace. An
     * organization scoped user group needs organization:user-groups:manage-policies, and for a
     * policy in one workspace the caller must also be a member of that workspace.
     */
    fun attach(
        userGroupId: String,
        params: AccessPolicyAttachParams,
    ): CompletableFuture<UserGroupAccessPolicy> = attach(userGroupId, params, RequestOptions.none())

    /** @see attach */
    fun attach(
        userGroupId: String,
        params: AccessPolicyAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroupAccessPolicy> =
        attach(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see attach */
    fun attach(params: AccessPolicyAttachParams): CompletableFuture<UserGroupAccessPolicy> =
        attach(params, RequestOptions.none())

    /** @see attach */
    fun attach(
        params: AccessPolicyAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroupAccessPolicy>

    /**
     * A view of [AccessPolicyServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AccessPolicyServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies`, but is
         * otherwise the same as [AccessPolicyServiceAsync.list].
         */
        fun list(
            userGroupId: String
        ): CompletableFuture<HttpResponseFor<AccessPolicyListPageAsync>> =
            list(userGroupId, AccessPolicyListParams.none())

        /** @see list */
        fun list(
            userGroupId: String,
            params: AccessPolicyListParams = AccessPolicyListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AccessPolicyListPageAsync>> =
            list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see list */
        fun list(
            userGroupId: String,
            params: AccessPolicyListParams = AccessPolicyListParams.none(),
        ): CompletableFuture<HttpResponseFor<AccessPolicyListPageAsync>> =
            list(userGroupId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: AccessPolicyListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AccessPolicyListPageAsync>>

        /** @see list */
        fun list(
            params: AccessPolicyListParams
        ): CompletableFuture<HttpResponseFor<AccessPolicyListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AccessPolicyListPageAsync>> =
            list(userGroupId, AccessPolicyListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies/{access_policy_id}`,
         * but is otherwise the same as [AccessPolicyServiceAsync.delete].
         */
        fun delete(
            accessPolicyId: String,
            params: AccessPolicyDeleteParams,
        ): CompletableFuture<HttpResponse> = delete(accessPolicyId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            accessPolicyId: String,
            params: AccessPolicyDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().accessPolicyId(accessPolicyId).build(), requestOptions)

        /** @see delete */
        fun delete(params: AccessPolicyDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: AccessPolicyDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies`, but is
         * otherwise the same as [AccessPolicyServiceAsync.attach].
         */
        fun attach(
            userGroupId: String,
            params: AccessPolicyAttachParams,
        ): CompletableFuture<HttpResponseFor<UserGroupAccessPolicy>> =
            attach(userGroupId, params, RequestOptions.none())

        /** @see attach */
        fun attach(
            userGroupId: String,
            params: AccessPolicyAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroupAccessPolicy>> =
            attach(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see attach */
        fun attach(
            params: AccessPolicyAttachParams
        ): CompletableFuture<HttpResponseFor<UserGroupAccessPolicy>> =
            attach(params, RequestOptions.none())

        /** @see attach */
        fun attach(
            params: AccessPolicyAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroupAccessPolicy>>
    }
}
