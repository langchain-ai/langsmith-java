// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.fleet.orgs.tenants

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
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

class TenantListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val createdAt: JsonField<String>,
    private val dataPlaneName: JsonField<String>,
    private val dataPlaneRegion: JsonField<String>,
    private val dataPlaneUrl: JsonField<String>,
    private val isPersonal: JsonField<Boolean>,
    private val name: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val permissions: JsonField<List<String>>,
    private val tenantHandle: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("data_plane_name")
        @ExcludeMissing
        dataPlaneName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("data_plane_region")
        @ExcludeMissing
        dataPlaneRegion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("data_plane_url")
        @ExcludeMissing
        dataPlaneUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_personal")
        @ExcludeMissing
        isPersonal: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("permissions")
        @ExcludeMissing
        permissions: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("tenant_handle")
        @ExcludeMissing
        tenantHandle: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        createdAt,
        dataPlaneName,
        dataPlaneRegion,
        dataPlaneUrl,
        isPersonal,
        name,
        organizationId,
        permissions,
        tenantHandle,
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
    fun createdAt(): Optional<String> = createdAt.getOptional("created_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dataPlaneName(): Optional<String> = dataPlaneName.getOptional("data_plane_name")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dataPlaneRegion(): Optional<String> = dataPlaneRegion.getOptional("data_plane_region")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dataPlaneUrl(): Optional<String> = dataPlaneUrl.getOptional("data_plane_url")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isPersonal(): Optional<Boolean> = isPersonal.getOptional("is_personal")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun organizationId(): Optional<String> = organizationId.getOptional("organization_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun permissions(): Optional<List<String>> = permissions.getOptional("permissions")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tenantHandle(): Optional<String> = tenantHandle.getOptional("tenant_handle")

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
     * Returns the raw JSON value of [dataPlaneName].
     *
     * Unlike [dataPlaneName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data_plane_name")
    @ExcludeMissing
    fun _dataPlaneName(): JsonField<String> = dataPlaneName

    /**
     * Returns the raw JSON value of [dataPlaneRegion].
     *
     * Unlike [dataPlaneRegion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data_plane_region")
    @ExcludeMissing
    fun _dataPlaneRegion(): JsonField<String> = dataPlaneRegion

    /**
     * Returns the raw JSON value of [dataPlaneUrl].
     *
     * Unlike [dataPlaneUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data_plane_url")
    @ExcludeMissing
    fun _dataPlaneUrl(): JsonField<String> = dataPlaneUrl

    /**
     * Returns the raw JSON value of [isPersonal].
     *
     * Unlike [isPersonal], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_personal") @ExcludeMissing fun _isPersonal(): JsonField<Boolean> = isPersonal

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
     * Returns the raw JSON value of [permissions].
     *
     * Unlike [permissions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("permissions")
    @ExcludeMissing
    fun _permissions(): JsonField<List<String>> = permissions

    /**
     * Returns the raw JSON value of [tenantHandle].
     *
     * Unlike [tenantHandle], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tenant_handle")
    @ExcludeMissing
    fun _tenantHandle(): JsonField<String> = tenantHandle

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

        /** Returns a mutable builder for constructing an instance of [TenantListResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TenantListResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<String> = JsonMissing.of()
        private var dataPlaneName: JsonField<String> = JsonMissing.of()
        private var dataPlaneRegion: JsonField<String> = JsonMissing.of()
        private var dataPlaneUrl: JsonField<String> = JsonMissing.of()
        private var isPersonal: JsonField<Boolean> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var organizationId: JsonField<String> = JsonMissing.of()
        private var permissions: JsonField<MutableList<String>>? = null
        private var tenantHandle: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(tenantListResponse: TenantListResponse) = apply {
            id = tenantListResponse.id
            createdAt = tenantListResponse.createdAt
            dataPlaneName = tenantListResponse.dataPlaneName
            dataPlaneRegion = tenantListResponse.dataPlaneRegion
            dataPlaneUrl = tenantListResponse.dataPlaneUrl
            isPersonal = tenantListResponse.isPersonal
            name = tenantListResponse.name
            organizationId = tenantListResponse.organizationId
            permissions = tenantListResponse.permissions.map { it.toMutableList() }
            tenantHandle = tenantListResponse.tenantHandle
            additionalProperties = tenantListResponse.additionalProperties.toMutableMap()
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

        fun dataPlaneName(dataPlaneName: String?) =
            dataPlaneName(JsonField.ofNullable(dataPlaneName))

        /** Alias for calling [Builder.dataPlaneName] with `dataPlaneName.orElse(null)`. */
        fun dataPlaneName(dataPlaneName: Optional<String>) =
            dataPlaneName(dataPlaneName.getOrNull())

        /**
         * Sets [Builder.dataPlaneName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dataPlaneName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dataPlaneName(dataPlaneName: JsonField<String>) = apply {
            this.dataPlaneName = dataPlaneName
        }

        fun dataPlaneRegion(dataPlaneRegion: String?) =
            dataPlaneRegion(JsonField.ofNullable(dataPlaneRegion))

        /** Alias for calling [Builder.dataPlaneRegion] with `dataPlaneRegion.orElse(null)`. */
        fun dataPlaneRegion(dataPlaneRegion: Optional<String>) =
            dataPlaneRegion(dataPlaneRegion.getOrNull())

        /**
         * Sets [Builder.dataPlaneRegion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dataPlaneRegion] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dataPlaneRegion(dataPlaneRegion: JsonField<String>) = apply {
            this.dataPlaneRegion = dataPlaneRegion
        }

        fun dataPlaneUrl(dataPlaneUrl: String) = dataPlaneUrl(JsonField.of(dataPlaneUrl))

        /**
         * Sets [Builder.dataPlaneUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dataPlaneUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dataPlaneUrl(dataPlaneUrl: JsonField<String>) = apply {
            this.dataPlaneUrl = dataPlaneUrl
        }

        fun isPersonal(isPersonal: Boolean) = isPersonal(JsonField.of(isPersonal))

        /**
         * Sets [Builder.isPersonal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPersonal] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isPersonal(isPersonal: JsonField<Boolean>) = apply { this.isPersonal = isPersonal }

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

        fun permissions(permissions: List<String>) = permissions(JsonField.of(permissions))

        /**
         * Sets [Builder.permissions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.permissions] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun permissions(permissions: JsonField<List<String>>) = apply {
            this.permissions = permissions.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [permissions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPermission(permission: String) = apply {
            permissions =
                (permissions ?: JsonField.of(mutableListOf())).also {
                    checkKnown("permissions", it).add(permission)
                }
        }

        fun tenantHandle(tenantHandle: String) = tenantHandle(JsonField.of(tenantHandle))

        /**
         * Sets [Builder.tenantHandle] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tenantHandle] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tenantHandle(tenantHandle: JsonField<String>) = apply {
            this.tenantHandle = tenantHandle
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
         * Returns an immutable instance of [TenantListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TenantListResponse =
            TenantListResponse(
                id,
                createdAt,
                dataPlaneName,
                dataPlaneRegion,
                dataPlaneUrl,
                isPersonal,
                name,
                organizationId,
                (permissions ?: JsonMissing.of()).map { it.toImmutable() },
                tenantHandle,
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
    fun validate(): TenantListResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        createdAt()
        dataPlaneName()
        dataPlaneRegion()
        dataPlaneUrl()
        isPersonal()
        name()
        organizationId()
        permissions()
        tenantHandle()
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
            (if (dataPlaneName.asKnown().isPresent) 1 else 0) +
            (if (dataPlaneRegion.asKnown().isPresent) 1 else 0) +
            (if (dataPlaneUrl.asKnown().isPresent) 1 else 0) +
            (if (isPersonal.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            (permissions.asKnown().getOrNull()?.size ?: 0) +
            (if (tenantHandle.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TenantListResponse &&
            id == other.id &&
            createdAt == other.createdAt &&
            dataPlaneName == other.dataPlaneName &&
            dataPlaneRegion == other.dataPlaneRegion &&
            dataPlaneUrl == other.dataPlaneUrl &&
            isPersonal == other.isPersonal &&
            name == other.name &&
            organizationId == other.organizationId &&
            permissions == other.permissions &&
            tenantHandle == other.tenantHandle &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            createdAt,
            dataPlaneName,
            dataPlaneRegion,
            dataPlaneUrl,
            isPersonal,
            name,
            organizationId,
            permissions,
            tenantHandle,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TenantListResponse{id=$id, createdAt=$createdAt, dataPlaneName=$dataPlaneName, dataPlaneRegion=$dataPlaneRegion, dataPlaneUrl=$dataPlaneUrl, isPersonal=$isPersonal, name=$name, organizationId=$organizationId, permissions=$permissions, tenantHandle=$tenantHandle, additionalProperties=$additionalProperties}"
}
