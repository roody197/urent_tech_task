package urent.tech.task.data.network.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import urent.tech.task.data.network.model.CitiesPageModelApi
import javax.inject.Inject

class CitiesApi @Inject constructor(
    private val client: HttpClient,
) {

    suspend fun getCities(
        query: String?,
        page: Int,
        limit: Int,
    ): CitiesPageModelApi = client.get(CITIES_PATH) {
        parameter(PARAM_QUERY, query?.takeIf { it.isNotBlank() })
        parameter(PARAM_PAGE, page)
        parameter(PARAM_LIMIT, limit)
    }.body()

    private companion object {
        const val CITIES_PATH = "api/cities"
        const val PARAM_QUERY = "query"
        const val PARAM_PAGE = "page"
        const val PARAM_LIMIT = "limit"
    }
}
