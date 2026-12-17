// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.sandboxes

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sandboxes.DownloadUrlResponse
import com.langchain.smith.models.sandboxes.SandboxResponse
import com.langchain.smith.models.sandboxes.SandboxStatusResponse
import com.langchain.smith.models.sandboxes.ServiceUrlResponse
import com.langchain.smith.models.sandboxes.SnapshotResponse
import com.langchain.smith.models.sandboxes.boxes.BoxBatchDeleteParams
import com.langchain.smith.models.sandboxes.boxes.BoxBatchDeleteResponse
import com.langchain.smith.models.sandboxes.boxes.BoxCreateParams
import com.langchain.smith.models.sandboxes.boxes.BoxCreateSnapshotParams
import com.langchain.smith.models.sandboxes.boxes.BoxDeleteParams
import com.langchain.smith.models.sandboxes.boxes.BoxDeleteServiceUrlParams
import com.langchain.smith.models.sandboxes.boxes.BoxGenerateDownloadUrlParams
import com.langchain.smith.models.sandboxes.boxes.BoxGenerateServiceUrlParams
import com.langchain.smith.models.sandboxes.boxes.BoxGetStatusParams
import com.langchain.smith.models.sandboxes.boxes.BoxListPage
import com.langchain.smith.models.sandboxes.boxes.BoxListParams
import com.langchain.smith.models.sandboxes.boxes.BoxListServiceUrlsPage
import com.langchain.smith.models.sandboxes.boxes.BoxListServiceUrlsParams
import com.langchain.smith.models.sandboxes.boxes.BoxRetrieveParams
import com.langchain.smith.models.sandboxes.boxes.BoxStartParams
import com.langchain.smith.models.sandboxes.boxes.BoxStopParams
import com.langchain.smith.models.sandboxes.boxes.BoxUpdateParams
import java.util.function.Consumer

