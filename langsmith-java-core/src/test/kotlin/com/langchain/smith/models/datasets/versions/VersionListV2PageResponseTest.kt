// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.datasets.versions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import com.langchain.smith.models.datasets.DatasetVersion
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VersionListV2PageResponseTest {

    @Test
    fun create() {
        val versionListV2PageResponse =
            VersionListV2PageResponse.builder()
                .addItem(
                    DatasetVersion.builder()
                        .asOf(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addTag("string")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        assertThat(versionListV2PageResponse.items())
            .containsExactly(
                DatasetVersion.builder()
                    .asOf(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addTag("string")
                    .build()
            )
        assertThat(versionListV2PageResponse.nextCursor()).contains("next_cursor")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val versionListV2PageResponse =
            VersionListV2PageResponse.builder()
                .addItem(
                    DatasetVersion.builder()
                        .asOf(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addTag("string")
                        .build()
                )
                .nextCursor("next_cursor")
                .build()

        val roundtrippedVersionListV2PageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(versionListV2PageResponse),
                jacksonTypeRef<VersionListV2PageResponse>(),
            )

        assertThat(roundtrippedVersionListV2PageResponse).isEqualTo(versionListV2PageResponse)
    }
}
