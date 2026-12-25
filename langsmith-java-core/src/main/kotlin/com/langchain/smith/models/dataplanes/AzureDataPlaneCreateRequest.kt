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

class AzureDataPlaneCreateRequest
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val azureEntraTenantId: JsonField<String>,
    private val name: JsonField<String>,
    private val region: JsonField<String>,
    private val resourceGroupId: JsonField<String>,
    private val vpcCidr: JsonField<String>,
    private val additionalTags: JsonField<List<AdditionalTag>>,
    private val byoiam: JsonField<Byoiam>,
    private val customHostname: JsonField<String>,
    private val privateLink: JsonField<Boolean>,
    private val publicLoadBalancer: JsonField<Boolean>,
    private val sandboxesEnabled: JsonField<Boolean>,
    private val tier: JsonField<Tier>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("azure_entra_tenant_id")
        @ExcludeMissing
        azureEntraTenantId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("resource_group_id")
        @ExcludeMissing
        resourceGroupId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vpc_cidr") @ExcludeMissing vpcCidr: JsonField<String> = JsonMissing.of(),
        @JsonProperty("additional_tags")
        @ExcludeMissing
        additionalTags: JsonField<List<AdditionalTag>> = JsonMissing.of(),
        @JsonProperty("byoiam") @ExcludeMissing byoiam: JsonField<Byoiam> = JsonMissing.of(),
        @JsonProperty("custom_hostname")
        @ExcludeMissing
        customHostname: JsonField<String> = JsonMissing.of(),
        @JsonProperty("private_link")
        @ExcludeMissing
        privateLink: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("public_load_balancer")
        @ExcludeMissing
        publicLoadBalancer: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sandboxes_enabled")
        @ExcludeMissing
        sandboxesEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("tier") @ExcludeMissing tier: JsonField<Tier> = JsonMissing.of(),
    ) : this(
        azureEntraTenantId,
        name,
        region,
        resourceGroupId,
        vpcCidr,
        additionalTags,
        byoiam,
        customHostname,
        privateLink,
        publicLoadBalancer,
        sandboxesEnabled,
        tier,
        mutableMapOf(),
    )

    /**
     * EntraTenantID is the Microsoft Entra tenant of the resource group.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun azureEntraTenantId(): String = azureEntraTenantId.getRequired("azure_entra_tenant_id")

    /**
     * Name is 1 to 24 lowercase letters, digits or hyphens, starting and ending with a letter or
     * digit, not starting with internal, and unique in the organization. On GCP: at most 21
     * characters, starting with a letter.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Region must be a region that this control plane allows. On AWS it needs at least 2
     * availability zones.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun region(): String = region.getRequired("region")

    /**
     * ResourceGroupID is /subscriptions/<subscription ID>/resourceGroups/<name>: the group that the
     * LangSmith BYOC Terraform module created for this data plane. It must contain only the data
     * plane Key Vault. LangSmith deletes the group when the data plane is deleted.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun resourceGroupId(): String = resourceGroupId.getRequired("resource_group_id")

    /**
     * VPCCIDR is the IPv4 range of the network that LangSmith creates: a /16 to /18 inside
     * 10.0.0.0/8, 172.16.0.0/12 or 192.168.0.0/16. Required, except on AWS with byovpc, where it
     * must be omitted. On GCP a /18 must not overlap 192.168.0.0/18.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun vpcCidr(): String = vpcCidr.getRequired("vpc_cidr")

    /**
     * AdditionalTags are added to every Azure resource that LangSmith creates. Azure allows only 15
     * tags on DNS resources, so the limit is 14 plus the managed_by system tag.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun additionalTags(): Optional<List<AdditionalTag>> =
        additionalTags.getOptional("additional_tags")

    /**
     * Use customer-managed identities created by the LangSmith BYOC Terraform module with byo_iam =
     * true. LangSmith then needs no User Access Administrator assignment on the resource group.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun byoiam(): Optional<Byoiam> = byoiam.getOptional("byoiam")

    /**
     * CustomHostname is the data plane hostname, such as langsmith.example.com. Write the
     * certificate chain and the unencrypted PKCS#8 key as one PEM secret, langsmith-tls, in the
     * data plane Key Vault. Point the hostname and *.hostname at the ingress address. LangSmith
     * makes no DNS records and no certificates for it. It cannot change after creation. Omit it for
     * <data plane ID>.<LangSmith BYOC zone>.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun customHostname(): Optional<String> = customHostname.getOptional("custom_hostname")

    /**
     * PrivateLink adds an Azure Private Link Service, so private endpoints in other VNets reach the
     * data plane without peering. Requires a private load balancer. Defaults to false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun privateLink(): Optional<Boolean> = privateLink.getOptional("private_link")

    /**
     * PublicLoadBalancer makes the load balancer internet-facing. Defaults to false. When true on
     * AWS with byovpc, public_subnet_ids is required.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun publicLoadBalancer(): Optional<Boolean> =
        publicLoadBalancer.getOptional("public_load_balancer")

    /**
     * SandboxesEnabled deploys LangSmith sandboxes in the data plane. Defaults to false: an idle
     * sandbox host is one node that runs all the time.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sandboxesEnabled(): Optional<Boolean> = sandboxesEnabled.getOptional("sandboxes_enabled")

    /**
     * Tier selects the initial size and availability of the data plane. PROD adds a zone-redundant
     * PostgreSQL standby where the region supports it. DEV is smaller and not highly available.
     * Defaults to PROD. The tier applies only at creation and is not returned when the data plane
     * is read.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tier(): Optional<Tier> = tier.getOptional("tier")

    /**
     * Returns the raw JSON value of [azureEntraTenantId].
     *
     * Unlike [azureEntraTenantId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("azure_entra_tenant_id")
    @ExcludeMissing
    fun _azureEntraTenantId(): JsonField<String> = azureEntraTenantId

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [region].
     *
     * Unlike [region], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("region") @ExcludeMissing fun _region(): JsonField<String> = region

    /**
     * Returns the raw JSON value of [resourceGroupId].
     *
     * Unlike [resourceGroupId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resource_group_id")
    @ExcludeMissing
    fun _resourceGroupId(): JsonField<String> = resourceGroupId

    /**
     * Returns the raw JSON value of [vpcCidr].
     *
     * Unlike [vpcCidr], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vpc_cidr") @ExcludeMissing fun _vpcCidr(): JsonField<String> = vpcCidr

    /**
     * Returns the raw JSON value of [additionalTags].
     *
     * Unlike [additionalTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("additional_tags")
    @ExcludeMissing
    fun _additionalTags(): JsonField<List<AdditionalTag>> = additionalTags

    /**
     * Returns the raw JSON value of [byoiam].
     *
     * Unlike [byoiam], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("byoiam") @ExcludeMissing fun _byoiam(): JsonField<Byoiam> = byoiam

    /**
     * Returns the raw JSON value of [customHostname].
     *
     * Unlike [customHostname], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("custom_hostname")
    @ExcludeMissing
    fun _customHostname(): JsonField<String> = customHostname

    /**
     * Returns the raw JSON value of [privateLink].
     *
     * Unlike [privateLink], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("private_link")
    @ExcludeMissing
    fun _privateLink(): JsonField<Boolean> = privateLink

    /**
     * Returns the raw JSON value of [publicLoadBalancer].
     *
     * Unlike [publicLoadBalancer], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("public_load_balancer")
    @ExcludeMissing
    fun _publicLoadBalancer(): JsonField<Boolean> = publicLoadBalancer

    /**
     * Returns the raw JSON value of [sandboxesEnabled].
     *
     * Unlike [sandboxesEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("sandboxes_enabled")
    @ExcludeMissing
    fun _sandboxesEnabled(): JsonField<Boolean> = sandboxesEnabled

    /**
     * Returns the raw JSON value of [tier].
     *
     * Unlike [tier], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tier") @ExcludeMissing fun _tier(): JsonField<Tier> = tier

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
         * Returns a mutable builder for constructing an instance of [AzureDataPlaneCreateRequest].
         *
         * The following fields are required:
         * ```java
         * .azureEntraTenantId()
         * .name()
         * .region()
         * .resourceGroupId()
         * .vpcCidr()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AzureDataPlaneCreateRequest]. */
    class Builder internal constructor() {

        private var azureEntraTenantId: JsonField<String>? = null
        private var name: JsonField<String>? = null
        private var region: JsonField<String>? = null
        private var resourceGroupId: JsonField<String>? = null
        private var vpcCidr: JsonField<String>? = null
        private var additionalTags: JsonField<MutableList<AdditionalTag>>? = null
        private var byoiam: JsonField<Byoiam> = JsonMissing.of()
        private var customHostname: JsonField<String> = JsonMissing.of()
        private var privateLink: JsonField<Boolean> = JsonMissing.of()
        private var publicLoadBalancer: JsonField<Boolean> = JsonMissing.of()
        private var sandboxesEnabled: JsonField<Boolean> = JsonMissing.of()
        private var tier: JsonField<Tier> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest) = apply {
            azureEntraTenantId = azureDataPlaneCreateRequest.azureEntraTenantId
            name = azureDataPlaneCreateRequest.name
            region = azureDataPlaneCreateRequest.region
            resourceGroupId = azureDataPlaneCreateRequest.resourceGroupId
            vpcCidr = azureDataPlaneCreateRequest.vpcCidr
            additionalTags = azureDataPlaneCreateRequest.additionalTags.map { it.toMutableList() }
            byoiam = azureDataPlaneCreateRequest.byoiam
            customHostname = azureDataPlaneCreateRequest.customHostname
            privateLink = azureDataPlaneCreateRequest.privateLink
            publicLoadBalancer = azureDataPlaneCreateRequest.publicLoadBalancer
            sandboxesEnabled = azureDataPlaneCreateRequest.sandboxesEnabled
            tier = azureDataPlaneCreateRequest.tier
            additionalProperties = azureDataPlaneCreateRequest.additionalProperties.toMutableMap()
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

        /**
         * Name is 1 to 24 lowercase letters, digits or hyphens, starting and ending with a letter
         * or digit, not starting with internal, and unique in the organization. On GCP: at most 21
         * characters, starting with a letter.
         */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * Region must be a region that this control plane allows. On AWS it needs at least 2
         * availability zones.
         */
        fun region(region: String) = region(JsonField.of(region))

        /**
         * Sets [Builder.region] to an arbitrary JSON value.
         *
         * You should usually call [Builder.region] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun region(region: JsonField<String>) = apply { this.region = region }

        /**
         * ResourceGroupID is /subscriptions/<subscription ID>/resourceGroups/<name>: the group that
         * the LangSmith BYOC Terraform module created for this data plane. It must contain only the
         * data plane Key Vault. LangSmith deletes the group when the data plane is deleted.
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

        /**
         * VPCCIDR is the IPv4 range of the network that LangSmith creates: a /16 to /18 inside
         * 10.0.0.0/8, 172.16.0.0/12 or 192.168.0.0/16. Required, except on AWS with byovpc, where
         * it must be omitted. On GCP a /18 must not overlap 192.168.0.0/18.
         */
        fun vpcCidr(vpcCidr: String) = vpcCidr(JsonField.of(vpcCidr))

        /**
         * Sets [Builder.vpcCidr] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vpcCidr] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun vpcCidr(vpcCidr: JsonField<String>) = apply { this.vpcCidr = vpcCidr }

        /**
         * AdditionalTags are added to every Azure resource that LangSmith creates. Azure allows
         * only 15 tags on DNS resources, so the limit is 14 plus the managed_by system tag.
         */
        fun additionalTags(additionalTags: List<AdditionalTag>) =
            additionalTags(JsonField.of(additionalTags))

        /**
         * Sets [Builder.additionalTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.additionalTags] with a well-typed `List<AdditionalTag>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun additionalTags(additionalTags: JsonField<List<AdditionalTag>>) = apply {
            this.additionalTags = additionalTags.map { it.toMutableList() }
        }

        /**
         * Adds a single [AdditionalTag] to [additionalTags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAdditionalTag(additionalTag: AdditionalTag) = apply {
            additionalTags =
                (additionalTags ?: JsonField.of(mutableListOf())).also {
                    checkKnown("additionalTags", it).add(additionalTag)
                }
        }

        /**
         * Use customer-managed identities created by the LangSmith BYOC Terraform module with
         * byo_iam = true. LangSmith then needs no User Access Administrator assignment on the
         * resource group.
         */
        fun byoiam(byoiam: Byoiam) = byoiam(JsonField.of(byoiam))

        /**
         * Sets [Builder.byoiam] to an arbitrary JSON value.
         *
         * You should usually call [Builder.byoiam] with a well-typed [Byoiam] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun byoiam(byoiam: JsonField<Byoiam>) = apply { this.byoiam = byoiam }

        /**
         * CustomHostname is the data plane hostname, such as langsmith.example.com. Write the
         * certificate chain and the unencrypted PKCS#8 key as one PEM secret, langsmith-tls, in the
         * data plane Key Vault. Point the hostname and *.hostname at the ingress address. LangSmith
         * makes no DNS records and no certificates for it. It cannot change after creation. Omit it
         * for <data plane ID>.<LangSmith BYOC zone>.
         */
        fun customHostname(customHostname: String) = customHostname(JsonField.of(customHostname))

        /**
         * Sets [Builder.customHostname] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customHostname] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun customHostname(customHostname: JsonField<String>) = apply {
            this.customHostname = customHostname
        }

        /**
         * PrivateLink adds an Azure Private Link Service, so private endpoints in other VNets reach
         * the data plane without peering. Requires a private load balancer. Defaults to false.
         */
        fun privateLink(privateLink: Boolean) = privateLink(JsonField.of(privateLink))

        /**
         * Sets [Builder.privateLink] to an arbitrary JSON value.
         *
         * You should usually call [Builder.privateLink] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun privateLink(privateLink: JsonField<Boolean>) = apply { this.privateLink = privateLink }

        /**
         * PublicLoadBalancer makes the load balancer internet-facing. Defaults to false. When true
         * on AWS with byovpc, public_subnet_ids is required.
         */
        fun publicLoadBalancer(publicLoadBalancer: Boolean) =
            publicLoadBalancer(JsonField.of(publicLoadBalancer))

        /**
         * Sets [Builder.publicLoadBalancer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.publicLoadBalancer] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun publicLoadBalancer(publicLoadBalancer: JsonField<Boolean>) = apply {
            this.publicLoadBalancer = publicLoadBalancer
        }

        /**
         * SandboxesEnabled deploys LangSmith sandboxes in the data plane. Defaults to false: an
         * idle sandbox host is one node that runs all the time.
         */
        fun sandboxesEnabled(sandboxesEnabled: Boolean) =
            sandboxesEnabled(JsonField.of(sandboxesEnabled))

        /**
         * Sets [Builder.sandboxesEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandboxesEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sandboxesEnabled(sandboxesEnabled: JsonField<Boolean>) = apply {
            this.sandboxesEnabled = sandboxesEnabled
        }

        /**
         * Tier selects the initial size and availability of the data plane. PROD adds a
         * zone-redundant PostgreSQL standby where the region supports it. DEV is smaller and not
         * highly available. Defaults to PROD. The tier applies only at creation and is not returned
         * when the data plane is read.
         */
        fun tier(tier: Tier) = tier(JsonField.of(tier))

        /**
         * Sets [Builder.tier] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tier] with a well-typed [Tier] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tier(tier: JsonField<Tier>) = apply { this.tier = tier }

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
         * Returns an immutable instance of [AzureDataPlaneCreateRequest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .azureEntraTenantId()
         * .name()
         * .region()
         * .resourceGroupId()
         * .vpcCidr()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AzureDataPlaneCreateRequest =
            AzureDataPlaneCreateRequest(
                checkRequired("azureEntraTenantId", azureEntraTenantId),
                checkRequired("name", name),
                checkRequired("region", region),
                checkRequired("resourceGroupId", resourceGroupId),
                checkRequired("vpcCidr", vpcCidr),
                (additionalTags ?: JsonMissing.of()).map { it.toImmutable() },
                byoiam,
                customHostname,
                privateLink,
                publicLoadBalancer,
                sandboxesEnabled,
                tier,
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
    fun validate(): AzureDataPlaneCreateRequest = apply {
        if (validated) {
            return@apply
        }

        azureEntraTenantId()
        name()
        region()
        resourceGroupId()
        vpcCidr()
        additionalTags().ifPresent { it.forEach { it.validate() } }
        byoiam().ifPresent { it.validate() }
        customHostname()
        privateLink()
        publicLoadBalancer()
        sandboxesEnabled()
        tier().ifPresent { it.validate() }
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
        (if (azureEntraTenantId.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (if (resourceGroupId.asKnown().isPresent) 1 else 0) +
            (if (vpcCidr.asKnown().isPresent) 1 else 0) +
            (additionalTags.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (byoiam.asKnown().getOrNull()?.validity() ?: 0) +
            (if (customHostname.asKnown().isPresent) 1 else 0) +
            (if (privateLink.asKnown().isPresent) 1 else 0) +
            (if (publicLoadBalancer.asKnown().isPresent) 1 else 0) +
            (if (sandboxesEnabled.asKnown().isPresent) 1 else 0) +
            (tier.asKnown().getOrNull()?.validity() ?: 0)

    class AdditionalTag
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val key: JsonField<String>,
        private val value: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("key") @ExcludeMissing key: JsonField<String> = JsonMissing.of(),
            @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of(),
        ) : this(key, value, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun key(): String = key.getRequired("key")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun value(): Optional<String> = value.getOptional("value")

        /**
         * Returns the raw JSON value of [key].
         *
         * Unlike [key], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<String> = key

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

            /**
             * Returns a mutable builder for constructing an instance of [AdditionalTag].
             *
             * The following fields are required:
             * ```java
             * .key()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [AdditionalTag]. */
        class Builder internal constructor() {

            private var key: JsonField<String>? = null
            private var value: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(additionalTag: AdditionalTag) = apply {
                key = additionalTag.key
                value = additionalTag.value
                additionalProperties = additionalTag.additionalProperties.toMutableMap()
            }

            fun key(key: String) = key(JsonField.of(key))

            /**
             * Sets [Builder.key] to an arbitrary JSON value.
             *
             * You should usually call [Builder.key] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun key(key: JsonField<String>) = apply { this.key = key }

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

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AdditionalTag].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .key()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AdditionalTag =
                AdditionalTag(checkRequired("key", key), value, additionalProperties.toMutableMap())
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
        fun validate(): AdditionalTag = apply {
            if (validated) {
                return@apply
            }

            key()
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
            (if (key.asKnown().isPresent) 1 else 0) + (if (value.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AdditionalTag &&
                key == other.key &&
                value == other.value &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(key, value, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AdditionalTag{key=$key, value=$value, additionalProperties=$additionalProperties}"
    }

    /**
     * Use customer-managed identities created by the LangSmith BYOC Terraform module with byo_iam =
     * true. LangSmith then needs no User Access Administrator assignment on the resource group.
     */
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
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isEnabled(): Optional<Boolean> = isEnabled.getOptional("is_enabled")

        /**
         * Returns the raw JSON value of [isEnabled].
         *
         * Unlike [isEnabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_enabled") @ExcludeMissing fun _isEnabled(): JsonField<Boolean> = isEnabled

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
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isEnabled(isEnabled: JsonField<Boolean>) = apply { this.isEnabled = isEnabled }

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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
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
        @JvmSynthetic internal fun validity(): Int = (if (isEnabled.asKnown().isPresent) 1 else 0)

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

    /**
     * Tier selects the initial size and availability of the data plane. PROD adds a zone-redundant
     * PostgreSQL standby where the region supports it. DEV is smaller and not highly available.
     * Defaults to PROD. The tier applies only at creation and is not returned when the data plane
     * is read.
     */
    class Tier @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val PROD = of("PROD")

            @JvmField val DEV = of("DEV")

            @JvmStatic fun of(value: String) = Tier(JsonField.of(value))
        }

        /** An enum containing [Tier]'s known values. */
        enum class Known {
            PROD,
            DEV,
        }

        /**
         * An enum containing [Tier]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Tier] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PROD,
            DEV,
            /** An enum member indicating that [Tier] was instantiated with an unknown value. */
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
                PROD -> Value.PROD
                DEV -> Value.DEV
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
                PROD -> Known.PROD
                DEV -> Known.DEV
                else -> throw LangChainInvalidDataException("Unknown Tier: $value")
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
        fun validate(): Tier = apply {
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

            return other is Tier && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AzureDataPlaneCreateRequest &&
            azureEntraTenantId == other.azureEntraTenantId &&
            name == other.name &&
            region == other.region &&
            resourceGroupId == other.resourceGroupId &&
            vpcCidr == other.vpcCidr &&
            additionalTags == other.additionalTags &&
            byoiam == other.byoiam &&
            customHostname == other.customHostname &&
            privateLink == other.privateLink &&
            publicLoadBalancer == other.publicLoadBalancer &&
            sandboxesEnabled == other.sandboxesEnabled &&
            tier == other.tier &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            azureEntraTenantId,
            name,
            region,
            resourceGroupId,
            vpcCidr,
            additionalTags,
            byoiam,
            customHostname,
            privateLink,
            publicLoadBalancer,
            sandboxesEnabled,
            tier,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AzureDataPlaneCreateRequest{azureEntraTenantId=$azureEntraTenantId, name=$name, region=$region, resourceGroupId=$resourceGroupId, vpcCidr=$vpcCidr, additionalTags=$additionalTags, byoiam=$byoiam, customHostname=$customHostname, privateLink=$privateLink, publicLoadBalancer=$publicLoadBalancer, sandboxesEnabled=$sandboxesEnabled, tier=$tier, additionalProperties=$additionalProperties}"
}
