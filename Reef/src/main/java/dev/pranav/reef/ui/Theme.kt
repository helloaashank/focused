package dev.pranav.reef.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.pranav.reef.App

/**
 * "Study desk" palette: warm paper background, deep teal primary,
 * indigo secondary and apricot tertiary.
 */
private val LightColors = lightColorScheme(
    primary = Color(0xFF1F6F5C),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFB8EBD9),
    onPrimaryContainer = Color(0xFF06251C),
    inversePrimary = Color(0xFF8FD6BD),
    secondary = Color(0xFF4C5AA8),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDDE0FF),
    onSecondaryContainer = Color(0xFF131B4B),
    tertiary = Color(0xFFA5641C),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFE0C2),
    onTertiaryContainer = Color(0xFF3A1E05),
    background = Color(0xFFFBF8F2),
    onBackground = Color(0xFF1E1F1C),
    surface = Color(0xFFFBF8F2),
    onSurface = Color(0xFF1E1F1C),
    surfaceVariant = Color(0xFFE2E5D8),
    onSurfaceVariant = Color(0xFF45483F),
    surfaceTint = Color(0xFF1F6F5C),
    inverseSurface = Color(0xFF2F312C),
    inverseOnSurface = Color(0xFFF1F1EA),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    outline = Color(0xFF767A6C),
    outlineVariant = Color(0xFFC6C9B9),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFFFBF8F2),
    surfaceContainer = Color(0xFFF1EDE4),
    surfaceContainerHigh = Color(0xFFEAE5DA),
    surfaceContainerHighest = Color(0xFFE3DED2),
    surfaceContainerLow = Color(0xFFF7F3EB),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFDCD8CE)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8FD6BD),
    onPrimary = Color(0xFF00382B),
    primaryContainer = Color(0xFF0B5142),
    onPrimaryContainer = Color(0xFFB8EBD9),
    inversePrimary = Color(0xFF1F6F5C),
    secondary = Color(0xFFBFC5F5),
    onSecondary = Color(0xFF1B2559),
    secondaryContainer = Color(0xFF3F4782),
    onSecondaryContainer = Color(0xFFDDE0FF),
    tertiary = Color(0xFFF3BC8C),
    onTertiary = Color(0xFF5A3210),
    tertiaryContainer = Color(0xFF7A4A20),
    onTertiaryContainer = Color(0xFFFFE0C2),
    background = Color(0xFF131512),
    onBackground = Color(0xFFE4E6DD),
    surface = Color(0xFF131512),
    onSurface = Color(0xFFE4E6DD),
    surfaceVariant = Color(0xFF44483F),
    onSurfaceVariant = Color(0xFFC4C8BA),
    surfaceTint = Color(0xFF8FD6BD),
    inverseSurface = Color(0xFFE4E6DD),
    inverseOnSurface = Color(0xFF30332C),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF8E9284),
    outlineVariant = Color(0xFF44483F),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF3A3D36),
    surfaceContainer = Color(0xFF1F231E),
    surfaceContainerHigh = Color(0xFF2A2E28),
    surfaceContainerHighest = Color(0xFF353932),
    surfaceContainerLow = Color(0xFF1B1E1A),
    surfaceContainerLowest = Color(0xFF0D0F0D),
    surfaceDim = Color(0xFF131512)
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    largeIncreased = RoundedCornerShape(36.dp),
    extraLarge = RoundedCornerShape(44.dp)
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ReefTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Fixed brand colors. The system wallpaper colors are not used.
    val colorScheme = if (darkTheme) DarkColors else LightColors

    App.colorScheme = colorScheme

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        shapes = AppShapes,
        typography = AppTypography,
        content = content
    )
}
