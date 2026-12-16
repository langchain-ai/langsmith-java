// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.services.blocking.fleet.AgentService
import com.langchain.smith.services.blocking.fleet.OrgService
import com.langchain.smith.services.blocking.fleet.ThreadService
import java.util.function.Consumer

interface FleetService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): FleetService

    fun orgs(): OrgService

    fun agents(): AgentService

    fun threads(): ThreadService

    /** A view of [FleetService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): FleetService.WithRawResponse

        fun orgs(): OrgService.WithRawResponse

        fun agents(): AgentService.WithRawResponse

        fun threads(): ThreadService.WithRawResponse
    }
}
