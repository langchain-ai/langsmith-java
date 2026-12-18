// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.runs.users

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserQueryResponseTest {

    @Test
    fun create() {
        val userQueryResponse =
            UserQueryResponse.builder()
                .isPartial(true)
                .addItem(
                    UserQueryResponse.Item.builder()
                        .errorCount(0L)
                        .lastSeen(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .statsStatus(UserQueryResponse.Item.StatsStatus.PENDING)
                        .traceCount(0L)
                        .userId("user_id")
                        .errorRate(0.0)
                        .latencyP50Seconds(0.0)
                        .latencyP99Seconds(0.0)
                        .totalCost(0.0)
                        .totalTokens(0L)
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(userQueryResponse.isPartial()).isEqualTo(true)
        assertThat(userQueryResponse.items())
            .containsExactly(
                UserQueryResponse.Item.builder()
                    .errorCount(0L)
                    .lastSeen(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .statsStatus(UserQueryResponse.Item.StatsStatus.PENDING)
                    .traceCount(0L)
                    .userId("user_id")
                    .errorRate(0.0)
                    .latencyP50Seconds(0.0)
                    .latencyP99Seconds(0.0)
                    .totalCost(0.0)
                    .totalTokens(0L)
                    .build()
            )
        assertThat(userQueryResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userQueryResponse =
            UserQueryResponse.builder()
                .isPartial(true)
                .addItem(
                    UserQueryResponse.Item.builder()
                        .errorCount(0L)
                        .lastSeen(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .statsStatus(UserQueryResponse.Item.StatsStatus.PENDING)
                        .traceCount(0L)
                        .userId("user_id")
                        .errorRate(0.0)
                        .latencyP50Seconds(0.0)
                        .latencyP99Seconds(0.0)
                        .totalCost(0.0)
                        .totalTokens(0L)
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedUserQueryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userQueryResponse),
                jacksonTypeRef<UserQueryResponse>(),
            )

        assertThat(roundtrippedUserQueryResponse).isEqualTo(userQueryResponse)
    }
}
