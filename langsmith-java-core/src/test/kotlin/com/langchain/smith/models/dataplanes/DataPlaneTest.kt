// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DataPlaneTest {

    @Test
    fun create() {
        val dataPlane =
            DataPlane.builder()
                .id("id")
                .apiUrl("api_url")
                .createdAt("created_at")
                .firewall(
                    DataPlane.Firewall.builder()
                        .allowHttp(true)
                        .allowedCidrs(
                            DataPlane.Firewall.AllowedCidrs.builder()
                                .putAdditionalProperty("foo", JsonValue.from(listOf(0)))
                                .build()
                        )
                        .addAllowedDomain("string")
                        .build()
                )
                .fleetOidc(
                    DataPlane.FleetOidc.builder()
                        .audience("audience")
                        .emailClaim("email_claim")
                        .groupsClaim("groups_claim")
                        .isEnabled(true)
                        .issuerUrl("issuer_url")
                        .provider("provider")
                        .subjectClaim("subject_claim")
                        .tenantClaim("tenant_claim")
                        .tenantMappings(
                            DataPlane.FleetOidc.TenantMappings.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .build()
                )
                .ingress(DataPlane.Ingress.builder().addAllowedSourceCidr("string").build())
                .maintenanceWindow("maintenance_window")
                .name("name")
                .provisioningSettings(
                    DataPlane.ProvisioningSettings.builder()
                        .additionalTags(
                            DataPlane.ProvisioningSettings.AdditionalTags.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .azureEntraTenantId("azure_entra_tenant_id")
                        .byoiam(
                            DataPlane.ProvisioningSettings.Byoiam.builder().isEnabled(true).build()
                        )
                        .byovpc(
                            DataPlane.ProvisioningSettings.Byovpc.builder()
                                .addPrivateAppSubnetId("string")
                                .addPrivateDbSubnetId("string")
                                .addPublicSubnetId("string")
                                .vpcId("vpc_id")
                                .build()
                        )
                        .cloud(DataPlane.ProvisioningSettings.Cloud.AWS)
                        .gcpProjectId("gcp_project_id")
                        .isEksApiPrivatelinkDisabled(true)
                        .isGcpByoiamEnabled(true)
                        .isPublicLoadBalancer(true)
                        .isSandboxesEnabled(true)
                        .loadBalancerType(DataPlane.ProvisioningSettings.LoadBalancerType.NLB)
                        .provisionerServiceAccount("provisioner_service_account")
                        .resourceGroupId("resource_group_id")
                        .roleArn("role_arn")
                        .traceStorage(DataPlane.ProvisioningSettings.TraceStorage.CLICKHOUSE)
                        .vpcCidr("vpc_cidr")
                        .build()
                )
                .region("region")
                .sandboxHosts(
                    DataPlane.SandboxHosts.builder()
                        .headroomHosts(0L)
                        .maxHosts(0L)
                        .maxHostsLimit(0L)
                        .minHosts(0L)
                        .build()
                )
                .status(DataPlane.Status.REQUESTED)
                .statusUpdatedAt("status_updated_at")
                .ttl(DataPlane.Ttl.builder().enabled(true).longDays(0L).shortDays(0L).build())
                .addWorkspace(DataPlane.Workspace.builder().id("id").name("name").build())
                .build()

        assertThat(dataPlane.id()).contains("id")
        assertThat(dataPlane.apiUrl()).contains("api_url")
        assertThat(dataPlane.createdAt()).contains("created_at")
        assertThat(dataPlane.firewall())
            .contains(
                DataPlane.Firewall.builder()
                    .allowHttp(true)
                    .allowedCidrs(
                        DataPlane.Firewall.AllowedCidrs.builder()
                            .putAdditionalProperty("foo", JsonValue.from(listOf(0)))
                            .build()
                    )
                    .addAllowedDomain("string")
                    .build()
            )
        assertThat(dataPlane.fleetOidc())
            .contains(
                DataPlane.FleetOidc.builder()
                    .audience("audience")
                    .emailClaim("email_claim")
                    .groupsClaim("groups_claim")
                    .isEnabled(true)
                    .issuerUrl("issuer_url")
                    .provider("provider")
                    .subjectClaim("subject_claim")
                    .tenantClaim("tenant_claim")
                    .tenantMappings(
                        DataPlane.FleetOidc.TenantMappings.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )
        assertThat(dataPlane.ingress())
            .contains(DataPlane.Ingress.builder().addAllowedSourceCidr("string").build())
        assertThat(dataPlane.maintenanceWindow()).contains("maintenance_window")
        assertThat(dataPlane.name()).contains("name")
        assertThat(dataPlane.provisioningSettings())
            .contains(
                DataPlane.ProvisioningSettings.builder()
                    .additionalTags(
                        DataPlane.ProvisioningSettings.AdditionalTags.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .azureEntraTenantId("azure_entra_tenant_id")
                    .byoiam(DataPlane.ProvisioningSettings.Byoiam.builder().isEnabled(true).build())
                    .byovpc(
                        DataPlane.ProvisioningSettings.Byovpc.builder()
                            .addPrivateAppSubnetId("string")
                            .addPrivateDbSubnetId("string")
                            .addPublicSubnetId("string")
                            .vpcId("vpc_id")
                            .build()
                    )
                    .cloud(DataPlane.ProvisioningSettings.Cloud.AWS)
                    .gcpProjectId("gcp_project_id")
                    .isEksApiPrivatelinkDisabled(true)
                    .isGcpByoiamEnabled(true)
                    .isPublicLoadBalancer(true)
                    .isSandboxesEnabled(true)
                    .loadBalancerType(DataPlane.ProvisioningSettings.LoadBalancerType.NLB)
                    .provisionerServiceAccount("provisioner_service_account")
                    .resourceGroupId("resource_group_id")
                    .roleArn("role_arn")
                    .traceStorage(DataPlane.ProvisioningSettings.TraceStorage.CLICKHOUSE)
                    .vpcCidr("vpc_cidr")
                    .build()
            )
        assertThat(dataPlane.region()).contains("region")
        assertThat(dataPlane.sandboxHosts())
            .contains(
                DataPlane.SandboxHosts.builder()
                    .headroomHosts(0L)
                    .maxHosts(0L)
                    .maxHostsLimit(0L)
                    .minHosts(0L)
                    .build()
            )
        assertThat(dataPlane.status()).contains(DataPlane.Status.REQUESTED)
        assertThat(dataPlane.statusUpdatedAt()).contains("status_updated_at")
        assertThat(dataPlane.ttl())
            .contains(DataPlane.Ttl.builder().enabled(true).longDays(0L).shortDays(0L).build())
        assertThat(dataPlane.workspaces().getOrNull())
            .containsExactly(DataPlane.Workspace.builder().id("id").name("name").build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val dataPlane =
            DataPlane.builder()
                .id("id")
                .apiUrl("api_url")
                .createdAt("created_at")
                .firewall(
                    DataPlane.Firewall.builder()
                        .allowHttp(true)
                        .allowedCidrs(
                            DataPlane.Firewall.AllowedCidrs.builder()
                                .putAdditionalProperty("foo", JsonValue.from(listOf(0)))
                                .build()
                        )
                        .addAllowedDomain("string")
                        .build()
                )
                .fleetOidc(
                    DataPlane.FleetOidc.builder()
                        .audience("audience")
                        .emailClaim("email_claim")
                        .groupsClaim("groups_claim")
                        .isEnabled(true)
                        .issuerUrl("issuer_url")
                        .provider("provider")
                        .subjectClaim("subject_claim")
                        .tenantClaim("tenant_claim")
                        .tenantMappings(
                            DataPlane.FleetOidc.TenantMappings.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .build()
                )
                .ingress(DataPlane.Ingress.builder().addAllowedSourceCidr("string").build())
                .maintenanceWindow("maintenance_window")
                .name("name")
                .provisioningSettings(
                    DataPlane.ProvisioningSettings.builder()
                        .additionalTags(
                            DataPlane.ProvisioningSettings.AdditionalTags.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .azureEntraTenantId("azure_entra_tenant_id")
                        .byoiam(
                            DataPlane.ProvisioningSettings.Byoiam.builder().isEnabled(true).build()
                        )
                        .byovpc(
                            DataPlane.ProvisioningSettings.Byovpc.builder()
                                .addPrivateAppSubnetId("string")
                                .addPrivateDbSubnetId("string")
                                .addPublicSubnetId("string")
                                .vpcId("vpc_id")
                                .build()
                        )
                        .cloud(DataPlane.ProvisioningSettings.Cloud.AWS)
                        .gcpProjectId("gcp_project_id")
                        .isEksApiPrivatelinkDisabled(true)
                        .isGcpByoiamEnabled(true)
                        .isPublicLoadBalancer(true)
                        .isSandboxesEnabled(true)
                        .loadBalancerType(DataPlane.ProvisioningSettings.LoadBalancerType.NLB)
                        .provisionerServiceAccount("provisioner_service_account")
                        .resourceGroupId("resource_group_id")
                        .roleArn("role_arn")
                        .traceStorage(DataPlane.ProvisioningSettings.TraceStorage.CLICKHOUSE)
                        .vpcCidr("vpc_cidr")
                        .build()
                )
                .region("region")
                .sandboxHosts(
                    DataPlane.SandboxHosts.builder()
                        .headroomHosts(0L)
                        .maxHosts(0L)
                        .maxHostsLimit(0L)
                        .minHosts(0L)
                        .build()
                )
                .status(DataPlane.Status.REQUESTED)
                .statusUpdatedAt("status_updated_at")
                .ttl(DataPlane.Ttl.builder().enabled(true).longDays(0L).shortDays(0L).build())
                .addWorkspace(DataPlane.Workspace.builder().id("id").name("name").build())
                .build()

        val roundtrippedDataPlane =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(dataPlane),
                jacksonTypeRef<DataPlane>(),
            )

        assertThat(roundtrippedDataPlane).isEqualTo(dataPlane)
    }
}
