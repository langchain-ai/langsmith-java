// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.annotationqueues

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateResponse
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerDeleteParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerListPageAsync
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ReviewerServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReviewerServiceAsync

    /**
     * Adds a workspace member, by identity ID, to the queue's assigned reviewers. Adding someone
     * who is already a reviewer changes nothing and still returns 201. Requires permission to
     * update the queue. When multi-reviewer queues are on for the workspace and the queue is a
     * single queue, the person must be an active workspace member who can update the queue and
     * create feedback, or the request fails with 400; if the queue's reviews per item is set, the
     * new reviewer can be given pending reviews nobody has opened (see should_redistribute).
     */
    fun create(
        queueId: String,
        params: ReviewerCreateParams,
    ): CompletableFuture<ReviewerCreateResponse> = create(queueId, params, RequestOptions.none())

    /** @see create */
    fun create(
        queueId: String,
        params: ReviewerCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReviewerCreateResponse> =
        create(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see create */
    fun create(params: ReviewerCreateParams): CompletableFuture<ReviewerCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ReviewerCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReviewerCreateResponse>

    /**
     * List a queue's reviewers with how many reviews each has waiting, how many they have
     * completed, and when they last completed one. Includes everyone on the queue's roster and
     * anyone else who has reviewed on the queue, such as people removed from the roster;
     * is_on_roster tells them apart. name and email are left out when a reviewer cannot be looked
     * up. Only single queues are supported, and the endpoint returns 501 unless multi-reviewer is
     * on for the workspace.
     */
    fun list(queueId: String): CompletableFuture<ReviewerListPageAsync> =
        list(queueId, ReviewerListParams.none())

    /** @see list */
    fun list(
        queueId: String,
        params: ReviewerListParams = ReviewerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReviewerListPageAsync> =
        list(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see list */
    fun list(
        queueId: String,
        params: ReviewerListParams = ReviewerListParams.none(),
    ): CompletableFuture<ReviewerListPageAsync> = list(queueId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ReviewerListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ReviewerListPageAsync>

    /** @see list */
    fun list(params: ReviewerListParams): CompletableFuture<ReviewerListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        queueId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ReviewerListPageAsync> =
        list(queueId, ReviewerListParams.none(), requestOptions)

    /**
     * Removes a person, by identity ID, from the queue's assigned reviewers. Removing someone who
     * is not a reviewer changes nothing and still returns 204. Requires permission to update the
     * queue. When multi-reviewer queues are on for the workspace and the queue is a single queue,
     * their unfinished reviews go to the remaining reviewers, and the request fails with 400 if it
     * would leave fewer reviewers than the queue's reviews per item.
     */
    fun delete(identityId: String, params: ReviewerDeleteParams): CompletableFuture<Void?> =
        delete(identityId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        identityId: String,
        params: ReviewerDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().identityId(identityId).build(), requestOptions)

    /** @see delete */
    fun delete(params: ReviewerDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ReviewerDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * A view of [ReviewerServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ReviewerServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/{queue_id}/reviewers`, but is otherwise the same as
         * [ReviewerServiceAsync.create].
         */
        fun create(
            queueId: String,
            params: ReviewerCreateParams,
        ): CompletableFuture<HttpResponseFor<ReviewerCreateResponse>> =
            create(queueId, params, RequestOptions.none())

        /** @see create */
        fun create(
            queueId: String,
            params: ReviewerCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReviewerCreateResponse>> =
            create(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see create */
        fun create(
            params: ReviewerCreateParams
        ): CompletableFuture<HttpResponseFor<ReviewerCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ReviewerCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReviewerCreateResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/reviewers`, but is otherwise the same as
         * [ReviewerServiceAsync.list].
         */
        fun list(queueId: String): CompletableFuture<HttpResponseFor<ReviewerListPageAsync>> =
            list(queueId, ReviewerListParams.none())

        /** @see list */
        fun list(
            queueId: String,
            params: ReviewerListParams = ReviewerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReviewerListPageAsync>> =
            list(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see list */
        fun list(
            queueId: String,
            params: ReviewerListParams = ReviewerListParams.none(),
        ): CompletableFuture<HttpResponseFor<ReviewerListPageAsync>> =
            list(queueId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: ReviewerListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ReviewerListPageAsync>>

        /** @see list */
        fun list(
            params: ReviewerListParams
        ): CompletableFuture<HttpResponseFor<ReviewerListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            queueId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ReviewerListPageAsync>> =
            list(queueId, ReviewerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/annotation-queues/{queue_id}/reviewers/{identity_id}`, but is otherwise
         * the same as [ReviewerServiceAsync.delete].
         */
        fun delete(
            identityId: String,
            params: ReviewerDeleteParams,
        ): CompletableFuture<HttpResponse> = delete(identityId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            identityId: String,
            params: ReviewerDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().identityId(identityId).build(), requestOptions)

        /** @see delete */
        fun delete(params: ReviewerDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ReviewerDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
