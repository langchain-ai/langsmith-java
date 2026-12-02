// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sandboxes.networklogs

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.langchain.smith.core.ExcludeMissing
import com.langchain.smith.core.JsonField
import com.langchain.smith.core.JsonMissing
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.checkKnown
import com.langchain.smith.core.toImmutable
import com.langchain.smith.errors.LangChainInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class NetworkActivity
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val activityId: JsonField<String>,
    private val activityVersion: JsonField<Long>,
    private val aggregationCount: JsonField<Long>,
    private val aggregationUnit: JsonField<String>,
    private val authVerdict: JsonField<String>,
    private val byteScope: JsonField<String>,
    private val bytesReceived: JsonField<Long>,
    private val bytesSent: JsonField<Long>,
    private val decisions: JsonField<List<Decision>>,
    private val destinationHost: JsonField<String>,
    private val destinationIp: JsonField<String>,
    private val destinationPort: JsonField<Long>,
    private val direction: JsonField<String>,
    private val dnsQueryType: JsonField<Long>,
    private val dnsResponseCode: JsonField<Long>,
    private val endedAt: JsonField<OffsetDateTime>,
    private val eventId: JsonField<String>,
    private val failureReason: JsonField<String>,
    private val guestReported: JsonField<Boolean>,
    private val httpStatus: JsonField<Long>,
    private val method: JsonField<String>,
    private val observedAt: JsonField<OffsetDateTime>,
    private val outcome: JsonField<String>,
    private val parentActivityId: JsonField<String>,
    private val policyVerdict: JsonField<String>,
    private val producerId: JsonField<String>,
    private val producerSequence: JsonField<Long>,
    private val protocol: JsonField<String>,
    private val responseOrigin: JsonField<String>,
    private val servicePort: JsonField<Long>,
    private val source: JsonField<String>,
    private val sources: JsonField<List<String>>,
    private val startedAt: JsonField<OffsetDateTime>,
    private val visibility: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("activity_id")
        @ExcludeMissing
        activityId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("activity_version")
        @ExcludeMissing
        activityVersion: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("aggregation_count")
        @ExcludeMissing
        aggregationCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("aggregation_unit")
        @ExcludeMissing
        aggregationUnit: JsonField<String> = JsonMissing.of(),
        @JsonProperty("auth_verdict")
        @ExcludeMissing
        authVerdict: JsonField<String> = JsonMissing.of(),
        @JsonProperty("byte_scope") @ExcludeMissing byteScope: JsonField<String> = JsonMissing.of(),
        @JsonProperty("bytes_received")
        @ExcludeMissing
        bytesReceived: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("bytes_sent") @ExcludeMissing bytesSent: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("decisions")
        @ExcludeMissing
        decisions: JsonField<List<Decision>> = JsonMissing.of(),
        @JsonProperty("destination_host")
        @ExcludeMissing
        destinationHost: JsonField<String> = JsonMissing.of(),
        @JsonProperty("destination_ip")
        @ExcludeMissing
        destinationIp: JsonField<String> = JsonMissing.of(),
        @JsonProperty("destination_port")
        @ExcludeMissing
        destinationPort: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("direction") @ExcludeMissing direction: JsonField<String> = JsonMissing.of(),
        @JsonProperty("dns_query_type")
        @ExcludeMissing
        dnsQueryType: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("dns_response_code")
        @ExcludeMissing
        dnsResponseCode: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("ended_at")
        @ExcludeMissing
        endedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("event_id") @ExcludeMissing eventId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("failure_reason")
        @ExcludeMissing
        failureReason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("guest_reported")
        @ExcludeMissing
        guestReported: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("http_status") @ExcludeMissing httpStatus: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("method") @ExcludeMissing method: JsonField<String> = JsonMissing.of(),
        @JsonProperty("observed_at")
        @ExcludeMissing
        observedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("outcome") @ExcludeMissing outcome: JsonField<String> = JsonMissing.of(),
        @JsonProperty("parent_activity_id")
        @ExcludeMissing
        parentActivityId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("policy_verdict")
        @ExcludeMissing
        policyVerdict: JsonField<String> = JsonMissing.of(),
        @JsonProperty("producer_id")
        @ExcludeMissing
        producerId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("producer_sequence")
        @ExcludeMissing
        producerSequence: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("protocol") @ExcludeMissing protocol: JsonField<String> = JsonMissing.of(),
        @JsonProperty("response_origin")
        @ExcludeMissing
        responseOrigin: JsonField<String> = JsonMissing.of(),
        @JsonProperty("service_port")
        @ExcludeMissing
        servicePort: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("source") @ExcludeMissing source: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sources")
        @ExcludeMissing
        sources: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("started_at")
        @ExcludeMissing
        startedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("visibility") @ExcludeMissing visibility: JsonField<String> = JsonMissing.of(),
    ) : this(
        activityId,
        activityVersion,
        aggregationCount,
        aggregationUnit,
        authVerdict,
        byteScope,
        bytesReceived,
        bytesSent,
        decisions,
        destinationHost,
        destinationIp,
        destinationPort,
        direction,
        dnsQueryType,
        dnsResponseCode,
        endedAt,
        eventId,
        failureReason,
        guestReported,
        httpStatus,
        method,
        observedAt,
        outcome,
        parentActivityId,
        policyVerdict,
        producerId,
        producerSequence,
        protocol,
        responseOrigin,
        servicePort,
        source,
        sources,
        startedAt,
        visibility,
        mutableMapOf(),
    )

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun activityId(): Optional<String> = activityId.getOptional("activity_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun activityVersion(): Optional<Long> = activityVersion.getOptional("activity_version")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun aggregationCount(): Optional<Long> = aggregationCount.getOptional("aggregation_count")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun aggregationUnit(): Optional<String> = aggregationUnit.getOptional("aggregation_unit")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun authVerdict(): Optional<String> = authVerdict.getOptional("auth_verdict")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun byteScope(): Optional<String> = byteScope.getOptional("byte_scope")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun bytesReceived(): Optional<Long> = bytesReceived.getOptional("bytes_received")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun bytesSent(): Optional<Long> = bytesSent.getOptional("bytes_sent")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun decisions(): Optional<List<Decision>> = decisions.getOptional("decisions")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun destinationHost(): Optional<String> = destinationHost.getOptional("destination_host")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun destinationIp(): Optional<String> = destinationIp.getOptional("destination_ip")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun destinationPort(): Optional<Long> = destinationPort.getOptional("destination_port")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun direction(): Optional<String> = direction.getOptional("direction")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dnsQueryType(): Optional<Long> = dnsQueryType.getOptional("dns_query_type")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dnsResponseCode(): Optional<Long> = dnsResponseCode.getOptional("dns_response_code")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun endedAt(): Optional<OffsetDateTime> = endedAt.getOptional("ended_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun eventId(): Optional<String> = eventId.getOptional("event_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun failureReason(): Optional<String> = failureReason.getOptional("failure_reason")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun guestReported(): Optional<Boolean> = guestReported.getOptional("guest_reported")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun httpStatus(): Optional<Long> = httpStatus.getOptional("http_status")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun method(): Optional<String> = method.getOptional("method")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun observedAt(): Optional<OffsetDateTime> = observedAt.getOptional("observed_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outcome(): Optional<String> = outcome.getOptional("outcome")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun parentActivityId(): Optional<String> = parentActivityId.getOptional("parent_activity_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun policyVerdict(): Optional<String> = policyVerdict.getOptional("policy_verdict")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun producerId(): Optional<String> = producerId.getOptional("producer_id")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun producerSequence(): Optional<Long> = producerSequence.getOptional("producer_sequence")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun protocol(): Optional<String> = protocol.getOptional("protocol")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun responseOrigin(): Optional<String> = responseOrigin.getOptional("response_origin")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun servicePort(): Optional<Long> = servicePort.getOptional("service_port")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun source(): Optional<String> = source.getOptional("source")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sources(): Optional<List<String>> = sources.getOptional("sources")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startedAt(): Optional<OffsetDateTime> = startedAt.getOptional("started_at")

    /**
     * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun visibility(): Optional<String> = visibility.getOptional("visibility")

    /**
     * Returns the raw JSON value of [activityId].
     *
     * Unlike [activityId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("activity_id") @ExcludeMissing fun _activityId(): JsonField<String> = activityId

    /**
     * Returns the raw JSON value of [activityVersion].
     *
     * Unlike [activityVersion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("activity_version")
    @ExcludeMissing
    fun _activityVersion(): JsonField<Long> = activityVersion

    /**
     * Returns the raw JSON value of [aggregationCount].
     *
     * Unlike [aggregationCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("aggregation_count")
    @ExcludeMissing
    fun _aggregationCount(): JsonField<Long> = aggregationCount

    /**
     * Returns the raw JSON value of [aggregationUnit].
     *
     * Unlike [aggregationUnit], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("aggregation_unit")
    @ExcludeMissing
    fun _aggregationUnit(): JsonField<String> = aggregationUnit

    /**
     * Returns the raw JSON value of [authVerdict].
     *
     * Unlike [authVerdict], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("auth_verdict")
    @ExcludeMissing
    fun _authVerdict(): JsonField<String> = authVerdict

    /**
     * Returns the raw JSON value of [byteScope].
     *
     * Unlike [byteScope], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("byte_scope") @ExcludeMissing fun _byteScope(): JsonField<String> = byteScope

    /**
     * Returns the raw JSON value of [bytesReceived].
     *
     * Unlike [bytesReceived], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bytes_received")
    @ExcludeMissing
    fun _bytesReceived(): JsonField<Long> = bytesReceived

    /**
     * Returns the raw JSON value of [bytesSent].
     *
     * Unlike [bytesSent], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bytes_sent") @ExcludeMissing fun _bytesSent(): JsonField<Long> = bytesSent

    /**
     * Returns the raw JSON value of [decisions].
     *
     * Unlike [decisions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("decisions")
    @ExcludeMissing
    fun _decisions(): JsonField<List<Decision>> = decisions

    /**
     * Returns the raw JSON value of [destinationHost].
     *
     * Unlike [destinationHost], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("destination_host")
    @ExcludeMissing
    fun _destinationHost(): JsonField<String> = destinationHost

    /**
     * Returns the raw JSON value of [destinationIp].
     *
     * Unlike [destinationIp], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("destination_ip")
    @ExcludeMissing
    fun _destinationIp(): JsonField<String> = destinationIp

    /**
     * Returns the raw JSON value of [destinationPort].
     *
     * Unlike [destinationPort], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("destination_port")
    @ExcludeMissing
    fun _destinationPort(): JsonField<Long> = destinationPort

    /**
     * Returns the raw JSON value of [direction].
     *
     * Unlike [direction], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("direction") @ExcludeMissing fun _direction(): JsonField<String> = direction

    /**
     * Returns the raw JSON value of [dnsQueryType].
     *
     * Unlike [dnsQueryType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dns_query_type")
    @ExcludeMissing
    fun _dnsQueryType(): JsonField<Long> = dnsQueryType

    /**
     * Returns the raw JSON value of [dnsResponseCode].
     *
     * Unlike [dnsResponseCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dns_response_code")
    @ExcludeMissing
    fun _dnsResponseCode(): JsonField<Long> = dnsResponseCode

    /**
     * Returns the raw JSON value of [endedAt].
     *
     * Unlike [endedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ended_at") @ExcludeMissing fun _endedAt(): JsonField<OffsetDateTime> = endedAt

    /**
     * Returns the raw JSON value of [eventId].
     *
     * Unlike [eventId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("event_id") @ExcludeMissing fun _eventId(): JsonField<String> = eventId

    /**
     * Returns the raw JSON value of [failureReason].
     *
     * Unlike [failureReason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("failure_reason")
    @ExcludeMissing
    fun _failureReason(): JsonField<String> = failureReason

    /**
     * Returns the raw JSON value of [guestReported].
     *
     * Unlike [guestReported], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("guest_reported")
    @ExcludeMissing
    fun _guestReported(): JsonField<Boolean> = guestReported

    /**
     * Returns the raw JSON value of [httpStatus].
     *
     * Unlike [httpStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("http_status") @ExcludeMissing fun _httpStatus(): JsonField<Long> = httpStatus

    /**
     * Returns the raw JSON value of [method].
     *
     * Unlike [method], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("method") @ExcludeMissing fun _method(): JsonField<String> = method

    /**
     * Returns the raw JSON value of [observedAt].
     *
     * Unlike [observedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("observed_at")
    @ExcludeMissing
    fun _observedAt(): JsonField<OffsetDateTime> = observedAt

    /**
     * Returns the raw JSON value of [outcome].
     *
     * Unlike [outcome], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("outcome") @ExcludeMissing fun _outcome(): JsonField<String> = outcome

    /**
     * Returns the raw JSON value of [parentActivityId].
     *
     * Unlike [parentActivityId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("parent_activity_id")
    @ExcludeMissing
    fun _parentActivityId(): JsonField<String> = parentActivityId

    /**
     * Returns the raw JSON value of [policyVerdict].
     *
     * Unlike [policyVerdict], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("policy_verdict")
    @ExcludeMissing
    fun _policyVerdict(): JsonField<String> = policyVerdict

    /**
     * Returns the raw JSON value of [producerId].
     *
     * Unlike [producerId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("producer_id") @ExcludeMissing fun _producerId(): JsonField<String> = producerId

    /**
     * Returns the raw JSON value of [producerSequence].
     *
     * Unlike [producerSequence], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("producer_sequence")
    @ExcludeMissing
    fun _producerSequence(): JsonField<Long> = producerSequence

    /**
     * Returns the raw JSON value of [protocol].
     *
     * Unlike [protocol], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("protocol") @ExcludeMissing fun _protocol(): JsonField<String> = protocol

    /**
     * Returns the raw JSON value of [responseOrigin].
     *
     * Unlike [responseOrigin], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("response_origin")
    @ExcludeMissing
    fun _responseOrigin(): JsonField<String> = responseOrigin

    /**
     * Returns the raw JSON value of [servicePort].
     *
     * Unlike [servicePort], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("service_port") @ExcludeMissing fun _servicePort(): JsonField<Long> = servicePort

    /**
     * Returns the raw JSON value of [source].
     *
     * Unlike [source], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source") @ExcludeMissing fun _source(): JsonField<String> = source

    /**
     * Returns the raw JSON value of [sources].
     *
     * Unlike [sources], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sources") @ExcludeMissing fun _sources(): JsonField<List<String>> = sources

    /**
     * Returns the raw JSON value of [startedAt].
     *
     * Unlike [startedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("started_at")
    @ExcludeMissing
    fun _startedAt(): JsonField<OffsetDateTime> = startedAt

    /**
     * Returns the raw JSON value of [visibility].
     *
     * Unlike [visibility], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("visibility") @ExcludeMissing fun _visibility(): JsonField<String> = visibility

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

        /** Returns a mutable builder for constructing an instance of [NetworkActivity]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NetworkActivity]. */
    class Builder internal constructor() {

        private var activityId: JsonField<String> = JsonMissing.of()
        private var activityVersion: JsonField<Long> = JsonMissing.of()
        private var aggregationCount: JsonField<Long> = JsonMissing.of()
        private var aggregationUnit: JsonField<String> = JsonMissing.of()
        private var authVerdict: JsonField<String> = JsonMissing.of()
        private var byteScope: JsonField<String> = JsonMissing.of()
        private var bytesReceived: JsonField<Long> = JsonMissing.of()
        private var bytesSent: JsonField<Long> = JsonMissing.of()
        private var decisions: JsonField<MutableList<Decision>>? = null
        private var destinationHost: JsonField<String> = JsonMissing.of()
        private var destinationIp: JsonField<String> = JsonMissing.of()
        private var destinationPort: JsonField<Long> = JsonMissing.of()
        private var direction: JsonField<String> = JsonMissing.of()
        private var dnsQueryType: JsonField<Long> = JsonMissing.of()
        private var dnsResponseCode: JsonField<Long> = JsonMissing.of()
        private var endedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var eventId: JsonField<String> = JsonMissing.of()
        private var failureReason: JsonField<String> = JsonMissing.of()
        private var guestReported: JsonField<Boolean> = JsonMissing.of()
        private var httpStatus: JsonField<Long> = JsonMissing.of()
        private var method: JsonField<String> = JsonMissing.of()
        private var observedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var outcome: JsonField<String> = JsonMissing.of()
        private var parentActivityId: JsonField<String> = JsonMissing.of()
        private var policyVerdict: JsonField<String> = JsonMissing.of()
        private var producerId: JsonField<String> = JsonMissing.of()
        private var producerSequence: JsonField<Long> = JsonMissing.of()
        private var protocol: JsonField<String> = JsonMissing.of()
        private var responseOrigin: JsonField<String> = JsonMissing.of()
        private var servicePort: JsonField<Long> = JsonMissing.of()
        private var source: JsonField<String> = JsonMissing.of()
        private var sources: JsonField<MutableList<String>>? = null
        private var startedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var visibility: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(networkActivity: NetworkActivity) = apply {
            activityId = networkActivity.activityId
            activityVersion = networkActivity.activityVersion
            aggregationCount = networkActivity.aggregationCount
            aggregationUnit = networkActivity.aggregationUnit
            authVerdict = networkActivity.authVerdict
            byteScope = networkActivity.byteScope
            bytesReceived = networkActivity.bytesReceived
            bytesSent = networkActivity.bytesSent
            decisions = networkActivity.decisions.map { it.toMutableList() }
            destinationHost = networkActivity.destinationHost
            destinationIp = networkActivity.destinationIp
            destinationPort = networkActivity.destinationPort
            direction = networkActivity.direction
            dnsQueryType = networkActivity.dnsQueryType
            dnsResponseCode = networkActivity.dnsResponseCode
            endedAt = networkActivity.endedAt
            eventId = networkActivity.eventId
            failureReason = networkActivity.failureReason
            guestReported = networkActivity.guestReported
            httpStatus = networkActivity.httpStatus
            method = networkActivity.method
            observedAt = networkActivity.observedAt
            outcome = networkActivity.outcome
            parentActivityId = networkActivity.parentActivityId
            policyVerdict = networkActivity.policyVerdict
            producerId = networkActivity.producerId
            producerSequence = networkActivity.producerSequence
            protocol = networkActivity.protocol
            responseOrigin = networkActivity.responseOrigin
            servicePort = networkActivity.servicePort
            source = networkActivity.source
            sources = networkActivity.sources.map { it.toMutableList() }
            startedAt = networkActivity.startedAt
            visibility = networkActivity.visibility
            additionalProperties = networkActivity.additionalProperties.toMutableMap()
        }

        fun activityId(activityId: String) = activityId(JsonField.of(activityId))

        /**
         * Sets [Builder.activityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.activityId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun activityId(activityId: JsonField<String>) = apply { this.activityId = activityId }

        fun activityVersion(activityVersion: Long) = activityVersion(JsonField.of(activityVersion))

        /**
         * Sets [Builder.activityVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.activityVersion] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun activityVersion(activityVersion: JsonField<Long>) = apply {
            this.activityVersion = activityVersion
        }

        fun aggregationCount(aggregationCount: Long) =
            aggregationCount(JsonField.of(aggregationCount))

        /**
         * Sets [Builder.aggregationCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aggregationCount] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun aggregationCount(aggregationCount: JsonField<Long>) = apply {
            this.aggregationCount = aggregationCount
        }

        fun aggregationUnit(aggregationUnit: String) =
            aggregationUnit(JsonField.of(aggregationUnit))

        /**
         * Sets [Builder.aggregationUnit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aggregationUnit] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun aggregationUnit(aggregationUnit: JsonField<String>) = apply {
            this.aggregationUnit = aggregationUnit
        }

        fun authVerdict(authVerdict: String) = authVerdict(JsonField.of(authVerdict))

        /**
         * Sets [Builder.authVerdict] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authVerdict] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun authVerdict(authVerdict: JsonField<String>) = apply { this.authVerdict = authVerdict }

        fun byteScope(byteScope: String) = byteScope(JsonField.of(byteScope))

        /**
         * Sets [Builder.byteScope] to an arbitrary JSON value.
         *
         * You should usually call [Builder.byteScope] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun byteScope(byteScope: JsonField<String>) = apply { this.byteScope = byteScope }

        fun bytesReceived(bytesReceived: Long) = bytesReceived(JsonField.of(bytesReceived))

        /**
         * Sets [Builder.bytesReceived] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bytesReceived] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun bytesReceived(bytesReceived: JsonField<Long>) = apply {
            this.bytesReceived = bytesReceived
        }

        fun bytesSent(bytesSent: Long) = bytesSent(JsonField.of(bytesSent))

        /**
         * Sets [Builder.bytesSent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bytesSent] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bytesSent(bytesSent: JsonField<Long>) = apply { this.bytesSent = bytesSent }

        fun decisions(decisions: List<Decision>) = decisions(JsonField.of(decisions))

        /**
         * Sets [Builder.decisions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.decisions] with a well-typed `List<Decision>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun decisions(decisions: JsonField<List<Decision>>) = apply {
            this.decisions = decisions.map { it.toMutableList() }
        }

        /**
         * Adds a single [Decision] to [decisions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDecision(decision: Decision) = apply {
            decisions =
                (decisions ?: JsonField.of(mutableListOf())).also {
                    checkKnown("decisions", it).add(decision)
                }
        }

        fun destinationHost(destinationHost: String) =
            destinationHost(JsonField.of(destinationHost))

        /**
         * Sets [Builder.destinationHost] to an arbitrary JSON value.
         *
         * You should usually call [Builder.destinationHost] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun destinationHost(destinationHost: JsonField<String>) = apply {
            this.destinationHost = destinationHost
        }

        fun destinationIp(destinationIp: String) = destinationIp(JsonField.of(destinationIp))

        /**
         * Sets [Builder.destinationIp] to an arbitrary JSON value.
         *
         * You should usually call [Builder.destinationIp] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun destinationIp(destinationIp: JsonField<String>) = apply {
            this.destinationIp = destinationIp
        }

        fun destinationPort(destinationPort: Long) = destinationPort(JsonField.of(destinationPort))

        /**
         * Sets [Builder.destinationPort] to an arbitrary JSON value.
         *
         * You should usually call [Builder.destinationPort] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun destinationPort(destinationPort: JsonField<Long>) = apply {
            this.destinationPort = destinationPort
        }

        fun direction(direction: String) = direction(JsonField.of(direction))

        /**
         * Sets [Builder.direction] to an arbitrary JSON value.
         *
         * You should usually call [Builder.direction] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun direction(direction: JsonField<String>) = apply { this.direction = direction }

        fun dnsQueryType(dnsQueryType: Long) = dnsQueryType(JsonField.of(dnsQueryType))

        /**
         * Sets [Builder.dnsQueryType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dnsQueryType] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dnsQueryType(dnsQueryType: JsonField<Long>) = apply { this.dnsQueryType = dnsQueryType }

        fun dnsResponseCode(dnsResponseCode: Long) = dnsResponseCode(JsonField.of(dnsResponseCode))

        /**
         * Sets [Builder.dnsResponseCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dnsResponseCode] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dnsResponseCode(dnsResponseCode: JsonField<Long>) = apply {
            this.dnsResponseCode = dnsResponseCode
        }

        fun endedAt(endedAt: OffsetDateTime) = endedAt(JsonField.of(endedAt))

        /**
         * Sets [Builder.endedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun endedAt(endedAt: JsonField<OffsetDateTime>) = apply { this.endedAt = endedAt }

        fun eventId(eventId: String) = eventId(JsonField.of(eventId))

        /**
         * Sets [Builder.eventId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eventId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun eventId(eventId: JsonField<String>) = apply { this.eventId = eventId }

        fun failureReason(failureReason: String) = failureReason(JsonField.of(failureReason))

        /**
         * Sets [Builder.failureReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.failureReason] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun failureReason(failureReason: JsonField<String>) = apply {
            this.failureReason = failureReason
        }

        fun guestReported(guestReported: Boolean) = guestReported(JsonField.of(guestReported))

        /**
         * Sets [Builder.guestReported] to an arbitrary JSON value.
         *
         * You should usually call [Builder.guestReported] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun guestReported(guestReported: JsonField<Boolean>) = apply {
            this.guestReported = guestReported
        }

        fun httpStatus(httpStatus: Long) = httpStatus(JsonField.of(httpStatus))

        /**
         * Sets [Builder.httpStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.httpStatus] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun httpStatus(httpStatus: JsonField<Long>) = apply { this.httpStatus = httpStatus }

        fun method(method: String) = method(JsonField.of(method))

        /**
         * Sets [Builder.method] to an arbitrary JSON value.
         *
         * You should usually call [Builder.method] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun method(method: JsonField<String>) = apply { this.method = method }

        fun observedAt(observedAt: OffsetDateTime) = observedAt(JsonField.of(observedAt))

        /**
         * Sets [Builder.observedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.observedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun observedAt(observedAt: JsonField<OffsetDateTime>) = apply {
            this.observedAt = observedAt
        }

        fun outcome(outcome: String) = outcome(JsonField.of(outcome))

        /**
         * Sets [Builder.outcome] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outcome] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun outcome(outcome: JsonField<String>) = apply { this.outcome = outcome }

        fun parentActivityId(parentActivityId: String) =
            parentActivityId(JsonField.of(parentActivityId))

        /**
         * Sets [Builder.parentActivityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.parentActivityId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun parentActivityId(parentActivityId: JsonField<String>) = apply {
            this.parentActivityId = parentActivityId
        }

        fun policyVerdict(policyVerdict: String) = policyVerdict(JsonField.of(policyVerdict))

        /**
         * Sets [Builder.policyVerdict] to an arbitrary JSON value.
         *
         * You should usually call [Builder.policyVerdict] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun policyVerdict(policyVerdict: JsonField<String>) = apply {
            this.policyVerdict = policyVerdict
        }

        fun producerId(producerId: String) = producerId(JsonField.of(producerId))

        /**
         * Sets [Builder.producerId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.producerId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun producerId(producerId: JsonField<String>) = apply { this.producerId = producerId }

        fun producerSequence(producerSequence: Long) =
            producerSequence(JsonField.of(producerSequence))

        /**
         * Sets [Builder.producerSequence] to an arbitrary JSON value.
         *
         * You should usually call [Builder.producerSequence] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun producerSequence(producerSequence: JsonField<Long>) = apply {
            this.producerSequence = producerSequence
        }

        fun protocol(protocol: String) = protocol(JsonField.of(protocol))

        /**
         * Sets [Builder.protocol] to an arbitrary JSON value.
         *
         * You should usually call [Builder.protocol] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun protocol(protocol: JsonField<String>) = apply { this.protocol = protocol }

        fun responseOrigin(responseOrigin: String) = responseOrigin(JsonField.of(responseOrigin))

        /**
         * Sets [Builder.responseOrigin] to an arbitrary JSON value.
         *
         * You should usually call [Builder.responseOrigin] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun responseOrigin(responseOrigin: JsonField<String>) = apply {
            this.responseOrigin = responseOrigin
        }

        fun servicePort(servicePort: Long) = servicePort(JsonField.of(servicePort))

        /**
         * Sets [Builder.servicePort] to an arbitrary JSON value.
         *
         * You should usually call [Builder.servicePort] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun servicePort(servicePort: JsonField<Long>) = apply { this.servicePort = servicePort }

        fun source(source: String) = source(JsonField.of(source))

        /**
         * Sets [Builder.source] to an arbitrary JSON value.
         *
         * You should usually call [Builder.source] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun source(source: JsonField<String>) = apply { this.source = source }

        fun sources(sources: List<String>) = sources(JsonField.of(sources))

        /**
         * Sets [Builder.sources] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sources] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sources(sources: JsonField<List<String>>) = apply {
            this.sources = sources.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [sources].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSource(source: String) = apply {
            sources =
                (sources ?: JsonField.of(mutableListOf())).also {
                    checkKnown("sources", it).add(source)
                }
        }

        fun startedAt(startedAt: OffsetDateTime) = startedAt(JsonField.of(startedAt))

        /**
         * Sets [Builder.startedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startedAt(startedAt: JsonField<OffsetDateTime>) = apply { this.startedAt = startedAt }

        fun visibility(visibility: String) = visibility(JsonField.of(visibility))

        /**
         * Sets [Builder.visibility] to an arbitrary JSON value.
         *
         * You should usually call [Builder.visibility] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun visibility(visibility: JsonField<String>) = apply { this.visibility = visibility }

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
         * Returns an immutable instance of [NetworkActivity].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): NetworkActivity =
            NetworkActivity(
                activityId,
                activityVersion,
                aggregationCount,
                aggregationUnit,
                authVerdict,
                byteScope,
                bytesReceived,
                bytesSent,
                (decisions ?: JsonMissing.of()).map { it.toImmutable() },
                destinationHost,
                destinationIp,
                destinationPort,
                direction,
                dnsQueryType,
                dnsResponseCode,
                endedAt,
                eventId,
                failureReason,
                guestReported,
                httpStatus,
                method,
                observedAt,
                outcome,
                parentActivityId,
                policyVerdict,
                producerId,
                producerSequence,
                protocol,
                responseOrigin,
                servicePort,
                source,
                (sources ?: JsonMissing.of()).map { it.toImmutable() },
                startedAt,
                visibility,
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
    fun validate(): NetworkActivity = apply {
        if (validated) {
            return@apply
        }

        activityId()
        activityVersion()
        aggregationCount()
        aggregationUnit()
        authVerdict()
        byteScope()
        bytesReceived()
        bytesSent()
        decisions().ifPresent { it.forEach { it.validate() } }
        destinationHost()
        destinationIp()
        destinationPort()
        direction()
        dnsQueryType()
        dnsResponseCode()
        endedAt()
        eventId()
        failureReason()
        guestReported()
        httpStatus()
        method()
        observedAt()
        outcome()
        parentActivityId()
        policyVerdict()
        producerId()
        producerSequence()
        protocol()
        responseOrigin()
        servicePort()
        source()
        sources()
        startedAt()
        visibility()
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
        (if (activityId.asKnown().isPresent) 1 else 0) +
            (if (activityVersion.asKnown().isPresent) 1 else 0) +
            (if (aggregationCount.asKnown().isPresent) 1 else 0) +
            (if (aggregationUnit.asKnown().isPresent) 1 else 0) +
            (if (authVerdict.asKnown().isPresent) 1 else 0) +
            (if (byteScope.asKnown().isPresent) 1 else 0) +
            (if (bytesReceived.asKnown().isPresent) 1 else 0) +
            (if (bytesSent.asKnown().isPresent) 1 else 0) +
            (decisions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (destinationHost.asKnown().isPresent) 1 else 0) +
            (if (destinationIp.asKnown().isPresent) 1 else 0) +
            (if (destinationPort.asKnown().isPresent) 1 else 0) +
            (if (direction.asKnown().isPresent) 1 else 0) +
            (if (dnsQueryType.asKnown().isPresent) 1 else 0) +
            (if (dnsResponseCode.asKnown().isPresent) 1 else 0) +
            (if (endedAt.asKnown().isPresent) 1 else 0) +
            (if (eventId.asKnown().isPresent) 1 else 0) +
            (if (failureReason.asKnown().isPresent) 1 else 0) +
            (if (guestReported.asKnown().isPresent) 1 else 0) +
            (if (httpStatus.asKnown().isPresent) 1 else 0) +
            (if (method.asKnown().isPresent) 1 else 0) +
            (if (observedAt.asKnown().isPresent) 1 else 0) +
            (if (outcome.asKnown().isPresent) 1 else 0) +
            (if (parentActivityId.asKnown().isPresent) 1 else 0) +
            (if (policyVerdict.asKnown().isPresent) 1 else 0) +
            (if (producerId.asKnown().isPresent) 1 else 0) +
            (if (producerSequence.asKnown().isPresent) 1 else 0) +
            (if (protocol.asKnown().isPresent) 1 else 0) +
            (if (responseOrigin.asKnown().isPresent) 1 else 0) +
            (if (servicePort.asKnown().isPresent) 1 else 0) +
            (if (source.asKnown().isPresent) 1 else 0) +
            (sources.asKnown().getOrNull()?.size ?: 0) +
            (if (startedAt.asKnown().isPresent) 1 else 0) +
            (if (visibility.asKnown().isPresent) 1 else 0)

    class Decision
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val layer: JsonField<String>,
        private val reason: JsonField<String>,
        private val revision: JsonField<String>,
        private val verdict: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("layer") @ExcludeMissing layer: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
            @JsonProperty("revision")
            @ExcludeMissing
            revision: JsonField<String> = JsonMissing.of(),
            @JsonProperty("verdict") @ExcludeMissing verdict: JsonField<String> = JsonMissing.of(),
        ) : this(layer, reason, revision, verdict, mutableMapOf())

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun layer(): Optional<String> = layer.getOptional("layer")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun reason(): Optional<String> = reason.getOptional("reason")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun revision(): Optional<String> = revision.getOptional("revision")

        /**
         * @throws LangChainInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun verdict(): Optional<String> = verdict.getOptional("verdict")

        /**
         * Returns the raw JSON value of [layer].
         *
         * Unlike [layer], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("layer") @ExcludeMissing fun _layer(): JsonField<String> = layer

        /**
         * Returns the raw JSON value of [reason].
         *
         * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

        /**
         * Returns the raw JSON value of [revision].
         *
         * Unlike [revision], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("revision") @ExcludeMissing fun _revision(): JsonField<String> = revision

        /**
         * Returns the raw JSON value of [verdict].
         *
         * Unlike [verdict], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("verdict") @ExcludeMissing fun _verdict(): JsonField<String> = verdict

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

            /** Returns a mutable builder for constructing an instance of [Decision]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Decision]. */
        class Builder internal constructor() {

            private var layer: JsonField<String> = JsonMissing.of()
            private var reason: JsonField<String> = JsonMissing.of()
            private var revision: JsonField<String> = JsonMissing.of()
            private var verdict: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(decision: Decision) = apply {
                layer = decision.layer
                reason = decision.reason
                revision = decision.revision
                verdict = decision.verdict
                additionalProperties = decision.additionalProperties.toMutableMap()
            }

            fun layer(layer: String) = layer(JsonField.of(layer))

            /**
             * Sets [Builder.layer] to an arbitrary JSON value.
             *
             * You should usually call [Builder.layer] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun layer(layer: JsonField<String>) = apply { this.layer = layer }

            fun reason(reason: String) = reason(JsonField.of(reason))

            /**
             * Sets [Builder.reason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reason] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reason(reason: JsonField<String>) = apply { this.reason = reason }

            fun revision(revision: String) = revision(JsonField.of(revision))

            /**
             * Sets [Builder.revision] to an arbitrary JSON value.
             *
             * You should usually call [Builder.revision] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun revision(revision: JsonField<String>) = apply { this.revision = revision }

            fun verdict(verdict: String) = verdict(JsonField.of(verdict))

            /**
             * Sets [Builder.verdict] to an arbitrary JSON value.
             *
             * You should usually call [Builder.verdict] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun verdict(verdict: JsonField<String>) = apply { this.verdict = verdict }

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
             * Returns an immutable instance of [Decision].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Decision =
                Decision(layer, reason, revision, verdict, additionalProperties.toMutableMap())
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
        fun validate(): Decision = apply {
            if (validated) {
                return@apply
            }

            layer()
            reason()
            revision()
            verdict()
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
            (if (layer.asKnown().isPresent) 1 else 0) +
                (if (reason.asKnown().isPresent) 1 else 0) +
                (if (revision.asKnown().isPresent) 1 else 0) +
                (if (verdict.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Decision &&
                layer == other.layer &&
                reason == other.reason &&
                revision == other.revision &&
                verdict == other.verdict &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(layer, reason, revision, verdict, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Decision{layer=$layer, reason=$reason, revision=$revision, verdict=$verdict, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NetworkActivity &&
            activityId == other.activityId &&
            activityVersion == other.activityVersion &&
            aggregationCount == other.aggregationCount &&
            aggregationUnit == other.aggregationUnit &&
            authVerdict == other.authVerdict &&
            byteScope == other.byteScope &&
            bytesReceived == other.bytesReceived &&
            bytesSent == other.bytesSent &&
            decisions == other.decisions &&
            destinationHost == other.destinationHost &&
            destinationIp == other.destinationIp &&
            destinationPort == other.destinationPort &&
            direction == other.direction &&
            dnsQueryType == other.dnsQueryType &&
            dnsResponseCode == other.dnsResponseCode &&
            endedAt == other.endedAt &&
            eventId == other.eventId &&
            failureReason == other.failureReason &&
            guestReported == other.guestReported &&
            httpStatus == other.httpStatus &&
            method == other.method &&
            observedAt == other.observedAt &&
            outcome == other.outcome &&
            parentActivityId == other.parentActivityId &&
            policyVerdict == other.policyVerdict &&
            producerId == other.producerId &&
            producerSequence == other.producerSequence &&
            protocol == other.protocol &&
            responseOrigin == other.responseOrigin &&
            servicePort == other.servicePort &&
            source == other.source &&
            sources == other.sources &&
            startedAt == other.startedAt &&
            visibility == other.visibility &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            activityId,
            activityVersion,
            aggregationCount,
            aggregationUnit,
            authVerdict,
            byteScope,
            bytesReceived,
            bytesSent,
            decisions,
            destinationHost,
            destinationIp,
            destinationPort,
            direction,
            dnsQueryType,
            dnsResponseCode,
            endedAt,
            eventId,
            failureReason,
            guestReported,
            httpStatus,
            method,
            observedAt,
            outcome,
            parentActivityId,
            policyVerdict,
            producerId,
            producerSequence,
            protocol,
            responseOrigin,
            servicePort,
            source,
            sources,
            startedAt,
            visibility,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "NetworkActivity{activityId=$activityId, activityVersion=$activityVersion, aggregationCount=$aggregationCount, aggregationUnit=$aggregationUnit, authVerdict=$authVerdict, byteScope=$byteScope, bytesReceived=$bytesReceived, bytesSent=$bytesSent, decisions=$decisions, destinationHost=$destinationHost, destinationIp=$destinationIp, destinationPort=$destinationPort, direction=$direction, dnsQueryType=$dnsQueryType, dnsResponseCode=$dnsResponseCode, endedAt=$endedAt, eventId=$eventId, failureReason=$failureReason, guestReported=$guestReported, httpStatus=$httpStatus, method=$method, observedAt=$observedAt, outcome=$outcome, parentActivityId=$parentActivityId, policyVerdict=$policyVerdict, producerId=$producerId, producerSequence=$producerSequence, protocol=$protocol, responseOrigin=$responseOrigin, servicePort=$servicePort, source=$source, sources=$sources, startedAt=$startedAt, visibility=$visibility, additionalProperties=$additionalProperties}"
}
