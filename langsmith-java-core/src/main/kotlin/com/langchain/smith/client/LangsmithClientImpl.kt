// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.client

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.getPackageVersion
import com.langchain.smith.services.blocking.AgentService
import com.langchain.smith.services.blocking.AgentServiceImpl
import com.langchain.smith.services.blocking.AiSearchService
import com.langchain.smith.services.blocking.AiSearchServiceImpl
import com.langchain.smith.services.blocking.AnnotationQueueService
import com.langchain.smith.services.blocking.AnnotationQueueServiceImpl
import com.langchain.smith.services.blocking.AuditLogService
import com.langchain.smith.services.blocking.AuditLogServiceImpl
import com.langchain.smith.services.blocking.ChartService
import com.langchain.smith.services.blocking.ChartServiceImpl
import com.langchain.smith.services.blocking.CommitService
import com.langchain.smith.services.blocking.CommitServiceImpl
import com.langchain.smith.services.blocking.DataPlaneService
import com.langchain.smith.services.blocking.DataPlaneServiceImpl
import com.langchain.smith.services.blocking.DatasetService
import com.langchain.smith.services.blocking.DatasetServiceImpl
import com.langchain.smith.services.blocking.EvaluatorService
import com.langchain.smith.services.blocking.EvaluatorServiceImpl
import com.langchain.smith.services.blocking.ExampleService
import com.langchain.smith.services.blocking.ExampleServiceImpl
import com.langchain.smith.services.blocking.FeedbackService
import com.langchain.smith.services.blocking.FeedbackServiceImpl
import com.langchain.smith.services.blocking.FleetService
import com.langchain.smith.services.blocking.FleetServiceImpl
import com.langchain.smith.services.blocking.InfoService
import com.langchain.smith.services.blocking.InfoServiceImpl
import com.langchain.smith.services.blocking.IssueService
import com.langchain.smith.services.blocking.IssueServiceImpl
import com.langchain.smith.services.blocking.ModelPriceService
import com.langchain.smith.services.blocking.ModelPriceServiceImpl
import com.langchain.smith.services.blocking.OnlineEvaluatorService
import com.langchain.smith.services.blocking.OnlineEvaluatorServiceImpl
import com.langchain.smith.services.blocking.ProductFeedbackService
import com.langchain.smith.services.blocking.ProductFeedbackServiceImpl
import com.langchain.smith.services.blocking.PromptWebhookService
import com.langchain.smith.services.blocking.PromptWebhookServiceImpl
import com.langchain.smith.services.blocking.PublicService
import com.langchain.smith.services.blocking.PublicServiceImpl
import com.langchain.smith.services.blocking.RepoService
import com.langchain.smith.services.blocking.RepoServiceImpl
import com.langchain.smith.services.blocking.RunService
import com.langchain.smith.services.blocking.RunServiceImpl
import com.langchain.smith.services.blocking.SandboxService
import com.langchain.smith.services.blocking.SandboxServiceImpl
import com.langchain.smith.services.blocking.SessionService
import com.langchain.smith.services.blocking.SessionServiceImpl
import com.langchain.smith.services.blocking.SettingService
import com.langchain.smith.services.blocking.SettingServiceImpl
import com.langchain.smith.services.blocking.SqlService
import com.langchain.smith.services.blocking.SqlServiceImpl
import com.langchain.smith.services.blocking.ThreadService
import com.langchain.smith.services.blocking.ThreadServiceImpl
import com.langchain.smith.services.blocking.TraceService
import com.langchain.smith.services.blocking.TraceServiceImpl
import com.langchain.smith.services.blocking.TracingViewService
import com.langchain.smith.services.blocking.TracingViewServiceImpl
import com.langchain.smith.services.blocking.UserGroupService
import com.langchain.smith.services.blocking.UserGroupServiceImpl
import com.langchain.smith.services.blocking.WorkspaceSecretService
import com.langchain.smith.services.blocking.WorkspaceSecretServiceImpl
import com.langchain.smith.services.blocking.WorkspaceService
import com.langchain.smith.services.blocking.WorkspaceServiceImpl
import com.langchain.smith.services.blocking.WorkspaceTagService
import com.langchain.smith.services.blocking.WorkspaceTagServiceImpl
import java.util.function.Consumer

