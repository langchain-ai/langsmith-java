// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.agents

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentRetrieveResponseTest {

    @Test
    fun create() {
        val agentRetrieveResponse =
            AgentRetrieveResponse.builder()
                .id("11111111-1111-1111-1111-111111111111")
                .accessLevel(AgentRetrieveResponse.AccessLevel.WRITE)
                .archivedAt(OffsetDateTime.parse("2026-10-05T15:00:00Z"))
                .backend(
                    AgentRetrieveResponse.Backend.builder()
                        .computerEnvironment(
                            AgentRetrieveResponse.Backend.ComputerEnvironment.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .build()
                        )
                        .sandboxConfig(
                            AgentRetrieveResponse.Backend.SandboxConfig.builder()
                                .deleteAfterStopSeconds(1200L)
                                .idleTtlSeconds(600L)
                                .addPolicyId("string")
                                .sandboxId("sandbox_id")
                                .sandboxSlug("sandbox_slug")
                                .scope(AgentRetrieveResponse.Backend.SandboxConfig.Scope.THREAD)
                                .snapshotId("550e8400-e29b-41d4-a716-446655440000")
                                .status("status")
                                .build()
                        )
                        .type(AgentRetrieveResponse.Backend.Type.SANDBOX)
                        .build()
                )
                .canManage(true)
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .description("Researches topics and drafts summaries.")
                .display(
                    AgentRetrieveResponse.Display.builder()
                        .icon("Rocket02")
                        .iconColor("blue")
                        .build()
                )
                .extras(
                    AgentRetrieveResponse.Extras.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .files(
                    AgentRetrieveResponse.Files.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "commit_id" to "commit_id",
                                    "content" to "# AGENTS.md\n\nYou are a helpful agent.",
                                    "encoding" to "utf-8",
                                    "repo_handle" to "summarizer",
                                    "type" to "file",
                                )
                            ),
                        )
                        .build()
                )
                .instructions("instructions")
                .isOwner(true)
                .locked(false)
                .lockedAt(OffsetDateTime.parse("2026-11-01T00:00:00Z"))
                .lockedBy("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                .lockedByApiKeyId("3c2b1a09-8f7e-4d6c-5b4a-392817061524")
                .model(
                    AgentRetrieveResponse.Model.builder().id("anthropic:claude-sonnet-4-6").build()
                )
                .name("Research Assistant")
                .options(
                    AgentRetrieveResponse.Options.builder()
                        .traceInputsOutputs(true)
                        .userTimezone("America/New_York")
                        .build()
                )
                .owner(
                    AgentRetrieveResponse.Owner.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .name("Ada Lovelace")
                        .build()
                )
                .ownerId("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                .permissions(
                    AgentRetrieveResponse.Permissions.builder()
                        .identity(AgentRetrieveResponse.Permissions.Identity.PERSONAL)
                        .sharedUsers(
                            AgentRetrieveResponse.Permissions.SharedUsers.builder()
                                .addRead("string")
                                .addRun("string")
                                .addUpdate("string")
                                .addWrite("string")
                                .build()
                        )
                        .tenantAccessLevel(AgentRetrieveResponse.Permissions.TenantAccessLevel.READ)
                        .visibility(AgentRetrieveResponse.Permissions.Visibility.TENANT)
                        .build()
                )
                .registry(
                    AgentRetrieveResponse.Registry.builder()
                        .id("id")
                        .addEnvironment(
                            AgentRetrieveResponse.Registry.Environment.builder()
                                .id("id")
                                .agentId("agent_id")
                                .environment(
                                    AgentRetrieveResponse.Registry.Environment.InnerEnvironment
                                        .LOCAL
                                )
                                .tracerSessionId("tracer_session_id")
                                .tracerSessionName("tracer_session_name")
                                .build()
                        )
                        .name("name")
                        .sourceType(AgentRetrieveResponse.Registry.SourceType.LSD)
                        .tagKeyId("tag_key_id")
                        .tagValueId("tag_value_id")
                        .build()
                )
                .revision("rev_3f9a2b1c")
                .addSubagent(
                    AgentRetrieveResponse.Subagent.builder()
                        .description("Researches a topic and summarises findings.")
                        .instructions("instructions")
                        .model(
                            AgentRetrieveResponse.Subagent.Model.builder()
                                .id("anthropic:claude-sonnet-4-6")
                                .build()
                        )
                        .name("researcher")
                        .systemPrompt(
                            "You are a research assistant. Use the available tools to gather information."
                        )
                        .tools(
                            AgentRetrieveResponse.Subagent.Tools.builder()
                                .interruptConfig(JsonValue.from(mapOf<String, Any>()))
                                .addTool(
                                    AgentRetrieveResponse.Subagent.Tools.Tool.builder()
                                        .displayName("read_url_content")
                                        .mcpServerName("Fleet")
                                        .mcpServerUrl("https://tools.example.com")
                                        .name("read_url_content")
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .systemPrompt("You are a helpful research assistant.")
                .tools(
                    AgentRetrieveResponse.Tools.builder()
                        .interruptConfig(JsonValue.from(mapOf<String, Any>()))
                        .addTool(
                            AgentRetrieveResponse.Tools.Tool.builder()
                                .displayName("read_url_content")
                                .mcpServerName("Fleet")
                                .mcpServerUrl("https://tools.example.com")
                                .name("read_url_content")
                                .build()
                        )
                        .build()
                )
                .tracing(
                    AgentRetrieveResponse.Tracing.builder()
                        .mode(AgentRetrieveResponse.Tracing.Mode.DEDICATED)
                        .projectId("0193c1d2-7a4b-7c3d-9e8f-1a2b3c4d5e6f")
                        .projectName("research-assistant")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        assertThat(agentRetrieveResponse.id()).contains("11111111-1111-1111-1111-111111111111")
        assertThat(agentRetrieveResponse.accessLevel())
            .contains(AgentRetrieveResponse.AccessLevel.WRITE)
        assertThat(agentRetrieveResponse.archivedAt())
            .contains(OffsetDateTime.parse("2026-10-05T15:00:00Z"))
        assertThat(agentRetrieveResponse.backend())
            .contains(
                AgentRetrieveResponse.Backend.builder()
                    .computerEnvironment(
                        AgentRetrieveResponse.Backend.ComputerEnvironment.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .build()
                    )
                    .sandboxConfig(
                        AgentRetrieveResponse.Backend.SandboxConfig.builder()
                            .deleteAfterStopSeconds(1200L)
                            .idleTtlSeconds(600L)
                            .addPolicyId("string")
                            .sandboxId("sandbox_id")
                            .sandboxSlug("sandbox_slug")
                            .scope(AgentRetrieveResponse.Backend.SandboxConfig.Scope.THREAD)
                            .snapshotId("550e8400-e29b-41d4-a716-446655440000")
                            .status("status")
                            .build()
                    )
                    .type(AgentRetrieveResponse.Backend.Type.SANDBOX)
                    .build()
            )
        assertThat(agentRetrieveResponse.canManage()).contains(true)
        assertThat(agentRetrieveResponse.createdAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
        assertThat(agentRetrieveResponse.description())
            .contains("Researches topics and drafts summaries.")
        assertThat(agentRetrieveResponse.display())
            .contains(
                AgentRetrieveResponse.Display.builder().icon("Rocket02").iconColor("blue").build()
            )
        assertThat(agentRetrieveResponse.extras())
            .contains(
                AgentRetrieveResponse.Extras.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(agentRetrieveResponse.files())
            .contains(
                AgentRetrieveResponse.Files.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "commit_id" to "commit_id",
                                "content" to "# AGENTS.md\n\nYou are a helpful agent.",
                                "encoding" to "utf-8",
                                "repo_handle" to "summarizer",
                                "type" to "file",
                            )
                        ),
                    )
                    .build()
            )
        assertThat(agentRetrieveResponse.instructions()).contains("instructions")
        assertThat(agentRetrieveResponse.isOwner()).contains(true)
        assertThat(agentRetrieveResponse.locked()).contains(false)
        assertThat(agentRetrieveResponse.lockedAt())
            .contains(OffsetDateTime.parse("2026-11-01T00:00:00Z"))
        assertThat(agentRetrieveResponse.lockedBy())
            .contains("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
        assertThat(agentRetrieveResponse.lockedByApiKeyId())
            .contains("3c2b1a09-8f7e-4d6c-5b4a-392817061524")
        assertThat(agentRetrieveResponse.model())
            .contains(
                AgentRetrieveResponse.Model.builder().id("anthropic:claude-sonnet-4-6").build()
            )
        assertThat(agentRetrieveResponse.name()).contains("Research Assistant")
        assertThat(agentRetrieveResponse.options())
            .contains(
                AgentRetrieveResponse.Options.builder()
                    .traceInputsOutputs(true)
                    .userTimezone("America/New_York")
                    .build()
            )
        assertThat(agentRetrieveResponse.owner())
            .contains(
                AgentRetrieveResponse.Owner.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .name("Ada Lovelace")
                    .build()
            )
        assertThat(agentRetrieveResponse.ownerId()).contains("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
        assertThat(agentRetrieveResponse.permissions())
            .contains(
                AgentRetrieveResponse.Permissions.builder()
                    .identity(AgentRetrieveResponse.Permissions.Identity.PERSONAL)
                    .sharedUsers(
                        AgentRetrieveResponse.Permissions.SharedUsers.builder()
                            .addRead("string")
                            .addRun("string")
                            .addUpdate("string")
                            .addWrite("string")
                            .build()
                    )
                    .tenantAccessLevel(AgentRetrieveResponse.Permissions.TenantAccessLevel.READ)
                    .visibility(AgentRetrieveResponse.Permissions.Visibility.TENANT)
                    .build()
            )
        assertThat(agentRetrieveResponse.registry())
            .contains(
                AgentRetrieveResponse.Registry.builder()
                    .id("id")
                    .addEnvironment(
                        AgentRetrieveResponse.Registry.Environment.builder()
                            .id("id")
                            .agentId("agent_id")
                            .environment(
                                AgentRetrieveResponse.Registry.Environment.InnerEnvironment.LOCAL
                            )
                            .tracerSessionId("tracer_session_id")
                            .tracerSessionName("tracer_session_name")
                            .build()
                    )
                    .name("name")
                    .sourceType(AgentRetrieveResponse.Registry.SourceType.LSD)
                    .tagKeyId("tag_key_id")
                    .tagValueId("tag_value_id")
                    .build()
            )
        assertThat(agentRetrieveResponse.revision()).contains("rev_3f9a2b1c")
        assertThat(agentRetrieveResponse.subagents().getOrNull())
            .containsExactly(
                AgentRetrieveResponse.Subagent.builder()
                    .description("Researches a topic and summarises findings.")
                    .instructions("instructions")
                    .model(
                        AgentRetrieveResponse.Subagent.Model.builder()
                            .id("anthropic:claude-sonnet-4-6")
                            .build()
                    )
                    .name("researcher")
                    .systemPrompt(
                        "You are a research assistant. Use the available tools to gather information."
                    )
                    .tools(
                        AgentRetrieveResponse.Subagent.Tools.builder()
                            .interruptConfig(JsonValue.from(mapOf<String, Any>()))
                            .addTool(
                                AgentRetrieveResponse.Subagent.Tools.Tool.builder()
                                    .displayName("read_url_content")
                                    .mcpServerName("Fleet")
                                    .mcpServerUrl("https://tools.example.com")
                                    .name("read_url_content")
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(agentRetrieveResponse.systemPrompt())
            .contains("You are a helpful research assistant.")
        assertThat(agentRetrieveResponse.tools())
            .contains(
                AgentRetrieveResponse.Tools.builder()
                    .interruptConfig(JsonValue.from(mapOf<String, Any>()))
                    .addTool(
                        AgentRetrieveResponse.Tools.Tool.builder()
                            .displayName("read_url_content")
                            .mcpServerName("Fleet")
                            .mcpServerUrl("https://tools.example.com")
                            .name("read_url_content")
                            .build()
                    )
                    .build()
            )
        assertThat(agentRetrieveResponse.tracing())
            .contains(
                AgentRetrieveResponse.Tracing.builder()
                    .mode(AgentRetrieveResponse.Tracing.Mode.DEDICATED)
                    .projectId("0193c1d2-7a4b-7c3d-9e8f-1a2b3c4d5e6f")
                    .projectName("research-assistant")
                    .build()
            )
        assertThat(agentRetrieveResponse.updatedAt())
            .contains(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val agentRetrieveResponse =
            AgentRetrieveResponse.builder()
                .id("11111111-1111-1111-1111-111111111111")
                .accessLevel(AgentRetrieveResponse.AccessLevel.WRITE)
                .archivedAt(OffsetDateTime.parse("2026-10-05T15:00:00Z"))
                .backend(
                    AgentRetrieveResponse.Backend.builder()
                        .computerEnvironment(
                            AgentRetrieveResponse.Backend.ComputerEnvironment.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .build()
                        )
                        .sandboxConfig(
                            AgentRetrieveResponse.Backend.SandboxConfig.builder()
                                .deleteAfterStopSeconds(1200L)
                                .idleTtlSeconds(600L)
                                .addPolicyId("string")
                                .sandboxId("sandbox_id")
                                .sandboxSlug("sandbox_slug")
                                .scope(AgentRetrieveResponse.Backend.SandboxConfig.Scope.THREAD)
                                .snapshotId("550e8400-e29b-41d4-a716-446655440000")
                                .status("status")
                                .build()
                        )
                        .type(AgentRetrieveResponse.Backend.Type.SANDBOX)
                        .build()
                )
                .canManage(true)
                .createdAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .description("Researches topics and drafts summaries.")
                .display(
                    AgentRetrieveResponse.Display.builder()
                        .icon("Rocket02")
                        .iconColor("blue")
                        .build()
                )
                .extras(
                    AgentRetrieveResponse.Extras.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .files(
                    AgentRetrieveResponse.Files.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "commit_id" to "commit_id",
                                    "content" to "# AGENTS.md\n\nYou are a helpful agent.",
                                    "encoding" to "utf-8",
                                    "repo_handle" to "summarizer",
                                    "type" to "file",
                                )
                            ),
                        )
                        .build()
                )
                .instructions("instructions")
                .isOwner(true)
                .locked(false)
                .lockedAt(OffsetDateTime.parse("2026-11-01T00:00:00Z"))
                .lockedBy("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                .lockedByApiKeyId("3c2b1a09-8f7e-4d6c-5b4a-392817061524")
                .model(
                    AgentRetrieveResponse.Model.builder().id("anthropic:claude-sonnet-4-6").build()
                )
                .name("Research Assistant")
                .options(
                    AgentRetrieveResponse.Options.builder()
                        .traceInputsOutputs(true)
                        .userTimezone("America/New_York")
                        .build()
                )
                .owner(
                    AgentRetrieveResponse.Owner.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .name("Ada Lovelace")
                        .build()
                )
                .ownerId("7f8e9d0c-1b2a-3948-5766-8594a3b2c1d0")
                .permissions(
                    AgentRetrieveResponse.Permissions.builder()
                        .identity(AgentRetrieveResponse.Permissions.Identity.PERSONAL)
                        .sharedUsers(
                            AgentRetrieveResponse.Permissions.SharedUsers.builder()
                                .addRead("string")
                                .addRun("string")
                                .addUpdate("string")
                                .addWrite("string")
                                .build()
                        )
                        .tenantAccessLevel(AgentRetrieveResponse.Permissions.TenantAccessLevel.READ)
                        .visibility(AgentRetrieveResponse.Permissions.Visibility.TENANT)
                        .build()
                )
                .registry(
                    AgentRetrieveResponse.Registry.builder()
                        .id("id")
                        .addEnvironment(
                            AgentRetrieveResponse.Registry.Environment.builder()
                                .id("id")
                                .agentId("agent_id")
                                .environment(
                                    AgentRetrieveResponse.Registry.Environment.InnerEnvironment
                                        .LOCAL
                                )
                                .tracerSessionId("tracer_session_id")
                                .tracerSessionName("tracer_session_name")
                                .build()
                        )
                        .name("name")
                        .sourceType(AgentRetrieveResponse.Registry.SourceType.LSD)
                        .tagKeyId("tag_key_id")
                        .tagValueId("tag_value_id")
                        .build()
                )
                .revision("rev_3f9a2b1c")
                .addSubagent(
                    AgentRetrieveResponse.Subagent.builder()
                        .description("Researches a topic and summarises findings.")
                        .instructions("instructions")
                        .model(
                            AgentRetrieveResponse.Subagent.Model.builder()
                                .id("anthropic:claude-sonnet-4-6")
                                .build()
                        )
                        .name("researcher")
                        .systemPrompt(
                            "You are a research assistant. Use the available tools to gather information."
                        )
                        .tools(
                            AgentRetrieveResponse.Subagent.Tools.builder()
                                .interruptConfig(JsonValue.from(mapOf<String, Any>()))
                                .addTool(
                                    AgentRetrieveResponse.Subagent.Tools.Tool.builder()
                                        .displayName("read_url_content")
                                        .mcpServerName("Fleet")
                                        .mcpServerUrl("https://tools.example.com")
                                        .name("read_url_content")
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .systemPrompt("You are a helpful research assistant.")
                .tools(
                    AgentRetrieveResponse.Tools.builder()
                        .interruptConfig(JsonValue.from(mapOf<String, Any>()))
                        .addTool(
                            AgentRetrieveResponse.Tools.Tool.builder()
                                .displayName("read_url_content")
                                .mcpServerName("Fleet")
                                .mcpServerUrl("https://tools.example.com")
                                .name("read_url_content")
                                .build()
                        )
                        .build()
                )
                .tracing(
                    AgentRetrieveResponse.Tracing.builder()
                        .mode(AgentRetrieveResponse.Tracing.Mode.DEDICATED)
                        .projectId("0193c1d2-7a4b-7c3d-9e8f-1a2b3c4d5e6f")
                        .projectName("research-assistant")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2026-01-15T09:30:00Z"))
                .build()

        val roundtrippedAgentRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentRetrieveResponse),
                jacksonTypeRef<AgentRetrieveResponse>(),
            )

        assertThat(roundtrippedAgentRetrieveResponse).isEqualTo(agentRetrieveResponse)
    }
}
