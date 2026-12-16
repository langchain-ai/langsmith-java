// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.fleet.orgs

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.fleet.orgs.tenants.TenantListPage
import com.langchain.smith.models.fleet.orgs.tenants.TenantListParams
import java.util.function.Consumer

interface TenantService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TenantService

    /**
     * Returns the LangSmith tenants/workspaces visible to the authenticated caller in the requested
     * organization. This endpoint does not require X-Tenant-Id and is intended for Fleet bootstrap.
     */
    fun list(orgId: String): TenantListPage = list(orgId, TenantListParams.none())

    /** @see list */
    fun list(
        orgId: String,
        params: TenantListParams = TenantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TenantListPage = list(params.toBuilder().orgId(orgId).build(), requestOptions)

    /** @see list */
    fun list(orgId: String, params: TenantListParams = TenantListParams.none()): TenantListPage =
        list(orgId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: TenantListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TenantListPage

    /** @see list */
    fun list(params: TenantListParams): TenantListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(orgId: String, requestOptions: RequestOptions): TenantListPage =
        list(orgId, TenantListParams.none(), requestOptions)

    /** A view of [TenantService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TenantService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/fleet/orgs/{org_id}/tenants`, but is otherwise
         * the same as [TenantService.list].
         */
        @MustBeClosed
        fun list(orgId: String): HttpResponseFor<TenantListPage> =
            list(orgId, TenantListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            orgId: String,
            params: TenantListParams = TenantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TenantListPage> =
            list(params.toBuilder().orgId(orgId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            orgId: String,
            params: TenantListParams = TenantListParams.none(),
        ): HttpResponseFor<TenantListPage> = list(orgId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: TenantListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TenantListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: TenantListParams): HttpResponseFor<TenantListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(orgId: String, requestOptions: RequestOptions): HttpResponseFor<TenantListPage> =
            list(orgId, TenantListParams.none(), requestOptions)
    }
}
