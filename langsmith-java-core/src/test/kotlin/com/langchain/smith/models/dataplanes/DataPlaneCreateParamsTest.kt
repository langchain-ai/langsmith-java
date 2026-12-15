// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.langchain.smith.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DataPlaneCreateParamsTest {

    @Test
    fun create() {
        DataPlaneCreateParams.builder()
            .body(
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
            .build()
    }

    @Test
    fun body() {
        val params =
            DataPlaneCreateParams.builder()
                .body(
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
                                        .karpenterInstanceProfileName(
                                            "karpenter_instance_profile_name"
                                        )
                                        .roleNames(
                                            AwsDataPlaneCreateRequest.Byoiam.ResourceNames.RoleNames
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from("string"),
                                                )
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
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                DataPlaneCreateParams.Body.ofAwsDataPlaneCreateRequest(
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
                                        .karpenterInstanceProfileName(
                                            "karpenter_instance_profile_name"
                                        )
                                        .roleNames(
                                            AwsDataPlaneCreateRequest.Byoiam.ResourceNames.RoleNames
                                                .builder()
                                                .putAdditionalProperty(
                                                    "foo",
                                                    JsonValue.from("string"),
                                                )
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
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            DataPlaneCreateParams.builder()
                .body(
                    AwsDataPlaneCreateRequest.builder()
                        .name("name")
                        .region("region")
                        .roleArn("role_arn")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                DataPlaneCreateParams.Body.ofAwsDataPlaneCreateRequest(
                    AwsDataPlaneCreateRequest.builder()
                        .name("name")
                        .region("region")
                        .roleArn("role_arn")
                        .build()
                )
            )
    }
}
