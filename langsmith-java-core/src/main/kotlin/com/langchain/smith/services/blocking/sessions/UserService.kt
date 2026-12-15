// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking.sessions

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.sessions.users.EndUser
import com.langchain.smith.models.sessions.users.UserCreateParams
import com.langchain.smith.models.sessions.users.UserListPage
import com.langchain.smith.models.sessions.users.UserListParams
import com.langchain.smith.models.sessions.users.UserRetrieveParams
import com.langchain.smith.models.sessions.users.UserUpdateParams
import java.util.function.Consumer

interface UserService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserService

    /**
     * Stores a user of your application and its traits, such as `name` and `email`, for one tracing
     * project. `user_id` is the ID your runs send in `metadata.user_id`: 1 to 512 characters.
     * `traits` is an optional JSON object of at most 50 keys per request and 16384 bytes as stored,
     * with no null values; `name` and `email` must be strings. Creating a user that already exists
     * returns 409 and never changes the stored traits.
     */
    fun create(sessionId: String, params: UserCreateParams): EndUser =
        create(sessionId, params, RequestOptions.none())

    /** @see create */
    fun create(
        sessionId: String,
        params: UserCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EndUser = create(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see create */
    fun create(params: UserCreateParams): EndUser = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: UserCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EndUser

    /**
     * Returns one user of your application and its traits in a tracing project. URL-encode
     * `user_id` in the path, but send a `/` in it as is, not as `%2F`. A user ID with a `.` or `..`
     * part, `//`, or a leading `/` cannot be used in the path: proxies rewrite it to a different
     * path.
     */
    fun retrieve(userId: String, params: UserRetrieveParams): EndUser =
        retrieve(userId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        userId: String,
        params: UserRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EndUser = retrieve(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: UserRetrieveParams): EndUser = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: UserRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EndUser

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
    fun update(userId: String, params: UserUpdateParams): EndUser =
        update(userId, params, RequestOptions.none())

    /** @see update */
    fun update(
        userId: String,
        params: UserUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EndUser = update(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see update */
    fun update(params: UserUpdateParams): EndUser = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UserUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EndUser

    /**
     * Returns one page of the users of your application in a tracing project, most recently updated
     * first. `page_size` sets the number of users per page. To get the next page, pass the
     * response's `next_cursor` as `cursor` with the same other parameters; `next_cursor` is null on
     * the last page. `user_id_prefix` returns only users whose `user_id` starts with it, matched
     * literally and case-sensitively.
     */
    fun list(sessionId: String): UserListPage = list(sessionId, UserListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: UserListParams = UserListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserListPage = list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(sessionId: String, params: UserListParams = UserListParams.none()): UserListPage =
        list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: UserListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UserListPage

    /** @see list */
    fun list(params: UserListParams): UserListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(sessionId: String, requestOptions: RequestOptions): UserListPage =
        list(sessionId, UserListParams.none(), requestOptions)

    /** A view of [UserService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/v1/platform/sessions/{session_id}/users`, but
         * is otherwise the same as [UserService.create].
         */
        @MustBeClosed
        fun create(sessionId: String, params: UserCreateParams): HttpResponseFor<EndUser> =
            create(sessionId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            sessionId: String,
            params: UserCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EndUser> =
            create(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: UserCreateParams): HttpResponseFor<EndUser> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: UserCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EndUser>

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/platform/sessions/{session_id}/users/{user_id}`, but is otherwise the same as
         * [UserService.retrieve].
         */
        @MustBeClosed
        fun retrieve(userId: String, params: UserRetrieveParams): HttpResponseFor<EndUser> =
            retrieve(userId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            userId: String,
            params: UserRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EndUser> =
            retrieve(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: UserRetrieveParams): HttpResponseFor<EndUser> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: UserRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EndUser>

        /**
         * Returns a raw HTTP response for `patch
         * /api/v1/platform/sessions/{session_id}/users/{user_id}`, but is otherwise the same as
         * [UserService.update].
         */
        @MustBeClosed
        fun update(userId: String, params: UserUpdateParams): HttpResponseFor<EndUser> =
            update(userId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            userId: String,
            params: UserUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EndUser> =
            update(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: UserUpdateParams): HttpResponseFor<EndUser> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: UserUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EndUser>

        /**
         * Returns a raw HTTP response for `get /api/v1/platform/sessions/{session_id}/users`, but
         * is otherwise the same as [UserService.list].
         */
        @MustBeClosed
        fun list(sessionId: String): HttpResponseFor<UserListPage> =
            list(sessionId, UserListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: UserListParams = UserListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserListPage> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: UserListParams = UserListParams.none(),
        ): HttpResponseFor<UserListPage> = list(sessionId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: UserListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UserListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: UserListParams): HttpResponseFor<UserListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(sessionId: String, requestOptions: RequestOptions): HttpResponseFor<UserListPage> =
            list(sessionId, UserListParams.none(), requestOptions)
    }
}
