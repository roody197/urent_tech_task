package urent.tech.task.ui.citiesList

import urent.tech.task.domain.model.City

data class CitiesListState(
    val cities: List<City>,
    val query: String,
    val page: Int,
    val isLoading: Boolean,
    val isEndReached: Boolean,
    val isError: Boolean,
)
