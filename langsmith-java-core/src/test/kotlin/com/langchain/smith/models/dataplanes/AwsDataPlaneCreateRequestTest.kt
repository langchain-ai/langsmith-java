// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AwsDataPlaneCreateRequestTest {

    @Test
    fun create() {
        val awsDataPlaneCreateRequest =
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
                            AwsDataPlaneCreateRequest.CustomerManagedKeys.ServiceKeyArns.builder()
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

        assertThat(awsDataPlaneCreateRequest.name()).isEqualTo("name")
        assertThat(awsDataPlaneCreateRequest.region()).isEqualTo("region")
        assertThat(awsDataPlaneCreateRequest.roleArn()).isEqualTo("role_arn")
        assertThat(awsDataPlaneCreateRequest.additionalTags().getOrNull())
            .containsExactly(
                AwsDataPlaneCreateRequest.AdditionalTag.builder().key("x").value("value").build()
            )
        assertThat(awsDataPlaneCreateRequest.byoiam())
            .contains(
                AwsDataPlaneCreateRequest.Byoiam.builder()
                    .isEnabled(true)
                    .resourceNames(
                        AwsDataPlaneCreateRequest.Byoiam.ResourceNames.builder()
                            .karpenterInstanceProfileName("karpenter_instance_profile_name")
                            .roleNames(
                                AwsDataPlaneCreateRequest.Byoiam.ResourceNames.RoleNames.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("string"))
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(awsDataPlaneCreateRequest.byovpc())
            .contains(
                AwsDataPlaneCreateRequest.Byovpc.builder()
                    .addPrivateAppSubnetId("string")
                    .addPrivateDbSubnetId("string")
                    .addPublicSubnetId("string")
                    .vpcId("vpc_id")
                    .build()
            )
        assertThat(awsDataPlaneCreateRequest.customDomain())
            .contains(
                AwsDataPlaneCreateRequest.CustomDomain.builder()
                    .certificateArn("certificate_arn")
                    .hostname("hostname")
                    .build()
            )
        assertThat(awsDataPlaneCreateRequest.customerManagedKeys())
            .contains(
                AwsDataPlaneCreateRequest.CustomerManagedKeys.builder()
                    .keyArn("key_arn")
                    .serviceKeyArns(
                        AwsDataPlaneCreateRequest.CustomerManagedKeys.ServiceKeyArns.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .build()
            )
        assertThat(awsDataPlaneCreateRequest.eksApiPrivatelinkDisabled()).contains(true)
        assertThat(awsDataPlaneCreateRequest.ingress())
            .contains(
                AwsDataPlaneCreateRequest.Ingress.builder().addAllowedSourceCidr("string").build()
            )
        assertThat(awsDataPlaneCreateRequest.isSandboxesEnabled()).contains(true)
        assertThat(awsDataPlaneCreateRequest.loadBalancerType())
            .contains(AwsDataPlaneCreateRequest.LoadBalancerType.NLB)
        assertThat(awsDataPlaneCreateRequest.publicLoadBalancer()).contains(true)
        assertThat(awsDataPlaneCreateRequest.tier()).contains(AwsDataPlaneCreateRequest.Tier.PROD)
        assertThat(awsDataPlaneCreateRequest.traceStorage())
            .contains(AwsDataPlaneCreateRequest.TraceStorage.CLICKHOUSE)
        assertThat(awsDataPlaneCreateRequest.vpcCidr()).contains("vpc_cidr")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val awsDataPlaneCreateRequest =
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
                            AwsDataPlaneCreateRequest.CustomerManagedKeys.ServiceKeyArns.builder()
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

        val roundtrippedAwsDataPlaneCreateRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(awsDataPlaneCreateRequest),
                jacksonTypeRef<AwsDataPlaneCreateRequest>(),
            )

        assertThat(roundtrippedAwsDataPlaneCreateRequest).isEqualTo(awsDataPlaneCreateRequest)
    }
}
