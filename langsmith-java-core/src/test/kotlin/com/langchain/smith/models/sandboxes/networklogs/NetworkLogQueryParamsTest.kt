// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.networklogs

import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NetworkLogQueryParamsTest {

    @Test
    fun create() {
        NetworkLogQueryParams.builder()
            .sandboxId("sandbox_id")
            .addAuthVerdict("string")
            .cursor("cursor")
            .destination("destination")
            .addDestinationPort(0L)
            .addDirection("string")
            .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .addHttpStatus(0L)
            .addMethod("string")
            .addOutcome("string")
            .pageSize(0L)
            .parentActivityId("parent_activity_id")
            .addPolicyVerdict("string")
            .addProtocol("string")
            .search("search")
            .addServicePort(0L)
            .since("since")
            .addSource("string")
            .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .addVisibility("string")
            .build()
    }

    @Test
    fun pathParams() {
        val params = NetworkLogQueryParams.builder().sandboxId("sandbox_id").build()

        assertThat(params._pathParam(0)).isEqualTo("sandbox_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            NetworkLogQueryParams.builder()
                .sandboxId("sandbox_id")
                .addAuthVerdict("string")
                .cursor("cursor")
                .destination("destination")
                .addDestinationPort(0L)
                .addDirection("string")
                .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addHttpStatus(0L)
                .addMethod("string")
                .addOutcome("string")
                .pageSize(0L)
                .parentActivityId("parent_activity_id")
                .addPolicyVerdict("string")
                .addProtocol("string")
                .search("search")
                .addServicePort(0L)
                .since("since")
                .addSource("string")
                .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addVisibility("string")
                .build()

        val body = params._body()

        assertThat(body.authVerdicts().getOrNull()).containsExactly("string")
        assertThat(body.cursor()).contains("cursor")
        assertThat(body.destination()).contains("destination")
        assertThat(body.destinationPorts().getOrNull()).containsExactly(0L)
        assertThat(body.directions().getOrNull()).containsExactly("string")
        assertThat(body.from()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.httpStatuses().getOrNull()).containsExactly(0L)
        assertThat(body.methods().getOrNull()).containsExactly("string")
        assertThat(body.outcomes().getOrNull()).containsExactly("string")
        assertThat(body.pageSize()).contains(0L)
        assertThat(body.parentActivityId()).contains("parent_activity_id")
        assertThat(body.policyVerdicts().getOrNull()).containsExactly("string")
        assertThat(body.protocols().getOrNull()).containsExactly("string")
        assertThat(body.search()).contains("search")
        assertThat(body.servicePorts().getOrNull()).containsExactly(0L)
        assertThat(body.since()).contains("since")
        assertThat(body.sources().getOrNull()).containsExactly("string")
        assertThat(body.to()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.visibility().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = NetworkLogQueryParams.builder().sandboxId("sandbox_id").build()

        val body = params._body()
    }
}
