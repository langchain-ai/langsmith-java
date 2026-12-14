// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.annotationqueues.items

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.Enum
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ItemListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val addedAt: JsonField<String>,
    private val agreementState: JsonField<AnnotationQueueItemAgreementState>,
    private val assignedTo: JsonField<List<String>>,
    private val completedBy: JsonField<List<String>>,
    private val effectiveAddedAt: JsonField<String>,
    private val hasUnresolvedKeys: JsonField<Boolean>,
    private val itemType: JsonField<ItemType>,
    private val keyAgreements: JsonField<KeyAgreements>,
    private val lastReviewedTime: JsonField<String>,
    private val projectId: JsonField<String>,
    private val queueId: JsonField<String>,
    private val reservedBy: JsonField<List<String>>,
    private val runId: JsonField<String>,
    private val sourceProposedExampleId: JsonField<String>,
    private val sourceRuleId: JsonField<String>,
    private val sourceType: JsonField<SourceType>,
    private val startTime: JsonField<String>,
    private val threadId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("added_at") @ExcludeMissing addedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("agreement_state")
        @ExcludeMissing
        agreementState: JsonField<AnnotationQueueItemAgreementState> = JsonMissing.of(),
        @JsonProperty("assigned_to")
        @ExcludeMissing
        assignedTo: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("completed_by")
        @ExcludeMissing
        completedBy: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("effective_added_at")
        @ExcludeMissing
        effectiveAddedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("has_unresolved_keys")
        @ExcludeMissing
        hasUnresolvedKeys: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("item_type") @ExcludeMissing itemType: JsonField<ItemType> = JsonMissing.of(),
        @JsonProperty("key_agreements")
        @ExcludeMissing
        keyAgreements: JsonField<KeyAgreements> = JsonMissing.of(),
        @JsonProperty("last_reviewed_time")
        @ExcludeMissing
        lastReviewedTime: JsonField<String> = JsonMissing.of(),
        @JsonProperty("project_id") @ExcludeMissing projectId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("queue_id") @ExcludeMissing queueId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reserved_by")
        @ExcludeMissing
        reservedBy: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("run_id") @ExcludeMissing runId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("source_proposed_example_id")
        @ExcludeMissing
        sourceProposedExampleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("source_rule_id")
        @ExcludeMissing
        sourceRuleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("source_type")
        @ExcludeMissing
        sourceType: JsonField<SourceType> = JsonMissing.of(),
        @JsonProperty("start_time") @ExcludeMissing startTime: JsonField<String> = JsonMissing.of(),
        @JsonProperty("thread_id") @ExcludeMissing threadId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        addedAt,
        agreementState,
        assignedTo,
        completedBy,
        effectiveAddedAt,
        hasUnresolvedKeys,
        itemType,
        keyAgreements,
        lastReviewedTime,
        projectId,
        queueId,
        reservedBy,
        runId,
        sourceProposedExampleId,
        sourceRuleId,
        sourceType,
        startTime,
        threadId,
        mutableMapOf(),
    )

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun addedAt(): Optional<String> = addedAt.getOptional("added_at")

    /**
     * Whether the item's reviewers agreed across its rubric keys.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun agreementState(): Optional<AnnotationQueueItemAgreementState> =
        agreementState.getOptional("agreement_state")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun assignedTo(): Optional<List<String>> = assignedTo.getOptional("assigned_to")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun completedBy(): Optional<List<String>> = completedBy.getOptional("completed_by")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun effectiveAddedAt(): Optional<String> = effectiveAddedAt.getOptional("effective_added_at")

    /**
     * True while a key the reviewers disagreed on has no final answer.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun hasUnresolvedKeys(): Optional<Boolean> =
        hasUnresolvedKeys.getOptional("has_unresolved_keys")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun itemType(): Optional<ItemType> = itemType.getOptional("item_type")

    /**
     * The reviewers' result for each rubric key.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun keyAgreements(): Optional<KeyAgreements> = keyAgreements.getOptional("key_agreements")

    /**
     * LastReviewedTime is always present on the wire (null until reviewed).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lastReviewedTime(): Optional<String> = lastReviewedTime.getOptional("last_reviewed_time")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun projectId(): Optional<String> = projectId.getOptional("project_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun queueId(): Optional<String> = queueId.getOptional("queue_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reservedBy(): Optional<List<String>> = reservedBy.getOptional("reserved_by")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun runId(): Optional<String> = runId.getOptional("run_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sourceProposedExampleId(): Optional<String> =
        sourceProposedExampleId.getOptional("source_proposed_example_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sourceRuleId(): Optional<String> = sourceRuleId.getOptional("source_rule_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sourceType(): Optional<SourceType> = sourceType.getOptional("source_type")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startTime(): Optional<String> = startTime.getOptional("start_time")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun threadId(): Optional<String> = threadId.getOptional("thread_id")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [addedAt].
     *
     * Unlike [addedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("added_at") @ExcludeMissing fun _addedAt(): JsonField<String> = addedAt

    /**
     * Returns the raw JSON value of [agreementState].
     *
     * Unlike [agreementState], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("agreement_state")
    @ExcludeMissing
    fun _agreementState(): JsonField<AnnotationQueueItemAgreementState> = agreementState

    /**
     * Returns the raw JSON value of [assignedTo].
     *
     * Unlike [assignedTo], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("assigned_to")
    @ExcludeMissing
    fun _assignedTo(): JsonField<List<String>> = assignedTo

    /**
     * Returns the raw JSON value of [completedBy].
     *
     * Unlike [completedBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("completed_by")
    @ExcludeMissing
    fun _completedBy(): JsonField<List<String>> = completedBy

    /**
     * Returns the raw JSON value of [effectiveAddedAt].
     *
     * Unlike [effectiveAddedAt], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("effective_added_at")
    @ExcludeMissing
    fun _effectiveAddedAt(): JsonField<String> = effectiveAddedAt

    /**
     * Returns the raw JSON value of [hasUnresolvedKeys].
     *
     * Unlike [hasUnresolvedKeys], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("has_unresolved_keys")
    @ExcludeMissing
    fun _hasUnresolvedKeys(): JsonField<Boolean> = hasUnresolvedKeys

    /**
     * Returns the raw JSON value of [itemType].
     *
     * Unlike [itemType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("item_type") @ExcludeMissing fun _itemType(): JsonField<ItemType> = itemType

    /**
     * Returns the raw JSON value of [keyAgreements].
     *
     * Unlike [keyAgreements], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("key_agreements")
    @ExcludeMissing
    fun _keyAgreements(): JsonField<KeyAgreements> = keyAgreements

    /**
     * Returns the raw JSON value of [lastReviewedTime].
     *
     * Unlike [lastReviewedTime], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("last_reviewed_time")
    @ExcludeMissing
    fun _lastReviewedTime(): JsonField<String> = lastReviewedTime

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

    /**
     * Returns the raw JSON value of [queueId].
     *
     * Unlike [queueId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("queue_id") @ExcludeMissing fun _queueId(): JsonField<String> = queueId

    /**
     * Returns the raw JSON value of [reservedBy].
     *
     * Unlike [reservedBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reserved_by")
    @ExcludeMissing
    fun _reservedBy(): JsonField<List<String>> = reservedBy

    /**
     * Returns the raw JSON value of [runId].
     *
     * Unlike [runId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("run_id") @ExcludeMissing fun _runId(): JsonField<String> = runId

    /**
     * Returns the raw JSON value of [sourceProposedExampleId].
     *
     * Unlike [sourceProposedExampleId], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("source_proposed_example_id")
    @ExcludeMissing
    fun _sourceProposedExampleId(): JsonField<String> = sourceProposedExampleId

    /**
     * Returns the raw JSON value of [sourceRuleId].
     *
     * Unlike [sourceRuleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source_rule_id")
    @ExcludeMissing
    fun _sourceRuleId(): JsonField<String> = sourceRuleId

    /**
     * Returns the raw JSON value of [sourceType].
     *
     * Unlike [sourceType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source_type")
    @ExcludeMissing
    fun _sourceType(): JsonField<SourceType> = sourceType

    /**
     * Returns the raw JSON value of [startTime].
     *
     * Unlike [startTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("start_time") @ExcludeMissing fun _startTime(): JsonField<String> = startTime

    /**
     * Returns the raw JSON value of [threadId].
     *
     * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("thread_id") @ExcludeMissing fun _threadId(): JsonField<String> = threadId

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /** Returns a mutable builder for constructing an instance of [ItemListResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ItemListResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var addedAt: JsonField<String> = JsonMissing.of()
        private var agreementState: JsonField<AnnotationQueueItemAgreementState> = JsonMissing.of()
        private var assignedTo: JsonField<MutableList<String>>? = null
        private var completedBy: JsonField<MutableList<String>>? = null
        private var effectiveAddedAt: JsonField<String> = JsonMissing.of()
        private var hasUnresolvedKeys: JsonField<Boolean> = JsonMissing.of()
        private var itemType: JsonField<ItemType> = JsonMissing.of()
        private var keyAgreements: JsonField<KeyAgreements> = JsonMissing.of()
        private var lastReviewedTime: JsonField<String> = JsonMissing.of()
        private var projectId: JsonField<String> = JsonMissing.of()
        private var queueId: JsonField<String> = JsonMissing.of()
        private var reservedBy: JsonField<MutableList<String>>? = null
        private var runId: JsonField<String> = JsonMissing.of()
        private var sourceProposedExampleId: JsonField<String> = JsonMissing.of()
        private var sourceRuleId: JsonField<String> = JsonMissing.of()
        private var sourceType: JsonField<SourceType> = JsonMissing.of()
        private var startTime: JsonField<String> = JsonMissing.of()
        private var threadId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(itemListResponse: ItemListResponse) = apply {
            id = itemListResponse.id
            addedAt = itemListResponse.addedAt
            agreementState = itemListResponse.agreementState
            assignedTo = itemListResponse.assignedTo.map { it.toMutableList() }
            completedBy = itemListResponse.completedBy.map { it.toMutableList() }
            effectiveAddedAt = itemListResponse.effectiveAddedAt
            hasUnresolvedKeys = itemListResponse.hasUnresolvedKeys
            itemType = itemListResponse.itemType
            keyAgreements = itemListResponse.keyAgreements
            lastReviewedTime = itemListResponse.lastReviewedTime
            projectId = itemListResponse.projectId
            queueId = itemListResponse.queueId
            reservedBy = itemListResponse.reservedBy.map { it.toMutableList() }
            runId = itemListResponse.runId
            sourceProposedExampleId = itemListResponse.sourceProposedExampleId
            sourceRuleId = itemListResponse.sourceRuleId
            sourceType = itemListResponse.sourceType
            startTime = itemListResponse.startTime
            threadId = itemListResponse.threadId
            additionalProperties = itemListResponse.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun addedAt(addedAt: String) = addedAt(JsonField.of(addedAt))

        /**
         * Sets [Builder.addedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.addedAt] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun addedAt(addedAt: JsonField<String>) = apply { this.addedAt = addedAt }

        /** Whether the item's reviewers agreed across its rubric keys. */
        fun agreementState(agreementState: AnnotationQueueItemAgreementState) =
            agreementState(JsonField.of(agreementState))

        /**
         * Sets [Builder.agreementState] to an arbitrary JSON value.
         *
         * You should usually call [Builder.agreementState] with a well-typed
         * [AnnotationQueueItemAgreementState] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun agreementState(agreementState: JsonField<AnnotationQueueItemAgreementState>) = apply {
            this.agreementState = agreementState
        }

        fun assignedTo(assignedTo: List<String>) = assignedTo(JsonField.of(assignedTo))

        /**
         * Sets [Builder.assignedTo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assignedTo] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun assignedTo(assignedTo: JsonField<List<String>>) = apply {
            this.assignedTo = assignedTo.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [Builder.assignedTo].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAssignedTo(assignedTo: String) = apply {
            this.assignedTo =
                (this.assignedTo ?: JsonField.of(mutableListOf())).also {
                    checkKnown("assignedTo", it).add(assignedTo)
                }
        }

        fun completedBy(completedBy: List<String>) = completedBy(JsonField.of(completedBy))

        /**
         * Sets [Builder.completedBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.completedBy] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun completedBy(completedBy: JsonField<List<String>>) = apply {
            this.completedBy = completedBy.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [Builder.completedBy].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCompletedBy(completedBy: String) = apply {
            this.completedBy =
                (this.completedBy ?: JsonField.of(mutableListOf())).also {
                    checkKnown("completedBy", it).add(completedBy)
                }
        }

        fun effectiveAddedAt(effectiveAddedAt: String) =
            effectiveAddedAt(JsonField.of(effectiveAddedAt))

        /**
         * Sets [Builder.effectiveAddedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.effectiveAddedAt] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun effectiveAddedAt(effectiveAddedAt: JsonField<String>) = apply {
            this.effectiveAddedAt = effectiveAddedAt
        }

        /** True while a key the reviewers disagreed on has no final answer. */
        fun hasUnresolvedKeys(hasUnresolvedKeys: Boolean) =
            hasUnresolvedKeys(JsonField.of(hasUnresolvedKeys))

        /**
         * Sets [Builder.hasUnresolvedKeys] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hasUnresolvedKeys] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun hasUnresolvedKeys(hasUnresolvedKeys: JsonField<Boolean>) = apply {
            this.hasUnresolvedKeys = hasUnresolvedKeys
        }

        fun itemType(itemType: ItemType) = itemType(JsonField.of(itemType))

        /**
         * Sets [Builder.itemType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.itemType] with a well-typed [ItemType] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun itemType(itemType: JsonField<ItemType>) = apply { this.itemType = itemType }

        /** The reviewers' result for each rubric key. */
        fun keyAgreements(keyAgreements: KeyAgreements) = keyAgreements(JsonField.of(keyAgreements))

        /**
         * Sets [Builder.keyAgreements] to an arbitrary JSON value.
         *
         * You should usually call [Builder.keyAgreements] with a well-typed [KeyAgreements] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun keyAgreements(keyAgreements: JsonField<KeyAgreements>) = apply {
            this.keyAgreements = keyAgreements
        }

        /** LastReviewedTime is always present on the wire (null until reviewed). */
        fun lastReviewedTime(lastReviewedTime: String) =
            lastReviewedTime(JsonField.of(lastReviewedTime))

        /**
         * Sets [Builder.lastReviewedTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastReviewedTime] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun lastReviewedTime(lastReviewedTime: JsonField<String>) = apply {
            this.lastReviewedTime = lastReviewedTime
        }

        fun projectId(projectId: String) = projectId(JsonField.of(projectId))

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

        fun queueId(queueId: String) = queueId(JsonField.of(queueId))

        /**
         * Sets [Builder.queueId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.queueId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun queueId(queueId: JsonField<String>) = apply { this.queueId = queueId }

        fun reservedBy(reservedBy: List<String>) = reservedBy(JsonField.of(reservedBy))

        /**
         * Sets [Builder.reservedBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reservedBy] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun reservedBy(reservedBy: JsonField<List<String>>) = apply {
            this.reservedBy = reservedBy.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [Builder.reservedBy].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addReservedBy(reservedBy: String) = apply {
            this.reservedBy =
                (this.reservedBy ?: JsonField.of(mutableListOf())).also {
                    checkKnown("reservedBy", it).add(reservedBy)
                }
        }

        fun runId(runId: String) = runId(JsonField.of(runId))

        /**
         * Sets [Builder.runId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun runId(runId: JsonField<String>) = apply { this.runId = runId }

        fun sourceProposedExampleId(sourceProposedExampleId: String) =
            sourceProposedExampleId(JsonField.of(sourceProposedExampleId))

        /**
         * Sets [Builder.sourceProposedExampleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sourceProposedExampleId] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun sourceProposedExampleId(sourceProposedExampleId: JsonField<String>) = apply {
            this.sourceProposedExampleId = sourceProposedExampleId
        }

        fun sourceRuleId(sourceRuleId: String) = sourceRuleId(JsonField.of(sourceRuleId))

        /**
         * Sets [Builder.sourceRuleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sourceRuleId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sourceRuleId(sourceRuleId: JsonField<String>) = apply {
            this.sourceRuleId = sourceRuleId
        }

        fun sourceType(sourceType: SourceType?) = sourceType(JsonField.ofNullable(sourceType))

        /** Alias for calling [Builder.sourceType] with `sourceType.orElse(null)`. */
        fun sourceType(sourceType: Optional<SourceType>) = sourceType(sourceType.getOrNull())

        /**
         * Sets [Builder.sourceType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sourceType] with a well-typed [SourceType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sourceType(sourceType: JsonField<SourceType>) = apply { this.sourceType = sourceType }

        fun startTime(startTime: String) = startTime(JsonField.of(startTime))

        /**
         * Sets [Builder.startTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startTime] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun startTime(startTime: JsonField<String>) = apply { this.startTime = startTime }

        fun threadId(threadId: String) = threadId(JsonField.of(threadId))

        /**
         * Sets [Builder.threadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threadId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun threadId(threadId: JsonField<String>) = apply { this.threadId = threadId }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [ItemListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ItemListResponse =
            ItemListResponse(
                id,
                addedAt,
                agreementState,
                (assignedTo ?: JsonMissing.of()).map { it.toImmutable() },
                (completedBy ?: JsonMissing.of()).map { it.toImmutable() },
                effectiveAddedAt,
                hasUnresolvedKeys,
                itemType,
                keyAgreements,
                lastReviewedTime,
                projectId,
                queueId,
                (reservedBy ?: JsonMissing.of()).map { it.toImmutable() },
                runId,
                sourceProposedExampleId,
                sourceRuleId,
                sourceType,
                startTime,
                threadId,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws LangChainInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): ItemListResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        addedAt()
        agreementState().ifPresent { it.validate() }
        assignedTo()
        completedBy()
        effectiveAddedAt()
        hasUnresolvedKeys()
        itemType().ifPresent { it.validate() }
        keyAgreements().ifPresent { it.validate() }
        lastReviewedTime()
        projectId()
        queueId()
        reservedBy()
        runId()
        sourceProposedExampleId()
        sourceRuleId()
        sourceType().ifPresent { it.validate() }
        startTime()
        threadId()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: LangChainInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (addedAt.asKnown().isPresent) 1 else 0) +
            (agreementState.asKnown().getOrNull()?.validity() ?: 0) +
            (assignedTo.asKnown().getOrNull()?.size ?: 0) +
            (completedBy.asKnown().getOrNull()?.size ?: 0) +
            (if (effectiveAddedAt.asKnown().isPresent) 1 else 0) +
            (if (hasUnresolvedKeys.asKnown().isPresent) 1 else 0) +
            (itemType.asKnown().getOrNull()?.validity() ?: 0) +
            (keyAgreements.asKnown().getOrNull()?.validity() ?: 0) +
            (if (lastReviewedTime.asKnown().isPresent) 1 else 0) +
            (if (projectId.asKnown().isPresent) 1 else 0) +
            (if (queueId.asKnown().isPresent) 1 else 0) +
            (reservedBy.asKnown().getOrNull()?.size ?: 0) +
            (if (runId.asKnown().isPresent) 1 else 0) +
            (if (sourceProposedExampleId.asKnown().isPresent) 1 else 0) +
            (if (sourceRuleId.asKnown().isPresent) 1 else 0) +
            (sourceType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (startTime.asKnown().isPresent) 1 else 0) +
            (if (threadId.asKnown().isPresent) 1 else 0)

    class ItemType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val RUN = of("RUN")

            @JvmField val THREAD = of("THREAD")

            @JvmStatic fun of(value: String) = ItemType(JsonField.of(value))
        }

        /** An enum containing [ItemType]'s known values. */
        enum class Known {
            RUN,
            THREAD,
        }

        /**
         * An enum containing [ItemType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ItemType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RUN,
            THREAD,
            /** An enum member indicating that [ItemType] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                RUN -> Value.RUN
                THREAD -> Value.THREAD
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws LangChainInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                RUN -> Known.RUN
                THREAD -> Known.THREAD
                else -> throw LangChainInvalidDataException("Unknown ItemType: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                LangChainInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): ItemType = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LangChainInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ItemType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The reviewers' result for each rubric key. */
    class KeyAgreements
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [KeyAgreements]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [KeyAgreements]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(keyAgreements: KeyAgreements) = apply {
                additionalProperties = keyAgreements.additionalProperties.toMutableMap()
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [KeyAgreements].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): KeyAgreements = KeyAgreements(additionalProperties.toImmutable())
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): KeyAgreements = apply {
            if (validated) {
                return@apply
            }

            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LangChainInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is KeyAgreements && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "KeyAgreements{additionalProperties=$additionalProperties}"
    }

    class SourceType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val RULE = of("RULE")

            @JvmField val UI = of("UI")

            @JvmField val API = of("API")

            @JvmField val BULK_ADD = of("BULK_ADD")

            @JvmField val FLAG_ISSUE = of("FLAG_ISSUE")

            @JvmStatic fun of(value: String) = SourceType(JsonField.of(value))
        }

        /** An enum containing [SourceType]'s known values. */
        enum class Known {
            RULE,
            UI,
            API,
            BULK_ADD,
            FLAG_ISSUE,
        }

        /**
         * An enum containing [SourceType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SourceType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RULE,
            UI,
            API,
            BULK_ADD,
            FLAG_ISSUE,
            /**
             * An enum member indicating that [SourceType] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                RULE -> Value.RULE
                UI -> Value.UI
                API -> Value.API
                BULK_ADD -> Value.BULK_ADD
                FLAG_ISSUE -> Value.FLAG_ISSUE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws LangChainInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                RULE -> Known.RULE
                UI -> Known.UI
                API -> Known.API
                BULK_ADD -> Known.BULK_ADD
                FLAG_ISSUE -> Known.FLAG_ISSUE
                else -> throw LangChainInvalidDataException("Unknown SourceType: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                LangChainInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): SourceType = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: LangChainInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SourceType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ItemListResponse &&
            id == other.id &&
            addedAt == other.addedAt &&
            agreementState == other.agreementState &&
            assignedTo == other.assignedTo &&
            completedBy == other.completedBy &&
            effectiveAddedAt == other.effectiveAddedAt &&
            hasUnresolvedKeys == other.hasUnresolvedKeys &&
            itemType == other.itemType &&
            keyAgreements == other.keyAgreements &&
            lastReviewedTime == other.lastReviewedTime &&
            projectId == other.projectId &&
            queueId == other.queueId &&
            reservedBy == other.reservedBy &&
            runId == other.runId &&
            sourceProposedExampleId == other.sourceProposedExampleId &&
            sourceRuleId == other.sourceRuleId &&
            sourceType == other.sourceType &&
            startTime == other.startTime &&
            threadId == other.threadId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            addedAt,
            agreementState,
            assignedTo,
            completedBy,
            effectiveAddedAt,
            hasUnresolvedKeys,
            itemType,
            keyAgreements,
            lastReviewedTime,
            projectId,
            queueId,
            reservedBy,
            runId,
            sourceProposedExampleId,
            sourceRuleId,
            sourceType,
            startTime,
            threadId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ItemListResponse{id=$id, addedAt=$addedAt, agreementState=$agreementState, assignedTo=$assignedTo, completedBy=$completedBy, effectiveAddedAt=$effectiveAddedAt, hasUnresolvedKeys=$hasUnresolvedKeys, itemType=$itemType, keyAgreements=$keyAgreements, lastReviewedTime=$lastReviewedTime, projectId=$projectId, queueId=$queueId, reservedBy=$reservedBy, runId=$runId, sourceProposedExampleId=$sourceProposedExampleId, sourceRuleId=$sourceRuleId, sourceType=$sourceType, startTime=$startTime, threadId=$threadId, additionalProperties=$additionalProperties}"
}
