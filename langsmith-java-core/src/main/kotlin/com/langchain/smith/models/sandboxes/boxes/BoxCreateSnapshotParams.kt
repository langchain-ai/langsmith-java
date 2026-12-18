// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.boxes

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.BaseDeserializer
import com.langchain.smith.core.BaseSerializer
import com.langchain.smith.core.Enum
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.Params
import com.langchain.smith.core.allMaxBy
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.getOrThrow
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Create a snapshot by capturing the current state of a sandbox or promoting an existing
 * checkpoint.
 */
class BoxCreateSnapshotParams
private constructor(
    private val pathName: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun pathName(): Optional<String> = Optional.ofNullable(pathName)

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bodyName(): String = body.bodyName()

    /**
     * if omitted, creates a fresh checkpoint from the running VM
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun checkpoint(): Optional<String> = body.checkpoint()

    /**
     * Must be true when the included settings hold literal secret values (opaque values rather than
     * workspace secret references, and any env var value), acknowledging that the snapshot stores
     * them and every sandbox created from it can use them.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun confirmAllowSnapshotSecretValues(): Optional<Boolean> =
        body.confirmAllowSnapshotSecretValues()

    /**
     * Description says what this snapshot's image can do, so a caller can hand it to an agent as a
     * capability summary. At most 1024 characters.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * sandbox-local Docker image to export
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dockerImage(): Optional<String> = body.dockerImage()

    /**
     * required for Docker image export unless the sandbox has a capacity
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fsCapacityBytes(): Optional<Long> = body.fsCapacityBytes()

    /**
     * ImageConfig sets the command and ports the snapshot records, as a Docker image's ENTRYPOINT,
     * CMD and EXPOSE do. By default a capture keeps those of the snapshot the sandbox was created
     * from; each field given here replaces that one, and an empty list clears it. A function
     * serving the snapshot runs this command and listens on its one exposed port.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun imageConfig(): Optional<ImageConfig> = body.imageConfig()

    /**
     * Sandbox settings to carry into the snapshot. Sandboxes created from it start with each
     * carried setting their create request leaves unset: "mounts" (the mount_config, with its
     * auth), "proxy_config", "env_vars", "resources" (CPU and memory), "lifecycle"
     * (idle_ttl_seconds, delete_after_stop_seconds, preserve_memory_on_stop), and "labels" (merged
     * under this request's labels; reserved com.langchain.* labels are left out). "all" names every
     * one of these. VM memory is captured with include_memory, not here. Warning: mounts,
     * proxy_config and env_vars carry the sandbox's credentials, and every sandbox created from the
     * snapshot can use them.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun include(): Optional<List<Include>> = body.include()

    /**
     * IncludeMemory, when true, captures a full VM memory snapshot alongside the filesystem clone.
     * Only honored when the sandbox is running AND Checkpoint is omitted (i.e. a fresh in-VM
     * checkpoint is requested). Defaults to false to keep snapshots small unless memory restore is
     * explicitly desired. The memory is deleted 7 days after capture; after that, sandboxes created
     * from the snapshot cold-boot from its filesystem.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeMemory(): Optional<Boolean> = body.includeMemory()

    /**
     * Labels seed the captured snapshot's labels.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun labels(): Optional<Labels> = body.labels()

    /**
     * RunConfig overrides the runtime configuration the snapshot carries: for a docker_image
     * export, the image's USER, WORKDIR and ENV; for a capture of the running VM, the sandbox's
     * own. user and work_dir replace, env_vars merge.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun runConfig(): Optional<RunConfig> = body.runConfig()

    /**
     * StartupCommand replaces the command the snapshot carries for sandboxes created from it to
     * keep running in the background. By default a capture of the running VM keeps the sandbox's
     * own and a docker_image export carries none; an empty string or array sets none.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startupCommand(): Optional<StartupCommand> = body.startupCommand()

    /**
     * mutable Docker-style tag; defaults to "latest"
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tag(): Optional<String> = body.tag()

    /**
     * Returns the raw JSON value of [bodyName].
     *
     * Unlike [bodyName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _bodyName(): JsonField<String> = body._bodyName()

    /**
     * Returns the raw JSON value of [checkpoint].
     *
     * Unlike [checkpoint], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _checkpoint(): JsonField<String> = body._checkpoint()

    /**
     * Returns the raw JSON value of [confirmAllowSnapshotSecretValues].
     *
     * Unlike [confirmAllowSnapshotSecretValues], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _confirmAllowSnapshotSecretValues(): JsonField<Boolean> =
        body._confirmAllowSnapshotSecretValues()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [dockerImage].
     *
     * Unlike [dockerImage], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _dockerImage(): JsonField<String> = body._dockerImage()

    /**
     * Returns the raw JSON value of [fsCapacityBytes].
     *
     * Unlike [fsCapacityBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fsCapacityBytes(): JsonField<Long> = body._fsCapacityBytes()

    /**
     * Returns the raw JSON value of [imageConfig].
     *
     * Unlike [imageConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _imageConfig(): JsonField<ImageConfig> = body._imageConfig()

    /**
     * Returns the raw JSON value of [include].
     *
     * Unlike [include], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _include(): JsonField<List<Include>> = body._include()

    /**
     * Returns the raw JSON value of [includeMemory].
     *
     * Unlike [includeMemory], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _includeMemory(): JsonField<Boolean> = body._includeMemory()

    /**
     * Returns the raw JSON value of [labels].
     *
     * Unlike [labels], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _labels(): JsonField<Labels> = body._labels()

    /**
     * Returns the raw JSON value of [runConfig].
     *
     * Unlike [runConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _runConfig(): JsonField<RunConfig> = body._runConfig()

    /**
     * Returns the raw JSON value of [startupCommand].
     *
     * Unlike [startupCommand], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _startupCommand(): JsonField<StartupCommand> = body._startupCommand()

    /**
     * Returns the raw JSON value of [tag].
     *
     * Unlike [tag], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tag(): JsonField<String> = body._tag()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [BoxCreateSnapshotParams].
         *
         * The following fields are required:
         * ```java
         * .bodyName()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BoxCreateSnapshotParams]. */
    class Builder internal constructor() {

        private var pathName: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(boxCreateSnapshotParams: BoxCreateSnapshotParams) = apply {
            pathName = boxCreateSnapshotParams.pathName
            body = boxCreateSnapshotParams.body.toBuilder()
            additionalHeaders = boxCreateSnapshotParams.additionalHeaders.toBuilder()
            additionalQueryParams = boxCreateSnapshotParams.additionalQueryParams.toBuilder()
        }

        fun pathName(pathName: String?) = apply { this.pathName = pathName }

        /** Alias for calling [Builder.pathName] with `pathName.orElse(null)`. */
        fun pathName(pathName: Optional<String>) = pathName(pathName.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [bodyName]
         * - [checkpoint]
         * - [confirmAllowSnapshotSecretValues]
         * - [description]
         * - [dockerImage]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun bodyName(bodyName: String) = apply { body.bodyName(bodyName) }

        /**
         * Sets [Builder.bodyName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bodyName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bodyName(bodyName: JsonField<String>) = apply { body.bodyName(bodyName) }

        /** if omitted, creates a fresh checkpoint from the running VM */
        fun checkpoint(checkpoint: String) = apply { body.checkpoint(checkpoint) }

        /**
         * Sets [Builder.checkpoint] to an arbitrary JSON value.
         *
         * You should usually call [Builder.checkpoint] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun checkpoint(checkpoint: JsonField<String>) = apply { body.checkpoint(checkpoint) }

        /**
         * Must be true when the included settings hold literal secret values (opaque values rather
         * than workspace secret references, and any env var value), acknowledging that the snapshot
         * stores them and every sandbox created from it can use them.
         */
        fun confirmAllowSnapshotSecretValues(confirmAllowSnapshotSecretValues: Boolean) = apply {
            body.confirmAllowSnapshotSecretValues(confirmAllowSnapshotSecretValues)
        }

        /**
         * Sets [Builder.confirmAllowSnapshotSecretValues] to an arbitrary JSON value.
         *
         * You should usually call [Builder.confirmAllowSnapshotSecretValues] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun confirmAllowSnapshotSecretValues(confirmAllowSnapshotSecretValues: JsonField<Boolean>) =
            apply {
                body.confirmAllowSnapshotSecretValues(confirmAllowSnapshotSecretValues)
            }

        /**
         * Description says what this snapshot's image can do, so a caller can hand it to an agent
         * as a capability summary. At most 1024 characters.
         */
        fun description(description: String) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        /** sandbox-local Docker image to export */
        fun dockerImage(dockerImage: String) = apply { body.dockerImage(dockerImage) }

        /**
         * Sets [Builder.dockerImage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dockerImage] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dockerImage(dockerImage: JsonField<String>) = apply { body.dockerImage(dockerImage) }

        /** required for Docker image export unless the sandbox has a capacity */
        fun fsCapacityBytes(fsCapacityBytes: Long) = apply { body.fsCapacityBytes(fsCapacityBytes) }

        /**
         * Sets [Builder.fsCapacityBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fsCapacityBytes] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fsCapacityBytes(fsCapacityBytes: JsonField<Long>) = apply {
            body.fsCapacityBytes(fsCapacityBytes)
        }

        /**
         * ImageConfig sets the command and ports the snapshot records, as a Docker image's
         * ENTRYPOINT, CMD and EXPOSE do. By default a capture keeps those of the snapshot the
         * sandbox was created from; each field given here replaces that one, and an empty list
         * clears it. A function serving the snapshot runs this command and listens on its one
         * exposed port.
         */
        fun imageConfig(imageConfig: ImageConfig) = apply { body.imageConfig(imageConfig) }

        /**
         * Sets [Builder.imageConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.imageConfig] with a well-typed [ImageConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun imageConfig(imageConfig: JsonField<ImageConfig>) = apply {
            body.imageConfig(imageConfig)
        }

        /**
         * Sandbox settings to carry into the snapshot. Sandboxes created from it start with each
         * carried setting their create request leaves unset: "mounts" (the mount_config, with its
         * auth), "proxy_config", "env_vars", "resources" (CPU and memory), "lifecycle"
         * (idle_ttl_seconds, delete_after_stop_seconds, preserve_memory_on_stop), and "labels"
         * (merged under this request's labels; reserved com.langchain.* labels are left out). "all"
         * names every one of these. VM memory is captured with include_memory, not here. Warning:
         * mounts, proxy_config and env_vars carry the sandbox's credentials, and every sandbox
         * created from the snapshot can use them.
         */
        fun include(include: List<Include>) = apply { body.include(include) }

        /**
         * Sets [Builder.include] to an arbitrary JSON value.
         *
         * You should usually call [Builder.include] with a well-typed `List<Include>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun include(include: JsonField<List<Include>>) = apply { body.include(include) }

        /**
         * Adds a single [Include] to [Builder.include].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addInclude(include: Include) = apply { body.addInclude(include) }

        /**
         * IncludeMemory, when true, captures a full VM memory snapshot alongside the filesystem
         * clone. Only honored when the sandbox is running AND Checkpoint is omitted (i.e. a fresh
         * in-VM checkpoint is requested). Defaults to false to keep snapshots small unless memory
         * restore is explicitly desired. The memory is deleted 7 days after capture; after that,
         * sandboxes created from the snapshot cold-boot from its filesystem.
         */
        fun includeMemory(includeMemory: Boolean) = apply { body.includeMemory(includeMemory) }

        /**
         * Sets [Builder.includeMemory] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeMemory] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun includeMemory(includeMemory: JsonField<Boolean>) = apply {
            body.includeMemory(includeMemory)
        }

        /** Labels seed the captured snapshot's labels. */
        fun labels(labels: Labels) = apply { body.labels(labels) }

        /**
         * Sets [Builder.labels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.labels] with a well-typed [Labels] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun labels(labels: JsonField<Labels>) = apply { body.labels(labels) }

        /**
         * RunConfig overrides the runtime configuration the snapshot carries: for a docker_image
         * export, the image's USER, WORKDIR and ENV; for a capture of the running VM, the sandbox's
         * own. user and work_dir replace, env_vars merge.
         */
        fun runConfig(runConfig: RunConfig) = apply { body.runConfig(runConfig) }

        /**
         * Sets [Builder.runConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runConfig] with a well-typed [RunConfig] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun runConfig(runConfig: JsonField<RunConfig>) = apply { body.runConfig(runConfig) }

        /**
         * StartupCommand replaces the command the snapshot carries for sandboxes created from it to
         * keep running in the background. By default a capture of the running VM keeps the
         * sandbox's own and a docker_image export carries none; an empty string or array sets none.
         */
        fun startupCommand(startupCommand: StartupCommand) = apply {
            body.startupCommand(startupCommand)
        }

        /**
         * Sets [Builder.startupCommand] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startupCommand] with a well-typed [StartupCommand] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startupCommand(startupCommand: JsonField<StartupCommand>) = apply {
            body.startupCommand(startupCommand)
        }

        /** Alias for calling [startupCommand] with `StartupCommand.ofString(string)`. */
        fun startupCommand(string: String) = apply { body.startupCommand(string) }

        /** Alias for calling [startupCommand] with `StartupCommand.ofStrings(strings)`. */
        fun startupCommandOfStrings(strings: List<String>) = apply {
            body.startupCommandOfStrings(strings)
        }

        /** mutable Docker-style tag; defaults to "latest" */
        fun tag(tag: String) = apply { body.tag(tag) }

        /**
         * Sets [Builder.tag] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tag] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tag(tag: JsonField<String>) = apply { body.tag(tag) }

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
         * Returns an immutable instance of [BoxCreateSnapshotParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .bodyName()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BoxCreateSnapshotParams =
            BoxCreateSnapshotParams(
                pathName,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> pathName ?: ""
            else -> ""
        }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val bodyName: JsonField<String>,
        private val checkpoint: JsonField<String>,
        private val confirmAllowSnapshotSecretValues: JsonField<Boolean>,
        private val description: JsonField<String>,
        private val dockerImage: JsonField<String>,
        private val fsCapacityBytes: JsonField<Long>,
        private val imageConfig: JsonField<ImageConfig>,
        private val include: JsonField<List<Include>>,
        private val includeMemory: JsonField<Boolean>,
        private val labels: JsonField<Labels>,
        private val runConfig: JsonField<RunConfig>,
        private val startupCommand: JsonField<StartupCommand>,
        private val tag: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("name") @ExcludeMissing bodyName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("checkpoint")
            @ExcludeMissing
            checkpoint: JsonField<String> = JsonMissing.of(),
            @JsonProperty("confirm_allow_snapshot_secret_values")
            @ExcludeMissing
            confirmAllowSnapshotSecretValues: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("docker_image")
            @ExcludeMissing
            dockerImage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("fs_capacity_bytes")
            @ExcludeMissing
            fsCapacityBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("image_config")
            @ExcludeMissing
            imageConfig: JsonField<ImageConfig> = JsonMissing.of(),
            @JsonProperty("include")
            @ExcludeMissing
            include: JsonField<List<Include>> = JsonMissing.of(),
            @JsonProperty("include_memory")
            @ExcludeMissing
            includeMemory: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("labels") @ExcludeMissing labels: JsonField<Labels> = JsonMissing.of(),
            @JsonProperty("run_config")
            @ExcludeMissing
            runConfig: JsonField<RunConfig> = JsonMissing.of(),
            @JsonProperty("startup_command")
            @ExcludeMissing
            startupCommand: JsonField<StartupCommand> = JsonMissing.of(),
            @JsonProperty("tag") @ExcludeMissing tag: JsonField<String> = JsonMissing.of(),
        ) : this(
            bodyName,
            checkpoint,
            confirmAllowSnapshotSecretValues,
            description,
            dockerImage,
            fsCapacityBytes,
            imageConfig,
            include,
            includeMemory,
            labels,
            runConfig,
            startupCommand,
            tag,
            mutableMapOf(),
        )

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun bodyName(): String = bodyName.getRequired("name")

        /**
         * if omitted, creates a fresh checkpoint from the running VM
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun checkpoint(): Optional<String> = checkpoint.getOptional("checkpoint")

        /**
         * Must be true when the included settings hold literal secret values (opaque values rather
         * than workspace secret references, and any env var value), acknowledging that the snapshot
         * stores them and every sandbox created from it can use them.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun confirmAllowSnapshotSecretValues(): Optional<Boolean> =
            confirmAllowSnapshotSecretValues.getOptional("confirm_allow_snapshot_secret_values")

        /**
         * Description says what this snapshot's image can do, so a caller can hand it to an agent
         * as a capability summary. At most 1024 characters.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * sandbox-local Docker image to export
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun dockerImage(): Optional<String> = dockerImage.getOptional("docker_image")

        /**
         * required for Docker image export unless the sandbox has a capacity
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun fsCapacityBytes(): Optional<Long> = fsCapacityBytes.getOptional("fs_capacity_bytes")

        /**
         * ImageConfig sets the command and ports the snapshot records, as a Docker image's
         * ENTRYPOINT, CMD and EXPOSE do. By default a capture keeps those of the snapshot the
         * sandbox was created from; each field given here replaces that one, and an empty list
         * clears it. A function serving the snapshot runs this command and listens on its one
         * exposed port.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun imageConfig(): Optional<ImageConfig> = imageConfig.getOptional("image_config")

        /**
         * Sandbox settings to carry into the snapshot. Sandboxes created from it start with each
         * carried setting their create request leaves unset: "mounts" (the mount_config, with its
         * auth), "proxy_config", "env_vars", "resources" (CPU and memory), "lifecycle"
         * (idle_ttl_seconds, delete_after_stop_seconds, preserve_memory_on_stop), and "labels"
         * (merged under this request's labels; reserved com.langchain.* labels are left out). "all"
         * names every one of these. VM memory is captured with include_memory, not here. Warning:
         * mounts, proxy_config and env_vars carry the sandbox's credentials, and every sandbox
         * created from the snapshot can use them.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun include(): Optional<List<Include>> = include.getOptional("include")

        /**
         * IncludeMemory, when true, captures a full VM memory snapshot alongside the filesystem
         * clone. Only honored when the sandbox is running AND Checkpoint is omitted (i.e. a fresh
         * in-VM checkpoint is requested). Defaults to false to keep snapshots small unless memory
         * restore is explicitly desired. The memory is deleted 7 days after capture; after that,
         * sandboxes created from the snapshot cold-boot from its filesystem.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeMemory(): Optional<Boolean> = includeMemory.getOptional("include_memory")

        /**
         * Labels seed the captured snapshot's labels.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun labels(): Optional<Labels> = labels.getOptional("labels")

        /**
         * RunConfig overrides the runtime configuration the snapshot carries: for a docker_image
         * export, the image's USER, WORKDIR and ENV; for a capture of the running VM, the sandbox's
         * own. user and work_dir replace, env_vars merge.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun runConfig(): Optional<RunConfig> = runConfig.getOptional("run_config")

        /**
         * StartupCommand replaces the command the snapshot carries for sandboxes created from it to
         * keep running in the background. By default a capture of the running VM keeps the
         * sandbox's own and a docker_image export carries none; an empty string or array sets none.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun startupCommand(): Optional<StartupCommand> =
            startupCommand.getOptional("startup_command")

        /**
         * mutable Docker-style tag; defaults to "latest"
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun tag(): Optional<String> = tag.getOptional("tag")

        /**
         * Returns the raw JSON value of [bodyName].
         *
         * Unlike [bodyName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _bodyName(): JsonField<String> = bodyName

        /**
         * Returns the raw JSON value of [checkpoint].
         *
         * Unlike [checkpoint], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("checkpoint")
        @ExcludeMissing
        fun _checkpoint(): JsonField<String> = checkpoint

        /**
         * Returns the raw JSON value of [confirmAllowSnapshotSecretValues].
         *
         * Unlike [confirmAllowSnapshotSecretValues], this method doesn't throw if the JSON field
         * has an unexpected type.
         */
        @JsonProperty("confirm_allow_snapshot_secret_values")
        @ExcludeMissing
        fun _confirmAllowSnapshotSecretValues(): JsonField<Boolean> =
            confirmAllowSnapshotSecretValues

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [dockerImage].
         *
         * Unlike [dockerImage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("docker_image")
        @ExcludeMissing
        fun _dockerImage(): JsonField<String> = dockerImage

        /**
         * Returns the raw JSON value of [fsCapacityBytes].
         *
         * Unlike [fsCapacityBytes], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("fs_capacity_bytes")
        @ExcludeMissing
        fun _fsCapacityBytes(): JsonField<Long> = fsCapacityBytes

        /**
         * Returns the raw JSON value of [imageConfig].
         *
         * Unlike [imageConfig], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("image_config")
        @ExcludeMissing
        fun _imageConfig(): JsonField<ImageConfig> = imageConfig

        /**
         * Returns the raw JSON value of [include].
         *
         * Unlike [include], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("include") @ExcludeMissing fun _include(): JsonField<List<Include>> = include

        /**
         * Returns the raw JSON value of [includeMemory].
         *
         * Unlike [includeMemory], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("include_memory")
        @ExcludeMissing
        fun _includeMemory(): JsonField<Boolean> = includeMemory

        /**
         * Returns the raw JSON value of [labels].
         *
         * Unlike [labels], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("labels") @ExcludeMissing fun _labels(): JsonField<Labels> = labels

        /**
         * Returns the raw JSON value of [runConfig].
         *
         * Unlike [runConfig], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("run_config")
        @ExcludeMissing
        fun _runConfig(): JsonField<RunConfig> = runConfig

        /**
         * Returns the raw JSON value of [startupCommand].
         *
         * Unlike [startupCommand], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("startup_command")
        @ExcludeMissing
        fun _startupCommand(): JsonField<StartupCommand> = startupCommand

        /**
         * Returns the raw JSON value of [tag].
         *
         * Unlike [tag], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tag") @ExcludeMissing fun _tag(): JsonField<String> = tag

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .bodyName()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var bodyName: JsonField<String>? = null
            private var checkpoint: JsonField<String> = JsonMissing.of()
            private var confirmAllowSnapshotSecretValues: JsonField<Boolean> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var dockerImage: JsonField<String> = JsonMissing.of()
            private var fsCapacityBytes: JsonField<Long> = JsonMissing.of()
            private var imageConfig: JsonField<ImageConfig> = JsonMissing.of()
            private var include: JsonField<MutableList<Include>>? = null
            private var includeMemory: JsonField<Boolean> = JsonMissing.of()
            private var labels: JsonField<Labels> = JsonMissing.of()
            private var runConfig: JsonField<RunConfig> = JsonMissing.of()
            private var startupCommand: JsonField<StartupCommand> = JsonMissing.of()
            private var tag: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                bodyName = body.bodyName
                checkpoint = body.checkpoint
                confirmAllowSnapshotSecretValues = body.confirmAllowSnapshotSecretValues
                description = body.description
                dockerImage = body.dockerImage
                fsCapacityBytes = body.fsCapacityBytes
                imageConfig = body.imageConfig
                include = body.include.map { it.toMutableList() }
                includeMemory = body.includeMemory
                labels = body.labels
                runConfig = body.runConfig
                startupCommand = body.startupCommand
                tag = body.tag
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun bodyName(bodyName: String) = bodyName(JsonField.of(bodyName))

            /**
             * Sets [Builder.bodyName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bodyName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bodyName(bodyName: JsonField<String>) = apply { this.bodyName = bodyName }

            /** if omitted, creates a fresh checkpoint from the running VM */
            fun checkpoint(checkpoint: String) = checkpoint(JsonField.of(checkpoint))

            /**
             * Sets [Builder.checkpoint] to an arbitrary JSON value.
             *
             * You should usually call [Builder.checkpoint] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun checkpoint(checkpoint: JsonField<String>) = apply { this.checkpoint = checkpoint }

            /**
             * Must be true when the included settings hold literal secret values (opaque values
             * rather than workspace secret references, and any env var value), acknowledging that
             * the snapshot stores them and every sandbox created from it can use them.
             */
            fun confirmAllowSnapshotSecretValues(confirmAllowSnapshotSecretValues: Boolean) =
                confirmAllowSnapshotSecretValues(JsonField.of(confirmAllowSnapshotSecretValues))

            /**
             * Sets [Builder.confirmAllowSnapshotSecretValues] to an arbitrary JSON value.
             *
             * You should usually call [Builder.confirmAllowSnapshotSecretValues] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun confirmAllowSnapshotSecretValues(
                confirmAllowSnapshotSecretValues: JsonField<Boolean>
            ) = apply { this.confirmAllowSnapshotSecretValues = confirmAllowSnapshotSecretValues }

            /**
             * Description says what this snapshot's image can do, so a caller can hand it to an
             * agent as a capability summary. At most 1024 characters.
             */
            fun description(description: String) = description(JsonField.of(description))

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

            /** sandbox-local Docker image to export */
            fun dockerImage(dockerImage: String) = dockerImage(JsonField.of(dockerImage))

            /**
             * Sets [Builder.dockerImage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dockerImage] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun dockerImage(dockerImage: JsonField<String>) = apply {
                this.dockerImage = dockerImage
            }

            /** required for Docker image export unless the sandbox has a capacity */
            fun fsCapacityBytes(fsCapacityBytes: Long) =
                fsCapacityBytes(JsonField.of(fsCapacityBytes))

            /**
             * Sets [Builder.fsCapacityBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fsCapacityBytes] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun fsCapacityBytes(fsCapacityBytes: JsonField<Long>) = apply {
                this.fsCapacityBytes = fsCapacityBytes
            }

            /**
             * ImageConfig sets the command and ports the snapshot records, as a Docker image's
             * ENTRYPOINT, CMD and EXPOSE do. By default a capture keeps those of the snapshot the
             * sandbox was created from; each field given here replaces that one, and an empty list
             * clears it. A function serving the snapshot runs this command and listens on its one
             * exposed port.
             */
            fun imageConfig(imageConfig: ImageConfig) = imageConfig(JsonField.of(imageConfig))

            /**
             * Sets [Builder.imageConfig] to an arbitrary JSON value.
             *
             * You should usually call [Builder.imageConfig] with a well-typed [ImageConfig] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun imageConfig(imageConfig: JsonField<ImageConfig>) = apply {
                this.imageConfig = imageConfig
            }

            /**
             * Sandbox settings to carry into the snapshot. Sandboxes created from it start with
             * each carried setting their create request leaves unset: "mounts" (the mount_config,
             * with its auth), "proxy_config", "env_vars", "resources" (CPU and memory), "lifecycle"
             * (idle_ttl_seconds, delete_after_stop_seconds, preserve_memory_on_stop), and "labels"
             * (merged under this request's labels; reserved com.langchain.* labels are left out).
             * "all" names every one of these. VM memory is captured with include_memory, not here.
             * Warning: mounts, proxy_config and env_vars carry the sandbox's credentials, and every
             * sandbox created from the snapshot can use them.
             */
            fun include(include: List<Include>) = include(JsonField.of(include))

            /**
             * Sets [Builder.include] to an arbitrary JSON value.
             *
             * You should usually call [Builder.include] with a well-typed `List<Include>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun include(include: JsonField<List<Include>>) = apply {
                this.include = include.map { it.toMutableList() }
            }

            /**
             * Adds a single [Include] to [Builder.include].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addInclude(include: Include) = apply {
                this.include =
                    (this.include ?: JsonField.of(mutableListOf())).also {
                        checkKnown("include", it).add(include)
                    }
            }

            /**
             * IncludeMemory, when true, captures a full VM memory snapshot alongside the filesystem
             * clone. Only honored when the sandbox is running AND Checkpoint is omitted (i.e. a
             * fresh in-VM checkpoint is requested). Defaults to false to keep snapshots small
             * unless memory restore is explicitly desired. The memory is deleted 7 days after
             * capture; after that, sandboxes created from the snapshot cold-boot from its
             * filesystem.
             */
            fun includeMemory(includeMemory: Boolean) = includeMemory(JsonField.of(includeMemory))

            /**
             * Sets [Builder.includeMemory] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeMemory] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun includeMemory(includeMemory: JsonField<Boolean>) = apply {
                this.includeMemory = includeMemory
            }

            /** Labels seed the captured snapshot's labels. */
            fun labels(labels: Labels) = labels(JsonField.of(labels))

            /**
             * Sets [Builder.labels] to an arbitrary JSON value.
             *
             * You should usually call [Builder.labels] with a well-typed [Labels] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun labels(labels: JsonField<Labels>) = apply { this.labels = labels }

            /**
             * RunConfig overrides the runtime configuration the snapshot carries: for a
             * docker_image export, the image's USER, WORKDIR and ENV; for a capture of the running
             * VM, the sandbox's own. user and work_dir replace, env_vars merge.
             */
            fun runConfig(runConfig: RunConfig) = runConfig(JsonField.of(runConfig))

            /**
             * Sets [Builder.runConfig] to an arbitrary JSON value.
             *
             * You should usually call [Builder.runConfig] with a well-typed [RunConfig] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun runConfig(runConfig: JsonField<RunConfig>) = apply { this.runConfig = runConfig }

            /**
             * StartupCommand replaces the command the snapshot carries for sandboxes created from
             * it to keep running in the background. By default a capture of the running VM keeps
             * the sandbox's own and a docker_image export carries none; an empty string or array
             * sets none.
             */
            fun startupCommand(startupCommand: StartupCommand) =
                startupCommand(JsonField.of(startupCommand))

            /**
             * Sets [Builder.startupCommand] to an arbitrary JSON value.
             *
             * You should usually call [Builder.startupCommand] with a well-typed [StartupCommand]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun startupCommand(startupCommand: JsonField<StartupCommand>) = apply {
                this.startupCommand = startupCommand
            }

            /** Alias for calling [startupCommand] with `StartupCommand.ofString(string)`. */
            fun startupCommand(string: String) = startupCommand(StartupCommand.ofString(string))

            /** Alias for calling [startupCommand] with `StartupCommand.ofStrings(strings)`. */
            fun startupCommandOfStrings(strings: List<String>) =
                startupCommand(StartupCommand.ofStrings(strings))

            /** mutable Docker-style tag; defaults to "latest" */
            fun tag(tag: String) = tag(JsonField.of(tag))

            /**
             * Sets [Builder.tag] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tag] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tag(tag: JsonField<String>) = apply { this.tag = tag }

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
             *
             * The following fields are required:
             * ```java
             * .bodyName()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("bodyName", bodyName),
                    checkpoint,
                    confirmAllowSnapshotSecretValues,
                    description,
                    dockerImage,
                    fsCapacityBytes,
                    imageConfig,
                    (include ?: JsonMissing.of()).map { it.toImmutable() },
                    includeMemory,
                    labels,
                    runConfig,
                    startupCommand,
                    tag,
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

            bodyName()
            checkpoint()
            confirmAllowSnapshotSecretValues()
            description()
            dockerImage()
            fsCapacityBytes()
            imageConfig().ifPresent { it.validate() }
            include().ifPresent { it.forEach { it.validate() } }
            includeMemory()
            labels().ifPresent { it.validate() }
            runConfig().ifPresent { it.validate() }
            startupCommand().ifPresent { it.validate() }
            tag()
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
            (if (bodyName.asKnown().isPresent) 1 else 0) +
                (if (checkpoint.asKnown().isPresent) 1 else 0) +
                (if (confirmAllowSnapshotSecretValues.asKnown().isPresent) 1 else 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (if (dockerImage.asKnown().isPresent) 1 else 0) +
                (if (fsCapacityBytes.asKnown().isPresent) 1 else 0) +
                (imageConfig.asKnown().getOrNull()?.validity() ?: 0) +
                (include.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (includeMemory.asKnown().isPresent) 1 else 0) +
                (labels.asKnown().getOrNull()?.validity() ?: 0) +
                (runConfig.asKnown().getOrNull()?.validity() ?: 0) +
                (startupCommand.asKnown().getOrNull()?.validity() ?: 0) +
                (if (tag.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                bodyName == other.bodyName &&
                checkpoint == other.checkpoint &&
                confirmAllowSnapshotSecretValues == other.confirmAllowSnapshotSecretValues &&
                description == other.description &&
                dockerImage == other.dockerImage &&
                fsCapacityBytes == other.fsCapacityBytes &&
                imageConfig == other.imageConfig &&
                include == other.include &&
                includeMemory == other.includeMemory &&
                labels == other.labels &&
                runConfig == other.runConfig &&
                startupCommand == other.startupCommand &&
                tag == other.tag &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                bodyName,
                checkpoint,
                confirmAllowSnapshotSecretValues,
                description,
                dockerImage,
                fsCapacityBytes,
                imageConfig,
                include,
                includeMemory,
                labels,
                runConfig,
                startupCommand,
                tag,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{bodyName=$bodyName, checkpoint=$checkpoint, confirmAllowSnapshotSecretValues=$confirmAllowSnapshotSecretValues, description=$description, dockerImage=$dockerImage, fsCapacityBytes=$fsCapacityBytes, imageConfig=$imageConfig, include=$include, includeMemory=$includeMemory, labels=$labels, runConfig=$runConfig, startupCommand=$startupCommand, tag=$tag, additionalProperties=$additionalProperties}"
    }

    /**
     * ImageConfig sets the command and ports the snapshot records, as a Docker image's ENTRYPOINT,
     * CMD and EXPOSE do. By default a capture keeps those of the snapshot the sandbox was created
     * from; each field given here replaces that one, and an empty list clears it. A function
     * serving the snapshot runs this command and listens on its one exposed port.
     */
    class ImageConfig
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val cmd: JsonField<List<String>>,
        private val entrypoint: JsonField<List<String>>,
        private val exposedPorts: JsonField<List<Long>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("cmd") @ExcludeMissing cmd: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("entrypoint")
            @ExcludeMissing
            entrypoint: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("exposed_ports")
            @ExcludeMissing
            exposedPorts: JsonField<List<Long>> = JsonMissing.of(),
        ) : this(cmd, entrypoint, exposedPorts, mutableMapOf())

        /**
         * Cmd follows Entrypoint, as CMD: its arguments, or the whole command when Entrypoint is
         * empty.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun cmd(): Optional<List<String>> = cmd.getOptional("cmd")

        /**
         * Entrypoint is the program the command starts with, as ENTRYPOINT.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun entrypoint(): Optional<List<String>> = entrypoint.getOptional("entrypoint")

        /**
         * ExposedPorts are the TCP ports the command listens on, as EXPOSE.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun exposedPorts(): Optional<List<Long>> = exposedPorts.getOptional("exposed_ports")

        /**
         * Returns the raw JSON value of [cmd].
         *
         * Unlike [cmd], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cmd") @ExcludeMissing fun _cmd(): JsonField<List<String>> = cmd

        /**
         * Returns the raw JSON value of [entrypoint].
         *
         * Unlike [entrypoint], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("entrypoint")
        @ExcludeMissing
        fun _entrypoint(): JsonField<List<String>> = entrypoint

        /**
         * Returns the raw JSON value of [exposedPorts].
         *
         * Unlike [exposedPorts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("exposed_ports")
        @ExcludeMissing
        fun _exposedPorts(): JsonField<List<Long>> = exposedPorts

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

            /** Returns a mutable builder for constructing an instance of [ImageConfig]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ImageConfig]. */
        class Builder internal constructor() {

            private var cmd: JsonField<MutableList<String>>? = null
            private var entrypoint: JsonField<MutableList<String>>? = null
            private var exposedPorts: JsonField<MutableList<Long>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(imageConfig: ImageConfig) = apply {
                cmd = imageConfig.cmd.map { it.toMutableList() }
                entrypoint = imageConfig.entrypoint.map { it.toMutableList() }
                exposedPorts = imageConfig.exposedPorts.map { it.toMutableList() }
                additionalProperties = imageConfig.additionalProperties.toMutableMap()
            }

            /**
             * Cmd follows Entrypoint, as CMD: its arguments, or the whole command when Entrypoint
             * is empty.
             */
            fun cmd(cmd: List<String>) = cmd(JsonField.of(cmd))

            /**
             * Sets [Builder.cmd] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cmd] with a well-typed `List<String>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cmd(cmd: JsonField<List<String>>) = apply {
                this.cmd = cmd.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.cmd].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCmd(cmd: String) = apply {
                this.cmd =
                    (this.cmd ?: JsonField.of(mutableListOf())).also {
                        checkKnown("cmd", it).add(cmd)
                    }
            }

            /** Entrypoint is the program the command starts with, as ENTRYPOINT. */
            fun entrypoint(entrypoint: List<String>) = entrypoint(JsonField.of(entrypoint))

            /**
             * Sets [Builder.entrypoint] to an arbitrary JSON value.
             *
             * You should usually call [Builder.entrypoint] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun entrypoint(entrypoint: JsonField<List<String>>) = apply {
                this.entrypoint = entrypoint.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.entrypoint].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEntrypoint(entrypoint: String) = apply {
                this.entrypoint =
                    (this.entrypoint ?: JsonField.of(mutableListOf())).also {
                        checkKnown("entrypoint", it).add(entrypoint)
                    }
            }

            /** ExposedPorts are the TCP ports the command listens on, as EXPOSE. */
            fun exposedPorts(exposedPorts: List<Long>) = exposedPorts(JsonField.of(exposedPorts))

            /**
             * Sets [Builder.exposedPorts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.exposedPorts] with a well-typed `List<Long>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun exposedPorts(exposedPorts: JsonField<List<Long>>) = apply {
                this.exposedPorts = exposedPorts.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [exposedPorts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExposedPort(exposedPort: Long) = apply {
                exposedPorts =
                    (exposedPorts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("exposedPorts", it).add(exposedPort)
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
             * Returns an immutable instance of [ImageConfig].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ImageConfig =
                ImageConfig(
                    (cmd ?: JsonMissing.of()).map { it.toImmutable() },
                    (entrypoint ?: JsonMissing.of()).map { it.toImmutable() },
                    (exposedPorts ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): ImageConfig = apply {
            if (validated) {
                return@apply
            }

            cmd()
            entrypoint()
            exposedPorts()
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
            (cmd.asKnown().getOrNull()?.size ?: 0) +
                (entrypoint.asKnown().getOrNull()?.size ?: 0) +
                (exposedPorts.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ImageConfig &&
                cmd == other.cmd &&
                entrypoint == other.entrypoint &&
                exposedPorts == other.exposedPorts &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(cmd, entrypoint, exposedPorts, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ImageConfig{cmd=$cmd, entrypoint=$entrypoint, exposedPorts=$exposedPorts, additionalProperties=$additionalProperties}"
    }

    class Include @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ALL = of("all")

            @JvmField val MOUNTS = of("mounts")

            @JvmField val PROXY_CONFIG = of("proxy_config")

            @JvmField val ENV_VARS = of("env_vars")

            @JvmField val RESOURCES = of("resources")

            @JvmField val LIFECYCLE = of("lifecycle")

            @JvmField val LABELS = of("labels")

            @JvmStatic fun of(value: String) = Include(JsonField.of(value))
        }

        /** An enum containing [Include]'s known values. */
        enum class Known {
            ALL,
            MOUNTS,
            PROXY_CONFIG,
            ENV_VARS,
            RESOURCES,
            LIFECYCLE,
            LABELS,
        }

        /**
         * An enum containing [Include]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Include] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALL,
            MOUNTS,
            PROXY_CONFIG,
            ENV_VARS,
            RESOURCES,
            LIFECYCLE,
            LABELS,
            /** An enum member indicating that [Include] was instantiated with an unknown value. */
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
                ALL -> Value.ALL
                MOUNTS -> Value.MOUNTS
                PROXY_CONFIG -> Value.PROXY_CONFIG
                ENV_VARS -> Value.ENV_VARS
                RESOURCES -> Value.RESOURCES
                LIFECYCLE -> Value.LIFECYCLE
                LABELS -> Value.LABELS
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
                ALL -> Known.ALL
                MOUNTS -> Known.MOUNTS
                PROXY_CONFIG -> Known.PROXY_CONFIG
                ENV_VARS -> Known.ENV_VARS
                RESOURCES -> Known.RESOURCES
                LIFECYCLE -> Known.LIFECYCLE
                LABELS -> Known.LABELS
                else -> throw LangChainInvalidDataException("Unknown Include: $value")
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
        fun validate(): Include = apply {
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

            return other is Include && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Labels seed the captured snapshot's labels. */
    class Labels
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

            /** Returns a mutable builder for constructing an instance of [Labels]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Labels]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(labels: Labels) = apply {
                additionalProperties = labels.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Labels].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Labels = Labels(additionalProperties.toImmutable())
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
        fun validate(): Labels = apply {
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

            return other is Labels && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Labels{additionalProperties=$additionalProperties}"
    }

    /**
     * RunConfig overrides the runtime configuration the snapshot carries: for a docker_image
     * export, the image's USER, WORKDIR and ENV; for a capture of the running VM, the sandbox's
     * own. user and work_dir replace, env_vars merge.
     */
    class RunConfig
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val envVars: JsonField<EnvVars>,
        private val user: JsonField<String>,
        private val workDir: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("env_vars")
            @ExcludeMissing
            envVars: JsonField<EnvVars> = JsonMissing.of(),
            @JsonProperty("user") @ExcludeMissing user: JsonField<String> = JsonMissing.of(),
            @JsonProperty("work_dir") @ExcludeMissing workDir: JsonField<String> = JsonMissing.of(),
        ) : this(envVars, user, workDir, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun envVars(): Optional<EnvVars> = envVars.getOptional("env_vars")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun user(): Optional<String> = user.getOptional("user")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun workDir(): Optional<String> = workDir.getOptional("work_dir")

        /**
         * Returns the raw JSON value of [envVars].
         *
         * Unlike [envVars], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("env_vars") @ExcludeMissing fun _envVars(): JsonField<EnvVars> = envVars

        /**
         * Returns the raw JSON value of [user].
         *
         * Unlike [user], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("user") @ExcludeMissing fun _user(): JsonField<String> = user

        /**
         * Returns the raw JSON value of [workDir].
         *
         * Unlike [workDir], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("work_dir") @ExcludeMissing fun _workDir(): JsonField<String> = workDir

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

            /** Returns a mutable builder for constructing an instance of [RunConfig]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [RunConfig]. */
        class Builder internal constructor() {

            private var envVars: JsonField<EnvVars> = JsonMissing.of()
            private var user: JsonField<String> = JsonMissing.of()
            private var workDir: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(runConfig: RunConfig) = apply {
                envVars = runConfig.envVars
                user = runConfig.user
                workDir = runConfig.workDir
                additionalProperties = runConfig.additionalProperties.toMutableMap()
            }

            fun envVars(envVars: EnvVars) = envVars(JsonField.of(envVars))

            /**
             * Sets [Builder.envVars] to an arbitrary JSON value.
             *
             * You should usually call [Builder.envVars] with a well-typed [EnvVars] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun envVars(envVars: JsonField<EnvVars>) = apply { this.envVars = envVars }

            fun user(user: String) = user(JsonField.of(user))

            /**
             * Sets [Builder.user] to an arbitrary JSON value.
             *
             * You should usually call [Builder.user] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun user(user: JsonField<String>) = apply { this.user = user }

            fun workDir(workDir: String) = workDir(JsonField.of(workDir))

            /**
             * Sets [Builder.workDir] to an arbitrary JSON value.
             *
             * You should usually call [Builder.workDir] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun workDir(workDir: JsonField<String>) = apply { this.workDir = workDir }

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
             * Returns an immutable instance of [RunConfig].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): RunConfig =
                RunConfig(envVars, user, workDir, additionalProperties.toMutableMap())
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
        fun validate(): RunConfig = apply {
            if (validated) {
                return@apply
            }

            envVars().ifPresent { it.validate() }
            user()
            workDir()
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
            (envVars.asKnown().getOrNull()?.validity() ?: 0) +
                (if (user.asKnown().isPresent) 1 else 0) +
                (if (workDir.asKnown().isPresent) 1 else 0)

        class EnvVars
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

                /** Returns a mutable builder for constructing an instance of [EnvVars]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [EnvVars]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(envVars: EnvVars) = apply {
                    additionalProperties = envVars.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [EnvVars].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): EnvVars = EnvVars(additionalProperties.toImmutable())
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
            fun validate(): EnvVars = apply {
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

                return other is EnvVars && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "EnvVars{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is RunConfig &&
                envVars == other.envVars &&
                user == other.user &&
                workDir == other.workDir &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(envVars, user, workDir, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "RunConfig{envVars=$envVars, user=$user, workDir=$workDir, additionalProperties=$additionalProperties}"
    }

    /**
     * StartupCommand replaces the command the snapshot carries for sandboxes created from it to
     * keep running in the background. By default a capture of the running VM keeps the sandbox's
     * own and a docker_image export carries none; an empty string or array sets none.
     */
    @JsonDeserialize(using = StartupCommand.Deserializer::class)
    @JsonSerialize(using = StartupCommand.Serializer::class)
    class StartupCommand
    private constructor(
        private val string: String? = null,
        private val strings: List<String>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun strings(): Optional<List<String>> = Optional.ofNullable(strings)

        fun isString(): Boolean = string != null

        fun isStrings(): Boolean = strings != null

        fun asString(): String = string.getOrThrow("string")

        fun asStrings(): List<String> = strings.getOrThrow("strings")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.langchain.smith.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = startupCommand.accept(new StartupCommand.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitString(String string) {
         *         return Optional.of(string.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws LangChainInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                strings != null -> visitor.visitStrings(strings)
                else -> visitor.unknown(_json)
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
        fun validate(): StartupCommand = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitString(string: String) {}

                    override fun visitStrings(strings: List<String>) {}
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitString(string: String) = 1

                    override fun visitStrings(strings: List<String>) = strings.size

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is StartupCommand && string == other.string && strings == other.strings
        }

        override fun hashCode(): Int = Objects.hash(string, strings)

        override fun toString(): String =
            when {
                string != null -> "StartupCommand{string=$string}"
                strings != null -> "StartupCommand{strings=$strings}"
                _json != null -> "StartupCommand{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid StartupCommand")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = StartupCommand(string = string)

            @JvmStatic
            fun ofStrings(strings: List<String>) = StartupCommand(strings = strings.toImmutable())
        }

        /**
         * An interface that defines how to map each variant of [StartupCommand] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitString(string: String): T

            fun visitStrings(strings: List<String>): T

            /**
             * Maps an unknown variant of [StartupCommand] to a value of type [T].
             *
             * An instance of [StartupCommand] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws LangChainInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw LangChainInvalidDataException("Unknown StartupCommand: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<StartupCommand>(StartupCommand::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): StartupCommand {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                StartupCommand(string = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<List<String>>())?.let {
                                StartupCommand(strings = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> StartupCommand(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<StartupCommand>(StartupCommand::class) {

            override fun serialize(
                value: StartupCommand,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.strings != null -> generator.writeObject(value.strings)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid StartupCommand")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BoxCreateSnapshotParams &&
            pathName == other.pathName &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(pathName, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "BoxCreateSnapshotParams{pathName=$pathName, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
