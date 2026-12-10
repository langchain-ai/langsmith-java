// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.usergroups.UserGroup
import com.langchain.smith.models.usergroups.UserGroupCreateParams
import com.langchain.smith.models.usergroups.UserGroupDeleteParams
import com.langchain.smith.models.usergroups.UserGroupListPage
import com.langchain.smith.models.usergroups.UserGroupListParams
import com.langchain.smith.models.usergroups.UserGroupRetrieveParams
import com.langchain.smith.models.usergroups.UserGroupUpdateParams
import com.langchain.smith.services.blocking.usergroups.AccessPolicyService
import com.langchain.smith.services.blocking.usergroups.MemberService
import com.langchain.smith.services.blocking.usergroups.WorkspaceService
import java.util.function.Consumer

interface UserGroupService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserGroupService

    fun members(): MemberService

    fun accessPolicies(): AccessPolicyService

    fun workspaces(): WorkspaceService

    /**
     * Creates an organization-wide user group. Needs organization:user-groups:manage. Workspace
     * scoped user groups are not created here: granting an organization-wide user group access to a
     * workspace creates its workspace scoped user group there, so workspace_id and
     * parent_user_group_id return 400.
     */
    fun create(params: UserGroupCreateParams): UserGroup = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: UserGroupCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroup

    /**
     * Gets one user group in the organization. An organization scoped user group needs
     * organization:user-groups:read. A workspace scoped user group needs
     * workspaces:user-groups:read in its workspace.
     */
    fun retrieve(userGroupId: String): UserGroup =
        retrieve(userGroupId, UserGroupRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        userGroupId: String,
        params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroup = retrieve(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        userGroupId: String,
        params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
    ): UserGroup = retrieve(userGroupId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: UserGroupRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroup

    /** @see retrieve */
    fun retrieve(params: UserGroupRetrieveParams): UserGroup =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(userGroupId: String, requestOptions: RequestOptions): UserGroup =
        retrieve(userGroupId, UserGroupRetrieveParams.none(), requestOptions)

    /**
     * Renames an organization-wide user group or changes its description or IdP group mapping.
     * Omitted fields are left unchanged, and a null description or idp_group_name clears it.
     * idp_sync_enabled needs an IdP group. A workspace scoped user group returns 400: its workspace
     * grant creates and deletes it. Needs organization:user-groups:manage.
     */
    fun update(userGroupId: String): UserGroup = update(userGroupId, UserGroupUpdateParams.none())

    /** @see update */
    fun update(
        userGroupId: String,
        params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroup = update(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see update */
    fun update(
        userGroupId: String,
        params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
    ): UserGroup = update(userGroupId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UserGroupUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroup

    /** @see update */
    fun update(params: UserGroupUpdateParams): UserGroup = update(params, RequestOptions.none())

    /** @see update */
    fun update(userGroupId: String, requestOptions: RequestOptions): UserGroup =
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
    fun list(): UserGroupListPage = list(UserGroupListParams.none())

    /** @see list */
    fun list(
        params: UserGroupListParams = UserGroupListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupListPage

    /** @see list */
    fun list(params: UserGroupListParams = UserGroupListParams.none()): UserGroupListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): UserGroupListPage =
        list(UserGroupListParams.none(), requestOptions)

    /**
     * Deletes an organization-wide user group with its members, workspace grants and access
     * policies, and the workspace scoped user groups under it. A workspace scoped user group
     * returns 400: removing its parent's grant in the workspace deletes it. Returns 204 also when
     * the user group does not exist. Needs organization:user-groups:manage.
     */
    fun delete(userGroupId: String) = delete(userGroupId, UserGroupDeleteParams.none())

    /** @see delete */
    fun delete(
        userGroupId: String,
        params: UserGroupDeleteParams = UserGroupDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see delete */
    fun delete(userGroupId: String, params: UserGroupDeleteParams = UserGroupDeleteParams.none()) =
        delete(userGroupId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: UserGroupDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(params: UserGroupDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(userGroupId: String, requestOptions: RequestOptions) =
        delete(userGroupId, UserGroupDeleteParams.none(), requestOptions)

    /** A view of [UserGroupService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserGroupService.WithRawResponse

        fun members(): MemberService.WithRawResponse

        fun accessPolicies(): AccessPolicyService.WithRawResponse

        fun workspaces(): WorkspaceService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/platform/orgs/current/user-groups`, but is
         * otherwise the same as [UserGroupService.create].
         */
        @MustBeClosed
        fun create(params: UserGroupCreateParams): HttpResponseFor<UserGroup> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: UserGroupCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroup>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}`, but is otherwise the same as
         * [UserGroupService.retrieve].
         */
        @MustBeClosed
        fun retrieve(userGroupId: String): HttpResponseFor<UserGroup> =
            retrieve(userGroupId, UserGroupRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            userGroupId: String,
            params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroup> =
            retrieve(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            userGroupId: String,
            params: UserGroupRetrieveParams = UserGroupRetrieveParams.none(),
        ): HttpResponseFor<UserGroup> = retrieve(userGroupId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: UserGroupRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroup>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: UserGroupRetrieveParams): HttpResponseFor<UserGroup> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserGroup> =
            retrieve(userGroupId, UserGroupRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}`, but is otherwise the same as
         * [UserGroupService.update].
         */
        @MustBeClosed
        fun update(userGroupId: String): HttpResponseFor<UserGroup> =
            update(userGroupId, UserGroupUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            userGroupId: String,
            params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroup> =
            update(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            userGroupId: String,
            params: UserGroupUpdateParams = UserGroupUpdateParams.none(),
        ): HttpResponseFor<UserGroup> = update(userGroupId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: UserGroupUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroup>

        /** @see update */
        @MustBeClosed
        fun update(params: UserGroupUpdateParams): HttpResponseFor<UserGroup> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UserGroup> =
            update(userGroupId, UserGroupUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/orgs/current/user-groups`, but is
         * otherwise the same as [UserGroupService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<UserGroupListPage> = list(UserGroupListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: UserGroupListParams = UserGroupListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: UserGroupListParams = UserGroupListParams.none()
        ): HttpResponseFor<UserGroupListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<UserGroupListPage> =
            list(UserGroupListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}`, but is otherwise the same as
         * [UserGroupService.delete].
         */
        @MustBeClosed
        fun delete(userGroupId: String): HttpResponse =
            delete(userGroupId, UserGroupDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            userGroupId: String,
            params: UserGroupDeleteParams = UserGroupDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            delete(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            userGroupId: String,
            params: UserGroupDeleteParams = UserGroupDeleteParams.none(),
        ): HttpResponse = delete(userGroupId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: UserGroupDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: UserGroupDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(userGroupId: String, requestOptions: RequestOptions): HttpResponse =
            delete(userGroupId, UserGroupDeleteParams.none(), requestOptions)
    }
}
