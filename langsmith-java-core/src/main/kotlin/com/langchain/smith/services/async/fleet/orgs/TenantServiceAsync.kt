// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.fleet.orgs

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.fleet.orgs.tenants.TenantListPageAsync
import com.langchain.smith.models.fleet.orgs.tenants.TenantListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface TenantServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TenantServiceAsync

    /**
     * Returns the LangSmith tenants/workspaces visible to the authenticated caller in the requested
     * organization. This endpoint does not require X-Tenant-Id and is intended for Fleet bootstrap.
     */
    fun list(orgId: String): CompletableFuture<TenantListPageAsync> =
        list(orgId, TenantListParams.none())

    /** @see list */
    fun list(
        orgId: String,
        params: TenantListParams = TenantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TenantListPageAsync> =
        list(params.toBuilder().orgId(orgId).build(), requestOptions)

    /** @see list */
    fun list(
        orgId: String,
        params: TenantListParams = TenantListParams.none(),
    ): CompletableFuture<TenantListPageAsync> = list(orgId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: TenantListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TenantListPageAsync>

    /** @see list */
    fun list(params: TenantListParams): CompletableFuture<TenantListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        orgId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<TenantListPageAsync> = list(orgId, TenantListParams.none(), requestOptions)

    /**
     * A view of [TenantServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TenantServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/fleet/orgs/{org_id}/tenants`, but is otherwise
         * the same as [TenantServiceAsync.list].
         */
        fun list(orgId: String): CompletableFuture<HttpResponseFor<TenantListPageAsync>> =
            list(orgId, TenantListParams.none())

        /** @see list */
        fun list(
            orgId: String,
            params: TenantListParams = TenantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TenantListPageAsync>> =
            list(params.toBuilder().orgId(orgId).build(), requestOptions)

        /** @see list */
        fun list(
            orgId: String,
            params: TenantListParams = TenantListParams.none(),
        ): CompletableFuture<HttpResponseFor<TenantListPageAsync>> =
            list(orgId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: TenantListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TenantListPageAsync>>

        /** @see list */
        fun list(
            params: TenantListParams
        ): CompletableFuture<HttpResponseFor<TenantListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            orgId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TenantListPageAsync>> =
            list(orgId, TenantListParams.none(), requestOptions)
    }
}
