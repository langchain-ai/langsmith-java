// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.auditlogs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AuditLogListOperationsResponseTest {

    @Test
    fun create() {
        val auditLogListOperationsResponse =
            AuditLogListOperationsResponse.builder().addOperation("string").build()

        assertThat(auditLogListOperationsResponse.operations()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val auditLogListOperationsResponse =
            AuditLogListOperationsResponse.builder().addOperation("string").build()

        val roundtrippedAuditLogListOperationsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(auditLogListOperationsResponse),
                jacksonTypeRef<AuditLogListOperationsResponse>(),
            )

        assertThat(roundtrippedAuditLogListOperationsResponse)
            .isEqualTo(auditLogListOperationsResponse)
    }
}
