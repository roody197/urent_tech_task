package urent.tech.task.ui.citiesList

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.annotation.OrbitExperimental
import org.orbitmvi.orbit.viewmodel.container
import urent.tech.task.domain.CitiesRepository
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class CitiesListViewModel @Inject constructor(private val repository: CitiesRepository) : ViewModel(), ContainerHost<CitiesListDataState, Nothing> {

    val searchBarTextState = TextFieldState()

    override val container = container<CitiesListDataState, Nothing>(
        initialState = CitiesListDataState(),
        onCreate = { observeSearchQuery() },
    )

    val uiState: StateFlow<CitiesListUiState> = container.stateFlow
        .map { it.toUiState() }
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = container.stateFlow.value.toUiState(),
        )

    fun loadNextPage() = intent {
        if (state.isLoading || state.isEndReached || state.isError) return@intent
        reduce { state.copy(isLoading = true) }
        loadPage(query = state.query, page = state.page + 1)
    }

    fun reload() = intent {
        if (state.isLoading) return@intent
        reduce { state.copy(isError = false, isLoading = true) }
        loadPage(query = state.query, page = state.page + 1)
    }


    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() = intent {
        snapshotFlow { searchBarTextState.text.toString().trim() }
            .debounce(SEARCH_DEBOUNCE_MS.milliseconds)
            .distinctUntilChanged()
            .collectLatest { query ->
                reduce { CitiesListDataState(query = query, isLoading = true) }
                loadPage(query = query, page = FIRST_PAGE)
            }
    }

    @OptIn(OrbitExperimental::class)
    private suspend fun loadPage(query: String, page: Int) = subIntent {
        try {
            val cities = repository.getCitiesPage(query = query, page = page, limit = PAGE_SIZE)
            reduce {
                if (state.query != query) return@reduce state
                state.copy(
                    cities = if (page == FIRST_PAGE) cities else state.cities + cities,
                    page = page,
                    isLoading = false,
                    isEndReached = cities.size < PAGE_SIZE,
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            reduce {
                if (state.query != query) return@reduce state
                state.copy(
                    isLoading = false,
                    isError = state.cities.isEmpty(),
                )
            }
        }
    }

    private companion object {
        const val FIRST_PAGE = 1
        const val PAGE_SIZE = 20
        const val SEARCH_DEBOUNCE_MS = 300L
        const val STOP_TIMEOUT_MS = 5_000L
    }
}
