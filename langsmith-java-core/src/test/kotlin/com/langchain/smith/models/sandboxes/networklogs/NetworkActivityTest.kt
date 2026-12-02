// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.networklogs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NetworkActivityTest {

    @Test
    fun create() {
        val networkActivity =
            NetworkActivity.builder()
                .activityId("activity_id")
                .activityVersion(0L)
                .aggregationCount(0L)
                .aggregationUnit("aggregation_unit")
                .authVerdict("auth_verdict")
                .byteScope("byte_scope")
                .bytesReceived(0L)
                .bytesSent(0L)
                .addDecision(
                    NetworkActivity.Decision.builder()
                        .layer("layer")
                        .reason("reason")
                        .revision("revision")
                        .verdict("verdict")
                        .build()
                )
                .destinationHost("destination_host")
                .destinationIp("destination_ip")
                .destinationPort(0L)
                .direction("direction")
                .dnsQueryType(0L)
                .dnsResponseCode(0L)
                .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventId("event_id")
                .failureReason("failure_reason")
                .guestReported(true)
                .httpStatus(0L)
                .method("method")
                .observedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .outcome("outcome")
                .parentActivityId("parent_activity_id")
                .policyVerdict("policy_verdict")
                .producerId("producer_id")
                .producerSequence(0L)
                .protocol("protocol")
                .responseOrigin("response_origin")
                .servicePort(0L)
                .source("source")
                .addSource("string")
                .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .visibility("visibility")
                .build()

        assertThat(networkActivity.activityId()).contains("activity_id")
        assertThat(networkActivity.activityVersion()).contains(0L)
        assertThat(networkActivity.aggregationCount()).contains(0L)
        assertThat(networkActivity.aggregationUnit()).contains("aggregation_unit")
        assertThat(networkActivity.authVerdict()).contains("auth_verdict")
        assertThat(networkActivity.byteScope()).contains("byte_scope")
        assertThat(networkActivity.bytesReceived()).contains(0L)
        assertThat(networkActivity.bytesSent()).contains(0L)
        assertThat(networkActivity.decisions().getOrNull())
            .containsExactly(
                NetworkActivity.Decision.builder()
                    .layer("layer")
                    .reason("reason")
                    .revision("revision")
                    .verdict("verdict")
                    .build()
            )
        assertThat(networkActivity.destinationHost()).contains("destination_host")
        assertThat(networkActivity.destinationIp()).contains("destination_ip")
        assertThat(networkActivity.destinationPort()).contains(0L)
        assertThat(networkActivity.direction()).contains("direction")
        assertThat(networkActivity.dnsQueryType()).contains(0L)
        assertThat(networkActivity.dnsResponseCode()).contains(0L)
        assertThat(networkActivity.endedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(networkActivity.eventId()).contains("event_id")
        assertThat(networkActivity.failureReason()).contains("failure_reason")
        assertThat(networkActivity.guestReported()).contains(true)
        assertThat(networkActivity.httpStatus()).contains(0L)
        assertThat(networkActivity.method()).contains("method")
        assertThat(networkActivity.observedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(networkActivity.outcome()).contains("outcome")
        assertThat(networkActivity.parentActivityId()).contains("parent_activity_id")
        assertThat(networkActivity.policyVerdict()).contains("policy_verdict")
        assertThat(networkActivity.producerId()).contains("producer_id")
        assertThat(networkActivity.producerSequence()).contains(0L)
        assertThat(networkActivity.protocol()).contains("protocol")
        assertThat(networkActivity.responseOrigin()).contains("response_origin")
        assertThat(networkActivity.servicePort()).contains(0L)
        assertThat(networkActivity.source()).contains("source")
        assertThat(networkActivity.sources().getOrNull()).containsExactly("string")
        assertThat(networkActivity.startedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(networkActivity.visibility()).contains("visibility")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val networkActivity =
            NetworkActivity.builder()
                .activityId("activity_id")
                .activityVersion(0L)
                .aggregationCount(0L)
                .aggregationUnit("aggregation_unit")
                .authVerdict("auth_verdict")
                .byteScope("byte_scope")
                .bytesReceived(0L)
                .bytesSent(0L)
                .addDecision(
                    NetworkActivity.Decision.builder()
                        .layer("layer")
                        .reason("reason")
                        .revision("revision")
                        .verdict("verdict")
                        .build()
                )
                .destinationHost("destination_host")
                .destinationIp("destination_ip")
                .destinationPort(0L)
                .direction("direction")
                .dnsQueryType(0L)
                .dnsResponseCode(0L)
                .endedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .eventId("event_id")
                .failureReason("failure_reason")
                .guestReported(true)
                .httpStatus(0L)
                .method("method")
                .observedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .outcome("outcome")
                .parentActivityId("parent_activity_id")
                .policyVerdict("policy_verdict")
                .producerId("producer_id")
                .producerSequence(0L)
                .protocol("protocol")
                .responseOrigin("response_origin")
                .servicePort(0L)
                .source("source")
                .addSource("string")
                .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .visibility("visibility")
                .build()

        val roundtrippedNetworkActivity =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(networkActivity),
                jacksonTypeRef<NetworkActivity>(),
            )

        assertThat(roundtrippedNetworkActivity).isEqualTo(networkActivity)
    }
}
