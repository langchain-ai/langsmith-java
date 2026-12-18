// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes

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
import com.langchain.smith.core.allMaxBy
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.getOrThrow
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SnapshotResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val architecture: JsonField<Architecture>,
    private val createdAt: JsonField<String>,
    private val createdBy: JsonField<String>,
    private val description: JsonField<String>,
    private val dockerImage: JsonField<String>,
    private val fsCapacityBytes: JsonField<Long>,
    private val fsUsedBytes: JsonField<Long>,
    private val imageDigest: JsonField<String>,
    private val included: JsonField<List<Included>>,
    private val labels: JsonField<Labels>,
    private val memorySnapshotSizeBytes: JsonField<Long>,
    private val mountConfig: JsonField<SandboxMountConfig>,
    private val name: JsonField<String>,
    private val nestedVirtualization: JsonField<Boolean>,
    private val proxyConfig: JsonField<ProxyConfig>,
    private val registryId: JsonField<String>,
    private val runConfig: JsonField<RunConfig>,
    private val sourceSandboxId: JsonField<String>,
    private val startupCommand: JsonField<StartupCommand>,
    private val status: JsonField<String>,
    private val statusMessage: JsonField<String>,
    private val tags: JsonField<List<String>>,
    private val updatedAt: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("architecture")
        @ExcludeMissing
        architecture: JsonField<Architecture> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_by") @ExcludeMissing createdBy: JsonField<String> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("docker_image")
        @ExcludeMissing
        dockerImage: JsonField<String> = JsonMissing.of(),
        @JsonProperty("fs_capacity_bytes")
        @ExcludeMissing
        fsCapacityBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("fs_used_bytes")
        @ExcludeMissing
        fsUsedBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("image_digest")
        @ExcludeMissing
        imageDigest: JsonField<String> = JsonMissing.of(),
        @JsonProperty("included")
        @ExcludeMissing
        included: JsonField<List<Included>> = JsonMissing.of(),
        @JsonProperty("labels") @ExcludeMissing labels: JsonField<Labels> = JsonMissing.of(),
        @JsonProperty("memory_snapshot_size_bytes")
        @ExcludeMissing
        memorySnapshotSizeBytes: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("mount_config")
        @ExcludeMissing
        mountConfig: JsonField<SandboxMountConfig> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("nested_virtualization")
        @ExcludeMissing
        nestedVirtualization: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("proxy_config")
        @ExcludeMissing
        proxyConfig: JsonField<ProxyConfig> = JsonMissing.of(),
        @JsonProperty("registry_id")
        @ExcludeMissing
        registryId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("run_config")
        @ExcludeMissing
        runConfig: JsonField<RunConfig> = JsonMissing.of(),
        @JsonProperty("source_sandbox_id")
        @ExcludeMissing
        sourceSandboxId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("startup_command")
        @ExcludeMissing
        startupCommand: JsonField<StartupCommand> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status_message")
        @ExcludeMissing
        statusMessage: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tags") @ExcludeMissing tags: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        architecture,
        createdAt,
        createdBy,
        description,
        dockerImage,
        fsCapacityBytes,
        fsUsedBytes,
        imageDigest,
        included,
        labels,
        memorySnapshotSizeBytes,
        mountConfig,
        name,
        nestedVirtualization,
        proxyConfig,
        registryId,
        runConfig,
        sourceSandboxId,
        startupCommand,
        status,
        statusMessage,
        tags,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * Architecture is the CPU architecture the snapshot is built for, which sandboxes created from
     * it run on. A snapshot captured from a sandbox takes that sandbox's. Absent on snapshots that
     * predate recording it.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun architecture(): Optional<Architecture> = architecture.getOptional("architecture")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<String> = createdAt.getOptional("created_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<String> = createdBy.getOptional("created_by")

    /**
     * Description says what this snapshot's image can do, so a caller can hand it to an agent as a
     * capability summary.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = description.getOptional("description")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dockerImage(): Optional<String> = dockerImage.getOptional("docker_image")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fsCapacityBytes(): Optional<Long> = fsCapacityBytes.getOptional("fs_capacity_bytes")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fsUsedBytes(): Optional<Long> = fsUsedBytes.getOptional("fs_used_bytes")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun imageDigest(): Optional<String> = imageDigest.getOptional("image_digest")

    /**
     * The settings this snapshot carries, in include terms: sandboxes created from it start with
     * each one their create request leaves unset. Env var values are never returned.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun included(): Optional<List<Included>> = included.getOptional("included")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun labels(): Optional<Labels> = labels.getOptional("labels")

    /**
     * MemorySnapshotSizeBytes is non-nil iff the snapshot holds VM memory state it can still
     * restore: it was captured with include_memory, and the memory has not expired. Memory expires
     * 7 days after capture and is then deleted, and sandboxes created from the snapshot cold-boot;
     * nil means rootfs only.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun memorySnapshotSizeBytes(): Optional<Long> =
        memorySnapshotSizeBytes.getOptional("memory_snapshot_size_bytes")

    /**
     * The mount_config sandboxes created from this snapshot start with when their create request
     * has none, with secret values redacted. Present only on snapshots captured with include
     * "mounts" or "all" from a sandbox that had mounts.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mountConfig(): Optional<SandboxMountConfig> = mountConfig.getOptional("mount_config")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * NestedVirtualization reports whether sandboxes created from this snapshot ask to run virtual
     * machines of their own when their create request leaves it unset. A snapshot captured from a
     * sandbox takes that sandbox's setting.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nestedVirtualization(): Optional<Boolean> =
        nestedVirtualization.getOptional("nested_virtualization")

    /**
     * The proxy_config sandboxes created from this snapshot start with when their create request
     * has none, with secret values redacted. Present only on snapshots captured with include
     * "proxy_config" or "all".
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun proxyConfig(): Optional<ProxyConfig> = proxyConfig.getOptional("proxy_config")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun registryId(): Optional<String> = registryId.getOptional("registry_id")

    /**
     * RunConfig is what sandboxes from this snapshot boot with. Absent on snapshots built before it
     * was recorded, which run as root with their own env.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun runConfig(): Optional<RunConfig> = runConfig.getOptional("run_config")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sourceSandboxId(): Optional<String> = sourceSandboxId.getOptional("source_sandbox_id")

    /**
     * StartupCommand is what sandboxes from this snapshot keep running in the background, unless
     * their create request sets their own. Absent when it carries none.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startupCommand(): Optional<StartupCommand> = startupCommand.getOptional("startup_command")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun status(): Optional<String> = status.getOptional("status")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun statusMessage(): Optional<String> = statusMessage.getOptional("status_message")

    /**
     * Tags currently resolving to this snapshot, under Name. A snapshot with no tags is dangling —
     * addressable only by id.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tags(): Optional<List<String>> = tags.getOptional("tags")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<String> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [architecture].
     *
     * Unlike [architecture], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("architecture")
    @ExcludeMissing
    fun _architecture(): JsonField<Architecture> = architecture

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<String> = createdAt

    /**
     * Returns the raw JSON value of [createdBy].
     *
     * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by") @ExcludeMissing fun _createdBy(): JsonField<String> = createdBy

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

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
     * Unlike [fsCapacityBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fs_capacity_bytes")
    @ExcludeMissing
    fun _fsCapacityBytes(): JsonField<Long> = fsCapacityBytes

    /**
     * Returns the raw JSON value of [fsUsedBytes].
     *
     * Unlike [fsUsedBytes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fs_used_bytes") @ExcludeMissing fun _fsUsedBytes(): JsonField<Long> = fsUsedBytes

    /**
     * Returns the raw JSON value of [imageDigest].
     *
     * Unlike [imageDigest], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("image_digest")
    @ExcludeMissing
    fun _imageDigest(): JsonField<String> = imageDigest

    /**
     * Returns the raw JSON value of [included].
     *
     * Unlike [included], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("included") @ExcludeMissing fun _included(): JsonField<List<Included>> = included

    /**
     * Returns the raw JSON value of [labels].
     *
     * Unlike [labels], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("labels") @ExcludeMissing fun _labels(): JsonField<Labels> = labels

    /**
     * Returns the raw JSON value of [memorySnapshotSizeBytes].
     *
     * Unlike [memorySnapshotSizeBytes], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("memory_snapshot_size_bytes")
    @ExcludeMissing
    fun _memorySnapshotSizeBytes(): JsonField<Long> = memorySnapshotSizeBytes

    /**
     * Returns the raw JSON value of [mountConfig].
     *
     * Unlike [mountConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mount_config")
    @ExcludeMissing
    fun _mountConfig(): JsonField<SandboxMountConfig> = mountConfig

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [nestedVirtualization].
     *
     * Unlike [nestedVirtualization], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("nested_virtualization")
    @ExcludeMissing
    fun _nestedVirtualization(): JsonField<Boolean> = nestedVirtualization

    /**
     * Returns the raw JSON value of [proxyConfig].
     *
     * Unlike [proxyConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("proxy_config")
    @ExcludeMissing
    fun _proxyConfig(): JsonField<ProxyConfig> = proxyConfig

    /**
     * Returns the raw JSON value of [registryId].
     *
     * Unlike [registryId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("registry_id") @ExcludeMissing fun _registryId(): JsonField<String> = registryId

    /**
     * Returns the raw JSON value of [runConfig].
     *
     * Unlike [runConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("run_config") @ExcludeMissing fun _runConfig(): JsonField<RunConfig> = runConfig

    /**
     * Returns the raw JSON value of [sourceSandboxId].
     *
     * Unlike [sourceSandboxId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source_sandbox_id")
    @ExcludeMissing
    fun _sourceSandboxId(): JsonField<String> = sourceSandboxId

    /**
     * Returns the raw JSON value of [startupCommand].
     *
     * Unlike [startupCommand], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("startup_command")
    @ExcludeMissing
    fun _startupCommand(): JsonField<StartupCommand> = startupCommand

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

    /**
     * Returns the raw JSON value of [statusMessage].
     *
     * Unlike [statusMessage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status_message")
    @ExcludeMissing
    fun _statusMessage(): JsonField<String> = statusMessage

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<List<String>> = tags

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<String> = updatedAt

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

        /** Returns a mutable builder for constructing an instance of [SnapshotResponse]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SnapshotResponse]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var architecture: JsonField<Architecture> = JsonMissing.of()
        private var createdAt: JsonField<String> = JsonMissing.of()
        private var createdBy: JsonField<String> = JsonMissing.of()
        private var description: JsonField<String> = JsonMissing.of()
        private var dockerImage: JsonField<String> = JsonMissing.of()
        private var fsCapacityBytes: JsonField<Long> = JsonMissing.of()
        private var fsUsedBytes: JsonField<Long> = JsonMissing.of()
        private var imageDigest: JsonField<String> = JsonMissing.of()
        private var included: JsonField<MutableList<Included>>? = null
        private var labels: JsonField<Labels> = JsonMissing.of()
        private var memorySnapshotSizeBytes: JsonField<Long> = JsonMissing.of()
        private var mountConfig: JsonField<SandboxMountConfig> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var nestedVirtualization: JsonField<Boolean> = JsonMissing.of()
        private var proxyConfig: JsonField<ProxyConfig> = JsonMissing.of()
        private var registryId: JsonField<String> = JsonMissing.of()
        private var runConfig: JsonField<RunConfig> = JsonMissing.of()
        private var sourceSandboxId: JsonField<String> = JsonMissing.of()
        private var startupCommand: JsonField<StartupCommand> = JsonMissing.of()
        private var status: JsonField<String> = JsonMissing.of()
        private var statusMessage: JsonField<String> = JsonMissing.of()
        private var tags: JsonField<MutableList<String>>? = null
        private var updatedAt: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(snapshotResponse: SnapshotResponse) = apply {
            id = snapshotResponse.id
            architecture = snapshotResponse.architecture
            createdAt = snapshotResponse.createdAt
            createdBy = snapshotResponse.createdBy
            description = snapshotResponse.description
            dockerImage = snapshotResponse.dockerImage
            fsCapacityBytes = snapshotResponse.fsCapacityBytes
            fsUsedBytes = snapshotResponse.fsUsedBytes
            imageDigest = snapshotResponse.imageDigest
            included = snapshotResponse.included.map { it.toMutableList() }
            labels = snapshotResponse.labels
            memorySnapshotSizeBytes = snapshotResponse.memorySnapshotSizeBytes
            mountConfig = snapshotResponse.mountConfig
            name = snapshotResponse.name
            nestedVirtualization = snapshotResponse.nestedVirtualization
            proxyConfig = snapshotResponse.proxyConfig
            registryId = snapshotResponse.registryId
            runConfig = snapshotResponse.runConfig
            sourceSandboxId = snapshotResponse.sourceSandboxId
            startupCommand = snapshotResponse.startupCommand
            status = snapshotResponse.status
            statusMessage = snapshotResponse.statusMessage
            tags = snapshotResponse.tags.map { it.toMutableList() }
            updatedAt = snapshotResponse.updatedAt
            additionalProperties = snapshotResponse.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * Architecture is the CPU architecture the snapshot is built for, which sandboxes created
         * from it run on. A snapshot captured from a sandbox takes that sandbox's. Absent on
         * snapshots that predate recording it.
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

        fun createdAt(createdAt: String) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdAt(createdAt: JsonField<String>) = apply { this.createdAt = createdAt }

        fun createdBy(createdBy: String) = createdBy(JsonField.of(createdBy))

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdBy(createdBy: JsonField<String>) = apply { this.createdBy = createdBy }

        /**
         * Description says what this snapshot's image can do, so a caller can hand it to an agent
         * as a capability summary.
         */
        fun description(description: String) = description(JsonField.of(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        fun dockerImage(dockerImage: String) = dockerImage(JsonField.of(dockerImage))

        /**
         * Sets [Builder.dockerImage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dockerImage] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dockerImage(dockerImage: JsonField<String>) = apply { this.dockerImage = dockerImage }

        fun fsCapacityBytes(fsCapacityBytes: Long) = fsCapacityBytes(JsonField.of(fsCapacityBytes))

        /**
         * Sets [Builder.fsCapacityBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fsCapacityBytes] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fsCapacityBytes(fsCapacityBytes: JsonField<Long>) = apply {
            this.fsCapacityBytes = fsCapacityBytes
        }

        fun fsUsedBytes(fsUsedBytes: Long) = fsUsedBytes(JsonField.of(fsUsedBytes))

        /**
         * Sets [Builder.fsUsedBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fsUsedBytes] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fsUsedBytes(fsUsedBytes: JsonField<Long>) = apply { this.fsUsedBytes = fsUsedBytes }

        fun imageDigest(imageDigest: String) = imageDigest(JsonField.of(imageDigest))

        /**
         * Sets [Builder.imageDigest] to an arbitrary JSON value.
         *
         * You should usually call [Builder.imageDigest] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun imageDigest(imageDigest: JsonField<String>) = apply { this.imageDigest = imageDigest }

        /**
         * The settings this snapshot carries, in include terms: sandboxes created from it start
         * with each one their create request leaves unset. Env var values are never returned.
         */
        fun included(included: List<Included>) = included(JsonField.of(included))

        /**
         * Sets [Builder.included] to an arbitrary JSON value.
         *
         * You should usually call [Builder.included] with a well-typed `List<Included>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun included(included: JsonField<List<Included>>) = apply {
            this.included = included.map { it.toMutableList() }
        }

        /**
         * Adds a single [Included] to [Builder.included].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addIncluded(included: Included) = apply {
            this.included =
                (this.included ?: JsonField.of(mutableListOf())).also {
                    checkKnown("included", it).add(included)
                }
        }

        fun labels(labels: Labels) = labels(JsonField.of(labels))

        /**
         * Sets [Builder.labels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.labels] with a well-typed [Labels] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun labels(labels: JsonField<Labels>) = apply { this.labels = labels }

        /**
         * MemorySnapshotSizeBytes is non-nil iff the snapshot holds VM memory state it can still
         * restore: it was captured with include_memory, and the memory has not expired. Memory
         * expires 7 days after capture and is then deleted, and sandboxes created from the snapshot
         * cold-boot; nil means rootfs only.
         */
        fun memorySnapshotSizeBytes(memorySnapshotSizeBytes: Long) =
            memorySnapshotSizeBytes(JsonField.of(memorySnapshotSizeBytes))

        /**
         * Sets [Builder.memorySnapshotSizeBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.memorySnapshotSizeBytes] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun memorySnapshotSizeBytes(memorySnapshotSizeBytes: JsonField<Long>) = apply {
            this.memorySnapshotSizeBytes = memorySnapshotSizeBytes
        }

        /**
         * The mount_config sandboxes created from this snapshot start with when their create
         * request has none, with secret values redacted. Present only on snapshots captured with
         * include "mounts" or "all" from a sandbox that had mounts.
         */
        fun mountConfig(mountConfig: SandboxMountConfig) = mountConfig(JsonField.of(mountConfig))

        /**
         * Sets [Builder.mountConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mountConfig] with a well-typed [SandboxMountConfig]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun mountConfig(mountConfig: JsonField<SandboxMountConfig>) = apply {
            this.mountConfig = mountConfig
        }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * NestedVirtualization reports whether sandboxes created from this snapshot ask to run
         * virtual machines of their own when their create request leaves it unset. A snapshot
         * captured from a sandbox takes that sandbox's setting.
         */
        fun nestedVirtualization(nestedVirtualization: Boolean) =
            nestedVirtualization(JsonField.of(nestedVirtualization))

        /**
         * Sets [Builder.nestedVirtualization] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nestedVirtualization] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun nestedVirtualization(nestedVirtualization: JsonField<Boolean>) = apply {
            this.nestedVirtualization = nestedVirtualization
        }

        /**
         * The proxy_config sandboxes created from this snapshot start with when their create
         * request has none, with secret values redacted. Present only on snapshots captured with
         * include "proxy_config" or "all".
         */
        fun proxyConfig(proxyConfig: ProxyConfig) = proxyConfig(JsonField.of(proxyConfig))

        /**
         * Sets [Builder.proxyConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.proxyConfig] with a well-typed [ProxyConfig] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun proxyConfig(proxyConfig: JsonField<ProxyConfig>) = apply {
            this.proxyConfig = proxyConfig
        }

        fun registryId(registryId: String) = registryId(JsonField.of(registryId))

        /**
         * Sets [Builder.registryId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.registryId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun registryId(registryId: JsonField<String>) = apply { this.registryId = registryId }

        /**
         * RunConfig is what sandboxes from this snapshot boot with. Absent on snapshots built
         * before it was recorded, which run as root with their own env.
         */
        fun runConfig(runConfig: RunConfig) = runConfig(JsonField.of(runConfig))

        /**
         * Sets [Builder.runConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.runConfig] with a well-typed [RunConfig] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun runConfig(runConfig: JsonField<RunConfig>) = apply { this.runConfig = runConfig }

        fun sourceSandboxId(sourceSandboxId: String) =
            sourceSandboxId(JsonField.of(sourceSandboxId))

        /**
         * Sets [Builder.sourceSandboxId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sourceSandboxId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sourceSandboxId(sourceSandboxId: JsonField<String>) = apply {
            this.sourceSandboxId = sourceSandboxId
        }

        /**
         * StartupCommand is what sandboxes from this snapshot keep running in the background,
         * unless their create request sets their own. Absent when it carries none.
         */
        fun startupCommand(startupCommand: StartupCommand) =
            startupCommand(JsonField.of(startupCommand))

        /**
         * Sets [Builder.startupCommand] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startupCommand] with a well-typed [StartupCommand] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startupCommand(startupCommand: JsonField<StartupCommand>) = apply {
            this.startupCommand = startupCommand
        }

        /** Alias for calling [startupCommand] with `StartupCommand.ofString(string)`. */
        fun startupCommand(string: String) = startupCommand(StartupCommand.ofString(string))

        /** Alias for calling [startupCommand] with `StartupCommand.ofStrings(strings)`. */
        fun startupCommandOfStrings(strings: List<String>) =
            startupCommand(StartupCommand.ofStrings(strings))

        fun status(status: String) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<String>) = apply { this.status = status }

        fun statusMessage(statusMessage: String) = statusMessage(JsonField.of(statusMessage))

        /**
         * Sets [Builder.statusMessage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.statusMessage] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun statusMessage(statusMessage: JsonField<String>) = apply {
            this.statusMessage = statusMessage
        }

        /**
         * Tags currently resolving to this snapshot, under Name. A snapshot with no tags is
         * dangling — addressable only by id.
         */
        fun tags(tags: List<String>) = tags(JsonField.of(tags))

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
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
            tags = (tags ?: JsonField.of(mutableListOf())).also { checkKnown("tags", it).add(tag) }
        }

        fun updatedAt(updatedAt: String) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun updatedAt(updatedAt: JsonField<String>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [SnapshotResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SnapshotResponse =
            SnapshotResponse(
                id,
                architecture,
                createdAt,
                createdBy,
                description,
                dockerImage,
                fsCapacityBytes,
                fsUsedBytes,
                imageDigest,
                (included ?: JsonMissing.of()).map { it.toImmutable() },
                labels,
                memorySnapshotSizeBytes,
                mountConfig,
                name,
                nestedVirtualization,
                proxyConfig,
                registryId,
                runConfig,
                sourceSandboxId,
                startupCommand,
                status,
                statusMessage,
                (tags ?: JsonMissing.of()).map { it.toImmutable() },
                updatedAt,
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
    fun validate(): SnapshotResponse = apply {
        if (validated) {
            return@apply
        }

        id()
        architecture().ifPresent { it.validate() }
        createdAt()
        createdBy()
        description()
        dockerImage()
        fsCapacityBytes()
        fsUsedBytes()
        imageDigest()
        included().ifPresent { it.forEach { it.validate() } }
        labels().ifPresent { it.validate() }
        memorySnapshotSizeBytes()
        mountConfig().ifPresent { it.validate() }
        name()
        nestedVirtualization()
        proxyConfig().ifPresent { it.validate() }
        registryId()
        runConfig().ifPresent { it.validate() }
        sourceSandboxId()
        startupCommand().ifPresent { it.validate() }
        status()
        statusMessage()
        tags()
        updatedAt()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (architecture.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (createdBy.asKnown().isPresent) 1 else 0) +
            (if (description.asKnown().isPresent) 1 else 0) +
            (if (dockerImage.asKnown().isPresent) 1 else 0) +
            (if (fsCapacityBytes.asKnown().isPresent) 1 else 0) +
            (if (fsUsedBytes.asKnown().isPresent) 1 else 0) +
            (if (imageDigest.asKnown().isPresent) 1 else 0) +
            (included.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (labels.asKnown().getOrNull()?.validity() ?: 0) +
            (if (memorySnapshotSizeBytes.asKnown().isPresent) 1 else 0) +
            (mountConfig.asKnown().getOrNull()?.validity() ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (nestedVirtualization.asKnown().isPresent) 1 else 0) +
            (proxyConfig.asKnown().getOrNull()?.validity() ?: 0) +
            (if (registryId.asKnown().isPresent) 1 else 0) +
            (runConfig.asKnown().getOrNull()?.validity() ?: 0) +
            (if (sourceSandboxId.asKnown().isPresent) 1 else 0) +
            (startupCommand.asKnown().getOrNull()?.validity() ?: 0) +
            (if (status.asKnown().isPresent) 1 else 0) +
            (if (statusMessage.asKnown().isPresent) 1 else 0) +
            (tags.asKnown().getOrNull()?.size ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    /**
     * Architecture is the CPU architecture the snapshot is built for, which sandboxes created from
     * it run on. A snapshot captured from a sandbox takes that sandbox's. Absent on snapshots that
     * predate recording it.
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

    class Included @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val MOUNTS = of("mounts")

            @JvmField val PROXY_CONFIG = of("proxy_config")

            @JvmField val ENV_VARS = of("env_vars")

            @JvmField val RESOURCES = of("resources")

            @JvmField val LIFECYCLE = of("lifecycle")

            @JvmField val LABELS = of("labels")

            @JvmStatic fun of(value: String) = Included(JsonField.of(value))
        }

        /** An enum containing [Included]'s known values. */
        enum class Known {
            MOUNTS,
            PROXY_CONFIG,
            ENV_VARS,
            RESOURCES,
            LIFECYCLE,
            LABELS,
        }

        /**
         * An enum containing [Included]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Included] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MOUNTS,
            PROXY_CONFIG,
            ENV_VARS,
            RESOURCES,
            LIFECYCLE,
            LABELS,
            /** An enum member indicating that [Included] was instantiated with an unknown value. */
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
                MOUNTS -> Known.MOUNTS
                PROXY_CONFIG -> Known.PROXY_CONFIG
                ENV_VARS -> Known.ENV_VARS
                RESOURCES -> Known.RESOURCES
                LIFECYCLE -> Known.LIFECYCLE
                LABELS -> Known.LABELS
                else -> throw LangChainInvalidDataException("Unknown Included: $value")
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
        fun validate(): Included = apply {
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

            return other is Included && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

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
     * RunConfig is what sandboxes from this snapshot boot with. Absent on snapshots built before it
     * was recorded, which run as root with their own env.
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
     * StartupCommand is what sandboxes from this snapshot keep running in the background, unless
     * their create request sets their own. Absent when it carries none.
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

        return other is SnapshotResponse &&
            id == other.id &&
            architecture == other.architecture &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            description == other.description &&
            dockerImage == other.dockerImage &&
            fsCapacityBytes == other.fsCapacityBytes &&
            fsUsedBytes == other.fsUsedBytes &&
            imageDigest == other.imageDigest &&
            included == other.included &&
            labels == other.labels &&
            memorySnapshotSizeBytes == other.memorySnapshotSizeBytes &&
            mountConfig == other.mountConfig &&
            name == other.name &&
            nestedVirtualization == other.nestedVirtualization &&
            proxyConfig == other.proxyConfig &&
            registryId == other.registryId &&
            runConfig == other.runConfig &&
            sourceSandboxId == other.sourceSandboxId &&
            startupCommand == other.startupCommand &&
            status == other.status &&
            statusMessage == other.statusMessage &&
            tags == other.tags &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            architecture,
            createdAt,
            createdBy,
            description,
            dockerImage,
            fsCapacityBytes,
            fsUsedBytes,
            imageDigest,
            included,
            labels,
            memorySnapshotSizeBytes,
            mountConfig,
            name,
            nestedVirtualization,
            proxyConfig,
            registryId,
            runConfig,
            sourceSandboxId,
            startupCommand,
            status,
            statusMessage,
            tags,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SnapshotResponse{id=$id, architecture=$architecture, createdAt=$createdAt, createdBy=$createdBy, description=$description, dockerImage=$dockerImage, fsCapacityBytes=$fsCapacityBytes, fsUsedBytes=$fsUsedBytes, imageDigest=$imageDigest, included=$included, labels=$labels, memorySnapshotSizeBytes=$memorySnapshotSizeBytes, mountConfig=$mountConfig, name=$name, nestedVirtualization=$nestedVirtualization, proxyConfig=$proxyConfig, registryId=$registryId, runConfig=$runConfig, sourceSandboxId=$sourceSandboxId, startupCommand=$startupCommand, status=$status, statusMessage=$statusMessage, tags=$tags, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
