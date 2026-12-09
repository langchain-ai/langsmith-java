// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DataPlaneListResponseTest {

    @Test
    fun create() {
        val dataPlaneListResponse =
            DataPlaneListResponse.builder()
                .addDataPlane(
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
                                    DataPlane.ProvisioningSettings.Byoiam.builder()
                                        .isEnabled(true)
                                        .build()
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
                                .loadBalancerType(
                                    DataPlane.ProvisioningSettings.LoadBalancerType.NLB
                                )
                                .provisionerServiceAccount("provisioner_service_account")
                                .resourceGroupId("resource_group_id")
                                .roleArn("role_arn")
                                .traceStorage(
                                    DataPlane.ProvisioningSettings.TraceStorage.CLICKHOUSE
                                )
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
                        .ttl(
                            DataPlane.Ttl.builder().enabled(true).longDays(0L).shortDays(0L).build()
                        )
                        .addWorkspace(DataPlane.Workspace.builder().id("id").name("name").build())
                        .build()
                )
                .build()

        assertThat(dataPlaneListResponse.dataPlanes().getOrNull())
            .containsExactly(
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
                                DataPlane.ProvisioningSettings.Byoiam.builder()
                                    .isEnabled(true)
                                    .build()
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val dataPlaneListResponse =
            DataPlaneListResponse.builder()
                .addDataPlane(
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
                                    DataPlane.ProvisioningSettings.Byoiam.builder()
                                        .isEnabled(true)
                                        .build()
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
                                .loadBalancerType(
                                    DataPlane.ProvisioningSettings.LoadBalancerType.NLB
                                )
                                .provisionerServiceAccount("provisioner_service_account")
                                .resourceGroupId("resource_group_id")
                                .roleArn("role_arn")
                                .traceStorage(
                                    DataPlane.ProvisioningSettings.TraceStorage.CLICKHOUSE
                                )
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
                        .ttl(
                            DataPlane.Ttl.builder().enabled(true).longDays(0L).shortDays(0L).build()
                        )
                        .addWorkspace(DataPlane.Workspace.builder().id("id").name("name").build())
                        .build()
                )
                .build()

        val roundtrippedDataPlaneListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(dataPlaneListResponse),
                jacksonTypeRef<DataPlaneListResponse>(),
            )

        assertThat(roundtrippedDataPlaneListResponse).isEqualTo(dataPlaneListResponse)
    }
}
