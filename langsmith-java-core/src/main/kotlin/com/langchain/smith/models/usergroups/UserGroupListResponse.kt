// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.checkRequired
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

class UserGroupListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<String>,
    private val description: JsonField<String>,
    private val idpSyncEnabled: JsonField<Boolean>,
    private val name: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val updatedAt: JsonField<String>,
    private val idpGroupName: JsonField<String>,
    private val parentUserGroupId: JsonField<String>,
    private val roleId: JsonField<String>,
    private val roleName: JsonField<String>,
    private val workspaceId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("idp_sync_enabled")
        @ExcludeMissing
        idpSyncEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("idp_group_name")
        @ExcludeMissing
        idpGroupName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("parent_user_group_id")
        @ExcludeMissing
        parentUserGroupId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("role_id") @ExcludeMissing roleId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("role_name") @ExcludeMissing roleName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("workspace_id")
        @ExcludeMissing
        workspaceId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        description,
        idpSyncEnabled,
        name,
        organizationId,
        updatedAt,
        idpGroupName,
        parentUserGroupId,
        roleId,
        roleName,
        workspaceId,
        mutableMapOf(),
    )

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): String = createdAt.getRequired("created_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun description(): String = description.getRequired("description")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun idpSyncEnabled(): Boolean = idpSyncEnabled.getRequired("idp_sync_enabled")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun organizationId(): String = organizationId.getRequired("organization_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): String = updatedAt.getRequired("updated_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun idpGroupName(): Optional<String> = idpGroupName.getOptional("idp_group_name")

    /**
     * ParentUserGroupID is the organization-wide user group a workspace user group belongs to. It
     * is omitted for organization-wide user groups.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun parentUserGroupId(): Optional<String> =
        parentUserGroupId.getOptional("parent_user_group_id")

    /**
     * RoleID is the role an organization scoped user group is granted in the workspace given by the
     * workspace_id filter. It is omitted otherwise.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun roleId(): Optional<String> = roleId.getOptional("role_id")

    /**
     * RoleName is the display name of RoleID.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun roleName(): Optional<String> = roleName.getOptional("role_name")

    /**
     * WorkspaceID is the workspace the user group belongs to. It is omitted for organization-wide
     * user groups.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workspaceId(): Optional<String> = workspaceId.getOptional("workspace_id")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<String> = createdAt

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [idpSyncEnabled].
     *
     * Unlike [idpSyncEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("idp_sync_enabled")
    @ExcludeMissing
    fun _idpSyncEnabled(): JsonField<Boolean> = idpSyncEnabled

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<String> = updatedAt

    /**
     * Returns the raw JSON value of [idpGroupName].
     *
     * Unlike [idpGroupName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("idp_group_name")
    @ExcludeMissing
    fun _idpGroupName(): JsonField<String> = idpGroupName

    /**
     * Returns the raw JSON value of [parentUserGroupId].
     *
     * Unlike [parentUserGroupId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("parent_user_group_id")
    @ExcludeMissing
    fun _parentUserGroupId(): JsonField<String> = parentUserGroupId

    /**
     * Returns the raw JSON value of [roleId].
     *
     * Unlike [roleId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("role_id") @ExcludeMissing fun _roleId(): JsonField<String> = roleId

    /**
     * Returns the raw JSON value of [roleName].
     *
     * Unlike [roleName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("role_name") @ExcludeMissing fun _roleName(): JsonField<String> = roleName

    /**
     * Returns the raw JSON value of [workspaceId].
     *
     * Unlike [workspaceId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("workspace_id")
    @ExcludeMissing
    fun _workspaceId(): JsonField<String> = workspaceId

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
         * Returns a mutable builder for constructing an instance of [UserGroupListResponse].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .description()
         * .idpSyncEnabled()
         * .name()
         * .organizationId()
         * .updatedAt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UserGroupListResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var createdAt: JsonField<String>? = null
        private var description: JsonField<String>? = null
        private var idpSyncEnabled: JsonField<Boolean>? = null
        private var name: JsonField<String>? = null
        private var organizationId: JsonField<String>? = null
        private var updatedAt: JsonField<String>? = null
        private var idpGroupName: JsonField<String> = JsonMissing.of()
        private var parentUserGroupId: JsonField<String> = JsonMissing.of()
        private var roleId: JsonField<String> = JsonMissing.of()
        private var roleName: JsonField<String> = JsonMissing.of()
        private var workspaceId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(userGroupListResponse: UserGroupListResponse) = apply {
            id = userGroupListResponse.id
            createdAt = userGroupListResponse.createdAt
            description = userGroupListResponse.description
            idpSyncEnabled = userGroupListResponse.idpSyncEnabled
            name = userGroupListResponse.name
            organizationId = userGroupListResponse.organizationId
            updatedAt = userGroupListResponse.updatedAt
            idpGroupName = userGroupListResponse.idpGroupName
            parentUserGroupId = userGroupListResponse.parentUserGroupId
            roleId = userGroupListResponse.roleId
            roleName = userGroupListResponse.roleName
            workspaceId = userGroupListResponse.workspaceId
            additionalProperties = userGroupListResponse.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun createdAt(createdAt: String) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdAt(createdAt: JsonField<String>) = apply { this.createdAt = createdAt }

        fun description(description: String) = description(JsonField.of(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        fun idpSyncEnabled(idpSyncEnabled: Boolean) = idpSyncEnabled(JsonField.of(idpSyncEnabled))

        /**
         * Sets [Builder.idpSyncEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.idpSyncEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun idpSyncEnabled(idpSyncEnabled: JsonField<Boolean>) = apply {
            this.idpSyncEnabled = idpSyncEnabled
        }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun organizationId(organizationId: String) = organizationId(JsonField.of(organizationId))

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

        fun updatedAt(updatedAt: String) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun updatedAt(updatedAt: JsonField<String>) = apply { this.updatedAt = updatedAt }

        fun idpGroupName(idpGroupName: String) = idpGroupName(JsonField.of(idpGroupName))

        /**
         * Sets [Builder.idpGroupName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.idpGroupName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun idpGroupName(idpGroupName: JsonField<String>) = apply {
            this.idpGroupName = idpGroupName
        }

        /**
         * ParentUserGroupID is the organization-wide user group a workspace user group belongs to.
         * It is omitted for organization-wide user groups.
         */
        fun parentUserGroupId(parentUserGroupId: String) =
            parentUserGroupId(JsonField.of(parentUserGroupId))

        /**
         * Sets [Builder.parentUserGroupId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parentUserGroupId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun parentUserGroupId(parentUserGroupId: JsonField<String>) = apply {
            this.parentUserGroupId = parentUserGroupId
        }

        /**
         * RoleID is the role an organization scoped user group is granted in the workspace given by
         * the workspace_id filter. It is omitted otherwise.
         */
        fun roleId(roleId: String) = roleId(JsonField.of(roleId))

        /**
         * Sets [Builder.roleId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.roleId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun roleId(roleId: JsonField<String>) = apply { this.roleId = roleId }

        /** RoleName is the display name of RoleID. */
        fun roleName(roleName: String) = roleName(JsonField.of(roleName))

        /**
         * Sets [Builder.roleName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.roleName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun roleName(roleName: JsonField<String>) = apply { this.roleName = roleName }

        /**
         * WorkspaceID is the workspace the user group belongs to. It is omitted for
         * organization-wide user groups.
         */
        fun workspaceId(workspaceId: String) = workspaceId(JsonField.of(workspaceId))

        /**
         * Sets [Builder.workspaceId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workspaceId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun workspaceId(workspaceId: JsonField<String>) = apply { this.workspaceId = workspaceId }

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
         * Returns an immutable instance of [UserGroupListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .createdAt()
         * .description()
         * .idpSyncEnabled()
         * .name()
         * .organizationId()
         * .updatedAt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UserGroupListResponse =
            UserGroupListResponse(
                checkRequired("id", id),
                checkRequired("createdAt", createdAt),
                checkRequired("description", description),
                checkRequired("idpSyncEnabled", idpSyncEnabled),
                checkRequired("name", name),
                checkRequired("organizationId", organizationId),
                checkRequired("updatedAt", updatedAt),
                idpGroupName,
                parentUserGroupId,
                roleId,
                roleName,
                workspaceId,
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
    fun validate(): UserGroupListResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        description()
        idpSyncEnabled()
        name()
        organizationId()
        updatedAt()
        idpGroupName()
        parentUserGroupId()
        roleId()
        roleName()
        workspaceId()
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
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (idpSyncEnabled.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (if (idpGroupName.asKnown().isPresent) 1 else 0) +
            (if (parentUserGroupId.asKnown().isPresent) 1 else 0) +
            (if (roleId.asKnown().isPresent) 1 else 0) +
            (if (roleName.asKnown().isPresent) 1 else 0) +
            (if (workspaceId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserGroupListResponse &&
            id == other.id &&
            createdAt == other.createdAt &&
            description == other.description &&
            idpSyncEnabled == other.idpSyncEnabled &&
            name == other.name &&
            organizationId == other.organizationId &&
            updatedAt == other.updatedAt &&
            idpGroupName == other.idpGroupName &&
            parentUserGroupId == other.parentUserGroupId &&
            roleId == other.roleId &&
            roleName == other.roleName &&
            workspaceId == other.workspaceId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            description,
            idpSyncEnabled,
            name,
            organizationId,
            updatedAt,
            idpGroupName,
            parentUserGroupId,
            roleId,
            roleName,
            workspaceId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UserGroupListResponse{id=$id, createdAt=$createdAt, description=$description, idpSyncEnabled=$idpSyncEnabled, name=$name, organizationId=$organizationId, updatedAt=$updatedAt, idpGroupName=$idpGroupName, parentUserGroupId=$parentUserGroupId, roleId=$roleId, roleName=$roleName, workspaceId=$workspaceId, additionalProperties=$additionalProperties}"
}
