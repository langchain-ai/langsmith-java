// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.langchain.smith.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DataPlaneUpdateParamsTest {

    @Test
    fun create() {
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
            .ingress(DataPlaneUpdateParams.Ingress.builder().addAllowedSourceCidr("string").build())
            .maintenanceWindow("maintenance_window")
            .sandboxHosts(
                DataPlaneUpdateParams.SandboxHosts.builder()
                    .headroomHosts(0L)
                    .maxHosts(1L)
                    .minHosts(1L)
                    .build()
            )
            .ttl(
                DataPlaneUpdateParams.Ttl.builder().enabled(true).longDays(0L).shortDays(0L).build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            DataPlaneUpdateParams.builder().id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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
                    DataPlaneUpdateParams.Ingress.builder().addAllowedSourceCidr("string").build()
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

        val body = params._body()

        assertThat(body.firewall())
            .contains(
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
        assertThat(body.fleetOidc())
            .contains(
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
        assertThat(body.ingress())
            .contains(
                DataPlaneUpdateParams.Ingress.builder().addAllowedSourceCidr("string").build()
            )
        assertThat(body.maintenanceWindow()).contains("maintenance_window")
        assertThat(body.sandboxHosts())
            .contains(
                DataPlaneUpdateParams.SandboxHosts.builder()
                    .headroomHosts(0L)
                    .maxHosts(1L)
                    .minHosts(1L)
                    .build()
            )
        assertThat(body.ttl())
            .contains(
                DataPlaneUpdateParams.Ttl.builder().enabled(true).longDays(0L).shortDays(0L).build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            DataPlaneUpdateParams.builder().id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e").build()

        val body = params._body()
    }
}
