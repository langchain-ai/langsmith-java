// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.agents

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

class AgentRetrieveResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val accessLevel: JsonField<AccessLevel>,
    private val archivedAt: JsonField<OffsetDateTime>,
    private val backend: JsonField<Backend>,
    private val canManage: JsonField<Boolean>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val description: JsonField<String>,
    private val display: JsonField<Display>,
    private val extras: JsonField<Extras>,
    private val files: JsonField<Files>,
    private val instructions: JsonField<String>,
    private val isOwner: JsonField<Boolean>,
    private val locked: JsonField<Boolean>,
    private val lockedAt: JsonField<OffsetDateTime>,
    private val lockedBy: JsonField<String>,
    private val lockedByApiKeyId: JsonField<String>,
    private val model: JsonField<Model>,
    private val name: JsonField<String>,
    private val options: JsonField<Options>,
    private val owner: JsonField<Owner>,
    private val ownerId: JsonField<String>,
    private val permissions: JsonField<Permissions>,
    private val registry: JsonField<Registry>,
    private val revision: JsonField<String>,
    private val subagents: JsonField<List<Subagent>>,
    private val systemPrompt: JsonField<String>,
    private val tools: JsonField<Tools>,
    private val tracing: JsonField<Tracing>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("access_level")
        @ExcludeMissing
        accessLevel: JsonField<AccessLevel> = JsonMissing.of(),
        @JsonProperty("archived_at")
        @ExcludeMissing
        archivedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("backend") @ExcludeMissing backend: JsonField<Backend> = JsonMissing.of(),
        @JsonProperty("can_manage")
        @ExcludeMissing
        canManage: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("display") @ExcludeMissing display: JsonField<Display> = JsonMissing.of(),
        @JsonProperty("extras") @ExcludeMissing extras: JsonField<Extras> = JsonMissing.of(),
        @JsonProperty("files") @ExcludeMissing files: JsonField<Files> = JsonMissing.of(),
        @JsonProperty("instructions")
        @ExcludeMissing
        instructions: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_owner") @ExcludeMissing isOwner: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("locked") @ExcludeMissing locked: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("locked_at")
        @ExcludeMissing
        lockedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("locked_by") @ExcludeMissing lockedBy: JsonField<String> = JsonMissing.of(),
        @JsonProperty("locked_by_api_key_id")
        @ExcludeMissing
        lockedByApiKeyId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("options") @ExcludeMissing options: JsonField<Options> = JsonMissing.of(),
        @JsonProperty("owner") @ExcludeMissing owner: JsonField<Owner> = JsonMissing.of(),
        @JsonProperty("owner_id") @ExcludeMissing ownerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("permissions")
        @ExcludeMissing
        permissions: JsonField<Permissions> = JsonMissing.of(),
        @JsonProperty("registry") @ExcludeMissing registry: JsonField<Registry> = JsonMissing.of(),
        @JsonProperty("revision") @ExcludeMissing revision: JsonField<String> = JsonMissing.of(),
        @JsonProperty("subagents")
        @ExcludeMissing
        subagents: JsonField<List<Subagent>> = JsonMissing.of(),
        @JsonProperty("system_prompt")
        @ExcludeMissing
        systemPrompt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tools") @ExcludeMissing tools: JsonField<Tools> = JsonMissing.of(),
        @JsonProperty("tracing") @ExcludeMissing tracing: JsonField<Tracing> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        id,
        accessLevel,
        archivedAt,
        backend,
        canManage,
        createdAt,
        description,
        display,
        extras,
        files,
        instructions,
        isOwner,
        locked,
        lockedAt,
        lockedBy,
        lockedByApiKeyId,
        model,
        name,
        options,
        owner,
        ownerId,
        permissions,
        registry,
        revision,
        subagents,
        systemPrompt,
        tools,
        tracing,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * The caller's access level on this agent.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun accessLevel(): Optional<AccessLevel> = accessLevel.getOptional("access_level")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun archivedAt(): Optional<OffsetDateTime> = archivedAt.getOptional("archived_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun backend(): Optional<Backend> = backend.getOptional("backend")

    /**
     * True when the caller may share or delete this agent. Set only when per-resource grants are
     * enabled.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun canManage(): Optional<Boolean> = canManage.getOptional("can_manage")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun display(): Optional<Display> = display.getOptional("display")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun extras(): Optional<Extras> = extras.getOptional("extras")

    /**
     * Raw file map. Returned only when `include_files=true`.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun files(): Optional<Files> = files.getOptional("files")

    /**
     * Deprecated: use `system_prompt`. Echoed alongside `system_prompt` with the same value for
     * backwards compatibility.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun instructions(): Optional<String> = instructions.getOptional("instructions")

    /**
     * True when the caller owns this agent.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isOwner(): Optional<Boolean> = isOwner.getOptional("is_owner")

    /**
     * True when a workspace admin has locked the agent. A locked agent can't start runs or call
     * tools.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun locked(): Optional<Boolean> = locked.getOptional("locked")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lockedAt(): Optional<OffsetDateTime> = lockedAt.getOptional("locked_at")

    /**
     * The user who locked the agent. Empty when a service API key locked it.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lockedBy(): Optional<String> = lockedBy.getOptional("locked_by")

    /**
     * The service API key that locked the agent, when no user did.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lockedByApiKeyId(): Optional<String> = lockedByApiKeyId.getOptional("locked_by_api_key_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<Model> = model.getOptional("model")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun options(): Optional<Options> = options.getOptional("options")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun owner(): Optional<Owner> = owner.getOptional("owner")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ownerId(): Optional<String> = ownerId.getOptional("owner_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun permissions(): Optional<Permissions> = permissions.getOptional("permissions")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun registry(): Optional<Registry> = registry.getOptional("registry")

    /**
     * Opaque identifier for the agent's current revision.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun revision(): Optional<String> = revision.getOptional("revision")

    /**
     * Subagents parsed from `subagents/<name>/AGENTS.md` + `subagents/<name>/tools.json`.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun subagents(): Optional<List<Subagent>> = subagents.getOptional("subagents")

    /**
     * Agent system prompt parsed from `AGENTS.md`.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun systemPrompt(): Optional<String> = systemPrompt.getOptional("system_prompt")

    /**
     * Tool config parsed from `tools.json`.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tools(): Optional<Tools> = tools.getOptional("tools")

    /**
     * The tracing project the agent's runs are traced to.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tracing(): Optional<Tracing> = tracing.getOptional("tracing")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [accessLevel].
     *
     * Unlike [accessLevel], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("access_level")
    @ExcludeMissing
    fun _accessLevel(): JsonField<AccessLevel> = accessLevel

    /**
     * Returns the raw JSON value of [archivedAt].
     *
     * Unlike [archivedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("archived_at")
    @ExcludeMissing
    fun _archivedAt(): JsonField<OffsetDateTime> = archivedAt

    /**
     * Returns the raw JSON value of [backend].
     *
     * Unlike [backend], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("backend") @ExcludeMissing fun _backend(): JsonField<Backend> = backend

    /**
     * Returns the raw JSON value of [canManage].
     *
     * Unlike [canManage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("can_manage") @ExcludeMissing fun _canManage(): JsonField<Boolean> = canManage

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [display].
     *
     * Unlike [display], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("display") @ExcludeMissing fun _display(): JsonField<Display> = display

    /**
     * Returns the raw JSON value of [extras].
     *
     * Unlike [extras], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("extras") @ExcludeMissing fun _extras(): JsonField<Extras> = extras

    /**
     * Returns the raw JSON value of [files].
     *
     * Unlike [files], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("files") @ExcludeMissing fun _files(): JsonField<Files> = files

    /**
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("instructions")
    @ExcludeMissing
    fun _instructions(): JsonField<String> = instructions

    /**
     * Returns the raw JSON value of [isOwner].
     *
     * Unlike [isOwner], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_owner") @ExcludeMissing fun _isOwner(): JsonField<Boolean> = isOwner

    /**
     * Returns the raw JSON value of [locked].
     *
     * Unlike [locked], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("locked") @ExcludeMissing fun _locked(): JsonField<Boolean> = locked

    /**
     * Returns the raw JSON value of [lockedAt].
     *
     * Unlike [lockedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("locked_at") @ExcludeMissing fun _lockedAt(): JsonField<OffsetDateTime> = lockedAt

    /**
     * Returns the raw JSON value of [lockedBy].
     *
     * Unlike [lockedBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("locked_by") @ExcludeMissing fun _lockedBy(): JsonField<String> = lockedBy

    /**
     * Returns the raw JSON value of [lockedByApiKeyId].
     *
     * Unlike [lockedByApiKeyId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("locked_by_api_key_id")
    @ExcludeMissing
    fun _lockedByApiKeyId(): JsonField<String> = lockedByApiKeyId

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [options].
     *
     * Unlike [options], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("options") @ExcludeMissing fun _options(): JsonField<Options> = options

    /**
     * Returns the raw JSON value of [owner].
     *
     * Unlike [owner], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("owner") @ExcludeMissing fun _owner(): JsonField<Owner> = owner

    /**
     * Returns the raw JSON value of [ownerId].
     *
     * Unlike [ownerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("owner_id") @ExcludeMissing fun _ownerId(): JsonField<String> = ownerId

    /**
     * Returns the raw JSON value of [permissions].
     *
     * Unlike [permissions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("permissions")
    @ExcludeMissing
    fun _permissions(): JsonField<Permissions> = permissions

    /**
     * Returns the raw JSON value of [registry].
     *
     * Unlike [registry], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("registry") @ExcludeMissing fun _registry(): JsonField<Registry> = registry

    /**
     * Returns the raw JSON value of [revision].
     *
     * Unlike [revision], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("revision") @ExcludeMissing fun _revision(): JsonField<String> = revision

    /**
     * Returns the raw JSON value of [subagents].
     *
     * Unlike [subagents], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("subagents")
    @ExcludeMissing
    fun _subagents(): JsonField<List<Subagent>> = subagents

    /**
     * Returns the raw JSON value of [systemPrompt].
     *
     * Unlike [systemPrompt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("system_prompt")
    @ExcludeMissing
    fun _systemPrompt(): JsonField<String> = systemPrompt

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<Tools> = tools

    /**
     * Returns the raw JSON value of [tracing].
     *
     * Unlike [tracing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tracing") @ExcludeMissing fun _tracing(): JsonField<Tracing> = tracing

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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

        /** Returns a mutable builder for constructing an instance of [AgentRetrieveResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AgentRetrieveResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var accessLevel: JsonField<AccessLevel> = JsonMissing.of()
        private var archivedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var backend: JsonField<Backend> = JsonMissing.of()
        private var canManage: JsonField<Boolean> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var description: JsonField<String> = JsonMissing.of()
        private var display: JsonField<Display> = JsonMissing.of()
        private var extras: JsonField<Extras> = JsonMissing.of()
        private var files: JsonField<Files> = JsonMissing.of()
        private var instructions: JsonField<String> = JsonMissing.of()
        private var isOwner: JsonField<Boolean> = JsonMissing.of()
        private var locked: JsonField<Boolean> = JsonMissing.of()
        private var lockedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var lockedBy: JsonField<String> = JsonMissing.of()
        private var lockedByApiKeyId: JsonField<String> = JsonMissing.of()
        private var model: JsonField<Model> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var options: JsonField<Options> = JsonMissing.of()
        private var owner: JsonField<Owner> = JsonMissing.of()
        private var ownerId: JsonField<String> = JsonMissing.of()
        private var permissions: JsonField<Permissions> = JsonMissing.of()
        private var registry: JsonField<Registry> = JsonMissing.of()
        private var revision: JsonField<String> = JsonMissing.of()
        private var subagents: JsonField<MutableList<Subagent>>? = null
        private var systemPrompt: JsonField<String> = JsonMissing.of()
        private var tools: JsonField<Tools> = JsonMissing.of()
        private var tracing: JsonField<Tracing> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(agentRetrieveResponse: AgentRetrieveResponse) = apply {
            id = agentRetrieveResponse.id
            accessLevel = agentRetrieveResponse.accessLevel
            archivedAt = agentRetrieveResponse.archivedAt
            backend = agentRetrieveResponse.backend
            canManage = agentRetrieveResponse.canManage
            createdAt = agentRetrieveResponse.createdAt
            description = agentRetrieveResponse.description
            display = agentRetrieveResponse.display
            extras = agentRetrieveResponse.extras
            files = agentRetrieveResponse.files
            instructions = agentRetrieveResponse.instructions
            isOwner = agentRetrieveResponse.isOwner
            locked = agentRetrieveResponse.locked
            lockedAt = agentRetrieveResponse.lockedAt
            lockedBy = agentRetrieveResponse.lockedBy
            lockedByApiKeyId = agentRetrieveResponse.lockedByApiKeyId
            model = agentRetrieveResponse.model
            name = agentRetrieveResponse.name
            options = agentRetrieveResponse.options
            owner = agentRetrieveResponse.owner
            ownerId = agentRetrieveResponse.ownerId
            permissions = agentRetrieveResponse.permissions
            registry = agentRetrieveResponse.registry
            revision = agentRetrieveResponse.revision
            subagents = agentRetrieveResponse.subagents.map { it.toMutableList() }
            systemPrompt = agentRetrieveResponse.systemPrompt
            tools = agentRetrieveResponse.tools
            tracing = agentRetrieveResponse.tracing
            updatedAt = agentRetrieveResponse.updatedAt
            additionalProperties = agentRetrieveResponse.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The caller's access level on this agent. */
        fun accessLevel(accessLevel: AccessLevel) = accessLevel(JsonField.of(accessLevel))

        /**
         * Sets [Builder.accessLevel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accessLevel] with a well-typed [AccessLevel] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun accessLevel(accessLevel: JsonField<AccessLevel>) = apply {
            this.accessLevel = accessLevel
        }

        fun archivedAt(archivedAt: OffsetDateTime) = archivedAt(JsonField.of(archivedAt))

        /**
         * Sets [Builder.archivedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.archivedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun archivedAt(archivedAt: JsonField<OffsetDateTime>) = apply {
            this.archivedAt = archivedAt
        }

        fun backend(backend: Backend) = backend(JsonField.of(backend))

        /**
         * Sets [Builder.backend] to an arbitrary JSON value.
         *
         * You should usually call [Builder.backend] with a well-typed [Backend] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun backend(backend: JsonField<Backend>) = apply { this.backend = backend }

        /**
         * True when the caller may share or delete this agent. Set only when per-resource grants
         * are enabled.
         */
        fun canManage(canManage: Boolean) = canManage(JsonField.of(canManage))

        /**
         * Sets [Builder.canManage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.canManage] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun canManage(canManage: JsonField<Boolean>) = apply { this.canManage = canManage }

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        fun description(description: String) = description(JsonField.of(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        fun display(display: Display) = display(JsonField.of(display))

        /**
         * Sets [Builder.display] to an arbitrary JSON value.
         *
         * You should usually call [Builder.display] with a well-typed [Display] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun display(display: JsonField<Display>) = apply { this.display = display }

        fun extras(extras: Extras) = extras(JsonField.of(extras))

        /**
         * Sets [Builder.extras] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extras] with a well-typed [Extras] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun extras(extras: JsonField<Extras>) = apply { this.extras = extras }

        /** Raw file map. Returned only when `include_files=true`. */
        fun files(files: Files) = files(JsonField.of(files))

        /**
         * Sets [Builder.files] to an arbitrary JSON value.
         *
         * You should usually call [Builder.files] with a well-typed [Files] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun files(files: JsonField<Files>) = apply { this.files = files }

        /**
         * Deprecated: use `system_prompt`. Echoed alongside `system_prompt` with the same value for
         * backwards compatibility.
         */
        fun instructions(instructions: String) = instructions(JsonField.of(instructions))

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            this.instructions = instructions
        }

        /** True when the caller owns this agent. */
        fun isOwner(isOwner: Boolean) = isOwner(JsonField.of(isOwner))

        /**
         * Sets [Builder.isOwner] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isOwner] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun isOwner(isOwner: JsonField<Boolean>) = apply { this.isOwner = isOwner }

        /**
         * True when a workspace admin has locked the agent. A locked agent can't start runs or call
         * tools.
         */
        fun locked(locked: Boolean) = locked(JsonField.of(locked))

        /**
         * Sets [Builder.locked] to an arbitrary JSON value.
         *
         * You should usually call [Builder.locked] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun locked(locked: JsonField<Boolean>) = apply { this.locked = locked }

        fun lockedAt(lockedAt: OffsetDateTime) = lockedAt(JsonField.of(lockedAt))

        /**
         * Sets [Builder.lockedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lockedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun lockedAt(lockedAt: JsonField<OffsetDateTime>) = apply { this.lockedAt = lockedAt }

        /** The user who locked the agent. Empty when a service API key locked it. */
        fun lockedBy(lockedBy: String) = lockedBy(JsonField.of(lockedBy))

        /**
         * Sets [Builder.lockedBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lockedBy] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun lockedBy(lockedBy: JsonField<String>) = apply { this.lockedBy = lockedBy }

        /** The service API key that locked the agent, when no user did. */
        fun lockedByApiKeyId(lockedByApiKeyId: String) =
            lockedByApiKeyId(JsonField.of(lockedByApiKeyId))

        /**
         * Sets [Builder.lockedByApiKeyId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lockedByApiKeyId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun lockedByApiKeyId(lockedByApiKeyId: JsonField<String>) = apply {
            this.lockedByApiKeyId = lockedByApiKeyId
        }

        fun model(model: Model) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { this.model = model }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun options(options: Options) = options(JsonField.of(options))

        /**
         * Sets [Builder.options] to an arbitrary JSON value.
         *
         * You should usually call [Builder.options] with a well-typed [Options] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun options(options: JsonField<Options>) = apply { this.options = options }

        fun owner(owner: Owner) = owner(JsonField.of(owner))

        /**
         * Sets [Builder.owner] to an arbitrary JSON value.
         *
         * You should usually call [Builder.owner] with a well-typed [Owner] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun owner(owner: JsonField<Owner>) = apply { this.owner = owner }

        fun ownerId(ownerId: String) = ownerId(JsonField.of(ownerId))

        /**
         * Sets [Builder.ownerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ownerId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ownerId(ownerId: JsonField<String>) = apply { this.ownerId = ownerId }

        fun permissions(permissions: Permissions) = permissions(JsonField.of(permissions))

        /**
         * Sets [Builder.permissions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.permissions] with a well-typed [Permissions] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun permissions(permissions: JsonField<Permissions>) = apply {
            this.permissions = permissions
        }

        fun registry(registry: Registry) = registry(JsonField.of(registry))

        /**
         * Sets [Builder.registry] to an arbitrary JSON value.
         *
         * You should usually call [Builder.registry] with a well-typed [Registry] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun registry(registry: JsonField<Registry>) = apply { this.registry = registry }

        /** Opaque identifier for the agent's current revision. */
        fun revision(revision: String) = revision(JsonField.of(revision))

        /**
         * Sets [Builder.revision] to an arbitrary JSON value.
         *
         * You should usually call [Builder.revision] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun revision(revision: JsonField<String>) = apply { this.revision = revision }

        /** Subagents parsed from `subagents/<name>/AGENTS.md` + `subagents/<name>/tools.json`. */
        fun subagents(subagents: List<Subagent>) = subagents(JsonField.of(subagents))

        /**
         * Sets [Builder.subagents] to an arbitrary JSON value.
         *
         * You should usually call [Builder.subagents] with a well-typed `List<Subagent>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun subagents(subagents: JsonField<List<Subagent>>) = apply {
            this.subagents = subagents.map { it.toMutableList() }
        }

        /**
         * Adds a single [Subagent] to [subagents].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSubagent(subagent: Subagent) = apply {
            subagents =
                (subagents ?: JsonField.of(mutableListOf())).also {
                    checkKnown("subagents", it).add(subagent)
                }
        }

        /** Agent system prompt parsed from `AGENTS.md`. */
        fun systemPrompt(systemPrompt: String) = systemPrompt(JsonField.of(systemPrompt))

        /**
         * Sets [Builder.systemPrompt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.systemPrompt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun systemPrompt(systemPrompt: JsonField<String>) = apply {
            this.systemPrompt = systemPrompt
        }

        /** Tool config parsed from `tools.json`. */
        fun tools(tools: Tools) = tools(JsonField.of(tools))

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed [Tools] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tools(tools: JsonField<Tools>) = apply { this.tools = tools }

        /** The tracing project the agent's runs are traced to. */
        fun tracing(tracing: Tracing) = tracing(JsonField.of(tracing))

        /**
         * Sets [Builder.tracing] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tracing] with a well-typed [Tracing] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tracing(tracing: JsonField<Tracing>) = apply { this.tracing = tracing }

        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [AgentRetrieveResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AgentRetrieveResponse =
            AgentRetrieveResponse(
                id,
                accessLevel,
                archivedAt,
                backend,
                canManage,
                createdAt,
                description,
                display,
                extras,
                files,
                instructions,
                isOwner,
                locked,
                lockedAt,
                lockedBy,
                lockedByApiKeyId,
                model,
                name,
                options,
                owner,
                ownerId,
                permissions,
                registry,
                revision,
                (subagents ?: JsonMissing.of()).map { it.toImmutable() },
                systemPrompt,
                tools,
                tracing,
                updatedAt,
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
    fun validate(): AgentRetrieveResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        accessLevel().ifPresent { it.validate() }
        archivedAt()
        backend().ifPresent { it.validate() }
        canManage()
        createdAt()
        description()
        display().ifPresent { it.validate() }
        extras().ifPresent { it.validate() }
        files().ifPresent { it.validate() }
        instructions()
        isOwner()
        locked()
        lockedAt()
        lockedBy()
        lockedByApiKeyId()
        model().ifPresent { it.validate() }
        name()
        options().ifPresent { it.validate() }
        owner().ifPresent { it.validate() }
        ownerId()
        permissions().ifPresent { it.validate() }
        registry().ifPresent { it.validate() }
        revision()
        subagents().ifPresent { it.forEach { it.validate() } }
        systemPrompt()
        tools().ifPresent { it.validate() }
        tracing().ifPresent { it.validate() }
        updatedAt()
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
            (accessLevel.asKnown().getOrNull()?.validity() ?: 0) +
            (if (archivedAt.asKnown().isPresent) 1 else 0) +
            (backend.asKnown().getOrNull()?.validity() ?: 0) +
            (if (canManage.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (display.asKnown().getOrNull()?.validity() ?: 0) +
            (extras.asKnown().getOrNull()?.validity() ?: 0) +
            (files.asKnown().getOrNull()?.validity() ?: 0) +
            (if (instructions.asKnown().isPresent) 1 else 0) +
            (if (isOwner.asKnown().isPresent) 1 else 0) +
            (if (locked.asKnown().isPresent) 1 else 0) +
            (if (lockedAt.asKnown().isPresent) 1 else 0) +
            (if (lockedBy.asKnown().isPresent) 1 else 0) +
            (if (lockedByApiKeyId.asKnown().isPresent) 1 else 0) +
            (model.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (options.asKnown().getOrNull()?.validity() ?: 0) +
            (owner.asKnown().getOrNull()?.validity() ?: 0) +
            (if (ownerId.asKnown().isPresent) 1 else 0) +
            (permissions.asKnown().getOrNull()?.validity() ?: 0) +
            (registry.asKnown().getOrNull()?.validity() ?: 0) +
            (if (revision.asKnown().isPresent) 1 else 0) +
            (subagents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (systemPrompt.asKnown().isPresent) 1 else 0) +
            (tools.asKnown().getOrNull()?.validity() ?: 0) +
            (tracing.asKnown().getOrNull()?.validity() ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    /** The caller's access level on this agent. */
    class AccessLevel @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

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

            @JvmField val READ = of("read")

            @JvmField val RUN = of("run")

            @JvmField val WRITE = of("write")

            @JvmStatic fun of(value: String) = AccessLevel(JsonField.of(value))
        }

        /** An enum containing [AccessLevel]'s known values. */
        enum class Known {
            READ,
            RUN,
            WRITE,
        }

        /**
         * An enum containing [AccessLevel]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [AccessLevel] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            READ,
            RUN,
            WRITE,
            /**
             * An enum member indicating that [AccessLevel] was instantiated with an unknown value.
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
                READ -> Value.READ
                RUN -> Value.RUN
                WRITE -> Value.WRITE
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
                READ -> Known.READ
                RUN -> Known.RUN
                WRITE -> Known.WRITE
                else -> throw LangChainInvalidDataException("Unknown AccessLevel: $value")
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
        fun validate(): AccessLevel = apply {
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

            return other is AccessLevel && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Backend
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val computerEnvironment: JsonField<ComputerEnvironment>,
        private val sandboxConfig: JsonField<SandboxConfig>,
        private val type: JsonField<Type>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("computer_environment")
            @ExcludeMissing
            computerEnvironment: JsonField<ComputerEnvironment> = JsonMissing.of(),
            @JsonProperty("sandbox_config")
            @ExcludeMissing
            sandboxConfig: JsonField<SandboxConfig> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        ) : this(computerEnvironment, sandboxConfig, type, mutableMapOf())

        /**
         * Only for computer_environment. Omit on create to inherit the workspace default. On PATCH,
         * null inherits the default and omitting it keeps the selection. Reads omit it when
         * inheriting the workspace default.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun computerEnvironment(): Optional<ComputerEnvironment> =
            computerEnvironment.getOptional("computer_environment")

        /**
         * Required for both computer backends; computer_environment accepts only scope.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sandboxConfig(): Optional<SandboxConfig> = sandboxConfig.getOptional("sandbox_config")

        /**
         * Defaults to state: no computer, files scoped to a thread. sandbox uses an isolated
         * computer; computer_environment uses a workspace-managed environment.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun type(): Optional<Type> = type.getOptional("type")

        /**
         * Returns the raw JSON value of [computerEnvironment].
         *
         * Unlike [computerEnvironment], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("computer_environment")
        @ExcludeMissing
        fun _computerEnvironment(): JsonField<ComputerEnvironment> = computerEnvironment

        /**
         * Returns the raw JSON value of [sandboxConfig].
         *
         * Unlike [sandboxConfig], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sandbox_config")
        @ExcludeMissing
        fun _sandboxConfig(): JsonField<SandboxConfig> = sandboxConfig

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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

            /** Returns a mutable builder for constructing an instance of [Backend]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Backend]. */
        class Builder internal constructor() {

            private var computerEnvironment: JsonField<ComputerEnvironment> = JsonMissing.of()
            private var sandboxConfig: JsonField<SandboxConfig> = JsonMissing.of()
            private var type: JsonField<Type> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(backend: Backend) = apply {
                computerEnvironment = backend.computerEnvironment
                sandboxConfig = backend.sandboxConfig
                type = backend.type
                additionalProperties = backend.additionalProperties.toMutableMap()
            }

            /**
             * Only for computer_environment. Omit on create to inherit the workspace default. On
             * PATCH, null inherits the default and omitting it keeps the selection. Reads omit it
             * when inheriting the workspace default.
             */
            fun computerEnvironment(computerEnvironment: ComputerEnvironment?) =
                computerEnvironment(JsonField.ofNullable(computerEnvironment))

            /**
             * Alias for calling [Builder.computerEnvironment] with
             * `computerEnvironment.orElse(null)`.
             */
            fun computerEnvironment(computerEnvironment: Optional<ComputerEnvironment>) =
                computerEnvironment(computerEnvironment.getOrNull())

            /**
             * Sets [Builder.computerEnvironment] to an arbitrary JSON value.
             *
             * You should usually call [Builder.computerEnvironment] with a well-typed
             * [ComputerEnvironment] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun computerEnvironment(computerEnvironment: JsonField<ComputerEnvironment>) = apply {
                this.computerEnvironment = computerEnvironment
            }

            /** Required for both computer backends; computer_environment accepts only scope. */
            fun sandboxConfig(sandboxConfig: SandboxConfig) =
                sandboxConfig(JsonField.of(sandboxConfig))

            /**
             * Sets [Builder.sandboxConfig] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sandboxConfig] with a well-typed [SandboxConfig]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun sandboxConfig(sandboxConfig: JsonField<SandboxConfig>) = apply {
                this.sandboxConfig = sandboxConfig
            }

            /**
             * Defaults to state: no computer, files scoped to a thread. sandbox uses an isolated
             * computer; computer_environment uses a workspace-managed environment.
             */
            fun type(type: Type) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [Type] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<Type>) = apply { this.type = type }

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
             * Returns an immutable instance of [Backend].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Backend =
                Backend(
                    computerEnvironment,
                    sandboxConfig,
                    type,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Backend = apply {
            if (validated) {
                return@apply
            }

            computerEnvironment().ifPresent { it.validate() }
            sandboxConfig().ifPresent { it.validate() }
            type().ifPresent { it.validate() }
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
            (computerEnvironment.asKnown().getOrNull()?.validity() ?: 0) +
                (sandboxConfig.asKnown().getOrNull()?.validity() ?: 0) +
                (type.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * Only for computer_environment. Omit on create to inherit the workspace default. On PATCH,
         * null inherits the default and omitting it keeps the selection. Reads omit it when
         * inheriting the workspace default.
         */
        class ComputerEnvironment
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of()
            ) : this(id, mutableMapOf())

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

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
                 * Returns a mutable builder for constructing an instance of [ComputerEnvironment].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ComputerEnvironment]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(computerEnvironment: ComputerEnvironment) = apply {
                    id = computerEnvironment.id
                    additionalProperties = computerEnvironment.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [ComputerEnvironment].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ComputerEnvironment =
                    ComputerEnvironment(
                        checkRequired("id", id),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): ComputerEnvironment = apply {
                if (validated) {
                    return@apply
                }

                id()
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
            @JvmSynthetic internal fun validity(): Int = (if (id.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ComputerEnvironment &&
                    id == other.id &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(id, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ComputerEnvironment{id=$id, additionalProperties=$additionalProperties}"
        }

        /** Required for both computer backends; computer_environment accepts only scope. */
        class SandboxConfig
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val deleteAfterStopSeconds: JsonField<Long>,
            private val idleTtlSeconds: JsonField<Long>,
            private val policyIds: JsonField<List<String>>,
            private val sandboxId: JsonField<String>,
            private val sandboxSlug: JsonField<String>,
            private val scope: JsonField<Scope>,
            private val snapshotId: JsonField<String>,
            private val status: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("delete_after_stop_seconds")
                @ExcludeMissing
                deleteAfterStopSeconds: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("idle_ttl_seconds")
                @ExcludeMissing
                idleTtlSeconds: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("policy_ids")
                @ExcludeMissing
                policyIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("sandbox_id")
                @ExcludeMissing
                sandboxId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sandbox_slug")
                @ExcludeMissing
                sandboxSlug: JsonField<String> = JsonMissing.of(),
                @JsonProperty("scope") @ExcludeMissing scope: JsonField<Scope> = JsonMissing.of(),
                @JsonProperty("snapshot_id")
                @ExcludeMissing
                snapshotId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
            ) : this(
                deleteAfterStopSeconds,
                idleTtlSeconds,
                policyIds,
                sandboxId,
                sandboxSlug,
                scope,
                snapshotId,
                status,
                mutableMapOf(),
            )

            /**
             * Time after a sandbox is stopped before it is deleted, in seconds. Omit it to use the
             * platform default. Set it to 0 to disable automatic deletion.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun deleteAfterStopSeconds(): Optional<Long> =
                deleteAfterStopSeconds.getOptional("delete_after_stop_seconds")

            /**
             * Idle timeout after which an unused sandbox is paused, in seconds.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun idleTtlSeconds(): Optional<Long> = idleTtlSeconds.getOptional("idle_ttl_seconds")

            /**
             * Sandbox policies governing tool execution.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun policyIds(): Optional<List<String>> = policyIds.getOptional("policy_ids")

            /**
             * Pinned sandbox instance the agent reuses across runs. When omitted for an
             * agent-scoped sandbox, the server provisions one before returning the agent.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun sandboxId(): Optional<String> = sandboxId.getOptional("sandbox_id")

            /**
             * Server-generated slug used to address a provisioned agent-scoped sandbox.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun sandboxSlug(): Optional<String> = sandboxSlug.getOptional("sandbox_slug")

            /**
             * Required for sandbox and computer_environment: thread isolates each thread; agent
             * shares one computer across threads.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun scope(): Optional<Scope> = scope.getOptional("scope")

            /**
             * Snapshot used when creating new sandbox-backed computers.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun snapshotId(): Optional<String> = snapshotId.getOptional("snapshot_id")

            /**
             * Current state of a server-provisioned agent-scoped sandbox.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun status(): Optional<String> = status.getOptional("status")

            /**
             * Returns the raw JSON value of [deleteAfterStopSeconds].
             *
             * Unlike [deleteAfterStopSeconds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("delete_after_stop_seconds")
            @ExcludeMissing
            fun _deleteAfterStopSeconds(): JsonField<Long> = deleteAfterStopSeconds

            /**
             * Returns the raw JSON value of [idleTtlSeconds].
             *
             * Unlike [idleTtlSeconds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("idle_ttl_seconds")
            @ExcludeMissing
            fun _idleTtlSeconds(): JsonField<Long> = idleTtlSeconds

            /**
             * Returns the raw JSON value of [policyIds].
             *
             * Unlike [policyIds], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("policy_ids")
            @ExcludeMissing
            fun _policyIds(): JsonField<List<String>> = policyIds

            /**
             * Returns the raw JSON value of [sandboxId].
             *
             * Unlike [sandboxId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("sandbox_id")
            @ExcludeMissing
            fun _sandboxId(): JsonField<String> = sandboxId

            /**
             * Returns the raw JSON value of [sandboxSlug].
             *
             * Unlike [sandboxSlug], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("sandbox_slug")
            @ExcludeMissing
            fun _sandboxSlug(): JsonField<String> = sandboxSlug

            /**
             * Returns the raw JSON value of [scope].
             *
             * Unlike [scope], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("scope") @ExcludeMissing fun _scope(): JsonField<Scope> = scope

            /**
             * Returns the raw JSON value of [snapshotId].
             *
             * Unlike [snapshotId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("snapshot_id")
            @ExcludeMissing
            fun _snapshotId(): JsonField<String> = snapshotId

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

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

                /** Returns a mutable builder for constructing an instance of [SandboxConfig]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [SandboxConfig]. */
            class Builder internal constructor() {

                private var deleteAfterStopSeconds: JsonField<Long> = JsonMissing.of()
                private var idleTtlSeconds: JsonField<Long> = JsonMissing.of()
                private var policyIds: JsonField<MutableList<String>>? = null
                private var sandboxId: JsonField<String> = JsonMissing.of()
                private var sandboxSlug: JsonField<String> = JsonMissing.of()
                private var scope: JsonField<Scope> = JsonMissing.of()
                private var snapshotId: JsonField<String> = JsonMissing.of()
                private var status: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(sandboxConfig: SandboxConfig) = apply {
                    deleteAfterStopSeconds = sandboxConfig.deleteAfterStopSeconds
                    idleTtlSeconds = sandboxConfig.idleTtlSeconds
                    policyIds = sandboxConfig.policyIds.map { it.toMutableList() }
                    sandboxId = sandboxConfig.sandboxId
                    sandboxSlug = sandboxConfig.sandboxSlug
                    scope = sandboxConfig.scope
                    snapshotId = sandboxConfig.snapshotId
                    status = sandboxConfig.status
                    additionalProperties = sandboxConfig.additionalProperties.toMutableMap()
                }

                /**
                 * Time after a sandbox is stopped before it is deleted, in seconds. Omit it to use
                 * the platform default. Set it to 0 to disable automatic deletion.
                 */
                fun deleteAfterStopSeconds(deleteAfterStopSeconds: Long) =
                    deleteAfterStopSeconds(JsonField.of(deleteAfterStopSeconds))

                /**
                 * Sets [Builder.deleteAfterStopSeconds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.deleteAfterStopSeconds] with a well-typed [Long]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun deleteAfterStopSeconds(deleteAfterStopSeconds: JsonField<Long>) = apply {
                    this.deleteAfterStopSeconds = deleteAfterStopSeconds
                }

                /** Idle timeout after which an unused sandbox is paused, in seconds. */
                fun idleTtlSeconds(idleTtlSeconds: Long) =
                    idleTtlSeconds(JsonField.of(idleTtlSeconds))

                /**
                 * Sets [Builder.idleTtlSeconds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.idleTtlSeconds] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun idleTtlSeconds(idleTtlSeconds: JsonField<Long>) = apply {
                    this.idleTtlSeconds = idleTtlSeconds
                }

                /** Sandbox policies governing tool execution. */
                fun policyIds(policyIds: List<String>) = policyIds(JsonField.of(policyIds))

                /**
                 * Sets [Builder.policyIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.policyIds] with a well-typed `List<String>`
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun policyIds(policyIds: JsonField<List<String>>) = apply {
                    this.policyIds = policyIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [policyIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPolicyId(policyId: String) = apply {
                    policyIds =
                        (policyIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("policyIds", it).add(policyId)
                        }
                }

                /**
                 * Pinned sandbox instance the agent reuses across runs. When omitted for an
                 * agent-scoped sandbox, the server provisions one before returning the agent.
                 */
                fun sandboxId(sandboxId: String) = sandboxId(JsonField.of(sandboxId))

                /**
                 * Sets [Builder.sandboxId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sandboxId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sandboxId(sandboxId: JsonField<String>) = apply { this.sandboxId = sandboxId }

                /** Server-generated slug used to address a provisioned agent-scoped sandbox. */
                fun sandboxSlug(sandboxSlug: String) = sandboxSlug(JsonField.of(sandboxSlug))

                /**
                 * Sets [Builder.sandboxSlug] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sandboxSlug] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sandboxSlug(sandboxSlug: JsonField<String>) = apply {
                    this.sandboxSlug = sandboxSlug
                }

                /**
                 * Required for sandbox and computer_environment: thread isolates each thread; agent
                 * shares one computer across threads.
                 */
                fun scope(scope: Scope) = scope(JsonField.of(scope))

                /**
                 * Sets [Builder.scope] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.scope] with a well-typed [Scope] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun scope(scope: JsonField<Scope>) = apply { this.scope = scope }

                /** Snapshot used when creating new sandbox-backed computers. */
                fun snapshotId(snapshotId: String) = snapshotId(JsonField.of(snapshotId))

                /**
                 * Sets [Builder.snapshotId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.snapshotId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun snapshotId(snapshotId: JsonField<String>) = apply {
                    this.snapshotId = snapshotId
                }

                /** Current state of a server-provisioned agent-scoped sandbox. */
                fun status(status: String) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<String>) = apply { this.status = status }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [SandboxConfig].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): SandboxConfig =
                    SandboxConfig(
                        deleteAfterStopSeconds,
                        idleTtlSeconds,
                        (policyIds ?: JsonMissing.of()).map { it.toImmutable() },
                        sandboxId,
                        sandboxSlug,
                        scope,
                        snapshotId,
                        status,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): SandboxConfig = apply {
                if (validated) {
                    return@apply
                }

                deleteAfterStopSeconds()
                idleTtlSeconds()
                policyIds()
                sandboxId()
                sandboxSlug()
                scope().ifPresent { it.validate() }
                snapshotId()
                status()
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
                (if (deleteAfterStopSeconds.asKnown().isPresent) 1 else 0) +
                    (if (idleTtlSeconds.asKnown().isPresent) 1 else 0) +
                    (policyIds.asKnown().getOrNull()?.size ?: 0) +
                    (if (sandboxId.asKnown().isPresent) 1 else 0) +
                    (if (sandboxSlug.asKnown().isPresent) 1 else 0) +
                    (scope.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (snapshotId.asKnown().isPresent) 1 else 0) +
                    (if (status.asKnown().isPresent) 1 else 0)

            /**
             * Required for sandbox and computer_environment: thread isolates each thread; agent
             * shares one computer across threads.
             */
            class Scope @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val THREAD = of("thread")

                    @JvmField val AGENT = of("agent")

                    @JvmStatic fun of(value: String) = Scope(JsonField.of(value))
                }

                /** An enum containing [Scope]'s known values. */
                enum class Known {
                    THREAD,
                    AGENT,
                }

                /**
                 * An enum containing [Scope]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Scope] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    THREAD,
                    AGENT,
                    /**
                     * An enum member indicating that [Scope] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        THREAD -> Value.THREAD
                        AGENT -> Value.AGENT
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        THREAD -> Known.THREAD
                        AGENT -> Known.AGENT
                        else -> throw LangChainInvalidDataException("Unknown Scope: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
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
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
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

                return other is SandboxConfig &&
                    deleteAfterStopSeconds == other.deleteAfterStopSeconds &&
                    idleTtlSeconds == other.idleTtlSeconds &&
                    policyIds == other.policyIds &&
                    sandboxId == other.sandboxId &&
                    sandboxSlug == other.sandboxSlug &&
                    scope == other.scope &&
                    snapshotId == other.snapshotId &&
                    status == other.status &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    deleteAfterStopSeconds,
                    idleTtlSeconds,
                    policyIds,
                    sandboxId,
                    sandboxSlug,
                    scope,
                    snapshotId,
                    status,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "SandboxConfig{deleteAfterStopSeconds=$deleteAfterStopSeconds, idleTtlSeconds=$idleTtlSeconds, policyIds=$policyIds, sandboxId=$sandboxId, sandboxSlug=$sandboxSlug, scope=$scope, snapshotId=$snapshotId, status=$status, additionalProperties=$additionalProperties}"
        }

        /**
         * Defaults to state: no computer, files scoped to a thread. sandbox uses an isolated
         * computer; computer_environment uses a workspace-managed environment.
         */
        class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val STATE = of("state")

                @JvmField val SANDBOX = of("sandbox")

                @JvmField val COMPUTER_ENVIRONMENT = of("computer_environment")

                @JvmStatic fun of(value: String) = Type(JsonField.of(value))
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                STATE,
                SANDBOX,
                COMPUTER_ENVIRONMENT,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                STATE,
                SANDBOX,
                COMPUTER_ENVIRONMENT,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    STATE -> Value.STATE
                    SANDBOX -> Value.SANDBOX
                    COMPUTER_ENVIRONMENT -> Value.COMPUTER_ENVIRONMENT
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LangChainInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    STATE -> Known.STATE
                    SANDBOX -> Known.SANDBOX
                    COMPUTER_ENVIRONMENT -> Known.COMPUTER_ENVIRONMENT
                    else -> throw LangChainInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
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

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Backend &&
                computerEnvironment == other.computerEnvironment &&
                sandboxConfig == other.sandboxConfig &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(computerEnvironment, sandboxConfig, type, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Backend{computerEnvironment=$computerEnvironment, sandboxConfig=$sandboxConfig, type=$type, additionalProperties=$additionalProperties}"
    }

    class Display
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val icon: JsonField<String>,
        private val iconColor: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("icon") @ExcludeMissing icon: JsonField<String> = JsonMissing.of(),
            @JsonProperty("icon_color")
            @ExcludeMissing
            iconColor: JsonField<String> = JsonMissing.of(),
        ) : this(icon, iconColor, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun icon(): Optional<String> = icon.getOptional("icon")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun iconColor(): Optional<String> = iconColor.getOptional("icon_color")

        /**
         * Returns the raw JSON value of [icon].
         *
         * Unlike [icon], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("icon") @ExcludeMissing fun _icon(): JsonField<String> = icon

        /**
         * Returns the raw JSON value of [iconColor].
         *
         * Unlike [iconColor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("icon_color") @ExcludeMissing fun _iconColor(): JsonField<String> = iconColor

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

            /** Returns a mutable builder for constructing an instance of [Display]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Display]. */
        class Builder internal constructor() {

            private var icon: JsonField<String> = JsonMissing.of()
            private var iconColor: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(display: Display) = apply {
                icon = display.icon
                iconColor = display.iconColor
                additionalProperties = display.additionalProperties.toMutableMap()
            }

            fun icon(icon: String) = icon(JsonField.of(icon))

            /**
             * Sets [Builder.icon] to an arbitrary JSON value.
             *
             * You should usually call [Builder.icon] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun icon(icon: JsonField<String>) = apply { this.icon = icon }

            fun iconColor(iconColor: String) = iconColor(JsonField.of(iconColor))

            /**
             * Sets [Builder.iconColor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.iconColor] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun iconColor(iconColor: JsonField<String>) = apply { this.iconColor = iconColor }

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
             * Returns an immutable instance of [Display].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Display = Display(icon, iconColor, additionalProperties.toMutableMap())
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
        fun validate(): Display = apply {
            if (validated) {
                return@apply
            }

            icon()
            iconColor()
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
            (if (icon.asKnown().isPresent) 1 else 0) + (if (iconColor.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Display &&
                icon == other.icon &&
                iconColor == other.iconColor &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(icon, iconColor, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Display{icon=$icon, iconColor=$iconColor, additionalProperties=$additionalProperties}"
    }

    class Extras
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

            /** Returns a mutable builder for constructing an instance of [Extras]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Extras]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(extras: Extras) = apply {
                additionalProperties = extras.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Extras].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Extras = Extras(additionalProperties.toImmutable())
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
        fun validate(): Extras = apply {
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

            return other is Extras && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Extras{additionalProperties=$additionalProperties}"
    }

    /** Raw file map. Returned only when `include_files=true`. */
    class Files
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

            /** Returns a mutable builder for constructing an instance of [Files]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Files]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(files: Files) = apply {
                additionalProperties = files.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Files].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Files = Files(additionalProperties.toImmutable())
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
        fun validate(): Files = apply {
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

            return other is Files && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Files{additionalProperties=$additionalProperties}"
    }

    class Model
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of()
        ) : this(id, mutableMapOf())

        /**
         * Model id from GET /v1/fleet/models. Built-in ids are `provider:model` (e.g.
         * anthropic:claude-sonnet-4-6); workspace (custom) models use the workspace model id.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun id(): Optional<String> = id.getOptional("id")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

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

            /** Returns a mutable builder for constructing an instance of [Model]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Model]. */
        class Builder internal constructor() {

            private var id: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(model: Model) = apply {
                id = model.id
                additionalProperties = model.additionalProperties.toMutableMap()
            }

            /**
             * Model id from GET /v1/fleet/models. Built-in ids are `provider:model` (e.g.
             * anthropic:claude-sonnet-4-6); workspace (custom) models use the workspace model id.
             */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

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
             * Returns an immutable instance of [Model].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Model = Model(id, additionalProperties.toMutableMap())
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
        fun validate(): Model = apply {
            if (validated) {
                return@apply
            }

            id()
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
        @JvmSynthetic internal fun validity(): Int = (if (id.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Model &&
                id == other.id &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(id, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Model{id=$id, additionalProperties=$additionalProperties}"
    }

    class Options
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val traceInputsOutputs: JsonField<Boolean>,
        private val userTimezone: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("trace_inputs_outputs")
            @ExcludeMissing
            traceInputsOutputs: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("user_timezone")
            @ExcludeMissing
            userTimezone: JsonField<String> = JsonMissing.of(),
        ) : this(traceInputsOutputs, userTimezone, mutableMapOf())

        /**
         * Whether the agent records run inputs/outputs to its tracing project.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceInputsOutputs(): Optional<Boolean> =
            traceInputsOutputs.getOptional("trace_inputs_outputs")

        /**
         * Default IANA timezone for runs that don't supply one (e.g. trigger-fired runs with no
         * browser). Interactive runs inject the live timezone per-run and override this. Defaults
         * to UTC on create when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun userTimezone(): Optional<String> = userTimezone.getOptional("user_timezone")

        /**
         * Returns the raw JSON value of [traceInputsOutputs].
         *
         * Unlike [traceInputsOutputs], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("trace_inputs_outputs")
        @ExcludeMissing
        fun _traceInputsOutputs(): JsonField<Boolean> = traceInputsOutputs

        /**
         * Returns the raw JSON value of [userTimezone].
         *
         * Unlike [userTimezone], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("user_timezone")
        @ExcludeMissing
        fun _userTimezone(): JsonField<String> = userTimezone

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

            /** Returns a mutable builder for constructing an instance of [Options]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Options]. */
        class Builder internal constructor() {

            private var traceInputsOutputs: JsonField<Boolean> = JsonMissing.of()
            private var userTimezone: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(options: Options) = apply {
                traceInputsOutputs = options.traceInputsOutputs
                userTimezone = options.userTimezone
                additionalProperties = options.additionalProperties.toMutableMap()
            }

            /** Whether the agent records run inputs/outputs to its tracing project. */
            fun traceInputsOutputs(traceInputsOutputs: Boolean) =
                traceInputsOutputs(JsonField.of(traceInputsOutputs))

            /**
             * Sets [Builder.traceInputsOutputs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceInputsOutputs] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun traceInputsOutputs(traceInputsOutputs: JsonField<Boolean>) = apply {
                this.traceInputsOutputs = traceInputsOutputs
            }

            /**
             * Default IANA timezone for runs that don't supply one (e.g. trigger-fired runs with no
             * browser). Interactive runs inject the live timezone per-run and override this.
             * Defaults to UTC on create when omitted.
             */
            fun userTimezone(userTimezone: String) = userTimezone(JsonField.of(userTimezone))

            /**
             * Sets [Builder.userTimezone] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userTimezone] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun userTimezone(userTimezone: JsonField<String>) = apply {
                this.userTimezone = userTimezone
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
             * Returns an immutable instance of [Options].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Options =
                Options(traceInputsOutputs, userTimezone, additionalProperties.toMutableMap())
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
        fun validate(): Options = apply {
            if (validated) {
                return@apply
            }

            traceInputsOutputs()
            userTimezone()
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
            (if (traceInputsOutputs.asKnown().isPresent) 1 else 0) +
                (if (userTimezone.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Options &&
                traceInputsOutputs == other.traceInputsOutputs &&
                userTimezone == other.userTimezone &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(traceInputsOutputs, userTimezone, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Options{traceInputsOutputs=$traceInputsOutputs, userTimezone=$userTimezone, additionalProperties=$additionalProperties}"
    }

    class Owner
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val name: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        ) : this(id, name, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun id(): Optional<String> = id.getOptional("id")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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

            /** Returns a mutable builder for constructing an instance of [Owner]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Owner]. */
        class Builder internal constructor() {

            private var id: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(owner: Owner) = apply {
                id = owner.id
                name = owner.name
                additionalProperties = owner.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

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
             * Returns an immutable instance of [Owner].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Owner = Owner(id, name, additionalProperties.toMutableMap())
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
        fun validate(): Owner = apply {
            if (validated) {
                return@apply
            }

            id()
            name()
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
            (if (id.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Owner &&
                id == other.id &&
                name == other.name &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(id, name, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Owner{id=$id, name=$name, additionalProperties=$additionalProperties}"
    }

    class Permissions
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val identity: JsonField<Identity>,
        private val sharedUsers: JsonField<SharedUsers>,
        private val tenantAccessLevel: JsonField<TenantAccessLevel>,
        private val visibility: JsonField<Visibility>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("identity")
            @ExcludeMissing
            identity: JsonField<Identity> = JsonMissing.of(),
            @JsonProperty("shared_users")
            @ExcludeMissing
            sharedUsers: JsonField<SharedUsers> = JsonMissing.of(),
            @JsonProperty("tenant_access_level")
            @ExcludeMissing
            tenantAccessLevel: JsonField<TenantAccessLevel> = JsonMissing.of(),
            @JsonProperty("visibility")
            @ExcludeMissing
            visibility: JsonField<Visibility> = JsonMissing.of(),
        ) : this(identity, sharedUsers, tenantAccessLevel, visibility, mutableMapOf())

        /**
         * Whose credentials the agent runs with. `personal` (the default) uses the calling user's
         * own credentials; `shared` uses a fixed, shared set of credentials, so every caller runs
         * the agent as the same account.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun identity(): Optional<Identity> = identity.getOptional("identity")

        /**
         * Per-user access grants, applied on top of `visibility`.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sharedUsers(): Optional<SharedUsers> = sharedUsers.getOptional("shared_users")

        /**
         * Access level every workspace member gets when `visibility` is `tenant`. `read` (the
         * default) allows viewing, `run` adds running, and `write` adds editing; each level
         * includes the ones before it.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tenantAccessLevel(): Optional<TenantAccessLevel> =
            tenantAccessLevel.getOptional("tenant_access_level")

        /**
         * Where the agent is published. `user` (the default) keeps it private to its owner;
         * `tenant` publishes it to the whole workspace, where every member gets
         * `tenant_access_level`.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun visibility(): Optional<Visibility> = visibility.getOptional("visibility")

        /**
         * Returns the raw JSON value of [identity].
         *
         * Unlike [identity], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("identity") @ExcludeMissing fun _identity(): JsonField<Identity> = identity

        /**
         * Returns the raw JSON value of [sharedUsers].
         *
         * Unlike [sharedUsers], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("shared_users")
        @ExcludeMissing
        fun _sharedUsers(): JsonField<SharedUsers> = sharedUsers

        /**
         * Returns the raw JSON value of [tenantAccessLevel].
         *
         * Unlike [tenantAccessLevel], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("tenant_access_level")
        @ExcludeMissing
        fun _tenantAccessLevel(): JsonField<TenantAccessLevel> = tenantAccessLevel

        /**
         * Returns the raw JSON value of [visibility].
         *
         * Unlike [visibility], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("visibility")
        @ExcludeMissing
        fun _visibility(): JsonField<Visibility> = visibility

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

            /** Returns a mutable builder for constructing an instance of [Permissions]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Permissions]. */
        class Builder internal constructor() {

            private var identity: JsonField<Identity> = JsonMissing.of()
            private var sharedUsers: JsonField<SharedUsers> = JsonMissing.of()
            private var tenantAccessLevel: JsonField<TenantAccessLevel> = JsonMissing.of()
            private var visibility: JsonField<Visibility> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(permissions: Permissions) = apply {
                identity = permissions.identity
                sharedUsers = permissions.sharedUsers
                tenantAccessLevel = permissions.tenantAccessLevel
                visibility = permissions.visibility
                additionalProperties = permissions.additionalProperties.toMutableMap()
            }

            /**
             * Whose credentials the agent runs with. `personal` (the default) uses the calling
             * user's own credentials; `shared` uses a fixed, shared set of credentials, so every
             * caller runs the agent as the same account.
             */
            fun identity(identity: Identity) = identity(JsonField.of(identity))

            /**
             * Sets [Builder.identity] to an arbitrary JSON value.
             *
             * You should usually call [Builder.identity] with a well-typed [Identity] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun identity(identity: JsonField<Identity>) = apply { this.identity = identity }

            /** Per-user access grants, applied on top of `visibility`. */
            fun sharedUsers(sharedUsers: SharedUsers) = sharedUsers(JsonField.of(sharedUsers))

            /**
             * Sets [Builder.sharedUsers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sharedUsers] with a well-typed [SharedUsers] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sharedUsers(sharedUsers: JsonField<SharedUsers>) = apply {
                this.sharedUsers = sharedUsers
            }

            /**
             * Access level every workspace member gets when `visibility` is `tenant`. `read` (the
             * default) allows viewing, `run` adds running, and `write` adds editing; each level
             * includes the ones before it.
             */
            fun tenantAccessLevel(tenantAccessLevel: TenantAccessLevel) =
                tenantAccessLevel(JsonField.of(tenantAccessLevel))

            /**
             * Sets [Builder.tenantAccessLevel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tenantAccessLevel] with a well-typed
             * [TenantAccessLevel] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun tenantAccessLevel(tenantAccessLevel: JsonField<TenantAccessLevel>) = apply {
                this.tenantAccessLevel = tenantAccessLevel
            }

            /**
             * Where the agent is published. `user` (the default) keeps it private to its owner;
             * `tenant` publishes it to the whole workspace, where every member gets
             * `tenant_access_level`.
             */
            fun visibility(visibility: Visibility) = visibility(JsonField.of(visibility))

            /**
             * Sets [Builder.visibility] to an arbitrary JSON value.
             *
             * You should usually call [Builder.visibility] with a well-typed [Visibility] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun visibility(visibility: JsonField<Visibility>) = apply {
                this.visibility = visibility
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
             * Returns an immutable instance of [Permissions].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Permissions =
                Permissions(
                    identity,
                    sharedUsers,
                    tenantAccessLevel,
                    visibility,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Permissions = apply {
            if (validated) {
                return@apply
            }

            identity().ifPresent { it.validate() }
            sharedUsers().ifPresent { it.validate() }
            tenantAccessLevel().ifPresent { it.validate() }
            visibility().ifPresent { it.validate() }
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
            (identity.asKnown().getOrNull()?.validity() ?: 0) +
                (sharedUsers.asKnown().getOrNull()?.validity() ?: 0) +
                (tenantAccessLevel.asKnown().getOrNull()?.validity() ?: 0) +
                (visibility.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * Whose credentials the agent runs with. `personal` (the default) uses the calling user's
         * own credentials; `shared` uses a fixed, shared set of credentials, so every caller runs
         * the agent as the same account.
         */
        class Identity @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val PERSONAL = of("personal")

                @JvmField val SHARED = of("shared")

                @JvmStatic fun of(value: String) = Identity(JsonField.of(value))
            }

            /** An enum containing [Identity]'s known values. */
            enum class Known {
                PERSONAL,
                SHARED,
            }

            /**
             * An enum containing [Identity]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Identity] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                PERSONAL,
                SHARED,
                /**
                 * An enum member indicating that [Identity] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    PERSONAL -> Value.PERSONAL
                    SHARED -> Value.SHARED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LangChainInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    PERSONAL -> Known.PERSONAL
                    SHARED -> Known.SHARED
                    else -> throw LangChainInvalidDataException("Unknown Identity: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Identity = apply {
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

                return other is Identity && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Per-user access grants, applied on top of `visibility`. */
        class SharedUsers
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val read: JsonField<List<String>>,
            private val run: JsonField<List<String>>,
            private val update: JsonField<List<String>>,
            private val write: JsonField<List<String>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("read")
                @ExcludeMissing
                read: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("run")
                @ExcludeMissing
                run: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("update")
                @ExcludeMissing
                update: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("write")
                @ExcludeMissing
                write: JsonField<List<String>> = JsonMissing.of(),
            ) : this(read, run, update, write, mutableMapOf())

            /**
             * User IDs that can view the agent.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun read(): Optional<List<String>> = read.getOptional("read")

            /**
             * User IDs that can view and run the agent.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun run(): Optional<List<String>> = run.getOptional("run")

            /**
             * Deprecated: use `write`. Accepted on input and echoed on output for backwards
             * compatibility; `update` and `write` resolve to the same users.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun update(): Optional<List<String>> = update.getOptional("update")

            /**
             * User IDs that can view, run, and edit the agent.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun write(): Optional<List<String>> = write.getOptional("write")

            /**
             * Returns the raw JSON value of [read].
             *
             * Unlike [read], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("read") @ExcludeMissing fun _read(): JsonField<List<String>> = read

            /**
             * Returns the raw JSON value of [run].
             *
             * Unlike [run], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("run") @ExcludeMissing fun _run(): JsonField<List<String>> = run

            /**
             * Returns the raw JSON value of [update].
             *
             * Unlike [update], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("update") @ExcludeMissing fun _update(): JsonField<List<String>> = update

            /**
             * Returns the raw JSON value of [write].
             *
             * Unlike [write], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("write") @ExcludeMissing fun _write(): JsonField<List<String>> = write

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

                /** Returns a mutable builder for constructing an instance of [SharedUsers]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [SharedUsers]. */
            class Builder internal constructor() {

                private var read: JsonField<MutableList<String>>? = null
                private var run: JsonField<MutableList<String>>? = null
                private var update: JsonField<MutableList<String>>? = null
                private var write: JsonField<MutableList<String>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(sharedUsers: SharedUsers) = apply {
                    read = sharedUsers.read.map { it.toMutableList() }
                    run = sharedUsers.run.map { it.toMutableList() }
                    update = sharedUsers.update.map { it.toMutableList() }
                    write = sharedUsers.write.map { it.toMutableList() }
                    additionalProperties = sharedUsers.additionalProperties.toMutableMap()
                }

                /** User IDs that can view the agent. */
                fun read(read: List<String>) = read(JsonField.of(read))

                /**
                 * Sets [Builder.read] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.read] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun read(read: JsonField<List<String>>) = apply {
                    this.read = read.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [Builder.read].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addRead(read: String) = apply {
                    this.read =
                        (this.read ?: JsonField.of(mutableListOf())).also {
                            checkKnown("read", it).add(read)
                        }
                }

                /** User IDs that can view and run the agent. */
                fun run(run: List<String>) = run(JsonField.of(run))

                /**
                 * Sets [Builder.run] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.run] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun run(run: JsonField<List<String>>) = apply {
                    this.run = run.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [Builder.run].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addRun(run: String) = apply {
                    this.run =
                        (this.run ?: JsonField.of(mutableListOf())).also {
                            checkKnown("run", it).add(run)
                        }
                }

                /**
                 * Deprecated: use `write`. Accepted on input and echoed on output for backwards
                 * compatibility; `update` and `write` resolve to the same users.
                 */
                fun update(update: List<String>) = update(JsonField.of(update))

                /**
                 * Sets [Builder.update] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.update] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun update(update: JsonField<List<String>>) = apply {
                    this.update = update.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [Builder.update].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addUpdate(update: String) = apply {
                    this.update =
                        (this.update ?: JsonField.of(mutableListOf())).also {
                            checkKnown("update", it).add(update)
                        }
                }

                /** User IDs that can view, run, and edit the agent. */
                fun write(write: List<String>) = write(JsonField.of(write))

                /**
                 * Sets [Builder.write] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.write] with a well-typed `List<String>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun write(write: JsonField<List<String>>) = apply {
                    this.write = write.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [Builder.write].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addWrite(write: String) = apply {
                    this.write =
                        (this.write ?: JsonField.of(mutableListOf())).also {
                            checkKnown("write", it).add(write)
                        }
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [SharedUsers].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): SharedUsers =
                    SharedUsers(
                        (read ?: JsonMissing.of()).map { it.toImmutable() },
                        (run ?: JsonMissing.of()).map { it.toImmutable() },
                        (update ?: JsonMissing.of()).map { it.toImmutable() },
                        (write ?: JsonMissing.of()).map { it.toImmutable() },
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): SharedUsers = apply {
                if (validated) {
                    return@apply
                }

                read()
                run()
                update()
                write()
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
                (read.asKnown().getOrNull()?.size ?: 0) +
                    (run.asKnown().getOrNull()?.size ?: 0) +
                    (update.asKnown().getOrNull()?.size ?: 0) +
                    (write.asKnown().getOrNull()?.size ?: 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is SharedUsers &&
                    read == other.read &&
                    run == other.run &&
                    update == other.update &&
                    write == other.write &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(read, run, update, write, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "SharedUsers{read=$read, run=$run, update=$update, write=$write, additionalProperties=$additionalProperties}"
        }

        /**
         * Access level every workspace member gets when `visibility` is `tenant`. `read` (the
         * default) allows viewing, `run` adds running, and `write` adds editing; each level
         * includes the ones before it.
         */
        class TenantAccessLevel
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val READ = of("read")

                @JvmField val RUN = of("run")

                @JvmField val WRITE = of("write")

                @JvmStatic fun of(value: String) = TenantAccessLevel(JsonField.of(value))
            }

            /** An enum containing [TenantAccessLevel]'s known values. */
            enum class Known {
                READ,
                RUN,
                WRITE,
            }

            /**
             * An enum containing [TenantAccessLevel]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [TenantAccessLevel] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                READ,
                RUN,
                WRITE,
                /**
                 * An enum member indicating that [TenantAccessLevel] was instantiated with an
                 * unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    READ -> Value.READ
                    RUN -> Value.RUN
                    WRITE -> Value.WRITE
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LangChainInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    READ -> Known.READ
                    RUN -> Known.RUN
                    WRITE -> Known.WRITE
                    else -> throw LangChainInvalidDataException("Unknown TenantAccessLevel: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): TenantAccessLevel = apply {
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

                return other is TenantAccessLevel && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * Where the agent is published. `user` (the default) keeps it private to its owner;
         * `tenant` publishes it to the whole workspace, where every member gets
         * `tenant_access_level`.
         */
        class Visibility @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val TENANT = of("tenant")

                @JvmField val USER = of("user")

                @JvmStatic fun of(value: String) = Visibility(JsonField.of(value))
            }

            /** An enum containing [Visibility]'s known values. */
            enum class Known {
                TENANT,
                USER,
            }

            /**
             * An enum containing [Visibility]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Visibility] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                TENANT,
                USER,
                /**
                 * An enum member indicating that [Visibility] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    TENANT -> Value.TENANT
                    USER -> Value.USER
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LangChainInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    TENANT -> Known.TENANT
                    USER -> Known.USER
                    else -> throw LangChainInvalidDataException("Unknown Visibility: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Visibility = apply {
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

                return other is Visibility && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Permissions &&
                identity == other.identity &&
                sharedUsers == other.sharedUsers &&
                tenantAccessLevel == other.tenantAccessLevel &&
                visibility == other.visibility &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(identity, sharedUsers, tenantAccessLevel, visibility, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Permissions{identity=$identity, sharedUsers=$sharedUsers, tenantAccessLevel=$tenantAccessLevel, visibility=$visibility, additionalProperties=$additionalProperties}"
    }

    class Registry
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val environments: JsonField<List<Environment>>,
        private val name: JsonField<String>,
        private val sourceType: JsonField<SourceType>,
        private val tagKeyId: JsonField<String>,
        private val tagValueId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("environments")
            @ExcludeMissing
            environments: JsonField<List<Environment>> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("source_type")
            @ExcludeMissing
            sourceType: JsonField<SourceType> = JsonMissing.of(),
            @JsonProperty("tag_key_id")
            @ExcludeMissing
            tagKeyId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tag_value_id")
            @ExcludeMissing
            tagValueId: JsonField<String> = JsonMissing.of(),
        ) : this(id, environments, name, sourceType, tagKeyId, tagValueId, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun id(): Optional<String> = id.getOptional("id")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun environments(): Optional<List<Environment>> = environments.getOptional("environments")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sourceType(): Optional<SourceType> = sourceType.getOptional("source_type")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tagKeyId(): Optional<String> = tagKeyId.getOptional("tag_key_id")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tagValueId(): Optional<String> = tagValueId.getOptional("tag_value_id")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [environments].
         *
         * Unlike [environments], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("environments")
        @ExcludeMissing
        fun _environments(): JsonField<List<Environment>> = environments

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [sourceType].
         *
         * Unlike [sourceType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("source_type")
        @ExcludeMissing
        fun _sourceType(): JsonField<SourceType> = sourceType

        /**
         * Returns the raw JSON value of [tagKeyId].
         *
         * Unlike [tagKeyId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tag_key_id") @ExcludeMissing fun _tagKeyId(): JsonField<String> = tagKeyId

        /**
         * Returns the raw JSON value of [tagValueId].
         *
         * Unlike [tagValueId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tag_value_id")
        @ExcludeMissing
        fun _tagValueId(): JsonField<String> = tagValueId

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

            /** Returns a mutable builder for constructing an instance of [Registry]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Registry]. */
        class Builder internal constructor() {

            private var id: JsonField<String> = JsonMissing.of()
            private var environments: JsonField<MutableList<Environment>>? = null
            private var name: JsonField<String> = JsonMissing.of()
            private var sourceType: JsonField<SourceType> = JsonMissing.of()
            private var tagKeyId: JsonField<String> = JsonMissing.of()
            private var tagValueId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(registry: Registry) = apply {
                id = registry.id
                environments = registry.environments.map { it.toMutableList() }
                name = registry.name
                sourceType = registry.sourceType
                tagKeyId = registry.tagKeyId
                tagValueId = registry.tagValueId
                additionalProperties = registry.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            fun environments(environments: List<Environment>) =
                environments(JsonField.of(environments))

            /**
             * Sets [Builder.environments] to an arbitrary JSON value.
             *
             * You should usually call [Builder.environments] with a well-typed `List<Environment>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun environments(environments: JsonField<List<Environment>>) = apply {
                this.environments = environments.map { it.toMutableList() }
            }

            /**
             * Adds a single [Environment] to [environments].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEnvironment(environment: Environment) = apply {
                environments =
                    (environments ?: JsonField.of(mutableListOf())).also {
                        checkKnown("environments", it).add(environment)
                    }
            }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            fun sourceType(sourceType: SourceType) = sourceType(JsonField.of(sourceType))

            /**
             * Sets [Builder.sourceType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sourceType] with a well-typed [SourceType] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sourceType(sourceType: JsonField<SourceType>) = apply {
                this.sourceType = sourceType
            }

            fun tagKeyId(tagKeyId: String) = tagKeyId(JsonField.of(tagKeyId))

            /**
             * Sets [Builder.tagKeyId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tagKeyId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tagKeyId(tagKeyId: JsonField<String>) = apply { this.tagKeyId = tagKeyId }

            fun tagValueId(tagValueId: String) = tagValueId(JsonField.of(tagValueId))

            /**
             * Sets [Builder.tagValueId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tagValueId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tagValueId(tagValueId: JsonField<String>) = apply { this.tagValueId = tagValueId }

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
             * Returns an immutable instance of [Registry].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Registry =
                Registry(
                    id,
                    (environments ?: JsonMissing.of()).map { it.toImmutable() },
                    name,
                    sourceType,
                    tagKeyId,
                    tagValueId,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Registry = apply {
            if (validated) {
                return@apply
            }

            id()
            environments().ifPresent { it.forEach { it.validate() } }
            name()
            sourceType().ifPresent { it.validate() }
            tagKeyId()
            tagValueId()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (environments.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (sourceType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (tagKeyId.asKnown().isPresent) 1 else 0) +
                (if (tagValueId.asKnown().isPresent) 1 else 0)

        class Environment
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val agentId: JsonField<String>,
            private val environment: JsonField<InnerEnvironment>,
            private val tracerSessionId: JsonField<String>,
            private val tracerSessionName: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("agent_id")
                @ExcludeMissing
                agentId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("environment")
                @ExcludeMissing
                environment: JsonField<InnerEnvironment> = JsonMissing.of(),
                @JsonProperty("tracer_session_id")
                @ExcludeMissing
                tracerSessionId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("tracer_session_name")
                @ExcludeMissing
                tracerSessionName: JsonField<String> = JsonMissing.of(),
            ) : this(id, agentId, environment, tracerSessionId, tracerSessionName, mutableMapOf())

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun agentId(): Optional<String> = agentId.getOptional("agent_id")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun environment(): Optional<InnerEnvironment> = environment.getOptional("environment")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun tracerSessionId(): Optional<String> =
                tracerSessionId.getOptional("tracer_session_id")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun tracerSessionName(): Optional<String> =
                tracerSessionName.getOptional("tracer_session_name")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [agentId].
             *
             * Unlike [agentId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("agent_id") @ExcludeMissing fun _agentId(): JsonField<String> = agentId

            /**
             * Returns the raw JSON value of [environment].
             *
             * Unlike [environment], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("environment")
            @ExcludeMissing
            fun _environment(): JsonField<InnerEnvironment> = environment

            /**
             * Returns the raw JSON value of [tracerSessionId].
             *
             * Unlike [tracerSessionId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("tracer_session_id")
            @ExcludeMissing
            fun _tracerSessionId(): JsonField<String> = tracerSessionId

            /**
             * Returns the raw JSON value of [tracerSessionName].
             *
             * Unlike [tracerSessionName], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("tracer_session_name")
            @ExcludeMissing
            fun _tracerSessionName(): JsonField<String> = tracerSessionName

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

                /** Returns a mutable builder for constructing an instance of [Environment]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Environment]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var agentId: JsonField<String> = JsonMissing.of()
                private var environment: JsonField<InnerEnvironment> = JsonMissing.of()
                private var tracerSessionId: JsonField<String> = JsonMissing.of()
                private var tracerSessionName: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(environment: Environment) = apply {
                    id = environment.id
                    agentId = environment.agentId
                    this.environment = environment.environment
                    tracerSessionId = environment.tracerSessionId
                    tracerSessionName = environment.tracerSessionName
                    additionalProperties = environment.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun agentId(agentId: String) = agentId(JsonField.of(agentId))

                /**
                 * Sets [Builder.agentId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.agentId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun agentId(agentId: JsonField<String>) = apply { this.agentId = agentId }

                fun environment(environment: InnerEnvironment) =
                    environment(JsonField.of(environment))

                /**
                 * Sets [Builder.environment] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.environment] with a well-typed
                 * [InnerEnvironment] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun environment(environment: JsonField<InnerEnvironment>) = apply {
                    this.environment = environment
                }

                fun tracerSessionId(tracerSessionId: String) =
                    tracerSessionId(JsonField.of(tracerSessionId))

                /**
                 * Sets [Builder.tracerSessionId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.tracerSessionId] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun tracerSessionId(tracerSessionId: JsonField<String>) = apply {
                    this.tracerSessionId = tracerSessionId
                }

                fun tracerSessionName(tracerSessionName: String) =
                    tracerSessionName(JsonField.of(tracerSessionName))

                /**
                 * Sets [Builder.tracerSessionName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.tracerSessionName] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun tracerSessionName(tracerSessionName: JsonField<String>) = apply {
                    this.tracerSessionName = tracerSessionName
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Environment].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Environment =
                    Environment(
                        id,
                        agentId,
                        environment,
                        tracerSessionId,
                        tracerSessionName,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Environment = apply {
                if (validated) {
                    return@apply
                }

                id()
                agentId()
                environment().ifPresent { it.validate() }
                tracerSessionId()
                tracerSessionName()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (agentId.asKnown().isPresent) 1 else 0) +
                    (environment.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (tracerSessionId.asKnown().isPresent) 1 else 0) +
                    (if (tracerSessionName.asKnown().isPresent) 1 else 0)

            class InnerEnvironment
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val LOCAL = of("local")

                    @JvmField val DEVELOPMENT = of("development")

                    @JvmField val STAGING = of("staging")

                    @JvmField val PRODUCTION = of("production")

                    @JvmStatic fun of(value: String) = InnerEnvironment(JsonField.of(value))
                }

                /** An enum containing [InnerEnvironment]'s known values. */
                enum class Known {
                    LOCAL,
                    DEVELOPMENT,
                    STAGING,
                    PRODUCTION,
                }

                /**
                 * An enum containing [InnerEnvironment]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [InnerEnvironment] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    LOCAL,
                    DEVELOPMENT,
                    STAGING,
                    PRODUCTION,
                    /**
                     * An enum member indicating that [InnerEnvironment] was instantiated with an
                     * unknown value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        LOCAL -> Value.LOCAL
                        DEVELOPMENT -> Value.DEVELOPMENT
                        STAGING -> Value.STAGING
                        PRODUCTION -> Value.PRODUCTION
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        LOCAL -> Known.LOCAL
                        DEVELOPMENT -> Known.DEVELOPMENT
                        STAGING -> Known.STAGING
                        PRODUCTION -> Known.PRODUCTION
                        else ->
                            throw LangChainInvalidDataException("Unknown InnerEnvironment: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws LangChainInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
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
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): InnerEnvironment = apply {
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

                    return other is InnerEnvironment && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Environment &&
                    id == other.id &&
                    agentId == other.agentId &&
                    environment == other.environment &&
                    tracerSessionId == other.tracerSessionId &&
                    tracerSessionName == other.tracerSessionName &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    agentId,
                    environment,
                    tracerSessionId,
                    tracerSessionName,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Environment{id=$id, agentId=$agentId, environment=$environment, tracerSessionId=$tracerSessionId, tracerSessionName=$tracerSessionName, additionalProperties=$additionalProperties}"
        }

        class SourceType @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val LSD = of("lsd")

                @JvmField val MDA = of("mda")

                @JvmField val EXTERNAL = of("external")

                @JvmField val FLEET = of("fleet")

                @JvmStatic fun of(value: String) = SourceType(JsonField.of(value))
            }

            /** An enum containing [SourceType]'s known values. */
            enum class Known {
                LSD,
                MDA,
                EXTERNAL,
                FLEET,
            }

            /**
             * An enum containing [SourceType]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [SourceType] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                LSD,
                MDA,
                EXTERNAL,
                FLEET,
                /**
                 * An enum member indicating that [SourceType] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    LSD -> Value.LSD
                    MDA -> Value.MDA
                    EXTERNAL -> Value.EXTERNAL
                    FLEET -> Value.FLEET
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LangChainInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    LSD -> Known.LSD
                    MDA -> Known.MDA
                    EXTERNAL -> Known.EXTERNAL
                    FLEET -> Known.FLEET
                    else -> throw LangChainInvalidDataException("Unknown SourceType: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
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

            return other is Registry &&
                id == other.id &&
                environments == other.environments &&
                name == other.name &&
                sourceType == other.sourceType &&
                tagKeyId == other.tagKeyId &&
                tagValueId == other.tagValueId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                environments,
                name,
                sourceType,
                tagKeyId,
                tagValueId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Registry{id=$id, environments=$environments, name=$name, sourceType=$sourceType, tagKeyId=$tagKeyId, tagValueId=$tagValueId, additionalProperties=$additionalProperties}"
    }

    class Subagent
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val description: JsonField<String>,
        private val instructions: JsonField<String>,
        private val model: JsonField<Model>,
        private val name: JsonField<String>,
        private val systemPrompt: JsonField<String>,
        private val tools: JsonField<Tools>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("system_prompt")
            @ExcludeMissing
            systemPrompt: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tools") @ExcludeMissing tools: JsonField<Tools> = JsonMissing.of(),
        ) : this(description, instructions, model, name, systemPrompt, tools, mutableMapOf())

        /**
         * Short human-readable description.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * Deprecated: use `system_prompt`. Accepted for backwards compatibility; `system_prompt`
         * takes precedence when both are set.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun instructions(): Optional<String> = instructions.getOptional("instructions")

        /**
         * Model for this subagent. Inherits the parent agent's model when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun model(): Optional<Model> = model.getOptional("model")

        /**
         * Subagent slug. Becomes `subagents/<name>/AGENTS.md`.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Subagent system prompt. Written to `subagents/<name>/AGENTS.md`.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun systemPrompt(): Optional<String> = systemPrompt.getOptional("system_prompt")

        /**
         * Subagent tool config. Written to `subagents/<name>/tools.json`.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tools(): Optional<Tools> = tools.getOptional("tools")

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [instructions].
         *
         * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("instructions")
        @ExcludeMissing
        fun _instructions(): JsonField<String> = instructions

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [systemPrompt].
         *
         * Unlike [systemPrompt], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("system_prompt")
        @ExcludeMissing
        fun _systemPrompt(): JsonField<String> = systemPrompt

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<Tools> = tools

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

            /** Returns a mutable builder for constructing an instance of [Subagent]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Subagent]. */
        class Builder internal constructor() {

            private var description: JsonField<String> = JsonMissing.of()
            private var instructions: JsonField<String> = JsonMissing.of()
            private var model: JsonField<Model> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var systemPrompt: JsonField<String> = JsonMissing.of()
            private var tools: JsonField<Tools> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(subagent: Subagent) = apply {
                description = subagent.description
                instructions = subagent.instructions
                model = subagent.model
                name = subagent.name
                systemPrompt = subagent.systemPrompt
                tools = subagent.tools
                additionalProperties = subagent.additionalProperties.toMutableMap()
            }

            /** Short human-readable description. */
            fun description(description: String) = description(JsonField.of(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /**
             * Deprecated: use `system_prompt`. Accepted for backwards compatibility;
             * `system_prompt` takes precedence when both are set.
             */
            fun instructions(instructions: String) = instructions(JsonField.of(instructions))

            /**
             * Sets [Builder.instructions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.instructions] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun instructions(instructions: JsonField<String>) = apply {
                this.instructions = instructions
            }

            /** Model for this subagent. Inherits the parent agent's model when omitted. */
            fun model(model: Model) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [Model] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun model(model: JsonField<Model>) = apply { this.model = model }

            /** Subagent slug. Becomes `subagents/<name>/AGENTS.md`. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** Subagent system prompt. Written to `subagents/<name>/AGENTS.md`. */
            fun systemPrompt(systemPrompt: String) = systemPrompt(JsonField.of(systemPrompt))

            /**
             * Sets [Builder.systemPrompt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.systemPrompt] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun systemPrompt(systemPrompt: JsonField<String>) = apply {
                this.systemPrompt = systemPrompt
            }

            /** Subagent tool config. Written to `subagents/<name>/tools.json`. */
            fun tools(tools: Tools) = tools(JsonField.of(tools))

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed [Tools] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tools(tools: JsonField<Tools>) = apply { this.tools = tools }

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
             * Returns an immutable instance of [Subagent].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Subagent =
                Subagent(
                    description,
                    instructions,
                    model,
                    name,
                    systemPrompt,
                    tools,
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Subagent = apply {
            if (validated) {
                return@apply
            }

            description()
            instructions()
            model().ifPresent { it.validate() }
            name()
            systemPrompt()
            tools().ifPresent { it.validate() }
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
            (if (description.asKnown().isPresent) 1 else 0) +
                (if (instructions.asKnown().isPresent) 1 else 0) +
                (model.asKnown().getOrNull()?.validity() ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (systemPrompt.asKnown().isPresent) 1 else 0) +
                (tools.asKnown().getOrNull()?.validity() ?: 0)

        /** Model for this subagent. Inherits the parent agent's model when omitted. */
        class Model
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of()
            ) : this(id, mutableMapOf())

            /**
             * Model id from GET /v1/fleet/models. Built-in ids are `provider:model` (e.g.
             * anthropic:claude-sonnet-4-6); workspace (custom) models use the workspace model id.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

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

                /** Returns a mutable builder for constructing an instance of [Model]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Model]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(model: Model) = apply {
                    id = model.id
                    additionalProperties = model.additionalProperties.toMutableMap()
                }

                /**
                 * Model id from GET /v1/fleet/models. Built-in ids are `provider:model` (e.g.
                 * anthropic:claude-sonnet-4-6); workspace (custom) models use the workspace model
                 * id.
                 */
                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Model].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Model = Model(id, additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Model = apply {
                if (validated) {
                    return@apply
                }

                id()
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
            @JvmSynthetic internal fun validity(): Int = (if (id.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Model &&
                    id == other.id &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(id, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Model{id=$id, additionalProperties=$additionalProperties}"
        }

        /** Subagent tool config. Written to `subagents/<name>/tools.json`. */
        class Tools
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val interruptConfig: JsonValue,
            private val tools: JsonField<List<Tool>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("interrupt_config")
                @ExcludeMissing
                interruptConfig: JsonValue = JsonMissing.of(),
                @JsonProperty("tools")
                @ExcludeMissing
                tools: JsonField<List<Tool>> = JsonMissing.of(),
            ) : this(interruptConfig, tools, mutableMapOf())

            /**
             * Per-tool interrupt rules keyed by tool name. Each value is `true` (require approval
             * before the tool runs) / `false` (run automatically), or an object with
             * `allowed_decisions` (subset of approve/edit/reject/respond), `description`, and
             * `args_schema`. `{}` = no interrupts.
             *
             * This arbitrary value can be deserialized into a custom type using the `convert`
             * method:
             * ```java
             * MyClass myObject = tools.interruptConfig().convert(MyClass.class);
             * ```
             */
            @JsonProperty("interrupt_config")
            @ExcludeMissing
            fun _interruptConfig(): JsonValue = interruptConfig

            /**
             * MCP tools available to the agent. Serialised to `tools.json`.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun tools(): Optional<List<Tool>> = tools.getOptional("tools")

            /**
             * Returns the raw JSON value of [tools].
             *
             * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<Tool>> = tools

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

                /** Returns a mutable builder for constructing an instance of [Tools]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Tools]. */
            class Builder internal constructor() {

                private var interruptConfig: JsonValue = JsonMissing.of()
                private var tools: JsonField<MutableList<Tool>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(tools: Tools) = apply {
                    interruptConfig = tools.interruptConfig
                    this.tools = tools.tools.map { it.toMutableList() }
                    additionalProperties = tools.additionalProperties.toMutableMap()
                }

                /**
                 * Per-tool interrupt rules keyed by tool name. Each value is `true` (require
                 * approval before the tool runs) / `false` (run automatically), or an object with
                 * `allowed_decisions` (subset of approve/edit/reject/respond), `description`, and
                 * `args_schema`. `{}` = no interrupts.
                 */
                fun interruptConfig(interruptConfig: JsonValue) = apply {
                    this.interruptConfig = interruptConfig
                }

                /** MCP tools available to the agent. Serialised to `tools.json`. */
                fun tools(tools: List<Tool>) = tools(JsonField.of(tools))

                /**
                 * Sets [Builder.tools] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.tools] with a well-typed `List<Tool>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun tools(tools: JsonField<List<Tool>>) = apply {
                    this.tools = tools.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Tool] to [tools].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addTool(tool: Tool) = apply {
                    tools =
                        (tools ?: JsonField.of(mutableListOf())).also {
                            checkKnown("tools", it).add(tool)
                        }
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Tools].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Tools =
                    Tools(
                        interruptConfig,
                        (tools ?: JsonMissing.of()).map { it.toImmutable() },
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Tools = apply {
                if (validated) {
                    return@apply
                }

                tools().ifPresent { it.forEach { it.validate() } }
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
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

            class Tool
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val displayName: JsonField<String>,
                private val mcpServerName: JsonField<String>,
                private val mcpServerUrl: JsonField<String>,
                private val name: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("display_name")
                    @ExcludeMissing
                    displayName: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("mcp_server_name")
                    @ExcludeMissing
                    mcpServerName: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("mcp_server_url")
                    @ExcludeMissing
                    mcpServerUrl: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                ) : this(displayName, mcpServerName, mcpServerUrl, name, mutableMapOf())

                /**
                 * Display name for the tool. Defaults to the tool name when empty.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun displayName(): Optional<String> = displayName.getOptional("display_name")

                /**
                 * Display name for the MCP server. Defaults to the URL when empty.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun mcpServerName(): Optional<String> = mcpServerName.getOptional("mcp_server_name")

                /**
                 * URL of the MCP server hosting this tool.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun mcpServerUrl(): Optional<String> = mcpServerUrl.getOptional("mcp_server_url")

                /**
                 * Tool name as exposed by the MCP server.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun name(): Optional<String> = name.getOptional("name")

                /**
                 * Returns the raw JSON value of [displayName].
                 *
                 * Unlike [displayName], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("display_name")
                @ExcludeMissing
                fun _displayName(): JsonField<String> = displayName

                /**
                 * Returns the raw JSON value of [mcpServerName].
                 *
                 * Unlike [mcpServerName], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("mcp_server_name")
                @ExcludeMissing
                fun _mcpServerName(): JsonField<String> = mcpServerName

                /**
                 * Returns the raw JSON value of [mcpServerUrl].
                 *
                 * Unlike [mcpServerUrl], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("mcp_server_url")
                @ExcludeMissing
                fun _mcpServerUrl(): JsonField<String> = mcpServerUrl

                /**
                 * Returns the raw JSON value of [name].
                 *
                 * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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

                    /** Returns a mutable builder for constructing an instance of [Tool]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Tool]. */
                class Builder internal constructor() {

                    private var displayName: JsonField<String> = JsonMissing.of()
                    private var mcpServerName: JsonField<String> = JsonMissing.of()
                    private var mcpServerUrl: JsonField<String> = JsonMissing.of()
                    private var name: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(tool: Tool) = apply {
                        displayName = tool.displayName
                        mcpServerName = tool.mcpServerName
                        mcpServerUrl = tool.mcpServerUrl
                        name = tool.name
                        additionalProperties = tool.additionalProperties.toMutableMap()
                    }

                    /** Display name for the tool. Defaults to the tool name when empty. */
                    fun displayName(displayName: String) = displayName(JsonField.of(displayName))

                    /**
                     * Sets [Builder.displayName] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.displayName] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun displayName(displayName: JsonField<String>) = apply {
                        this.displayName = displayName
                    }

                    /** Display name for the MCP server. Defaults to the URL when empty. */
                    fun mcpServerName(mcpServerName: String) =
                        mcpServerName(JsonField.of(mcpServerName))

                    /**
                     * Sets [Builder.mcpServerName] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.mcpServerName] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun mcpServerName(mcpServerName: JsonField<String>) = apply {
                        this.mcpServerName = mcpServerName
                    }

                    /** URL of the MCP server hosting this tool. */
                    fun mcpServerUrl(mcpServerUrl: String) =
                        mcpServerUrl(JsonField.of(mcpServerUrl))

                    /**
                     * Sets [Builder.mcpServerUrl] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.mcpServerUrl] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun mcpServerUrl(mcpServerUrl: JsonField<String>) = apply {
                        this.mcpServerUrl = mcpServerUrl
                    }

                    /** Tool name as exposed by the MCP server. */
                    fun name(name: String) = name(JsonField.of(name))

                    /**
                     * Sets [Builder.name] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.name] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun name(name: JsonField<String>) = apply { this.name = name }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Tool].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Tool =
                        Tool(
                            displayName,
                            mcpServerName,
                            mcpServerUrl,
                            name,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Tool = apply {
                    if (validated) {
                        return@apply
                    }

                    displayName()
                    mcpServerName()
                    mcpServerUrl()
                    name()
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
                    (if (displayName.asKnown().isPresent) 1 else 0) +
                        (if (mcpServerName.asKnown().isPresent) 1 else 0) +
                        (if (mcpServerUrl.asKnown().isPresent) 1 else 0) +
                        (if (name.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Tool &&
                        displayName == other.displayName &&
                        mcpServerName == other.mcpServerName &&
                        mcpServerUrl == other.mcpServerUrl &&
                        name == other.name &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        displayName,
                        mcpServerName,
                        mcpServerUrl,
                        name,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Tool{displayName=$displayName, mcpServerName=$mcpServerName, mcpServerUrl=$mcpServerUrl, name=$name, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Tools &&
                    interruptConfig == other.interruptConfig &&
                    tools == other.tools &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(interruptConfig, tools, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Tools{interruptConfig=$interruptConfig, tools=$tools, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Subagent &&
                description == other.description &&
                instructions == other.instructions &&
                model == other.model &&
                name == other.name &&
                systemPrompt == other.systemPrompt &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                description,
                instructions,
                model,
                name,
                systemPrompt,
                tools,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Subagent{description=$description, instructions=$instructions, model=$model, name=$name, systemPrompt=$systemPrompt, tools=$tools, additionalProperties=$additionalProperties}"
    }

    /** Tool config parsed from `tools.json`. */
    class Tools
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val interruptConfig: JsonValue,
        private val tools: JsonField<List<Tool>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("interrupt_config")
            @ExcludeMissing
            interruptConfig: JsonValue = JsonMissing.of(),
            @JsonProperty("tools") @ExcludeMissing tools: JsonField<List<Tool>> = JsonMissing.of(),
        ) : this(interruptConfig, tools, mutableMapOf())

        /**
         * Per-tool interrupt rules keyed by tool name. Each value is `true` (require approval
         * before the tool runs) / `false` (run automatically), or an object with
         * `allowed_decisions` (subset of approve/edit/reject/respond), `description`, and
         * `args_schema`. `{}` = no interrupts.
         *
         * This arbitrary value can be deserialized into a custom type using the `convert` method:
         * ```java
         * MyClass myObject = tools.interruptConfig().convert(MyClass.class);
         * ```
         */
        @JsonProperty("interrupt_config")
        @ExcludeMissing
        fun _interruptConfig(): JsonValue = interruptConfig

        /**
         * MCP tools available to the agent. Serialised to `tools.json`.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tools(): Optional<List<Tool>> = tools.getOptional("tools")

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<Tool>> = tools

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

            /** Returns a mutable builder for constructing an instance of [Tools]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Tools]. */
        class Builder internal constructor() {

            private var interruptConfig: JsonValue = JsonMissing.of()
            private var tools: JsonField<MutableList<Tool>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(tools: Tools) = apply {
                interruptConfig = tools.interruptConfig
                this.tools = tools.tools.map { it.toMutableList() }
                additionalProperties = tools.additionalProperties.toMutableMap()
            }

            /**
             * Per-tool interrupt rules keyed by tool name. Each value is `true` (require approval
             * before the tool runs) / `false` (run automatically), or an object with
             * `allowed_decisions` (subset of approve/edit/reject/respond), `description`, and
             * `args_schema`. `{}` = no interrupts.
             */
            fun interruptConfig(interruptConfig: JsonValue) = apply {
                this.interruptConfig = interruptConfig
            }

            /** MCP tools available to the agent. Serialised to `tools.json`. */
            fun tools(tools: List<Tool>) = tools(JsonField.of(tools))

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<Tool>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tools(tools: JsonField<List<Tool>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [Tool] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: Tool) = apply {
                tools =
                    (tools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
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
             * Returns an immutable instance of [Tools].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Tools =
                Tools(
                    interruptConfig,
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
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
        fun validate(): Tools = apply {
            if (validated) {
                return@apply
            }

            tools().ifPresent { it.forEach { it.validate() } }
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
            (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        class Tool
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val displayName: JsonField<String>,
            private val mcpServerName: JsonField<String>,
            private val mcpServerUrl: JsonField<String>,
            private val name: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("display_name")
                @ExcludeMissing
                displayName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("mcp_server_name")
                @ExcludeMissing
                mcpServerName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("mcp_server_url")
                @ExcludeMissing
                mcpServerUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            ) : this(displayName, mcpServerName, mcpServerUrl, name, mutableMapOf())

            /**
             * Display name for the tool. Defaults to the tool name when empty.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun displayName(): Optional<String> = displayName.getOptional("display_name")

            /**
             * Display name for the MCP server. Defaults to the URL when empty.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun mcpServerName(): Optional<String> = mcpServerName.getOptional("mcp_server_name")

            /**
             * URL of the MCP server hosting this tool.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun mcpServerUrl(): Optional<String> = mcpServerUrl.getOptional("mcp_server_url")

            /**
             * Tool name as exposed by the MCP server.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun name(): Optional<String> = name.getOptional("name")

            /**
             * Returns the raw JSON value of [displayName].
             *
             * Unlike [displayName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("display_name")
            @ExcludeMissing
            fun _displayName(): JsonField<String> = displayName

            /**
             * Returns the raw JSON value of [mcpServerName].
             *
             * Unlike [mcpServerName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("mcp_server_name")
            @ExcludeMissing
            fun _mcpServerName(): JsonField<String> = mcpServerName

            /**
             * Returns the raw JSON value of [mcpServerUrl].
             *
             * Unlike [mcpServerUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("mcp_server_url")
            @ExcludeMissing
            fun _mcpServerUrl(): JsonField<String> = mcpServerUrl

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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

                /** Returns a mutable builder for constructing an instance of [Tool]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Tool]. */
            class Builder internal constructor() {

                private var displayName: JsonField<String> = JsonMissing.of()
                private var mcpServerName: JsonField<String> = JsonMissing.of()
                private var mcpServerUrl: JsonField<String> = JsonMissing.of()
                private var name: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(tool: Tool) = apply {
                    displayName = tool.displayName
                    mcpServerName = tool.mcpServerName
                    mcpServerUrl = tool.mcpServerUrl
                    name = tool.name
                    additionalProperties = tool.additionalProperties.toMutableMap()
                }

                /** Display name for the tool. Defaults to the tool name when empty. */
                fun displayName(displayName: String) = displayName(JsonField.of(displayName))

                /**
                 * Sets [Builder.displayName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.displayName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun displayName(displayName: JsonField<String>) = apply {
                    this.displayName = displayName
                }

                /** Display name for the MCP server. Defaults to the URL when empty. */
                fun mcpServerName(mcpServerName: String) =
                    mcpServerName(JsonField.of(mcpServerName))

                /**
                 * Sets [Builder.mcpServerName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.mcpServerName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun mcpServerName(mcpServerName: JsonField<String>) = apply {
                    this.mcpServerName = mcpServerName
                }

                /** URL of the MCP server hosting this tool. */
                fun mcpServerUrl(mcpServerUrl: String) = mcpServerUrl(JsonField.of(mcpServerUrl))

                /**
                 * Sets [Builder.mcpServerUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.mcpServerUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun mcpServerUrl(mcpServerUrl: JsonField<String>) = apply {
                    this.mcpServerUrl = mcpServerUrl
                }

                /** Tool name as exposed by the MCP server. */
                fun name(name: String) = name(JsonField.of(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Tool].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Tool =
                    Tool(
                        displayName,
                        mcpServerName,
                        mcpServerUrl,
                        name,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Tool = apply {
                if (validated) {
                    return@apply
                }

                displayName()
                mcpServerName()
                mcpServerUrl()
                name()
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
                (if (displayName.asKnown().isPresent) 1 else 0) +
                    (if (mcpServerName.asKnown().isPresent) 1 else 0) +
                    (if (mcpServerUrl.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Tool &&
                    displayName == other.displayName &&
                    mcpServerName == other.mcpServerName &&
                    mcpServerUrl == other.mcpServerUrl &&
                    name == other.name &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(displayName, mcpServerName, mcpServerUrl, name, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Tool{displayName=$displayName, mcpServerName=$mcpServerName, mcpServerUrl=$mcpServerUrl, name=$name, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Tools &&
                interruptConfig == other.interruptConfig &&
                tools == other.tools &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(interruptConfig, tools, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Tools{interruptConfig=$interruptConfig, tools=$tools, additionalProperties=$additionalProperties}"
    }

    /** The tracing project the agent's runs are traced to. */
    class Tracing
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val mode: JsonField<Mode>,
        private val projectId: JsonField<String>,
        private val projectName: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_name")
            @ExcludeMissing
            projectName: JsonField<String> = JsonMissing.of(),
        ) : this(mode, projectId, projectName, mutableMapOf())

        /**
         * `dedicated` when the agent traces to its own project; `fleet` when it traces to the
         * workspace's shared `fleet` project.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun mode(): Optional<Mode> = mode.getOptional("mode")

        /**
         * The tracing project's ID. Set only in `dedicated` mode.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun projectId(): Optional<String> = projectId.getOptional("project_id")

        /**
         * The tracing project's name.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun projectName(): Optional<String> = projectName.getOptional("project_name")

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [projectName].
         *
         * Unlike [projectName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_name")
        @ExcludeMissing
        fun _projectName(): JsonField<String> = projectName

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

            /** Returns a mutable builder for constructing an instance of [Tracing]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Tracing]. */
        class Builder internal constructor() {

            private var mode: JsonField<Mode> = JsonMissing.of()
            private var projectId: JsonField<String> = JsonMissing.of()
            private var projectName: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(tracing: Tracing) = apply {
                mode = tracing.mode
                projectId = tracing.projectId
                projectName = tracing.projectName
                additionalProperties = tracing.additionalProperties.toMutableMap()
            }

            /**
             * `dedicated` when the agent traces to its own project; `fleet` when it traces to the
             * workspace's shared `fleet` project.
             */
            fun mode(mode: Mode) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [Mode] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun mode(mode: JsonField<Mode>) = apply { this.mode = mode }

            /** The tracing project's ID. Set only in `dedicated` mode. */
            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            /** The tracing project's name. */
            fun projectName(projectName: String) = projectName(JsonField.of(projectName))

            /**
             * Sets [Builder.projectName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectName(projectName: JsonField<String>) = apply {
                this.projectName = projectName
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
             * Returns an immutable instance of [Tracing].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Tracing =
                Tracing(mode, projectId, projectName, additionalProperties.toMutableMap())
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
        fun validate(): Tracing = apply {
            if (validated) {
                return@apply
            }

            mode().ifPresent { it.validate() }
            projectId()
            projectName()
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
            (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (if (projectName.asKnown().isPresent) 1 else 0)

        /**
         * `dedicated` when the agent traces to its own project; `fleet` when it traces to the
         * workspace's shared `fleet` project.
         */
        class Mode @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val DEDICATED = of("dedicated")

                @JvmField val FLEET = of("fleet")

                @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
            }

            /** An enum containing [Mode]'s known values. */
            enum class Known {
                DEDICATED,
                FLEET,
            }

            /**
             * An enum containing [Mode]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Mode] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                DEDICATED,
                FLEET,
                /** An enum member indicating that [Mode] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    DEDICATED -> Value.DEDICATED
                    FLEET -> Value.FLEET
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws LangChainInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    DEDICATED -> Known.DEDICATED
                    FLEET -> Known.FLEET
                    else -> throw LangChainInvalidDataException("Unknown Mode: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Mode = apply {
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

                return other is Mode && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Tracing &&
                mode == other.mode &&
                projectId == other.projectId &&
                projectName == other.projectName &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(mode, projectId, projectName, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Tracing{mode=$mode, projectId=$projectId, projectName=$projectName, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AgentRetrieveResponse &&
            id == other.id &&
            accessLevel == other.accessLevel &&
            archivedAt == other.archivedAt &&
            backend == other.backend &&
            canManage == other.canManage &&
            createdAt == other.createdAt &&
            description == other.description &&
            display == other.display &&
            extras == other.extras &&
            files == other.files &&
            instructions == other.instructions &&
            isOwner == other.isOwner &&
            locked == other.locked &&
            lockedAt == other.lockedAt &&
            lockedBy == other.lockedBy &&
            lockedByApiKeyId == other.lockedByApiKeyId &&
            model == other.model &&
            name == other.name &&
            options == other.options &&
            owner == other.owner &&
            ownerId == other.ownerId &&
            permissions == other.permissions &&
            registry == other.registry &&
            revision == other.revision &&
            subagents == other.subagents &&
            systemPrompt == other.systemPrompt &&
            tools == other.tools &&
            tracing == other.tracing &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            accessLevel,
            archivedAt,
            backend,
            canManage,
            createdAt,
            description,
            display,
            extras,
            files,
            instructions,
            isOwner,
            locked,
            lockedAt,
            lockedBy,
            lockedByApiKeyId,
            model,
            name,
            options,
            owner,
            ownerId,
            permissions,
            registry,
            revision,
            subagents,
            systemPrompt,
            tools,
            tracing,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AgentRetrieveResponse{id=$id, accessLevel=$accessLevel, archivedAt=$archivedAt, backend=$backend, canManage=$canManage, createdAt=$createdAt, description=$description, display=$display, extras=$extras, files=$files, instructions=$instructions, isOwner=$isOwner, locked=$locked, lockedAt=$lockedAt, lockedBy=$lockedBy, lockedByApiKeyId=$lockedByApiKeyId, model=$model, name=$name, options=$options, owner=$owner, ownerId=$ownerId, permissions=$permissions, registry=$registry, revision=$revision, subagents=$subagents, systemPrompt=$systemPrompt, tools=$tools, tracing=$tracing, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