class LangsmithClientImpl(private val clientOptions: ClientOptions) : LangsmithClient {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "langsmith-java/${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val async: LangsmithClientAsync by lazy { LangsmithClientAsyncImpl(clientOptions) }

    private val withRawResponse: LangsmithClient.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val sql: SqlService by lazy { SqlServiceImpl(clientOptionsWithUserAgent) }

    private val productFeedback: ProductFeedbackService by lazy {
        ProductFeedbackServiceImpl(clientOptionsWithUserAgent)
    }

    private val agents: AgentService by lazy { AgentServiceImpl(clientOptionsWithUserAgent) }

    private val fleet: FleetService by lazy { FleetServiceImpl(clientOptionsWithUserAgent) }

    private val sessions: SessionService by lazy { SessionServiceImpl(clientOptionsWithUserAgent) }

    private val examples: ExampleService by lazy { ExampleServiceImpl(clientOptionsWithUserAgent) }

    private val datasets: DatasetService by lazy { DatasetServiceImpl(clientOptionsWithUserAgent) }

    private val runs = lazy { RunServiceImpl(clientOptionsWithUserAgent) }

    private val threads: ThreadService by lazy { ThreadServiceImpl(clientOptionsWithUserAgent) }

    private val charts: ChartService by lazy { ChartServiceImpl(clientOptionsWithUserAgent) }

    private val traces: TraceService by lazy { TraceServiceImpl(clientOptionsWithUserAgent) }

    private val aiSearch: AiSearchService by lazy {
        AiSearchServiceImpl(clientOptionsWithUserAgent)
    }

    private val evaluators: EvaluatorService by lazy {
        EvaluatorServiceImpl(clientOptionsWithUserAgent)
    }

    private val onlineEvaluators: OnlineEvaluatorService by lazy {
        OnlineEvaluatorServiceImpl(clientOptionsWithUserAgent)
    }

    private val modelPrices: ModelPriceService by lazy {
        ModelPriceServiceImpl(clientOptionsWithUserAgent)
    }

    private val feedback: FeedbackService by lazy {
        FeedbackServiceImpl(clientOptionsWithUserAgent)
    }

    private val public_: PublicService by lazy { PublicServiceImpl(clientOptionsWithUserAgent) }

    private val annotationQueues: AnnotationQueueService by lazy {
        AnnotationQueueServiceImpl(clientOptionsWithUserAgent)
    }

    private val promptWebhooks: PromptWebhookService by lazy {
        PromptWebhookServiceImpl(clientOptionsWithUserAgent)
    }

    private val dataPlanes: DataPlaneService by lazy {
        DataPlaneServiceImpl(clientOptionsWithUserAgent)
    }

    private val info: InfoService by lazy { InfoServiceImpl(clientOptionsWithUserAgent) }

    private val workspaces: WorkspaceService by lazy {
        WorkspaceServiceImpl(clientOptionsWithUserAgent)
    }

    private val workspaceSecrets: WorkspaceSecretService by lazy {
        WorkspaceSecretServiceImpl(clientOptionsWithUserAgent)
    }

    private val workspaceTags: WorkspaceTagService by lazy {
        WorkspaceTagServiceImpl(clientOptionsWithUserAgent)
    }

    private val auditLogs: AuditLogService by lazy {
        AuditLogServiceImpl(clientOptionsWithUserAgent)
    }

    private val userGroups: UserGroupService by lazy {
        UserGroupServiceImpl(clientOptionsWithUserAgent)
    }

