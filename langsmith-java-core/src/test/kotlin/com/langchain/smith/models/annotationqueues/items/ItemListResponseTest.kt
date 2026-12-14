// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.items

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ItemListResponseTest {

    @Test
    fun create() {
        val itemListResponse =
            ItemListResponse.builder()
                .id("id")
                .addedAt("added_at")
                .agreementState(AnnotationQueueItemAgreementState.AGREED)
                .addAssignedTo("string")
                .addCompletedBy("string")
                .effectiveAddedAt("effective_added_at")
                .hasUnresolvedKeys(true)
                .itemType(ItemListResponse.ItemType.RUN)
                .keyAgreements(
                    ItemListResponse.KeyAgreements.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "answer" to
                                        mapOf(
                                            "score" to 0,
                                            "scores" to listOf(0),
                                            "value" to "value",
                                            "values" to listOf("string"),
                                        ),
                                    "has_final" to true,
                                    "state" to "agreed",
                                )
                            ),
                        )
                        .build()
                )
                .lastReviewedTime("last_reviewed_time")
                .projectId("project_id")
                .queueId("queue_id")
                .addReservedBy("string")
                .runId("run_id")
                .sourceProposedExampleId("source_proposed_example_id")
                .sourceRuleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .sourceType(ItemListResponse.SourceType.RULE)
                .startTime("start_time")
                .threadId("thread_id")
                .build()

        assertThat(itemListResponse.id()).contains("id")
        assertThat(itemListResponse.addedAt()).contains("added_at")
        assertThat(itemListResponse.agreementState())
            .contains(AnnotationQueueItemAgreementState.AGREED)
        assertThat(itemListResponse.assignedTo().getOrNull()).containsExactly("string")
        assertThat(itemListResponse.completedBy().getOrNull()).containsExactly("string")
        assertThat(itemListResponse.effectiveAddedAt()).contains("effective_added_at")
        assertThat(itemListResponse.hasUnresolvedKeys()).contains(true)
        assertThat(itemListResponse.itemType()).contains(ItemListResponse.ItemType.RUN)
        assertThat(itemListResponse.keyAgreements())
            .contains(
                ItemListResponse.KeyAgreements.builder()
                    .putAdditionalProperty(
                        "foo",
                        JsonValue.from(
                            mapOf(
                                "answer" to
                                    mapOf(
                                        "score" to 0,
                                        "scores" to listOf(0),
                                        "value" to "value",
                                        "values" to listOf("string"),
                                    ),
                                "has_final" to true,
                                "state" to "agreed",
                            )
                        ),
                    )
                    .build()
            )
        assertThat(itemListResponse.lastReviewedTime()).contains("last_reviewed_time")
        assertThat(itemListResponse.projectId()).contains("project_id")
        assertThat(itemListResponse.queueId()).contains("queue_id")
        assertThat(itemListResponse.reservedBy().getOrNull()).containsExactly("string")
        assertThat(itemListResponse.runId()).contains("run_id")
        assertThat(itemListResponse.sourceProposedExampleId())
            .contains("source_proposed_example_id")
        assertThat(itemListResponse.sourceRuleId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(itemListResponse.sourceType()).contains(ItemListResponse.SourceType.RULE)
        assertThat(itemListResponse.startTime()).contains("start_time")
        assertThat(itemListResponse.threadId()).contains("thread_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val itemListResponse =
            ItemListResponse.builder()
                .id("id")
                .addedAt("added_at")
                .agreementState(AnnotationQueueItemAgreementState.AGREED)
                .addAssignedTo("string")
                .addCompletedBy("string")
                .effectiveAddedAt("effective_added_at")
                .hasUnresolvedKeys(true)
                .itemType(ItemListResponse.ItemType.RUN)
                .keyAgreements(
                    ItemListResponse.KeyAgreements.builder()
                        .putAdditionalProperty(
                            "foo",
                            JsonValue.from(
                                mapOf(
                                    "answer" to
                                        mapOf(
                                            "score" to 0,
                                            "scores" to listOf(0),
                                            "value" to "value",
                                            "values" to listOf("string"),
                                        ),
                                    "has_final" to true,
                                    "state" to "agreed",
                                )
                            ),
                        )
                        .build()
                )
                .lastReviewedTime("last_reviewed_time")
                .projectId("project_id")
                .queueId("queue_id")
                .addReservedBy("string")
                .runId("run_id")
                .sourceProposedExampleId("source_proposed_example_id")
                .sourceRuleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .sourceType(ItemListResponse.SourceType.RULE)
                .startTime("start_time")
                .threadId("thread_id")
                .build()

        val roundtrippedItemListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(itemListResponse),
                jacksonTypeRef<ItemListResponse>(),
            )

        assertThat(roundtrippedItemListResponse).isEqualTo(itemListResponse)
    }
}
