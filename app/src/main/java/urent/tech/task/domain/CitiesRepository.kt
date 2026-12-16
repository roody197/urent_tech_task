package urent.tech.task.domain

import urent.tech.task.domain.model.City

interface CitiesRepository {

    suspend fun getCitiesPage(query: String?, page: Int, limit: Int): List<City>
}