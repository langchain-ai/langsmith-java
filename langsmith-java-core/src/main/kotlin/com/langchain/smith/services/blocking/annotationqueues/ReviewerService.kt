// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.annotationqueues

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerCreateResponse
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerDeleteParams
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerListPage
import com.langchain.smith.models.annotationqueues.reviewers.ReviewerListParams
import java.util.function.Consumer

interface ReviewerService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReviewerService

    /**
     * Adds a workspace member, by identity ID, to the queue's assigned reviewers. Adding someone
     * who is already a reviewer changes nothing and still returns 201. Requires permission to
     * update the queue. When multi-reviewer queues are on for the workspace and the queue is a
     * single queue, the person must be an active workspace member who can update the queue and
     * create feedback, or the request fails with 400; if the queue's reviews per item is set, the
     * new reviewer can be given pending reviews nobody has opened (see should_redistribute).
     */
    fun create(queueId: String, params: ReviewerCreateParams): ReviewerCreateResponse =
        create(queueId, params, RequestOptions.none())

    /** @see create */
    fun create(
        queueId: String,
        params: ReviewerCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReviewerCreateResponse = create(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see create */
    fun create(params: ReviewerCreateParams): ReviewerCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ReviewerCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReviewerCreateResponse

    /**
     * List a queue's reviewers with how many reviews each has waiting, how many they have
     * completed, and when they last completed one. Includes everyone on the queue's roster and
     * anyone else who has reviewed on the queue, such as people removed from the roster;
     * is_on_roster tells them apart. name and email are left out when a reviewer cannot be looked
     * up. Only single queues are supported, and the endpoint returns 501 unless multi-reviewer is
     * on for the workspace.
     */
    fun list(queueId: String): ReviewerListPage = list(queueId, ReviewerListParams.none())

    /** @see list */
    fun list(
        queueId: String,
        params: ReviewerListParams = ReviewerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReviewerListPage = list(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see list */
    fun list(
        queueId: String,
        params: ReviewerListParams = ReviewerListParams.none(),
    ): ReviewerListPage = list(queueId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ReviewerListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ReviewerListPage

    /** @see list */
    fun list(params: ReviewerListParams): ReviewerListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(queueId: String, requestOptions: RequestOptions): ReviewerListPage =
        list(queueId, ReviewerListParams.none(), requestOptions)

    /**
     * Removes a person, by identity ID, from the queue's assigned reviewers. Removing someone who
     * is not a reviewer changes nothing and still returns 204. Requires permission to update the
     * queue. When multi-reviewer queues are on for the workspace and the queue is a single queue,
     * their unfinished reviews go to the remaining reviewers, and the request fails with 400 if it
     * would leave fewer reviewers than the queue's reviews per item.
     */
    fun delete(identityId: String, params: ReviewerDeleteParams) =
        delete(identityId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        identityId: String,
        params: ReviewerDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().identityId(identityId).build(), requestOptions)

    /** @see delete */
    fun delete(params: ReviewerDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(params: ReviewerDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** A view of [ReviewerService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReviewerService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/{queue_id}/reviewers`, but is otherwise the same as
         * [ReviewerService.create].
         */
        @MustBeClosed
        fun create(
            queueId: String,
            params: ReviewerCreateParams,
        ): HttpResponseFor<ReviewerCreateResponse> = create(queueId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            queueId: String,
            params: ReviewerCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReviewerCreateResponse> =
            create(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: ReviewerCreateParams): HttpResponseFor<ReviewerCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ReviewerCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReviewerCreateResponse>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/reviewers`, but is otherwise the same as
         * [ReviewerService.list].
         */
        @MustBeClosed
        fun list(queueId: String): HttpResponseFor<ReviewerListPage> =
            list(queueId, ReviewerListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            queueId: String,
            params: ReviewerListParams = ReviewerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReviewerListPage> =
            list(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            queueId: String,
            params: ReviewerListParams = ReviewerListParams.none(),
        ): HttpResponseFor<ReviewerListPage> = list(queueId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ReviewerListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ReviewerListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: ReviewerListParams): HttpResponseFor<ReviewerListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            queueId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ReviewerListPage> =
            list(queueId, ReviewerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/annotation-queues/{queue_id}/reviewers/{identity_id}`, but is otherwise
         * the same as [ReviewerService.delete].
         */
        @MustBeClosed
        fun delete(identityId: String, params: ReviewerDeleteParams): HttpResponse =
            delete(identityId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            identityId: String,
            params: ReviewerDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().identityId(identityId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: ReviewerDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: ReviewerDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