    private val repos: RepoService by lazy { RepoServiceImpl(clientOptionsWithUserAgent) }

    private val commits: CommitService by lazy { CommitServiceImpl(clientOptionsWithUserAgent) }

    private val settings: SettingService by lazy { SettingServiceImpl(clientOptionsWithUserAgent) }

    private val tracingViews: TracingViewService by lazy {
        TracingViewServiceImpl(clientOptionsWithUserAgent)
    }

    private val issues: IssueService by lazy { IssueServiceImpl(clientOptionsWithUserAgent) }

    private val sandboxes: SandboxService by lazy { SandboxServiceImpl(clientOptionsWithUserAgent) }

    override fun async(): LangsmithClientAsync = async

    override fun withRawResponse(): LangsmithClient.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LangsmithClient =
        LangsmithClientImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun sql(): SqlService = sql

    override fun productFeedback(): ProductFeedbackService = productFeedback

    override fun agents(): AgentService = agents

    override fun fleet(): FleetService = fleet

    override fun sessions(): SessionService = sessions

    override fun examples(): ExampleService = examples

    override fun datasets(): DatasetService = datasets

    override fun runs(): RunService = runs.value

    override fun threads(): ThreadService = threads

    override fun charts(): ChartService = charts

    override fun traces(): TraceService = traces

    override fun aiSearch(): AiSearchService = aiSearch

    override fun evaluators(): EvaluatorService = evaluators

    override fun onlineEvaluators(): OnlineEvaluatorService = onlineEvaluators

    override fun modelPrices(): ModelPriceService = modelPrices

    override fun feedback(): FeedbackService = feedback

    override fun public_(): PublicService = public_

    override fun annotationQueues(): AnnotationQueueService = annotationQueues

    override fun promptWebhooks(): PromptWebhookService = promptWebhooks

    override fun dataPlanes(): DataPlaneService = dataPlanes

    override fun info(): InfoService = info

    override fun workspaces(): WorkspaceService = workspaces

    override fun workspaceSecrets(): WorkspaceSecretService = workspaceSecrets

    override fun workspaceTags(): WorkspaceTagService = workspaceTags

    override fun auditLogs(): AuditLogService = auditLogs

    override fun userGroups(): UserGroupService = userGroups

    override fun repos(): RepoService = repos

    override fun commits(): CommitService = commits

    override fun settings(): SettingService = settings

    override fun tracingViews(): TracingViewService = tracingViews

    override fun issues(): IssueService = issues

    override fun sandboxes(): SandboxService = sandboxes

