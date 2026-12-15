// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.core.JsonValue
import com.langchain.smith.models.dataplanes.AwsDataPlaneCreateRequest
import com.langchain.smith.models.dataplanes.DataPlaneListParams
import com.langchain.smith.models.dataplanes.DataPlaneUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class DataPlaneServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val dataPlaneServiceAsync = client.dataPlanes()

        val dataPlaneFuture =
            dataPlaneServiceAsync.create(
                AwsDataPlaneCreateRequest.builder()
                    .name("name")
                    .region("region")
                    .roleArn("role_arn")
                    .addAdditionalTag(
                        AwsDataPlaneCreateRequest.AdditionalTag.builder()
                            .key("x")
                            .value("value")
                            .build()
                    )
                    .byoiam(
                        AwsDataPlaneCreateRequest.Byoiam.builder()
                            .isEnabled(true)
                            .resourceNames(
                                AwsDataPlaneCreateRequest.Byoiam.ResourceNames.builder()
                                    .karpenterInstanceProfileName("karpenter_instance_profile_name")
                                    .roleNames(
                                        AwsDataPlaneCreateRequest.Byoiam.ResourceNames.RoleNames
                                            .builder()
                                            .putAdditionalProperty("foo", JsonValue.from("string"))
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .byovpc(
                        AwsDataPlaneCreateRequest.Byovpc.builder()
                            .addPrivateAppSubnetId("string")
                            .addPrivateDbSubnetId("string")
                            .addPublicSubnetId("string")
                            .vpcId("vpc_id")
                            .build()
                    )
                    .customDomain(
                        AwsDataPlaneCreateRequest.CustomDomain.builder()
                            .certificateArn("certificate_arn")
                            .hostname("hostname")
                            .build()
                    )
                    .customerManagedKeys(
                        AwsDataPlaneCreateRequest.CustomerManagedKeys.builder()
                            .keyArn("key_arn")
                            .serviceKeyArns(
                                AwsDataPlaneCreateRequest.CustomerManagedKeys.ServiceKeyArns
                                    .builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .build()
                    )
                    .eksApiPrivatelinkDisabled(true)
                    .ingress(
                        AwsDataPlaneCreateRequest.Ingress.builder()
                            .addAllowedSourceCidr("string")
                            .build()
                    )
                    .isSandboxesEnabled(true)
                    .loadBalancerType(AwsDataPlaneCreateRequest.LoadBalancerType.NLB)
                    .publicLoadBalancer(true)
                    .tier(AwsDataPlaneCreateRequest.Tier.PROD)
                    .traceStorage(AwsDataPlaneCreateRequest.TraceStorage.CLICKHOUSE)
                    .vpcCidr("vpc_cidr")
                    .build()
            )

        val dataPlane = dataPlaneFuture.get()
        dataPlane.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val dataPlaneServiceAsync = client.dataPlanes()

        val dataPlaneFuture = dataPlaneServiceAsync.retrieve("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val dataPlane = dataPlaneFuture.get()
        dataPlane.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val dataPlaneServiceAsync = client.dataPlanes()

        val dataPlaneFuture =
            dataPlaneServiceAsync.update(
                DataPlaneUpdateParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .firewall(
                        DataPlaneUpdateParams.Firewall.builder()
                            .allowHttp(true)
                            .allowedCidrs(
                                DataPlaneUpdateParams.Firewall.AllowedCidrs.builder()
                                    .putAdditionalProperty("foo", JsonValue.from(listOf(0)))
                                    .build()
                            )
                            .addAllowedDomain("string")
                            .build()
                    )
                    .fleetOidc(
                        DataPlaneUpdateParams.FleetOidc.builder()
                            .audience("audience")
                            .emailClaim("email_claim")
                            .groupsClaim("groups_claim")
                            .isEnabled(true)
                            .issuerUrl("issuer_url")
                            .provider("provider")
                            .subjectClaim("subject_claim")
                            .tenantClaim("tenant_claim")
                            .tenantMappings(
                                DataPlaneUpdateParams.FleetOidc.TenantMappings.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .build()
                    )
                    .ingress(
                        DataPlaneUpdateParams.Ingress.builder()
                            .addAllowedSourceCidr("string")
                            .build()
                    )
                    .maintenanceWindow("maintenance_window")
                    .sandboxHosts(
                        DataPlaneUpdateParams.SandboxHosts.builder()
                            .headroomHosts(0L)
                            .maxHosts(1L)
                            .minHosts(1L)
                            .build()
                    )
                    .ttl(
                        DataPlaneUpdateParams.Ttl.builder()
                            .enabled(true)
                            .longDays(0L)
                            .shortDays(0L)
                            .build()
                    )
                    .build()
            )

        val dataPlane = dataPlaneFuture.get()
        dataPlane.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val dataPlaneServiceAsync = client.dataPlanes()

        val dataPlanesFuture =
            dataPlaneServiceAsync.list(
                DataPlaneListParams.builder().view(DataPlaneListParams.View.FULL).build()
            )

        val dataPlanes = dataPlanesFuture.get()
        dataPlanes.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val dataPlaneServiceAsync = client.dataPlanes()

        val dataPlaneFuture = dataPlaneServiceAsync.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val dataPlane = dataPlaneFuture.get()
        dataPlane.validate()
    }
}
