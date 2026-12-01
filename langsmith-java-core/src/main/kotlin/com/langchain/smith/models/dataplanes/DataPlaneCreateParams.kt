// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.dataplanes

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.langchain.smith.core.BaseDeserializer
import com.langchain.smith.core.BaseSerializer
import com.langchain.smith.core.JsonValue
import com.langchain.smith.core.Params
import com.langchain.smith.core.allMaxBy
import com.langchain.smith.core.checkRequired
import com.langchain.smith.core.getOrThrow
import com.langchain.smith.core.http.Headers
import com.langchain.smith.core.http.QueryParams
import com.langchain.smith.errors.LangChainInvalidDataException
import java.util.Objects
import java.util.Optional

/**
 * Creates a new data plane object. Persists the rendered data plane spec, and returns 202 with the
 * data plane in status=requested. Requires BYOC enabled org and org admin. The cloud of the control
 * plane selects the AWS, the Azure, or the GCP request. For AWS, the control plane uses the
 * organization's assigned external ID to assume the AWS role. Configure that ID in the role's trust
 * policy before creating a data plane. For Azure, the control plane uses the Entra tenant and the
 * resource group in the request. For GCP, the control plane impersonates the provisioner service
 * account in the request. That service account must be in the request's project, and its
 * description must be the organization's assigned external ID.
 */
class DataPlaneCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun body(): Body = body

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [DataPlaneCreateParams].
         *
         * The following fields are required:
         * ```java
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DataPlaneCreateParams]. */
    class Builder internal constructor() {

        private var body: Body? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(dataPlaneCreateParams: DataPlaneCreateParams) = apply {
            body = dataPlaneCreateParams.body
            additionalHeaders = dataPlaneCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = dataPlaneCreateParams.additionalQueryParams.toBuilder()
        }

        fun body(body: Body) = apply { this.body = body }

        /**
         * Alias for calling [body] with
         * `Body.ofAwsDataPlaneCreateRequest(awsDataPlaneCreateRequest)`.
         */
        fun body(awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest) =
            body(Body.ofAwsDataPlaneCreateRequest(awsDataPlaneCreateRequest))

        /**
         * Alias for calling [body] with
         * `Body.ofAzureDataPlaneCreateRequest(azureDataPlaneCreateRequest)`.
         */
        fun body(azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest) =
            body(Body.ofAzureDataPlaneCreateRequest(azureDataPlaneCreateRequest))

        /**
         * Alias for calling [body] with
         * `Body.ofGcpDataPlaneCreateRequest(gcpDataPlaneCreateRequest)`.
         */
        fun body(gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest) =
            body(Body.ofGcpDataPlaneCreateRequest(gcpDataPlaneCreateRequest))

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
         * Returns an immutable instance of [DataPlaneCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .body()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DataPlaneCreateParams =
            DataPlaneCreateParams(
                checkRequired("body", body),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    @JsonDeserialize(using = Body.Deserializer::class)
    @JsonSerialize(using = Body.Serializer::class)
    class Body
    private constructor(
        private val awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest? = null,
        private val azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest? = null,
        private val gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest? = null,
        private val _json: JsonValue? = null,
    ) {

        fun awsDataPlaneCreateRequest(): Optional<AwsDataPlaneCreateRequest> =
            Optional.ofNullable(awsDataPlaneCreateRequest)

        fun azureDataPlaneCreateRequest(): Optional<AzureDataPlaneCreateRequest> =
            Optional.ofNullable(azureDataPlaneCreateRequest)

        fun gcpDataPlaneCreateRequest(): Optional<GcpDataPlaneCreateRequest> =
            Optional.ofNullable(gcpDataPlaneCreateRequest)

        fun isAwsDataPlaneCreateRequest(): Boolean = awsDataPlaneCreateRequest != null

        fun isAzureDataPlaneCreateRequest(): Boolean = azureDataPlaneCreateRequest != null

        fun isGcpDataPlaneCreateRequest(): Boolean = gcpDataPlaneCreateRequest != null

        fun asAwsDataPlaneCreateRequest(): AwsDataPlaneCreateRequest =
            awsDataPlaneCreateRequest.getOrThrow("awsDataPlaneCreateRequest")

        fun asAzureDataPlaneCreateRequest(): AzureDataPlaneCreateRequest =
            azureDataPlaneCreateRequest.getOrThrow("azureDataPlaneCreateRequest")

        fun asGcpDataPlaneCreateRequest(): GcpDataPlaneCreateRequest =
            gcpDataPlaneCreateRequest.getOrThrow("gcpDataPlaneCreateRequest")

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
         * Optional<String> result = body.accept(new Body.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitAwsDataPlaneCreateRequest(AwsDataPlaneCreateRequest awsDataPlaneCreateRequest) {
         *         return Optional.of(awsDataPlaneCreateRequest.toString());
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
                awsDataPlaneCreateRequest != null ->
                    visitor.visitAwsDataPlaneCreateRequest(awsDataPlaneCreateRequest)
                azureDataPlaneCreateRequest != null ->
                    visitor.visitAzureDataPlaneCreateRequest(azureDataPlaneCreateRequest)
                gcpDataPlaneCreateRequest != null ->
                    visitor.visitGcpDataPlaneCreateRequest(gcpDataPlaneCreateRequest)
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitAwsDataPlaneCreateRequest(
                        awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest
                    ) {
                        awsDataPlaneCreateRequest.validate()
                    }

                    override fun visitAzureDataPlaneCreateRequest(
                        azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest
                    ) {
                        azureDataPlaneCreateRequest.validate()
                    }

                    override fun visitGcpDataPlaneCreateRequest(
                        gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest
                    ) {
                        gcpDataPlaneCreateRequest.validate()
                    }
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
                    override fun visitAwsDataPlaneCreateRequest(
                        awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest
                    ) = awsDataPlaneCreateRequest.validity()

                    override fun visitAzureDataPlaneCreateRequest(
                        azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest
                    ) = azureDataPlaneCreateRequest.validity()

                    override fun visitGcpDataPlaneCreateRequest(
                        gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest
                    ) = gcpDataPlaneCreateRequest.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                awsDataPlaneCreateRequest == other.awsDataPlaneCreateRequest &&
                azureDataPlaneCreateRequest == other.azureDataPlaneCreateRequest &&
                gcpDataPlaneCreateRequest == other.gcpDataPlaneCreateRequest
        }

        override fun hashCode(): Int =
            Objects.hash(
                awsDataPlaneCreateRequest,
                azureDataPlaneCreateRequest,
                gcpDataPlaneCreateRequest,
            )

        override fun toString(): String =
            when {
                awsDataPlaneCreateRequest != null ->
                    "Body{awsDataPlaneCreateRequest=$awsDataPlaneCreateRequest}"
                azureDataPlaneCreateRequest != null ->
                    "Body{azureDataPlaneCreateRequest=$azureDataPlaneCreateRequest}"
                gcpDataPlaneCreateRequest != null ->
                    "Body{gcpDataPlaneCreateRequest=$gcpDataPlaneCreateRequest}"
                _json != null -> "Body{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Body")
            }

        companion object {

            @JvmStatic
            fun ofAwsDataPlaneCreateRequest(awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest) =
                Body(awsDataPlaneCreateRequest = awsDataPlaneCreateRequest)

            @JvmStatic
            fun ofAzureDataPlaneCreateRequest(
                azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest
            ) = Body(azureDataPlaneCreateRequest = azureDataPlaneCreateRequest)

            @JvmStatic
            fun ofGcpDataPlaneCreateRequest(gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest) =
                Body(gcpDataPlaneCreateRequest = gcpDataPlaneCreateRequest)
        }

        /** An interface that defines how to map each variant of [Body] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitAwsDataPlaneCreateRequest(
                awsDataPlaneCreateRequest: AwsDataPlaneCreateRequest
            ): T

            fun visitAzureDataPlaneCreateRequest(
                azureDataPlaneCreateRequest: AzureDataPlaneCreateRequest
            ): T

            fun visitGcpDataPlaneCreateRequest(
                gcpDataPlaneCreateRequest: GcpDataPlaneCreateRequest
            ): T

            /**
             * Maps an unknown variant of [Body] to a value of type [T].
             *
             * An instance of [Body] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version
             * than the API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws LangChainInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw LangChainInvalidDataException("Unknown Body: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Body>(Body::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Body {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<AwsDataPlaneCreateRequest>())?.let {
                                Body(awsDataPlaneCreateRequest = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<AzureDataPlaneCreateRequest>())
                                ?.let { Body(azureDataPlaneCreateRequest = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<GcpDataPlaneCreateRequest>())?.let {
                                Body(gcpDataPlaneCreateRequest = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Body(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Body>(Body::class) {

            override fun serialize(
                value: Body,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.awsDataPlaneCreateRequest != null ->
                        generator.writeObject(value.awsDataPlaneCreateRequest)
                    value.azureDataPlaneCreateRequest != null ->
                        generator.writeObject(value.azureDataPlaneCreateRequest)
                    value.gcpDataPlaneCreateRequest != null ->
                        generator.writeObject(value.gcpDataPlaneCreateRequest)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Body")
                }
            }
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DataPlaneCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "DataPlaneCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
