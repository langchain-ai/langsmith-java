// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.services.blocking.fleet.AgentService
import com.langchain.smith.services.blocking.fleet.AgentServiceImpl
import com.langchain.smith.services.blocking.fleet.OrgService
import com.langchain.smith.services.blocking.fleet.OrgServiceImpl
import com.langchain.smith.services.blocking.fleet.ThreadService
import com.langchain.smith.services.blocking.fleet.ThreadServiceImpl
import java.util.function.Consumer

class FleetServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    FleetService {

    private val withRawResponse: FleetService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val orgs: OrgService by lazy { OrgServiceImpl(clientOptions) }

    private val agents: AgentService by lazy { AgentServiceImpl(clientOptions) }

    private val threads: ThreadService by lazy { ThreadServiceImpl(clientOptions) }

    override fun withRawResponse(): FleetService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): FleetService =
        FleetServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun orgs(): OrgService = orgs

    override fun agents(): AgentService = agents

    override fun threads(): ThreadService = threads

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        FleetService.WithRawResponse {

        private val orgs: OrgService.WithRawResponse by lazy {
            OrgServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val agents: AgentService.WithRawResponse by lazy {
            AgentServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: ThreadService.WithRawResponse by lazy {
            ThreadServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): FleetService.WithRawResponse =
            FleetServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun orgs(): OrgService.WithRawResponse = orgs

        override fun agents(): AgentService.WithRawResponse = agents

        override fun threads(): ThreadService.WithRawResponse = threads
    }
}
