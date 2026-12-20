package urent.tech.task.ui.citiesList.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import urent.tech.task.R
import urent.tech.task.ui.component.BaseButtonComponent
import urent.tech.task.ui.theme.AppTheme
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
internal fun CitiesListErrorScreen(onReloadClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(246.dp)
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.ic_error),
                contentDescription = null,
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = stringResource(R.string.cities_list_error_no_internet_text),
                style = AppTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.cities_list_error_no_internet_description_text),
                style = AppTheme.typography.bodyRegular,
                color = AppTheme.colors.secondary,
                textAlign = TextAlign.Center,
            )
        }
        BaseButtonComponent(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .fillMaxWidth()
                .padding(all = 16.dp)
                .height(56.dp),
            text = stringResource(R.string.cities_list_error_no_internet_button_text),
            onClick = onReloadClick
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CitiesListErrorScreenPreview() {
    UrenttechtaskTheme {
        CitiesListErrorScreen(onReloadClick = {})
    }
}