// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.fleet

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.fleet.orgs.OrgListPage
import com.langchain.smith.models.fleet.orgs.OrgListParams
import com.langchain.smith.services.blocking.fleet.orgs.TenantService
import java.util.function.Consumer

interface OrgService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrgService

    fun tenants(): TenantService

    /**
     * Returns the organizations the authenticated caller belongs to. This endpoint does not require
     * X-Tenant-Id and is the entry point for Fleet bootstrap: take an organization's `id` and list
     * its workspaces via GET /v1/fleet/orgs/{org_id}/tenants, then call workspace-scoped endpoints
     * with that tenant's id in X-Tenant-Id.
     */
    fun list(): OrgListPage = list(OrgListParams.none())

    /** @see list */
    fun list(
        params: OrgListParams = OrgListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): OrgListPage

    /** @see list */
    fun list(params: OrgListParams = OrgListParams.none()): OrgListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): OrgListPage =
        list(OrgListParams.none(), requestOptions)

    /** A view of [OrgService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrgService.WithRawResponse

        fun tenants(): TenantService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/fleet/orgs`, but is otherwise the same as
         * [OrgService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<OrgListPage> = list(OrgListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: OrgListParams = OrgListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<OrgListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: OrgListParams = OrgListParams.none()): HttpResponseFor<OrgListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<OrgListPage> =
            list(OrgListParams.none(), requestOptions)
    }
}
