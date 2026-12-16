package urent.tech.task.ui.citiesList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import urent.tech.task.domain.CitiesRepository
import javax.inject.Inject

@HiltViewModel
class CitiesListViewModel @Inject constructor(
    private val repository: CitiesRepository,
) : ViewModel(), ContainerHost<CitiesListState, Nothing> {

    override val container = container<CitiesListState, Nothing>(
        initialState = CitiesListState(listOf()),
        onCreate = { getCities() }
    )

    private fun getCities() = intent {
        viewModelScope.launch {
            val cities = repository.getCitiesPage(query = null, page = 1, limit = PAGE_SIZE)
            reduce { state.copy(cities = cities) }
        }
    }

    private companion object {
        const val PAGE_SIZE = 20
    }
}
