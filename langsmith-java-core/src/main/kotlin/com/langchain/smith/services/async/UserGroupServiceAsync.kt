// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.usergroups.UserGroup
import com.langchain.smith.models.usergroups.UserGroupCreateParams
import com.langchain.smith.models.usergroups.UserGroupDeleteParams
import com.langchain.smith.models.usergroups.UserGroupListPageAsync
import com.langchain.smith.models.usergroups.UserGroupListParams
import com.langchain.smith.models.usergroups.UserGroupRetrieveParams
import com.langchain.smith.models.usergroups.UserGroupUpdateParams
import com.langchain.smith.services.async.usergroups.AccessPolicyServiceAsync
import com.langchain.smith.services.async.usergroups.MemberServiceAsync
import com.langchain.smith.services.async.usergroups.WorkspaceServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface UserGroupServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserGroupServiceAsync

    fun members(): MemberServiceAsync

    fun accessPolicies(): AccessPolicyServiceAsync

    fun workspaces(): WorkspaceServiceAsync

    /**
     * Creates an organization-wide user group. Needs organization:user-groups:manage. Workspace
     * scoped user groups are not created here: granting an organization-wide user group access to a
     * workspace creates its workspace scoped user group there, so workspace_id and
     * parent_user_group_id return 400.
     */
    fun create(params: UserGroupCreateParams): CompletableFuture<UserGroup> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: UserGroupCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroup>

    /**
     * Gets one user group in the organization. An organization scoped user group needs
     * organization:user-groups:read. A workspace scoped user group needs
     * workspaces:user-groups:read in its workspace.
     */
    fun retrieve(userGroupId: String): CompletableFuture<UserGroup> =
        retrieve(userGroupId, UserGroupRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        userGroupId: String,
        params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroup> =
        retrieve(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        userGroupId: String,
        params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
    ): CompletableFuture<UserGroup> = retrieve(userGroupId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: UserGroupRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroup>

    /** @see retrieve */
    fun retrieve(params: UserGroupRetrieveParams): CompletableFuture<UserGroup> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        userGroupId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<UserGroup> =
        retrieve(userGroupId, UserGroupRetrieveParams.none(), requestOptions)

    /**
     * Renames an organization-wide user group or changes its description or IdP group mapping.
     * Omitted fields are left unchanged, and a null description or idp_group_name clears it.
     * idp_sync_enabled needs an IdP group. A workspace scoped user group returns 400: its workspace
     * grant creates and deletes it. Needs organization:user-groups:manage.
     */
    fun update(userGroupId: String): CompletableFuture<UserGroup> =
        update(userGroupId, UserGroupUpdateParams.none())

    /** @see update */
    fun update(
        userGroupId: String,
        params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroup> =
        update(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see update */
    fun update(
        userGroupId: String,
        params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
    ): CompletableFuture<UserGroup> = update(userGroupId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UserGroupUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroup>

    /** @see update */
    fun update(params: UserGroupUpdateParams): CompletableFuture<UserGroup> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(userGroupId: String, requestOptions: RequestOptions): CompletableFuture<UserGroup> =
        update(userGroupId, UserGroupUpdateParams.none(), requestOptions)

    /**
     * Lists the organization's user groups in name order. A page carries next_cursor, which is the
     * value to send back as cursor for the next page, and null once the last page has been read. A
     * cursor this endpoint did not issue, or one issued for different filters, starts again at the
     * first page. Organization scoped user groups are listed when the caller has
     * organization:user-groups:read. Workspace scoped user groups are listed only in workspaces
     * where the caller has workspaces:user-groups:read. With workspace_id, the list has the
     * workspace's own user groups and the organization scoped user groups granted into it, each
     * with role_id and role_name; granted user groups are also listed when the caller has
     * workspaces:user-groups:read in that workspace.
     */
    fun list(): CompletableFuture<UserGroupListPageAsync> = list(UserGroupListParams.none())

    /** @see list */
    fun list(
        params: UserGroupListParams = UserGroupListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserGroupListPageAsync>

    /** @see list */
    fun list(
        params: UserGroupListParams = UserGroupListParams.none()
    ): CompletableFuture<UserGroupListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<UserGroupListPageAsync> =
        list(UserGroupListParams.none(), requestOptions)

    /**
     * Deletes an organization-wide user group with its members, workspace grants and access
     * policies, and the workspace scoped user groups under it. A workspace scoped user group
     * returns 400: removing its parent's grant in the workspace deletes it. Returns 204 also when
     * the user group does not exist. Needs organization:user-groups:manage.
     */
    fun delete(userGroupId: String): CompletableFuture<Void?> =
        delete(userGroupId, UserGroupDeleteParams.none())

    /** @see delete */
    fun delete(
        userGroupId: String,
        params: UserGroupDeleteParams = UserGroupDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see delete */
    fun delete(
        userGroupId: String,
        params: UserGroupDeleteParams = UserGroupDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(userGroupId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: UserGroupDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: UserGroupDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(userGroupId: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(userGroupId, UserGroupDeleteParams.none(), requestOptions)

    /**
     * A view of [UserGroupServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UserGroupServiceAsync.WithRawResponse

        fun members(): MemberServiceAsync.WithRawResponse

        fun accessPolicies(): AccessPolicyServiceAsync.WithRawResponse

        fun workspaces(): WorkspaceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/platform/orgs/current/user-groups`, but is
         * otherwise the same as [UserGroupServiceAsync.create].
         */
        fun create(params: UserGroupCreateParams): CompletableFuture<HttpResponseFor<UserGroup>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: UserGroupCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroup>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}`, but is otherwise the same as
         * [UserGroupServiceAsync.retrieve].
         */
        fun retrieve(userGroupId: String): CompletableFuture<HttpResponseFor<UserGroup>> =
            retrieve(userGroupId, UserGroupRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            userGroupId: String,
            params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroup>> =
            retrieve(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            userGroupId: String,
            params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<UserGroup>> =
            retrieve(userGroupId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: UserGroupRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroup>>

        /** @see retrieve */
        fun retrieve(
            params: UserGroupRetrieveParams
        ): CompletableFuture<HttpResponseFor<UserGroup>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UserGroup>> =
            retrieve(userGroupId, UserGroupRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}`, but is otherwise the same as
         * [UserGroupServiceAsync.update].
         */
        fun update(userGroupId: String): CompletableFuture<HttpResponseFor<UserGroup>> =
            update(userGroupId, UserGroupUpdateParams.none())

        /** @see update */
        fun update(
            userGroupId: String,
            params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroup>> =
            update(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see update */
        fun update(
            userGroupId: String,
            params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<UserGroup>> =
            update(userGroupId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: UserGroupUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroup>>

        /** @see update */
        fun update(params: UserGroupUpdateParams): CompletableFuture<HttpResponseFor<UserGroup>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UserGroup>> =
            update(userGroupId, UserGroupUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/orgs/current/user-groups`, but is
         * otherwise the same as [UserGroupServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<UserGroupListPageAsync>> =
            list(UserGroupListParams.none())

        /** @see list */
        fun list(
            params: UserGroupListParams = UserGroupListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserGroupListPageAsync>>

        /** @see list */
        fun list(
            params: UserGroupListParams = UserGroupListParams.none()
        ): CompletableFuture<HttpResponseFor<UserGroupListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<UserGroupListPageAsync>> =
            list(UserGroupListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}`, but is otherwise the same as
         * [UserGroupServiceAsync.delete].
         */
        fun delete(userGroupId: String): CompletableFuture<HttpResponse> =
            delete(userGroupId, UserGroupDeleteParams.none())

        /** @see delete */
        fun delete(
            userGroupId: String,
            params: UserGroupDeleteParams = UserGroupDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see delete */
        fun delete(
            userGroupId: String,
            params: UserGroupDeleteParams = UserGroupDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(userGroupId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: UserGroupDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: UserGroupDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            delete(userGroupId, UserGroupDeleteParams.none(), requestOptions)
    }
}
