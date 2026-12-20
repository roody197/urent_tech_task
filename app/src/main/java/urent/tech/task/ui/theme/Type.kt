package urent.tech.task.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp

private val Roboto = FontFamily.SansSerif

private val FigmaLineHeightStyle = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.None,
)

private val BaseTextStyle = TextStyle(
    fontFamily = Roboto,
    letterSpacing = 0.sp,
    lineHeightStyle = FigmaLineHeightStyle,
)

@Immutable
data class AppTypography(
    val titleLarge: TextStyle,
    val title: TextStyle,
    val bodyMedium: TextStyle,
    val bodyRegular: TextStyle,
)

internal val DefaultAppTypography = AppTypography(
    titleLarge = BaseTextStyle.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 23.sp,
        lineHeight = 26.sp,
    ),
    title = BaseTextStyle.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 19.sp,
        lineHeight = 26.sp,
    ),
    bodyMedium = BaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
    bodyRegular = BaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
)

internal val LocalAppTypography = staticCompositionLocalOf { DefaultAppTypography }
