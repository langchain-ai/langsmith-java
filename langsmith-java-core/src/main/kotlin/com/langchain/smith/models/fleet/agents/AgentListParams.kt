// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.agents

import com.fasterxml.jackson.annotation.JsonCreator
import com.langchain.smith.core.Enum
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.Params
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Returns the agents the authenticated user has access to. The default `audience=user` view returns
 * the agents the caller owns plus any agents that have been directly shared with the caller via
 * `permissions.shared_users`. With per-resource grants enabled, this view also includes available
 * agents shared from other workspaces in the same organization; these appear with
 * `access_level=read`. The alternate `audience=tenant` view returns only the workspace-shared
 * agents (those whose `permissions.visibility` is `tenant`). The `audience=workspace_admin` view
 * returns every agent in the workspace, including private agents the caller can't otherwise see. It
 * requires `fleet-agents:read` and `workspaces:resources:read-metadata`. This access is audited.
 * System-created defaults are always excluded.
 *
 * Each item carries two caller-relative fields that describe the authenticated user's relationship
 * to that agent:
 * * `is_owner` — `true` if the caller is the agent's owner.
 * * `access_level` — one of `read`, `run`, or `write`. Owners get `write`. Direct shares get the
 *   level matching the `shared_users` list they appear in. Tenant-shared rows get the agent's
 *   `tenant_access_level`. The maximum applicable level always wins. Empty in the
 *   `audience=workspace_admin` view when the caller has no access to the agent.
 *
 * Results are cursor-paginated. Pass the `cursor` value from the previous response to fetch the
 * next page; `next_cursor` is omitted when no further pages exist.
 *
 * Known limit: a list returns at most 500 agents across all pages and scans at most 5,000 agents in
 * the workspace to find them. Agents past those limits are not returned, even when the caller has
 * access to them. Narrow the list with `name` or `id`. Cross-workspace discovery is best effort and
 * checks at most 5,000 shared agents for list details.
 */
