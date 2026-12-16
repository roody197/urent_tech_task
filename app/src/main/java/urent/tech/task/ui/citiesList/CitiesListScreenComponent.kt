package urent.tech.task.ui.citiesList

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import org.orbitmvi.orbit.compose.collectAsState
import urent.tech.task.domain.model.City
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
fun CitiesListScreenComponent(viewModel: CitiesListViewModel = hiltViewModel()) {
    val state by viewModel.collectAsState()

    CitiesListScreen(state = state)
}

@Composable
private fun CitiesListScreen(state: CitiesListState) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(items = state.cities, key = { it.id }) {
            Text(it.country)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CitiesListScreenPreview() {
    UrenttechtaskTheme {
        CitiesListScreen(
            state = CitiesListState(
                listOf(
                    City(
                        id = 4746,
                        name = "Eliza Abbott",
                        country = "Honduras",
                        population = 8480
                    )
                )
            )
        )
    }
}
