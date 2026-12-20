package urent.tech.task.ui.citiesList

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import urent.tech.task.domain.model.City
import urent.tech.task.ui.citiesList.component.CitiesListDataScreen
import urent.tech.task.ui.citiesList.component.CitiesListErrorScreen
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
fun CitiesListScreenComponent(
    onCityClick: (City) -> Unit,
    viewModel: CitiesListViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CitiesListScreen(
        state = state,
        searchTextFieldState = viewModel.searchBarTextState,
        onLoadMore = viewModel::loadNextPage,
        onReloadClick = viewModel::reload,
        onCityClick = onCityClick,
    )
}

@Composable
private fun CitiesListScreen(
    state: CitiesListUiState,
    searchTextFieldState: TextFieldState,
    onLoadMore: () -> Unit,
    onCityClick: (City) -> Unit,
    onReloadClick: () -> Unit,
) {
    when (state) {
        is CitiesListUiState.CitiesListData -> CitiesListDataScreen(
            state = state,
            searchTextFieldState = searchTextFieldState,
            onLoadMore = onLoadMore,
            onCityClick = onCityClick
        )

        is CitiesListUiState.Error -> CitiesListErrorScreen(onReloadClick)
    }
}

@Preview(showBackground = true)
@Composable
private fun CitiesListScreenPreview(@PreviewParameter(CitiesListScreenPreviewParams::class) state: CitiesListUiState) {
    UrenttechtaskTheme {
        CitiesListScreen(
            state = state,
            searchTextFieldState = TextFieldState(""),
            onLoadMore = {},
            onReloadClick = {},
            onCityClick = {},
        )
    }
}

private class CitiesListScreenPreviewParams : PreviewParameterProvider<CitiesListUiState> {
    override val values: Sequence<CitiesListUiState>
        get() = sequenceOf(
            CitiesListUiState.CitiesListData(
                cities = listOf(
                    City(
                        id = 4746,
                        name = "Eliza Abbott",
                        country = "Honduras",
                        population = 8480
                    ),
                    City(
                        id = 1,
                        name = "Москва",
                        country = "Россия",
                        population = 1
                    )
                ),
            ),
            CitiesListUiState.Error
        )
}
