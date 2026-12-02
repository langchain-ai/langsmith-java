// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sandboxes

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistory
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryQueryParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryQueryResponse
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveOutputParams
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveOutputResponse
import com.langchain.smith.models.sandboxes.commandhistory.CommandHistoryRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CommandHistoryServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CommandHistoryServiceAsync

    /**
     * Beta: these log reads may change in incompatible ways before general availability. Return
     * metadata for one retained Execute API command. History remains readable while the sandbox is
     * stopped. Access requires the sandbox creator or sandboxes:exec. Capture and retention may be
     * incomplete; UNKNOWN status has no known exit result.
     */
    fun retrieve(
        commandId: String,
        params: CommandHistoryRetrieveParams,
    ): CompletableFuture<CommandHistory> = retrieve(commandId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        commandId: String,
        params: CommandHistoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandHistory> =
        retrieve(params.toBuilder().commandId(commandId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: CommandHistoryRetrieveParams): CompletableFuture<CommandHistory> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: CommandHistoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandHistory>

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
    fun query(sandboxId: String): CompletableFuture<CommandHistoryQueryResponse> =
        query(sandboxId, CommandHistoryQueryParams.none())

    /** @see query */
    fun query(
        sandboxId: String,
        params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandHistoryQueryResponse> =
        query(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see query */
    fun query(
        sandboxId: String,
        params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
    ): CompletableFuture<CommandHistoryQueryResponse> =
        query(sandboxId, params, RequestOptions.none())

    /** @see query */
    fun query(
        params: CommandHistoryQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandHistoryQueryResponse>

    /** @see query */
    fun query(params: CommandHistoryQueryParams): CompletableFuture<CommandHistoryQueryResponse> =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(
        sandboxId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CommandHistoryQueryResponse> =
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
    ): CompletableFuture<CommandHistoryRetrieveOutputResponse> =
        retrieveOutput(commandId, params, RequestOptions.none())

    /** @see retrieveOutput */
    fun retrieveOutput(
        commandId: String,
        params: CommandHistoryRetrieveOutputParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandHistoryRetrieveOutputResponse> =
        retrieveOutput(params.toBuilder().commandId(commandId).build(), requestOptions)

    /** @see retrieveOutput */
    fun retrieveOutput(
        params: CommandHistoryRetrieveOutputParams
    ): CompletableFuture<CommandHistoryRetrieveOutputResponse> =
        retrieveOutput(params, RequestOptions.none())

    /** @see retrieveOutput */
    fun retrieveOutput(
        params: CommandHistoryRetrieveOutputParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandHistoryRetrieveOutputResponse>

    /**
     * A view of [CommandHistoryServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CommandHistoryServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /api/v2/sandboxes/{sandbox_id}/commands/{command_id}`, but is otherwise the same as
         * [CommandHistoryServiceAsync.retrieve].
         */
        fun retrieve(
            commandId: String,
            params: CommandHistoryRetrieveParams,
        ): CompletableFuture<HttpResponseFor<CommandHistory>> =
            retrieve(commandId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            commandId: String,
            params: CommandHistoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandHistory>> =
            retrieve(params.toBuilder().commandId(commandId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: CommandHistoryRetrieveParams
        ): CompletableFuture<HttpResponseFor<CommandHistory>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: CommandHistoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandHistory>>

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/{sandbox_id}/commands/query`, but
         * is otherwise the same as [CommandHistoryServiceAsync.query].
         */
        fun query(
            sandboxId: String
        ): CompletableFuture<HttpResponseFor<CommandHistoryQueryResponse>> =
            query(sandboxId, CommandHistoryQueryParams.none())

        /** @see query */
        fun query(
            sandboxId: String,
            params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandHistoryQueryResponse>> =
            query(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see query */
        fun query(
            sandboxId: String,
            params: CommandHistoryQueryParams = CommandHistoryQueryParams.none(),
        ): CompletableFuture<HttpResponseFor<CommandHistoryQueryResponse>> =
            query(sandboxId, params, RequestOptions.none())

        /** @see query */
        fun query(
            params: CommandHistoryQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandHistoryQueryResponse>>

        /** @see query */
        fun query(
            params: CommandHistoryQueryParams
        ): CompletableFuture<HttpResponseFor<CommandHistoryQueryResponse>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            sandboxId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CommandHistoryQueryResponse>> =
            query(sandboxId, CommandHistoryQueryParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get
         * /api/v2/sandboxes/{sandbox_id}/commands/{command_id}/output`, but is otherwise the same
         * as [CommandHistoryServiceAsync.retrieveOutput].
         */
        fun retrieveOutput(
            commandId: String,
            params: CommandHistoryRetrieveOutputParams,
        ): CompletableFuture<HttpResponseFor<CommandHistoryRetrieveOutputResponse>> =
            retrieveOutput(commandId, params, RequestOptions.none())

        /** @see retrieveOutput */
        fun retrieveOutput(
            commandId: String,
            params: CommandHistoryRetrieveOutputParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandHistoryRetrieveOutputResponse>> =
            retrieveOutput(params.toBuilder().commandId(commandId).build(), requestOptions)

        /** @see retrieveOutput */
        fun retrieveOutput(
            params: CommandHistoryRetrieveOutputParams
        ): CompletableFuture<HttpResponseFor<CommandHistoryRetrieveOutputResponse>> =
            retrieveOutput(params, RequestOptions.none())

        /** @see retrieveOutput */
        fun retrieveOutput(
            params: CommandHistoryRetrieveOutputParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandHistoryRetrieveOutputResponse>>
    }
}
