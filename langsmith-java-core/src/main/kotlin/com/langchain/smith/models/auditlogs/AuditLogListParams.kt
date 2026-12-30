// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.auditlogs

import com.fasterxml.jackson.annotation.JsonCreator
import com.langchain.smith.core.Enum
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.Params
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Retrieve audit log records for the authenticated user's organization in OCSF format.
 *
 * Requires both start_time and end_time parameters to filter logs within a date range. Returns the
 * newest logs first. A page carries next_cursor, which is the value to send back as cursor for the
 * next page, and null once the last page has been read.
 *
 * Returns results in OCSF API Activity (Class UID: 6003) format, which is compatible with security
 * monitoring and SIEM tools. Reference: https://schema.ocsf.io/1.7.0/classes/api_activity
 */
class AuditLogListParams
private constructor(
    private val endTime: OffsetDateTime,
    private val startTime: OffsetDateTime,
    private val actorApiKeyIds: List<String>?,
    private val actorLsUserIds: List<String>?,
    private val cursor: String?,
    private val limit: Long?,
    private val operations: List<Operation>?,
    private val pageSize: Long?,
    private val resourceIds: List<String>?,
    private val workspaceId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** End datetime (inclusive) in ISO 8601 format */
    fun endTime(): OffsetDateTime = endTime

    /** Start datetime (inclusive) in ISO 8601 format */
    fun startTime(): OffsetDateTime = startTime

    /** Filter by API key actor (api_key_id). */
    fun actorApiKeyIds(): Optional<List<String>> = Optional.ofNullable(actorApiKeyIds)

    /** Filter by human actor (ls_user_id). */
    fun actorLsUserIds(): Optional<List<String>> = Optional.ofNullable(actorLsUserIds)

    /** The next_cursor value from the previous page. */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /** Number of audit logs per page when page_size is omitted. Replaced by page_size. */
    @Deprecated("deprecated") fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /** Filter by operation names. If omitted, all operations are returned. */
    fun operations(): Optional<List<Operation>> = Optional.ofNullable(operations)

    /**
     * Number of audit logs per page, 1 to 100. When omitted, limit is used, which defaults to 10.
     */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Filter by resource ID. Matches if any resource ID is present on the log. */
    fun resourceIds(): Optional<List<String>> = Optional.ofNullable(resourceIds)

    /** Filter by workspace ID */
    fun workspaceId(): Optional<String> = Optional.ofNullable(workspaceId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AuditLogListParams].
         *
         * The following fields are required:
         * ```java
         * .endTime()
         * .startTime()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AuditLogListParams]. */
    class Builder internal constructor() {

        private var endTime: OffsetDateTime? = null
        private var startTime: OffsetDateTime? = null
        private var actorApiKeyIds: MutableList<String>? = null
        private var actorLsUserIds: MutableList<String>? = null
        private var cursor: String? = null
        private var limit: Long? = null
        private var operations: MutableList<Operation>? = null
        private var pageSize: Long? = null
        private var resourceIds: MutableList<String>? = null
        private var workspaceId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(auditLogListParams: AuditLogListParams) = apply {
            endTime = auditLogListParams.endTime
            startTime = auditLogListParams.startTime
            actorApiKeyIds = auditLogListParams.actorApiKeyIds?.toMutableList()
            actorLsUserIds = auditLogListParams.actorLsUserIds?.toMutableList()
            cursor = auditLogListParams.cursor
            limit = auditLogListParams.limit
            operations = auditLogListParams.operations?.toMutableList()
            pageSize = auditLogListParams.pageSize
            resourceIds = auditLogListParams.resourceIds?.toMutableList()
            workspaceId = auditLogListParams.workspaceId
            additionalHeaders = auditLogListParams.additionalHeaders.toBuilder()
            additionalQueryParams = auditLogListParams.additionalQueryParams.toBuilder()
        }

        /** End datetime (inclusive) in ISO 8601 format */
        fun endTime(endTime: OffsetDateTime) = apply { this.endTime = endTime }

        /** Start datetime (inclusive) in ISO 8601 format */
        fun startTime(startTime: OffsetDateTime) = apply { this.startTime = startTime }

        /** Filter by API key actor (api_key_id). */
        fun actorApiKeyIds(actorApiKeyIds: List<String>?) = apply {
            this.actorApiKeyIds = actorApiKeyIds?.toMutableList()
        }

        /** Alias for calling [Builder.actorApiKeyIds] with `actorApiKeyIds.orElse(null)`. */
        fun actorApiKeyIds(actorApiKeyIds: Optional<List<String>>) =
            actorApiKeyIds(actorApiKeyIds.getOrNull())

        /**
         * Adds a single [String] to [actorApiKeyIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addActorApiKeyId(actorApiKeyId: String) = apply {
            actorApiKeyIds = (actorApiKeyIds ?: mutableListOf()).apply { add(actorApiKeyId) }
        }

        /** Filter by human actor (ls_user_id). */
        fun actorLsUserIds(actorLsUserIds: List<String>?) = apply {
            this.actorLsUserIds = actorLsUserIds?.toMutableList()
        }

        /** Alias for calling [Builder.actorLsUserIds] with `actorLsUserIds.orElse(null)`. */
        fun actorLsUserIds(actorLsUserIds: Optional<List<String>>) =
            actorLsUserIds(actorLsUserIds.getOrNull())

        /**
         * Adds a single [String] to [actorLsUserIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addActorLsUserId(actorLsUserId: String) = apply {
            actorLsUserIds = (actorLsUserIds ?: mutableListOf()).apply { add(actorLsUserId) }
        }

        /** The next_cursor value from the previous page. */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /** Number of audit logs per page when page_size is omitted. Replaced by page_size. */
        @Deprecated("deprecated") fun limit(limit: Long?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        @Deprecated("deprecated") fun limit(limit: Long) = limit(limit as Long?)

        /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
        @Deprecated("deprecated") fun limit(limit: Optional<Long>) = limit(limit.getOrNull())

        /** Filter by operation names. If omitted, all operations are returned. */
        fun operations(operations: List<Operation>?) = apply {
            this.operations = operations?.toMutableList()
        }

        /** Alias for calling [Builder.operations] with `operations.orElse(null)`. */
        fun operations(operations: Optional<List<Operation>>) = operations(operations.getOrNull())

        /**
         * Adds a single [Operation] to [operations].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOperation(operation: Operation) = apply {
            operations = (operations ?: mutableListOf()).apply { add(operation) }
        }

        /**
         * Number of audit logs per page, 1 to 100. When omitted, limit is used, which defaults
         * to 10.
         */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** Filter by resource ID. Matches if any resource ID is present on the log. */
        fun resourceIds(resourceIds: List<String>?) = apply {
            this.resourceIds = resourceIds?.toMutableList()
        }

        /** Alias for calling [Builder.resourceIds] with `resourceIds.orElse(null)`. */
        fun resourceIds(resourceIds: Optional<List<String>>) = resourceIds(resourceIds.getOrNull())

        /**
         * Adds a single [String] to [resourceIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResourceId(resourceId: String) = apply {
            resourceIds = (resourceIds ?: mutableListOf()).apply { add(resourceId) }
        }

        /** Filter by workspace ID */
        fun workspaceId(workspaceId: String?) = apply { this.workspaceId = workspaceId }

        /** Alias for calling [Builder.workspaceId] with `workspaceId.orElse(null)`. */
        fun workspaceId(workspaceId: Optional<String>) = workspaceId(workspaceId.getOrNull())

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
         * Returns an immutable instance of [AuditLogListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .endTime()
         * .startTime()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AuditLogListParams =
            AuditLogListParams(
                checkRequired("endTime", endTime),
                checkRequired("startTime", startTime),
                actorApiKeyIds?.toImmutable(),
                actorLsUserIds?.toImmutable(),
                cursor,
                limit,
                operations?.toImmutable(),
                pageSize,
                resourceIds?.toImmutable(),
                workspaceId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("end_time", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(endTime))
                put("start_time", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(startTime))
                actorApiKeyIds?.forEach { put("actor_api_key_ids", it) }
                actorLsUserIds?.forEach { put("actor_ls_user_ids", it) }
                cursor?.let { put("cursor", it) }
                limit?.let { put("limit", it.toString()) }
                operations?.forEach { put("operations", it.toString()) }
                pageSize?.let { put("page_size", it.toString()) }
                resourceIds?.forEach { put("resource_ids", it) }
                workspaceId?.let { put("workspace_id", it) }
                putAll(additionalQueryParams)
            }
            .build()

    /** Operations that are logged in audit_logs database table. */
    class Operation @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val CREATE_API_KEY = of("create_api_key")

            @JvmField val DELETE_API_KEY = of("delete_api_key")

            @JvmField val CREATE_PERSONAL_ACCESS_TOKEN = of("create_personal_access_token")

            @JvmField val DELETE_PERSONAL_ACCESS_TOKEN = of("delete_personal_access_token")

            @JvmField val REVOKE_PERSONAL_ACCESS_TOKEN = of("revoke_personal_access_token")

            @JvmField val REINSTATE_PERSONAL_ACCESS_TOKEN = of("reinstate_personal_access_token")

            @JvmField val CREATE_SERVICE_KEY = of("create_service_key")

            @JvmField val DELETE_SERVICE_KEY = of("delete_service_key")

            @JvmField val UPDATE_SERVICE_KEY = of("update_service_key")

            @JvmField val CREATE_ROLE = of("create_role")

            @JvmField val UPDATE_ROLE = of("update_role")

            @JvmField val DELETE_ROLE = of("delete_role")

            @JvmField val UPSERT_ROLE_RESTRICTION = of("upsert_role_restriction")

            @JvmField val INVITE_USER_TO_ORG = of("invite_user_to_org")

            @JvmField val INVITE_USERS_TO_ORG_BATCH = of("invite_users_to_org_batch")

            @JvmField val ADD_BASIC_AUTH_USERS_TO_ORG = of("add_basic_auth_users_to_org")

            @JvmField val UPDATE_BASIC_AUTH_USER = of("update_basic_auth_user")

            @JvmField val DELETE_ORG_PENDING_MEMBER = of("delete_org_pending_member")

            @JvmField val UPDATE_ORG_PENDING_MEMBER = of("update_org_pending_member")

            @JvmField val DELETE_ORG_MEMBER = of("delete_org_member")

            @JvmField val UPDATE_ORG_MEMBER = of("update_org_member")

            @JvmField val CREATE_SSO_SETTINGS = of("create_sso_settings")

            @JvmField val UPDATE_SSO_SETTINGS = of("update_sso_settings")

            @JvmField val DELETE_SSO_SETTINGS = of("delete_sso_settings")

            @JvmField
            val UPDATE_DEFAULT_SSO_PROVISION_ORGANIZATION =
                of("update_default_sso_provision_organization")

            @JvmField val UPDATE_LOGIN_METHODS = of("update_login_methods")

            @JvmField val CREATE_OIDC_INTEGRATION = of("create_oidc_integration")

            @JvmField val UPDATE_OIDC_INTEGRATION = of("update_oidc_integration")

            @JvmField val DELETE_OIDC_INTEGRATION = of("delete_oidc_integration")

            @JvmField val CREATE_FEDERATION_RULE = of("create_federation_rule")

            @JvmField val UPDATE_FEDERATION_RULE = of("update_federation_rule")

            @JvmField val DELETE_FEDERATION_RULE = of("delete_federation_rule")

            @JvmField val CREATE_OIDC_SSO_SETTINGS = of("create_oidc_sso_settings")

            @JvmField val UPDATE_OIDC_SSO_SETTINGS = of("update_oidc_sso_settings")

            @JvmField val DELETE_OIDC_SSO_SETTINGS = of("delete_oidc_sso_settings")

            @JvmField val DELETE_OIDC_SSO_LOGIN_METHOD = of("delete_oidc_sso_login_method")

            @JvmField val UPDATE_SSO_LOGIN_PROTOCOL = of("update_sso_login_protocol")

            @JvmField val UPDATE_ORGANIZATION_INFO = of("update_organization_info")

            @JvmField val UPDATE_BUSINESS_INFO = of("update_business_info")

            @JvmField val UPDATE_PAYMENT_PLAN = of("update_payment_plan")

            @JvmField val UPDATE_PAYMENT_METHOD = of("update_payment_method")

            @JvmField val CREATE_PAYMENT_SETUP_INTENT = of("create_payment_setup_intent")

            @JvmField val CREATE_PAYMENT_CHECKOUT_SESSION = of("create_payment_checkout_session")

            @JvmField val CONFIRM_PAYMENT_CHECKOUT_SESSION = of("confirm_payment_checkout_session")

            @JvmField val CREATE_PAYMENT_ACCOUNT_LINK = of("create_payment_account_link")

            @JvmField val CREATE_WORKSPACE = of("create_workspace")

            @JvmField val UPDATE_WORKSPACE = of("update_workspace")

            @JvmField val DELETE_WORKSPACE = of("delete_workspace")

            @JvmField val ADD_MEMBER_TO_WORKSPACE = of("add_member_to_workspace")

            @JvmField val ADD_MEMBERS_TO_WORKSPACE_BATCH = of("add_members_to_workspace_batch")

            @JvmField val DELETE_WORKSPACE_MEMBER = of("delete_workspace_member")

            @JvmField val UPDATE_WORKSPACE_MEMBER = of("update_workspace_member")

            @JvmField val DELETE_WORKSPACE_PENDING_MEMBER = of("delete_workspace_pending_member")

            @JvmField val UPDATE_WORKSPACE_PENDING_MEMBER = of("update_workspace_pending_member")

            @JvmField val READ_WORKSPACE_ENCRYPTED_SECRETS = of("read_workspace_encrypted_secrets")

            @JvmField val READ_WORKSPACE_SECRETS = of("read_workspace_secrets")

            @JvmField val UPDATE_WORKSPACE_SECRETS = of("update_workspace_secrets")

            @JvmField val DELETE_WORKSPACE_SECRET = of("delete_workspace_secret")

            @JvmField val UPSERT_WORKSPACE_SECRET = of("upsert_workspace_secret")

            @JvmField val READ_ORG_ENCRYPTED_SECRETS = of("read_org_encrypted_secrets")

            @JvmField val UPDATE_ORG_SECRETS = of("update_org_secrets")

            @JvmField val UNSHARE_ENTITIES = of("unshare_entities")

            @JvmField val UPSERT_SLACK_APP_CONFIGURATION = of("upsert_slack_app_configuration")

            @JvmField val DELETE_SLACK_APP_CONFIGURATION = of("delete_slack_app_configuration")

            @JvmField val UPSERT_GITHUB_APP_CONFIGURATION = of("upsert_github_app_configuration")

            @JvmField val UPDATE_GITHUB_APP_CONFIGURATION = of("update_github_app_configuration")

            @JvmField val DELETE_GITHUB_APP_CONFIGURATION = of("delete_github_app_configuration")

            @JvmField val UPSERT_BUILTIN_OAUTH_APP = of("upsert_builtin_oauth_app")

            @JvmField val DELETE_BUILTIN_OAUTH_APP = of("delete_builtin_oauth_app")

            @JvmField val UPSERT_GITLAB_CONNECTION = of("upsert_gitlab_connection")

            @JvmField val DELETE_GITLAB_CONNECTION = of("delete_gitlab_connection")

            @JvmField val SET_TENANT_HANDLE = of("set_tenant_handle")

            @JvmField val CREATE_TAG_KEY = of("create_tag_key")

            @JvmField val UPDATE_TAG_KEY = of("update_tag_key")

            @JvmField val DELETE_TAG_KEY = of("delete_tag_key")

            @JvmField val CREATE_TAG_VALUE = of("create_tag_value")

            @JvmField val UPDATE_TAG_VALUE = of("update_tag_value")

            @JvmField val DELETE_TAG_VALUE = of("delete_tag_value")

            @JvmField val CREATE_TAGGING = of("create_tagging")

            @JvmField val DELETE_TAGGING = of("delete_tagging")

            @JvmField val CREATE_AGENT = of("create_agent")

            @JvmField val CREATE_AGENT_ENVIRONMENT = of("create_agent_environment")

            @JvmField val UPDATE_AGENT = of("update_agent")

            @JvmField val DELETE_AGENT = of("delete_agent")

            @JvmField val CREATE_AGENT_RUNTIME_BINDING = of("create_agent_runtime_binding")

            @JvmField val UPDATE_AGENT_RUNTIME = of("update_agent_runtime")

            @JvmField val CREATE_AGENT_ENVIRONMENT_API_KEY = of("create_agent_environment_api_key")

            @JvmField val DELETE_AGENT_ENVIRONMENT_API_KEY = of("delete_agent_environment_api_key")

            @JvmField val CREATE_AGENT_FEDERATED_LOGIN = of("create_agent_federated_login")

            @JvmField val DELETE_AGENT_FEDERATED_LOGIN = of("delete_agent_federated_login")

            @JvmField val DISABLE_AGENT_ENVIRONMENT = of("disable_agent_environment")

            @JvmField val ENABLE_AGENT_ENVIRONMENT = of("enable_agent_environment")

            @JvmField val CREATE_TRACER_SESSION = of("create_tracer_session")

            @JvmField val UPDATE_TRACER_SESSION = of("update_tracer_session")

            @JvmField val DELETE_TRACER_SESSION = of("delete_tracer_session")

            @JvmField val DELETE_TRACER_SESSIONS = of("delete_tracer_sessions")

            @JvmField val LIST_RULES = of("list_rules")

            @JvmField val DELETE_RUNS = of("delete_runs")

            @JvmField val SHARE_RUN = of("share_run")

            @JvmField val UNSHARE_RUN = of("unshare_run")

            @JvmField val SHARE_THREAD = of("share_thread")

            @JvmField val UNSHARE_THREAD = of("unshare_thread")

            @JvmField val CREATE_DATASET = of("create_dataset")

            @JvmField val CREATE_CSV_DATASET = of("create_csv_dataset")

            @JvmField val CREATE_EXPERIMENT_VIA_UPLOAD = of("create_experiment_via_upload")

            @JvmField val CREATE_PLAYGROUND_EXPERIMENT = of("create_playground_experiment")

            @JvmField val CREATE_COMPARATIVE_EXPERIMENT = of("create_comparative_experiment")

            @JvmField val DELETE_COMPARATIVE_EXPERIMENT = of("delete_comparative_experiment")

            @JvmField val DELETE_DATASET = of("delete_dataset")

            @JvmField val DELETE_DATASETS = of("delete_datasets")

            @JvmField val UPDATE_DATASET = of("update_dataset")

            @JvmField val UPDATE_DATASET_VERSION = of("update_dataset_version")

            @JvmField val UPDATE_DATASET_SPLITS = of("update_dataset_splits")

            @JvmField val SHARE_DATASET = of("share_dataset")

            @JvmField val UNSHARE_DATASET = of("unshare_dataset")

            @JvmField val CLONE_DATASET = of("clone_dataset")

            @JvmField val DOWNLOAD_DATASET = of("download_dataset")

            @JvmField val CREATE_EXAMPLE = of("create_example")

            @JvmField val CREATE_EXAMPLES = of("create_examples")

            @JvmField val UPDATE_EXAMPLE = of("update_example")

            @JvmField val UPDATE_EXAMPLES = of("update_examples")

            @JvmField val UPDATE_EXAMPLES_METADATA = of("update_examples_metadata")

            @JvmField val SYNC_EXAMPLES = of("sync_examples")

            @JvmField val DELETE_EXAMPLE = of("delete_example")

            @JvmField val DELETE_EXAMPLES = of("delete_examples")

            @JvmField val CREATE_BULK_EXPORT = of("create_bulk_export")

            @JvmField val CANCEL_BULK_EXPORT = of("cancel_bulk_export")

            @JvmField val READ_BULK_EXPORT_DESTINATION = of("read_bulk_export_destination")

            @JvmField val CREATE_BULK_EXPORT_DESTINATION = of("create_bulk_export_destination")

            @JvmField val UPDATE_BULK_EXPORT_DESTINATION = of("update_bulk_export_destination")

            @JvmField val DELETE_BULK_EXPORT_DESTINATION = of("delete_bulk_export_destination")

            @JvmField val UPDATE_TTL_SETTINGS = of("update_ttl_settings")

            @JvmField
            val UPDATE_WORKSPACE_PAT_ACCESS_POLICY = of("update_workspace_pat_access_policy")

            @JvmField val UPDATE_USAGE_LIMIT = of("update_usage_limit")

            @JvmField val DELETE_USAGE_LIMIT = of("delete_usage_limit")

            @JvmField val CREATE_MODEL_PRICE_MAP = of("create_model_price_map")

            @JvmField val UPDATE_MODEL_PRICE_MAP = of("update_model_price_map")

            @JvmField val DELETE_MODEL_PRICE_MAP = of("delete_model_price_map")

            @JvmField val CREATE_CHART = of("create_chart")

            @JvmField val UPDATE_CHART = of("update_chart")

            @JvmField val DELETE_CHART = of("delete_chart")

            @JvmField val CREATE_CHART_SECTION = of("create_chart_section")

            @JvmField val UPDATE_CHART_SECTION = of("update_chart_section")

            @JvmField val DELETE_CHART_SECTION = of("delete_chart_section")

            @JvmField val CLONE_CHART_SECTION = of("clone_chart_section")

            @JvmField val CREATE_ORG_CHART = of("create_org_chart")

            @JvmField val UPDATE_ORG_CHART = of("update_org_chart")

            @JvmField val DELETE_ORG_CHART = of("delete_org_chart")

            @JvmField val CREATE_ORG_CHART_SECTION = of("create_org_chart_section")

            @JvmField val UPDATE_ORG_CHART_SECTION = of("update_org_chart_section")

            @JvmField val DELETE_ORG_CHART_SECTION = of("delete_org_chart_section")

            @JvmField val CREATE_PROMPT_WEBHOOK = of("create_prompt_webhook")

            @JvmField val UPDATE_PROMPT_WEBHOOK = of("update_prompt_webhook")

            @JvmField val DELETE_PROMPT_WEBHOOK = of("delete_prompt_webhook")

            @JvmField val TEST_PROMPT_WEBHOOK = of("test_prompt_webhook")

            @JvmField val CREATE_DEPLOYMENT = of("create_deployment")

            @JvmField val UPDATE_DEPLOYMENT = of("update_deployment")

            @JvmField val DELETE_DEPLOYMENT = of("delete_deployment")

            @JvmField val CANCEL_DEPLOYMENT_RUNS = of("cancel_deployment_runs")

            @JvmField val RUN_DEPLOYMENT_ON_BEHALF_OF = of("run_deployment_on_behalf_of")

            @JvmField val ACT_ON_DEPLOYMENT_ON_BEHALF_OF = of("act_on_deployment_on_behalf_of")

            @JvmField
            val UPDATE_DEPLOYMENT_RUN_ON_BEHALF_OF = of("update_deployment_run_on_behalf_of")

            @JvmField val CREATE_ACCESS_POLICY = of("create_access_policy")

            @JvmField val DELETE_ACCESS_POLICY = of("delete_access_policy")

            @JvmField val LIST_ACCESS_POLICIES = of("list_access_policies")

            @JvmField val READ_ACCESS_POLICY = of("read_access_policy")

            @JvmField val UPDATE_ACCESS_POLICY = of("update_access_policy")

            @JvmField val ATTACH_ACCESS_POLICIES = of("attach_access_policies")

            @JvmField val DETACH_ACCESS_POLICIES = of("detach_access_policies")

            @JvmField val READ_ROLE_ACCESS_POLICIES = of("read_role_access_policies")

            @JvmField val READ_TEAM_ACCESS_POLICIES = of("read_team_access_policies")

            @JvmField val CREATE_TEAM = of("create_team")

            @JvmField val UPDATE_TEAM = of("update_team")

            @JvmField val DELETE_TEAM = of("delete_team")

            @JvmField val ADD_TEAM_MEMBERS = of("add_team_members")

            @JvmField val ATTACH_TEAM_ACCESS_POLICY = of("attach_team_access_policy")

            @JvmField val DETACH_TEAM_ACCESS_POLICY = of("detach_team_access_policy")

            @JvmField val REMOVE_TEAM_MEMBER = of("remove_team_member")

            @JvmField val CREATE_TEAM_WORKSPACE_GRANT = of("create_team_workspace_grant")

            @JvmField val UPDATE_TEAM_WORKSPACE_GRANT = of("update_team_workspace_grant")

            @JvmField val DELETE_TEAM_WORKSPACE_GRANT = of("delete_team_workspace_grant")

            @JvmField val READ_USER_GROUP_ACCESS_POLICIES = of("read_user_group_access_policies")

            @JvmField val CREATE_USER_GROUP = of("create_user_group")

            @JvmField val UPDATE_USER_GROUP = of("update_user_group")

            @JvmField val DELETE_USER_GROUP = of("delete_user_group")

            @JvmField val ADD_USER_GROUP_MEMBERS = of("add_user_group_members")

            @JvmField val ATTACH_USER_GROUP_ACCESS_POLICY = of("attach_user_group_access_policy")

            @JvmField val DETACH_USER_GROUP_ACCESS_POLICY = of("detach_user_group_access_policy")

            @JvmField val REMOVE_USER_GROUP_MEMBER = of("remove_user_group_member")

            @JvmField
            val CREATE_USER_GROUP_WORKSPACE_GRANT = of("create_user_group_workspace_grant")

            @JvmField
            val UPDATE_USER_GROUP_WORKSPACE_GRANT = of("update_user_group_workspace_grant")

            @JvmField
            val DELETE_USER_GROUP_WORKSPACE_GRANT = of("delete_user_group_workspace_grant")

            @JvmField val CREATE_SCIM_TOKEN = of("create_scim_token")

            @JvmField val UPDATE_SCIM_TOKEN = of("update_scim_token")

            @JvmField val DELETE_SCIM_TOKEN = of("delete_scim_token")

            @JvmField val CREATE_SCIM_USER = of("create_scim_user")

            @JvmField val UPDATE_SCIM_USER = of("update_scim_user")

            @JvmField val DELETE_SCIM_USER = of("delete_scim_user")

            @JvmField val CREATE_SCIM_GROUP = of("create_scim_group")

            @JvmField val UPDATE_SCIM_GROUP = of("update_scim_group")

            @JvmField val DELETE_SCIM_GROUP = of("delete_scim_group")

            @JvmField
            val CREATE_PROMPT_CANVAS_QUICK_ACTION = of("create_prompt_canvas_quick_action")

            @JvmField
            val UPDATE_PROMPT_CANVAS_QUICK_ACTION = of("update_prompt_canvas_quick_action")

            @JvmField
            val DELETE_PROMPT_CANVAS_QUICK_ACTION = of("delete_prompt_canvas_quick_action")

            @JvmField val CREATE_FLEET_USAGE_LIMIT = of("create_fleet_usage_limit")

            @JvmField val UPDATE_FLEET_USAGE_LIMIT = of("update_fleet_usage_limit")

            @JvmField val DELETE_FLEET_USAGE_LIMIT = of("delete_fleet_usage_limit")

            @JvmField val UPDATE_CREDENTIAL = of("update_credential")

            @JvmField val DELETE_CREDENTIAL = of("delete_credential")

            @JvmField val CREATE_EXPERIMENT_VIEW_OVERRIDE = of("create_experiment_view_override")

            @JvmField val UPDATE_EXPERIMENT_VIEW_OVERRIDE = of("update_experiment_view_override")

            @JvmField val DELETE_EXPERIMENT_VIEW_OVERRIDE = of("delete_experiment_view_override")

            @JvmField val CREATE_ALERT_RULE = of("create_alert_rule")

            @JvmField val UPDATE_ALERT_RULE = of("update_alert_rule")

            @JvmField val DELETE_ALERT_RULE = of("delete_alert_rule")

            @JvmField val TEST_ALERT_RULE = of("test_alert_rule")

            @JvmField val CREATE_FORGE_CONFIGURATION = of("create_forge_configuration")

            @JvmField val UPDATE_FORGE_CONFIGURATION = of("update_forge_configuration")

            @JvmField val DELETE_FORGE_CONFIGURATION = of("delete_forge_configuration")

            @JvmField val TRIGGER_FORGE_CONFIGURATION = of("trigger_forge_configuration")

            @JvmField val ADD_ANNOTATION_QUEUE_REVIEWER = of("add_annotation_queue_reviewer")

            @JvmField val REMOVE_ANNOTATION_QUEUE_REVIEWER = of("remove_annotation_queue_reviewer")

            @JvmField val GET_ANNOTATION_QUEUE_REVIEWERS = of("get_annotation_queue_reviewers")

            @JvmField val CREATE_CUSTOM_VIEW = of("create_custom_view")

            @JvmField val UPDATE_CUSTOM_VIEW = of("update_custom_view")

            @JvmField val DELETE_CUSTOM_VIEW = of("delete_custom_view")

            @JvmField val ADD_ITEMS_TO_ANNOTATION_QUEUE = of("add_items_to_annotation_queue")

            @JvmField val DELETE_ANNOTATION_QUEUE_ITEM = of("delete_annotation_queue_item")

            @JvmField val UPDATE_ANNOTATION_QUEUE_ITEM = of("update_annotation_queue_item")

            @JvmField val SET_ANNOTATION_QUEUE_ITEM_FINAL = of("set_annotation_queue_item_final")

            @JvmField
            val CLEAR_ANNOTATION_QUEUE_ITEM_FINAL = of("clear_annotation_queue_item_final")

            @JvmField
            val UPDATE_ANNOTATION_QUEUE_ITEM_REVIEW = of("update_annotation_queue_item_review")

            @JvmField
            val GET_ANNOTATION_QUEUE_ITEM_REVIEWS = of("get_annotation_queue_item_reviews")

            @JvmField val GET_ANNOTATION_QUEUE_ITEMS = of("get_annotation_queue_items")

            @JvmField val SUBMIT_NPS_RESPONSE = of("submit_nps_response")

            @JvmField val SUBMIT_PRODUCT_FEEDBACK = of("submit_product_feedback")

            @JvmField val UPDATE_TRACE_FLIGHT_SCORE = of("update_trace_flight_score")

            @JvmField val CREATE_RESOURCE_GRANT = of("create_resource_grant")

            @JvmField val UPDATE_RESOURCE_GRANT = of("update_resource_grant")

            @JvmField val DELETE_RESOURCE_GRANT = of("delete_resource_grant")

            @JvmField val PROMOTE_ORG_RESOURCE = of("promote_org_resource")

            @JvmField val LIST_ORG_RESOURCES = of("list_org_resources")

            @JvmField val REMOVE_ORG_RESOURCE = of("remove_org_resource")

            @JvmField val CREATE_APPROVAL_RULE = of("create_approval_rule")

            @JvmField val UPDATE_APPROVAL_RULE = of("update_approval_rule")

            @JvmField val DELETE_APPROVAL_RULE = of("delete_approval_rule")

            @JvmField val DECIDE_APPROVAL_REQUEST = of("decide_approval_request")

            @JvmField val CREATE_SNOWFLAKE_INSTALLATION = of("create_snowflake_installation")

            @JvmField val DISABLE_SNOWFLAKE_INSTALLATION = of("disable_snowflake_installation")

            @JvmField val CREATE_MCP_SERVER = of("create_mcp_server")

            @JvmField val UPDATE_MCP_SERVER = of("update_mcp_server")

            @JvmField val DELETE_MCP_SERVER = of("delete_mcp_server")

            @JvmField val REGISTER_MCP_SERVER_OAUTH = of("register_mcp_server_oauth")

            @JvmField val CREATE_MCP_CREDENTIAL_SESSION = of("create_mcp_credential_session")

            @JvmField val INVOKE_MCP_SERVER = of("invoke_mcp_server")

            @JvmField val INVOKE_MCP_GATEWAY = of("invoke_mcp_gateway")

            @JvmField val CREATE_MCP_GATEWAY = of("create_mcp_gateway")

            @JvmField val UPDATE_MCP_GATEWAY = of("update_mcp_gateway")

            @JvmField val DELETE_MCP_GATEWAY = of("delete_mcp_gateway")

            @JvmField val REFRESH_MCP_GATEWAY_TOOLS = of("refresh_mcp_gateway_tools")

            @JvmField val UPDATE_MCP_OIDC_CONNECTION = of("update_mcp_oidc_connection")

            @JvmField val DELETE_MCP_OIDC_CONNECTION = of("delete_mcp_oidc_connection")

            @JvmField val CREATE_MCP_PROFILE = of("create_mcp_profile")

            @JvmField val UPDATE_MCP_PROFILE = of("update_mcp_profile")

            @JvmField val DELETE_MCP_PROFILE = of("delete_mcp_profile")

            @JvmField val CREATE_AGENT_POLICY = of("create_agent_policy")

            @JvmField val UPDATE_AGENT_POLICY = of("update_agent_policy")

            @JvmField val DELETE_AGENT_POLICY = of("delete_agent_policy")

            @JvmField val CREATE_CREDENTIAL = of("create_credential")

            @JvmField val READ_CREDENTIAL_SECRET = of("read_credential_secret")

            @JvmField val READ_CREDENTIAL_OAUTH2 = of("read_credential_oauth2")

            @JvmField val CREATE_OAUTH_PROVIDER = of("create_oauth_provider")

            @JvmField val UPDATE_OAUTH_PROVIDER = of("update_oauth_provider")

            @JvmField val DELETE_OAUTH_PROVIDER = of("delete_oauth_provider")

            @JvmField val START_OAUTH_CONNECTION = of("start_oauth_connection")

            @JvmField val CONFIRM_OAUTH_CONNECTION = of("confirm_oauth_connection")

            @JvmField val COMPLETE_OAUTH_CONNECTION = of("complete_oauth_connection")

            @JvmField val START_AGENT_AUTH_SECRET_INPUT = of("start_agent_auth_secret_input")

            @JvmField val CREATE_AGENT_AUTH_CONNECTION = of("create_agent_auth_connection")

            @JvmField val UPDATE_AGENT_AUTH_CONNECTION = of("update_agent_auth_connection")

            @JvmField val DELETE_AGENT_AUTH_CONNECTION = of("delete_agent_auth_connection")

            @JvmField val UPDATE_AGENT_AUTH_APP = of("update_agent_auth_app")

            @JvmField val DELETE_AGENT_AUTH_APP = of("delete_agent_auth_app")

            @JvmField
            val CREATE_AGENT_AUTH_APP_INSTALLATION = of("create_agent_auth_app_installation")

            @JvmField
            val DELETE_AGENT_AUTH_APP_INSTALLATION = of("delete_agent_auth_app_installation")

            @JvmField
            val CREATE_AGENT_AUTH_OIDC_INTEGRATION = of("create_agent_auth_oidc_integration")

            @JvmField
            val UPDATE_AGENT_AUTH_OIDC_INTEGRATION = of("update_agent_auth_oidc_integration")

            @JvmField
            val DELETE_AGENT_AUTH_OIDC_INTEGRATION = of("delete_agent_auth_oidc_integration")

            @JvmField
            val CREATE_AGENT_AUTH_OUTBOUND_IDENTITY = of("create_agent_auth_outbound_identity")

            @JvmField
            val UPDATE_AGENT_AUTH_OUTBOUND_IDENTITY = of("update_agent_auth_outbound_identity")

            @JvmField
            val DELETE_AGENT_AUTH_OUTBOUND_IDENTITY = of("delete_agent_auth_outbound_identity")

            @JvmField
            val ISSUE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN =
                of("issue_agent_auth_outbound_identity_token")

            @JvmField
            val EXCHANGE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN =
                of("exchange_agent_auth_outbound_identity_token")

            @JvmField val UPDATE_AGENT_AUTH_SETTINGS = of("update_agent_auth_settings")

            @JvmField val RESOLVE_AGENT_AUTH_AGENT = of("resolve_agent_auth_agent")

            @JvmField
            val LINK_AGENT_AUTH_PRINCIPAL_IDENTITY = of("link_agent_auth_principal_identity")

            @JvmField
            val UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY = of("unlink_agent_auth_principal_identity")

            @JvmField val CREATE_AGENT_AUTH_APP = of("create_agent_auth_app")

            @JvmField
            val CREATE_DEPLOYMENTS_GITHUB_REPOSITORY = of("create_deployments_github_repository")

            @JvmField val MINT_AGENT_ACCESS_TOKEN = of("mint_agent_access_token")

            @JvmField val EXCHANGE_WORKLOAD_TOKEN = of("exchange_workload_token")

            @JvmField val ACCESS_RESOURCE_WITH_OVERSIGHT = of("access_resource_with_oversight")

            @JvmField val CREATE_CHANNEL_SUBSCRIPTION = of("create_channel_subscription")

            @JvmField val DELETE_CHANNEL_SUBSCRIPTION = of("delete_channel_subscription")

            @JvmField val CREATE_TOOL = of("create_tool")

            @JvmField val UPDATE_TOOL = of("update_tool")

            @JvmField val DELETE_TOOL = of("delete_tool")

            @JvmField val CREATE_CONNECTION = of("create_connection")

            @JvmField val UPDATE_CONNECTION = of("update_connection")

            @JvmField val DELETE_CONNECTION = of("delete_connection")

            @JvmField val CREATE_MCP_VENDOR_SETTINGS = of("create_mcp_vendor_settings")

            @JvmField val UPDATE_MCP_VENDOR_SETTINGS = of("update_mcp_vendor_settings")

            @JvmField val DELETE_MCP_VENDOR_SETTINGS = of("delete_mcp_vendor_settings")

            @JvmField val CREATE_EVALUATOR = of("create_evaluator")

            @JvmField val UPDATE_EVALUATOR = of("update_evaluator")

            @JvmField val DELETE_EVALUATOR = of("delete_evaluator")

            @JvmField val BULK_DELETE_EVALUATORS = of("bulk_delete_evaluators")

            @JvmField val TEST_EVALUATOR = of("test_evaluator")

            @JvmField val UPSERT_FEATURE_DEFAULT_MODEL = of("upsert_feature_default_model")

            @JvmField val DELETE_FEATURE_DEFAULT_MODEL = of("delete_feature_default_model")

            @JvmField val UPSERT_FEATURE_DISABLED_MODEL = of("upsert_feature_disabled_model")

            @JvmField val DELETE_FEATURE_DISABLED_MODEL = of("delete_feature_disabled_model")

            @JvmField val CREATE_FLEET_WEBHOOK = of("create_fleet_webhook")

            @JvmField val UPDATE_FLEET_WEBHOOK = of("update_fleet_webhook")

            @JvmField val DELETE_FLEET_WEBHOOK = of("delete_fleet_webhook")

            @JvmField val TEST_FLEET_WEBHOOK = of("test_fleet_webhook")

            @JvmField val CREATE_WEBHOOK_DESTINATION = of("create_webhook_destination")

            @JvmField val UPDATE_WEBHOOK_DESTINATION = of("update_webhook_destination")

            @JvmField val DELETE_WEBHOOK_DESTINATION = of("delete_webhook_destination")

            @JvmField val TEST_WEBHOOK_DESTINATION = of("test_webhook_destination")

            @JvmField val CREATE_COMMIT = of("create_commit")

            @JvmField val CREATE_HUB_ENVIRONMENT = of("create_hub_environment")

            @JvmField val UPDATE_HUB_ENVIRONMENT = of("update_hub_environment")

            @JvmField val DELETE_HUB_ENVIRONMENT = of("delete_hub_environment")

            @JvmField val CREATE_DIRECTORY_COMMIT = of("create_directory_commit")

            @JvmField val DELETE_DIRECTORY = of("delete_directory")

            @JvmField val CREATE_GATEWAY_POLICY = of("create_gateway_policy")

            @JvmField val UPDATE_GATEWAY_POLICY = of("update_gateway_policy")

            @JvmField val DELETE_GATEWAY_POLICY = of("delete_gateway_policy")

            @JvmField val CONNECT_GATEWAY_VENDOR_ADMIN_KEY = of("connect_gateway_vendor_admin_key")

            @JvmField
            val DISCONNECT_GATEWAY_VENDOR_ADMIN_KEY = of("disconnect_gateway_vendor_admin_key")

            @JvmField val INVOKE_GATEWAY = of("invoke_gateway")

            @JvmField
            val PURCHASE_PREPAID_GATEWAY_PROVIDER_CREDITS =
                of("purchase_prepaid_gateway_provider_credits")

            @JvmField val CREATE_SANDBOX_PROXY_PROFILE = of("create_sandbox_proxy_profile")

            @JvmField val UPDATE_SANDBOX_PROXY_PROFILE = of("update_sandbox_proxy_profile")

            @JvmField val DELETE_SANDBOX_PROXY_PROFILE = of("delete_sandbox_proxy_profile")

            @JvmField val CREATE_SANDBOX_POLICY = of("create_sandbox_policy")

            @JvmField val UPDATE_SANDBOX_POLICY = of("update_sandbox_policy")

            @JvmField val DELETE_SANDBOX_POLICY = of("delete_sandbox_policy")

            @JvmField val CREATE_COMPUTER_ENVIRONMENT = of("create_computer_environment")

            @JvmField val UPDATE_COMPUTER_ENVIRONMENT = of("update_computer_environment")

            @JvmField val ARCHIVE_COMPUTER_ENVIRONMENT = of("archive_computer_environment")

            @JvmField val UPDATE_FLEET_FEEDBACK = of("update_fleet_feedback")

            @JvmField val DELETE_FLEET_FEEDBACK = of("delete_fleet_feedback")

            @JvmField
            val TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION = of("trigger_fleet_managed_tools_migration")

            @JvmField val LIST_SANDBOX_CLAIMS = of("list_sandbox_claims")

            @JvmField val GET_SANDBOX_CLAIM = of("get_sandbox_claim")

            @JvmField val GET_SANDBOX_CLAIM_STATUS = of("get_sandbox_claim_status")

            @JvmField val CREATE_SANDBOX_CLAIM = of("create_sandbox_claim")

            @JvmField val UPDATE_SANDBOX_CLAIM = of("update_sandbox_claim")

            @JvmField val DELETE_SANDBOX_CLAIM = of("delete_sandbox_claim")

            @JvmField val BATCH_DELETE_SANDBOX_CLAIMS = of("batch_delete_sandbox_claims")

            @JvmField val START_SANDBOX_CLAIM = of("start_sandbox_claim")

            @JvmField val STOP_SANDBOX_CLAIM = of("stop_sandbox_claim")

            @JvmField val GENERATE_SANDBOX_SERVICE_URL = of("generate_sandbox_service_url")

            @JvmField val GENERATE_SANDBOX_DOWNLOAD_URL = of("generate_sandbox_download_url")

            @JvmField val CAPTURE_SANDBOX_SNAPSHOT = of("capture_sandbox_snapshot")

            @JvmField val LIST_SANDBOX_SNAPSHOTS = of("list_sandbox_snapshots")

            @JvmField val GET_SANDBOX_SNAPSHOT = of("get_sandbox_snapshot")

            @JvmField val CREATE_SANDBOX_SNAPSHOT = of("create_sandbox_snapshot")

            @JvmField val TAG_SANDBOX_SNAPSHOT = of("tag_sandbox_snapshot")

            @JvmField val DELETE_SANDBOX_SNAPSHOT = of("delete_sandbox_snapshot")

            @JvmField val LIST_SANDBOX_VOLUMES = of("list_sandbox_volumes")

            @JvmField val GET_SANDBOX_VOLUME = of("get_sandbox_volume")

            @JvmField val CREATE_SANDBOX_VOLUME = of("create_sandbox_volume")

            @JvmField val CLONE_SANDBOX_VOLUME = of("clone_sandbox_volume")

            @JvmField val UPDATE_SANDBOX_VOLUME = of("update_sandbox_volume")

            @JvmField val DELETE_SANDBOX_VOLUME = of("delete_sandbox_volume")

            @JvmField val LIST_SANDBOX_REGISTRIES = of("list_sandbox_registries")

            @JvmField val GET_SANDBOX_REGISTRY = of("get_sandbox_registry")

            @JvmField val CREATE_SANDBOX_REGISTRY = of("create_sandbox_registry")

            @JvmField val UPDATE_SANDBOX_REGISTRY = of("update_sandbox_registry")

            @JvmField val DELETE_SANDBOX_REGISTRY = of("delete_sandbox_registry")

            @JvmField val LIST_SANDBOX_FUNCTIONS = of("list_sandbox_functions")

            @JvmField val GET_SANDBOX_FUNCTION = of("get_sandbox_function")

            @JvmField val CREATE_SANDBOX_FUNCTION = of("create_sandbox_function")

            @JvmField val UPDATE_SANDBOX_FUNCTION = of("update_sandbox_function")

            @JvmField val DEPLOY_SANDBOX_FUNCTION = of("deploy_sandbox_function")

            @JvmField val DELETE_SANDBOX_FUNCTION = of("delete_sandbox_function")

            @JvmField val GENERATE_SANDBOX_FUNCTION_TOKEN = of("generate_sandbox_function_token")

            @JvmField val GET_SANDBOX_FUNCTION_LOGS = of("get_sandbox_function_logs")

            @JvmField val ACTIVATE_SANDBOX_CLUSTER = of("activate_sandbox_cluster")

            @JvmField val CORDON_SANDBOX_CLUSTER = of("cordon_sandbox_cluster")

            @JvmField val RETIRE_SANDBOX_CLUSTER = of("retire_sandbox_cluster")

            @JvmField
            val UPDATE_SANDBOX_CLUSTER_VOLUME_UUID = of("update_sandbox_cluster_volume_uuid")

            @JvmField val UPDATE_SANDBOX_RECREATE_REFUSAL = of("update_sandbox_recreate_refusal")

            @JvmField val MAP_SANDBOX_WORKSPACE_CLUSTER = of("map_sandbox_workspace_cluster")

            @JvmField val UNMAP_SANDBOX_WORKSPACE_CLUSTER = of("unmap_sandbox_workspace_cluster")

            @JvmField val REGISTER_SANDBOX_CLUSTER = of("register_sandbox_cluster")

            @JvmField val ROTATE_SANDBOX_CLUSTER_SECRET = of("rotate_sandbox_cluster_secret")

            @JvmField val FINISH_SANDBOX_CLUSTER_ROTATION = of("finish_sandbox_cluster_rotation")

            @JvmField val SET_SANDBOX_CLUSTER_DEFAULT = of("set_sandbox_cluster_default")

            @JvmField val FORGET_SANDBOX_CLUSTER = of("forget_sandbox_cluster")

            @JvmField val CREATE_DATA_PLANE = of("create_data_plane")

            @JvmField val DELETE_DATA_PLANE = of("delete_data_plane")

            @JvmField val UPDATE_DATA_PLANE = of("update_data_plane")

            @JvmField val CREATE_ANNOTATION_QUEUE = of("create_annotation_queue")

            @JvmField val POPULATE_ANNOTATION_QUEUE = of("populate_annotation_queue")

            @JvmField val DELETE_ANNOTATION_QUEUE = of("delete_annotation_queue")

            @JvmField val DELETE_ANNOTATION_QUEUES = of("delete_annotation_queues")

            @JvmField val UPDATE_ANNOTATION_QUEUE = of("update_annotation_queue")

            @JvmField val ADD_RUNS_TO_ANNOTATION_QUEUE = of("add_runs_to_annotation_queue")

            @JvmField val EXPORT_ANNOTATION_QUEUE = of("export_annotation_queue")

            @JvmField val UPDATE_ANNOTATION_QUEUE_RUN = of("update_annotation_queue_run")

            @JvmField val DELETE_ANNOTATION_QUEUE_RUN = of("delete_annotation_queue_run")

            @JvmField val DELETE_ANNOTATION_QUEUE_RUNS = of("delete_annotation_queue_runs")

            @JvmField
            val CREATE_ANNOTATION_QUEUE_RUN_STATUS = of("create_annotation_queue_run_status")

            @JvmField
            val CREATE_ANNOTATION_QUEUE_ITEM_STATUS = of("create_annotation_queue_item_status")

            @JvmField val LOGIN = of("login")

            @JvmField val SEND_SSO_EMAIL_CONFIRMATION = of("send_sso_email_confirmation")

            @JvmField val CONFIRM_SSO_USER_EMAIL = of("confirm_sso_user_email")

            @JvmField val PROVISION_SSO_USER = of("provision_sso_user")

            @JvmField val EXECUTE_CUSTOM_CODE = of("execute_custom_code")

            @JvmField val GENERATE_DATASET = of("generate_dataset")

            @JvmField val EVALUATE_EXPERIMENT = of("evaluate_experiment")

            @JvmField val CREATE_FEEDBACK = of("create_feedback")

            @JvmField val CREATE_FEEDBACK_FORMULA = of("create_feedback_formula")

            @JvmField val UPDATE_FEEDBACK_FORMULA = of("update_feedback_formula")

            @JvmField val DELETE_FEEDBACK_FORMULA = of("delete_feedback_formula")

            @JvmField val CREATE_FEEDBACK_CONFIG = of("create_feedback_config")

            @JvmField val UPDATE_FEEDBACK_CONFIG = of("update_feedback_config")

            @JvmField val DELETE_FEEDBACK_CONFIG = of("delete_feedback_config")

            @JvmField val INVALIDATE_MCP_TOOLS_CACHE = of("invalidate_mcp_tools_cache")

            @JvmField val MCP_PROXY = of("mcp_proxy")

            @JvmField val CREATE_ONBOARDING_STATE = of("create_onboarding_state")

            @JvmField val UPDATE_ONBOARDING_STATE = of("update_onboarding_state")

            @JvmField val CREATE_ORGANIZATION = of("create_organization")

            @JvmField val DELETE_ORGANIZATION = of("delete_organization")

            @JvmField
            val DELETE_PENDING_ORGANIZATION_INVITE = of("delete_pending_organization_invite")

            @JvmField
            val CLAIM_PENDING_ORGANIZATION_INVITE = of("claim_pending_organization_invite")

            @JvmField val CREATE_PLAYGROUND_SETTINGS = of("create_playground_settings")

            @JvmField val UPDATE_PLAYGROUND_SETTINGS = of("update_playground_settings")

            @JvmField val DELETE_PLAYGROUND_SETTINGS = of("delete_playground_settings")

            @JvmField val CREATE_SERVICE_ACCOUNT = of("create_service_account")

            @JvmField val UPDATE_SERVICE_ACCOUNT = of("update_service_account")

            @JvmField val DELETE_SERVICE_ACCOUNT = of("delete_service_account")

            @JvmField val CREATE_TENANT = of("create_tenant")

            @JvmField val CREATE_FILTER_VIEW = of("create_filter_view")

            @JvmField val UPDATE_FILTER_VIEW = of("update_filter_view")

            @JvmField val RENAME_FILTER_VIEW = of("rename_filter_view")

            @JvmField val DELETE_FILTER_VIEW = of("delete_filter_view")

            @JvmField val CREATE_REDACTION_RULE = of("create_redaction_rule")

            @JvmField val UPDATE_REDACTION_RULE = of("update_redaction_rule")

            @JvmField val DELETE_REDACTION_RULE = of("delete_redaction_rule")

            @JvmField val UPDATE_REDACTION_SETTINGS = of("update_redaction_settings")

            @JvmField val CREATE_INSIGHTS_JOB = of("create_insights_job")

            @JvmField val CREATE_INSIGHTS_JOB_CONFIG = of("create_insights_job_config")

            @JvmField val UPDATE_INSIGHTS_JOB_CONFIG = of("update_insights_job_config")

            @JvmField val DELETE_INSIGHTS_JOB_CONFIG = of("delete_insights_job_config")

            @JvmField val UPDATE_INSIGHTS_JOB = of("update_insights_job")

            @JvmField val DELETE_INSIGHTS_JOB = of("delete_insights_job")

            @JvmField val READ_CHARTS = of("read_charts")

            @JvmField val READ_CHART_PREVIEW = of("read_chart_preview")

            @JvmField val READ_CHART = of("read_chart")

            @JvmField val READ_CHART_SECTION = of("read_chart_section")

            @JvmField val VALIDATE_EXAMPLE = of("validate_example")

            @JvmField val VALIDATE_EXAMPLES = of("validate_examples")

            @JvmField val READ_SHARED_DELTA = of("read_shared_delta")

            @JvmField val READ_SHARED_DELTA_STREAM = of("read_shared_delta_stream")

            @JvmField val GENERATE_SHARED_DATASET_QUERY = of("generate_shared_dataset_query")

            @JvmField val GENERATE_RUNS_QUERY = of("generate_runs_query")

            @JvmField val READ_TRACING_DASHBOARD = of("read_tracing_dashboard")

            @JvmField val GENERATE_INSIGHTS_JOB_CONFIG = of("generate_insights_job_config")

            @JvmField val READ_DATASET_DELTA = of("read_dataset_delta")

            @JvmField val DELETE_PENDING_WORKSPACE_INVITE = of("delete_pending_workspace_invite")

            @JvmField val CLAIM_PENDING_WORKSPACE_INVITE = of("claim_pending_workspace_invite")

            @JvmField val LIST_ANNOTATION_QUEUES = of("list_annotation_queues")

            @JvmField val GET_ANNOTATION_QUEUE = of("get_annotation_queue")

            @JvmField val GET_ANNOTATION_QUEUE_RUNS = of("get_annotation_queue_runs")

            @JvmField val GET_ANNOTATION_QUEUE_RUN = of("get_annotation_queue_run")

            @JvmField val GET_ANNOTATION_QUEUES_FOR_RUN = of("get_annotation_queues_for_run")

            @JvmField val GET_ANNOTATION_QUEUE_SIZE = of("get_annotation_queue_size")

            @JvmField
            val GET_ANNOTATION_QUEUE_ARCHIVED_SIZE = of("get_annotation_queue_archived_size")

            @JvmField val GET_ANNOTATION_QUEUE_TOTAL_SIZE = of("get_annotation_queue_total_size")

            @JvmField val RESOLVE_ANNOTATION_QUEUE_RUN = of("resolve_annotation_queue_run")

            @JvmField val GET_AUDIT_LOGS = of("get_audit_logs")

            @JvmField val GET_SSO_SETTINGS = of("get_sso_settings")

            @JvmField val LIST_BULK_EXPORTS = of("list_bulk_exports")

            @JvmField val LIST_BULK_EXPORT_DESTINATIONS = of("list_bulk_export_destinations")

            @JvmField val GET_BULK_EXPORT = of("get_bulk_export")

            @JvmField val GET_BULK_EXPORT_RUNS = of("get_bulk_export_runs")

            @JvmField val GET_BULK_EXPORT_RUN = of("get_bulk_export_run")

            @JvmField val GET_BULK_EXPORT_RUNS_FILTERED = of("get_bulk_export_runs_filtered")

            @JvmField val LIST_CHART_SECTIONS = of("list_chart_sections")

            @JvmField val GET_DATASET_VERSIONS = of("get_dataset_versions")

            @JvmField val DIFF_DATASET_VERSIONS = of("diff_dataset_versions")

            @JvmField val GET_DATASET_VERSION = of("get_dataset_version")

            @JvmField val READ_DATASET_SHARE_STATE = of("read_dataset_share_state")

            @JvmField val COUNT_EXAMPLES = of("count_examples")

            @JvmField val LIST_FEEDBACK_FORMULAS = of("list_feedback_formulas")

            @JvmField val GET_FEEDBACK_FORMULA = of("get_feedback_formula")

            @JvmField val LIST_FEEDBACK_CONFIGS = of("list_feedback_configs")

            @JvmField val GET_MCP_TOOLS = of("get_mcp_tools")

            @JvmField val MCP_PROXY_GET = of("mcp_proxy_get")

            @JvmField val GET_ONBOARDING_STATE = of("get_onboarding_state")

            @JvmField val READ_MODEL_PRICE_MAP = of("read_model_price_map")

            @JvmField val LIST_ORGANIZATIONS = of("list_organizations")

            @JvmField val GET_ORGANIZATION_INFO = of("get_organization_info")

            @JvmField val GET_ORGANIZATION_BILLING_INFO = of("get_organization_billing_info")

            @JvmField val GET_ORG_DASHBOARD = of("get_org_dashboard")

            @JvmField val GET_COMPANY_INFO = of("get_company_info")

            @JvmField val LIST_ORGANIZATION_ROLES = of("list_organization_roles")

            @JvmField val LIST_PERMISSIONS = of("list_permissions")

            @JvmField
            val LIST_PENDING_ORGANIZATION_INVITES = of("list_pending_organization_invites")

            @JvmField val LIST_ORG_MEMBERS = of("list_org_members")

            @JvmField val GET_ORG_USAGE = of("get_org_usage")

            @JvmField val GET_GRANULAR_USAGE_TRACES = of("get_granular_usage_traces")

            @JvmField val EXPORT_GRANULAR_USAGE_TRACES_CSV = of("export_granular_usage_traces_csv")

            @JvmField val GET_GRANULAR_USAGE_DEPLOYMENTS = of("get_granular_usage_deployments")

            @JvmField
            val EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV = of("export_granular_usage_deployments_csv")

            @JvmField val EXPORT_USAGE_BACKFILL_CSV = of("export_usage_backfill_csv")

            @JvmField val GET_LOGIN_METHODS = of("get_login_methods")

            @JvmField val GET_SSO_SETTINGS_CURRENT = of("get_sso_settings_current")

            @JvmField val LIST_ORG_SERVICE_KEYS = of("list_org_service_keys")

            @JvmField val LIST_ORG_PERSONAL_ACCESS_TOKENS = of("list_org_personal_access_tokens")

            @JvmField
            val LIST_ALL_ORG_PERSONAL_ACCESS_TOKENS = of("list_all_org_personal_access_tokens")

            @JvmField val LIST_SERVICE_ACCOUNTS = of("list_service_accounts")

            @JvmField val GET_SERVICE_ACCOUNT = of("get_service_account")

            @JvmField val LIST_FILTER_VIEWS = of("list_filter_views")

            @JvmField val GET_FILTER_VIEW = of("get_filter_view")

            @JvmField val LIST_INSIGHTS_JOBS = of("list_insights_jobs")

            @JvmField val LIST_INSIGHTS_JOB_CONFIGS = of("list_insights_job_configs")

            @JvmField val GET_INSIGHTS_JOB = of("get_insights_job")

            @JvmField val GET_INSIGHTS_JOB_RUNS = of("get_insights_job_runs")

            @JvmField val GET_RUN_CLUSTER = of("get_run_cluster")

            @JvmField val GET_USAGE_LIMITS = of("get_usage_limits")

            @JvmField val GET_ORG_USAGE_LIMITS = of("get_org_usage_limits")

            @JvmField val LIST_WORKSPACES = of("list_workspaces")

            @JvmField val LIST_PENDING_WORKSPACE_INVITES = of("list_pending_workspace_invites")

            @JvmField val GET_WORKSPACE_STATS = of("get_workspace_stats")

            @JvmField val LIST_WORKSPACE_MEMBERS = of("list_workspace_members")

            @JvmField val GET_SHARED_TOKENS = of("get_shared_tokens")

            @JvmField val GET_WORKSPACE_USAGE_LIMITS_INFO = of("get_workspace_usage_limits_info")

            @JvmField val LIST_TAG_KEYS = of("list_tag_keys")

            @JvmField val GET_TAG_KEY = of("get_tag_key")

            @JvmField val LIST_TAG_VALUES = of("list_tag_values")

            @JvmField val GET_TAG_VALUE = of("get_tag_value")

            @JvmField val LIST_TAGS = of("list_tags")

            @JvmField val LIST_TAGS_FOR_RESOURCE = of("list_tags_for_resource")

            @JvmField val LIST_TAGGINGS = of("list_taggings")

            @JvmField val GET_SHARED_EXAMPLES_COUNT = of("get_shared_examples_count")

            @JvmField val LIST_DATASETS = of("list_datasets")

            @JvmField val LIST_DATASET_VERSIONS = of("list_dataset_versions")

            @JvmField val LIST_EXAMPLES = of("list_examples")

            @JvmField val GET_EXAMPLE = of("get_example")

            @JvmField val GET_EXPERIMENT_VIEW_OVERRIDES = of("get_experiment_view_overrides")

            @JvmField val GET_EXPERIMENT_VIEW_OVERRIDE = of("get_experiment_view_override")

            @JvmField val GET_DATASET_COMPARISON_VIEW = of("get_dataset_comparison_view")

            @JvmField val STREAM_DATASET_COMPARISON_VIEW = of("stream_dataset_comparison_view")

            @JvmField val STREAM_FEEDBACK_DELTA = of("stream_feedback_delta")

            @JvmField val READ_COMPARATIVE_EXPERIMENTS = of("read_comparative_experiments")

            @JvmField val STREAM_GROUPED_EXPERIMENTS = of("stream_grouped_experiments")

            @JvmField val READ_TRACER_SESSION = of("read_tracer_session")

            @JvmField val GET_RUN_URL = of("get_run_url")

            @JvmField val QUERY_RUN = of("query_run")

            @JvmField val QUERY_RUNS = of("query_runs")

            @JvmField val BATCH_QUERY_RUNS = of("batch_query_runs")

            @JvmField val QUERY_TRACE = of("query_trace")

            @JvmField val QUERY_TRACES = of("query_traces")

            @JvmField val QUERY_TRACE_MESSAGES = of("query_trace_messages")

            @JvmField val BATCH_QUERY_TRACE_MESSAGES = of("batch_query_trace_messages")

            @JvmField val QUERY_THREAD_MESSAGES = of("query_thread_messages")

            @JvmField val QUERY_SINGLE_THREAD_STATS = of("query_single_thread_stats")

            @JvmField val QUERY_THREAD_STATS = of("query_thread_stats")

            @JvmField val QUERY_THREAD_TRACES = of("query_thread_traces")

            @JvmField val QUERY_THREADS = of("query_threads")

            @JvmField val LIST_GITHUB_THREAD_OUTCOMES = of("list_github_thread_outcomes")

            @JvmField val QUERY_GITHUB_THREAD_OUTCOMES = of("query_github_thread_outcomes")

            @JvmField val LIST_PAIRWISE_QUEUES = of("list_pairwise_queues")

            @JvmField val GET_PAIRWISE_QUEUE = of("get_pairwise_queue")

            @JvmField val LIST_PAIRWISE_ENTRIES = of("list_pairwise_entries")

            @JvmField val READ_RUN = of("read_run")

            @JvmField val READ_RUNS = of("read_runs")

            @JvmField val READ_EXAMPLE = of("read_example")

            @JvmField val READ_EXAMPLES = of("read_examples")

            @JvmField val READ_FEEDBACK = of("read_feedback")

            @JvmField val READ_FEEDBACKS = of("read_feedbacks")

            @JvmField val CREATE_LICENSE_SHARE_LINK = of("create_license_share_link")

            @JvmField val CREATE_PROVISIONED_SAAS_ORG = of("create_provisioned_saas_org")

            @JvmField val MINT_SELF_HOSTED_LICENSE = of("mint_self_hosted_license")

            @JvmField val INVITE_PROVISIONED_ORG_MEMBER = of("invite_provisioned_org_member")

            @JvmField val CREATE_SELF_HOSTED_CUSTOMER = of("create_self_hosted_customer")

            @JvmField val UPDATE_SELF_HOSTED_CUSTOMER = of("update_self_hosted_customer")

            @JvmField val UPDATE_SELF_HOSTED_LICENSE = of("update_self_hosted_license")

            @JvmField val GET_SELF_HOSTED_CUSTOMER = of("get_self_hosted_customer")

            @JvmField val GET_PROVISIONED_SAAS_ORG = of("get_provisioned_saas_org")

            @JvmField val UPDATE_PROVISIONED_SAAS_ORG = of("update_provisioned_saas_org")

            @JvmField val GET_ENTITLEMENTS = of("get_entitlements")

            @JvmField val UPDATE_ENTITLEMENTS = of("update_entitlements")

            @JvmField val DELETE_ENTITLEMENTS = of("delete_entitlements")

            @JvmField val CREATE_OAUTH_CLIENT = of("create_oauth_client")

            @JvmField val UPDATE_OAUTH_CLIENT = of("update_oauth_client")

            @JvmField val DELETE_OAUTH_CLIENT = of("delete_oauth_client")

            @JvmField val ROTATE_OAUTH_CLIENT_SECRET = of("rotate_oauth_client_secret")

            @JvmField val REVOKE_OAUTH_GRANT = of("revoke_oauth_grant")

            @JvmField val CREATE_CUSTOM_APP = of("create_custom_app")

            @JvmField val LIST_CUSTOM_APPS = of("list_custom_apps")

            @JvmField val UPDATE_CUSTOM_APP = of("update_custom_app")

            @JvmField val DELETE_CUSTOM_APP = of("delete_custom_app")

            @JvmField val BULK_DELETE_CUSTOM_APPS = of("bulk_delete_custom_apps")

            @JvmField val UPDATE_CUSTOM_APP_SHARE = of("update_custom_app_share")

            @JvmField val UPDATE_CUSTOM_APP_CLAIM = of("update_custom_app_claim")

            @JvmField val DOWNLOAD_CUSTOM_APP_SOURCE = of("download_custom_app_source")

            @JvmField
            val CREATE_CUSTOM_APP_EDITING_CREDENTIAL = of("create_custom_app_editing_credential")

            @JvmField
            val CREATE_CUSTOM_APP_EDITING_SANDBOX = of("create_custom_app_editing_sandbox")

            @JvmField
            val DELETE_CUSTOM_APP_EDITING_SANDBOX = of("delete_custom_app_editing_sandbox")

            @JvmField val CREATE_TASKSET = of("create_taskset")

            @JvmField val UPDATE_TASKSET = of("update_taskset")

            @JvmField val DELETE_TASKSET = of("delete_taskset")

            @JvmField val CREATE_TASKSET_VERSION = of("create_taskset_version")

            @JvmField val DOWNLOAD_TASKSET_BUNDLE = of("download_taskset_bundle")

            @JvmField val CREATE_TASKSET_TASK = of("create_taskset_task")

            @JvmField val CREATE_TASKSET_TASK_VERSION = of("create_taskset_task_version")

            @JvmField val DELETE_TASKSET_TASK = of("delete_taskset_task")

            @JvmField val GET_TASKSET_TASK_FILE_CONTENT = of("get_taskset_task_file_content")

            @JvmField val CREATE_TASKSET_WORLD = of("create_taskset_world")

            @JvmField val CREATE_TASKSET_WORLD_VERSION = of("create_taskset_world_version")

            @JvmField val GET_TASKSET_WORLD_FILE_CONTENT = of("get_taskset_world_file_content")

            @JvmField val CREATE_TASKSET_RUN = of("create_taskset_run")

            @JvmField val CANCEL_TASKSET_RUN = of("cancel_taskset_run")

            @JvmField val UPLOAD_TASKSET_RUN_ARTIFACTS = of("upload_taskset_run_artifacts")

            @JvmField val DOWNLOAD_TASKSET_RUN_ARTIFACTS = of("download_taskset_run_artifacts")

            @JvmField val CREATE_TASKSET_BUILD_REPLY = of("create_taskset_build_reply")

            @JvmField val CANCEL_TASKSET_BUILD = of("cancel_taskset_build")

            @JvmField val RESOLVE_TASKSET_BUILD_FLAG = of("resolve_taskset_build_flag")

            @JvmField val RESOLVE_TASKSET_BUILD_BLOCKER = of("resolve_taskset_build_blocker")

            @JvmField val CREATE_SIMULATION = of("create_simulation")

            @JvmField val UPDATE_SIMULATION = of("update_simulation")

            @JvmField val DELETE_SIMULATION = of("delete_simulation")

            @JvmField val GET_SIMULATION_FILE_CONTENT = of("get_simulation_file_content")

            @JvmField val DOWNLOAD_SIMULATION_BUNDLE = of("download_simulation_bundle")

            @JvmField val UPLOAD_SIMULATION_WORLD = of("upload_simulation_world")

            @JvmField
            val UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH = of("upload_simulation_agent_service_graph")

            @JvmField val UPLOAD_SIMULATION_TASK = of("upload_simulation_task")

            @JvmField val DELETE_SIMULATION_TASK = of("delete_simulation_task")

            @JvmField val CREATE_SIMULATION_VERSION = of("create_simulation_version")

            @JvmField val CREATE_SIMULATION_BUILD_REPLY = of("create_simulation_build_reply")

            @JvmField val CANCEL_SIMULATION_BUILD = of("cancel_simulation_build")

            @JvmField val RESUME_SIMULATION_BUILD = of("resume_simulation_build")

            @JvmField val PUBLISH_SIMULATION_VERSION = of("publish_simulation_version")

            @JvmField val CREATE_SIMULATION_RUN = of("create_simulation_run")

            @JvmField val UPLOAD_SIMULATION_RUN_WORLD = of("upload_simulation_run_world")

            @JvmField
            val UPLOAD_SIMULATION_RUN_AGENT_SERVICE_GRAPH =
                of("upload_simulation_run_agent_service_graph")

            @JvmField val UPLOAD_SIMULATION_RUN_TASK = of("upload_simulation_run_task")

            @JvmField val DELETE_SIMULATION_RUN_TASK = of("delete_simulation_run_task")

            @JvmField val START_SIMULATION_RUN = of("start_simulation_run")

            @JvmField val CANCEL_SIMULATION_RUN = of("cancel_simulation_run")

            @JvmField val DOWNLOAD_SIMULATION_RUN_BUNDLE = of("download_simulation_run_bundle")

            @JvmField val UPLOAD_SIMULATION_RUN_ARTIFACTS = of("upload_simulation_run_artifacts")

            @JvmField
            val DOWNLOAD_SIMULATION_RUN_ARTIFACTS = of("download_simulation_run_artifacts")

            @JvmField
            val CREATE_SIMULATION_FLAG_OR_BLOCKER = of("create_simulation_flag_or_blocker")

            @JvmField
            val RESOLVE_SIMULATION_FLAG_OR_BLOCKER = of("resolve_simulation_flag_or_blocker")

            @JvmField val CREATE_RED_TEAM_TARGET = of("create_red_team_target")

            @JvmField val CREATE_RED_TEAM_RUN = of("create_red_team_run")

            @JvmField val CANCEL_RED_TEAM_RUN = of("cancel_red_team_run")

            @JvmField val UPDATE_RED_TEAM_TARGET = of("update_red_team_target")

            @JvmField val UPDATE_RED_TEAM_ISSUE = of("update_red_team_issue")

            @JvmField val TEST_RED_TEAM_CONNECTION = of("test_red_team_connection")

            @JvmField val REFRESH_RED_TEAM_DISCOVERY = of("refresh_red_team_discovery")

            @JvmField val TEST_OP_GENERIC = of("test_op_generic")

            @JvmStatic fun of(value: String) = Operation(JsonField.of(value))
        }

        /** An enum containing [Operation]'s known values. */
        enum class Known {
            CREATE_API_KEY,
            DELETE_API_KEY,
            CREATE_PERSONAL_ACCESS_TOKEN,
            DELETE_PERSONAL_ACCESS_TOKEN,
            REVOKE_PERSONAL_ACCESS_TOKEN,
            REINSTATE_PERSONAL_ACCESS_TOKEN,
            CREATE_SERVICE_KEY,
            DELETE_SERVICE_KEY,
            UPDATE_SERVICE_KEY,
            CREATE_ROLE,
            UPDATE_ROLE,
            DELETE_ROLE,
            UPSERT_ROLE_RESTRICTION,
            INVITE_USER_TO_ORG,
            INVITE_USERS_TO_ORG_BATCH,
            ADD_BASIC_AUTH_USERS_TO_ORG,
            UPDATE_BASIC_AUTH_USER,
            DELETE_ORG_PENDING_MEMBER,
            UPDATE_ORG_PENDING_MEMBER,
            DELETE_ORG_MEMBER,
            UPDATE_ORG_MEMBER,
            CREATE_SSO_SETTINGS,
            UPDATE_SSO_SETTINGS,
            DELETE_SSO_SETTINGS,
            UPDATE_DEFAULT_SSO_PROVISION_ORGANIZATION,
            UPDATE_LOGIN_METHODS,
            CREATE_OIDC_INTEGRATION,
            UPDATE_OIDC_INTEGRATION,
            DELETE_OIDC_INTEGRATION,
            CREATE_FEDERATION_RULE,
            UPDATE_FEDERATION_RULE,
            DELETE_FEDERATION_RULE,
            CREATE_OIDC_SSO_SETTINGS,
            UPDATE_OIDC_SSO_SETTINGS,
            DELETE_OIDC_SSO_SETTINGS,
            DELETE_OIDC_SSO_LOGIN_METHOD,
            UPDATE_SSO_LOGIN_PROTOCOL,
            UPDATE_ORGANIZATION_INFO,
            UPDATE_BUSINESS_INFO,
            UPDATE_PAYMENT_PLAN,
            UPDATE_PAYMENT_METHOD,
            CREATE_PAYMENT_SETUP_INTENT,
            CREATE_PAYMENT_CHECKOUT_SESSION,
            CONFIRM_PAYMENT_CHECKOUT_SESSION,
            CREATE_PAYMENT_ACCOUNT_LINK,
            CREATE_WORKSPACE,
            UPDATE_WORKSPACE,
            DELETE_WORKSPACE,
            ADD_MEMBER_TO_WORKSPACE,
            ADD_MEMBERS_TO_WORKSPACE_BATCH,
            DELETE_WORKSPACE_MEMBER,
            UPDATE_WORKSPACE_MEMBER,
            DELETE_WORKSPACE_PENDING_MEMBER,
            UPDATE_WORKSPACE_PENDING_MEMBER,
            READ_WORKSPACE_ENCRYPTED_SECRETS,
            READ_WORKSPACE_SECRETS,
            UPDATE_WORKSPACE_SECRETS,
            DELETE_WORKSPACE_SECRET,
            UPSERT_WORKSPACE_SECRET,
            READ_ORG_ENCRYPTED_SECRETS,
            UPDATE_ORG_SECRETS,
            UNSHARE_ENTITIES,
            UPSERT_SLACK_APP_CONFIGURATION,
            DELETE_SLACK_APP_CONFIGURATION,
            UPSERT_GITHUB_APP_CONFIGURATION,
            UPDATE_GITHUB_APP_CONFIGURATION,
            DELETE_GITHUB_APP_CONFIGURATION,
            UPSERT_BUILTIN_OAUTH_APP,
            DELETE_BUILTIN_OAUTH_APP,
            UPSERT_GITLAB_CONNECTION,
            DELETE_GITLAB_CONNECTION,
            SET_TENANT_HANDLE,
            CREATE_TAG_KEY,
            UPDATE_TAG_KEY,
            DELETE_TAG_KEY,
            CREATE_TAG_VALUE,
            UPDATE_TAG_VALUE,
            DELETE_TAG_VALUE,
            CREATE_TAGGING,
            DELETE_TAGGING,
            CREATE_AGENT,
            CREATE_AGENT_ENVIRONMENT,
            UPDATE_AGENT,
            DELETE_AGENT,
            CREATE_AGENT_RUNTIME_BINDING,
            UPDATE_AGENT_RUNTIME,
            CREATE_AGENT_ENVIRONMENT_API_KEY,
            DELETE_AGENT_ENVIRONMENT_API_KEY,
            CREATE_AGENT_FEDERATED_LOGIN,
            DELETE_AGENT_FEDERATED_LOGIN,
            DISABLE_AGENT_ENVIRONMENT,
            ENABLE_AGENT_ENVIRONMENT,
            CREATE_TRACER_SESSION,
            UPDATE_TRACER_SESSION,
            DELETE_TRACER_SESSION,
            DELETE_TRACER_SESSIONS,
            LIST_RULES,
            DELETE_RUNS,
            SHARE_RUN,
            UNSHARE_RUN,
            SHARE_THREAD,
            UNSHARE_THREAD,
            CREATE_DATASET,
            CREATE_CSV_DATASET,
            CREATE_EXPERIMENT_VIA_UPLOAD,
            CREATE_PLAYGROUND_EXPERIMENT,
            CREATE_COMPARATIVE_EXPERIMENT,
            DELETE_COMPARATIVE_EXPERIMENT,
            DELETE_DATASET,
            DELETE_DATASETS,
            UPDATE_DATASET,
            UPDATE_DATASET_VERSION,
            UPDATE_DATASET_SPLITS,
            SHARE_DATASET,
            UNSHARE_DATASET,
            CLONE_DATASET,
            DOWNLOAD_DATASET,
            CREATE_EXAMPLE,
            CREATE_EXAMPLES,
            UPDATE_EXAMPLE,
            UPDATE_EXAMPLES,
            UPDATE_EXAMPLES_METADATA,
            SYNC_EXAMPLES,
            DELETE_EXAMPLE,
            DELETE_EXAMPLES,
            CREATE_BULK_EXPORT,
            CANCEL_BULK_EXPORT,
            READ_BULK_EXPORT_DESTINATION,
            CREATE_BULK_EXPORT_DESTINATION,
            UPDATE_BULK_EXPORT_DESTINATION,
            DELETE_BULK_EXPORT_DESTINATION,
            UPDATE_TTL_SETTINGS,
            UPDATE_WORKSPACE_PAT_ACCESS_POLICY,
            UPDATE_USAGE_LIMIT,
            DELETE_USAGE_LIMIT,
            CREATE_MODEL_PRICE_MAP,
            UPDATE_MODEL_PRICE_MAP,
            DELETE_MODEL_PRICE_MAP,
            CREATE_CHART,
            UPDATE_CHART,
            DELETE_CHART,
            CREATE_CHART_SECTION,
            UPDATE_CHART_SECTION,
            DELETE_CHART_SECTION,
            CLONE_CHART_SECTION,
            CREATE_ORG_CHART,
            UPDATE_ORG_CHART,
            DELETE_ORG_CHART,
            CREATE_ORG_CHART_SECTION,
            UPDATE_ORG_CHART_SECTION,
            DELETE_ORG_CHART_SECTION,
            CREATE_PROMPT_WEBHOOK,
            UPDATE_PROMPT_WEBHOOK,
            DELETE_PROMPT_WEBHOOK,
            TEST_PROMPT_WEBHOOK,
            CREATE_DEPLOYMENT,
            UPDATE_DEPLOYMENT,
            DELETE_DEPLOYMENT,
            CANCEL_DEPLOYMENT_RUNS,
            RUN_DEPLOYMENT_ON_BEHALF_OF,
            ACT_ON_DEPLOYMENT_ON_BEHALF_OF,
            UPDATE_DEPLOYMENT_RUN_ON_BEHALF_OF,
            CREATE_ACCESS_POLICY,
            DELETE_ACCESS_POLICY,
            LIST_ACCESS_POLICIES,
            READ_ACCESS_POLICY,
            UPDATE_ACCESS_POLICY,
            ATTACH_ACCESS_POLICIES,
            DETACH_ACCESS_POLICIES,
            READ_ROLE_ACCESS_POLICIES,
            READ_TEAM_ACCESS_POLICIES,
            CREATE_TEAM,
            UPDATE_TEAM,
            DELETE_TEAM,
            ADD_TEAM_MEMBERS,
            ATTACH_TEAM_ACCESS_POLICY,
            DETACH_TEAM_ACCESS_POLICY,
            REMOVE_TEAM_MEMBER,
            CREATE_TEAM_WORKSPACE_GRANT,
            UPDATE_TEAM_WORKSPACE_GRANT,
            DELETE_TEAM_WORKSPACE_GRANT,
            READ_USER_GROUP_ACCESS_POLICIES,
            CREATE_USER_GROUP,
            UPDATE_USER_GROUP,
            DELETE_USER_GROUP,
            ADD_USER_GROUP_MEMBERS,
            ATTACH_USER_GROUP_ACCESS_POLICY,
            DETACH_USER_GROUP_ACCESS_POLICY,
            REMOVE_USER_GROUP_MEMBER,
            CREATE_USER_GROUP_WORKSPACE_GRANT,
            UPDATE_USER_GROUP_WORKSPACE_GRANT,
            DELETE_USER_GROUP_WORKSPACE_GRANT,
            CREATE_SCIM_TOKEN,
            UPDATE_SCIM_TOKEN,
            DELETE_SCIM_TOKEN,
            CREATE_SCIM_USER,
            UPDATE_SCIM_USER,
            DELETE_SCIM_USER,
            CREATE_SCIM_GROUP,
            UPDATE_SCIM_GROUP,
            DELETE_SCIM_GROUP,
            CREATE_PROMPT_CANVAS_QUICK_ACTION,
            UPDATE_PROMPT_CANVAS_QUICK_ACTION,
            DELETE_PROMPT_CANVAS_QUICK_ACTION,
            CREATE_FLEET_USAGE_LIMIT,
            UPDATE_FLEET_USAGE_LIMIT,
            DELETE_FLEET_USAGE_LIMIT,
            UPDATE_CREDENTIAL,
            DELETE_CREDENTIAL,
            CREATE_EXPERIMENT_VIEW_OVERRIDE,
            UPDATE_EXPERIMENT_VIEW_OVERRIDE,
            DELETE_EXPERIMENT_VIEW_OVERRIDE,
            CREATE_ALERT_RULE,
            UPDATE_ALERT_RULE,
            DELETE_ALERT_RULE,
            TEST_ALERT_RULE,
            CREATE_FORGE_CONFIGURATION,
            UPDATE_FORGE_CONFIGURATION,
            DELETE_FORGE_CONFIGURATION,
            TRIGGER_FORGE_CONFIGURATION,
            ADD_ANNOTATION_QUEUE_REVIEWER,
            REMOVE_ANNOTATION_QUEUE_REVIEWER,
            GET_ANNOTATION_QUEUE_REVIEWERS,
            CREATE_CUSTOM_VIEW,
            UPDATE_CUSTOM_VIEW,
            DELETE_CUSTOM_VIEW,
            ADD_ITEMS_TO_ANNOTATION_QUEUE,
            DELETE_ANNOTATION_QUEUE_ITEM,
            UPDATE_ANNOTATION_QUEUE_ITEM,
            SET_ANNOTATION_QUEUE_ITEM_FINAL,
            CLEAR_ANNOTATION_QUEUE_ITEM_FINAL,
            UPDATE_ANNOTATION_QUEUE_ITEM_REVIEW,
            GET_ANNOTATION_QUEUE_ITEM_REVIEWS,
            GET_ANNOTATION_QUEUE_ITEMS,
            SUBMIT_NPS_RESPONSE,
            SUBMIT_PRODUCT_FEEDBACK,
            UPDATE_TRACE_FLIGHT_SCORE,
            CREATE_RESOURCE_GRANT,
            UPDATE_RESOURCE_GRANT,
            DELETE_RESOURCE_GRANT,
            PROMOTE_ORG_RESOURCE,
            LIST_ORG_RESOURCES,
            REMOVE_ORG_RESOURCE,
            CREATE_APPROVAL_RULE,
            UPDATE_APPROVAL_RULE,
            DELETE_APPROVAL_RULE,
            DECIDE_APPROVAL_REQUEST,
            CREATE_SNOWFLAKE_INSTALLATION,
            DISABLE_SNOWFLAKE_INSTALLATION,
            CREATE_MCP_SERVER,
            UPDATE_MCP_SERVER,
            DELETE_MCP_SERVER,
            REGISTER_MCP_SERVER_OAUTH,
            CREATE_MCP_CREDENTIAL_SESSION,
            INVOKE_MCP_SERVER,
            INVOKE_MCP_GATEWAY,
            CREATE_MCP_GATEWAY,
            UPDATE_MCP_GATEWAY,
            DELETE_MCP_GATEWAY,
            REFRESH_MCP_GATEWAY_TOOLS,
            UPDATE_MCP_OIDC_CONNECTION,
            DELETE_MCP_OIDC_CONNECTION,
            CREATE_MCP_PROFILE,
            UPDATE_MCP_PROFILE,
            DELETE_MCP_PROFILE,
            CREATE_AGENT_POLICY,
            UPDATE_AGENT_POLICY,
            DELETE_AGENT_POLICY,
            CREATE_CREDENTIAL,
            READ_CREDENTIAL_SECRET,
            READ_CREDENTIAL_OAUTH2,
            CREATE_OAUTH_PROVIDER,
            UPDATE_OAUTH_PROVIDER,
            DELETE_OAUTH_PROVIDER,
            START_OAUTH_CONNECTION,
            CONFIRM_OAUTH_CONNECTION,
            COMPLETE_OAUTH_CONNECTION,
            START_AGENT_AUTH_SECRET_INPUT,
            CREATE_AGENT_AUTH_CONNECTION,
            UPDATE_AGENT_AUTH_CONNECTION,
            DELETE_AGENT_AUTH_CONNECTION,
            UPDATE_AGENT_AUTH_APP,
            DELETE_AGENT_AUTH_APP,
            CREATE_AGENT_AUTH_APP_INSTALLATION,
            DELETE_AGENT_AUTH_APP_INSTALLATION,
            CREATE_AGENT_AUTH_OIDC_INTEGRATION,
            UPDATE_AGENT_AUTH_OIDC_INTEGRATION,
            DELETE_AGENT_AUTH_OIDC_INTEGRATION,
            CREATE_AGENT_AUTH_OUTBOUND_IDENTITY,
            UPDATE_AGENT_AUTH_OUTBOUND_IDENTITY,
            DELETE_AGENT_AUTH_OUTBOUND_IDENTITY,
            ISSUE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN,
            EXCHANGE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN,
            UPDATE_AGENT_AUTH_SETTINGS,
            RESOLVE_AGENT_AUTH_AGENT,
            LINK_AGENT_AUTH_PRINCIPAL_IDENTITY,
            UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY,
            CREATE_AGENT_AUTH_APP,
            CREATE_DEPLOYMENTS_GITHUB_REPOSITORY,
            MINT_AGENT_ACCESS_TOKEN,
            EXCHANGE_WORKLOAD_TOKEN,
            ACCESS_RESOURCE_WITH_OVERSIGHT,
            CREATE_CHANNEL_SUBSCRIPTION,
            DELETE_CHANNEL_SUBSCRIPTION,
            CREATE_TOOL,
            UPDATE_TOOL,
            DELETE_TOOL,
            CREATE_CONNECTION,
            UPDATE_CONNECTION,
            DELETE_CONNECTION,
            CREATE_MCP_VENDOR_SETTINGS,
            UPDATE_MCP_VENDOR_SETTINGS,
            DELETE_MCP_VENDOR_SETTINGS,
            CREATE_EVALUATOR,
            UPDATE_EVALUATOR,
            DELETE_EVALUATOR,
            BULK_DELETE_EVALUATORS,
            TEST_EVALUATOR,
            UPSERT_FEATURE_DEFAULT_MODEL,
            DELETE_FEATURE_DEFAULT_MODEL,
            UPSERT_FEATURE_DISABLED_MODEL,
            DELETE_FEATURE_DISABLED_MODEL,
            CREATE_FLEET_WEBHOOK,
            UPDATE_FLEET_WEBHOOK,
            DELETE_FLEET_WEBHOOK,
            TEST_FLEET_WEBHOOK,
            CREATE_WEBHOOK_DESTINATION,
            UPDATE_WEBHOOK_DESTINATION,
            DELETE_WEBHOOK_DESTINATION,
            TEST_WEBHOOK_DESTINATION,
            CREATE_COMMIT,
            CREATE_HUB_ENVIRONMENT,
            UPDATE_HUB_ENVIRONMENT,
            DELETE_HUB_ENVIRONMENT,
            CREATE_DIRECTORY_COMMIT,
            DELETE_DIRECTORY,
            CREATE_GATEWAY_POLICY,
            UPDATE_GATEWAY_POLICY,
            DELETE_GATEWAY_POLICY,
            CONNECT_GATEWAY_VENDOR_ADMIN_KEY,
            DISCONNECT_GATEWAY_VENDOR_ADMIN_KEY,
            INVOKE_GATEWAY,
            PURCHASE_PREPAID_GATEWAY_PROVIDER_CREDITS,
            CREATE_SANDBOX_PROXY_PROFILE,
            UPDATE_SANDBOX_PROXY_PROFILE,
            DELETE_SANDBOX_PROXY_PROFILE,
            CREATE_SANDBOX_POLICY,
            UPDATE_SANDBOX_POLICY,
            DELETE_SANDBOX_POLICY,
            CREATE_COMPUTER_ENVIRONMENT,
            UPDATE_COMPUTER_ENVIRONMENT,
            ARCHIVE_COMPUTER_ENVIRONMENT,
            UPDATE_FLEET_FEEDBACK,
            DELETE_FLEET_FEEDBACK,
            TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION,
            LIST_SANDBOX_CLAIMS,
            GET_SANDBOX_CLAIM,
            GET_SANDBOX_CLAIM_STATUS,
            CREATE_SANDBOX_CLAIM,
            UPDATE_SANDBOX_CLAIM,
            DELETE_SANDBOX_CLAIM,
            BATCH_DELETE_SANDBOX_CLAIMS,
            START_SANDBOX_CLAIM,
            STOP_SANDBOX_CLAIM,
            GENERATE_SANDBOX_SERVICE_URL,
            GENERATE_SANDBOX_DOWNLOAD_URL,
            CAPTURE_SANDBOX_SNAPSHOT,
            LIST_SANDBOX_SNAPSHOTS,
            GET_SANDBOX_SNAPSHOT,
            CREATE_SANDBOX_SNAPSHOT,
            TAG_SANDBOX_SNAPSHOT,
            DELETE_SANDBOX_SNAPSHOT,
            LIST_SANDBOX_VOLUMES,
            GET_SANDBOX_VOLUME,
            CREATE_SANDBOX_VOLUME,
            CLONE_SANDBOX_VOLUME,
            UPDATE_SANDBOX_VOLUME,
            DELETE_SANDBOX_VOLUME,
            LIST_SANDBOX_REGISTRIES,
            GET_SANDBOX_REGISTRY,
            CREATE_SANDBOX_REGISTRY,
            UPDATE_SANDBOX_REGISTRY,
            DELETE_SANDBOX_REGISTRY,
            LIST_SANDBOX_FUNCTIONS,
            GET_SANDBOX_FUNCTION,
            CREATE_SANDBOX_FUNCTION,
            UPDATE_SANDBOX_FUNCTION,
            DEPLOY_SANDBOX_FUNCTION,
            DELETE_SANDBOX_FUNCTION,
            GENERATE_SANDBOX_FUNCTION_TOKEN,
            GET_SANDBOX_FUNCTION_LOGS,
            ACTIVATE_SANDBOX_CLUSTER,
            CORDON_SANDBOX_CLUSTER,
            RETIRE_SANDBOX_CLUSTER,
            UPDATE_SANDBOX_CLUSTER_VOLUME_UUID,
            UPDATE_SANDBOX_RECREATE_REFUSAL,
            MAP_SANDBOX_WORKSPACE_CLUSTER,
            UNMAP_SANDBOX_WORKSPACE_CLUSTER,
            REGISTER_SANDBOX_CLUSTER,
            ROTATE_SANDBOX_CLUSTER_SECRET,
            FINISH_SANDBOX_CLUSTER_ROTATION,
            SET_SANDBOX_CLUSTER_DEFAULT,
            FORGET_SANDBOX_CLUSTER,
            CREATE_DATA_PLANE,
            DELETE_DATA_PLANE,
            UPDATE_DATA_PLANE,
            CREATE_ANNOTATION_QUEUE,
            POPULATE_ANNOTATION_QUEUE,
            DELETE_ANNOTATION_QUEUE,
            DELETE_ANNOTATION_QUEUES,
            UPDATE_ANNOTATION_QUEUE,
            ADD_RUNS_TO_ANNOTATION_QUEUE,
            EXPORT_ANNOTATION_QUEUE,
            UPDATE_ANNOTATION_QUEUE_RUN,
            DELETE_ANNOTATION_QUEUE_RUN,
            DELETE_ANNOTATION_QUEUE_RUNS,
            CREATE_ANNOTATION_QUEUE_RUN_STATUS,
            CREATE_ANNOTATION_QUEUE_ITEM_STATUS,
            LOGIN,
            SEND_SSO_EMAIL_CONFIRMATION,
            CONFIRM_SSO_USER_EMAIL,
            PROVISION_SSO_USER,
            EXECUTE_CUSTOM_CODE,
            GENERATE_DATASET,
            EVALUATE_EXPERIMENT,
            CREATE_FEEDBACK,
            CREATE_FEEDBACK_FORMULA,
            UPDATE_FEEDBACK_FORMULA,
            DELETE_FEEDBACK_FORMULA,
            CREATE_FEEDBACK_CONFIG,
            UPDATE_FEEDBACK_CONFIG,
            DELETE_FEEDBACK_CONFIG,
            INVALIDATE_MCP_TOOLS_CACHE,
            MCP_PROXY,
            CREATE_ONBOARDING_STATE,
            UPDATE_ONBOARDING_STATE,
            CREATE_ORGANIZATION,
            DELETE_ORGANIZATION,
            DELETE_PENDING_ORGANIZATION_INVITE,
            CLAIM_PENDING_ORGANIZATION_INVITE,
            CREATE_PLAYGROUND_SETTINGS,
            UPDATE_PLAYGROUND_SETTINGS,
            DELETE_PLAYGROUND_SETTINGS,
            CREATE_SERVICE_ACCOUNT,
            UPDATE_SERVICE_ACCOUNT,
            DELETE_SERVICE_ACCOUNT,
            CREATE_TENANT,
            CREATE_FILTER_VIEW,
            UPDATE_FILTER_VIEW,
            RENAME_FILTER_VIEW,
            DELETE_FILTER_VIEW,
            CREATE_REDACTION_RULE,
            UPDATE_REDACTION_RULE,
            DELETE_REDACTION_RULE,
            UPDATE_REDACTION_SETTINGS,
            CREATE_INSIGHTS_JOB,
            CREATE_INSIGHTS_JOB_CONFIG,
            UPDATE_INSIGHTS_JOB_CONFIG,
            DELETE_INSIGHTS_JOB_CONFIG,
            UPDATE_INSIGHTS_JOB,
            DELETE_INSIGHTS_JOB,
            READ_CHARTS,
            READ_CHART_PREVIEW,
            READ_CHART,
            READ_CHART_SECTION,
            VALIDATE_EXAMPLE,
            VALIDATE_EXAMPLES,
            READ_SHARED_DELTA,
            READ_SHARED_DELTA_STREAM,
            GENERATE_SHARED_DATASET_QUERY,
            GENERATE_RUNS_QUERY,
            READ_TRACING_DASHBOARD,
            GENERATE_INSIGHTS_JOB_CONFIG,
            READ_DATASET_DELTA,
            DELETE_PENDING_WORKSPACE_INVITE,
            CLAIM_PENDING_WORKSPACE_INVITE,
            LIST_ANNOTATION_QUEUES,
            GET_ANNOTATION_QUEUE,
            GET_ANNOTATION_QUEUE_RUNS,
            GET_ANNOTATION_QUEUE_RUN,
            GET_ANNOTATION_QUEUES_FOR_RUN,
            GET_ANNOTATION_QUEUE_SIZE,
            GET_ANNOTATION_QUEUE_ARCHIVED_SIZE,
            GET_ANNOTATION_QUEUE_TOTAL_SIZE,
            RESOLVE_ANNOTATION_QUEUE_RUN,
            GET_AUDIT_LOGS,
            GET_SSO_SETTINGS,
            LIST_BULK_EXPORTS,
            LIST_BULK_EXPORT_DESTINATIONS,
            GET_BULK_EXPORT,
            GET_BULK_EXPORT_RUNS,
            GET_BULK_EXPORT_RUN,
            GET_BULK_EXPORT_RUNS_FILTERED,
            LIST_CHART_SECTIONS,
            GET_DATASET_VERSIONS,
            DIFF_DATASET_VERSIONS,
            GET_DATASET_VERSION,
            READ_DATASET_SHARE_STATE,
            COUNT_EXAMPLES,
            LIST_FEEDBACK_FORMULAS,
            GET_FEEDBACK_FORMULA,
            LIST_FEEDBACK_CONFIGS,
            GET_MCP_TOOLS,
            MCP_PROXY_GET,
            GET_ONBOARDING_STATE,
            READ_MODEL_PRICE_MAP,
            LIST_ORGANIZATIONS,
            GET_ORGANIZATION_INFO,
            GET_ORGANIZATION_BILLING_INFO,
            GET_ORG_DASHBOARD,
            GET_COMPANY_INFO,
            LIST_ORGANIZATION_ROLES,
            LIST_PERMISSIONS,
            LIST_PENDING_ORGANIZATION_INVITES,
            LIST_ORG_MEMBERS,
            GET_ORG_USAGE,
            GET_GRANULAR_USAGE_TRACES,
            EXPORT_GRANULAR_USAGE_TRACES_CSV,
            GET_GRANULAR_USAGE_DEPLOYMENTS,
            EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV,
            EXPORT_USAGE_BACKFILL_CSV,
            GET_LOGIN_METHODS,
            GET_SSO_SETTINGS_CURRENT,
            LIST_ORG_SERVICE_KEYS,
            LIST_ORG_PERSONAL_ACCESS_TOKENS,
            LIST_ALL_ORG_PERSONAL_ACCESS_TOKENS,
            LIST_SERVICE_ACCOUNTS,
            GET_SERVICE_ACCOUNT,
            LIST_FILTER_VIEWS,
            GET_FILTER_VIEW,
            LIST_INSIGHTS_JOBS,
            LIST_INSIGHTS_JOB_CONFIGS,
            GET_INSIGHTS_JOB,
            GET_INSIGHTS_JOB_RUNS,
            GET_RUN_CLUSTER,
            GET_USAGE_LIMITS,
            GET_ORG_USAGE_LIMITS,
            LIST_WORKSPACES,
            LIST_PENDING_WORKSPACE_INVITES,
            GET_WORKSPACE_STATS,
            LIST_WORKSPACE_MEMBERS,
            GET_SHARED_TOKENS,
            GET_WORKSPACE_USAGE_LIMITS_INFO,
            LIST_TAG_KEYS,
            GET_TAG_KEY,
            LIST_TAG_VALUES,
            GET_TAG_VALUE,
            LIST_TAGS,
            LIST_TAGS_FOR_RESOURCE,
            LIST_TAGGINGS,
            GET_SHARED_EXAMPLES_COUNT,
            LIST_DATASETS,
            LIST_DATASET_VERSIONS,
            LIST_EXAMPLES,
            GET_EXAMPLE,
            GET_EXPERIMENT_VIEW_OVERRIDES,
            GET_EXPERIMENT_VIEW_OVERRIDE,
            GET_DATASET_COMPARISON_VIEW,
            STREAM_DATASET_COMPARISON_VIEW,
            STREAM_FEEDBACK_DELTA,
            READ_COMPARATIVE_EXPERIMENTS,
            STREAM_GROUPED_EXPERIMENTS,
            READ_TRACER_SESSION,
            GET_RUN_URL,
            QUERY_RUN,
            QUERY_RUNS,
            BATCH_QUERY_RUNS,
            QUERY_TRACE,
            QUERY_TRACES,
            QUERY_TRACE_MESSAGES,
            BATCH_QUERY_TRACE_MESSAGES,
            QUERY_THREAD_MESSAGES,
            QUERY_SINGLE_THREAD_STATS,
            QUERY_THREAD_STATS,
            QUERY_THREAD_TRACES,
            QUERY_THREADS,
            LIST_GITHUB_THREAD_OUTCOMES,
            QUERY_GITHUB_THREAD_OUTCOMES,
            LIST_PAIRWISE_QUEUES,
            GET_PAIRWISE_QUEUE,
            LIST_PAIRWISE_ENTRIES,
            READ_RUN,
            READ_RUNS,
            READ_EXAMPLE,
            READ_EXAMPLES,
            READ_FEEDBACK,
            READ_FEEDBACKS,
            CREATE_LICENSE_SHARE_LINK,
            CREATE_PROVISIONED_SAAS_ORG,
            MINT_SELF_HOSTED_LICENSE,
            INVITE_PROVISIONED_ORG_MEMBER,
            CREATE_SELF_HOSTED_CUSTOMER,
            UPDATE_SELF_HOSTED_CUSTOMER,
            UPDATE_SELF_HOSTED_LICENSE,
            GET_SELF_HOSTED_CUSTOMER,
            GET_PROVISIONED_SAAS_ORG,
            UPDATE_PROVISIONED_SAAS_ORG,
            GET_ENTITLEMENTS,
            UPDATE_ENTITLEMENTS,
            DELETE_ENTITLEMENTS,
            CREATE_OAUTH_CLIENT,
            UPDATE_OAUTH_CLIENT,
            DELETE_OAUTH_CLIENT,
            ROTATE_OAUTH_CLIENT_SECRET,
            REVOKE_OAUTH_GRANT,
            CREATE_CUSTOM_APP,
            LIST_CUSTOM_APPS,
            UPDATE_CUSTOM_APP,
            DELETE_CUSTOM_APP,
            BULK_DELETE_CUSTOM_APPS,
            UPDATE_CUSTOM_APP_SHARE,
            UPDATE_CUSTOM_APP_CLAIM,
            DOWNLOAD_CUSTOM_APP_SOURCE,
            CREATE_CUSTOM_APP_EDITING_CREDENTIAL,
            CREATE_CUSTOM_APP_EDITING_SANDBOX,
            DELETE_CUSTOM_APP_EDITING_SANDBOX,
            CREATE_TASKSET,
            UPDATE_TASKSET,
            DELETE_TASKSET,
            CREATE_TASKSET_VERSION,
            DOWNLOAD_TASKSET_BUNDLE,
            CREATE_TASKSET_TASK,
            CREATE_TASKSET_TASK_VERSION,
            DELETE_TASKSET_TASK,
            GET_TASKSET_TASK_FILE_CONTENT,
            CREATE_TASKSET_WORLD,
            CREATE_TASKSET_WORLD_VERSION,
            GET_TASKSET_WORLD_FILE_CONTENT,
            CREATE_TASKSET_RUN,
            CANCEL_TASKSET_RUN,
            UPLOAD_TASKSET_RUN_ARTIFACTS,
            DOWNLOAD_TASKSET_RUN_ARTIFACTS,
            CREATE_TASKSET_BUILD_REPLY,
            CANCEL_TASKSET_BUILD,
            RESOLVE_TASKSET_BUILD_FLAG,
            RESOLVE_TASKSET_BUILD_BLOCKER,
            CREATE_SIMULATION,
            UPDATE_SIMULATION,
            DELETE_SIMULATION,
            GET_SIMULATION_FILE_CONTENT,
            DOWNLOAD_SIMULATION_BUNDLE,
            UPLOAD_SIMULATION_WORLD,
            UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH,
            UPLOAD_SIMULATION_TASK,
            DELETE_SIMULATION_TASK,
            CREATE_SIMULATION_VERSION,
            CREATE_SIMULATION_BUILD_REPLY,
            CANCEL_SIMULATION_BUILD,
            RESUME_SIMULATION_BUILD,
            PUBLISH_SIMULATION_VERSION,
            CREATE_SIMULATION_RUN,
            UPLOAD_SIMULATION_RUN_WORLD,
            UPLOAD_SIMULATION_RUN_AGENT_SERVICE_GRAPH,
            UPLOAD_SIMULATION_RUN_TASK,
            DELETE_SIMULATION_RUN_TASK,
            START_SIMULATION_RUN,
            CANCEL_SIMULATION_RUN,
            DOWNLOAD_SIMULATION_RUN_BUNDLE,
            UPLOAD_SIMULATION_RUN_ARTIFACTS,
            DOWNLOAD_SIMULATION_RUN_ARTIFACTS,
            CREATE_SIMULATION_FLAG_OR_BLOCKER,
            RESOLVE_SIMULATION_FLAG_OR_BLOCKER,
            CREATE_RED_TEAM_TARGET,
            CREATE_RED_TEAM_RUN,
            CANCEL_RED_TEAM_RUN,
            UPDATE_RED_TEAM_TARGET,
            UPDATE_RED_TEAM_ISSUE,
            TEST_RED_TEAM_CONNECTION,
            REFRESH_RED_TEAM_DISCOVERY,
            TEST_OP_GENERIC,
        }

        /**
         * An enum containing [Operation]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Operation] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CREATE_API_KEY,
            DELETE_API_KEY,
            CREATE_PERSONAL_ACCESS_TOKEN,
            DELETE_PERSONAL_ACCESS_TOKEN,
            REVOKE_PERSONAL_ACCESS_TOKEN,
            REINSTATE_PERSONAL_ACCESS_TOKEN,
            CREATE_SERVICE_KEY,
            DELETE_SERVICE_KEY,
            UPDATE_SERVICE_KEY,
            CREATE_ROLE,
            UPDATE_ROLE,
            DELETE_ROLE,
            UPSERT_ROLE_RESTRICTION,
            INVITE_USER_TO_ORG,
            INVITE_USERS_TO_ORG_BATCH,
            ADD_BASIC_AUTH_USERS_TO_ORG,
            UPDATE_BASIC_AUTH_USER,
            DELETE_ORG_PENDING_MEMBER,
            UPDATE_ORG_PENDING_MEMBER,
            DELETE_ORG_MEMBER,
            UPDATE_ORG_MEMBER,
            CREATE_SSO_SETTINGS,
            UPDATE_SSO_SETTINGS,
            DELETE_SSO_SETTINGS,
            UPDATE_DEFAULT_SSO_PROVISION_ORGANIZATION,
            UPDATE_LOGIN_METHODS,
            CREATE_OIDC_INTEGRATION,
            UPDATE_OIDC_INTEGRATION,
            DELETE_OIDC_INTEGRATION,
            CREATE_FEDERATION_RULE,
            UPDATE_FEDERATION_RULE,
            DELETE_FEDERATION_RULE,
            CREATE_OIDC_SSO_SETTINGS,
            UPDATE_OIDC_SSO_SETTINGS,
            DELETE_OIDC_SSO_SETTINGS,
            DELETE_OIDC_SSO_LOGIN_METHOD,
            UPDATE_SSO_LOGIN_PROTOCOL,
            UPDATE_ORGANIZATION_INFO,
            UPDATE_BUSINESS_INFO,
            UPDATE_PAYMENT_PLAN,
            UPDATE_PAYMENT_METHOD,
            CREATE_PAYMENT_SETUP_INTENT,
            CREATE_PAYMENT_CHECKOUT_SESSION,
            CONFIRM_PAYMENT_CHECKOUT_SESSION,
            CREATE_PAYMENT_ACCOUNT_LINK,
            CREATE_WORKSPACE,
            UPDATE_WORKSPACE,
            DELETE_WORKSPACE,
            ADD_MEMBER_TO_WORKSPACE,
            ADD_MEMBERS_TO_WORKSPACE_BATCH,
            DELETE_WORKSPACE_MEMBER,
            UPDATE_WORKSPACE_MEMBER,
            DELETE_WORKSPACE_PENDING_MEMBER,
            UPDATE_WORKSPACE_PENDING_MEMBER,
            READ_WORKSPACE_ENCRYPTED_SECRETS,
            READ_WORKSPACE_SECRETS,
            UPDATE_WORKSPACE_SECRETS,
            DELETE_WORKSPACE_SECRET,
            UPSERT_WORKSPACE_SECRET,
            READ_ORG_ENCRYPTED_SECRETS,
            UPDATE_ORG_SECRETS,
            UNSHARE_ENTITIES,
            UPSERT_SLACK_APP_CONFIGURATION,
            DELETE_SLACK_APP_CONFIGURATION,
            UPSERT_GITHUB_APP_CONFIGURATION,
            UPDATE_GITHUB_APP_CONFIGURATION,
            DELETE_GITHUB_APP_CONFIGURATION,
            UPSERT_BUILTIN_OAUTH_APP,
            DELETE_BUILTIN_OAUTH_APP,
            UPSERT_GITLAB_CONNECTION,
            DELETE_GITLAB_CONNECTION,
            SET_TENANT_HANDLE,
            CREATE_TAG_KEY,
            UPDATE_TAG_KEY,
            DELETE_TAG_KEY,
            CREATE_TAG_VALUE,
            UPDATE_TAG_VALUE,
            DELETE_TAG_VALUE,
            CREATE_TAGGING,
            DELETE_TAGGING,
            CREATE_AGENT,
            CREATE_AGENT_ENVIRONMENT,
            UPDATE_AGENT,
            DELETE_AGENT,
            CREATE_AGENT_RUNTIME_BINDING,
            UPDATE_AGENT_RUNTIME,
            CREATE_AGENT_ENVIRONMENT_API_KEY,
            DELETE_AGENT_ENVIRONMENT_API_KEY,
            CREATE_AGENT_FEDERATED_LOGIN,
            DELETE_AGENT_FEDERATED_LOGIN,
            DISABLE_AGENT_ENVIRONMENT,
            ENABLE_AGENT_ENVIRONMENT,
            CREATE_TRACER_SESSION,
            UPDATE_TRACER_SESSION,
            DELETE_TRACER_SESSION,
            DELETE_TRACER_SESSIONS,
            LIST_RULES,
            DELETE_RUNS,
            SHARE_RUN,
            UNSHARE_RUN,
            SHARE_THREAD,
            UNSHARE_THREAD,
            CREATE_DATASET,
            CREATE_CSV_DATASET,
            CREATE_EXPERIMENT_VIA_UPLOAD,
            CREATE_PLAYGROUND_EXPERIMENT,
            CREATE_COMPARATIVE_EXPERIMENT,
            DELETE_COMPARATIVE_EXPERIMENT,
            DELETE_DATASET,
            DELETE_DATASETS,
            UPDATE_DATASET,
            UPDATE_DATASET_VERSION,
            UPDATE_DATASET_SPLITS,
            SHARE_DATASET,
            UNSHARE_DATASET,
            CLONE_DATASET,
            DOWNLOAD_DATASET,
            CREATE_EXAMPLE,
            CREATE_EXAMPLES,
            UPDATE_EXAMPLE,
            UPDATE_EXAMPLES,
            UPDATE_EXAMPLES_METADATA,
            SYNC_EXAMPLES,
            DELETE_EXAMPLE,
            DELETE_EXAMPLES,
            CREATE_BULK_EXPORT,
            CANCEL_BULK_EXPORT,
            READ_BULK_EXPORT_DESTINATION,
            CREATE_BULK_EXPORT_DESTINATION,
            UPDATE_BULK_EXPORT_DESTINATION,
            DELETE_BULK_EXPORT_DESTINATION,
            UPDATE_TTL_SETTINGS,
            UPDATE_WORKSPACE_PAT_ACCESS_POLICY,
            UPDATE_USAGE_LIMIT,
            DELETE_USAGE_LIMIT,
            CREATE_MODEL_PRICE_MAP,
            UPDATE_MODEL_PRICE_MAP,
            DELETE_MODEL_PRICE_MAP,
            CREATE_CHART,
            UPDATE_CHART,
            DELETE_CHART,
            CREATE_CHART_SECTION,
            UPDATE_CHART_SECTION,
            DELETE_CHART_SECTION,
            CLONE_CHART_SECTION,
            CREATE_ORG_CHART,
            UPDATE_ORG_CHART,
            DELETE_ORG_CHART,
            CREATE_ORG_CHART_SECTION,
            UPDATE_ORG_CHART_SECTION,
            DELETE_ORG_CHART_SECTION,
            CREATE_PROMPT_WEBHOOK,
            UPDATE_PROMPT_WEBHOOK,
            DELETE_PROMPT_WEBHOOK,
            TEST_PROMPT_WEBHOOK,
            CREATE_DEPLOYMENT,
            UPDATE_DEPLOYMENT,
            DELETE_DEPLOYMENT,
            CANCEL_DEPLOYMENT_RUNS,
            RUN_DEPLOYMENT_ON_BEHALF_OF,
            ACT_ON_DEPLOYMENT_ON_BEHALF_OF,
            UPDATE_DEPLOYMENT_RUN_ON_BEHALF_OF,
            CREATE_ACCESS_POLICY,
            DELETE_ACCESS_POLICY,
            LIST_ACCESS_POLICIES,
            READ_ACCESS_POLICY,
            UPDATE_ACCESS_POLICY,
            ATTACH_ACCESS_POLICIES,
            DETACH_ACCESS_POLICIES,
            READ_ROLE_ACCESS_POLICIES,
            READ_TEAM_ACCESS_POLICIES,
            CREATE_TEAM,
            UPDATE_TEAM,
            DELETE_TEAM,
            ADD_TEAM_MEMBERS,
            ATTACH_TEAM_ACCESS_POLICY,
            DETACH_TEAM_ACCESS_POLICY,
            REMOVE_TEAM_MEMBER,
            CREATE_TEAM_WORKSPACE_GRANT,
            UPDATE_TEAM_WORKSPACE_GRANT,
            DELETE_TEAM_WORKSPACE_GRANT,
            READ_USER_GROUP_ACCESS_POLICIES,
            CREATE_USER_GROUP,
            UPDATE_USER_GROUP,
            DELETE_USER_GROUP,
            ADD_USER_GROUP_MEMBERS,
            ATTACH_USER_GROUP_ACCESS_POLICY,
            DETACH_USER_GROUP_ACCESS_POLICY,
            REMOVE_USER_GROUP_MEMBER,
            CREATE_USER_GROUP_WORKSPACE_GRANT,
            UPDATE_USER_GROUP_WORKSPACE_GRANT,
            DELETE_USER_GROUP_WORKSPACE_GRANT,
            CREATE_SCIM_TOKEN,
            UPDATE_SCIM_TOKEN,
            DELETE_SCIM_TOKEN,
            CREATE_SCIM_USER,
            UPDATE_SCIM_USER,
            DELETE_SCIM_USER,
            CREATE_SCIM_GROUP,
            UPDATE_SCIM_GROUP,
            DELETE_SCIM_GROUP,
            CREATE_PROMPT_CANVAS_QUICK_ACTION,
            UPDATE_PROMPT_CANVAS_QUICK_ACTION,
            DELETE_PROMPT_CANVAS_QUICK_ACTION,
            CREATE_FLEET_USAGE_LIMIT,
            UPDATE_FLEET_USAGE_LIMIT,
            DELETE_FLEET_USAGE_LIMIT,
            UPDATE_CREDENTIAL,
            DELETE_CREDENTIAL,
            CREATE_EXPERIMENT_VIEW_OVERRIDE,
            UPDATE_EXPERIMENT_VIEW_OVERRIDE,
            DELETE_EXPERIMENT_VIEW_OVERRIDE,
            CREATE_ALERT_RULE,
            UPDATE_ALERT_RULE,
            DELETE_ALERT_RULE,
            TEST_ALERT_RULE,
            CREATE_FORGE_CONFIGURATION,
            UPDATE_FORGE_CONFIGURATION,
            DELETE_FORGE_CONFIGURATION,
            TRIGGER_FORGE_CONFIGURATION,
            ADD_ANNOTATION_QUEUE_REVIEWER,
            REMOVE_ANNOTATION_QUEUE_REVIEWER,
            GET_ANNOTATION_QUEUE_REVIEWERS,
            CREATE_CUSTOM_VIEW,
            UPDATE_CUSTOM_VIEW,
            DELETE_CUSTOM_VIEW,
            ADD_ITEMS_TO_ANNOTATION_QUEUE,
            DELETE_ANNOTATION_QUEUE_ITEM,
            UPDATE_ANNOTATION_QUEUE_ITEM,
            SET_ANNOTATION_QUEUE_ITEM_FINAL,
            CLEAR_ANNOTATION_QUEUE_ITEM_FINAL,
            UPDATE_ANNOTATION_QUEUE_ITEM_REVIEW,
            GET_ANNOTATION_QUEUE_ITEM_REVIEWS,
            GET_ANNOTATION_QUEUE_ITEMS,
            SUBMIT_NPS_RESPONSE,
            SUBMIT_PRODUCT_FEEDBACK,
            UPDATE_TRACE_FLIGHT_SCORE,
            CREATE_RESOURCE_GRANT,
            UPDATE_RESOURCE_GRANT,
            DELETE_RESOURCE_GRANT,
            PROMOTE_ORG_RESOURCE,
            LIST_ORG_RESOURCES,
            REMOVE_ORG_RESOURCE,
            CREATE_APPROVAL_RULE,
            UPDATE_APPROVAL_RULE,
            DELETE_APPROVAL_RULE,
            DECIDE_APPROVAL_REQUEST,
            CREATE_SNOWFLAKE_INSTALLATION,
            DISABLE_SNOWFLAKE_INSTALLATION,
            CREATE_MCP_SERVER,
            UPDATE_MCP_SERVER,
            DELETE_MCP_SERVER,
            REGISTER_MCP_SERVER_OAUTH,
            CREATE_MCP_CREDENTIAL_SESSION,
            INVOKE_MCP_SERVER,
            INVOKE_MCP_GATEWAY,
            CREATE_MCP_GATEWAY,
            UPDATE_MCP_GATEWAY,
            DELETE_MCP_GATEWAY,
            REFRESH_MCP_GATEWAY_TOOLS,
            UPDATE_MCP_OIDC_CONNECTION,
            DELETE_MCP_OIDC_CONNECTION,
            CREATE_MCP_PROFILE,
            UPDATE_MCP_PROFILE,
            DELETE_MCP_PROFILE,
            CREATE_AGENT_POLICY,
            UPDATE_AGENT_POLICY,
            DELETE_AGENT_POLICY,
            CREATE_CREDENTIAL,
            READ_CREDENTIAL_SECRET,
            READ_CREDENTIAL_OAUTH2,
            CREATE_OAUTH_PROVIDER,
            UPDATE_OAUTH_PROVIDER,
            DELETE_OAUTH_PROVIDER,
            START_OAUTH_CONNECTION,
            CONFIRM_OAUTH_CONNECTION,
            COMPLETE_OAUTH_CONNECTION,
            START_AGENT_AUTH_SECRET_INPUT,
            CREATE_AGENT_AUTH_CONNECTION,
            UPDATE_AGENT_AUTH_CONNECTION,
            DELETE_AGENT_AUTH_CONNECTION,
            UPDATE_AGENT_AUTH_APP,
            DELETE_AGENT_AUTH_APP,
            CREATE_AGENT_AUTH_APP_INSTALLATION,
            DELETE_AGENT_AUTH_APP_INSTALLATION,
            CREATE_AGENT_AUTH_OIDC_INTEGRATION,
            UPDATE_AGENT_AUTH_OIDC_INTEGRATION,
            DELETE_AGENT_AUTH_OIDC_INTEGRATION,
            CREATE_AGENT_AUTH_OUTBOUND_IDENTITY,
            UPDATE_AGENT_AUTH_OUTBOUND_IDENTITY,
            DELETE_AGENT_AUTH_OUTBOUND_IDENTITY,
            ISSUE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN,
            EXCHANGE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN,
            UPDATE_AGENT_AUTH_SETTINGS,
            RESOLVE_AGENT_AUTH_AGENT,
            LINK_AGENT_AUTH_PRINCIPAL_IDENTITY,
            UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY,
            CREATE_AGENT_AUTH_APP,
            CREATE_DEPLOYMENTS_GITHUB_REPOSITORY,
            MINT_AGENT_ACCESS_TOKEN,
            EXCHANGE_WORKLOAD_TOKEN,
            ACCESS_RESOURCE_WITH_OVERSIGHT,
            CREATE_CHANNEL_SUBSCRIPTION,
            DELETE_CHANNEL_SUBSCRIPTION,
            CREATE_TOOL,
            UPDATE_TOOL,
            DELETE_TOOL,
            CREATE_CONNECTION,
            UPDATE_CONNECTION,
            DELETE_CONNECTION,
            CREATE_MCP_VENDOR_SETTINGS,
            UPDATE_MCP_VENDOR_SETTINGS,
            DELETE_MCP_VENDOR_SETTINGS,
            CREATE_EVALUATOR,
            UPDATE_EVALUATOR,
            DELETE_EVALUATOR,
            BULK_DELETE_EVALUATORS,
            TEST_EVALUATOR,
            UPSERT_FEATURE_DEFAULT_MODEL,
            DELETE_FEATURE_DEFAULT_MODEL,
            UPSERT_FEATURE_DISABLED_MODEL,
            DELETE_FEATURE_DISABLED_MODEL,
            CREATE_FLEET_WEBHOOK,
            UPDATE_FLEET_WEBHOOK,
            DELETE_FLEET_WEBHOOK,
            TEST_FLEET_WEBHOOK,
            CREATE_WEBHOOK_DESTINATION,
            UPDATE_WEBHOOK_DESTINATION,
            DELETE_WEBHOOK_DESTINATION,
            TEST_WEBHOOK_DESTINATION,
            CREATE_COMMIT,
            CREATE_HUB_ENVIRONMENT,
            UPDATE_HUB_ENVIRONMENT,
            DELETE_HUB_ENVIRONMENT,
            CREATE_DIRECTORY_COMMIT,
            DELETE_DIRECTORY,
            CREATE_GATEWAY_POLICY,
            UPDATE_GATEWAY_POLICY,
            DELETE_GATEWAY_POLICY,
            CONNECT_GATEWAY_VENDOR_ADMIN_KEY,
            DISCONNECT_GATEWAY_VENDOR_ADMIN_KEY,
            INVOKE_GATEWAY,
            PURCHASE_PREPAID_GATEWAY_PROVIDER_CREDITS,
            CREATE_SANDBOX_PROXY_PROFILE,
            UPDATE_SANDBOX_PROXY_PROFILE,
            DELETE_SANDBOX_PROXY_PROFILE,
            CREATE_SANDBOX_POLICY,
            UPDATE_SANDBOX_POLICY,
            DELETE_SANDBOX_POLICY,
            CREATE_COMPUTER_ENVIRONMENT,
            UPDATE_COMPUTER_ENVIRONMENT,
            ARCHIVE_COMPUTER_ENVIRONMENT,
            UPDATE_FLEET_FEEDBACK,
            DELETE_FLEET_FEEDBACK,
            TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION,
            LIST_SANDBOX_CLAIMS,
            GET_SANDBOX_CLAIM,
            GET_SANDBOX_CLAIM_STATUS,
            CREATE_SANDBOX_CLAIM,
            UPDATE_SANDBOX_CLAIM,
            DELETE_SANDBOX_CLAIM,
            BATCH_DELETE_SANDBOX_CLAIMS,
            START_SANDBOX_CLAIM,
            STOP_SANDBOX_CLAIM,
            GENERATE_SANDBOX_SERVICE_URL,
            GENERATE_SANDBOX_DOWNLOAD_URL,
            CAPTURE_SANDBOX_SNAPSHOT,
            LIST_SANDBOX_SNAPSHOTS,
            GET_SANDBOX_SNAPSHOT,
            CREATE_SANDBOX_SNAPSHOT,
            TAG_SANDBOX_SNAPSHOT,
            DELETE_SANDBOX_SNAPSHOT,
            LIST_SANDBOX_VOLUMES,
            GET_SANDBOX_VOLUME,
            CREATE_SANDBOX_VOLUME,
            CLONE_SANDBOX_VOLUME,
            UPDATE_SANDBOX_VOLUME,
            DELETE_SANDBOX_VOLUME,
            LIST_SANDBOX_REGISTRIES,
            GET_SANDBOX_REGISTRY,
            CREATE_SANDBOX_REGISTRY,
            UPDATE_SANDBOX_REGISTRY,
            DELETE_SANDBOX_REGISTRY,
            LIST_SANDBOX_FUNCTIONS,
            GET_SANDBOX_FUNCTION,
            CREATE_SANDBOX_FUNCTION,
            UPDATE_SANDBOX_FUNCTION,
            DEPLOY_SANDBOX_FUNCTION,
            DELETE_SANDBOX_FUNCTION,
            GENERATE_SANDBOX_FUNCTION_TOKEN,
            GET_SANDBOX_FUNCTION_LOGS,
            ACTIVATE_SANDBOX_CLUSTER,
            CORDON_SANDBOX_CLUSTER,
            RETIRE_SANDBOX_CLUSTER,
            UPDATE_SANDBOX_CLUSTER_VOLUME_UUID,
            UPDATE_SANDBOX_RECREATE_REFUSAL,
            MAP_SANDBOX_WORKSPACE_CLUSTER,
            UNMAP_SANDBOX_WORKSPACE_CLUSTER,
            REGISTER_SANDBOX_CLUSTER,
            ROTATE_SANDBOX_CLUSTER_SECRET,
            FINISH_SANDBOX_CLUSTER_ROTATION,
            SET_SANDBOX_CLUSTER_DEFAULT,
            FORGET_SANDBOX_CLUSTER,
            CREATE_DATA_PLANE,
            DELETE_DATA_PLANE,
            UPDATE_DATA_PLANE,
            CREATE_ANNOTATION_QUEUE,
            POPULATE_ANNOTATION_QUEUE,
            DELETE_ANNOTATION_QUEUE,
            DELETE_ANNOTATION_QUEUES,
            UPDATE_ANNOTATION_QUEUE,
            ADD_RUNS_TO_ANNOTATION_QUEUE,
            EXPORT_ANNOTATION_QUEUE,
            UPDATE_ANNOTATION_QUEUE_RUN,
            DELETE_ANNOTATION_QUEUE_RUN,
            DELETE_ANNOTATION_QUEUE_RUNS,
            CREATE_ANNOTATION_QUEUE_RUN_STATUS,
            CREATE_ANNOTATION_QUEUE_ITEM_STATUS,
            LOGIN,
            SEND_SSO_EMAIL_CONFIRMATION,
            CONFIRM_SSO_USER_EMAIL,
            PROVISION_SSO_USER,
            EXECUTE_CUSTOM_CODE,
            GENERATE_DATASET,
            EVALUATE_EXPERIMENT,
            CREATE_FEEDBACK,
            CREATE_FEEDBACK_FORMULA,
            UPDATE_FEEDBACK_FORMULA,
            DELETE_FEEDBACK_FORMULA,
            CREATE_FEEDBACK_CONFIG,
            UPDATE_FEEDBACK_CONFIG,
            DELETE_FEEDBACK_CONFIG,
            INVALIDATE_MCP_TOOLS_CACHE,
            MCP_PROXY,
            CREATE_ONBOARDING_STATE,
            UPDATE_ONBOARDING_STATE,
            CREATE_ORGANIZATION,
            DELETE_ORGANIZATION,
            DELETE_PENDING_ORGANIZATION_INVITE,
            CLAIM_PENDING_ORGANIZATION_INVITE,
            CREATE_PLAYGROUND_SETTINGS,
            UPDATE_PLAYGROUND_SETTINGS,
            DELETE_PLAYGROUND_SETTINGS,
            CREATE_SERVICE_ACCOUNT,
            UPDATE_SERVICE_ACCOUNT,
            DELETE_SERVICE_ACCOUNT,
            CREATE_TENANT,
            CREATE_FILTER_VIEW,
            UPDATE_FILTER_VIEW,
            RENAME_FILTER_VIEW,
            DELETE_FILTER_VIEW,
            CREATE_REDACTION_RULE,
            UPDATE_REDACTION_RULE,
            DELETE_REDACTION_RULE,
            UPDATE_REDACTION_SETTINGS,
            CREATE_INSIGHTS_JOB,
            CREATE_INSIGHTS_JOB_CONFIG,
            UPDATE_INSIGHTS_JOB_CONFIG,
            DELETE_INSIGHTS_JOB_CONFIG,
            UPDATE_INSIGHTS_JOB,
            DELETE_INSIGHTS_JOB,
            READ_CHARTS,
            READ_CHART_PREVIEW,
            READ_CHART,
            READ_CHART_SECTION,
            VALIDATE_EXAMPLE,
            VALIDATE_EXAMPLES,
            READ_SHARED_DELTA,
            READ_SHARED_DELTA_STREAM,
            GENERATE_SHARED_DATASET_QUERY,
            GENERATE_RUNS_QUERY,
            READ_TRACING_DASHBOARD,
            GENERATE_INSIGHTS_JOB_CONFIG,
            READ_DATASET_DELTA,
            DELETE_PENDING_WORKSPACE_INVITE,
            CLAIM_PENDING_WORKSPACE_INVITE,
            LIST_ANNOTATION_QUEUES,
            GET_ANNOTATION_QUEUE,
            GET_ANNOTATION_QUEUE_RUNS,
            GET_ANNOTATION_QUEUE_RUN,
            GET_ANNOTATION_QUEUES_FOR_RUN,
            GET_ANNOTATION_QUEUE_SIZE,
            GET_ANNOTATION_QUEUE_ARCHIVED_SIZE,
            GET_ANNOTATION_QUEUE_TOTAL_SIZE,
            RESOLVE_ANNOTATION_QUEUE_RUN,
            GET_AUDIT_LOGS,
            GET_SSO_SETTINGS,
            LIST_BULK_EXPORTS,
            LIST_BULK_EXPORT_DESTINATIONS,
            GET_BULK_EXPORT,
            GET_BULK_EXPORT_RUNS,
            GET_BULK_EXPORT_RUN,
            GET_BULK_EXPORT_RUNS_FILTERED,
            LIST_CHART_SECTIONS,
            GET_DATASET_VERSIONS,
            DIFF_DATASET_VERSIONS,
            GET_DATASET_VERSION,
            READ_DATASET_SHARE_STATE,
            COUNT_EXAMPLES,
            LIST_FEEDBACK_FORMULAS,
            GET_FEEDBACK_FORMULA,
            LIST_FEEDBACK_CONFIGS,
            GET_MCP_TOOLS,
            MCP_PROXY_GET,
            GET_ONBOARDING_STATE,
            READ_MODEL_PRICE_MAP,
            LIST_ORGANIZATIONS,
            GET_ORGANIZATION_INFO,
            GET_ORGANIZATION_BILLING_INFO,
            GET_ORG_DASHBOARD,
            GET_COMPANY_INFO,
            LIST_ORGANIZATION_ROLES,
            LIST_PERMISSIONS,
            LIST_PENDING_ORGANIZATION_INVITES,
            LIST_ORG_MEMBERS,
            GET_ORG_USAGE,
            GET_GRANULAR_USAGE_TRACES,
            EXPORT_GRANULAR_USAGE_TRACES_CSV,
            GET_GRANULAR_USAGE_DEPLOYMENTS,
            EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV,
            EXPORT_USAGE_BACKFILL_CSV,
            GET_LOGIN_METHODS,
            GET_SSO_SETTINGS_CURRENT,
            LIST_ORG_SERVICE_KEYS,
            LIST_ORG_PERSONAL_ACCESS_TOKENS,
            LIST_ALL_ORG_PERSONAL_ACCESS_TOKENS,
            LIST_SERVICE_ACCOUNTS,
            GET_SERVICE_ACCOUNT,
            LIST_FILTER_VIEWS,
            GET_FILTER_VIEW,
            LIST_INSIGHTS_JOBS,
            LIST_INSIGHTS_JOB_CONFIGS,
            GET_INSIGHTS_JOB,
            GET_INSIGHTS_JOB_RUNS,
            GET_RUN_CLUSTER,
            GET_USAGE_LIMITS,
            GET_ORG_USAGE_LIMITS,
            LIST_WORKSPACES,
            LIST_PENDING_WORKSPACE_INVITES,
            GET_WORKSPACE_STATS,
            LIST_WORKSPACE_MEMBERS,
            GET_SHARED_TOKENS,
            GET_WORKSPACE_USAGE_LIMITS_INFO,
            LIST_TAG_KEYS,
            GET_TAG_KEY,
            LIST_TAG_VALUES,
            GET_TAG_VALUE,
            LIST_TAGS,
            LIST_TAGS_FOR_RESOURCE,
            LIST_TAGGINGS,
            GET_SHARED_EXAMPLES_COUNT,
            LIST_DATASETS,
            LIST_DATASET_VERSIONS,
            LIST_EXAMPLES,
            GET_EXAMPLE,
            GET_EXPERIMENT_VIEW_OVERRIDES,
            GET_EXPERIMENT_VIEW_OVERRIDE,
            GET_DATASET_COMPARISON_VIEW,
            STREAM_DATASET_COMPARISON_VIEW,
            STREAM_FEEDBACK_DELTA,
            READ_COMPARATIVE_EXPERIMENTS,
            STREAM_GROUPED_EXPERIMENTS,
            READ_TRACER_SESSION,
            GET_RUN_URL,
            QUERY_RUN,
            QUERY_RUNS,
            BATCH_QUERY_RUNS,
            QUERY_TRACE,
            QUERY_TRACES,
            QUERY_TRACE_MESSAGES,
            BATCH_QUERY_TRACE_MESSAGES,
            QUERY_THREAD_MESSAGES,
            QUERY_SINGLE_THREAD_STATS,
            QUERY_THREAD_STATS,
            QUERY_THREAD_TRACES,
            QUERY_THREADS,
            LIST_GITHUB_THREAD_OUTCOMES,
            QUERY_GITHUB_THREAD_OUTCOMES,
            LIST_PAIRWISE_QUEUES,
            GET_PAIRWISE_QUEUE,
            LIST_PAIRWISE_ENTRIES,
            READ_RUN,
            READ_RUNS,
            READ_EXAMPLE,
            READ_EXAMPLES,
            READ_FEEDBACK,
            READ_FEEDBACKS,
            CREATE_LICENSE_SHARE_LINK,
            CREATE_PROVISIONED_SAAS_ORG,
            MINT_SELF_HOSTED_LICENSE,
            INVITE_PROVISIONED_ORG_MEMBER,
            CREATE_SELF_HOSTED_CUSTOMER,
            UPDATE_SELF_HOSTED_CUSTOMER,
            UPDATE_SELF_HOSTED_LICENSE,
            GET_SELF_HOSTED_CUSTOMER,
            GET_PROVISIONED_SAAS_ORG,
            UPDATE_PROVISIONED_SAAS_ORG,
            GET_ENTITLEMENTS,
            UPDATE_ENTITLEMENTS,
            DELETE_ENTITLEMENTS,
            CREATE_OAUTH_CLIENT,
            UPDATE_OAUTH_CLIENT,
            DELETE_OAUTH_CLIENT,
            ROTATE_OAUTH_CLIENT_SECRET,
            REVOKE_OAUTH_GRANT,
            CREATE_CUSTOM_APP,
            LIST_CUSTOM_APPS,
            UPDATE_CUSTOM_APP,
            DELETE_CUSTOM_APP,
            BULK_DELETE_CUSTOM_APPS,
            UPDATE_CUSTOM_APP_SHARE,
            UPDATE_CUSTOM_APP_CLAIM,
            DOWNLOAD_CUSTOM_APP_SOURCE,
            CREATE_CUSTOM_APP_EDITING_CREDENTIAL,
            CREATE_CUSTOM_APP_EDITING_SANDBOX,
            DELETE_CUSTOM_APP_EDITING_SANDBOX,
            CREATE_TASKSET,
            UPDATE_TASKSET,
            DELETE_TASKSET,
            CREATE_TASKSET_VERSION,
            DOWNLOAD_TASKSET_BUNDLE,
            CREATE_TASKSET_TASK,
            CREATE_TASKSET_TASK_VERSION,
            DELETE_TASKSET_TASK,
            GET_TASKSET_TASK_FILE_CONTENT,
            CREATE_TASKSET_WORLD,
            CREATE_TASKSET_WORLD_VERSION,
            GET_TASKSET_WORLD_FILE_CONTENT,
            CREATE_TASKSET_RUN,
            CANCEL_TASKSET_RUN,
            UPLOAD_TASKSET_RUN_ARTIFACTS,
            DOWNLOAD_TASKSET_RUN_ARTIFACTS,
            CREATE_TASKSET_BUILD_REPLY,
            CANCEL_TASKSET_BUILD,
            RESOLVE_TASKSET_BUILD_FLAG,
            RESOLVE_TASKSET_BUILD_BLOCKER,
            CREATE_SIMULATION,
            UPDATE_SIMULATION,
            DELETE_SIMULATION,
            GET_SIMULATION_FILE_CONTENT,
            DOWNLOAD_SIMULATION_BUNDLE,
            UPLOAD_SIMULATION_WORLD,
            UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH,
            UPLOAD_SIMULATION_TASK,
            DELETE_SIMULATION_TASK,
            CREATE_SIMULATION_VERSION,
            CREATE_SIMULATION_BUILD_REPLY,
            CANCEL_SIMULATION_BUILD,
            RESUME_SIMULATION_BUILD,
            PUBLISH_SIMULATION_VERSION,
            CREATE_SIMULATION_RUN,
            UPLOAD_SIMULATION_RUN_WORLD,
            UPLOAD_SIMULATION_RUN_AGENT_SERVICE_GRAPH,
            UPLOAD_SIMULATION_RUN_TASK,
            DELETE_SIMULATION_RUN_TASK,
            START_SIMULATION_RUN,
            CANCEL_SIMULATION_RUN,
            DOWNLOAD_SIMULATION_RUN_BUNDLE,
            UPLOAD_SIMULATION_RUN_ARTIFACTS,
            DOWNLOAD_SIMULATION_RUN_ARTIFACTS,
            CREATE_SIMULATION_FLAG_OR_BLOCKER,
            RESOLVE_SIMULATION_FLAG_OR_BLOCKER,
            CREATE_RED_TEAM_TARGET,
            CREATE_RED_TEAM_RUN,
            CANCEL_RED_TEAM_RUN,
            UPDATE_RED_TEAM_TARGET,
            UPDATE_RED_TEAM_ISSUE,
            TEST_RED_TEAM_CONNECTION,
            REFRESH_RED_TEAM_DISCOVERY,
            TEST_OP_GENERIC,
            /**
             * An enum member indicating that [Operation] was instantiated with an unknown value.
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
                CREATE_API_KEY -> Value.CREATE_API_KEY
                DELETE_API_KEY -> Value.DELETE_API_KEY
                CREATE_PERSONAL_ACCESS_TOKEN -> Value.CREATE_PERSONAL_ACCESS_TOKEN
                DELETE_PERSONAL_ACCESS_TOKEN -> Value.DELETE_PERSONAL_ACCESS_TOKEN
                REVOKE_PERSONAL_ACCESS_TOKEN -> Value.REVOKE_PERSONAL_ACCESS_TOKEN
                REINSTATE_PERSONAL_ACCESS_TOKEN -> Value.REINSTATE_PERSONAL_ACCESS_TOKEN
                CREATE_SERVICE_KEY -> Value.CREATE_SERVICE_KEY
                DELETE_SERVICE_KEY -> Value.DELETE_SERVICE_KEY
                UPDATE_SERVICE_KEY -> Value.UPDATE_SERVICE_KEY
                CREATE_ROLE -> Value.CREATE_ROLE
                UPDATE_ROLE -> Value.UPDATE_ROLE
                DELETE_ROLE -> Value.DELETE_ROLE
                UPSERT_ROLE_RESTRICTION -> Value.UPSERT_ROLE_RESTRICTION
                INVITE_USER_TO_ORG -> Value.INVITE_USER_TO_ORG
                INVITE_USERS_TO_ORG_BATCH -> Value.INVITE_USERS_TO_ORG_BATCH
                ADD_BASIC_AUTH_USERS_TO_ORG -> Value.ADD_BASIC_AUTH_USERS_TO_ORG
                UPDATE_BASIC_AUTH_USER -> Value.UPDATE_BASIC_AUTH_USER
                DELETE_ORG_PENDING_MEMBER -> Value.DELETE_ORG_PENDING_MEMBER
                UPDATE_ORG_PENDING_MEMBER -> Value.UPDATE_ORG_PENDING_MEMBER
                DELETE_ORG_MEMBER -> Value.DELETE_ORG_MEMBER
                UPDATE_ORG_MEMBER -> Value.UPDATE_ORG_MEMBER
                CREATE_SSO_SETTINGS -> Value.CREATE_SSO_SETTINGS
                UPDATE_SSO_SETTINGS -> Value.UPDATE_SSO_SETTINGS
                DELETE_SSO_SETTINGS -> Value.DELETE_SSO_SETTINGS
                UPDATE_DEFAULT_SSO_PROVISION_ORGANIZATION ->
                    Value.UPDATE_DEFAULT_SSO_PROVISION_ORGANIZATION
                UPDATE_LOGIN_METHODS -> Value.UPDATE_LOGIN_METHODS
                CREATE_OIDC_INTEGRATION -> Value.CREATE_OIDC_INTEGRATION
                UPDATE_OIDC_INTEGRATION -> Value.UPDATE_OIDC_INTEGRATION
                DELETE_OIDC_INTEGRATION -> Value.DELETE_OIDC_INTEGRATION
                CREATE_FEDERATION_RULE -> Value.CREATE_FEDERATION_RULE
                UPDATE_FEDERATION_RULE -> Value.UPDATE_FEDERATION_RULE
                DELETE_FEDERATION_RULE -> Value.DELETE_FEDERATION_RULE
                CREATE_OIDC_SSO_SETTINGS -> Value.CREATE_OIDC_SSO_SETTINGS
                UPDATE_OIDC_SSO_SETTINGS -> Value.UPDATE_OIDC_SSO_SETTINGS
                DELETE_OIDC_SSO_SETTINGS -> Value.DELETE_OIDC_SSO_SETTINGS
                DELETE_OIDC_SSO_LOGIN_METHOD -> Value.DELETE_OIDC_SSO_LOGIN_METHOD
                UPDATE_SSO_LOGIN_PROTOCOL -> Value.UPDATE_SSO_LOGIN_PROTOCOL
                UPDATE_ORGANIZATION_INFO -> Value.UPDATE_ORGANIZATION_INFO
                UPDATE_BUSINESS_INFO -> Value.UPDATE_BUSINESS_INFO
                UPDATE_PAYMENT_PLAN -> Value.UPDATE_PAYMENT_PLAN
                UPDATE_PAYMENT_METHOD -> Value.UPDATE_PAYMENT_METHOD
                CREATE_PAYMENT_SETUP_INTENT -> Value.CREATE_PAYMENT_SETUP_INTENT
                CREATE_PAYMENT_CHECKOUT_SESSION -> Value.CREATE_PAYMENT_CHECKOUT_SESSION
                CONFIRM_PAYMENT_CHECKOUT_SESSION -> Value.CONFIRM_PAYMENT_CHECKOUT_SESSION
                CREATE_PAYMENT_ACCOUNT_LINK -> Value.CREATE_PAYMENT_ACCOUNT_LINK
                CREATE_WORKSPACE -> Value.CREATE_WORKSPACE
                UPDATE_WORKSPACE -> Value.UPDATE_WORKSPACE
                DELETE_WORKSPACE -> Value.DELETE_WORKSPACE
                ADD_MEMBER_TO_WORKSPACE -> Value.ADD_MEMBER_TO_WORKSPACE
                ADD_MEMBERS_TO_WORKSPACE_BATCH -> Value.ADD_MEMBERS_TO_WORKSPACE_BATCH
                DELETE_WORKSPACE_MEMBER -> Value.DELETE_WORKSPACE_MEMBER
                UPDATE_WORKSPACE_MEMBER -> Value.UPDATE_WORKSPACE_MEMBER
                DELETE_WORKSPACE_PENDING_MEMBER -> Value.DELETE_WORKSPACE_PENDING_MEMBER
                UPDATE_WORKSPACE_PENDING_MEMBER -> Value.UPDATE_WORKSPACE_PENDING_MEMBER
                READ_WORKSPACE_ENCRYPTED_SECRETS -> Value.READ_WORKSPACE_ENCRYPTED_SECRETS
                READ_WORKSPACE_SECRETS -> Value.READ_WORKSPACE_SECRETS
                UPDATE_WORKSPACE_SECRETS -> Value.UPDATE_WORKSPACE_SECRETS
                DELETE_WORKSPACE_SECRET -> Value.DELETE_WORKSPACE_SECRET
                UPSERT_WORKSPACE_SECRET -> Value.UPSERT_WORKSPACE_SECRET
                READ_ORG_ENCRYPTED_SECRETS -> Value.READ_ORG_ENCRYPTED_SECRETS
                UPDATE_ORG_SECRETS -> Value.UPDATE_ORG_SECRETS
                UNSHARE_ENTITIES -> Value.UNSHARE_ENTITIES
                UPSERT_SLACK_APP_CONFIGURATION -> Value.UPSERT_SLACK_APP_CONFIGURATION
                DELETE_SLACK_APP_CONFIGURATION -> Value.DELETE_SLACK_APP_CONFIGURATION
                UPSERT_GITHUB_APP_CONFIGURATION -> Value.UPSERT_GITHUB_APP_CONFIGURATION
                UPDATE_GITHUB_APP_CONFIGURATION -> Value.UPDATE_GITHUB_APP_CONFIGURATION
                DELETE_GITHUB_APP_CONFIGURATION -> Value.DELETE_GITHUB_APP_CONFIGURATION
                UPSERT_BUILTIN_OAUTH_APP -> Value.UPSERT_BUILTIN_OAUTH_APP
                DELETE_BUILTIN_OAUTH_APP -> Value.DELETE_BUILTIN_OAUTH_APP
                UPSERT_GITLAB_CONNECTION -> Value.UPSERT_GITLAB_CONNECTION
                DELETE_GITLAB_CONNECTION -> Value.DELETE_GITLAB_CONNECTION
                SET_TENANT_HANDLE -> Value.SET_TENANT_HANDLE
                CREATE_TAG_KEY -> Value.CREATE_TAG_KEY
                UPDATE_TAG_KEY -> Value.UPDATE_TAG_KEY
                DELETE_TAG_KEY -> Value.DELETE_TAG_KEY
                CREATE_TAG_VALUE -> Value.CREATE_TAG_VALUE
                UPDATE_TAG_VALUE -> Value.UPDATE_TAG_VALUE
                DELETE_TAG_VALUE -> Value.DELETE_TAG_VALUE
                CREATE_TAGGING -> Value.CREATE_TAGGING
                DELETE_TAGGING -> Value.DELETE_TAGGING
                CREATE_AGENT -> Value.CREATE_AGENT
                CREATE_AGENT_ENVIRONMENT -> Value.CREATE_AGENT_ENVIRONMENT
                UPDATE_AGENT -> Value.UPDATE_AGENT
                DELETE_AGENT -> Value.DELETE_AGENT
                CREATE_AGENT_RUNTIME_BINDING -> Value.CREATE_AGENT_RUNTIME_BINDING
                UPDATE_AGENT_RUNTIME -> Value.UPDATE_AGENT_RUNTIME
                CREATE_AGENT_ENVIRONMENT_API_KEY -> Value.CREATE_AGENT_ENVIRONMENT_API_KEY
                DELETE_AGENT_ENVIRONMENT_API_KEY -> Value.DELETE_AGENT_ENVIRONMENT_API_KEY
                CREATE_AGENT_FEDERATED_LOGIN -> Value.CREATE_AGENT_FEDERATED_LOGIN
                DELETE_AGENT_FEDERATED_LOGIN -> Value.DELETE_AGENT_FEDERATED_LOGIN
                DISABLE_AGENT_ENVIRONMENT -> Value.DISABLE_AGENT_ENVIRONMENT
                ENABLE_AGENT_ENVIRONMENT -> Value.ENABLE_AGENT_ENVIRONMENT
                CREATE_TRACER_SESSION -> Value.CREATE_TRACER_SESSION
                UPDATE_TRACER_SESSION -> Value.UPDATE_TRACER_SESSION
                DELETE_TRACER_SESSION -> Value.DELETE_TRACER_SESSION
                DELETE_TRACER_SESSIONS -> Value.DELETE_TRACER_SESSIONS
                LIST_RULES -> Value.LIST_RULES
                DELETE_RUNS -> Value.DELETE_RUNS
                SHARE_RUN -> Value.SHARE_RUN
                UNSHARE_RUN -> Value.UNSHARE_RUN
                SHARE_THREAD -> Value.SHARE_THREAD
                UNSHARE_THREAD -> Value.UNSHARE_THREAD
                CREATE_DATASET -> Value.CREATE_DATASET
                CREATE_CSV_DATASET -> Value.CREATE_CSV_DATASET
                CREATE_EXPERIMENT_VIA_UPLOAD -> Value.CREATE_EXPERIMENT_VIA_UPLOAD
                CREATE_PLAYGROUND_EXPERIMENT -> Value.CREATE_PLAYGROUND_EXPERIMENT
                CREATE_COMPARATIVE_EXPERIMENT -> Value.CREATE_COMPARATIVE_EXPERIMENT
                DELETE_COMPARATIVE_EXPERIMENT -> Value.DELETE_COMPARATIVE_EXPERIMENT
                DELETE_DATASET -> Value.DELETE_DATASET
                DELETE_DATASETS -> Value.DELETE_DATASETS
                UPDATE_DATASET -> Value.UPDATE_DATASET
                UPDATE_DATASET_VERSION -> Value.UPDATE_DATASET_VERSION
                UPDATE_DATASET_SPLITS -> Value.UPDATE_DATASET_SPLITS
                SHARE_DATASET -> Value.SHARE_DATASET
                UNSHARE_DATASET -> Value.UNSHARE_DATASET
                CLONE_DATASET -> Value.CLONE_DATASET
                DOWNLOAD_DATASET -> Value.DOWNLOAD_DATASET
                CREATE_EXAMPLE -> Value.CREATE_EXAMPLE
                CREATE_EXAMPLES -> Value.CREATE_EXAMPLES
                UPDATE_EXAMPLE -> Value.UPDATE_EXAMPLE
                UPDATE_EXAMPLES -> Value.UPDATE_EXAMPLES
                UPDATE_EXAMPLES_METADATA -> Value.UPDATE_EXAMPLES_METADATA
                SYNC_EXAMPLES -> Value.SYNC_EXAMPLES
                DELETE_EXAMPLE -> Value.DELETE_EXAMPLE
                DELETE_EXAMPLES -> Value.DELETE_EXAMPLES
                CREATE_BULK_EXPORT -> Value.CREATE_BULK_EXPORT
                CANCEL_BULK_EXPORT -> Value.CANCEL_BULK_EXPORT
                READ_BULK_EXPORT_DESTINATION -> Value.READ_BULK_EXPORT_DESTINATION
                CREATE_BULK_EXPORT_DESTINATION -> Value.CREATE_BULK_EXPORT_DESTINATION
                UPDATE_BULK_EXPORT_DESTINATION -> Value.UPDATE_BULK_EXPORT_DESTINATION
                DELETE_BULK_EXPORT_DESTINATION -> Value.DELETE_BULK_EXPORT_DESTINATION
                UPDATE_TTL_SETTINGS -> Value.UPDATE_TTL_SETTINGS
                UPDATE_WORKSPACE_PAT_ACCESS_POLICY -> Value.UPDATE_WORKSPACE_PAT_ACCESS_POLICY
                UPDATE_USAGE_LIMIT -> Value.UPDATE_USAGE_LIMIT
                DELETE_USAGE_LIMIT -> Value.DELETE_USAGE_LIMIT
                CREATE_MODEL_PRICE_MAP -> Value.CREATE_MODEL_PRICE_MAP
                UPDATE_MODEL_PRICE_MAP -> Value.UPDATE_MODEL_PRICE_MAP
                DELETE_MODEL_PRICE_MAP -> Value.DELETE_MODEL_PRICE_MAP
                CREATE_CHART -> Value.CREATE_CHART
                UPDATE_CHART -> Value.UPDATE_CHART
                DELETE_CHART -> Value.DELETE_CHART
                CREATE_CHART_SECTION -> Value.CREATE_CHART_SECTION
                UPDATE_CHART_SECTION -> Value.UPDATE_CHART_SECTION
                DELETE_CHART_SECTION -> Value.DELETE_CHART_SECTION
                CLONE_CHART_SECTION -> Value.CLONE_CHART_SECTION
                CREATE_ORG_CHART -> Value.CREATE_ORG_CHART
                UPDATE_ORG_CHART -> Value.UPDATE_ORG_CHART
                DELETE_ORG_CHART -> Value.DELETE_ORG_CHART
                CREATE_ORG_CHART_SECTION -> Value.CREATE_ORG_CHART_SECTION
                UPDATE_ORG_CHART_SECTION -> Value.UPDATE_ORG_CHART_SECTION
                DELETE_ORG_CHART_SECTION -> Value.DELETE_ORG_CHART_SECTION
                CREATE_PROMPT_WEBHOOK -> Value.CREATE_PROMPT_WEBHOOK
                UPDATE_PROMPT_WEBHOOK -> Value.UPDATE_PROMPT_WEBHOOK
                DELETE_PROMPT_WEBHOOK -> Value.DELETE_PROMPT_WEBHOOK
                TEST_PROMPT_WEBHOOK -> Value.TEST_PROMPT_WEBHOOK
                CREATE_DEPLOYMENT -> Value.CREATE_DEPLOYMENT
                UPDATE_DEPLOYMENT -> Value.UPDATE_DEPLOYMENT
                DELETE_DEPLOYMENT -> Value.DELETE_DEPLOYMENT
                CANCEL_DEPLOYMENT_RUNS -> Value.CANCEL_DEPLOYMENT_RUNS
                RUN_DEPLOYMENT_ON_BEHALF_OF -> Value.RUN_DEPLOYMENT_ON_BEHALF_OF
                ACT_ON_DEPLOYMENT_ON_BEHALF_OF -> Value.ACT_ON_DEPLOYMENT_ON_BEHALF_OF
                UPDATE_DEPLOYMENT_RUN_ON_BEHALF_OF -> Value.UPDATE_DEPLOYMENT_RUN_ON_BEHALF_OF
                CREATE_ACCESS_POLICY -> Value.CREATE_ACCESS_POLICY
                DELETE_ACCESS_POLICY -> Value.DELETE_ACCESS_POLICY
                LIST_ACCESS_POLICIES -> Value.LIST_ACCESS_POLICIES
                READ_ACCESS_POLICY -> Value.READ_ACCESS_POLICY
                UPDATE_ACCESS_POLICY -> Value.UPDATE_ACCESS_POLICY
                ATTACH_ACCESS_POLICIES -> Value.ATTACH_ACCESS_POLICIES
                DETACH_ACCESS_POLICIES -> Value.DETACH_ACCESS_POLICIES
                READ_ROLE_ACCESS_POLICIES -> Value.READ_ROLE_ACCESS_POLICIES
                READ_TEAM_ACCESS_POLICIES -> Value.READ_TEAM_ACCESS_POLICIES
                CREATE_TEAM -> Value.CREATE_TEAM
                UPDATE_TEAM -> Value.UPDATE_TEAM
                DELETE_TEAM -> Value.DELETE_TEAM
                ADD_TEAM_MEMBERS -> Value.ADD_TEAM_MEMBERS
                ATTACH_TEAM_ACCESS_POLICY -> Value.ATTACH_TEAM_ACCESS_POLICY
                DETACH_TEAM_ACCESS_POLICY -> Value.DETACH_TEAM_ACCESS_POLICY
                REMOVE_TEAM_MEMBER -> Value.REMOVE_TEAM_MEMBER
                CREATE_TEAM_WORKSPACE_GRANT -> Value.CREATE_TEAM_WORKSPACE_GRANT
                UPDATE_TEAM_WORKSPACE_GRANT -> Value.UPDATE_TEAM_WORKSPACE_GRANT
                DELETE_TEAM_WORKSPACE_GRANT -> Value.DELETE_TEAM_WORKSPACE_GRANT
                READ_USER_GROUP_ACCESS_POLICIES -> Value.READ_USER_GROUP_ACCESS_POLICIES
                CREATE_USER_GROUP -> Value.CREATE_USER_GROUP
                UPDATE_USER_GROUP -> Value.UPDATE_USER_GROUP
                DELETE_USER_GROUP -> Value.DELETE_USER_GROUP
                ADD_USER_GROUP_MEMBERS -> Value.ADD_USER_GROUP_MEMBERS
                ATTACH_USER_GROUP_ACCESS_POLICY -> Value.ATTACH_USER_GROUP_ACCESS_POLICY
                DETACH_USER_GROUP_ACCESS_POLICY -> Value.DETACH_USER_GROUP_ACCESS_POLICY
                REMOVE_USER_GROUP_MEMBER -> Value.REMOVE_USER_GROUP_MEMBER
                CREATE_USER_GROUP_WORKSPACE_GRANT -> Value.CREATE_USER_GROUP_WORKSPACE_GRANT
                UPDATE_USER_GROUP_WORKSPACE_GRANT -> Value.UPDATE_USER_GROUP_WORKSPACE_GRANT
                DELETE_USER_GROUP_WORKSPACE_GRANT -> Value.DELETE_USER_GROUP_WORKSPACE_GRANT
                CREATE_SCIM_TOKEN -> Value.CREATE_SCIM_TOKEN
                UPDATE_SCIM_TOKEN -> Value.UPDATE_SCIM_TOKEN
                DELETE_SCIM_TOKEN -> Value.DELETE_SCIM_TOKEN
                CREATE_SCIM_USER -> Value.CREATE_SCIM_USER
                UPDATE_SCIM_USER -> Value.UPDATE_SCIM_USER
                DELETE_SCIM_USER -> Value.DELETE_SCIM_USER
                CREATE_SCIM_GROUP -> Value.CREATE_SCIM_GROUP
                UPDATE_SCIM_GROUP -> Value.UPDATE_SCIM_GROUP
                DELETE_SCIM_GROUP -> Value.DELETE_SCIM_GROUP
                CREATE_PROMPT_CANVAS_QUICK_ACTION -> Value.CREATE_PROMPT_CANVAS_QUICK_ACTION
                UPDATE_PROMPT_CANVAS_QUICK_ACTION -> Value.UPDATE_PROMPT_CANVAS_QUICK_ACTION
                DELETE_PROMPT_CANVAS_QUICK_ACTION -> Value.DELETE_PROMPT_CANVAS_QUICK_ACTION
                CREATE_FLEET_USAGE_LIMIT -> Value.CREATE_FLEET_USAGE_LIMIT
                UPDATE_FLEET_USAGE_LIMIT -> Value.UPDATE_FLEET_USAGE_LIMIT
                DELETE_FLEET_USAGE_LIMIT -> Value.DELETE_FLEET_USAGE_LIMIT
                UPDATE_CREDENTIAL -> Value.UPDATE_CREDENTIAL
                DELETE_CREDENTIAL -> Value.DELETE_CREDENTIAL
                CREATE_EXPERIMENT_VIEW_OVERRIDE -> Value.CREATE_EXPERIMENT_VIEW_OVERRIDE
                UPDATE_EXPERIMENT_VIEW_OVERRIDE -> Value.UPDATE_EXPERIMENT_VIEW_OVERRIDE
                DELETE_EXPERIMENT_VIEW_OVERRIDE -> Value.DELETE_EXPERIMENT_VIEW_OVERRIDE
                CREATE_ALERT_RULE -> Value.CREATE_ALERT_RULE
                UPDATE_ALERT_RULE -> Value.UPDATE_ALERT_RULE
                DELETE_ALERT_RULE -> Value.DELETE_ALERT_RULE
                TEST_ALERT_RULE -> Value.TEST_ALERT_RULE
                CREATE_FORGE_CONFIGURATION -> Value.CREATE_FORGE_CONFIGURATION
                UPDATE_FORGE_CONFIGURATION -> Value.UPDATE_FORGE_CONFIGURATION
                DELETE_FORGE_CONFIGURATION -> Value.DELETE_FORGE_CONFIGURATION
                TRIGGER_FORGE_CONFIGURATION -> Value.TRIGGER_FORGE_CONFIGURATION
                ADD_ANNOTATION_QUEUE_REVIEWER -> Value.ADD_ANNOTATION_QUEUE_REVIEWER
                REMOVE_ANNOTATION_QUEUE_REVIEWER -> Value.REMOVE_ANNOTATION_QUEUE_REVIEWER
                GET_ANNOTATION_QUEUE_REVIEWERS -> Value.GET_ANNOTATION_QUEUE_REVIEWERS
                CREATE_CUSTOM_VIEW -> Value.CREATE_CUSTOM_VIEW
                UPDATE_CUSTOM_VIEW -> Value.UPDATE_CUSTOM_VIEW
                DELETE_CUSTOM_VIEW -> Value.DELETE_CUSTOM_VIEW
                ADD_ITEMS_TO_ANNOTATION_QUEUE -> Value.ADD_ITEMS_TO_ANNOTATION_QUEUE
                DELETE_ANNOTATION_QUEUE_ITEM -> Value.DELETE_ANNOTATION_QUEUE_ITEM
                UPDATE_ANNOTATION_QUEUE_ITEM -> Value.UPDATE_ANNOTATION_QUEUE_ITEM
                SET_ANNOTATION_QUEUE_ITEM_FINAL -> Value.SET_ANNOTATION_QUEUE_ITEM_FINAL
                CLEAR_ANNOTATION_QUEUE_ITEM_FINAL -> Value.CLEAR_ANNOTATION_QUEUE_ITEM_FINAL
                UPDATE_ANNOTATION_QUEUE_ITEM_REVIEW -> Value.UPDATE_ANNOTATION_QUEUE_ITEM_REVIEW
                GET_ANNOTATION_QUEUE_ITEM_REVIEWS -> Value.GET_ANNOTATION_QUEUE_ITEM_REVIEWS
                GET_ANNOTATION_QUEUE_ITEMS -> Value.GET_ANNOTATION_QUEUE_ITEMS
                SUBMIT_NPS_RESPONSE -> Value.SUBMIT_NPS_RESPONSE
                SUBMIT_PRODUCT_FEEDBACK -> Value.SUBMIT_PRODUCT_FEEDBACK
                UPDATE_TRACE_FLIGHT_SCORE -> Value.UPDATE_TRACE_FLIGHT_SCORE
                CREATE_RESOURCE_GRANT -> Value.CREATE_RESOURCE_GRANT
                UPDATE_RESOURCE_GRANT -> Value.UPDATE_RESOURCE_GRANT
                DELETE_RESOURCE_GRANT -> Value.DELETE_RESOURCE_GRANT
                PROMOTE_ORG_RESOURCE -> Value.PROMOTE_ORG_RESOURCE
                LIST_ORG_RESOURCES -> Value.LIST_ORG_RESOURCES
                REMOVE_ORG_RESOURCE -> Value.REMOVE_ORG_RESOURCE
                CREATE_APPROVAL_RULE -> Value.CREATE_APPROVAL_RULE
                UPDATE_APPROVAL_RULE -> Value.UPDATE_APPROVAL_RULE
                DELETE_APPROVAL_RULE -> Value.DELETE_APPROVAL_RULE
                DECIDE_APPROVAL_REQUEST -> Value.DECIDE_APPROVAL_REQUEST
                CREATE_SNOWFLAKE_INSTALLATION -> Value.CREATE_SNOWFLAKE_INSTALLATION
                DISABLE_SNOWFLAKE_INSTALLATION -> Value.DISABLE_SNOWFLAKE_INSTALLATION
                CREATE_MCP_SERVER -> Value.CREATE_MCP_SERVER
                UPDATE_MCP_SERVER -> Value.UPDATE_MCP_SERVER
                DELETE_MCP_SERVER -> Value.DELETE_MCP_SERVER
                REGISTER_MCP_SERVER_OAUTH -> Value.REGISTER_MCP_SERVER_OAUTH
                CREATE_MCP_CREDENTIAL_SESSION -> Value.CREATE_MCP_CREDENTIAL_SESSION
                INVOKE_MCP_SERVER -> Value.INVOKE_MCP_SERVER
                INVOKE_MCP_GATEWAY -> Value.INVOKE_MCP_GATEWAY
                CREATE_MCP_GATEWAY -> Value.CREATE_MCP_GATEWAY
                UPDATE_MCP_GATEWAY -> Value.UPDATE_MCP_GATEWAY
                DELETE_MCP_GATEWAY -> Value.DELETE_MCP_GATEWAY
                REFRESH_MCP_GATEWAY_TOOLS -> Value.REFRESH_MCP_GATEWAY_TOOLS
                UPDATE_MCP_OIDC_CONNECTION -> Value.UPDATE_MCP_OIDC_CONNECTION
                DELETE_MCP_OIDC_CONNECTION -> Value.DELETE_MCP_OIDC_CONNECTION
                CREATE_MCP_PROFILE -> Value.CREATE_MCP_PROFILE
                UPDATE_MCP_PROFILE -> Value.UPDATE_MCP_PROFILE
                DELETE_MCP_PROFILE -> Value.DELETE_MCP_PROFILE
                CREATE_AGENT_POLICY -> Value.CREATE_AGENT_POLICY
                UPDATE_AGENT_POLICY -> Value.UPDATE_AGENT_POLICY
                DELETE_AGENT_POLICY -> Value.DELETE_AGENT_POLICY
                CREATE_CREDENTIAL -> Value.CREATE_CREDENTIAL
                READ_CREDENTIAL_SECRET -> Value.READ_CREDENTIAL_SECRET
                READ_CREDENTIAL_OAUTH2 -> Value.READ_CREDENTIAL_OAUTH2
                CREATE_OAUTH_PROVIDER -> Value.CREATE_OAUTH_PROVIDER
                UPDATE_OAUTH_PROVIDER -> Value.UPDATE_OAUTH_PROVIDER
                DELETE_OAUTH_PROVIDER -> Value.DELETE_OAUTH_PROVIDER
                START_OAUTH_CONNECTION -> Value.START_OAUTH_CONNECTION
                CONFIRM_OAUTH_CONNECTION -> Value.CONFIRM_OAUTH_CONNECTION
                COMPLETE_OAUTH_CONNECTION -> Value.COMPLETE_OAUTH_CONNECTION
                START_AGENT_AUTH_SECRET_INPUT -> Value.START_AGENT_AUTH_SECRET_INPUT
                CREATE_AGENT_AUTH_CONNECTION -> Value.CREATE_AGENT_AUTH_CONNECTION
                UPDATE_AGENT_AUTH_CONNECTION -> Value.UPDATE_AGENT_AUTH_CONNECTION
                DELETE_AGENT_AUTH_CONNECTION -> Value.DELETE_AGENT_AUTH_CONNECTION
                UPDATE_AGENT_AUTH_APP -> Value.UPDATE_AGENT_AUTH_APP
                DELETE_AGENT_AUTH_APP -> Value.DELETE_AGENT_AUTH_APP
                CREATE_AGENT_AUTH_APP_INSTALLATION -> Value.CREATE_AGENT_AUTH_APP_INSTALLATION
                DELETE_AGENT_AUTH_APP_INSTALLATION -> Value.DELETE_AGENT_AUTH_APP_INSTALLATION
                CREATE_AGENT_AUTH_OIDC_INTEGRATION -> Value.CREATE_AGENT_AUTH_OIDC_INTEGRATION
                UPDATE_AGENT_AUTH_OIDC_INTEGRATION -> Value.UPDATE_AGENT_AUTH_OIDC_INTEGRATION
                DELETE_AGENT_AUTH_OIDC_INTEGRATION -> Value.DELETE_AGENT_AUTH_OIDC_INTEGRATION
                CREATE_AGENT_AUTH_OUTBOUND_IDENTITY -> Value.CREATE_AGENT_AUTH_OUTBOUND_IDENTITY
                UPDATE_AGENT_AUTH_OUTBOUND_IDENTITY -> Value.UPDATE_AGENT_AUTH_OUTBOUND_IDENTITY
                DELETE_AGENT_AUTH_OUTBOUND_IDENTITY -> Value.DELETE_AGENT_AUTH_OUTBOUND_IDENTITY
                ISSUE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN ->
                    Value.ISSUE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN
                EXCHANGE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN ->
                    Value.EXCHANGE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN
                UPDATE_AGENT_AUTH_SETTINGS -> Value.UPDATE_AGENT_AUTH_SETTINGS
                RESOLVE_AGENT_AUTH_AGENT -> Value.RESOLVE_AGENT_AUTH_AGENT
                LINK_AGENT_AUTH_PRINCIPAL_IDENTITY -> Value.LINK_AGENT_AUTH_PRINCIPAL_IDENTITY
                UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY -> Value.UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY
                CREATE_AGENT_AUTH_APP -> Value.CREATE_AGENT_AUTH_APP
                CREATE_DEPLOYMENTS_GITHUB_REPOSITORY -> Value.CREATE_DEPLOYMENTS_GITHUB_REPOSITORY
                MINT_AGENT_ACCESS_TOKEN -> Value.MINT_AGENT_ACCESS_TOKEN
                EXCHANGE_WORKLOAD_TOKEN -> Value.EXCHANGE_WORKLOAD_TOKEN
                ACCESS_RESOURCE_WITH_OVERSIGHT -> Value.ACCESS_RESOURCE_WITH_OVERSIGHT
                CREATE_CHANNEL_SUBSCRIPTION -> Value.CREATE_CHANNEL_SUBSCRIPTION
                DELETE_CHANNEL_SUBSCRIPTION -> Value.DELETE_CHANNEL_SUBSCRIPTION
                CREATE_TOOL -> Value.CREATE_TOOL
                UPDATE_TOOL -> Value.UPDATE_TOOL
                DELETE_TOOL -> Value.DELETE_TOOL
                CREATE_CONNECTION -> Value.CREATE_CONNECTION
                UPDATE_CONNECTION -> Value.UPDATE_CONNECTION
                DELETE_CONNECTION -> Value.DELETE_CONNECTION
                CREATE_MCP_VENDOR_SETTINGS -> Value.CREATE_MCP_VENDOR_SETTINGS
                UPDATE_MCP_VENDOR_SETTINGS -> Value.UPDATE_MCP_VENDOR_SETTINGS
                DELETE_MCP_VENDOR_SETTINGS -> Value.DELETE_MCP_VENDOR_SETTINGS
                CREATE_EVALUATOR -> Value.CREATE_EVALUATOR
                UPDATE_EVALUATOR -> Value.UPDATE_EVALUATOR
                DELETE_EVALUATOR -> Value.DELETE_EVALUATOR
                BULK_DELETE_EVALUATORS -> Value.BULK_DELETE_EVALUATORS
                TEST_EVALUATOR -> Value.TEST_EVALUATOR
                UPSERT_FEATURE_DEFAULT_MODEL -> Value.UPSERT_FEATURE_DEFAULT_MODEL
                DELETE_FEATURE_DEFAULT_MODEL -> Value.DELETE_FEATURE_DEFAULT_MODEL
                UPSERT_FEATURE_DISABLED_MODEL -> Value.UPSERT_FEATURE_DISABLED_MODEL
                DELETE_FEATURE_DISABLED_MODEL -> Value.DELETE_FEATURE_DISABLED_MODEL
                CREATE_FLEET_WEBHOOK -> Value.CREATE_FLEET_WEBHOOK
                UPDATE_FLEET_WEBHOOK -> Value.UPDATE_FLEET_WEBHOOK
                DELETE_FLEET_WEBHOOK -> Value.DELETE_FLEET_WEBHOOK
                TEST_FLEET_WEBHOOK -> Value.TEST_FLEET_WEBHOOK
                CREATE_WEBHOOK_DESTINATION -> Value.CREATE_WEBHOOK_DESTINATION
                UPDATE_WEBHOOK_DESTINATION -> Value.UPDATE_WEBHOOK_DESTINATION
                DELETE_WEBHOOK_DESTINATION -> Value.DELETE_WEBHOOK_DESTINATION
                TEST_WEBHOOK_DESTINATION -> Value.TEST_WEBHOOK_DESTINATION
                CREATE_COMMIT -> Value.CREATE_COMMIT
                CREATE_HUB_ENVIRONMENT -> Value.CREATE_HUB_ENVIRONMENT
                UPDATE_HUB_ENVIRONMENT -> Value.UPDATE_HUB_ENVIRONMENT
                DELETE_HUB_ENVIRONMENT -> Value.DELETE_HUB_ENVIRONMENT
                CREATE_DIRECTORY_COMMIT -> Value.CREATE_DIRECTORY_COMMIT
                DELETE_DIRECTORY -> Value.DELETE_DIRECTORY
                CREATE_GATEWAY_POLICY -> Value.CREATE_GATEWAY_POLICY
                UPDATE_GATEWAY_POLICY -> Value.UPDATE_GATEWAY_POLICY
                DELETE_GATEWAY_POLICY -> Value.DELETE_GATEWAY_POLICY
                CONNECT_GATEWAY_VENDOR_ADMIN_KEY -> Value.CONNECT_GATEWAY_VENDOR_ADMIN_KEY
                DISCONNECT_GATEWAY_VENDOR_ADMIN_KEY -> Value.DISCONNECT_GATEWAY_VENDOR_ADMIN_KEY
                INVOKE_GATEWAY -> Value.INVOKE_GATEWAY
                PURCHASE_PREPAID_GATEWAY_PROVIDER_CREDITS ->
                    Value.PURCHASE_PREPAID_GATEWAY_PROVIDER_CREDITS
                CREATE_SANDBOX_PROXY_PROFILE -> Value.CREATE_SANDBOX_PROXY_PROFILE
                UPDATE_SANDBOX_PROXY_PROFILE -> Value.UPDATE_SANDBOX_PROXY_PROFILE
                DELETE_SANDBOX_PROXY_PROFILE -> Value.DELETE_SANDBOX_PROXY_PROFILE
                CREATE_SANDBOX_POLICY -> Value.CREATE_SANDBOX_POLICY
                UPDATE_SANDBOX_POLICY -> Value.UPDATE_SANDBOX_POLICY
                DELETE_SANDBOX_POLICY -> Value.DELETE_SANDBOX_POLICY
                CREATE_COMPUTER_ENVIRONMENT -> Value.CREATE_COMPUTER_ENVIRONMENT
                UPDATE_COMPUTER_ENVIRONMENT -> Value.UPDATE_COMPUTER_ENVIRONMENT
                ARCHIVE_COMPUTER_ENVIRONMENT -> Value.ARCHIVE_COMPUTER_ENVIRONMENT
                UPDATE_FLEET_FEEDBACK -> Value.UPDATE_FLEET_FEEDBACK
                DELETE_FLEET_FEEDBACK -> Value.DELETE_FLEET_FEEDBACK
                TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION -> Value.TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION
                LIST_SANDBOX_CLAIMS -> Value.LIST_SANDBOX_CLAIMS
                GET_SANDBOX_CLAIM -> Value.GET_SANDBOX_CLAIM
                GET_SANDBOX_CLAIM_STATUS -> Value.GET_SANDBOX_CLAIM_STATUS
                CREATE_SANDBOX_CLAIM -> Value.CREATE_SANDBOX_CLAIM
                UPDATE_SANDBOX_CLAIM -> Value.UPDATE_SANDBOX_CLAIM
                DELETE_SANDBOX_CLAIM -> Value.DELETE_SANDBOX_CLAIM
                BATCH_DELETE_SANDBOX_CLAIMS -> Value.BATCH_DELETE_SANDBOX_CLAIMS
                START_SANDBOX_CLAIM -> Value.START_SANDBOX_CLAIM
                STOP_SANDBOX_CLAIM -> Value.STOP_SANDBOX_CLAIM
                GENERATE_SANDBOX_SERVICE_URL -> Value.GENERATE_SANDBOX_SERVICE_URL
                GENERATE_SANDBOX_DOWNLOAD_URL -> Value.GENERATE_SANDBOX_DOWNLOAD_URL
                CAPTURE_SANDBOX_SNAPSHOT -> Value.CAPTURE_SANDBOX_SNAPSHOT
                LIST_SANDBOX_SNAPSHOTS -> Value.LIST_SANDBOX_SNAPSHOTS
                GET_SANDBOX_SNAPSHOT -> Value.GET_SANDBOX_SNAPSHOT
                CREATE_SANDBOX_SNAPSHOT -> Value.CREATE_SANDBOX_SNAPSHOT
                TAG_SANDBOX_SNAPSHOT -> Value.TAG_SANDBOX_SNAPSHOT
                DELETE_SANDBOX_SNAPSHOT -> Value.DELETE_SANDBOX_SNAPSHOT
                LIST_SANDBOX_VOLUMES -> Value.LIST_SANDBOX_VOLUMES
                GET_SANDBOX_VOLUME -> Value.GET_SANDBOX_VOLUME
                CREATE_SANDBOX_VOLUME -> Value.CREATE_SANDBOX_VOLUME
                CLONE_SANDBOX_VOLUME -> Value.CLONE_SANDBOX_VOLUME
                UPDATE_SANDBOX_VOLUME -> Value.UPDATE_SANDBOX_VOLUME
                DELETE_SANDBOX_VOLUME -> Value.DELETE_SANDBOX_VOLUME
                LIST_SANDBOX_REGISTRIES -> Value.LIST_SANDBOX_REGISTRIES
                GET_SANDBOX_REGISTRY -> Value.GET_SANDBOX_REGISTRY
                CREATE_SANDBOX_REGISTRY -> Value.CREATE_SANDBOX_REGISTRY
                UPDATE_SANDBOX_REGISTRY -> Value.UPDATE_SANDBOX_REGISTRY
                DELETE_SANDBOX_REGISTRY -> Value.DELETE_SANDBOX_REGISTRY
                LIST_SANDBOX_FUNCTIONS -> Value.LIST_SANDBOX_FUNCTIONS
                GET_SANDBOX_FUNCTION -> Value.GET_SANDBOX_FUNCTION
                CREATE_SANDBOX_FUNCTION -> Value.CREATE_SANDBOX_FUNCTION
                UPDATE_SANDBOX_FUNCTION -> Value.UPDATE_SANDBOX_FUNCTION
                DEPLOY_SANDBOX_FUNCTION -> Value.DEPLOY_SANDBOX_FUNCTION
                DELETE_SANDBOX_FUNCTION -> Value.DELETE_SANDBOX_FUNCTION
                GENERATE_SANDBOX_FUNCTION_TOKEN -> Value.GENERATE_SANDBOX_FUNCTION_TOKEN
                GET_SANDBOX_FUNCTION_LOGS -> Value.GET_SANDBOX_FUNCTION_LOGS
                ACTIVATE_SANDBOX_CLUSTER -> Value.ACTIVATE_SANDBOX_CLUSTER
                CORDON_SANDBOX_CLUSTER -> Value.CORDON_SANDBOX_CLUSTER
                RETIRE_SANDBOX_CLUSTER -> Value.RETIRE_SANDBOX_CLUSTER
                UPDATE_SANDBOX_CLUSTER_VOLUME_UUID -> Value.UPDATE_SANDBOX_CLUSTER_VOLUME_UUID
                UPDATE_SANDBOX_RECREATE_REFUSAL -> Value.UPDATE_SANDBOX_RECREATE_REFUSAL
                MAP_SANDBOX_WORKSPACE_CLUSTER -> Value.MAP_SANDBOX_WORKSPACE_CLUSTER
                UNMAP_SANDBOX_WORKSPACE_CLUSTER -> Value.UNMAP_SANDBOX_WORKSPACE_CLUSTER
                REGISTER_SANDBOX_CLUSTER -> Value.REGISTER_SANDBOX_CLUSTER
                ROTATE_SANDBOX_CLUSTER_SECRET -> Value.ROTATE_SANDBOX_CLUSTER_SECRET
                FINISH_SANDBOX_CLUSTER_ROTATION -> Value.FINISH_SANDBOX_CLUSTER_ROTATION
                SET_SANDBOX_CLUSTER_DEFAULT -> Value.SET_SANDBOX_CLUSTER_DEFAULT
                FORGET_SANDBOX_CLUSTER -> Value.FORGET_SANDBOX_CLUSTER
                CREATE_DATA_PLANE -> Value.CREATE_DATA_PLANE
                DELETE_DATA_PLANE -> Value.DELETE_DATA_PLANE
                UPDATE_DATA_PLANE -> Value.UPDATE_DATA_PLANE
                CREATE_ANNOTATION_QUEUE -> Value.CREATE_ANNOTATION_QUEUE
                POPULATE_ANNOTATION_QUEUE -> Value.POPULATE_ANNOTATION_QUEUE
                DELETE_ANNOTATION_QUEUE -> Value.DELETE_ANNOTATION_QUEUE
                DELETE_ANNOTATION_QUEUES -> Value.DELETE_ANNOTATION_QUEUES
                UPDATE_ANNOTATION_QUEUE -> Value.UPDATE_ANNOTATION_QUEUE
                ADD_RUNS_TO_ANNOTATION_QUEUE -> Value.ADD_RUNS_TO_ANNOTATION_QUEUE
                EXPORT_ANNOTATION_QUEUE -> Value.EXPORT_ANNOTATION_QUEUE
                UPDATE_ANNOTATION_QUEUE_RUN -> Value.UPDATE_ANNOTATION_QUEUE_RUN
                DELETE_ANNOTATION_QUEUE_RUN -> Value.DELETE_ANNOTATION_QUEUE_RUN
                DELETE_ANNOTATION_QUEUE_RUNS -> Value.DELETE_ANNOTATION_QUEUE_RUNS
                CREATE_ANNOTATION_QUEUE_RUN_STATUS -> Value.CREATE_ANNOTATION_QUEUE_RUN_STATUS
                CREATE_ANNOTATION_QUEUE_ITEM_STATUS -> Value.CREATE_ANNOTATION_QUEUE_ITEM_STATUS
                LOGIN -> Value.LOGIN
                SEND_SSO_EMAIL_CONFIRMATION -> Value.SEND_SSO_EMAIL_CONFIRMATION
                CONFIRM_SSO_USER_EMAIL -> Value.CONFIRM_SSO_USER_EMAIL
                PROVISION_SSO_USER -> Value.PROVISION_SSO_USER
                EXECUTE_CUSTOM_CODE -> Value.EXECUTE_CUSTOM_CODE
                GENERATE_DATASET -> Value.GENERATE_DATASET
                EVALUATE_EXPERIMENT -> Value.EVALUATE_EXPERIMENT
                CREATE_FEEDBACK -> Value.CREATE_FEEDBACK
                CREATE_FEEDBACK_FORMULA -> Value.CREATE_FEEDBACK_FORMULA
                UPDATE_FEEDBACK_FORMULA -> Value.UPDATE_FEEDBACK_FORMULA
                DELETE_FEEDBACK_FORMULA -> Value.DELETE_FEEDBACK_FORMULA
                CREATE_FEEDBACK_CONFIG -> Value.CREATE_FEEDBACK_CONFIG
                UPDATE_FEEDBACK_CONFIG -> Value.UPDATE_FEEDBACK_CONFIG
                DELETE_FEEDBACK_CONFIG -> Value.DELETE_FEEDBACK_CONFIG
                INVALIDATE_MCP_TOOLS_CACHE -> Value.INVALIDATE_MCP_TOOLS_CACHE
                MCP_PROXY -> Value.MCP_PROXY
                CREATE_ONBOARDING_STATE -> Value.CREATE_ONBOARDING_STATE
                UPDATE_ONBOARDING_STATE -> Value.UPDATE_ONBOARDING_STATE
                CREATE_ORGANIZATION -> Value.CREATE_ORGANIZATION
                DELETE_ORGANIZATION -> Value.DELETE_ORGANIZATION
                DELETE_PENDING_ORGANIZATION_INVITE -> Value.DELETE_PENDING_ORGANIZATION_INVITE
                CLAIM_PENDING_ORGANIZATION_INVITE -> Value.CLAIM_PENDING_ORGANIZATION_INVITE
                CREATE_PLAYGROUND_SETTINGS -> Value.CREATE_PLAYGROUND_SETTINGS
                UPDATE_PLAYGROUND_SETTINGS -> Value.UPDATE_PLAYGROUND_SETTINGS
                DELETE_PLAYGROUND_SETTINGS -> Value.DELETE_PLAYGROUND_SETTINGS
                CREATE_SERVICE_ACCOUNT -> Value.CREATE_SERVICE_ACCOUNT
                UPDATE_SERVICE_ACCOUNT -> Value.UPDATE_SERVICE_ACCOUNT
                DELETE_SERVICE_ACCOUNT -> Value.DELETE_SERVICE_ACCOUNT
                CREATE_TENANT -> Value.CREATE_TENANT
                CREATE_FILTER_VIEW -> Value.CREATE_FILTER_VIEW
                UPDATE_FILTER_VIEW -> Value.UPDATE_FILTER_VIEW
                RENAME_FILTER_VIEW -> Value.RENAME_FILTER_VIEW
                DELETE_FILTER_VIEW -> Value.DELETE_FILTER_VIEW
                CREATE_REDACTION_RULE -> Value.CREATE_REDACTION_RULE
                UPDATE_REDACTION_RULE -> Value.UPDATE_REDACTION_RULE
                DELETE_REDACTION_RULE -> Value.DELETE_REDACTION_RULE
                UPDATE_REDACTION_SETTINGS -> Value.UPDATE_REDACTION_SETTINGS
                CREATE_INSIGHTS_JOB -> Value.CREATE_INSIGHTS_JOB
                CREATE_INSIGHTS_JOB_CONFIG -> Value.CREATE_INSIGHTS_JOB_CONFIG
                UPDATE_INSIGHTS_JOB_CONFIG -> Value.UPDATE_INSIGHTS_JOB_CONFIG
                DELETE_INSIGHTS_JOB_CONFIG -> Value.DELETE_INSIGHTS_JOB_CONFIG
                UPDATE_INSIGHTS_JOB -> Value.UPDATE_INSIGHTS_JOB
                DELETE_INSIGHTS_JOB -> Value.DELETE_INSIGHTS_JOB
                READ_CHARTS -> Value.READ_CHARTS
                READ_CHART_PREVIEW -> Value.READ_CHART_PREVIEW
                READ_CHART -> Value.READ_CHART
                READ_CHART_SECTION -> Value.READ_CHART_SECTION
                VALIDATE_EXAMPLE -> Value.VALIDATE_EXAMPLE
                VALIDATE_EXAMPLES -> Value.VALIDATE_EXAMPLES
                READ_SHARED_DELTA -> Value.READ_SHARED_DELTA
                READ_SHARED_DELTA_STREAM -> Value.READ_SHARED_DELTA_STREAM
                GENERATE_SHARED_DATASET_QUERY -> Value.GENERATE_SHARED_DATASET_QUERY
                GENERATE_RUNS_QUERY -> Value.GENERATE_RUNS_QUERY
                READ_TRACING_DASHBOARD -> Value.READ_TRACING_DASHBOARD
                GENERATE_INSIGHTS_JOB_CONFIG -> Value.GENERATE_INSIGHTS_JOB_CONFIG
                READ_DATASET_DELTA -> Value.READ_DATASET_DELTA
                DELETE_PENDING_WORKSPACE_INVITE -> Value.DELETE_PENDING_WORKSPACE_INVITE
                CLAIM_PENDING_WORKSPACE_INVITE -> Value.CLAIM_PENDING_WORKSPACE_INVITE
                LIST_ANNOTATION_QUEUES -> Value.LIST_ANNOTATION_QUEUES
                GET_ANNOTATION_QUEUE -> Value.GET_ANNOTATION_QUEUE
                GET_ANNOTATION_QUEUE_RUNS -> Value.GET_ANNOTATION_QUEUE_RUNS
                GET_ANNOTATION_QUEUE_RUN -> Value.GET_ANNOTATION_QUEUE_RUN
                GET_ANNOTATION_QUEUES_FOR_RUN -> Value.GET_ANNOTATION_QUEUES_FOR_RUN
                GET_ANNOTATION_QUEUE_SIZE -> Value.GET_ANNOTATION_QUEUE_SIZE
                GET_ANNOTATION_QUEUE_ARCHIVED_SIZE -> Value.GET_ANNOTATION_QUEUE_ARCHIVED_SIZE
                GET_ANNOTATION_QUEUE_TOTAL_SIZE -> Value.GET_ANNOTATION_QUEUE_TOTAL_SIZE
                RESOLVE_ANNOTATION_QUEUE_RUN -> Value.RESOLVE_ANNOTATION_QUEUE_RUN
                GET_AUDIT_LOGS -> Value.GET_AUDIT_LOGS
                GET_SSO_SETTINGS -> Value.GET_SSO_SETTINGS
                LIST_BULK_EXPORTS -> Value.LIST_BULK_EXPORTS
                LIST_BULK_EXPORT_DESTINATIONS -> Value.LIST_BULK_EXPORT_DESTINATIONS
                GET_BULK_EXPORT -> Value.GET_BULK_EXPORT
                GET_BULK_EXPORT_RUNS -> Value.GET_BULK_EXPORT_RUNS
                GET_BULK_EXPORT_RUN -> Value.GET_BULK_EXPORT_RUN
                GET_BULK_EXPORT_RUNS_FILTERED -> Value.GET_BULK_EXPORT_RUNS_FILTERED
                LIST_CHART_SECTIONS -> Value.LIST_CHART_SECTIONS
                GET_DATASET_VERSIONS -> Value.GET_DATASET_VERSIONS
                DIFF_DATASET_VERSIONS -> Value.DIFF_DATASET_VERSIONS
                GET_DATASET_VERSION -> Value.GET_DATASET_VERSION
                READ_DATASET_SHARE_STATE -> Value.READ_DATASET_SHARE_STATE
                COUNT_EXAMPLES -> Value.COUNT_EXAMPLES
                LIST_FEEDBACK_FORMULAS -> Value.LIST_FEEDBACK_FORMULAS
                GET_FEEDBACK_FORMULA -> Value.GET_FEEDBACK_FORMULA
                LIST_FEEDBACK_CONFIGS -> Value.LIST_FEEDBACK_CONFIGS
                GET_MCP_TOOLS -> Value.GET_MCP_TOOLS
                MCP_PROXY_GET -> Value.MCP_PROXY_GET
                GET_ONBOARDING_STATE -> Value.GET_ONBOARDING_STATE
                READ_MODEL_PRICE_MAP -> Value.READ_MODEL_PRICE_MAP
                LIST_ORGANIZATIONS -> Value.LIST_ORGANIZATIONS
                GET_ORGANIZATION_INFO -> Value.GET_ORGANIZATION_INFO
                GET_ORGANIZATION_BILLING_INFO -> Value.GET_ORGANIZATION_BILLING_INFO
                GET_ORG_DASHBOARD -> Value.GET_ORG_DASHBOARD
                GET_COMPANY_INFO -> Value.GET_COMPANY_INFO
                LIST_ORGANIZATION_ROLES -> Value.LIST_ORGANIZATION_ROLES
                LIST_PERMISSIONS -> Value.LIST_PERMISSIONS
                LIST_PENDING_ORGANIZATION_INVITES -> Value.LIST_PENDING_ORGANIZATION_INVITES
                LIST_ORG_MEMBERS -> Value.LIST_ORG_MEMBERS
                GET_ORG_USAGE -> Value.GET_ORG_USAGE
                GET_GRANULAR_USAGE_TRACES -> Value.GET_GRANULAR_USAGE_TRACES
                EXPORT_GRANULAR_USAGE_TRACES_CSV -> Value.EXPORT_GRANULAR_USAGE_TRACES_CSV
                GET_GRANULAR_USAGE_DEPLOYMENTS -> Value.GET_GRANULAR_USAGE_DEPLOYMENTS
                EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV -> Value.EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV
                EXPORT_USAGE_BACKFILL_CSV -> Value.EXPORT_USAGE_BACKFILL_CSV
                GET_LOGIN_METHODS -> Value.GET_LOGIN_METHODS
                GET_SSO_SETTINGS_CURRENT -> Value.GET_SSO_SETTINGS_CURRENT
                LIST_ORG_SERVICE_KEYS -> Value.LIST_ORG_SERVICE_KEYS
                LIST_ORG_PERSONAL_ACCESS_TOKENS -> Value.LIST_ORG_PERSONAL_ACCESS_TOKENS
                LIST_ALL_ORG_PERSONAL_ACCESS_TOKENS -> Value.LIST_ALL_ORG_PERSONAL_ACCESS_TOKENS
                LIST_SERVICE_ACCOUNTS -> Value.LIST_SERVICE_ACCOUNTS
                GET_SERVICE_ACCOUNT -> Value.GET_SERVICE_ACCOUNT
                LIST_FILTER_VIEWS -> Value.LIST_FILTER_VIEWS
                GET_FILTER_VIEW -> Value.GET_FILTER_VIEW
                LIST_INSIGHTS_JOBS -> Value.LIST_INSIGHTS_JOBS
                LIST_INSIGHTS_JOB_CONFIGS -> Value.LIST_INSIGHTS_JOB_CONFIGS
                GET_INSIGHTS_JOB -> Value.GET_INSIGHTS_JOB
                GET_INSIGHTS_JOB_RUNS -> Value.GET_INSIGHTS_JOB_RUNS
                GET_RUN_CLUSTER -> Value.GET_RUN_CLUSTER
                GET_USAGE_LIMITS -> Value.GET_USAGE_LIMITS
                GET_ORG_USAGE_LIMITS -> Value.GET_ORG_USAGE_LIMITS
                LIST_WORKSPACES -> Value.LIST_WORKSPACES
                LIST_PENDING_WORKSPACE_INVITES -> Value.LIST_PENDING_WORKSPACE_INVITES
                GET_WORKSPACE_STATS -> Value.GET_WORKSPACE_STATS
                LIST_WORKSPACE_MEMBERS -> Value.LIST_WORKSPACE_MEMBERS
                GET_SHARED_TOKENS -> Value.GET_SHARED_TOKENS
                GET_WORKSPACE_USAGE_LIMITS_INFO -> Value.GET_WORKSPACE_USAGE_LIMITS_INFO
                LIST_TAG_KEYS -> Value.LIST_TAG_KEYS
                GET_TAG_KEY -> Value.GET_TAG_KEY
                LIST_TAG_VALUES -> Value.LIST_TAG_VALUES
                GET_TAG_VALUE -> Value.GET_TAG_VALUE
                LIST_TAGS -> Value.LIST_TAGS
                LIST_TAGS_FOR_RESOURCE -> Value.LIST_TAGS_FOR_RESOURCE
                LIST_TAGGINGS -> Value.LIST_TAGGINGS
                GET_SHARED_EXAMPLES_COUNT -> Value.GET_SHARED_EXAMPLES_COUNT
                LIST_DATASETS -> Value.LIST_DATASETS
                LIST_DATASET_VERSIONS -> Value.LIST_DATASET_VERSIONS
                LIST_EXAMPLES -> Value.LIST_EXAMPLES
                GET_EXAMPLE -> Value.GET_EXAMPLE
                GET_EXPERIMENT_VIEW_OVERRIDES -> Value.GET_EXPERIMENT_VIEW_OVERRIDES
                GET_EXPERIMENT_VIEW_OVERRIDE -> Value.GET_EXPERIMENT_VIEW_OVERRIDE
                GET_DATASET_COMPARISON_VIEW -> Value.GET_DATASET_COMPARISON_VIEW
                STREAM_DATASET_COMPARISON_VIEW -> Value.STREAM_DATASET_COMPARISON_VIEW
                STREAM_FEEDBACK_DELTA -> Value.STREAM_FEEDBACK_DELTA
                READ_COMPARATIVE_EXPERIMENTS -> Value.READ_COMPARATIVE_EXPERIMENTS
                STREAM_GROUPED_EXPERIMENTS -> Value.STREAM_GROUPED_EXPERIMENTS
                READ_TRACER_SESSION -> Value.READ_TRACER_SESSION
                GET_RUN_URL -> Value.GET_RUN_URL
                QUERY_RUN -> Value.QUERY_RUN
                QUERY_RUNS -> Value.QUERY_RUNS
                BATCH_QUERY_RUNS -> Value.BATCH_QUERY_RUNS
                QUERY_TRACE -> Value.QUERY_TRACE
                QUERY_TRACES -> Value.QUERY_TRACES
                QUERY_TRACE_MESSAGES -> Value.QUERY_TRACE_MESSAGES
                BATCH_QUERY_TRACE_MESSAGES -> Value.BATCH_QUERY_TRACE_MESSAGES
                QUERY_THREAD_MESSAGES -> Value.QUERY_THREAD_MESSAGES
                QUERY_SINGLE_THREAD_STATS -> Value.QUERY_SINGLE_THREAD_STATS
                QUERY_THREAD_STATS -> Value.QUERY_THREAD_STATS
                QUERY_THREAD_TRACES -> Value.QUERY_THREAD_TRACES
                QUERY_THREADS -> Value.QUERY_THREADS
                LIST_GITHUB_THREAD_OUTCOMES -> Value.LIST_GITHUB_THREAD_OUTCOMES
                QUERY_GITHUB_THREAD_OUTCOMES -> Value.QUERY_GITHUB_THREAD_OUTCOMES
                LIST_PAIRWISE_QUEUES -> Value.LIST_PAIRWISE_QUEUES
                GET_PAIRWISE_QUEUE -> Value.GET_PAIRWISE_QUEUE
                LIST_PAIRWISE_ENTRIES -> Value.LIST_PAIRWISE_ENTRIES
                READ_RUN -> Value.READ_RUN
                READ_RUNS -> Value.READ_RUNS
                READ_EXAMPLE -> Value.READ_EXAMPLE
                READ_EXAMPLES -> Value.READ_EXAMPLES
                READ_FEEDBACK -> Value.READ_FEEDBACK
                READ_FEEDBACKS -> Value.READ_FEEDBACKS
                CREATE_LICENSE_SHARE_LINK -> Value.CREATE_LICENSE_SHARE_LINK
                CREATE_PROVISIONED_SAAS_ORG -> Value.CREATE_PROVISIONED_SAAS_ORG
                MINT_SELF_HOSTED_LICENSE -> Value.MINT_SELF_HOSTED_LICENSE
                INVITE_PROVISIONED_ORG_MEMBER -> Value.INVITE_PROVISIONED_ORG_MEMBER
                CREATE_SELF_HOSTED_CUSTOMER -> Value.CREATE_SELF_HOSTED_CUSTOMER
                UPDATE_SELF_HOSTED_CUSTOMER -> Value.UPDATE_SELF_HOSTED_CUSTOMER
                UPDATE_SELF_HOSTED_LICENSE -> Value.UPDATE_SELF_HOSTED_LICENSE
                GET_SELF_HOSTED_CUSTOMER -> Value.GET_SELF_HOSTED_CUSTOMER
                GET_PROVISIONED_SAAS_ORG -> Value.GET_PROVISIONED_SAAS_ORG
                UPDATE_PROVISIONED_SAAS_ORG -> Value.UPDATE_PROVISIONED_SAAS_ORG
                GET_ENTITLEMENTS -> Value.GET_ENTITLEMENTS
                UPDATE_ENTITLEMENTS -> Value.UPDATE_ENTITLEMENTS
                DELETE_ENTITLEMENTS -> Value.DELETE_ENTITLEMENTS
                CREATE_OAUTH_CLIENT -> Value.CREATE_OAUTH_CLIENT
                UPDATE_OAUTH_CLIENT -> Value.UPDATE_OAUTH_CLIENT
                DELETE_OAUTH_CLIENT -> Value.DELETE_OAUTH_CLIENT
                ROTATE_OAUTH_CLIENT_SECRET -> Value.ROTATE_OAUTH_CLIENT_SECRET
                REVOKE_OAUTH_GRANT -> Value.REVOKE_OAUTH_GRANT
                CREATE_CUSTOM_APP -> Value.CREATE_CUSTOM_APP
                LIST_CUSTOM_APPS -> Value.LIST_CUSTOM_APPS
                UPDATE_CUSTOM_APP -> Value.UPDATE_CUSTOM_APP
                DELETE_CUSTOM_APP -> Value.DELETE_CUSTOM_APP
                BULK_DELETE_CUSTOM_APPS -> Value.BULK_DELETE_CUSTOM_APPS
                UPDATE_CUSTOM_APP_SHARE -> Value.UPDATE_CUSTOM_APP_SHARE
                UPDATE_CUSTOM_APP_CLAIM -> Value.UPDATE_CUSTOM_APP_CLAIM
                DOWNLOAD_CUSTOM_APP_SOURCE -> Value.DOWNLOAD_CUSTOM_APP_SOURCE
                CREATE_CUSTOM_APP_EDITING_CREDENTIAL -> Value.CREATE_CUSTOM_APP_EDITING_CREDENTIAL
                CREATE_CUSTOM_APP_EDITING_SANDBOX -> Value.CREATE_CUSTOM_APP_EDITING_SANDBOX
                DELETE_CUSTOM_APP_EDITING_SANDBOX -> Value.DELETE_CUSTOM_APP_EDITING_SANDBOX
                CREATE_TASKSET -> Value.CREATE_TASKSET
                UPDATE_TASKSET -> Value.UPDATE_TASKSET
                DELETE_TASKSET -> Value.DELETE_TASKSET
                CREATE_TASKSET_VERSION -> Value.CREATE_TASKSET_VERSION
                DOWNLOAD_TASKSET_BUNDLE -> Value.DOWNLOAD_TASKSET_BUNDLE
                CREATE_TASKSET_TASK -> Value.CREATE_TASKSET_TASK
                CREATE_TASKSET_TASK_VERSION -> Value.CREATE_TASKSET_TASK_VERSION
                DELETE_TASKSET_TASK -> Value.DELETE_TASKSET_TASK
                GET_TASKSET_TASK_FILE_CONTENT -> Value.GET_TASKSET_TASK_FILE_CONTENT
                CREATE_TASKSET_WORLD -> Value.CREATE_TASKSET_WORLD
                CREATE_TASKSET_WORLD_VERSION -> Value.CREATE_TASKSET_WORLD_VERSION
                GET_TASKSET_WORLD_FILE_CONTENT -> Value.GET_TASKSET_WORLD_FILE_CONTENT
                CREATE_TASKSET_RUN -> Value.CREATE_TASKSET_RUN
                CANCEL_TASKSET_RUN -> Value.CANCEL_TASKSET_RUN
                UPLOAD_TASKSET_RUN_ARTIFACTS -> Value.UPLOAD_TASKSET_RUN_ARTIFACTS
                DOWNLOAD_TASKSET_RUN_ARTIFACTS -> Value.DOWNLOAD_TASKSET_RUN_ARTIFACTS
                CREATE_TASKSET_BUILD_REPLY -> Value.CREATE_TASKSET_BUILD_REPLY
                CANCEL_TASKSET_BUILD -> Value.CANCEL_TASKSET_BUILD
                RESOLVE_TASKSET_BUILD_FLAG -> Value.RESOLVE_TASKSET_BUILD_FLAG
                RESOLVE_TASKSET_BUILD_BLOCKER -> Value.RESOLVE_TASKSET_BUILD_BLOCKER
                CREATE_SIMULATION -> Value.CREATE_SIMULATION
                UPDATE_SIMULATION -> Value.UPDATE_SIMULATION
                DELETE_SIMULATION -> Value.DELETE_SIMULATION
                GET_SIMULATION_FILE_CONTENT -> Value.GET_SIMULATION_FILE_CONTENT
                DOWNLOAD_SIMULATION_BUNDLE -> Value.DOWNLOAD_SIMULATION_BUNDLE
                UPLOAD_SIMULATION_WORLD -> Value.UPLOAD_SIMULATION_WORLD
                UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH -> Value.UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH
                UPLOAD_SIMULATION_TASK -> Value.UPLOAD_SIMULATION_TASK
                DELETE_SIMULATION_TASK -> Value.DELETE_SIMULATION_TASK
                CREATE_SIMULATION_VERSION -> Value.CREATE_SIMULATION_VERSION
                CREATE_SIMULATION_BUILD_REPLY -> Value.CREATE_SIMULATION_BUILD_REPLY
                CANCEL_SIMULATION_BUILD -> Value.CANCEL_SIMULATION_BUILD
                RESUME_SIMULATION_BUILD -> Value.RESUME_SIMULATION_BUILD
                PUBLISH_SIMULATION_VERSION -> Value.PUBLISH_SIMULATION_VERSION
                CREATE_SIMULATION_RUN -> Value.CREATE_SIMULATION_RUN
                UPLOAD_SIMULATION_RUN_WORLD -> Value.UPLOAD_SIMULATION_RUN_WORLD
                UPLOAD_SIMULATION_RUN_AGENT_SERVICE_GRAPH ->
                    Value.UPLOAD_SIMULATION_RUN_AGENT_SERVICE_GRAPH
                UPLOAD_SIMULATION_RUN_TASK -> Value.UPLOAD_SIMULATION_RUN_TASK
                DELETE_SIMULATION_RUN_TASK -> Value.DELETE_SIMULATION_RUN_TASK
                START_SIMULATION_RUN -> Value.START_SIMULATION_RUN
                CANCEL_SIMULATION_RUN -> Value.CANCEL_SIMULATION_RUN
                DOWNLOAD_SIMULATION_RUN_BUNDLE -> Value.DOWNLOAD_SIMULATION_RUN_BUNDLE
                UPLOAD_SIMULATION_RUN_ARTIFACTS -> Value.UPLOAD_SIMULATION_RUN_ARTIFACTS
                DOWNLOAD_SIMULATION_RUN_ARTIFACTS -> Value.DOWNLOAD_SIMULATION_RUN_ARTIFACTS
                CREATE_SIMULATION_FLAG_OR_BLOCKER -> Value.CREATE_SIMULATION_FLAG_OR_BLOCKER
                RESOLVE_SIMULATION_FLAG_OR_BLOCKER -> Value.RESOLVE_SIMULATION_FLAG_OR_BLOCKER
                CREATE_RED_TEAM_TARGET -> Value.CREATE_RED_TEAM_TARGET
                CREATE_RED_TEAM_RUN -> Value.CREATE_RED_TEAM_RUN
                CANCEL_RED_TEAM_RUN -> Value.CANCEL_RED_TEAM_RUN
                UPDATE_RED_TEAM_TARGET -> Value.UPDATE_RED_TEAM_TARGET
                UPDATE_RED_TEAM_ISSUE -> Value.UPDATE_RED_TEAM_ISSUE
                TEST_RED_TEAM_CONNECTION -> Value.TEST_RED_TEAM_CONNECTION
                REFRESH_RED_TEAM_DISCOVERY -> Value.REFRESH_RED_TEAM_DISCOVERY
                TEST_OP_GENERIC -> Value.TEST_OP_GENERIC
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
                CREATE_API_KEY -> Known.CREATE_API_KEY
                DELETE_API_KEY -> Known.DELETE_API_KEY
                CREATE_PERSONAL_ACCESS_TOKEN -> Known.CREATE_PERSONAL_ACCESS_TOKEN
                DELETE_PERSONAL_ACCESS_TOKEN -> Known.DELETE_PERSONAL_ACCESS_TOKEN
                REVOKE_PERSONAL_ACCESS_TOKEN -> Known.REVOKE_PERSONAL_ACCESS_TOKEN
                REINSTATE_PERSONAL_ACCESS_TOKEN -> Known.REINSTATE_PERSONAL_ACCESS_TOKEN
                CREATE_SERVICE_KEY -> Known.CREATE_SERVICE_KEY
                DELETE_SERVICE_KEY -> Known.DELETE_SERVICE_KEY
                UPDATE_SERVICE_KEY -> Known.UPDATE_SERVICE_KEY
                CREATE_ROLE -> Known.CREATE_ROLE
                UPDATE_ROLE -> Known.UPDATE_ROLE
                DELETE_ROLE -> Known.DELETE_ROLE
                UPSERT_ROLE_RESTRICTION -> Known.UPSERT_ROLE_RESTRICTION
                INVITE_USER_TO_ORG -> Known.INVITE_USER_TO_ORG
                INVITE_USERS_TO_ORG_BATCH -> Known.INVITE_USERS_TO_ORG_BATCH
                ADD_BASIC_AUTH_USERS_TO_ORG -> Known.ADD_BASIC_AUTH_USERS_TO_ORG
                UPDATE_BASIC_AUTH_USER -> Known.UPDATE_BASIC_AUTH_USER
                DELETE_ORG_PENDING_MEMBER -> Known.DELETE_ORG_PENDING_MEMBER
                UPDATE_ORG_PENDING_MEMBER -> Known.UPDATE_ORG_PENDING_MEMBER
                DELETE_ORG_MEMBER -> Known.DELETE_ORG_MEMBER
                UPDATE_ORG_MEMBER -> Known.UPDATE_ORG_MEMBER
                CREATE_SSO_SETTINGS -> Known.CREATE_SSO_SETTINGS
                UPDATE_SSO_SETTINGS -> Known.UPDATE_SSO_SETTINGS
                DELETE_SSO_SETTINGS -> Known.DELETE_SSO_SETTINGS
                UPDATE_DEFAULT_SSO_PROVISION_ORGANIZATION ->
                    Known.UPDATE_DEFAULT_SSO_PROVISION_ORGANIZATION
                UPDATE_LOGIN_METHODS -> Known.UPDATE_LOGIN_METHODS
                CREATE_OIDC_INTEGRATION -> Known.CREATE_OIDC_INTEGRATION
                UPDATE_OIDC_INTEGRATION -> Known.UPDATE_OIDC_INTEGRATION
                DELETE_OIDC_INTEGRATION -> Known.DELETE_OIDC_INTEGRATION
                CREATE_FEDERATION_RULE -> Known.CREATE_FEDERATION_RULE
                UPDATE_FEDERATION_RULE -> Known.UPDATE_FEDERATION_RULE
                DELETE_FEDERATION_RULE -> Known.DELETE_FEDERATION_RULE
                CREATE_OIDC_SSO_SETTINGS -> Known.CREATE_OIDC_SSO_SETTINGS
                UPDATE_OIDC_SSO_SETTINGS -> Known.UPDATE_OIDC_SSO_SETTINGS
                DELETE_OIDC_SSO_SETTINGS -> Known.DELETE_OIDC_SSO_SETTINGS
                DELETE_OIDC_SSO_LOGIN_METHOD -> Known.DELETE_OIDC_SSO_LOGIN_METHOD
                UPDATE_SSO_LOGIN_PROTOCOL -> Known.UPDATE_SSO_LOGIN_PROTOCOL
                UPDATE_ORGANIZATION_INFO -> Known.UPDATE_ORGANIZATION_INFO
                UPDATE_BUSINESS_INFO -> Known.UPDATE_BUSINESS_INFO
                UPDATE_PAYMENT_PLAN -> Known.UPDATE_PAYMENT_PLAN
                UPDATE_PAYMENT_METHOD -> Known.UPDATE_PAYMENT_METHOD
                CREATE_PAYMENT_SETUP_INTENT -> Known.CREATE_PAYMENT_SETUP_INTENT
                CREATE_PAYMENT_CHECKOUT_SESSION -> Known.CREATE_PAYMENT_CHECKOUT_SESSION
                CONFIRM_PAYMENT_CHECKOUT_SESSION -> Known.CONFIRM_PAYMENT_CHECKOUT_SESSION
                CREATE_PAYMENT_ACCOUNT_LINK -> Known.CREATE_PAYMENT_ACCOUNT_LINK
                CREATE_WORKSPACE -> Known.CREATE_WORKSPACE
                UPDATE_WORKSPACE -> Known.UPDATE_WORKSPACE
                DELETE_WORKSPACE -> Known.DELETE_WORKSPACE
                ADD_MEMBER_TO_WORKSPACE -> Known.ADD_MEMBER_TO_WORKSPACE
                ADD_MEMBERS_TO_WORKSPACE_BATCH -> Known.ADD_MEMBERS_TO_WORKSPACE_BATCH
                DELETE_WORKSPACE_MEMBER -> Known.DELETE_WORKSPACE_MEMBER
                UPDATE_WORKSPACE_MEMBER -> Known.UPDATE_WORKSPACE_MEMBER
                DELETE_WORKSPACE_PENDING_MEMBER -> Known.DELETE_WORKSPACE_PENDING_MEMBER
                UPDATE_WORKSPACE_PENDING_MEMBER -> Known.UPDATE_WORKSPACE_PENDING_MEMBER
                READ_WORKSPACE_ENCRYPTED_SECRETS -> Known.READ_WORKSPACE_ENCRYPTED_SECRETS
                READ_WORKSPACE_SECRETS -> Known.READ_WORKSPACE_SECRETS
                UPDATE_WORKSPACE_SECRETS -> Known.UPDATE_WORKSPACE_SECRETS
                DELETE_WORKSPACE_SECRET -> Known.DELETE_WORKSPACE_SECRET
                UPSERT_WORKSPACE_SECRET -> Known.UPSERT_WORKSPACE_SECRET
                READ_ORG_ENCRYPTED_SECRETS -> Known.READ_ORG_ENCRYPTED_SECRETS
                UPDATE_ORG_SECRETS -> Known.UPDATE_ORG_SECRETS
                UNSHARE_ENTITIES -> Known.UNSHARE_ENTITIES
                UPSERT_SLACK_APP_CONFIGURATION -> Known.UPSERT_SLACK_APP_CONFIGURATION
                DELETE_SLACK_APP_CONFIGURATION -> Known.DELETE_SLACK_APP_CONFIGURATION
                UPSERT_GITHUB_APP_CONFIGURATION -> Known.UPSERT_GITHUB_APP_CONFIGURATION
                UPDATE_GITHUB_APP_CONFIGURATION -> Known.UPDATE_GITHUB_APP_CONFIGURATION
                DELETE_GITHUB_APP_CONFIGURATION -> Known.DELETE_GITHUB_APP_CONFIGURATION
                UPSERT_BUILTIN_OAUTH_APP -> Known.UPSERT_BUILTIN_OAUTH_APP
                DELETE_BUILTIN_OAUTH_APP -> Known.DELETE_BUILTIN_OAUTH_APP
                UPSERT_GITLAB_CONNECTION -> Known.UPSERT_GITLAB_CONNECTION
                DELETE_GITLAB_CONNECTION -> Known.DELETE_GITLAB_CONNECTION
                SET_TENANT_HANDLE -> Known.SET_TENANT_HANDLE
                CREATE_TAG_KEY -> Known.CREATE_TAG_KEY
                UPDATE_TAG_KEY -> Known.UPDATE_TAG_KEY
                DELETE_TAG_KEY -> Known.DELETE_TAG_KEY
                CREATE_TAG_VALUE -> Known.CREATE_TAG_VALUE
                UPDATE_TAG_VALUE -> Known.UPDATE_TAG_VALUE
                DELETE_TAG_VALUE -> Known.DELETE_TAG_VALUE
                CREATE_TAGGING -> Known.CREATE_TAGGING
                DELETE_TAGGING -> Known.DELETE_TAGGING
                CREATE_AGENT -> Known.CREATE_AGENT
                CREATE_AGENT_ENVIRONMENT -> Known.CREATE_AGENT_ENVIRONMENT
                UPDATE_AGENT -> Known.UPDATE_AGENT
                DELETE_AGENT -> Known.DELETE_AGENT
                CREATE_AGENT_RUNTIME_BINDING -> Known.CREATE_AGENT_RUNTIME_BINDING
                UPDATE_AGENT_RUNTIME -> Known.UPDATE_AGENT_RUNTIME
                CREATE_AGENT_ENVIRONMENT_API_KEY -> Known.CREATE_AGENT_ENVIRONMENT_API_KEY
                DELETE_AGENT_ENVIRONMENT_API_KEY -> Known.DELETE_AGENT_ENVIRONMENT_API_KEY
                CREATE_AGENT_FEDERATED_LOGIN -> Known.CREATE_AGENT_FEDERATED_LOGIN
                DELETE_AGENT_FEDERATED_LOGIN -> Known.DELETE_AGENT_FEDERATED_LOGIN
                DISABLE_AGENT_ENVIRONMENT -> Known.DISABLE_AGENT_ENVIRONMENT
                ENABLE_AGENT_ENVIRONMENT -> Known.ENABLE_AGENT_ENVIRONMENT
                CREATE_TRACER_SESSION -> Known.CREATE_TRACER_SESSION
                UPDATE_TRACER_SESSION -> Known.UPDATE_TRACER_SESSION
                DELETE_TRACER_SESSION -> Known.DELETE_TRACER_SESSION
                DELETE_TRACER_SESSIONS -> Known.DELETE_TRACER_SESSIONS
                LIST_RULES -> Known.LIST_RULES
                DELETE_RUNS -> Known.DELETE_RUNS
                SHARE_RUN -> Known.SHARE_RUN
                UNSHARE_RUN -> Known.UNSHARE_RUN
                SHARE_THREAD -> Known.SHARE_THREAD
                UNSHARE_THREAD -> Known.UNSHARE_THREAD
                CREATE_DATASET -> Known.CREATE_DATASET
                CREATE_CSV_DATASET -> Known.CREATE_CSV_DATASET
                CREATE_EXPERIMENT_VIA_UPLOAD -> Known.CREATE_EXPERIMENT_VIA_UPLOAD
                CREATE_PLAYGROUND_EXPERIMENT -> Known.CREATE_PLAYGROUND_EXPERIMENT
                CREATE_COMPARATIVE_EXPERIMENT -> Known.CREATE_COMPARATIVE_EXPERIMENT
                DELETE_COMPARATIVE_EXPERIMENT -> Known.DELETE_COMPARATIVE_EXPERIMENT
                DELETE_DATASET -> Known.DELETE_DATASET
                DELETE_DATASETS -> Known.DELETE_DATASETS
                UPDATE_DATASET -> Known.UPDATE_DATASET
                UPDATE_DATASET_VERSION -> Known.UPDATE_DATASET_VERSION
                UPDATE_DATASET_SPLITS -> Known.UPDATE_DATASET_SPLITS
                SHARE_DATASET -> Known.SHARE_DATASET
                UNSHARE_DATASET -> Known.UNSHARE_DATASET
                CLONE_DATASET -> Known.CLONE_DATASET
                DOWNLOAD_DATASET -> Known.DOWNLOAD_DATASET
                CREATE_EXAMPLE -> Known.CREATE_EXAMPLE
                CREATE_EXAMPLES -> Known.CREATE_EXAMPLES
                UPDATE_EXAMPLE -> Known.UPDATE_EXAMPLE
                UPDATE_EXAMPLES -> Known.UPDATE_EXAMPLES
                UPDATE_EXAMPLES_METADATA -> Known.UPDATE_EXAMPLES_METADATA
                SYNC_EXAMPLES -> Known.SYNC_EXAMPLES
                DELETE_EXAMPLE -> Known.DELETE_EXAMPLE
                DELETE_EXAMPLES -> Known.DELETE_EXAMPLES
                CREATE_BULK_EXPORT -> Known.CREATE_BULK_EXPORT
                CANCEL_BULK_EXPORT -> Known.CANCEL_BULK_EXPORT
                READ_BULK_EXPORT_DESTINATION -> Known.READ_BULK_EXPORT_DESTINATION
                CREATE_BULK_EXPORT_DESTINATION -> Known.CREATE_BULK_EXPORT_DESTINATION
                UPDATE_BULK_EXPORT_DESTINATION -> Known.UPDATE_BULK_EXPORT_DESTINATION
                DELETE_BULK_EXPORT_DESTINATION -> Known.DELETE_BULK_EXPORT_DESTINATION
                UPDATE_TTL_SETTINGS -> Known.UPDATE_TTL_SETTINGS
                UPDATE_WORKSPACE_PAT_ACCESS_POLICY -> Known.UPDATE_WORKSPACE_PAT_ACCESS_POLICY
                UPDATE_USAGE_LIMIT -> Known.UPDATE_USAGE_LIMIT
                DELETE_USAGE_LIMIT -> Known.DELETE_USAGE_LIMIT
                CREATE_MODEL_PRICE_MAP -> Known.CREATE_MODEL_PRICE_MAP
                UPDATE_MODEL_PRICE_MAP -> Known.UPDATE_MODEL_PRICE_MAP
                DELETE_MODEL_PRICE_MAP -> Known.DELETE_MODEL_PRICE_MAP
                CREATE_CHART -> Known.CREATE_CHART
                UPDATE_CHART -> Known.UPDATE_CHART
                DELETE_CHART -> Known.DELETE_CHART
                CREATE_CHART_SECTION -> Known.CREATE_CHART_SECTION
                UPDATE_CHART_SECTION -> Known.UPDATE_CHART_SECTION
                DELETE_CHART_SECTION -> Known.DELETE_CHART_SECTION
                CLONE_CHART_SECTION -> Known.CLONE_CHART_SECTION
                CREATE_ORG_CHART -> Known.CREATE_ORG_CHART
                UPDATE_ORG_CHART -> Known.UPDATE_ORG_CHART
                DELETE_ORG_CHART -> Known.DELETE_ORG_CHART
                CREATE_ORG_CHART_SECTION -> Known.CREATE_ORG_CHART_SECTION
                UPDATE_ORG_CHART_SECTION -> Known.UPDATE_ORG_CHART_SECTION
                DELETE_ORG_CHART_SECTION -> Known.DELETE_ORG_CHART_SECTION
                CREATE_PROMPT_WEBHOOK -> Known.CREATE_PROMPT_WEBHOOK
                UPDATE_PROMPT_WEBHOOK -> Known.UPDATE_PROMPT_WEBHOOK
                DELETE_PROMPT_WEBHOOK -> Known.DELETE_PROMPT_WEBHOOK
                TEST_PROMPT_WEBHOOK -> Known.TEST_PROMPT_WEBHOOK
                CREATE_DEPLOYMENT -> Known.CREATE_DEPLOYMENT
                UPDATE_DEPLOYMENT -> Known.UPDATE_DEPLOYMENT
                DELETE_DEPLOYMENT -> Known.DELETE_DEPLOYMENT
                CANCEL_DEPLOYMENT_RUNS -> Known.CANCEL_DEPLOYMENT_RUNS
                RUN_DEPLOYMENT_ON_BEHALF_OF -> Known.RUN_DEPLOYMENT_ON_BEHALF_OF
                ACT_ON_DEPLOYMENT_ON_BEHALF_OF -> Known.ACT_ON_DEPLOYMENT_ON_BEHALF_OF
                UPDATE_DEPLOYMENT_RUN_ON_BEHALF_OF -> Known.UPDATE_DEPLOYMENT_RUN_ON_BEHALF_OF
                CREATE_ACCESS_POLICY -> Known.CREATE_ACCESS_POLICY
                DELETE_ACCESS_POLICY -> Known.DELETE_ACCESS_POLICY
                LIST_ACCESS_POLICIES -> Known.LIST_ACCESS_POLICIES
                READ_ACCESS_POLICY -> Known.READ_ACCESS_POLICY
                UPDATE_ACCESS_POLICY -> Known.UPDATE_ACCESS_POLICY
                ATTACH_ACCESS_POLICIES -> Known.ATTACH_ACCESS_POLICIES
                DETACH_ACCESS_POLICIES -> Known.DETACH_ACCESS_POLICIES
                READ_ROLE_ACCESS_POLICIES -> Known.READ_ROLE_ACCESS_POLICIES
                READ_TEAM_ACCESS_POLICIES -> Known.READ_TEAM_ACCESS_POLICIES
                CREATE_TEAM -> Known.CREATE_TEAM
                UPDATE_TEAM -> Known.UPDATE_TEAM
                DELETE_TEAM -> Known.DELETE_TEAM
                ADD_TEAM_MEMBERS -> Known.ADD_TEAM_MEMBERS
                ATTACH_TEAM_ACCESS_POLICY -> Known.ATTACH_TEAM_ACCESS_POLICY
                DETACH_TEAM_ACCESS_POLICY -> Known.DETACH_TEAM_ACCESS_POLICY
                REMOVE_TEAM_MEMBER -> Known.REMOVE_TEAM_MEMBER
                CREATE_TEAM_WORKSPACE_GRANT -> Known.CREATE_TEAM_WORKSPACE_GRANT
                UPDATE_TEAM_WORKSPACE_GRANT -> Known.UPDATE_TEAM_WORKSPACE_GRANT
                DELETE_TEAM_WORKSPACE_GRANT -> Known.DELETE_TEAM_WORKSPACE_GRANT
                READ_USER_GROUP_ACCESS_POLICIES -> Known.READ_USER_GROUP_ACCESS_POLICIES
                CREATE_USER_GROUP -> Known.CREATE_USER_GROUP
                UPDATE_USER_GROUP -> Known.UPDATE_USER_GROUP
                DELETE_USER_GROUP -> Known.DELETE_USER_GROUP
                ADD_USER_GROUP_MEMBERS -> Known.ADD_USER_GROUP_MEMBERS
                ATTACH_USER_GROUP_ACCESS_POLICY -> Known.ATTACH_USER_GROUP_ACCESS_POLICY
                DETACH_USER_GROUP_ACCESS_POLICY -> Known.DETACH_USER_GROUP_ACCESS_POLICY
                REMOVE_USER_GROUP_MEMBER -> Known.REMOVE_USER_GROUP_MEMBER
                CREATE_USER_GROUP_WORKSPACE_GRANT -> Known.CREATE_USER_GROUP_WORKSPACE_GRANT
                UPDATE_USER_GROUP_WORKSPACE_GRANT -> Known.UPDATE_USER_GROUP_WORKSPACE_GRANT
                DELETE_USER_GROUP_WORKSPACE_GRANT -> Known.DELETE_USER_GROUP_WORKSPACE_GRANT
                CREATE_SCIM_TOKEN -> Known.CREATE_SCIM_TOKEN
                UPDATE_SCIM_TOKEN -> Known.UPDATE_SCIM_TOKEN
                DELETE_SCIM_TOKEN -> Known.DELETE_SCIM_TOKEN
                CREATE_SCIM_USER -> Known.CREATE_SCIM_USER
                UPDATE_SCIM_USER -> Known.UPDATE_SCIM_USER
                DELETE_SCIM_USER -> Known.DELETE_SCIM_USER
                CREATE_SCIM_GROUP -> Known.CREATE_SCIM_GROUP
                UPDATE_SCIM_GROUP -> Known.UPDATE_SCIM_GROUP
                DELETE_SCIM_GROUP -> Known.DELETE_SCIM_GROUP
                CREATE_PROMPT_CANVAS_QUICK_ACTION -> Known.CREATE_PROMPT_CANVAS_QUICK_ACTION
                UPDATE_PROMPT_CANVAS_QUICK_ACTION -> Known.UPDATE_PROMPT_CANVAS_QUICK_ACTION
                DELETE_PROMPT_CANVAS_QUICK_ACTION -> Known.DELETE_PROMPT_CANVAS_QUICK_ACTION
                CREATE_FLEET_USAGE_LIMIT -> Known.CREATE_FLEET_USAGE_LIMIT
                UPDATE_FLEET_USAGE_LIMIT -> Known.UPDATE_FLEET_USAGE_LIMIT
                DELETE_FLEET_USAGE_LIMIT -> Known.DELETE_FLEET_USAGE_LIMIT
                UPDATE_CREDENTIAL -> Known.UPDATE_CREDENTIAL
                DELETE_CREDENTIAL -> Known.DELETE_CREDENTIAL
                CREATE_EXPERIMENT_VIEW_OVERRIDE -> Known.CREATE_EXPERIMENT_VIEW_OVERRIDE
                UPDATE_EXPERIMENT_VIEW_OVERRIDE -> Known.UPDATE_EXPERIMENT_VIEW_OVERRIDE
                DELETE_EXPERIMENT_VIEW_OVERRIDE -> Known.DELETE_EXPERIMENT_VIEW_OVERRIDE
                CREATE_ALERT_RULE -> Known.CREATE_ALERT_RULE
                UPDATE_ALERT_RULE -> Known.UPDATE_ALERT_RULE
                DELETE_ALERT_RULE -> Known.DELETE_ALERT_RULE
                TEST_ALERT_RULE -> Known.TEST_ALERT_RULE
                CREATE_FORGE_CONFIGURATION -> Known.CREATE_FORGE_CONFIGURATION
                UPDATE_FORGE_CONFIGURATION -> Known.UPDATE_FORGE_CONFIGURATION
                DELETE_FORGE_CONFIGURATION -> Known.DELETE_FORGE_CONFIGURATION
                TRIGGER_FORGE_CONFIGURATION -> Known.TRIGGER_FORGE_CONFIGURATION
                ADD_ANNOTATION_QUEUE_REVIEWER -> Known.ADD_ANNOTATION_QUEUE_REVIEWER
                REMOVE_ANNOTATION_QUEUE_REVIEWER -> Known.REMOVE_ANNOTATION_QUEUE_REVIEWER
                GET_ANNOTATION_QUEUE_REVIEWERS -> Known.GET_ANNOTATION_QUEUE_REVIEWERS
                CREATE_CUSTOM_VIEW -> Known.CREATE_CUSTOM_VIEW
                UPDATE_CUSTOM_VIEW -> Known.UPDATE_CUSTOM_VIEW
                DELETE_CUSTOM_VIEW -> Known.DELETE_CUSTOM_VIEW
                ADD_ITEMS_TO_ANNOTATION_QUEUE -> Known.ADD_ITEMS_TO_ANNOTATION_QUEUE
                DELETE_ANNOTATION_QUEUE_ITEM -> Known.DELETE_ANNOTATION_QUEUE_ITEM
                UPDATE_ANNOTATION_QUEUE_ITEM -> Known.UPDATE_ANNOTATION_QUEUE_ITEM
                SET_ANNOTATION_QUEUE_ITEM_FINAL -> Known.SET_ANNOTATION_QUEUE_ITEM_FINAL
                CLEAR_ANNOTATION_QUEUE_ITEM_FINAL -> Known.CLEAR_ANNOTATION_QUEUE_ITEM_FINAL
                UPDATE_ANNOTATION_QUEUE_ITEM_REVIEW -> Known.UPDATE_ANNOTATION_QUEUE_ITEM_REVIEW
                GET_ANNOTATION_QUEUE_ITEM_REVIEWS -> Known.GET_ANNOTATION_QUEUE_ITEM_REVIEWS
                GET_ANNOTATION_QUEUE_ITEMS -> Known.GET_ANNOTATION_QUEUE_ITEMS
                SUBMIT_NPS_RESPONSE -> Known.SUBMIT_NPS_RESPONSE
                SUBMIT_PRODUCT_FEEDBACK -> Known.SUBMIT_PRODUCT_FEEDBACK
                UPDATE_TRACE_FLIGHT_SCORE -> Known.UPDATE_TRACE_FLIGHT_SCORE
                CREATE_RESOURCE_GRANT -> Known.CREATE_RESOURCE_GRANT
                UPDATE_RESOURCE_GRANT -> Known.UPDATE_RESOURCE_GRANT
                DELETE_RESOURCE_GRANT -> Known.DELETE_RESOURCE_GRANT
                PROMOTE_ORG_RESOURCE -> Known.PROMOTE_ORG_RESOURCE
                LIST_ORG_RESOURCES -> Known.LIST_ORG_RESOURCES
                REMOVE_ORG_RESOURCE -> Known.REMOVE_ORG_RESOURCE
                CREATE_APPROVAL_RULE -> Known.CREATE_APPROVAL_RULE
                UPDATE_APPROVAL_RULE -> Known.UPDATE_APPROVAL_RULE
                DELETE_APPROVAL_RULE -> Known.DELETE_APPROVAL_RULE
                DECIDE_APPROVAL_REQUEST -> Known.DECIDE_APPROVAL_REQUEST
                CREATE_SNOWFLAKE_INSTALLATION -> Known.CREATE_SNOWFLAKE_INSTALLATION
                DISABLE_SNOWFLAKE_INSTALLATION -> Known.DISABLE_SNOWFLAKE_INSTALLATION
                CREATE_MCP_SERVER -> Known.CREATE_MCP_SERVER
                UPDATE_MCP_SERVER -> Known.UPDATE_MCP_SERVER
                DELETE_MCP_SERVER -> Known.DELETE_MCP_SERVER
                REGISTER_MCP_SERVER_OAUTH -> Known.REGISTER_MCP_SERVER_OAUTH
                CREATE_MCP_CREDENTIAL_SESSION -> Known.CREATE_MCP_CREDENTIAL_SESSION
                INVOKE_MCP_SERVER -> Known.INVOKE_MCP_SERVER
                INVOKE_MCP_GATEWAY -> Known.INVOKE_MCP_GATEWAY
                CREATE_MCP_GATEWAY -> Known.CREATE_MCP_GATEWAY
                UPDATE_MCP_GATEWAY -> Known.UPDATE_MCP_GATEWAY
                DELETE_MCP_GATEWAY -> Known.DELETE_MCP_GATEWAY
                REFRESH_MCP_GATEWAY_TOOLS -> Known.REFRESH_MCP_GATEWAY_TOOLS
                UPDATE_MCP_OIDC_CONNECTION -> Known.UPDATE_MCP_OIDC_CONNECTION
                DELETE_MCP_OIDC_CONNECTION -> Known.DELETE_MCP_OIDC_CONNECTION
                CREATE_MCP_PROFILE -> Known.CREATE_MCP_PROFILE
                UPDATE_MCP_PROFILE -> Known.UPDATE_MCP_PROFILE
                DELETE_MCP_PROFILE -> Known.DELETE_MCP_PROFILE
                CREATE_AGENT_POLICY -> Known.CREATE_AGENT_POLICY
                UPDATE_AGENT_POLICY -> Known.UPDATE_AGENT_POLICY
                DELETE_AGENT_POLICY -> Known.DELETE_AGENT_POLICY
                CREATE_CREDENTIAL -> Known.CREATE_CREDENTIAL
                READ_CREDENTIAL_SECRET -> Known.READ_CREDENTIAL_SECRET
                READ_CREDENTIAL_OAUTH2 -> Known.READ_CREDENTIAL_OAUTH2
                CREATE_OAUTH_PROVIDER -> Known.CREATE_OAUTH_PROVIDER
                UPDATE_OAUTH_PROVIDER -> Known.UPDATE_OAUTH_PROVIDER
                DELETE_OAUTH_PROVIDER -> Known.DELETE_OAUTH_PROVIDER
                START_OAUTH_CONNECTION -> Known.START_OAUTH_CONNECTION
                CONFIRM_OAUTH_CONNECTION -> Known.CONFIRM_OAUTH_CONNECTION
                COMPLETE_OAUTH_CONNECTION -> Known.COMPLETE_OAUTH_CONNECTION
                START_AGENT_AUTH_SECRET_INPUT -> Known.START_AGENT_AUTH_SECRET_INPUT
                CREATE_AGENT_AUTH_CONNECTION -> Known.CREATE_AGENT_AUTH_CONNECTION
                UPDATE_AGENT_AUTH_CONNECTION -> Known.UPDATE_AGENT_AUTH_CONNECTION
                DELETE_AGENT_AUTH_CONNECTION -> Known.DELETE_AGENT_AUTH_CONNECTION
                UPDATE_AGENT_AUTH_APP -> Known.UPDATE_AGENT_AUTH_APP
                DELETE_AGENT_AUTH_APP -> Known.DELETE_AGENT_AUTH_APP
                CREATE_AGENT_AUTH_APP_INSTALLATION -> Known.CREATE_AGENT_AUTH_APP_INSTALLATION
                DELETE_AGENT_AUTH_APP_INSTALLATION -> Known.DELETE_AGENT_AUTH_APP_INSTALLATION
                CREATE_AGENT_AUTH_OIDC_INTEGRATION -> Known.CREATE_AGENT_AUTH_OIDC_INTEGRATION
                UPDATE_AGENT_AUTH_OIDC_INTEGRATION -> Known.UPDATE_AGENT_AUTH_OIDC_INTEGRATION
                DELETE_AGENT_AUTH_OIDC_INTEGRATION -> Known.DELETE_AGENT_AUTH_OIDC_INTEGRATION
                CREATE_AGENT_AUTH_OUTBOUND_IDENTITY -> Known.CREATE_AGENT_AUTH_OUTBOUND_IDENTITY
                UPDATE_AGENT_AUTH_OUTBOUND_IDENTITY -> Known.UPDATE_AGENT_AUTH_OUTBOUND_IDENTITY
                DELETE_AGENT_AUTH_OUTBOUND_IDENTITY -> Known.DELETE_AGENT_AUTH_OUTBOUND_IDENTITY
                ISSUE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN ->
                    Known.ISSUE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN
                EXCHANGE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN ->
                    Known.EXCHANGE_AGENT_AUTH_OUTBOUND_IDENTITY_TOKEN
                UPDATE_AGENT_AUTH_SETTINGS -> Known.UPDATE_AGENT_AUTH_SETTINGS
                RESOLVE_AGENT_AUTH_AGENT -> Known.RESOLVE_AGENT_AUTH_AGENT
                LINK_AGENT_AUTH_PRINCIPAL_IDENTITY -> Known.LINK_AGENT_AUTH_PRINCIPAL_IDENTITY
                UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY -> Known.UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY
                CREATE_AGENT_AUTH_APP -> Known.CREATE_AGENT_AUTH_APP
                CREATE_DEPLOYMENTS_GITHUB_REPOSITORY -> Known.CREATE_DEPLOYMENTS_GITHUB_REPOSITORY
                MINT_AGENT_ACCESS_TOKEN -> Known.MINT_AGENT_ACCESS_TOKEN
                EXCHANGE_WORKLOAD_TOKEN -> Known.EXCHANGE_WORKLOAD_TOKEN
                ACCESS_RESOURCE_WITH_OVERSIGHT -> Known.ACCESS_RESOURCE_WITH_OVERSIGHT
                CREATE_CHANNEL_SUBSCRIPTION -> Known.CREATE_CHANNEL_SUBSCRIPTION
                DELETE_CHANNEL_SUBSCRIPTION -> Known.DELETE_CHANNEL_SUBSCRIPTION
                CREATE_TOOL -> Known.CREATE_TOOL
                UPDATE_TOOL -> Known.UPDATE_TOOL
                DELETE_TOOL -> Known.DELETE_TOOL
                CREATE_CONNECTION -> Known.CREATE_CONNECTION
                UPDATE_CONNECTION -> Known.UPDATE_CONNECTION
                DELETE_CONNECTION -> Known.DELETE_CONNECTION
                CREATE_MCP_VENDOR_SETTINGS -> Known.CREATE_MCP_VENDOR_SETTINGS
                UPDATE_MCP_VENDOR_SETTINGS -> Known.UPDATE_MCP_VENDOR_SETTINGS
                DELETE_MCP_VENDOR_SETTINGS -> Known.DELETE_MCP_VENDOR_SETTINGS
                CREATE_EVALUATOR -> Known.CREATE_EVALUATOR
                UPDATE_EVALUATOR -> Known.UPDATE_EVALUATOR
                DELETE_EVALUATOR -> Known.DELETE_EVALUATOR
                BULK_DELETE_EVALUATORS -> Known.BULK_DELETE_EVALUATORS
                TEST_EVALUATOR -> Known.TEST_EVALUATOR
                UPSERT_FEATURE_DEFAULT_MODEL -> Known.UPSERT_FEATURE_DEFAULT_MODEL
                DELETE_FEATURE_DEFAULT_MODEL -> Known.DELETE_FEATURE_DEFAULT_MODEL
                UPSERT_FEATURE_DISABLED_MODEL -> Known.UPSERT_FEATURE_DISABLED_MODEL
                DELETE_FEATURE_DISABLED_MODEL -> Known.DELETE_FEATURE_DISABLED_MODEL
                CREATE_FLEET_WEBHOOK -> Known.CREATE_FLEET_WEBHOOK
                UPDATE_FLEET_WEBHOOK -> Known.UPDATE_FLEET_WEBHOOK
                DELETE_FLEET_WEBHOOK -> Known.DELETE_FLEET_WEBHOOK
                TEST_FLEET_WEBHOOK -> Known.TEST_FLEET_WEBHOOK
                CREATE_WEBHOOK_DESTINATION -> Known.CREATE_WEBHOOK_DESTINATION
                UPDATE_WEBHOOK_DESTINATION -> Known.UPDATE_WEBHOOK_DESTINATION
                DELETE_WEBHOOK_DESTINATION -> Known.DELETE_WEBHOOK_DESTINATION
                TEST_WEBHOOK_DESTINATION -> Known.TEST_WEBHOOK_DESTINATION
                CREATE_COMMIT -> Known.CREATE_COMMIT
                CREATE_HUB_ENVIRONMENT -> Known.CREATE_HUB_ENVIRONMENT
                UPDATE_HUB_ENVIRONMENT -> Known.UPDATE_HUB_ENVIRONMENT
                DELETE_HUB_ENVIRONMENT -> Known.DELETE_HUB_ENVIRONMENT
                CREATE_DIRECTORY_COMMIT -> Known.CREATE_DIRECTORY_COMMIT
                DELETE_DIRECTORY -> Known.DELETE_DIRECTORY
                CREATE_GATEWAY_POLICY -> Known.CREATE_GATEWAY_POLICY
                UPDATE_GATEWAY_POLICY -> Known.UPDATE_GATEWAY_POLICY
                DELETE_GATEWAY_POLICY -> Known.DELETE_GATEWAY_POLICY
                CONNECT_GATEWAY_VENDOR_ADMIN_KEY -> Known.CONNECT_GATEWAY_VENDOR_ADMIN_KEY
                DISCONNECT_GATEWAY_VENDOR_ADMIN_KEY -> Known.DISCONNECT_GATEWAY_VENDOR_ADMIN_KEY
                INVOKE_GATEWAY -> Known.INVOKE_GATEWAY
                PURCHASE_PREPAID_GATEWAY_PROVIDER_CREDITS ->
                    Known.PURCHASE_PREPAID_GATEWAY_PROVIDER_CREDITS
                CREATE_SANDBOX_PROXY_PROFILE -> Known.CREATE_SANDBOX_PROXY_PROFILE
                UPDATE_SANDBOX_PROXY_PROFILE -> Known.UPDATE_SANDBOX_PROXY_PROFILE
                DELETE_SANDBOX_PROXY_PROFILE -> Known.DELETE_SANDBOX_PROXY_PROFILE
                CREATE_SANDBOX_POLICY -> Known.CREATE_SANDBOX_POLICY
                UPDATE_SANDBOX_POLICY -> Known.UPDATE_SANDBOX_POLICY
                DELETE_SANDBOX_POLICY -> Known.DELETE_SANDBOX_POLICY
                CREATE_COMPUTER_ENVIRONMENT -> Known.CREATE_COMPUTER_ENVIRONMENT
                UPDATE_COMPUTER_ENVIRONMENT -> Known.UPDATE_COMPUTER_ENVIRONMENT
                ARCHIVE_COMPUTER_ENVIRONMENT -> Known.ARCHIVE_COMPUTER_ENVIRONMENT
                UPDATE_FLEET_FEEDBACK -> Known.UPDATE_FLEET_FEEDBACK
                DELETE_FLEET_FEEDBACK -> Known.DELETE_FLEET_FEEDBACK
                TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION -> Known.TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION
                LIST_SANDBOX_CLAIMS -> Known.LIST_SANDBOX_CLAIMS
                GET_SANDBOX_CLAIM -> Known.GET_SANDBOX_CLAIM
                GET_SANDBOX_CLAIM_STATUS -> Known.GET_SANDBOX_CLAIM_STATUS
                CREATE_SANDBOX_CLAIM -> Known.CREATE_SANDBOX_CLAIM
                UPDATE_SANDBOX_CLAIM -> Known.UPDATE_SANDBOX_CLAIM
                DELETE_SANDBOX_CLAIM -> Known.DELETE_SANDBOX_CLAIM
                BATCH_DELETE_SANDBOX_CLAIMS -> Known.BATCH_DELETE_SANDBOX_CLAIMS
                START_SANDBOX_CLAIM -> Known.START_SANDBOX_CLAIM
                STOP_SANDBOX_CLAIM -> Known.STOP_SANDBOX_CLAIM
                GENERATE_SANDBOX_SERVICE_URL -> Known.GENERATE_SANDBOX_SERVICE_URL
                GENERATE_SANDBOX_DOWNLOAD_URL -> Known.GENERATE_SANDBOX_DOWNLOAD_URL
                CAPTURE_SANDBOX_SNAPSHOT -> Known.CAPTURE_SANDBOX_SNAPSHOT
                LIST_SANDBOX_SNAPSHOTS -> Known.LIST_SANDBOX_SNAPSHOTS
                GET_SANDBOX_SNAPSHOT -> Known.GET_SANDBOX_SNAPSHOT
                CREATE_SANDBOX_SNAPSHOT -> Known.CREATE_SANDBOX_SNAPSHOT
                TAG_SANDBOX_SNAPSHOT -> Known.TAG_SANDBOX_SNAPSHOT
                DELETE_SANDBOX_SNAPSHOT -> Known.DELETE_SANDBOX_SNAPSHOT
                LIST_SANDBOX_VOLUMES -> Known.LIST_SANDBOX_VOLUMES
                GET_SANDBOX_VOLUME -> Known.GET_SANDBOX_VOLUME
                CREATE_SANDBOX_VOLUME -> Known.CREATE_SANDBOX_VOLUME
                CLONE_SANDBOX_VOLUME -> Known.CLONE_SANDBOX_VOLUME
                UPDATE_SANDBOX_VOLUME -> Known.UPDATE_SANDBOX_VOLUME
                DELETE_SANDBOX_VOLUME -> Known.DELETE_SANDBOX_VOLUME
                LIST_SANDBOX_REGISTRIES -> Known.LIST_SANDBOX_REGISTRIES
                GET_SANDBOX_REGISTRY -> Known.GET_SANDBOX_REGISTRY
                CREATE_SANDBOX_REGISTRY -> Known.CREATE_SANDBOX_REGISTRY
                UPDATE_SANDBOX_REGISTRY -> Known.UPDATE_SANDBOX_REGISTRY
                DELETE_SANDBOX_REGISTRY -> Known.DELETE_SANDBOX_REGISTRY
                LIST_SANDBOX_FUNCTIONS -> Known.LIST_SANDBOX_FUNCTIONS
                GET_SANDBOX_FUNCTION -> Known.GET_SANDBOX_FUNCTION
                CREATE_SANDBOX_FUNCTION -> Known.CREATE_SANDBOX_FUNCTION
                UPDATE_SANDBOX_FUNCTION -> Known.UPDATE_SANDBOX_FUNCTION
                DEPLOY_SANDBOX_FUNCTION -> Known.DEPLOY_SANDBOX_FUNCTION
                DELETE_SANDBOX_FUNCTION -> Known.DELETE_SANDBOX_FUNCTION
                GENERATE_SANDBOX_FUNCTION_TOKEN -> Known.GENERATE_SANDBOX_FUNCTION_TOKEN
                GET_SANDBOX_FUNCTION_LOGS -> Known.GET_SANDBOX_FUNCTION_LOGS
                ACTIVATE_SANDBOX_CLUSTER -> Known.ACTIVATE_SANDBOX_CLUSTER
                CORDON_SANDBOX_CLUSTER -> Known.CORDON_SANDBOX_CLUSTER
                RETIRE_SANDBOX_CLUSTER -> Known.RETIRE_SANDBOX_CLUSTER
                UPDATE_SANDBOX_CLUSTER_VOLUME_UUID -> Known.UPDATE_SANDBOX_CLUSTER_VOLUME_UUID
                UPDATE_SANDBOX_RECREATE_REFUSAL -> Known.UPDATE_SANDBOX_RECREATE_REFUSAL
                MAP_SANDBOX_WORKSPACE_CLUSTER -> Known.MAP_SANDBOX_WORKSPACE_CLUSTER
                UNMAP_SANDBOX_WORKSPACE_CLUSTER -> Known.UNMAP_SANDBOX_WORKSPACE_CLUSTER
                REGISTER_SANDBOX_CLUSTER -> Known.REGISTER_SANDBOX_CLUSTER
                ROTATE_SANDBOX_CLUSTER_SECRET -> Known.ROTATE_SANDBOX_CLUSTER_SECRET
                FINISH_SANDBOX_CLUSTER_ROTATION -> Known.FINISH_SANDBOX_CLUSTER_ROTATION
                SET_SANDBOX_CLUSTER_DEFAULT -> Known.SET_SANDBOX_CLUSTER_DEFAULT
                FORGET_SANDBOX_CLUSTER -> Known.FORGET_SANDBOX_CLUSTER
                CREATE_DATA_PLANE -> Known.CREATE_DATA_PLANE
                DELETE_DATA_PLANE -> Known.DELETE_DATA_PLANE
                UPDATE_DATA_PLANE -> Known.UPDATE_DATA_PLANE
                CREATE_ANNOTATION_QUEUE -> Known.CREATE_ANNOTATION_QUEUE
                POPULATE_ANNOTATION_QUEUE -> Known.POPULATE_ANNOTATION_QUEUE
                DELETE_ANNOTATION_QUEUE -> Known.DELETE_ANNOTATION_QUEUE
                DELETE_ANNOTATION_QUEUES -> Known.DELETE_ANNOTATION_QUEUES
                UPDATE_ANNOTATION_QUEUE -> Known.UPDATE_ANNOTATION_QUEUE
                ADD_RUNS_TO_ANNOTATION_QUEUE -> Known.ADD_RUNS_TO_ANNOTATION_QUEUE
                EXPORT_ANNOTATION_QUEUE -> Known.EXPORT_ANNOTATION_QUEUE
                UPDATE_ANNOTATION_QUEUE_RUN -> Known.UPDATE_ANNOTATION_QUEUE_RUN
                DELETE_ANNOTATION_QUEUE_RUN -> Known.DELETE_ANNOTATION_QUEUE_RUN
                DELETE_ANNOTATION_QUEUE_RUNS -> Known.DELETE_ANNOTATION_QUEUE_RUNS
                CREATE_ANNOTATION_QUEUE_RUN_STATUS -> Known.CREATE_ANNOTATION_QUEUE_RUN_STATUS
                CREATE_ANNOTATION_QUEUE_ITEM_STATUS -> Known.CREATE_ANNOTATION_QUEUE_ITEM_STATUS
                LOGIN -> Known.LOGIN
                SEND_SSO_EMAIL_CONFIRMATION -> Known.SEND_SSO_EMAIL_CONFIRMATION
                CONFIRM_SSO_USER_EMAIL -> Known.CONFIRM_SSO_USER_EMAIL
                PROVISION_SSO_USER -> Known.PROVISION_SSO_USER
                EXECUTE_CUSTOM_CODE -> Known.EXECUTE_CUSTOM_CODE
                GENERATE_DATASET -> Known.GENERATE_DATASET
                EVALUATE_EXPERIMENT -> Known.EVALUATE_EXPERIMENT
                CREATE_FEEDBACK -> Known.CREATE_FEEDBACK
                CREATE_FEEDBACK_FORMULA -> Known.CREATE_FEEDBACK_FORMULA
                UPDATE_FEEDBACK_FORMULA -> Known.UPDATE_FEEDBACK_FORMULA
                DELETE_FEEDBACK_FORMULA -> Known.DELETE_FEEDBACK_FORMULA
                CREATE_FEEDBACK_CONFIG -> Known.CREATE_FEEDBACK_CONFIG
                UPDATE_FEEDBACK_CONFIG -> Known.UPDATE_FEEDBACK_CONFIG
                DELETE_FEEDBACK_CONFIG -> Known.DELETE_FEEDBACK_CONFIG
                INVALIDATE_MCP_TOOLS_CACHE -> Known.INVALIDATE_MCP_TOOLS_CACHE
                MCP_PROXY -> Known.MCP_PROXY
                CREATE_ONBOARDING_STATE -> Known.CREATE_ONBOARDING_STATE
                UPDATE_ONBOARDING_STATE -> Known.UPDATE_ONBOARDING_STATE
                CREATE_ORGANIZATION -> Known.CREATE_ORGANIZATION
                DELETE_ORGANIZATION -> Known.DELETE_ORGANIZATION
                DELETE_PENDING_ORGANIZATION_INVITE -> Known.DELETE_PENDING_ORGANIZATION_INVITE
                CLAIM_PENDING_ORGANIZATION_INVITE -> Known.CLAIM_PENDING_ORGANIZATION_INVITE
                CREATE_PLAYGROUND_SETTINGS -> Known.CREATE_PLAYGROUND_SETTINGS
                UPDATE_PLAYGROUND_SETTINGS -> Known.UPDATE_PLAYGROUND_SETTINGS
                DELETE_PLAYGROUND_SETTINGS -> Known.DELETE_PLAYGROUND_SETTINGS
                CREATE_SERVICE_ACCOUNT -> Known.CREATE_SERVICE_ACCOUNT
                UPDATE_SERVICE_ACCOUNT -> Known.UPDATE_SERVICE_ACCOUNT
                DELETE_SERVICE_ACCOUNT -> Known.DELETE_SERVICE_ACCOUNT
                CREATE_TENANT -> Known.CREATE_TENANT
                CREATE_FILTER_VIEW -> Known.CREATE_FILTER_VIEW
                UPDATE_FILTER_VIEW -> Known.UPDATE_FILTER_VIEW
                RENAME_FILTER_VIEW -> Known.RENAME_FILTER_VIEW
                DELETE_FILTER_VIEW -> Known.DELETE_FILTER_VIEW
                CREATE_REDACTION_RULE -> Known.CREATE_REDACTION_RULE
                UPDATE_REDACTION_RULE -> Known.UPDATE_REDACTION_RULE
                DELETE_REDACTION_RULE -> Known.DELETE_REDACTION_RULE
                UPDATE_REDACTION_SETTINGS -> Known.UPDATE_REDACTION_SETTINGS
                CREATE_INSIGHTS_JOB -> Known.CREATE_INSIGHTS_JOB
                CREATE_INSIGHTS_JOB_CONFIG -> Known.CREATE_INSIGHTS_JOB_CONFIG
                UPDATE_INSIGHTS_JOB_CONFIG -> Known.UPDATE_INSIGHTS_JOB_CONFIG
                DELETE_INSIGHTS_JOB_CONFIG -> Known.DELETE_INSIGHTS_JOB_CONFIG
                UPDATE_INSIGHTS_JOB -> Known.UPDATE_INSIGHTS_JOB
                DELETE_INSIGHTS_JOB -> Known.DELETE_INSIGHTS_JOB
                READ_CHARTS -> Known.READ_CHARTS
                READ_CHART_PREVIEW -> Known.READ_CHART_PREVIEW
                READ_CHART -> Known.READ_CHART
                READ_CHART_SECTION -> Known.READ_CHART_SECTION
                VALIDATE_EXAMPLE -> Known.VALIDATE_EXAMPLE
                VALIDATE_EXAMPLES -> Known.VALIDATE_EXAMPLES
                READ_SHARED_DELTA -> Known.READ_SHARED_DELTA
                READ_SHARED_DELTA_STREAM -> Known.READ_SHARED_DELTA_STREAM
                GENERATE_SHARED_DATASET_QUERY -> Known.GENERATE_SHARED_DATASET_QUERY
                GENERATE_RUNS_QUERY -> Known.GENERATE_RUNS_QUERY
                READ_TRACING_DASHBOARD -> Known.READ_TRACING_DASHBOARD
                GENERATE_INSIGHTS_JOB_CONFIG -> Known.GENERATE_INSIGHTS_JOB_CONFIG
                READ_DATASET_DELTA -> Known.READ_DATASET_DELTA
                DELETE_PENDING_WORKSPACE_INVITE -> Known.DELETE_PENDING_WORKSPACE_INVITE
                CLAIM_PENDING_WORKSPACE_INVITE -> Known.CLAIM_PENDING_WORKSPACE_INVITE
                LIST_ANNOTATION_QUEUES -> Known.LIST_ANNOTATION_QUEUES
                GET_ANNOTATION_QUEUE -> Known.GET_ANNOTATION_QUEUE
                GET_ANNOTATION_QUEUE_RUNS -> Known.GET_ANNOTATION_QUEUE_RUNS
                GET_ANNOTATION_QUEUE_RUN -> Known.GET_ANNOTATION_QUEUE_RUN
                GET_ANNOTATION_QUEUES_FOR_RUN -> Known.GET_ANNOTATION_QUEUES_FOR_RUN
                GET_ANNOTATION_QUEUE_SIZE -> Known.GET_ANNOTATION_QUEUE_SIZE
                GET_ANNOTATION_QUEUE_ARCHIVED_SIZE -> Known.GET_ANNOTATION_QUEUE_ARCHIVED_SIZE
                GET_ANNOTATION_QUEUE_TOTAL_SIZE -> Known.GET_ANNOTATION_QUEUE_TOTAL_SIZE
                RESOLVE_ANNOTATION_QUEUE_RUN -> Known.RESOLVE_ANNOTATION_QUEUE_RUN
                GET_AUDIT_LOGS -> Known.GET_AUDIT_LOGS
                GET_SSO_SETTINGS -> Known.GET_SSO_SETTINGS
                LIST_BULK_EXPORTS -> Known.LIST_BULK_EXPORTS
                LIST_BULK_EXPORT_DESTINATIONS -> Known.LIST_BULK_EXPORT_DESTINATIONS
                GET_BULK_EXPORT -> Known.GET_BULK_EXPORT
                GET_BULK_EXPORT_RUNS -> Known.GET_BULK_EXPORT_RUNS
                GET_BULK_EXPORT_RUN -> Known.GET_BULK_EXPORT_RUN
                GET_BULK_EXPORT_RUNS_FILTERED -> Known.GET_BULK_EXPORT_RUNS_FILTERED
                LIST_CHART_SECTIONS -> Known.LIST_CHART_SECTIONS
                GET_DATASET_VERSIONS -> Known.GET_DATASET_VERSIONS
                DIFF_DATASET_VERSIONS -> Known.DIFF_DATASET_VERSIONS
                GET_DATASET_VERSION -> Known.GET_DATASET_VERSION
                READ_DATASET_SHARE_STATE -> Known.READ_DATASET_SHARE_STATE
                COUNT_EXAMPLES -> Known.COUNT_EXAMPLES
                LIST_FEEDBACK_FORMULAS -> Known.LIST_FEEDBACK_FORMULAS
                GET_FEEDBACK_FORMULA -> Known.GET_FEEDBACK_FORMULA
                LIST_FEEDBACK_CONFIGS -> Known.LIST_FEEDBACK_CONFIGS
                GET_MCP_TOOLS -> Known.GET_MCP_TOOLS
                MCP_PROXY_GET -> Known.MCP_PROXY_GET
                GET_ONBOARDING_STATE -> Known.GET_ONBOARDING_STATE
                READ_MODEL_PRICE_MAP -> Known.READ_MODEL_PRICE_MAP
                LIST_ORGANIZATIONS -> Known.LIST_ORGANIZATIONS
                GET_ORGANIZATION_INFO -> Known.GET_ORGANIZATION_INFO
                GET_ORGANIZATION_BILLING_INFO -> Known.GET_ORGANIZATION_BILLING_INFO
                GET_ORG_DASHBOARD -> Known.GET_ORG_DASHBOARD
                GET_COMPANY_INFO -> Known.GET_COMPANY_INFO
                LIST_ORGANIZATION_ROLES -> Known.LIST_ORGANIZATION_ROLES
                LIST_PERMISSIONS -> Known.LIST_PERMISSIONS
                LIST_PENDING_ORGANIZATION_INVITES -> Known.LIST_PENDING_ORGANIZATION_INVITES
                LIST_ORG_MEMBERS -> Known.LIST_ORG_MEMBERS
                GET_ORG_USAGE -> Known.GET_ORG_USAGE
                GET_GRANULAR_USAGE_TRACES -> Known.GET_GRANULAR_USAGE_TRACES
                EXPORT_GRANULAR_USAGE_TRACES_CSV -> Known.EXPORT_GRANULAR_USAGE_TRACES_CSV
                GET_GRANULAR_USAGE_DEPLOYMENTS -> Known.GET_GRANULAR_USAGE_DEPLOYMENTS
                EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV -> Known.EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV
                EXPORT_USAGE_BACKFILL_CSV -> Known.EXPORT_USAGE_BACKFILL_CSV
                GET_LOGIN_METHODS -> Known.GET_LOGIN_METHODS
                GET_SSO_SETTINGS_CURRENT -> Known.GET_SSO_SETTINGS_CURRENT
                LIST_ORG_SERVICE_KEYS -> Known.LIST_ORG_SERVICE_KEYS
                LIST_ORG_PERSONAL_ACCESS_TOKENS -> Known.LIST_ORG_PERSONAL_ACCESS_TOKENS
                LIST_ALL_ORG_PERSONAL_ACCESS_TOKENS -> Known.LIST_ALL_ORG_PERSONAL_ACCESS_TOKENS
                LIST_SERVICE_ACCOUNTS -> Known.LIST_SERVICE_ACCOUNTS
                GET_SERVICE_ACCOUNT -> Known.GET_SERVICE_ACCOUNT
                LIST_FILTER_VIEWS -> Known.LIST_FILTER_VIEWS
                GET_FILTER_VIEW -> Known.GET_FILTER_VIEW
                LIST_INSIGHTS_JOBS -> Known.LIST_INSIGHTS_JOBS
                LIST_INSIGHTS_JOB_CONFIGS -> Known.LIST_INSIGHTS_JOB_CONFIGS
                GET_INSIGHTS_JOB -> Known.GET_INSIGHTS_JOB
                GET_INSIGHTS_JOB_RUNS -> Known.GET_INSIGHTS_JOB_RUNS
                GET_RUN_CLUSTER -> Known.GET_RUN_CLUSTER
                GET_USAGE_LIMITS -> Known.GET_USAGE_LIMITS
                GET_ORG_USAGE_LIMITS -> Known.GET_ORG_USAGE_LIMITS
                LIST_WORKSPACES -> Known.LIST_WORKSPACES
                LIST_PENDING_WORKSPACE_INVITES -> Known.LIST_PENDING_WORKSPACE_INVITES
                GET_WORKSPACE_STATS -> Known.GET_WORKSPACE_STATS
                LIST_WORKSPACE_MEMBERS -> Known.LIST_WORKSPACE_MEMBERS
                GET_SHARED_TOKENS -> Known.GET_SHARED_TOKENS
                GET_WORKSPACE_USAGE_LIMITS_INFO -> Known.GET_WORKSPACE_USAGE_LIMITS_INFO
                LIST_TAG_KEYS -> Known.LIST_TAG_KEYS
                GET_TAG_KEY -> Known.GET_TAG_KEY
                LIST_TAG_VALUES -> Known.LIST_TAG_VALUES
                GET_TAG_VALUE -> Known.GET_TAG_VALUE
                LIST_TAGS -> Known.LIST_TAGS
                LIST_TAGS_FOR_RESOURCE -> Known.LIST_TAGS_FOR_RESOURCE
                LIST_TAGGINGS -> Known.LIST_TAGGINGS
                GET_SHARED_EXAMPLES_COUNT -> Known.GET_SHARED_EXAMPLES_COUNT
                LIST_DATASETS -> Known.LIST_DATASETS
                LIST_DATASET_VERSIONS -> Known.LIST_DATASET_VERSIONS
                LIST_EXAMPLES -> Known.LIST_EXAMPLES
                GET_EXAMPLE -> Known.GET_EXAMPLE
                GET_EXPERIMENT_VIEW_OVERRIDES -> Known.GET_EXPERIMENT_VIEW_OVERRIDES
                GET_EXPERIMENT_VIEW_OVERRIDE -> Known.GET_EXPERIMENT_VIEW_OVERRIDE
                GET_DATASET_COMPARISON_VIEW -> Known.GET_DATASET_COMPARISON_VIEW
                STREAM_DATASET_COMPARISON_VIEW -> Known.STREAM_DATASET_COMPARISON_VIEW
                STREAM_FEEDBACK_DELTA -> Known.STREAM_FEEDBACK_DELTA
                READ_COMPARATIVE_EXPERIMENTS -> Known.READ_COMPARATIVE_EXPERIMENTS
                STREAM_GROUPED_EXPERIMENTS -> Known.STREAM_GROUPED_EXPERIMENTS
                READ_TRACER_SESSION -> Known.READ_TRACER_SESSION
                GET_RUN_URL -> Known.GET_RUN_URL
                QUERY_RUN -> Known.QUERY_RUN
                QUERY_RUNS -> Known.QUERY_RUNS
                BATCH_QUERY_RUNS -> Known.BATCH_QUERY_RUNS
                QUERY_TRACE -> Known.QUERY_TRACE
                QUERY_TRACES -> Known.QUERY_TRACES
                QUERY_TRACE_MESSAGES -> Known.QUERY_TRACE_MESSAGES
                BATCH_QUERY_TRACE_MESSAGES -> Known.BATCH_QUERY_TRACE_MESSAGES
                QUERY_THREAD_MESSAGES -> Known.QUERY_THREAD_MESSAGES
                QUERY_SINGLE_THREAD_STATS -> Known.QUERY_SINGLE_THREAD_STATS
                QUERY_THREAD_STATS -> Known.QUERY_THREAD_STATS
                QUERY_THREAD_TRACES -> Known.QUERY_THREAD_TRACES
                QUERY_THREADS -> Known.QUERY_THREADS
                LIST_GITHUB_THREAD_OUTCOMES -> Known.LIST_GITHUB_THREAD_OUTCOMES
                QUERY_GITHUB_THREAD_OUTCOMES -> Known.QUERY_GITHUB_THREAD_OUTCOMES
                LIST_PAIRWISE_QUEUES -> Known.LIST_PAIRWISE_QUEUES
                GET_PAIRWISE_QUEUE -> Known.GET_PAIRWISE_QUEUE
                LIST_PAIRWISE_ENTRIES -> Known.LIST_PAIRWISE_ENTRIES
                READ_RUN -> Known.READ_RUN
                READ_RUNS -> Known.READ_RUNS
                READ_EXAMPLE -> Known.READ_EXAMPLE
                READ_EXAMPLES -> Known.READ_EXAMPLES
                READ_FEEDBACK -> Known.READ_FEEDBACK
                READ_FEEDBACKS -> Known.READ_FEEDBACKS
                CREATE_LICENSE_SHARE_LINK -> Known.CREATE_LICENSE_SHARE_LINK
                CREATE_PROVISIONED_SAAS_ORG -> Known.CREATE_PROVISIONED_SAAS_ORG
                MINT_SELF_HOSTED_LICENSE -> Known.MINT_SELF_HOSTED_LICENSE
                INVITE_PROVISIONED_ORG_MEMBER -> Known.INVITE_PROVISIONED_ORG_MEMBER
                CREATE_SELF_HOSTED_CUSTOMER -> Known.CREATE_SELF_HOSTED_CUSTOMER
                UPDATE_SELF_HOSTED_CUSTOMER -> Known.UPDATE_SELF_HOSTED_CUSTOMER
                UPDATE_SELF_HOSTED_LICENSE -> Known.UPDATE_SELF_HOSTED_LICENSE
                GET_SELF_HOSTED_CUSTOMER -> Known.GET_SELF_HOSTED_CUSTOMER
                GET_PROVISIONED_SAAS_ORG -> Known.GET_PROVISIONED_SAAS_ORG
                UPDATE_PROVISIONED_SAAS_ORG -> Known.UPDATE_PROVISIONED_SAAS_ORG
                GET_ENTITLEMENTS -> Known.GET_ENTITLEMENTS
                UPDATE_ENTITLEMENTS -> Known.UPDATE_ENTITLEMENTS
                DELETE_ENTITLEMENTS -> Known.DELETE_ENTITLEMENTS
                CREATE_OAUTH_CLIENT -> Known.CREATE_OAUTH_CLIENT
                UPDATE_OAUTH_CLIENT -> Known.UPDATE_OAUTH_CLIENT
                DELETE_OAUTH_CLIENT -> Known.DELETE_OAUTH_CLIENT
                ROTATE_OAUTH_CLIENT_SECRET -> Known.ROTATE_OAUTH_CLIENT_SECRET
                REVOKE_OAUTH_GRANT -> Known.REVOKE_OAUTH_GRANT
                CREATE_CUSTOM_APP -> Known.CREATE_CUSTOM_APP
                LIST_CUSTOM_APPS -> Known.LIST_CUSTOM_APPS
                UPDATE_CUSTOM_APP -> Known.UPDATE_CUSTOM_APP
                DELETE_CUSTOM_APP -> Known.DELETE_CUSTOM_APP
                BULK_DELETE_CUSTOM_APPS -> Known.BULK_DELETE_CUSTOM_APPS
                UPDATE_CUSTOM_APP_SHARE -> Known.UPDATE_CUSTOM_APP_SHARE
                UPDATE_CUSTOM_APP_CLAIM -> Known.UPDATE_CUSTOM_APP_CLAIM
                DOWNLOAD_CUSTOM_APP_SOURCE -> Known.DOWNLOAD_CUSTOM_APP_SOURCE
                CREATE_CUSTOM_APP_EDITING_CREDENTIAL -> Known.CREATE_CUSTOM_APP_EDITING_CREDENTIAL
                CREATE_CUSTOM_APP_EDITING_SANDBOX -> Known.CREATE_CUSTOM_APP_EDITING_SANDBOX
                DELETE_CUSTOM_APP_EDITING_SANDBOX -> Known.DELETE_CUSTOM_APP_EDITING_SANDBOX
                CREATE_TASKSET -> Known.CREATE_TASKSET
                UPDATE_TASKSET -> Known.UPDATE_TASKSET
                DELETE_TASKSET -> Known.DELETE_TASKSET
                CREATE_TASKSET_VERSION -> Known.CREATE_TASKSET_VERSION
                DOWNLOAD_TASKSET_BUNDLE -> Known.DOWNLOAD_TASKSET_BUNDLE
                CREATE_TASKSET_TASK -> Known.CREATE_TASKSET_TASK
                CREATE_TASKSET_TASK_VERSION -> Known.CREATE_TASKSET_TASK_VERSION
                DELETE_TASKSET_TASK -> Known.DELETE_TASKSET_TASK
                GET_TASKSET_TASK_FILE_CONTENT -> Known.GET_TASKSET_TASK_FILE_CONTENT
                CREATE_TASKSET_WORLD -> Known.CREATE_TASKSET_WORLD
                CREATE_TASKSET_WORLD_VERSION -> Known.CREATE_TASKSET_WORLD_VERSION
                GET_TASKSET_WORLD_FILE_CONTENT -> Known.GET_TASKSET_WORLD_FILE_CONTENT
                CREATE_TASKSET_RUN -> Known.CREATE_TASKSET_RUN
                CANCEL_TASKSET_RUN -> Known.CANCEL_TASKSET_RUN
                UPLOAD_TASKSET_RUN_ARTIFACTS -> Known.UPLOAD_TASKSET_RUN_ARTIFACTS
                DOWNLOAD_TASKSET_RUN_ARTIFACTS -> Known.DOWNLOAD_TASKSET_RUN_ARTIFACTS
                CREATE_TASKSET_BUILD_REPLY -> Known.CREATE_TASKSET_BUILD_REPLY
                CANCEL_TASKSET_BUILD -> Known.CANCEL_TASKSET_BUILD
                RESOLVE_TASKSET_BUILD_FLAG -> Known.RESOLVE_TASKSET_BUILD_FLAG
                RESOLVE_TASKSET_BUILD_BLOCKER -> Known.RESOLVE_TASKSET_BUILD_BLOCKER
                CREATE_SIMULATION -> Known.CREATE_SIMULATION
                UPDATE_SIMULATION -> Known.UPDATE_SIMULATION
                DELETE_SIMULATION -> Known.DELETE_SIMULATION
                GET_SIMULATION_FILE_CONTENT -> Known.GET_SIMULATION_FILE_CONTENT
                DOWNLOAD_SIMULATION_BUNDLE -> Known.DOWNLOAD_SIMULATION_BUNDLE
                UPLOAD_SIMULATION_WORLD -> Known.UPLOAD_SIMULATION_WORLD
                UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH -> Known.UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH
                UPLOAD_SIMULATION_TASK -> Known.UPLOAD_SIMULATION_TASK
                DELETE_SIMULATION_TASK -> Known.DELETE_SIMULATION_TASK
                CREATE_SIMULATION_VERSION -> Known.CREATE_SIMULATION_VERSION
                CREATE_SIMULATION_BUILD_REPLY -> Known.CREATE_SIMULATION_BUILD_REPLY
                CANCEL_SIMULATION_BUILD -> Known.CANCEL_SIMULATION_BUILD
                RESUME_SIMULATION_BUILD -> Known.RESUME_SIMULATION_BUILD
                PUBLISH_SIMULATION_VERSION -> Known.PUBLISH_SIMULATION_VERSION
                CREATE_SIMULATION_RUN -> Known.CREATE_SIMULATION_RUN
                UPLOAD_SIMULATION_RUN_WORLD -> Known.UPLOAD_SIMULATION_RUN_WORLD
                UPLOAD_SIMULATION_RUN_AGENT_SERVICE_GRAPH ->
                    Known.UPLOAD_SIMULATION_RUN_AGENT_SERVICE_GRAPH
                UPLOAD_SIMULATION_RUN_TASK -> Known.UPLOAD_SIMULATION_RUN_TASK
                DELETE_SIMULATION_RUN_TASK -> Known.DELETE_SIMULATION_RUN_TASK
                START_SIMULATION_RUN -> Known.START_SIMULATION_RUN
                CANCEL_SIMULATION_RUN -> Known.CANCEL_SIMULATION_RUN
                DOWNLOAD_SIMULATION_RUN_BUNDLE -> Known.DOWNLOAD_SIMULATION_RUN_BUNDLE
                UPLOAD_SIMULATION_RUN_ARTIFACTS -> Known.UPLOAD_SIMULATION_RUN_ARTIFACTS
                DOWNLOAD_SIMULATION_RUN_ARTIFACTS -> Known.DOWNLOAD_SIMULATION_RUN_ARTIFACTS
                CREATE_SIMULATION_FLAG_OR_BLOCKER -> Known.CREATE_SIMULATION_FLAG_OR_BLOCKER
                RESOLVE_SIMULATION_FLAG_OR_BLOCKER -> Known.RESOLVE_SIMULATION_FLAG_OR_BLOCKER
                CREATE_RED_TEAM_TARGET -> Known.CREATE_RED_TEAM_TARGET
                CREATE_RED_TEAM_RUN -> Known.CREATE_RED_TEAM_RUN
                CANCEL_RED_TEAM_RUN -> Known.CANCEL_RED_TEAM_RUN
                UPDATE_RED_TEAM_TARGET -> Known.UPDATE_RED_TEAM_TARGET
                UPDATE_RED_TEAM_ISSUE -> Known.UPDATE_RED_TEAM_ISSUE
                TEST_RED_TEAM_CONNECTION -> Known.TEST_RED_TEAM_CONNECTION
                REFRESH_RED_TEAM_DISCOVERY -> Known.REFRESH_RED_TEAM_DISCOVERY
                TEST_OP_GENERIC -> Known.TEST_OP_GENERIC
                else -> throw LangChainInvalidDataException("Unknown Operation: $value")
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
        fun validate(): Operation = apply {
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

            return other is Operation && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AuditLogListParams &&
            endTime == other.endTime &&
            startTime == other.startTime &&
            actorApiKeyIds == other.actorApiKeyIds &&
            actorLsUserIds == other.actorLsUserIds &&
            cursor == other.cursor &&
            limit == other.limit &&
            operations == other.operations &&
            pageSize == other.pageSize &&
            resourceIds == other.resourceIds &&
            workspaceId == other.workspaceId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            endTime,
            startTime,
            actorApiKeyIds,
            actorLsUserIds,
            cursor,
            limit,
            operations,
            pageSize,
            resourceIds,
            workspaceId,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "AuditLogListParams{endTime=$endTime, startTime=$startTime, actorApiKeyIds=$actorApiKeyIds, actorLsUserIds=$actorLsUserIds, cursor=$cursor, limit=$limit, operations=$operations, pageSize=$pageSize, resourceIds=$resourceIds, workspaceId=$workspaceId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
