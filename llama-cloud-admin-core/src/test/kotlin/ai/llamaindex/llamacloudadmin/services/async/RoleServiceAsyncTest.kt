// File generated from our OpenAPI spec by Stainless.

package ai.llamaindex.llamacloudadmin.services.async

import ai.llamaindex.llamacloudadmin.client.okhttp.LlamaCloudAdminOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class RoleServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = LlamaCloudAdminOkHttpClientAsync.builder().apiKey("My API Key").build()
        val roleServiceAsync = client.roles()

        val roleDefinitionsFuture = roleServiceAsync.list()

        val roleDefinitions = roleDefinitionsFuture.get()
        roleDefinitions.forEach { it.validate() }
    }
}
