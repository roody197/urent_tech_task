package urent.tech.task.ui.citiesList

import urent.tech.task.domain.model.City

data class CitiesListDataState(
    val cities: List<City> = emptyList(),
    val query: String = "",
    val page: Int = 0,
    val isLoading: Boolean = false,
    val isEndReached: Boolean = false,
    val isError: Boolean = false,
)

internal fun CitiesListDataState.toUiState(): CitiesListUiState =
    if (isError) CitiesListUiState.Error else CitiesListUiState.CitiesListData(cities = cities)
