// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sandboxes

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.core.JsonValue
import com.langchain.smith.models.sandboxes.commands.CommandCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CommandServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val commandServiceAsync = client.sandboxes().commands()

        val commandFuture =
            commandServiceAsync.create(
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
            )

        val command = commandFuture.get()
        command.validate()
    }
}
