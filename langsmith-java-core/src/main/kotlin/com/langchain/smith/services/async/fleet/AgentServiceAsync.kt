// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.fleet

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.fleet.agents.AgentListPageAsync
import com.langchain.smith.models.fleet.agents.AgentListParams
import com.langchain.smith.models.fleet.agents.AgentRetrieveParams
import com.langchain.smith.models.fleet.agents.AgentRetrieveResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface AgentServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AgentServiceAsync

    /**
     * Returns the specified agent: its metadata (name, description, permissions, runtime, extras)
     * plus the parsed file tree (system prompt, tools, subagents, skills) at the latest commit.
     * Pass `include=owner` to resolve `owner_id` into an `owner` object, and/or `include=files` to
     * also receive the raw file map. For agents shared from another workspace, the response is
     * read-only and contains only files stored directly in the home workspace's agent repository,
     * not linked files.
     *
     * Responses include `system_prompt` and `instructions` with the same value; `instructions` is
     * deprecated.
     */
    fun retrieve(agentId: String): CompletableFuture<AgentRetrieveResponse> =
        retrieve(agentId, AgentRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        params: AgentRetrieveParams = AgentRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentRetrieveResponse> =
        retrieve(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        params: AgentRetrieveParams = AgentRetrieveParams.none(),
    ): CompletableFuture<AgentRetrieveResponse> = retrieve(agentId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AgentRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentRetrieveResponse>

    /** @see retrieve */
    fun retrieve(params: AgentRetrieveParams): CompletableFuture<AgentRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<AgentRetrieveResponse> =
        retrieve(agentId, AgentRetrieveParams.none(), requestOptions)

    /**
     * Returns the agents the authenticated user has access to. The default `audience=user` view
     * returns the agents the caller owns plus any agents that have been directly shared with the
     * caller via `permissions.shared_users`. With per-resource grants enabled, this view also
     * includes available agents shared from other workspaces in the same organization; these appear
     * with `access_level=read`. The alternate `audience=tenant` view returns only the
     * workspace-shared agents (those whose `permissions.visibility` is `tenant`). The
     * `audience=workspace_admin` view returns every agent in the workspace, including private
     * agents the caller can't otherwise see. It requires `fleet-agents:read` and
     * `workspaces:resources:read-metadata`. This access is audited. System-created defaults are
     * always excluded.
     *
     * Each item carries two caller-relative fields that describe the authenticated user's
     * relationship to that agent:
     * * `is_owner` — `true` if the caller is the agent's owner.
     * * `access_level` — one of `read`, `run`, or `write`. Owners get `write`. Direct shares get
     *   the level matching the `shared_users` list they appear in. Tenant-shared rows get the
     *   agent's `tenant_access_level`. The maximum applicable level always wins. Empty in the
     *   `audience=workspace_admin` view when the caller has no access to the agent.
     *
     * Results are cursor-paginated. Pass the `cursor` value from the previous response to fetch the
     * next page; `next_cursor` is omitted when no further pages exist.
     *
     * Known limit: a list returns at most 500 agents across all pages and scans at most 5,000
     * agents in the workspace to find them. Agents past those limits are not returned, even when
     * the caller has access to them. Narrow the list with `name` or `id`. Cross-workspace discovery
     * is best effort and checks at most 5,000 shared agents for list details.
     */
    fun list(): CompletableFuture<AgentListPageAsync> = list(AgentListParams.none())

    /** @see list */
    fun list(
        params: AgentListParams = AgentListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentListPageAsync>

    /** @see list */
    fun list(
        params: AgentListParams = AgentListParams.none()
    ): CompletableFuture<AgentListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<AgentListPageAsync> =
        list(AgentListParams.none(), requestOptions)

    /** A view of [AgentServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AgentServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/fleet/agents/{agent_id}`, but is otherwise the
         * same as [AgentServiceAsync.retrieve].
         */
        fun retrieve(agentId: String): CompletableFuture<HttpResponseFor<AgentRetrieveResponse>> =
            retrieve(agentId, AgentRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            agentId: String,
            params: AgentRetrieveParams = AgentRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentRetrieveResponse>> =
            retrieve(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            agentId: String,
            params: AgentRetrieveParams = AgentRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<AgentRetrieveResponse>> =
            retrieve(agentId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: AgentRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: AgentRetrieveParams
        ): CompletableFuture<HttpResponseFor<AgentRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            agentId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AgentRetrieveResponse>> =
            retrieve(agentId, AgentRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/fleet/agents`, but is otherwise the same as
         * [AgentServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<AgentListPageAsync>> =
            list(AgentListParams.none())

        /** @see list */
        fun list(
            params: AgentListParams = AgentListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentListPageAsync>>

        /** @see list */
        fun list(
            params: AgentListParams = AgentListParams.none()
        ): CompletableFuture<HttpResponseFor<AgentListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AgentListPageAsync>> =
            list(AgentListParams.none(), requestOptions)
    }
}
