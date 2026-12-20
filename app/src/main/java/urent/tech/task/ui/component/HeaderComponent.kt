package urent.tech.task.ui.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import urent.tech.task.R
import urent.tech.task.ui.theme.AppTheme
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
internal fun HeaderComponent(
    title: String,
    showBackButton: Boolean,
    onBackClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
    ) {
        if (showBackButton) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 16.dp)
                    .padding(all = 4.dp)
                    .size(24.dp),
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_back),
                    tint = Color.Black,
                    contentDescription = null
                )
            }
        }
        Text(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 16.dp),
            text = title,
            style = AppTheme.typography.title,
            textAlign = TextAlign.Center,
        )
    }
}


@Preview(showBackground = true)
@Composable
private fun HeaderComponentPreview(@PreviewParameter(HeaderComponentStatePreview::class) state: Boolean) {
    UrenttechtaskTheme {
        HeaderComponent(
            title = "Города",
            showBackButton = state,
            onBackClick = {},
        )
    }
}

private class HeaderComponentStatePreview : PreviewParameterProvider<Boolean> {
    override val values: Sequence<Boolean>
        get() = sequenceOf(true, false)
}
