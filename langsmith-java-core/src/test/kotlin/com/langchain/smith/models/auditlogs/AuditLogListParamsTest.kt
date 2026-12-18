// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.auditlogs

import com.langchain.smith.core.http.QueryParams
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AuditLogListParamsTest {

    @Test
    fun create() {
        AuditLogListParams.builder()
            .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .addActorApiKeyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .addActorApiKeyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .addActorLsUserId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .addActorLsUserId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .cursor("cursor")
            .limit(1L)
            .addOperation(AuditLogListParams.Operation.CREATE_API_KEY)
            .addOperation(AuditLogListParams.Operation.DELETE_API_KEY)
            .pageSize(1L)
            .addResourceId("string")
            .addResourceId("string")
            .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AuditLogListParams.builder()
                .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addActorApiKeyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addActorApiKeyId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addActorLsUserId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addActorLsUserId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .cursor("cursor")
                .limit(1L)
                .addOperation(AuditLogListParams.Operation.CREATE_API_KEY)
                .addOperation(AuditLogListParams.Operation.DELETE_API_KEY)
                .pageSize(1L)
                .addResourceId("string")
                .addResourceId("string")
                .workspaceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("end_time", "2019-12-27T18:11:19.117Z")
                    .put("start_time", "2019-12-27T18:11:19.117Z")
                    .put("actor_api_key_ids", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("actor_api_key_ids", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("actor_ls_user_ids", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("actor_ls_user_ids", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("cursor", "cursor")
                    .put("limit", "1")
                    .put("operations", "create_api_key")
                    .put("operations", "delete_api_key")
                    .put("page_size", "1")
                    .put("resource_ids", "string")
                    .put("resource_ids", "string")
                    .put("workspace_id", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            AuditLogListParams.builder()
                .endTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .startTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("end_time", "2019-12-27T18:11:19.117Z")
                    .put("start_time", "2019-12-27T18:11:19.117Z")
                    .build()
            )
    }
}
