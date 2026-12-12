/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package id.nabeat.music.music.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class RegaColors(
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val surfaceElevated: Color,
    val surfaceContainer: Color,
    val surfaceContainerHigh: Color,
    val surfaceContainerHighest: Color,
    val primaryAccent: Color,
    val onAccent: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val borderMuted: Color,
    val borderSubtle: Color,
    val border: Color,
    val ripple: Color,
    val glassBase: Color,
    val glassTint: Color,
    val glassBorder: Color,
    val glassHighlight: Color,
    val glassModal: Color,
    val isDark: Boolean,
)

/**
 * NABEAT palette — deep black with crimson→violet energy.
 * Taken from the NaBeat mark: #E00040 crimson, #6000D0 violet.
 */
val RegaDarkColors = RegaColors(
    background = Color(0xFF08060A),
    surface = Color(0xFF121016),
    surfaceVariant = Color(0xFF1A1720),
    surfaceElevated = Color(0xFF1A1720),
    surfaceContainer = Color(0xFF0D0B11),
    surfaceContainerHigh = Color(0xFF16131C),
    surfaceContainerHighest = Color(0xFF1F1B26),
    primaryAccent = Color(0xFFE00040),
    onAccent = Color(0xFFFFFFFF),
    textPrimary = Color(0xFFF8F6FA),
    textSecondary = Color(0xFF9A93A6),
    textMuted = Color(0xFF6B6478),
    borderMuted = Color(0x24FFFFFF),
    borderSubtle = Color(0x14FFFFFF),
    border = Color(0x2EF01060),
    ripple = Color(0x33E00040),
    glassBase = Color(0xFF121016),
    glassTint = Color(0xFF160E1E),
    glassBorder = Color(0x33F01060),
    glassHighlight = Color(0x1AFF3D6E),
    glassModal = Color(0xFF16131C),
    isDark = true,
)

val RegaLightColors = RegaColors(
    background = Color(0xFFFAF8FB),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFF4F0F6),
    surfaceElevated = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFF7F3F9),
    surfaceContainerHighest = Color(0xFFEDE6F1),
    primaryAccent = Color(0xFFC40039),
    onAccent = Color(0xFFFFFFFF),
    textPrimary = Color(0xFF0F0B13),
    textSecondary = Color(0xFF5E5568),
    textMuted = Color(0xFF8E8598),
    borderMuted = Color(0xFFE8E0EC),
    borderSubtle = Color(0xFFF1EAF4),
    border = Color(0xFFE8E0EC),
    ripple = Color(0x1AC40039),
    glassBase = Color(0xFFFFFFFF),
    glassTint = Color(0xFFFFF6F9),
    glassBorder = Color(0xFFE8E0EC),
    glassHighlight = Color(0x0AC40039),
    glassModal = Color(0xFFFFFFFF),
    isDark = false,
)

object RegaColor {
    val Background = Color(0xFF08060A)
    val Surface = Color(0xFF121016)
    val SurfaceVariant = Color(0xFF1A1720)
    val SurfaceElevated = Color(0xFF1A1720)
    val SurfaceContainer = Color(0xFF0D0B11)
    val SurfaceContainerHigh = Color(0xFF16131C)
    val SurfaceContainerHighest = Color(0xFF1F1B26)
    val PrimaryAccent = Color(0xFFE00040)
    val OnAccent = Color(0xFFFFFFFF)
    val TextPrimary = Color(0xFFF8F6FA)
    val TextSecondary = Color(0xFF9A93A6)
    val TextMuted = Color(0xFF6B6478)
    val BorderMuted = Color(0x24FFFFFF)
    val BorderSubtle = Color(0x14FFFFFF)
    val Border = Color(0x2EF01060)
    val Ripple = Color(0x33E00040)
    val GlassBase = Color(0xFF121016)
    val GlassTint = Color(0xFF160E1E)
    val GlassBorder = Color(0x33F01060)
    val GlassHighlight = Color(0x1AFF3D6E)
    val GlassModal = Color(0xFF16131C)
}

val LocalRegaColors = staticCompositionLocalOf { RegaDarkColors }
typealias NaBeatColors = RegaColors
val NaBeatDarkColors = RegaDarkColors
val NaBeatLightColors = RegaLightColors
val NaBeatColor = RegaColor
val LocalNaBeatColors = LocalRegaColors
val LocalTabularTimeStyle = staticCompositionLocalOf { TabularTimeStyle }

