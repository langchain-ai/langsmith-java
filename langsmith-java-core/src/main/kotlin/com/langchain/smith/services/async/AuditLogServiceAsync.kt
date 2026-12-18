// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.auditlogs.AuditLogListOperationsParams
import com.langchain.smith.models.auditlogs.AuditLogListOperationsResponse
import com.langchain.smith.models.auditlogs.AuditLogListPageAsync
import com.langchain.smith.models.auditlogs.AuditLogListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface AuditLogServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AuditLogServiceAsync

    /**
     * Retrieve audit log records for the authenticated user's organization in OCSF format.
     *
     * Requires both start_time and end_time parameters to filter logs within a date range. Returns
     * the newest logs first. A page carries next_cursor, which is the value to send back as cursor
     * for the next page, and null once the last page has been read.
     *
     * Returns results in OCSF API Activity (Class UID: 6003) format, which is compatible with
     * security monitoring and SIEM tools. Reference:
     * https://schema.ocsf.io/1.7.0/classes/api_activity
     */
    fun list(params: AuditLogListParams): CompletableFuture<AuditLogListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: AuditLogListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AuditLogListPageAsync>

    /**
     * List all possible audit log operation names, for populating filter UI.
     *
     * Independent of any operations actually recorded so far for the organization.
     */
    fun listOperations(): CompletableFuture<AuditLogListOperationsResponse> =
        listOperations(AuditLogListOperationsParams.none())

    /** @see listOperations */
    fun listOperations(
        params: AuditLogListOperationsParams = AuditLogListOperationsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AuditLogListOperationsResponse>

    /** @see listOperations */
    fun listOperations(
        params: AuditLogListOperationsParams = AuditLogListOperationsParams.none()
    ): CompletableFuture<AuditLogListOperationsResponse> =
        listOperations(params, RequestOptions.none())

    /** @see listOperations */
    fun listOperations(
        requestOptions: RequestOptions
    ): CompletableFuture<AuditLogListOperationsResponse> =
        listOperations(AuditLogListOperationsParams.none(), requestOptions)

    /**
     * A view of [AuditLogServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AuditLogServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v1/audit-logs`, but is otherwise the same as
         * [AuditLogServiceAsync.list].
         */
        fun list(
            params: AuditLogListParams
        ): CompletableFuture<HttpResponseFor<AuditLogListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: AuditLogListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AuditLogListPageAsync>>

        /**
         * Returns a raw HTTP response for `get /api/v1/audit-logs/operations`, but is otherwise the
         * same as [AuditLogServiceAsync.listOperations].
         */
        fun listOperations(): CompletableFuture<HttpResponseFor<AuditLogListOperationsResponse>> =
            listOperations(AuditLogListOperationsParams.none())

        /** @see listOperations */
        fun listOperations(
            params: AuditLogListOperationsParams = AuditLogListOperationsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AuditLogListOperationsResponse>>

        /** @see listOperations */
        fun listOperations(
            params: AuditLogListOperationsParams = AuditLogListOperationsParams.none()
        ): CompletableFuture<HttpResponseFor<AuditLogListOperationsResponse>> =
            listOperations(params, RequestOptions.none())

        /** @see listOperations */
        fun listOperations(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AuditLogListOperationsResponse>> =
            listOperations(AuditLogListOperationsParams.none(), requestOptions)
    }
}
