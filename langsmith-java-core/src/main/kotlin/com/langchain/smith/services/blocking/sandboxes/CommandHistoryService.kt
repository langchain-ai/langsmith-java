// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.sandboxes

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistory
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryQueryParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryQueryResponse
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveOutputParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveOutputResponse
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveParams
import java.util.function.Consumer

interface CommandHistoryService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CommandHistoryService

    /**
     * Beta: these log reads may change in incompatible ways before general availability. Return
     * metadata for one retained Execute API command. History remains readable while the sandbox is
     * stopped. Access requires the sandbox creator or sandboxes:exec. Capture and retention may be
     * incomplete; UNKNOWN status has no known exit result.
     */
    fun retrieve(commandId: String, params: CommandHistoryRetrieveParams): CommandHistory =
        retrieve(commandId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        commandId: String,
        params: CommandHistoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CommandHistory = retrieve(params.toBuilder().commandId(commandId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: CommandHistoryRetrieveParams): CommandHistory =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: CommandHistoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CommandHistory

    /**
     * GET with body payload — no resources created. Returns the commands matching the query passed
     * as the request payload: retained Execute API commands, newest first. Beta: these log reads
     * may change in incompatible ways before general availability. A cursor continues the first
     * page's listing; even a short or empty page may return next_cursor. Continue until next_cursor
     * is null. cursor and since are mutually exclusive. Every response carries a tail_cursor; a
     * request with since set to it returns the commands that started or changed since, with
     * tail_overflow when more changed than page_size; reload the first page when tail_overflow is
     * true. History remains readable while the sandbox is stopped. Access requires the sandbox
     * creator or sandboxes:exec. Capture and retention may be incomplete; UNKNOWN status has no
     * known exit result.
     */
    fun query(sandboxId: String): CommandHistoryQueryResponse =
        query(sandboxId, CommandHistoryQueryParams.none())

    /** @see query */
    fun query(
        sandboxId: String,
        params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CommandHistoryQueryResponse =
        query(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see query */
    fun query(
        sandboxId: String,
        params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
    ): CommandHistoryQueryResponse = query(sandboxId, params, RequestOptions.none())

    /** @see query */
    fun query(
        params: CommandHistoryQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CommandHistoryQueryResponse

    /** @see query */
    fun query(params: CommandHistoryQueryParams): CommandHistoryQueryResponse =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(sandboxId: String, requestOptions: RequestOptions): CommandHistoryQueryResponse =
        query(sandboxId, CommandHistoryQueryParams.none(), requestOptions)

    /**
     * Beta: these log reads may change in incompatible ways before general availability. Return
     * retained stdout and stderr with timing spans, continuing from an opaque byte-position cursor.
     * Each stream's data is base64-encoded arbitrary bytes; offsets and sizes refer to decoded
     * bytes. Events describe spans within those bytes, with optional observation timestamps in Unix
     * microseconds. A truncated stream may skip bytes. is_eof describes the current captured
     * output, not command completion; more output may arrive later. Output remains readable while
     * the sandbox is stopped. Access requires the sandbox creator or sandboxes:exec.
     */
    fun retrieveOutput(
        commandId: String,
        params: CommandHistoryRetrieveOutputParams,
    ): CommandHistoryRetrieveOutputResponse =
        retrieveOutput(commandId, params, RequestOptions.none())

    /** @see retrieveOutput */
    fun retrieveOutput(
        commandId: String,
        params: CommandHistoryRetrieveOutputParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CommandHistoryRetrieveOutputResponse =
        retrieveOutput(params.toBuilder().commandId(commandId).build(), requestOptions)

    /** @see retrieveOutput */
    fun retrieveOutput(
        params: CommandHistoryRetrieveOutputParams
    ): CommandHistoryRetrieveOutputResponse = retrieveOutput(params, RequestOptions.none())

    /** @see retrieveOutput */
    fun retrieveOutput(
        params: CommandHistoryRetrieveOutputParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CommandHistoryRetrieveOutputResponse

    /**
     * A view of [CommandHistoryService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CommandHistoryService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /api/v2/sandboxes/{sandbox_id}/commands/{command_id}`, but is otherwise the same as
         * [CommandHistoryService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            commandId: String,
            params: CommandHistoryRetrieveParams,
        ): HttpResponseFor<CommandHistory> = retrieve(commandId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            commandId: String,
            params: CommandHistoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CommandHistory> =
            retrieve(params.toBuilder().commandId(commandId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: CommandHistoryRetrieveParams): HttpResponseFor<CommandHistory> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: CommandHistoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CommandHistory>

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/{sandbox_id}/commands/query`, but
         * is otherwise the same as [CommandHistoryService.query].
         */
        @MustBeClosed
        fun query(sandboxId: String): HttpResponseFor<CommandHistoryQueryResponse> =
            query(sandboxId, CommandHistoryQueryParams.none())

        /** @see query */
        @MustBeClosed
        fun query(
            sandboxId: String,
            params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CommandHistoryQueryResponse> =
            query(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see query */
        @MustBeClosed
        fun query(
            sandboxId: String,
            params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
        ): HttpResponseFor<CommandHistoryQueryResponse> =
            query(sandboxId, params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: CommandHistoryQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CommandHistoryQueryResponse>

        /** @see query */
        @MustBeClosed
        fun query(params: CommandHistoryQueryParams): HttpResponseFor<CommandHistoryQueryResponse> =
            query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommandHistoryQueryResponse> =
            query(sandboxId, CommandHistoryQueryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get
         * /api/v2/sandboxes/{sandbox_id}/commands/{command_id}/output`, but is otherwise the same
         * as [CommandHistoryService.retrieveOutput].
         */
        @MustBeClosed
        fun retrieveOutput(
            commandId: String,
            params: CommandHistoryRetrieveOutputParams,
        ): HttpResponseFor<CommandHistoryRetrieveOutputResponse> =
            retrieveOutput(commandId, params, RequestOptions.none())

        /** @see retrieveOutput */
        @MustBeClosed
        fun retrieveOutput(
            commandId: String,
            params: CommandHistoryRetrieveOutputParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CommandHistoryRetrieveOutputResponse> =
            retrieveOutput(params.toBuilder().commandId(commandId).build(), requestOptions)

        /** @see retrieveOutput */
        @MustBeClosed
        fun retrieveOutput(
            params: CommandHistoryRetrieveOutputParams
        ): HttpResponseFor<CommandHistoryRetrieveOutputResponse> =
            retrieveOutput(params, RequestOptions.none())

        /** @see retrieveOutput */
        @MustBeClosed
        fun retrieveOutput(
            params: CommandHistoryRetrieveOutputParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CommandHistoryRetrieveOutputResponse>
    }
}