val CinematicDarkColorScheme: ColorScheme = darkColorScheme(
    primary = RegaDarkColors.primaryAccent,
    onPrimary = RegaDarkColors.onAccent,
    primaryContainer = Color(0xFF3A0018),
    onPrimaryContainer = Color(0xFFFFB3C7),
    secondary = RegaDarkColors.textSecondary,
    onSecondary = RegaDarkColors.background,
    secondaryContainer = Color(0xFF1F1B26),
    onSecondaryContainer = RegaDarkColors.textPrimary,
    tertiary = Color(0xFF8A4DFF),
    onTertiary = Color(0xFFF6EEFF),
    background = RegaDarkColors.background,
    onBackground = RegaDarkColors.textPrimary,
    surface = RegaDarkColors.surface,
    onSurface = RegaDarkColors.textPrimary,
    surfaceVariant = RegaDarkColors.surfaceVariant,
    onSurfaceVariant = RegaDarkColors.textSecondary,
    surfaceContainer = RegaDarkColors.surfaceContainer,
    surfaceContainerHigh = RegaDarkColors.surfaceContainerHigh,
    surfaceContainerHighest = RegaDarkColors.surfaceContainerHighest,
    surfaceContainerLow = RegaDarkColors.surface,
    surfaceContainerLowest = RegaDarkColors.background,
    outline = Color(0x33FFFFFF),
    outlineVariant = Color(0x1AFFFFFF),
    surfaceTint = Color.Transparent,
    inverseSurface = Color(0xFFFAF8FB),
    inverseOnSurface = Color(0xFF08060A),
    inversePrimary = Color(0xFFA80030),
    error = Color(0xFFE5484D),
    onError = Color.White,
)

val CinematicLightColorScheme: ColorScheme = lightColorScheme(
    primary = RegaLightColors.primaryAccent,
    onPrimary = RegaLightColors.onAccent,
    primaryContainer = Color(0xFFFBE0E8),
    onPrimaryContainer = Color(0xFF5A0020),
    secondary = RegaLightColors.textSecondary,
    onSecondary = RegaLightColors.background,
    secondaryContainer = RegaLightColors.surfaceVariant,
    onSecondaryContainer = RegaLightColors.textPrimary,
    tertiary = Color(0xFF7A2FE0),
    onTertiary = Color.White,
    background = RegaLightColors.background,
    onBackground = RegaLightColors.textPrimary,
    surface = RegaLightColors.surface,
    onSurface = RegaLightColors.textPrimary,
    surfaceVariant = RegaLightColors.surfaceVariant,
    onSurfaceVariant = RegaLightColors.textSecondary,
    surfaceContainer = RegaLightColors.surfaceContainer,
    surfaceContainerHigh = RegaLightColors.surfaceContainerHigh,
    surfaceContainerHighest = RegaLightColors.surfaceContainerHighest,
    surfaceContainerLow = RegaLightColors.surface,
    surfaceContainerLowest = RegaLightColors.background,
    outline = Color(0xFFD6C9DC),
    outlineVariant = Color(0xFFE8E0EC),
    surfaceTint = Color.Transparent,
    inverseSurface = Color(0xFF1A1720),
    inverseOnSurface = Color(0xFFF8F6FA),
    inversePrimary = Color(0xFFFF6B95),
    error = Color(0xFFD93A3F),
    onError = Color.White,
)

val DefaultThemeColor = Color(0xFFE00040)
val LegacyAmberThemeColor = Color(0xFFE5A93C)
val SystemDynamicThemeColor = Color.Transparent

@Composable
fun NaBeatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    pureBlack: Boolean = false,
    themeColor: Color = DefaultThemeColor,
    content: @Composable () -> Unit,
) {
    val baseColorScheme = if (darkTheme) CinematicDarkColorScheme else CinematicLightColorScheme

    val colorScheme = remember(baseColorScheme, pureBlack, darkTheme) {
        if (darkTheme && pureBlack) {
            baseColorScheme.pureBlack(true)
        } else {
            baseColorScheme
        }
    }

    val regaColors = when {
        darkTheme && pureBlack -> RegaDarkColors.copy(
            background = Color.Black,
            surface = Color.Black,
            surfaceContainer = Color.Black,
            glassBase = Color.Black,
            glassTint = Color.Black,
            glassModal = Color.Black,
        )
        darkTheme -> RegaDarkColors
        else -> RegaLightColors
    }

    CompositionLocalProvider(
        LocalRegaColors provides regaColors,
        LocalTabularTimeStyle provides TabularTimeStyle,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = RegaTypography,
            shapes = NaBeatShapes,
            content = content,
        )
    }
}

@Composable
fun RegaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    pureBlack: Boolean = false,
    themeColor: Color = DefaultThemeColor,
    content: @Composable () -> Unit,
) = NaBeatTheme(
    darkTheme = darkTheme,
    pureBlack = pureBlack,
    themeColor = themeColor,
    content = content,
)

fun ColorScheme.pureBlack(apply: Boolean) =
    if (apply) {
        copy(
            surface = Color.Black,
            background = Color.Black,
        )
    } else {
        this
    }
