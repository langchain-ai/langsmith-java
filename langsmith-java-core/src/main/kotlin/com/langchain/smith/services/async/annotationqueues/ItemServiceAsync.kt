// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.annotationqueues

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
import com.langchain.smith.models.annotationqueues.items.ItemListPageAsync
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
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ItemServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ItemServiceAsync

    /**
     * Add RUN or THREAD items to a single annotation queue. RUN items require run_id unless they
     * are created from a suggested example. THREAD items require thread_id and project_id.
     */
    fun create(queueId: String): CompletableFuture<ItemCreateResponse> =
        create(queueId, ItemCreateParams.none())

    /** @see create */
    fun create(
        queueId: String,
        params: ItemCreateParams = ItemCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemCreateResponse> =
        create(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see create */
    fun create(
        queueId: String,
        params: ItemCreateParams = ItemCreateParams.none(),
    ): CompletableFuture<ItemCreateResponse> = create(queueId, params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ItemCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemCreateResponse>

    /** @see create */
    fun create(params: ItemCreateParams): CompletableFuture<ItemCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        queueId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ItemCreateResponse> =
        create(queueId, ItemCreateParams.none(), requestOptions)

    /**
     * Partially update mutable timestamps (added_at, last_reviewed_time) for a RUN or THREAD
     * annotation queue item. Omit a field, or pass JSON null, to leave it unchanged.
     */
    fun update(itemId: String, params: ItemUpdateParams): CompletableFuture<ItemUpdateResponse> =
        update(itemId, params, RequestOptions.none())

    /** @see update */
    fun update(
        itemId: String,
        params: ItemUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemUpdateResponse> =
        update(params.toBuilder().itemId(itemId).build(), requestOptions)

    /** @see update */
    fun update(params: ItemUpdateParams): CompletableFuture<ItemUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: ItemUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemUpdateResponse>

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
    fun list(queueId: String, params: ItemListParams): CompletableFuture<ItemListPageAsync> =
        list(queueId, params, RequestOptions.none())

    /** @see list */
    fun list(
        queueId: String,
        params: ItemListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemListPageAsync> =
        list(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see list */
    fun list(params: ItemListParams): CompletableFuture<ItemListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ItemListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemListPageAsync>

    /**
     * Remove the final for one rubric key. The key's answer goes back to the reviewers' majority,
     * or null when they disagreed. Clearing a key that has no final succeeds. Also deletes the
     * item's {key}.final feedback.
     */
    fun clearFinal(key: String, params: ItemClearFinalParams): CompletableFuture<Void?> =
        clearFinal(key, params, RequestOptions.none())

    /** @see clearFinal */
    fun clearFinal(
        key: String,
        params: ItemClearFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = clearFinal(params.toBuilder().key(key).build(), requestOptions)

    /** @see clearFinal */
    fun clearFinal(params: ItemClearFinalParams): CompletableFuture<Void?> =
        clearFinal(params, RequestOptions.none())

    /** @see clearFinal */
    fun clearFinal(
        params: ItemClearFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * Log the caller's reviewer status for a RUN or THREAD annotation queue item. A null status
     * re-shows the item for this reviewer. `is_archived` in the response is true when this status
     * closed the item. Service accounts are not reviewers. A service account's `completed` closes
     * the item only in a queue with 1 review per item and no assigned reviewers. In every other
     * queue, only people's completions count, and a service account's `completed` returns 409 and
     * records nothing.
     */
    fun createStatus(queueItemId: String): CompletableFuture<ItemCreateStatusResponse> =
        createStatus(queueItemId, ItemCreateStatusParams.none())

    /** @see createStatus */
    fun createStatus(
        queueItemId: String,
        params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemCreateStatusResponse> =
        createStatus(params.toBuilder().queueItemId(queueItemId).build(), requestOptions)

    /** @see createStatus */
    fun createStatus(
        queueItemId: String,
        params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
    ): CompletableFuture<ItemCreateStatusResponse> =
        createStatus(queueItemId, params, RequestOptions.none())

    /** @see createStatus */
    fun createStatus(
        params: ItemCreateStatusParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemCreateStatusResponse>

    /** @see createStatus */
    fun createStatus(params: ItemCreateStatusParams): CompletableFuture<ItemCreateStatusResponse> =
        createStatus(params, RequestOptions.none())

    /** @see createStatus */
    fun createStatus(
        queueItemId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ItemCreateStatusResponse> =
        createStatus(queueItemId, ItemCreateStatusParams.none(), requestOptions)

    /**
     * Remove RUN or THREAD items from a single annotation queue by item ID, or remove RUN items by
     * run ID. Provide item_ids or run_ids, not both. Both active and completed items can be
     * removed. With run_ids, every item of each run is removed.
     */
    fun deleteAll(queueId: String): CompletableFuture<ItemDeleteAllResponse> =
        deleteAll(queueId, ItemDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        queueId: String,
        params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemDeleteAllResponse> =
        deleteAll(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see deleteAll */
    fun deleteAll(
        queueId: String,
        params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
    ): CompletableFuture<ItemDeleteAllResponse> = deleteAll(queueId, params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(
        params: ItemDeleteAllParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemDeleteAllResponse>

    /** @see deleteAll */
    fun deleteAll(params: ItemDeleteAllParams): CompletableFuture<ItemDeleteAllResponse> =
        deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(
        queueId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ItemDeleteAllResponse> =
        deleteAll(queueId, ItemDeleteAllParams.none(), requestOptions)

    /**
     * Returns the number of annotation queue items in one status bucket. The two time windows are
     * independent: start_time/end_time bound when an item was archived,
     * min_start_time/max_start_time bound when its trace ran. Items with no trace start time are
     * excluded when either of the latter is set.
     */
    fun retrieveCount(
        queueId: String,
        params: ItemRetrieveCountParams,
    ): CompletableFuture<ItemRetrieveCountResponse> =
        retrieveCount(queueId, params, RequestOptions.none())

    /** @see retrieveCount */
    fun retrieveCount(
        queueId: String,
        params: ItemRetrieveCountParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemRetrieveCountResponse> =
        retrieveCount(params.toBuilder().queueId(queueId).build(), requestOptions)

    /** @see retrieveCount */
    fun retrieveCount(
        params: ItemRetrieveCountParams
    ): CompletableFuture<ItemRetrieveCountResponse> = retrieveCount(params, RequestOptions.none())

    /** @see retrieveCount */
    fun retrieveCount(
        params: ItemRetrieveCountParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemRetrieveCountResponse>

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
    ): CompletableFuture<ItemRetrievePlacementResponse> =
        retrievePlacement(itemId, params, RequestOptions.none())

    /** @see retrievePlacement */
    fun retrievePlacement(
        itemId: String,
        params: ItemRetrievePlacementParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemRetrievePlacementResponse> =
        retrievePlacement(params.toBuilder().itemId(itemId).build(), requestOptions)

    /** @see retrievePlacement */
    fun retrievePlacement(
        params: ItemRetrievePlacementParams
    ): CompletableFuture<ItemRetrievePlacementResponse> =
        retrievePlacement(params, RequestOptions.none())

    /** @see retrievePlacement */
    fun retrievePlacement(
        params: ItemRetrievePlacementParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemRetrievePlacementResponse>

    /**
     * For each rubric key: whether the reviewers agreed, the final if one is set, and each
     * reviewer's answer. Reviewers are listed in the order they completed the item. Their name and
     * email are empty when the caller cannot see other workspace members. Returns 404 unless the
     * item is completed.
     */
    fun retrieveReviews(
        itemId: String,
        params: ItemRetrieveReviewsParams,
    ): CompletableFuture<ItemRetrieveReviewsResponse> =
        retrieveReviews(itemId, params, RequestOptions.none())

    /** @see retrieveReviews */
    fun retrieveReviews(
        itemId: String,
        params: ItemRetrieveReviewsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemRetrieveReviewsResponse> =
        retrieveReviews(params.toBuilder().itemId(itemId).build(), requestOptions)

    /** @see retrieveReviews */
    fun retrieveReviews(
        params: ItemRetrieveReviewsParams
    ): CompletableFuture<ItemRetrieveReviewsResponse> =
        retrieveReviews(params, RequestOptions.none())

    /** @see retrieveReviews */
    fun retrieveReviews(
        params: ItemRetrieveReviewsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemRetrieveReviewsResponse>

    /**
     * Set the answer downstream uses for one rubric key when the item's reviewers disagreed. A key
     * that already has a final can be changed even after reviewers come to agree. Multi-select keys
     * take a list of category labels in values. final_set_by is empty for API key callers. The
     * final is also saved as feedback with the key {key}.final, on the item's run or its thread's
     * latest run.
     */
    fun setFinal(key: String, params: ItemSetFinalParams): CompletableFuture<ItemSetFinalResponse> =
        setFinal(key, params, RequestOptions.none())

    /** @see setFinal */
    fun setFinal(
        key: String,
        params: ItemSetFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemSetFinalResponse> =
        setFinal(params.toBuilder().key(key).build(), requestOptions)

    /** @see setFinal */
    fun setFinal(params: ItemSetFinalParams): CompletableFuture<ItemSetFinalResponse> =
        setFinal(params, RequestOptions.none())

    /** @see setFinal */
    fun setFinal(
        params: ItemSetFinalParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ItemSetFinalResponse>

    /**
     * Replace your own answer on one rubric key and update the item's agreement. Only a reviewer
     * who completed the item can edit their answer. Multi-select keys take a list of category
     * labels in values; free-text keys take text in value. An empty body clears your answer.
     */
    fun setReview(
        key: String,
        params: ItemSetReviewParams,
    ): CompletableFuture<AnnotationQueueItemKeyReviews> =
        setReview(key, params, RequestOptions.none())

    /** @see setReview */
    fun setReview(
        key: String,
        params: ItemSetReviewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AnnotationQueueItemKeyReviews> =
        setReview(params.toBuilder().key(key).build(), requestOptions)

    /** @see setReview */
    fun setReview(params: ItemSetReviewParams): CompletableFuture<AnnotationQueueItemKeyReviews> =
        setReview(params, RequestOptions.none())

    /** @see setReview */
    fun setReview(
        params: ItemSetReviewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AnnotationQueueItemKeyReviews>

    /** A view of [ItemServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ItemServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/{queue_id}/items`, but is otherwise the same as
         * [ItemServiceAsync.create].
         */
        fun create(queueId: String): CompletableFuture<HttpResponseFor<ItemCreateResponse>> =
            create(queueId, ItemCreateParams.none())

        /** @see create */
        fun create(
            queueId: String,
            params: ItemCreateParams = ItemCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemCreateResponse>> =
            create(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see create */
        fun create(
            queueId: String,
            params: ItemCreateParams = ItemCreateParams.none(),
        ): CompletableFuture<HttpResponseFor<ItemCreateResponse>> =
            create(queueId, params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ItemCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemCreateResponse>>

        /** @see create */
        fun create(
            params: ItemCreateParams
        ): CompletableFuture<HttpResponseFor<ItemCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            queueId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ItemCreateResponse>> =
            create(queueId, ItemCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}`, but is otherwise the same
         * as [ItemServiceAsync.update].
         */
        fun update(
            itemId: String,
            params: ItemUpdateParams,
        ): CompletableFuture<HttpResponseFor<ItemUpdateResponse>> =
            update(itemId, params, RequestOptions.none())

        /** @see update */
        fun update(
            itemId: String,
            params: ItemUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemUpdateResponse>> =
            update(params.toBuilder().itemId(itemId).build(), requestOptions)

        /** @see update */
        fun update(
            params: ItemUpdateParams
        ): CompletableFuture<HttpResponseFor<ItemUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: ItemUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemUpdateResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items`, but is otherwise the same as
         * [ItemServiceAsync.list].
         */
        fun list(
            queueId: String,
            params: ItemListParams,
        ): CompletableFuture<HttpResponseFor<ItemListPageAsync>> =
            list(queueId, params, RequestOptions.none())

        /** @see list */
        fun list(
            queueId: String,
            params: ItemListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemListPageAsync>> =
            list(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see list */
        fun list(params: ItemListParams): CompletableFuture<HttpResponseFor<ItemListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: ItemListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemListPageAsync>>

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/finals/{key}`, but is
         * otherwise the same as [ItemServiceAsync.clearFinal].
         */
        fun clearFinal(key: String, params: ItemClearFinalParams): CompletableFuture<HttpResponse> =
            clearFinal(key, params, RequestOptions.none())

        /** @see clearFinal */
        fun clearFinal(
            key: String,
            params: ItemClearFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            clearFinal(params.toBuilder().key(key).build(), requestOptions)

        /** @see clearFinal */
        fun clearFinal(params: ItemClearFinalParams): CompletableFuture<HttpResponse> =
            clearFinal(params, RequestOptions.none())

        /** @see clearFinal */
        fun clearFinal(
            params: ItemClearFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/items/{queue_item_id}/status`, but is otherwise the
         * same as [ItemServiceAsync.createStatus].
         */
        fun createStatus(
            queueItemId: String
        ): CompletableFuture<HttpResponseFor<ItemCreateStatusResponse>> =
            createStatus(queueItemId, ItemCreateStatusParams.none())

        /** @see createStatus */
        fun createStatus(
            queueItemId: String,
            params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemCreateStatusResponse>> =
            createStatus(params.toBuilder().queueItemId(queueItemId).build(), requestOptions)

        /** @see createStatus */
        fun createStatus(
            queueItemId: String,
            params: ItemCreateStatusParams = ItemCreateStatusParams.none(),
        ): CompletableFuture<HttpResponseFor<ItemCreateStatusResponse>> =
            createStatus(queueItemId, params, RequestOptions.none())

        /** @see createStatus */
        fun createStatus(
            params: ItemCreateStatusParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemCreateStatusResponse>>

        /** @see createStatus */
        fun createStatus(
            params: ItemCreateStatusParams
        ): CompletableFuture<HttpResponseFor<ItemCreateStatusResponse>> =
            createStatus(params, RequestOptions.none())

        /** @see createStatus */
        fun createStatus(
            queueItemId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ItemCreateStatusResponse>> =
            createStatus(queueItemId, ItemCreateStatusParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /api/v1/platform/annotation-queues/{queue_id}/items/delete`, but is otherwise the same as
         * [ItemServiceAsync.deleteAll].
         */
        fun deleteAll(queueId: String): CompletableFuture<HttpResponseFor<ItemDeleteAllResponse>> =
            deleteAll(queueId, ItemDeleteAllParams.none())

        /** @see deleteAll */
        fun deleteAll(
            queueId: String,
            params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemDeleteAllResponse>> =
            deleteAll(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see deleteAll */
        fun deleteAll(
            queueId: String,
            params: ItemDeleteAllParams = ItemDeleteAllParams.none(),
        ): CompletableFuture<HttpResponseFor<ItemDeleteAllResponse>> =
            deleteAll(queueId, params, RequestOptions.none())

        /** @see deleteAll */
        fun deleteAll(
            params: ItemDeleteAllParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemDeleteAllResponse>>

        /** @see deleteAll */
        fun deleteAll(
            params: ItemDeleteAllParams
        ): CompletableFuture<HttpResponseFor<ItemDeleteAllResponse>> =
            deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        fun deleteAll(
            queueId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ItemDeleteAllResponse>> =
            deleteAll(queueId, ItemDeleteAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items/count`, but is otherwise the same as
         * [ItemServiceAsync.retrieveCount].
         */
        fun retrieveCount(
            queueId: String,
            params: ItemRetrieveCountParams,
        ): CompletableFuture<HttpResponseFor<ItemRetrieveCountResponse>> =
            retrieveCount(queueId, params, RequestOptions.none())

        /** @see retrieveCount */
        fun retrieveCount(
            queueId: String,
            params: ItemRetrieveCountParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemRetrieveCountResponse>> =
            retrieveCount(params.toBuilder().queueId(queueId).build(), requestOptions)

        /** @see retrieveCount */
        fun retrieveCount(
            params: ItemRetrieveCountParams
        ): CompletableFuture<HttpResponseFor<ItemRetrieveCountResponse>> =
            retrieveCount(params, RequestOptions.none())

        /** @see retrieveCount */
        fun retrieveCount(
            params: ItemRetrieveCountParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemRetrieveCountResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/placement`, but is
         * otherwise the same as [ItemServiceAsync.retrievePlacement].
         */
        fun retrievePlacement(
            itemId: String,
            params: ItemRetrievePlacementParams,
        ): CompletableFuture<HttpResponseFor<ItemRetrievePlacementResponse>> =
            retrievePlacement(itemId, params, RequestOptions.none())

        /** @see retrievePlacement */
        fun retrievePlacement(
            itemId: String,
            params: ItemRetrievePlacementParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemRetrievePlacementResponse>> =
            retrievePlacement(params.toBuilder().itemId(itemId).build(), requestOptions)

        /** @see retrievePlacement */
        fun retrievePlacement(
            params: ItemRetrievePlacementParams
        ): CompletableFuture<HttpResponseFor<ItemRetrievePlacementResponse>> =
            retrievePlacement(params, RequestOptions.none())

        /** @see retrievePlacement */
        fun retrievePlacement(
            params: ItemRetrievePlacementParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemRetrievePlacementResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/reviews`, but is otherwise
         * the same as [ItemServiceAsync.retrieveReviews].
         */
        fun retrieveReviews(
            itemId: String,
            params: ItemRetrieveReviewsParams,
        ): CompletableFuture<HttpResponseFor<ItemRetrieveReviewsResponse>> =
            retrieveReviews(itemId, params, RequestOptions.none())

        /** @see retrieveReviews */
        fun retrieveReviews(
            itemId: String,
            params: ItemRetrieveReviewsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemRetrieveReviewsResponse>> =
            retrieveReviews(params.toBuilder().itemId(itemId).build(), requestOptions)

        /** @see retrieveReviews */
        fun retrieveReviews(
            params: ItemRetrieveReviewsParams
        ): CompletableFuture<HttpResponseFor<ItemRetrieveReviewsResponse>> =
            retrieveReviews(params, RequestOptions.none())

        /** @see retrieveReviews */
        fun retrieveReviews(
            params: ItemRetrieveReviewsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemRetrieveReviewsResponse>>

        /**
         * Returns a raw HTTP response for `put
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/finals/{key}`, but is
         * otherwise the same as [ItemServiceAsync.setFinal].
         */
        fun setFinal(
            key: String,
            params: ItemSetFinalParams,
        ): CompletableFuture<HttpResponseFor<ItemSetFinalResponse>> =
            setFinal(key, params, RequestOptions.none())

        /** @see setFinal */
        fun setFinal(
            key: String,
            params: ItemSetFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemSetFinalResponse>> =
            setFinal(params.toBuilder().key(key).build(), requestOptions)

        /** @see setFinal */
        fun setFinal(
            params: ItemSetFinalParams
        ): CompletableFuture<HttpResponseFor<ItemSetFinalResponse>> =
            setFinal(params, RequestOptions.none())

        /** @see setFinal */
        fun setFinal(
            params: ItemSetFinalParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ItemSetFinalResponse>>

        /**
         * Returns a raw HTTP response for `put
         * /api/v1/platform/annotation-queues/{queue_id}/items/{item_id}/reviews/{key}`, but is
         * otherwise the same as [ItemServiceAsync.setReview].
         */
        fun setReview(
            key: String,
            params: ItemSetReviewParams,
        ): CompletableFuture<HttpResponseFor<AnnotationQueueItemKeyReviews>> =
            setReview(key, params, RequestOptions.none())

        /** @see setReview */
        fun setReview(
            key: String,
            params: ItemSetReviewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AnnotationQueueItemKeyReviews>> =
            setReview(params.toBuilder().key(key).build(), requestOptions)

        /** @see setReview */
        fun setReview(
            params: ItemSetReviewParams
        ): CompletableFuture<HttpResponseFor<AnnotationQueueItemKeyReviews>> =
            setReview(params, RequestOptions.none())

        /** @see setReview */
        fun setReview(
            params: ItemSetReviewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AnnotationQueueItemKeyReviews>>
    }
}
