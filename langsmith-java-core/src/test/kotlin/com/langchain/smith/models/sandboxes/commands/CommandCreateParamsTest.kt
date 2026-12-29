// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.commands

import com.langchain.smith.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommandCreateParamsTest {

    @Test
    fun create() {
        CommandCreateParams.builder()
            .sandboxId("sandbox_id")
            .command("string")
            .commandId("command_id")
            .keepAlive(true)
            .onExit(
                CommandCreateParams.OnExit.builder()
                    .url("url")
                    .headers(
                        CommandCreateParams.OnExit.Headers.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .metadata(
                        CommandCreateParams.OnExit.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )
            .runConfig(
                CommandCreateParams.RunConfig.builder()
                    .envVars(
                        CommandCreateParams.RunConfig.EnvVars.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .user("user")
                    .workDir("work_dir")
                    .build()
            )
            .shell("shell")
            .stdin("U3RhaW5sZXNzIHJvY2tz")
            .timeoutSeconds(0L)
            .build()
    }

    @Test
    fun pathParams() {
        val params = CommandCreateParams.builder().sandboxId("sandbox_id").command("string").build()

        assertThat(params._pathParam(0)).isEqualTo("sandbox_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            CommandCreateParams.builder()
                .sandboxId("sandbox_id")
                .command("string")
                .commandId("command_id")
                .keepAlive(true)
                .onExit(
                    CommandCreateParams.OnExit.builder()
                        .url("url")
                        .headers(
                            CommandCreateParams.OnExit.Headers.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .metadata(
                            CommandCreateParams.OnExit.Metadata.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .build()
                )
                .runConfig(
                    CommandCreateParams.RunConfig.builder()
                        .envVars(
                            CommandCreateParams.RunConfig.EnvVars.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .user("user")
                        .workDir("work_dir")
                        .build()
                )
                .shell("shell")
                .stdin("U3RhaW5sZXNzIHJvY2tz")
                .timeoutSeconds(0L)
                .build()

        val body = params._body()

        assertThat(body.command()).isEqualTo(CommandCreateParams.Command.ofString("string"))
        assertThat(body.commandId()).contains("command_id")
        assertThat(body.keepAlive()).contains(true)
        assertThat(body.onExit())
            .contains(
                CommandCreateParams.OnExit.builder()
                    .url("url")
                    .headers(
                        CommandCreateParams.OnExit.Headers.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .metadata(
                        CommandCreateParams.OnExit.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )
        assertThat(body.runConfig())
            .contains(
                CommandCreateParams.RunConfig.builder()
                    .envVars(
                        CommandCreateParams.RunConfig.EnvVars.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .user("user")
                    .workDir("work_dir")
                    .build()
            )
        assertThat(body.shell()).contains("shell")
        assertThat(body.stdin()).contains("U3RhaW5sZXNzIHJvY2tz")
        assertThat(body.timeoutSeconds()).contains(0L)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CommandCreateParams.builder().sandboxId("sandbox_id").command("string").build()

        val body = params._body()

        assertThat(body.command()).isEqualTo(CommandCreateParams.Command.ofString("string"))
    }
}
