// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.services.blocking.organizations

import ai.llamaindex.llamacloudadmin.core.ClientOptions
import ai.llamaindex.llamacloudadmin.core.RequestOptions
import ai.llamaindex.llamacloudadmin.core.http.HttpResponseFor
import ai.llamaindex.llamacloudadmin.models.organizations.Role
import ai.llamaindex.llamacloudadmin.models.organizations.roles.RoleListParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface RoleService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RoleService

    /**
     * List all roles in an organization.
     *
     * Deprecated: use `GET /api/v2/roles`, which names each role per scope with its permissions.
     * Grants take role names, so no role id is needed.
     */
    @Deprecated(
        "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
    )
    fun list(organizationId: String): List<Role> = list(organizationId, RoleListParams.none())

    /** @see list */
    @Deprecated(
        "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
    )
    fun list(
        organizationId: String,
        params: RoleListParams = RoleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<Role> = list(params.toBuilder().organizationId(organizationId).build(), requestOptions)

    /** @see list */
    @Deprecated(
        "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
    )
    fun list(organizationId: String, params: RoleListParams = RoleListParams.none()): List<Role> =
        list(organizationId, params, RequestOptions.none())

    /** @see list */
    @Deprecated(
        "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
    )
    fun list(
        params: RoleListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<Role>

    /** @see list */
    @Deprecated(
        "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
    )
    fun list(params: RoleListParams): List<Role> = list(params, RequestOptions.none())

    /** @see list */
    @Deprecated(
        "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
    )
    fun list(organizationId: String, requestOptions: RequestOptions): List<Role> =
        list(organizationId, RoleListParams.none(), requestOptions)

    /** A view of [RoleService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RoleService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v1/organizations/{organization_id}/roles`, but
         * is otherwise the same as [RoleService.list].
         */
        @Deprecated(
            "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
        )
        @MustBeClosed
        fun list(organizationId: String): HttpResponseFor<List<Role>> =
            list(organizationId, RoleListParams.none())

        /** @see list */
        @Deprecated(
            "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
        )
        @MustBeClosed
        fun list(
            organizationId: String,
            params: RoleListParams = RoleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<Role>> =
            list(params.toBuilder().organizationId(organizationId).build(), requestOptions)

        /** @see list */
        @Deprecated(
            "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
        )
        @MustBeClosed
        fun list(
            organizationId: String,
            params: RoleListParams = RoleListParams.none(),
        ): HttpResponseFor<List<Role>> = list(organizationId, params, RequestOptions.none())

        /** @see list */
        @Deprecated(
            "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
        )
        @MustBeClosed
        fun list(
            params: RoleListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<Role>>

        /** @see list */
        @Deprecated(
            "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
        )
        @MustBeClosed
        fun list(params: RoleListParams): HttpResponseFor<List<Role>> =
            list(params, RequestOptions.none())

        /** @see list */
        @Deprecated(
            "Use the top-level `client.roles.list()`; grants take role names, so no role id is needed"
        )
        @MustBeClosed
        fun list(
            organizationId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<List<Role>> = list(organizationId, RoleListParams.none(), requestOptions)
    }
}
