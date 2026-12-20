package urent.tech.task.ui.citiesList

import urent.tech.task.domain.model.City

sealed interface CitiesListUiState {

    data class CitiesListData(val cities: List<City>) : CitiesListUiState

    data object Error : CitiesListUiState
}
