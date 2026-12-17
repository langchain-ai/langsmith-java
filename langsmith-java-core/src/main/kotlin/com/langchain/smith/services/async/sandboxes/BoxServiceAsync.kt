// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sandboxes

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
import com.langchain.smith.models.sandboxes.boxes.BoxListPageAsync
import com.langchain.smith.models.sandboxes.boxes.BoxListParams
import com.langchain.smith.models.sandboxes.boxes.BoxListServiceUrlsPageAsync
import com.langchain.smith.models.sandboxes.boxes.BoxListServiceUrlsParams
import com.langchain.smith.models.sandboxes.boxes.BoxRetrieveParams
import com.langchain.smith.models.sandboxes.boxes.BoxStartParams
import com.langchain.smith.models.sandboxes.boxes.BoxStopParams
import com.langchain.smith.models.sandboxes.boxes.BoxUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BoxServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BoxServiceAsync

    /**
     * Create a new sandbox from a snapshot. Provide at most one of `snapshot_id` or
     * `snapshot_name`; if neither is provided, the server uses the default snapshot.
     * `snapshot_name` accepts a Docker-style `name` or `name:tag` reference (a bare name resolves
     * to `name:latest`).
     */
    fun create(): CompletableFuture<SandboxResponse> = create(BoxCreateParams.none())

    /** @see create */
    fun create(
        params: BoxCreateParams = BoxCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxResponse>

    /** @see create */
    fun create(
        params: BoxCreateParams = BoxCreateParams.none()
    ): CompletableFuture<SandboxResponse> = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): CompletableFuture<SandboxResponse> =
        create(BoxCreateParams.none(), requestOptions)

    /** Retrieve a sandbox by name. Stale provisioning sandboxes are auto-failed. */
    fun retrieve(name: String): CompletableFuture<SandboxResponse> =
        retrieve(name, BoxRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        name: String,
        params: BoxRetrieveParams = BoxRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxResponse> =
        retrieve(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        name: String,
        params: BoxRetrieveParams = BoxRetrieveParams.none(),
    ): CompletableFuture<SandboxResponse> = retrieve(name, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BoxRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxResponse>

    /** @see retrieve */
    fun retrieve(params: BoxRetrieveParams): CompletableFuture<SandboxResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(name: String, requestOptions: RequestOptions): CompletableFuture<SandboxResponse> =
        retrieve(name, BoxRetrieveParams.none(), requestOptions)

    /**
     * Update a sandbox's display name, retention, resources, tags, or proxy configuration. The name
     * must be unique within the tenant. Proxy configuration sent to a sandbox that is not running
     * is stored and applied when it next starts.
     */
    fun update(pathName: String): CompletableFuture<SandboxResponse> =
        update(pathName, BoxUpdateParams.none())

    /** @see update */
    fun update(
        pathName: String,
        params: BoxUpdateParams = BoxUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxResponse> =
        update(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see update */
    fun update(
        pathName: String,
        params: BoxUpdateParams = BoxUpdateParams.none(),
    ): CompletableFuture<SandboxResponse> = update(pathName, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BoxUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxResponse>

    /** @see update */
    fun update(params: BoxUpdateParams): CompletableFuture<SandboxResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        pathName: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxResponse> = update(pathName, BoxUpdateParams.none(), requestOptions)

    /**
     * List sandboxes for the authenticated tenant, with optional filtering, sorting, and
     * pagination. Page with page_size and cursor: replay the response's next_cursor until it comes
     * back null, which is the only signal that no pages remain. Cursors are opaque and only valid
     * on this endpoint; do not parse or construct one.
     */
    fun list(): CompletableFuture<BoxListPageAsync> = list(BoxListParams.none())

    /** @see list */
    fun list(
        params: BoxListParams = BoxListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BoxListPageAsync>

    /** @see list */
    fun list(params: BoxListParams = BoxListParams.none()): CompletableFuture<BoxListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<BoxListPageAsync> =
        list(BoxListParams.none(), requestOptions)

    /**
     * Delete a sandbox by name or UUID. Tears down the sandbox runtime and removes the DB record.
     */
    fun delete(name: String): CompletableFuture<Void?> = delete(name, BoxDeleteParams.none())

    /** @see delete */
    fun delete(
        name: String,
        params: BoxDeleteParams = BoxDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().name(name).build(), requestOptions)

    /** @see delete */
    fun delete(
        name: String,
        params: BoxDeleteParams = BoxDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(name, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BoxDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: BoxDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(name: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(name, BoxDeleteParams.none(), requestOptions)

    /** Delete multiple sandboxes by name or UUID in a single request. */
    fun batchDelete(): CompletableFuture<BoxBatchDeleteResponse> =
        batchDelete(BoxBatchDeleteParams.none())

    /** @see batchDelete */
    fun batchDelete(
        params: BoxBatchDeleteParams = BoxBatchDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BoxBatchDeleteResponse>

    /** @see batchDelete */
    fun batchDelete(
        params: BoxBatchDeleteParams = BoxBatchDeleteParams.none()
    ): CompletableFuture<BoxBatchDeleteResponse> = batchDelete(params, RequestOptions.none())

    /** @see batchDelete */
    fun batchDelete(requestOptions: RequestOptions): CompletableFuture<BoxBatchDeleteResponse> =
        batchDelete(BoxBatchDeleteParams.none(), requestOptions)

    /**
     * Create a snapshot by capturing the current state of a sandbox or promoting an existing
     * checkpoint.
     */
    fun createSnapshot(
        pathName: String,
        params: BoxCreateSnapshotParams,
    ): CompletableFuture<SnapshotResponse> = createSnapshot(pathName, params, RequestOptions.none())

    /** @see createSnapshot */
    fun createSnapshot(
        pathName: String,
        params: BoxCreateSnapshotParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SnapshotResponse> =
        createSnapshot(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see createSnapshot */
    fun createSnapshot(params: BoxCreateSnapshotParams): CompletableFuture<SnapshotResponse> =
        createSnapshot(params, RequestOptions.none())

    /** @see createSnapshot */
    fun createSnapshot(
        params: BoxCreateSnapshotParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SnapshotResponse>

    /**
     * Removes the sharing grant for one port, or for every port when port is omitted. A LangSmith
     * login URL stops working immediately. A previously minted service token is not revoked and
     * stays valid until it expires, but no new one can be issued from the removed grant.
     */
    fun deleteServiceUrl(name: String): CompletableFuture<Void?> =
        deleteServiceUrl(name, BoxDeleteServiceUrlParams.none())

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(
        name: String,
        params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        deleteServiceUrl(params.toBuilder().name(name).build(), requestOptions)

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(
        name: String,
        params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
    ): CompletableFuture<Void?> = deleteServiceUrl(name, params, RequestOptions.none())

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(
        params: BoxDeleteServiceUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(params: BoxDeleteServiceUrlParams): CompletableFuture<Void?> =
        deleteServiceUrl(params, RequestOptions.none())

    /** @see deleteServiceUrl */
    fun deleteServiceUrl(name: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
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
    ): CompletableFuture<DownloadUrlResponse> =
        generateDownloadUrl(name, params, RequestOptions.none())

    /** @see generateDownloadUrl */
    fun generateDownloadUrl(
        name: String,
        params: BoxGenerateDownloadUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DownloadUrlResponse> =
        generateDownloadUrl(params.toBuilder().name(name).build(), requestOptions)

    /** @see generateDownloadUrl */
    fun generateDownloadUrl(
        params: BoxGenerateDownloadUrlParams
    ): CompletableFuture<DownloadUrlResponse> = generateDownloadUrl(params, RequestOptions.none())

    /** @see generateDownloadUrl */
    fun generateDownloadUrl(
        params: BoxGenerateDownloadUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DownloadUrlResponse>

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
    fun generateServiceUrl(name: String): CompletableFuture<ServiceUrlResponse> =
        generateServiceUrl(name, BoxGenerateServiceUrlParams.none())

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        name: String,
        params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ServiceUrlResponse> =
        generateServiceUrl(params.toBuilder().name(name).build(), requestOptions)

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        name: String,
        params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
    ): CompletableFuture<ServiceUrlResponse> =
        generateServiceUrl(name, params, RequestOptions.none())

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        params: BoxGenerateServiceUrlParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ServiceUrlResponse>

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        params: BoxGenerateServiceUrlParams
    ): CompletableFuture<ServiceUrlResponse> = generateServiceUrl(params, RequestOptions.none())

    /** @see generateServiceUrl */
    fun generateServiceUrl(
        name: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ServiceUrlResponse> =
        generateServiceUrl(name, BoxGenerateServiceUrlParams.none(), requestOptions)

    /** Retrieve the lightweight status of a sandbox for polling. */
    fun getStatus(name: String): CompletableFuture<SandboxStatusResponse> =
        getStatus(name, BoxGetStatusParams.none())

    /** @see getStatus */
    fun getStatus(
        name: String,
        params: BoxGetStatusParams = BoxGetStatusParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxStatusResponse> =
        getStatus(params.toBuilder().name(name).build(), requestOptions)

    /** @see getStatus */
    fun getStatus(
        name: String,
        params: BoxGetStatusParams = BoxGetStatusParams.none(),
    ): CompletableFuture<SandboxStatusResponse> = getStatus(name, params, RequestOptions.none())

    /** @see getStatus */
    fun getStatus(
        params: BoxGetStatusParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxStatusResponse>

    /** @see getStatus */
    fun getStatus(params: BoxGetStatusParams): CompletableFuture<SandboxStatusResponse> =
        getStatus(params, RequestOptions.none())

    /** @see getStatus */
    fun getStatus(
        name: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxStatusResponse> =
        getStatus(name, BoxGetStatusParams.none(), requestOptions)

    /**
     * Returns one entry per port the sandbox is currently reachable on, so a caller can see what is
     * shared before turning it off. Expired token grants are omitted. Cursors are opaque and only
     * valid on this endpoint; do not parse or construct one.
     */
    fun listServiceUrls(name: String): CompletableFuture<BoxListServiceUrlsPageAsync> =
        listServiceUrls(name, BoxListServiceUrlsParams.none())

    /** @see listServiceUrls */
    fun listServiceUrls(
        name: String,
        params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BoxListServiceUrlsPageAsync> =
        listServiceUrls(params.toBuilder().name(name).build(), requestOptions)

    /** @see listServiceUrls */
    fun listServiceUrls(
        name: String,
        params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
    ): CompletableFuture<BoxListServiceUrlsPageAsync> =
        listServiceUrls(name, params, RequestOptions.none())

    /** @see listServiceUrls */
    fun listServiceUrls(
        params: BoxListServiceUrlsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BoxListServiceUrlsPageAsync>

    /** @see listServiceUrls */
    fun listServiceUrls(
        params: BoxListServiceUrlsParams
    ): CompletableFuture<BoxListServiceUrlsPageAsync> =
        listServiceUrls(params, RequestOptions.none())

    /** @see listServiceUrls */
    fun listServiceUrls(
        name: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BoxListServiceUrlsPageAsync> =
        listServiceUrls(name, BoxListServiceUrlsParams.none(), requestOptions)

    /** Start a stopped or failed sandbox. This endpoint is not idempotent. */
    fun start(name: String): CompletableFuture<SandboxResponse> = start(name, BoxStartParams.none())

    /** @see start */
    fun start(
        name: String,
        params: BoxStartParams = BoxStartParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxResponse> =
        start(params.toBuilder().name(name).build(), requestOptions)

    /** @see start */
    fun start(
        name: String,
        params: BoxStartParams = BoxStartParams.none(),
    ): CompletableFuture<SandboxResponse> = start(name, params, RequestOptions.none())

    /** @see start */
    fun start(
        params: BoxStartParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SandboxResponse>

    /** @see start */
    fun start(params: BoxStartParams): CompletableFuture<SandboxResponse> =
        start(params, RequestOptions.none())

    /** @see start */
    fun start(name: String, requestOptions: RequestOptions): CompletableFuture<SandboxResponse> =
        start(name, BoxStartParams.none(), requestOptions)

    /**
     * Stop a ready sandbox. This endpoint is not idempotent; the filesystem is preserved for later
     * restart.
     */
    fun stop(name: String): CompletableFuture<Void?> = stop(name, BoxStopParams.none())

    /** @see stop */
    fun stop(
        name: String,
        params: BoxStopParams = BoxStopParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = stop(params.toBuilder().name(name).build(), requestOptions)

    /** @see stop */
    fun stop(name: String, params: BoxStopParams = BoxStopParams.none()): CompletableFuture<Void?> =
        stop(name, params, RequestOptions.none())

    /** @see stop */
    fun stop(
        params: BoxStopParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see stop */
    fun stop(params: BoxStopParams): CompletableFuture<Void?> = stop(params, RequestOptions.none())

    /** @see stop */
    fun stop(name: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        stop(name, BoxStopParams.none(), requestOptions)

    /** A view of [BoxServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): BoxServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes`, but is otherwise the same
         * as [BoxServiceAsync.create].
         */
        fun create(): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            create(BoxCreateParams.none())

        /** @see create */
        fun create(
            params: BoxCreateParams = BoxCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>>

        /** @see create */
        fun create(
            params: BoxCreateParams = BoxCreateParams.none()
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            create(BoxCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes/{name}`, but is otherwise
         * the same as [BoxServiceAsync.retrieve].
         */
        fun retrieve(name: String): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            retrieve(name, BoxRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            name: String,
            params: BoxRetrieveParams = BoxRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            retrieve(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            name: String,
            params: BoxRetrieveParams = BoxRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            retrieve(name, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BoxRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>>

        /** @see retrieve */
        fun retrieve(
            params: BoxRetrieveParams
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            name: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            retrieve(name, BoxRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/v2/sandboxes/boxes/{name}`, but is otherwise
         * the same as [BoxServiceAsync.update].
         */
        fun update(pathName: String): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            update(pathName, BoxUpdateParams.none())

        /** @see update */
        fun update(
            pathName: String,
            params: BoxUpdateParams = BoxUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            update(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see update */
        fun update(
            pathName: String,
            params: BoxUpdateParams = BoxUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            update(pathName, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: BoxUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>>

        /** @see update */
        fun update(params: BoxUpdateParams): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            pathName: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            update(pathName, BoxUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes`, but is otherwise the same
         * as [BoxServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<BoxListPageAsync>> =
            list(BoxListParams.none())

        /** @see list */
        fun list(
            params: BoxListParams = BoxListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BoxListPageAsync>>

        /** @see list */
        fun list(
            params: BoxListParams = BoxListParams.none()
        ): CompletableFuture<HttpResponseFor<BoxListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BoxListPageAsync>> =
            list(BoxListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /api/v2/sandboxes/boxes/{name}`, but is otherwise
         * the same as [BoxServiceAsync.delete].
         */
        fun delete(name: String): CompletableFuture<HttpResponse> =
            delete(name, BoxDeleteParams.none())

        /** @see delete */
        fun delete(
            name: String,
            params: BoxDeleteParams = BoxDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().name(name).build(), requestOptions)

        /** @see delete */
        fun delete(
            name: String,
            params: BoxDeleteParams = BoxDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(name, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: BoxDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: BoxDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(name: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            delete(name, BoxDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/batch-delete`, but is
         * otherwise the same as [BoxServiceAsync.batchDelete].
         */
        fun batchDelete(): CompletableFuture<HttpResponseFor<BoxBatchDeleteResponse>> =
            batchDelete(BoxBatchDeleteParams.none())

        /** @see batchDelete */
        fun batchDelete(
            params: BoxBatchDeleteParams = BoxBatchDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BoxBatchDeleteResponse>>

        /** @see batchDelete */
        fun batchDelete(
            params: BoxBatchDeleteParams = BoxBatchDeleteParams.none()
        ): CompletableFuture<HttpResponseFor<BoxBatchDeleteResponse>> =
            batchDelete(params, RequestOptions.none())

        /** @see batchDelete */
        fun batchDelete(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BoxBatchDeleteResponse>> =
            batchDelete(BoxBatchDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/snapshot`, but is
         * otherwise the same as [BoxServiceAsync.createSnapshot].
         */
        fun createSnapshot(
            pathName: String,
            params: BoxCreateSnapshotParams,
        ): CompletableFuture<HttpResponseFor<SnapshotResponse>> =
            createSnapshot(pathName, params, RequestOptions.none())

        /** @see createSnapshot */
        fun createSnapshot(
            pathName: String,
            params: BoxCreateSnapshotParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SnapshotResponse>> =
            createSnapshot(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see createSnapshot */
        fun createSnapshot(
            params: BoxCreateSnapshotParams
        ): CompletableFuture<HttpResponseFor<SnapshotResponse>> =
            createSnapshot(params, RequestOptions.none())

        /** @see createSnapshot */
        fun createSnapshot(
            params: BoxCreateSnapshotParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SnapshotResponse>>

        /**
         * Returns a raw HTTP response for `delete /api/v2/sandboxes/boxes/{name}/service-urls`, but
         * is otherwise the same as [BoxServiceAsync.deleteServiceUrl].
         */
        fun deleteServiceUrl(name: String): CompletableFuture<HttpResponse> =
            deleteServiceUrl(name, BoxDeleteServiceUrlParams.none())

        /** @see deleteServiceUrl */
        fun deleteServiceUrl(
            name: String,
            params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            deleteServiceUrl(params.toBuilder().name(name).build(), requestOptions)

        /** @see deleteServiceUrl */
        fun deleteServiceUrl(
            name: String,
            params: BoxDeleteServiceUrlParams = BoxDeleteServiceUrlParams.none(),
        ): CompletableFuture<HttpResponse> = deleteServiceUrl(name, params, RequestOptions.none())

        /** @see deleteServiceUrl */
        fun deleteServiceUrl(
            params: BoxDeleteServiceUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see deleteServiceUrl */
        fun deleteServiceUrl(params: BoxDeleteServiceUrlParams): CompletableFuture<HttpResponse> =
            deleteServiceUrl(params, RequestOptions.none())

        /** @see deleteServiceUrl */
        fun deleteServiceUrl(
            name: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            deleteServiceUrl(name, BoxDeleteServiceUrlParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/download-url`, but
         * is otherwise the same as [BoxServiceAsync.generateDownloadUrl].
         */
        fun generateDownloadUrl(
            name: String,
            params: BoxGenerateDownloadUrlParams,
        ): CompletableFuture<HttpResponseFor<DownloadUrlResponse>> =
            generateDownloadUrl(name, params, RequestOptions.none())

        /** @see generateDownloadUrl */
        fun generateDownloadUrl(
            name: String,
            params: BoxGenerateDownloadUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DownloadUrlResponse>> =
            generateDownloadUrl(params.toBuilder().name(name).build(), requestOptions)

        /** @see generateDownloadUrl */
        fun generateDownloadUrl(
            params: BoxGenerateDownloadUrlParams
        ): CompletableFuture<HttpResponseFor<DownloadUrlResponse>> =
            generateDownloadUrl(params, RequestOptions.none())

        /** @see generateDownloadUrl */
        fun generateDownloadUrl(
            params: BoxGenerateDownloadUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DownloadUrlResponse>>

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/service-url`, but is
         * otherwise the same as [BoxServiceAsync.generateServiceUrl].
         */
        fun generateServiceUrl(
            name: String
        ): CompletableFuture<HttpResponseFor<ServiceUrlResponse>> =
            generateServiceUrl(name, BoxGenerateServiceUrlParams.none())

        /** @see generateServiceUrl */
        fun generateServiceUrl(
            name: String,
            params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ServiceUrlResponse>> =
            generateServiceUrl(params.toBuilder().name(name).build(), requestOptions)

        /** @see generateServiceUrl */
        fun generateServiceUrl(
            name: String,
            params: BoxGenerateServiceUrlParams = BoxGenerateServiceUrlParams.none(),
        ): CompletableFuture<HttpResponseFor<ServiceUrlResponse>> =
            generateServiceUrl(name, params, RequestOptions.none())

        /** @see generateServiceUrl */
        fun generateServiceUrl(
            params: BoxGenerateServiceUrlParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ServiceUrlResponse>>

        /** @see generateServiceUrl */
        fun generateServiceUrl(
            params: BoxGenerateServiceUrlParams
        ): CompletableFuture<HttpResponseFor<ServiceUrlResponse>> =
            generateServiceUrl(params, RequestOptions.none())

        /** @see generateServiceUrl */
        fun generateServiceUrl(
            name: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ServiceUrlResponse>> =
            generateServiceUrl(name, BoxGenerateServiceUrlParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes/{name}/status`, but is
         * otherwise the same as [BoxServiceAsync.getStatus].
         */
        fun getStatus(name: String): CompletableFuture<HttpResponseFor<SandboxStatusResponse>> =
            getStatus(name, BoxGetStatusParams.none())

        /** @see getStatus */
        fun getStatus(
            name: String,
            params: BoxGetStatusParams = BoxGetStatusParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxStatusResponse>> =
            getStatus(params.toBuilder().name(name).build(), requestOptions)

        /** @see getStatus */
        fun getStatus(
            name: String,
            params: BoxGetStatusParams = BoxGetStatusParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxStatusResponse>> =
            getStatus(name, params, RequestOptions.none())

        /** @see getStatus */
        fun getStatus(
            params: BoxGetStatusParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxStatusResponse>>

        /** @see getStatus */
        fun getStatus(
            params: BoxGetStatusParams
        ): CompletableFuture<HttpResponseFor<SandboxStatusResponse>> =
            getStatus(params, RequestOptions.none())

        /** @see getStatus */
        fun getStatus(
            name: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxStatusResponse>> =
            getStatus(name, BoxGetStatusParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/v2/sandboxes/boxes/{name}/service-urls`, but is
         * otherwise the same as [BoxServiceAsync.listServiceUrls].
         */
        fun listServiceUrls(
            name: String
        ): CompletableFuture<HttpResponseFor<BoxListServiceUrlsPageAsync>> =
            listServiceUrls(name, BoxListServiceUrlsParams.none())

        /** @see listServiceUrls */
        fun listServiceUrls(
            name: String,
            params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BoxListServiceUrlsPageAsync>> =
            listServiceUrls(params.toBuilder().name(name).build(), requestOptions)

        /** @see listServiceUrls */
        fun listServiceUrls(
            name: String,
            params: BoxListServiceUrlsParams = BoxListServiceUrlsParams.none(),
        ): CompletableFuture<HttpResponseFor<BoxListServiceUrlsPageAsync>> =
            listServiceUrls(name, params, RequestOptions.none())

        /** @see listServiceUrls */
        fun listServiceUrls(
            params: BoxListServiceUrlsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BoxListServiceUrlsPageAsync>>

        /** @see listServiceUrls */
        fun listServiceUrls(
            params: BoxListServiceUrlsParams
        ): CompletableFuture<HttpResponseFor<BoxListServiceUrlsPageAsync>> =
            listServiceUrls(params, RequestOptions.none())

        /** @see listServiceUrls */
        fun listServiceUrls(
            name: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BoxListServiceUrlsPageAsync>> =
            listServiceUrls(name, BoxListServiceUrlsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/start`, but is
         * otherwise the same as [BoxServiceAsync.start].
         */
        fun start(name: String): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            start(name, BoxStartParams.none())

        /** @see start */
        fun start(
            name: String,
            params: BoxStartParams = BoxStartParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            start(params.toBuilder().name(name).build(), requestOptions)

        /** @see start */
        fun start(
            name: String,
            params: BoxStartParams = BoxStartParams.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            start(name, params, RequestOptions.none())

        /** @see start */
        fun start(
            params: BoxStartParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SandboxResponse>>

        /** @see start */
        fun start(params: BoxStartParams): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            start(params, RequestOptions.none())

        /** @see start */
        fun start(
            name: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxResponse>> =
            start(name, BoxStartParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v2/sandboxes/boxes/{name}/stop`, but is
         * otherwise the same as [BoxServiceAsync.stop].
         */
        fun stop(name: String): CompletableFuture<HttpResponse> = stop(name, BoxStopParams.none())

        /** @see stop */
        fun stop(
            name: String,
            params: BoxStopParams = BoxStopParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            stop(params.toBuilder().name(name).build(), requestOptions)

        /** @see stop */
        fun stop(
            name: String,
            params: BoxStopParams = BoxStopParams.none(),
        ): CompletableFuture<HttpResponse> = stop(name, params, RequestOptions.none())

        /** @see stop */
        fun stop(
            params: BoxStopParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see stop */
        fun stop(params: BoxStopParams): CompletableFuture<HttpResponse> =
            stop(params, RequestOptions.none())

        /** @see stop */
        fun stop(name: String, requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            stop(name, BoxStopParams.none(), requestOptions)
    }
}
