// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.models.organizations.users

import ai.llamaindex.llamacloudadmin.core.AutoPagerAsync
import ai.llamaindex.llamacloudadmin.core.PageAsync
import ai.llamaindex.llamacloudadmin.core.checkRequired
import ai.llamaindex.llamacloudadmin.models.projects.Project
import ai.llamaindex.llamacloudadmin.services.async.organizations.UserServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see UserServiceAsync.queryProjects */
class UserQueryProjectsPageAsync
private constructor(
    private val service: UserServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: UserQueryProjectsParams,
    private val response: UserQueryProjectsPageResponse,
) : PageAsync<Project> {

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

    override fun nextPage(): CompletableFuture<UserQueryProjectsPageAsync> =
        service.queryProjects(nextPageParams())

    fun autoPager(): AutoPagerAsync<Project> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): UserQueryProjectsParams = params

    /** The response that this page was parsed from. */
    fun response(): UserQueryProjectsPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [UserQueryProjectsPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UserQueryProjectsPageAsync]. */
    class Builder internal constructor() {

        private var service: UserServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: UserQueryProjectsParams? = null
        private var response: UserQueryProjectsPageResponse? = null

        @JvmSynthetic
        internal fun from(userQueryProjectsPageAsync: UserQueryProjectsPageAsync) = apply {
            service = userQueryProjectsPageAsync.service
            streamHandlerExecutor = userQueryProjectsPageAsync.streamHandlerExecutor
            params = userQueryProjectsPageAsync.params
            response = userQueryProjectsPageAsync.response
        }

        fun service(service: UserServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: UserQueryProjectsParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: UserQueryProjectsPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [UserQueryProjectsPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UserQueryProjectsPageAsync =
            UserQueryProjectsPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserQueryProjectsPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "UserQueryProjectsPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
