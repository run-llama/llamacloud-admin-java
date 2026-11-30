// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.models.organizations.users

import ai.llamaindex.llamacloudadmin.core.jsonMapper
import ai.llamaindex.llamacloudadmin.models.organizations.grants.Grant
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserSetAccessResponseTest {

    @Test
    fun create() {
        val userSetAccessResponse =
            UserSetAccessResponse.builder()
                .addGrant(
                    Grant.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .invitePrincipal("email")
                        .role(Grant.Role.ADMIN)
                        .organizationScope("organization_id")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .userId("user_id")
                .build()

        assertThat(userSetAccessResponse.grants())
            .containsExactly(
                Grant.builder()
                    .id("id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .invitePrincipal("email")
                    .role(Grant.Role.ADMIN)
                    .organizationScope("organization_id")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(userSetAccessResponse.userId()).isEqualTo("user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userSetAccessResponse =
            UserSetAccessResponse.builder()
                .addGrant(
                    Grant.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .invitePrincipal("email")
                        .role(Grant.Role.ADMIN)
                        .organizationScope("organization_id")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .userId("user_id")
                .build()

        val roundtrippedUserSetAccessResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userSetAccessResponse),
                jacksonTypeRef<UserSetAccessResponse>(),
            )

        assertThat(roundtrippedUserSetAccessResponse).isEqualTo(userSetAccessResponse)
    }
}
