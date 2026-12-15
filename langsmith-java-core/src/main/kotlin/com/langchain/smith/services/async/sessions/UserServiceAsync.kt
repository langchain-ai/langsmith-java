// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.async.sessions

import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sessions.users.EndUser
import com.langchain.smith.models.sessions.users.UserCreateParams
import com.langchain.smith.models.sessions.users.UserListPageAsync
import com.langchain.smith.models.sessions.users.UserListParams
import com.langchain.smith.models.sessions.users.UserRetrieveParams
import com.langchain.smith.models.sessions.users.UserUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface UserServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync

    /**
     * Stores a user of your application and its traits, such as `name` and `email`, for one tracing
     * project. `user_id` is the ID your runs send in `metadata.user_id`: 1 to 512 characters.
     * `traits` is an optional JSON object of at most 50 keys per request and 16384 bytes as stored,
     * with no null values; `name` and `email` must be strings. Creating a user that already exists
     * returns 409 and never changes the stored traits.
     */
    fun create(sessionId: String, params: UserCreateParams): CompletableFuture<EndUser> =
        create(sessionId, params, RequestOptions.none())

    /** @see create */
    fun create(
        sessionId: String,
        params: UserCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EndUser> =
        create(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see create */
    fun create(params: UserCreateParams): CompletableFuture<EndUser> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: UserCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EndUser>

    /**
     * Returns one user of your application and its traits in a tracing project. URL-encode
     * `user_id` in the path, but send a `/` in it as is, not as `%2F`. A user ID with a `.` or `..`
     * part, `//`, or a leading `/` cannot be used in the path: proxies rewrite it to a different
     * path.
     */
    fun retrieve(userId: String, params: UserRetrieveParams): CompletableFuture<EndUser> =
        retrieve(userId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        userId: String,
        params: UserRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EndUser> =
        retrieve(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: UserRetrieveParams): CompletableFuture<EndUser> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: UserRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EndUser>

    /**
     * Merges `traits` into the stored traits of an existing user of your application in a tracing
     * project: keys you send overwrite stored values, keys you do not send are kept, and a key sent
     * as `null` is removed. `traits` is a JSON object of at most 50 keys per request; `name` and
     * `email` must be strings or null. The merged traits may be at most 16384 bytes as stored.
     * Every successful update sets `updated_at`. Updating a user that does not exist returns 404
     * and never creates it. Because the response includes the stored traits, the caller needs
     * permission to read runs as well as create them. URL-encode `user_id` in the path, but send a
     * `/` in it as is, not as `%2F`. A user ID with a `.` or `..` part, `//`, or a leading `/`
     * cannot be used in the path: proxies rewrite it to a different path.
     */
    fun update(userId: String, params: UserUpdateParams): CompletableFuture<EndUser> =
        update(userId, params, RequestOptions.none())

    /** @see update */
    fun update(
        userId: String,
        params: UserUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EndUser> =
        update(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see update */
    fun update(params: UserUpdateParams): CompletableFuture<EndUser> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UserUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EndUser>

    /**
     * Returns one page of the users of your application in a tracing project, most recently updated
     * first. `page_size` sets the number of users per page. To get the next page, pass the
     * response's `next_cursor` as `cursor` with the same other parameters; `next_cursor` is null on
     * the last page. `user_id_prefix` returns only users whose `user_id` starts with it, matched
     * literally and case-sensitively.
     */
    fun list(sessionId: String): CompletableFuture<UserListPageAsync> =
        list(sessionId, UserListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: UserListParams = UserListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserListPageAsync> =
        list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(
        sessionId: String,
        params: UserListParams = UserListParams.none(),
    ): CompletableFuture<UserListPageAsync> = list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: UserListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserListPageAsync>

    /** @see list */
    fun list(params: UserListParams): CompletableFuture<UserListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<UserListPageAsync> = list(sessionId, UserListParams.none(), requestOptions)

    /** A view of [UserServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/platform/sessions/{session_id}/users`, but
         * is otherwise the same as [UserServiceAsync.create].
         */
        fun create(
            sessionId: String,
            params: UserCreateParams,
        ): CompletableFuture<HttpResponseFor<EndUser>> =
            create(sessionId, params, RequestOptions.none())

        /** @see create */
        fun create(
            sessionId: String,
            params: UserCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EndUser>> =
            create(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see create */
        fun create(params: UserCreateParams): CompletableFuture<HttpResponseFor<EndUser>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: UserCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EndUser>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/sessions/{session_id}/users/{user_id}`, but is otherwise the same as
         * [UserServiceAsync.retrieve].
         */
        fun retrieve(
            userId: String,
            params: UserRetrieveParams,
        ): CompletableFuture<HttpResponseFor<EndUser>> =
            retrieve(userId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            userId: String,
            params: UserRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EndUser>> =
            retrieve(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(params: UserRetrieveParams): CompletableFuture<HttpResponseFor<EndUser>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: UserRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EndUser>>

        /**
         * Returns a raw HTTP response for `patch
         * /api/v1/platform/sessions/{session_id}/users/{user_id}`, but is otherwise the same as
         * [UserServiceAsync.update].
         */
        fun update(
            userId: String,
            params: UserUpdateParams,
        ): CompletableFuture<HttpResponseFor<EndUser>> =
            update(userId, params, RequestOptions.none())

        /** @see update */
        fun update(
            userId: String,
            params: UserUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EndUser>> =
            update(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see update */
        fun update(params: UserUpdateParams): CompletableFuture<HttpResponseFor<EndUser>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: UserUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EndUser>>

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/sessions/{session_id}/users`, but
         * is otherwise the same as [UserServiceAsync.list].
         */
        fun list(sessionId: String): CompletableFuture<HttpResponseFor<UserListPageAsync>> =
            list(sessionId, UserListParams.none())

        /** @see list */
        fun list(
            sessionId: String,
            params: UserListParams = UserListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserListPageAsync>> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        fun list(
            sessionId: String,
            params: UserListParams = UserListParams.none(),
        ): CompletableFuture<HttpResponseFor<UserListPageAsync>> =
            list(sessionId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: UserListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserListPageAsync>>

        /** @see list */
        fun list(params: UserListParams): CompletableFuture<HttpResponseFor<UserListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UserListPageAsync>> =
            list(sessionId, UserListParams.none(), requestOptions)
    }
}
