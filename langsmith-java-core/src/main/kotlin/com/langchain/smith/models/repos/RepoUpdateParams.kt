// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.repos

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
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Update a repo's description, readme, tags, visibility, archive state or restricted mode.
 *
 * Only the fields sent change; send at least one. Only repos in the current workspace can be
 * updated.
 */
class RepoUpdateParams
private constructor(
    private val owner: String,
    private val repo: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Handle of the workspace that owns the repo, or - for the current workspace. */
    fun owner(): String = owner

    /** Handle of the repo. */
    fun repo(): Optional<String> = Optional.ofNullable(repo)

    /**
     * New description. Omitted fields keep their current value.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * Archive the repo (true) or restore it (false). Archived repos are hidden from lists by
     * default.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isArchived(): Optional<Boolean> = body.isArchived()

    /**
     * Make the repo public or private. Changing it requires the prompts:make-public permission.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isPublic(): Optional<Boolean> = body.isPublic()

    /**
     * New markdown readme.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun readme(): Optional<String> = body.readme()

    /**
     * Turn restricted mode on or off. Turning it on requires the prompts:tag permission; turning it
     * off requires being an owner of the repo.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun restrictedMode(): Optional<Boolean> = body.restrictedMode()

    /**
     * Labels for the repo, replacing the current list.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tags(): Optional<List<String>> = body.tags()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [isArchived].
     *
     * Unlike [isArchived], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isArchived(): JsonField<Boolean> = body._isArchived()

    /**
     * Returns the raw JSON value of [isPublic].
     *
     * Unlike [isPublic], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isPublic(): JsonField<Boolean> = body._isPublic()

    /**
     * Returns the raw JSON value of [readme].
     *
     * Unlike [readme], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _readme(): JsonField<String> = body._readme()

    /**
     * Returns the raw JSON value of [restrictedMode].
     *
     * Unlike [restrictedMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _restrictedMode(): JsonField<Boolean> = body._restrictedMode()

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tags(): JsonField<List<String>> = body._tags()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [RepoUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .owner()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RepoUpdateParams]. */
    class Builder internal constructor() {

        private var owner: String? = null
        private var repo: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(repoUpdateParams: RepoUpdateParams) = apply {
            owner = repoUpdateParams.owner
            repo = repoUpdateParams.repo
            body = repoUpdateParams.body.toBuilder()
            additionalHeaders = repoUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = repoUpdateParams.additionalQueryParams.toBuilder()
        }

        /** Handle of the workspace that owns the repo, or - for the current workspace. */
        fun owner(owner: String) = apply { this.owner = owner }

        /** Handle of the repo. */
        fun repo(repo: String?) = apply { this.repo = repo }

        /** Alias for calling [Builder.repo] with `repo.orElse(null)`. */
        fun repo(repo: Optional<String>) = repo(repo.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [description]
         * - [isArchived]
         * - [isPublic]
         * - [readme]
         * - [restrictedMode]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** New description. Omitted fields keep their current value. */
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

        /**
         * Archive the repo (true) or restore it (false). Archived repos are hidden from lists by
         * default.
         */
        fun isArchived(isArchived: Boolean?) = apply { body.isArchived(isArchived) }

        /**
         * Alias for [Builder.isArchived].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isArchived(isArchived: Boolean) = isArchived(isArchived as Boolean?)

        /** Alias for calling [Builder.isArchived] with `isArchived.orElse(null)`. */
        fun isArchived(isArchived: Optional<Boolean>) = isArchived(isArchived.getOrNull())

        /**
         * Sets [Builder.isArchived] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isArchived] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isArchived(isArchived: JsonField<Boolean>) = apply { body.isArchived(isArchived) }

        /**
         * Make the repo public or private. Changing it requires the prompts:make-public permission.
         */
        fun isPublic(isPublic: Boolean?) = apply { body.isPublic(isPublic) }

        /**
         * Alias for [Builder.isPublic].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun isPublic(isPublic: Boolean) = isPublic(isPublic as Boolean?)

        /** Alias for calling [Builder.isPublic] with `isPublic.orElse(null)`. */
        fun isPublic(isPublic: Optional<Boolean>) = isPublic(isPublic.getOrNull())

        /**
         * Sets [Builder.isPublic] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPublic] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isPublic(isPublic: JsonField<Boolean>) = apply { body.isPublic(isPublic) }

        /** New markdown readme. */
        fun readme(readme: String?) = apply { body.readme(readme) }

        /** Alias for calling [Builder.readme] with `readme.orElse(null)`. */
        fun readme(readme: Optional<String>) = readme(readme.getOrNull())

        /**
         * Sets [Builder.readme] to an arbitrary JSON value.
         *
         * You should usually call [Builder.readme] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun readme(readme: JsonField<String>) = apply { body.readme(readme) }

        /**
         * Turn restricted mode on or off. Turning it on requires the prompts:tag permission;
         * turning it off requires being an owner of the repo.
         */
        fun restrictedMode(restrictedMode: Boolean?) = apply { body.restrictedMode(restrictedMode) }

        /**
         * Alias for [Builder.restrictedMode].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun restrictedMode(restrictedMode: Boolean) = restrictedMode(restrictedMode as Boolean?)

        /** Alias for calling [Builder.restrictedMode] with `restrictedMode.orElse(null)`. */
        fun restrictedMode(restrictedMode: Optional<Boolean>) =
            restrictedMode(restrictedMode.getOrNull())

        /**
         * Sets [Builder.restrictedMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.restrictedMode] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun restrictedMode(restrictedMode: JsonField<Boolean>) = apply {
            body.restrictedMode(restrictedMode)
        }

        /** Labels for the repo, replacing the current list. */
        fun tags(tags: List<String>?) = apply { body.tags(tags) }

        /** Alias for calling [Builder.tags] with `tags.orElse(null)`. */
        fun tags(tags: Optional<List<String>>) = tags(tags.getOrNull())

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tags(tags: JsonField<List<String>>) = apply { body.tags(tags) }

        /**
         * Adds a single [String] to [tags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTag(tag: String) = apply { body.addTag(tag) }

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
         * Returns an immutable instance of [RepoUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .owner()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): RepoUpdateParams =
            RepoUpdateParams(
                checkRequired("owner", owner),
                repo,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> owner
            1 -> repo ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Fields to update a repo */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val description: JsonField<String>,
        private val isArchived: JsonField<Boolean>,
        private val isPublic: JsonField<Boolean>,
        private val readme: JsonField<String>,
        private val restrictedMode: JsonField<Boolean>,
        private val tags: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("is_archived")
            @ExcludeMissing
            isArchived: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("is_public")
            @ExcludeMissing
            isPublic: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("readme") @ExcludeMissing readme: JsonField<String> = JsonMissing.of(),
            @JsonProperty("restricted_mode")
            @ExcludeMissing
            restrictedMode: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("tags") @ExcludeMissing tags: JsonField<List<String>> = JsonMissing.of(),
        ) : this(description, isArchived, isPublic, readme, restrictedMode, tags, mutableMapOf())

        /**
         * New description. Omitted fields keep their current value.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * Archive the repo (true) or restore it (false). Archived repos are hidden from lists by
         * default.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isArchived(): Optional<Boolean> = isArchived.getOptional("is_archived")

        /**
         * Make the repo public or private. Changing it requires the prompts:make-public permission.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isPublic(): Optional<Boolean> = isPublic.getOptional("is_public")

        /**
         * New markdown readme.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun readme(): Optional<String> = readme.getOptional("readme")

        /**
         * Turn restricted mode on or off. Turning it on requires the prompts:tag permission;
         * turning it off requires being an owner of the repo.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun restrictedMode(): Optional<Boolean> = restrictedMode.getOptional("restricted_mode")

        /**
         * Labels for the repo, replacing the current list.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tags(): Optional<List<String>> = tags.getOptional("tags")

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [isArchived].
         *
         * Unlike [isArchived], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_archived")
        @ExcludeMissing
        fun _isArchived(): JsonField<Boolean> = isArchived

        /**
         * Returns the raw JSON value of [isPublic].
         *
         * Unlike [isPublic], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_public") @ExcludeMissing fun _isPublic(): JsonField<Boolean> = isPublic

        /**
         * Returns the raw JSON value of [readme].
         *
         * Unlike [readme], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("readme") @ExcludeMissing fun _readme(): JsonField<String> = readme

        /**
         * Returns the raw JSON value of [restrictedMode].
         *
         * Unlike [restrictedMode], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("restricted_mode")
        @ExcludeMissing
        fun _restrictedMode(): JsonField<Boolean> = restrictedMode

        /**
         * Returns the raw JSON value of [tags].
         *
         * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<List<String>> = tags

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
            private var isArchived: JsonField<Boolean> = JsonMissing.of()
            private var isPublic: JsonField<Boolean> = JsonMissing.of()
            private var readme: JsonField<String> = JsonMissing.of()
            private var restrictedMode: JsonField<Boolean> = JsonMissing.of()
            private var tags: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                description = body.description
                isArchived = body.isArchived
                isPublic = body.isPublic
                readme = body.readme
                restrictedMode = body.restrictedMode
                tags = body.tags.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** New description. Omitted fields keep their current value. */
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

            /**
             * Archive the repo (true) or restore it (false). Archived repos are hidden from lists
             * by default.
             */
            fun isArchived(isArchived: Boolean?) = isArchived(JsonField.ofNullable(isArchived))

            /**
             * Alias for [Builder.isArchived].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun isArchived(isArchived: Boolean) = isArchived(isArchived as Boolean?)

            /** Alias for calling [Builder.isArchived] with `isArchived.orElse(null)`. */
            fun isArchived(isArchived: Optional<Boolean>) = isArchived(isArchived.getOrNull())

            /**
             * Sets [Builder.isArchived] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isArchived] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isArchived(isArchived: JsonField<Boolean>) = apply { this.isArchived = isArchived }

            /**
             * Make the repo public or private. Changing it requires the prompts:make-public
             * permission.
             */
            fun isPublic(isPublic: Boolean?) = isPublic(JsonField.ofNullable(isPublic))

            /**
             * Alias for [Builder.isPublic].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun isPublic(isPublic: Boolean) = isPublic(isPublic as Boolean?)

            /** Alias for calling [Builder.isPublic] with `isPublic.orElse(null)`. */
            fun isPublic(isPublic: Optional<Boolean>) = isPublic(isPublic.getOrNull())

            /**
             * Sets [Builder.isPublic] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isPublic] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isPublic(isPublic: JsonField<Boolean>) = apply { this.isPublic = isPublic }

            /** New markdown readme. */
            fun readme(readme: String?) = readme(JsonField.ofNullable(readme))

            /** Alias for calling [Builder.readme] with `readme.orElse(null)`. */
            fun readme(readme: Optional<String>) = readme(readme.getOrNull())

            /**
             * Sets [Builder.readme] to an arbitrary JSON value.
             *
             * You should usually call [Builder.readme] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun readme(readme: JsonField<String>) = apply { this.readme = readme }

            /**
             * Turn restricted mode on or off. Turning it on requires the prompts:tag permission;
             * turning it off requires being an owner of the repo.
             */
            fun restrictedMode(restrictedMode: Boolean?) =
                restrictedMode(JsonField.ofNullable(restrictedMode))

            /**
             * Alias for [Builder.restrictedMode].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun restrictedMode(restrictedMode: Boolean) = restrictedMode(restrictedMode as Boolean?)

            /** Alias for calling [Builder.restrictedMode] with `restrictedMode.orElse(null)`. */
            fun restrictedMode(restrictedMode: Optional<Boolean>) =
                restrictedMode(restrictedMode.getOrNull())

            /**
             * Sets [Builder.restrictedMode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.restrictedMode] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun restrictedMode(restrictedMode: JsonField<Boolean>) = apply {
                this.restrictedMode = restrictedMode
            }

            /** Labels for the repo, replacing the current list. */
            fun tags(tags: List<String>?) = tags(JsonField.ofNullable(tags))

            /** Alias for calling [Builder.tags] with `tags.orElse(null)`. */
            fun tags(tags: Optional<List<String>>) = tags(tags.getOrNull())

            /**
             * Sets [Builder.tags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tags] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tags(tags: JsonField<List<String>>) = apply {
                this.tags = tags.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [tags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTag(tag: String) = apply {
                tags =
                    (tags ?: JsonField.of(mutableListOf())).also { checkKnown("tags", it).add(tag) }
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    description,
                    isArchived,
                    isPublic,
                    readme,
                    restrictedMode,
                    (tags ?: JsonMissing.of()).map { it.toImmutable() },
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
            isArchived()
            isPublic()
            readme()
            restrictedMode()
            tags()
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
                (if (isArchived.asKnown().isPresent) 1 else 0) +
                (if (isPublic.asKnown().isPresent) 1 else 0) +
                (if (readme.asKnown().isPresent) 1 else 0) +
                (if (restrictedMode.asKnown().isPresent) 1 else 0) +
                (tags.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                description == other.description &&
                isArchived == other.isArchived &&
                isPublic == other.isPublic &&
                readme == other.readme &&
                restrictedMode == other.restrictedMode &&
                tags == other.tags &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                description,
                isArchived,
                isPublic,
                readme,
                restrictedMode,
                tags,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{description=$description, isArchived=$isArchived, isPublic=$isPublic, readme=$readme, restrictedMode=$restrictedMode, tags=$tags, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RepoUpdateParams &&
            owner == other.owner &&
            repo == other.repo &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(owner, repo, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "RepoUpdateParams{owner=$owner, repo=$repo, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
