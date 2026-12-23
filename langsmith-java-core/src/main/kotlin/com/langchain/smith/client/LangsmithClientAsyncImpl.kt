// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.client

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.getPackageVersion
import com.langchain.smith.services.async.AgentServiceAsync
import com.langchain.smith.services.async.AgentServiceAsyncImpl
import com.langchain.smith.services.async.AiSearchServiceAsync
import com.langchain.smith.services.async.AiSearchServiceAsyncImpl
import com.langchain.smith.services.async.AnnotationQueueServiceAsync
import com.langchain.smith.services.async.AnnotationQueueServiceAsyncImpl
import com.langchain.smith.services.async.AuditLogServiceAsync
import com.langchain.smith.services.async.AuditLogServiceAsyncImpl
import com.langchain.smith.services.async.ChartServiceAsync
import com.langchain.smith.services.async.ChartServiceAsyncImpl
import com.langchain.smith.services.async.CommitServiceAsync
import com.langchain.smith.services.async.CommitServiceAsyncImpl
import com.langchain.smith.services.async.DataPlaneServiceAsync
import com.langchain.smith.services.async.DataPlaneServiceAsyncImpl
import com.langchain.smith.services.async.DatasetServiceAsync
import com.langchain.smith.services.async.DatasetServiceAsyncImpl
import com.langchain.smith.services.async.EvaluatorServiceAsync
import com.langchain.smith.services.async.EvaluatorServiceAsyncImpl
import com.langchain.smith.services.async.ExampleServiceAsync
import com.langchain.smith.services.async.ExampleServiceAsyncImpl
import com.langchain.smith.services.async.FeedbackServiceAsync
import com.langchain.smith.services.async.FeedbackServiceAsyncImpl
import com.langchain.smith.services.async.FleetServiceAsync
import com.langchain.smith.services.async.FleetServiceAsyncImpl
import com.langchain.smith.services.async.InfoServiceAsync
import com.langchain.smith.services.async.InfoServiceAsyncImpl
import com.langchain.smith.services.async.IssueServiceAsync
import com.langchain.smith.services.async.IssueServiceAsyncImpl
import com.langchain.smith.services.async.ModelPriceServiceAsync
import com.langchain.smith.services.async.ModelPriceServiceAsyncImpl
import com.langchain.smith.services.async.OnlineEvaluatorServiceAsync
import com.langchain.smith.services.async.OnlineEvaluatorServiceAsyncImpl
import com.langchain.smith.services.async.ProductFeedbackServiceAsync
import com.langchain.smith.services.async.ProductFeedbackServiceAsyncImpl
import com.langchain.smith.services.async.PromptWebhookServiceAsync
import com.langchain.smith.services.async.PromptWebhookServiceAsyncImpl
import com.langchain.smith.services.async.PublicServiceAsync
import com.langchain.smith.services.async.PublicServiceAsyncImpl
import com.langchain.smith.services.async.RepoServiceAsync
import com.langchain.smith.services.async.RepoServiceAsyncImpl
import com.langchain.smith.services.async.RunServiceAsync
import com.langchain.smith.services.async.RunServiceAsyncImpl
import com.langchain.smith.services.async.SandboxServiceAsync
import com.langchain.smith.services.async.SandboxServiceAsyncImpl
import com.langchain.smith.services.async.SessionServiceAsync
import com.langchain.smith.services.async.SessionServiceAsyncImpl
import com.langchain.smith.services.async.SettingServiceAsync
import com.langchain.smith.services.async.SettingServiceAsyncImpl
import com.langchain.smith.services.async.SqlServiceAsync
import com.langchain.smith.services.async.SqlServiceAsyncImpl
import com.langchain.smith.services.async.ThreadServiceAsync
import com.langchain.smith.services.async.ThreadServiceAsyncImpl
import com.langchain.smith.services.async.TraceServiceAsync
import com.langchain.smith.services.async.TraceServiceAsyncImpl
import com.langchain.smith.services.async.TracingViewServiceAsync
import com.langchain.smith.services.async.TracingViewServiceAsyncImpl
import com.langchain.smith.services.async.UserGroupServiceAsync
import com.langchain.smith.services.async.UserGroupServiceAsyncImpl
import com.langchain.smith.services.async.WorkspaceSecretServiceAsync
import com.langchain.smith.services.async.WorkspaceSecretServiceAsyncImpl
import com.langchain.smith.services.async.WorkspaceServiceAsync
import com.langchain.smith.services.async.WorkspaceServiceAsyncImpl
import com.langchain.smith.services.async.WorkspaceTagServiceAsync
import com.langchain.smith.services.async.WorkspaceTagServiceAsyncImpl
import java.util.function.Consumer

