// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.modelprices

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
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A model price entry used to compute the cost of LLM runs. */
class ModelPrice
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val completionCost: JsonField<String>,
    private val matchPattern: JsonField<String>,
    private val name: JsonField<String>,
    private val promptCost: JsonField<String>,
    private val id: JsonField<String>,
    private val completionCostDetails: JsonField<CompletionCostDetails>,
    private val matchPath: JsonField<List<String>>,
    private val modelConfigId: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val promptCostDetails: JsonField<PromptCostDetails>,
    private val promptTokensAbove: JsonField<Long>,
    private val provider: JsonField<String>,
    private val scope: JsonField<Scope>,
    private val startTime: JsonField<OffsetDateTime>,
    private val tenantId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("completion_cost")
        @ExcludeMissing
        completionCost: JsonField<String> = JsonMissing.of(),
        @JsonProperty("match_pattern")
        @ExcludeMissing
        matchPattern: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("prompt_cost")
        @ExcludeMissing
        promptCost: JsonField<String> = JsonMissing.of(),
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("completion_cost_details")
        @ExcludeMissing
        completionCostDetails: JsonField<CompletionCostDetails> = JsonMissing.of(),
        @JsonProperty("match_path")
        @ExcludeMissing
        matchPath: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("model_config_id")
        @ExcludeMissing
        modelConfigId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("prompt_cost_details")
        @ExcludeMissing
        promptCostDetails: JsonField<PromptCostDetails> = JsonMissing.of(),
        @JsonProperty("prompt_tokens_above")
        @ExcludeMissing
        promptTokensAbove: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("provider") @ExcludeMissing provider: JsonField<String> = JsonMissing.of(),
        @JsonProperty("scope") @ExcludeMissing scope: JsonField<Scope> = JsonMissing.of(),
        @JsonProperty("start_time")
        @ExcludeMissing
        startTime: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("tenant_id") @ExcludeMissing tenantId: JsonField<String> = JsonMissing.of(),
    ) : this(
        completionCost,
        matchPattern,
        name,
        promptCost,
        id,
        completionCostDetails,
        matchPath,
        modelConfigId,
        organizationId,
        promptCostDetails,
        promptTokensAbove,
        provider,
        scope,
        startTime,
        tenantId,
        mutableMapOf(),
    )

    /**
     * Cost in US dollars per output (completion) token.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun completionCost(): String = completionCost.getRequired("completion_cost")

    /**
     * Regular expression matched against the run's model name, for example `^gpt-4o-mini$`.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun matchPattern(): String = matchPattern.getRequired("match_pattern")

    /**
     * Display name for the entry, usually the model name.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Cost in US dollars per input (prompt) token.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun promptCost(): String = promptCost.getRequired("prompt_cost")

    /**
     * ID of the entry.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Cost in US dollars per output token for specific token types, keyed by the token detail name
     * the run reports, for example `audio`. Output tokens not covered here are priced at
     * `completion_cost`.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun completionCostDetails(): Optional<CompletionCostDetails> =
        completionCostDetails.getOptional("completion_cost_details")

    /**
     * Invocation parameter keys checked, in order, for the model name when the run does not report
     * `ls_model_name` metadata.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun matchPath(): Optional<List<String>> = matchPath.getOptional("match_path")

    /**
     * Saved model configuration this price belongs to. It prices only runs made through that
     * configuration, such as LLM gateway requests, and takes precedence over prices matched by
     * model name. Set exactly one of this and `match_pattern`; a request with both or neither is
     * rejected with 422.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun modelConfigId(): Optional<String> = modelConfigId.getOptional("model_config_id")

    /**
     * Organization that owns the entry, which every workspace in it prices against unless the
     * workspace overrides it. Null otherwise.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun organizationId(): Optional<String> = organizationId.getOptional("organization_id")

    /**
     * Cost in US dollars per input token for specific token types, keyed by the token detail name
     * the run reports, for example `cache_read`. Input tokens not covered here are priced at
     * `prompt_cost`.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun promptCostDetails(): Optional<PromptCostDetails> =
        promptCostDetails.getOptional("prompt_cost_details")

    /**
     * Only price requests with more input tokens than this, for long-context pricing tiers. Null
     * applies to every request.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun promptTokensAbove(): Optional<Long> = promptTokensAbove.getOptional("prompt_tokens_above")

    /**
     * Only price runs from this provider (the `ls_provider` metadata, case-insensitive), for
     * example `openai` or `anthropic`. Null matches any provider.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun provider(): Optional<String> = provider.getOptional("provider")

    /**
     * Which scope owns the entry. Server-assigned from the route that created it.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun scope(): Optional<Scope> = scope.getOptional("scope")

    /**
     * Only price runs that started at or after this time. Null applies to runs from any time.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startTime(): Optional<OffsetDateTime> = startTime.getOptional("start_time")

    /**
     * Workspace that owns the entry. Null for organization entries and for LangSmith default
     * entries.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tenantId(): Optional<String> = tenantId.getOptional("tenant_id")

    /**
     * Returns the raw JSON value of [completionCost].
     *
     * Unlike [completionCost], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("completion_cost")
    @ExcludeMissing
    fun _completionCost(): JsonField<String> = completionCost

    /**
     * Returns the raw JSON value of [matchPattern].
     *
     * Unlike [matchPattern], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("match_pattern")
    @ExcludeMissing
    fun _matchPattern(): JsonField<String> = matchPattern

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [promptCost].
     *
     * Unlike [promptCost], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prompt_cost") @ExcludeMissing fun _promptCost(): JsonField<String> = promptCost

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [completionCostDetails].
     *
     * Unlike [completionCostDetails], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("completion_cost_details")
    @ExcludeMissing
    fun _completionCostDetails(): JsonField<CompletionCostDetails> = completionCostDetails

    /**
     * Returns the raw JSON value of [matchPath].
     *
     * Unlike [matchPath], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("match_path")
    @ExcludeMissing
    fun _matchPath(): JsonField<List<String>> = matchPath

    /**
     * Returns the raw JSON value of [modelConfigId].
     *
     * Unlike [modelConfigId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model_config_id")
    @ExcludeMissing
    fun _modelConfigId(): JsonField<String> = modelConfigId

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [promptCostDetails].
     *
     * Unlike [promptCostDetails], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("prompt_cost_details")
    @ExcludeMissing
    fun _promptCostDetails(): JsonField<PromptCostDetails> = promptCostDetails

    /**
     * Returns the raw JSON value of [promptTokensAbove].
     *
     * Unlike [promptTokensAbove], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("prompt_tokens_above")
    @ExcludeMissing
    fun _promptTokensAbove(): JsonField<Long> = promptTokensAbove

    /**
     * Returns the raw JSON value of [provider].
     *
     * Unlike [provider], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("provider") @ExcludeMissing fun _provider(): JsonField<String> = provider

    /**
     * Returns the raw JSON value of [scope].
     *
     * Unlike [scope], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("scope") @ExcludeMissing fun _scope(): JsonField<Scope> = scope

    /**
     * Returns the raw JSON value of [startTime].
     *
     * Unlike [startTime], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("start_time")
    @ExcludeMissing
    fun _startTime(): JsonField<OffsetDateTime> = startTime

    /**
     * Returns the raw JSON value of [tenantId].
     *
     * Unlike [tenantId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tenant_id") @ExcludeMissing fun _tenantId(): JsonField<String> = tenantId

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

        /**
         * Returns a mutable builder for constructing an instance of [ModelPrice].
         *
         * The following fields are required:
         * ```java
         * .completionCost()
         * .matchPattern()
         * .name()
         * .promptCost()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ModelPrice]. */
    class Builder internal constructor() {

        private var completionCost: JsonField<String>? = null
        private var matchPattern: JsonField<String>? = null
        private var name: JsonField<String>? = null
        private var promptCost: JsonField<String>? = null
        private var id: JsonField<String> = JsonMissing.of()
        private var completionCostDetails: JsonField<CompletionCostDetails> = JsonMissing.of()
        private var matchPath: JsonField<MutableList<String>>? = null
        private var modelConfigId: JsonField<String> = JsonMissing.of()
        private var organizationId: JsonField<String> = JsonMissing.of()
        private var promptCostDetails: JsonField<PromptCostDetails> = JsonMissing.of()
        private var promptTokensAbove: JsonField<Long> = JsonMissing.of()
        private var provider: JsonField<String> = JsonMissing.of()
        private var scope: JsonField<Scope> = JsonMissing.of()
        private var startTime: JsonField<OffsetDateTime> = JsonMissing.of()
        private var tenantId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(modelPrice: ModelPrice) = apply {
            completionCost = modelPrice.completionCost
            matchPattern = modelPrice.matchPattern
            name = modelPrice.name
            promptCost = modelPrice.promptCost
            id = modelPrice.id
            completionCostDetails = modelPrice.completionCostDetails
            matchPath = modelPrice.matchPath.map { it.toMutableList() }
            modelConfigId = modelPrice.modelConfigId
            organizationId = modelPrice.organizationId
            promptCostDetails = modelPrice.promptCostDetails
            promptTokensAbove = modelPrice.promptTokensAbove
            provider = modelPrice.provider
            scope = modelPrice.scope
            startTime = modelPrice.startTime
            tenantId = modelPrice.tenantId
            additionalProperties = modelPrice.additionalProperties.toMutableMap()
        }

        /** Cost in US dollars per output (completion) token. */
        fun completionCost(completionCost: String) = completionCost(JsonField.of(completionCost))

        /**
         * Sets [Builder.completionCost] to an arbitrary JSON value.
         *
         * You should usually call [Builder.completionCost] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun completionCost(completionCost: JsonField<String>) = apply {
            this.completionCost = completionCost
        }

        /** Regular expression matched against the run's model name, for example `^gpt-4o-mini$`. */
        fun matchPattern(matchPattern: String) = matchPattern(JsonField.of(matchPattern))

        /**
         * Sets [Builder.matchPattern] to an arbitrary JSON value.
         *
         * You should usually call [Builder.matchPattern] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun matchPattern(matchPattern: JsonField<String>) = apply {
            this.matchPattern = matchPattern
        }

        /** Display name for the entry, usually the model name. */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Cost in US dollars per input (prompt) token. */
        fun promptCost(promptCost: String) = promptCost(JsonField.of(promptCost))

        /**
         * Sets [Builder.promptCost] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promptCost] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun promptCost(promptCost: JsonField<String>) = apply { this.promptCost = promptCost }

        /** ID of the entry. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Cost in US dollars per output token for specific token types, keyed by the token detail
         * name the run reports, for example `audio`. Output tokens not covered here are priced at
         * `completion_cost`.
         */
        fun completionCostDetails(completionCostDetails: CompletionCostDetails?) =
            completionCostDetails(JsonField.ofNullable(completionCostDetails))

        /**
         * Alias for calling [Builder.completionCostDetails] with
         * `completionCostDetails.orElse(null)`.
         */
        fun completionCostDetails(completionCostDetails: Optional<CompletionCostDetails>) =
            completionCostDetails(completionCostDetails.getOrNull())

        /**
         * Sets [Builder.completionCostDetails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.completionCostDetails] with a well-typed
         * [CompletionCostDetails] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun completionCostDetails(completionCostDetails: JsonField<CompletionCostDetails>) = apply {
            this.completionCostDetails = completionCostDetails
        }

        /**
         * Invocation parameter keys checked, in order, for the model name when the run does not
         * report `ls_model_name` metadata.
         */
        fun matchPath(matchPath: List<String>) = matchPath(JsonField.of(matchPath))

        /**
         * Sets [Builder.matchPath] to an arbitrary JSON value.
         *
         * You should usually call [Builder.matchPath] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun matchPath(matchPath: JsonField<List<String>>) = apply {
            this.matchPath = matchPath.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [Builder.matchPath].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMatchPath(matchPath: String) = apply {
            this.matchPath =
                (this.matchPath ?: JsonField.of(mutableListOf())).also {
                    checkKnown("matchPath", it).add(matchPath)
                }
        }

        /**
         * Saved model configuration this price belongs to. It prices only runs made through that
         * configuration, such as LLM gateway requests, and takes precedence over prices matched by
         * model name. Set exactly one of this and `match_pattern`; a request with both or neither
         * is rejected with 422.
         */
        fun modelConfigId(modelConfigId: String?) =
            modelConfigId(JsonField.ofNullable(modelConfigId))

        /** Alias for calling [Builder.modelConfigId] with `modelConfigId.orElse(null)`. */
        fun modelConfigId(modelConfigId: Optional<String>) =
            modelConfigId(modelConfigId.getOrNull())

        /**
         * Sets [Builder.modelConfigId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.modelConfigId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun modelConfigId(modelConfigId: JsonField<String>) = apply {
            this.modelConfigId = modelConfigId
        }

        /**
         * Organization that owns the entry, which every workspace in it prices against unless the
         * workspace overrides it. Null otherwise.
         */
        fun organizationId(organizationId: String?) =
            organizationId(JsonField.ofNullable(organizationId))

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) =
            organizationId(organizationId.getOrNull())

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) = apply {
            this.organizationId = organizationId
        }

        /**
         * Cost in US dollars per input token for specific token types, keyed by the token detail
         * name the run reports, for example `cache_read`. Input tokens not covered here are priced
         * at `prompt_cost`.
         */
        fun promptCostDetails(promptCostDetails: PromptCostDetails?) =
            promptCostDetails(JsonField.ofNullable(promptCostDetails))

        /** Alias for calling [Builder.promptCostDetails] with `promptCostDetails.orElse(null)`. */
        fun promptCostDetails(promptCostDetails: Optional<PromptCostDetails>) =
            promptCostDetails(promptCostDetails.getOrNull())

        /**
         * Sets [Builder.promptCostDetails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promptCostDetails] with a well-typed [PromptCostDetails]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun promptCostDetails(promptCostDetails: JsonField<PromptCostDetails>) = apply {
            this.promptCostDetails = promptCostDetails
        }

        /**
         * Only price requests with more input tokens than this, for long-context pricing tiers.
         * Null applies to every request.
         */
        fun promptTokensAbove(promptTokensAbove: Long?) =
            promptTokensAbove(JsonField.ofNullable(promptTokensAbove))

        /**
         * Alias for [Builder.promptTokensAbove].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun promptTokensAbove(promptTokensAbove: Long) =
            promptTokensAbove(promptTokensAbove as Long?)

        /** Alias for calling [Builder.promptTokensAbove] with `promptTokensAbove.orElse(null)`. */
        fun promptTokensAbove(promptTokensAbove: Optional<Long>) =
            promptTokensAbove(promptTokensAbove.getOrNull())

        /**
         * Sets [Builder.promptTokensAbove] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promptTokensAbove] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun promptTokensAbove(promptTokensAbove: JsonField<Long>) = apply {
            this.promptTokensAbove = promptTokensAbove
        }

        /**
         * Only price runs from this provider (the `ls_provider` metadata, case-insensitive), for
         * example `openai` or `anthropic`. Null matches any provider.
         */
        fun provider(provider: String?) = provider(JsonField.ofNullable(provider))

        /** Alias for calling [Builder.provider] with `provider.orElse(null)`. */
        fun provider(provider: Optional<String>) = provider(provider.getOrNull())

        /**
         * Sets [Builder.provider] to an arbitrary JSON value.
         *
         * You should usually call [Builder.provider] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun provider(provider: JsonField<String>) = apply { this.provider = provider }

        /** Which scope owns the entry. Server-assigned from the route that created it. */
        fun scope(scope: Scope) = scope(JsonField.of(scope))

        /**
         * Sets [Builder.scope] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scope] with a well-typed [Scope] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun scope(scope: JsonField<Scope>) = apply { this.scope = scope }

        /**
         * Only price runs that started at or after this time. Null applies to runs from any time.
         */
        fun startTime(startTime: OffsetDateTime?) = startTime(JsonField.ofNullable(startTime))

        /** Alias for calling [Builder.startTime] with `startTime.orElse(null)`. */
        fun startTime(startTime: Optional<OffsetDateTime>) = startTime(startTime.getOrNull())

        /**
         * Sets [Builder.startTime] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startTime] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startTime(startTime: JsonField<OffsetDateTime>) = apply { this.startTime = startTime }

        /**
         * Workspace that owns the entry. Null for organization entries and for LangSmith default
         * entries.
         */
        fun tenantId(tenantId: String?) = tenantId(JsonField.ofNullable(tenantId))

        /** Alias for calling [Builder.tenantId] with `tenantId.orElse(null)`. */
        fun tenantId(tenantId: Optional<String>) = tenantId(tenantId.getOrNull())

        /**
         * Sets [Builder.tenantId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tenantId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tenantId(tenantId: JsonField<String>) = apply { this.tenantId = tenantId }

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
         * Returns an immutable instance of [ModelPrice].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .completionCost()
         * .matchPattern()
         * .name()
         * .promptCost()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ModelPrice =
            ModelPrice(
                checkRequired("completionCost", completionCost),
                checkRequired("matchPattern", matchPattern),
                checkRequired("name", name),
                checkRequired("promptCost", promptCost),
                id,
                completionCostDetails,
                (matchPath ?: JsonMissing.of()).map { it.toImmutable() },
                modelConfigId,
                organizationId,
                promptCostDetails,
                promptTokensAbove,
                provider,
                scope,
                startTime,
                tenantId,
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
    fun validate(): ModelPrice = apply {
        if (validated) {
            return@apply
        }

        completionCost()
        matchPattern()
        name()
        promptCost()
        id()
        completionCostDetails().ifPresent { it.validate() }
        matchPath()
        modelConfigId()
        organizationId()
        promptCostDetails().ifPresent { it.validate() }
        promptTokensAbove()
        provider()
        scope().ifPresent { it.validate() }
        startTime()
        tenantId()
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
        (if (completionCost.asKnown().isPresent) 1 else 0) +
            (if (matchPattern.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (promptCost.asKnown().isPresent) 1 else 0) +
            (if (id.asKnown().isPresent) 1 else 0) +
            (completionCostDetails.asKnown().getOrNull()?.validity() ?: 0) +
            (matchPath.asKnown().getOrNull()?.size ?: 0) +
            (if (modelConfigId.asKnown().isPresent) 1 else 0) +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            (promptCostDetails.asKnown().getOrNull()?.validity() ?: 0) +
            (if (promptTokensAbove.asKnown().isPresent) 1 else 0) +
            (if (provider.asKnown().isPresent) 1 else 0) +
            (scope.asKnown().getOrNull()?.validity() ?: 0) +
            (if (startTime.asKnown().isPresent) 1 else 0) +
            (if (tenantId.asKnown().isPresent) 1 else 0)

    /**
     * Cost in US dollars per output token for specific token types, keyed by the token detail name
     * the run reports, for example `audio`. Output tokens not covered here are priced at
     * `completion_cost`.
     */
    class CompletionCostDetails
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

            /**
             * Returns a mutable builder for constructing an instance of [CompletionCostDetails].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CompletionCostDetails]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(completionCostDetails: CompletionCostDetails) = apply {
                additionalProperties = completionCostDetails.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [CompletionCostDetails].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): CompletionCostDetails =
                CompletionCostDetails(additionalProperties.toImmutable())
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
        fun validate(): CompletionCostDetails = apply {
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

            return other is CompletionCostDetails &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CompletionCostDetails{additionalProperties=$additionalProperties}"
    }

    /**
     * Cost in US dollars per input token for specific token types, keyed by the token detail name
     * the run reports, for example `cache_read`. Input tokens not covered here are priced at
     * `prompt_cost`.
     */
    class PromptCostDetails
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

            /** Returns a mutable builder for constructing an instance of [PromptCostDetails]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [PromptCostDetails]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(promptCostDetails: PromptCostDetails) = apply {
                additionalProperties = promptCostDetails.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [PromptCostDetails].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): PromptCostDetails = PromptCostDetails(additionalProperties.toImmutable())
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
        fun validate(): PromptCostDetails = apply {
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

            return other is PromptCostDetails && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "PromptCostDetails{additionalProperties=$additionalProperties}"
    }

    /** Which scope owns the entry. Server-assigned from the route that created it. */
    class Scope @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val BUILTIN = of("BUILTIN")

            @JvmField val ORGANIZATION = of("ORGANIZATION")

            @JvmField val WORKSPACE = of("WORKSPACE")

            @JvmStatic fun of(value: String) = Scope(JsonField.of(value))
        }

        /** An enum containing [Scope]'s known values. */
        enum class Known {
            BUILTIN,
            ORGANIZATION,
            WORKSPACE,
        }

        /**
         * An enum containing [Scope]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Scope] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            BUILTIN,
            ORGANIZATION,
            WORKSPACE,
            /** An enum member indicating that [Scope] was instantiated with an unknown value. */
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
                BUILTIN -> Value.BUILTIN
                ORGANIZATION -> Value.ORGANIZATION
                WORKSPACE -> Value.WORKSPACE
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
                BUILTIN -> Known.BUILTIN
                ORGANIZATION -> Known.ORGANIZATION
                WORKSPACE -> Known.WORKSPACE
                else -> throw LangChainInvalidDataException("Unknown Scope: $value")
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
        fun validate(): Scope = apply {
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

            return other is Scope && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ModelPrice &&
            completionCost == other.completionCost &&
            matchPattern == other.matchPattern &&
            name == other.name &&
            promptCost == other.promptCost &&
            id == other.id &&
            completionCostDetails == other.completionCostDetails &&
            matchPath == other.matchPath &&
            modelConfigId == other.modelConfigId &&
            organizationId == other.organizationId &&
            promptCostDetails == other.promptCostDetails &&
            promptTokensAbove == other.promptTokensAbove &&
            provider == other.provider &&
            scope == other.scope &&
            startTime == other.startTime &&
            tenantId == other.tenantId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            completionCost,
            matchPattern,
            name,
            promptCost,
            id,
            completionCostDetails,
            matchPath,
            modelConfigId,
            organizationId,
            promptCostDetails,
            promptTokensAbove,
            provider,
            scope,
            startTime,
            tenantId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ModelPrice{completionCost=$completionCost, matchPattern=$matchPattern, name=$name, promptCost=$promptCost, id=$id, completionCostDetails=$completionCostDetails, matchPath=$matchPath, modelConfigId=$modelConfigId, organizationId=$organizationId, promptCostDetails=$promptCostDetails, promptTokensAbove=$promptTokensAbove, provider=$provider, scope=$scope, startTime=$startTime, tenantId=$tenantId, additionalProperties=$additionalProperties}"
}
