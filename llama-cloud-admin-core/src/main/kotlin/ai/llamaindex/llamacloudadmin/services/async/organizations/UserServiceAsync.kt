// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.services.async.organizations

import ai.llamaindex.llamacloudadmin.core.ClientOptions
import ai.llamaindex.llamacloudadmin.core.RequestOptions
import ai.llamaindex.llamacloudadmin.core.http.HttpResponse
import ai.llamaindex.llamacloudadmin.core.http.HttpResponseFor
import ai.llamaindex.llamacloudadmin.models.organizations.OrganizationMember
import ai.llamaindex.llamacloudadmin.models.organizations.UserOrganizationRole
import ai.llamaindex.llamacloudadmin.models.organizations.users.MemberAccess
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserAddParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserAddToProjectParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserAddToProjectResponse
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserAssignRoleParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserDeleteParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserListMembersParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserListProjectsParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserListProjectsResponse
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserQueryProjectsPageAsync
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserQueryProjectsParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserRemoveFromProjectParams
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserRemoveFromProjectResponse
import ai.llamaindex.llamacloudadmin.models.organizations.users.UserSetAccessParams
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

    /** Remove users from an organization. */
    fun delete(memberUserId: String, params: UserDeleteParams): CompletableFuture<Void?> =
        delete(memberUserId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        memberUserId: String,
        params: UserDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().memberUserId(memberUserId).build(), requestOptions)

    /** @see delete */
    fun delete(params: UserDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: UserDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** Add a user to an organization. */
    fun add(
        organizationId: String,
        params: UserAddParams,
    ): CompletableFuture<List<OrganizationMember>> =
        add(organizationId, params, RequestOptions.none())

    /** @see add */
    fun add(
        organizationId: String,
        params: UserAddParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<OrganizationMember>> =
        add(params.toBuilder().organizationId(organizationId).build(), requestOptions)

    /** @see add */
    fun add(params: UserAddParams): CompletableFuture<List<OrganizationMember>> =
        add(params, RequestOptions.none())

    /** @see add */
    fun add(
        params: UserAddParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<OrganizationMember>>

    /**
     * Add a user to a project.
     *
     * Deprecated: grant the member a project role with `POST
     * /api/v2/organizations/{organization_id}/grants`, which takes the role explicitly. It returns
     * 409 when they already hold a role on the project (change that grant with `PUT
     * …/grants/{grant_id}`), 404 for someone not yet in the organization (add them first), and 400
     * for your own access.
     */
    @Deprecated(
        "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
    )
    fun addToProject(
        userId: String,
        params: UserAddToProjectParams,
    ): CompletableFuture<UserAddToProjectResponse> =
        addToProject(userId, params, RequestOptions.none())

    /** @see addToProject */
    @Deprecated(
        "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
    )
    fun addToProject(
        userId: String,
        params: UserAddToProjectParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserAddToProjectResponse> =
        addToProject(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see addToProject */
    @Deprecated(
        "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
    )
    fun addToProject(params: UserAddToProjectParams): CompletableFuture<UserAddToProjectResponse> =
        addToProject(params, RequestOptions.none())

    /** @see addToProject */
    @Deprecated(
        "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
    )
    fun addToProject(
        params: UserAddToProjectParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserAddToProjectResponse>

    /**
     * Assign a role to a user in an organization, optionally limited to some of its projects.
     *
     * Deprecated: to change one role, use `PUT
     * /api/v2/organizations/{organization_id}/grants/{grant_id}` (or `POST …/grants` on a scope
     * where they hold no role). To set everything a member holds, use `PUT
     * …/users/{user_id}/access`, which replaces their project roles too, where this route with no
     * `project_ids` kept them. Both take only `admin` and `viewer_v2`, and return 404 for someone
     * with no access to the organization yet (add them first).
     */
    @Deprecated(
        "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
    )
    fun assignRole(
        pathOrganizationId: String,
        params: UserAssignRoleParams,
    ): CompletableFuture<UserOrganizationRole> =
        assignRole(pathOrganizationId, params, RequestOptions.none())

    /** @see assignRole */
    @Deprecated(
        "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
    )
    fun assignRole(
        pathOrganizationId: String,
        params: UserAssignRoleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserOrganizationRole> =
        assignRole(
            params.toBuilder().pathOrganizationId(pathOrganizationId).build(),
            requestOptions,
        )

    /** @see assignRole */
    @Deprecated(
        "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
    )
    fun assignRole(params: UserAssignRoleParams): CompletableFuture<UserOrganizationRole> =
        assignRole(params, RequestOptions.none())

    /** @see assignRole */
    @Deprecated(
        "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
    )
    fun assignRole(
        params: UserAssignRoleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserOrganizationRole>

    /**
     * Get all users in an organization. Requires a role on the organization, and rejects
     * project-scoped API keys.
     *
     * Deprecated: use `GET /api/v2/organizations/{organization_id}/users`, which is paginated. This
     * one collapses grants to members in memory after reading up to 10,000 of them, so a large
     * organization silently loses members.
     */
    @Deprecated("deprecated")
    fun listMembers(organizationId: String): CompletableFuture<List<OrganizationMember>> =
        listMembers(organizationId, UserListMembersParams.none())

    /** @see listMembers */
    @Deprecated("deprecated")
    fun listMembers(
        organizationId: String,
        params: UserListMembersParams = UserListMembersParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<OrganizationMember>> =
        listMembers(params.toBuilder().organizationId(organizationId).build(), requestOptions)

    /** @see listMembers */
    @Deprecated("deprecated")
    fun listMembers(
        organizationId: String,
        params: UserListMembersParams = UserListMembersParams.none(),
    ): CompletableFuture<List<OrganizationMember>> =
        listMembers(organizationId, params, RequestOptions.none())

    /** @see listMembers */
    @Deprecated("deprecated")
    fun listMembers(
        params: UserListMembersParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<OrganizationMember>>

    /** @see listMembers */
    @Deprecated("deprecated")
    fun listMembers(params: UserListMembersParams): CompletableFuture<List<OrganizationMember>> =
        listMembers(params, RequestOptions.none())

    /** @see listMembers */
    @Deprecated("deprecated")
    fun listMembers(
        organizationId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<List<OrganizationMember>> =
        listMembers(organizationId, UserListMembersParams.none(), requestOptions)

    /**
     * List all projects for a user in an organization. Requires org admin, and rejects
     * project-scoped API keys.
     *
     * Deprecated: use `GET /api/v2/organizations/{organization_id}/users/{user_id}/projects`, which
     * is paginated. To list your own projects, use `GET /api/v2/projects`.
     */
    @Deprecated(
        "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
    )
    fun listProjects(
        userId: String,
        params: UserListProjectsParams,
    ): CompletableFuture<List<UserListProjectsResponse>> =
        listProjects(userId, params, RequestOptions.none())

    /** @see listProjects */
    @Deprecated(
        "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
    )
    fun listProjects(
        userId: String,
        params: UserListProjectsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<UserListProjectsResponse>> =
        listProjects(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see listProjects */
    @Deprecated(
        "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
    )
    fun listProjects(
        params: UserListProjectsParams
    ): CompletableFuture<List<UserListProjectsResponse>> =
        listProjects(params, RequestOptions.none())

    /** @see listProjects */
    @Deprecated(
        "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
    )
    fun listProjects(
        params: UserListProjectsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<List<UserListProjectsResponse>>

    /**
     * List the projects a member of this organization can reach, newest first.
     *
     * Requires org admin, and rejects project-scoped API keys. To list your own projects, use `GET
     * /api/v2/projects`.
     */
    fun queryProjects(
        userId: String,
        params: UserQueryProjectsParams,
    ): CompletableFuture<UserQueryProjectsPageAsync> =
        queryProjects(userId, params, RequestOptions.none())

    /** @see queryProjects */
    fun queryProjects(
        userId: String,
        params: UserQueryProjectsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserQueryProjectsPageAsync> =
        queryProjects(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see queryProjects */
    fun queryProjects(
        params: UserQueryProjectsParams
    ): CompletableFuture<UserQueryProjectsPageAsync> = queryProjects(params, RequestOptions.none())

    /** @see queryProjects */
    fun queryProjects(
        params: UserQueryProjectsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserQueryProjectsPageAsync>

    /**
     * Remove a user from a project.
     *
     * Deprecated: find the member's grant on the project with `GET
     * /api/v2/organizations/{organization_id}/grants?user_id=…&project_id=…`, then `DELETE
     * …/grants/{grant_id}`. Deleting a member's last grant returns 409 (remove the member instead),
     * and your own grant returns 400.
     */
    @Deprecated(
        "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
    )
    fun removeFromProject(
        projectId: String,
        params: UserRemoveFromProjectParams,
    ): CompletableFuture<UserRemoveFromProjectResponse> =
        removeFromProject(projectId, params, RequestOptions.none())

    /** @see removeFromProject */
    @Deprecated(
        "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
    )
    fun removeFromProject(
        projectId: String,
        params: UserRemoveFromProjectParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserRemoveFromProjectResponse> =
        removeFromProject(params.toBuilder().projectId(projectId).build(), requestOptions)

    /** @see removeFromProject */
    @Deprecated(
        "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
    )
    fun removeFromProject(
        params: UserRemoveFromProjectParams
    ): CompletableFuture<UserRemoveFromProjectResponse> =
        removeFromProject(params, RequestOptions.none())

    /** @see removeFromProject */
    @Deprecated(
        "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
    )
    fun removeFromProject(
        params: UserRemoveFromProjectParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UserRemoveFromProjectResponse>

    /**
     * Set every role a member holds in the organization, replacing the ones they hold now.
     *
     * The changes apply together or not at all. Returns the member's grants afterwards. Needs the
     * `admin` role on the organization: other members get 404, as if it didn't exist, and a
     * project-scoped API key gets 403.
     */
    fun setAccess(userId: String, params: UserSetAccessParams): CompletableFuture<MemberAccess> =
        setAccess(userId, params, RequestOptions.none())

    /** @see setAccess */
    fun setAccess(
        userId: String,
        params: UserSetAccessParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberAccess> =
        setAccess(params.toBuilder().userId(userId).build(), requestOptions)

    /** @see setAccess */
    fun setAccess(params: UserSetAccessParams): CompletableFuture<MemberAccess> =
        setAccess(params, RequestOptions.none())

    /** @see setAccess */
    fun setAccess(
        params: UserSetAccessParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MemberAccess>

    /** A view of [UserServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UserServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/organizations/{organization_id}/users/{member_user_id}`, but is otherwise the
         * same as [UserServiceAsync.delete].
         */
        fun delete(
            memberUserId: String,
            params: UserDeleteParams,
        ): CompletableFuture<HttpResponse> = delete(memberUserId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            memberUserId: String,
            params: UserDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().memberUserId(memberUserId).build(), requestOptions)

        /** @see delete */
        fun delete(params: UserDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: UserDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `put /api/v1/organizations/{organization_id}/users`, but
         * is otherwise the same as [UserServiceAsync.add].
         */
        fun add(
            organizationId: String,
            params: UserAddParams,
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            add(organizationId, params, RequestOptions.none())

        /** @see add */
        fun add(
            organizationId: String,
            params: UserAddParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            add(params.toBuilder().organizationId(organizationId).build(), requestOptions)

        /** @see add */
        fun add(
            params: UserAddParams
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            add(params, RequestOptions.none())

        /** @see add */
        fun add(
            params: UserAddParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>>

        /**
         * Returns a raw HTTP response for `put
         * /api/v1/organizations/{organization_id}/users/{user_id}/projects`, but is otherwise the
         * same as [UserServiceAsync.addToProject].
         */
        @Deprecated(
            "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
        )
        fun addToProject(
            userId: String,
            params: UserAddToProjectParams,
        ): CompletableFuture<HttpResponseFor<UserAddToProjectResponse>> =
            addToProject(userId, params, RequestOptions.none())

        /** @see addToProject */
        @Deprecated(
            "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
        )
        fun addToProject(
            userId: String,
            params: UserAddToProjectParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserAddToProjectResponse>> =
            addToProject(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see addToProject */
        @Deprecated(
            "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
        )
        fun addToProject(
            params: UserAddToProjectParams
        ): CompletableFuture<HttpResponseFor<UserAddToProjectResponse>> =
            addToProject(params, RequestOptions.none())

        /** @see addToProject */
        @Deprecated(
            "Use `client.organizations.grants.create()` with an explicit role; it returns 409 if they already hold a project role (update that grant instead)"
        )
        fun addToProject(
            params: UserAddToProjectParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserAddToProjectResponse>>

        /**
         * Returns a raw HTTP response for `put
         * /api/v1/organizations/{organization_id}/users/roles`, but is otherwise the same as
         * [UserServiceAsync.assignRole].
         */
        @Deprecated(
            "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
        )
        fun assignRole(
            pathOrganizationId: String,
            params: UserAssignRoleParams,
        ): CompletableFuture<HttpResponseFor<UserOrganizationRole>> =
            assignRole(pathOrganizationId, params, RequestOptions.none())

        /** @see assignRole */
        @Deprecated(
            "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
        )
        fun assignRole(
            pathOrganizationId: String,
            params: UserAssignRoleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserOrganizationRole>> =
            assignRole(
                params.toBuilder().pathOrganizationId(pathOrganizationId).build(),
                requestOptions,
            )

        /** @see assignRole */
        @Deprecated(
            "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
        )
        fun assignRole(
            params: UserAssignRoleParams
        ): CompletableFuture<HttpResponseFor<UserOrganizationRole>> =
            assignRole(params, RequestOptions.none())

        /** @see assignRole */
        @Deprecated(
            "Use `client.organizations.grants.update()` for a role they hold, `grants.create()` on a scope where they hold none, or `users.setAccess()` to replace everything they hold, project roles included"
        )
        fun assignRole(
            params: UserAssignRoleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserOrganizationRole>>

        /**
         * Returns a raw HTTP response for `get /api/v1/organizations/{organization_id}/users`, but
         * is otherwise the same as [UserServiceAsync.listMembers].
         */
        @Deprecated("deprecated")
        fun listMembers(
            organizationId: String
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            listMembers(organizationId, UserListMembersParams.none())

        /** @see listMembers */
        @Deprecated("deprecated")
        fun listMembers(
            organizationId: String,
            params: UserListMembersParams = UserListMembersParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            listMembers(params.toBuilder().organizationId(organizationId).build(), requestOptions)

        /** @see listMembers */
        @Deprecated("deprecated")
        fun listMembers(
            organizationId: String,
            params: UserListMembersParams = UserListMembersParams.none(),
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            listMembers(organizationId, params, RequestOptions.none())

        /** @see listMembers */
        @Deprecated("deprecated")
        fun listMembers(
            params: UserListMembersParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>>

        /** @see listMembers */
        @Deprecated("deprecated")
        fun listMembers(
            params: UserListMembersParams
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            listMembers(params, RequestOptions.none())

        /** @see listMembers */
        @Deprecated("deprecated")
        fun listMembers(
            organizationId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<List<OrganizationMember>>> =
            listMembers(organizationId, UserListMembersParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get
         * /api/v1/organizations/{organization_id}/users/{user_id}/projects`, but is otherwise the
         * same as [UserServiceAsync.listProjects].
         */
        @Deprecated(
            "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
        )
        fun listProjects(
            userId: String,
            params: UserListProjectsParams,
        ): CompletableFuture<HttpResponseFor<List<UserListProjectsResponse>>> =
            listProjects(userId, params, RequestOptions.none())

        /** @see listProjects */
        @Deprecated(
            "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
        )
        fun listProjects(
            userId: String,
            params: UserListProjectsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<UserListProjectsResponse>>> =
            listProjects(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see listProjects */
        @Deprecated(
            "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
        )
        fun listProjects(
            params: UserListProjectsParams
        ): CompletableFuture<HttpResponseFor<List<UserListProjectsResponse>>> =
            listProjects(params, RequestOptions.none())

        /** @see listProjects */
        @Deprecated(
            "Use `client.organizations.users.queryProjects()`, which requires org admin; to list your own projects, use `client.projects.list()`"
        )
        fun listProjects(
            params: UserListProjectsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<List<UserListProjectsResponse>>>

        /**
         * Returns a raw HTTP response for `get
         * /api/v2/organizations/{organization_id}/users/{user_id}/projects`, but is otherwise the
         * same as [UserServiceAsync.queryProjects].
         */
        fun queryProjects(
            userId: String,
            params: UserQueryProjectsParams,
        ): CompletableFuture<HttpResponseFor<UserQueryProjectsPageAsync>> =
            queryProjects(userId, params, RequestOptions.none())

        /** @see queryProjects */
        fun queryProjects(
            userId: String,
            params: UserQueryProjectsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserQueryProjectsPageAsync>> =
            queryProjects(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see queryProjects */
        fun queryProjects(
            params: UserQueryProjectsParams
        ): CompletableFuture<HttpResponseFor<UserQueryProjectsPageAsync>> =
            queryProjects(params, RequestOptions.none())

        /** @see queryProjects */
        fun queryProjects(
            params: UserQueryProjectsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserQueryProjectsPageAsync>>

        /**
         * Returns a raw HTTP response for `delete
         * /api/v1/organizations/{organization_id}/users/{user_id}/projects/{project_id}`, but is
         * otherwise the same as [UserServiceAsync.removeFromProject].
         */
        @Deprecated(
            "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
        )
        fun removeFromProject(
            projectId: String,
            params: UserRemoveFromProjectParams,
        ): CompletableFuture<HttpResponseFor<UserRemoveFromProjectResponse>> =
            removeFromProject(projectId, params, RequestOptions.none())

        /** @see removeFromProject */
        @Deprecated(
            "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
        )
        fun removeFromProject(
            projectId: String,
            params: UserRemoveFromProjectParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserRemoveFromProjectResponse>> =
            removeFromProject(params.toBuilder().projectId(projectId).build(), requestOptions)

        /** @see removeFromProject */
        @Deprecated(
            "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
        )
        fun removeFromProject(
            params: UserRemoveFromProjectParams
        ): CompletableFuture<HttpResponseFor<UserRemoveFromProjectResponse>> =
            removeFromProject(params, RequestOptions.none())

        /** @see removeFromProject */
        @Deprecated(
            "Find the grant with `client.organizations.grants.list()`, then call `grants.delete()`; deleting a member's last grant returns 409 (remove the member instead)"
        )
        fun removeFromProject(
            params: UserRemoveFromProjectParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UserRemoveFromProjectResponse>>

        /**
         * Returns a raw HTTP response for `put
         * /api/v2/organizations/{organization_id}/users/{user_id}/access`, but is otherwise the
         * same as [UserServiceAsync.setAccess].
         */
        fun setAccess(
            userId: String,
            params: UserSetAccessParams,
        ): CompletableFuture<HttpResponseFor<MemberAccess>> =
            setAccess(userId, params, RequestOptions.none())

        /** @see setAccess */
        fun setAccess(
            userId: String,
            params: UserSetAccessParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberAccess>> =
            setAccess(params.toBuilder().userId(userId).build(), requestOptions)

        /** @see setAccess */
        fun setAccess(
            params: UserSetAccessParams
        ): CompletableFuture<HttpResponseFor<MemberAccess>> =
            setAccess(params, RequestOptions.none())

        /** @see setAccess */
        fun setAccess(
            params: UserSetAccessParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MemberAccess>>
    }
}
