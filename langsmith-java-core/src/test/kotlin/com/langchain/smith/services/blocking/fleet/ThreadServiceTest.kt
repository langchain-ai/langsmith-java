// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.fleet

import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.core.JsonValue
import com.langchain.smith.models.fleet.threads.ThreadCreateParams
import com.langchain.smith.models.fleet.threads.ThreadRetrieveParams
import com.langchain.smith.models.fleet.threads.ThreadUpdateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ThreadServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val threadService = client.fleet().threads()

        val thread =
            threadService.create(
                ThreadCreateParams.builder()
                    .agentId("11111111-1111-1111-1111-111111111111")
                    .ifExists(ThreadCreateParams.IfExists.DO_NOTHING)
                    .metadata(
                        ThreadCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .options(
                        ThreadCreateParams.Options.builder()
                            .shouldProvisionSandbox(true)
                            .testRun(true)
                            .build()
                    )
                    .threadId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        thread.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val threadService = client.fleet().threads()

        val thread =
            threadService.retrieve(
                ThreadRetrieveParams.builder()
                    .threadId("thread_id")
                    .addInclude(ThreadRetrieveParams.Include.AGENT)
                    .addSelect("string")
                    .build()
            )

        thread.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val threadService = client.fleet().threads()

        val thread =
            threadService.update(
                ThreadUpdateParams.builder()
                    .threadId("thread_id")
                    .metadata(
                        ThreadUpdateParams.Metadata.builder()
                            .isPinned(true)
                            .isTestRun(true)
                            .readStatus(true)
                            .sandboxRecreatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .title("title")
                    .build()
            )

        thread.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val threadService = client.fleet().threads()

        val page = threadService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun activateSandbox() {
        val client =
            LangsmithOkHttpClient.builder().apiKey("My API Key").tenantId("My Tenant ID").build()
        val threadService = client.fleet().threads()

        val response = threadService.activateSandbox("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        response.validate()
    }
}
