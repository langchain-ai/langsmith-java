// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.services.async.fleet.AgentServiceAsync
import com.langchain.smith.services.async.fleet.AgentServiceAsyncImpl
import com.langchain.smith.services.async.fleet.OrgServiceAsync
import com.langchain.smith.services.async.fleet.OrgServiceAsyncImpl
import com.langchain.smith.services.async.fleet.ThreadServiceAsync
import com.langchain.smith.services.async.fleet.ThreadServiceAsyncImpl
import java.util.function.Consumer

class FleetServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    FleetServiceAsync {

    private val withRawResponse: FleetServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val orgs: OrgServiceAsync by lazy { OrgServiceAsyncImpl(clientOptions) }

    private val agents: AgentServiceAsync by lazy { AgentServiceAsyncImpl(clientOptions) }

    private val threads: ThreadServiceAsync by lazy { ThreadServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): FleetServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): FleetServiceAsync =
        FleetServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun orgs(): OrgServiceAsync = orgs

    override fun agents(): AgentServiceAsync = agents

    override fun threads(): ThreadServiceAsync = threads

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        FleetServiceAsync.WithRawResponse {

        private val orgs: OrgServiceAsync.WithRawResponse by lazy {
            OrgServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val agents: AgentServiceAsync.WithRawResponse by lazy {
            AgentServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: ThreadServiceAsync.WithRawResponse by lazy {
            ThreadServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): FleetServiceAsync.WithRawResponse =
            FleetServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun orgs(): OrgServiceAsync.WithRawResponse = orgs

        override fun agents(): AgentServiceAsync.WithRawResponse = agents

        override fun threads(): ThreadServiceAsync.WithRawResponse = threads
    }
}
