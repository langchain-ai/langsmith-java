// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.sql

import com.langchain.smith.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SqlQueryParamsTest {

    @Test
    fun create() {
        SqlQueryParams.builder()
            .schemaOnly(true)
            .addProjectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .query("query")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SqlQueryParams.builder()
                .schemaOnly(true)
                .addProjectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .query("query")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("schema_only", "true").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            SqlQueryParams.builder()
                .addProjectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .query("query")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
            SqlQueryParams.builder()
                .schemaOnly(true)
                .addProjectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .query("query")
                .build()

        val body = params._body()

        assertThat(body.projectIds()).containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.query()).isEqualTo("query")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SqlQueryParams.builder()
                .addProjectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .query("query")
                .build()

        val body = params._body()

        assertThat(body.projectIds()).containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.query()).isEqualTo("query")
    }
}
