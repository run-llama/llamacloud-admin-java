// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.services.blocking

import ai.llamaindex.llamacloudadmin.core.ClientOptions
import ai.llamaindex.llamacloudadmin.core.RequestOptions
import ai.llamaindex.llamacloudadmin.core.http.HttpResponseFor
import ai.llamaindex.llamacloudadmin.models.roles.RoleDefinition
import ai.llamaindex.llamacloudadmin.models.roles.RoleListParams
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

    /** List the roles a grant can hold on an organization or a project, and what each allows. */
    fun list(): List<RoleDefinition> = list(RoleListParams.none())

    /** @see list */
    fun list(
        params: RoleListParams = RoleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): List<RoleDefinition>

    /** @see list */
    fun list(params: RoleListParams = RoleListParams.none()): List<RoleDefinition> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): List<RoleDefinition> =
        list(RoleListParams.none(), requestOptions)

    /** A view of [RoleService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RoleService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/v2/roles`, but is otherwise the same as
         * [RoleService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<List<RoleDefinition>> = list(RoleListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: RoleListParams = RoleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<List<RoleDefinition>>

        /** @see list */
        @MustBeClosed
        fun list(
            params: RoleListParams = RoleListParams.none()
        ): HttpResponseFor<List<RoleDefinition>> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<List<RoleDefinition>> =
            list(RoleListParams.none(), requestOptions)
    }
}
