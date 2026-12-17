package urent.tech.task.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors(
    val background: Color,
    val gray: Color,
    val secondary: Color,
    val placeholder: Color,
    val iconPrimary: Color,
)

internal val LightAppColors = AppColors(
    background = White,
    gray = Gray,
    secondary = Secondary,
    placeholder = Placeholder,
    iconPrimary = IconPrimary,
)

internal val LocalAppColors = staticCompositionLocalOf { LightAppColors }
