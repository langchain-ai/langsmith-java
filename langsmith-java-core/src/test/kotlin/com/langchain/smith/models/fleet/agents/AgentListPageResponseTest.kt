// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.agents

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentListPageResponseTest {

    @Test
    fun create() {
        val agentListPageResponse =
            AgentListPageResponse.builder()
                .grantsEnforced(true)
                .addItem(
                    AgentListResponse.builder()
                        .id("11111111-1111-1111-1111-111111111111")
                        .accessLevel(AgentListResponse.AccessLevel.WRITE)
                        .archivedAt(OffsetDateTime.parse("2026-10-05T15:00:00Z"))
                        .backend(
                            AgentListResponse.Backend.builder()
                                .computerEnvironment(
                                    AgentListResponse.Backend.ComputerEnvironment.builder()
                                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                        .build()
                                )
                                .sandboxConfig(
                                    AgentListResponse.Backend.SandboxConfig.builder()
                                        .deleteAfterStopSeconds(1200L)
                                        .idleTtlSeconds(600L)
                                        .addPolicyId("string")
                                        .sandboxId("sandbox_id")
                                        .sandboxSlug("sandbox_slug")
                                        .scope(AgentListResponse.Backend.SandboxConfig.Scope.THREAD)
                                        .snapshotId("550e8400-e29b-41d4-a716-446655440000")
                                        .status("status")
                                        .build()
                                )
                                .type(AgentListResponse.Backend.Type.SANDBOX)
                                .build()
                        )
                        .canManage(true)
                        .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                        .description("Researches topics and drafts summaries.")
                        .display(
                            AgentListResponse.Display.builder()
                                .icon("Rocket02")
                                .iconColor("blue")
                                .build()
                        )
                        .extras(
                            AgentListResponse.Extras.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .isOwner(true)
                        .locked(false)
                        .lockedAt(OffsetDateTime.parse("2026-11-01T00:00:00Z"))
                        .lockedBy("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                        .lockedByApiKeyId("3c2b1a09-8f7e-4d6c-5b4a-392817061524")
                        .model(
                            AgentListResponse.Model.builder()
                                .id("anthropic:claude-sonnet-4-6")
                                .build()
                        )
                        .name("Research Assistant")
                        .options(
                            AgentListResponse.Options.builder()
                                .traceInputsOutputs(true)
                                .userTimezone("America/New_York")
                                .build()
                        )
                        .owner(
                            AgentListResponse.Owner.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .name("Ada Lovelace")
                                .build()
                        )
                        .ownerId("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                        .permissions(
                            AgentListResponse.Permissions.builder()
                                .identity(AgentListResponse.Permissions.Identity.PERSONAL)
                                .sharedUsers(
                                    AgentListResponse.Permissions.SharedUsers.builder()
                                        .addRead("string")
                                        .addRun("string")
                                        .addUpdate("string")
                                        .addWrite("string")
                                        .build()
                                )
                                .tenantAccessLevel(
                                    AgentListResponse.Permissions.TenantAccessLevel.READ
                                )
                                .visibility(AgentListResponse.Permissions.Visibility.TENANT)
                                .build()
                        )
                        .tracing(
                            AgentListResponse.Tracing.builder()
                                .mode(AgentListResponse.Tracing.Mode.DEDICATED)
                                .projectId("0193c1d2-7a4b-7c3d-9e8f-1a2b3c4d5e6f")
                                .projectName("research-assistant")
                                .build()
                        )
                        .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(agentListPageResponse.grantsEnforced()).contains(true)
        assertThat(agentListPageResponse.items().getOrNull())
            .containsExactly(
                AgentListResponse.builder()
                    .id("11111111-1111-1111-1111-111111111111")
                    .accessLevel(AgentListResponse.AccessLevel.WRITE)
                    .archivedAt(OffsetDateTime.parse("2026-10-05T15:00:00Z"))
                    .backend(
                        AgentListResponse.Backend.builder()
                            .computerEnvironment(
                                AgentListResponse.Backend.ComputerEnvironment.builder()
                                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                    .build()
                            )
                            .sandboxConfig(
                                AgentListResponse.Backend.SandboxConfig.builder()
                                    .deleteAfterStopSeconds(1200L)
                                    .idleTtlSeconds(600L)
                                    .addPolicyId("string")
                                    .sandboxId("sandbox_id")
                                    .sandboxSlug("sandbox_slug")
                                    .scope(AgentListResponse.Backend.SandboxConfig.Scope.THREAD)
                                    .snapshotId("550e8400-e29b-41d4-a716-446655440000")
                                    .status("status")
                                    .build()
                            )
                            .type(AgentListResponse.Backend.Type.SANDBOX)
                            .build()
                    )
                    .canManage(true)
                    .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                    .description("Researches topics and drafts summaries.")
                    .display(
                        AgentListResponse.Display.builder()
                            .icon("Rocket02")
                            .iconColor("blue")
                            .build()
                    )
                    .extras(
                        AgentListResponse.Extras.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .isOwner(true)
                    .locked(false)
                    .lockedAt(OffsetDateTime.parse("2026-11-01T00:00:00Z"))
                    .lockedBy("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                    .lockedByApiKeyId("3c2b1a09-8f7e-4d6c-5b4a-392817061524")
                    .model(
                        AgentListResponse.Model.builder().id("anthropic:claude-sonnet-4-6").build()
                    )
                    .name("Research Assistant")
                    .options(
                        AgentListResponse.Options.builder()
                            .traceInputsOutputs(true)
                            .userTimezone("America/New_York")
                            .build()
                    )
                    .owner(
                        AgentListResponse.Owner.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .name("Ada Lovelace")
                            .build()
                    )
                    .ownerId("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                    .permissions(
                        AgentListResponse.Permissions.builder()
                            .identity(AgentListResponse.Permissions.Identity.PERSONAL)
                            .sharedUsers(
                                AgentListResponse.Permissions.SharedUsers.builder()
                                    .addRead("string")
                                    .addRun("string")
                                    .addUpdate("string")
                                    .addWrite("string")
                                    .build()
                            )
                            .tenantAccessLevel(AgentListResponse.Permissions.TenantAccessLevel.READ)
                            .visibility(AgentListResponse.Permissions.Visibility.TENANT)
                            .build()
                    )
                    .tracing(
                        AgentListResponse.Tracing.builder()
                            .mode(AgentListResponse.Tracing.Mode.DEDICATED)
                            .projectId("0193c1d2-7a4b-7c3d-9e8f-1a2b3c4d5e6f")
                            .projectName("research-assistant")
                            .build()
                    )
                    .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                    .build()
            )
        assertThat(agentListPageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val agentListPageResponse =
            AgentListPageResponse.builder()
                .grantsEnforced(true)
                .addItem(
                    AgentListResponse.builder()
                        .id("11111111-1111-1111-1111-111111111111")
                        .accessLevel(AgentListResponse.AccessLevel.WRITE)
                        .archivedAt(OffsetDateTime.parse("2026-10-05T15:00:00Z"))
                        .backend(
                            AgentListResponse.Backend.builder()
                                .computerEnvironment(
                                    AgentListResponse.Backend.ComputerEnvironment.builder()
                                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                        .build()
                                )
                                .sandboxConfig(
                                    AgentListResponse.Backend.SandboxConfig.builder()
                                        .deleteAfterStopSeconds(1200L)
                                        .idleTtlSeconds(600L)
                                        .addPolicyId("string")
                                        .sandboxId("sandbox_id")
                                        .sandboxSlug("sandbox_slug")
                                        .scope(AgentListResponse.Backend.SandboxConfig.Scope.THREAD)
                                        .snapshotId("550e8400-e29b-41d4-a716-446655440000")
                                        .status("status")
                                        .build()
                                )
                                .type(AgentListResponse.Backend.Type.SANDBOX)
                                .build()
                        )
                        .canManage(true)
                        .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                        .description("Researches topics and drafts summaries.")
                        .display(
                            AgentListResponse.Display.builder()
                                .icon("Rocket02")
                                .iconColor("blue")
                                .build()
                        )
                        .extras(
                            AgentListResponse.Extras.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .isOwner(true)
                        .locked(false)
                        .lockedAt(OffsetDateTime.parse("2026-11-01T00:00:00Z"))
                        .lockedBy("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                        .lockedByApiKeyId("3c2b1a09-8f7e-4d6c-5b4a-392817061524")
                        .model(
                            AgentListResponse.Model.builder()
                                .id("anthropic:claude-sonnet-4-6")
                                .build()
                        )
                        .name("Research Assistant")
                        .options(
                            AgentListResponse.Options.builder()
                                .traceInputsOutputs(true)
                                .userTimezone("America/New_York")
                                .build()
                        )
                        .owner(
                            AgentListResponse.Owner.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .name("Ada Lovelace")
                                .build()
                        )
                        .ownerId("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                        .permissions(
                            AgentListResponse.Permissions.builder()
                                .identity(AgentListResponse.Permissions.Identity.PERSONAL)
                                .sharedUsers(
                                    AgentListResponse.Permissions.SharedUsers.builder()
                                        .addRead("string")
                                        .addRun("string")
                                        .addUpdate("string")
                                        .addWrite("string")
                                        .build()
                                )
                                .tenantAccessLevel(
                                    AgentListResponse.Permissions.TenantAccessLevel.READ
                                )
                                .visibility(AgentListResponse.Permissions.Visibility.TENANT)
                                .build()
                        )
                        .tracing(
                            AgentListResponse.Tracing.builder()
                                .mode(AgentListResponse.Tracing.Mode.DEDICATED)
                                .projectId("0193c1d2-7a4b-7c3d-9e8f-1a2b3c4d5e6f")
                                .projectName("research-assistant")
                                .build()
                        )
                        .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedAgentListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentListPageResponse),
                jacksonTypeRef<AgentListPageResponse>(),
            )

        assertThat(roundtrippedAgentListPageResponse).isEqualTo(agentListPageResponse)
    }
}
