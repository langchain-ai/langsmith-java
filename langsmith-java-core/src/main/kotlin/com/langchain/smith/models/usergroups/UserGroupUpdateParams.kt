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
import com.langchain.smith.core.Params
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Renames an organization-wide user group or changes its description or IdP group mapping. Omitted
 * fields are left unchanged, and a null description or idp_group_name clears it. idp_sync_enabled
 * needs an IdP group. A workspace scoped user group returns 400: its workspace grant creates and
 * deletes it. Needs organization:user-groups:manage.
 */
class UserGroupUpdateParams
private constructor(
    private val userGroupId: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun userGroupId(): Optional<String> = Optional.ofNullable(userGroupId)

    /**
     * Description is cleared by null.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * IdpGroupName is cleared by null. Workspace scoped user groups cannot have one.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun idpGroupName(): Optional<String> = body.idpGroupName()

    /**
     * IdpSyncEnabled can be true only while the user group has an IdpGroupName.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun idpSyncEnabled(): Optional<Boolean> = body.idpSyncEnabled()

    /**
     * Name is the new name. It must be unique among the organization's organization-wide user
     * groups.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [idpGroupName].
     *
     * Unlike [idpGroupName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _idpGroupName(): JsonField<String> = body._idpGroupName()

    /**
     * Returns the raw JSON value of [idpSyncEnabled].
     *
     * Unlike [idpSyncEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _idpSyncEnabled(): JsonField<Boolean> = body._idpSyncEnabled()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): UserGroupUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [UserGroupUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UserGroupUpdateParams]. */
    class Builder internal constructor() {

        private var userGroupId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(userGroupUpdateParams: UserGroupUpdateParams) = apply {
            userGroupId = userGroupUpdateParams.userGroupId
            body = userGroupUpdateParams.body.toBuilder()
            additionalHeaders = userGroupUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = userGroupUpdateParams.additionalQueryParams.toBuilder()
        }

        fun userGroupId(userGroupId: String?) = apply { this.userGroupId = userGroupId }

        /** Alias for calling [Builder.userGroupId] with `userGroupId.orElse(null)`. */
        fun userGroupId(userGroupId: Optional<String>) = userGroupId(userGroupId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [description]
         * - [idpGroupName]
         * - [idpSyncEnabled]
         * - [name]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Description is cleared by null. */
        fun description(description: String?) = apply { body.description(description) }

        /** Alias for calling [Builder.description] with `description.orElse(null)`. */
        fun description(description: Optional<String>) = description(description.getOrNull())

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        /** IdpGroupName is cleared by null. Workspace scoped user groups cannot have one. */
        fun idpGroupName(idpGroupName: String?) = apply { body.idpGroupName(idpGroupName) }

        /** Alias for calling [Builder.idpGroupName] with `idpGroupName.orElse(null)`. */
        fun idpGroupName(idpGroupName: Optional<String>) = idpGroupName(idpGroupName.getOrNull())

        /**
         * Sets [Builder.idpGroupName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.idpGroupName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun idpGroupName(idpGroupName: JsonField<String>) = apply {
            body.idpGroupName(idpGroupName)
        }

        /** IdpSyncEnabled can be true only while the user group has an IdpGroupName. */
        fun idpSyncEnabled(idpSyncEnabled: Boolean) = apply { body.idpSyncEnabled(idpSyncEnabled) }

        /**
         * Sets [Builder.idpSyncEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.idpSyncEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun idpSyncEnabled(idpSyncEnabled: JsonField<Boolean>) = apply {
            body.idpSyncEnabled(idpSyncEnabled)
        }

        /**
         * Name is the new name. It must be unique among the organization's organization-wide user
         * groups.
         */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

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
         * Returns an immutable instance of [UserGroupUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): UserGroupUpdateParams =
            UserGroupUpdateParams(
                userGroupId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> userGroupId ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val description: JsonField<String>,
        private val idpGroupName: JsonField<String>,
        private val idpSyncEnabled: JsonField<Boolean>,
        private val name: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("idp_group_name")
            @ExcludeMissing
            idpGroupName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("idp_sync_enabled")
            @ExcludeMissing
            idpSyncEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        ) : this(description, idpGroupName, idpSyncEnabled, name, mutableMapOf())

        /**
         * Description is cleared by null.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * IdpGroupName is cleared by null. Workspace scoped user groups cannot have one.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun idpGroupName(): Optional<String> = idpGroupName.getOptional("idp_group_name")

        /**
         * IdpSyncEnabled can be true only while the user group has an IdpGroupName.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun idpSyncEnabled(): Optional<Boolean> = idpSyncEnabled.getOptional("idp_sync_enabled")

        /**
         * Name is the new name. It must be unique among the organization's organization-wide user
         * groups.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [idpGroupName].
         *
         * Unlike [idpGroupName], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("idp_group_name")
        @ExcludeMissing
        fun _idpGroupName(): JsonField<String> = idpGroupName

        /**
         * Returns the raw JSON value of [idpSyncEnabled].
         *
         * Unlike [idpSyncEnabled], this method doesn't throw if the JSON field has an unexpected
         * type.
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

            private var description: JsonField<String> = JsonMissing.of()
            private var idpGroupName: JsonField<String> = JsonMissing.of()
            private var idpSyncEnabled: JsonField<Boolean> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                description = body.description
                idpGroupName = body.idpGroupName
                idpSyncEnabled = body.idpSyncEnabled
                name = body.name
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Description is cleared by null. */
            fun description(description: String?) = description(JsonField.ofNullable(description))

            /** Alias for calling [Builder.description] with `description.orElse(null)`. */
            fun description(description: Optional<String>) = description(description.getOrNull())

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /** IdpGroupName is cleared by null. Workspace scoped user groups cannot have one. */
            fun idpGroupName(idpGroupName: String?) =
                idpGroupName(JsonField.ofNullable(idpGroupName))

            /** Alias for calling [Builder.idpGroupName] with `idpGroupName.orElse(null)`. */
            fun idpGroupName(idpGroupName: Optional<String>) =
                idpGroupName(idpGroupName.getOrNull())

            /**
             * Sets [Builder.idpGroupName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.idpGroupName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun idpGroupName(idpGroupName: JsonField<String>) = apply {
                this.idpGroupName = idpGroupName
            }

            /** IdpSyncEnabled can be true only while the user group has an IdpGroupName. */
            fun idpSyncEnabled(idpSyncEnabled: Boolean) =
                idpSyncEnabled(JsonField.of(idpSyncEnabled))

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

            /**
             * Name is the new name. It must be unique among the organization's organization-wide
             * user groups.
             */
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    description,
                    idpGroupName,
                    idpSyncEnabled,
                    name,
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

            description()
            idpGroupName()
            idpSyncEnabled()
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
            (if (description.asKnown().isPresent) 1 else 0) +
                (if (idpGroupName.asKnown().isPresent) 1 else 0) +
                (if (idpSyncEnabled.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                description == other.description &&
                idpGroupName == other.idpGroupName &&
                idpSyncEnabled == other.idpSyncEnabled &&
                name == other.name &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(description, idpGroupName, idpSyncEnabled, name, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{description=$description, idpGroupName=$idpGroupName, idpSyncEnabled=$idpSyncEnabled, name=$name, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserGroupUpdateParams &&
            userGroupId == other.userGroupId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(userGroupId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "UserGroupUpdateParams{userGroupId=$userGroupId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
