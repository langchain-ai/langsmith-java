// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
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
import com.langchain.smith.models.workspaces.WorkspaceListV2Page
import com.langchain.smith.models.workspaces.WorkspaceListV2Params
import com.langchain.smith.models.workspaces.WorkspaceRetrieveParams
import com.langchain.smith.models.workspaces.WorkspaceRetrieveResponse
import com.langchain.smith.models.workspaces.WorkspaceUpdateParams
import com.langchain.smith.models.workspaces.WorkspaceUpdateResponse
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

    /** Create a new workspace. */
    fun create(params: WorkspaceCreateParams): WorkspaceCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: WorkspaceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceCreateResponse

    /** Get a single workspace by ID, scoped to the current org and identity. */
    fun retrieve(workspaceId: String): WorkspaceRetrieveResponse =
        retrieve(workspaceId, WorkspaceRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        workspaceId: String,
        params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceRetrieveResponse =
        retrieve(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        workspaceId: String,
        params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
    ): WorkspaceRetrieveResponse = retrieve(workspaceId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: WorkspaceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceRetrieveResponse

    /** @see retrieve */
    fun retrieve(params: WorkspaceRetrieveParams): WorkspaceRetrieveResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(workspaceId: String, requestOptions: RequestOptions): WorkspaceRetrieveResponse =
        retrieve(workspaceId, WorkspaceRetrieveParams.none(), requestOptions)

    /**
     * Rename a workspace in the current organization.
     *
     * Requires the workspace settings manage permission. A name that is already taken returns 409.
     */
    fun update(workspaceId: String, params: WorkspaceUpdateParams): WorkspaceUpdateResponse =
        update(workspaceId, params, RequestOptions.none())

    /** @see update */
    fun update(
        workspaceId: String,
        params: WorkspaceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceUpdateResponse =
        update(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see update */
    fun update(params: WorkspaceUpdateParams): WorkspaceUpdateResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: WorkspaceUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceUpdateResponse

    /**
     * Delete a workspace and its data.
     *
     * Only the workspace the request is scoped to (the X-Tenant-Id header, or the API key's
     * workspace) can be deleted; any other ID returns 403. Requires the workspace delete
     * permission.
     */
    fun delete(workspaceId: String): WorkspaceDeleteResponse =
        delete(workspaceId, WorkspaceDeleteParams.none())

    /** @see delete */
    fun delete(
        workspaceId: String,
        params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceDeleteResponse =
        delete(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

    /** @see delete */
    fun delete(
        workspaceId: String,
        params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
    ): WorkspaceDeleteResponse = delete(workspaceId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: WorkspaceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceDeleteResponse

    /** @see delete */
    fun delete(params: WorkspaceDeleteParams): WorkspaceDeleteResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(workspaceId: String, requestOptions: RequestOptions): WorkspaceDeleteResponse =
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
    fun listV1(): List<WorkspaceListV1Response> = listV1(WorkspaceListV1Params.none())

    /** @see listV1 */
    @Deprecated(
        "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
    )
    fun listV1(
        params: WorkspaceListV1Params = WorkspaceListV1Params.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<WorkspaceListV1Response>

    /** @see listV1 */
    @Deprecated(
        "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
    )
    fun listV1(
        params: WorkspaceListV1Params = WorkspaceListV1Params.none()
    ): List<WorkspaceListV1Response> = listV1(params, RequestOptions.none())

    /** @see listV1 */
    @Deprecated(
        "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
    )
    fun listV1(requestOptions: RequestOptions): List<WorkspaceListV1Response> =
        listV1(WorkspaceListV1Params.none(), requestOptions)

    /**
     * List the workspaces in the current organization where the caller has a role, with the
     * caller's role and permissions in each. Workspaces are sorted by sort_by, then by id. Pass
     * next_cursor as cursor to retrieve the next page, keeping the other query parameters
     * unchanged. Pagination reflects the current workspaces on each request, rather than a
     * snapshot.
     */
    fun listV2(): WorkspaceListV2Page = listV2(WorkspaceListV2Params.none())

    /** @see listV2 */
    fun listV2(
        params: WorkspaceListV2Params = WorkspaceListV2Params.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): WorkspaceListV2Page

    /** @see listV2 */
    fun listV2(params: WorkspaceListV2Params = WorkspaceListV2Params.none()): WorkspaceListV2Page =
        listV2(params, RequestOptions.none())

    /** @see listV2 */
    fun listV2(requestOptions: RequestOptions): WorkspaceListV2Page =
        listV2(WorkspaceListV2Params.none(), requestOptions)

    /**
     * Get all workspaces visible to this auth in the current org. Does not create a new
     * workspace/org.
     *
     * Deprecated: use GET /api/v2/workspaces, which returns an object with items and next_cursor.
     * Pass next_cursor as cursor until it is null. The include_deleted option is supported on both
     * versions.
     */
    fun list(): List<WorkspaceListResponse> = list(WorkspaceListParams.none())

    /** @see list */
    fun list(
        params: WorkspaceListParams = WorkspaceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<WorkspaceListResponse>

    /** @see list */
    fun list(
        params: WorkspaceListParams = WorkspaceListParams.none()
    ): List<WorkspaceListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): List<WorkspaceListResponse> =
        list(WorkspaceListParams.none(), requestOptions)

    /** A view of [WorkspaceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): WorkspaceService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/workspaces`, but is otherwise the same as
         * [WorkspaceService.create].
         */
        @MustBeClosed
        fun create(params: WorkspaceCreateParams): HttpResponseFor<WorkspaceCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: WorkspaceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceCreateResponse>

        /**
         * Returns a raw HTTP response for `get /api/v1/workspaces/{workspace_id}`, but is otherwise
         * the same as [WorkspaceService.retrieve].
         */
        @MustBeClosed
        fun retrieve(workspaceId: String): HttpResponseFor<WorkspaceRetrieveResponse> =
            retrieve(workspaceId, WorkspaceRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            workspaceId: String,
            params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceRetrieveResponse> =
            retrieve(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            workspaceId: String,
            params: WorkspaceRetrieveParams = WorkspaceRetrieveParams.none(),
        ): HttpResponseFor<WorkspaceRetrieveResponse> =
            retrieve(workspaceId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: WorkspaceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: WorkspaceRetrieveParams): HttpResponseFor<WorkspaceRetrieveResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            workspaceId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<WorkspaceRetrieveResponse> =
            retrieve(workspaceId, WorkspaceRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/v1/workspaces/{workspace_id}`, but is
         * otherwise the same as [WorkspaceService.update].
         */
        @MustBeClosed
        fun update(
            workspaceId: String,
            params: WorkspaceUpdateParams,
        ): HttpResponseFor<WorkspaceUpdateResponse> =
            update(workspaceId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            workspaceId: String,
            params: WorkspaceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceUpdateResponse> =
            update(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: WorkspaceUpdateParams): HttpResponseFor<WorkspaceUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: WorkspaceUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceUpdateResponse>

        /**
         * Returns a raw HTTP response for `delete /api/v1/workspaces/{workspace_id}`, but is
         * otherwise the same as [WorkspaceService.delete].
         */
        @MustBeClosed
        fun delete(workspaceId: String): HttpResponseFor<WorkspaceDeleteResponse> =
            delete(workspaceId, WorkspaceDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            workspaceId: String,
            params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceDeleteResponse> =
            delete(params.toBuilder().workspaceId(workspaceId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            workspaceId: String,
            params: WorkspaceDeleteParams = WorkspaceDeleteParams.none(),
        ): HttpResponseFor<WorkspaceDeleteResponse> =
            delete(workspaceId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: WorkspaceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceDeleteResponse>

        /** @see delete */
        @MustBeClosed
        fun delete(params: WorkspaceDeleteParams): HttpResponseFor<WorkspaceDeleteResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            workspaceId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<WorkspaceDeleteResponse> =
            delete(workspaceId, WorkspaceDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/workspaces`, but is otherwise the same as
         * [WorkspaceService.listV1].
         */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        @MustBeClosed
        fun listV1(): HttpResponseFor<List<WorkspaceListV1Response>> =
            listV1(WorkspaceListV1Params.none())

        /** @see listV1 */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        @MustBeClosed
        fun listV1(
            params: WorkspaceListV1Params = WorkspaceListV1Params.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<WorkspaceListV1Response>>

        /** @see listV1 */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        @MustBeClosed
        fun listV1(
            params: WorkspaceListV1Params = WorkspaceListV1Params.none()
        ): HttpResponseFor<List<WorkspaceListV1Response>> = listV1(params, RequestOptions.none())

        /** @see listV1 */
        @Deprecated(
            "Deprecated: use listV2 instead, which calls GET /api/v2/workspaces and pages with a cursor. The v1 endpoint is scheduled for removal on May 31, 2027."
        )
        @MustBeClosed
        fun listV1(requestOptions: RequestOptions): HttpResponseFor<List<WorkspaceListV1Response>> =
            listV1(WorkspaceListV1Params.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/workspaces`, but is otherwise the same as
         * [WorkspaceService.listV2].
         */
        @MustBeClosed
        fun listV2(): HttpResponseFor<WorkspaceListV2Page> = listV2(WorkspaceListV2Params.none())

        /** @see listV2 */
        @MustBeClosed
        fun listV2(
            params: WorkspaceListV2Params = WorkspaceListV2Params.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<WorkspaceListV2Page>

        /** @see listV2 */
        @MustBeClosed
        fun listV2(
            params: WorkspaceListV2Params = WorkspaceListV2Params.none()
        ): HttpResponseFor<WorkspaceListV2Page> = listV2(params, RequestOptions.none())

        /** @see listV2 */
        @MustBeClosed
        fun listV2(requestOptions: RequestOptions): HttpResponseFor<WorkspaceListV2Page> =
            listV2(WorkspaceListV2Params.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v1/workspaces`, but is otherwise the same as
         * [WorkspaceService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<List<WorkspaceListResponse>> = list(WorkspaceListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: WorkspaceListParams = WorkspaceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<WorkspaceListResponse>>

        /** @see list */
        @MustBeClosed
        fun list(
            params: WorkspaceListParams = WorkspaceListParams.none()
        ): HttpResponseFor<List<WorkspaceListResponse>> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<List<WorkspaceListResponse>> =
            list(WorkspaceListParams.none(), requestOptions)
    }
}
