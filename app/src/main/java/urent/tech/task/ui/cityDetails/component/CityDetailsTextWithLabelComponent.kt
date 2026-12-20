package urent.tech.task.ui.cityDetails.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import urent.tech.task.ui.theme.AppTheme
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
internal fun CityDetailsTextWithLabelComponent(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
    ) {
        Text(
            text = label,
            style = AppTheme.typography.bodyMedium,
        )
        Text(
            text = value,
            style = AppTheme.typography.bodyRegular,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CityDetailsTextWithLabelComponentPreview() {
    UrenttechtaskTheme {
        CityDetailsTextWithLabelComponent(
            label = "Население",
            value = "10 381 222",
        )
    }
}