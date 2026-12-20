package urent.tech.task.ui.cityDetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import org.orbitmvi.orbit.compose.collectAsState
import urent.tech.task.R
import urent.tech.task.ui.cityDetails.component.CityDetailsTextWithLabelComponent
import urent.tech.task.ui.component.BaseButtonComponent
import urent.tech.task.ui.component.HeaderComponent
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
fun CityDetailsScreenComponent(
    onBackClick: () -> Unit,
    viewModel: CityDetailsViewModel = hiltViewModel(),
) {
    val state by viewModel.collectAsState()
    CityDetailsScreen(
        state = state,
        onBackClick = onBackClick,
    )
}

@Composable
private fun CityDetailsScreen(
    state: CityDetailsState,
    onBackClick: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        HeaderComponent(
            title = stringResource(R.string.cities_details_title),
            showBackButton = true,
            onBackClick = onBackClick,
        )
        Column(modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp)) {
            CityDetailsTextWithLabelComponent(
                label = stringResource(R.string.cities_details_city),
                value = state.name
            )
            CityDetailsTextWithLabelComponent(
                label = stringResource(R.string.cities_details_country),
                value = state.country
            )
            CityDetailsTextWithLabelComponent(
                label = stringResource(R.string.cities_details_population),
                value = stringResource(R.string.cities_details_population_value, state.population),
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        BaseButtonComponent(
            modifier = Modifier
                .navigationBarsPadding()
                .fillMaxWidth()
                .padding(all = 16.dp)
                .height(56.dp),
            text = stringResource(R.string.cities_details_button_text),
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CityDetailsScreenPreview() {
    UrenttechtaskTheme {
        CityDetailsScreen(
            state = CityDetailsState(
                name = "Москва",
                country = "Россия",
                population = "1201021",
            ),
            onBackClick = {},
        )
    }
}
