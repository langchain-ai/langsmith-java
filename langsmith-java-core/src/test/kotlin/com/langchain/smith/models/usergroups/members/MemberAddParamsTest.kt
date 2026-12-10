// File generated from our OpenAPI spec by Stainless.

package com.langchain.smith.models.usergroups.members

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MemberAddParamsTest {

    @Test
    fun create() {
        MemberAddParams.builder()
            .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .addIdentityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            MemberAddParams.builder()
                .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addIdentityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            MemberAddParams.builder()
                .userGroupId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addIdentityId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val body = params._body()

        assertThat(body.identityIds()).containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
    }
}