class LangsmithClientAsyncImpl(private val clientOptions: ClientOptions) : LangsmithClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "langsmith-java/${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync = lazy { LangsmithClientImpl(clientOptions) }

    private val withRawResponse: LangsmithClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val sql: SqlServiceAsync by lazy { SqlServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val productFeedback: ProductFeedbackServiceAsync by lazy {
        ProductFeedbackServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val agents: AgentServiceAsync by lazy {
        AgentServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val fleet: FleetServiceAsync by lazy {
        FleetServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val sessions: SessionServiceAsync by lazy {
        SessionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val examples: ExampleServiceAsync by lazy {
        ExampleServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val datasets: DatasetServiceAsync by lazy {
        DatasetServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val runs = lazy { RunServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val threads: ThreadServiceAsync by lazy {
        ThreadServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val charts: ChartServiceAsync by lazy {
        ChartServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val traces: TraceServiceAsync by lazy {
        TraceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val aiSearch: AiSearchServiceAsync by lazy {
        AiSearchServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val evaluators: EvaluatorServiceAsync by lazy {
        EvaluatorServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val onlineEvaluators: OnlineEvaluatorServiceAsync by lazy {
        OnlineEvaluatorServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val modelPrices: ModelPriceServiceAsync by lazy {
        ModelPriceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val feedback: FeedbackServiceAsync by lazy {
        FeedbackServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val public_: PublicServiceAsync by lazy {
        PublicServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val annotationQueues: AnnotationQueueServiceAsync by lazy {
        AnnotationQueueServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val promptWebhooks: PromptWebhookServiceAsync by lazy {
        PromptWebhookServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val dataPlanes: DataPlaneServiceAsync by lazy {
        DataPlaneServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val info: InfoServiceAsync by lazy { InfoServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val workspaces: WorkspaceServiceAsync by lazy {
        WorkspaceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val workspaceSecrets: WorkspaceSecretServiceAsync by lazy {
        WorkspaceSecretServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val workspaceTags: WorkspaceTagServiceAsync by lazy {
        WorkspaceTagServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val auditLogs: AuditLogServiceAsync by lazy {
        AuditLogServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val userGroups: UserGroupServiceAsync by lazy {
        UserGroupServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val repos: RepoServiceAsync by lazy { RepoServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val commits: CommitServiceAsync by lazy {
        CommitServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val settings: SettingServiceAsync by lazy {
        SettingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val tracingViews: TracingViewServiceAsync by lazy {
        TracingViewServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val issues: IssueServiceAsync by lazy {
        IssueServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val sandboxes: SandboxServiceAsync by lazy {
        SandboxServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    override fun sync(): LangsmithClient = sync.value

    override fun withRawResponse(): LangsmithClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LangsmithClientAsync =
        LangsmithClientAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun sql(): SqlServiceAsync = sql

    override fun productFeedback(): ProductFeedbackServiceAsync = productFeedback

    override fun agents(): AgentServiceAsync = agents

    override fun fleet(): FleetServiceAsync = fleet

    override fun sessions(): SessionServiceAsync = sessions

    override fun examples(): ExampleServiceAsync = examples

    override fun datasets(): DatasetServiceAsync = datasets

    override fun runs(): RunServiceAsync = runs.value

    override fun threads(): ThreadServiceAsync = threads

    override fun charts(): ChartServiceAsync = charts

    override fun traces(): TraceServiceAsync = traces

    override fun aiSearch(): AiSearchServiceAsync = aiSearch

    override fun evaluators(): EvaluatorServiceAsync = evaluators

    override fun onlineEvaluators(): OnlineEvaluatorServiceAsync = onlineEvaluators

    override fun modelPrices(): ModelPriceServiceAsync = modelPrices

    override fun feedback(): FeedbackServiceAsync = feedback

    override fun public_(): PublicServiceAsync = public_

    override fun annotationQueues(): AnnotationQueueServiceAsync = annotationQueues

    override fun promptWebhooks(): PromptWebhookServiceAsync = promptWebhooks

    override fun dataPlanes(): DataPlaneServiceAsync = dataPlanes

    override fun info(): InfoServiceAsync = info

    override fun workspaces(): WorkspaceServiceAsync = workspaces

    override fun workspaceSecrets(): WorkspaceSecretServiceAsync = workspaceSecrets

    override fun workspaceTags(): WorkspaceTagServiceAsync = workspaceTags

    override fun auditLogs(): AuditLogServiceAsync = auditLogs

    override fun userGroups(): UserGroupServiceAsync = userGroups

    override fun repos(): RepoServiceAsync = repos

    override fun commits(): CommitServiceAsync = commits

    override fun settings(): SettingServiceAsync = settings

    override fun tracingViews(): TracingViewServiceAsync = tracingViews

    override fun issues(): IssueServiceAsync = issues

    override fun sandboxes(): SandboxServiceAsync = sandboxes

    override fun close() {
        if (runs.isInitialized()) {
            runs.value.shutdown()
        }
        if (sync.isInitialized()) {
            sync.value.close()
        } else {
            clientOptions.close()
        }
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LangsmithClientAsync.WithRawResponse {

        private val sql: SqlServiceAsync.WithRawResponse by lazy {
            SqlServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val productFeedback: ProductFeedbackServiceAsync.WithRawResponse by lazy {
            ProductFeedbackServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val agents: AgentServiceAsync.WithRawResponse by lazy {
            AgentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val fleet: FleetServiceAsync.WithRawResponse by lazy {
            FleetServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sessions: SessionServiceAsync.WithRawResponse by lazy {
            SessionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val examples: ExampleServiceAsync.WithRawResponse by lazy {
            ExampleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val datasets: DatasetServiceAsync.WithRawResponse by lazy {
            DatasetServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val runs: RunServiceAsync.WithRawResponse by lazy {
            RunServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: ThreadServiceAsync.WithRawResponse by lazy {
            ThreadServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val charts: ChartServiceAsync.WithRawResponse by lazy {
            ChartServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val traces: TraceServiceAsync.WithRawResponse by lazy {
            TraceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val aiSearch: AiSearchServiceAsync.WithRawResponse by lazy {
            AiSearchServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val evaluators: EvaluatorServiceAsync.WithRawResponse by lazy {
            EvaluatorServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val onlineEvaluators: OnlineEvaluatorServiceAsync.WithRawResponse by lazy {
            OnlineEvaluatorServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val modelPrices: ModelPriceServiceAsync.WithRawResponse by lazy {
            ModelPriceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val feedback: FeedbackServiceAsync.WithRawResponse by lazy {
            FeedbackServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val public_: PublicServiceAsync.WithRawResponse by lazy {
            PublicServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val annotationQueues: AnnotationQueueServiceAsync.WithRawResponse by lazy {
            AnnotationQueueServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val promptWebhooks: PromptWebhookServiceAsync.WithRawResponse by lazy {
            PromptWebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataPlanes: DataPlaneServiceAsync.WithRawResponse by lazy {
            DataPlaneServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val info: InfoServiceAsync.WithRawResponse by lazy {
            InfoServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaces: WorkspaceServiceAsync.WithRawResponse by lazy {
            WorkspaceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaceSecrets: WorkspaceSecretServiceAsync.WithRawResponse by lazy {
            WorkspaceSecretServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaceTags: WorkspaceTagServiceAsync.WithRawResponse by lazy {
            WorkspaceTagServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val auditLogs: AuditLogServiceAsync.WithRawResponse by lazy {
            AuditLogServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val userGroups: UserGroupServiceAsync.WithRawResponse by lazy {
            UserGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val repos: RepoServiceAsync.WithRawResponse by lazy {
            RepoServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val commits: CommitServiceAsync.WithRawResponse by lazy {
            CommitServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val settings: SettingServiceAsync.WithRawResponse by lazy {
            SettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val tracingViews: TracingViewServiceAsync.WithRawResponse by lazy {
            TracingViewServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val issues: IssueServiceAsync.WithRawResponse by lazy {
            IssueServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sandboxes: SandboxServiceAsync.WithRawResponse by lazy {
            SandboxServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LangsmithClientAsync.WithRawResponse =
            LangsmithClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun sql(): SqlServiceAsync.WithRawResponse = sql

        override fun productFeedback(): ProductFeedbackServiceAsync.WithRawResponse =
            productFeedback

        override fun agents(): AgentServiceAsync.WithRawResponse = agents

        override fun fleet(): FleetServiceAsync.WithRawResponse = fleet

        override fun sessions(): SessionServiceAsync.WithRawResponse = sessions

        override fun examples(): ExampleServiceAsync.WithRawResponse = examples

        override fun datasets(): DatasetServiceAsync.WithRawResponse = datasets

        override fun runs(): RunServiceAsync.WithRawResponse = runs

        override fun threads(): ThreadServiceAsync.WithRawResponse = threads

        override fun charts(): ChartServiceAsync.WithRawResponse = charts

        override fun traces(): TraceServiceAsync.WithRawResponse = traces

        override fun aiSearch(): AiSearchServiceAsync.WithRawResponse = aiSearch

        override fun evaluators(): EvaluatorServiceAsync.WithRawResponse = evaluators

        override fun onlineEvaluators(): OnlineEvaluatorServiceAsync.WithRawResponse =
            onlineEvaluators

        override fun modelPrices(): ModelPriceServiceAsync.WithRawResponse = modelPrices

        override fun feedback(): FeedbackServiceAsync.WithRawResponse = feedback

        override fun public_(): PublicServiceAsync.WithRawResponse = public_

        override fun annotationQueues(): AnnotationQueueServiceAsync.WithRawResponse =
            annotationQueues

        override fun promptWebhooks(): PromptWebhookServiceAsync.WithRawResponse = promptWebhooks

        override fun dataPlanes(): DataPlaneServiceAsync.WithRawResponse = dataPlanes

        override fun info(): InfoServiceAsync.WithRawResponse = info

        override fun workspaces(): WorkspaceServiceAsync.WithRawResponse = workspaces

        override fun workspaceSecrets(): WorkspaceSecretServiceAsync.WithRawResponse =
            workspaceSecrets

        override fun workspaceTags(): WorkspaceTagServiceAsync.WithRawResponse = workspaceTags

        override fun auditLogs(): AuditLogServiceAsync.WithRawResponse = auditLogs

        override fun userGroups(): UserGroupServiceAsync.WithRawResponse = userGroups

        override fun repos(): RepoServiceAsync.WithRawResponse = repos

        override fun commits(): CommitServiceAsync.WithRawResponse = commits

        override fun settings(): SettingServiceAsync.WithRawResponse = settings

        override fun tracingViews(): TracingViewServiceAsync.WithRawResponse = tracingViews

        override fun issues(): IssueServiceAsync.WithRawResponse = issues

        override fun sandboxes(): SandboxServiceAsync.WithRawResponse = sandboxes
    }
}
