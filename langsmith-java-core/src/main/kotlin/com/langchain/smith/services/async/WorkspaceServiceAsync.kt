// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.workspaces.WorkspaceCreateParams
import com.langchain.smith.models.workspaces.WorkspaceCreateResponse
import com.langchain.smith.models.workspaces.WorkspaceDeleteParams
import com.langchain.smith.models.workspaces.WorkspaceDeleteResponse
import com.langchain.smith.models.workspaces.WorkspaceListParams
import com.langchain.smith.models.workspaces.WorkspaceListResponse
import com.langchain.smith.models.workspaces.WorkspaceListV1Params
import com.langchain.smith.models.workspaces.WorkspaceListV1Response
import com.langchain.smith.models.workspaces.WorkspaceListV2PageAsync
import com.langchain.smith.models.workspaces.WorkspaceListV2Params
import com.langchain.smith.models.workspaces.WorkspaceRetrieveParams
import com.langchain.smith.models.workspaces.WorkspaceRetrieveResponse
import com.langchain.smith.models.workspaces.WorkspaceUpdateParams
import com.langchain.smith.models.workspaces.WorkspaceUpdateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface WorkspaceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): WorkspaceServiceAsync

    /** Create a new workspace. */
    fun create(params: WorkspaceCreateParams): CompletableFuture<WorkspaceCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: WorkspaceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceCreateResponse>

    /** Get a single workspace by ID, scoped to the current org and identity. */
    fun retrieve(workspaceId: String): CompletableFuture<WorkspaceRetrieveResponse> =
        retrieve(workspaceId, WorkspaceRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        workspaceId: String,
        params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceRetrieveResponse> =
        retrieve(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        workspaceId: String,
        params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
    ): CompletableFuture<WorkspaceRetrieveResponse> =
        retrieve(workspaceId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: WorkspaceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceRetrieveResponse>

    /** @see retrieve */
    fun retrieve(params: WorkspaceRetrieveParams): CompletableFuture<WorkspaceRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        workspaceId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<WorkspaceRetrieveResponse> =
        retrieve(workspaceId, WorkspaceRetrieveParams.none(), requestOptions)

    /**
     * Rename a workspace in the current organization.
     *
     * Requires the workspace settings manage permission. A name that is already taken returns 409.
     */
    fun update(
        workspaceId: String,
        params: WorkspaceUpdateParams,
    ): CompletableFuture<WorkspaceUpdateResponse> =
        update(workspaceId, params, RequestOptions.none())

    /** @see update */
    fun update(
        workspaceId: String,
        params: WorkspaceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceUpdateResponse> =
        update(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see update */
    fun update(params: WorkspaceUpdateParams): CompletableFuture<WorkspaceUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: WorkspaceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceUpdateResponse>

    /**
     * Delete a workspace and its data.
     *
     * Only the workspace the request is scoped to (the X-Tenant-Id header, or the API key's
     * workspace) can be deleted; any other ID returns 403. Requires the workspace delete
     * permission.
     */
    fun delete(workspaceId: String): CompletableFuture<WorkspaceDeleteResponse> =
        delete(workspaceId, WorkspaceDeleteParams.none())

    /** @see delete */
    fun delete(
        workspaceId: String,
        params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceDeleteResponse> =
        delete(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see delete */
    fun delete(
        workspaceId: String,
        params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
    ): CompletableFuture<WorkspaceDeleteResponse> =
        delete(workspaceId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: WorkspaceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceDeleteResponse>

    /** @see delete */
    fun delete(params: WorkspaceDeleteParams): CompletableFuture<WorkspaceDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        workspaceId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<WorkspaceDeleteResponse> =
        delete(workspaceId, WorkspaceDeleteParams.none(), requestOptions)

    /**
     * Get all workspaces visible to this auth in the current org. Does not create a new
     * workspace/org.
     *
     * Deprecated: use GET /api/v2/workspaces, which returns an object with items and next_cursor.
     * Pass next_cursor as cursor until it is null. The include_deleted option is supported on both
     * versions.
     */
    @Deprecated(
        "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
    )
    fun listV1(): CompletableFuture<List<WorkspaceListV1Response>> =
        listV1(WorkspaceListV1Params.none())

    /** @see listV1 */
    @Deprecated(
        "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
    )
    fun listV1(
        params: WorkspaceListV1Params = WorkspaceListV1Params.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<WorkspaceListV1Response>>

    /** @see listV1 */
    @Deprecated(
        "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
    )
    fun listV1(
        params: WorkspaceListV1Params = WorkspaceListV1Params.none()
    ): CompletableFuture<List<WorkspaceListV1Response>> = listV1(params, RequestOptions.none())

    /** @see listV1 */
    @Deprecated(
        "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
    )
    fun listV1(requestOptions: RequestOptions): CompletableFuture<List<WorkspaceListV1Response>> =
        listV1(WorkspaceListV1Params.none(), requestOptions)

    /**
     * List the workspaces in the current organization where the caller has a role, with the
     * caller's role and permissions in each. Workspaces are sorted by sort_by, then by id. Pass
     * next_cursor as cursor to retrieve the next page, keeping the other query parameters
     * unchanged. Pagination reflects the current workspaces on each request, rather than a
     * snapshot.
     */
    fun listV2(): CompletableFuture<WorkspaceListV2PageAsync> = listV2(WorkspaceListV2Params.none())

    /** @see listV2 */
    fun listV2(
        params: WorkspaceListV2Params = WorkspaceListV2Params.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<WorkspaceListV2PageAsync>

    /** @see listV2 */
    fun listV2(
        params: WorkspaceListV2Params = WorkspaceListV2Params.none()
    ): CompletableFuture<WorkspaceListV2PageAsync> = listV2(params, RequestOptions.none())

    /** @see listV2 */
    fun listV2(requestOptions: RequestOptions): CompletableFuture<WorkspaceListV2PageAsync> =
        listV2(WorkspaceListV2Params.none(), requestOptions)

    /**
     * Get all workspaces visible to this auth in the current org. Does not create a new
     * workspace/org.
     *
     * Deprecated: use GET /api/v2/workspaces, which returns an object with items and next_cursor.
     * Pass next_cursor as cursor until it is null. The include_deleted option is supported on both
     * versions.
     */
    fun list(): CompletableFuture<List<WorkspaceListResponse>> = list(WorkspaceListParams.none())

    /** @see list */
    fun list(
        params: WorkspaceListParams = WorkspaceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<WorkspaceListResponse>>

    /** @see list */
    fun list(
        params: WorkspaceListParams = WorkspaceListParams.none()
    ): CompletableFuture<List<WorkspaceListResponse>> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<List<WorkspaceListResponse>> =
        list(WorkspaceListParams.none(), requestOptions)

    /**
     * A view of [WorkspaceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WorkspaceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/workspaces`, but is otherwise the same as
         * [WorkspaceServiceAsync.create].
         */
        fun create(
            params: WorkspaceCreateParams
        ): CompletableFuture<HttpResponseFor<WorkspaceCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: WorkspaceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /api/v1/workspaces/{workspace_id}`, but is otherwise
         * the same as [WorkspaceServiceAsync.retrieve].
         */
        fun retrieve(
            workspaceId: String
        ): CompletableFuture<HttpResponseFor<WorkspaceRetrieveResponse>> =
            retrieve(workspaceId, WorkspaceRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            workspaceId: String,
            params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceRetrieveResponse>> =
            retrieve(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            workspaceId: String,
            params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceRetrieveResponse>> =
            retrieve(workspaceId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: WorkspaceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: WorkspaceRetrieveParams
        ): CompletableFuture<HttpResponseFor<WorkspaceRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            workspaceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<WorkspaceRetrieveResponse>> =
            retrieve(workspaceId, WorkspaceRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/v1/workspaces/{workspace_id}`, but is
         * otherwise the same as [WorkspaceServiceAsync.update].
         */
        fun update(
            workspaceId: String,
            params: WorkspaceUpdateParams,
        ): CompletableFuture<HttpResponseFor<WorkspaceUpdateResponse>> =
            update(workspaceId, params, RequestOptions.none())

        /** @see update */
        fun update(
            workspaceId: String,
            params: WorkspaceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceUpdateResponse>> =
            update(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see update */
        fun update(
            params: WorkspaceUpdateParams
        ): CompletableFuture<HttpResponseFor<WorkspaceUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: WorkspaceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceUpdateResponse>>

        /**
         * Returns a raw HTTP response for `delete /api/v1/workspaces/{workspace_id}`, but is
         * otherwise the same as [WorkspaceServiceAsync.delete].
         */
        fun delete(
            workspaceId: String
        ): CompletableFuture<HttpResponseFor<WorkspaceDeleteResponse>> =
            delete(workspaceId, WorkspaceDeleteParams.none())

        /** @see delete */
        fun delete(
            workspaceId: String,
            params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceDeleteResponse>> =
            delete(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see delete */
        fun delete(
            workspaceId: String,
            params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceDeleteResponse>> =
            delete(workspaceId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: WorkspaceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceDeleteResponse>>

        /** @see delete */
        fun delete(
            params: WorkspaceDeleteParams
        ): CompletableFuture<HttpResponseFor<WorkspaceDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            workspaceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<WorkspaceDeleteResponse>> =
            delete(workspaceId, WorkspaceDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/workspaces`, but is otherwise the same as
         * [WorkspaceServiceAsync.listV1].
         */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        fun listV1(): CompletableFuture<HttpResponseFor<List<WorkspaceListV1Response>>> =
            listV1(WorkspaceListV1Params.none())

        /** @see listV1 */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        fun listV1(
            params: WorkspaceListV1Params = WorkspaceListV1Params.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<WorkspaceListV1Response>>>

        /** @see listV1 */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        fun listV1(
            params: WorkspaceListV1Params = WorkspaceListV1Params.none()
        ): CompletableFuture<HttpResponseFor<List<WorkspaceListV1Response>>> =
            listV1(params, RequestOptions.none())

        /** @see listV1 */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        fun listV1(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<List<WorkspaceListV1Response>>> =
            listV1(WorkspaceListV1Params.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/workspaces`, but is otherwise the same as
         * [WorkspaceServiceAsync.listV2].
         */
        fun listV2(): CompletableFuture<HttpResponseFor<WorkspaceListV2PageAsync>> =
            listV2(WorkspaceListV2Params.none())

        /** @see listV2 */
        fun listV2(
            params: WorkspaceListV2Params = WorkspaceListV2Params.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<WorkspaceListV2PageAsync>>

        /** @see listV2 */
        fun listV2(
            params: WorkspaceListV2Params = WorkspaceListV2Params.none()
        ): CompletableFuture<HttpResponseFor<WorkspaceListV2PageAsync>> =
            listV2(params, RequestOptions.none())

        /** @see listV2 */
        fun listV2(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<WorkspaceListV2PageAsync>> =
            listV2(WorkspaceListV2Params.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/workspaces`, but is otherwise the same as
         * [WorkspaceServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<List<WorkspaceListResponse>>> =
            list(WorkspaceListParams.none())

        /** @see list */
        fun list(
            params: WorkspaceListParams = WorkspaceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<WorkspaceListResponse>>>

        /** @see list */
        fun list(
            params: WorkspaceListParams = WorkspaceListParams.none()
        ): CompletableFuture<HttpResponseFor<List<WorkspaceListResponse>>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<List<WorkspaceListResponse>>> =
            list(WorkspaceListParams.none(), requestOptions)
    }
}
