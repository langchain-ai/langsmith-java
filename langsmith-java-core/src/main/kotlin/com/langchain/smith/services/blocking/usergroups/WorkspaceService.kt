// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.usergroups

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.usergroups.workspaces.UserGroupWorkspaceGrant
import com.langchain.smith.models.usergroups.workspaces.WorkspaceCreateParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceDeleteParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceListPage
import com.langchain.smith.models.usergroups.workspaces.WorkspaceListParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceRetrieveParams
import com.langchain.smith.models.usergroups.workspaces.WorkspaceUpdateParams
import java.util.function.Consumer

interface WorkspaceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WorkspaceService

    /**
     * Gives an organization-wide user group a role in a workspace. User Group members who are
     * members of the workspace get the role's permissions there, and their workspace identities are
     * recorded as the user group's members in the workspace. The grant also creates the user
     * group's workspace scoped user group in the workspace, named after the user group and the
     * workspace id, with no members or access policies. A user group has at most one grant per
     * workspace. A workspace scoped user group's grant is set when it is created, so it cannot be
     * granted. Needs organization:user-groups:manage-grants.
     */
    fun create(userGroupId: String, params: WorkspaceCreateParams): UserGroupWorkspaceGrant =
        create(userGroupId, params, RequestOptions.none())

    /** @see create */
    fun create(
        userGroupId: String,
        params: WorkspaceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupWorkspaceGrant =
        create(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see create */
    fun create(params: WorkspaceCreateParams): UserGroupWorkspaceGrant =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: WorkspaceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupWorkspaceGrant

    /**
     * Gets an organization-wide user group's grant in one workspace. A workspace scoped user group
     * returns 400, since its access to its own workspace is set when it is created. Needs
     * organization:user-groups:read, or workspaces:user-groups:read in the workspace.
     */
    fun retrieve(workspaceId: String, params: WorkspaceRetrieveParams): UserGroupWorkspaceGrant =
        retrieve(workspaceId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        workspaceId: String,
        params: WorkspaceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupWorkspaceGrant =
        retrieve(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: WorkspaceRetrieveParams): UserGroupWorkspaceGrant =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: WorkspaceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupWorkspaceGrant

    /**
     * Changes an organization-wide user group's role in a workspace it has access to. User Group
     * members get the new role's permissions there in place of the old role's. Access policies
     * attached to the user group for the workspace stay attached. Needs
     * organization:user-groups:manage-grants.
     */
    fun update(workspaceId: String, params: WorkspaceUpdateParams): UserGroupWorkspaceGrant =
        update(workspaceId, params, RequestOptions.none())

    /** @see update */
    fun update(
        workspaceId: String,
        params: WorkspaceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupWorkspaceGrant =
        update(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see update */
    fun update(params: WorkspaceUpdateParams): UserGroupWorkspaceGrant =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: WorkspaceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserGroupWorkspaceGrant

    /**
     * Lists the workspaces an organization-wide user group has access to and its role in each. A
     * workspace scoped user group returns 400, since its access to its own workspace is set when it
     * is created. A page carries next_cursor, which is the value to send back as cursor for the
     * next page, and null once the last page has been read. A cursor this endpoint did not issue
     * for this user group starts again at the first page. Needs organization:user-groups:read.
     */
    fun list(userGroupId: String): WorkspaceListPage = list(userGroupId, WorkspaceListParams.none())

    /** @see list */
    fun list(
        userGroupId: String,
        params: WorkspaceListParams = WorkspaceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceListPage = list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see list */
    fun list(
        userGroupId: String,
        params: WorkspaceListParams = WorkspaceListParams.none(),
    ): WorkspaceListPage = list(userGroupId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: WorkspaceListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceListPage

    /** @see list */
    fun list(params: WorkspaceListParams): WorkspaceListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(userGroupId: String, requestOptions: RequestOptions): WorkspaceListPage =
        list(userGroupId, WorkspaceListParams.none(), requestOptions)

    /**
     * Removes an organization-wide user group's grant in a workspace. This also detaches the user
     * group's access policies attached for that workspace and deletes the user group's workspace
     * scoped user group there. Policies attached for every workspace stay. Returns 204 also when
     * the user group had no access to the workspace. Needs organization:user-groups:manage-grants.
     */
    fun delete(workspaceId: String, params: WorkspaceDeleteParams) =
        delete(workspaceId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        workspaceId: String,
        params: WorkspaceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see delete */
    fun delete(params: WorkspaceDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: WorkspaceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** A view of [WorkspaceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): WorkspaceService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/workspaces`, but is otherwise
         * the same as [WorkspaceService.create].
         */
        @MustBeClosed
        fun create(
            userGroupId: String,
            params: WorkspaceCreateParams,
        ): HttpResponseFor<UserGroupWorkspaceGrant> =
            create(userGroupId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            userGroupId: String,
            params: WorkspaceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupWorkspaceGrant> =
            create(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: WorkspaceCreateParams): HttpResponseFor<UserGroupWorkspaceGrant> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: WorkspaceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupWorkspaceGrant>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/workspaces/{workspace_id}`, but
         * is otherwise the same as [WorkspaceService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            workspaceId: String,
            params: WorkspaceRetrieveParams,
        ): HttpResponseFor<UserGroupWorkspaceGrant> =
            retrieve(workspaceId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            workspaceId: String,
            params: WorkspaceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupWorkspaceGrant> =
            retrieve(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: WorkspaceRetrieveParams): HttpResponseFor<UserGroupWorkspaceGrant> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: WorkspaceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupWorkspaceGrant>

        /**
         * Returns a raw HTTP response for `patch
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/workspaces/{workspace_id}`, but
         * is otherwise the same as [WorkspaceService.update].
         */
        @MustBeClosed
        fun update(
            workspaceId: String,
            params: WorkspaceUpdateParams,
        ): HttpResponseFor<UserGroupWorkspaceGrant> =
            update(workspaceId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            workspaceId: String,
            params: WorkspaceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupWorkspaceGrant> =
            update(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: WorkspaceUpdateParams): HttpResponseFor<UserGroupWorkspaceGrant> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: WorkspaceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserGroupWorkspaceGrant>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/workspaces`, but is otherwise
         * the same as [WorkspaceService.list].
         */
        @MustBeClosed
        fun list(userGroupId: String): HttpResponseFor<WorkspaceListPage> =
            list(userGroupId, WorkspaceListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            userGroupId: String,
            params: WorkspaceListParams = WorkspaceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceListPage> =
            list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            userGroupId: String,
            params: WorkspaceListParams = WorkspaceListParams.none(),
        ): HttpResponseFor<WorkspaceListPage> = list(userGroupId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: WorkspaceListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: WorkspaceListParams): HttpResponseFor<WorkspaceListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<WorkspaceListPage> =
            list(userGroupId, WorkspaceListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/workspaces/{workspace_id}`, but
         * is otherwise the same as [WorkspaceService.delete].
         */
        @MustBeClosed
        fun delete(workspaceId: String, params: WorkspaceDeleteParams): HttpResponse =
            delete(workspaceId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            workspaceId: String,
            params: WorkspaceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse =
            delete(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: WorkspaceDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: WorkspaceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
