// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.annotationqueues

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponse
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.annotationqueues.items.AnnotationQueueItemKeyReviews
import com.langchain.smith.models.annotationqueues.items.ItemClearFinalParams
import com.langchain.smith.models.annotationqueues.items.ItemCreateParams
import com.langchain.smith.models.annotationqueues.items.ItemCreateResponse
import com.langchain.smith.models.annotationqueues.items.ItemCreateStatusParams
import com.langchain.smith.models.annotationqueues.items.ItemCreateStatusResponse
import com.langchain.smith.models.annotationqueues.items.ItemDeleteAllParams
import com.langchain.smith.models.annotationqueues.items.ItemDeleteAllResponse
import com.langchain.smith.models.annotationqueues.items.ItemListPage
import com.langchain.smith.models.annotationqueues.items.ItemListParams
import com.langchain.smith.models.annotationqueues.items.ItemRetrieveCountParams
import com.langchain.smith.models.annotationqueues.items.ItemRetrieveCountResponse
import com.langchain.smith.models.annotationqueues.items.ItemRetrievePlacementParams
import com.langchain.smith.models.annotationqueues.items.ItemRetrievePlacementResponse
import com.langchain.smith.models.annotationqueues.items.ItemRetrieveReviewsParams
import com.langchain.smith.models.annotationqueues.items.ItemRetrieveReviewsResponse
import com.langchain.smith.models.annotationqueues.items.ItemSetFinalParams
import com.langchain.smith.models.annotationqueues.items.ItemSetFinalResponse
import com.langchain.smith.models.annotationqueues.items.ItemSetReviewParams
import com.langchain.smith.models.annotationqueues.items.ItemUpdateParams
import com.langchain.smith.models.annotationqueues.items.ItemUpdateResponse
import java.util.function.Consumer