interface BoxService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BoxService

    /**
     * Create a new sandbox from a snapshot. Provide at most one of `snapshot_id` or
     * `snapshot_name`; if neither is provided, the server uses the default snapshot.
     * `snapshot_name` accepts a Docker-style `name` or `name:tag` reference (a bare name resolves
     * to `name:latest`).
     */
    fun create(): SandboxResponse = create(BoxCreateParams.none())

    /** @see create */
    fun create(
        params: BoxCreateParams = BoxCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxResponse

    /** @see create */
    fun create(params: BoxCreateParams = BoxCreateParams.none()): SandboxResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): SandboxResponse =
        create(BoxCreateParams.none(), requestOptions)

    /** Retrieve a sandbox by name. Stale provisioning sandboxes are auto-failed. */
    fun retrieve(name: String): SandboxResponse = retrieve(name, BoxRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        name: String,
        params: BoxRetrieveParams = BoxRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxResponse = retrieve(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        name: String,
        params: BoxRetrieveParams = BoxRetrieveParams.none(),
    ): SandboxResponse = retrieve(name, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BoxRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxResponse

    /** @see retrieve */
    fun retrieve(params: BoxRetrieveParams): SandboxResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(name: String, requestOptions: RequestOptions): SandboxResponse =
        retrieve(name, BoxRetrieveParams.none(), requestOptions)

    /**
     * Update a sandbox's display name, retention, resources, tags, or proxy configuration. The name
     * must be unique within the tenant. Proxy configuration sent to a sandbox that is not running
     * is stored and applied when it next starts.
     */
    fun update(pathName: String): SandboxResponse = update(pathName, BoxUpdateParams.none())

    /** @see update */
    fun update(
        pathName: String,
        params: BoxUpdateParams = BoxUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxResponse = update(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see update */
    fun update(
        pathName: String,
        params: BoxUpdateParams = BoxUpdateParams.none(),
    ): SandboxResponse = update(pathName, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BoxUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxResponse

    /** @see update */
    fun update(params: BoxUpdateParams): SandboxResponse = update(params, RequestOptions.none())

    /** @see update */
    fun update(pathName: String, requestOptions: RequestOptions): SandboxResponse =
        update(pathName, BoxUpdateParams.none(), requestOptions)

    /**
     * List sandboxes for the authenticated tenant, with optional filtering, sorting, and
     * pagination. Page with page_size and cursor: replay the response's next_cursor until it comes
     * back null, which is the only signal that no pages remain. Cursors are opaque and only valid
     * on this endpoint; do not parse or construct one.
     */
    fun list(): BoxListPage = list(BoxListParams.none())

    /** @see list */
    fun list(
        params: BoxListParams = BoxListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BoxListPage

    /** @see list */
    fun list(params: BoxListParams = BoxListParams.none()): BoxListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): BoxListPage =
        list(BoxListParams.none(), requestOptions)

    /**
     * Delete a sandbox by name or UUID. Tears down the sandbox runtime and removes the DB record.
     */
    fun delete(name: String) = delete(name, BoxDeleteParams.none())

    /** @see delete */
    fun delete(
        name: String,
        params: BoxDeleteParams = BoxDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().name(name).build(), requestOptions)

    /** @see delete */
    fun delete(name: String, params: BoxDeleteParams = BoxDeleteParams.none()) =
        delete(name, params, RequestOptions.none())

    /** @see delete */
    fun delete(params: BoxDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see delete */
    fun delete(params: BoxDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(name: String, requestOptions: RequestOptions) =
        delete(name, BoxDeleteParams.none(), requestOptions)

    /** Delete multiple sandboxes by name or UUID in a single request. */
    fun batchDelete(): BoxBatchDeleteResponse = batchDelete(BoxBatchDeleteParams.none())

    /** @see batchDelete */
    fun batchDelete(
        params: BoxBatchDeleteParams = BoxBatchDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BoxBatchDeleteResponse

    /** @see batchDelete */
    fun batchDelete(
        params: BoxBatchDeleteParams = BoxBatchDeleteParams.none()
    ): BoxBatchDeleteResponse = batchDelete(params, RequestOptions.none())

    /** @see batchDelete */
    fun batchDelete(requestOptions: RequestOptions): BoxBatchDeleteResponse =
        batchDelete(BoxBatchDeleteParams.none(), requestOptions)

    /**
     * Create a snapshot by capturing the current state of a sandbox or promoting an existing
     * checkpoint.
     */
    fun createSnapshot(pathName: String, params: BoxCreateSnapshotParams): SnapshotResponse =
        createSnapshot(pathName, params, RequestOptions.none())

    /** @see createSnapshot */
    fun createSnapshot(
        pathName: String,
        params: BoxCreateSnapshotParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SnapshotResponse =
        createSnapshot(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see createSnapshot */
    fun createSnapshot(params: BoxCreateSnapshotParams): SnapshotResponse =
        createSnapshot(params, RequestOptions.none())

    /** @see createSnapshot */
    fun createSnapshot(
        params: BoxCreateSnapshotParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SnapshotResponse

    /**
     * Removes the sharing grant for one port, or for every port when port is omitted. A LangSmith
     * login URL stops working immediately. A previously minted service token is not revoked and
     * stays valid until it expires, but no new one can be issued from the removed grant.
     */
    fun deleteServiceUrl(name: String) = deleteServiceUrl(name, BoxDeleteServiceUrlParams.none())

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(
        name: String,
        params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = deleteServiceUrl(params.toBuilder().name(name).build(), requestOptions)

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(
        name: String,
        params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
    ) = deleteServiceUrl(name, params, RequestOptions.none())

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(
        params: BoxDeleteServiceUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(params: BoxDeleteServiceUrlParams) =
        deleteServiceUrl(params, RequestOptions.none())

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(name: String, requestOptions: RequestOptions) =
        deleteServiceUrl(name, BoxDeleteServiceUrlParams.none(), requestOptions)

    /**
     * Copy a file out of a sandbox and generate a tokenized link that downloads that copy with no
     * further authentication. The file is copied into LangSmith's blob storage when the link is
     * generated, so the link always serves the file as it was then, keeps working while the sandbox
     * is stopped, and never starts the sandbox; changing or deleting the file in the sandbox
     * afterwards does not change the link. Files up to 512 MiB can be copied; a path that does not
     * exist or names a directory answers 400. By default a link never expires: it and its copy last
     * as long as the sandbox and are deleted with it. expires_in_seconds makes the link stop
     * working sooner. This mints a token rather than creating an addressable resource, so it
     * returns 200 with no Location header. The copy keeps the response content type and disposition
     * and the sandbox flags, so a link cannot be repointed at another file or served under a weaker
     * policy. The file is always served with a Content-Security-Policy: a sandbox directive, plus a
     * default-src holding every fetch to the file's own download host and a set of pre-approved
     * third-party origins. csp_sandbox_flags may loosen the sandbox with allow-downloads,
     * allow-forms, allow-modals, allow-orientation-lock, allow-pointer-lock, allow-popups,
     * allow-presentation, allow-same-origin, allow-scripts, or
     * allow-top-navigation-by-user-activation. Every link to a sandbox's files is served from that
     * sandbox's own host, so a page can load the sandbox's other linked files (a stylesheet, a
     * script, an image) by their link paths (/<token>), and allow-same-origin gives the sandbox's
     * pages localStorage and IndexedDB that no other sandbox's files can read. csp_sandbox set to
     * false drops the sandbox directive altogether, and csp_sandbox_flags must then be omitted.
     * csp_source_bundles selects the third-party origins: cdnjs, google-fonts, jsdelivr, and unpkg
     * are all allowed when the field is omitted, 'none' holds the file to its own host, and 'any'
     * sends no default-src at all. The link is served from the sandbox service domain, not the API
     * host.
     */
    fun generateDownloadUrl(
        name: String,
        params: BoxGenerateDownloadUrlParams,
    ): DownloadUrlResponse = generateDownloadUrl(name, params, RequestOptions.none())

    /** @see generateDownloadUrl */
    fun generateDownloadUrl(
        name: String,
        params: BoxGenerateDownloadUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DownloadUrlResponse =
        generateDownloadUrl(params.toBuilder().name(name).build(), requestOptions)

    /** @see generateDownloadUrl */
    fun generateDownloadUrl(params: BoxGenerateDownloadUrlParams): DownloadUrlResponse =
        generateDownloadUrl(params, RequestOptions.none())

    /** @see generateDownloadUrl */
    fun generateDownloadUrl(
        params: BoxGenerateDownloadUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DownloadUrlResponse

    /**
     * Create a short-lived JWT for accessing an HTTP service running on a specific port inside a
     * sandbox. Returns a browser_url (sets auth cookie via redirect), an embed_url (for an iframe;
     * carries the token in the URL fragment, so no server or Referer sees it), a service_url (for
     * use with the X-Langsmith-Sandbox-Service-Token header), the raw token, and its expiry. Set
     * access=restricted|workspace to instead enable durable LangSmith login (no token; users
     * authenticate with their normal LangSmith session), or access=off to disable it. embed_origins
     * names the pages that may show the URL in an iframe. In token mode they are bound into the
     * minted token; with LangSmith login they are stored on the grant and a viewer signs in from
     * inside the frame through a LangSmith popup. LangSmith login and token access are mutually
     * exclusive per service URL.
     */
    fun generateServiceUrl(name: String): ServiceUrlResponse =
        generateServiceUrl(name, BoxGenerateServiceUrlParams.none())

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        name: String,
        params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ServiceUrlResponse =
        generateServiceUrl(params.toBuilder().name(name).build(), requestOptions)

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        name: String,
        params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
    ): ServiceUrlResponse = generateServiceUrl(name, params, RequestOptions.none())

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        params: BoxGenerateServiceUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ServiceUrlResponse

    /** @see generateServiceUrl */
    fun generateServiceUrl(params: BoxGenerateServiceUrlParams): ServiceUrlResponse =
        generateServiceUrl(params, RequestOptions.none())

    /** @see generateServiceUrl */
    fun generateServiceUrl(name: String, requestOptions: RequestOptions): ServiceUrlResponse =
        generateServiceUrl(name, BoxGenerateServiceUrlParams.none(), requestOptions)

    /** Retrieve the lightweight status of a sandbox for polling. */
    fun getStatus(name: String): SandboxStatusResponse = getStatus(name, BoxGetStatusParams.none())

    /** @see getStatus */
    fun getStatus(
        name: String,
        params: BoxGetStatusParams = BoxGetStatusParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxStatusResponse = getStatus(params.toBuilder().name(name).build(), requestOptions)

    /** @see getStatus */
    fun getStatus(
        name: String,
        params: BoxGetStatusParams = BoxGetStatusParams.none(),
    ): SandboxStatusResponse = getStatus(name, params, RequestOptions.none())

    /** @see getStatus */
    fun getStatus(
        params: BoxGetStatusParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxStatusResponse

    /** @see getStatus */
    fun getStatus(params: BoxGetStatusParams): SandboxStatusResponse =
        getStatus(params, RequestOptions.none())

    /** @see getStatus */
    fun getStatus(name: String, requestOptions: RequestOptions): SandboxStatusResponse =
        getStatus(name, BoxGetStatusParams.none(), requestOptions)

    /**
     * Returns one entry per port the sandbox is currently reachable on, so a caller can see what is
     * shared before turning it off. Expired token grants are omitted. Cursors are opaque and only
     * valid on this endpoint; do not parse or construct one.
     */
    fun listServiceUrls(name: String): BoxListServiceUrlsPage =
        listServiceUrls(name, BoxListServiceUrlsParams.none())

    /** @see listServiceUrls */
    fun listServiceUrls(
        name: String,
        params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BoxListServiceUrlsPage =
        listServiceUrls(params.toBuilder().name(name).build(), requestOptions)

    /** @see listServiceUrls */
    fun listServiceUrls(
        name: String,
        params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
    ): BoxListServiceUrlsPage = listServiceUrls(name, params, RequestOptions.none())

    /** @see listServiceUrls */
    fun listServiceUrls(
        params: BoxListServiceUrlsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BoxListServiceUrlsPage

    /** @see listServiceUrls */
    fun listServiceUrls(params: BoxListServiceUrlsParams): BoxListServiceUrlsPage =
        listServiceUrls(params, RequestOptions.none())

    /** @see listServiceUrls */
    fun listServiceUrls(name: String, requestOptions: RequestOptions): BoxListServiceUrlsPage =
        listServiceUrls(name, BoxListServiceUrlsParams.none(), requestOptions)

    /** Start a stopped or failed sandbox. This endpoint is not idempotent. */
    fun start(name: String): SandboxResponse = start(name, BoxStartParams.none())

    /** @see start */
    fun start(
        name: String,
        params: BoxStartParams = BoxStartParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxResponse = start(params.toBuilder().name(name).build(), requestOptions)

    /** @see start */
    fun start(name: String, params: BoxStartParams = BoxStartParams.none()): SandboxResponse =
        start(name, params, RequestOptions.none())

    /** @see start */
    fun start(
        params: BoxStartParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SandboxResponse

    /** @see start */
    fun start(params: BoxStartParams): SandboxResponse = start(params, RequestOptions.none())

    /** @see start */
    fun start(name: String, requestOptions: RequestOptions): SandboxResponse =
        start(name, BoxStartParams.none(), requestOptions)

    /**
     * Stop a ready sandbox. This endpoint is not idempotent; the filesystem is preserved for later
     * restart.
     */
    fun stop(name: String) = stop(name, BoxStopParams.none())

    /** @see stop */
    fun stop(
        name: String,
        params: BoxStopParams = BoxStopParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = stop(params.toBuilder().name(name).build(), requestOptions)

    /** @see stop */
    fun stop(name: String, params: BoxStopParams = BoxStopParams.none()) =
        stop(name, params, RequestOptions.none())

    /** @see stop */
    fun stop(params: BoxStopParams, requestOptions: RequestOptions = RequestOptions.none())

    /** @see stop */
    fun stop(params: BoxStopParams) = stop(params, RequestOptions.none())

    /** @see stop */
    fun stop(name: String, requestOptions: RequestOptions) =
        stop(name, BoxStopParams.none(), requestOptions)

    /** A view of [BoxService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): BoxService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes`, but is otherwise the same
         * as [BoxService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<SandboxResponse> = create(BoxCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: BoxCreateParams = BoxCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxResponse>

        /** @see create */
        @MustBeClosed
        fun create(
            params: BoxCreateParams = BoxCreateParams.none()
        ): HttpResponseFor<SandboxResponse> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<SandboxResponse> =
            create(BoxCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes/{name}`, but is otherwise
         * the same as [BoxService.retrieve].
         */
        @MustBeClosed
        fun retrieve(name: String): HttpResponseFor<SandboxResponse> =
            retrieve(name, BoxRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            name: String,
            params: BoxRetrieveParams = BoxRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxResponse> =
            retrieve(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            name: String,
            params: BoxRetrieveParams = BoxRetrieveParams.none(),
        ): HttpResponseFor<SandboxResponse> = retrieve(name, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BoxRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: BoxRetrieveParams): HttpResponseFor<SandboxResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            name: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxResponse> =
            retrieve(name, BoxRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/v2/sandboxes/boxes/{name}`, but is otherwise
         * the same as [BoxService.update].
         */
        @MustBeClosed
        fun update(pathName: String): HttpResponseFor<SandboxResponse> =
            update(pathName, BoxUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            pathName: String,
            params: BoxUpdateParams = BoxUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxResponse> =
            update(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            pathName: String,
            params: BoxUpdateParams = BoxUpdateParams.none(),
        ): HttpResponseFor<SandboxResponse> = update(pathName, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: BoxUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxResponse>

        /** @see update */
        @MustBeClosed
        fun update(params: BoxUpdateParams): HttpResponseFor<SandboxResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            pathName: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxResponse> =
            update(pathName, BoxUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes`, but is otherwise the same
         * as [BoxService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<BoxListPage> = list(BoxListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BoxListParams = BoxListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BoxListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: BoxListParams = BoxListParams.none()): HttpResponseFor<BoxListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<BoxListPage> =
            list(BoxListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v2/sandboxes/boxes/{name}`, but is otherwise
         * the same as [BoxService.delete].
         */
        @MustBeClosed fun delete(name: String): HttpResponse = delete(name, BoxDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            name: String,
            params: BoxDeleteParams = BoxDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().name(name).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(name: String, params: BoxDeleteParams = BoxDeleteParams.none()): HttpResponse =
            delete(name, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BoxDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: BoxDeleteParams): HttpResponse = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(name: String, requestOptions: RequestOptions): HttpResponse =
            delete(name, BoxDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/batch-delete`, but is
         * otherwise the same as [BoxService.batchDelete].
         */
        @MustBeClosed
        fun batchDelete(): HttpResponseFor<BoxBatchDeleteResponse> =
            batchDelete(BoxBatchDeleteParams.none())

        /** @see batchDelete */
        @MustBeClosed
        fun batchDelete(
            params: BoxBatchDeleteParams = BoxBatchDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BoxBatchDeleteResponse>

        /** @see batchDelete */
        @MustBeClosed
        fun batchDelete(
            params: BoxBatchDeleteParams = BoxBatchDeleteParams.none()
        ): HttpResponseFor<BoxBatchDeleteResponse> = batchDelete(params, RequestOptions.none())

        /** @see batchDelete */
        @MustBeClosed
        fun batchDelete(requestOptions: RequestOptions): HttpResponseFor<BoxBatchDeleteResponse> =
            batchDelete(BoxBatchDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/snapshot`, but is
         * otherwise the same as [BoxService.createSnapshot].
         */
        @MustBeClosed
        fun createSnapshot(
            pathName: String,
            params: BoxCreateSnapshotParams,
        ): HttpResponseFor<SnapshotResponse> =
            createSnapshot(pathName, params, RequestOptions.none())

        /** @see createSnapshot */
        @MustBeClosed
        fun createSnapshot(
            pathName: String,
            params: BoxCreateSnapshotParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SnapshotResponse> =
            createSnapshot(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see createSnapshot */
        @MustBeClosed
        fun createSnapshot(params: BoxCreateSnapshotParams): HttpResponseFor<SnapshotResponse> =
            createSnapshot(params, RequestOptions.none())

        /** @see createSnapshot */
        @MustBeClosed
        fun createSnapshot(
            params: BoxCreateSnapshotParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SnapshotResponse>

        /**
         * Returns a raw HTTP response for `delete /api/v2/sandboxes/boxes/{name}/service-urls`, but
         * is otherwise the same as [BoxService.deleteServiceUrl].
         */
        @MustBeClosed
        fun deleteServiceUrl(name: String): HttpResponse =
            deleteServiceUrl(name, BoxDeleteServiceUrlParams.none())

        /** @see deleteServiceUrl */
        @MustBeClosed
        fun deleteServiceUrl(
            name: String,
            params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = deleteServiceUrl(params.toBuilder().name(name).build(), requestOptions)

        /** @see deleteServiceUrl */
        @MustBeClosed
        fun deleteServiceUrl(
            name: String,
            params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
        ): HttpResponse = deleteServiceUrl(name, params, RequestOptions.none())

        /** @see deleteServiceUrl */
        @MustBeClosed
        fun deleteServiceUrl(
            params: BoxDeleteServiceUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see deleteServiceUrl */
        @MustBeClosed
        fun deleteServiceUrl(params: BoxDeleteServiceUrlParams): HttpResponse =
            deleteServiceUrl(params, RequestOptions.none())

        /** @see deleteServiceUrl */
        @MustBeClosed
        fun deleteServiceUrl(name: String, requestOptions: RequestOptions): HttpResponse =
            deleteServiceUrl(name, BoxDeleteServiceUrlParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/download-url`, but
         * is otherwise the same as [BoxService.generateDownloadUrl].
         */
        @MustBeClosed
        fun generateDownloadUrl(
            name: String,
            params: BoxGenerateDownloadUrlParams,
        ): HttpResponseFor<DownloadUrlResponse> =
            generateDownloadUrl(name, params, RequestOptions.none())

        /** @see generateDownloadUrl */
        @MustBeClosed
        fun generateDownloadUrl(
            name: String,
            params: BoxGenerateDownloadUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DownloadUrlResponse> =
            generateDownloadUrl(params.toBuilder().name(name).build(), requestOptions)

        /** @see generateDownloadUrl */
        @MustBeClosed
        fun generateDownloadUrl(
            params: BoxGenerateDownloadUrlParams
        ): HttpResponseFor<DownloadUrlResponse> = generateDownloadUrl(params, RequestOptions.none())

        /** @see generateDownloadUrl */
        @MustBeClosed
        fun generateDownloadUrl(
            params: BoxGenerateDownloadUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DownloadUrlResponse>

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/service-url`, but is
         * otherwise the same as [BoxService.generateServiceUrl].
         */
        @MustBeClosed
        fun generateServiceUrl(name: String): HttpResponseFor<ServiceUrlResponse> =
            generateServiceUrl(name, BoxGenerateServiceUrlParams.none())

        /** @see generateServiceUrl */
        @MustBeClosed
        fun generateServiceUrl(
            name: String,
            params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ServiceUrlResponse> =
            generateServiceUrl(params.toBuilder().name(name).build(), requestOptions)

        /** @see generateServiceUrl */
        @MustBeClosed
        fun generateServiceUrl(
            name: String,
            params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
        ): HttpResponseFor<ServiceUrlResponse> =
            generateServiceUrl(name, params, RequestOptions.none())

        /** @see generateServiceUrl */
        @MustBeClosed
        fun generateServiceUrl(
            params: BoxGenerateServiceUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ServiceUrlResponse>

        /** @see generateServiceUrl */
        @MustBeClosed
        fun generateServiceUrl(
            params: BoxGenerateServiceUrlParams
        ): HttpResponseFor<ServiceUrlResponse> = generateServiceUrl(params, RequestOptions.none())

        /** @see generateServiceUrl */
        @MustBeClosed
        fun generateServiceUrl(
            name: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ServiceUrlResponse> =
            generateServiceUrl(name, BoxGenerateServiceUrlParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes/{name}/status`, but is
         * otherwise the same as [BoxService.getStatus].
         */
        @MustBeClosed
        fun getStatus(name: String): HttpResponseFor<SandboxStatusResponse> =
            getStatus(name, BoxGetStatusParams.none())

        /** @see getStatus */
        @MustBeClosed
        fun getStatus(
            name: String,
            params: BoxGetStatusParams = BoxGetStatusParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxStatusResponse> =
            getStatus(params.toBuilder().name(name).build(), requestOptions)

        /** @see getStatus */
        @MustBeClosed
        fun getStatus(
            name: String,
            params: BoxGetStatusParams = BoxGetStatusParams.none(),
        ): HttpResponseFor<SandboxStatusResponse> = getStatus(name, params, RequestOptions.none())

        /** @see getStatus */
        @MustBeClosed
        fun getStatus(
            params: BoxGetStatusParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxStatusResponse>

        /** @see getStatus */
        @MustBeClosed
        fun getStatus(params: BoxGetStatusParams): HttpResponseFor<SandboxStatusResponse> =
            getStatus(params, RequestOptions.none())

        /** @see getStatus */
        @MustBeClosed
        fun getStatus(
            name: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxStatusResponse> =
            getStatus(name, BoxGetStatusParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes/{name}/service-urls`, but is
         * otherwise the same as [BoxService.listServiceUrls].
         */
        @MustBeClosed
        fun listServiceUrls(name: String): HttpResponseFor<BoxListServiceUrlsPage> =
            listServiceUrls(name, BoxListServiceUrlsParams.none())

        /** @see listServiceUrls */
        @MustBeClosed
        fun listServiceUrls(
            name: String,
            params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BoxListServiceUrlsPage> =
            listServiceUrls(params.toBuilder().name(name).build(), requestOptions)

        /** @see listServiceUrls */
        @MustBeClosed
        fun listServiceUrls(
            name: String,
            params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
        ): HttpResponseFor<BoxListServiceUrlsPage> =
            listServiceUrls(name, params, RequestOptions.none())

        /** @see listServiceUrls */
        @MustBeClosed
        fun listServiceUrls(
            params: BoxListServiceUrlsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BoxListServiceUrlsPage>

        /** @see listServiceUrls */
        @MustBeClosed
        fun listServiceUrls(
            params: BoxListServiceUrlsParams
        ): HttpResponseFor<BoxListServiceUrlsPage> = listServiceUrls(params, RequestOptions.none())

        /** @see listServiceUrls */
        @MustBeClosed
        fun listServiceUrls(
            name: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BoxListServiceUrlsPage> =
            listServiceUrls(name, BoxListServiceUrlsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/start`, but is
         * otherwise the same as [BoxService.start].
         */
        @MustBeClosed
        fun start(name: String): HttpResponseFor<SandboxResponse> =
            start(name, BoxStartParams.none())

        /** @see start */
        @MustBeClosed
        fun start(
            name: String,
            params: BoxStartParams = BoxStartParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxResponse> =
            start(params.toBuilder().name(name).build(), requestOptions)

        /** @see start */
        @MustBeClosed
        fun start(
            name: String,
            params: BoxStartParams = BoxStartParams.none(),
        ): HttpResponseFor<SandboxResponse> = start(name, params, RequestOptions.none())

        /** @see start */
        @MustBeClosed
        fun start(
            params: BoxStartParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SandboxResponse>

        /** @see start */
        @MustBeClosed
        fun start(params: BoxStartParams): HttpResponseFor<SandboxResponse> =
            start(params, RequestOptions.none())

        /** @see start */
        @MustBeClosed
        fun start(name: String, requestOptions: RequestOptions): HttpResponseFor<SandboxResponse> =
            start(name, BoxStartParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/stop`, but is
         * otherwise the same as [BoxService.stop].
         */
        @MustBeClosed fun stop(name: String): HttpResponse = stop(name, BoxStopParams.none())

        /** @see stop */
        @MustBeClosed
        fun stop(
            name: String,
            params: BoxStopParams = BoxStopParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = stop(params.toBuilder().name(name).build(), requestOptions)

        /** @see stop */
        @MustBeClosed
        fun stop(name: String, params: BoxStopParams = BoxStopParams.none()): HttpResponse =
            stop(name, params, RequestOptions.none())

        /** @see stop */
        @MustBeClosed
        fun stop(
            params: BoxStopParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see stop */
        @MustBeClosed
        fun stop(params: BoxStopParams): HttpResponse = stop(params, RequestOptions.none())

        /** @see stop */
        @MustBeClosed
        fun stop(name: String, requestOptions: RequestOptions): HttpResponse =
            stop(name, BoxStopParams.none(), requestOptions)
    }
}
