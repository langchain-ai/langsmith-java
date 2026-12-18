// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.auditlogs.AuditLogListOperationsParams
import com.langchain.smith.models.auditlogs.AuditLogListOperationsResponse
import com.langchain.smith.models.auditlogs.AuditLogListPage
import com.langchain.smith.models.auditlogs.AuditLogListParams
import java.util.function.Consumer

interface AuditLogService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AuditLogService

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
    fun list(params: AuditLogListParams): AuditLogListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: AuditLogListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditLogListPage

    /**
     * List all possible audit log operation names, for populating filter UI.
     *
     * Independent of any operations actually recorded so far for the organization.
     */
    fun listOperations(): AuditLogListOperationsResponse =
        listOperations(AuditLogListOperationsParams.none())

    /** @see listOperations */
    fun listOperations(
        params: AuditLogListOperationsParams = AuditLogListOperationsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AuditLogListOperationsResponse

    /** @see listOperations */
    fun listOperations(
        params: AuditLogListOperationsParams = AuditLogListOperationsParams.none()
    ): AuditLogListOperationsResponse = listOperations(params, RequestOptions.none())

    /** @see listOperations */
    fun listOperations(requestOptions: RequestOptions): AuditLogListOperationsResponse =
        listOperations(AuditLogListOperationsParams.none(), requestOptions)

    /** A view of [AuditLogService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AuditLogService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v1/audit-logs`, but is otherwise the same as
         * [AuditLogService.list].
         */
        @MustBeClosed
        fun list(params: AuditLogListParams): HttpResponseFor<AuditLogListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: AuditLogListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditLogListPage>

        /**
         * Returns a raw HTTP response for `get /api/v1/audit-logs/operations`, but is otherwise the
         * same as [AuditLogService.listOperations].
         */
        @MustBeClosed
        fun listOperations(): HttpResponseFor<AuditLogListOperationsResponse> =
            listOperations(AuditLogListOperationsParams.none())

        /** @see listOperations */
        @MustBeClosed
        fun listOperations(
            params: AuditLogListOperationsParams = AuditLogListOperationsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AuditLogListOperationsResponse>

        /** @see listOperations */
        @MustBeClosed
        fun listOperations(
            params: AuditLogListOperationsParams = AuditLogListOperationsParams.none()
        ): HttpResponseFor<AuditLogListOperationsResponse> =
            listOperations(params, RequestOptions.none())

        /** @see listOperations */
        @MustBeClosed
        fun listOperations(
            requestOptions: RequestOptions
        ): HttpResponseFor<AuditLogListOperationsResponse> =
            listOperations(AuditLogListOperationsParams.none(), requestOptions)
    }
}