interface ItemService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ItemService

    /**
     * Add RUN or THREAD items to a single annotation queue. RUN items require run_id unless they
     * are created from a suggested example. THREAD items require thread_id and project_id.
     */
    fun create(queueId: String): ItemCreateResponse = create(queueId, ItemCreateParams.none())

    /** @see create */
    fun create(
        queueId: String,
        params: ItemCreateParams = ItemCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemCreateResponse = create(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see create */
    fun create(
        queueId: String,
        params: ItemCreateParams = ItemCreateParams.none(),
    ): ItemCreateResponse = create(queueId, params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ItemCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemCreateResponse

    /** @see create */
    fun create(params: ItemCreateParams): ItemCreateResponse = create(params, RequestOptions.none())

    /** @see create */
    fun create(queueId: String, requestOptions: RequestOptions): ItemCreateResponse =
        create(queueId, ItemCreateParams.none(), requestOptions)

    /**
     * Partially update mutable timestamps (added_at, last_reviewed_time) for a RUN or THREAD
     * annotation queue item. Omit a field, or pass JSON null, to leave it unchanged.
     */
    fun update(itemId: String, params: ItemUpdateParams): ItemUpdateResponse =
        update(itemId, params, RequestOptions.none())

    /** @see update */
    fun update(
        itemId: String,
        params: ItemUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemUpdateResponse = update(params.toBuilder().itemId(itemId).build(), requestOptions)

    /** @see update */
    fun update(params: ItemUpdateParams): ItemUpdateResponse = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ItemUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemUpdateResponse

    /**
     * List RUN and THREAD items in a single annotation queue for one review status section, with
     * opaque cursor pagination. Optional item_type=RUN|THREAD filters the page. Optional
     * min_start_time/max_start_time bound the item's trace start time; items with no start time are
     * excluded when either bound is set. direction=backward returns the page before the supplied
     * cursor, or the last page of the list when no cursor is given. Items in a page are always in
     * list order; use previous_cursor to keep going backward. next_cursor marks the end of the
     * page; pass it with direction=forward to get the page after it. SDK auto-paging sends
     * next_cursor with your original direction, so to page backward, call list once per page and
     * pass previous_cursor. open, waiting_on_others and needs_my_review list oldest first;
     * needs_others_review and archived list newest first, so their last page holds the oldest
     * items. The response contains item metadata only, not expanded run or thread payloads.
     * status=open returns every open item in the queue, oldest first, whoever it waits on.
     * status=waiting_on_others returns the active items outside the caller's needs_my_review,
     * oldest first, including items dealt only to other reviewers. status=archived returns items
     * whose queue review requirements have been satisfied, not merely items the caller personally
     * marked completed.
     */
    fun list(queueId: String, params: ItemListParams): ItemListPage =
        list(queueId, params, RequestOptions.none())

    /** @see list */
    fun list(
        queueId: String,
        params: ItemListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemListPage = list(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see list */
    fun list(params: ItemListParams): ItemListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ItemListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemListPage

    /**
     * Remove the final for one rubric key. The key's answer goes back to the reviewers' majority,
     * or null when they disagreed. Clearing a key that has no final succeeds. Also deletes the
     * item's {key}.final feedback.
     */
    fun clearFinal(key: String, params: ItemClearFinalParams) =
        clearFinal(key, params, RequestOptions.none())

    /** @see clearFinal */
    fun clearFinal(
        key: String,
        params: ItemClearFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = clearFinal(params.toBuilder().key(key).build(), requestOptions)

    /** @see clearFinal */
    fun clearFinal(params: ItemClearFinalParams) = clearFinal(params, RequestOptions.none())

    /** @see clearFinal */
    fun clearFinal(
        params: ItemClearFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /**
     * Log the caller's reviewer status for a RUN or THREAD annotation queue item. A null status
     * re-shows the item for this reviewer. `is_archived` in the response is true when this status
     * closed the item. Service accounts are not reviewers. A service account's `completed` closes
     * the item only in a queue with 1 review per item and no assigned reviewers. In every other
     * queue, only people's completions count, and a service account's `completed` returns 409 and
     * records nothing.
     */
    fun createStatus(queueItemId: String): ItemCreateStatusResponse =
        createStatus(queueItemId, ItemCreateStatusParams.none())

    /** @see createStatus */
    fun createStatus(
        queueItemId: String,
        params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemCreateStatusResponse =
        createStatus(params.toBuilder().queueItemId(queueItemId).build(), requestOptions)

    /** @see createStatus */
    fun createStatus(
        queueItemId: String,
        params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
    ): ItemCreateStatusResponse = createStatus(queueItemId, params, RequestOptions.none())

    /** @see createStatus */
    fun createStatus(
        params: ItemCreateStatusParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemCreateStatusResponse

    /** @see createStatus */
    fun createStatus(params: ItemCreateStatusParams): ItemCreateStatusResponse =
        createStatus(params, RequestOptions.none())

    /** @see createStatus */
    fun createStatus(
        queueItemId: String,
        requestOptions: RequestOptions,
    ): ItemCreateStatusResponse =
        createStatus(queueItemId, ItemCreateStatusParams.none(), requestOptions)

    /**
     * Remove RUN or THREAD items from a single annotation queue by item ID, or remove RUN items by
     * run ID. Provide item_ids or run_ids, not both. Both active and completed items can be
     * removed. With run_ids, every item of each run is removed.
     */
    fun deleteAll(queueId: String): ItemDeleteAllResponse =
        deleteAll(queueId, ItemDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        queueId: String,
        params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemDeleteAllResponse =
        deleteAll(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see deleteAll */
    fun deleteAll(
        queueId: String,
        params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
    ): ItemDeleteAllResponse = deleteAll(queueId, params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(
        params: ItemDeleteAllParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemDeleteAllResponse

    /** @see deleteAll */
    fun deleteAll(params: ItemDeleteAllParams): ItemDeleteAllResponse =
        deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(queueId: String, requestOptions: RequestOptions): ItemDeleteAllResponse =
        deleteAll(queueId, ItemDeleteAllParams.none(), requestOptions)

    /**
     * Returns the number of annotation queue items in one status bucket. The two time windows are
     * independent: start_time/end_time bound when an item was archived,
     * min_start_time/max_start_time bound when its trace ran. Items with no trace start time are
     * excluded when either of the latter is set.
     */
    fun retrieveCount(queueId: String, params: ItemRetrieveCountParams): ItemRetrieveCountResponse =
        retrieveCount(queueId, params, RequestOptions.none())

    /** @see retrieveCount */
    fun retrieveCount(
        queueId: String,
        params: ItemRetrieveCountParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemRetrieveCountResponse =
        retrieveCount(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see retrieveCount */
    fun retrieveCount(params: ItemRetrieveCountParams): ItemRetrieveCountResponse =
        retrieveCount(params, RequestOptions.none())

    /** @see retrieveCount */
    fun retrieveCount(
        params: ItemRetrieveCountParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemRetrieveCountResponse

    /**
     * Resolve a RUN or THREAD item to its current review section and zero-based position for deep
     * linking. An active item outside the caller's needs_my_review and needs_others_review, such as
     * one dealt only to other reviewers, resolves to waiting_on_others. The returned cursor counts
     * RUN and THREAD items together, so it is only valid for a list request with no item_type or
     * start-time filter.
     */
    fun retrievePlacement(
        itemId: String,
        params: ItemRetrievePlacementParams,
    ): ItemRetrievePlacementResponse = retrievePlacement(itemId, params, RequestOptions.none())

    /** @see retrievePlacement */
    fun retrievePlacement(
        itemId: String,
        params: ItemRetrievePlacementParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemRetrievePlacementResponse =
        retrievePlacement(params.toBuilder().itemId(itemId).build(), requestOptions)

    /** @see retrievePlacement */
    fun retrievePlacement(params: ItemRetrievePlacementParams): ItemRetrievePlacementResponse =
        retrievePlacement(params, RequestOptions.none())

    /** @see retrievePlacement */
    fun retrievePlacement(
        params: ItemRetrievePlacementParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemRetrievePlacementResponse

    /**
     * For each rubric key: whether the reviewers agreed, the final if one is set, and each
     * reviewer's answer. Reviewers are listed in the order they completed the item. Their name and
     * email are empty when the caller cannot see other workspace members. Returns 404 unless the
     * item is completed.
     */
    fun retrieveReviews(
        itemId: String,
        params: ItemRetrieveReviewsParams,
    ): ItemRetrieveReviewsResponse = retrieveReviews(itemId, params, RequestOptions.none())

    /** @see retrieveReviews */
    fun retrieveReviews(
        itemId: String,
        params: ItemRetrieveReviewsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemRetrieveReviewsResponse =
        retrieveReviews(params.toBuilder().itemId(itemId).build(), requestOptions)

    /** @see retrieveReviews */
    fun retrieveReviews(params: ItemRetrieveReviewsParams): ItemRetrieveReviewsResponse =
        retrieveReviews(params, RequestOptions.none())

    /** @see retrieveReviews */
    fun retrieveReviews(
        params: ItemRetrieveReviewsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemRetrieveReviewsResponse

    /**
     * Set the answer downstream uses for one rubric key when the item's reviewers disagreed. A key
     * that already has a final can be changed even after reviewers come to agree. Multi-select keys
     * take a list of category labels in values. final_set_by is empty for API key callers. The
     * final is also saved as feedback with the key {key}.final, on the item's run or its thread's
     * latest run.
     */
    fun setFinal(key: String, params: ItemSetFinalParams): ItemSetFinalResponse =
        setFinal(key, params, RequestOptions.none())

    /** @see setFinal */
    fun setFinal(
        key: String,
        params: ItemSetFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemSetFinalResponse = setFinal(params.toBuilder().key(key).build(), requestOptions)

    /** @see setFinal */
    fun setFinal(params: ItemSetFinalParams): ItemSetFinalResponse =
        setFinal(params, RequestOptions.none())

    /** @see setFinal */
    fun setFinal(
        params: ItemSetFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ItemSetFinalResponse

    /**
     * Replace your own answer on one rubric key and update the item's agreement. Only a reviewer
     * who completed the item can edit their answer. Multi-select keys take a list of category
     * labels in values; free-text keys take text in value. An empty body clears your answer.
     */
    fun setReview(key: String, params: ItemSetReviewParams): AnnotationQueueItemKeyReviews =
        setReview(key, params, RequestOptions.none())

    /** @see setReview */
    fun setReview(
        key: String,
        params: ItemSetReviewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AnnotationQueueItemKeyReviews =
        setReview(params.toBuilder().key(key).build(), requestOptions)

    /** @see setReview */
    fun setReview(params: ItemSetReviewParams): AnnotationQueueItemKeyReviews =
        setReview(params, RequestOptions.none())

    /** @see setReview */
    fun setReview(
        params: ItemSetReviewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AnnotationQueueItemKeyReviews

    /** A view of [ItemService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ItemService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/{queue_id}/items`, but is otherwise the same as
         * [ItemService.create].
         */
        @MustBeClosed
        fun create(queueId: String): HttpResponseFor<ItemCreateResponse> =
            create(queueId, ItemCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            queueId: String,
            params: ItemCreateParams = ItemCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemCreateResponse> =
            create(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(
            queueId: String,
            params: ItemCreateParams = ItemCreateParams.none(),
        ): HttpResponseFor<ItemCreateResponse> = create(queueId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: ItemCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemCreateResponse>

        /** @see create */
        @MustBeClosed
        fun create(params: ItemCreateParams): HttpResponseFor<ItemCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            queueId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ItemCreateResponse> =
            create(queueId, ItemCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}`, but is otherwise the same
         * as [ItemService.update].
         */
        @MustBeClosed
        fun update(itemId: String, params: ItemUpdateParams): HttpResponseFor<ItemUpdateResponse> =
            update(itemId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            itemId: String,
            params: ItemUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemUpdateResponse> =
            update(params.toBuilder().itemId(itemId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: ItemUpdateParams): HttpResponseFor<ItemUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: ItemUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemUpdateResponse>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items`, but is otherwise the same as
         * [ItemService.list].
         */
        @MustBeClosed
        fun list(queueId: String, params: ItemListParams): HttpResponseFor<ItemListPage> =
            list(queueId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            queueId: String,
            params: ItemListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemListPage> =
            list(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(params: ItemListParams): HttpResponseFor<ItemListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ItemListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemListPage>

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/finals/{key}`, but is
         * otherwise the same as [ItemService.clearFinal].
         */
        @MustBeClosed
        fun clearFinal(key: String, params: ItemClearFinalParams): HttpResponse =
            clearFinal(key, params, RequestOptions.none())

        /** @see clearFinal */
        @MustBeClosed
        fun clearFinal(
            key: String,
            params: ItemClearFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = clearFinal(params.toBuilder().key(key).build(), requestOptions)

        /** @see clearFinal */
        @MustBeClosed
        fun clearFinal(params: ItemClearFinalParams): HttpResponse =
            clearFinal(params, RequestOptions.none())

        /** @see clearFinal */
        @MustBeClosed
        fun clearFinal(
            params: ItemClearFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/items/{queue_item_id}/status`, but is otherwise the
         * same as [ItemService.createStatus].
         */
        @MustBeClosed
        fun createStatus(queueItemId: String): HttpResponseFor<ItemCreateStatusResponse> =
            createStatus(queueItemId, ItemCreateStatusParams.none())

        /** @see createStatus */
        @MustBeClosed
        fun createStatus(
            queueItemId: String,
            params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemCreateStatusResponse> =
            createStatus(params.toBuilder().queueItemId(queueItemId).build(), requestOptions)

        /** @see createStatus */
        @MustBeClosed
        fun createStatus(
            queueItemId: String,
            params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
        ): HttpResponseFor<ItemCreateStatusResponse> =
            createStatus(queueItemId, params, RequestOptions.none())

        /** @see createStatus */
        @MustBeClosed
        fun createStatus(
            params: ItemCreateStatusParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemCreateStatusResponse>

        /** @see createStatus */
        @MustBeClosed
        fun createStatus(
            params: ItemCreateStatusParams
        ): HttpResponseFor<ItemCreateStatusResponse> = createStatus(params, RequestOptions.none())

        /** @see createStatus */
        @MustBeClosed
        fun createStatus(
            queueItemId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ItemCreateStatusResponse> =
            createStatus(queueItemId, ItemCreateStatusParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/{queue_id}/items/delete`, but is otherwise the same as
         * [ItemService.deleteAll].
         */
        @MustBeClosed
        fun deleteAll(queueId: String): HttpResponseFor<ItemDeleteAllResponse> =
            deleteAll(queueId, ItemDeleteAllParams.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            queueId: String,
            params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemDeleteAllResponse> =
            deleteAll(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            queueId: String,
            params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
        ): HttpResponseFor<ItemDeleteAllResponse> =
            deleteAll(queueId, params, RequestOptions.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            params: ItemDeleteAllParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemDeleteAllResponse>

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(params: ItemDeleteAllParams): HttpResponseFor<ItemDeleteAllResponse> =
            deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        @MustBeClosed
        fun deleteAll(
            queueId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ItemDeleteAllResponse> =
            deleteAll(queueId, ItemDeleteAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items/count`, but is otherwise the same as
         * [ItemService.retrieveCount].
         */
        @MustBeClosed
        fun retrieveCount(
            queueId: String,
            params: ItemRetrieveCountParams,
        ): HttpResponseFor<ItemRetrieveCountResponse> =
            retrieveCount(queueId, params, RequestOptions.none())

        /** @see retrieveCount */
        @MustBeClosed
        fun retrieveCount(
            queueId: String,
            params: ItemRetrieveCountParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemRetrieveCountResponse> =
            retrieveCount(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see retrieveCount */
        @MustBeClosed
        fun retrieveCount(
            params: ItemRetrieveCountParams
        ): HttpResponseFor<ItemRetrieveCountResponse> = retrieveCount(params, RequestOptions.none())

        /** @see retrieveCount */
        @MustBeClosed
        fun retrieveCount(
            params: ItemRetrieveCountParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemRetrieveCountResponse>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/placement`, but is
         * otherwise the same as [ItemService.retrievePlacement].
         */
        @MustBeClosed
        fun retrievePlacement(
            itemId: String,
            params: ItemRetrievePlacementParams,
        ): HttpResponseFor<ItemRetrievePlacementResponse> =
            retrievePlacement(itemId, params, RequestOptions.none())

        /** @see retrievePlacement */
        @MustBeClosed
        fun retrievePlacement(
            itemId: String,
            params: ItemRetrievePlacementParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemRetrievePlacementResponse> =
            retrievePlacement(params.toBuilder().itemId(itemId).build(), requestOptions)

        /** @see retrievePlacement */
        @MustBeClosed
        fun retrievePlacement(
            params: ItemRetrievePlacementParams
        ): HttpResponseFor<ItemRetrievePlacementResponse> =
            retrievePlacement(params, RequestOptions.none())

        /** @see retrievePlacement */
        @MustBeClosed
        fun retrievePlacement(
            params: ItemRetrievePlacementParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemRetrievePlacementResponse>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/reviews`, but is otherwise
         * the same as [ItemService.retrieveReviews].
         */
        @MustBeClosed
        fun retrieveReviews(
            itemId: String,
            params: ItemRetrieveReviewsParams,
        ): HttpResponseFor<ItemRetrieveReviewsResponse> =
            retrieveReviews(itemId, params, RequestOptions.none())

        /** @see retrieveReviews */
        @MustBeClosed
        fun retrieveReviews(
            itemId: String,
            params: ItemRetrieveReviewsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemRetrieveReviewsResponse> =
            retrieveReviews(params.toBuilder().itemId(itemId).build(), requestOptions)

        /** @see retrieveReviews */
        @MustBeClosed
        fun retrieveReviews(
            params: ItemRetrieveReviewsParams
        ): HttpResponseFor<ItemRetrieveReviewsResponse> =
            retrieveReviews(params, RequestOptions.none())

        /** @see retrieveReviews */
        @MustBeClosed
        fun retrieveReviews(
            params: ItemRetrieveReviewsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemRetrieveReviewsResponse>

        /**
         * Returns a raw HTTP response for `put
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/finals/{key}`, but is
         * otherwise the same as [ItemService.setFinal].
         */
        @MustBeClosed
        fun setFinal(
            key: String,
            params: ItemSetFinalParams,
        ): HttpResponseFor<ItemSetFinalResponse> = setFinal(key, params, RequestOptions.none())

        /** @see setFinal */
        @MustBeClosed
        fun setFinal(
            key: String,
            params: ItemSetFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemSetFinalResponse> =
            setFinal(params.toBuilder().key(key).build(), requestOptions)

        /** @see setFinal */
        @MustBeClosed
        fun setFinal(params: ItemSetFinalParams): HttpResponseFor<ItemSetFinalResponse> =
            setFinal(params, RequestOptions.none())

        /** @see setFinal */
        @MustBeClosed
        fun setFinal(
            params: ItemSetFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ItemSetFinalResponse>

        /**
         * Returns a raw HTTP response for `put
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/reviews/{key}`, but is
         * otherwise the same as [ItemService.setReview].
         */
        @MustBeClosed
        fun setReview(
            key: String,
            params: ItemSetReviewParams,
        ): HttpResponseFor<AnnotationQueueItemKeyReviews> =
            setReview(key, params, RequestOptions.none())

        /** @see setReview */
        @MustBeClosed
        fun setReview(
            key: String,
            params: ItemSetReviewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AnnotationQueueItemKeyReviews> =
            setReview(params.toBuilder().key(key).build(), requestOptions)

        /** @see setReview */
        @MustBeClosed
        fun setReview(params: ItemSetReviewParams): HttpResponseFor<AnnotationQueueItemKeyReviews> =
            setReview(params, RequestOptions.none())

        /** @see setReview */
        @MustBeClosed
        fun setReview(
            params: ItemSetReviewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AnnotationQueueItemKeyReviews>
    }
}
