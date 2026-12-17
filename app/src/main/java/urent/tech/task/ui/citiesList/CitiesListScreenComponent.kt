package urent.tech.task.ui.citiesList

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import org.orbitmvi.orbit.compose.collectAsState
import urent.tech.task.R
import urent.tech.task.domain.model.City
import urent.tech.task.ui.citiesList.component.CitiesListItemComponent
import urent.tech.task.ui.citiesList.component.CitiesListSearchBarComponent
import urent.tech.task.ui.component.HeaderComponent
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
fun CitiesListScreenComponent(
    onCityClick: (City) -> Unit,
    viewModel: CitiesListViewModel = hiltViewModel(),
) {
    val state by viewModel.collectAsState()
    CitiesListScreen(
        state = state,
        searchTextFieldState = viewModel.searchBarTextState,
        onLoadMore = viewModel::loadNextPage,
        onCityClick = onCityClick,
    )
}

@Composable
private fun CitiesListScreen(
    state: CitiesListState,
    searchTextFieldState: TextFieldState,
    onLoadMore: () -> Unit,
    onCityClick: (City) -> Unit,
) {
    val listState = rememberLazyListState()
    val shouldLoadMore by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val lastVisibleIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: return@derivedStateOf false
            lastVisibleIndex >= layoutInfo.totalItemsCount - LOAD_MORE_THRESHOLD
        }
    }
    LaunchedEffect(shouldLoadMore) {
        if (shouldLoadMore) onLoadMore()
    }

    Column {
        HeaderComponent(
            title = stringResource(R.string.cities_list_title),
            showBackButton = false,
            onBackClick = {},
        )
        Column(modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp)) {
            Spacer(modifier = Modifier.height(8.dp))
            CitiesListSearchBarComponent(textFieldState = searchTextFieldState)
            Spacer(modifier = Modifier.height(8.dp))
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                state = listState,
            ) {
                items(items = state.cities, key = { it.id }) { city ->
                    CitiesListItemComponent(
                        city = city,
                        onClick = { onCityClick(city) }
                    )
                }
            }
        }
    }
}

private const val LOAD_MORE_THRESHOLD = 5

@Preview(showBackground = true)
@Composable
private fun CitiesListScreenPreview() {
    UrenttechtaskTheme {
        CitiesListScreen(
            state = CitiesListState(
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
                query = "",
                page = 0,
                isLoading = false,
                isEndReached = false,
                isError = false
            ),
            searchTextFieldState = TextFieldState(""),
            onLoadMore = {},
            onCityClick = {},
        )
    }
}
