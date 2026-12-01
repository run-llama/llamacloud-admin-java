// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.services.blocking.organizations

import ai.llamaindex.llamacloudadmin.client.okhttp.LlamaCloudAdminOkHttpClient
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserAddParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserAddToProjectParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserAssignRoleParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserDeleteParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserListProjectsParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserQueryProjectsParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserRemoveFromProjectParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserSetAccessParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class UserServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        userService.delete(
            UserDeleteParams.builder()
                .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .memberUserId("member_user_id")
                .addBody("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()
        )
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun add() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val organizationMembers =
            userService.add(
                UserAddParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addBody(
                        UserAddParams.Body.builder()
                            .addProjectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .email("dev@stainless.com")
                            .role(UserAddParams.Body.Role.VIEWER_V2)
                            .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .userId("user_id")
                            .build()
                    )
                    .build()
            )

        organizationMembers.forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun addToProject() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val response =
            userService.addToProject(
                UserAddToProjectParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .userId("user_id")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun assignRole() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val userOrganizationRole =
            userService.assignRole(
                UserAssignRoleParams.builder()
                    .pathOrganizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .bodyOrganizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .userId("user_id")
                    .addProjectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        userOrganizationRole.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listMembers() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val organizationMembers = userService.listMembers("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        organizationMembers.forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun listProjects() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val response =
            userService.listProjects(
                UserListProjectsParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .userId("user_id")
                    .build()
            )

        response.forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun queryProjects() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val page =
            userService.queryProjects(
                UserQueryProjectsParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .userId("user_id")
                    .build()
            )

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun removeFromProject() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val response =
            userService.removeFromProject(
                UserRemoveFromProjectParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .userId("user_id")
                    .projectId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun setAccess() {
        val client = LlamaCloudAdminOkHttpClient.builder().apiKey("My API Key").build()
        val userService = client.organizations().users()

        val memberAccess =
            userService.setAccess(
                UserSetAccessParams.builder()
                    .organizationId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .userId("user_id")
                    .organizationRole(UserSetAccessParams.OrganizationRole.VIEWER_V2)
                    .addProjectRole(
                        UserSetAccessParams.ProjectRole.builder()
                            .projectId("9b1f2c3d-4e5f-4a6b-8c7d-0e1f2a3b4c5d")
                            .role(UserSetAccessParams.ProjectRole.Role.ADMIN)
                            .build()
                    )
                    .build()
            )

        memberAccess.validate()
    }
}
