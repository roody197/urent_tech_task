package urent.tech.task.ui.cityDetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import urent.tech.task.ui.navigation.CityDetailsRoute
import urent.tech.task.domain.formatter.formatWithSpaces
import javax.inject.Inject

@HiltViewModel
class CityDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel(), ContainerHost<CityDetailsState, Nothing> {

    override val container = container<CityDetailsState, Nothing>(
        initialState = savedStateHandle.toRoute<CityDetailsRoute>().toState()
    )

    private fun CityDetailsRoute.toState() = CityDetailsState(
        name = name,
        country = country,
        population = population.formatWithSpaces(),
    )
}
