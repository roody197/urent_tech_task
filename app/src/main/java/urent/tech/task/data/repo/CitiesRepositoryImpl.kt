package urent.tech.task.data.repo

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import urent.tech.task.data.network.api.CitiesApi
import urent.tech.task.data.network.mapper.toDomain
import urent.tech.task.domain.CitiesRepository
import urent.tech.task.domain.model.City
import javax.inject.Inject

class CitiesRepositoryImpl @Inject constructor(
    private val dispatcher: CoroutineDispatcher,
    private val api: CitiesApi,
) : CitiesRepository {

    override suspend fun getCitiesPage(query: String?, page: Int, limit: Int): List<City> = withContext(dispatcher) {
        api.getCities(query = query, page = page, limit = limit).items.map { it.toDomain() }
    }
}
