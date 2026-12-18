// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GcpDataPlaneCreateRequestTest {

    @Test
    fun create() {
        val gcpDataPlaneCreateRequest =
            GcpDataPlaneCreateRequest.builder()
                .gcpProjectId("gcp_project_id")
                .name("name")
                .provisionerServiceAccount("provisioner_service_account")
                .region("region")
                .vpcCidr("vpc_cidr")
                .byoiamEnabled(true)
                .certificateSecretId("certificate_secret_id")
                .customHostname("custom_hostname")
                .imageRegistry(
                    GcpDataPlaneCreateRequest.ImageRegistry.builder()
                        .location("location")
                        .repositoryId("repository_id")
                        .build()
                )
                .mtuBytes(0L)
                .publicLoadBalancer(true)
                .sandboxesEnabled(true)
                .build()

        assertThat(gcpDataPlaneCreateRequest.gcpProjectId()).isEqualTo("gcp_project_id")
        assertThat(gcpDataPlaneCreateRequest.name()).isEqualTo("name")
        assertThat(gcpDataPlaneCreateRequest.provisionerServiceAccount())
            .isEqualTo("provisioner_service_account")
        assertThat(gcpDataPlaneCreateRequest.region()).isEqualTo("region")
        assertThat(gcpDataPlaneCreateRequest.vpcCidr()).isEqualTo("vpc_cidr")
        assertThat(gcpDataPlaneCreateRequest.byoiamEnabled()).contains(true)
        assertThat(gcpDataPlaneCreateRequest.certificateSecretId())
            .contains("certificate_secret_id")
        assertThat(gcpDataPlaneCreateRequest.customHostname()).contains("custom_hostname")
        assertThat(gcpDataPlaneCreateRequest.imageRegistry())
            .contains(
                GcpDataPlaneCreateRequest.ImageRegistry.builder()
                    .location("location")
                    .repositoryId("repository_id")
                    .build()
            )
        assertThat(gcpDataPlaneCreateRequest.mtuBytes()).contains(0L)
        assertThat(gcpDataPlaneCreateRequest.publicLoadBalancer()).contains(true)
        assertThat(gcpDataPlaneCreateRequest.sandboxesEnabled()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val gcpDataPlaneCreateRequest =
            GcpDataPlaneCreateRequest.builder()
                .gcpProjectId("gcp_project_id")
                .name("name")
                .provisionerServiceAccount("provisioner_service_account")
                .region("region")
                .vpcCidr("vpc_cidr")
                .byoiamEnabled(true)
                .certificateSecretId("certificate_secret_id")
                .customHostname("custom_hostname")
                .imageRegistry(
                    GcpDataPlaneCreateRequest.ImageRegistry.builder()
                        .location("location")
                        .repositoryId("repository_id")
                        .build()
                )
                .mtuBytes(0L)
                .publicLoadBalancer(true)
                .sandboxesEnabled(true)
                .build()

        val roundtrippedGcpDataPlaneCreateRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(gcpDataPlaneCreateRequest),
                jacksonTypeRef<GcpDataPlaneCreateRequest>(),
            )

        assertThat(roundtrippedGcpDataPlaneCreateRequest).isEqualTo(gcpDataPlaneCreateRequest)
    }
}
