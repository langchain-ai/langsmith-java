// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.datasets.versions

import com.langchain.smith.core.AutoPager
import com.langchain.smith.core.Page
import com.langchain.smith.core.checkRequired
import com.langchain.smith.models.datasets.DatasetVersion
import com.langchain.smith.services.blocking.datasets.VersionService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see VersionService.listV2 */
class VersionListV2Page
private constructor(
    private val service: VersionService,
    private val params: VersionListV2Params,
    private val response: VersionListV2PageResponse,
) : Page<DatasetVersion> {

    /**
     * Delegates to [VersionListV2PageResponse], but gracefully handles missing data.
     *
     * @see VersionListV2PageResponse.items
     */
    override fun items(): List<DatasetVersion> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [VersionListV2PageResponse], but gracefully handles missing data.
     *
     * @see VersionListV2PageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): VersionListV2Params {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): VersionListV2Page = service.listV2(nextPageParams())

    fun autoPager(): AutoPager<DatasetVersion> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): VersionListV2Params = params

    /** The response that this page was parsed from. */
    fun response(): VersionListV2PageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [VersionListV2Page].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [VersionListV2Page]. */
    class Builder internal constructor() {

        private var service: VersionService? = null
        private var params: VersionListV2Params? = null
        private var response: VersionListV2PageResponse? = null

        @JvmSynthetic
        internal fun from(versionListV2Page: VersionListV2Page) = apply {
            service = versionListV2Page.service
            params = versionListV2Page.params
            response = versionListV2Page.response
        }

        fun service(service: VersionService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: VersionListV2Params) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: VersionListV2PageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [VersionListV2Page].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): VersionListV2Page =
            VersionListV2Page(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is VersionListV2Page &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "VersionListV2Page{service=$service, params=$params, response=$response}"
}
