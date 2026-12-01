// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.dataplanes.AwsDataPlaneCreateRequest
import com.langchain.smith.models.dataplanes.AzureDataPlaneCreateRequest
import com.langchain.smith.models.dataplanes.DataPlane
import com.langchain.smith.models.dataplanes.DataPlaneCreateParams
import com.langchain.smith.models.dataplanes.DataPlaneDeleteParams
import com.langchain.smith.models.dataplanes.DataPlaneListParams
import com.langchain.smith.models.dataplanes.DataPlaneListResponse
import com.langchain.smith.models.dataplanes.DataPlaneRetrieveParams
import com.langchain.smith.models.dataplanes.DataPlaneUpdateParams
import com.langchain.smith.models.dataplanes.GcpDataPlaneCreateRequest
import java.util.function.Consumer

interface DataPlaneService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DataPlaneService

    /**
     * Creates a new data plane object. Persists the rendered data plane spec, and returns 202 with
     * the data plane in status=requested. Requires BYOC enabled org and org admin. The cloud of the
     * control plane selects the AWS, the Azure, or the GCP request. For AWS, the control plane uses
     * the organization's assigned external ID to assume the AWS role. Configure that ID in the
     * role's trust policy before creating a data plane. For Azure, the control plane uses the Entra
     * tenant and the resource group in the request. For GCP, the control plane impersonates the
     * provisioner service account in the request. That service account must be in the request's
     * project, and its description must be the organization's assigned external ID.
     */
    fun create(params: DataPlaneCreateParams): DataPlane = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: DataPlaneCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane

    /** @see create */
    fun create(
        body: DataPlaneCreateParams.Body,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane = create(DataPlaneCreateParams.builder().body(body).build(), requestOptions)

    /** @see create */
    fun create(body: DataPlaneCreateParams.Body): DataPlane = create(body, RequestOptions.none())

    /** @see create */
    fun create(
        awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane =
        create(
            DataPlaneCreateParams.Body.ofAwsDataPlaneCreateRequest(awsDataPlaneCreateRequest),
            requestOptions,
        )

    /** @see create */
    fun create(awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest): DataPlane =
        create(awsDataPlaneCreateRequest, RequestOptions.none())

    /** @see create */
    fun create(
        azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane =
        create(
            DataPlaneCreateParams.Body.ofAzureDataPlaneCreateRequest(azureDataPlaneCreateRequest),
            requestOptions,
        )

    /** @see create */
    fun create(azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest): DataPlane =
        create(azureDataPlaneCreateRequest, RequestOptions.none())

    /** @see create */
    fun create(
        gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane =
        create(
            DataPlaneCreateParams.Body.ofGcpDataPlaneCreateRequest(gcpDataPlaneCreateRequest),
            requestOptions,
        )

    /** @see create */
    fun create(gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest): DataPlane =
        create(gcpDataPlaneCreateRequest, RequestOptions.none())

    /**
     * Returns a data plane and its saved provisioning settings in any lifecycle state. Requires
     * BYOC and organization:infrastructure:read.
     */
    fun retrieve(id: String): DataPlane = retrieve(id, DataPlaneRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: DataPlaneRetrieveParams = DataPlaneRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: DataPlaneRetrieveParams = DataPlaneRetrieveParams.none(),
    ): DataPlane = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: DataPlaneRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane

    /** @see retrieve */
    fun retrieve(params: DataPlaneRetrieveParams): DataPlane =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): DataPlane =
        retrieve(id, DataPlaneRetrieveParams.none(), requestOptions)

    /** Update specific settings for a data plane owned by the caller's organization. */
    fun update(id: String): DataPlane = update(id, DataPlaneUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: DataPlaneUpdateParams = DataPlaneUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        id: String,
        params: DataPlaneUpdateParams = DataPlaneUpdateParams.none(),
    ): DataPlane = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: DataPlaneUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane

    /** @see update */
    fun update(params: DataPlaneUpdateParams): DataPlane = update(params, RequestOptions.none())

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): DataPlane =
        update(id, DataPlaneUpdateParams.none(), requestOptions)

    /**
     * Returns up to 50 data planes owned by the caller's organization across all lifecycle states.
     * Sorted by status priority (active first), then newest first. Requires BYOC to be enabled for
     * the org. Omit view or use view=FULL for the full response (requires
     * organization:infrastructure:read). view=SUMMARY returns only id, name, api_url, status, and
     * workspaces and requires organization:read or organization:infrastructure:read. Without
     * infrastructure read, workspace references are limited to the caller's memberships.
     */
    fun list(): DataPlaneListResponse = list(DataPlaneListParams.none())

    /** @see list */
    fun list(
        params: DataPlaneListParams = DataPlaneListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlaneListResponse

    /** @see list */
    fun list(params: DataPlaneListParams = DataPlaneListParams.none()): DataPlaneListResponse =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): DataPlaneListResponse =
        list(DataPlaneListParams.none(), requestOptions)

    /**
     * Verifies that the stored customer AWS role has delete permissions, that the stored Azure
     * subscription is reachable, or that the stored GCP provisioner service account can be
     * impersonated. Then removes linked workspaces and starts asynchronous deprovisioning for an
     * active or provisioning_failed data plane owned by the caller's organization. Azure and GCP
     * data planes can also be deleted while provisioning. Requires BYOC to be enabled for the org
     * and organization:infrastructure:manage.
     */
    fun delete(id: String): DataPlane = delete(id, DataPlaneDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: DataPlaneDeleteParams = DataPlaneDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: DataPlaneDeleteParams = DataPlaneDeleteParams.none(),
    ): DataPlane = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: DataPlaneDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DataPlane

    /** @see delete */
    fun delete(params: DataPlaneDeleteParams): DataPlane = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): DataPlane =
        delete(id, DataPlaneDeleteParams.none(), requestOptions)

    /** A view of [DataPlaneService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): DataPlaneService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /orgs/current/data-planes`, but is otherwise the
         * same as [DataPlaneService.create].
         */
        @MustBeClosed
        fun create(params: DataPlaneCreateParams): HttpResponseFor<DataPlane> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: DataPlaneCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane>

        /** @see create */
        @MustBeClosed
        fun create(
            body: DataPlaneCreateParams.Body,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane> =
            create(DataPlaneCreateParams.builder().body(body).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(body: DataPlaneCreateParams.Body): HttpResponseFor<DataPlane> =
            create(body, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane> =
            create(
                DataPlaneCreateParams.Body.ofAwsDataPlaneCreateRequest(awsDataPlaneCreateRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        fun create(
            awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest
        ): HttpResponseFor<DataPlane> = create(awsDataPlaneCreateRequest, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane> =
            create(
                DataPlaneCreateParams.Body.ofAzureDataPlaneCreateRequest(
                    azureDataPlaneCreateRequest
                ),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        fun create(
            azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest
        ): HttpResponseFor<DataPlane> = create(azureDataPlaneCreateRequest, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane> =
            create(
                DataPlaneCreateParams.Body.ofGcpDataPlaneCreateRequest(gcpDataPlaneCreateRequest),
                requestOptions,
            )

        /** @see create */
        @MustBeClosed
        fun create(
            gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest
        ): HttpResponseFor<DataPlane> = create(gcpDataPlaneCreateRequest, RequestOptions.none())

        /**
         * Returns a raw HTTP response for `get /orgs/current/data-planes/{id}`, but is otherwise
         * the same as [DataPlaneService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<DataPlane> =
            retrieve(id, DataPlaneRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: DataPlaneRetrieveParams = DataPlaneRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane> = retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: DataPlaneRetrieveParams = DataPlaneRetrieveParams.none(),
        ): HttpResponseFor<DataPlane> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: DataPlaneRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: DataPlaneRetrieveParams): HttpResponseFor<DataPlane> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<DataPlane> =
            retrieve(id, DataPlaneRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /orgs/current/data-planes/{id}`, but is otherwise
         * the same as [DataPlaneService.update].
         */
        @MustBeClosed
        fun update(id: String): HttpResponseFor<DataPlane> =
            update(id, DataPlaneUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: DataPlaneUpdateParams = DataPlaneUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane> = update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: DataPlaneUpdateParams = DataPlaneUpdateParams.none(),
        ): HttpResponseFor<DataPlane> = update(id, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: DataPlaneUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane>

        /** @see update */
        @MustBeClosed
        fun update(params: DataPlaneUpdateParams): HttpResponseFor<DataPlane> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(id: String, requestOptions: RequestOptions): HttpResponseFor<DataPlane> =
            update(id, DataPlaneUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /orgs/current/data-planes`, but is otherwise the
         * same as [DataPlaneService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<DataPlaneListResponse> = list(DataPlaneListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: DataPlaneListParams = DataPlaneListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlaneListResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: DataPlaneListParams = DataPlaneListParams.none()
        ): HttpResponseFor<DataPlaneListResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<DataPlaneListResponse> =
            list(DataPlaneListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /orgs/current/data-planes/{id}`, but is otherwise
         * the same as [DataPlaneService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponseFor<DataPlane> =
            delete(id, DataPlaneDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: DataPlaneDeleteParams = DataPlaneDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane> = delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: DataPlaneDeleteParams = DataPlaneDeleteParams.none(),
        ): HttpResponseFor<DataPlane> = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: DataPlaneDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DataPlane>

        /** @see delete */
        @MustBeClosed
        fun delete(params: DataPlaneDeleteParams): HttpResponseFor<DataPlane> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(id: String, requestOptions: RequestOptions): HttpResponseFor<DataPlane> =
            delete(id, DataPlaneDeleteParams.none(), requestOptions)
    }
}
