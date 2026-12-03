// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.models.organizations.users

import ai.llamaindex.llamacloudadmin.core.jsonMapper
import ai.llamaindex.llamacloudadmin.models.projects.Project
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UserQueryProjectsPageResponseTest {

    @Test
    fun create() {
        val userQueryProjectsPageResponse =
            UserQueryProjectsPageResponse.builder()
                .addItem(
                    Project.builder()
                        .id("id")
                        .name("name")
                        .organizationId("organization_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .externalId("external_id")
                        .isDefault(true)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .nextPageToken("next_page_token")
                .totalSize(0L)
                .build()

        assertThat(userQueryProjectsPageResponse.items())
            .containsExactly(
                Project.builder()
                    .id("id")
                    .name("name")
                    .organizationId("organization_id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .externalId("external_id")
                    .isDefault(true)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(userQueryProjectsPageResponse.nextPageToken()).contains("next_page_token")
        assertThat(userQueryProjectsPageResponse.totalSize()).contains(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val userQueryProjectsPageResponse =
            UserQueryProjectsPageResponse.builder()
                .addItem(
                    Project.builder()
                        .id("id")
                        .name("name")
                        .organizationId("organization_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .externalId("external_id")
                        .isDefault(true)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .nextPageToken("next_page_token")
                .totalSize(0L)
                .build()

        val roundtrippedUserQueryProjectsPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(userQueryProjectsPageResponse),
                jacksonTypeRef<UserQueryProjectsPageResponse>(),
            )

        assertThat(roundtrippedUserQueryProjectsPageResponse)
            .isEqualTo(userQueryProjectsPageResponse)
    }
}
