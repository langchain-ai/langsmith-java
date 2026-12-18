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
import com.langchain.smith.core.checkRequired
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class GcpDataPlaneCreateRequest
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val gcpProjectId: JsonField<String>,
    private val name: JsonField<String>,
    private val provisionerServiceAccount: JsonField<String>,
    private val region: JsonField<String>,
    private val vpcCidr: JsonField<String>,
    private val byoiamEnabled: JsonField<Boolean>,
    private val certificateSecretId: JsonField<String>,
    private val customHostname: JsonField<String>,
    private val imageRegistry: JsonField<ImageRegistry>,
    private val mtuBytes: JsonField<Long>,
    private val publicLoadBalancer: JsonField<Boolean>,
    private val sandboxesEnabled: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("gcp_project_id")
        @ExcludeMissing
        gcpProjectId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("provisioner_service_account")
        @ExcludeMissing
        provisionerServiceAccount: JsonField<String> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vpc_cidr") @ExcludeMissing vpcCidr: JsonField<String> = JsonMissing.of(),
        @JsonProperty("byoiam_enabled")
        @ExcludeMissing
        byoiamEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("certificate_secret_id")
        @ExcludeMissing
        certificateSecretId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("custom_hostname")
        @ExcludeMissing
        customHostname: JsonField<String> = JsonMissing.of(),
        @JsonProperty("image_registry")
        @ExcludeMissing
        imageRegistry: JsonField<ImageRegistry> = JsonMissing.of(),
        @JsonProperty("mtu_bytes") @ExcludeMissing mtuBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("public_load_balancer")
        @ExcludeMissing
        publicLoadBalancer: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("sandboxes_enabled")
        @ExcludeMissing
        sandboxesEnabled: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        gcpProjectId,
        name,
        provisionerServiceAccount,
        region,
        vpcCidr,
        byoiamEnabled,
        certificateSecretId,
        customHostname,
        imageRegistry,
        mtuBytes,
        publicLoadBalancer,
        sandboxesEnabled,
        mutableMapOf(),
    )

    /**
     * ProjectID is the customer project that hosts the data plane.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun gcpProjectId(): String = gcpProjectId.getRequired("gcp_project_id")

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
     * ProvisionerServiceAccount is the customer service account that the control plane impersonates
     * to create the data plane resources. It must be in the project, and its description must be
     * the organization's external ID.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun provisionerServiceAccount(): String =
        provisionerServiceAccount.getRequired("provisioner_service_account")

    /**
     * Region must be a region that this control plane allows. On AWS it needs at least 2
     * availability zones.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun region(): String = region.getRequired("region")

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
     * Use customer-managed service accounts created by the LangSmith GCP BYOC Terraform module with
     * byo_iam = true.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun byoiamEnabled(): Optional<Boolean> = byoiamEnabled.getOptional("byoiam_enabled")

    /**
     * CertificateSecretID is a Secret Manager secret in gcp_project_id, whose ID starts with ls-
     * and is at most 100 characters, with the customer's certificate for custom_hostname and
     * *.custom_hostname: the certificate chain and the unencrypted private key as one PEM. The data
     * plane reads its latest version every hour, so the customer renews it by adding a version. The
     * data plane does not wait for it. Required with custom_hostname. It cannot change after
     * creation.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun certificateSecretId(): Optional<String> =
        certificateSecretId.getOptional("certificate_secret_id")

    /**
     * CustomHostname is the data plane hostname, such as langsmith.example.com. Requires
     * certificate_secret_id. The data plane lists the DNS records to add: the hostname, and
     * *.hostname for scale-to-zero deployments, to the ingress address. LangSmith makes no public
     * DNS records and no certificate for it. It cannot change after creation. Omit it for <data
     * plane ID>.<LangSmith BYOC zone>.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun customHostname(): Optional<String> = customHostname.getOptional("custom_hostname")

    /**
     * ImageRegistry is an Artifact Registry Docker repository in gcp_project_id that LangSmith
     * copies its images into, for the data plane to pull them from. The customer creates it. With
     * byoiam_enabled, the customer also creates the langsmith-image-mirror service account and
     * gives it roles/artifactregistry.writer on the repository; otherwise LangSmith grants that.
     * LangSmith never deletes images from it. Until a rollout first copies the images, the data
     * plane pulls them from LangSmith's registry. Omit it to always pull from LangSmith's registry.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun imageRegistry(): Optional<ImageRegistry> = imageRegistry.getOptional("image_registry")

    /**
     * MTUBytes is the VPC network's MTU, 1300 to 8896, for example 1440 to match a peered network
     * or interconnect. Defaults to GCP's 1460.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mtuBytes(): Optional<Long> = mtuBytes.getOptional("mtu_bytes")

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
     * Deploy LangSmith sandboxes in the data plane. Defaults to false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sandboxesEnabled(): Optional<Boolean> = sandboxesEnabled.getOptional("sandboxes_enabled")

    /**
     * Returns the raw JSON value of [gcpProjectId].
     *
     * Unlike [gcpProjectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("gcp_project_id")
    @ExcludeMissing
    fun _gcpProjectId(): JsonField<String> = gcpProjectId

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
     * Returns the raw JSON value of [region].
     *
     * Unlike [region], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("region") @ExcludeMissing fun _region(): JsonField<String> = region

    /**
     * Returns the raw JSON value of [vpcCidr].
     *
     * Unlike [vpcCidr], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vpc_cidr") @ExcludeMissing fun _vpcCidr(): JsonField<String> = vpcCidr

    /**
     * Returns the raw JSON value of [byoiamEnabled].
     *
     * Unlike [byoiamEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("byoiam_enabled")
    @ExcludeMissing
    fun _byoiamEnabled(): JsonField<Boolean> = byoiamEnabled

    /**
     * Returns the raw JSON value of [certificateSecretId].
     *
     * Unlike [certificateSecretId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("certificate_secret_id")
    @ExcludeMissing
    fun _certificateSecretId(): JsonField<String> = certificateSecretId

    /**
     * Returns the raw JSON value of [customHostname].
     *
     * Unlike [customHostname], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("custom_hostname")
    @ExcludeMissing
    fun _customHostname(): JsonField<String> = customHostname

    /**
     * Returns the raw JSON value of [imageRegistry].
     *
     * Unlike [imageRegistry], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("image_registry")
    @ExcludeMissing
    fun _imageRegistry(): JsonField<ImageRegistry> = imageRegistry

    /**
     * Returns the raw JSON value of [mtuBytes].
     *
     * Unlike [mtuBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mtu_bytes") @ExcludeMissing fun _mtuBytes(): JsonField<Long> = mtuBytes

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
         * Returns a mutable builder for constructing an instance of [GcpDataPlaneCreateRequest].
         *
         * The following fields are required:
         * ```java
         * .gcpProjectId()
         * .name()
         * .provisionerServiceAccount()
         * .region()
         * .vpcCidr()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [GcpDataPlaneCreateRequest]. */
    class Builder internal constructor() {

        private var gcpProjectId: JsonField<String>? = null
        private var name: JsonField<String>? = null
        private var provisionerServiceAccount: JsonField<String>? = null
        private var region: JsonField<String>? = null
        private var vpcCidr: JsonField<String>? = null
        private var byoiamEnabled: JsonField<Boolean> = JsonMissing.of()
        private var certificateSecretId: JsonField<String> = JsonMissing.of()
        private var customHostname: JsonField<String> = JsonMissing.of()
        private var imageRegistry: JsonField<ImageRegistry> = JsonMissing.of()
        private var mtuBytes: JsonField<Long> = JsonMissing.of()
        private var publicLoadBalancer: JsonField<Boolean> = JsonMissing.of()
        private var sandboxesEnabled: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest) = apply {
            gcpProjectId = gcpDataPlaneCreateRequest.gcpProjectId
            name = gcpDataPlaneCreateRequest.name
            provisionerServiceAccount = gcpDataPlaneCreateRequest.provisionerServiceAccount
            region = gcpDataPlaneCreateRequest.region
            vpcCidr = gcpDataPlaneCreateRequest.vpcCidr
            byoiamEnabled = gcpDataPlaneCreateRequest.byoiamEnabled
            certificateSecretId = gcpDataPlaneCreateRequest.certificateSecretId
            customHostname = gcpDataPlaneCreateRequest.customHostname
            imageRegistry = gcpDataPlaneCreateRequest.imageRegistry
            mtuBytes = gcpDataPlaneCreateRequest.mtuBytes
            publicLoadBalancer = gcpDataPlaneCreateRequest.publicLoadBalancer
            sandboxesEnabled = gcpDataPlaneCreateRequest.sandboxesEnabled
            additionalProperties = gcpDataPlaneCreateRequest.additionalProperties.toMutableMap()
        }

        /** ProjectID is the customer project that hosts the data plane. */
        fun gcpProjectId(gcpProjectId: String) = gcpProjectId(JsonField.of(gcpProjectId))

        /**
         * Sets [Builder.gcpProjectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.gcpProjectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun gcpProjectId(gcpProjectId: JsonField<String>) = apply {
            this.gcpProjectId = gcpProjectId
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
         * ProvisionerServiceAccount is the customer service account that the control plane
         * impersonates to create the data plane resources. It must be in the project, and its
         * description must be the organization's external ID.
         */
        fun provisionerServiceAccount(provisionerServiceAccount: String) =
            provisionerServiceAccount(JsonField.of(provisionerServiceAccount))

        /**
         * Sets [Builder.provisionerServiceAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.provisionerServiceAccount] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun provisionerServiceAccount(provisionerServiceAccount: JsonField<String>) = apply {
            this.provisionerServiceAccount = provisionerServiceAccount
        }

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
         * Use customer-managed service accounts created by the LangSmith GCP BYOC Terraform module
         * with byo_iam = true.
         */
        fun byoiamEnabled(byoiamEnabled: Boolean) = byoiamEnabled(JsonField.of(byoiamEnabled))

        /**
         * Sets [Builder.byoiamEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.byoiamEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun byoiamEnabled(byoiamEnabled: JsonField<Boolean>) = apply {
            this.byoiamEnabled = byoiamEnabled
        }

        /**
         * CertificateSecretID is a Secret Manager secret in gcp_project_id, whose ID starts with
         * ls- and is at most 100 characters, with the customer's certificate for custom_hostname
         * and *.custom_hostname: the certificate chain and the unencrypted private key as one PEM.
         * The data plane reads its latest version every hour, so the customer renews it by adding a
         * version. The data plane does not wait for it. Required with custom_hostname. It cannot
         * change after creation.
         */
        fun certificateSecretId(certificateSecretId: String) =
            certificateSecretId(JsonField.of(certificateSecretId))

        /**
         * Sets [Builder.certificateSecretId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.certificateSecretId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun certificateSecretId(certificateSecretId: JsonField<String>) = apply {
            this.certificateSecretId = certificateSecretId
        }

        /**
         * CustomHostname is the data plane hostname, such as langsmith.example.com. Requires
         * certificate_secret_id. The data plane lists the DNS records to add: the hostname, and
         * *.hostname for scale-to-zero deployments, to the ingress address. LangSmith makes no
         * public DNS records and no certificate for it. It cannot change after creation. Omit it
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
         * ImageRegistry is an Artifact Registry Docker repository in gcp_project_id that LangSmith
         * copies its images into, for the data plane to pull them from. The customer creates it.
         * With byoiam_enabled, the customer also creates the langsmith-image-mirror service account
         * and gives it roles/artifactregistry.writer on the repository; otherwise LangSmith grants
         * that. LangSmith never deletes images from it. Until a rollout first copies the images,
         * the data plane pulls them from LangSmith's registry. Omit it to always pull from
         * LangSmith's registry.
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

        /**
         * MTUBytes is the VPC network's MTU, 1300 to 8896, for example 1440 to match a peered
         * network or interconnect. Defaults to GCP's 1460.
         */
        fun mtuBytes(mtuBytes: Long) = mtuBytes(JsonField.of(mtuBytes))

        /**
         * Sets [Builder.mtuBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mtuBytes] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun mtuBytes(mtuBytes: JsonField<Long>) = apply { this.mtuBytes = mtuBytes }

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

        /** Deploy LangSmith sandboxes in the data plane. Defaults to false. */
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
         * Returns an immutable instance of [GcpDataPlaneCreateRequest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .gcpProjectId()
         * .name()
         * .provisionerServiceAccount()
         * .region()
         * .vpcCidr()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): GcpDataPlaneCreateRequest =
            GcpDataPlaneCreateRequest(
                checkRequired("gcpProjectId", gcpProjectId),
                checkRequired("name", name),
                checkRequired("provisionerServiceAccount", provisionerServiceAccount),
                checkRequired("region", region),
                checkRequired("vpcCidr", vpcCidr),
                byoiamEnabled,
                certificateSecretId,
                customHostname,
                imageRegistry,
                mtuBytes,
                publicLoadBalancer,
                sandboxesEnabled,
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
    fun validate(): GcpDataPlaneCreateRequest = apply {
        if (validated) {
            return@apply
        }

        gcpProjectId()
        name()
        provisionerServiceAccount()
        region()
        vpcCidr()
        byoiamEnabled()
        certificateSecretId()
        customHostname()
        imageRegistry().ifPresent { it.validate() }
        mtuBytes()
        publicLoadBalancer()
        sandboxesEnabled()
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
        (if (gcpProjectId.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (provisionerServiceAccount.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (if (vpcCidr.asKnown().isPresent) 1 else 0) +
            (if (byoiamEnabled.asKnown().isPresent) 1 else 0) +
            (if (certificateSecretId.asKnown().isPresent) 1 else 0) +
            (if (customHostname.asKnown().isPresent) 1 else 0) +
            (imageRegistry.asKnown().getOrNull()?.validity() ?: 0) +
            (if (mtuBytes.asKnown().isPresent) 1 else 0) +
            (if (publicLoadBalancer.asKnown().isPresent) 1 else 0) +
            (if (sandboxesEnabled.asKnown().isPresent) 1 else 0)

    /**
     * ImageRegistry is an Artifact Registry Docker repository in gcp_project_id that LangSmith
     * copies its images into, for the data plane to pull them from. The customer creates it. With
     * byoiam_enabled, the customer also creates the langsmith-image-mirror service account and
     * gives it roles/artifactregistry.writer on the repository; otherwise LangSmith grants that.
     * LangSmith never deletes images from it. Until a rollout first copies the images, the data
     * plane pulls them from LangSmith's registry. Omit it to always pull from LangSmith's registry.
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GcpDataPlaneCreateRequest &&
            gcpProjectId == other.gcpProjectId &&
            name == other.name &&
            provisionerServiceAccount == other.provisionerServiceAccount &&
            region == other.region &&
            vpcCidr == other.vpcCidr &&
            byoiamEnabled == other.byoiamEnabled &&
            certificateSecretId == other.certificateSecretId &&
            customHostname == other.customHostname &&
            imageRegistry == other.imageRegistry &&
            mtuBytes == other.mtuBytes &&
            publicLoadBalancer == other.publicLoadBalancer &&
            sandboxesEnabled == other.sandboxesEnabled &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            gcpProjectId,
            name,
            provisionerServiceAccount,
            region,
            vpcCidr,
            byoiamEnabled,
            certificateSecretId,
            customHostname,
            imageRegistry,
            mtuBytes,
            publicLoadBalancer,
            sandboxesEnabled,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "GcpDataPlaneCreateRequest{gcpProjectId=$gcpProjectId, name=$name, provisionerServiceAccount=$provisionerServiceAccount, region=$region, vpcCidr=$vpcCidr, byoiamEnabled=$byoiamEnabled, certificateSecretId=$certificateSecretId, customHostname=$customHostname, imageRegistry=$imageRegistry, mtuBytes=$mtuBytes, publicLoadBalancer=$publicLoadBalancer, sandboxesEnabled=$sandboxesEnabled, additionalProperties=$additionalProperties}"
}