    override fun close() {
        if (runs.isInitialized()) {
            runs.value.shutdown()
        }
        clientOptions.close()
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LangsmithClient.WithRawResponse {

        private val sql: SqlService.WithRawResponse by lazy {
            SqlServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val productFeedback: ProductFeedbackService.WithRawResponse by lazy {
            ProductFeedbackServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val agents: AgentService.WithRawResponse by lazy {
            AgentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val fleet: FleetService.WithRawResponse by lazy {
            FleetServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sessions: SessionService.WithRawResponse by lazy {
            SessionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val examples: ExampleService.WithRawResponse by lazy {
            ExampleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val datasets: DatasetService.WithRawResponse by lazy {
            DatasetServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val runs: RunService.WithRawResponse by lazy {
            RunServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: ThreadService.WithRawResponse by lazy {
            ThreadServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val charts: ChartService.WithRawResponse by lazy {
            ChartServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val traces: TraceService.WithRawResponse by lazy {
            TraceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val aiSearch: AiSearchService.WithRawResponse by lazy {
            AiSearchServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val evaluators: EvaluatorService.WithRawResponse by lazy {
            EvaluatorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val onlineEvaluators: OnlineEvaluatorService.WithRawResponse by lazy {
            OnlineEvaluatorServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val modelPrices: ModelPriceService.WithRawResponse by lazy {
            ModelPriceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val feedback: FeedbackService.WithRawResponse by lazy {
            FeedbackServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val public_: PublicService.WithRawResponse by lazy {
            PublicServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val annotationQueues: AnnotationQueueService.WithRawResponse by lazy {
            AnnotationQueueServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val promptWebhooks: PromptWebhookService.WithRawResponse by lazy {
            PromptWebhookServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val dataPlanes: DataPlaneService.WithRawResponse by lazy {
            DataPlaneServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val info: InfoService.WithRawResponse by lazy {
            InfoServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaces: WorkspaceService.WithRawResponse by lazy {
            WorkspaceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaceSecrets: WorkspaceSecretService.WithRawResponse by lazy {
            WorkspaceSecretServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val workspaceTags: WorkspaceTagService.WithRawResponse by lazy {
            WorkspaceTagServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val auditLogs: AuditLogService.WithRawResponse by lazy {
            AuditLogServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val userGroups: UserGroupService.WithRawResponse by lazy {
            UserGroupServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val repos: RepoService.WithRawResponse by lazy {
            RepoServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val commits: CommitService.WithRawResponse by lazy {
            CommitServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val settings: SettingService.WithRawResponse by lazy {
            SettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val tracingViews: TracingViewService.WithRawResponse by lazy {
            TracingViewServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val issues: IssueService.WithRawResponse by lazy {
            IssueServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sandboxes: SandboxService.WithRawResponse by lazy {
            SandboxServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LangsmithClient.WithRawResponse =
            LangsmithClientImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun sql(): SqlService.WithRawResponse = sql

        override fun productFeedback(): ProductFeedbackService.WithRawResponse = productFeedback

        override fun agents(): AgentService.WithRawResponse = agents

        override fun fleet(): FleetService.WithRawResponse = fleet

        override fun sessions(): SessionService.WithRawResponse = sessions

        override fun examples(): ExampleService.WithRawResponse = examples

        override fun datasets(): DatasetService.WithRawResponse = datasets

        override fun runs(): RunService.WithRawResponse = runs

        override fun threads(): ThreadService.WithRawResponse = threads

        override fun charts(): ChartService.WithRawResponse = charts

        override fun traces(): TraceService.WithRawResponse = traces

        override fun aiSearch(): AiSearchService.WithRawResponse = aiSearch

        override fun evaluators(): EvaluatorService.WithRawResponse = evaluators

        override fun onlineEvaluators(): OnlineEvaluatorService.WithRawResponse = onlineEvaluators

        override fun modelPrices(): ModelPriceService.WithRawResponse = modelPrices

        override fun feedback(): FeedbackService.WithRawResponse = feedback

        override fun public_(): PublicService.WithRawResponse = public_

        override fun annotationQueues(): AnnotationQueueService.WithRawResponse = annotationQueues

        override fun promptWebhooks(): PromptWebhookService.WithRawResponse = promptWebhooks

        override fun dataPlanes(): DataPlaneService.WithRawResponse = dataPlanes

        override fun info(): InfoService.WithRawResponse = info

        override fun workspaces(): WorkspaceService.WithRawResponse = workspaces

        override fun workspaceSecrets(): WorkspaceSecretService.WithRawResponse = workspaceSecrets

        override fun workspaceTags(): WorkspaceTagService.WithRawResponse = workspaceTags

        override fun auditLogs(): AuditLogService.WithRawResponse = auditLogs

        override fun userGroups(): UserGroupService.WithRawResponse = userGroups

        override fun repos(): RepoService.WithRawResponse = repos

        override fun commits(): CommitService.WithRawResponse = commits

        override fun settings(): SettingService.WithRawResponse = settings

        override fun tracingViews(): TracingViewService.WithRawResponse = tracingViews

        override fun issues(): IssueService.WithRawResponse = issues

        override fun sandboxes(): SandboxService.WithRawResponse = sandboxes
    }
}
