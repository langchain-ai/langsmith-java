// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.usergroups

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyAttachParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyDeleteParams
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListPage
import com.langchain.smith.models.usergroups.accesspolicies.AccessPolicyListParams
import com.langchain.smith.models.usergroups.accesspolicies.UserGroupAccessPolicy
import java.util.function.Consumer

interface AccessPolicyService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AccessPolicyService

    /**
     * Lists the access policies attached to a user group. A page carries next_cursor, which is the
     * value to send back as cursor for the next page, and null once the last page has been read. A
     * cursor this endpoint did not issue for this user group starts again at the first page. An
     * organization scoped user group needs organization:user-groups:read. A workspace scoped user
     * group needs workspaces:user-groups:read in its workspace.
     */
    fun list(userGroupId: String): AccessPolicyListPage =
        list(userGroupId, AccessPolicyListParams.none())

    /** @see list */
    fun list(
        userGroupId: String,
        params: AccessPolicyListParams = AccessPolicyListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AccessPolicyListPage =
        list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see list */
    fun list(
        userGroupId: String,
        params: AccessPolicyListParams = AccessPolicyListParams.none(),
    ): AccessPolicyListPage = list(userGroupId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: AccessPolicyListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AccessPolicyListPage

    /** @see list */
    fun list(params: AccessPolicyListParams): AccessPolicyListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(userGroupId: String, requestOptions: RequestOptions): AccessPolicyListPage =
        list(userGroupId, AccessPolicyListParams.none(), requestOptions)

    /**
     * Detaches an access policy from a user group. A workspace scoped user group's policy is
     * detached from its workspace. An organization-wide user group's policy is detached from the
     * workspace_id given, or from every workspace the user group has access to when it is omitted.
     * Returns 204 also when the policy was not attached. Needs the same permissions as attaching
     * the policy.
     */
    fun delete(accessPolicyId: String, params: AccessPolicyDeleteParams) =
        delete(accessPolicyId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        accessPolicyId: String,
        params: AccessPolicyDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().accessPolicyId(accessPolicyId).build(), requestOptions)

    /** @see delete */
    fun delete(params: AccessPolicyDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: AccessPolicyDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /**
     * Attaches an existing access policy in the organization to a user group. A workspace scoped
     * user group's policy applies in its workspace. An organization-wide user group's policy
     * applies in the workspace_id given, or in every workspace the user group has access to when it
     * is omitted. Returns 201 when the policy is attached, or 200 when it was already attached. A
     * workspace scoped user group needs workspaces:user-groups:manage-policies in its workspace. An
     * organization scoped user group needs organization:user-groups:manage-policies, and for a
     * policy in one workspace the caller must also be a member of that workspace.
     */
    fun attach(userGroupId: String, params: AccessPolicyAttachParams): UserGroupAccessPolicy =
        attach(userGroupId, params, RequestOptions.none())

    /** @see attach */
    fun attach(
        userGroupId: String,
        params: AccessPolicyAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupAccessPolicy =
        attach(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see attach */
    fun attach(params: AccessPolicyAttachParams): UserGroupAccessPolicy =
        attach(params, RequestOptions.none())

    /** @see attach */
    fun attach(
        params: AccessPolicyAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupAccessPolicy

    /**
     * A view of [AccessPolicyService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AccessPolicyService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies`, but is
         * otherwise the same as [AccessPolicyService.list].
         */
        @MustBeClosed
        fun list(userGroupId: String): HttpResponseFor<AccessPolicyListPage> =
            list(userGroupId, AccessPolicyListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            userGroupId: String,
            params: AccessPolicyListParams = AccessPolicyListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AccessPolicyListPage> =
            list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            userGroupId: String,
            params: AccessPolicyListParams = AccessPolicyListParams.none(),
        ): HttpResponseFor<AccessPolicyListPage> = list(userGroupId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: AccessPolicyListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AccessPolicyListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: AccessPolicyListParams): HttpResponseFor<AccessPolicyListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AccessPolicyListPage> =
            list(userGroupId, AccessPolicyListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies/{access_policy_id}`,
         * but is otherwise the same as [AccessPolicyService.delete].
         */
        @MustBeClosed
        fun delete(accessPolicyId: String, params: AccessPolicyDeleteParams): HttpResponse =
            delete(accessPolicyId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            accessPolicyId: String,
            params: AccessPolicyDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            delete(params.toBuilder().accessPolicyId(accessPolicyId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: AccessPolicyDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: AccessPolicyDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/access-policies`, but is
         * otherwise the same as [AccessPolicyService.attach].
         */
        @MustBeClosed
        fun attach(
            userGroupId: String,
            params: AccessPolicyAttachParams,
        ): HttpResponseFor<UserGroupAccessPolicy> =
            attach(userGroupId, params, RequestOptions.none())

        /** @see attach */
        @MustBeClosed
        fun attach(
            userGroupId: String,
            params: AccessPolicyAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupAccessPolicy> =
            attach(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see attach */
        @MustBeClosed
        fun attach(params: AccessPolicyAttachParams): HttpResponseFor<UserGroupAccessPolicy> =
            attach(params, RequestOptions.none())

        /** @see attach */
        @MustBeClosed
        fun attach(
            params: AccessPolicyAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupAccessPolicy>
    }
}
