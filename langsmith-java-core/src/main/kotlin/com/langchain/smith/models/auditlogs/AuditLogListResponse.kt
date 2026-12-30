// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.auditlogs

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * OCSF API Activity event (Class UID: 6003).
 *
 * This represents an API call event in the OCSF format. Reference:
 * https://schema.ocsf.io/1.7.0/classes/api_activity
 *
 * Remember to try to validate the OCSF event against the official OCSF schema validator API:
 * https://schema.ocsf.io/doc/index.html#/Tools/SchemaWeb.SchemaController.validate Or with
 * `test_ocsf_validates_against_schema()` in test_audit_logs_models.py.
 */
class AuditLogListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val activityId: JsonField<ActivityId>,
    private val activityName: JsonField<String>,
    private val actor: JsonField<Actor>,
    private val api: JsonField<Api>,
    private val categoryName: JsonField<CategoryName>,
    private val categoryUid: JsonField<CategoryUid>,
    private val className: JsonField<ClassName>,
    private val classUid: JsonField<ClassUid>,
    private val httpRequest: JsonField<HttpRequest>,
    private val httpResponse: JsonField<HttpResponse>,
    private val metadata: JsonField<Metadata>,
    private val resources: JsonField<List<Resource>>,
    private val severityId: JsonField<SeverityId>,
    private val srcEndpoint: JsonField<SrcEndpoint>,
    private val status: JsonField<String>,
    private val statusId: JsonField<StatusId>,
    private val time: JsonField<Long>,
    private val typeUid: JsonField<TypeUid>,
    private val unmapped: JsonField<Unmapped>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("activity_id")
        @ExcludeMissing
        activityId: JsonField<ActivityId> = JsonMissing.of(),
        @JsonProperty("activity_name")
        @ExcludeMissing
        activityName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("actor") @ExcludeMissing actor: JsonField<Actor> = JsonMissing.of(),
        @JsonProperty("api") @ExcludeMissing api: JsonField<Api> = JsonMissing.of(),
        @JsonProperty("category_name")
        @ExcludeMissing
        categoryName: JsonField<CategoryName> = JsonMissing.of(),
        @JsonProperty("category_uid")
        @ExcludeMissing
        categoryUid: JsonField<CategoryUid> = JsonMissing.of(),
        @JsonProperty("class_name")
        @ExcludeMissing
        className: JsonField<ClassName> = JsonMissing.of(),
        @JsonProperty("class_uid") @ExcludeMissing classUid: JsonField<ClassUid> = JsonMissing.of(),
        @JsonProperty("http_request")
        @ExcludeMissing
        httpRequest: JsonField<HttpRequest> = JsonMissing.of(),
        @JsonProperty("http_response")
        @ExcludeMissing
        httpResponse: JsonField<HttpResponse> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
        @JsonProperty("resources")
        @ExcludeMissing
        resources: JsonField<List<Resource>> = JsonMissing.of(),
        @JsonProperty("severity_id")
        @ExcludeMissing
        severityId: JsonField<SeverityId> = JsonMissing.of(),
        @JsonProperty("src_endpoint")
        @ExcludeMissing
        srcEndpoint: JsonField<SrcEndpoint> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status_id") @ExcludeMissing statusId: JsonField<StatusId> = JsonMissing.of(),
        @JsonProperty("time") @ExcludeMissing time: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type_uid") @ExcludeMissing typeUid: JsonField<TypeUid> = JsonMissing.of(),
        @JsonProperty("unmapped") @ExcludeMissing unmapped: JsonField<Unmapped> = JsonMissing.of(),
    ) : this(
        activityId,
        activityName,
        actor,
        api,
        categoryName,
        categoryUid,
        className,
        classUid,
        httpRequest,
        httpResponse,
        metadata,
        resources,
        severityId,
        srcEndpoint,
        status,
        statusId,
        time,
        typeUid,
        unmapped,
        mutableMapOf(),
    )

    /**
     * Activity types for API Activity class.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun activityId(): ActivityId = activityId.getRequired("activity_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun activityName(): String = activityName.getRequired("activity_name")

    /**
     * OCSF actor object.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun actor(): Actor = actor.getRequired("actor")

    /**
     * OCSF API details object.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun api(): Api = api.getRequired("api")

    /**
     * OCSF category names.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun categoryName(): CategoryName = categoryName.getRequired("category_name")

    /**
     * OCSF category UIDs.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun categoryUid(): CategoryUid = categoryUid.getRequired("category_uid")

    /**
     * OCSF class names.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun className(): ClassName = className.getRequired("class_name")

    /**
     * OCSF class UIDs.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun classUid(): ClassUid = classUid.getRequired("class_uid")

    /**
     * OCSF HTTP request object.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun httpRequest(): HttpRequest = httpRequest.getRequired("http_request")

    /**
     * OCSF HTTP response object.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun httpResponse(): HttpResponse = httpResponse.getRequired("http_response")

    /**
     * OCSF event metadata.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun metadata(): Metadata = metadata.getRequired("metadata")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun resources(): List<Resource> = resources.getRequired("resources")

    /**
     * Severity levels for OCSF events.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun severityId(): SeverityId = severityId.getRequired("severity_id")

    /**
     * OCSF network endpoint object.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun srcEndpoint(): SrcEndpoint = srcEndpoint.getRequired("src_endpoint")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): String = status.getRequired("status")

    /**
     * Status values for OCSF events.
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun statusId(): StatusId = statusId.getRequired("status_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun time(): Long = time.getRequired("time")

    /**
     * OCSF type UIDs for API Activity (class_uid * 100 + activity_id).
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun typeUid(): TypeUid = typeUid.getRequired("type_uid")

    /**
     * OCSF unmapped attribute for source-specific data.
     *
     * Reference: https://schema.ocsf.io/1.7.0/classes/base_event
     *
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun unmapped(): Unmapped = unmapped.getRequired("unmapped")

    /**
     * Returns the raw JSON value of [activityId].
     *
     * Unlike [activityId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("activity_id")
    @ExcludeMissing
    fun _activityId(): JsonField<ActivityId> = activityId

    /**
     * Returns the raw JSON value of [activityName].
     *
     * Unlike [activityName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("activity_name")
    @ExcludeMissing
    fun _activityName(): JsonField<String> = activityName

    /**
     * Returns the raw JSON value of [actor].
     *
     * Unlike [actor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("actor") @ExcludeMissing fun _actor(): JsonField<Actor> = actor

    /**
     * Returns the raw JSON value of [api].
     *
     * Unlike [api], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("api") @ExcludeMissing fun _api(): JsonField<Api> = api

    /**
     * Returns the raw JSON value of [categoryName].
     *
     * Unlike [categoryName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("category_name")
    @ExcludeMissing
    fun _categoryName(): JsonField<CategoryName> = categoryName

    /**
     * Returns the raw JSON value of [categoryUid].
     *
     * Unlike [categoryUid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("category_uid")
    @ExcludeMissing
    fun _categoryUid(): JsonField<CategoryUid> = categoryUid

    /**
     * Returns the raw JSON value of [className].
     *
     * Unlike [className], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("class_name") @ExcludeMissing fun _className(): JsonField<ClassName> = className

    /**
     * Returns the raw JSON value of [classUid].
     *
     * Unlike [classUid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("class_uid") @ExcludeMissing fun _classUid(): JsonField<ClassUid> = classUid

    /**
     * Returns the raw JSON value of [httpRequest].
     *
     * Unlike [httpRequest], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("http_request")
    @ExcludeMissing
    fun _httpRequest(): JsonField<HttpRequest> = httpRequest

    /**
     * Returns the raw JSON value of [httpResponse].
     *
     * Unlike [httpResponse], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("http_response")
    @ExcludeMissing
    fun _httpResponse(): JsonField<HttpResponse> = httpResponse

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

    /**
     * Returns the raw JSON value of [resources].
     *
     * Unlike [resources], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resources")
    @ExcludeMissing
    fun _resources(): JsonField<List<Resource>> = resources

    /**
     * Returns the raw JSON value of [severityId].
     *
     * Unlike [severityId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("severity_id")
    @ExcludeMissing
    fun _severityId(): JsonField<SeverityId> = severityId

    /**
     * Returns the raw JSON value of [srcEndpoint].
     *
     * Unlike [srcEndpoint], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("src_endpoint")
    @ExcludeMissing
    fun _srcEndpoint(): JsonField<SrcEndpoint> = srcEndpoint

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<String> = status

    /**
     * Returns the raw JSON value of [statusId].
     *
     * Unlike [statusId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status_id") @ExcludeMissing fun _statusId(): JsonField<StatusId> = statusId

    /**
     * Returns the raw JSON value of [time].
     *
     * Unlike [time], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("time") @ExcludeMissing fun _time(): JsonField<Long> = time

    /**
     * Returns the raw JSON value of [typeUid].
     *
     * Unlike [typeUid], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type_uid") @ExcludeMissing fun _typeUid(): JsonField<TypeUid> = typeUid

    /**
     * Returns the raw JSON value of [unmapped].
     *
     * Unlike [unmapped], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("unmapped") @ExcludeMissing fun _unmapped(): JsonField<Unmapped> = unmapped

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
         * Returns a mutable builder for constructing an instance of [AuditLogListResponse].
         *
         * The following fields are required:
         * ```java
         * .activityId()
         * .activityName()
         * .actor()
         * .api()
         * .categoryName()
         * .categoryUid()
         * .className()
         * .classUid()
         * .httpRequest()
         * .httpResponse()
         * .metadata()
         * .resources()
         * .severityId()
         * .srcEndpoint()
         * .status()
         * .statusId()
         * .time()
         * .typeUid()
         * .unmapped()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AuditLogListResponse]. */
    class Builder internal constructor() {

        private var activityId: JsonField<ActivityId>? = null
        private var activityName: JsonField<String>? = null
        private var actor: JsonField<Actor>? = null
        private var api: JsonField<Api>? = null
        private var categoryName: JsonField<CategoryName>? = null
        private var categoryUid: JsonField<CategoryUid>? = null
        private var className: JsonField<ClassName>? = null
        private var classUid: JsonField<ClassUid>? = null
        private var httpRequest: JsonField<HttpRequest>? = null
        private var httpResponse: JsonField<HttpResponse>? = null
        private var metadata: JsonField<Metadata>? = null
        private var resources: JsonField<MutableList<Resource>>? = null
        private var severityId: JsonField<SeverityId>? = null
        private var srcEndpoint: JsonField<SrcEndpoint>? = null
        private var status: JsonField<String>? = null
        private var statusId: JsonField<StatusId>? = null
        private var time: JsonField<Long>? = null
        private var typeUid: JsonField<TypeUid>? = null
        private var unmapped: JsonField<Unmapped>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(auditLogListResponse: AuditLogListResponse) = apply {
            activityId = auditLogListResponse.activityId
            activityName = auditLogListResponse.activityName
            actor = auditLogListResponse.actor
            api = auditLogListResponse.api
            categoryName = auditLogListResponse.categoryName
            categoryUid = auditLogListResponse.categoryUid
            className = auditLogListResponse.className
            classUid = auditLogListResponse.classUid
            httpRequest = auditLogListResponse.httpRequest
            httpResponse = auditLogListResponse.httpResponse
            metadata = auditLogListResponse.metadata
            resources = auditLogListResponse.resources.map { it.toMutableList() }
            severityId = auditLogListResponse.severityId
            srcEndpoint = auditLogListResponse.srcEndpoint
            status = auditLogListResponse.status
            statusId = auditLogListResponse.statusId
            time = auditLogListResponse.time
            typeUid = auditLogListResponse.typeUid
            unmapped = auditLogListResponse.unmapped
            additionalProperties = auditLogListResponse.additionalProperties.toMutableMap()
        }

        /** Activity types for API Activity class. */
        fun activityId(activityId: ActivityId) = activityId(JsonField.of(activityId))

        /**
         * Sets [Builder.activityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.activityId] with a well-typed [ActivityId] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun activityId(activityId: JsonField<ActivityId>) = apply { this.activityId = activityId }

        fun activityName(activityName: String) = activityName(JsonField.of(activityName))

        /**
         * Sets [Builder.activityName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.activityName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun activityName(activityName: JsonField<String>) = apply {
            this.activityName = activityName
        }

        /** OCSF actor object. */
        fun actor(actor: Actor) = actor(JsonField.of(actor))

        /**
         * Sets [Builder.actor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.actor] with a well-typed [Actor] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun actor(actor: JsonField<Actor>) = apply { this.actor = actor }

        /** OCSF API details object. */
        fun api(api: Api) = api(JsonField.of(api))

        /**
         * Sets [Builder.api] to an arbitrary JSON value.
         *
         * You should usually call [Builder.api] with a well-typed [Api] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun api(api: JsonField<Api>) = apply { this.api = api }

        /** OCSF category names. */
        fun categoryName(categoryName: CategoryName) = categoryName(JsonField.of(categoryName))

        /**
         * Sets [Builder.categoryName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.categoryName] with a well-typed [CategoryName] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun categoryName(categoryName: JsonField<CategoryName>) = apply {
            this.categoryName = categoryName
        }

        /** OCSF category UIDs. */
        fun categoryUid(categoryUid: CategoryUid) = categoryUid(JsonField.of(categoryUid))

        /**
         * Sets [Builder.categoryUid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.categoryUid] with a well-typed [CategoryUid] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun categoryUid(categoryUid: JsonField<CategoryUid>) = apply {
            this.categoryUid = categoryUid
        }

        /** OCSF class names. */
        fun className(className: ClassName) = className(JsonField.of(className))

        /**
         * Sets [Builder.className] to an arbitrary JSON value.
         *
         * You should usually call [Builder.className] with a well-typed [ClassName] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun className(className: JsonField<ClassName>) = apply { this.className = className }

        /** OCSF class UIDs. */
        fun classUid(classUid: ClassUid) = classUid(JsonField.of(classUid))

        /**
         * Sets [Builder.classUid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.classUid] with a well-typed [ClassUid] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun classUid(classUid: JsonField<ClassUid>) = apply { this.classUid = classUid }

        /** OCSF HTTP request object. */
        fun httpRequest(httpRequest: HttpRequest) = httpRequest(JsonField.of(httpRequest))

        /**
         * Sets [Builder.httpRequest] to an arbitrary JSON value.
         *
         * You should usually call [Builder.httpRequest] with a well-typed [HttpRequest] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun httpRequest(httpRequest: JsonField<HttpRequest>) = apply {
            this.httpRequest = httpRequest
        }

        /** OCSF HTTP response object. */
        fun httpResponse(httpResponse: HttpResponse) = httpResponse(JsonField.of(httpResponse))

        /**
         * Sets [Builder.httpResponse] to an arbitrary JSON value.
         *
         * You should usually call [Builder.httpResponse] with a well-typed [HttpResponse] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun httpResponse(httpResponse: JsonField<HttpResponse>) = apply {
            this.httpResponse = httpResponse
        }

        /** OCSF event metadata. */
        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

        fun resources(resources: List<Resource>) = resources(JsonField.of(resources))

        /**
         * Sets [Builder.resources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resources] with a well-typed `List<Resource>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun resources(resources: JsonField<List<Resource>>) = apply {
            this.resources = resources.map { it.toMutableList() }
        }

        /**
         * Adds a single [Resource] to [resources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResource(resource: Resource) = apply {
            resources =
                (resources ?: JsonField.of(mutableListOf())).also {
                    checkKnown("resources", it).add(resource)
                }
        }

        /** Severity levels for OCSF events. */
        fun severityId(severityId: SeverityId) = severityId(JsonField.of(severityId))

        /**
         * Sets [Builder.severityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.severityId] with a well-typed [SeverityId] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun severityId(severityId: JsonField<SeverityId>) = apply { this.severityId = severityId }

        /** OCSF network endpoint object. */
        fun srcEndpoint(srcEndpoint: SrcEndpoint) = srcEndpoint(JsonField.of(srcEndpoint))

        /**
         * Sets [Builder.srcEndpoint] to an arbitrary JSON value.
         *
         * You should usually call [Builder.srcEndpoint] with a well-typed [SrcEndpoint] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun srcEndpoint(srcEndpoint: JsonField<SrcEndpoint>) = apply {
            this.srcEndpoint = srcEndpoint
        }

        fun status(status: String) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<String>) = apply { this.status = status }

        /** Status values for OCSF events. */
        fun statusId(statusId: StatusId) = statusId(JsonField.of(statusId))

        /**
         * Sets [Builder.statusId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.statusId] with a well-typed [StatusId] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun statusId(statusId: JsonField<StatusId>) = apply { this.statusId = statusId }

        fun time(time: Long) = time(JsonField.of(time))

        /**
         * Sets [Builder.time] to an arbitrary JSON value.
         *
         * You should usually call [Builder.time] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun time(time: JsonField<Long>) = apply { this.time = time }

        /** OCSF type UIDs for API Activity (class_uid * 100 + activity_id). */
        fun typeUid(typeUid: TypeUid) = typeUid(JsonField.of(typeUid))

        /**
         * Sets [Builder.typeUid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.typeUid] with a well-typed [TypeUid] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun typeUid(typeUid: JsonField<TypeUid>) = apply { this.typeUid = typeUid }

        /**
         * OCSF unmapped attribute for source-specific data.
         *
         * Reference: https://schema.ocsf.io/1.7.0/classes/base_event
         */
        fun unmapped(unmapped: Unmapped) = unmapped(JsonField.of(unmapped))

        /**
         * Sets [Builder.unmapped] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unmapped] with a well-typed [Unmapped] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun unmapped(unmapped: JsonField<Unmapped>) = apply { this.unmapped = unmapped }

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
         * Returns an immutable instance of [AuditLogListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .activityId()
         * .activityName()
         * .actor()
         * .api()
         * .categoryName()
         * .categoryUid()
         * .className()
         * .classUid()
         * .httpRequest()
         * .httpResponse()
         * .metadata()
         * .resources()
         * .severityId()
         * .srcEndpoint()
         * .status()
         * .statusId()
         * .time()
         * .typeUid()
         * .unmapped()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AuditLogListResponse =
            AuditLogListResponse(
                checkRequired("activityId", activityId),
                checkRequired("activityName", activityName),
                checkRequired("actor", actor),
                checkRequired("api", api),
                checkRequired("categoryName", categoryName),
                checkRequired("categoryUid", categoryUid),
                checkRequired("className", className),
                checkRequired("classUid", classUid),
                checkRequired("httpRequest", httpRequest),
                checkRequired("httpResponse", httpResponse),
                checkRequired("metadata", metadata),
                checkRequired("resources", resources).map { it.toImmutable() },
                checkRequired("severityId", severityId),
                checkRequired("srcEndpoint", srcEndpoint),
                checkRequired("status", status),
                checkRequired("statusId", statusId),
                checkRequired("time", time),
                checkRequired("typeUid", typeUid),
                checkRequired("unmapped", unmapped),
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
    fun validate(): AuditLogListResponse = apply {
        if (validated) {
            return@apply
        }

        activityId().validate()
        activityName()
        actor().validate()
        api().validate()
        categoryName().validate()
        categoryUid().validate()
        className().validate()
        classUid().validate()
        httpRequest().validate()
        httpResponse().validate()
        metadata().validate()
        resources().forEach { it.validate() }
        severityId().validate()
        srcEndpoint().validate()
        status()
        statusId().validate()
        time()
        typeUid().validate()
        unmapped().validate()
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
        (activityId.asKnown().getOrNull()?.validity() ?: 0) +
            (if (activityName.asKnown().isPresent) 1 else 0) +
            (actor.asKnown().getOrNull()?.validity() ?: 0) +
            (api.asKnown().getOrNull()?.validity() ?: 0) +
            (categoryName.asKnown().getOrNull()?.validity() ?: 0) +
            (categoryUid.asKnown().getOrNull()?.validity() ?: 0) +
            (className.asKnown().getOrNull()?.validity() ?: 0) +
            (classUid.asKnown().getOrNull()?.validity() ?: 0) +
            (httpRequest.asKnown().getOrNull()?.validity() ?: 0) +
            (httpResponse.asKnown().getOrNull()?.validity() ?: 0) +
            (metadata.asKnown().getOrNull()?.validity() ?: 0) +
            (resources.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (severityId.asKnown().getOrNull()?.validity() ?: 0) +
            (srcEndpoint.asKnown().getOrNull()?.validity() ?: 0) +
            (if (status.asKnown().isPresent) 1 else 0) +
            (statusId.asKnown().getOrNull()?.validity() ?: 0) +
            (if (time.asKnown().isPresent) 1 else 0) +
            (typeUid.asKnown().getOrNull()?.validity() ?: 0) +
            (unmapped.asKnown().getOrNull()?.validity() ?: 0)

    /** Activity types for API Activity class. */
    class ActivityId @JsonCreator private constructor(private val value: JsonField<Long>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<Long> = value

        companion object {

            @JvmField val _0 = of(0L)

            @JvmField val _1 = of(1L)

            @JvmField val _2 = of(2L)

            @JvmField val _3 = of(3L)

            @JvmField val _4 = of(4L)

            @JvmField val _99 = of(99L)

            @JvmStatic fun of(value: Long) = ActivityId(JsonField.of(value))
        }

        /** An enum containing [ActivityId]'s known values. */
        enum class Known {
            _0,
            _1,
            _2,
            _3,
            _4,
            _99,
        }

        /**
         * An enum containing [ActivityId]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ActivityId] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _0,
            _1,
            _2,
            _3,
            _4,
            _99,
            /**
             * An enum member indicating that [ActivityId] was instantiated with an unknown value.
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
                _0 -> Value._0
                _1 -> Value._1
                _2 -> Value._2
                _3 -> Value._3
                _4 -> Value._4
                _99 -> Value._99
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
                _0 -> Known._0
                _1 -> Known._1
                _2 -> Known._2
                _3 -> Known._3
                _4 -> Known._4
                _99 -> Known._99
                else -> throw LangChainInvalidDataException("Unknown ActivityId: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asLong(): Long =
            _value().asNumber().getOrNull()?.let {
                if (it.toDouble() % 1 == 0.0) it.toLong() else null
            } ?: throw LangChainInvalidDataException("Value is not a Long")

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
        fun validate(): ActivityId = apply {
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

            return other is ActivityId && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** OCSF actor object. */
    class Actor
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val user: JsonField<User>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("user") @ExcludeMissing user: JsonField<User> = JsonMissing.of()
        ) : this(user, mutableMapOf())

        /**
         * OCSF user object within actor.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun user(): User = user.getRequired("user")

        /**
         * Returns the raw JSON value of [user].
         *
         * Unlike [user], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("user") @ExcludeMissing fun _user(): JsonField<User> = user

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
             * Returns a mutable builder for constructing an instance of [Actor].
             *
             * The following fields are required:
             * ```java
             * .user()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Actor]. */
        class Builder internal constructor() {

            private var user: JsonField<User>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(actor: Actor) = apply {
                user = actor.user
                additionalProperties = actor.additionalProperties.toMutableMap()
            }

            /** OCSF user object within actor. */
            fun user(user: User) = user(JsonField.of(user))

            /**
             * Sets [Builder.user] to an arbitrary JSON value.
             *
             * You should usually call [Builder.user] with a well-typed [User] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun user(user: JsonField<User>) = apply { this.user = user }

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
             * Returns an immutable instance of [Actor].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .user()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Actor =
                Actor(checkRequired("user", user), additionalProperties.toMutableMap())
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
        fun validate(): Actor = apply {
            if (validated) {
                return@apply
            }

            user().validate()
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
        @JvmSynthetic internal fun validity(): Int = (user.asKnown().getOrNull()?.validity() ?: 0)

        /** OCSF user object within actor. */
        class User
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val credentialUid: JsonField<String>,
            private val uid: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("credential_uid")
                @ExcludeMissing
                credentialUid: JsonField<String> = JsonMissing.of(),
                @JsonProperty("uid") @ExcludeMissing uid: JsonField<String> = JsonMissing.of(),
            ) : this(credentialUid, uid, mutableMapOf())

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun credentialUid(): Optional<String> = credentialUid.getOptional("credential_uid")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun uid(): Optional<String> = uid.getOptional("uid")

            /**
             * Returns the raw JSON value of [credentialUid].
             *
             * Unlike [credentialUid], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("credential_uid")
            @ExcludeMissing
            fun _credentialUid(): JsonField<String> = credentialUid

            /**
             * Returns the raw JSON value of [uid].
             *
             * Unlike [uid], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("uid") @ExcludeMissing fun _uid(): JsonField<String> = uid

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
                 * Returns a mutable builder for constructing an instance of [User].
                 *
                 * The following fields are required:
                 * ```java
                 * .credentialUid()
                 * .uid()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [User]. */
            class Builder internal constructor() {

                private var credentialUid: JsonField<String>? = null
                private var uid: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(user: User) = apply {
                    credentialUid = user.credentialUid
                    uid = user.uid
                    additionalProperties = user.additionalProperties.toMutableMap()
                }

                fun credentialUid(credentialUid: String?) =
                    credentialUid(JsonField.ofNullable(credentialUid))

                /** Alias for calling [Builder.credentialUid] with `credentialUid.orElse(null)`. */
                fun credentialUid(credentialUid: Optional<String>) =
                    credentialUid(credentialUid.getOrNull())

                /**
                 * Sets [Builder.credentialUid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.credentialUid] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun credentialUid(credentialUid: JsonField<String>) = apply {
                    this.credentialUid = credentialUid
                }

                fun uid(uid: String?) = uid(JsonField.ofNullable(uid))

                /** Alias for calling [Builder.uid] with `uid.orElse(null)`. */
                fun uid(uid: Optional<String>) = uid(uid.getOrNull())

                /**
                 * Sets [Builder.uid] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.uid] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun uid(uid: JsonField<String>) = apply { this.uid = uid }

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
                 * Returns an immutable instance of [User].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .credentialUid()
                 * .uid()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): User =
                    User(
                        checkRequired("credentialUid", credentialUid),
                        checkRequired("uid", uid),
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
            fun validate(): User = apply {
                if (validated) {
                    return@apply
                }

                credentialUid()
                uid()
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
                (if (credentialUid.asKnown().isPresent) 1 else 0) +
                    (if (uid.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is User &&
                    credentialUid == other.credentialUid &&
                    uid == other.uid &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(credentialUid, uid, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "User{credentialUid=$credentialUid, uid=$uid, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Actor &&
                user == other.user &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(user, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Actor{user=$user, additionalProperties=$additionalProperties}"
    }

    /** OCSF API details object. */
    class Api
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val operation: JsonField<Operation>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("operation")
            @ExcludeMissing
            operation: JsonField<Operation> = JsonMissing.of()
        ) : this(operation, mutableMapOf())

        /**
         * Operations that are logged in audit_logs database table.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun operation(): Operation = operation.getRequired("operation")

        /**
         * Returns the raw JSON value of [operation].
         *
         * Unlike [operation], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("operation")
        @ExcludeMissing
        fun _operation(): JsonField<Operation> = operation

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
             * Returns a mutable builder for constructing an instance of [Api].
             *
             * The following fields are required:
             * ```java
             * .operation()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Api]. */
        class Builder internal constructor() {

            private var operation: JsonField<Operation>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(api: Api) = apply {
                operation = api.operation
                additionalProperties = api.additionalProperties.toMutableMap()
            }

            /** Operations that are logged in audit_logs database table. */
            fun operation(operation: Operation) = operation(JsonField.of(operation))

            /**
             * Sets [Builder.operation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.operation] with a well-typed [Operation] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun operation(operation: JsonField<Operation>) = apply { this.operation = operation }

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
             * Returns an immutable instance of [Api].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .operation()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Api =
                Api(checkRequired("operation", operation), additionalProperties.toMutableMap())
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
        fun validate(): Api = apply {
            if (validated) {
                return@apply
            }

            operation().validate()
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
        internal fun validity(): Int = (operation.asKnown().getOrNull()?.validity() ?: 0)

        /** Operations that are logged in audit_logs database table. */
        class Operation @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val CREATE_API_KEY = of("create_api_key")

                @JvmField val DELETE_API_KEY = of("delete_api_key")

                @JvmField val CREATE_PERSONAL_ACCESS_TOKEN = of("create_personal_access_token")

                @JvmField val DELETE_PERSONAL_ACCESS_TOKEN = of("delete_personal_access_token")

                @JvmField val REVOKE_PERSONAL_ACCESS_TOKEN = of("revoke_personal_access_token")

                @JvmField
                val REINSTATE_PERSONAL_ACCESS_TOKEN = of("reinstate_personal_access_token")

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

                @JvmField
                val CREATE_PAYMENT_CHECKOUT_SESSION = of("create_payment_checkout_session")

                @JvmField
                val CONFIRM_PAYMENT_CHECKOUT_SESSION = of("confirm_payment_checkout_session")

                @JvmField val CREATE_PAYMENT_ACCOUNT_LINK = of("create_payment_account_link")

                @JvmField val CREATE_WORKSPACE = of("create_workspace")

                @JvmField val UPDATE_WORKSPACE = of("update_workspace")

                @JvmField val DELETE_WORKSPACE = of("delete_workspace")

                @JvmField val ADD_MEMBER_TO_WORKSPACE = of("add_member_to_workspace")

                @JvmField val ADD_MEMBERS_TO_WORKSPACE_BATCH = of("add_members_to_workspace_batch")

                @JvmField val DELETE_WORKSPACE_MEMBER = of("delete_workspace_member")

                @JvmField val UPDATE_WORKSPACE_MEMBER = of("update_workspace_member")

                @JvmField
                val DELETE_WORKSPACE_PENDING_MEMBER = of("delete_workspace_pending_member")

                @JvmField
                val UPDATE_WORKSPACE_PENDING_MEMBER = of("update_workspace_pending_member")

                @JvmField
                val READ_WORKSPACE_ENCRYPTED_SECRETS = of("read_workspace_encrypted_secrets")

                @JvmField val READ_WORKSPACE_SECRETS = of("read_workspace_secrets")

                @JvmField val UPDATE_WORKSPACE_SECRETS = of("update_workspace_secrets")

                @JvmField val DELETE_WORKSPACE_SECRET = of("delete_workspace_secret")

                @JvmField val UPSERT_WORKSPACE_SECRET = of("upsert_workspace_secret")

                @JvmField val READ_ORG_ENCRYPTED_SECRETS = of("read_org_encrypted_secrets")

                @JvmField val UPDATE_ORG_SECRETS = of("update_org_secrets")

                @JvmField val UNSHARE_ENTITIES = of("unshare_entities")

                @JvmField val UPSERT_SLACK_APP_CONFIGURATION = of("upsert_slack_app_configuration")

                @JvmField val DELETE_SLACK_APP_CONFIGURATION = of("delete_slack_app_configuration")

                @JvmField
                val UPSERT_GITHUB_APP_CONFIGURATION = of("upsert_github_app_configuration")

                @JvmField
                val UPDATE_GITHUB_APP_CONFIGURATION = of("update_github_app_configuration")

                @JvmField
                val DELETE_GITHUB_APP_CONFIGURATION = of("delete_github_app_configuration")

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

                @JvmField
                val CREATE_AGENT_ENVIRONMENT_API_KEY = of("create_agent_environment_api_key")

                @JvmField
                val DELETE_AGENT_ENVIRONMENT_API_KEY = of("delete_agent_environment_api_key")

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

                @JvmField
                val READ_USER_GROUP_ACCESS_POLICIES = of("read_user_group_access_policies")

                @JvmField val CREATE_USER_GROUP = of("create_user_group")

                @JvmField val UPDATE_USER_GROUP = of("update_user_group")

                @JvmField val DELETE_USER_GROUP = of("delete_user_group")

                @JvmField val ADD_USER_GROUP_MEMBERS = of("add_user_group_members")

                @JvmField
                val ATTACH_USER_GROUP_ACCESS_POLICY = of("attach_user_group_access_policy")

                @JvmField
                val DETACH_USER_GROUP_ACCESS_POLICY = of("detach_user_group_access_policy")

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

                @JvmField
                val CREATE_EXPERIMENT_VIEW_OVERRIDE = of("create_experiment_view_override")

                @JvmField
                val UPDATE_EXPERIMENT_VIEW_OVERRIDE = of("update_experiment_view_override")

                @JvmField
                val DELETE_EXPERIMENT_VIEW_OVERRIDE = of("delete_experiment_view_override")

                @JvmField val CREATE_ALERT_RULE = of("create_alert_rule")

                @JvmField val UPDATE_ALERT_RULE = of("update_alert_rule")

                @JvmField val DELETE_ALERT_RULE = of("delete_alert_rule")

                @JvmField val TEST_ALERT_RULE = of("test_alert_rule")

                @JvmField val CREATE_FORGE_CONFIGURATION = of("create_forge_configuration")

                @JvmField val UPDATE_FORGE_CONFIGURATION = of("update_forge_configuration")

                @JvmField val DELETE_FORGE_CONFIGURATION = of("delete_forge_configuration")

                @JvmField val TRIGGER_FORGE_CONFIGURATION = of("trigger_forge_configuration")

                @JvmField val ADD_ANNOTATION_QUEUE_REVIEWER = of("add_annotation_queue_reviewer")

                @JvmField
                val REMOVE_ANNOTATION_QUEUE_REVIEWER = of("remove_annotation_queue_reviewer")

                @JvmField val GET_ANNOTATION_QUEUE_REVIEWERS = of("get_annotation_queue_reviewers")

                @JvmField val CREATE_CUSTOM_VIEW = of("create_custom_view")

                @JvmField val UPDATE_CUSTOM_VIEW = of("update_custom_view")

                @JvmField val DELETE_CUSTOM_VIEW = of("delete_custom_view")

                @JvmField val ADD_ITEMS_TO_ANNOTATION_QUEUE = of("add_items_to_annotation_queue")

                @JvmField val DELETE_ANNOTATION_QUEUE_ITEM = of("delete_annotation_queue_item")

                @JvmField val UPDATE_ANNOTATION_QUEUE_ITEM = of("update_annotation_queue_item")

                @JvmField
                val SET_ANNOTATION_QUEUE_ITEM_FINAL = of("set_annotation_queue_item_final")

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
                val UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY =
                    of("unlink_agent_auth_principal_identity")

                @JvmField val CREATE_AGENT_AUTH_APP = of("create_agent_auth_app")

                @JvmField
                val CREATE_DEPLOYMENTS_GITHUB_REPOSITORY =
                    of("create_deployments_github_repository")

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

                @JvmField
                val CONNECT_GATEWAY_VENDOR_ADMIN_KEY = of("connect_gateway_vendor_admin_key")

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
                val TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION =
                    of("trigger_fleet_managed_tools_migration")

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

                @JvmField
                val GENERATE_SANDBOX_FUNCTION_TOKEN = of("generate_sandbox_function_token")

                @JvmField val GET_SANDBOX_FUNCTION_LOGS = of("get_sandbox_function_logs")

                @JvmField val ACTIVATE_SANDBOX_CLUSTER = of("activate_sandbox_cluster")

                @JvmField val CORDON_SANDBOX_CLUSTER = of("cordon_sandbox_cluster")

                @JvmField val RETIRE_SANDBOX_CLUSTER = of("retire_sandbox_cluster")

                @JvmField
                val UPDATE_SANDBOX_CLUSTER_VOLUME_UUID = of("update_sandbox_cluster_volume_uuid")

                @JvmField
                val UPDATE_SANDBOX_RECREATE_REFUSAL = of("update_sandbox_recreate_refusal")

                @JvmField val MAP_SANDBOX_WORKSPACE_CLUSTER = of("map_sandbox_workspace_cluster")

                @JvmField
                val UNMAP_SANDBOX_WORKSPACE_CLUSTER = of("unmap_sandbox_workspace_cluster")

                @JvmField val REGISTER_SANDBOX_CLUSTER = of("register_sandbox_cluster")

                @JvmField val ROTATE_SANDBOX_CLUSTER_SECRET = of("rotate_sandbox_cluster_secret")

                @JvmField
                val FINISH_SANDBOX_CLUSTER_ROTATION = of("finish_sandbox_cluster_rotation")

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

                @JvmField
                val DELETE_PENDING_WORKSPACE_INVITE = of("delete_pending_workspace_invite")

                @JvmField val CLAIM_PENDING_WORKSPACE_INVITE = of("claim_pending_workspace_invite")

                @JvmField val LIST_ANNOTATION_QUEUES = of("list_annotation_queues")

                @JvmField val GET_ANNOTATION_QUEUE = of("get_annotation_queue")

                @JvmField val GET_ANNOTATION_QUEUE_RUNS = of("get_annotation_queue_runs")

                @JvmField val GET_ANNOTATION_QUEUE_RUN = of("get_annotation_queue_run")

                @JvmField val GET_ANNOTATION_QUEUES_FOR_RUN = of("get_annotation_queues_for_run")

                @JvmField val GET_ANNOTATION_QUEUE_SIZE = of("get_annotation_queue_size")

                @JvmField
                val GET_ANNOTATION_QUEUE_ARCHIVED_SIZE = of("get_annotation_queue_archived_size")

                @JvmField
                val GET_ANNOTATION_QUEUE_TOTAL_SIZE = of("get_annotation_queue_total_size")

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

                @JvmField
                val EXPORT_GRANULAR_USAGE_TRACES_CSV = of("export_granular_usage_traces_csv")

                @JvmField val GET_GRANULAR_USAGE_DEPLOYMENTS = of("get_granular_usage_deployments")

                @JvmField
                val EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV =
                    of("export_granular_usage_deployments_csv")

                @JvmField val EXPORT_USAGE_BACKFILL_CSV = of("export_usage_backfill_csv")

                @JvmField val GET_LOGIN_METHODS = of("get_login_methods")

                @JvmField val GET_SSO_SETTINGS_CURRENT = of("get_sso_settings_current")

                @JvmField val LIST_ORG_SERVICE_KEYS = of("list_org_service_keys")

                @JvmField
                val LIST_ORG_PERSONAL_ACCESS_TOKENS = of("list_org_personal_access_tokens")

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

                @JvmField
                val GET_WORKSPACE_USAGE_LIMITS_INFO = of("get_workspace_usage_limits_info")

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
                val CREATE_CUSTOM_APP_EDITING_CREDENTIAL =
                    of("create_custom_app_editing_credential")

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
                val UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH =
                    of("upload_simulation_agent_service_graph")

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

                @JvmField
                val UPLOAD_SIMULATION_RUN_ARTIFACTS = of("upload_simulation_run_artifacts")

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
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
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
                 * An enum member indicating that [Operation] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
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
                    UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY ->
                        Value.UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY
                    CREATE_AGENT_AUTH_APP -> Value.CREATE_AGENT_AUTH_APP
                    CREATE_DEPLOYMENTS_GITHUB_REPOSITORY ->
                        Value.CREATE_DEPLOYMENTS_GITHUB_REPOSITORY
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
                    TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION ->
                        Value.TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION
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
                    EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV ->
                        Value.EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV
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
                    CREATE_CUSTOM_APP_EDITING_CREDENTIAL ->
                        Value.CREATE_CUSTOM_APP_EDITING_CREDENTIAL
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
                    UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH ->
                        Value.UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH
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
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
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
                    UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY ->
                        Known.UNLINK_AGENT_AUTH_PRINCIPAL_IDENTITY
                    CREATE_AGENT_AUTH_APP -> Known.CREATE_AGENT_AUTH_APP
                    CREATE_DEPLOYMENTS_GITHUB_REPOSITORY ->
                        Known.CREATE_DEPLOYMENTS_GITHUB_REPOSITORY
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
                    TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION ->
                        Known.TRIGGER_FLEET_MANAGED_TOOLS_MIGRATION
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
                    EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV ->
                        Known.EXPORT_GRANULAR_USAGE_DEPLOYMENTS_CSV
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
                    CREATE_CUSTOM_APP_EDITING_CREDENTIAL ->
                        Known.CREATE_CUSTOM_APP_EDITING_CREDENTIAL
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
                    UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH ->
                        Known.UPLOAD_SIMULATION_AGENT_SERVICE_GRAPH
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
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws LangChainInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws LangChainInvalidDataException if any value type in this object doesn't match
             *   its expected type.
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

            return other is Api &&
                operation == other.operation &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(operation, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Api{operation=$operation, additionalProperties=$additionalProperties}"
    }

    /** OCSF category names. */
    class CategoryName @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val APPLICATION_ACTIVITY = of("Application Activity")

            @JvmStatic fun of(value: String) = CategoryName(JsonField.of(value))
        }

        /** An enum containing [CategoryName]'s known values. */
        enum class Known {
            APPLICATION_ACTIVITY
        }

        /**
         * An enum containing [CategoryName]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [CategoryName] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            APPLICATION_ACTIVITY,
            /**
             * An enum member indicating that [CategoryName] was instantiated with an unknown value.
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
                APPLICATION_ACTIVITY -> Value.APPLICATION_ACTIVITY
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
                APPLICATION_ACTIVITY -> Known.APPLICATION_ACTIVITY
                else -> throw LangChainInvalidDataException("Unknown CategoryName: $value")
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
        fun validate(): CategoryName = apply {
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

            return other is CategoryName && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** OCSF category UIDs. */
    class CategoryUid @JsonCreator private constructor(private val value: JsonField<Long>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<Long> = value

        companion object {

            @JvmField val _6 = of(6L)

            @JvmStatic fun of(value: Long) = CategoryUid(JsonField.of(value))
        }

        /** An enum containing [CategoryUid]'s known values. */
        enum class Known {
            _6
        }

        /**
         * An enum containing [CategoryUid]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [CategoryUid] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _6,
            /**
             * An enum member indicating that [CategoryUid] was instantiated with an unknown value.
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
                _6 -> Value._6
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
                _6 -> Known._6
                else -> throw LangChainInvalidDataException("Unknown CategoryUid: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asLong(): Long =
            _value().asNumber().getOrNull()?.let {
                if (it.toDouble() % 1 == 0.0) it.toLong() else null
            } ?: throw LangChainInvalidDataException("Value is not a Long")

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
        fun validate(): CategoryUid = apply {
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

            return other is CategoryUid && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** OCSF class names. */
    class ClassName @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val API_ACTIVITY = of("API Activity")

            @JvmStatic fun of(value: String) = ClassName(JsonField.of(value))
        }

        /** An enum containing [ClassName]'s known values. */
        enum class Known {
            API_ACTIVITY
        }

        /**
         * An enum containing [ClassName]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ClassName] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            API_ACTIVITY,
            /**
             * An enum member indicating that [ClassName] was instantiated with an unknown value.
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
                API_ACTIVITY -> Value.API_ACTIVITY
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
                API_ACTIVITY -> Known.API_ACTIVITY
                else -> throw LangChainInvalidDataException("Unknown ClassName: $value")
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
        fun validate(): ClassName = apply {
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

            return other is ClassName && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** OCSF class UIDs. */
    class ClassUid @JsonCreator private constructor(private val value: JsonField<Long>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<Long> = value

        companion object {

            @JvmField val _6003 = of(6003L)

            @JvmStatic fun of(value: Long) = ClassUid(JsonField.of(value))
        }

        /** An enum containing [ClassUid]'s known values. */
        enum class Known {
            _6003
        }

        /**
         * An enum containing [ClassUid]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ClassUid] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _6003,
            /** An enum member indicating that [ClassUid] was instantiated with an unknown value. */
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
                _6003 -> Value._6003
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
                _6003 -> Known._6003
                else -> throw LangChainInvalidDataException("Unknown ClassUid: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asLong(): Long =
            _value().asNumber().getOrNull()?.let {
                if (it.toDouble() % 1 == 0.0) it.toLong() else null
            } ?: throw LangChainInvalidDataException("Value is not a Long")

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
        fun validate(): ClassUid = apply {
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

            return other is ClassUid && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** OCSF HTTP request object. */
    class HttpRequest
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val httpMethod: JsonField<String>,
        private val url: JsonField<Url>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("http_method")
            @ExcludeMissing
            httpMethod: JsonField<String> = JsonMissing.of(),
            @JsonProperty("url") @ExcludeMissing url: JsonField<Url> = JsonMissing.of(),
        ) : this(httpMethod, url, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun httpMethod(): String = httpMethod.getRequired("http_method")

        /**
         * OCSF URL object.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun url(): Url = url.getRequired("url")

        /**
         * Returns the raw JSON value of [httpMethod].
         *
         * Unlike [httpMethod], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("http_method")
        @ExcludeMissing
        fun _httpMethod(): JsonField<String> = httpMethod

        /**
         * Returns the raw JSON value of [url].
         *
         * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<Url> = url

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
             * Returns a mutable builder for constructing an instance of [HttpRequest].
             *
             * The following fields are required:
             * ```java
             * .httpMethod()
             * .url()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [HttpRequest]. */
        class Builder internal constructor() {

            private var httpMethod: JsonField<String>? = null
            private var url: JsonField<Url>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(httpRequest: HttpRequest) = apply {
                httpMethod = httpRequest.httpMethod
                url = httpRequest.url
                additionalProperties = httpRequest.additionalProperties.toMutableMap()
            }

            fun httpMethod(httpMethod: String) = httpMethod(JsonField.of(httpMethod))

            /**
             * Sets [Builder.httpMethod] to an arbitrary JSON value.
             *
             * You should usually call [Builder.httpMethod] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun httpMethod(httpMethod: JsonField<String>) = apply { this.httpMethod = httpMethod }

            /** OCSF URL object. */
            fun url(url: Url) = url(JsonField.of(url))

            /**
             * Sets [Builder.url] to an arbitrary JSON value.
             *
             * You should usually call [Builder.url] with a well-typed [Url] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun url(url: JsonField<Url>) = apply { this.url = url }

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
             * Returns an immutable instance of [HttpRequest].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .httpMethod()
             * .url()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): HttpRequest =
                HttpRequest(
                    checkRequired("httpMethod", httpMethod),
                    checkRequired("url", url),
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
        fun validate(): HttpRequest = apply {
            if (validated) {
                return@apply
            }

            httpMethod()
            url().validate()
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
            (if (httpMethod.asKnown().isPresent) 1 else 0) +
                (url.asKnown().getOrNull()?.validity() ?: 0)

        /** OCSF URL object. */
        class Url
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val path: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of()
            ) : this(path, mutableMapOf())

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun path(): String = path.getRequired("path")

            /**
             * Returns the raw JSON value of [path].
             *
             * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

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
                 * Returns a mutable builder for constructing an instance of [Url].
                 *
                 * The following fields are required:
                 * ```java
                 * .path()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Url]. */
            class Builder internal constructor() {

                private var path: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(url: Url) = apply {
                    path = url.path
                    additionalProperties = url.additionalProperties.toMutableMap()
                }

                fun path(path: String) = path(JsonField.of(path))

                /**
                 * Sets [Builder.path] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.path] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun path(path: JsonField<String>) = apply { this.path = path }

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
                 * Returns an immutable instance of [Url].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .path()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Url =
                    Url(checkRequired("path", path), additionalProperties.toMutableMap())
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
            fun validate(): Url = apply {
                if (validated) {
                    return@apply
                }

                path()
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
            @JvmSynthetic internal fun validity(): Int = (if (path.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Url &&
                    path == other.path &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(path, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Url{path=$path, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is HttpRequest &&
                httpMethod == other.httpMethod &&
                url == other.url &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(httpMethod, url, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "HttpRequest{httpMethod=$httpMethod, url=$url, additionalProperties=$additionalProperties}"
    }

    /** OCSF HTTP response object. */
    class HttpResponse
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val code: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("code") @ExcludeMissing code: JsonField<Long> = JsonMissing.of()
        ) : this(code, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun code(): Optional<Long> = code.getOptional("code")

        /**
         * Returns the raw JSON value of [code].
         *
         * Unlike [code], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<Long> = code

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
             * Returns a mutable builder for constructing an instance of [HttpResponse].
             *
             * The following fields are required:
             * ```java
             * .code()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [HttpResponse]. */
        class Builder internal constructor() {

            private var code: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(httpResponse: HttpResponse) = apply {
                code = httpResponse.code
                additionalProperties = httpResponse.additionalProperties.toMutableMap()
            }

            fun code(code: Long?) = code(JsonField.ofNullable(code))

            /**
             * Alias for [Builder.code].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun code(code: Long) = code(code as Long?)

            /** Alias for calling [Builder.code] with `code.orElse(null)`. */
            fun code(code: Optional<Long>) = code(code.getOrNull())

            /**
             * Sets [Builder.code] to an arbitrary JSON value.
             *
             * You should usually call [Builder.code] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun code(code: JsonField<Long>) = apply { this.code = code }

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
             * Returns an immutable instance of [HttpResponse].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .code()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): HttpResponse =
                HttpResponse(checkRequired("code", code), additionalProperties.toMutableMap())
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
        fun validate(): HttpResponse = apply {
            if (validated) {
                return@apply
            }

            code()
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
        @JvmSynthetic internal fun validity(): Int = (if (code.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is HttpResponse &&
                code == other.code &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(code, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "HttpResponse{code=$code, additionalProperties=$additionalProperties}"
    }

    /** OCSF event metadata. */
    class Metadata
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val product: JsonField<Product>,
        private val uid: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("product") @ExcludeMissing product: JsonField<Product> = JsonMissing.of(),
            @JsonProperty("uid") @ExcludeMissing uid: JsonField<String> = JsonMissing.of(),
        ) : this(product, uid, mutableMapOf())

        /**
         * OCSF product object.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun product(): Product = product.getRequired("product")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun uid(): String = uid.getRequired("uid")

        /**
         * Returns the raw JSON value of [product].
         *
         * Unlike [product], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("product") @ExcludeMissing fun _product(): JsonField<Product> = product

        /**
         * Returns the raw JSON value of [uid].
         *
         * Unlike [uid], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("uid") @ExcludeMissing fun _uid(): JsonField<String> = uid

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
             * Returns a mutable builder for constructing an instance of [Metadata].
             *
             * The following fields are required:
             * ```java
             * .product()
             * .uid()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var product: JsonField<Product>? = null
            private var uid: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                product = metadata.product
                uid = metadata.uid
                additionalProperties = metadata.additionalProperties.toMutableMap()
            }

            /** OCSF product object. */
            fun product(product: Product) = product(JsonField.of(product))

            /**
             * Sets [Builder.product] to an arbitrary JSON value.
             *
             * You should usually call [Builder.product] with a well-typed [Product] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun product(product: JsonField<Product>) = apply { this.product = product }

            fun uid(uid: String) = uid(JsonField.of(uid))

            /**
             * Sets [Builder.uid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.uid] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun uid(uid: JsonField<String>) = apply { this.uid = uid }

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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .product()
             * .uid()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Metadata =
                Metadata(
                    checkRequired("product", product),
                    checkRequired("uid", uid),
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
            }

            product().validate()
            uid()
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
            (product.asKnown().getOrNull()?.validity() ?: 0) +
                (if (uid.asKnown().isPresent) 1 else 0)

        /** OCSF product object. */
        class Product
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val name: JsonField<String>,
            private val vendorName: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("vendor_name")
                @ExcludeMissing
                vendorName: JsonField<String> = JsonMissing.of(),
            ) : this(name, vendorName, mutableMapOf())

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun name(): String = name.getRequired("name")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun vendorName(): String = vendorName.getRequired("vendor_name")

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [vendorName].
             *
             * Unlike [vendorName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("vendor_name")
            @ExcludeMissing
            fun _vendorName(): JsonField<String> = vendorName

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
                 * Returns a mutable builder for constructing an instance of [Product].
                 *
                 * The following fields are required:
                 * ```java
                 * .name()
                 * .vendorName()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Product]. */
            class Builder internal constructor() {

                private var name: JsonField<String>? = null
                private var vendorName: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(product: Product) = apply {
                    name = product.name
                    vendorName = product.vendorName
                    additionalProperties = product.additionalProperties.toMutableMap()
                }

                fun name(name: String) = name(JsonField.of(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                fun vendorName(vendorName: String) = vendorName(JsonField.of(vendorName))

                /**
                 * Sets [Builder.vendorName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.vendorName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun vendorName(vendorName: JsonField<String>) = apply {
                    this.vendorName = vendorName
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
                 * Returns an immutable instance of [Product].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .name()
                 * .vendorName()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Product =
                    Product(
                        checkRequired("name", name),
                        checkRequired("vendorName", vendorName),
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
            fun validate(): Product = apply {
                if (validated) {
                    return@apply
                }

                name()
                vendorName()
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
                (if (name.asKnown().isPresent) 1 else 0) +
                    (if (vendorName.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Product &&
                    name == other.name &&
                    vendorName == other.vendorName &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(name, vendorName, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Product{name=$name, vendorName=$vendorName, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata &&
                product == other.product &&
                uid == other.uid &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(product, uid, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Metadata{product=$product, uid=$uid, additionalProperties=$additionalProperties}"
    }

    /** OCSF resource details object. */
    class Resource
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val uid: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("uid") @ExcludeMissing uid: JsonField<String> = JsonMissing.of()
        ) : this(uid, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun uid(): String = uid.getRequired("uid")

        /**
         * Returns the raw JSON value of [uid].
         *
         * Unlike [uid], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("uid") @ExcludeMissing fun _uid(): JsonField<String> = uid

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
             * Returns a mutable builder for constructing an instance of [Resource].
             *
             * The following fields are required:
             * ```java
             * .uid()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Resource]. */
        class Builder internal constructor() {

            private var uid: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(resource: Resource) = apply {
                uid = resource.uid
                additionalProperties = resource.additionalProperties.toMutableMap()
            }

            fun uid(uid: String) = uid(JsonField.of(uid))

            /**
             * Sets [Builder.uid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.uid] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun uid(uid: JsonField<String>) = apply { this.uid = uid }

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
             * Returns an immutable instance of [Resource].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .uid()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Resource =
                Resource(checkRequired("uid", uid), additionalProperties.toMutableMap())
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
        fun validate(): Resource = apply {
            if (validated) {
                return@apply
            }

            uid()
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
        @JvmSynthetic internal fun validity(): Int = (if (uid.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Resource &&
                uid == other.uid &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(uid, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Resource{uid=$uid, additionalProperties=$additionalProperties}"
    }

    /** Severity levels for OCSF events. */
    class SeverityId @JsonCreator private constructor(private val value: JsonField<Long>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<Long> = value

        companion object {

            @JvmField val _99 = of(99L)

            @JvmStatic fun of(value: Long) = SeverityId(JsonField.of(value))
        }

        /** An enum containing [SeverityId]'s known values. */
        enum class Known {
            _99
        }

        /**
         * An enum containing [SeverityId]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SeverityId] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _99,
            /**
             * An enum member indicating that [SeverityId] was instantiated with an unknown value.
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
                _99 -> Value._99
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
                _99 -> Known._99
                else -> throw LangChainInvalidDataException("Unknown SeverityId: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asLong(): Long =
            _value().asNumber().getOrNull()?.let {
                if (it.toDouble() % 1 == 0.0) it.toLong() else null
            } ?: throw LangChainInvalidDataException("Value is not a Long")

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
        fun validate(): SeverityId = apply {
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

            return other is SeverityId && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** OCSF network endpoint object. */
    class SrcEndpoint
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val intermediateIps: JsonField<List<String>>,
        private val ip: JsonField<String>,
        private val port: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("intermediate_ips")
            @ExcludeMissing
            intermediateIps: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("ip") @ExcludeMissing ip: JsonField<String> = JsonMissing.of(),
            @JsonProperty("port") @ExcludeMissing port: JsonField<Long> = JsonMissing.of(),
        ) : this(intermediateIps, ip, port, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun intermediateIps(): Optional<List<String>> =
            intermediateIps.getOptional("intermediate_ips")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun ip(): Optional<String> = ip.getOptional("ip")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun port(): Optional<Long> = port.getOptional("port")

        /**
         * Returns the raw JSON value of [intermediateIps].
         *
         * Unlike [intermediateIps], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("intermediate_ips")
        @ExcludeMissing
        fun _intermediateIps(): JsonField<List<String>> = intermediateIps

        /**
         * Returns the raw JSON value of [ip].
         *
         * Unlike [ip], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ip") @ExcludeMissing fun _ip(): JsonField<String> = ip

        /**
         * Returns the raw JSON value of [port].
         *
         * Unlike [port], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("port") @ExcludeMissing fun _port(): JsonField<Long> = port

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
             * Returns a mutable builder for constructing an instance of [SrcEndpoint].
             *
             * The following fields are required:
             * ```java
             * .intermediateIps()
             * .ip()
             * .port()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SrcEndpoint]. */
        class Builder internal constructor() {

            private var intermediateIps: JsonField<MutableList<String>>? = null
            private var ip: JsonField<String>? = null
            private var port: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(srcEndpoint: SrcEndpoint) = apply {
                intermediateIps = srcEndpoint.intermediateIps.map { it.toMutableList() }
                ip = srcEndpoint.ip
                port = srcEndpoint.port
                additionalProperties = srcEndpoint.additionalProperties.toMutableMap()
            }

            fun intermediateIps(intermediateIps: List<String>?) =
                intermediateIps(JsonField.ofNullable(intermediateIps))

            /** Alias for calling [Builder.intermediateIps] with `intermediateIps.orElse(null)`. */
            fun intermediateIps(intermediateIps: Optional<List<String>>) =
                intermediateIps(intermediateIps.getOrNull())

            /**
             * Sets [Builder.intermediateIps] to an arbitrary JSON value.
             *
             * You should usually call [Builder.intermediateIps] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun intermediateIps(intermediateIps: JsonField<List<String>>) = apply {
                this.intermediateIps = intermediateIps.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [intermediateIps].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addIntermediateIp(intermediateIp: String) = apply {
                intermediateIps =
                    (intermediateIps ?: JsonField.of(mutableListOf())).also {
                        checkKnown("intermediateIps", it).add(intermediateIp)
                    }
            }

            fun ip(ip: String?) = ip(JsonField.ofNullable(ip))

            /** Alias for calling [Builder.ip] with `ip.orElse(null)`. */
            fun ip(ip: Optional<String>) = ip(ip.getOrNull())

            /**
             * Sets [Builder.ip] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ip] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun ip(ip: JsonField<String>) = apply { this.ip = ip }

            fun port(port: Long?) = port(JsonField.ofNullable(port))

            /**
             * Alias for [Builder.port].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun port(port: Long) = port(port as Long?)

            /** Alias for calling [Builder.port] with `port.orElse(null)`. */
            fun port(port: Optional<Long>) = port(port.getOrNull())

            /**
             * Sets [Builder.port] to an arbitrary JSON value.
             *
             * You should usually call [Builder.port] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun port(port: JsonField<Long>) = apply { this.port = port }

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
             * Returns an immutable instance of [SrcEndpoint].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .intermediateIps()
             * .ip()
             * .port()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SrcEndpoint =
                SrcEndpoint(
                    checkRequired("intermediateIps", intermediateIps).map { it.toImmutable() },
                    checkRequired("ip", ip),
                    checkRequired("port", port),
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
        fun validate(): SrcEndpoint = apply {
            if (validated) {
                return@apply
            }

            intermediateIps()
            ip()
            port()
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
            (intermediateIps.asKnown().getOrNull()?.size ?: 0) +
                (if (ip.asKnown().isPresent) 1 else 0) +
                (if (port.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SrcEndpoint &&
                intermediateIps == other.intermediateIps &&
                ip == other.ip &&
                port == other.port &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(intermediateIps, ip, port, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SrcEndpoint{intermediateIps=$intermediateIps, ip=$ip, port=$port, additionalProperties=$additionalProperties}"
    }

    /** Status values for OCSF events. */
    class StatusId @JsonCreator private constructor(private val value: JsonField<Long>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<Long> = value

        companion object {

            @JvmField val _0 = of(0L)

            @JvmField val _1 = of(1L)

            @JvmField val _2 = of(2L)

            @JvmField val _99 = of(99L)

            @JvmStatic fun of(value: Long) = StatusId(JsonField.of(value))
        }

        /** An enum containing [StatusId]'s known values. */
        enum class Known {
            _0,
            _1,
            _2,
            _99,
        }

        /**
         * An enum containing [StatusId]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [StatusId] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _0,
            _1,
            _2,
            _99,
            /** An enum member indicating that [StatusId] was instantiated with an unknown value. */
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
                _0 -> Value._0
                _1 -> Value._1
                _2 -> Value._2
                _99 -> Value._99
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
                _0 -> Known._0
                _1 -> Known._1
                _2 -> Known._2
                _99 -> Known._99
                else -> throw LangChainInvalidDataException("Unknown StatusId: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asLong(): Long =
            _value().asNumber().getOrNull()?.let {
                if (it.toDouble() % 1 == 0.0) it.toLong() else null
            } ?: throw LangChainInvalidDataException("Value is not a Long")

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
        fun validate(): StatusId = apply {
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

            return other is StatusId && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** OCSF type UIDs for API Activity (class_uid * 100 + activity_id). */
    class TypeUid @JsonCreator private constructor(private val value: JsonField<Long>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<Long> = value

        companion object {

            @JvmField val _600300 = of(600300L)

            @JvmField val _600301 = of(600301L)

            @JvmField val _600302 = of(600302L)

            @JvmField val _600303 = of(600303L)

            @JvmField val _600304 = of(600304L)

            @JvmField val _600399 = of(600399L)

            @JvmStatic fun of(value: Long) = TypeUid(JsonField.of(value))
        }

        /** An enum containing [TypeUid]'s known values. */
        enum class Known {
            _600300,
            _600301,
            _600302,
            _600303,
            _600304,
            _600399,
        }

        /**
         * An enum containing [TypeUid]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [TypeUid] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            _600300,
            _600301,
            _600302,
            _600303,
            _600304,
            _600399,
            /** An enum member indicating that [TypeUid] was instantiated with an unknown value. */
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
                _600300 -> Value._600300
                _600301 -> Value._600301
                _600302 -> Value._600302
                _600303 -> Value._600303
                _600304 -> Value._600304
                _600399 -> Value._600399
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
                _600300 -> Known._600300
                _600301 -> Known._600301
                _600302 -> Known._600302
                _600303 -> Known._600303
                _600304 -> Known._600304
                _600399 -> Known._600399
                else -> throw LangChainInvalidDataException("Unknown TypeUid: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * @throws LangChainInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asLong(): Long =
            _value().asNumber().getOrNull()?.let {
                if (it.toDouble() % 1 == 0.0) it.toLong() else null
            } ?: throw LangChainInvalidDataException("Value is not a Long")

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
        fun validate(): TypeUid = apply {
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

            return other is TypeUid && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * OCSF unmapped attribute for source-specific data.
     *
     * Reference: https://schema.ocsf.io/1.7.0/classes/base_event
     */
    class Unmapped
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val originalAuditLog: JsonField<OriginalAuditLog>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("original_audit_log")
            @ExcludeMissing
            originalAuditLog: JsonField<OriginalAuditLog> = JsonMissing.of()
        ) : this(originalAuditLog, mutableMapOf())

        /**
         * Represents an audit log message.
         *
         * Indexed columns are individual DB columns. All other fields (request_method,
         * request_path, client_host, etc.) live in the enrichments JSONB column.
         *
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun originalAuditLog(): OriginalAuditLog =
            originalAuditLog.getRequired("original_audit_log")

        /**
         * Returns the raw JSON value of [originalAuditLog].
         *
         * Unlike [originalAuditLog], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("original_audit_log")
        @ExcludeMissing
        fun _originalAuditLog(): JsonField<OriginalAuditLog> = originalAuditLog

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
             * Returns a mutable builder for constructing an instance of [Unmapped].
             *
             * The following fields are required:
             * ```java
             * .originalAuditLog()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Unmapped]. */
        class Builder internal constructor() {

            private var originalAuditLog: JsonField<OriginalAuditLog>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(unmapped: Unmapped) = apply {
                originalAuditLog = unmapped.originalAuditLog
                additionalProperties = unmapped.additionalProperties.toMutableMap()
            }

            /**
             * Represents an audit log message.
             *
             * Indexed columns are individual DB columns. All other fields (request_method,
             * request_path, client_host, etc.) live in the enrichments JSONB column.
             */
            fun originalAuditLog(originalAuditLog: OriginalAuditLog) =
                originalAuditLog(JsonField.of(originalAuditLog))

            /**
             * Sets [Builder.originalAuditLog] to an arbitrary JSON value.
             *
             * You should usually call [Builder.originalAuditLog] with a well-typed
             * [OriginalAuditLog] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun originalAuditLog(originalAuditLog: JsonField<OriginalAuditLog>) = apply {
                this.originalAuditLog = originalAuditLog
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
             * Returns an immutable instance of [Unmapped].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .originalAuditLog()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Unmapped =
                Unmapped(
                    checkRequired("originalAuditLog", originalAuditLog),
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
        fun validate(): Unmapped = apply {
            if (validated) {
                return@apply
            }

            originalAuditLog().validate()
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
        internal fun validity(): Int = (originalAuditLog.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * Represents an audit log message.
         *
         * Indexed columns are individual DB columns. All other fields (request_method,
         * request_path, client_host, etc.) live in the enrichments JSONB column.
         */
        class OriginalAuditLog
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val apiKeyId: JsonField<String>,
            private val enrichments: JsonField<Enrichments>,
            private val lsUserId: JsonField<String>,
            private val operationName: JsonField<String>,
            private val operationSucceeded: JsonField<Boolean>,
            private val organizationId: JsonField<String>,
            private val requestTime: JsonField<OffsetDateTime>,
            private val userId: JsonField<String>,
            private val workspaceId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("api_key_id")
                @ExcludeMissing
                apiKeyId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("enrichments")
                @ExcludeMissing
                enrichments: JsonField<Enrichments> = JsonMissing.of(),
                @JsonProperty("ls_user_id")
                @ExcludeMissing
                lsUserId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("operation_name")
                @ExcludeMissing
                operationName: JsonField<String> = JsonMissing.of(),
                @JsonProperty("operation_succeeded")
                @ExcludeMissing
                operationSucceeded: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("organization_id")
                @ExcludeMissing
                organizationId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("request_time")
                @ExcludeMissing
                requestTime: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("user_id")
                @ExcludeMissing
                userId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("workspace_id")
                @ExcludeMissing
                workspaceId: JsonField<String> = JsonMissing.of(),
            ) : this(
                id,
                apiKeyId,
                enrichments,
                lsUserId,
                operationName,
                operationSucceeded,
                organizationId,
                requestTime,
                userId,
                workspaceId,
                mutableMapOf(),
            )

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun apiKeyId(): Optional<String> = apiKeyId.getOptional("api_key_id")

            /**
             * Non-indexed request metadata stored in the enrichments JSONB column.
             *
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun enrichments(): Optional<Enrichments> = enrichments.getOptional("enrichments")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun lsUserId(): Optional<String> = lsUserId.getOptional("ls_user_id")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun operationName(): String = operationName.getRequired("operation_name")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun operationSucceeded(): Optional<Boolean> =
                operationSucceeded.getOptional("operation_succeeded")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun organizationId(): Optional<String> = organizationId.getOptional("organization_id")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun requestTime(): OffsetDateTime = requestTime.getRequired("request_time")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun userId(): Optional<String> = userId.getOptional("user_id")

            /**
             * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun workspaceId(): Optional<String> = workspaceId.getOptional("workspace_id")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [apiKeyId].
             *
             * Unlike [apiKeyId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("api_key_id")
            @ExcludeMissing
            fun _apiKeyId(): JsonField<String> = apiKeyId

            /**
             * Returns the raw JSON value of [enrichments].
             *
             * Unlike [enrichments], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("enrichments")
            @ExcludeMissing
            fun _enrichments(): JsonField<Enrichments> = enrichments

            /**
             * Returns the raw JSON value of [lsUserId].
             *
             * Unlike [lsUserId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("ls_user_id")
            @ExcludeMissing
            fun _lsUserId(): JsonField<String> = lsUserId

            /**
             * Returns the raw JSON value of [operationName].
             *
             * Unlike [operationName], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("operation_name")
            @ExcludeMissing
            fun _operationName(): JsonField<String> = operationName

            /**
             * Returns the raw JSON value of [operationSucceeded].
             *
             * Unlike [operationSucceeded], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("operation_succeeded")
            @ExcludeMissing
            fun _operationSucceeded(): JsonField<Boolean> = operationSucceeded

            /**
             * Returns the raw JSON value of [organizationId].
             *
             * Unlike [organizationId], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("organization_id")
            @ExcludeMissing
            fun _organizationId(): JsonField<String> = organizationId

            /**
             * Returns the raw JSON value of [requestTime].
             *
             * Unlike [requestTime], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("request_time")
            @ExcludeMissing
            fun _requestTime(): JsonField<OffsetDateTime> = requestTime

            /**
             * Returns the raw JSON value of [userId].
             *
             * Unlike [userId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

            /**
             * Returns the raw JSON value of [workspaceId].
             *
             * Unlike [workspaceId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("workspace_id")
            @ExcludeMissing
            fun _workspaceId(): JsonField<String> = workspaceId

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
                 * Returns a mutable builder for constructing an instance of [OriginalAuditLog].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .apiKeyId()
                 * .enrichments()
                 * .lsUserId()
                 * .operationName()
                 * .operationSucceeded()
                 * .organizationId()
                 * .requestTime()
                 * .userId()
                 * .workspaceId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [OriginalAuditLog]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var apiKeyId: JsonField<String>? = null
                private var enrichments: JsonField<Enrichments>? = null
                private var lsUserId: JsonField<String>? = null
                private var operationName: JsonField<String>? = null
                private var operationSucceeded: JsonField<Boolean>? = null
                private var organizationId: JsonField<String>? = null
                private var requestTime: JsonField<OffsetDateTime>? = null
                private var userId: JsonField<String>? = null
                private var workspaceId: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(originalAuditLog: OriginalAuditLog) = apply {
                    id = originalAuditLog.id
                    apiKeyId = originalAuditLog.apiKeyId
                    enrichments = originalAuditLog.enrichments
                    lsUserId = originalAuditLog.lsUserId
                    operationName = originalAuditLog.operationName
                    operationSucceeded = originalAuditLog.operationSucceeded
                    organizationId = originalAuditLog.organizationId
                    requestTime = originalAuditLog.requestTime
                    userId = originalAuditLog.userId
                    workspaceId = originalAuditLog.workspaceId
                    additionalProperties = originalAuditLog.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun apiKeyId(apiKeyId: String?) = apiKeyId(JsonField.ofNullable(apiKeyId))

                /** Alias for calling [Builder.apiKeyId] with `apiKeyId.orElse(null)`. */
                fun apiKeyId(apiKeyId: Optional<String>) = apiKeyId(apiKeyId.getOrNull())

                /**
                 * Sets [Builder.apiKeyId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.apiKeyId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun apiKeyId(apiKeyId: JsonField<String>) = apply { this.apiKeyId = apiKeyId }

                /** Non-indexed request metadata stored in the enrichments JSONB column. */
                fun enrichments(enrichments: Enrichments?) =
                    enrichments(JsonField.ofNullable(enrichments))

                /** Alias for calling [Builder.enrichments] with `enrichments.orElse(null)`. */
                fun enrichments(enrichments: Optional<Enrichments>) =
                    enrichments(enrichments.getOrNull())

                /**
                 * Sets [Builder.enrichments] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.enrichments] with a well-typed [Enrichments]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun enrichments(enrichments: JsonField<Enrichments>) = apply {
                    this.enrichments = enrichments
                }

                fun lsUserId(lsUserId: String?) = lsUserId(JsonField.ofNullable(lsUserId))

                /** Alias for calling [Builder.lsUserId] with `lsUserId.orElse(null)`. */
                fun lsUserId(lsUserId: Optional<String>) = lsUserId(lsUserId.getOrNull())

                /**
                 * Sets [Builder.lsUserId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.lsUserId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun lsUserId(lsUserId: JsonField<String>) = apply { this.lsUserId = lsUserId }

                fun operationName(operationName: String) =
                    operationName(JsonField.of(operationName))

                /**
                 * Sets [Builder.operationName] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.operationName] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun operationName(operationName: JsonField<String>) = apply {
                    this.operationName = operationName
                }

                fun operationSucceeded(operationSucceeded: Boolean?) =
                    operationSucceeded(JsonField.ofNullable(operationSucceeded))

                /**
                 * Alias for [Builder.operationSucceeded].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun operationSucceeded(operationSucceeded: Boolean) =
                    operationSucceeded(operationSucceeded as Boolean?)

                /**
                 * Alias for calling [Builder.operationSucceeded] with
                 * `operationSucceeded.orElse(null)`.
                 */
                fun operationSucceeded(operationSucceeded: Optional<Boolean>) =
                    operationSucceeded(operationSucceeded.getOrNull())

                /**
                 * Sets [Builder.operationSucceeded] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.operationSucceeded] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun operationSucceeded(operationSucceeded: JsonField<Boolean>) = apply {
                    this.operationSucceeded = operationSucceeded
                }

                fun organizationId(organizationId: String?) =
                    organizationId(JsonField.ofNullable(organizationId))

                /**
                 * Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`.
                 */
                fun organizationId(organizationId: Optional<String>) =
                    organizationId(organizationId.getOrNull())

                /**
                 * Sets [Builder.organizationId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.organizationId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun organizationId(organizationId: JsonField<String>) = apply {
                    this.organizationId = organizationId
                }

                fun requestTime(requestTime: OffsetDateTime) =
                    requestTime(JsonField.of(requestTime))

                /**
                 * Sets [Builder.requestTime] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.requestTime] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun requestTime(requestTime: JsonField<OffsetDateTime>) = apply {
                    this.requestTime = requestTime
                }

                fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

                /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
                fun userId(userId: Optional<String>) = userId(userId.getOrNull())

                /**
                 * Sets [Builder.userId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.userId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun userId(userId: JsonField<String>) = apply { this.userId = userId }

                fun workspaceId(workspaceId: String?) =
                    workspaceId(JsonField.ofNullable(workspaceId))

                /** Alias for calling [Builder.workspaceId] with `workspaceId.orElse(null)`. */
                fun workspaceId(workspaceId: Optional<String>) =
                    workspaceId(workspaceId.getOrNull())

                /**
                 * Sets [Builder.workspaceId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.workspaceId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun workspaceId(workspaceId: JsonField<String>) = apply {
                    this.workspaceId = workspaceId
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
                 * Returns an immutable instance of [OriginalAuditLog].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .apiKeyId()
                 * .enrichments()
                 * .lsUserId()
                 * .operationName()
                 * .operationSucceeded()
                 * .organizationId()
                 * .requestTime()
                 * .userId()
                 * .workspaceId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): OriginalAuditLog =
                    OriginalAuditLog(
                        checkRequired("id", id),
                        checkRequired("apiKeyId", apiKeyId),
                        checkRequired("enrichments", enrichments),
                        checkRequired("lsUserId", lsUserId),
                        checkRequired("operationName", operationName),
                        checkRequired("operationSucceeded", operationSucceeded),
                        checkRequired("organizationId", organizationId),
                        checkRequired("requestTime", requestTime),
                        checkRequired("userId", userId),
                        checkRequired("workspaceId", workspaceId),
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
            fun validate(): OriginalAuditLog = apply {
                if (validated) {
                    return@apply
                }

                id()
                apiKeyId()
                enrichments().ifPresent { it.validate() }
                lsUserId()
                operationName()
                operationSucceeded()
                organizationId()
                requestTime()
                userId()
                workspaceId()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (apiKeyId.asKnown().isPresent) 1 else 0) +
                    (enrichments.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (lsUserId.asKnown().isPresent) 1 else 0) +
                    (if (operationName.asKnown().isPresent) 1 else 0) +
                    (if (operationSucceeded.asKnown().isPresent) 1 else 0) +
                    (if (organizationId.asKnown().isPresent) 1 else 0) +
                    (if (requestTime.asKnown().isPresent) 1 else 0) +
                    (if (userId.asKnown().isPresent) 1 else 0) +
                    (if (workspaceId.asKnown().isPresent) 1 else 0)

            /** Non-indexed request metadata stored in the enrichments JSONB column. */
            class Enrichments
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val agentAccessToken: JsonField<AgentAccessToken>,
                private val agentCheck: JsonField<AgentCheck>,
                private val caller: JsonField<String>,
                private val clientHost: JsonField<String>,
                private val clientPort: JsonField<Long>,
                private val delegatedFromFunctionId: JsonField<String>,
                private val delegatedFromSandboxId: JsonField<String>,
                private val durationMilliseconds: JsonField<Long>,
                private val federatedAgentAccessToken: JsonField<FederatedAgentAccessToken>,
                private val federatedWorkload: JsonField<FederatedWorkload>,
                private val gateway: JsonField<Gateway>,
                private val isToolError: JsonField<Boolean>,
                private val requestMethod: JsonField<String>,
                private val requestPath: JsonField<String>,
                private val resourceIds: JsonField<List<String>>,
                private val resourceOwnerLsUserId: JsonField<String>,
                private val responseStatusCode: JsonField<Long>,
                private val sandboxCluster: JsonField<SandboxCluster>,
                private val server: JsonField<Server>,
                private val simulation: JsonField<Simulation>,
                private val ssoProvisioning: JsonField<SsoProvisioning>,
                private val toolName: JsonField<String>,
                private val upstream: JsonField<Upstream>,
                private val userAgent: JsonField<String>,
                private val workloadTokenExchange: JsonField<WorkloadTokenExchange>,
                private val workspaceIds: JsonField<List<String>>,
                private val xForwardedFor: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("agent_access_token")
                    @ExcludeMissing
                    agentAccessToken: JsonField<AgentAccessToken> = JsonMissing.of(),
                    @JsonProperty("agent_check")
                    @ExcludeMissing
                    agentCheck: JsonField<AgentCheck> = JsonMissing.of(),
                    @JsonProperty("caller")
                    @ExcludeMissing
                    caller: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("client_host")
                    @ExcludeMissing
                    clientHost: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("client_port")
                    @ExcludeMissing
                    clientPort: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("delegated_from_function_id")
                    @ExcludeMissing
                    delegatedFromFunctionId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("delegated_from_sandbox_id")
                    @ExcludeMissing
                    delegatedFromSandboxId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("duration_milliseconds")
                    @ExcludeMissing
                    durationMilliseconds: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("federated_agent_access_token")
                    @ExcludeMissing
                    federatedAgentAccessToken: JsonField<FederatedAgentAccessToken> =
                        JsonMissing.of(),
                    @JsonProperty("federated_workload")
                    @ExcludeMissing
                    federatedWorkload: JsonField<FederatedWorkload> = JsonMissing.of(),
                    @JsonProperty("gateway")
                    @ExcludeMissing
                    gateway: JsonField<Gateway> = JsonMissing.of(),
                    @JsonProperty("is_tool_error")
                    @ExcludeMissing
                    isToolError: JsonField<Boolean> = JsonMissing.of(),
                    @JsonProperty("request_method")
                    @ExcludeMissing
                    requestMethod: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("request_path")
                    @ExcludeMissing
                    requestPath: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("resource_ids")
                    @ExcludeMissing
                    resourceIds: JsonField<List<String>> = JsonMissing.of(),
                    @JsonProperty("resource_owner_ls_user_id")
                    @ExcludeMissing
                    resourceOwnerLsUserId: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("response_status_code")
                    @ExcludeMissing
                    responseStatusCode: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("sandbox_cluster")
                    @ExcludeMissing
                    sandboxCluster: JsonField<SandboxCluster> = JsonMissing.of(),
                    @JsonProperty("server")
                    @ExcludeMissing
                    server: JsonField<Server> = JsonMissing.of(),
                    @JsonProperty("simulation")
                    @ExcludeMissing
                    simulation: JsonField<Simulation> = JsonMissing.of(),
                    @JsonProperty("sso_provisioning")
                    @ExcludeMissing
                    ssoProvisioning: JsonField<SsoProvisioning> = JsonMissing.of(),
                    @JsonProperty("tool_name")
                    @ExcludeMissing
                    toolName: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("upstream")
                    @ExcludeMissing
                    upstream: JsonField<Upstream> = JsonMissing.of(),
                    @JsonProperty("user_agent")
                    @ExcludeMissing
                    userAgent: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("workload_token_exchange")
                    @ExcludeMissing
                    workloadTokenExchange: JsonField<WorkloadTokenExchange> = JsonMissing.of(),
                    @JsonProperty("workspace_ids")
                    @ExcludeMissing
                    workspaceIds: JsonField<List<String>> = JsonMissing.of(),
                    @JsonProperty("x_forwarded_for")
                    @ExcludeMissing
                    xForwardedFor: JsonField<String> = JsonMissing.of(),
                ) : this(
                    agentAccessToken,
                    agentCheck,
                    caller,
                    clientHost,
                    clientPort,
                    delegatedFromFunctionId,
                    delegatedFromSandboxId,
                    durationMilliseconds,
                    federatedAgentAccessToken,
                    federatedWorkload,
                    gateway,
                    isToolError,
                    requestMethod,
                    requestPath,
                    resourceIds,
                    resourceOwnerLsUserId,
                    responseStatusCode,
                    sandboxCluster,
                    server,
                    simulation,
                    ssoProvisioning,
                    toolName,
                    upstream,
                    userAgent,
                    workloadTokenExchange,
                    workspaceIds,
                    xForwardedFor,
                    mutableMapOf(),
                )

                /**
                 * Claims of a minted agent access token. Never the token itself.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun agentAccessToken(): Optional<AgentAccessToken> =
                    agentAccessToken.getOptional("agent_access_token")

                /**
                 * Agent a request was refused or flagged for, or ran as, and how the request named
                 * it.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun agentCheck(): Optional<AgentCheck> = agentCheck.getOptional("agent_check")

                /**
                 * LangSmith product that made the request, as reported by the caller.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun caller(): Optional<String> = caller.getOptional("caller")

                /**
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun clientHost(): Optional<String> = clientHost.getOptional("client_host")

                /**
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun clientPort(): Optional<Long> = clientPort.getOptional("client_port")

                /**
                 * Function whose access-delegation grant the call was made under, set when the
                 * delegating sandbox was one of its instances.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun delegatedFromFunctionId(): Optional<String> =
                    delegatedFromFunctionId.getOptional("delegated_from_function_id")

                /**
                 * Sandbox that made the call under an access-delegation grant, set when the actor
                 * fields name its delegator rather than a user acting directly.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun delegatedFromSandboxId(): Optional<String> =
                    delegatedFromSandboxId.getOptional("delegated_from_sandbox_id")

                /**
                 * Time the server took to handle the request, in milliseconds.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun durationMilliseconds(): Optional<Long> =
                    durationMilliseconds.getOptional("duration_milliseconds")

                /**
                 * Claims of a token minted for a federated agent without a deployment.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun federatedAgentAccessToken(): Optional<FederatedAgentAccessToken> =
                    federatedAgentAccessToken.getOptional("federated_agent_access_token")

                /**
                 * Workload that acted as a service account under a federation rule.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun federatedWorkload(): Optional<FederatedWorkload> =
                    federatedWorkload.getOptional("federated_workload")

                /**
                 * Managed Tools gateway a request went through.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun gateway(): Optional<Gateway> = gateway.getOptional("gateway")

                /**
                 * True when the invoked tool reported a failure inside a successful response.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun isToolError(): Optional<Boolean> = isToolError.getOptional("is_tool_error")

                /**
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun requestMethod(): Optional<String> = requestMethod.getOptional("request_method")

                /**
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun requestPath(): Optional<String> = requestPath.getOptional("request_path")

                /**
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun resourceIds(): Optional<List<String>> = resourceIds.getOptional("resource_ids")

                /**
                 * LangSmith user ID of the member the resource belonged to, set when that is not
                 * the actor.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun resourceOwnerLsUserId(): Optional<String> =
                    resourceOwnerLsUserId.getOptional("resource_owner_ls_user_id")

                /**
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun responseStatusCode(): Optional<Long> =
                    responseStatusCode.getOptional("response_status_code")

                /**
                 * Sandbox cluster an instance-admin registration, rotation or rotation finish
                 * wrote.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun sandboxCluster(): Optional<SandboxCluster> =
                    sandboxCluster.getOptional("sandbox_cluster")

                /**
                 * Managed Tools MCP server a request reached.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun server(): Optional<Server> = server.getOptional("server")

                /**
                 * Set when the call came from the Tool Gateway simulator. `run` called the tool as
                 * usual. `check` ran the gateway's checks and stopped before calling the server, so
                 * no tool ran even when the operation succeeded.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun simulation(): Optional<Simulation> = simulation.getOptional("simulation")

                /**
                 * Memberships SSO just-in-time provisioning created at the user's sign-in.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun ssoProvisioning(): Optional<SsoProvisioning> =
                    ssoProvisioning.getOptional("sso_provisioning")

                /**
                 * Tool the request invoked, as named by the caller.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun toolName(): Optional<String> = toolName.getOptional("tool_name")

                /**
                 * Server and tool a Managed Tools gateway routed a call to.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun upstream(): Optional<Upstream> = upstream.getOptional("upstream")

                /**
                 * User-Agent header of the request, truncated to 256 bytes.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun userAgent(): Optional<String> = userAgent.getOptional("user_agent")

                /**
                 * A workload's swap under a federation rule. Never either token.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun workloadTokenExchange(): Optional<WorkloadTokenExchange> =
                    workloadTokenExchange.getOptional("workload_token_exchange")

                /**
                 * Workspaces the organization had when its deletion was requested.
                 *
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun workspaceIds(): Optional<List<String>> =
                    workspaceIds.getOptional("workspace_ids")

                /**
                 * @throws LangChainInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun xForwardedFor(): Optional<String> = xForwardedFor.getOptional("x_forwarded_for")

                /**
                 * Returns the raw JSON value of [agentAccessToken].
                 *
                 * Unlike [agentAccessToken], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("agent_access_token")
                @ExcludeMissing
                fun _agentAccessToken(): JsonField<AgentAccessToken> = agentAccessToken

                /**
                 * Returns the raw JSON value of [agentCheck].
                 *
                 * Unlike [agentCheck], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("agent_check")
                @ExcludeMissing
                fun _agentCheck(): JsonField<AgentCheck> = agentCheck

                /**
                 * Returns the raw JSON value of [caller].
                 *
                 * Unlike [caller], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("caller") @ExcludeMissing fun _caller(): JsonField<String> = caller

                /**
                 * Returns the raw JSON value of [clientHost].
                 *
                 * Unlike [clientHost], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("client_host")
                @ExcludeMissing
                fun _clientHost(): JsonField<String> = clientHost

                /**
                 * Returns the raw JSON value of [clientPort].
                 *
                 * Unlike [clientPort], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("client_port")
                @ExcludeMissing
                fun _clientPort(): JsonField<Long> = clientPort

                /**
                 * Returns the raw JSON value of [delegatedFromFunctionId].
                 *
                 * Unlike [delegatedFromFunctionId], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("delegated_from_function_id")
                @ExcludeMissing
                fun _delegatedFromFunctionId(): JsonField<String> = delegatedFromFunctionId

                /**
                 * Returns the raw JSON value of [delegatedFromSandboxId].
                 *
                 * Unlike [delegatedFromSandboxId], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("delegated_from_sandbox_id")
                @ExcludeMissing
                fun _delegatedFromSandboxId(): JsonField<String> = delegatedFromSandboxId

                /**
                 * Returns the raw JSON value of [durationMilliseconds].
                 *
                 * Unlike [durationMilliseconds], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("duration_milliseconds")
                @ExcludeMissing
                fun _durationMilliseconds(): JsonField<Long> = durationMilliseconds

                /**
                 * Returns the raw JSON value of [federatedAgentAccessToken].
                 *
                 * Unlike [federatedAgentAccessToken], this method doesn't throw if the JSON field
                 * has an unexpected type.
                 */
                @JsonProperty("federated_agent_access_token")
                @ExcludeMissing
                fun _federatedAgentAccessToken(): JsonField<FederatedAgentAccessToken> =
                    federatedAgentAccessToken

                /**
                 * Returns the raw JSON value of [federatedWorkload].
                 *
                 * Unlike [federatedWorkload], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("federated_workload")
                @ExcludeMissing
                fun _federatedWorkload(): JsonField<FederatedWorkload> = federatedWorkload

                /**
                 * Returns the raw JSON value of [gateway].
                 *
                 * Unlike [gateway], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("gateway")
                @ExcludeMissing
                fun _gateway(): JsonField<Gateway> = gateway

                /**
                 * Returns the raw JSON value of [isToolError].
                 *
                 * Unlike [isToolError], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("is_tool_error")
                @ExcludeMissing
                fun _isToolError(): JsonField<Boolean> = isToolError

                /**
                 * Returns the raw JSON value of [requestMethod].
                 *
                 * Unlike [requestMethod], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("request_method")
                @ExcludeMissing
                fun _requestMethod(): JsonField<String> = requestMethod

                /**
                 * Returns the raw JSON value of [requestPath].
                 *
                 * Unlike [requestPath], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("request_path")
                @ExcludeMissing
                fun _requestPath(): JsonField<String> = requestPath

                /**
                 * Returns the raw JSON value of [resourceIds].
                 *
                 * Unlike [resourceIds], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("resource_ids")
                @ExcludeMissing
                fun _resourceIds(): JsonField<List<String>> = resourceIds

                /**
                 * Returns the raw JSON value of [resourceOwnerLsUserId].
                 *
                 * Unlike [resourceOwnerLsUserId], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("resource_owner_ls_user_id")
                @ExcludeMissing
                fun _resourceOwnerLsUserId(): JsonField<String> = resourceOwnerLsUserId

                /**
                 * Returns the raw JSON value of [responseStatusCode].
                 *
                 * Unlike [responseStatusCode], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("response_status_code")
                @ExcludeMissing
                fun _responseStatusCode(): JsonField<Long> = responseStatusCode

                /**
                 * Returns the raw JSON value of [sandboxCluster].
                 *
                 * Unlike [sandboxCluster], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("sandbox_cluster")
                @ExcludeMissing
                fun _sandboxCluster(): JsonField<SandboxCluster> = sandboxCluster

                /**
                 * Returns the raw JSON value of [server].
                 *
                 * Unlike [server], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("server") @ExcludeMissing fun _server(): JsonField<Server> = server

                /**
                 * Returns the raw JSON value of [simulation].
                 *
                 * Unlike [simulation], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("simulation")
                @ExcludeMissing
                fun _simulation(): JsonField<Simulation> = simulation

                /**
                 * Returns the raw JSON value of [ssoProvisioning].
                 *
                 * Unlike [ssoProvisioning], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("sso_provisioning")
                @ExcludeMissing
                fun _ssoProvisioning(): JsonField<SsoProvisioning> = ssoProvisioning

                /**
                 * Returns the raw JSON value of [toolName].
                 *
                 * Unlike [toolName], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("tool_name")
                @ExcludeMissing
                fun _toolName(): JsonField<String> = toolName

                /**
                 * Returns the raw JSON value of [upstream].
                 *
                 * Unlike [upstream], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("upstream")
                @ExcludeMissing
                fun _upstream(): JsonField<Upstream> = upstream

                /**
                 * Returns the raw JSON value of [userAgent].
                 *
                 * Unlike [userAgent], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("user_agent")
                @ExcludeMissing
                fun _userAgent(): JsonField<String> = userAgent

                /**
                 * Returns the raw JSON value of [workloadTokenExchange].
                 *
                 * Unlike [workloadTokenExchange], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("workload_token_exchange")
                @ExcludeMissing
                fun _workloadTokenExchange(): JsonField<WorkloadTokenExchange> =
                    workloadTokenExchange

                /**
                 * Returns the raw JSON value of [workspaceIds].
                 *
                 * Unlike [workspaceIds], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("workspace_ids")
                @ExcludeMissing
                fun _workspaceIds(): JsonField<List<String>> = workspaceIds

                /**
                 * Returns the raw JSON value of [xForwardedFor].
                 *
                 * Unlike [xForwardedFor], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("x_forwarded_for")
                @ExcludeMissing
                fun _xForwardedFor(): JsonField<String> = xForwardedFor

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

                    /** Returns a mutable builder for constructing an instance of [Enrichments]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Enrichments]. */
                class Builder internal constructor() {

                    private var agentAccessToken: JsonField<AgentAccessToken> = JsonMissing.of()
                    private var agentCheck: JsonField<AgentCheck> = JsonMissing.of()
                    private var caller: JsonField<String> = JsonMissing.of()
                    private var clientHost: JsonField<String> = JsonMissing.of()
                    private var clientPort: JsonField<Long> = JsonMissing.of()
                    private var delegatedFromFunctionId: JsonField<String> = JsonMissing.of()
                    private var delegatedFromSandboxId: JsonField<String> = JsonMissing.of()
                    private var durationMilliseconds: JsonField<Long> = JsonMissing.of()
                    private var federatedAgentAccessToken: JsonField<FederatedAgentAccessToken> =
                        JsonMissing.of()
                    private var federatedWorkload: JsonField<FederatedWorkload> = JsonMissing.of()
                    private var gateway: JsonField<Gateway> = JsonMissing.of()
                    private var isToolError: JsonField<Boolean> = JsonMissing.of()
                    private var requestMethod: JsonField<String> = JsonMissing.of()
                    private var requestPath: JsonField<String> = JsonMissing.of()
                    private var resourceIds: JsonField<MutableList<String>>? = null
                    private var resourceOwnerLsUserId: JsonField<String> = JsonMissing.of()
                    private var responseStatusCode: JsonField<Long> = JsonMissing.of()
                    private var sandboxCluster: JsonField<SandboxCluster> = JsonMissing.of()
                    private var server: JsonField<Server> = JsonMissing.of()
                    private var simulation: JsonField<Simulation> = JsonMissing.of()
                    private var ssoProvisioning: JsonField<SsoProvisioning> = JsonMissing.of()
                    private var toolName: JsonField<String> = JsonMissing.of()
                    private var upstream: JsonField<Upstream> = JsonMissing.of()
                    private var userAgent: JsonField<String> = JsonMissing.of()
                    private var workloadTokenExchange: JsonField<WorkloadTokenExchange> =
                        JsonMissing.of()
                    private var workspaceIds: JsonField<MutableList<String>>? = null
                    private var xForwardedFor: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(enrichments: Enrichments) = apply {
                        agentAccessToken = enrichments.agentAccessToken
                        agentCheck = enrichments.agentCheck
                        caller = enrichments.caller
                        clientHost = enrichments.clientHost
                        clientPort = enrichments.clientPort
                        delegatedFromFunctionId = enrichments.delegatedFromFunctionId
                        delegatedFromSandboxId = enrichments.delegatedFromSandboxId
                        durationMilliseconds = enrichments.durationMilliseconds
                        federatedAgentAccessToken = enrichments.federatedAgentAccessToken
                        federatedWorkload = enrichments.federatedWorkload
                        gateway = enrichments.gateway
                        isToolError = enrichments.isToolError
                        requestMethod = enrichments.requestMethod
                        requestPath = enrichments.requestPath
                        resourceIds = enrichments.resourceIds.map { it.toMutableList() }
                        resourceOwnerLsUserId = enrichments.resourceOwnerLsUserId
                        responseStatusCode = enrichments.responseStatusCode
                        sandboxCluster = enrichments.sandboxCluster
                        server = enrichments.server
                        simulation = enrichments.simulation
                        ssoProvisioning = enrichments.ssoProvisioning
                        toolName = enrichments.toolName
                        upstream = enrichments.upstream
                        userAgent = enrichments.userAgent
                        workloadTokenExchange = enrichments.workloadTokenExchange
                        workspaceIds = enrichments.workspaceIds.map { it.toMutableList() }
                        xForwardedFor = enrichments.xForwardedFor
                        additionalProperties = enrichments.additionalProperties.toMutableMap()
                    }

                    /** Claims of a minted agent access token. Never the token itself. */
                    fun agentAccessToken(agentAccessToken: AgentAccessToken?) =
                        agentAccessToken(JsonField.ofNullable(agentAccessToken))

                    /**
                     * Alias for calling [Builder.agentAccessToken] with
                     * `agentAccessToken.orElse(null)`.
                     */
                    fun agentAccessToken(agentAccessToken: Optional<AgentAccessToken>) =
                        agentAccessToken(agentAccessToken.getOrNull())

                    /**
                     * Sets [Builder.agentAccessToken] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.agentAccessToken] with a well-typed
                     * [AgentAccessToken] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun agentAccessToken(agentAccessToken: JsonField<AgentAccessToken>) = apply {
                        this.agentAccessToken = agentAccessToken
                    }

                    /**
                     * Agent a request was refused or flagged for, or ran as, and how the request
                     * named it.
                     */
                    fun agentCheck(agentCheck: AgentCheck?) =
                        agentCheck(JsonField.ofNullable(agentCheck))

                    /** Alias for calling [Builder.agentCheck] with `agentCheck.orElse(null)`. */
                    fun agentCheck(agentCheck: Optional<AgentCheck>) =
                        agentCheck(agentCheck.getOrNull())

                    /**
                     * Sets [Builder.agentCheck] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.agentCheck] with a well-typed [AgentCheck]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun agentCheck(agentCheck: JsonField<AgentCheck>) = apply {
                        this.agentCheck = agentCheck
                    }

                    /** LangSmith product that made the request, as reported by the caller. */
                    fun caller(caller: String?) = caller(JsonField.ofNullable(caller))

                    /** Alias for calling [Builder.caller] with `caller.orElse(null)`. */
                    fun caller(caller: Optional<String>) = caller(caller.getOrNull())

                    /**
                     * Sets [Builder.caller] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.caller] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun caller(caller: JsonField<String>) = apply { this.caller = caller }

                    fun clientHost(clientHost: String?) =
                        clientHost(JsonField.ofNullable(clientHost))

                    /** Alias for calling [Builder.clientHost] with `clientHost.orElse(null)`. */
                    fun clientHost(clientHost: Optional<String>) =
                        clientHost(clientHost.getOrNull())

                    /**
                     * Sets [Builder.clientHost] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.clientHost] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun clientHost(clientHost: JsonField<String>) = apply {
                        this.clientHost = clientHost
                    }

                    fun clientPort(clientPort: Long?) = clientPort(JsonField.ofNullable(clientPort))

                    /**
                     * Alias for [Builder.clientPort].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun clientPort(clientPort: Long) = clientPort(clientPort as Long?)

                    /** Alias for calling [Builder.clientPort] with `clientPort.orElse(null)`. */
                    fun clientPort(clientPort: Optional<Long>) = clientPort(clientPort.getOrNull())

                    /**
                     * Sets [Builder.clientPort] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.clientPort] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun clientPort(clientPort: JsonField<Long>) = apply {
                        this.clientPort = clientPort
                    }

                    /**
                     * Function whose access-delegation grant the call was made under, set when the
                     * delegating sandbox was one of its instances.
                     */
                    fun delegatedFromFunctionId(delegatedFromFunctionId: String?) =
                        delegatedFromFunctionId(JsonField.ofNullable(delegatedFromFunctionId))

                    /**
                     * Alias for calling [Builder.delegatedFromFunctionId] with
                     * `delegatedFromFunctionId.orElse(null)`.
                     */
                    fun delegatedFromFunctionId(delegatedFromFunctionId: Optional<String>) =
                        delegatedFromFunctionId(delegatedFromFunctionId.getOrNull())

                    /**
                     * Sets [Builder.delegatedFromFunctionId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.delegatedFromFunctionId] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun delegatedFromFunctionId(delegatedFromFunctionId: JsonField<String>) =
                        apply {
                            this.delegatedFromFunctionId = delegatedFromFunctionId
                        }

                    /**
                     * Sandbox that made the call under an access-delegation grant, set when the
                     * actor fields name its delegator rather than a user acting directly.
                     */
                    fun delegatedFromSandboxId(delegatedFromSandboxId: String?) =
                        delegatedFromSandboxId(JsonField.ofNullable(delegatedFromSandboxId))

                    /**
                     * Alias for calling [Builder.delegatedFromSandboxId] with
                     * `delegatedFromSandboxId.orElse(null)`.
                     */
                    fun delegatedFromSandboxId(delegatedFromSandboxId: Optional<String>) =
                        delegatedFromSandboxId(delegatedFromSandboxId.getOrNull())

                    /**
                     * Sets [Builder.delegatedFromSandboxId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.delegatedFromSandboxId] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun delegatedFromSandboxId(delegatedFromSandboxId: JsonField<String>) = apply {
                        this.delegatedFromSandboxId = delegatedFromSandboxId
                    }

                    /** Time the server took to handle the request, in milliseconds. */
                    fun durationMilliseconds(durationMilliseconds: Long?) =
                        durationMilliseconds(JsonField.ofNullable(durationMilliseconds))

                    /**
                     * Alias for [Builder.durationMilliseconds].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun durationMilliseconds(durationMilliseconds: Long) =
                        durationMilliseconds(durationMilliseconds as Long?)

                    /**
                     * Alias for calling [Builder.durationMilliseconds] with
                     * `durationMilliseconds.orElse(null)`.
                     */
                    fun durationMilliseconds(durationMilliseconds: Optional<Long>) =
                        durationMilliseconds(durationMilliseconds.getOrNull())

                    /**
                     * Sets [Builder.durationMilliseconds] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.durationMilliseconds] with a well-typed
                     * [Long] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun durationMilliseconds(durationMilliseconds: JsonField<Long>) = apply {
                        this.durationMilliseconds = durationMilliseconds
                    }

                    /** Claims of a token minted for a federated agent without a deployment. */
                    fun federatedAgentAccessToken(
                        federatedAgentAccessToken: FederatedAgentAccessToken?
                    ) = federatedAgentAccessToken(JsonField.ofNullable(federatedAgentAccessToken))

                    /**
                     * Alias for calling [Builder.federatedAgentAccessToken] with
                     * `federatedAgentAccessToken.orElse(null)`.
                     */
                    fun federatedAgentAccessToken(
                        federatedAgentAccessToken: Optional<FederatedAgentAccessToken>
                    ) = federatedAgentAccessToken(federatedAgentAccessToken.getOrNull())

                    /**
                     * Sets [Builder.federatedAgentAccessToken] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.federatedAgentAccessToken] with a well-typed
                     * [FederatedAgentAccessToken] value instead. This method is primarily for
                     * setting the field to an undocumented or not yet supported value.
                     */
                    fun federatedAgentAccessToken(
                        federatedAgentAccessToken: JsonField<FederatedAgentAccessToken>
                    ) = apply { this.federatedAgentAccessToken = federatedAgentAccessToken }

                    /** Workload that acted as a service account under a federation rule. */
                    fun federatedWorkload(federatedWorkload: FederatedWorkload?) =
                        federatedWorkload(JsonField.ofNullable(federatedWorkload))

                    /**
                     * Alias for calling [Builder.federatedWorkload] with
                     * `federatedWorkload.orElse(null)`.
                     */
                    fun federatedWorkload(federatedWorkload: Optional<FederatedWorkload>) =
                        federatedWorkload(federatedWorkload.getOrNull())

                    /**
                     * Sets [Builder.federatedWorkload] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.federatedWorkload] with a well-typed
                     * [FederatedWorkload] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun federatedWorkload(federatedWorkload: JsonField<FederatedWorkload>) = apply {
                        this.federatedWorkload = federatedWorkload
                    }

                    /** Managed Tools gateway a request went through. */
                    fun gateway(gateway: Gateway?) = gateway(JsonField.ofNullable(gateway))

                    /** Alias for calling [Builder.gateway] with `gateway.orElse(null)`. */
                    fun gateway(gateway: Optional<Gateway>) = gateway(gateway.getOrNull())

                    /**
                     * Sets [Builder.gateway] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.gateway] with a well-typed [Gateway] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun gateway(gateway: JsonField<Gateway>) = apply { this.gateway = gateway }

                    /**
                     * True when the invoked tool reported a failure inside a successful response.
                     */
                    fun isToolError(isToolError: Boolean) = isToolError(JsonField.of(isToolError))

                    /**
                     * Sets [Builder.isToolError] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.isToolError] with a well-typed [Boolean]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun isToolError(isToolError: JsonField<Boolean>) = apply {
                        this.isToolError = isToolError
                    }

                    fun requestMethod(requestMethod: String) =
                        requestMethod(JsonField.of(requestMethod))

                    /**
                     * Sets [Builder.requestMethod] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.requestMethod] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun requestMethod(requestMethod: JsonField<String>) = apply {
                        this.requestMethod = requestMethod
                    }

                    fun requestPath(requestPath: String) = requestPath(JsonField.of(requestPath))

                    /**
                     * Sets [Builder.requestPath] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.requestPath] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun requestPath(requestPath: JsonField<String>) = apply {
                        this.requestPath = requestPath
                    }

                    fun resourceIds(resourceIds: List<String>?) =
                        resourceIds(JsonField.ofNullable(resourceIds))

                    /** Alias for calling [Builder.resourceIds] with `resourceIds.orElse(null)`. */
                    fun resourceIds(resourceIds: Optional<List<String>>) =
                        resourceIds(resourceIds.getOrNull())

                    /**
                     * Sets [Builder.resourceIds] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.resourceIds] with a well-typed
                     * `List<String>` value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun resourceIds(resourceIds: JsonField<List<String>>) = apply {
                        this.resourceIds = resourceIds.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [resourceIds].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addResourceId(resourceId: String) = apply {
                        resourceIds =
                            (resourceIds ?: JsonField.of(mutableListOf())).also {
                                checkKnown("resourceIds", it).add(resourceId)
                            }
                    }

                    /**
                     * LangSmith user ID of the member the resource belonged to, set when that is
                     * not the actor.
                     */
                    fun resourceOwnerLsUserId(resourceOwnerLsUserId: String?) =
                        resourceOwnerLsUserId(JsonField.ofNullable(resourceOwnerLsUserId))

                    /**
                     * Alias for calling [Builder.resourceOwnerLsUserId] with
                     * `resourceOwnerLsUserId.orElse(null)`.
                     */
                    fun resourceOwnerLsUserId(resourceOwnerLsUserId: Optional<String>) =
                        resourceOwnerLsUserId(resourceOwnerLsUserId.getOrNull())

                    /**
                     * Sets [Builder.resourceOwnerLsUserId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.resourceOwnerLsUserId] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun resourceOwnerLsUserId(resourceOwnerLsUserId: JsonField<String>) = apply {
                        this.resourceOwnerLsUserId = resourceOwnerLsUserId
                    }

                    fun responseStatusCode(responseStatusCode: Long?) =
                        responseStatusCode(JsonField.ofNullable(responseStatusCode))

                    /**
                     * Alias for [Builder.responseStatusCode].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun responseStatusCode(responseStatusCode: Long) =
                        responseStatusCode(responseStatusCode as Long?)

                    /**
                     * Alias for calling [Builder.responseStatusCode] with
                     * `responseStatusCode.orElse(null)`.
                     */
                    fun responseStatusCode(responseStatusCode: Optional<Long>) =
                        responseStatusCode(responseStatusCode.getOrNull())

                    /**
                     * Sets [Builder.responseStatusCode] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.responseStatusCode] with a well-typed [Long]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun responseStatusCode(responseStatusCode: JsonField<Long>) = apply {
                        this.responseStatusCode = responseStatusCode
                    }

                    /**
                     * Sandbox cluster an instance-admin registration, rotation or rotation finish
                     * wrote.
                     */
                    fun sandboxCluster(sandboxCluster: SandboxCluster?) =
                        sandboxCluster(JsonField.ofNullable(sandboxCluster))

                    /**
                     * Alias for calling [Builder.sandboxCluster] with
                     * `sandboxCluster.orElse(null)`.
                     */
                    fun sandboxCluster(sandboxCluster: Optional<SandboxCluster>) =
                        sandboxCluster(sandboxCluster.getOrNull())

                    /**
                     * Sets [Builder.sandboxCluster] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.sandboxCluster] with a well-typed
                     * [SandboxCluster] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun sandboxCluster(sandboxCluster: JsonField<SandboxCluster>) = apply {
                        this.sandboxCluster = sandboxCluster
                    }

                    /** Managed Tools MCP server a request reached. */
                    fun server(server: Server?) = server(JsonField.ofNullable(server))

                    /** Alias for calling [Builder.server] with `server.orElse(null)`. */
                    fun server(server: Optional<Server>) = server(server.getOrNull())

                    /**
                     * Sets [Builder.server] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.server] with a well-typed [Server] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun server(server: JsonField<Server>) = apply { this.server = server }

                    /**
                     * Set when the call came from the Tool Gateway simulator. `run` called the tool
                     * as usual. `check` ran the gateway's checks and stopped before calling the
                     * server, so no tool ran even when the operation succeeded.
                     */
                    fun simulation(simulation: Simulation?) =
                        simulation(JsonField.ofNullable(simulation))

                    /** Alias for calling [Builder.simulation] with `simulation.orElse(null)`. */
                    fun simulation(simulation: Optional<Simulation>) =
                        simulation(simulation.getOrNull())

                    /**
                     * Sets [Builder.simulation] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.simulation] with a well-typed [Simulation]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun simulation(simulation: JsonField<Simulation>) = apply {
                        this.simulation = simulation
                    }

                    /** Memberships SSO just-in-time provisioning created at the user's sign-in. */
                    fun ssoProvisioning(ssoProvisioning: SsoProvisioning?) =
                        ssoProvisioning(JsonField.ofNullable(ssoProvisioning))

                    /**
                     * Alias for calling [Builder.ssoProvisioning] with
                     * `ssoProvisioning.orElse(null)`.
                     */
                    fun ssoProvisioning(ssoProvisioning: Optional<SsoProvisioning>) =
                        ssoProvisioning(ssoProvisioning.getOrNull())

                    /**
                     * Sets [Builder.ssoProvisioning] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.ssoProvisioning] with a well-typed
                     * [SsoProvisioning] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun ssoProvisioning(ssoProvisioning: JsonField<SsoProvisioning>) = apply {
                        this.ssoProvisioning = ssoProvisioning
                    }

                    /** Tool the request invoked, as named by the caller. */
                    fun toolName(toolName: String?) = toolName(JsonField.ofNullable(toolName))

                    /** Alias for calling [Builder.toolName] with `toolName.orElse(null)`. */
                    fun toolName(toolName: Optional<String>) = toolName(toolName.getOrNull())

                    /**
                     * Sets [Builder.toolName] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.toolName] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun toolName(toolName: JsonField<String>) = apply { this.toolName = toolName }

                    /** Server and tool a Managed Tools gateway routed a call to. */
                    fun upstream(upstream: Upstream?) = upstream(JsonField.ofNullable(upstream))

                    /** Alias for calling [Builder.upstream] with `upstream.orElse(null)`. */
                    fun upstream(upstream: Optional<Upstream>) = upstream(upstream.getOrNull())

                    /**
                     * Sets [Builder.upstream] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.upstream] with a well-typed [Upstream] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun upstream(upstream: JsonField<Upstream>) = apply { this.upstream = upstream }

                    /** User-Agent header of the request, truncated to 256 bytes. */
                    fun userAgent(userAgent: String?) = userAgent(JsonField.ofNullable(userAgent))

                    /** Alias for calling [Builder.userAgent] with `userAgent.orElse(null)`. */
                    fun userAgent(userAgent: Optional<String>) = userAgent(userAgent.getOrNull())

                    /**
                     * Sets [Builder.userAgent] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.userAgent] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun userAgent(userAgent: JsonField<String>) = apply {
                        this.userAgent = userAgent
                    }

                    /** A workload's swap under a federation rule. Never either token. */
                    fun workloadTokenExchange(workloadTokenExchange: WorkloadTokenExchange?) =
                        workloadTokenExchange(JsonField.ofNullable(workloadTokenExchange))

                    /**
                     * Alias for calling [Builder.workloadTokenExchange] with
                     * `workloadTokenExchange.orElse(null)`.
                     */
                    fun workloadTokenExchange(
                        workloadTokenExchange: Optional<WorkloadTokenExchange>
                    ) = workloadTokenExchange(workloadTokenExchange.getOrNull())

                    /**
                     * Sets [Builder.workloadTokenExchange] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.workloadTokenExchange] with a well-typed
                     * [WorkloadTokenExchange] value instead. This method is primarily for setting
                     * the field to an undocumented or not yet supported value.
                     */
                    fun workloadTokenExchange(
                        workloadTokenExchange: JsonField<WorkloadTokenExchange>
                    ) = apply { this.workloadTokenExchange = workloadTokenExchange }

                    /** Workspaces the organization had when its deletion was requested. */
                    fun workspaceIds(workspaceIds: List<String>?) =
                        workspaceIds(JsonField.ofNullable(workspaceIds))

                    /**
                     * Alias for calling [Builder.workspaceIds] with `workspaceIds.orElse(null)`.
                     */
                    fun workspaceIds(workspaceIds: Optional<List<String>>) =
                        workspaceIds(workspaceIds.getOrNull())

                    /**
                     * Sets [Builder.workspaceIds] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.workspaceIds] with a well-typed
                     * `List<String>` value instead. This method is primarily for setting the field
                     * to an undocumented or not yet supported value.
                     */
                    fun workspaceIds(workspaceIds: JsonField<List<String>>) = apply {
                        this.workspaceIds = workspaceIds.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [String] to [workspaceIds].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addWorkspaceId(workspaceId: String) = apply {
                        workspaceIds =
                            (workspaceIds ?: JsonField.of(mutableListOf())).also {
                                checkKnown("workspaceIds", it).add(workspaceId)
                            }
                    }

                    fun xForwardedFor(xForwardedFor: String?) =
                        xForwardedFor(JsonField.ofNullable(xForwardedFor))

                    /**
                     * Alias for calling [Builder.xForwardedFor] with `xForwardedFor.orElse(null)`.
                     */
                    fun xForwardedFor(xForwardedFor: Optional<String>) =
                        xForwardedFor(xForwardedFor.getOrNull())

                    /**
                     * Sets [Builder.xForwardedFor] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.xForwardedFor] with a well-typed [String]
                     * value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun xForwardedFor(xForwardedFor: JsonField<String>) = apply {
                        this.xForwardedFor = xForwardedFor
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
                     * Returns an immutable instance of [Enrichments].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Enrichments =
                        Enrichments(
                            agentAccessToken,
                            agentCheck,
                            caller,
                            clientHost,
                            clientPort,
                            delegatedFromFunctionId,
                            delegatedFromSandboxId,
                            durationMilliseconds,
                            federatedAgentAccessToken,
                            federatedWorkload,
                            gateway,
                            isToolError,
                            requestMethod,
                            requestPath,
                            (resourceIds ?: JsonMissing.of()).map { it.toImmutable() },
                            resourceOwnerLsUserId,
                            responseStatusCode,
                            sandboxCluster,
                            server,
                            simulation,
                            ssoProvisioning,
                            toolName,
                            upstream,
                            userAgent,
                            workloadTokenExchange,
                            (workspaceIds ?: JsonMissing.of()).map { it.toImmutable() },
                            xForwardedFor,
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
                 * @throws LangChainInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Enrichments = apply {
                    if (validated) {
                        return@apply
                    }

                    agentAccessToken().ifPresent { it.validate() }
                    agentCheck().ifPresent { it.validate() }
                    caller()
                    clientHost()
                    clientPort()
                    delegatedFromFunctionId()
                    delegatedFromSandboxId()
                    durationMilliseconds()
                    federatedAgentAccessToken().ifPresent { it.validate() }
                    federatedWorkload().ifPresent { it.validate() }
                    gateway().ifPresent { it.validate() }
                    isToolError()
                    requestMethod()
                    requestPath()
                    resourceIds()
                    resourceOwnerLsUserId()
                    responseStatusCode()
                    sandboxCluster().ifPresent { it.validate() }
                    server().ifPresent { it.validate() }
                    simulation().ifPresent { it.validate() }
                    ssoProvisioning().ifPresent { it.validate() }
                    toolName()
                    upstream().ifPresent { it.validate() }
                    userAgent()
                    workloadTokenExchange().ifPresent { it.validate() }
                    workspaceIds()
                    xForwardedFor()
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
                    (agentAccessToken.asKnown().getOrNull()?.validity() ?: 0) +
                        (agentCheck.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (caller.asKnown().isPresent) 1 else 0) +
                        (if (clientHost.asKnown().isPresent) 1 else 0) +
                        (if (clientPort.asKnown().isPresent) 1 else 0) +
                        (if (delegatedFromFunctionId.asKnown().isPresent) 1 else 0) +
                        (if (delegatedFromSandboxId.asKnown().isPresent) 1 else 0) +
                        (if (durationMilliseconds.asKnown().isPresent) 1 else 0) +
                        (federatedAgentAccessToken.asKnown().getOrNull()?.validity() ?: 0) +
                        (federatedWorkload.asKnown().getOrNull()?.validity() ?: 0) +
                        (gateway.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (isToolError.asKnown().isPresent) 1 else 0) +
                        (if (requestMethod.asKnown().isPresent) 1 else 0) +
                        (if (requestPath.asKnown().isPresent) 1 else 0) +
                        (resourceIds.asKnown().getOrNull()?.size ?: 0) +
                        (if (resourceOwnerLsUserId.asKnown().isPresent) 1 else 0) +
                        (if (responseStatusCode.asKnown().isPresent) 1 else 0) +
                        (sandboxCluster.asKnown().getOrNull()?.validity() ?: 0) +
                        (server.asKnown().getOrNull()?.validity() ?: 0) +
                        (simulation.asKnown().getOrNull()?.validity() ?: 0) +
                        (ssoProvisioning.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (toolName.asKnown().isPresent) 1 else 0) +
                        (upstream.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (userAgent.asKnown().isPresent) 1 else 0) +
                        (workloadTokenExchange.asKnown().getOrNull()?.validity() ?: 0) +
                        (workspaceIds.asKnown().getOrNull()?.size ?: 0) +
                        (if (xForwardedFor.asKnown().isPresent) 1 else 0)

                /** Claims of a minted agent access token. Never the token itself. */
                class AgentAccessToken
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val aud: JsonField<String>,
                    private val exp: JsonField<OffsetDateTime>,
                    private val jti: JsonField<String>,
                    private val lsAgentId: JsonField<String>,
                    private val lsAgentUuid: JsonField<String>,
                    private val lsDeploymentId: JsonField<String>,
                    private val lsEnv: JsonField<String>,
                    private val lsProof: JsonField<String>,
                    private val sub: JsonField<String>,
                    private val lsTrigger: JsonField<LsTrigger>,
                    private val lsUserId: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("aud")
                        @ExcludeMissing
                        aud: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("exp")
                        @ExcludeMissing
                        exp: JsonField<OffsetDateTime> = JsonMissing.of(),
                        @JsonProperty("jti")
                        @ExcludeMissing
                        jti: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_agent_id")
                        @ExcludeMissing
                        lsAgentId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_agent_uuid")
                        @ExcludeMissing
                        lsAgentUuid: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_deployment_id")
                        @ExcludeMissing
                        lsDeploymentId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_env")
                        @ExcludeMissing
                        lsEnv: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_proof")
                        @ExcludeMissing
                        lsProof: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("sub")
                        @ExcludeMissing
                        sub: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_trigger")
                        @ExcludeMissing
                        lsTrigger: JsonField<LsTrigger> = JsonMissing.of(),
                        @JsonProperty("ls_user_id")
                        @ExcludeMissing
                        lsUserId: JsonField<String> = JsonMissing.of(),
                    ) : this(
                        aud,
                        exp,
                        jti,
                        lsAgentId,
                        lsAgentUuid,
                        lsDeploymentId,
                        lsEnv,
                        lsProof,
                        sub,
                        lsTrigger,
                        lsUserId,
                        mutableMapOf(),
                    )

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun aud(): String = aud.getRequired("aud")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun exp(): OffsetDateTime = exp.getRequired("exp")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun jti(): String = jti.getRequired("jti")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsAgentId(): String = lsAgentId.getRequired("ls_agent_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsAgentUuid(): String = lsAgentUuid.getRequired("ls_agent_uuid")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsDeploymentId(): String = lsDeploymentId.getRequired("ls_deployment_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsEnv(): String = lsEnv.getRequired("ls_env")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsProof(): String = lsProof.getRequired("ls_proof")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun sub(): String = sub.getRequired("sub")

                    /**
                     * Cron that started the agent's run.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsTrigger(): Optional<LsTrigger> = lsTrigger.getOptional("ls_trigger")

                    /**
                     * User the agent acts for, not the actor of the mint.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsUserId(): Optional<String> = lsUserId.getOptional("ls_user_id")

                    /**
                     * Returns the raw JSON value of [aud].
                     *
                     * Unlike [aud], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("aud") @ExcludeMissing fun _aud(): JsonField<String> = aud

                    /**
                     * Returns the raw JSON value of [exp].
                     *
                     * Unlike [exp], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("exp") @ExcludeMissing fun _exp(): JsonField<OffsetDateTime> = exp

                    /**
                     * Returns the raw JSON value of [jti].
                     *
                     * Unlike [jti], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("jti") @ExcludeMissing fun _jti(): JsonField<String> = jti

                    /**
                     * Returns the raw JSON value of [lsAgentId].
                     *
                     * Unlike [lsAgentId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_agent_id")
                    @ExcludeMissing
                    fun _lsAgentId(): JsonField<String> = lsAgentId

                    /**
                     * Returns the raw JSON value of [lsAgentUuid].
                     *
                     * Unlike [lsAgentUuid], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_agent_uuid")
                    @ExcludeMissing
                    fun _lsAgentUuid(): JsonField<String> = lsAgentUuid

                    /**
                     * Returns the raw JSON value of [lsDeploymentId].
                     *
                     * Unlike [lsDeploymentId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_deployment_id")
                    @ExcludeMissing
                    fun _lsDeploymentId(): JsonField<String> = lsDeploymentId

                    /**
                     * Returns the raw JSON value of [lsEnv].
                     *
                     * Unlike [lsEnv], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("ls_env") @ExcludeMissing fun _lsEnv(): JsonField<String> = lsEnv

                    /**
                     * Returns the raw JSON value of [lsProof].
                     *
                     * Unlike [lsProof], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_proof")
                    @ExcludeMissing
                    fun _lsProof(): JsonField<String> = lsProof

                    /**
                     * Returns the raw JSON value of [sub].
                     *
                     * Unlike [sub], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("sub") @ExcludeMissing fun _sub(): JsonField<String> = sub

                    /**
                     * Returns the raw JSON value of [lsTrigger].
                     *
                     * Unlike [lsTrigger], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_trigger")
                    @ExcludeMissing
                    fun _lsTrigger(): JsonField<LsTrigger> = lsTrigger

                    /**
                     * Returns the raw JSON value of [lsUserId].
                     *
                     * Unlike [lsUserId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_user_id")
                    @ExcludeMissing
                    fun _lsUserId(): JsonField<String> = lsUserId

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
                         * Returns a mutable builder for constructing an instance of
                         * [AgentAccessToken].
                         *
                         * The following fields are required:
                         * ```java
                         * .aud()
                         * .exp()
                         * .jti()
                         * .lsAgentId()
                         * .lsAgentUuid()
                         * .lsDeploymentId()
                         * .lsEnv()
                         * .lsProof()
                         * .sub()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [AgentAccessToken]. */
                    class Builder internal constructor() {

                        private var aud: JsonField<String>? = null
                        private var exp: JsonField<OffsetDateTime>? = null
                        private var jti: JsonField<String>? = null
                        private var lsAgentId: JsonField<String>? = null
                        private var lsAgentUuid: JsonField<String>? = null
                        private var lsDeploymentId: JsonField<String>? = null
                        private var lsEnv: JsonField<String>? = null
                        private var lsProof: JsonField<String>? = null
                        private var sub: JsonField<String>? = null
                        private var lsTrigger: JsonField<LsTrigger> = JsonMissing.of()
                        private var lsUserId: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(agentAccessToken: AgentAccessToken) = apply {
                            aud = agentAccessToken.aud
                            exp = agentAccessToken.exp
                            jti = agentAccessToken.jti
                            lsAgentId = agentAccessToken.lsAgentId
                            lsAgentUuid = agentAccessToken.lsAgentUuid
                            lsDeploymentId = agentAccessToken.lsDeploymentId
                            lsEnv = agentAccessToken.lsEnv
                            lsProof = agentAccessToken.lsProof
                            sub = agentAccessToken.sub
                            lsTrigger = agentAccessToken.lsTrigger
                            lsUserId = agentAccessToken.lsUserId
                            additionalProperties =
                                agentAccessToken.additionalProperties.toMutableMap()
                        }

                        fun aud(aud: String) = aud(JsonField.of(aud))

                        /**
                         * Sets [Builder.aud] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.aud] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun aud(aud: JsonField<String>) = apply { this.aud = aud }

                        fun exp(exp: OffsetDateTime) = exp(JsonField.of(exp))

                        /**
                         * Sets [Builder.exp] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.exp] with a well-typed [OffsetDateTime]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun exp(exp: JsonField<OffsetDateTime>) = apply { this.exp = exp }

                        fun jti(jti: String) = jti(JsonField.of(jti))

                        /**
                         * Sets [Builder.jti] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.jti] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun jti(jti: JsonField<String>) = apply { this.jti = jti }

                        fun lsAgentId(lsAgentId: String) = lsAgentId(JsonField.of(lsAgentId))

                        /**
                         * Sets [Builder.lsAgentId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsAgentId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsAgentId(lsAgentId: JsonField<String>) = apply {
                            this.lsAgentId = lsAgentId
                        }

                        fun lsAgentUuid(lsAgentUuid: String) =
                            lsAgentUuid(JsonField.of(lsAgentUuid))

                        /**
                         * Sets [Builder.lsAgentUuid] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsAgentUuid] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsAgentUuid(lsAgentUuid: JsonField<String>) = apply {
                            this.lsAgentUuid = lsAgentUuid
                        }

                        fun lsDeploymentId(lsDeploymentId: String) =
                            lsDeploymentId(JsonField.of(lsDeploymentId))

                        /**
                         * Sets [Builder.lsDeploymentId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsDeploymentId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun lsDeploymentId(lsDeploymentId: JsonField<String>) = apply {
                            this.lsDeploymentId = lsDeploymentId
                        }

                        fun lsEnv(lsEnv: String) = lsEnv(JsonField.of(lsEnv))

                        /**
                         * Sets [Builder.lsEnv] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsEnv] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsEnv(lsEnv: JsonField<String>) = apply { this.lsEnv = lsEnv }

                        fun lsProof(lsProof: String) = lsProof(JsonField.of(lsProof))

                        /**
                         * Sets [Builder.lsProof] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsProof] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsProof(lsProof: JsonField<String>) = apply { this.lsProof = lsProof }

                        fun sub(sub: String) = sub(JsonField.of(sub))

                        /**
                         * Sets [Builder.sub] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.sub] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun sub(sub: JsonField<String>) = apply { this.sub = sub }

                        /** Cron that started the agent's run. */
                        fun lsTrigger(lsTrigger: LsTrigger) = lsTrigger(JsonField.of(lsTrigger))

                        /**
                         * Sets [Builder.lsTrigger] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsTrigger] with a well-typed [LsTrigger]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsTrigger(lsTrigger: JsonField<LsTrigger>) = apply {
                            this.lsTrigger = lsTrigger
                        }

                        /** User the agent acts for, not the actor of the mint. */
                        fun lsUserId(lsUserId: String) = lsUserId(JsonField.of(lsUserId))

                        /**
                         * Sets [Builder.lsUserId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsUserId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsUserId(lsUserId: JsonField<String>) = apply {
                            this.lsUserId = lsUserId
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [AgentAccessToken].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .aud()
                         * .exp()
                         * .jti()
                         * .lsAgentId()
                         * .lsAgentUuid()
                         * .lsDeploymentId()
                         * .lsEnv()
                         * .lsProof()
                         * .sub()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): AgentAccessToken =
                            AgentAccessToken(
                                checkRequired("aud", aud),
                                checkRequired("exp", exp),
                                checkRequired("jti", jti),
                                checkRequired("lsAgentId", lsAgentId),
                                checkRequired("lsAgentUuid", lsAgentUuid),
                                checkRequired("lsDeploymentId", lsDeploymentId),
                                checkRequired("lsEnv", lsEnv),
                                checkRequired("lsProof", lsProof),
                                checkRequired("sub", sub),
                                lsTrigger,
                                lsUserId,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): AgentAccessToken = apply {
                        if (validated) {
                            return@apply
                        }

                        aud()
                        exp()
                        jti()
                        lsAgentId()
                        lsAgentUuid()
                        lsDeploymentId()
                        lsEnv()
                        lsProof()
                        sub()
                        lsTrigger().ifPresent { it.validate() }
                        lsUserId()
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
                        (if (aud.asKnown().isPresent) 1 else 0) +
                            (if (exp.asKnown().isPresent) 1 else 0) +
                            (if (jti.asKnown().isPresent) 1 else 0) +
                            (if (lsAgentId.asKnown().isPresent) 1 else 0) +
                            (if (lsAgentUuid.asKnown().isPresent) 1 else 0) +
                            (if (lsDeploymentId.asKnown().isPresent) 1 else 0) +
                            (if (lsEnv.asKnown().isPresent) 1 else 0) +
                            (if (lsProof.asKnown().isPresent) 1 else 0) +
                            (if (sub.asKnown().isPresent) 1 else 0) +
                            (lsTrigger.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (lsUserId.asKnown().isPresent) 1 else 0)

                    /** Cron that started the agent's run. */
                    class LsTrigger
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val id: JsonField<String>,
                        private val kind: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("id")
                            @ExcludeMissing
                            id: JsonField<String> = JsonMissing.of(),
                            @JsonProperty("kind")
                            @ExcludeMissing
                            kind: JsonField<String> = JsonMissing.of(),
                        ) : this(id, kind, mutableMapOf())

                        /**
                         * @throws LangChainInvalidDataException if the JSON field has an unexpected
                         *   type or is unexpectedly missing or null (e.g. if the server responded
                         *   with an unexpected value).
                         */
                        fun id(): String = id.getRequired("id")

                        /**
                         * @throws LangChainInvalidDataException if the JSON field has an unexpected
                         *   type or is unexpectedly missing or null (e.g. if the server responded
                         *   with an unexpected value).
                         */
                        fun kind(): String = kind.getRequired("kind")

                        /**
                         * Returns the raw JSON value of [id].
                         *
                         * Unlike [id], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                        /**
                         * Returns the raw JSON value of [kind].
                         *
                         * Unlike [kind], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonField<String> = kind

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
                             * Returns a mutable builder for constructing an instance of
                             * [LsTrigger].
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .kind()
                             * ```
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [LsTrigger]. */
                        class Builder internal constructor() {

                            private var id: JsonField<String>? = null
                            private var kind: JsonField<String>? = null
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(lsTrigger: LsTrigger) = apply {
                                id = lsTrigger.id
                                kind = lsTrigger.kind
                                additionalProperties = lsTrigger.additionalProperties.toMutableMap()
                            }

                            fun id(id: String) = id(JsonField.of(id))

                            /**
                             * Sets [Builder.id] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.id] with a well-typed [String] value
                             * instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun id(id: JsonField<String>) = apply { this.id = id }

                            fun kind(kind: String) = kind(JsonField.of(kind))

                            /**
                             * Sets [Builder.kind] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.kind] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun kind(kind: JsonField<String>) = apply { this.kind = kind }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [LsTrigger].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```java
                             * .id()
                             * .kind()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): LsTrigger =
                                LsTrigger(
                                    checkRequired("id", id),
                                    checkRequired("kind", kind),
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws LangChainInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): LsTrigger = apply {
                            if (validated) {
                                return@apply
                            }

                            id()
                            kind()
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (if (id.asKnown().isPresent) 1 else 0) +
                                (if (kind.asKnown().isPresent) 1 else 0)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is LsTrigger &&
                                id == other.id &&
                                kind == other.kind &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(id, kind, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "LsTrigger{id=$id, kind=$kind, additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is AgentAccessToken &&
                            aud == other.aud &&
                            exp == other.exp &&
                            jti == other.jti &&
                            lsAgentId == other.lsAgentId &&
                            lsAgentUuid == other.lsAgentUuid &&
                            lsDeploymentId == other.lsDeploymentId &&
                            lsEnv == other.lsEnv &&
                            lsProof == other.lsProof &&
                            sub == other.sub &&
                            lsTrigger == other.lsTrigger &&
                            lsUserId == other.lsUserId &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            aud,
                            exp,
                            jti,
                            lsAgentId,
                            lsAgentUuid,
                            lsDeploymentId,
                            lsEnv,
                            lsProof,
                            sub,
                            lsTrigger,
                            lsUserId,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "AgentAccessToken{aud=$aud, exp=$exp, jti=$jti, lsAgentId=$lsAgentId, lsAgentUuid=$lsAgentUuid, lsDeploymentId=$lsDeploymentId, lsEnv=$lsEnv, lsProof=$lsProof, sub=$sub, lsTrigger=$lsTrigger, lsUserId=$lsUserId, additionalProperties=$additionalProperties}"
                }

                /**
                 * Agent a request was refused or flagged for, or ran as, and how the request named
                 * it.
                 */
                class AgentCheck
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val outcome: JsonField<String>,
                    private val foundBy: JsonField<String>,
                    private val lsAgentId: JsonField<String>,
                    private val lsAgentUuid: JsonField<String>,
                    private val lsEnv: JsonField<String>,
                    private val lsEnvironmentId: JsonField<String>,
                    private val lsFederationRuleId: JsonField<String>,
                    private val lsServiceAccountId: JsonField<String>,
                    private val lsUserId: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("outcome")
                        @ExcludeMissing
                        outcome: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("found_by")
                        @ExcludeMissing
                        foundBy: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_agent_id")
                        @ExcludeMissing
                        lsAgentId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_agent_uuid")
                        @ExcludeMissing
                        lsAgentUuid: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_env")
                        @ExcludeMissing
                        lsEnv: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_environment_id")
                        @ExcludeMissing
                        lsEnvironmentId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_federation_rule_id")
                        @ExcludeMissing
                        lsFederationRuleId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_service_account_id")
                        @ExcludeMissing
                        lsServiceAccountId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_user_id")
                        @ExcludeMissing
                        lsUserId: JsonField<String> = JsonMissing.of(),
                    ) : this(
                        outcome,
                        foundBy,
                        lsAgentId,
                        lsAgentUuid,
                        lsEnv,
                        lsEnvironmentId,
                        lsFederationRuleId,
                        lsServiceAccountId,
                        lsUserId,
                        mutableMapOf(),
                    )

                    /**
                     * agent_disabled: a workspace admin disabled the agent. agent_mismatch: the
                     * request's agent access token names another agent than its API key.
                     * agent_found: the request ran as the agent its agent service account belongs
                     * to.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun outcome(): String = outcome.getRequired("outcome")

                    /**
                     * How the request named the agent: key (an API key bound to the agent),
                     * agent_service_account (a federated login as the agent's service account),
                     * access_token, or fleet_agent. For a refused token request, how the agent
                     * proved itself, as in ls_proof.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun foundBy(): Optional<String> = foundBy.getOptional("found_by")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsAgentId(): Optional<String> = lsAgentId.getOptional("ls_agent_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsAgentUuid(): Optional<String> = lsAgentUuid.getOptional("ls_agent_uuid")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsEnv(): Optional<String> = lsEnv.getOptional("ls_env")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsEnvironmentId(): Optional<String> =
                        lsEnvironmentId.getOptional("ls_environment_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsFederationRuleId(): Optional<String> =
                        lsFederationRuleId.getOptional("ls_federation_rule_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsServiceAccountId(): Optional<String> =
                        lsServiceAccountId.getOptional("ls_service_account_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsUserId(): Optional<String> = lsUserId.getOptional("ls_user_id")

                    /**
                     * Returns the raw JSON value of [outcome].
                     *
                     * Unlike [outcome], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("outcome")
                    @ExcludeMissing
                    fun _outcome(): JsonField<String> = outcome

                    /**
                     * Returns the raw JSON value of [foundBy].
                     *
                     * Unlike [foundBy], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("found_by")
                    @ExcludeMissing
                    fun _foundBy(): JsonField<String> = foundBy

                    /**
                     * Returns the raw JSON value of [lsAgentId].
                     *
                     * Unlike [lsAgentId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_agent_id")
                    @ExcludeMissing
                    fun _lsAgentId(): JsonField<String> = lsAgentId

                    /**
                     * Returns the raw JSON value of [lsAgentUuid].
                     *
                     * Unlike [lsAgentUuid], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_agent_uuid")
                    @ExcludeMissing
                    fun _lsAgentUuid(): JsonField<String> = lsAgentUuid

                    /**
                     * Returns the raw JSON value of [lsEnv].
                     *
                     * Unlike [lsEnv], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("ls_env") @ExcludeMissing fun _lsEnv(): JsonField<String> = lsEnv

                    /**
                     * Returns the raw JSON value of [lsEnvironmentId].
                     *
                     * Unlike [lsEnvironmentId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_environment_id")
                    @ExcludeMissing
                    fun _lsEnvironmentId(): JsonField<String> = lsEnvironmentId

                    /**
                     * Returns the raw JSON value of [lsFederationRuleId].
                     *
                     * Unlike [lsFederationRuleId], this method doesn't throw if the JSON field has
                     * an unexpected type.
                     */
                    @JsonProperty("ls_federation_rule_id")
                    @ExcludeMissing
                    fun _lsFederationRuleId(): JsonField<String> = lsFederationRuleId

                    /**
                     * Returns the raw JSON value of [lsServiceAccountId].
                     *
                     * Unlike [lsServiceAccountId], this method doesn't throw if the JSON field has
                     * an unexpected type.
                     */
                    @JsonProperty("ls_service_account_id")
                    @ExcludeMissing
                    fun _lsServiceAccountId(): JsonField<String> = lsServiceAccountId

                    /**
                     * Returns the raw JSON value of [lsUserId].
                     *
                     * Unlike [lsUserId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_user_id")
                    @ExcludeMissing
                    fun _lsUserId(): JsonField<String> = lsUserId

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
                         * Returns a mutable builder for constructing an instance of [AgentCheck].
                         *
                         * The following fields are required:
                         * ```java
                         * .outcome()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [AgentCheck]. */
                    class Builder internal constructor() {

                        private var outcome: JsonField<String>? = null
                        private var foundBy: JsonField<String> = JsonMissing.of()
                        private var lsAgentId: JsonField<String> = JsonMissing.of()
                        private var lsAgentUuid: JsonField<String> = JsonMissing.of()
                        private var lsEnv: JsonField<String> = JsonMissing.of()
                        private var lsEnvironmentId: JsonField<String> = JsonMissing.of()
                        private var lsFederationRuleId: JsonField<String> = JsonMissing.of()
                        private var lsServiceAccountId: JsonField<String> = JsonMissing.of()
                        private var lsUserId: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(agentCheck: AgentCheck) = apply {
                            outcome = agentCheck.outcome
                            foundBy = agentCheck.foundBy
                            lsAgentId = agentCheck.lsAgentId
                            lsAgentUuid = agentCheck.lsAgentUuid
                            lsEnv = agentCheck.lsEnv
                            lsEnvironmentId = agentCheck.lsEnvironmentId
                            lsFederationRuleId = agentCheck.lsFederationRuleId
                            lsServiceAccountId = agentCheck.lsServiceAccountId
                            lsUserId = agentCheck.lsUserId
                            additionalProperties = agentCheck.additionalProperties.toMutableMap()
                        }

                        /**
                         * agent_disabled: a workspace admin disabled the agent. agent_mismatch: the
                         * request's agent access token names another agent than its API key.
                         * agent_found: the request ran as the agent its agent service account
                         * belongs to.
                         */
                        fun outcome(outcome: String) = outcome(JsonField.of(outcome))

                        /**
                         * Sets [Builder.outcome] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.outcome] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun outcome(outcome: JsonField<String>) = apply { this.outcome = outcome }

                        /**
                         * How the request named the agent: key (an API key bound to the agent),
                         * agent_service_account (a federated login as the agent's service account),
                         * access_token, or fleet_agent. For a refused token request, how the agent
                         * proved itself, as in ls_proof.
                         */
                        fun foundBy(foundBy: String) = foundBy(JsonField.of(foundBy))

                        /**
                         * Sets [Builder.foundBy] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.foundBy] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun foundBy(foundBy: JsonField<String>) = apply { this.foundBy = foundBy }

                        fun lsAgentId(lsAgentId: String) = lsAgentId(JsonField.of(lsAgentId))

                        /**
                         * Sets [Builder.lsAgentId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsAgentId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsAgentId(lsAgentId: JsonField<String>) = apply {
                            this.lsAgentId = lsAgentId
                        }

                        fun lsAgentUuid(lsAgentUuid: String) =
                            lsAgentUuid(JsonField.of(lsAgentUuid))

                        /**
                         * Sets [Builder.lsAgentUuid] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsAgentUuid] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsAgentUuid(lsAgentUuid: JsonField<String>) = apply {
                            this.lsAgentUuid = lsAgentUuid
                        }

                        fun lsEnv(lsEnv: String) = lsEnv(JsonField.of(lsEnv))

                        /**
                         * Sets [Builder.lsEnv] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsEnv] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsEnv(lsEnv: JsonField<String>) = apply { this.lsEnv = lsEnv }

                        fun lsEnvironmentId(lsEnvironmentId: String) =
                            lsEnvironmentId(JsonField.of(lsEnvironmentId))

                        /**
                         * Sets [Builder.lsEnvironmentId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsEnvironmentId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun lsEnvironmentId(lsEnvironmentId: JsonField<String>) = apply {
                            this.lsEnvironmentId = lsEnvironmentId
                        }

                        fun lsFederationRuleId(lsFederationRuleId: String) =
                            lsFederationRuleId(JsonField.of(lsFederationRuleId))

                        /**
                         * Sets [Builder.lsFederationRuleId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsFederationRuleId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun lsFederationRuleId(lsFederationRuleId: JsonField<String>) = apply {
                            this.lsFederationRuleId = lsFederationRuleId
                        }

                        fun lsServiceAccountId(lsServiceAccountId: String) =
                            lsServiceAccountId(JsonField.of(lsServiceAccountId))

                        /**
                         * Sets [Builder.lsServiceAccountId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsServiceAccountId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun lsServiceAccountId(lsServiceAccountId: JsonField<String>) = apply {
                            this.lsServiceAccountId = lsServiceAccountId
                        }

                        fun lsUserId(lsUserId: String) = lsUserId(JsonField.of(lsUserId))

                        /**
                         * Sets [Builder.lsUserId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsUserId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsUserId(lsUserId: JsonField<String>) = apply {
                            this.lsUserId = lsUserId
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [AgentCheck].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .outcome()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): AgentCheck =
                            AgentCheck(
                                checkRequired("outcome", outcome),
                                foundBy,
                                lsAgentId,
                                lsAgentUuid,
                                lsEnv,
                                lsEnvironmentId,
                                lsFederationRuleId,
                                lsServiceAccountId,
                                lsUserId,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): AgentCheck = apply {
                        if (validated) {
                            return@apply
                        }

                        outcome()
                        foundBy()
                        lsAgentId()
                        lsAgentUuid()
                        lsEnv()
                        lsEnvironmentId()
                        lsFederationRuleId()
                        lsServiceAccountId()
                        lsUserId()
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
                        (if (outcome.asKnown().isPresent) 1 else 0) +
                            (if (foundBy.asKnown().isPresent) 1 else 0) +
                            (if (lsAgentId.asKnown().isPresent) 1 else 0) +
                            (if (lsAgentUuid.asKnown().isPresent) 1 else 0) +
                            (if (lsEnv.asKnown().isPresent) 1 else 0) +
                            (if (lsEnvironmentId.asKnown().isPresent) 1 else 0) +
                            (if (lsFederationRuleId.asKnown().isPresent) 1 else 0) +
                            (if (lsServiceAccountId.asKnown().isPresent) 1 else 0) +
                            (if (lsUserId.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is AgentCheck &&
                            outcome == other.outcome &&
                            foundBy == other.foundBy &&
                            lsAgentId == other.lsAgentId &&
                            lsAgentUuid == other.lsAgentUuid &&
                            lsEnv == other.lsEnv &&
                            lsEnvironmentId == other.lsEnvironmentId &&
                            lsFederationRuleId == other.lsFederationRuleId &&
                            lsServiceAccountId == other.lsServiceAccountId &&
                            lsUserId == other.lsUserId &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            outcome,
                            foundBy,
                            lsAgentId,
                            lsAgentUuid,
                            lsEnv,
                            lsEnvironmentId,
                            lsFederationRuleId,
                            lsServiceAccountId,
                            lsUserId,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "AgentCheck{outcome=$outcome, foundBy=$foundBy, lsAgentId=$lsAgentId, lsAgentUuid=$lsAgentUuid, lsEnv=$lsEnv, lsEnvironmentId=$lsEnvironmentId, lsFederationRuleId=$lsFederationRuleId, lsServiceAccountId=$lsServiceAccountId, lsUserId=$lsUserId, additionalProperties=$additionalProperties}"
                }

                /** Claims of a token minted for a federated agent without a deployment. */
                class FederatedAgentAccessToken
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val aud: JsonField<String>,
                    private val exp: JsonField<OffsetDateTime>,
                    private val jti: JsonField<String>,
                    private val lsAgentEnvironmentId: JsonField<String>,
                    private val lsAgentId: JsonField<String>,
                    private val lsAgentUuid: JsonField<String>,
                    private val lsEnv: JsonField<String>,
                    private val lsProof: JsonField<String>,
                    private val sub: JsonField<String>,
                    private val lsUserId: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("aud")
                        @ExcludeMissing
                        aud: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("exp")
                        @ExcludeMissing
                        exp: JsonField<OffsetDateTime> = JsonMissing.of(),
                        @JsonProperty("jti")
                        @ExcludeMissing
                        jti: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_agent_environment_id")
                        @ExcludeMissing
                        lsAgentEnvironmentId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_agent_id")
                        @ExcludeMissing
                        lsAgentId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_agent_uuid")
                        @ExcludeMissing
                        lsAgentUuid: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_env")
                        @ExcludeMissing
                        lsEnv: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_proof")
                        @ExcludeMissing
                        lsProof: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("sub")
                        @ExcludeMissing
                        sub: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ls_user_id")
                        @ExcludeMissing
                        lsUserId: JsonField<String> = JsonMissing.of(),
                    ) : this(
                        aud,
                        exp,
                        jti,
                        lsAgentEnvironmentId,
                        lsAgentId,
                        lsAgentUuid,
                        lsEnv,
                        lsProof,
                        sub,
                        lsUserId,
                        mutableMapOf(),
                    )

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun aud(): String = aud.getRequired("aud")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun exp(): OffsetDateTime = exp.getRequired("exp")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun jti(): String = jti.getRequired("jti")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsAgentEnvironmentId(): String =
                        lsAgentEnvironmentId.getRequired("ls_agent_environment_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsAgentId(): String = lsAgentId.getRequired("ls_agent_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsAgentUuid(): String = lsAgentUuid.getRequired("ls_agent_uuid")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsEnv(): String = lsEnv.getRequired("ls_env")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun lsProof(): String = lsProof.getRequired("ls_proof")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun sub(): String = sub.getRequired("sub")

                    /**
                     * User the agent acts for, not the actor of the mint.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun lsUserId(): Optional<String> = lsUserId.getOptional("ls_user_id")

                    /**
                     * Returns the raw JSON value of [aud].
                     *
                     * Unlike [aud], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("aud") @ExcludeMissing fun _aud(): JsonField<String> = aud

                    /**
                     * Returns the raw JSON value of [exp].
                     *
                     * Unlike [exp], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("exp") @ExcludeMissing fun _exp(): JsonField<OffsetDateTime> = exp

                    /**
                     * Returns the raw JSON value of [jti].
                     *
                     * Unlike [jti], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("jti") @ExcludeMissing fun _jti(): JsonField<String> = jti

                    /**
                     * Returns the raw JSON value of [lsAgentEnvironmentId].
                     *
                     * Unlike [lsAgentEnvironmentId], this method doesn't throw if the JSON field
                     * has an unexpected type.
                     */
                    @JsonProperty("ls_agent_environment_id")
                    @ExcludeMissing
                    fun _lsAgentEnvironmentId(): JsonField<String> = lsAgentEnvironmentId

                    /**
                     * Returns the raw JSON value of [lsAgentId].
                     *
                     * Unlike [lsAgentId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_agent_id")
                    @ExcludeMissing
                    fun _lsAgentId(): JsonField<String> = lsAgentId

                    /**
                     * Returns the raw JSON value of [lsAgentUuid].
                     *
                     * Unlike [lsAgentUuid], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_agent_uuid")
                    @ExcludeMissing
                    fun _lsAgentUuid(): JsonField<String> = lsAgentUuid

                    /**
                     * Returns the raw JSON value of [lsEnv].
                     *
                     * Unlike [lsEnv], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("ls_env") @ExcludeMissing fun _lsEnv(): JsonField<String> = lsEnv

                    /**
                     * Returns the raw JSON value of [lsProof].
                     *
                     * Unlike [lsProof], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_proof")
                    @ExcludeMissing
                    fun _lsProof(): JsonField<String> = lsProof

                    /**
                     * Returns the raw JSON value of [sub].
                     *
                     * Unlike [sub], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("sub") @ExcludeMissing fun _sub(): JsonField<String> = sub

                    /**
                     * Returns the raw JSON value of [lsUserId].
                     *
                     * Unlike [lsUserId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ls_user_id")
                    @ExcludeMissing
                    fun _lsUserId(): JsonField<String> = lsUserId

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
                         * Returns a mutable builder for constructing an instance of
                         * [FederatedAgentAccessToken].
                         *
                         * The following fields are required:
                         * ```java
                         * .aud()
                         * .exp()
                         * .jti()
                         * .lsAgentEnvironmentId()
                         * .lsAgentId()
                         * .lsAgentUuid()
                         * .lsEnv()
                         * .lsProof()
                         * .sub()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [FederatedAgentAccessToken]. */
                    class Builder internal constructor() {

                        private var aud: JsonField<String>? = null
                        private var exp: JsonField<OffsetDateTime>? = null
                        private var jti: JsonField<String>? = null
                        private var lsAgentEnvironmentId: JsonField<String>? = null
                        private var lsAgentId: JsonField<String>? = null
                        private var lsAgentUuid: JsonField<String>? = null
                        private var lsEnv: JsonField<String>? = null
                        private var lsProof: JsonField<String>? = null
                        private var sub: JsonField<String>? = null
                        private var lsUserId: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(federatedAgentAccessToken: FederatedAgentAccessToken) =
                            apply {
                                aud = federatedAgentAccessToken.aud
                                exp = federatedAgentAccessToken.exp
                                jti = federatedAgentAccessToken.jti
                                lsAgentEnvironmentId =
                                    federatedAgentAccessToken.lsAgentEnvironmentId
                                lsAgentId = federatedAgentAccessToken.lsAgentId
                                lsAgentUuid = federatedAgentAccessToken.lsAgentUuid
                                lsEnv = federatedAgentAccessToken.lsEnv
                                lsProof = federatedAgentAccessToken.lsProof
                                sub = federatedAgentAccessToken.sub
                                lsUserId = federatedAgentAccessToken.lsUserId
                                additionalProperties =
                                    federatedAgentAccessToken.additionalProperties.toMutableMap()
                            }

                        fun aud(aud: String) = aud(JsonField.of(aud))

                        /**
                         * Sets [Builder.aud] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.aud] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun aud(aud: JsonField<String>) = apply { this.aud = aud }

                        fun exp(exp: OffsetDateTime) = exp(JsonField.of(exp))

                        /**
                         * Sets [Builder.exp] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.exp] with a well-typed [OffsetDateTime]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun exp(exp: JsonField<OffsetDateTime>) = apply { this.exp = exp }

                        fun jti(jti: String) = jti(JsonField.of(jti))

                        /**
                         * Sets [Builder.jti] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.jti] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun jti(jti: JsonField<String>) = apply { this.jti = jti }

                        fun lsAgentEnvironmentId(lsAgentEnvironmentId: String) =
                            lsAgentEnvironmentId(JsonField.of(lsAgentEnvironmentId))

                        /**
                         * Sets [Builder.lsAgentEnvironmentId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsAgentEnvironmentId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun lsAgentEnvironmentId(lsAgentEnvironmentId: JsonField<String>) = apply {
                            this.lsAgentEnvironmentId = lsAgentEnvironmentId
                        }

                        fun lsAgentId(lsAgentId: String) = lsAgentId(JsonField.of(lsAgentId))

                        /**
                         * Sets [Builder.lsAgentId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsAgentId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsAgentId(lsAgentId: JsonField<String>) = apply {
                            this.lsAgentId = lsAgentId
                        }

                        fun lsAgentUuid(lsAgentUuid: String) =
                            lsAgentUuid(JsonField.of(lsAgentUuid))

                        /**
                         * Sets [Builder.lsAgentUuid] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsAgentUuid] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsAgentUuid(lsAgentUuid: JsonField<String>) = apply {
                            this.lsAgentUuid = lsAgentUuid
                        }

                        fun lsEnv(lsEnv: String) = lsEnv(JsonField.of(lsEnv))

                        /**
                         * Sets [Builder.lsEnv] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsEnv] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsEnv(lsEnv: JsonField<String>) = apply { this.lsEnv = lsEnv }

                        fun lsProof(lsProof: String) = lsProof(JsonField.of(lsProof))

                        /**
                         * Sets [Builder.lsProof] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsProof] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsProof(lsProof: JsonField<String>) = apply { this.lsProof = lsProof }

                        fun sub(sub: String) = sub(JsonField.of(sub))

                        /**
                         * Sets [Builder.sub] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.sub] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun sub(sub: JsonField<String>) = apply { this.sub = sub }

                        /** User the agent acts for, not the actor of the mint. */
                        fun lsUserId(lsUserId: String) = lsUserId(JsonField.of(lsUserId))

                        /**
                         * Sets [Builder.lsUserId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.lsUserId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun lsUserId(lsUserId: JsonField<String>) = apply {
                            this.lsUserId = lsUserId
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [FederatedAgentAccessToken].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .aud()
                         * .exp()
                         * .jti()
                         * .lsAgentEnvironmentId()
                         * .lsAgentId()
                         * .lsAgentUuid()
                         * .lsEnv()
                         * .lsProof()
                         * .sub()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): FederatedAgentAccessToken =
                            FederatedAgentAccessToken(
                                checkRequired("aud", aud),
                                checkRequired("exp", exp),
                                checkRequired("jti", jti),
                                checkRequired("lsAgentEnvironmentId", lsAgentEnvironmentId),
                                checkRequired("lsAgentId", lsAgentId),
                                checkRequired("lsAgentUuid", lsAgentUuid),
                                checkRequired("lsEnv", lsEnv),
                                checkRequired("lsProof", lsProof),
                                checkRequired("sub", sub),
                                lsUserId,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): FederatedAgentAccessToken = apply {
                        if (validated) {
                            return@apply
                        }

                        aud()
                        exp()
                        jti()
                        lsAgentEnvironmentId()
                        lsAgentId()
                        lsAgentUuid()
                        lsEnv()
                        lsProof()
                        sub()
                        lsUserId()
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
                        (if (aud.asKnown().isPresent) 1 else 0) +
                            (if (exp.asKnown().isPresent) 1 else 0) +
                            (if (jti.asKnown().isPresent) 1 else 0) +
                            (if (lsAgentEnvironmentId.asKnown().isPresent) 1 else 0) +
                            (if (lsAgentId.asKnown().isPresent) 1 else 0) +
                            (if (lsAgentUuid.asKnown().isPresent) 1 else 0) +
                            (if (lsEnv.asKnown().isPresent) 1 else 0) +
                            (if (lsProof.asKnown().isPresent) 1 else 0) +
                            (if (sub.asKnown().isPresent) 1 else 0) +
                            (if (lsUserId.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is FederatedAgentAccessToken &&
                            aud == other.aud &&
                            exp == other.exp &&
                            jti == other.jti &&
                            lsAgentEnvironmentId == other.lsAgentEnvironmentId &&
                            lsAgentId == other.lsAgentId &&
                            lsAgentUuid == other.lsAgentUuid &&
                            lsEnv == other.lsEnv &&
                            lsProof == other.lsProof &&
                            sub == other.sub &&
                            lsUserId == other.lsUserId &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            aud,
                            exp,
                            jti,
                            lsAgentEnvironmentId,
                            lsAgentId,
                            lsAgentUuid,
                            lsEnv,
                            lsProof,
                            sub,
                            lsUserId,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "FederatedAgentAccessToken{aud=$aud, exp=$exp, jti=$jti, lsAgentEnvironmentId=$lsAgentEnvironmentId, lsAgentId=$lsAgentId, lsAgentUuid=$lsAgentUuid, lsEnv=$lsEnv, lsProof=$lsProof, sub=$sub, lsUserId=$lsUserId, additionalProperties=$additionalProperties}"
                }

                /** Workload that acted as a service account under a federation rule. */
                class FederatedWorkload
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val federationRuleId: JsonField<String>,
                    private val serviceAccountId: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("federation_rule_id")
                        @ExcludeMissing
                        federationRuleId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("service_account_id")
                        @ExcludeMissing
                        serviceAccountId: JsonField<String> = JsonMissing.of(),
                    ) : this(federationRuleId, serviceAccountId, mutableMapOf())

                    /**
                     * Workload identity federation rule it acted under.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun federationRuleId(): String =
                        federationRuleId.getRequired("federation_rule_id")

                    /**
                     * Service account the rule lets it act as.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun serviceAccountId(): String =
                        serviceAccountId.getRequired("service_account_id")

                    /**
                     * Returns the raw JSON value of [federationRuleId].
                     *
                     * Unlike [federationRuleId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("federation_rule_id")
                    @ExcludeMissing
                    fun _federationRuleId(): JsonField<String> = federationRuleId

                    /**
                     * Returns the raw JSON value of [serviceAccountId].
                     *
                     * Unlike [serviceAccountId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("service_account_id")
                    @ExcludeMissing
                    fun _serviceAccountId(): JsonField<String> = serviceAccountId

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
                         * Returns a mutable builder for constructing an instance of
                         * [FederatedWorkload].
                         *
                         * The following fields are required:
                         * ```java
                         * .federationRuleId()
                         * .serviceAccountId()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [FederatedWorkload]. */
                    class Builder internal constructor() {

                        private var federationRuleId: JsonField<String>? = null
                        private var serviceAccountId: JsonField<String>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(federatedWorkload: FederatedWorkload) = apply {
                            federationRuleId = federatedWorkload.federationRuleId
                            serviceAccountId = federatedWorkload.serviceAccountId
                            additionalProperties =
                                federatedWorkload.additionalProperties.toMutableMap()
                        }

                        /** Workload identity federation rule it acted under. */
                        fun federationRuleId(federationRuleId: String) =
                            federationRuleId(JsonField.of(federationRuleId))

                        /**
                         * Sets [Builder.federationRuleId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.federationRuleId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun federationRuleId(federationRuleId: JsonField<String>) = apply {
                            this.federationRuleId = federationRuleId
                        }

                        /** Service account the rule lets it act as. */
                        fun serviceAccountId(serviceAccountId: String) =
                            serviceAccountId(JsonField.of(serviceAccountId))

                        /**
                         * Sets [Builder.serviceAccountId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.serviceAccountId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun serviceAccountId(serviceAccountId: JsonField<String>) = apply {
                            this.serviceAccountId = serviceAccountId
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [FederatedWorkload].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .federationRuleId()
                         * .serviceAccountId()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): FederatedWorkload =
                            FederatedWorkload(
                                checkRequired("federationRuleId", federationRuleId),
                                checkRequired("serviceAccountId", serviceAccountId),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): FederatedWorkload = apply {
                        if (validated) {
                            return@apply
                        }

                        federationRuleId()
                        serviceAccountId()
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
                        (if (federationRuleId.asKnown().isPresent) 1 else 0) +
                            (if (serviceAccountId.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is FederatedWorkload &&
                            federationRuleId == other.federationRuleId &&
                            serviceAccountId == other.serviceAccountId &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(federationRuleId, serviceAccountId, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "FederatedWorkload{federationRuleId=$federationRuleId, serviceAccountId=$serviceAccountId, additionalProperties=$additionalProperties}"
                }

                /** Managed Tools gateway a request went through. */
                class Gateway
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val id: JsonField<String>,
                    private val name: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("id")
                        @ExcludeMissing
                        id: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("name")
                        @ExcludeMissing
                        name: JsonField<String> = JsonMissing.of(),
                    ) : this(id, name, mutableMapOf())

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun id(): String = id.getRequired("id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun name(): String = name.getRequired("name")

                    /**
                     * Returns the raw JSON value of [id].
                     *
                     * Unlike [id], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                    /**
                     * Returns the raw JSON value of [name].
                     *
                     * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                     * type.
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

                        /**
                         * Returns a mutable builder for constructing an instance of [Gateway].
                         *
                         * The following fields are required:
                         * ```java
                         * .id()
                         * .name()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Gateway]. */
                    class Builder internal constructor() {

                        private var id: JsonField<String>? = null
                        private var name: JsonField<String>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(gateway: Gateway) = apply {
                            id = gateway.id
                            name = gateway.name
                            additionalProperties = gateway.additionalProperties.toMutableMap()
                        }

                        fun id(id: String) = id(JsonField.of(id))

                        /**
                         * Sets [Builder.id] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.id] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun id(id: JsonField<String>) = apply { this.id = id }

                        fun name(name: String) = name(JsonField.of(name))

                        /**
                         * Sets [Builder.name] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.name] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun name(name: JsonField<String>) = apply { this.name = name }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Gateway].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .id()
                         * .name()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Gateway =
                            Gateway(
                                checkRequired("id", id),
                                checkRequired("name", name),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Gateway = apply {
                        if (validated) {
                            return@apply
                        }

                        id()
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
                        (if (id.asKnown().isPresent) 1 else 0) +
                            (if (name.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Gateway &&
                            id == other.id &&
                            name == other.name &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(id, name, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Gateway{id=$id, name=$name, additionalProperties=$additionalProperties}"
                }

                /**
                 * Sandbox cluster an instance-admin registration, rotation or rotation finish
                 * wrote.
                 */
                class SandboxCluster
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val ingressUrl: JsonField<String>,
                    private val name: JsonField<String>,
                    private val isQuietWindowSkipRequested: JsonField<Boolean>,
                    private val volumeUuid: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("ingress_url")
                        @ExcludeMissing
                        ingressUrl: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("name")
                        @ExcludeMissing
                        name: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("is_quiet_window_skip_requested")
                        @ExcludeMissing
                        isQuietWindowSkipRequested: JsonField<Boolean> = JsonMissing.of(),
                        @JsonProperty("volume_uuid")
                        @ExcludeMissing
                        volumeUuid: JsonField<String> = JsonMissing.of(),
                    ) : this(
                        ingressUrl,
                        name,
                        isQuietWindowSkipRequested,
                        volumeUuid,
                        mutableMapOf(),
                    )

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun ingressUrl(): String = ingressUrl.getRequired("ingress_url")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun name(): String = name.getRequired("name")

                    /**
                     * Set on a rotation finish sent with skip_quiet_window: true, which drops the
                     * previous secret even while hosts still sign with it. Also set when the call
                     * was refused.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun isQuietWindowSkipRequested(): Optional<Boolean> =
                        isQuietWindowSkipRequested.getOptional("is_quiet_window_skip_requested")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun volumeUuid(): Optional<String> = volumeUuid.getOptional("volume_uuid")

                    /**
                     * Returns the raw JSON value of [ingressUrl].
                     *
                     * Unlike [ingressUrl], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ingress_url")
                    @ExcludeMissing
                    fun _ingressUrl(): JsonField<String> = ingressUrl

                    /**
                     * Returns the raw JSON value of [name].
                     *
                     * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                    /**
                     * Returns the raw JSON value of [isQuietWindowSkipRequested].
                     *
                     * Unlike [isQuietWindowSkipRequested], this method doesn't throw if the JSON
                     * field has an unexpected type.
                     */
                    @JsonProperty("is_quiet_window_skip_requested")
                    @ExcludeMissing
                    fun _isQuietWindowSkipRequested(): JsonField<Boolean> =
                        isQuietWindowSkipRequested

                    /**
                     * Returns the raw JSON value of [volumeUuid].
                     *
                     * Unlike [volumeUuid], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("volume_uuid")
                    @ExcludeMissing
                    fun _volumeUuid(): JsonField<String> = volumeUuid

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
                         * Returns a mutable builder for constructing an instance of
                         * [SandboxCluster].
                         *
                         * The following fields are required:
                         * ```java
                         * .ingressUrl()
                         * .name()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [SandboxCluster]. */
                    class Builder internal constructor() {

                        private var ingressUrl: JsonField<String>? = null
                        private var name: JsonField<String>? = null
                        private var isQuietWindowSkipRequested: JsonField<Boolean> =
                            JsonMissing.of()
                        private var volumeUuid: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(sandboxCluster: SandboxCluster) = apply {
                            ingressUrl = sandboxCluster.ingressUrl
                            name = sandboxCluster.name
                            isQuietWindowSkipRequested = sandboxCluster.isQuietWindowSkipRequested
                            volumeUuid = sandboxCluster.volumeUuid
                            additionalProperties =
                                sandboxCluster.additionalProperties.toMutableMap()
                        }

                        fun ingressUrl(ingressUrl: String) = ingressUrl(JsonField.of(ingressUrl))

                        /**
                         * Sets [Builder.ingressUrl] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.ingressUrl] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun ingressUrl(ingressUrl: JsonField<String>) = apply {
                            this.ingressUrl = ingressUrl
                        }

                        fun name(name: String) = name(JsonField.of(name))

                        /**
                         * Sets [Builder.name] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.name] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun name(name: JsonField<String>) = apply { this.name = name }

                        /**
                         * Set on a rotation finish sent with skip_quiet_window: true, which drops
                         * the previous secret even while hosts still sign with it. Also set when
                         * the call was refused.
                         */
                        fun isQuietWindowSkipRequested(isQuietWindowSkipRequested: Boolean) =
                            isQuietWindowSkipRequested(JsonField.of(isQuietWindowSkipRequested))

                        /**
                         * Sets [Builder.isQuietWindowSkipRequested] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.isQuietWindowSkipRequested] with a
                         * well-typed [Boolean] value instead. This method is primarily for setting
                         * the field to an undocumented or not yet supported value.
                         */
                        fun isQuietWindowSkipRequested(
                            isQuietWindowSkipRequested: JsonField<Boolean>
                        ) = apply { this.isQuietWindowSkipRequested = isQuietWindowSkipRequested }

                        fun volumeUuid(volumeUuid: String) = volumeUuid(JsonField.of(volumeUuid))

                        /**
                         * Sets [Builder.volumeUuid] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.volumeUuid] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun volumeUuid(volumeUuid: JsonField<String>) = apply {
                            this.volumeUuid = volumeUuid
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [SandboxCluster].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .ingressUrl()
                         * .name()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): SandboxCluster =
                            SandboxCluster(
                                checkRequired("ingressUrl", ingressUrl),
                                checkRequired("name", name),
                                isQuietWindowSkipRequested,
                                volumeUuid,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): SandboxCluster = apply {
                        if (validated) {
                            return@apply
                        }

                        ingressUrl()
                        name()
                        isQuietWindowSkipRequested()
                        volumeUuid()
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
                        (if (ingressUrl.asKnown().isPresent) 1 else 0) +
                            (if (name.asKnown().isPresent) 1 else 0) +
                            (if (isQuietWindowSkipRequested.asKnown().isPresent) 1 else 0) +
                            (if (volumeUuid.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is SandboxCluster &&
                            ingressUrl == other.ingressUrl &&
                            name == other.name &&
                            isQuietWindowSkipRequested == other.isQuietWindowSkipRequested &&
                            volumeUuid == other.volumeUuid &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            ingressUrl,
                            name,
                            isQuietWindowSkipRequested,
                            volumeUuid,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "SandboxCluster{ingressUrl=$ingressUrl, name=$name, isQuietWindowSkipRequested=$isQuietWindowSkipRequested, volumeUuid=$volumeUuid, additionalProperties=$additionalProperties}"
                }

                /** Managed Tools MCP server a request reached. */
                class Server
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val name: JsonField<String>,
                    private val id: JsonField<String>,
                    private val host: JsonField<String>,
                    private val key: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("name")
                        @ExcludeMissing
                        name: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("id")
                        @ExcludeMissing
                        id: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("host")
                        @ExcludeMissing
                        host: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("key")
                        @ExcludeMissing
                        key: JsonField<String> = JsonMissing.of(),
                    ) : this(name, id, host, key, mutableMapOf())

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun name(): String = name.getRequired("name")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun id(): Optional<String> = id.getOptional("id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun host(): Optional<String> = host.getOptional("host")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun key(): Optional<String> = key.getOptional("key")

                    /**
                     * Returns the raw JSON value of [name].
                     *
                     * Unlike [name], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

                    /**
                     * Returns the raw JSON value of [id].
                     *
                     * Unlike [id], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                    /**
                     * Returns the raw JSON value of [host].
                     *
                     * Unlike [host], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("host") @ExcludeMissing fun _host(): JsonField<String> = host

                    /**
                     * Returns the raw JSON value of [key].
                     *
                     * Unlike [key], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("key") @ExcludeMissing fun _key(): JsonField<String> = key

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
                         * Returns a mutable builder for constructing an instance of [Server].
                         *
                         * The following fields are required:
                         * ```java
                         * .name()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Server]. */
                    class Builder internal constructor() {

                        private var name: JsonField<String>? = null
                        private var id: JsonField<String> = JsonMissing.of()
                        private var host: JsonField<String> = JsonMissing.of()
                        private var key: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(server: Server) = apply {
                            name = server.name
                            id = server.id
                            host = server.host
                            key = server.key
                            additionalProperties = server.additionalProperties.toMutableMap()
                        }

                        fun name(name: String) = name(JsonField.of(name))

                        /**
                         * Sets [Builder.name] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.name] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun name(name: JsonField<String>) = apply { this.name = name }

                        fun id(id: String) = id(JsonField.of(id))

                        /**
                         * Sets [Builder.id] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.id] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun id(id: JsonField<String>) = apply { this.id = id }

                        fun host(host: String) = host(JsonField.of(host))

                        /**
                         * Sets [Builder.host] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.host] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun host(host: JsonField<String>) = apply { this.host = host }

                        fun key(key: String) = key(JsonField.of(key))

                        /**
                         * Sets [Builder.key] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.key] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun key(key: JsonField<String>) = apply { this.key = key }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Server].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .name()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Server =
                            Server(
                                checkRequired("name", name),
                                id,
                                host,
                                key,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Server = apply {
                        if (validated) {
                            return@apply
                        }

                        name()
                        id()
                        host()
                        key()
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
                        (if (name.asKnown().isPresent) 1 else 0) +
                            (if (id.asKnown().isPresent) 1 else 0) +
                            (if (host.asKnown().isPresent) 1 else 0) +
                            (if (key.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Server &&
                            name == other.name &&
                            id == other.id &&
                            host == other.host &&
                            key == other.key &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(name, id, host, key, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Server{name=$name, id=$id, host=$host, key=$key, additionalProperties=$additionalProperties}"
                }

                /**
                 * Set when the call came from the Tool Gateway simulator. `run` called the tool as
                 * usual. `check` ran the gateway's checks and stopped before calling the server, so
                 * no tool ran even when the operation succeeded.
                 */
                class Simulation
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val RUN = of("run")

                        @JvmField val CHECK = of("check")

                        @JvmStatic fun of(value: String) = Simulation(JsonField.of(value))
                    }

                    /** An enum containing [Simulation]'s known values. */
                    enum class Known {
                        RUN,
                        CHECK,
                    }

                    /**
                     * An enum containing [Simulation]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Simulation] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        RUN,
                        CHECK,
                        /**
                         * An enum member indicating that [Simulation] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            RUN -> Value.RUN
                            CHECK -> Value.CHECK
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws LangChainInvalidDataException if this class instance's value is a not
                     *   a known member.
                     */
                    fun known(): Known =
                        when (this) {
                            RUN -> Known.RUN
                            CHECK -> Known.CHECK
                            else ->
                                throw LangChainInvalidDataException("Unknown Simulation: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws LangChainInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            LangChainInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Simulation = apply {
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Simulation && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                /** Memberships SSO just-in-time provisioning created at the user's sign-in. */
                class SsoProvisioning
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val method: JsonField<Method>,
                    private val organizationRoleId: JsonField<String>,
                    private val workspaceIds: JsonField<List<String>>,
                    private val workspaceRoleId: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("method")
                        @ExcludeMissing
                        method: JsonField<Method> = JsonMissing.of(),
                        @JsonProperty("organization_role_id")
                        @ExcludeMissing
                        organizationRoleId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("workspace_ids")
                        @ExcludeMissing
                        workspaceIds: JsonField<List<String>> = JsonMissing.of(),
                        @JsonProperty("workspace_role_id")
                        @ExcludeMissing
                        workspaceRoleId: JsonField<String> = JsonMissing.of(),
                    ) : this(
                        method,
                        organizationRoleId,
                        workspaceIds,
                        workspaceRoleId,
                        mutableMapOf(),
                    )

                    /**
                     * How the user signed in: SAML SSO, an organization's OIDC SSO, or a
                     * self-hosted instance's OIDC SSO.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun method(): Method = method.getRequired("method")

                    /**
                     * Role of the created organization membership, set when the user was not
                     * already a member.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun organizationRoleId(): Optional<String> =
                        organizationRoleId.getOptional("organization_role_id")

                    /**
                     * Workspaces the user was added to.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun workspaceIds(): Optional<List<String>> =
                        workspaceIds.getOptional("workspace_ids")

                    /**
                     * Role of the created workspace memberships.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun workspaceRoleId(): Optional<String> =
                        workspaceRoleId.getOptional("workspace_role_id")

                    /**
                     * Returns the raw JSON value of [method].
                     *
                     * Unlike [method], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("method")
                    @ExcludeMissing
                    fun _method(): JsonField<Method> = method

                    /**
                     * Returns the raw JSON value of [organizationRoleId].
                     *
                     * Unlike [organizationRoleId], this method doesn't throw if the JSON field has
                     * an unexpected type.
                     */
                    @JsonProperty("organization_role_id")
                    @ExcludeMissing
                    fun _organizationRoleId(): JsonField<String> = organizationRoleId

                    /**
                     * Returns the raw JSON value of [workspaceIds].
                     *
                     * Unlike [workspaceIds], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("workspace_ids")
                    @ExcludeMissing
                    fun _workspaceIds(): JsonField<List<String>> = workspaceIds

                    /**
                     * Returns the raw JSON value of [workspaceRoleId].
                     *
                     * Unlike [workspaceRoleId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("workspace_role_id")
                    @ExcludeMissing
                    fun _workspaceRoleId(): JsonField<String> = workspaceRoleId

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
                         * Returns a mutable builder for constructing an instance of
                         * [SsoProvisioning].
                         *
                         * The following fields are required:
                         * ```java
                         * .method()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [SsoProvisioning]. */
                    class Builder internal constructor() {

                        private var method: JsonField<Method>? = null
                        private var organizationRoleId: JsonField<String> = JsonMissing.of()
                        private var workspaceIds: JsonField<MutableList<String>>? = null
                        private var workspaceRoleId: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(ssoProvisioning: SsoProvisioning) = apply {
                            method = ssoProvisioning.method
                            organizationRoleId = ssoProvisioning.organizationRoleId
                            workspaceIds = ssoProvisioning.workspaceIds.map { it.toMutableList() }
                            workspaceRoleId = ssoProvisioning.workspaceRoleId
                            additionalProperties =
                                ssoProvisioning.additionalProperties.toMutableMap()
                        }

                        /**
                         * How the user signed in: SAML SSO, an organization's OIDC SSO, or a
                         * self-hosted instance's OIDC SSO.
                         */
                        fun method(method: Method) = method(JsonField.of(method))

                        /**
                         * Sets [Builder.method] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.method] with a well-typed [Method] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun method(method: JsonField<Method>) = apply { this.method = method }

                        /**
                         * Role of the created organization membership, set when the user was not
                         * already a member.
                         */
                        fun organizationRoleId(organizationRoleId: String) =
                            organizationRoleId(JsonField.of(organizationRoleId))

                        /**
                         * Sets [Builder.organizationRoleId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.organizationRoleId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun organizationRoleId(organizationRoleId: JsonField<String>) = apply {
                            this.organizationRoleId = organizationRoleId
                        }

                        /** Workspaces the user was added to. */
                        fun workspaceIds(workspaceIds: List<String>) =
                            workspaceIds(JsonField.of(workspaceIds))

                        /**
                         * Sets [Builder.workspaceIds] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.workspaceIds] with a well-typed
                         * `List<String>` value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun workspaceIds(workspaceIds: JsonField<List<String>>) = apply {
                            this.workspaceIds = workspaceIds.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [String] to [workspaceIds].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addWorkspaceId(workspaceId: String) = apply {
                            workspaceIds =
                                (workspaceIds ?: JsonField.of(mutableListOf())).also {
                                    checkKnown("workspaceIds", it).add(workspaceId)
                                }
                        }

                        /** Role of the created workspace memberships. */
                        fun workspaceRoleId(workspaceRoleId: String) =
                            workspaceRoleId(JsonField.of(workspaceRoleId))

                        /**
                         * Sets [Builder.workspaceRoleId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.workspaceRoleId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun workspaceRoleId(workspaceRoleId: JsonField<String>) = apply {
                            this.workspaceRoleId = workspaceRoleId
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [SsoProvisioning].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .method()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): SsoProvisioning =
                            SsoProvisioning(
                                checkRequired("method", method),
                                organizationRoleId,
                                (workspaceIds ?: JsonMissing.of()).map { it.toImmutable() },
                                workspaceRoleId,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): SsoProvisioning = apply {
                        if (validated) {
                            return@apply
                        }

                        method().validate()
                        organizationRoleId()
                        workspaceIds()
                        workspaceRoleId()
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
                        (method.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (organizationRoleId.asKnown().isPresent) 1 else 0) +
                            (workspaceIds.asKnown().getOrNull()?.size ?: 0) +
                            (if (workspaceRoleId.asKnown().isPresent) 1 else 0)

                    /**
                     * How the user signed in: SAML SSO, an organization's OIDC SSO, or a
                     * self-hosted instance's OIDC SSO.
                     */
                    class Method
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            @JvmField val SAML = of("saml")

                            @JvmField val OIDC = of("oidc")

                            @JvmField val SELF_HOSTED_OIDC = of("self_hosted_oidc")

                            @JvmStatic fun of(value: String) = Method(JsonField.of(value))
                        }

                        /** An enum containing [Method]'s known values. */
                        enum class Known {
                            SAML,
                            OIDC,
                            SELF_HOSTED_OIDC,
                        }

                        /**
                         * An enum containing [Method]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Method] can contain an unknown value in a couple of
                         * cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            SAML,
                            OIDC,
                            SELF_HOSTED_OIDC,
                            /**
                             * An enum member indicating that [Method] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                SAML -> Value.SAML
                                OIDC -> Value.OIDC
                                SELF_HOSTED_OIDC -> Value.SELF_HOSTED_OIDC
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws LangChainInvalidDataException if this class instance's value is a
                         *   not a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                SAML -> Known.SAML
                                OIDC -> Known.OIDC
                                SELF_HOSTED_OIDC -> Known.SELF_HOSTED_OIDC
                                else ->
                                    throw LangChainInvalidDataException("Unknown Method: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws LangChainInvalidDataException if this class instance's value does
                         *   not have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString().orElseThrow {
                                LangChainInvalidDataException("Value is not a String")
                            }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws LangChainInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Method = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Method && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is SsoProvisioning &&
                            method == other.method &&
                            organizationRoleId == other.organizationRoleId &&
                            workspaceIds == other.workspaceIds &&
                            workspaceRoleId == other.workspaceRoleId &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            method,
                            organizationRoleId,
                            workspaceIds,
                            workspaceRoleId,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "SsoProvisioning{method=$method, organizationRoleId=$organizationRoleId, workspaceIds=$workspaceIds, workspaceRoleId=$workspaceRoleId, additionalProperties=$additionalProperties}"
                }

                /** Server and tool a Managed Tools gateway routed a call to. */
                class Upstream
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val toolName: JsonField<String>,
                    private val builtinServerKey: JsonField<String>,
                    private val serverId: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("tool_name")
                        @ExcludeMissing
                        toolName: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("builtin_server_key")
                        @ExcludeMissing
                        builtinServerKey: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("server_id")
                        @ExcludeMissing
                        serverId: JsonField<String> = JsonMissing.of(),
                    ) : this(toolName, builtinServerKey, serverId, mutableMapOf())

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun toolName(): String = toolName.getRequired("tool_name")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun builtinServerKey(): Optional<String> =
                        builtinServerKey.getOptional("builtin_server_key")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun serverId(): Optional<String> = serverId.getOptional("server_id")

                    /**
                     * Returns the raw JSON value of [toolName].
                     *
                     * Unlike [toolName], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("tool_name")
                    @ExcludeMissing
                    fun _toolName(): JsonField<String> = toolName

                    /**
                     * Returns the raw JSON value of [builtinServerKey].
                     *
                     * Unlike [builtinServerKey], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("builtin_server_key")
                    @ExcludeMissing
                    fun _builtinServerKey(): JsonField<String> = builtinServerKey

                    /**
                     * Returns the raw JSON value of [serverId].
                     *
                     * Unlike [serverId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("server_id")
                    @ExcludeMissing
                    fun _serverId(): JsonField<String> = serverId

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
                         * Returns a mutable builder for constructing an instance of [Upstream].
                         *
                         * The following fields are required:
                         * ```java
                         * .toolName()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Upstream]. */
                    class Builder internal constructor() {

                        private var toolName: JsonField<String>? = null
                        private var builtinServerKey: JsonField<String> = JsonMissing.of()
                        private var serverId: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(upstream: Upstream) = apply {
                            toolName = upstream.toolName
                            builtinServerKey = upstream.builtinServerKey
                            serverId = upstream.serverId
                            additionalProperties = upstream.additionalProperties.toMutableMap()
                        }

                        fun toolName(toolName: String) = toolName(JsonField.of(toolName))

                        /**
                         * Sets [Builder.toolName] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.toolName] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun toolName(toolName: JsonField<String>) = apply {
                            this.toolName = toolName
                        }

                        fun builtinServerKey(builtinServerKey: String) =
                            builtinServerKey(JsonField.of(builtinServerKey))

                        /**
                         * Sets [Builder.builtinServerKey] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.builtinServerKey] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun builtinServerKey(builtinServerKey: JsonField<String>) = apply {
                            this.builtinServerKey = builtinServerKey
                        }

                        fun serverId(serverId: String) = serverId(JsonField.of(serverId))

                        /**
                         * Sets [Builder.serverId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.serverId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun serverId(serverId: JsonField<String>) = apply {
                            this.serverId = serverId
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Upstream].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .toolName()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Upstream =
                            Upstream(
                                checkRequired("toolName", toolName),
                                builtinServerKey,
                                serverId,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): Upstream = apply {
                        if (validated) {
                            return@apply
                        }

                        toolName()
                        builtinServerKey()
                        serverId()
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
                        (if (toolName.asKnown().isPresent) 1 else 0) +
                            (if (builtinServerKey.asKnown().isPresent) 1 else 0) +
                            (if (serverId.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Upstream &&
                            toolName == other.toolName &&
                            builtinServerKey == other.builtinServerKey &&
                            serverId == other.serverId &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(toolName, builtinServerKey, serverId, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Upstream{toolName=$toolName, builtinServerKey=$builtinServerKey, serverId=$serverId, additionalProperties=$additionalProperties}"
                }

                /** A workload's swap under a federation rule. Never either token. */
                class WorkloadTokenExchange
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val federationRuleId: JsonField<String>,
                    private val issuer: JsonField<String>,
                    private val serviceAccountId: JsonField<String>,
                    private val exp: JsonField<OffsetDateTime>,
                    private val jti: JsonField<String>,
                    private val refusalReason: JsonField<String>,
                    private val subject: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("federation_rule_id")
                        @ExcludeMissing
                        federationRuleId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("issuer")
                        @ExcludeMissing
                        issuer: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("service_account_id")
                        @ExcludeMissing
                        serviceAccountId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("exp")
                        @ExcludeMissing
                        exp: JsonField<OffsetDateTime> = JsonMissing.of(),
                        @JsonProperty("jti")
                        @ExcludeMissing
                        jti: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("refusal_reason")
                        @ExcludeMissing
                        refusalReason: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("subject")
                        @ExcludeMissing
                        subject: JsonField<String> = JsonMissing.of(),
                    ) : this(
                        federationRuleId,
                        issuer,
                        serviceAccountId,
                        exp,
                        jti,
                        refusalReason,
                        subject,
                        mutableMapOf(),
                    )

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun federationRuleId(): String =
                        federationRuleId.getRequired("federation_rule_id")

                    /**
                     * The rule's issuer.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun issuer(): String = issuer.getRequired("issuer")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun serviceAccountId(): String =
                        serviceAccountId.getRequired("service_account_id")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun exp(): Optional<OffsetDateTime> = exp.getOptional("exp")

                    /**
                     * ID of the access token issued.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun jti(): Optional<String> = jti.getOptional("jti")

                    /**
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun refusalReason(): Optional<String> =
                        refusalReason.getOptional("refusal_reason")

                    /**
                     * The workload token's subject, once its signature checked out.
                     *
                     * @throws LangChainInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun subject(): Optional<String> = subject.getOptional("subject")

                    /**
                     * Returns the raw JSON value of [federationRuleId].
                     *
                     * Unlike [federationRuleId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("federation_rule_id")
                    @ExcludeMissing
                    fun _federationRuleId(): JsonField<String> = federationRuleId

                    /**
                     * Returns the raw JSON value of [issuer].
                     *
                     * Unlike [issuer], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("issuer")
                    @ExcludeMissing
                    fun _issuer(): JsonField<String> = issuer

                    /**
                     * Returns the raw JSON value of [serviceAccountId].
                     *
                     * Unlike [serviceAccountId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("service_account_id")
                    @ExcludeMissing
                    fun _serviceAccountId(): JsonField<String> = serviceAccountId

                    /**
                     * Returns the raw JSON value of [exp].
                     *
                     * Unlike [exp], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("exp") @ExcludeMissing fun _exp(): JsonField<OffsetDateTime> = exp

                    /**
                     * Returns the raw JSON value of [jti].
                     *
                     * Unlike [jti], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("jti") @ExcludeMissing fun _jti(): JsonField<String> = jti

                    /**
                     * Returns the raw JSON value of [refusalReason].
                     *
                     * Unlike [refusalReason], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("refusal_reason")
                    @ExcludeMissing
                    fun _refusalReason(): JsonField<String> = refusalReason

                    /**
                     * Returns the raw JSON value of [subject].
                     *
                     * Unlike [subject], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("subject")
                    @ExcludeMissing
                    fun _subject(): JsonField<String> = subject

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
                         * Returns a mutable builder for constructing an instance of
                         * [WorkloadTokenExchange].
                         *
                         * The following fields are required:
                         * ```java
                         * .federationRuleId()
                         * .issuer()
                         * .serviceAccountId()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [WorkloadTokenExchange]. */
                    class Builder internal constructor() {

                        private var federationRuleId: JsonField<String>? = null
                        private var issuer: JsonField<String>? = null
                        private var serviceAccountId: JsonField<String>? = null
                        private var exp: JsonField<OffsetDateTime> = JsonMissing.of()
                        private var jti: JsonField<String> = JsonMissing.of()
                        private var refusalReason: JsonField<String> = JsonMissing.of()
                        private var subject: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(workloadTokenExchange: WorkloadTokenExchange) = apply {
                            federationRuleId = workloadTokenExchange.federationRuleId
                            issuer = workloadTokenExchange.issuer
                            serviceAccountId = workloadTokenExchange.serviceAccountId
                            exp = workloadTokenExchange.exp
                            jti = workloadTokenExchange.jti
                            refusalReason = workloadTokenExchange.refusalReason
                            subject = workloadTokenExchange.subject
                            additionalProperties =
                                workloadTokenExchange.additionalProperties.toMutableMap()
                        }

                        fun federationRuleId(federationRuleId: String) =
                            federationRuleId(JsonField.of(federationRuleId))

                        /**
                         * Sets [Builder.federationRuleId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.federationRuleId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun federationRuleId(federationRuleId: JsonField<String>) = apply {
                            this.federationRuleId = federationRuleId
                        }

                        /** The rule's issuer. */
                        fun issuer(issuer: String) = issuer(JsonField.of(issuer))

                        /**
                         * Sets [Builder.issuer] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.issuer] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun issuer(issuer: JsonField<String>) = apply { this.issuer = issuer }

                        fun serviceAccountId(serviceAccountId: String) =
                            serviceAccountId(JsonField.of(serviceAccountId))

                        /**
                         * Sets [Builder.serviceAccountId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.serviceAccountId] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun serviceAccountId(serviceAccountId: JsonField<String>) = apply {
                            this.serviceAccountId = serviceAccountId
                        }

                        fun exp(exp: OffsetDateTime) = exp(JsonField.of(exp))

                        /**
                         * Sets [Builder.exp] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.exp] with a well-typed [OffsetDateTime]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun exp(exp: JsonField<OffsetDateTime>) = apply { this.exp = exp }

                        /** ID of the access token issued. */
                        fun jti(jti: String) = jti(JsonField.of(jti))

                        /**
                         * Sets [Builder.jti] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.jti] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun jti(jti: JsonField<String>) = apply { this.jti = jti }

                        fun refusalReason(refusalReason: String) =
                            refusalReason(JsonField.of(refusalReason))

                        /**
                         * Sets [Builder.refusalReason] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.refusalReason] with a well-typed
                         * [String] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun refusalReason(refusalReason: JsonField<String>) = apply {
                            this.refusalReason = refusalReason
                        }

                        /** The workload token's subject, once its signature checked out. */
                        fun subject(subject: String) = subject(JsonField.of(subject))

                        /**
                         * Sets [Builder.subject] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.subject] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun subject(subject: JsonField<String>) = apply { this.subject = subject }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [WorkloadTokenExchange].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .federationRuleId()
                         * .issuer()
                         * .serviceAccountId()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): WorkloadTokenExchange =
                            WorkloadTokenExchange(
                                checkRequired("federationRuleId", federationRuleId),
                                checkRequired("issuer", issuer),
                                checkRequired("serviceAccountId", serviceAccountId),
                                exp,
                                jti,
                                refusalReason,
                                subject,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws LangChainInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): WorkloadTokenExchange = apply {
                        if (validated) {
                            return@apply
                        }

                        federationRuleId()
                        issuer()
                        serviceAccountId()
                        exp()
                        jti()
                        refusalReason()
                        subject()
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
                        (if (federationRuleId.asKnown().isPresent) 1 else 0) +
                            (if (issuer.asKnown().isPresent) 1 else 0) +
                            (if (serviceAccountId.asKnown().isPresent) 1 else 0) +
                            (if (exp.asKnown().isPresent) 1 else 0) +
                            (if (jti.asKnown().isPresent) 1 else 0) +
                            (if (refusalReason.asKnown().isPresent) 1 else 0) +
                            (if (subject.asKnown().isPresent) 1 else 0)

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is WorkloadTokenExchange &&
                            federationRuleId == other.federationRuleId &&
                            issuer == other.issuer &&
                            serviceAccountId == other.serviceAccountId &&
                            exp == other.exp &&
                            jti == other.jti &&
                            refusalReason == other.refusalReason &&
                            subject == other.subject &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            federationRuleId,
                            issuer,
                            serviceAccountId,
                            exp,
                            jti,
                            refusalReason,
                            subject,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "WorkloadTokenExchange{federationRuleId=$federationRuleId, issuer=$issuer, serviceAccountId=$serviceAccountId, exp=$exp, jti=$jti, refusalReason=$refusalReason, subject=$subject, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Enrichments &&
                        agentAccessToken == other.agentAccessToken &&
                        agentCheck == other.agentCheck &&
                        caller == other.caller &&
                        clientHost == other.clientHost &&
                        clientPort == other.clientPort &&
                        delegatedFromFunctionId == other.delegatedFromFunctionId &&
                        delegatedFromSandboxId == other.delegatedFromSandboxId &&
                        durationMilliseconds == other.durationMilliseconds &&
                        federatedAgentAccessToken == other.federatedAgentAccessToken &&
                        federatedWorkload == other.federatedWorkload &&
                        gateway == other.gateway &&
                        isToolError == other.isToolError &&
                        requestMethod == other.requestMethod &&
                        requestPath == other.requestPath &&
                        resourceIds == other.resourceIds &&
                        resourceOwnerLsUserId == other.resourceOwnerLsUserId &&
                        responseStatusCode == other.responseStatusCode &&
                        sandboxCluster == other.sandboxCluster &&
                        server == other.server &&
                        simulation == other.simulation &&
                        ssoProvisioning == other.ssoProvisioning &&
                        toolName == other.toolName &&
                        upstream == other.upstream &&
                        userAgent == other.userAgent &&
                        workloadTokenExchange == other.workloadTokenExchange &&
                        workspaceIds == other.workspaceIds &&
                        xForwardedFor == other.xForwardedFor &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        agentAccessToken,
                        agentCheck,
                        caller,
                        clientHost,
                        clientPort,
                        delegatedFromFunctionId,
                        delegatedFromSandboxId,
                        durationMilliseconds,
                        federatedAgentAccessToken,
                        federatedWorkload,
                        gateway,
                        isToolError,
                        requestMethod,
                        requestPath,
                        resourceIds,
                        resourceOwnerLsUserId,
                        responseStatusCode,
                        sandboxCluster,
                        server,
                        simulation,
                        ssoProvisioning,
                        toolName,
                        upstream,
                        userAgent,
                        workloadTokenExchange,
                        workspaceIds,
                        xForwardedFor,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Enrichments{agentAccessToken=$agentAccessToken, agentCheck=$agentCheck, caller=$caller, clientHost=$clientHost, clientPort=$clientPort, delegatedFromFunctionId=$delegatedFromFunctionId, delegatedFromSandboxId=$delegatedFromSandboxId, durationMilliseconds=$durationMilliseconds, federatedAgentAccessToken=$federatedAgentAccessToken, federatedWorkload=$federatedWorkload, gateway=$gateway, isToolError=$isToolError, requestMethod=$requestMethod, requestPath=$requestPath, resourceIds=$resourceIds, resourceOwnerLsUserId=$resourceOwnerLsUserId, responseStatusCode=$responseStatusCode, sandboxCluster=$sandboxCluster, server=$server, simulation=$simulation, ssoProvisioning=$ssoProvisioning, toolName=$toolName, upstream=$upstream, userAgent=$userAgent, workloadTokenExchange=$workloadTokenExchange, workspaceIds=$workspaceIds, xForwardedFor=$xForwardedFor, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is OriginalAuditLog &&
                    id == other.id &&
                    apiKeyId == other.apiKeyId &&
                    enrichments == other.enrichments &&
                    lsUserId == other.lsUserId &&
                    operationName == other.operationName &&
                    operationSucceeded == other.operationSucceeded &&
                    organizationId == other.organizationId &&
                    requestTime == other.requestTime &&
                    userId == other.userId &&
                    workspaceId == other.workspaceId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    apiKeyId,
                    enrichments,
                    lsUserId,
                    operationName,
                    operationSucceeded,
                    organizationId,
                    requestTime,
                    userId,
                    workspaceId,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "OriginalAuditLog{id=$id, apiKeyId=$apiKeyId, enrichments=$enrichments, lsUserId=$lsUserId, operationName=$operationName, operationSucceeded=$operationSucceeded, organizationId=$organizationId, requestTime=$requestTime, userId=$userId, workspaceId=$workspaceId, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Unmapped &&
                originalAuditLog == other.originalAuditLog &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(originalAuditLog, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Unmapped{originalAuditLog=$originalAuditLog, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AuditLogListResponse &&
            activityId == other.activityId &&
            activityName == other.activityName &&
            actor == other.actor &&
            api == other.api &&
            categoryName == other.categoryName &&
            categoryUid == other.categoryUid &&
            className == other.className &&
            classUid == other.classUid &&
            httpRequest == other.httpRequest &&
            httpResponse == other.httpResponse &&
            metadata == other.metadata &&
            resources == other.resources &&
            severityId == other.severityId &&
            srcEndpoint == other.srcEndpoint &&
            status == other.status &&
            statusId == other.statusId &&
            time == other.time &&
            typeUid == other.typeUid &&
            unmapped == other.unmapped &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            activityId,
            activityName,
            actor,
            api,
            categoryName,
            categoryUid,
            className,
            classUid,
            httpRequest,
            httpResponse,
            metadata,
            resources,
            severityId,
            srcEndpoint,
            status,
            statusId,
            time,
            typeUid,
            unmapped,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AuditLogListResponse{activityId=$activityId, activityName=$activityName, actor=$actor, api=$api, categoryName=$categoryName, categoryUid=$categoryUid, className=$className, classUid=$classUid, httpRequest=$httpRequest, httpResponse=$httpResponse, metadata=$metadata, resources=$resources, severityId=$severityId, srcEndpoint=$srcEndpoint, status=$status, statusId=$statusId, time=$time, typeUid=$typeUid, unmapped=$unmapped, additionalProperties=$additionalProperties}"
}
