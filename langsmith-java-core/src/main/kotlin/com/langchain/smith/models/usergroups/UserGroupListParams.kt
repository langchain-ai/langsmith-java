// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups

import com.langchain.smith.core.Params
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Lists the organization's user groups in name order. A page carries next_cursor, which is the
 * value to send back as cursor for the next page, and null once the last page has been read. A
 * cursor this endpoint did not issue, or one issued for different filters, starts again at the
 * first page. Organization scoped user groups are listed when the caller has
 * organization:user-groups:read. Workspace scoped user groups are listed only in workspaces where
 * the caller has workspaces:user-groups:read. With workspace_id, the list has the workspace's own
 * user groups and the organization scoped user groups granted into it, each with role_id and
 * role_name; granted user groups are also listed when the caller has workspaces:user-groups:read in
 * that workspace.
 */
class UserGroupListParams
private constructor(
    private val cursor: String?,
    private val identityId: String?,
    private val pageSize: Long?,
    private val parentUserGroupId: String?,
    private val workspaceId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Where to resume, taken from the previous page */
    fun cursor(): Optional<String> = Optional.ofNullable(cursor)

    /** Only return user groups this organization identity is a direct member of */
    fun identityId(): Optional<String> = Optional.ofNullable(identityId)

    /** User Groups per page */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Only return workspace user groups under this organization-wide user group */
    fun parentUserGroupId(): Optional<String> = Optional.ofNullable(parentUserGroupId)

    /** Only return user groups that belong to or are granted into this workspace */
    fun workspaceId(): Optional<String> = Optional.ofNullable(workspaceId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): UserGroupListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [UserGroupListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UserGroupListParams]. */
    class Builder internal constructor() {

        private var cursor: String? = null
        private var identityId: String? = null
        private var pageSize: Long? = null
        private var parentUserGroupId: String? = null
        private var workspaceId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(userGroupListParams: UserGroupListParams) = apply {
            cursor = userGroupListParams.cursor
            identityId = userGroupListParams.identityId
            pageSize = userGroupListParams.pageSize
            parentUserGroupId = userGroupListParams.parentUserGroupId
            workspaceId = userGroupListParams.workspaceId
            additionalHeaders = userGroupListParams.additionalHeaders.toBuilder()
            additionalQueryParams = userGroupListParams.additionalQueryParams.toBuilder()
        }

        /** Where to resume, taken from the previous page */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /** Alias for calling [Builder.cursor] with `cursor.orElse(null)`. */
        fun cursor(cursor: Optional<String>) = cursor(cursor.getOrNull())

        /** Only return user groups this organization identity is a direct member of */
        fun identityId(identityId: String?) = apply { this.identityId = identityId }

        /** Alias for calling [Builder.identityId] with `identityId.orElse(null)`. */
        fun identityId(identityId: Optional<String>) = identityId(identityId.getOrNull())

        /** User Groups per page */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** Only return workspace user groups under this organization-wide user group */
        fun parentUserGroupId(parentUserGroupId: String?) = apply {
            this.parentUserGroupId = parentUserGroupId
        }

        /** Alias for calling [Builder.parentUserGroupId] with `parentUserGroupId.orElse(null)`. */
        fun parentUserGroupId(parentUserGroupId: Optional<String>) =
            parentUserGroupId(parentUserGroupId.getOrNull())

        /** Only return user groups that belong to or are granted into this workspace */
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
         * Returns an immutable instance of [UserGroupListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): UserGroupListParams =
            UserGroupListParams(
                cursor,
                identityId,
                pageSize,
                parentUserGroupId,
                workspaceId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                cursor?.let { put("cursor", it) }
                identityId?.let { put("identity_id", it) }
                pageSize?.let { put("page_size", it.toString()) }
                parentUserGroupId?.let { put("parent_user_group_id", it) }
                workspaceId?.let { put("workspace_id", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserGroupListParams &&
            cursor == other.cursor &&
            identityId == other.identityId &&
            pageSize == other.pageSize &&
            parentUserGroupId == other.parentUserGroupId &&
            workspaceId == other.workspaceId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            cursor,
            identityId,
            pageSize,
            parentUserGroupId,
            workspaceId,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "UserGroupListParams{cursor=$cursor, identityId=$identityId, pageSize=$pageSize, parentUserGroupId=$parentUserGroupId, workspaceId=$workspaceId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
