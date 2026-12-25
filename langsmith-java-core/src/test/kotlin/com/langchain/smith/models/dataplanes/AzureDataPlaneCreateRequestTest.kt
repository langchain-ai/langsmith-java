// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AzureDataPlaneCreateRequestTest {

    @Test
    fun create() {
        val azureDataPlaneCreateRequest =
            AzureDataPlaneCreateRequest.builder()
                .azureEntraTenantId("azure_entra_tenant_id")
                .name("name")
                .region("region")
                .resourceGroupId("resource_group_id")
                .vpcCidr("vpc_cidr")
                .addAdditionalTag(
                    AzureDataPlaneCreateRequest.AdditionalTag.builder()
                        .key("x")
                        .value("value")
                        .build()
                )
                .byoiam(AzureDataPlaneCreateRequest.Byoiam.builder().isEnabled(true).build())
                .customHostname("custom_hostname")
                .privateLink(true)
                .publicLoadBalancer(true)
                .sandboxesEnabled(true)
                .tier(AzureDataPlaneCreateRequest.Tier.PROD)
                .build()

        assertThat(azureDataPlaneCreateRequest.azureEntraTenantId())
            .isEqualTo("azure_entra_tenant_id")
        assertThat(azureDataPlaneCreateRequest.name()).isEqualTo("name")
        assertThat(azureDataPlaneCreateRequest.region()).isEqualTo("region")
        assertThat(azureDataPlaneCreateRequest.resourceGroupId()).isEqualTo("resource_group_id")
        assertThat(azureDataPlaneCreateRequest.vpcCidr()).isEqualTo("vpc_cidr")
        assertThat(azureDataPlaneCreateRequest.additionalTags().getOrNull())
            .containsExactly(
                AzureDataPlaneCreateRequest.AdditionalTag.builder().key("x").value("value").build()
            )
        assertThat(azureDataPlaneCreateRequest.byoiam())
            .contains(AzureDataPlaneCreateRequest.Byoiam.builder().isEnabled(true).build())
        assertThat(azureDataPlaneCreateRequest.customHostname()).contains("custom_hostname")
        assertThat(azureDataPlaneCreateRequest.privateLink()).contains(true)
        assertThat(azureDataPlaneCreateRequest.publicLoadBalancer()).contains(true)
        assertThat(azureDataPlaneCreateRequest.sandboxesEnabled()).contains(true)
        assertThat(azureDataPlaneCreateRequest.tier())
            .contains(AzureDataPlaneCreateRequest.Tier.PROD)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val azureDataPlaneCreateRequest =
            AzureDataPlaneCreateRequest.builder()
                .azureEntraTenantId("azure_entra_tenant_id")
                .name("name")
                .region("region")
                .resourceGroupId("resource_group_id")
                .vpcCidr("vpc_cidr")
                .addAdditionalTag(
                    AzureDataPlaneCreateRequest.AdditionalTag.builder()
                        .key("x")
                        .value("value")
                        .build()
                )
                .byoiam(AzureDataPlaneCreateRequest.Byoiam.builder().isEnabled(true).build())
                .customHostname("custom_hostname")
                .privateLink(true)
                .publicLoadBalancer(true)
                .sandboxesEnabled(true)
                .tier(AzureDataPlaneCreateRequest.Tier.PROD)
                .build()

        val roundtrippedAzureDataPlaneCreateRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(azureDataPlaneCreateRequest),
                jacksonTypeRef<AzureDataPlaneCreateRequest>(),
            )

        assertThat(roundtrippedAzureDataPlaneCreateRequest).isEqualTo(azureDataPlaneCreateRequest)
    }
}
