package urent.tech.task.ui.component

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import urent.tech.task.ui.theme.AppTheme
import urent.tech.task.ui.theme.UrenttechtaskTheme

@Composable
internal fun BaseButtonComponent(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    CompositionLocalProvider(LocalRippleConfiguration provides null) {
        Button(
            modifier = modifier,
            onClick = onClick,
            interactionSource = interactionSource,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isPressed) AppTheme.colors.buttonPrimaryPressed else AppTheme.colors.accentPurple,
                contentColor = AppTheme.colors.buttonPrimaryText,
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(text = text)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BaseButtonComponentPreview() {
    UrenttechtaskTheme {
        BaseButtonComponent(
            text = "Общая кнопка",
            onClick = {}
        )
    }
}