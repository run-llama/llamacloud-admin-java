// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.models.organizations.users

import ai.llamaindex.llamacloudadmin.core.AutoPager
import ai.llamaindex.llamacloudadmin.core.Page
import ai.llamaindex.llamacloudadmin.core.checkRequired
import ai.llamaindex.llamacloudadmin.models.projects.Project
import ai.llamaindex.llamacloudadmin.services.blocking.organizations.UserService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** @see UserService.queryProjects */
class UserQueryProjectsPage
private constructor(
    private val service: UserService,
    private val params: UserQueryProjectsParams,
    private val response: UserQueryProjectsPageResponse,
) : Page<Project> {

    /**
     * Delegates to [UserQueryProjectsPageResponse], but gracefully handles missing data.
     *
     * @see UserQueryProjectsPageResponse.items
     */
    override fun items(): List<Project> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [UserQueryProjectsPageResponse], but gracefully handles missing data.
     *
     * @see UserQueryProjectsPageResponse.nextPageToken
     */
    fun nextPageToken(): Optional<String> = response._nextPageToken().getOptional("next_page_token")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextPageToken().isPresent

    fun nextPageParams(): UserQueryProjectsParams {
        val nextCursor =
            nextPageToken().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().pageToken(nextCursor).build()
    }

    override fun nextPage(): UserQueryProjectsPage = service.queryProjects(nextPageParams())

    fun autoPager(): AutoPager<Project> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): UserQueryProjectsParams = params

    /** The response that this page was parsed from. */
    fun response(): UserQueryProjectsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UserQueryProjectsPage].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UserQueryProjectsPage]. */
    class Builder internal constructor() {

        private var service: UserService? = null
        private var params: UserQueryProjectsParams? = null
        private var response: UserQueryProjectsPageResponse? = null

        @JvmSynthetic
        internal fun from(userQueryProjectsPage: UserQueryProjectsPage) = apply {
            service = userQueryProjectsPage.service
            params = userQueryProjectsPage.params
            response = userQueryProjectsPage.response
        }

        fun service(service: UserService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: UserQueryProjectsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: UserQueryProjectsPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [UserQueryProjectsPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UserQueryProjectsPage =
            UserQueryProjectsPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserQueryProjectsPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "UserQueryProjectsPage{service=$service, params=$params, response=$response}"
}
