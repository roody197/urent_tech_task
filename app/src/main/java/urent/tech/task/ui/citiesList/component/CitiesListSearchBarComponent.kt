package urent.tech.task.ui.citiesList.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import urent.tech.task.R
import urent.tech.task.ui.theme.AppTheme
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
internal fun CitiesListSearchBarComponent(textFieldState: TextFieldState) {
    TextField(
        modifier = Modifier.fillMaxWidth(),
        state = textFieldState,
        placeholder = {
            Text(
                text = stringResource(R.string.cities_list_search_bar_placeholder),
                style = AppTheme.typography.bodyMedium,
                color = AppTheme.colors.placeholder
            )
        },
        trailingIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_search),
                contentDescription = null,
                tint = AppTheme.colors.iconPrimary,
            )
        },
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = AppTheme.colors.gray,
            unfocusedContainerColor = AppTheme.colors.gray,
            disabledContainerColor = AppTheme.colors.gray,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
        ),
    )
}

@Preview(showBackground = true)
@Composable
private fun CitiesListSearchBarComponentPreview() {
    UrenttechtaskTheme {
        CitiesListSearchBarComponent(
            textFieldState = TextFieldState(""),
        )
    }
}