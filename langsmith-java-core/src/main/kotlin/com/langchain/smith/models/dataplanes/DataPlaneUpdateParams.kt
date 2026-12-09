// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.Params
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Update specific settings for a data plane owned by the caller's organization. */
class DataPlaneUpdateParams
private constructor(
    private val id: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

    /**
     * Firewall changes the outbound firewall. AWS only; fails when the firewall is disabled.
     * Omitted fields keep their value.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun firewall(): Optional<Firewall> = body.firewall()

    /**
     * FleetOIDC changes the Fleet OIDC authentication settings. Not supported for GCP data planes.
     * Omitted fields keep their value.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fleetOidc(): Optional<FleetOidc> = body.fleetOidc()

    /**
     * Ingress is supported for AWS and GCP data planes. Ingress replaces the current allowed source
     * CIDR list.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ingress(): Optional<Ingress> = body.ingress()

    /**
     * MaintenanceWindow is a weekly UTC window such as sun:02:00-sun:04:00, starting on the hour.
     * It lasts 2 hours on AWS and GCP, or 4 hours on Azure.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maintenanceWindow(): Optional<String> = body.maintenanceWindow()

    /**
     * SandboxHosts changes the sandbox host pool size. AWS only; fails when sandboxes are off.
     * Omitted fields keep their value.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sandboxHosts(): Optional<SandboxHosts> = body.sandboxHosts()

    /**
     * TTL changes blob retention. Not supported for GCP data planes. Omitted fields keep their
     * value.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ttl(): Optional<Ttl> = body.ttl()

    /**
     * Returns the raw JSON value of [firewall].
     *
     * Unlike [firewall], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _firewall(): JsonField<Firewall> = body._firewall()

    /**
     * Returns the raw JSON value of [fleetOidc].
     *
     * Unlike [fleetOidc], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fleetOidc(): JsonField<FleetOidc> = body._fleetOidc()

    /**
     * Returns the raw JSON value of [ingress].
     *
     * Unlike [ingress], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _ingress(): JsonField<Ingress> = body._ingress()

    /**
     * Returns the raw JSON value of [maintenanceWindow].
     *
     * Unlike [maintenanceWindow], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _maintenanceWindow(): JsonField<String> = body._maintenanceWindow()

    /**
     * Returns the raw JSON value of [sandboxHosts].
     *
     * Unlike [sandboxHosts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sandboxHosts(): JsonField<SandboxHosts> = body._sandboxHosts()

    /**
     * Returns the raw JSON value of [ttl].
     *
     * Unlike [ttl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _ttl(): JsonField<Ttl> = body._ttl()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): DataPlaneUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [DataPlaneUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DataPlaneUpdateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(dataPlaneUpdateParams: DataPlaneUpdateParams) = apply {
            id = dataPlaneUpdateParams.id
            body = dataPlaneUpdateParams.body.toBuilder()
            additionalHeaders = dataPlaneUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = dataPlaneUpdateParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [firewall]
         * - [fleetOidc]
         * - [ingress]
         * - [maintenanceWindow]
         * - [sandboxHosts]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Firewall changes the outbound firewall. AWS only; fails when the firewall is disabled.
         * Omitted fields keep their value.
         */
        fun firewall(firewall: Firewall) = apply { body.firewall(firewall) }

        /**
         * Sets [Builder.firewall] to an arbitrary JSON value.
         *
         * You should usually call [Builder.firewall] with a well-typed [Firewall] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun firewall(firewall: JsonField<Firewall>) = apply { body.firewall(firewall) }

        /**
         * FleetOIDC changes the Fleet OIDC authentication settings. Not supported for GCP data
         * planes. Omitted fields keep their value.
         */
        fun fleetOidc(fleetOidc: FleetOidc) = apply { body.fleetOidc(fleetOidc) }

        /**
         * Sets [Builder.fleetOidc] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fleetOidc] with a well-typed [FleetOidc] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fleetOidc(fleetOidc: JsonField<FleetOidc>) = apply { body.fleetOidc(fleetOidc) }

        /**
         * Ingress is supported for AWS and GCP data planes. Ingress replaces the current allowed
         * source CIDR list.
         */
        fun ingress(ingress: Ingress) = apply { body.ingress(ingress) }

        /**
         * Sets [Builder.ingress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ingress] with a well-typed [Ingress] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ingress(ingress: JsonField<Ingress>) = apply { body.ingress(ingress) }

        /**
         * MaintenanceWindow is a weekly UTC window such as sun:02:00-sun:04:00, starting on the
         * hour. It lasts 2 hours on AWS and GCP, or 4 hours on Azure.
         */
        fun maintenanceWindow(maintenanceWindow: String) = apply {
            body.maintenanceWindow(maintenanceWindow)
        }

        /**
         * Sets [Builder.maintenanceWindow] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maintenanceWindow] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maintenanceWindow(maintenanceWindow: JsonField<String>) = apply {
            body.maintenanceWindow(maintenanceWindow)
        }

        /**
         * SandboxHosts changes the sandbox host pool size. AWS only; fails when sandboxes are off.
         * Omitted fields keep their value.
         */
        fun sandboxHosts(sandboxHosts: SandboxHosts) = apply { body.sandboxHosts(sandboxHosts) }

        /**
         * Sets [Builder.sandboxHosts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandboxHosts] with a well-typed [SandboxHosts] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sandboxHosts(sandboxHosts: JsonField<SandboxHosts>) = apply {
            body.sandboxHosts(sandboxHosts)
        }

        /**
         * TTL changes blob retention. Not supported for GCP data planes. Omitted fields keep their
         * value.
         */
        fun ttl(ttl: Ttl) = apply { body.ttl(ttl) }

        /**
         * Sets [Builder.ttl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ttl] with a well-typed [Ttl] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ttl(ttl: JsonField<Ttl>) = apply { body.ttl(ttl) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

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
         * Returns an immutable instance of [DataPlaneUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): DataPlaneUpdateParams =
            DataPlaneUpdateParams(
                id,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val firewall: JsonField<Firewall>,
        private val fleetOidc: JsonField<FleetOidc>,
        private val ingress: JsonField<Ingress>,
        private val maintenanceWindow: JsonField<String>,
        private val sandboxHosts: JsonField<SandboxHosts>,
        private val ttl: JsonField<Ttl>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("firewall")
            @ExcludeMissing
            firewall: JsonField<Firewall> = JsonMissing.of(),
            @JsonProperty("fleet_oidc")
            @ExcludeMissing
            fleetOidc: JsonField<FleetOidc> = JsonMissing.of(),
            @JsonProperty("ingress") @ExcludeMissing ingress: JsonField<Ingress> = JsonMissing.of(),
            @JsonProperty("maintenance_window")
            @ExcludeMissing
            maintenanceWindow: JsonField<String> = JsonMissing.of(),
            @JsonProperty("sandbox_hosts")
            @ExcludeMissing
            sandboxHosts: JsonField<SandboxHosts> = JsonMissing.of(),
            @JsonProperty("ttl") @ExcludeMissing ttl: JsonField<Ttl> = JsonMissing.of(),
        ) : this(firewall, fleetOidc, ingress, maintenanceWindow, sandboxHosts, ttl, mutableMapOf())

        /**
         * Firewall changes the outbound firewall. AWS only; fails when the firewall is disabled.
         * Omitted fields keep their value.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun firewall(): Optional<Firewall> = firewall.getOptional("firewall")

        /**
         * FleetOIDC changes the Fleet OIDC authentication settings. Not supported for GCP data
         * planes. Omitted fields keep their value.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun fleetOidc(): Optional<FleetOidc> = fleetOidc.getOptional("fleet_oidc")

        /**
         * Ingress is supported for AWS and GCP data planes. Ingress replaces the current allowed
         * source CIDR list.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun ingress(): Optional<Ingress> = ingress.getOptional("ingress")

        /**
         * MaintenanceWindow is a weekly UTC window such as sun:02:00-sun:04:00, starting on the
         * hour. It lasts 2 hours on AWS and GCP, or 4 hours on Azure.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun maintenanceWindow(): Optional<String> =
            maintenanceWindow.getOptional("maintenance_window")

        /**
         * SandboxHosts changes the sandbox host pool size. AWS only; fails when sandboxes are off.
         * Omitted fields keep their value.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sandboxHosts(): Optional<SandboxHosts> = sandboxHosts.getOptional("sandbox_hosts")

        /**
         * TTL changes blob retention. Not supported for GCP data planes. Omitted fields keep their
         * value.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun ttl(): Optional<Ttl> = ttl.getOptional("ttl")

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
        @JsonProperty("fleet_oidc")
        @ExcludeMissing
        fun _fleetOidc(): JsonField<FleetOidc> = fleetOidc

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
         * Returns the raw JSON value of [sandboxHosts].
         *
         * Unlike [sandboxHosts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("sandbox_hosts")
        @ExcludeMissing
        fun _sandboxHosts(): JsonField<SandboxHosts> = sandboxHosts

        /**
         * Returns the raw JSON value of [ttl].
         *
         * Unlike [ttl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ttl") @ExcludeMissing fun _ttl(): JsonField<Ttl> = ttl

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var firewall: JsonField<Firewall> = JsonMissing.of()
            private var fleetOidc: JsonField<FleetOidc> = JsonMissing.of()
            private var ingress: JsonField<Ingress> = JsonMissing.of()
            private var maintenanceWindow: JsonField<String> = JsonMissing.of()
            private var sandboxHosts: JsonField<SandboxHosts> = JsonMissing.of()
            private var ttl: JsonField<Ttl> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                firewall = body.firewall
                fleetOidc = body.fleetOidc
                ingress = body.ingress
                maintenanceWindow = body.maintenanceWindow
                sandboxHosts = body.sandboxHosts
                ttl = body.ttl
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Firewall changes the outbound firewall. AWS only; fails when the firewall is
             * disabled. Omitted fields keep their value.
             */
            fun firewall(firewall: Firewall) = firewall(JsonField.of(firewall))

            /**
             * Sets [Builder.firewall] to an arbitrary JSON value.
             *
             * You should usually call [Builder.firewall] with a well-typed [Firewall] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun firewall(firewall: JsonField<Firewall>) = apply { this.firewall = firewall }

            /**
             * FleetOIDC changes the Fleet OIDC authentication settings. Not supported for GCP data
             * planes. Omitted fields keep their value.
             */
            fun fleetOidc(fleetOidc: FleetOidc) = fleetOidc(JsonField.of(fleetOidc))

            /**
             * Sets [Builder.fleetOidc] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fleetOidc] with a well-typed [FleetOidc] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun fleetOidc(fleetOidc: JsonField<FleetOidc>) = apply { this.fleetOidc = fleetOidc }

            /**
             * Ingress is supported for AWS and GCP data planes. Ingress replaces the current
             * allowed source CIDR list.
             */
            fun ingress(ingress: Ingress) = ingress(JsonField.of(ingress))

            /**
             * Sets [Builder.ingress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ingress] with a well-typed [Ingress] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ingress(ingress: JsonField<Ingress>) = apply { this.ingress = ingress }

            /**
             * MaintenanceWindow is a weekly UTC window such as sun:02:00-sun:04:00, starting on the
             * hour. It lasts 2 hours on AWS and GCP, or 4 hours on Azure.
             */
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

            /**
             * SandboxHosts changes the sandbox host pool size. AWS only; fails when sandboxes are
             * off. Omitted fields keep their value.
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

            /**
             * TTL changes blob retention. Not supported for GCP data planes. Omitted fields keep
             * their value.
             */
            fun ttl(ttl: Ttl) = ttl(JsonField.of(ttl))

            /**
             * Sets [Builder.ttl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ttl] with a well-typed [Ttl] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun ttl(ttl: JsonField<Ttl>) = apply { this.ttl = ttl }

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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    firewall,
                    fleetOidc,
                    ingress,
                    maintenanceWindow,
                    sandboxHosts,
                    ttl,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            firewall().ifPresent { it.validate() }
            fleetOidc().ifPresent { it.validate() }
            ingress().ifPresent { it.validate() }
            maintenanceWindow()
            sandboxHosts().ifPresent { it.validate() }
            ttl().ifPresent { it.validate() }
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
            (firewall.asKnown().getOrNull()?.validity() ?: 0) +
                (fleetOidc.asKnown().getOrNull()?.validity() ?: 0) +
                (ingress.asKnown().getOrNull()?.validity() ?: 0) +
                (if (maintenanceWindow.asKnown().isPresent) 1 else 0) +
                (sandboxHosts.asKnown().getOrNull()?.validity() ?: 0) +
                (ttl.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                firewall == other.firewall &&
                fleetOidc == other.fleetOidc &&
                ingress == other.ingress &&
                maintenanceWindow == other.maintenanceWindow &&
                sandboxHosts == other.sandboxHosts &&
                ttl == other.ttl &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                firewall,
                fleetOidc,
                ingress,
                maintenanceWindow,
                sandboxHosts,
                ttl,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{firewall=$firewall, fleetOidc=$fleetOidc, ingress=$ingress, maintenanceWindow=$maintenanceWindow, sandboxHosts=$sandboxHosts, ttl=$ttl, additionalProperties=$additionalProperties}"
    }

    /**
     * Firewall changes the outbound firewall. AWS only; fails when the firewall is disabled.
     * Omitted fields keep their value.
     */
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
         * AllowHTTP allows outbound plain HTTP in addition to HTTPS. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun allowHttp(): Optional<Boolean> = allowHttp.getOptional("allow_http")

        /**
         * AllowedCidrs replaces the map of IPv4 CIDRs that workloads may reach to their allowed TCP
         * ports: up to 500 CIDRs, each with 1 to 20 unique ports. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun allowedCidrs(): Optional<AllowedCidrs> = allowedCidrs.getOptional("allowed_cidrs")

        /**
         * AllowedDomains replaces the domains that workloads may reach: up to 500 unique lowercase
         * domains, including .aws.langchain-byoc.com. A leading dot also matches subdomains. Keeps
         * its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun allowedDomains(): Optional<List<String>> = allowedDomains.getOptional("allowed_domains")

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

            /** Returns a mutable builder for constructing an instance of [Firewall]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Firewall]. */
        class Builder internal constructor() {

            private var allowHttp: JsonField<Boolean> = JsonMissing.of()
            private var allowedCidrs: JsonField<AllowedCidrs> = JsonMissing.of()
            private var allowedDomains: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(firewall: Firewall) = apply {
                allowHttp = firewall.allowHttp
                allowedCidrs = firewall.allowedCidrs
                allowedDomains = firewall.allowedDomains.map { it.toMutableList() }
                additionalProperties = firewall.additionalProperties.toMutableMap()
            }

            /**
             * AllowHTTP allows outbound plain HTTP in addition to HTTPS. Keeps its value when
             * omitted.
             */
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
             * AllowedCidrs replaces the map of IPv4 CIDRs that workloads may reach to their allowed
             * TCP ports: up to 500 CIDRs, each with 1 to 20 unique ports. Keeps its value when
             * omitted.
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

            /**
             * AllowedDomains replaces the domains that workloads may reach: up to 500 unique
             * lowercase domains, including .aws.langchain-byoc.com. A leading dot also matches
             * subdomains. Keeps its value when omitted.
             */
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
             */
            fun build(): Firewall =
                Firewall(
                    allowHttp,
                    allowedCidrs,
                    (allowedDomains ?: JsonMissing.of()).map { it.toImmutable() },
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
            allowedCidrs().ifPresent { it.validate() }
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
         * AllowedCidrs replaces the map of IPv4 CIDRs that workloads may reach to their allowed TCP
         * ports: up to 500 CIDRs, each with 1 to 20 unique ports. Keeps its value when omitted.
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

    /**
     * FleetOIDC changes the Fleet OIDC authentication settings. Not supported for GCP data planes.
     * Omitted fields keep their value.
     */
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
         * Audience is the audience that tokens must carry. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun audience(): Optional<String> = audience.getOptional("audience")

        /**
         * EmailClaim is the token claim that holds the user email. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun emailClaim(): Optional<String> = emailClaim.getOptional("email_claim")

        /**
         * GroupsClaim is the token claim that holds the user groups. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun groupsClaim(): Optional<String> = groupsClaim.getOptional("groups_claim")

        /**
         * Enabled turns Fleet OIDC on or off. Enabling requires issuer_url and audience, already
         * set or sent here. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isEnabled(): Optional<Boolean> = isEnabled.getOptional("is_enabled")

        /**
         * IssuerURL is the provider's HTTPS issuer URL, without credentials, query or fragment.
         * Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun issuerUrl(): Optional<String> = issuerUrl.getOptional("issuer_url")

        /**
         * Provider is a label for the identity provider. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun provider(): Optional<String> = provider.getOptional("provider")

        /**
         * SubjectClaim is the token claim that identifies the user. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun subjectClaim(): Optional<String> = subjectClaim.getOptional("subject_claim")

        /**
         * TenantClaim is the claim that selects a workspace through tenant_mappings. Required when
         * enabled with mappings. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tenantClaim(): Optional<String> = tenantClaim.getOptional("tenant_claim")

        /**
         * TenantMappings maps tenant claim values to workspace UUIDs, at most 500. Replaces the
         * whole map; an empty object clears it. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tenantMappings(): Optional<TenantMappings> =
            tenantMappings.getOptional("tenant_mappings")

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

            /** Returns a mutable builder for constructing an instance of [FleetOidc]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [FleetOidc]. */
        class Builder internal constructor() {

            private var audience: JsonField<String> = JsonMissing.of()
            private var emailClaim: JsonField<String> = JsonMissing.of()
            private var groupsClaim: JsonField<String> = JsonMissing.of()
            private var isEnabled: JsonField<Boolean> = JsonMissing.of()
            private var issuerUrl: JsonField<String> = JsonMissing.of()
            private var provider: JsonField<String> = JsonMissing.of()
            private var subjectClaim: JsonField<String> = JsonMissing.of()
            private var tenantClaim: JsonField<String> = JsonMissing.of()
            private var tenantMappings: JsonField<TenantMappings> = JsonMissing.of()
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

            /** Audience is the audience that tokens must carry. Keeps its value when omitted. */
            fun audience(audience: String) = audience(JsonField.of(audience))

            /**
             * Sets [Builder.audience] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audience] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audience(audience: JsonField<String>) = apply { this.audience = audience }

            /**
             * EmailClaim is the token claim that holds the user email. Keeps its value when
             * omitted.
             */
            fun emailClaim(emailClaim: String) = emailClaim(JsonField.of(emailClaim))

            /**
             * Sets [Builder.emailClaim] to an arbitrary JSON value.
             *
             * You should usually call [Builder.emailClaim] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun emailClaim(emailClaim: JsonField<String>) = apply { this.emailClaim = emailClaim }

            /**
             * GroupsClaim is the token claim that holds the user groups. Keeps its value when
             * omitted.
             */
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

            /**
             * Enabled turns Fleet OIDC on or off. Enabling requires issuer_url and audience,
             * already set or sent here. Keeps its value when omitted.
             */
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
             * Keeps its value when omitted.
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

            /** Provider is a label for the identity provider. Keeps its value when omitted. */
            fun provider(provider: String) = provider(JsonField.of(provider))

            /**
             * Sets [Builder.provider] to an arbitrary JSON value.
             *
             * You should usually call [Builder.provider] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun provider(provider: JsonField<String>) = apply { this.provider = provider }

            /**
             * SubjectClaim is the token claim that identifies the user. Keeps its value when
             * omitted.
             */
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
             * when enabled with mappings. Keeps its value when omitted.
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

            /**
             * TenantMappings maps tenant claim values to workspace UUIDs, at most 500. Replaces the
             * whole map; an empty object clears it. Keeps its value when omitted.
             */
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
             */
            fun build(): FleetOidc =
                FleetOidc(
                    audience,
                    emailClaim,
                    groupsClaim,
                    isEnabled,
                    issuerUrl,
                    provider,
                    subjectClaim,
                    tenantClaim,
                    tenantMappings,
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
            tenantMappings().ifPresent { it.validate() }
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

        /**
         * TenantMappings maps tenant claim values to workspace UUIDs, at most 500. Replaces the
         * whole map; an empty object clears it. Keeps its value when omitted.
         */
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
     * Ingress is supported for AWS and GCP data planes. Ingress replaces the current allowed source
     * CIDR list.
     */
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

    /**
     * SandboxHosts changes the sandbox host pool size. AWS only; fails when sandboxes are off.
     * Omitted fields keep their value.
     */
    class SandboxHosts
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val headroomHosts: JsonField<Long>,
        private val maxHosts: JsonField<Long>,
        private val minHosts: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("headroom_hosts")
            @ExcludeMissing
            headroomHosts: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("max_hosts") @ExcludeMissing maxHosts: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("min_hosts") @ExcludeMissing minHosts: JsonField<Long> = JsonMissing.of(),
        ) : this(headroomHosts, maxHosts, minHosts, mutableMapOf())

        /**
         * HeadroomHosts is how many empty hosts are kept ready above current need, from 0 to
         * max_hosts. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun headroomHosts(): Optional<Long> = headroomHosts.getOptional("headroom_hosts")

        /**
         * MaxHosts is the most sandbox hosts the pool scales up to, at least min_hosts and at most
         * max_hosts_limit. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun maxHosts(): Optional<Long> = maxHosts.getOptional("max_hosts")

        /**
         * MinHosts is the fewest sandbox hosts kept running, at least 1 and at most max_hosts.
         * Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun minHosts(): Optional<Long> = minHosts.getOptional("min_hosts")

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

            /** Returns a mutable builder for constructing an instance of [SandboxHosts]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SandboxHosts]. */
        class Builder internal constructor() {

            private var headroomHosts: JsonField<Long> = JsonMissing.of()
            private var maxHosts: JsonField<Long> = JsonMissing.of()
            private var minHosts: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sandboxHosts: SandboxHosts) = apply {
                headroomHosts = sandboxHosts.headroomHosts
                maxHosts = sandboxHosts.maxHosts
                minHosts = sandboxHosts.minHosts
                additionalProperties = sandboxHosts.additionalProperties.toMutableMap()
            }

            /**
             * HeadroomHosts is how many empty hosts are kept ready above current need, from 0 to
             * max_hosts. Keeps its value when omitted.
             */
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

            /**
             * MaxHosts is the most sandbox hosts the pool scales up to, at least min_hosts and at
             * most max_hosts_limit. Keeps its value when omitted.
             */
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
             * MinHosts is the fewest sandbox hosts kept running, at least 1 and at most max_hosts.
             * Keeps its value when omitted.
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
             */
            fun build(): SandboxHosts =
                SandboxHosts(headroomHosts, maxHosts, minHosts, additionalProperties.toMutableMap())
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
                (if (minHosts.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SandboxHosts &&
                headroomHosts == other.headroomHosts &&
                maxHosts == other.maxHosts &&
                minHosts == other.minHosts &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(headroomHosts, maxHosts, minHosts, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SandboxHosts{headroomHosts=$headroomHosts, maxHosts=$maxHosts, minHosts=$minHosts, additionalProperties=$additionalProperties}"
    }

    /**
     * TTL changes blob retention. Not supported for GCP data planes. Omitted fields keep their
     * value.
     */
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
         * Enabled turns blob retention on or off. Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun enabled(): Optional<Boolean> = enabled.getOptional("enabled")

        /**
         * LongDays is the long blob retention period in days. Must be greater than zero. Keeps its
         * value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun longDays(): Optional<Long> = longDays.getOptional("long_days")

        /**
         * ShortDays is the short retention in days, greater than zero and at most long_days (the
         * stored value when long_days is omitted). Keeps its value when omitted.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun shortDays(): Optional<Long> = shortDays.getOptional("short_days")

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

            /** Returns a mutable builder for constructing an instance of [Ttl]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Ttl]. */
        class Builder internal constructor() {

            private var enabled: JsonField<Boolean> = JsonMissing.of()
            private var longDays: JsonField<Long> = JsonMissing.of()
            private var shortDays: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(ttl: Ttl) = apply {
                enabled = ttl.enabled
                longDays = ttl.longDays
                shortDays = ttl.shortDays
                additionalProperties = ttl.additionalProperties.toMutableMap()
            }

            /** Enabled turns blob retention on or off. Keeps its value when omitted. */
            fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

            /**
             * LongDays is the long blob retention period in days. Must be greater than zero. Keeps
             * its value when omitted.
             */
            fun longDays(longDays: Long) = longDays(JsonField.of(longDays))

            /**
             * Sets [Builder.longDays] to an arbitrary JSON value.
             *
             * You should usually call [Builder.longDays] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun longDays(longDays: JsonField<Long>) = apply { this.longDays = longDays }

            /**
             * ShortDays is the short retention in days, greater than zero and at most long_days
             * (the stored value when long_days is omitted). Keeps its value when omitted.
             */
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
             */
            fun build(): Ttl =
                Ttl(enabled, longDays, shortDays, additionalProperties.toMutableMap())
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DataPlaneUpdateParams &&
            id == other.id &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(id, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "DataPlaneUpdateParams{id=$id, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
