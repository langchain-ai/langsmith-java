// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sandboxes

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sandboxes.commands.CommandCreateParams
import com.langchain.smith.models.sandboxes.commands.CommandCreateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CommandServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CommandServiceAsync

    /**
     * Start a non-blocking detached command inside a sandbox and return immediately with its
     * command ID and PID. Output is captured to command history without pausing when no stream
     * client is attached. Set keep_alive=true (with timeout_seconds between 1 and 86400) to hold
     * the sandbox's idle timeout while the command runs; keep_alive defaults to false. When on_exit
     * is provided, LangSmith POSTs a signed command.exited webhook (with X-LangSmith-Signature-JWT,
     * verifiable via SandboxTokenVerifier) when the command finishes or if the sandbox stops before
     * completion. Inspect status and output with GET /commands/{command_id} and GET
     * /commands/{command_id}/output, or terminate with POST /execute/stream/kill.
     */
    fun create(
        sandboxId: String,
        params: CommandCreateParams,
    ): CompletableFuture<CommandCreateResponse> = create(sandboxId, params, RequestOptions.none())

    /** @see create */
    fun create(
        sandboxId: String,
        params: CommandCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandCreateResponse> =
        create(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

    /** @see create */
    fun create(params: CommandCreateParams): CompletableFuture<CommandCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CommandCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CommandCreateResponse>

    /**
     * A view of [CommandServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CommandServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/{sandbox_id}/commands`, but is
         * otherwise the same as [CommandServiceAsync.create].
         */
        fun create(
            sandboxId: String,
            params: CommandCreateParams,
        ): CompletableFuture<HttpResponseFor<CommandCreateResponse>> =
            create(sandboxId, params, RequestOptions.none())

        /** @see create */
        fun create(
            sandboxId: String,
            params: CommandCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandCreateResponse>> =
            create(params.toBuilder().sandboxId(sandboxId).build(), requestOptions)

        /** @see create */
        fun create(
            params: CommandCreateParams
        ): CompletableFuture<HttpResponseFor<CommandCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CommandCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CommandCreateResponse>>
    }
}
