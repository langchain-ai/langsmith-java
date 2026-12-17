// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.langchain.smith.core.ClientOptions
import com.langchain.smith.core.RequestOptions
import com.langchain.smith.core.http.HttpResponseFor
import com.langchain.smith.models.evaluators.Evaluator
import com.langchain.smith.models.evaluators.EvaluatorCreateDecisionModelParams
import com.langchain.smith.models.evaluators.EvaluatorCreateRuleParams
import com.langchain.smith.models.evaluators.EvaluatorCreateTrajectoryModelParams
import com.langchain.smith.models.evaluators.EvaluatorListParams
import com.langchain.smith.models.evaluators.EvaluatorListV2Page
import com.langchain.smith.models.evaluators.EvaluatorListV2Params
import java.util.function.Consumer

interface EvaluatorService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EvaluatorService

    /**
     * List run rules. Supplied filters are combined; a rule must match all of them.
     *
     * Deprecated: use GET /api/v2/runs/rules, which returns cursor-paginated results.
     */
    @Deprecated(
        "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
    )
    fun list(): List<Evaluator> = list(EvaluatorListParams.none())

    /** @see list */
    @Deprecated(
        "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
    )
    fun list(
        params: EvaluatorListParams = EvaluatorListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<Evaluator>

    /** @see list */
    @Deprecated(
        "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
    )
    fun list(params: EvaluatorListParams = EvaluatorListParams.none()): List<Evaluator> =
        list(params, RequestOptions.none())

    /** @see list */
    @Deprecated(
        "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
    )
    fun list(requestOptions: RequestOptions): List<Evaluator> =
        list(EvaluatorListParams.none(), requestOptions)

    /**
     * Create a decision-model evaluator (Jev, SemIf or OpenAI Decisions) from its prompt and
     * questions, and attach it to a project or dataset. Each question's key becomes a feedback key.
     */
    fun createDecisionModel(params: EvaluatorCreateDecisionModelParams): Evaluator =
        createDecisionModel(params, RequestOptions.none())

    /** @see createDecisionModel */
    fun createDecisionModel(
        params: EvaluatorCreateDecisionModelParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Evaluator

    /**
     * Create a run rule (automation) on a tracing project or dataset.
     *
     * The rule picks runs by filter and sampling rate, then evaluates them, adds them to an
     * annotation queue or dataset, or sends them to webhooks. Set exactly one of session_id and
     * dataset_id. Requires the rules:create permission.
     */
    fun createRule(params: EvaluatorCreateRuleParams): Evaluator =
        createRule(params, RequestOptions.none())

    /** @see createRule */
    fun createRule(
        params: EvaluatorCreateRuleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Evaluator

    /**
     * Create a raven-1 trajectory model evaluator from its questions, and attach it to a project to
     * evaluate each thread's trajectory once the thread goes idle. Each question's key becomes a
     * feedback key. Requires an organization admin to turn on raven-1.
     */
    fun createTrajectoryModel(params: EvaluatorCreateTrajectoryModelParams): Evaluator =
        createTrajectoryModel(params, RequestOptions.none())

    /** @see createTrajectoryModel */
    fun createTrajectoryModel(
        params: EvaluatorCreateTrajectoryModelParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Evaluator

    /**
     * List workspace rules in descending updated_at and id order. Filters combine with AND. Pass
     * next_cursor unchanged with the same filters to continue; concurrent changes can affect later
     * pages.
     */
    fun listV2(): EvaluatorListV2Page = listV2(EvaluatorListV2Params.none())

    /** @see listV2 */
    fun listV2(
        params: EvaluatorListV2Params = EvaluatorListV2Params.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EvaluatorListV2Page

    /** @see listV2 */
    fun listV2(params: EvaluatorListV2Params = EvaluatorListV2Params.none()): EvaluatorListV2Page =
        listV2(params, RequestOptions.none())

    /** @see listV2 */
    fun listV2(requestOptions: RequestOptions): EvaluatorListV2Page =
        listV2(EvaluatorListV2Params.none(), requestOptions)

    /** A view of [EvaluatorService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): EvaluatorService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v1/runs/rules`, but is otherwise the same as
         * [EvaluatorService.list].
         */
        @Deprecated(
            "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
        )
        @MustBeClosed
        fun list(): HttpResponseFor<List<Evaluator>> = list(EvaluatorListParams.none())

        /** @see list */
        @Deprecated(
            "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
        )
        @MustBeClosed
        fun list(
            params: EvaluatorListParams = EvaluatorListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<Evaluator>>

        /** @see list */
        @Deprecated(
            "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
        )
        @MustBeClosed
        fun list(
            params: EvaluatorListParams = EvaluatorListParams.none()
        ): HttpResponseFor<List<Evaluator>> = list(params, RequestOptions.none())

        /** @see list */
        @Deprecated(
            "Use listV2 instead, which calls GET /api/v2/runs/rules and returns cursor-paginated results. Will be removed on Apr 1, 2027."
        )
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<List<Evaluator>> =
            list(EvaluatorListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/v1/runs/rules/decision-models`, but is
         * otherwise the same as [EvaluatorService.createDecisionModel].
         */
        @MustBeClosed
        fun createDecisionModel(
            params: EvaluatorCreateDecisionModelParams
        ): HttpResponseFor<Evaluator> = createDecisionModel(params, RequestOptions.none())

        /** @see createDecisionModel */
        @MustBeClosed
        fun createDecisionModel(
            params: EvaluatorCreateDecisionModelParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Evaluator>

        /**
         * Returns a raw HTTP response for `post /api/v1/runs/rules`, but is otherwise the same as
         * [EvaluatorService.createRule].
         */
        @MustBeClosed
        fun createRule(params: EvaluatorCreateRuleParams): HttpResponseFor<Evaluator> =
            createRule(params, RequestOptions.none())

        /** @see createRule */
        @MustBeClosed
        fun createRule(
            params: EvaluatorCreateRuleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Evaluator>

        /**
         * Returns a raw HTTP response for `post /api/v1/runs/rules/trajectory-models`, but is
         * otherwise the same as [EvaluatorService.createTrajectoryModel].
         */
        @MustBeClosed
        fun createTrajectoryModel(
            params: EvaluatorCreateTrajectoryModelParams
        ): HttpResponseFor<Evaluator> = createTrajectoryModel(params, RequestOptions.none())

        /** @see createTrajectoryModel */
        @MustBeClosed
        fun createTrajectoryModel(
            params: EvaluatorCreateTrajectoryModelParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Evaluator>

        /**
         * Returns a raw HTTP response for `get /api/v2/runs/rules`, but is otherwise the same as
         * [EvaluatorService.listV2].
         */
        @MustBeClosed
        fun listV2(): HttpResponseFor<EvaluatorListV2Page> = listV2(EvaluatorListV2Params.none())

        /** @see listV2 */
        @MustBeClosed
        fun listV2(
            params: EvaluatorListV2Params = EvaluatorListV2Params.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EvaluatorListV2Page>

        /** @see listV2 */
        @MustBeClosed
        fun listV2(
            params: EvaluatorListV2Params = EvaluatorListV2Params.none()
        ): HttpResponseFor<EvaluatorListV2Page> = listV2(params, RequestOptions.none())

        /** @see listV2 */
        @MustBeClosed
        fun listV2(requestOptions: RequestOptions): HttpResponseFor<EvaluatorListV2Page> =
            listV2(EvaluatorListV2Params.none(), requestOptions)
    }
}
