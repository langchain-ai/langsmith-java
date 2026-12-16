// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.fleet

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.fleet.orgs.OrgListPageAsync
import com.langchain.smith.models.fleet.orgs.OrgListParams
import com.langchain.smith.services.async.fleet.orgs.TenantServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface OrgServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrgServiceAsync

    fun tenants(): TenantServiceAsync

    /**
     * Returns the organizations the authenticated caller belongs to. This endpoint does not require
     * X-Tenant-Id and is the entry point for Fleet bootstrap: take an organization's `id` and list
     * its workspaces via GET /v1/fleet/orgs/{org_id}/tenants, then call workspace-scoped endpoints
     * with that tenant's id in X-Tenant-Id.
     */
    fun list(): CompletableFuture<OrgListPageAsync> = list(OrgListParams.none())

    /** @see list */
    fun list(
        params: OrgListParams = OrgListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OrgListPageAsync>

    /** @see list */
    fun list(params: OrgListParams = OrgListParams.none()): CompletableFuture<OrgListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<OrgListPageAsync> =
        list(OrgListParams.none(), requestOptions)

    /** A view of [OrgServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): OrgServiceAsync.WithRawResponse

        fun tenants(): TenantServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/fleet/orgs`, but is otherwise the same as
         * [OrgServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<OrgListPageAsync>> =
            list(OrgListParams.none())

        /** @see list */
        fun list(
            params: OrgListParams = OrgListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OrgListPageAsync>>

        /** @see list */
        fun list(
            params: OrgListParams = OrgListParams.none()
        ): CompletableFuture<HttpResponseFor<OrgListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<OrgListPageAsync>> =
            list(OrgListParams.none(), requestOptions)
    }
}
