package com.langchain.smith.services

import com.github.tomakehurst.wiremock.client.WireMock.*
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.langchain.smith.client.okhttp.LangsmithOkHttpClient
import com.langchain.smith.models.annotationqueues.items.ItemListParams
import java.time.Duration
import java.util.Optional
import java.util.concurrent.TimeUnit
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Timeout
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
@Timeout(15)
internal class AnnotationQueueItemPaginationTest {
    companion object {
        private const val PATH = "/api/v1/platform/annotation-queues/queue-1/items"
        private const val PREVIOUS = "before-item-3"

        private fun page(id: String, previousCursor: String?) =
            """{"items":[{"id":"$id","item_type":"RUN"}],"next_cursor":null,
            "previous_cursor":${previousCursor?.let { "\"$it\"" } ?: "null"}}"""
    }

    @ParameterizedTest(name = "async={0}")
    @ValueSource(booleans = [false, true])
    fun previousCursorWalksBackFromTheEnd(async: Boolean, server: WireMockRuntimeInfo) {
        stubFor(
            get(urlPathEqualTo(PATH))
                .withQueryParam("cursor", absent())
                .willReturn(okJson(page("item-3", PREVIOUS)))
        )
        stubFor(
            get(urlPathEqualTo(PATH))
                .withQueryParam("cursor", equalTo(PREVIOUS))
                .willReturn(okJson(page("item-2", null)))
        )
        val client =
            LangsmithOkHttpClient.builder()
                .baseUrl(server.httpBaseUrl)
                .apiKey("synthetic-test-key")
                .tenantId("synthetic-test-tenant")
                .timeout(Duration.ofSeconds(5))
                .maxRetries(0)
                .build()
        val params =
            ItemListParams.builder()
                .status(ItemListParams.Status.NEEDS_MY_REVIEW)
                .direction(ItemListParams.Direction.BACKWARD)
                .pageSize(1)
                .build()
        val list = { listParams: ItemListParams ->
            if (async) {
                val page =
                    client
                        .async()
                        .annotationQueues()
                        .items()
                        .list("queue-1", listParams)
                        .get(10, TimeUnit.SECONDS)
                page.items().map { it.id() } to page.previousCursor()
            } else {
                val page = client.annotationQueues().items().list("queue-1", listParams)
                page.items().map { it.id() } to page.previousCursor()
            }
        }

        try {
            val (lastIds, lastPrevious) = list(params)
            assertThat(lastIds).containsExactly(Optional.of("item-3"))
            assertThat(lastPrevious).contains(PREVIOUS)

            val (earlierIds, earlierPrevious) =
                list(params.toBuilder().cursor(lastPrevious).build())
            assertThat(earlierIds).containsExactly(Optional.of("item-2"))
            assertThat(earlierPrevious).isEmpty()
        } finally {
            client.close()
        }

        val requests = findAll(getRequestedFor(urlPathEqualTo(PATH)))
        assertThat(requests).hasSize(2)
        requests.forEach { request ->
            assertThat(request.queryParameter("status")?.firstValue()).isEqualTo("needs_my_review")
            assertThat(request.queryParameter("direction")?.firstValue()).isEqualTo("backward")
            assertThat(request.queryParameter("page_size")?.firstValue()).isEqualTo("1")
        }
    }
}
