// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.client

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.services.async.AgentServiceAsync
import com.langchain.smith.services.async.AiSearchServiceAsync
import com.langchain.smith.services.async.AnnotationQueueServiceAsync
import com.langchain.smith.services.async.AuditLogServiceAsync
import com.langchain.smith.services.async.ChartServiceAsync
import com.langchain.smith.services.async.CommitServiceAsync
import com.langchain.smith.services.async.DataPlaneServiceAsync
import com.langchain.smith.services.async.DatasetServiceAsync
import com.langchain.smith.services.async.EvaluatorServiceAsync
import com.langchain.smith.services.async.ExampleServiceAsync
import com.langchain.smith.services.async.FeedbackServiceAsync
import com.langchain.smith.services.async.FleetServiceAsync
import com.langchain.smith.services.async.InfoServiceAsync
import com.langchain.smith.services.async.IssueServiceAsync
import com.langchain.smith.services.async.ModelPriceServiceAsync
import com.langchain.smith.services.async.OnlineEvaluatorServiceAsync
import com.langchain.smith.services.async.ProductFeedbackServiceAsync
import com.langchain.smith.services.async.PromptWebhookServiceAsync
import com.langchain.smith.services.async.PublicServiceAsync
import com.langchain.smith.services.async.RepoServiceAsync
import com.langchain.smith.services.async.RunServiceAsync
import com.langchain.smith.services.async.SandboxServiceAsync
import com.langchain.smith.services.async.SessionServiceAsync
import com.langchain.smith.services.async.SettingServiceAsync
import com.langchain.smith.services.async.SqlServiceAsync
import com.langchain.smith.services.async.ThreadServiceAsync
import com.langchain.smith.services.async.TraceServiceAsync
import com.langchain.smith.services.async.TracingViewServiceAsync
import com.langchain.smith.services.async.UserGroupServiceAsync
import com.langchain.smith.services.async.WorkspaceSecretServiceAsync
import com.langchain.smith.services.async.WorkspaceServiceAsync
import com.langchain.smith.services.async.WorkspaceTagServiceAsync
import java.util.function.Consumer

/**
 * A client for interacting with the LangChain REST API asynchronously. You can also switch to
 * synchronous execution via the [sync] method.
 *
 * This client performs best when you create a single instance and reuse it for all interactions
 * with the REST API. This is because each client holds its own connection pool and thread pools.
 * Reusing connections and threads reduces latency and saves memory. The client also handles rate
 * limiting per client. This means that creating and using multiple instances at the same time will
 * not respect rate limits.
 *
 * The threads and connections that are held will be released automatically if they remain idle. But
 * if you are writing an application that needs to aggressively release unused resources, then you
 * may call [close].
 */
interface LangsmithClientAsync {

    /**
     * Returns a version of this client that uses synchronous execution.
     *
     * The returned client shares its resources, like its connection pool and thread pools, with
     * this client.
     */
    fun sync(): LangsmithClient

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LangsmithClientAsync

    fun sql(): SqlServiceAsync

    fun productFeedback(): ProductFeedbackServiceAsync

    fun agents(): AgentServiceAsync

    fun fleet(): FleetServiceAsync

    fun sessions(): SessionServiceAsync

    fun examples(): ExampleServiceAsync

    fun datasets(): DatasetServiceAsync

    fun runs(): RunServiceAsync

    fun threads(): ThreadServiceAsync

    fun charts(): ChartServiceAsync

    fun traces(): TraceServiceAsync

    fun aiSearch(): AiSearchServiceAsync

    fun evaluators(): EvaluatorServiceAsync

    fun onlineEvaluators(): OnlineEvaluatorServiceAsync

    fun modelPrices(): ModelPriceServiceAsync

    fun feedback(): FeedbackServiceAsync

    fun public_(): PublicServiceAsync

    fun annotationQueues(): AnnotationQueueServiceAsync

    fun promptWebhooks(): PromptWebhookServiceAsync

    fun dataPlanes(): DataPlaneServiceAsync

    fun info(): InfoServiceAsync

    fun workspaces(): WorkspaceServiceAsync

    fun workspaceSecrets(): WorkspaceSecretServiceAsync

    fun workspaceTags(): WorkspaceTagServiceAsync

    fun auditLogs(): AuditLogServiceAsync

    fun userGroups(): UserGroupServiceAsync

    fun repos(): RepoServiceAsync

    fun commits(): CommitServiceAsync

    fun settings(): SettingServiceAsync

    fun tracingViews(): TracingViewServiceAsync

    fun issues(): IssueServiceAsync

    fun sandboxes(): SandboxServiceAsync

    /**
     * Closes this client, relinquishing any underlying resources.
     *
     * This is purposefully not inherited from [AutoCloseable] because the client is long-lived and
     * usually should not be synchronously closed via try-with-resources.
     *
     * It's also usually not necessary to call this method at all. the default HTTP client
     * automatically releases threads and connections if they remain idle, but if you are writing an
     * application that needs to aggressively release unused resources, then you may call this
     * method.
     */
    fun close()

    /**
     * A view of [LangsmithClientAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LangsmithClientAsync.WithRawResponse

        fun sql(): SqlServiceAsync.WithRawResponse

        fun productFeedback(): ProductFeedbackServiceAsync.WithRawResponse

        fun agents(): AgentServiceAsync.WithRawResponse

        fun fleet(): FleetServiceAsync.WithRawResponse

        fun sessions(): SessionServiceAsync.WithRawResponse

        fun examples(): ExampleServiceAsync.WithRawResponse

        fun datasets(): DatasetServiceAsync.WithRawResponse

        fun runs(): RunServiceAsync.WithRawResponse

        fun threads(): ThreadServiceAsync.WithRawResponse

        fun charts(): ChartServiceAsync.WithRawResponse

        fun traces(): TraceServiceAsync.WithRawResponse

        fun aiSearch(): AiSearchServiceAsync.WithRawResponse

        fun evaluators(): EvaluatorServiceAsync.WithRawResponse

        fun onlineEvaluators(): OnlineEvaluatorServiceAsync.WithRawResponse

        fun modelPrices(): ModelPriceServiceAsync.WithRawResponse

        fun feedback(): FeedbackServiceAsync.WithRawResponse

        fun public_(): PublicServiceAsync.WithRawResponse

        fun annotationQueues(): AnnotationQueueServiceAsync.WithRawResponse

        fun promptWebhooks(): PromptWebhookServiceAsync.WithRawResponse

        fun dataPlanes(): DataPlaneServiceAsync.WithRawResponse

        fun info(): InfoServiceAsync.WithRawResponse

        fun workspaces(): WorkspaceServiceAsync.WithRawResponse

        fun workspaceSecrets(): WorkspaceSecretServiceAsync.WithRawResponse

        fun workspaceTags(): WorkspaceTagServiceAsync.WithRawResponse

        fun auditLogs(): AuditLogServiceAsync.WithRawResponse

        fun userGroups(): UserGroupServiceAsync.WithRawResponse

        fun repos(): RepoServiceAsync.WithRawResponse

        fun commits(): CommitServiceAsync.WithRawResponse

        fun settings(): SettingServiceAsync.WithRawResponse

        fun tracingViews(): TracingViewServiceAsync.WithRawResponse

        fun issues(): IssueServiceAsync.WithRawResponse

        fun sandboxes(): SandboxServiceAsync.WithRawResponse
    }
}
