// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.snapshots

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
 * Create a snapshot from a Docker image (async build). Names use lowercase registry-style
 * components separated by slashes, up to 255 characters. The system/ namespace is read-only.
 */
class SnapshotCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun dockerImage(): String = body.dockerImage()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun fsCapacityBytes(): Long = body.fsCapacityBytes()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = body.name()

    /**
     * Architecture is the CPU architecture to build the snapshot for: amd64 (x86-64) or arm64. The
     * image must have a build for it, and sandboxes created from the snapshot run on it. Omitted,
     * the snapshot is built for the deployment's default architecture. A deployment with no hosts
     * of the architecture rejects the request.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun architecture(): Optional<Architecture> = body.architecture()

    /**
     * Description says what this snapshot's image can do, so a caller can hand it to an agent as a
     * capability summary. At most 1024 characters.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * Labels seed the snapshot's labels, overriding any label of the same key derived from the
     * Docker image.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun labels(): Optional<Labels> = body.labels()

    /**
     * NestedVirtualization, when true, makes sandboxes created from this snapshot ask to run
     * virtual machines of their own, unless their create request says otherwise. Default false.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nestedVirtualization(): Optional<Boolean> = body.nestedVirtualization()

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun registryId(): Optional<String> = body.registryId()

    /**
     * RunConfig overrides the runtime configuration taken from the Docker image. Every sandbox
     * created from the snapshot runs as the image's USER, in its WORKDIR, with its ENV beneath the
     * sandbox's own env_vars; user and work_dir given here replace the image's, and env_vars merge
     * over it.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun runConfig(): Optional<RunConfig> = body.runConfig()

    /**
     * StartupCommand is what sandboxes created from the snapshot keep running in the background,
     * unless their create request sets their own. A string runs through the sandbox's shell; an
     * array is an argv. Unlike a Docker image's CMD, it runs in the background alongside the
     * sandbox rather than as its main process. Anyone who can read the snapshot sees it, so pass
     * credentials in run_config.env_vars, not on its command line.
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
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [architecture].
     *
     * Unlike [architecture], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _architecture(): JsonField<Architecture> = body._architecture()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [labels].
     *
     * Unlike [labels], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _labels(): JsonField<Labels> = body._labels()

    /**
     * Returns the raw JSON value of [nestedVirtualization].
     *
     * Unlike [nestedVirtualization], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _nestedVirtualization(): JsonField<Boolean> = body._nestedVirtualization()

    /**
     * Returns the raw JSON value of [registryId].
     *
     * Unlike [registryId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _registryId(): JsonField<String> = body._registryId()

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
         * Returns a mutable builder for constructing an instance of [SnapshotCreateParams].
         *
         * The following fields are required:
         * ```java
         * .dockerImage()
         * .fsCapacityBytes()
         * .name()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SnapshotCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(snapshotCreateParams: SnapshotCreateParams) = apply {
            body = snapshotCreateParams.body.toBuilder()
            additionalHeaders = snapshotCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = snapshotCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [dockerImage]
         * - [fsCapacityBytes]
         * - [name]
         * - [architecture]
         * - [description]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun dockerImage(dockerImage: String) = apply { body.dockerImage(dockerImage) }

        /**
         * Sets [Builder.dockerImage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dockerImage] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dockerImage(dockerImage: JsonField<String>) = apply { body.dockerImage(dockerImage) }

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

        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * Architecture is the CPU architecture to build the snapshot for: amd64 (x86-64) or arm64.
         * The image must have a build for it, and sandboxes created from the snapshot run on it.
         * Omitted, the snapshot is built for the deployment's default architecture. A deployment
         * with no hosts of the architecture rejects the request.
         */
        fun architecture(architecture: Architecture) = apply { body.architecture(architecture) }

        /**
         * Sets [Builder.architecture] to an arbitrary JSON value.
         *
         * You should usually call [Builder.architecture] with a well-typed [Architecture] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun architecture(architecture: JsonField<Architecture>) = apply {
            body.architecture(architecture)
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

        /**
         * Labels seed the snapshot's labels, overriding any label of the same key derived from the
         * Docker image.
         */
        fun labels(labels: Labels) = apply { body.labels(labels) }

        /**
         * Sets [Builder.labels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.labels] with a well-typed [Labels] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun labels(labels: JsonField<Labels>) = apply { body.labels(labels) }

        /**
         * NestedVirtualization, when true, makes sandboxes created from this snapshot ask to run
         * virtual machines of their own, unless their create request says otherwise. Default false.
         */
        fun nestedVirtualization(nestedVirtualization: Boolean) = apply {
            body.nestedVirtualization(nestedVirtualization)
        }

        /**
         * Sets [Builder.nestedVirtualization] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nestedVirtualization] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun nestedVirtualization(nestedVirtualization: JsonField<Boolean>) = apply {
            body.nestedVirtualization(nestedVirtualization)
        }

        fun registryId(registryId: String) = apply { body.registryId(registryId) }

        /**
         * Sets [Builder.registryId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.registryId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun registryId(registryId: JsonField<String>) = apply { body.registryId(registryId) }

        /**
         * RunConfig overrides the runtime configuration taken from the Docker image. Every sandbox
         * created from the snapshot runs as the image's USER, in its WORKDIR, with its ENV beneath
         * the sandbox's own env_vars; user and work_dir given here replace the image's, and
         * env_vars merge over it.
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
         * StartupCommand is what sandboxes created from the snapshot keep running in the
         * background, unless their create request sets their own. A string runs through the
         * sandbox's shell; an array is an argv. Unlike a Docker image's CMD, it runs in the
         * background alongside the sandbox rather than as its main process. Anyone who can read the
         * snapshot sees it, so pass credentials in run_config.env_vars, not on its command line.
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
         * Returns an immutable instance of [SnapshotCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .dockerImage()
         * .fsCapacityBytes()
         * .name()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SnapshotCreateParams =
            SnapshotCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val dockerImage: JsonField<String>,
        private val fsCapacityBytes: JsonField<Long>,
        private val name: JsonField<String>,
        private val architecture: JsonField<Architecture>,
        private val description: JsonField<String>,
        private val labels: JsonField<Labels>,
        private val nestedVirtualization: JsonField<Boolean>,
        private val registryId: JsonField<String>,
        private val runConfig: JsonField<RunConfig>,
        private val startupCommand: JsonField<StartupCommand>,
        private val tag: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("docker_image")
            @ExcludeMissing
            dockerImage: JsonField<String> = JsonMissing.of(),
            @JsonProperty("fs_capacity_bytes")
            @ExcludeMissing
            fsCapacityBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("architecture")
            @ExcludeMissing
            architecture: JsonField<Architecture> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("labels") @ExcludeMissing labels: JsonField<Labels> = JsonMissing.of(),
            @JsonProperty("nested_virtualization")
            @ExcludeMissing
            nestedVirtualization: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("registry_id")
            @ExcludeMissing
            registryId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("run_config")
            @ExcludeMissing
            runConfig: JsonField<RunConfig> = JsonMissing.of(),
            @JsonProperty("startup_command")
            @ExcludeMissing
            startupCommand: JsonField<StartupCommand> = JsonMissing.of(),
            @JsonProperty("tag") @ExcludeMissing tag: JsonField<String> = JsonMissing.of(),
        ) : this(
            dockerImage,
            fsCapacityBytes,
            name,
            architecture,
            description,
            labels,
            nestedVirtualization,
            registryId,
            runConfig,
            startupCommand,
            tag,
            mutableMapOf(),
        )

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun dockerImage(): String = dockerImage.getRequired("docker_image")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun fsCapacityBytes(): Long = fsCapacityBytes.getRequired("fs_capacity_bytes")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.getRequired("name")

        /**
         * Architecture is the CPU architecture to build the snapshot for: amd64 (x86-64) or arm64.
         * The image must have a build for it, and sandboxes created from the snapshot run on it.
         * Omitted, the snapshot is built for the deployment's default architecture. A deployment
         * with no hosts of the architecture rejects the request.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun architecture(): Optional<Architecture> = architecture.getOptional("architecture")

        /**
         * Description says what this snapshot's image can do, so a caller can hand it to an agent
         * as a capability summary. At most 1024 characters.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * Labels seed the snapshot's labels, overriding any label of the same key derived from the
         * Docker image.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun labels(): Optional<Labels> = labels.getOptional("labels")

        /**
         * NestedVirtualization, when true, makes sandboxes created from this snapshot ask to run
         * virtual machines of their own, unless their create request says otherwise. Default false.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun nestedVirtualization(): Optional<Boolean> =
            nestedVirtualization.getOptional("nested_virtualization")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun registryId(): Optional<String> = registryId.getOptional("registry_id")

        /**
         * RunConfig overrides the runtime configuration taken from the Docker image. Every sandbox
         * created from the snapshot runs as the image's USER, in its WORKDIR, with its ENV beneath
         * the sandbox's own env_vars; user and work_dir given here replace the image's, and
         * env_vars merge over it.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun runConfig(): Optional<RunConfig> = runConfig.getOptional("run_config")

        /**
         * StartupCommand is what sandboxes created from the snapshot keep running in the
         * background, unless their create request sets their own. A string runs through the
         * sandbox's shell; an array is an argv. Unlike a Docker image's CMD, it runs in the
         * background alongside the sandbox rather than as its main process. Anyone who can read the
         * snapshot sees it, so pass credentials in run_config.env_vars, not on its command line.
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
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [architecture].
         *
         * Unlike [architecture], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("architecture")
        @ExcludeMissing
        fun _architecture(): JsonField<Architecture> = architecture

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [labels].
         *
         * Unlike [labels], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("labels") @ExcludeMissing fun _labels(): JsonField<Labels> = labels

        /**
         * Returns the raw JSON value of [nestedVirtualization].
         *
         * Unlike [nestedVirtualization], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("nested_virtualization")
        @ExcludeMissing
        fun _nestedVirtualization(): JsonField<Boolean> = nestedVirtualization

        /**
         * Returns the raw JSON value of [registryId].
         *
         * Unlike [registryId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("registry_id")
        @ExcludeMissing
        fun _registryId(): JsonField<String> = registryId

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
             * .dockerImage()
             * .fsCapacityBytes()
             * .name()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var dockerImage: JsonField<String>? = null
            private var fsCapacityBytes: JsonField<Long>? = null
            private var name: JsonField<String>? = null
            private var architecture: JsonField<Architecture> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var labels: JsonField<Labels> = JsonMissing.of()
            private var nestedVirtualization: JsonField<Boolean> = JsonMissing.of()
            private var registryId: JsonField<String> = JsonMissing.of()
            private var runConfig: JsonField<RunConfig> = JsonMissing.of()
            private var startupCommand: JsonField<StartupCommand> = JsonMissing.of()
            private var tag: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                dockerImage = body.dockerImage
                fsCapacityBytes = body.fsCapacityBytes
                name = body.name
                architecture = body.architecture
                description = body.description
                labels = body.labels
                nestedVirtualization = body.nestedVirtualization
                registryId = body.registryId
                runConfig = body.runConfig
                startupCommand = body.startupCommand
                tag = body.tag
                additionalProperties = body.additionalProperties.toMutableMap()
            }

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

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * Architecture is the CPU architecture to build the snapshot for: amd64 (x86-64) or
             * arm64. The image must have a build for it, and sandboxes created from the snapshot
             * run on it. Omitted, the snapshot is built for the deployment's default architecture.
             * A deployment with no hosts of the architecture rejects the request.
             */
            fun architecture(architecture: Architecture) = architecture(JsonField.of(architecture))

            /**
             * Sets [Builder.architecture] to an arbitrary JSON value.
             *
             * You should usually call [Builder.architecture] with a well-typed [Architecture] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun architecture(architecture: JsonField<Architecture>) = apply {
                this.architecture = architecture
            }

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

            /**
             * Labels seed the snapshot's labels, overriding any label of the same key derived from
             * the Docker image.
             */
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
             * NestedVirtualization, when true, makes sandboxes created from this snapshot ask to
             * run virtual machines of their own, unless their create request says otherwise.
             * Default false.
             */
            fun nestedVirtualization(nestedVirtualization: Boolean) =
                nestedVirtualization(JsonField.of(nestedVirtualization))

            /**
             * Sets [Builder.nestedVirtualization] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nestedVirtualization] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun nestedVirtualization(nestedVirtualization: JsonField<Boolean>) = apply {
                this.nestedVirtualization = nestedVirtualization
            }

            fun registryId(registryId: String) = registryId(JsonField.of(registryId))

            /**
             * Sets [Builder.registryId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.registryId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun registryId(registryId: JsonField<String>) = apply { this.registryId = registryId }

            /**
             * RunConfig overrides the runtime configuration taken from the Docker image. Every
             * sandbox created from the snapshot runs as the image's USER, in its WORKDIR, with its
             * ENV beneath the sandbox's own env_vars; user and work_dir given here replace the
             * image's, and env_vars merge over it.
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
             * StartupCommand is what sandboxes created from the snapshot keep running in the
             * background, unless their create request sets their own. A string runs through the
             * sandbox's shell; an array is an argv. Unlike a Docker image's CMD, it runs in the
             * background alongside the sandbox rather than as its main process. Anyone who can read
             * the snapshot sees it, so pass credentials in run_config.env_vars, not on its command
             * line.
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
             * .dockerImage()
             * .fsCapacityBytes()
             * .name()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("dockerImage", dockerImage),
                    checkRequired("fsCapacityBytes", fsCapacityBytes),
                    checkRequired("name", name),
                    architecture,
                    description,
                    labels,
                    nestedVirtualization,
                    registryId,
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

            dockerImage()
            fsCapacityBytes()
            name()
            architecture().ifPresent { it.validate() }
            description()
            labels().ifPresent { it.validate() }
            nestedVirtualization()
            registryId()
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
            (if (dockerImage.asKnown().isPresent) 1 else 0) +
                (if (fsCapacityBytes.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (architecture.asKnown().getOrNull()?.validity() ?: 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (labels.asKnown().getOrNull()?.validity() ?: 0) +
                (if (nestedVirtualization.asKnown().isPresent) 1 else 0) +
                (if (registryId.asKnown().isPresent) 1 else 0) +
                (runConfig.asKnown().getOrNull()?.validity() ?: 0) +
                (startupCommand.asKnown().getOrNull()?.validity() ?: 0) +
                (if (tag.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                dockerImage == other.dockerImage &&
                fsCapacityBytes == other.fsCapacityBytes &&
                name == other.name &&
                architecture == other.architecture &&
                description == other.description &&
                labels == other.labels &&
                nestedVirtualization == other.nestedVirtualization &&
                registryId == other.registryId &&
                runConfig == other.runConfig &&
                startupCommand == other.startupCommand &&
                tag == other.tag &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                dockerImage,
                fsCapacityBytes,
                name,
                architecture,
                description,
                labels,
                nestedVirtualization,
                registryId,
                runConfig,
                startupCommand,
                tag,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{dockerImage=$dockerImage, fsCapacityBytes=$fsCapacityBytes, name=$name, architecture=$architecture, description=$description, labels=$labels, nestedVirtualization=$nestedVirtualization, registryId=$registryId, runConfig=$runConfig, startupCommand=$startupCommand, tag=$tag, additionalProperties=$additionalProperties}"
    }

    /**
     * Architecture is the CPU architecture to build the snapshot for: amd64 (x86-64) or arm64. The
     * image must have a build for it, and sandboxes created from the snapshot run on it. Omitted,
     * the snapshot is built for the deployment's default architecture. A deployment with no hosts
     * of the architecture rejects the request.
     */
    class Architecture @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val AMD64 = of("amd64")

            @JvmField val ARM64 = of("arm64")

            @JvmStatic fun of(value: String) = Architecture(JsonField.of(value))
        }

        /** An enum containing [Architecture]'s known values. */
        enum class Known {
            AMD64,
            ARM64,
        }

        /**
         * An enum containing [Architecture]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Architecture] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AMD64,
            ARM64,
            /**
             * An enum member indicating that [Architecture] was instantiated with an unknown value.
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
                AMD64 -> Value.AMD64
                ARM64 -> Value.ARM64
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
                AMD64 -> Known.AMD64
                ARM64 -> Known.ARM64
                else -> throw LangChainInvalidDataException("Unknown Architecture: $value")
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
        fun validate(): Architecture = apply {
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

            return other is Architecture && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Labels seed the snapshot's labels, overriding any label of the same key derived from the
     * Docker image.
     */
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
     * RunConfig overrides the runtime configuration taken from the Docker image. Every sandbox
     * created from the snapshot runs as the image's USER, in its WORKDIR, with its ENV beneath the
     * sandbox's own env_vars; user and work_dir given here replace the image's, and env_vars merge
     * over it.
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
     * StartupCommand is what sandboxes created from the snapshot keep running in the background,
     * unless their create request sets their own. A string runs through the sandbox's shell; an
     * array is an argv. Unlike a Docker image's CMD, it runs in the background alongside the
     * sandbox rather than as its main process. Anyone who can read the snapshot sees it, so pass
     * credentials in run_config.env_vars, not on its command line.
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

        return other is SnapshotCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SnapshotCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
