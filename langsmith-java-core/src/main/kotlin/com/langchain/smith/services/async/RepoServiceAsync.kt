// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.repos.CreateRepoResponse
import com.langchain.smith.models.repos.GetRepoResponse
import com.langchain.smith.models.repos.RepoCreateParams
import com.langchain.smith.models.repos.RepoDeleteParams
import com.langchain.smith.models.repos.RepoDeleteResponse
import com.langchain.smith.models.repos.RepoListPageAsync
import com.langchain.smith.models.repos.RepoListParams
import com.langchain.smith.models.repos.RepoRetrieveParams
import com.langchain.smith.models.repos.RepoUpdateParams
import com.langchain.smith.services.async.repos.DirectoryServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface RepoServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoServiceAsync

    fun directories(): DirectoryServiceAsync

    /**
     * Create an empty repo in the current workspace.
     *
     * Push content to it with a commit. Returns 409 when the workspace already has a repo with the
     * same handle.
     */
    fun create(params: RepoCreateParams): CompletableFuture<CreateRepoResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: RepoCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CreateRepoResponse>

    /** Get a repo by owner and handle, with its likes, downloads and latest commit hash. */
    fun retrieve(repo: String, params: RepoRetrieveParams): CompletableFuture<GetRepoResponse> =
        retrieve(repo, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        repo: String,
        params: RepoRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetRepoResponse> =
        retrieve(params.toBuilder().repo(repo).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: RepoRetrieveParams): CompletableFuture<GetRepoResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: RepoRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetRepoResponse>

    /**
     * Update a repo's description, readme, tags, visibility, archive state or restricted mode.
     *
     * Only the fields sent change; send at least one. Only repos in the current workspace can be
     * updated.
     */
    fun update(repo: String, params: RepoUpdateParams): CompletableFuture<GetRepoResponse> =
        update(repo, params, RequestOptions.none())

    /** @see update */
    fun update(
        repo: String,
        params: RepoUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetRepoResponse> =
        update(params.toBuilder().repo(repo).build(), requestOptions)

    /** @see update */
    fun update(params: RepoUpdateParams): CompletableFuture<GetRepoResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: RepoUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetRepoResponse>

    /**
     * List the prompt, file, agent and skill repos the caller can read: the current workspace's
     * repos and public repos, sorted by likes by default. Only prompt repos are returned unless
     * repo_types is set, and archived repos are hidden unless is_archived is set.
     */
    fun list(): CompletableFuture<RepoListPageAsync> = list(RepoListParams.none())

    /** @see list */
    fun list(
        params: RepoListParams = RepoListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoListPageAsync>

    /** @see list */
    fun list(params: RepoListParams = RepoListParams.none()): CompletableFuture<RepoListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<RepoListPageAsync> =
        list(RepoListParams.none(), requestOptions)

    /**
     * Delete a repo with all its commits and tags.
     *
     * Deleting a repo that does not exist succeeds. In restricted mode only the repo's owners can
     * delete it.
     */
    fun delete(repo: String, params: RepoDeleteParams): CompletableFuture<RepoDeleteResponse> =
        delete(repo, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        repo: String,
        params: RepoDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoDeleteResponse> =
        delete(params.toBuilder().repo(repo).build(), requestOptions)

    /** @see delete */
    fun delete(params: RepoDeleteParams): CompletableFuture<RepoDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: RepoDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoDeleteResponse>

    /** A view of [RepoServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoServiceAsync.WithRawResponse

        fun directories(): DirectoryServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/repos`, but is otherwise the same as
         * [RepoServiceAsync.create].
         */
        fun create(
            params: RepoCreateParams
        ): CompletableFuture<HttpResponseFor<CreateRepoResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: RepoCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CreateRepoResponse>>

        /**
         * Returns a raw HTTP response for `get /api/v1/repos/{owner}/{repo}`, but is otherwise the
         * same as [RepoServiceAsync.retrieve].
         */
        fun retrieve(
            repo: String,
            params: RepoRetrieveParams,
        ): CompletableFuture<HttpResponseFor<GetRepoResponse>> =
            retrieve(repo, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            repo: String,
            params: RepoRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetRepoResponse>> =
            retrieve(params.toBuilder().repo(repo).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: RepoRetrieveParams
        ): CompletableFuture<HttpResponseFor<GetRepoResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: RepoRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetRepoResponse>>

        /**
         * Returns a raw HTTP response for `patch /api/v1/repos/{owner}/{repo}`, but is otherwise
         * the same as [RepoServiceAsync.update].
         */
        fun update(
            repo: String,
            params: RepoUpdateParams,
        ): CompletableFuture<HttpResponseFor<GetRepoResponse>> =
            update(repo, params, RequestOptions.none())

        /** @see update */
        fun update(
            repo: String,
            params: RepoUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetRepoResponse>> =
            update(params.toBuilder().repo(repo).build(), requestOptions)

        /** @see update */
        fun update(params: RepoUpdateParams): CompletableFuture<HttpResponseFor<GetRepoResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: RepoUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetRepoResponse>>

        /**
         * Returns a raw HTTP response for `get /api/v1/repos`, but is otherwise the same as
         * [RepoServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<RepoListPageAsync>> =
            list(RepoListParams.none())

        /** @see list */
        fun list(
            params: RepoListParams = RepoListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoListPageAsync>>

        /** @see list */
        fun list(
            params: RepoListParams = RepoListParams.none()
        ): CompletableFuture<HttpResponseFor<RepoListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<RepoListPageAsync>> =
            list(RepoListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v1/repos/{owner}/{repo}`, but is otherwise
         * the same as [RepoServiceAsync.delete].
         */
        fun delete(
            repo: String,
            params: RepoDeleteParams,
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>> =
            delete(repo, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            repo: String,
            params: RepoDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>> =
            delete(params.toBuilder().repo(repo).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: RepoDeleteParams
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: RepoDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>>
    }
}