class AgentListParams
private constructor(
    private val id: List<String>?,
    private val audience: Audience?,
    private val cursor: String?,
    private val include: Include?,
    private val isArchived: Boolean?,
    private val name: String?,
    private val pageSize: Long?,
    private val sortBy: SortBy?,
    private val sortOrder: SortOrder?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Return only these agents (up to 100). Repeat the parameter for each id. Unless `surface` or
     * `is_archived` is also set, agents on every surface and in either archive state are returned.
     */
    fun id(): Optional<List<String>> = Optional.ofNullable(id)

    /**
     * Scope of agents to return. `user` (default) returns owned + directly-shared. `tenant` returns
     * workspace-shared only. `workspace_admin` returns every agent in the workspace and requires
     * `workspaces:resources:read-metadata` in addition to `fleet-agents:read`.
     */
    fun audience(): Optional<Audience> = Optional.ofNullable(audience)

    /** Opaque pagination cursor returned by the previous list call. */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /**
     * Comma-separated relations to hydrate. `owner` resolves each item's `owner_id` into an `owner`
     * object. Omitted by default to avoid overfetching. `files` is not available on the list
     * endpoint.
     */
    fun include(): Optional<Include> = Optional.ofNullable(include)

    /** Return only archived agents when `true`. Archived agents are excluded by default. */
    fun isArchived(): Optional<Boolean> = Optional.ofNullable(isArchived)

    /** Case-insensitive substring filter on the agent name. */
    fun name(): Optional<String> = Optional.ofNullable(name)

    /** Items per page (1-100). Default 20. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Field to sort by. */
    fun sortBy(): Optional<SortBy> = Optional.ofNullable(sortBy)

    /** Sort direction. */
    fun sortOrder(): Optional<SortOrder> = Optional.ofNullable(sortOrder)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): AgentListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [AgentListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AgentListParams]. */
    class Builder internal constructor() {

        private var id: MutableList<String>? = null
        private var audience: Audience? = null
        private var cursor: String? = null
        private var include: Include? = null
        private var isArchived: Boolean? = null
        private var name: String? = null
        private var pageSize: Long? = null
        private var sortBy: SortBy? = null
        private var sortOrder: SortOrder? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(agentListParams: AgentListParams) = apply {
            id = agentListParams.id?.toMutableList()
            audience = agentListParams.audience
            cursor = agentListParams.cursor
            include = agentListParams.include
            isArchived = agentListParams.isArchived
            name = agentListParams.name
            pageSize = agentListParams.pageSize
            sortBy = agentListParams.sortBy
            sortOrder = agentListParams.sortOrder
            additionalHeaders = agentListParams.additionalHeaders.toBuilder()
            additionalQueryParams = agentListParams.additionalQueryParams.toBuilder()
        }

        /**
         * Return only these agents (up to 100). Repeat the parameter for each id. Unless `surface`
         * or `is_archived` is also set, agents on every surface and in either archive state are
         * returned.
         */
        fun id(id: List<String>?) = apply { this.id = id?.toMutableList() }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<List<String>>) = id(id.getOrNull())

        /**
         * Adds a single [String] to [Builder.id].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addId(id: String) = apply { this.id = (this.id ?: mutableListOf()).apply { add(id) } }

        /**
         * Scope of agents to return. `user` (default) returns owned + directly-shared. `tenant`
         * returns workspace-shared only. `workspace_admin` returns every agent in the workspace and
         * requires `workspaces:resources:read-metadata` in addition to `fleet-agents:read`.
         */
        fun audience(audience: Audience?) = apply { this.audience = audience }

        /** Alias for calling [Builder.audience] with `audience.orElse(null)`. */
        fun audience(audience: Optional<Audience>) = audience(audience.getOrNull())

        /** Opaque pagination cursor returned by the previous list call. */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /**
         * Comma-separated relations to hydrate. `owner` resolves each item's `owner_id` into an
         * `owner` object. Omitted by default to avoid overfetching. `files` is not available on the
         * list endpoint.
         */
        fun include(include: Include?) = apply { this.include = include }

        /** Alias for calling [Builder.include] with `include.orElse(null)`. */
        fun include(include: Optional<Include>) = include(include.getOrNull())

        /** Return only archived agents when `true`. Archived agents are excluded by default. */
        fun isArchived(isArchived: Boolean?) = apply { this.isArchived = isArchived }

        /**
         * Alias for [Builder.isArchived].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isArchived(isArchived: Boolean) = isArchived(isArchived as Boolean?)

        /** Alias for calling [Builder.isArchived] with `isArchived.orElse(null)`. */
        fun isArchived(isArchived: Optional<Boolean>) = isArchived(isArchived.getOrNull())

        /** Case-insensitive substring filter on the agent name. */
        fun name(name: String?) = apply { this.name = name }

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /** Items per page (1-100). Default 20. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** Field to sort by. */
        fun sortBy(sortBy: SortBy?) = apply { this.sortBy = sortBy }

        /** Alias for calling [Builder.sortBy] with `sortBy.orElse(null)`. */
        fun sortBy(sortBy: Optional<SortBy>) = sortBy(sortBy.getOrNull())

        /** Sort direction. */
        fun sortOrder(sortOrder: SortOrder?) = apply { this.sortOrder = sortOrder }

        /** Alias for calling [Builder.sortOrder] with `sortOrder.orElse(null)`. */
        fun sortOrder(sortOrder: Optional<SortOrder>) = sortOrder(sortOrder.getOrNull())

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [AgentListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AgentListParams =
            AgentListParams(
                id?.toImmutable(),
                audience,
                cursor,
                include,
                isArchived,
                name,
                pageSize,
                sortBy,
                sortOrder,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                id?.forEach { put("id", it) }
                audience?.let { put("audience", it.toString()) }
                cursor?.let { put("cursor", it) }
                include?.let { put("include", it.toString()) }
                isArchived?.let { put("is_archived", it.toString()) }
                name?.let { put("name", it) }
                pageSize?.let { put("page_size", it.toString()) }
                sortBy?.let { put("sort_by", it.toString()) }
                sortOrder?.let { put("sort_order", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /**
     * Scope of agents to return. `user` (default) returns owned + directly-shared. `tenant` returns
     * workspace-shared only. `workspace_admin` returns every agent in the workspace and requires
     * `workspaces:resources:read-metadata` in addition to `fleet-agents:read`.
     */
    class Audience @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val USER = of("user")

            @JvmField val TENANT = of("tenant")

            @JvmField val WORKSPACE_ADMIN = of("workspace_admin")

            @JvmStatic fun of(value: String) = Audience(JsonField.of(value))
        }

        /** An enum containing [Audience]'s known values. */
        enum class Known {
            USER,
            TENANT,
            WORKSPACE_ADMIN,
        }

        /**
         * An enum containing [Audience]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Audience] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            USER,
            TENANT,
            WORKSPACE_ADMIN,
            /** An enum member indicating that [Audience] was instantiated with an unknown value. */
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
                USER -> Value.USER
                TENANT -> Value.TENANT
                WORKSPACE_ADMIN -> Value.WORKSPACE_ADMIN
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
                USER -> Known.USER
                TENANT -> Known.TENANT
                WORKSPACE_ADMIN -> Known.WORKSPACE_ADMIN
                else -> throw LangChainInvalidDataException("Unknown Audience: $value")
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
        fun validate(): Audience = apply {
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

            return other is Audience && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Comma-separated relations to hydrate. `owner` resolves each item's `owner_id` into an `owner`
     * object. Omitted by default to avoid overfetching. `files` is not available on the list
     * endpoint.
     */
    class Include @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val OWNER = of("owner")

            @JvmStatic fun of(value: String) = Include(JsonField.of(value))
        }

        /** An enum containing [Include]'s known values. */
        enum class Known {
            OWNER
        }

        /**
         * An enum containing [Include]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Include] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            OWNER,
            /** An enum member indicating that [Include] was instantiated with an unknown value. */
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
                OWNER -> Value.OWNER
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
                OWNER -> Known.OWNER
                else -> throw LangChainInvalidDataException("Unknown Include: $value")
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
        fun validate(): Include = apply {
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

            return other is Include && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Field to sort by. */
    class SortBy @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val CREATED_AT = of("created_at")

            @JvmField val UPDATED_AT = of("updated_at")

            @JvmField val NAME = of("name")

            @JvmStatic fun of(value: String) = SortBy(JsonField.of(value))
        }

        /** An enum containing [SortBy]'s known values. */
        enum class Known {
            CREATED_AT,
            UPDATED_AT,
            NAME,
        }

        /**
         * An enum containing [SortBy]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SortBy] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CREATED_AT,
            UPDATED_AT,
            NAME,
            /** An enum member indicating that [SortBy] was instantiated with an unknown value. */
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
                CREATED_AT -> Value.CREATED_AT
                UPDATED_AT -> Value.UPDATED_AT
                NAME -> Value.NAME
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
                CREATED_AT -> Known.CREATED_AT
                UPDATED_AT -> Known.UPDATED_AT
                NAME -> Known.NAME
                else -> throw LangChainInvalidDataException("Unknown SortBy: $value")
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
        fun validate(): SortBy = apply {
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

            return other is SortBy && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Sort direction. */
    class SortOrder @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ASC = of("asc")

            @JvmField val DESC = of("desc")

            @JvmStatic fun of(value: String) = SortOrder(JsonField.of(value))
        }

        /** An enum containing [SortOrder]'s known values. */
        enum class Known {
            ASC,
            DESC,
        }

        /**
         * An enum containing [SortOrder]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SortOrder] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ASC,
            DESC,
            /**
             * An enum member indicating that [SortOrder] was instantiated with an unknown value.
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
                ASC -> Value.ASC
                DESC -> Value.DESC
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
                ASC -> Known.ASC
                DESC -> Known.DESC
                else -> throw LangChainInvalidDataException("Unknown SortOrder: $value")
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
        fun validate(): SortOrder = apply {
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

            return other is SortOrder && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AgentListParams &&
            id == other.id &&
            audience == other.audience &&
            cursor == other.cursor &&
            include == other.include &&
            isArchived == other.isArchived &&
            name == other.name &&
            pageSize == other.pageSize &&
            sortBy == other.sortBy &&
            sortOrder == other.sortOrder &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            id,
            audience,
            cursor,
            include,
            isArchived,
            name,
            pageSize,
            sortBy,
            sortOrder,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "AgentListParams{id=$id, audience=$audience, cursor=$cursor, include=$include, isArchived=$isArchived, name=$name, pageSize=$pageSize, sortBy=$sortBy, sortOrder=$sortOrder, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
