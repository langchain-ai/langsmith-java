// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async

import com.langchain.smith.client.okhttp.LangsmithOkHttpClientAsync
import com.langchain.smith.core.JsonValue
import com.langchain.smith.models.sessions.CustomChartsSectionRequest
import com.langchain.smith.models.sessions.RunStatsGroupBy
import com.langchain.smith.models.sessions.SessionCreateParams
import com.langchain.smith.models.sessions.SessionCreateV2Params
import com.langchain.smith.models.sessions.SessionDashboardParams
import com.langchain.smith.models.sessions.SessionDeleteManyParams
import com.langchain.smith.models.sessions.SessionResolveParams
import com.langchain.smith.models.sessions.SessionRetrieveParams
import com.langchain.smith.models.sessions.SessionRetrieveV2Params
import com.langchain.smith.models.sessions.SessionUpdateParams
import com.langchain.smith.models.sessions.SessionUpdateV2Params
import com.langchain.smith.models.sessions.TimedeltaInput
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SessionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val tracerSessionWithoutVirtualFieldsFuture =
            sessionServiceAsync.create(
                SessionCreateParams.builder()
                    .upsert(true)
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .defaultDatasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .description("description")
                    .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addEvaluatorKey("string")
                    .extra(
                        SessionCreateParams.Extra.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .kickedOffBy("kicked_off_by")
                    .longlivedTtlDays(0L)
                    .name("name")
                    .numExamples(0L)
                    .numRepetitions(0L)
                    .referenceDatasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addTagValueId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .traceTier(SessionCreateParams.TraceTier.LONGLIVED)
                    .build()
            )

        val tracerSessionWithoutVirtualFields = tracerSessionWithoutVirtualFieldsFuture.get()
        tracerSessionWithoutVirtualFields.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val tracerSessionFuture =
            sessionServiceAsync.retrieve(
                SessionRetrieveParams.builder()
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .includeStats(true)
                    .statsStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .accept("accept")
                    .build()
            )

        val tracerSession = tracerSessionFuture.get()
        tracerSession.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val tracerSessionWithoutVirtualFieldsFuture =
            sessionServiceAsync.update(
                SessionUpdateParams.builder()
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .defaultDatasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .description("description")
                    .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .extra(
                        SessionUpdateParams.Extra.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .longlivedTtlDays(0L)
                    .name("name")
                    .traceTier(SessionUpdateParams.TraceTier.LONGLIVED)
                    .build()
            )

        val tracerSessionWithoutVirtualFields = tracerSessionWithoutVirtualFieldsFuture.get()
        tracerSessionWithoutVirtualFields.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val future = sessionServiceAsync.delete("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createV2() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val sessionFuture =
            sessionServiceAsync.createV2(
                SessionCreateV2Params.builder()
                    .upsert(true)
                    .type(SessionCreateV2Params.Type.PROJECT)
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .defaultDatasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .description("description")
                    .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addEvaluatorKey("string")
                    .extra(
                        SessionCreateV2Params.Extra.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .kickedOffBy("kicked_off_by")
                    .longlivedTtlDays(0L)
                    .name("name")
                    .numExamples(0L)
                    .numRepetitions(0L)
                    .referenceDatasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addTagValueId("string")
                    .traceTier(SessionCreateV2Params.TraceTier.LONG_LIVED)
                    .build()
            )

        val session = sessionFuture.get()
        session.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun dashboard() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val customChartsSectionFuture =
            sessionServiceAsync.dashboard(
                SessionDashboardParams.builder()
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .accept("accept")
                    .customChartsSectionRequest(
                        CustomChartsSectionRequest.builder()
                            .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .groupBy(
                                RunStatsGroupBy.builder()
                                    .attribute(RunStatsGroupBy.Attribute.NAME)
                                    .maxGroups(0L)
                                    .path("path")
                                    .build()
                            )
                            .omitData(true)
                            .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .stride(TimedeltaInput.builder().days(0L).hours(0L).minutes(0L).build())
                            .timezone("timezone")
                            .build()
                    )
                    .build()
            )

        val customChartsSection = customChartsSectionFuture.get()
        customChartsSection.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteMany() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val responseFuture =
            sessionServiceAsync.deleteMany(
                SessionDeleteManyParams.builder()
                    .addSessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteV2() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val future = sessionServiceAsync.deleteV2("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listV1() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val pageFuture = sessionServiceAsync.listV1()

        val page = pageFuture.get()
        page.items().forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listV2() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val pageFuture = sessionServiceAsync.listV2()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun resolve() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val responseFuture =
            sessionServiceAsync.resolve(
                SessionResolveParams.builder()
                    .kind(SessionResolveParams.Kind.AGENT)
                    .id("id")
                    .environment(SessionResolveParams.Environment.LOCAL)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveV2() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val sessionFuture =
            sessionServiceAsync.retrieveV2(
                SessionRetrieveV2Params.builder()
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .includeStats(true)
                    .statsStartTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val session = sessionFuture.get()
        session.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun updateV2() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val sessionFuture =
            sessionServiceAsync.updateV2(
                SessionUpdateV2Params.builder()
                    .sessionId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .defaultDatasetId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .description("description")
                    .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .extra(JsonValue.from(mapOf<String, Any>()))
                    .longlivedTtlDays(0L)
                    .name("name")
                    .traceTier(SessionUpdateV2Params.TraceTier.LONG_LIVED)
                    .build()
            )

        val session = sessionFuture.get()
        session.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client =
            LangsmithOkHttpClientAsync.builder()
                .apiKey("My API Key")
                .tenantId("My Tenant ID")
                .build()
        val sessionServiceAsync = client.sessions()

        val pageFuture = sessionServiceAsync.list()

        val page = pageFuture.get()
        page.items().forEach { it.validate() }
    }
}
