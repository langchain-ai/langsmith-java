// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.usergroups

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.usergroups.members.MemberAddParams
import com.langchain.smith.models.usergroups.members.MemberAddResponse
import com.langchain.smith.models.usergroups.members.MemberDeleteParams
import com.langchain.smith.models.usergroups.members.MemberListPageAsync
import com.langchain.smith.models.usergroups.members.MemberListParams
import com.langchain.smith.models.usergroups.members.MemberListWorkspacePageAsync
import com.langchain.smith.models.usergroups.members.MemberListWorkspaceParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface MemberServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MemberServiceAsync

    /**
     * Lists the members of a user group. A page carries next_cursor, which is the value to send
     * back as cursor for the next page, and null once the last page has been read. A cursor this
     * endpoint did not issue for this user group starts again at the first page. An organization
     * scoped user group needs organization:user-groups:read. A workspace scoped user group needs
     * workspaces:user-groups:read in its workspace.
     */
    fun list(userGroupId: String): CompletableFuture<MemberListPageAsync> =
        list(userGroupId, MemberListParams.none())

    /** @see list */
    fun list(
        userGroupId: String,
        params: MemberListParams = MemberListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberListPageAsync> =
        list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see list */
    fun list(
        userGroupId: String,
        params: MemberListParams = MemberListParams.none(),
    ): CompletableFuture<MemberListPageAsync> = list(userGroupId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: MemberListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberListPageAsync>

    /** @see list */
    fun list(params: MemberListParams): CompletableFuture<MemberListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        userGroupId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<MemberListPageAsync> =
        list(userGroupId, MemberListParams.none(), requestOptions)

    /**
     * Removes an organization member from a user group, along with the workspace identities the
     * user group recorded for them. Returns 204 also when the identity was not a member. Needs the
     * same permissions as adding members.
     */
    fun delete(identityId: String, params: MemberDeleteParams): CompletableFuture<Void?> =
        delete(identityId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        identityId: String,
        params: MemberDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().identityId(identityId).build(), requestOptions)

    /** @see delete */
    fun delete(params: MemberDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: MemberDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * Adds organization members to a user group and returns a status for each identity: CREATED
     * when it was added, UNCHANGED when it was already a member, and FAILED when it is not an
     * organization identity in this organization. A workspace scoped user group only takes people
     * who are members of its workspace, and also records their workspace identity. An organization
     * scoped user group records each person's workspace identity in every workspace it is granted
     * into. The other identities are still added. A workspace scoped user group needs
     * workspaces:user-groups:manage-members in its workspace, and an organization scoped user group
     * needs organization:user-groups:manage-members.
     */
    fun add(userGroupId: String, params: MemberAddParams): CompletableFuture<MemberAddResponse> =
        add(userGroupId, params, RequestOptions.none())

    /** @see add */
    fun add(
        userGroupId: String,
        params: MemberAddParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberAddResponse> =
        add(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see add */
    fun add(params: MemberAddParams): CompletableFuture<MemberAddResponse> =
        add(params, RequestOptions.none())

    /** @see add */
    fun add(
        params: MemberAddParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberAddResponse>

    /**
     * Lists the workspace identities of a workspace scoped user group's members. A page carries
     * next_cursor, which is the value to send back as cursor for the next page, and null once the
     * last page has been read. A cursor this endpoint did not issue for this user group starts
     * again at the first page. Needs workspaces:user-groups:read in the user group's workspace.
     */
    fun listWorkspace(userGroupId: String): CompletableFuture<MemberListWorkspacePageAsync> =
        listWorkspace(userGroupId, MemberListWorkspaceParams.none())

    /** @see listWorkspace */
    fun listWorkspace(
        userGroupId: String,
        params: MemberListWorkspaceParams = MemberListWorkspaceParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberListWorkspacePageAsync> =
        listWorkspace(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

    /** @see listWorkspace */
    fun listWorkspace(
        userGroupId: String,
        params: MemberListWorkspaceParams = MemberListWorkspaceParams.none(),
    ): CompletableFuture<MemberListWorkspacePageAsync> =
        listWorkspace(userGroupId, params, RequestOptions.none())

    /** @see listWorkspace */
    fun listWorkspace(
        params: MemberListWorkspaceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberListWorkspacePageAsync>

    /** @see listWorkspace */
    fun listWorkspace(
        params: MemberListWorkspaceParams
    ): CompletableFuture<MemberListWorkspacePageAsync> =
        listWorkspace(params, RequestOptions.none())

    /** @see listWorkspace */
    fun listWorkspace(
        userGroupId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<MemberListWorkspacePageAsync> =
        listWorkspace(userGroupId, MemberListWorkspaceParams.none(), requestOptions)

    /**
     * A view of [MemberServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MemberServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/members`, but is otherwise the
         * same as [MemberServiceAsync.list].
         */
        fun list(userGroupId: String): CompletableFuture<HttpResponseFor<MemberListPageAsync>> =
            list(userGroupId, MemberListParams.none())

        /** @see list */
        fun list(
            userGroupId: String,
            params: MemberListParams = MemberListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberListPageAsync>> =
            list(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see list */
        fun list(
            userGroupId: String,
            params: MemberListParams = MemberListParams.none(),
        ): CompletableFuture<HttpResponseFor<MemberListPageAsync>> =
            list(userGroupId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: MemberListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberListPageAsync>>

        /** @see list */
        fun list(
            params: MemberListParams
        ): CompletableFuture<HttpResponseFor<MemberListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MemberListPageAsync>> =
            list(userGroupId, MemberListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/members/{identity_id}`, but is
         * otherwise the same as [MemberServiceAsync.delete].
         */
        fun delete(
            identityId: String,
            params: MemberDeleteParams,
        ): CompletableFuture<HttpResponse> = delete(identityId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            identityId: String,
            params: MemberDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().identityId(identityId).build(), requestOptions)

        /** @see delete */
        fun delete(params: MemberDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: MemberDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/members`, but is otherwise the
         * same as [MemberServiceAsync.add].
         */
        fun add(
            userGroupId: String,
            params: MemberAddParams,
        ): CompletableFuture<HttpResponseFor<MemberAddResponse>> =
            add(userGroupId, params, RequestOptions.none())

        /** @see add */
        fun add(
            userGroupId: String,
            params: MemberAddParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberAddResponse>> =
            add(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see add */
        fun add(params: MemberAddParams): CompletableFuture<HttpResponseFor<MemberAddResponse>> =
            add(params, RequestOptions.none())

        /** @see add */
        fun add(
            params: MemberAddParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberAddResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/orgs/current/user-groups/{user_group_id}/workspace-members`, but is
         * otherwise the same as [MemberServiceAsync.listWorkspace].
         */
        fun listWorkspace(
            userGroupId: String
        ): CompletableFuture<HttpResponseFor<MemberListWorkspacePageAsync>> =
            listWorkspace(userGroupId, MemberListWorkspaceParams.none())

        /** @see listWorkspace */
        fun listWorkspace(
            userGroupId: String,
            params: MemberListWorkspaceParams = MemberListWorkspaceParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberListWorkspacePageAsync>> =
            listWorkspace(params.toBuilder().userGroupId(userGroupId).build(), requestOptions)

        /** @see listWorkspace */
        fun listWorkspace(
            userGroupId: String,
            params: MemberListWorkspaceParams = MemberListWorkspaceParams.none(),
        ): CompletableFuture<HttpResponseFor<MemberListWorkspacePageAsync>> =
            listWorkspace(userGroupId, params, RequestOptions.none())

        /** @see listWorkspace */
        fun listWorkspace(
            params: MemberListWorkspaceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberListWorkspacePageAsync>>

        /** @see listWorkspace */
        fun listWorkspace(
            params: MemberListWorkspaceParams
        ): CompletableFuture<HttpResponseFor<MemberListWorkspacePageAsync>> =
            listWorkspace(params, RequestOptions.none())

        /** @see listWorkspace */
        fun listWorkspace(
            userGroupId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MemberListWorkspacePageAsync>> =
            listWorkspace(userGroupId, MemberListWorkspaceParams.none(), requestOptions)
    }
}
