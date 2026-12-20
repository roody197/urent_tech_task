package urent.tech.task.ui.citiesList.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import urent.tech.task.R
import urent.tech.task.domain.model.City
import urent.tech.task.ui.theme.AppTheme
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
internal fun CitiesListItemComponent(
    modifier: Modifier = Modifier,
    city: City,
    onClick: () -> Unit,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick)
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            modifier = Modifier.padding(all = 4.dp),
            painter = painterResource(R.drawable.ic_location),
            contentDescription = null,
            tint = AppTheme.colors.secondary,
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = "${city.country}, ${city.name}",
            style = AppTheme.typography.bodyMedium,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CitiesListItemComponentPreview() {
    UrenttechtaskTheme {
        CitiesListItemComponent(
            city = City(
                id = 1,
                name = "Москва",
                country = "Россия",
                population = 1
            ),
            onClick = {}
        )
    }
}