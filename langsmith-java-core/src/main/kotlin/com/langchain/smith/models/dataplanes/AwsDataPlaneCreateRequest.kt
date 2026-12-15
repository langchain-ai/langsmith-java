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

class AwsDataPlaneCreateRequest
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val name: JsonField<String>,
    private val region: JsonField<String>,
    private val roleArn: JsonField<String>,
    private val additionalTags: JsonField<List<AdditionalTag>>,
    private val byoiam: JsonField<Byoiam>,
    private val byovpc: JsonField<Byovpc>,
    private val customDomain: JsonField<CustomDomain>,
    private val customerManagedKeys: JsonField<CustomerManagedKeys>,
    private val eksApiPrivatelinkDisabled: JsonField<Boolean>,
    private val ingress: JsonField<Ingress>,
    private val isSandboxesEnabled: JsonField<Boolean>,
    private val loadBalancerType: JsonField<LoadBalancerType>,
    private val publicLoadBalancer: JsonField<Boolean>,
    private val tier: JsonField<Tier>,
    private val traceStorage: JsonField<TraceStorage>,
    private val vpcCidr: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("role_arn") @ExcludeMissing roleArn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("additional_tags")
        @ExcludeMissing
        additionalTags: JsonField<List<AdditionalTag>> = JsonMissing.of(),
        @JsonProperty("byoiam") @ExcludeMissing byoiam: JsonField<Byoiam> = JsonMissing.of(),
        @JsonProperty("byovpc") @ExcludeMissing byovpc: JsonField<Byovpc> = JsonMissing.of(),
        @JsonProperty("custom_domain")
        @ExcludeMissing
        customDomain: JsonField<CustomDomain> = JsonMissing.of(),
        @JsonProperty("customer_managed_keys")
        @ExcludeMissing
        customerManagedKeys: JsonField<CustomerManagedKeys> = JsonMissing.of(),
        @JsonProperty("eks_api_privatelink_disabled")
        @ExcludeMissing
        eksApiPrivatelinkDisabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("ingress") @ExcludeMissing ingress: JsonField<Ingress> = JsonMissing.of(),
        @JsonProperty("is_sandboxes_enabled")
        @ExcludeMissing
        isSandboxesEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("load_balancer_type")
        @ExcludeMissing
        loadBalancerType: JsonField<LoadBalancerType> = JsonMissing.of(),
        @JsonProperty("public_load_balancer")
        @ExcludeMissing
        publicLoadBalancer: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("tier") @ExcludeMissing tier: JsonField<Tier> = JsonMissing.of(),
        @JsonProperty("trace_storage")
        @ExcludeMissing
        traceStorage: JsonField<TraceStorage> = JsonMissing.of(),
        @JsonProperty("vpc_cidr") @ExcludeMissing vpcCidr: JsonField<String> = JsonMissing.of(),
    ) : this(
        name,
        region,
        roleArn,
        additionalTags,
        byoiam,
        byovpc,
        customDomain,
        customerManagedKeys,
        eksApiPrivatelinkDisabled,
        ingress,
        isSandboxesEnabled,
        loadBalancerType,
        publicLoadBalancer,
        tier,
        traceStorage,
        vpcCidr,
        mutableMapOf(),
    )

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
     * RoleARN is the customer IAM role that LangSmith assumes to create the data plane:
     * arn:aws:iam::<account ID>:role/<name>.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun roleArn(): String = roleArn.getRequired("role_arn")

    /**
     * AdditionalTags go on every AWS resource that LangSmith creates. At most 40, with unique
     * case-insensitive keys. Reserved keys such as Name, managed_by and aws:* are refused.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun additionalTags(): Optional<List<AdditionalTag>> =
        additionalTags.getOptional("additional_tags")

    /**
     * BYOIAM uses IAM roles from the LangSmith BYOIAM Terraform module instead of roles that
     * LangSmith creates. Off by default.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun byoiam(): Optional<Byoiam> = byoiam.getOptional("byoiam")

    /**
     * BYOVPC deploys into an existing customer VPC instead of creating one. vpc_cidr must then be
     * omitted.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun byovpc(): Optional<Byovpc> = byovpc.getOptional("byovpc")

    /**
     * CustomDomain serves the data plane at a customer hostname. It cannot change after creation.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun customDomain(): Optional<CustomDomain> = customDomain.getOptional("custom_domain")

    /**
     * CustomerManagedKeys encrypts data plane storage with customer-managed KMS keys.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun customerManagedKeys(): Optional<CustomerManagedKeys> =
        customerManagedKeys.getOptional("customer_managed_keys")

    /**
     * Use a public EKS API endpoint restricted to LangSmith control-plane egress IPs instead of
     * creating a managed PrivateLink endpoint service. Defaults to false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun eksApiPrivatelinkDisabled(): Optional<Boolean> =
        eksApiPrivatelinkDisabled.getOptional("eks_api_privatelink_disabled")

    /**
     * Ingress restricts inbound access to the data plane load balancer.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ingress(): Optional<Ingress> = ingress.getOptional("ingress")

    /**
     * SandboxesEnabled turns on sandboxes when the data plane is created. Defaults to false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isSandboxesEnabled(): Optional<Boolean> =
        isSandboxesEnabled.getOptional("is_sandboxes_enabled")

    /**
     * LoadBalancerType is NLB (default) or ALB. Choose ALB to attach your own AWS WAF web ACL.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun loadBalancerType(): Optional<LoadBalancerType> =
        loadBalancerType.getOptional("load_balancer_type")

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
     * Tier selects the initial size and availability of the data plane. DEV is smaller and not
     * highly available. Defaults to PROD. The tier applies only at creation and is not returned
     * when the data plane is read.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tier(): Optional<Tier> = tier.getOptional("tier")

    /**
     * TraceStorage selects the run and trace store. Defaults to SMITHDB.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun traceStorage(): Optional<TraceStorage> = traceStorage.getOptional("trace_storage")

    /**
     * VPCCIDR is the IPv4 range of the network that LangSmith creates: a /16 to /18 inside
     * 10.0.0.0/8, 172.16.0.0/12 or 192.168.0.0/16. Required, except on AWS with byovpc, where it
     * must be omitted. On GCP a /18 must not overlap 192.168.0.0/18.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vpcCidr(): Optional<String> = vpcCidr.getOptional("vpc_cidr")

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
     * Returns the raw JSON value of [roleArn].
     *
     * Unlike [roleArn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("role_arn") @ExcludeMissing fun _roleArn(): JsonField<String> = roleArn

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
     * Returns the raw JSON value of [byovpc].
     *
     * Unlike [byovpc], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("byovpc") @ExcludeMissing fun _byovpc(): JsonField<Byovpc> = byovpc

    /**
     * Returns the raw JSON value of [customDomain].
     *
     * Unlike [customDomain], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("custom_domain")
    @ExcludeMissing
    fun _customDomain(): JsonField<CustomDomain> = customDomain

    /**
     * Returns the raw JSON value of [customerManagedKeys].
     *
     * Unlike [customerManagedKeys], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("customer_managed_keys")
    @ExcludeMissing
    fun _customerManagedKeys(): JsonField<CustomerManagedKeys> = customerManagedKeys

    /**
     * Returns the raw JSON value of [eksApiPrivatelinkDisabled].
     *
     * Unlike [eksApiPrivatelinkDisabled], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("eks_api_privatelink_disabled")
    @ExcludeMissing
    fun _eksApiPrivatelinkDisabled(): JsonField<Boolean> = eksApiPrivatelinkDisabled

    /**
     * Returns the raw JSON value of [ingress].
     *
     * Unlike [ingress], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ingress") @ExcludeMissing fun _ingress(): JsonField<Ingress> = ingress

    /**
     * Returns the raw JSON value of [isSandboxesEnabled].
     *
     * Unlike [isSandboxesEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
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
     * Returns the raw JSON value of [publicLoadBalancer].
     *
     * Unlike [publicLoadBalancer], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("public_load_balancer")
    @ExcludeMissing
    fun _publicLoadBalancer(): JsonField<Boolean> = publicLoadBalancer

    /**
     * Returns the raw JSON value of [tier].
     *
     * Unlike [tier], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tier") @ExcludeMissing fun _tier(): JsonField<Tier> = tier

    /**
     * Returns the raw JSON value of [traceStorage].
     *
     * Unlike [traceStorage], this method doesn't throw if the JSON field has an unexpected type.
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

        /**
         * Returns a mutable builder for constructing an instance of [AwsDataPlaneCreateRequest].
         *
         * The following fields are required:
         * ```java
         * .name()
         * .region()
         * .roleArn()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AwsDataPlaneCreateRequest]. */
    class Builder internal constructor() {

        private var name: JsonField<String>? = null
        private var region: JsonField<String>? = null
        private var roleArn: JsonField<String>? = null
        private var additionalTags: JsonField<MutableList<AdditionalTag>>? = null
        private var byoiam: JsonField<Byoiam> = JsonMissing.of()
        private var byovpc: JsonField<Byovpc> = JsonMissing.of()
        private var customDomain: JsonField<CustomDomain> = JsonMissing.of()
        private var customerManagedKeys: JsonField<CustomerManagedKeys> = JsonMissing.of()
        private var eksApiPrivatelinkDisabled: JsonField<Boolean> = JsonMissing.of()
        private var ingress: JsonField<Ingress> = JsonMissing.of()
        private var isSandboxesEnabled: JsonField<Boolean> = JsonMissing.of()
        private var loadBalancerType: JsonField<LoadBalancerType> = JsonMissing.of()
        private var publicLoadBalancer: JsonField<Boolean> = JsonMissing.of()
        private var tier: JsonField<Tier> = JsonMissing.of()
        private var traceStorage: JsonField<TraceStorage> = JsonMissing.of()
        private var vpcCidr: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest) = apply {
            name = awsDataPlaneCreateRequest.name
            region = awsDataPlaneCreateRequest.region
            roleArn = awsDataPlaneCreateRequest.roleArn
            additionalTags = awsDataPlaneCreateRequest.additionalTags.map { it.toMutableList() }
            byoiam = awsDataPlaneCreateRequest.byoiam
            byovpc = awsDataPlaneCreateRequest.byovpc
            customDomain = awsDataPlaneCreateRequest.customDomain
            customerManagedKeys = awsDataPlaneCreateRequest.customerManagedKeys
            eksApiPrivatelinkDisabled = awsDataPlaneCreateRequest.eksApiPrivatelinkDisabled
            ingress = awsDataPlaneCreateRequest.ingress
            isSandboxesEnabled = awsDataPlaneCreateRequest.isSandboxesEnabled
            loadBalancerType = awsDataPlaneCreateRequest.loadBalancerType
            publicLoadBalancer = awsDataPlaneCreateRequest.publicLoadBalancer
            tier = awsDataPlaneCreateRequest.tier
            traceStorage = awsDataPlaneCreateRequest.traceStorage
            vpcCidr = awsDataPlaneCreateRequest.vpcCidr
            additionalProperties = awsDataPlaneCreateRequest.additionalProperties.toMutableMap()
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
         * RoleARN is the customer IAM role that LangSmith assumes to create the data plane:
         * arn:aws:iam::<account ID>:role/<name>.
         */
        fun roleArn(roleArn: String) = roleArn(JsonField.of(roleArn))

        /**
         * Sets [Builder.roleArn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.roleArn] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun roleArn(roleArn: JsonField<String>) = apply { this.roleArn = roleArn }

        /**
         * AdditionalTags go on every AWS resource that LangSmith creates. At most 40, with unique
         * case-insensitive keys. Reserved keys such as Name, managed_by and aws:* are refused.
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
         * BYOIAM uses IAM roles from the LangSmith BYOIAM Terraform module instead of roles that
         * LangSmith creates. Off by default.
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
         * BYOVPC deploys into an existing customer VPC instead of creating one. vpc_cidr must then
         * be omitted.
         */
        fun byovpc(byovpc: Byovpc) = byovpc(JsonField.of(byovpc))

        /**
         * Sets [Builder.byovpc] to an arbitrary JSON value.
         *
         * You should usually call [Builder.byovpc] with a well-typed [Byovpc] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun byovpc(byovpc: JsonField<Byovpc>) = apply { this.byovpc = byovpc }

        /**
         * CustomDomain serves the data plane at a customer hostname. It cannot change after
         * creation.
         */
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

        /** CustomerManagedKeys encrypts data plane storage with customer-managed KMS keys. */
        fun customerManagedKeys(customerManagedKeys: CustomerManagedKeys) =
            customerManagedKeys(JsonField.of(customerManagedKeys))

        /**
         * Sets [Builder.customerManagedKeys] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customerManagedKeys] with a well-typed
         * [CustomerManagedKeys] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun customerManagedKeys(customerManagedKeys: JsonField<CustomerManagedKeys>) = apply {
            this.customerManagedKeys = customerManagedKeys
        }

        /**
         * Use a public EKS API endpoint restricted to LangSmith control-plane egress IPs instead of
         * creating a managed PrivateLink endpoint service. Defaults to false.
         */
        fun eksApiPrivatelinkDisabled(eksApiPrivatelinkDisabled: Boolean) =
            eksApiPrivatelinkDisabled(JsonField.of(eksApiPrivatelinkDisabled))

        /**
         * Sets [Builder.eksApiPrivatelinkDisabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eksApiPrivatelinkDisabled] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun eksApiPrivatelinkDisabled(eksApiPrivatelinkDisabled: JsonField<Boolean>) = apply {
            this.eksApiPrivatelinkDisabled = eksApiPrivatelinkDisabled
        }

        /** Ingress restricts inbound access to the data plane load balancer. */
        fun ingress(ingress: Ingress) = ingress(JsonField.of(ingress))

        /**
         * Sets [Builder.ingress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ingress] with a well-typed [Ingress] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ingress(ingress: JsonField<Ingress>) = apply { this.ingress = ingress }

        /**
         * SandboxesEnabled turns on sandboxes when the data plane is created. Defaults to false.
         */
        fun isSandboxesEnabled(isSandboxesEnabled: Boolean) =
            isSandboxesEnabled(JsonField.of(isSandboxesEnabled))

        /**
         * Sets [Builder.isSandboxesEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isSandboxesEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isSandboxesEnabled(isSandboxesEnabled: JsonField<Boolean>) = apply {
            this.isSandboxesEnabled = isSandboxesEnabled
        }

        /**
         * LoadBalancerType is NLB (default) or ALB. Choose ALB to attach your own AWS WAF web ACL.
         */
        fun loadBalancerType(loadBalancerType: LoadBalancerType) =
            loadBalancerType(JsonField.of(loadBalancerType))

        /**
         * Sets [Builder.loadBalancerType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.loadBalancerType] with a well-typed [LoadBalancerType]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun loadBalancerType(loadBalancerType: JsonField<LoadBalancerType>) = apply {
            this.loadBalancerType = loadBalancerType
        }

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
         * Tier selects the initial size and availability of the data plane. DEV is smaller and not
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

        /** TraceStorage selects the run and trace store. Defaults to SMITHDB. */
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
         * Returns an immutable instance of [AwsDataPlaneCreateRequest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .name()
         * .region()
         * .roleArn()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AwsDataPlaneCreateRequest =
            AwsDataPlaneCreateRequest(
                checkRequired("name", name),
                checkRequired("region", region),
                checkRequired("roleArn", roleArn),
                (additionalTags ?: JsonMissing.of()).map { it.toImmutable() },
                byoiam,
                byovpc,
                customDomain,
                customerManagedKeys,
                eksApiPrivatelinkDisabled,
                ingress,
                isSandboxesEnabled,
                loadBalancerType,
                publicLoadBalancer,
                tier,
                traceStorage,
                vpcCidr,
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
    fun validate(): AwsDataPlaneCreateRequest = apply {
        if (validated) {
            return@apply
        }

        name()
        region()
        roleArn()
        additionalTags().ifPresent { it.forEach { it.validate() } }
        byoiam().ifPresent { it.validate() }
        byovpc().ifPresent { it.validate() }
        customDomain().ifPresent { it.validate() }
        customerManagedKeys().ifPresent { it.validate() }
        eksApiPrivatelinkDisabled()
        ingress().ifPresent { it.validate() }
        isSandboxesEnabled()
        loadBalancerType().ifPresent { it.validate() }
        publicLoadBalancer()
        tier().ifPresent { it.validate() }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (name.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (if (roleArn.asKnown().isPresent) 1 else 0) +
            (additionalTags.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (byoiam.asKnown().getOrNull()?.validity() ?: 0) +
            (byovpc.asKnown().getOrNull()?.validity() ?: 0) +
            (customDomain.asKnown().getOrNull()?.validity() ?: 0) +
            (customerManagedKeys.asKnown().getOrNull()?.validity() ?: 0) +
            (if (eksApiPrivatelinkDisabled.asKnown().isPresent) 1 else 0) +
            (ingress.asKnown().getOrNull()?.validity() ?: 0) +
            (if (isSandboxesEnabled.asKnown().isPresent) 1 else 0) +
            (loadBalancerType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (publicLoadBalancer.asKnown().isPresent) 1 else 0) +
            (tier.asKnown().getOrNull()?.validity() ?: 0) +
            (traceStorage.asKnown().getOrNull()?.validity() ?: 0) +
            (if (vpcCidr.asKnown().isPresent) 1 else 0)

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
     * BYOIAM uses IAM roles from the LangSmith BYOIAM Terraform module instead of roles that
     * LangSmith creates. Off by default.
     */
    class Byoiam
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val isEnabled: JsonField<Boolean>,
        private val resourceNames: JsonField<ResourceNames>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("is_enabled")
            @ExcludeMissing
            isEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("resource_names")
            @ExcludeMissing
            resourceNames: JsonField<ResourceNames> = JsonMissing.of(),
        ) : this(isEnabled, resourceNames, mutableMapOf())

        /**
         * Use customer-managed IAM roles created by the LangSmith BYOIAM Terraform module.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isEnabled(): Optional<Boolean> = isEnabled.getOptional("is_enabled")

        /**
         * Custom names of the customer-managed IAM resources. Requires is_enabled.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun resourceNames(): Optional<ResourceNames> = resourceNames.getOptional("resource_names")

        /**
         * Returns the raw JSON value of [isEnabled].
         *
         * Unlike [isEnabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_enabled") @ExcludeMissing fun _isEnabled(): JsonField<Boolean> = isEnabled

        /**
         * Returns the raw JSON value of [resourceNames].
         *
         * Unlike [resourceNames], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("resource_names")
        @ExcludeMissing
        fun _resourceNames(): JsonField<ResourceNames> = resourceNames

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
            private var resourceNames: JsonField<ResourceNames> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(byoiam: Byoiam) = apply {
                isEnabled = byoiam.isEnabled
                resourceNames = byoiam.resourceNames
                additionalProperties = byoiam.additionalProperties.toMutableMap()
            }

            /** Use customer-managed IAM roles created by the LangSmith BYOIAM Terraform module. */
            fun isEnabled(isEnabled: Boolean) = isEnabled(JsonField.of(isEnabled))

            /**
             * Sets [Builder.isEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isEnabled] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isEnabled(isEnabled: JsonField<Boolean>) = apply { this.isEnabled = isEnabled }

            /** Custom names of the customer-managed IAM resources. Requires is_enabled. */
            fun resourceNames(resourceNames: ResourceNames) =
                resourceNames(JsonField.of(resourceNames))

            /**
             * Sets [Builder.resourceNames] to an arbitrary JSON value.
             *
             * You should usually call [Builder.resourceNames] with a well-typed [ResourceNames]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun resourceNames(resourceNames: JsonField<ResourceNames>) = apply {
                this.resourceNames = resourceNames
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
             * Returns an immutable instance of [Byoiam].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Byoiam =
                Byoiam(isEnabled, resourceNames, additionalProperties.toMutableMap())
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
            resourceNames().ifPresent { it.validate() }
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
            (if (isEnabled.asKnown().isPresent) 1 else 0) +
                (resourceNames.asKnown().getOrNull()?.validity() ?: 0)

        /** Custom names of the customer-managed IAM resources. Requires is_enabled. */
        class ResourceNames
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val karpenterInstanceProfileName: JsonField<String>,
            private val roleNames: JsonField<RoleNames>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("karpenter_instance_profile_name")
                @ExcludeMissing
                karpenterInstanceProfileName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("role_names")
                @ExcludeMissing
                roleNames: JsonField<RoleNames> = JsonMissing.of(),
            ) : this(karpenterInstanceProfileName, roleNames, mutableMapOf())

            /**
             * Name of the Karpenter node instance profile. Supply the module's
             * karpenter_instance_profile_name output.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun karpenterInstanceProfileName(): Optional<String> =
                karpenterInstanceProfileName.getOptional("karpenter_instance_profile_name")

            /**
             * Role names keyed by role, such as eks-cluster-role. Supply the module's role_names
             * output.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun roleNames(): Optional<RoleNames> = roleNames.getOptional("role_names")

            /**
             * Returns the raw JSON value of [karpenterInstanceProfileName].
             *
             * Unlike [karpenterInstanceProfileName], this method doesn't throw if the JSON field
             * has an unexpected type.
             */
            @JsonProperty("karpenter_instance_profile_name")
            @ExcludeMissing
            fun _karpenterInstanceProfileName(): JsonField<String> = karpenterInstanceProfileName

            /**
             * Returns the raw JSON value of [roleNames].
             *
             * Unlike [roleNames], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("role_names")
            @ExcludeMissing
            fun _roleNames(): JsonField<RoleNames> = roleNames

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

                /** Returns a mutable builder for constructing an instance of [ResourceNames]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ResourceNames]. */
            class Builder internal constructor() {

                private var karpenterInstanceProfileName: JsonField<String> = JsonMissing.of()
                private var roleNames: JsonField<RoleNames> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(resourceNames: ResourceNames) = apply {
                    karpenterInstanceProfileName = resourceNames.karpenterInstanceProfileName
                    roleNames = resourceNames.roleNames
                    additionalProperties = resourceNames.additionalProperties.toMutableMap()
                }

                /**
                 * Name of the Karpenter node instance profile. Supply the module's
                 * karpenter_instance_profile_name output.
                 */
                fun karpenterInstanceProfileName(karpenterInstanceProfileName: String) =
                    karpenterInstanceProfileName(JsonField.of(karpenterInstanceProfileName))

                /**
                 * Sets [Builder.karpenterInstanceProfileName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.karpenterInstanceProfileName] with a well-typed
                 * [String] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun karpenterInstanceProfileName(karpenterInstanceProfileName: JsonField<String>) =
                    apply {
                        this.karpenterInstanceProfileName = karpenterInstanceProfileName
                    }

                /**
                 * Role names keyed by role, such as eks-cluster-role. Supply the module's
                 * role_names output.
                 */
                fun roleNames(roleNames: RoleNames) = roleNames(JsonField.of(roleNames))

                /**
                 * Sets [Builder.roleNames] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.roleNames] with a well-typed [RoleNames] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun roleNames(roleNames: JsonField<RoleNames>) = apply {
                    this.roleNames = roleNames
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
                 * Returns an immutable instance of [ResourceNames].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): ResourceNames =
                    ResourceNames(
                        karpenterInstanceProfileName,
                        roleNames,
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
            fun validate(): ResourceNames = apply {
                if (validated) {
                    return@apply
                }

                karpenterInstanceProfileName()
                roleNames().ifPresent { it.validate() }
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
                (if (karpenterInstanceProfileName.asKnown().isPresent) 1 else 0) +
                    (roleNames.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * Role names keyed by role, such as eks-cluster-role. Supply the module's role_names
             * output.
             */
            class RoleNames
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

                    /** Returns a mutable builder for constructing an instance of [RoleNames]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [RoleNames]. */
                class Builder internal constructor() {

                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(roleNames: RoleNames) = apply {
                        additionalProperties = roleNames.additionalProperties.toMutableMap()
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
                     * Returns an immutable instance of [RoleNames].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): RoleNames = RoleNames(additionalProperties.toImmutable())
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
                fun validate(): RoleNames = apply {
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
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is RoleNames && additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() = "RoleNames{additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ResourceNames &&
                    karpenterInstanceProfileName == other.karpenterInstanceProfileName &&
                    roleNames == other.roleNames &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(karpenterInstanceProfileName, roleNames, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ResourceNames{karpenterInstanceProfileName=$karpenterInstanceProfileName, roleNames=$roleNames, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Byoiam &&
                isEnabled == other.isEnabled &&
                resourceNames == other.resourceNames &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(isEnabled, resourceNames, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Byoiam{isEnabled=$isEnabled, resourceNames=$resourceNames, additionalProperties=$additionalProperties}"
    }

    /**
     * BYOVPC deploys into an existing customer VPC instead of creating one. vpc_cidr must then be
     * omitted.
     */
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
        ) : this(privateAppSubnetIds, privateDbSubnetIds, publicSubnetIds, vpcId, mutableMapOf())

        /**
         * PrivateAppSubnetIDs are 2 or 3 unique private subnets for application workloads.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun privateAppSubnetIds(): Optional<List<String>> =
            privateAppSubnetIds.getOptional("private_app_subnet_ids")

        /**
         * PrivateDBSubnetIDs are 2 or 3 unique private subnets for databases. They may repeat
         * private_app_subnet_ids.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun privateDbSubnetIds(): Optional<List<String>> =
            privateDbSubnetIds.getOptional("private_db_subnet_ids")

        /**
         * PublicSubnetIDs are up to 3 public subnets for an internet-facing load balancer, required
         * when public_load_balancer is true. They cannot also be private subnets.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun publicSubnetIds(): Optional<List<String>> =
            publicSubnetIds.getOptional("public_subnet_ids")

        /**
         * VPCID is the ID of the existing VPC, for example vpc-0123456789abcdef0.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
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
         * Unlike [publicSubnetIds], this method doesn't throw if the JSON field has an unexpected
         * type.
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

            /** PrivateAppSubnetIDs are 2 or 3 unique private subnets for application workloads. */
            fun privateAppSubnetIds(privateAppSubnetIds: List<String>) =
                privateAppSubnetIds(JsonField.of(privateAppSubnetIds))

            /**
             * Sets [Builder.privateAppSubnetIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.privateAppSubnetIds] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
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
             * PrivateDBSubnetIDs are 2 or 3 unique private subnets for databases. They may repeat
             * private_app_subnet_ids.
             */
            fun privateDbSubnetIds(privateDbSubnetIds: List<String>) =
                privateDbSubnetIds(JsonField.of(privateDbSubnetIds))

            /**
             * Sets [Builder.privateDbSubnetIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.privateDbSubnetIds] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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
             * You should usually call [Builder.publicSubnetIds] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws LangChainInvalidDataException if any value type in this object doesn't match its
         *   expected type.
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

    /**
     * CustomDomain serves the data plane at a customer hostname. It cannot change after creation.
     */
    class CustomDomain
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val certificateArn: JsonField<String>,
        private val hostname: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("certificate_arn")
            @ExcludeMissing
            certificateArn: JsonField<String> = JsonMissing.of(),
            @JsonProperty("hostname") @ExcludeMissing hostname: JsonField<String> = JsonMissing.of(),
        ) : this(certificateArn, hostname, mutableMapOf())

        /**
         * CertificateARN is an ISSUED ACM certificate for hostname and *.hostname, in the data
         * plane region and role_arn account, tagged managed_by=langsmith.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun certificateArn(): String = certificateArn.getRequired("certificate_arn")

        /**
         * Hostname, such as langsmith.example.com. Point it and *.hostname at the load balancer.
         * LangSmith creates no public DNS records.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun hostname(): String = hostname.getRequired("hostname")

        /**
         * Returns the raw JSON value of [certificateArn].
         *
         * Unlike [certificateArn], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("certificate_arn")
        @ExcludeMissing
        fun _certificateArn(): JsonField<String> = certificateArn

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

            /**
             * Returns a mutable builder for constructing an instance of [CustomDomain].
             *
             * The following fields are required:
             * ```java
             * .certificateArn()
             * .hostname()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CustomDomain]. */
        class Builder internal constructor() {

            private var certificateArn: JsonField<String>? = null
            private var hostname: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(customDomain: CustomDomain) = apply {
                certificateArn = customDomain.certificateArn
                hostname = customDomain.hostname
                additionalProperties = customDomain.additionalProperties.toMutableMap()
            }

            /**
             * CertificateARN is an ISSUED ACM certificate for hostname and *.hostname, in the data
             * plane region and role_arn account, tagged managed_by=langsmith.
             */
            fun certificateArn(certificateArn: String) =
                certificateArn(JsonField.of(certificateArn))

            /**
             * Sets [Builder.certificateArn] to an arbitrary JSON value.
             *
             * You should usually call [Builder.certificateArn] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun certificateArn(certificateArn: JsonField<String>) = apply {
                this.certificateArn = certificateArn
            }

            /**
             * Hostname, such as langsmith.example.com. Point it and *.hostname at the load
             * balancer. LangSmith creates no public DNS records.
             */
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
             *
             * The following fields are required:
             * ```java
             * .certificateArn()
             * .hostname()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): CustomDomain =
                CustomDomain(
                    checkRequired("certificateArn", certificateArn),
                    checkRequired("hostname", hostname),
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

            certificateArn()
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
            (if (certificateArn.asKnown().isPresent) 1 else 0) +
                (if (hostname.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CustomDomain &&
                certificateArn == other.certificateArn &&
                hostname == other.hostname &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(certificateArn, hostname, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CustomDomain{certificateArn=$certificateArn, hostname=$hostname, additionalProperties=$additionalProperties}"
    }

    /** CustomerManagedKeys encrypts data plane storage with customer-managed KMS keys. */
    class CustomerManagedKeys
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val keyArn: JsonField<String>,
        private val serviceKeyArns: JsonField<ServiceKeyArns>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("key_arn") @ExcludeMissing keyArn: JsonField<String> = JsonMissing.of(),
            @JsonProperty("service_key_arns")
            @ExcludeMissing
            serviceKeyArns: JsonField<ServiceKeyArns> = JsonMissing.of(),
        ) : this(keyArn, serviceKeyArns, mutableMapOf())

        /**
         * KMS key ARN that encrypts S3, EBS, EKS secrets, RDS, ElastiCache, and Secrets Manager
         * secrets. Must be in the data plane region.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun keyArn(): Optional<String> = keyArn.getOptional("key_arn")

        /**
         * KMS key ARNs keyed by service: s3, ebs, eks, rds, elasticache, or secretsmanager. Each
         * overrides key_arn for its service. Without key_arn, services not listed keep AWS-managed
         * encryption.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun serviceKeyArns(): Optional<ServiceKeyArns> =
            serviceKeyArns.getOptional("service_key_arns")

        /**
         * Returns the raw JSON value of [keyArn].
         *
         * Unlike [keyArn], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("key_arn") @ExcludeMissing fun _keyArn(): JsonField<String> = keyArn

        /**
         * Returns the raw JSON value of [serviceKeyArns].
         *
         * Unlike [serviceKeyArns], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("service_key_arns")
        @ExcludeMissing
        fun _serviceKeyArns(): JsonField<ServiceKeyArns> = serviceKeyArns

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

            /** Returns a mutable builder for constructing an instance of [CustomerManagedKeys]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [CustomerManagedKeys]. */
        class Builder internal constructor() {

            private var keyArn: JsonField<String> = JsonMissing.of()
            private var serviceKeyArns: JsonField<ServiceKeyArns> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(customerManagedKeys: CustomerManagedKeys) = apply {
                keyArn = customerManagedKeys.keyArn
                serviceKeyArns = customerManagedKeys.serviceKeyArns
                additionalProperties = customerManagedKeys.additionalProperties.toMutableMap()
            }

            /**
             * KMS key ARN that encrypts S3, EBS, EKS secrets, RDS, ElastiCache, and Secrets Manager
             * secrets. Must be in the data plane region.
             */
            fun keyArn(keyArn: String) = keyArn(JsonField.of(keyArn))

            /**
             * Sets [Builder.keyArn] to an arbitrary JSON value.
             *
             * You should usually call [Builder.keyArn] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun keyArn(keyArn: JsonField<String>) = apply { this.keyArn = keyArn }

            /**
             * KMS key ARNs keyed by service: s3, ebs, eks, rds, elasticache, or secretsmanager.
             * Each overrides key_arn for its service. Without key_arn, services not listed keep
             * AWS-managed encryption.
             */
            fun serviceKeyArns(serviceKeyArns: ServiceKeyArns) =
                serviceKeyArns(JsonField.of(serviceKeyArns))

            /**
             * Sets [Builder.serviceKeyArns] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serviceKeyArns] with a well-typed [ServiceKeyArns]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun serviceKeyArns(serviceKeyArns: JsonField<ServiceKeyArns>) = apply {
                this.serviceKeyArns = serviceKeyArns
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
             * Returns an immutable instance of [CustomerManagedKeys].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): CustomerManagedKeys =
                CustomerManagedKeys(keyArn, serviceKeyArns, additionalProperties.toMutableMap())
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
        fun validate(): CustomerManagedKeys = apply {
            if (validated) {
                return@apply
            }

            keyArn()
            serviceKeyArns().ifPresent { it.validate() }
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
            (if (keyArn.asKnown().isPresent) 1 else 0) +
                (serviceKeyArns.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * KMS key ARNs keyed by service: s3, ebs, eks, rds, elasticache, or secretsmanager. Each
         * overrides key_arn for its service. Without key_arn, services not listed keep AWS-managed
         * encryption.
         */
        class ServiceKeyArns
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

                /** Returns a mutable builder for constructing an instance of [ServiceKeyArns]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ServiceKeyArns]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(serviceKeyArns: ServiceKeyArns) = apply {
                    additionalProperties = serviceKeyArns.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [ServiceKeyArns].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): ServiceKeyArns = ServiceKeyArns(additionalProperties.toImmutable())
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
            fun validate(): ServiceKeyArns = apply {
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

                return other is ServiceKeyArns && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "ServiceKeyArns{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CustomerManagedKeys &&
                keyArn == other.keyArn &&
                serviceKeyArns == other.serviceKeyArns &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(keyArn, serviceKeyArns, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CustomerManagedKeys{keyArn=$keyArn, serviceKeyArns=$serviceKeyArns, additionalProperties=$additionalProperties}"
    }

    /** Ingress restricts inbound access to the data plane load balancer. */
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

    /** LoadBalancerType is NLB (default) or ALB. Choose ALB to attach your own AWS WAF web ACL. */
    class LoadBalancerType @JsonCreator private constructor(private val value: JsonField<String>) :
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
         * An enum containing [LoadBalancerType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [LoadBalancerType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            NLB,
            ALB,
            /**
             * An enum member indicating that [LoadBalancerType] was instantiated with an unknown
             * value.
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
                NLB -> Value.NLB
                ALB -> Value.ALB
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
                NLB -> Known.NLB
                ALB -> Known.ALB
                else -> throw LangChainInvalidDataException("Unknown LoadBalancerType: $value")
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
     * Tier selects the initial size and availability of the data plane. DEV is smaller and not
     * highly available. Defaults to PROD. The tier applies only at creation and is not returned
     * when the data plane is read.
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

    /** TraceStorage selects the run and trace store. Defaults to SMITHDB. */
    class TraceStorage @JsonCreator private constructor(private val value: JsonField<String>) :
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
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CLICKHOUSE,
            SMITHDB,
            /**
             * An enum member indicating that [TraceStorage] was instantiated with an unknown value.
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
                CLICKHOUSE -> Value.CLICKHOUSE
                SMITHDB -> Value.SMITHDB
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
                CLICKHOUSE -> Known.CLICKHOUSE
                SMITHDB -> Known.SMITHDB
                else -> throw LangChainInvalidDataException("Unknown TraceStorage: $value")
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

        return other is AwsDataPlaneCreateRequest &&
            name == other.name &&
            region == other.region &&
            roleArn == other.roleArn &&
            additionalTags == other.additionalTags &&
            byoiam == other.byoiam &&
            byovpc == other.byovpc &&
            customDomain == other.customDomain &&
            customerManagedKeys == other.customerManagedKeys &&
            eksApiPrivatelinkDisabled == other.eksApiPrivatelinkDisabled &&
            ingress == other.ingress &&
            isSandboxesEnabled == other.isSandboxesEnabled &&
            loadBalancerType == other.loadBalancerType &&
            publicLoadBalancer == other.publicLoadBalancer &&
            tier == other.tier &&
            traceStorage == other.traceStorage &&
            vpcCidr == other.vpcCidr &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            name,
            region,
            roleArn,
            additionalTags,
            byoiam,
            byovpc,
            customDomain,
            customerManagedKeys,
            eksApiPrivatelinkDisabled,
            ingress,
            isSandboxesEnabled,
            loadBalancerType,
            publicLoadBalancer,
            tier,
            traceStorage,
            vpcCidr,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AwsDataPlaneCreateRequest{name=$name, region=$region, roleArn=$roleArn, additionalTags=$additionalTags, byoiam=$byoiam, byovpc=$byovpc, customDomain=$customDomain, customerManagedKeys=$customerManagedKeys, eksApiPrivatelinkDisabled=$eksApiPrivatelinkDisabled, ingress=$ingress, isSandboxesEnabled=$isSandboxesEnabled, loadBalancerType=$loadBalancerType, publicLoadBalancer=$publicLoadBalancer, tier=$tier, traceStorage=$traceStorage, vpcCidr=$vpcCidr, additionalProperties=$additionalProperties}"
}
