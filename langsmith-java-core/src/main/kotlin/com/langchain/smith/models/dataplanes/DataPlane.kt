// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class DataPlane
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val apiUrl: JsonField<String>,
    private val createdAt: JsonField<String>,
    private val customDomain: JsonField<CustomDomain>,
    private val firewall: JsonField<Firewall>,
    private val fleetOidc: JsonField<FleetOidc>,
    private val imageRegistry: JsonField<ImageRegistry>,
    private val ingress: JsonField<Ingress>,
    private val maintenanceWindow: JsonField<String>,
    private val name: JsonField<String>,
    private val provisioningSettings: JsonField<ProvisioningSettings>,
    private val region: JsonField<String>,
    private val sandboxHosts: JsonField<SandboxHosts>,
    private val status: JsonField<Status>,
    private val statusUpdatedAt: JsonField<String>,
    private val ttl: JsonField<Ttl>,
    private val workspaces: JsonField<List<Workspace>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("api_url") @ExcludeMissing apiUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("custom_domain")
        @ExcludeMissing
        customDomain: JsonField<CustomDomain> = JsonMissing.of(),
        @JsonProperty("firewall") @ExcludeMissing firewall: JsonField<Firewall> = JsonMissing.of(),
        @JsonProperty("fleet_oidc")
        @ExcludeMissing
        fleetOidc: JsonField<FleetOidc> = JsonMissing.of(),
        @JsonProperty("image_registry")
        @ExcludeMissing
        imageRegistry: JsonField<ImageRegistry> = JsonMissing.of(),
        @JsonProperty("ingress") @ExcludeMissing ingress: JsonField<Ingress> = JsonMissing.of(),
        @JsonProperty("maintenance_window")
        @ExcludeMissing
        maintenanceWindow: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("provisioning_settings")
        @ExcludeMissing
        provisioningSettings: JsonField<ProvisioningSettings> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sandbox_hosts")
        @ExcludeMissing
        sandboxHosts: JsonField<SandboxHosts> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("status_updated_at")
        @ExcludeMissing
        statusUpdatedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("ttl") @ExcludeMissing ttl: JsonField<Ttl> = JsonMissing.of(),
        @JsonProperty("workspaces")
        @ExcludeMissing
        workspaces: JsonField<List<Workspace>> = JsonMissing.of(),
    ) : this(
        id,
        apiUrl,
        createdAt,
        customDomain,
        firewall,
        fleetOidc,
        imageRegistry,
        ingress,
        maintenanceWindow,
        name,
        provisioningSettings,
        region,
        sandboxHosts,
        status,
        statusUpdatedAt,
        ttl,
        workspaces,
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
    fun apiUrl(): Optional<String> = apiUrl.getOptional("api_url")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<String> = createdAt.getOptional("created_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun customDomain(): Optional<CustomDomain> = customDomain.getOptional("custom_domain")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun firewall(): Optional<Firewall> = firewall.getOptional("firewall")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fleetOidc(): Optional<FleetOidc> = fleetOidc.getOptional("fleet_oidc")

    /**
     * ImageRegistry is the customer's repository a GCP data plane pulls LangSmith's images from.
     * Omitted when it pulls them from LangSmith's registry.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun imageRegistry(): Optional<ImageRegistry> = imageRegistry.getOptional("image_registry")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ingress(): Optional<Ingress> = ingress.getOptional("ingress")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maintenanceWindow(): Optional<String> = maintenanceWindow.getOptional("maintenance_window")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun provisioningSettings(): Optional<ProvisioningSettings> =
        provisioningSettings.getOptional("provisioning_settings")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun region(): Optional<String> = region.getOptional("region")

    /**
     * SandboxHosts sizes the pool of hosts that run sandboxes. AWS only; omitted when sandboxes are
     * off.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sandboxHosts(): Optional<SandboxHosts> = sandboxHosts.getOptional("sandbox_hosts")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun statusUpdatedAt(): Optional<String> = statusUpdatedAt.getOptional("status_updated_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ttl(): Optional<Ttl> = ttl.getOptional("ttl")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workspaces(): Optional<List<Workspace>> = workspaces.getOptional("workspaces")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [apiUrl].
     *
     * Unlike [apiUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("api_url") @ExcludeMissing fun _apiUrl(): JsonField<String> = apiUrl

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<String> = createdAt

    /**
     * Returns the raw JSON value of [customDomain].
     *
     * Unlike [customDomain], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("custom_domain")
    @ExcludeMissing
    fun _customDomain(): JsonField<CustomDomain> = customDomain

    /**
     * Returns the raw JSON value of [firewall].
     *
     * Unlike [firewall], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("firewall") @ExcludeMissing fun _firewall(): JsonField<Firewall> = firewall

    /**
     * Returns the raw JSON value of [fleetOidc].
     *
     * Unlike [fleetOidc], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fleet_oidc") @ExcludeMissing fun _fleetOidc(): JsonField<FleetOidc> = fleetOidc

    /**
     * Returns the raw JSON value of [imageRegistry].
     *
     * Unlike [imageRegistry], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("image_registry")
    @ExcludeMissing
    fun _imageRegistry(): JsonField<ImageRegistry> = imageRegistry

    /**
     * Returns the raw JSON value of [ingress].
     *
     * Unlike [ingress], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ingress") @ExcludeMissing fun _ingress(): JsonField<Ingress> = ingress

    /**
     * Returns the raw JSON value of [maintenanceWindow].
     *
     * Unlike [maintenanceWindow], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("maintenance_window")
    @ExcludeMissing
    fun _maintenanceWindow(): JsonField<String> = maintenanceWindow

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [provisioningSettings].
     *
     * Unlike [provisioningSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("provisioning_settings")
    @ExcludeMissing
    fun _provisioningSettings(): JsonField<ProvisioningSettings> = provisioningSettings

    /**
     * Returns the raw JSON value of [region].
     *
     * Unlike [region], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("region") @ExcludeMissing fun _region(): JsonField<String> = region

    /**
     * Returns the raw JSON value of [sandboxHosts].
     *
     * Unlike [sandboxHosts], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sandbox_hosts")
    @ExcludeMissing
    fun _sandboxHosts(): JsonField<SandboxHosts> = sandboxHosts

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [statusUpdatedAt].
     *
     * Unlike [statusUpdatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status_updated_at")
    @ExcludeMissing
    fun _statusUpdatedAt(): JsonField<String> = statusUpdatedAt

    /**
     * Returns the raw JSON value of [ttl].
     *
     * Unlike [ttl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ttl") @ExcludeMissing fun _ttl(): JsonField<Ttl> = ttl

    /**
     * Returns the raw JSON value of [workspaces].
     *
     * Unlike [workspaces], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("workspaces")
    @ExcludeMissing
    fun _workspaces(): JsonField<List<Workspace>> = workspaces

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

        /** Returns a mutable builder for constructing an instance of [DataPlane]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DataPlane]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var apiUrl: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<String> = JsonMissing.of()
        private var customDomain: JsonField<CustomDomain> = JsonMissing.of()
        private var firewall: JsonField<Firewall> = JsonMissing.of()
        private var fleetOidc: JsonField<FleetOidc> = JsonMissing.of()
        private var imageRegistry: JsonField<ImageRegistry> = JsonMissing.of()
        private var ingress: JsonField<Ingress> = JsonMissing.of()
        private var maintenanceWindow: JsonField<String> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var provisioningSettings: JsonField<ProvisioningSettings> = JsonMissing.of()
        private var region: JsonField<String> = JsonMissing.of()
        private var sandboxHosts: JsonField<SandboxHosts> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var statusUpdatedAt: JsonField<String> = JsonMissing.of()
        private var ttl: JsonField<Ttl> = JsonMissing.of()
        private var workspaces: JsonField<MutableList<Workspace>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(dataPlane: DataPlane) = apply {
            id = dataPlane.id
            apiUrl = dataPlane.apiUrl
            createdAt = dataPlane.createdAt
            customDomain = dataPlane.customDomain
            firewall = dataPlane.firewall
            fleetOidc = dataPlane.fleetOidc
            imageRegistry = dataPlane.imageRegistry
            ingress = dataPlane.ingress
            maintenanceWindow = dataPlane.maintenanceWindow
            name = dataPlane.name
            provisioningSettings = dataPlane.provisioningSettings
            region = dataPlane.region
            sandboxHosts = dataPlane.sandboxHosts
            status = dataPlane.status
            statusUpdatedAt = dataPlane.statusUpdatedAt
            ttl = dataPlane.ttl
            workspaces = dataPlane.workspaces.map { it.toMutableList() }
            additionalProperties = dataPlane.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun apiUrl(apiUrl: String) = apiUrl(JsonField.of(apiUrl))

        /**
         * Sets [Builder.apiUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.apiUrl] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun apiUrl(apiUrl: JsonField<String>) = apply { this.apiUrl = apiUrl }

        fun createdAt(createdAt: String) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdAt(createdAt: JsonField<String>) = apply { this.createdAt = createdAt }

        fun customDomain(customDomain: CustomDomain) = customDomain(JsonField.of(customDomain))

        /**
         * Sets [Builder.customDomain] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customDomain] with a well-typed [CustomDomain] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun customDomain(customDomain: JsonField<CustomDomain>) = apply {
            this.customDomain = customDomain
        }

        fun firewall(firewall: Firewall) = firewall(JsonField.of(firewall))

        /**
         * Sets [Builder.firewall] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firewall] with a well-typed [Firewall] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun firewall(firewall: JsonField<Firewall>) = apply { this.firewall = firewall }

        fun fleetOidc(fleetOidc: FleetOidc) = fleetOidc(JsonField.of(fleetOidc))

        /**
         * Sets [Builder.fleetOidc] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fleetOidc] with a well-typed [FleetOidc] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fleetOidc(fleetOidc: JsonField<FleetOidc>) = apply { this.fleetOidc = fleetOidc }

        /**
         * ImageRegistry is the customer's repository a GCP data plane pulls LangSmith's images
         * from. Omitted when it pulls them from LangSmith's registry.
         */
        fun imageRegistry(imageRegistry: ImageRegistry) = imageRegistry(JsonField.of(imageRegistry))

        /**
         * Sets [Builder.imageRegistry] to an arbitrary JSON value.
         *
         * You should usually call [Builder.imageRegistry] with a well-typed [ImageRegistry] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun imageRegistry(imageRegistry: JsonField<ImageRegistry>) = apply {
            this.imageRegistry = imageRegistry
        }

        fun ingress(ingress: Ingress) = ingress(JsonField.of(ingress))

        /**
         * Sets [Builder.ingress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ingress] with a well-typed [Ingress] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ingress(ingress: JsonField<Ingress>) = apply { this.ingress = ingress }

        fun maintenanceWindow(maintenanceWindow: String) =
            maintenanceWindow(JsonField.of(maintenanceWindow))

        /**
         * Sets [Builder.maintenanceWindow] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maintenanceWindow] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maintenanceWindow(maintenanceWindow: JsonField<String>) = apply {
            this.maintenanceWindow = maintenanceWindow
        }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun provisioningSettings(provisioningSettings: ProvisioningSettings) =
            provisioningSettings(JsonField.of(provisioningSettings))

        /**
         * Sets [Builder.provisioningSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.provisioningSettings] with a well-typed
         * [ProvisioningSettings] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun provisioningSettings(provisioningSettings: JsonField<ProvisioningSettings>) = apply {
            this.provisioningSettings = provisioningSettings
        }

        fun region(region: String) = region(JsonField.of(region))

        /**
         * Sets [Builder.region] to an arbitrary JSON value.
         *
         * You should usually call [Builder.region] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun region(region: JsonField<String>) = apply { this.region = region }

        /**
         * SandboxHosts sizes the pool of hosts that run sandboxes. AWS only; omitted when sandboxes
         * are off.
         */
        fun sandboxHosts(sandboxHosts: SandboxHosts) = sandboxHosts(JsonField.of(sandboxHosts))

        /**
         * Sets [Builder.sandboxHosts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandboxHosts] with a well-typed [SandboxHosts] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sandboxHosts(sandboxHosts: JsonField<SandboxHosts>) = apply {
            this.sandboxHosts = sandboxHosts
        }

        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        fun statusUpdatedAt(statusUpdatedAt: String) =
            statusUpdatedAt(JsonField.of(statusUpdatedAt))

        /**
         * Sets [Builder.statusUpdatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.statusUpdatedAt] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun statusUpdatedAt(statusUpdatedAt: JsonField<String>) = apply {
            this.statusUpdatedAt = statusUpdatedAt
        }

        fun ttl(ttl: Ttl) = ttl(JsonField.of(ttl))

        /**
         * Sets [Builder.ttl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ttl] with a well-typed [Ttl] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ttl(ttl: JsonField<Ttl>) = apply { this.ttl = ttl }

        fun workspaces(workspaces: List<Workspace>) = workspaces(JsonField.of(workspaces))

        /**
         * Sets [Builder.workspaces] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workspaces] with a well-typed `List<Workspace>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun workspaces(workspaces: JsonField<List<Workspace>>) = apply {
            this.workspaces = workspaces.map { it.toMutableList() }
        }

        /**
         * Adds a single [Workspace] to [workspaces].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addWorkspace(workspace: Workspace) = apply {
            workspaces =
                (workspaces ?: JsonField.of(mutableListOf())).also {
                    checkKnown("workspaces", it).add(workspace)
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
         * Returns an immutable instance of [DataPlane].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): DataPlane =
            DataPlane(
                id,
                apiUrl,
                createdAt,
                customDomain,
                firewall,
                fleetOidc,
                imageRegistry,
                ingress,
                maintenanceWindow,
                name,
                provisioningSettings,
                region,
                sandboxHosts,
                status,
                statusUpdatedAt,
                ttl,
                (workspaces ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): DataPlane = apply {
        if (validated) {
            return@apply
        }

        id()
        apiUrl()
        createdAt()
        customDomain().ifPresent { it.validate() }
        firewall().ifPresent { it.validate() }
        fleetOidc().ifPresent { it.validate() }
        imageRegistry().ifPresent { it.validate() }
        ingress().ifPresent { it.validate() }
        maintenanceWindow()
        name()
        provisioningSettings().ifPresent { it.validate() }
        region()
        sandboxHosts().ifPresent { it.validate() }
        status().ifPresent { it.validate() }
        statusUpdatedAt()
        ttl().ifPresent { it.validate() }
        workspaces().ifPresent { it.forEach { it.validate() } }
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
            (if (apiUrl.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (customDomain.asKnown().getOrNull()?.validity() ?: 0) +
            (firewall.asKnown().getOrNull()?.validity() ?: 0) +
            (fleetOidc.asKnown().getOrNull()?.validity() ?: 0) +
            (imageRegistry.asKnown().getOrNull()?.validity() ?: 0) +
            (ingress.asKnown().getOrNull()?.validity() ?: 0) +
            (if (maintenanceWindow.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (provisioningSettings.asKnown().getOrNull()?.validity() ?: 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (sandboxHosts.asKnown().getOrNull()?.validity() ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (statusUpdatedAt.asKnown().isPresent) 1 else 0) +
            (ttl.asKnown().getOrNull()?.validity() ?: 0) +
            (workspaces.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    class CustomDomain
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val certificateSecretId: JsonField<String>,
        private val dnsRecords: JsonField<List<DnsRecord>>,
        private val hostname: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("certificate_secret_id")
            @ExcludeMissing
            certificateSecretId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("dns_records")
            @ExcludeMissing
            dnsRecords: JsonField<List<DnsRecord>> = JsonMissing.of(),
            @JsonProperty("hostname") @ExcludeMissing hostname: JsonField<String> = JsonMissing.of(),
        ) : this(certificateSecretId, dnsRecords, hostname, mutableMapOf())

        /**
         * CertificateSecretID is the Secret Manager secret with the customer's certificate.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun certificateSecretId(): Optional<String> =
            certificateSecretId.getOptional("certificate_secret_id")

        /**
         * DNSRecords are the records to add in the hostname's DNS zone. Each appears once its value
         * is known, so the list fills in during provisioning. Omitted when the data plane's live
         * state cannot be read.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun dnsRecords(): Optional<List<DnsRecord>> = dnsRecords.getOptional("dns_records")

        /**
         * Hostname is the customer hostname, such as langsmith.example.com.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun hostname(): Optional<String> = hostname.getOptional("hostname")

        /**
         * Returns the raw JSON value of [certificateSecretId].
         *
         * Unlike [certificateSecretId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("certificate_secret_id")
        @ExcludeMissing
        fun _certificateSecretId(): JsonField<String> = certificateSecretId

        /**
         * Returns the raw JSON value of [dnsRecords].
         *
         * Unlike [dnsRecords], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("dns_records")
        @ExcludeMissing
        fun _dnsRecords(): JsonField<List<DnsRecord>> = dnsRecords

        /**
         * Returns the raw JSON value of [hostname].
         *
         * Unlike [hostname], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("hostname") @ExcludeMissing fun _hostname(): JsonField<String> = hostname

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

            /** Returns a mutable builder for constructing an instance of [CustomDomain]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CustomDomain]. */
        class Builder internal constructor() {

            private var certificateSecretId: JsonField<String> = JsonMissing.of()
            private var dnsRecords: JsonField<MutableList<DnsRecord>>? = null
            private var hostname: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(customDomain: CustomDomain) = apply {
                certificateSecretId = customDomain.certificateSecretId
                dnsRecords = customDomain.dnsRecords.map { it.toMutableList() }
                hostname = customDomain.hostname
                additionalProperties = customDomain.additionalProperties.toMutableMap()
            }

            /** CertificateSecretID is the Secret Manager secret with the customer's certificate. */
            fun certificateSecretId(certificateSecretId: String) =
                certificateSecretId(JsonField.of(certificateSecretId))

            /**
             * Sets [Builder.certificateSecretId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.certificateSecretId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun certificateSecretId(certificateSecretId: JsonField<String>) = apply {
                this.certificateSecretId = certificateSecretId
            }

            /**
             * DNSRecords are the records to add in the hostname's DNS zone. Each appears once its
             * value is known, so the list fills in during provisioning. Omitted when the data
             * plane's live state cannot be read.
             */
            fun dnsRecords(dnsRecords: List<DnsRecord>) = dnsRecords(JsonField.of(dnsRecords))

            /**
             * Sets [Builder.dnsRecords] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dnsRecords] with a well-typed `List<DnsRecord>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun dnsRecords(dnsRecords: JsonField<List<DnsRecord>>) = apply {
                this.dnsRecords = dnsRecords.map { it.toMutableList() }
            }

            /**
             * Adds a single [DnsRecord] to [dnsRecords].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDnsRecord(dnsRecord: DnsRecord) = apply {
                dnsRecords =
                    (dnsRecords ?: JsonField.of(mutableListOf())).also {
                        checkKnown("dnsRecords", it).add(dnsRecord)
                    }
            }

            /** Hostname is the customer hostname, such as langsmith.example.com. */
            fun hostname(hostname: String) = hostname(JsonField.of(hostname))

            /**
             * Sets [Builder.hostname] to an arbitrary JSON value.
             *
             * You should usually call [Builder.hostname] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun hostname(hostname: JsonField<String>) = apply { this.hostname = hostname }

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
             * Returns an immutable instance of [CustomDomain].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): CustomDomain =
                CustomDomain(
                    certificateSecretId,
                    (dnsRecords ?: JsonMissing.of()).map { it.toImmutable() },
                    hostname,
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
        fun validate(): CustomDomain = apply {
            if (validated) {
                return@apply
            }

            certificateSecretId()
            dnsRecords().ifPresent { it.forEach { it.validate() } }
            hostname()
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
            (if (certificateSecretId.asKnown().isPresent) 1 else 0) +
                (dnsRecords.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (hostname.asKnown().isPresent) 1 else 0)

        class DnsRecord
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val name: JsonField<String>,
            private val type: JsonField<Type>,
            private val value: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of(),
            ) : this(name, type, value, mutableMapOf())

            /**
             * Name is the record's fully qualified name.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun name(): Optional<String> = name.getOptional("name")

            /**
             * Type is the record type: A or CNAME.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun type(): Optional<Type> = type.getOptional("type")

            /**
             * Value is the IP address of an A record, or the target of a CNAME record.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun value(): Optional<String> = value.getOptional("value")

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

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

                /** Returns a mutable builder for constructing an instance of [DnsRecord]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [DnsRecord]. */
            class Builder internal constructor() {

                private var name: JsonField<String> = JsonMissing.of()
                private var type: JsonField<Type> = JsonMissing.of()
                private var value: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(dnsRecord: DnsRecord) = apply {
                    name = dnsRecord.name
                    type = dnsRecord.type
                    value = dnsRecord.value
                    additionalProperties = dnsRecord.additionalProperties.toMutableMap()
                }

                /** Name is the record's fully qualified name. */
                fun name(name: String) = name(JsonField.of(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                /** Type is the record type: A or CNAME. */
                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<Type>) = apply { this.type = type }

                /** Value is the IP address of an A record, or the target of a CNAME record. */
                fun value(value: String) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<String>) = apply { this.value = value }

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
                 * Returns an immutable instance of [DnsRecord].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): DnsRecord =
                    DnsRecord(name, type, value, additionalProperties.toMutableMap())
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
            fun validate(): DnsRecord = apply {
                if (validated) {
                    return@apply
                }

                name()
                type().ifPresent { it.validate() }
                value()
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
                (if (name.asKnown().isPresent) 1 else 0) +
                    (type.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (value.asKnown().isPresent) 1 else 0)

            /** Type is the record type: A or CNAME. */
            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val A = of("A")

                    @JvmField val CNAME = of("CNAME")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    A,
                    CNAME,
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    A,
                    CNAME,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        A -> Value.A
                        CNAME -> Value.CNAME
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
                        A -> Known.A
                        CNAME -> Known.CNAME
                        else -> throw LangChainInvalidDataException("Unknown Type: $value")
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

                return other is DnsRecord &&
                    name == other.name &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(name, type, value, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "DnsRecord{name=$name, type=$type, value=$value, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CustomDomain &&
                certificateSecretId == other.certificateSecretId &&
                dnsRecords == other.dnsRecords &&
                hostname == other.hostname &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(certificateSecretId, dnsRecords, hostname, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CustomDomain{certificateSecretId=$certificateSecretId, dnsRecords=$dnsRecords, hostname=$hostname, additionalProperties=$additionalProperties}"
    }

    class Firewall
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val allowHttp: JsonField<Boolean>,
        private val allowedCidrs: JsonField<AllowedCidrs>,
        private val allowedDomains: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("allow_http")
            @ExcludeMissing
            allowHttp: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("allowed_cidrs")
            @ExcludeMissing
            allowedCidrs: JsonField<AllowedCidrs> = JsonMissing.of(),
            @JsonProperty("allowed_domains")
            @ExcludeMissing
            allowedDomains: JsonField<List<String>> = JsonMissing.of(),
        ) : this(allowHttp, allowedCidrs, allowedDomains, mutableMapOf())

        /**
         * AllowHTTP is whether outbound plain HTTP is allowed in addition to HTTPS.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun allowHttp(): Boolean = allowHttp.getRequired("allow_http")

        /**
         * AllowedCidrs maps each IPv4 CIDR that workloads may reach to the TCP ports allowed on it.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun allowedCidrs(): AllowedCidrs = allowedCidrs.getRequired("allowed_cidrs")

        /**
         * AllowedDomains are the domains that workloads may reach.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun allowedDomains(): List<String> = allowedDomains.getRequired("allowed_domains")

        /**
         * Returns the raw JSON value of [allowHttp].
         *
         * Unlike [allowHttp], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("allow_http") @ExcludeMissing fun _allowHttp(): JsonField<Boolean> = allowHttp

        /**
         * Returns the raw JSON value of [allowedCidrs].
         *
         * Unlike [allowedCidrs], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("allowed_cidrs")
        @ExcludeMissing
        fun _allowedCidrs(): JsonField<AllowedCidrs> = allowedCidrs

        /**
         * Returns the raw JSON value of [allowedDomains].
         *
         * Unlike [allowedDomains], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("allowed_domains")
        @ExcludeMissing
        fun _allowedDomains(): JsonField<List<String>> = allowedDomains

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
             * Returns a mutable builder for constructing an instance of [Firewall].
             *
             * The following fields are required:
             * ```java
             * .allowHttp()
             * .allowedCidrs()
             * .allowedDomains()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Firewall]. */
        class Builder internal constructor() {

            private var allowHttp: JsonField<Boolean>? = null
            private var allowedCidrs: JsonField<AllowedCidrs>? = null
            private var allowedDomains: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(firewall: Firewall) = apply {
                allowHttp = firewall.allowHttp
                allowedCidrs = firewall.allowedCidrs
                allowedDomains = firewall.allowedDomains.map { it.toMutableList() }
                additionalProperties = firewall.additionalProperties.toMutableMap()
            }

            /** AllowHTTP is whether outbound plain HTTP is allowed in addition to HTTPS. */
            fun allowHttp(allowHttp: Boolean) = allowHttp(JsonField.of(allowHttp))

            /**
             * Sets [Builder.allowHttp] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowHttp] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun allowHttp(allowHttp: JsonField<Boolean>) = apply { this.allowHttp = allowHttp }

            /**
             * AllowedCidrs maps each IPv4 CIDR that workloads may reach to the TCP ports allowed on
             * it.
             */
            fun allowedCidrs(allowedCidrs: AllowedCidrs) = allowedCidrs(JsonField.of(allowedCidrs))

            /**
             * Sets [Builder.allowedCidrs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedCidrs] with a well-typed [AllowedCidrs] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun allowedCidrs(allowedCidrs: JsonField<AllowedCidrs>) = apply {
                this.allowedCidrs = allowedCidrs
            }

            /** AllowedDomains are the domains that workloads may reach. */
            fun allowedDomains(allowedDomains: List<String>) =
                allowedDomains(JsonField.of(allowedDomains))

            /**
             * Sets [Builder.allowedDomains] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedDomains] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun allowedDomains(allowedDomains: JsonField<List<String>>) = apply {
                this.allowedDomains = allowedDomains.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [allowedDomains].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAllowedDomain(allowedDomain: String) = apply {
                allowedDomains =
                    (allowedDomains ?: JsonField.of(mutableListOf())).also {
                        checkKnown("allowedDomains", it).add(allowedDomain)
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
             * Returns an immutable instance of [Firewall].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .allowHttp()
             * .allowedCidrs()
             * .allowedDomains()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Firewall =
                Firewall(
                    checkRequired("allowHttp", allowHttp),
                    checkRequired("allowedCidrs", allowedCidrs),
                    checkRequired("allowedDomains", allowedDomains).map { it.toImmutable() },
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
        fun validate(): Firewall = apply {
            if (validated) {
                return@apply
            }

            allowHttp()
            allowedCidrs().validate()
            allowedDomains()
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
            (if (allowHttp.asKnown().isPresent) 1 else 0) +
                (allowedCidrs.asKnown().getOrNull()?.validity() ?: 0) +
                (allowedDomains.asKnown().getOrNull()?.size ?: 0)

        /**
         * AllowedCidrs maps each IPv4 CIDR that workloads may reach to the TCP ports allowed on it.
         */
        class AllowedCidrs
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

                /** Returns a mutable builder for constructing an instance of [AllowedCidrs]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [AllowedCidrs]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(allowedCidrs: AllowedCidrs) = apply {
                    additionalProperties = allowedCidrs.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [AllowedCidrs].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): AllowedCidrs = AllowedCidrs(additionalProperties.toImmutable())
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
            fun validate(): AllowedCidrs = apply {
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

                return other is AllowedCidrs && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "AllowedCidrs{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Firewall &&
                allowHttp == other.allowHttp &&
                allowedCidrs == other.allowedCidrs &&
                allowedDomains == other.allowedDomains &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(allowHttp, allowedCidrs, allowedDomains, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Firewall{allowHttp=$allowHttp, allowedCidrs=$allowedCidrs, allowedDomains=$allowedDomains, additionalProperties=$additionalProperties}"
    }

    class FleetOidc
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val audience: JsonField<String>,
        private val emailClaim: JsonField<String>,
        private val groupsClaim: JsonField<String>,
        private val isEnabled: JsonField<Boolean>,
        private val issuerUrl: JsonField<String>,
        private val provider: JsonField<String>,
        private val subjectClaim: JsonField<String>,
        private val tenantClaim: JsonField<String>,
        private val tenantMappings: JsonField<TenantMappings>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("audience")
            @ExcludeMissing
            audience: JsonField<String> = JsonMissing.of(),
            @JsonProperty("email_claim")
            @ExcludeMissing
            emailClaim: JsonField<String> = JsonMissing.of(),
            @JsonProperty("groups_claim")
            @ExcludeMissing
            groupsClaim: JsonField<String> = JsonMissing.of(),
            @JsonProperty("is_enabled")
            @ExcludeMissing
            isEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("issuer_url")
            @ExcludeMissing
            issuerUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("provider")
            @ExcludeMissing
            provider: JsonField<String> = JsonMissing.of(),
            @JsonProperty("subject_claim")
            @ExcludeMissing
            subjectClaim: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tenant_claim")
            @ExcludeMissing
            tenantClaim: JsonField<String> = JsonMissing.of(),
            @JsonProperty("tenant_mappings")
            @ExcludeMissing
            tenantMappings: JsonField<TenantMappings> = JsonMissing.of(),
        ) : this(
            audience,
            emailClaim,
            groupsClaim,
            isEnabled,
            issuerUrl,
            provider,
            subjectClaim,
            tenantClaim,
            tenantMappings,
            mutableMapOf(),
        )

        /**
         * Audience is the audience that tokens must carry. Required when enabled.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun audience(): String = audience.getRequired("audience")

        /**
         * EmailClaim is the token claim that holds the user email. Defaults to email.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun emailClaim(): String = emailClaim.getRequired("email_claim")

        /**
         * GroupsClaim is the token claim that holds the user groups. Defaults to groups.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun groupsClaim(): String = groupsClaim.getRequired("groups_claim")

        /**
         * Enabled is whether Fleet accepts tokens from the OIDC provider.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun isEnabled(): Boolean = isEnabled.getRequired("is_enabled")

        /**
         * IssuerURL is the provider's HTTPS issuer URL, without credentials, query or fragment.
         * Required when enabled.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun issuerUrl(): String = issuerUrl.getRequired("issuer_url")

        /**
         * Provider is a label for the identity provider. Defaults to custom-oidc.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun provider(): String = provider.getRequired("provider")

        /**
         * SubjectClaim is the token claim that identifies the user. Defaults to sub.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun subjectClaim(): String = subjectClaim.getRequired("subject_claim")

        /**
         * TenantClaim is the claim that selects a workspace through tenant_mappings. Required when
         * enabled with mappings.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun tenantClaim(): String = tenantClaim.getRequired("tenant_claim")

        /**
         * TenantMappings maps tenant claim values to workspace UUIDs. At most 500 mappings.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun tenantMappings(): TenantMappings = tenantMappings.getRequired("tenant_mappings")

        /**
         * Returns the raw JSON value of [audience].
         *
         * Unlike [audience], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("audience") @ExcludeMissing fun _audience(): JsonField<String> = audience

        /**
         * Returns the raw JSON value of [emailClaim].
         *
         * Unlike [emailClaim], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email_claim")
        @ExcludeMissing
        fun _emailClaim(): JsonField<String> = emailClaim

        /**
         * Returns the raw JSON value of [groupsClaim].
         *
         * Unlike [groupsClaim], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("groups_claim")
        @ExcludeMissing
        fun _groupsClaim(): JsonField<String> = groupsClaim

        /**
         * Returns the raw JSON value of [isEnabled].
         *
         * Unlike [isEnabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_enabled") @ExcludeMissing fun _isEnabled(): JsonField<Boolean> = isEnabled

        /**
         * Returns the raw JSON value of [issuerUrl].
         *
         * Unlike [issuerUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("issuer_url") @ExcludeMissing fun _issuerUrl(): JsonField<String> = issuerUrl

        /**
         * Returns the raw JSON value of [provider].
         *
         * Unlike [provider], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("provider") @ExcludeMissing fun _provider(): JsonField<String> = provider

        /**
         * Returns the raw JSON value of [subjectClaim].
         *
         * Unlike [subjectClaim], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("subject_claim")
        @ExcludeMissing
        fun _subjectClaim(): JsonField<String> = subjectClaim

        /**
         * Returns the raw JSON value of [tenantClaim].
         *
         * Unlike [tenantClaim], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tenant_claim")
        @ExcludeMissing
        fun _tenantClaim(): JsonField<String> = tenantClaim

        /**
         * Returns the raw JSON value of [tenantMappings].
         *
         * Unlike [tenantMappings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("tenant_mappings")
        @ExcludeMissing
        fun _tenantMappings(): JsonField<TenantMappings> = tenantMappings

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
             * Returns a mutable builder for constructing an instance of [FleetOidc].
             *
             * The following fields are required:
             * ```java
             * .audience()
             * .emailClaim()
             * .groupsClaim()
             * .isEnabled()
             * .issuerUrl()
             * .provider()
             * .subjectClaim()
             * .tenantClaim()
             * .tenantMappings()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [FleetOidc]. */
        class Builder internal constructor() {

            private var audience: JsonField<String>? = null
            private var emailClaim: JsonField<String>? = null
            private var groupsClaim: JsonField<String>? = null
            private var isEnabled: JsonField<Boolean>? = null
            private var issuerUrl: JsonField<String>? = null
            private var provider: JsonField<String>? = null
            private var subjectClaim: JsonField<String>? = null
            private var tenantClaim: JsonField<String>? = null
            private var tenantMappings: JsonField<TenantMappings>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(fleetOidc: FleetOidc) = apply {
                audience = fleetOidc.audience
                emailClaim = fleetOidc.emailClaim
                groupsClaim = fleetOidc.groupsClaim
                isEnabled = fleetOidc.isEnabled
                issuerUrl = fleetOidc.issuerUrl
                provider = fleetOidc.provider
                subjectClaim = fleetOidc.subjectClaim
                tenantClaim = fleetOidc.tenantClaim
                tenantMappings = fleetOidc.tenantMappings
                additionalProperties = fleetOidc.additionalProperties.toMutableMap()
            }

            /** Audience is the audience that tokens must carry. Required when enabled. */
            fun audience(audience: String) = audience(JsonField.of(audience))

            /**
             * Sets [Builder.audience] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audience] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audience(audience: JsonField<String>) = apply { this.audience = audience }

            /** EmailClaim is the token claim that holds the user email. Defaults to email. */
            fun emailClaim(emailClaim: String) = emailClaim(JsonField.of(emailClaim))

            /**
             * Sets [Builder.emailClaim] to an arbitrary JSON value.
             *
             * You should usually call [Builder.emailClaim] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun emailClaim(emailClaim: JsonField<String>) = apply { this.emailClaim = emailClaim }

            /** GroupsClaim is the token claim that holds the user groups. Defaults to groups. */
            fun groupsClaim(groupsClaim: String) = groupsClaim(JsonField.of(groupsClaim))

            /**
             * Sets [Builder.groupsClaim] to an arbitrary JSON value.
             *
             * You should usually call [Builder.groupsClaim] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun groupsClaim(groupsClaim: JsonField<String>) = apply {
                this.groupsClaim = groupsClaim
            }

            /** Enabled is whether Fleet accepts tokens from the OIDC provider. */
            fun isEnabled(isEnabled: Boolean) = isEnabled(JsonField.of(isEnabled))

            /**
             * Sets [Builder.isEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isEnabled] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isEnabled(isEnabled: JsonField<Boolean>) = apply { this.isEnabled = isEnabled }

            /**
             * IssuerURL is the provider's HTTPS issuer URL, without credentials, query or fragment.
             * Required when enabled.
             */
            fun issuerUrl(issuerUrl: String) = issuerUrl(JsonField.of(issuerUrl))

            /**
             * Sets [Builder.issuerUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.issuerUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun issuerUrl(issuerUrl: JsonField<String>) = apply { this.issuerUrl = issuerUrl }

            /** Provider is a label for the identity provider. Defaults to custom-oidc. */
            fun provider(provider: String) = provider(JsonField.of(provider))

            /**
             * Sets [Builder.provider] to an arbitrary JSON value.
             *
             * You should usually call [Builder.provider] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun provider(provider: JsonField<String>) = apply { this.provider = provider }

            /** SubjectClaim is the token claim that identifies the user. Defaults to sub. */
            fun subjectClaim(subjectClaim: String) = subjectClaim(JsonField.of(subjectClaim))

            /**
             * Sets [Builder.subjectClaim] to an arbitrary JSON value.
             *
             * You should usually call [Builder.subjectClaim] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun subjectClaim(subjectClaim: JsonField<String>) = apply {
                this.subjectClaim = subjectClaim
            }

            /**
             * TenantClaim is the claim that selects a workspace through tenant_mappings. Required
             * when enabled with mappings.
             */
            fun tenantClaim(tenantClaim: String) = tenantClaim(JsonField.of(tenantClaim))

            /**
             * Sets [Builder.tenantClaim] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tenantClaim] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tenantClaim(tenantClaim: JsonField<String>) = apply {
                this.tenantClaim = tenantClaim
            }

            /** TenantMappings maps tenant claim values to workspace UUIDs. At most 500 mappings. */
            fun tenantMappings(tenantMappings: TenantMappings) =
                tenantMappings(JsonField.of(tenantMappings))

            /**
             * Sets [Builder.tenantMappings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tenantMappings] with a well-typed [TenantMappings]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun tenantMappings(tenantMappings: JsonField<TenantMappings>) = apply {
                this.tenantMappings = tenantMappings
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
             * Returns an immutable instance of [FleetOidc].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .audience()
             * .emailClaim()
             * .groupsClaim()
             * .isEnabled()
             * .issuerUrl()
             * .provider()
             * .subjectClaim()
             * .tenantClaim()
             * .tenantMappings()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): FleetOidc =
                FleetOidc(
                    checkRequired("audience", audience),
                    checkRequired("emailClaim", emailClaim),
                    checkRequired("groupsClaim", groupsClaim),
                    checkRequired("isEnabled", isEnabled),
                    checkRequired("issuerUrl", issuerUrl),
                    checkRequired("provider", provider),
                    checkRequired("subjectClaim", subjectClaim),
                    checkRequired("tenantClaim", tenantClaim),
                    checkRequired("tenantMappings", tenantMappings),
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
        fun validate(): FleetOidc = apply {
            if (validated) {
                return@apply
            }

            audience()
            emailClaim()
            groupsClaim()
            isEnabled()
            issuerUrl()
            provider()
            subjectClaim()
            tenantClaim()
            tenantMappings().validate()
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
            (if (audience.asKnown().isPresent) 1 else 0) +
                (if (emailClaim.asKnown().isPresent) 1 else 0) +
                (if (groupsClaim.asKnown().isPresent) 1 else 0) +
                (if (isEnabled.asKnown().isPresent) 1 else 0) +
                (if (issuerUrl.asKnown().isPresent) 1 else 0) +
                (if (provider.asKnown().isPresent) 1 else 0) +
                (if (subjectClaim.asKnown().isPresent) 1 else 0) +
                (if (tenantClaim.asKnown().isPresent) 1 else 0) +
                (tenantMappings.asKnown().getOrNull()?.validity() ?: 0)

        /** TenantMappings maps tenant claim values to workspace UUIDs. At most 500 mappings. */
        class TenantMappings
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

                /** Returns a mutable builder for constructing an instance of [TenantMappings]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [TenantMappings]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(tenantMappings: TenantMappings) = apply {
                    additionalProperties = tenantMappings.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [TenantMappings].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): TenantMappings = TenantMappings(additionalProperties.toImmutable())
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
            fun validate(): TenantMappings = apply {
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

                return other is TenantMappings && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "TenantMappings{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is FleetOidc &&
                audience == other.audience &&
                emailClaim == other.emailClaim &&
                groupsClaim == other.groupsClaim &&
                isEnabled == other.isEnabled &&
                issuerUrl == other.issuerUrl &&
                provider == other.provider &&
                subjectClaim == other.subjectClaim &&
                tenantClaim == other.tenantClaim &&
                tenantMappings == other.tenantMappings &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                audience,
                emailClaim,
                groupsClaim,
                isEnabled,
                issuerUrl,
                provider,
                subjectClaim,
                tenantClaim,
                tenantMappings,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "FleetOidc{audience=$audience, emailClaim=$emailClaim, groupsClaim=$groupsClaim, isEnabled=$isEnabled, issuerUrl=$issuerUrl, provider=$provider, subjectClaim=$subjectClaim, tenantClaim=$tenantClaim, tenantMappings=$tenantMappings, additionalProperties=$additionalProperties}"
    }

    /**
     * ImageRegistry is the customer's repository a GCP data plane pulls LangSmith's images from.
     * Omitted when it pulls them from LangSmith's registry.
     */
    class ImageRegistry
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val location: JsonField<String>,
        private val repositoryId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("location")
            @ExcludeMissing
            location: JsonField<String> = JsonMissing.of(),
            @JsonProperty("repository_id")
            @ExcludeMissing
            repositoryId: JsonField<String> = JsonMissing.of(),
        ) : this(location, repositoryId, mutableMapOf())

        /**
         * Location is the repository's location, such as us-central1.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun location(): String = location.getRequired("location")

        /**
         * RepositoryID is the repository's ID: 1 to 63 lowercase letters, digits or hyphens,
         * starting with a letter and ending with a letter or digit.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun repositoryId(): String = repositoryId.getRequired("repository_id")

        /**
         * Returns the raw JSON value of [location].
         *
         * Unlike [location], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("location") @ExcludeMissing fun _location(): JsonField<String> = location

        /**
         * Returns the raw JSON value of [repositoryId].
         *
         * Unlike [repositoryId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("repository_id")
        @ExcludeMissing
        fun _repositoryId(): JsonField<String> = repositoryId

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
             * Returns a mutable builder for constructing an instance of [ImageRegistry].
             *
             * The following fields are required:
             * ```java
             * .location()
             * .repositoryId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ImageRegistry]. */
        class Builder internal constructor() {

            private var location: JsonField<String>? = null
            private var repositoryId: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(imageRegistry: ImageRegistry) = apply {
                location = imageRegistry.location
                repositoryId = imageRegistry.repositoryId
                additionalProperties = imageRegistry.additionalProperties.toMutableMap()
            }

            /** Location is the repository's location, such as us-central1. */
            fun location(location: String) = location(JsonField.of(location))

            /**
             * Sets [Builder.location] to an arbitrary JSON value.
             *
             * You should usually call [Builder.location] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun location(location: JsonField<String>) = apply { this.location = location }

            /**
             * RepositoryID is the repository's ID: 1 to 63 lowercase letters, digits or hyphens,
             * starting with a letter and ending with a letter or digit.
             */
            fun repositoryId(repositoryId: String) = repositoryId(JsonField.of(repositoryId))

            /**
             * Sets [Builder.repositoryId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repositoryId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun repositoryId(repositoryId: JsonField<String>) = apply {
                this.repositoryId = repositoryId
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
             * Returns an immutable instance of [ImageRegistry].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .location()
             * .repositoryId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ImageRegistry =
                ImageRegistry(
                    checkRequired("location", location),
                    checkRequired("repositoryId", repositoryId),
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
        fun validate(): ImageRegistry = apply {
            if (validated) {
                return@apply
            }

            location()
            repositoryId()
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
            (if (location.asKnown().isPresent) 1 else 0) +
                (if (repositoryId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ImageRegistry &&
                location == other.location &&
                repositoryId == other.repositoryId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(location, repositoryId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ImageRegistry{location=$location, repositoryId=$repositoryId, additionalProperties=$additionalProperties}"
    }

    class Ingress
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val allowedSourceCidrs: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("allowed_source_cidrs")
            @ExcludeMissing
            allowedSourceCidrs: JsonField<List<String>> = JsonMissing.of()
        ) : this(allowedSourceCidrs, mutableMapOf())

        /**
         * IPv4 CIDR blocks allowed to reach the data plane load balancer on port 443. Empty allows
         * all sources. On AWS, a private load balancer also always allows the data plane VPC CIDR.
         * On GCP, the load balancer also always allows the cluster's node and pod CIDRs.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun allowedSourceCidrs(): Optional<List<String>> =
            allowedSourceCidrs.getOptional("allowed_source_cidrs")

        /**
         * Returns the raw JSON value of [allowedSourceCidrs].
         *
         * Unlike [allowedSourceCidrs], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("allowed_source_cidrs")
        @ExcludeMissing
        fun _allowedSourceCidrs(): JsonField<List<String>> = allowedSourceCidrs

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

            /** Returns a mutable builder for constructing an instance of [Ingress]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Ingress]. */
        class Builder internal constructor() {

            private var allowedSourceCidrs: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(ingress: Ingress) = apply {
                allowedSourceCidrs = ingress.allowedSourceCidrs.map { it.toMutableList() }
                additionalProperties = ingress.additionalProperties.toMutableMap()
            }

            /**
             * IPv4 CIDR blocks allowed to reach the data plane load balancer on port 443. Empty
             * allows all sources. On AWS, a private load balancer also always allows the data plane
             * VPC CIDR. On GCP, the load balancer also always allows the cluster's node and pod
             * CIDRs.
             */
            fun allowedSourceCidrs(allowedSourceCidrs: List<String>) =
                allowedSourceCidrs(JsonField.of(allowedSourceCidrs))

            /**
             * Sets [Builder.allowedSourceCidrs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedSourceCidrs] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun allowedSourceCidrs(allowedSourceCidrs: JsonField<List<String>>) = apply {
                this.allowedSourceCidrs = allowedSourceCidrs.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [allowedSourceCidrs].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAllowedSourceCidr(allowedSourceCidr: String) = apply {
                allowedSourceCidrs =
                    (allowedSourceCidrs ?: JsonField.of(mutableListOf())).also {
                        checkKnown("allowedSourceCidrs", it).add(allowedSourceCidr)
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
             * Returns an immutable instance of [Ingress].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Ingress =
                Ingress(
                    (allowedSourceCidrs ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Ingress = apply {
            if (validated) {
                return@apply
            }

            allowedSourceCidrs()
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
        internal fun validity(): Int = (allowedSourceCidrs.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Ingress &&
                allowedSourceCidrs == other.allowedSourceCidrs &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(allowedSourceCidrs, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Ingress{allowedSourceCidrs=$allowedSourceCidrs, additionalProperties=$additionalProperties}"
    }

    class ProvisioningSettings
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val additionalTags: JsonField<AdditionalTags>,
        private val azureEntraTenantId: JsonField<String>,
        private val byoiam: JsonField<Byoiam>,
        private val byovpc: JsonField<Byovpc>,
        private val cloud: JsonField<Cloud>,
        private val gcpProjectId: JsonField<String>,
        private val isEksApiPrivatelinkDisabled: JsonField<Boolean>,
        private val isGcpByoiamEnabled: JsonField<Boolean>,
        private val isPublicLoadBalancer: JsonField<Boolean>,
        private val isSandboxesEnabled: JsonField<Boolean>,
        private val loadBalancerType: JsonField<LoadBalancerType>,
        private val provisionerServiceAccount: JsonField<String>,
        private val resourceGroupId: JsonField<String>,
        private val roleArn: JsonField<String>,
        private val traceStorage: JsonField<TraceStorage>,
        private val vpcCidr: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("additional_tags")
            @ExcludeMissing
            additionalTags: JsonField<AdditionalTags> = JsonMissing.of(),
            @JsonProperty("azure_entra_tenant_id")
            @ExcludeMissing
            azureEntraTenantId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("byoiam") @ExcludeMissing byoiam: JsonField<Byoiam> = JsonMissing.of(),
            @JsonProperty("byovpc") @ExcludeMissing byovpc: JsonField<Byovpc> = JsonMissing.of(),
            @JsonProperty("cloud") @ExcludeMissing cloud: JsonField<Cloud> = JsonMissing.of(),
            @JsonProperty("gcp_project_id")
            @ExcludeMissing
            gcpProjectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("is_eks_api_privatelink_disabled")
            @ExcludeMissing
            isEksApiPrivatelinkDisabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_gcp_byoiam_enabled")
            @ExcludeMissing
            isGcpByoiamEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_public_load_balancer")
            @ExcludeMissing
            isPublicLoadBalancer: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_sandboxes_enabled")
            @ExcludeMissing
            isSandboxesEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("load_balancer_type")
            @ExcludeMissing
            loadBalancerType: JsonField<LoadBalancerType> = JsonMissing.of(),
            @JsonProperty("provisioner_service_account")
            @ExcludeMissing
            provisionerServiceAccount: JsonField<String> = JsonMissing.of(),
            @JsonProperty("resource_group_id")
            @ExcludeMissing
            resourceGroupId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("role_arn") @ExcludeMissing roleArn: JsonField<String> = JsonMissing.of(),
            @JsonProperty("trace_storage")
            @ExcludeMissing
            traceStorage: JsonField<TraceStorage> = JsonMissing.of(),
            @JsonProperty("vpc_cidr") @ExcludeMissing vpcCidr: JsonField<String> = JsonMissing.of(),
        ) : this(
            additionalTags,
            azureEntraTenantId,
            byoiam,
            byovpc,
            cloud,
            gcpProjectId,
            isEksApiPrivatelinkDisabled,
            isGcpByoiamEnabled,
            isPublicLoadBalancer,
            isSandboxesEnabled,
            loadBalancerType,
            provisionerServiceAccount,
            resourceGroupId,
            roleArn,
            traceStorage,
            vpcCidr,
            mutableMapOf(),
        )

        /**
         * AdditionalTags are the customer tags on the cloud resources. GCP data planes have none.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun additionalTags(): Optional<AdditionalTags> =
            additionalTags.getOptional("additional_tags")

        /**
         * EntraTenantID is the Microsoft Entra tenant of the resource group.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun azureEntraTenantId(): Optional<String> =
            azureEntraTenantId.getOptional("azure_entra_tenant_id")

        /**
         * BYOIAM reports customer-managed IAM on AWS and Azure data planes.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun byoiam(): Optional<Byoiam> = byoiam.getOptional("byoiam")

        /**
         * BYOVPC is the existing customer VPC that the data plane uses.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun byovpc(): Optional<Byovpc> = byovpc.getOptional("byovpc")

        /**
         * Cloud is the cloud provider of the data plane: AWS, AZURE or GCP.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun cloud(): Optional<Cloud> = cloud.getOptional("cloud")

        /**
         * ProjectID is the customer project that hosts the data plane.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun gcpProjectId(): Optional<String> = gcpProjectId.getOptional("gcp_project_id")

        /**
         * IsEKSAPIPrivateLinkDisabled is true when the EKS API is public, limited to LangSmith
         * control-plane egress IPs, instead of PrivateLink.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isEksApiPrivatelinkDisabled(): Optional<Boolean> =
            isEksApiPrivatelinkDisabled.getOptional("is_eks_api_privatelink_disabled")

        /**
         * IsGCPBYOIAMEnabled is true when the customer created the data plane service accounts. It
         * has its own name because AWS has the byoiam object.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isGcpByoiamEnabled(): Optional<Boolean> =
            isGcpByoiamEnabled.getOptional("is_gcp_byoiam_enabled")

        /**
         * IsPublicLoadBalancer is true when the data plane load balancer is internet-facing.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isPublicLoadBalancer(): Optional<Boolean> =
            isPublicLoadBalancer.getOptional("is_public_load_balancer")

        /**
         * IsSandboxesEnabled is whether sandboxes are turned on.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isSandboxesEnabled(): Optional<Boolean> =
            isSandboxesEnabled.getOptional("is_sandboxes_enabled")

        /**
         * LoadBalancerType is the load balancer in front of the data plane ingress.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun loadBalancerType(): Optional<LoadBalancerType> =
            loadBalancerType.getOptional("load_balancer_type")

        /**
         * ProvisionerServiceAccount is the customer service account that the control plane
         * impersonates.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun provisionerServiceAccount(): Optional<String> =
            provisionerServiceAccount.getOptional("provisioner_service_account")

        /**
         * ResourceGroupID is /subscriptions/<subscription ID>/resourceGroups/<name>, the group of
         * the data plane.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun resourceGroupId(): Optional<String> = resourceGroupId.getOptional("resource_group_id")

        /**
         * RoleARN is the customer IAM role that LangSmith assumes to manage the data plane.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun roleArn(): Optional<String> = roleArn.getOptional("role_arn")

        /**
         * TraceStorage is the run and trace store. It is SMITHDB when SmithDB is enabled and serves
         * queries, and CLICKHOUSE otherwise, including for data planes created before this setting
         * existed.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceStorage(): Optional<TraceStorage> = traceStorage.getOptional("trace_storage")

        /**
         * VPCCIDR is the effective AWS VPC, Azure VNet, or GCP VPC network CIDR, including for
         * customer-managed VPCs.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun vpcCidr(): Optional<String> = vpcCidr.getOptional("vpc_cidr")

        /**
         * Returns the raw JSON value of [additionalTags].
         *
         * Unlike [additionalTags], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("additional_tags")
        @ExcludeMissing
        fun _additionalTags(): JsonField<AdditionalTags> = additionalTags

        /**
         * Returns the raw JSON value of [azureEntraTenantId].
         *
         * Unlike [azureEntraTenantId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("azure_entra_tenant_id")
        @ExcludeMissing
        fun _azureEntraTenantId(): JsonField<String> = azureEntraTenantId

        /**
         * Returns the raw JSON value of [byoiam].
         *
         * Unlike [byoiam], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("byoiam") @ExcludeMissing fun _byoiam(): JsonField<Byoiam> = byoiam

        /**
         * Returns the raw JSON value of [byovpc].
         *
         * Unlike [byovpc], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("byovpc") @ExcludeMissing fun _byovpc(): JsonField<Byovpc> = byovpc

        /**
         * Returns the raw JSON value of [cloud].
         *
         * Unlike [cloud], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cloud") @ExcludeMissing fun _cloud(): JsonField<Cloud> = cloud

        /**
         * Returns the raw JSON value of [gcpProjectId].
         *
         * Unlike [gcpProjectId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("gcp_project_id")
        @ExcludeMissing
        fun _gcpProjectId(): JsonField<String> = gcpProjectId

        /**
         * Returns the raw JSON value of [isEksApiPrivatelinkDisabled].
         *
         * Unlike [isEksApiPrivatelinkDisabled], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("is_eks_api_privatelink_disabled")
        @ExcludeMissing
        fun _isEksApiPrivatelinkDisabled(): JsonField<Boolean> = isEksApiPrivatelinkDisabled

        /**
         * Returns the raw JSON value of [isGcpByoiamEnabled].
         *
         * Unlike [isGcpByoiamEnabled], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("is_gcp_byoiam_enabled")
        @ExcludeMissing
        fun _isGcpByoiamEnabled(): JsonField<Boolean> = isGcpByoiamEnabled

        /**
         * Returns the raw JSON value of [isPublicLoadBalancer].
         *
         * Unlike [isPublicLoadBalancer], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("is_public_load_balancer")
        @ExcludeMissing
        fun _isPublicLoadBalancer(): JsonField<Boolean> = isPublicLoadBalancer

        /**
         * Returns the raw JSON value of [isSandboxesEnabled].
         *
         * Unlike [isSandboxesEnabled], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("is_sandboxes_enabled")
        @ExcludeMissing
        fun _isSandboxesEnabled(): JsonField<Boolean> = isSandboxesEnabled

        /**
         * Returns the raw JSON value of [loadBalancerType].
         *
         * Unlike [loadBalancerType], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("load_balancer_type")
        @ExcludeMissing
        fun _loadBalancerType(): JsonField<LoadBalancerType> = loadBalancerType

        /**
         * Returns the raw JSON value of [provisionerServiceAccount].
         *
         * Unlike [provisionerServiceAccount], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("provisioner_service_account")
        @ExcludeMissing
        fun _provisionerServiceAccount(): JsonField<String> = provisionerServiceAccount

        /**
         * Returns the raw JSON value of [resourceGroupId].
         *
         * Unlike [resourceGroupId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("resource_group_id")
        @ExcludeMissing
        fun _resourceGroupId(): JsonField<String> = resourceGroupId

        /**
         * Returns the raw JSON value of [roleArn].
         *
         * Unlike [roleArn], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("role_arn") @ExcludeMissing fun _roleArn(): JsonField<String> = roleArn

        /**
         * Returns the raw JSON value of [traceStorage].
         *
         * Unlike [traceStorage], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("trace_storage")
        @ExcludeMissing
        fun _traceStorage(): JsonField<TraceStorage> = traceStorage

        /**
         * Returns the raw JSON value of [vpcCidr].
         *
         * Unlike [vpcCidr], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("vpc_cidr") @ExcludeMissing fun _vpcCidr(): JsonField<String> = vpcCidr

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

            /** Returns a mutable builder for constructing an instance of [ProvisioningSettings]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ProvisioningSettings]. */
        class Builder internal constructor() {

            private var additionalTags: JsonField<AdditionalTags> = JsonMissing.of()
            private var azureEntraTenantId: JsonField<String> = JsonMissing.of()
            private var byoiam: JsonField<Byoiam> = JsonMissing.of()
            private var byovpc: JsonField<Byovpc> = JsonMissing.of()
            private var cloud: JsonField<Cloud> = JsonMissing.of()
            private var gcpProjectId: JsonField<String> = JsonMissing.of()
            private var isEksApiPrivatelinkDisabled: JsonField<Boolean> = JsonMissing.of()
            private var isGcpByoiamEnabled: JsonField<Boolean> = JsonMissing.of()
            private var isPublicLoadBalancer: JsonField<Boolean> = JsonMissing.of()
            private var isSandboxesEnabled: JsonField<Boolean> = JsonMissing.of()
            private var loadBalancerType: JsonField<LoadBalancerType> = JsonMissing.of()
            private var provisionerServiceAccount: JsonField<String> = JsonMissing.of()
            private var resourceGroupId: JsonField<String> = JsonMissing.of()
            private var roleArn: JsonField<String> = JsonMissing.of()
            private var traceStorage: JsonField<TraceStorage> = JsonMissing.of()
            private var vpcCidr: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(provisioningSettings: ProvisioningSettings) = apply {
                additionalTags = provisioningSettings.additionalTags
                azureEntraTenantId = provisioningSettings.azureEntraTenantId
                byoiam = provisioningSettings.byoiam
                byovpc = provisioningSettings.byovpc
                cloud = provisioningSettings.cloud
                gcpProjectId = provisioningSettings.gcpProjectId
                isEksApiPrivatelinkDisabled = provisioningSettings.isEksApiPrivatelinkDisabled
                isGcpByoiamEnabled = provisioningSettings.isGcpByoiamEnabled
                isPublicLoadBalancer = provisioningSettings.isPublicLoadBalancer
                isSandboxesEnabled = provisioningSettings.isSandboxesEnabled
                loadBalancerType = provisioningSettings.loadBalancerType
                provisionerServiceAccount = provisioningSettings.provisionerServiceAccount
                resourceGroupId = provisioningSettings.resourceGroupId
                roleArn = provisioningSettings.roleArn
                traceStorage = provisioningSettings.traceStorage
                vpcCidr = provisioningSettings.vpcCidr
                additionalProperties = provisioningSettings.additionalProperties.toMutableMap()
            }

            /**
             * AdditionalTags are the customer tags on the cloud resources. GCP data planes have
             * none.
             */
            fun additionalTags(additionalTags: AdditionalTags) =
                additionalTags(JsonField.of(additionalTags))

            /**
             * Sets [Builder.additionalTags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.additionalTags] with a well-typed [AdditionalTags]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun additionalTags(additionalTags: JsonField<AdditionalTags>) = apply {
                this.additionalTags = additionalTags
            }

            /** EntraTenantID is the Microsoft Entra tenant of the resource group. */
            fun azureEntraTenantId(azureEntraTenantId: String) =
                azureEntraTenantId(JsonField.of(azureEntraTenantId))

            /**
             * Sets [Builder.azureEntraTenantId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.azureEntraTenantId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun azureEntraTenantId(azureEntraTenantId: JsonField<String>) = apply {
                this.azureEntraTenantId = azureEntraTenantId
            }

            /** BYOIAM reports customer-managed IAM on AWS and Azure data planes. */
            fun byoiam(byoiam: Byoiam) = byoiam(JsonField.of(byoiam))

            /**
             * Sets [Builder.byoiam] to an arbitrary JSON value.
             *
             * You should usually call [Builder.byoiam] with a well-typed [Byoiam] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun byoiam(byoiam: JsonField<Byoiam>) = apply { this.byoiam = byoiam }

            /** BYOVPC is the existing customer VPC that the data plane uses. */
            fun byovpc(byovpc: Byovpc) = byovpc(JsonField.of(byovpc))

            /**
             * Sets [Builder.byovpc] to an arbitrary JSON value.
             *
             * You should usually call [Builder.byovpc] with a well-typed [Byovpc] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun byovpc(byovpc: JsonField<Byovpc>) = apply { this.byovpc = byovpc }

            /** Cloud is the cloud provider of the data plane: AWS, AZURE or GCP. */
            fun cloud(cloud: Cloud) = cloud(JsonField.of(cloud))

            /**
             * Sets [Builder.cloud] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cloud] with a well-typed [Cloud] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun cloud(cloud: JsonField<Cloud>) = apply { this.cloud = cloud }

            /** ProjectID is the customer project that hosts the data plane. */
            fun gcpProjectId(gcpProjectId: String) = gcpProjectId(JsonField.of(gcpProjectId))

            /**
             * Sets [Builder.gcpProjectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.gcpProjectId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun gcpProjectId(gcpProjectId: JsonField<String>) = apply {
                this.gcpProjectId = gcpProjectId
            }

            /**
             * IsEKSAPIPrivateLinkDisabled is true when the EKS API is public, limited to LangSmith
             * control-plane egress IPs, instead of PrivateLink.
             */
            fun isEksApiPrivatelinkDisabled(isEksApiPrivatelinkDisabled: Boolean) =
                isEksApiPrivatelinkDisabled(JsonField.of(isEksApiPrivatelinkDisabled))

            /**
             * Sets [Builder.isEksApiPrivatelinkDisabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isEksApiPrivatelinkDisabled] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun isEksApiPrivatelinkDisabled(isEksApiPrivatelinkDisabled: JsonField<Boolean>) =
                apply {
                    this.isEksApiPrivatelinkDisabled = isEksApiPrivatelinkDisabled
                }

            /**
             * IsGCPBYOIAMEnabled is true when the customer created the data plane service accounts.
             * It has its own name because AWS has the byoiam object.
             */
            fun isGcpByoiamEnabled(isGcpByoiamEnabled: Boolean) =
                isGcpByoiamEnabled(JsonField.of(isGcpByoiamEnabled))

            /**
             * Sets [Builder.isGcpByoiamEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isGcpByoiamEnabled] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun isGcpByoiamEnabled(isGcpByoiamEnabled: JsonField<Boolean>) = apply {
                this.isGcpByoiamEnabled = isGcpByoiamEnabled
            }

            /**
             * IsPublicLoadBalancer is true when the data plane load balancer is internet-facing.
             */
            fun isPublicLoadBalancer(isPublicLoadBalancer: Boolean) =
                isPublicLoadBalancer(JsonField.of(isPublicLoadBalancer))

            /**
             * Sets [Builder.isPublicLoadBalancer] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isPublicLoadBalancer] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun isPublicLoadBalancer(isPublicLoadBalancer: JsonField<Boolean>) = apply {
                this.isPublicLoadBalancer = isPublicLoadBalancer
            }

            /** IsSandboxesEnabled is whether sandboxes are turned on. */
            fun isSandboxesEnabled(isSandboxesEnabled: Boolean) =
                isSandboxesEnabled(JsonField.of(isSandboxesEnabled))

            /**
             * Sets [Builder.isSandboxesEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isSandboxesEnabled] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun isSandboxesEnabled(isSandboxesEnabled: JsonField<Boolean>) = apply {
                this.isSandboxesEnabled = isSandboxesEnabled
            }

            /** LoadBalancerType is the load balancer in front of the data plane ingress. */
            fun loadBalancerType(loadBalancerType: LoadBalancerType) =
                loadBalancerType(JsonField.of(loadBalancerType))

            /**
             * Sets [Builder.loadBalancerType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.loadBalancerType] with a well-typed
             * [LoadBalancerType] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun loadBalancerType(loadBalancerType: JsonField<LoadBalancerType>) = apply {
                this.loadBalancerType = loadBalancerType
            }

            /**
             * ProvisionerServiceAccount is the customer service account that the control plane
             * impersonates.
             */
            fun provisionerServiceAccount(provisionerServiceAccount: String) =
                provisionerServiceAccount(JsonField.of(provisionerServiceAccount))

            /**
             * Sets [Builder.provisionerServiceAccount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.provisionerServiceAccount] with a well-typed
             * [String] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun provisionerServiceAccount(provisionerServiceAccount: JsonField<String>) = apply {
                this.provisionerServiceAccount = provisionerServiceAccount
            }

            /**
             * ResourceGroupID is /subscriptions/<subscription ID>/resourceGroups/<name>, the group
             * of the data plane.
             */
            fun resourceGroupId(resourceGroupId: String) =
                resourceGroupId(JsonField.of(resourceGroupId))

            /**
             * Sets [Builder.resourceGroupId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resourceGroupId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun resourceGroupId(resourceGroupId: JsonField<String>) = apply {
                this.resourceGroupId = resourceGroupId
            }

            /** RoleARN is the customer IAM role that LangSmith assumes to manage the data plane. */
            fun roleArn(roleArn: String) = roleArn(JsonField.of(roleArn))

            /**
             * Sets [Builder.roleArn] to an arbitrary JSON value.
             *
             * You should usually call [Builder.roleArn] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun roleArn(roleArn: JsonField<String>) = apply { this.roleArn = roleArn }

            /**
             * TraceStorage is the run and trace store. It is SMITHDB when SmithDB is enabled and
             * serves queries, and CLICKHOUSE otherwise, including for data planes created before
             * this setting existed.
             */
            fun traceStorage(traceStorage: TraceStorage) = traceStorage(JsonField.of(traceStorage))

            /**
             * Sets [Builder.traceStorage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceStorage] with a well-typed [TraceStorage] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun traceStorage(traceStorage: JsonField<TraceStorage>) = apply {
                this.traceStorage = traceStorage
            }

            /**
             * VPCCIDR is the effective AWS VPC, Azure VNet, or GCP VPC network CIDR, including for
             * customer-managed VPCs.
             */
            fun vpcCidr(vpcCidr: String) = vpcCidr(JsonField.of(vpcCidr))

            /**
             * Sets [Builder.vpcCidr] to an arbitrary JSON value.
             *
             * You should usually call [Builder.vpcCidr] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun vpcCidr(vpcCidr: JsonField<String>) = apply { this.vpcCidr = vpcCidr }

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
             * Returns an immutable instance of [ProvisioningSettings].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ProvisioningSettings =
                ProvisioningSettings(
                    additionalTags,
                    azureEntraTenantId,
                    byoiam,
                    byovpc,
                    cloud,
                    gcpProjectId,
                    isEksApiPrivatelinkDisabled,
                    isGcpByoiamEnabled,
                    isPublicLoadBalancer,
                    isSandboxesEnabled,
                    loadBalancerType,
                    provisionerServiceAccount,
                    resourceGroupId,
                    roleArn,
                    traceStorage,
                    vpcCidr,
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
        fun validate(): ProvisioningSettings = apply {
            if (validated) {
                return@apply
            }

            additionalTags().ifPresent { it.validate() }
            azureEntraTenantId()
            byoiam().ifPresent { it.validate() }
            byovpc().ifPresent { it.validate() }
            cloud().ifPresent { it.validate() }
            gcpProjectId()
            isEksApiPrivatelinkDisabled()
            isGcpByoiamEnabled()
            isPublicLoadBalancer()
            isSandboxesEnabled()
            loadBalancerType().ifPresent { it.validate() }
            provisionerServiceAccount()
            resourceGroupId()
            roleArn()
            traceStorage().ifPresent { it.validate() }
            vpcCidr()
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
            (additionalTags.asKnown().getOrNull()?.validity() ?: 0) +
                (if (azureEntraTenantId.asKnown().isPresent) 1 else 0) +
                (byoiam.asKnown().getOrNull()?.validity() ?: 0) +
                (byovpc.asKnown().getOrNull()?.validity() ?: 0) +
                (cloud.asKnown().getOrNull()?.validity() ?: 0) +
                (if (gcpProjectId.asKnown().isPresent) 1 else 0) +
                (if (isEksApiPrivatelinkDisabled.asKnown().isPresent) 1 else 0) +
                (if (isGcpByoiamEnabled.asKnown().isPresent) 1 else 0) +
                (if (isPublicLoadBalancer.asKnown().isPresent) 1 else 0) +
                (if (isSandboxesEnabled.asKnown().isPresent) 1 else 0) +
                (loadBalancerType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (provisionerServiceAccount.asKnown().isPresent) 1 else 0) +
                (if (resourceGroupId.asKnown().isPresent) 1 else 0) +
                (if (roleArn.asKnown().isPresent) 1 else 0) +
                (traceStorage.asKnown().getOrNull()?.validity() ?: 0) +
                (if (vpcCidr.asKnown().isPresent) 1 else 0)

        /**
         * AdditionalTags are the customer tags on the cloud resources. GCP data planes have none.
         */
        class AdditionalTags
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

                /** Returns a mutable builder for constructing an instance of [AdditionalTags]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [AdditionalTags]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(additionalTags: AdditionalTags) = apply {
                    additionalProperties = additionalTags.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [AdditionalTags].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): AdditionalTags = AdditionalTags(additionalProperties.toImmutable())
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
            fun validate(): AdditionalTags = apply {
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

                return other is AdditionalTags && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "AdditionalTags{additionalProperties=$additionalProperties}"
        }

        /** BYOIAM reports customer-managed IAM on AWS and Azure data planes. */
        class Byoiam
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val isEnabled: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("is_enabled")
                @ExcludeMissing
                isEnabled: JsonField<Boolean> = JsonMissing.of()
            ) : this(isEnabled, mutableMapOf())

            /**
             * True when the customer created the data plane IAM resources.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun isEnabled(): Optional<Boolean> = isEnabled.getOptional("is_enabled")

            /**
             * Returns the raw JSON value of [isEnabled].
             *
             * Unlike [isEnabled], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("is_enabled")
            @ExcludeMissing
            fun _isEnabled(): JsonField<Boolean> = isEnabled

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

                /** Returns a mutable builder for constructing an instance of [Byoiam]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Byoiam]. */
            class Builder internal constructor() {

                private var isEnabled: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(byoiam: Byoiam) = apply {
                    isEnabled = byoiam.isEnabled
                    additionalProperties = byoiam.additionalProperties.toMutableMap()
                }

                /** True when the customer created the data plane IAM resources. */
                fun isEnabled(isEnabled: Boolean) = isEnabled(JsonField.of(isEnabled))

                /**
                 * Sets [Builder.isEnabled] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isEnabled] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isEnabled(isEnabled: JsonField<Boolean>) = apply { this.isEnabled = isEnabled }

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
                 * Returns an immutable instance of [Byoiam].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Byoiam = Byoiam(isEnabled, additionalProperties.toMutableMap())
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
            fun validate(): Byoiam = apply {
                if (validated) {
                    return@apply
                }

                isEnabled()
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
            internal fun validity(): Int = (if (isEnabled.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Byoiam &&
                    isEnabled == other.isEnabled &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(isEnabled, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Byoiam{isEnabled=$isEnabled, additionalProperties=$additionalProperties}"
        }

        /** BYOVPC is the existing customer VPC that the data plane uses. */
        class Byovpc
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val privateAppSubnetIds: JsonField<List<String>>,
            private val privateDbSubnetIds: JsonField<List<String>>,
            private val publicSubnetIds: JsonField<List<String>>,
            private val vpcId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("private_app_subnet_ids")
                @ExcludeMissing
                privateAppSubnetIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("private_db_subnet_ids")
                @ExcludeMissing
                privateDbSubnetIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("public_subnet_ids")
                @ExcludeMissing
                publicSubnetIds: JsonField<List<String>> = JsonMissing.of(),
                @JsonProperty("vpc_id") @ExcludeMissing vpcId: JsonField<String> = JsonMissing.of(),
            ) : this(
                privateAppSubnetIds,
                privateDbSubnetIds,
                publicSubnetIds,
                vpcId,
                mutableMapOf(),
            )

            /**
             * PrivateAppSubnetIDs are 2 or 3 unique private subnets for application workloads.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun privateAppSubnetIds(): Optional<List<String>> =
                privateAppSubnetIds.getOptional("private_app_subnet_ids")

            /**
             * PrivateDBSubnetIDs are 2 or 3 unique private subnets for databases. They may repeat
             * private_app_subnet_ids.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun privateDbSubnetIds(): Optional<List<String>> =
                privateDbSubnetIds.getOptional("private_db_subnet_ids")

            /**
             * PublicSubnetIDs are up to 3 public subnets for an internet-facing load balancer,
             * required when public_load_balancer is true. They cannot also be private subnets.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun publicSubnetIds(): Optional<List<String>> =
                publicSubnetIds.getOptional("public_subnet_ids")

            /**
             * VPCID is the ID of the existing VPC, for example vpc-0123456789abcdef0.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun vpcId(): Optional<String> = vpcId.getOptional("vpc_id")

            /**
             * Returns the raw JSON value of [privateAppSubnetIds].
             *
             * Unlike [privateAppSubnetIds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("private_app_subnet_ids")
            @ExcludeMissing
            fun _privateAppSubnetIds(): JsonField<List<String>> = privateAppSubnetIds

            /**
             * Returns the raw JSON value of [privateDbSubnetIds].
             *
             * Unlike [privateDbSubnetIds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("private_db_subnet_ids")
            @ExcludeMissing
            fun _privateDbSubnetIds(): JsonField<List<String>> = privateDbSubnetIds

            /**
             * Returns the raw JSON value of [publicSubnetIds].
             *
             * Unlike [publicSubnetIds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("public_subnet_ids")
            @ExcludeMissing
            fun _publicSubnetIds(): JsonField<List<String>> = publicSubnetIds

            /**
             * Returns the raw JSON value of [vpcId].
             *
             * Unlike [vpcId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("vpc_id") @ExcludeMissing fun _vpcId(): JsonField<String> = vpcId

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

                /** Returns a mutable builder for constructing an instance of [Byovpc]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Byovpc]. */
            class Builder internal constructor() {

                private var privateAppSubnetIds: JsonField<MutableList<String>>? = null
                private var privateDbSubnetIds: JsonField<MutableList<String>>? = null
                private var publicSubnetIds: JsonField<MutableList<String>>? = null
                private var vpcId: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(byovpc: Byovpc) = apply {
                    privateAppSubnetIds = byovpc.privateAppSubnetIds.map { it.toMutableList() }
                    privateDbSubnetIds = byovpc.privateDbSubnetIds.map { it.toMutableList() }
                    publicSubnetIds = byovpc.publicSubnetIds.map { it.toMutableList() }
                    vpcId = byovpc.vpcId
                    additionalProperties = byovpc.additionalProperties.toMutableMap()
                }

                /**
                 * PrivateAppSubnetIDs are 2 or 3 unique private subnets for application workloads.
                 */
                fun privateAppSubnetIds(privateAppSubnetIds: List<String>) =
                    privateAppSubnetIds(JsonField.of(privateAppSubnetIds))

                /**
                 * Sets [Builder.privateAppSubnetIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.privateAppSubnetIds] with a well-typed
                 * `List<String>` value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun privateAppSubnetIds(privateAppSubnetIds: JsonField<List<String>>) = apply {
                    this.privateAppSubnetIds = privateAppSubnetIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [privateAppSubnetIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPrivateAppSubnetId(privateAppSubnetId: String) = apply {
                    privateAppSubnetIds =
                        (privateAppSubnetIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("privateAppSubnetIds", it).add(privateAppSubnetId)
                        }
                }

                /**
                 * PrivateDBSubnetIDs are 2 or 3 unique private subnets for databases. They may
                 * repeat private_app_subnet_ids.
                 */
                fun privateDbSubnetIds(privateDbSubnetIds: List<String>) =
                    privateDbSubnetIds(JsonField.of(privateDbSubnetIds))

                /**
                 * Sets [Builder.privateDbSubnetIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.privateDbSubnetIds] with a well-typed
                 * `List<String>` value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun privateDbSubnetIds(privateDbSubnetIds: JsonField<List<String>>) = apply {
                    this.privateDbSubnetIds = privateDbSubnetIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [privateDbSubnetIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPrivateDbSubnetId(privateDbSubnetId: String) = apply {
                    privateDbSubnetIds =
                        (privateDbSubnetIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("privateDbSubnetIds", it).add(privateDbSubnetId)
                        }
                }

                /**
                 * PublicSubnetIDs are up to 3 public subnets for an internet-facing load balancer,
                 * required when public_load_balancer is true. They cannot also be private subnets.
                 */
                fun publicSubnetIds(publicSubnetIds: List<String>) =
                    publicSubnetIds(JsonField.of(publicSubnetIds))

                /**
                 * Sets [Builder.publicSubnetIds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.publicSubnetIds] with a well-typed
                 * `List<String>` value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun publicSubnetIds(publicSubnetIds: JsonField<List<String>>) = apply {
                    this.publicSubnetIds = publicSubnetIds.map { it.toMutableList() }
                }

                /**
                 * Adds a single [String] to [publicSubnetIds].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPublicSubnetId(publicSubnetId: String) = apply {
                    publicSubnetIds =
                        (publicSubnetIds ?: JsonField.of(mutableListOf())).also {
                            checkKnown("publicSubnetIds", it).add(publicSubnetId)
                        }
                }

                /** VPCID is the ID of the existing VPC, for example vpc-0123456789abcdef0. */
                fun vpcId(vpcId: String) = vpcId(JsonField.of(vpcId))

                /**
                 * Sets [Builder.vpcId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.vpcId] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun vpcId(vpcId: JsonField<String>) = apply { this.vpcId = vpcId }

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
                 * Returns an immutable instance of [Byovpc].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Byovpc =
                    Byovpc(
                        (privateAppSubnetIds ?: JsonMissing.of()).map { it.toImmutable() },
                        (privateDbSubnetIds ?: JsonMissing.of()).map { it.toImmutable() },
                        (publicSubnetIds ?: JsonMissing.of()).map { it.toImmutable() },
                        vpcId,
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
            fun validate(): Byovpc = apply {
                if (validated) {
                    return@apply
                }

                privateAppSubnetIds()
                privateDbSubnetIds()
                publicSubnetIds()
                vpcId()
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
                (privateAppSubnetIds.asKnown().getOrNull()?.size ?: 0) +
                    (privateDbSubnetIds.asKnown().getOrNull()?.size ?: 0) +
                    (publicSubnetIds.asKnown().getOrNull()?.size ?: 0) +
                    (if (vpcId.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Byovpc &&
                    privateAppSubnetIds == other.privateAppSubnetIds &&
                    privateDbSubnetIds == other.privateDbSubnetIds &&
                    publicSubnetIds == other.publicSubnetIds &&
                    vpcId == other.vpcId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    privateAppSubnetIds,
                    privateDbSubnetIds,
                    publicSubnetIds,
                    vpcId,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Byovpc{privateAppSubnetIds=$privateAppSubnetIds, privateDbSubnetIds=$privateDbSubnetIds, publicSubnetIds=$publicSubnetIds, vpcId=$vpcId, additionalProperties=$additionalProperties}"
        }

        /** Cloud is the cloud provider of the data plane: AWS, AZURE or GCP. */
        class Cloud @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val AWS = of("AWS")

                @JvmField val AZURE = of("AZURE")

                @JvmField val GCP = of("GCP")

                @JvmStatic fun of(value: String) = Cloud(JsonField.of(value))
            }

            /** An enum containing [Cloud]'s known values. */
            enum class Known {
                AWS,
                AZURE,
                GCP,
            }

            /**
             * An enum containing [Cloud]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Cloud] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AWS,
                AZURE,
                GCP,
                /**
                 * An enum member indicating that [Cloud] was instantiated with an unknown value.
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
                    AWS -> Value.AWS
                    AZURE -> Value.AZURE
                    GCP -> Value.GCP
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
                    AWS -> Known.AWS
                    AZURE -> Known.AZURE
                    GCP -> Known.GCP
                    else -> throw LangChainInvalidDataException("Unknown Cloud: $value")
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
            fun validate(): Cloud = apply {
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

                return other is Cloud && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** LoadBalancerType is the load balancer in front of the data plane ingress. */
        class LoadBalancerType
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

                @JvmField val NLB = of("NLB")

                @JvmField val ALB = of("ALB")

                @JvmStatic fun of(value: String) = LoadBalancerType(JsonField.of(value))
            }

            /** An enum containing [LoadBalancerType]'s known values. */
            enum class Known {
                NLB,
                ALB,
            }

            /**
             * An enum containing [LoadBalancerType]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [LoadBalancerType] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                NLB,
                ALB,
                /**
                 * An enum member indicating that [LoadBalancerType] was instantiated with an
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
                    NLB -> Value.NLB
                    ALB -> Value.ALB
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
                    NLB -> Known.NLB
                    ALB -> Known.ALB
                    else -> throw LangChainInvalidDataException("Unknown LoadBalancerType: $value")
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
            fun validate(): LoadBalancerType = apply {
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

                return other is LoadBalancerType && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * TraceStorage is the run and trace store. It is SMITHDB when SmithDB is enabled and serves
         * queries, and CLICKHOUSE otherwise, including for data planes created before this setting
         * existed.
         */
        class TraceStorage @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val CLICKHOUSE = of("CLICKHOUSE")

                @JvmField val SMITHDB = of("SMITHDB")

                @JvmStatic fun of(value: String) = TraceStorage(JsonField.of(value))
            }

            /** An enum containing [TraceStorage]'s known values. */
            enum class Known {
                CLICKHOUSE,
                SMITHDB,
            }

            /**
             * An enum containing [TraceStorage]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [TraceStorage] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                CLICKHOUSE,
                SMITHDB,
                /**
                 * An enum member indicating that [TraceStorage] was instantiated with an unknown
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
                    CLICKHOUSE -> Value.CLICKHOUSE
                    SMITHDB -> Value.SMITHDB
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
                    CLICKHOUSE -> Known.CLICKHOUSE
                    SMITHDB -> Known.SMITHDB
                    else -> throw LangChainInvalidDataException("Unknown TraceStorage: $value")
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
            fun validate(): TraceStorage = apply {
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

                return other is TraceStorage && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ProvisioningSettings &&
                additionalTags == other.additionalTags &&
                azureEntraTenantId == other.azureEntraTenantId &&
                byoiam == other.byoiam &&
                byovpc == other.byovpc &&
                cloud == other.cloud &&
                gcpProjectId == other.gcpProjectId &&
                isEksApiPrivatelinkDisabled == other.isEksApiPrivatelinkDisabled &&
                isGcpByoiamEnabled == other.isGcpByoiamEnabled &&
                isPublicLoadBalancer == other.isPublicLoadBalancer &&
                isSandboxesEnabled == other.isSandboxesEnabled &&
                loadBalancerType == other.loadBalancerType &&
                provisionerServiceAccount == other.provisionerServiceAccount &&
                resourceGroupId == other.resourceGroupId &&
                roleArn == other.roleArn &&
                traceStorage == other.traceStorage &&
                vpcCidr == other.vpcCidr &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                additionalTags,
                azureEntraTenantId,
                byoiam,
                byovpc,
                cloud,
                gcpProjectId,
                isEksApiPrivatelinkDisabled,
                isGcpByoiamEnabled,
                isPublicLoadBalancer,
                isSandboxesEnabled,
                loadBalancerType,
                provisionerServiceAccount,
                resourceGroupId,
                roleArn,
                traceStorage,
                vpcCidr,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ProvisioningSettings{additionalTags=$additionalTags, azureEntraTenantId=$azureEntraTenantId, byoiam=$byoiam, byovpc=$byovpc, cloud=$cloud, gcpProjectId=$gcpProjectId, isEksApiPrivatelinkDisabled=$isEksApiPrivatelinkDisabled, isGcpByoiamEnabled=$isGcpByoiamEnabled, isPublicLoadBalancer=$isPublicLoadBalancer, isSandboxesEnabled=$isSandboxesEnabled, loadBalancerType=$loadBalancerType, provisionerServiceAccount=$provisionerServiceAccount, resourceGroupId=$resourceGroupId, roleArn=$roleArn, traceStorage=$traceStorage, vpcCidr=$vpcCidr, additionalProperties=$additionalProperties}"
    }

    /**
     * SandboxHosts sizes the pool of hosts that run sandboxes. AWS only; omitted when sandboxes are
     * off.
     */
    class SandboxHosts
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val headroomHosts: JsonField<Long>,
        private val maxHosts: JsonField<Long>,
        private val maxHostsLimit: JsonField<Long>,
        private val minHosts: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("headroom_hosts")
            @ExcludeMissing
            headroomHosts: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("max_hosts") @ExcludeMissing maxHosts: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("max_hosts_limit")
            @ExcludeMissing
            maxHostsLimit: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("min_hosts") @ExcludeMissing minHosts: JsonField<Long> = JsonMissing.of(),
        ) : this(headroomHosts, maxHosts, maxHostsLimit, minHosts, mutableMapOf())

        /**
         * HeadroomHosts is how many empty hosts are kept ready above current need.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun headroomHosts(): Long = headroomHosts.getRequired("headroom_hosts")

        /**
         * MaxHosts is the most sandbox hosts the pool scales up to.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun maxHosts(): Long = maxHosts.getRequired("max_hosts")

        /**
         * MaxHostsLimit is the highest max_hosts this data plane accepts. Contact LangChain to
         * raise it.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun maxHostsLimit(): Long = maxHostsLimit.getRequired("max_hosts_limit")

        /**
         * MinHosts is the fewest sandbox hosts kept running, even when no sandboxes run. Raise it
         * before a large burst so sandboxes start without waiting for new hosts.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun minHosts(): Long = minHosts.getRequired("min_hosts")

        /**
         * Returns the raw JSON value of [headroomHosts].
         *
         * Unlike [headroomHosts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("headroom_hosts")
        @ExcludeMissing
        fun _headroomHosts(): JsonField<Long> = headroomHosts

        /**
         * Returns the raw JSON value of [maxHosts].
         *
         * Unlike [maxHosts], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("max_hosts") @ExcludeMissing fun _maxHosts(): JsonField<Long> = maxHosts

        /**
         * Returns the raw JSON value of [maxHostsLimit].
         *
         * Unlike [maxHostsLimit], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("max_hosts_limit")
        @ExcludeMissing
        fun _maxHostsLimit(): JsonField<Long> = maxHostsLimit

        /**
         * Returns the raw JSON value of [minHosts].
         *
         * Unlike [minHosts], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("min_hosts") @ExcludeMissing fun _minHosts(): JsonField<Long> = minHosts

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
             * Returns a mutable builder for constructing an instance of [SandboxHosts].
             *
             * The following fields are required:
             * ```java
             * .headroomHosts()
             * .maxHosts()
             * .maxHostsLimit()
             * .minHosts()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SandboxHosts]. */
        class Builder internal constructor() {

            private var headroomHosts: JsonField<Long>? = null
            private var maxHosts: JsonField<Long>? = null
            private var maxHostsLimit: JsonField<Long>? = null
            private var minHosts: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sandboxHosts: SandboxHosts) = apply {
                headroomHosts = sandboxHosts.headroomHosts
                maxHosts = sandboxHosts.maxHosts
                maxHostsLimit = sandboxHosts.maxHostsLimit
                minHosts = sandboxHosts.minHosts
                additionalProperties = sandboxHosts.additionalProperties.toMutableMap()
            }

            /** HeadroomHosts is how many empty hosts are kept ready above current need. */
            fun headroomHosts(headroomHosts: Long) = headroomHosts(JsonField.of(headroomHosts))

            /**
             * Sets [Builder.headroomHosts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.headroomHosts] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun headroomHosts(headroomHosts: JsonField<Long>) = apply {
                this.headroomHosts = headroomHosts
            }

            /** MaxHosts is the most sandbox hosts the pool scales up to. */
            fun maxHosts(maxHosts: Long) = maxHosts(JsonField.of(maxHosts))

            /**
             * Sets [Builder.maxHosts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxHosts] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxHosts(maxHosts: JsonField<Long>) = apply { this.maxHosts = maxHosts }

            /**
             * MaxHostsLimit is the highest max_hosts this data plane accepts. Contact LangChain to
             * raise it.
             */
            fun maxHostsLimit(maxHostsLimit: Long) = maxHostsLimit(JsonField.of(maxHostsLimit))

            /**
             * Sets [Builder.maxHostsLimit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.maxHostsLimit] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun maxHostsLimit(maxHostsLimit: JsonField<Long>) = apply {
                this.maxHostsLimit = maxHostsLimit
            }

            /**
             * MinHosts is the fewest sandbox hosts kept running, even when no sandboxes run. Raise
             * it before a large burst so sandboxes start without waiting for new hosts.
             */
            fun minHosts(minHosts: Long) = minHosts(JsonField.of(minHosts))

            /**
             * Sets [Builder.minHosts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.minHosts] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun minHosts(minHosts: JsonField<Long>) = apply { this.minHosts = minHosts }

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
             * Returns an immutable instance of [SandboxHosts].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .headroomHosts()
             * .maxHosts()
             * .maxHostsLimit()
             * .minHosts()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SandboxHosts =
                SandboxHosts(
                    checkRequired("headroomHosts", headroomHosts),
                    checkRequired("maxHosts", maxHosts),
                    checkRequired("maxHostsLimit", maxHostsLimit),
                    checkRequired("minHosts", minHosts),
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
        fun validate(): SandboxHosts = apply {
            if (validated) {
                return@apply
            }

            headroomHosts()
            maxHosts()
            maxHostsLimit()
            minHosts()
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
            (if (headroomHosts.asKnown().isPresent) 1 else 0) +
                (if (maxHosts.asKnown().isPresent) 1 else 0) +
                (if (maxHostsLimit.asKnown().isPresent) 1 else 0) +
                (if (minHosts.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SandboxHosts &&
                headroomHosts == other.headroomHosts &&
                maxHosts == other.maxHosts &&
                maxHostsLimit == other.maxHostsLimit &&
                minHosts == other.minHosts &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(headroomHosts, maxHosts, maxHostsLimit, minHosts, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SandboxHosts{headroomHosts=$headroomHosts, maxHosts=$maxHosts, maxHostsLimit=$maxHostsLimit, minHosts=$minHosts, additionalProperties=$additionalProperties}"
    }

    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val REQUESTED = of("requested")

            @JvmField val PROVISIONING = of("provisioning")

            @JvmField val PROVISIONING_FAILED = of("provisioning_failed")

            @JvmField val ACTIVE = of("active")

            @JvmField val UPDATING = of("updating")

            @JvmField val INACTIVE = of("inactive")

            @JvmField val DEPROVISIONING = of("deprovisioning")

            @JvmField val DELETED = of("deleted")

            @JvmField val REVOKED = of("revoked")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            REQUESTED,
            PROVISIONING,
            PROVISIONING_FAILED,
            ACTIVE,
            UPDATING,
            INACTIVE,
            DEPROVISIONING,
            DELETED,
            REVOKED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            REQUESTED,
            PROVISIONING,
            PROVISIONING_FAILED,
            ACTIVE,
            UPDATING,
            INACTIVE,
            DEPROVISIONING,
            DELETED,
            REVOKED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                REQUESTED -> Value.REQUESTED
                PROVISIONING -> Value.PROVISIONING
                PROVISIONING_FAILED -> Value.PROVISIONING_FAILED
                ACTIVE -> Value.ACTIVE
                UPDATING -> Value.UPDATING
                INACTIVE -> Value.INACTIVE
                DEPROVISIONING -> Value.DEPROVISIONING
                DELETED -> Value.DELETED
                REVOKED -> Value.REVOKED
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
                REQUESTED -> Known.REQUESTED
                PROVISIONING -> Known.PROVISIONING
                PROVISIONING_FAILED -> Known.PROVISIONING_FAILED
                ACTIVE -> Known.ACTIVE
                UPDATING -> Known.UPDATING
                INACTIVE -> Known.INACTIVE
                DEPROVISIONING -> Known.DEPROVISIONING
                DELETED -> Known.DELETED
                REVOKED -> Known.REVOKED
                else -> throw LangChainInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Ttl
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val enabled: JsonField<Boolean>,
        private val longDays: JsonField<Long>,
        private val shortDays: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("long_days") @ExcludeMissing longDays: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("short_days")
            @ExcludeMissing
            shortDays: JsonField<Long> = JsonMissing.of(),
        ) : this(enabled, longDays, shortDays, mutableMapOf())

        /**
         * Enabled is whether blob retention applies.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun enabled(): Boolean = enabled.getRequired("enabled")

        /**
         * LongDays is the long blob retention period in days.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun longDays(): Long = longDays.getRequired("long_days")

        /**
         * ShortDays is the short blob retention period in days.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun shortDays(): Long = shortDays.getRequired("short_days")

        /**
         * Returns the raw JSON value of [enabled].
         *
         * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

        /**
         * Returns the raw JSON value of [longDays].
         *
         * Unlike [longDays], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("long_days") @ExcludeMissing fun _longDays(): JsonField<Long> = longDays

        /**
         * Returns the raw JSON value of [shortDays].
         *
         * Unlike [shortDays], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("short_days") @ExcludeMissing fun _shortDays(): JsonField<Long> = shortDays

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
             * Returns a mutable builder for constructing an instance of [Ttl].
             *
             * The following fields are required:
             * ```java
             * .enabled()
             * .longDays()
             * .shortDays()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Ttl]. */
        class Builder internal constructor() {

            private var enabled: JsonField<Boolean>? = null
            private var longDays: JsonField<Long>? = null
            private var shortDays: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(ttl: Ttl) = apply {
                enabled = ttl.enabled
                longDays = ttl.longDays
                shortDays = ttl.shortDays
                additionalProperties = ttl.additionalProperties.toMutableMap()
            }

            /** Enabled is whether blob retention applies. */
            fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

            /** LongDays is the long blob retention period in days. */
            fun longDays(longDays: Long) = longDays(JsonField.of(longDays))

            /**
             * Sets [Builder.longDays] to an arbitrary JSON value.
             *
             * You should usually call [Builder.longDays] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun longDays(longDays: JsonField<Long>) = apply { this.longDays = longDays }

            /** ShortDays is the short blob retention period in days. */
            fun shortDays(shortDays: Long) = shortDays(JsonField.of(shortDays))

            /**
             * Sets [Builder.shortDays] to an arbitrary JSON value.
             *
             * You should usually call [Builder.shortDays] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun shortDays(shortDays: JsonField<Long>) = apply { this.shortDays = shortDays }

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
             * Returns an immutable instance of [Ttl].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .enabled()
             * .longDays()
             * .shortDays()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Ttl =
                Ttl(
                    checkRequired("enabled", enabled),
                    checkRequired("longDays", longDays),
                    checkRequired("shortDays", shortDays),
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
        fun validate(): Ttl = apply {
            if (validated) {
                return@apply
            }

            enabled()
            longDays()
            shortDays()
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
            (if (enabled.asKnown().isPresent) 1 else 0) +
                (if (longDays.asKnown().isPresent) 1 else 0) +
                (if (shortDays.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Ttl &&
                enabled == other.enabled &&
                longDays == other.longDays &&
                shortDays == other.shortDays &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(enabled, longDays, shortDays, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Ttl{enabled=$enabled, longDays=$longDays, shortDays=$shortDays, additionalProperties=$additionalProperties}"
    }

    class Workspace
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

            /** Returns a mutable builder for constructing an instance of [Workspace]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Workspace]. */
        class Builder internal constructor() {

            private var id: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(workspace: Workspace) = apply {
                id = workspace.id
                name = workspace.name
                additionalProperties = workspace.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Workspace].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Workspace = Workspace(id, name, additionalProperties.toMutableMap())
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
        fun validate(): Workspace = apply {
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

            return other is Workspace &&
                id == other.id &&
                name == other.name &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(id, name, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Workspace{id=$id, name=$name, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DataPlane &&
            id == other.id &&
            apiUrl == other.apiUrl &&
            createdAt == other.createdAt &&
            customDomain == other.customDomain &&
            firewall == other.firewall &&
            fleetOidc == other.fleetOidc &&
            imageRegistry == other.imageRegistry &&
            ingress == other.ingress &&
            maintenanceWindow == other.maintenanceWindow &&
            name == other.name &&
            provisioningSettings == other.provisioningSettings &&
            region == other.region &&
            sandboxHosts == other.sandboxHosts &&
            status == other.status &&
            statusUpdatedAt == other.statusUpdatedAt &&
            ttl == other.ttl &&
            workspaces == other.workspaces &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            apiUrl,
            createdAt,
            customDomain,
            firewall,
            fleetOidc,
            imageRegistry,
            ingress,
            maintenanceWindow,
            name,
            provisioningSettings,
            region,
            sandboxHosts,
            status,
            statusUpdatedAt,
            ttl,
            workspaces,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "DataPlane{id=$id, apiUrl=$apiUrl, createdAt=$createdAt, customDomain=$customDomain, firewall=$firewall, fleetOidc=$fleetOidc, imageRegistry=$imageRegistry, ingress=$ingress, maintenanceWindow=$maintenanceWindow, name=$name, provisioningSettings=$provisioningSettings, region=$region, sandboxHosts=$sandboxHosts, status=$status, statusUpdatedAt=$statusUpdatedAt, ttl=$ttl, workspaces=$workspaces, additionalProperties=$additionalProperties}"
}
