package com.rahulrv.mvianimalcompose.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

/**
 * Compatibility shim: Previously Astryx Design System, now Material Design 3
 *
 * This file now maps Material 3 to the old Astryx token API so that existing
 * components can still compile while we migrate to pure M3.
 *
 * New code should use MaterialTheme directly and NOT use AstryxThemeTokens.
 */

// --- Compatibility color holder that maps to M3 MaterialTheme ---
@Immutable
data class AstryxColors(
    val accent: Color = md_theme_light_primary,
    val accentMuted: Color = md_theme_light_primaryContainer,
    val backgroundBody: Color = md_theme_light_background,
    val backgroundSurface: Color = md_theme_light_surface,
    val backgroundCard: Color = md_theme_light_surface,
    val backgroundMuted: Color = md_theme_light_surfaceVariant,
    val backgroundInverted: Color = md_theme_light_inverseSurface,
    val textPrimary: Color = md_theme_light_onSurface,
    val textSecondary: Color = md_theme_light_onSurfaceVariant,
    val textDisabled: Color = md_theme_light_outline,
    val textAccent: Color = md_theme_light_primary,
    val border: Color = md_theme_light_outlineVariant,
    val borderEmphasized: Color = md_theme_light_outline,
    val skeleton: Color = md_theme_light_surfaceVariant,
    val overlay: Color = md_theme_light_scrim,
    val success: Color = md_theme_light_primary,
    val successMuted: Color = md_theme_light_primaryContainer,
    val error: Color = md_theme_light_error,
    val errorMuted: Color = md_theme_light_errorContainer,
    val warning: Color = Color(0xFF8B5000),
    val warningMuted: Color = Color(0xFFFFDCB8),
    val categoryBlueBg: Color = Color(0xFFD0E4FF),
    val categoryBlueIcon: Color = Color(0xFF004B72),
    val categoryGreenBg: Color = md_theme_light_primaryContainer,
    val categoryGreenIcon: Color = md_theme_light_primary,
    val categoryOrangeBg: Color = Color(0xFFFFDCB8),
    val categoryOrangeIcon: Color = Color(0xFF5E3200),
    val categoryRedBg: Color = md_theme_light_errorContainer,
    val categoryRedIcon: Color = md_theme_light_error,
    val categoryPurpleBg: Color = Color(0xFFE8E0FF),
    val categoryPurpleIcon: Color = Color(0xFF4A3A8A)
)

val AstryxLightColors = AstryxColors()
val AstryxDarkColors = AstryxColors(
    accent = md_theme_dark_primary,
    backgroundBody = md_theme_dark_background,
    backgroundSurface = md_theme_dark_surface,
    backgroundCard = md_theme_dark_surface,
    backgroundMuted = md_theme_dark_surfaceVariant,
    textPrimary = md_theme_dark_onSurface,
    textSecondary = md_theme_dark_onSurfaceVariant
)

// M3 Spacing - Material 3 uses 4dp baseline grid
@Immutable
data class AstryxSpacing(
    val none: Dp = 0.dp,
    val xxs: Dp = 2.dp,
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 8.dp,
    val lg: Dp = 12.dp,
    val xl: Dp = 16.dp,
    val xl2: Dp = 20.dp,
    val xl3: Dp = 24.dp,
    val xl4: Dp = 28.dp,
    val xl5: Dp = 32.dp,
    val xl6: Dp = 36.dp,
    val xl7: Dp = 40.dp,
    val xl8: Dp = 44.dp,
    val xl9: Dp = 48.dp
)
val AstryxSpacingDefault = AstryxSpacing()

// M3 Radius - M3 shape scale: extraSmall=4, small=8, medium=12, large=16, extraLarge=28, full
@Immutable
data class AstryxRadius(
    val none: RoundedCornerShape = RoundedCornerShape(0.dp),
    val inner: RoundedCornerShape = RoundedCornerShape(4.dp),
    val element: RoundedCornerShape = RoundedCornerShape(8.dp),
    val container: RoundedCornerShape = RoundedCornerShape(12.dp),
    val page: RoundedCornerShape = RoundedCornerShape(16.dp),
    val chat: RoundedCornerShape = RoundedCornerShape(28.dp),
    val full: RoundedCornerShape = RoundedCornerShape(50)
)
val AstryxRadiusDefault = AstryxRadius()

object AstryxElevation {
    val Low = 1.dp
    val Medium = 3.dp
    val High = 6.dp
    val None = 0.dp
}

// Compatibility composition locals
val LocalAstryxColors = staticCompositionLocalOf { AstryxLightColors }
val LocalAstryxSpacing = staticCompositionLocalOf { AstryxSpacingDefault }
val LocalAstryxRadius = staticCompositionLocalOf { AstryxRadiusDefault }

object AstryxThemeTokens {
    val colors: AstryxColors @Composable get() = AstryxColors(
        accent = MaterialTheme.colorScheme.primary,
        accentMuted = MaterialTheme.colorScheme.primaryContainer,
        backgroundBody = MaterialTheme.colorScheme.background,
        backgroundSurface = MaterialTheme.colorScheme.surface,
        backgroundCard = MaterialTheme.colorScheme.surface,
        backgroundMuted = MaterialTheme.colorScheme.surfaceVariant,
        backgroundInverted = MaterialTheme.colorScheme.inverseSurface,
        textPrimary = MaterialTheme.colorScheme.onSurface,
        textSecondary = MaterialTheme.colorScheme.onSurfaceVariant,
        textDisabled = MaterialTheme.colorScheme.outline,
        textAccent = MaterialTheme.colorScheme.primary,
        border = MaterialTheme.colorScheme.outlineVariant,
        borderEmphasized = MaterialTheme.colorScheme.outline,
        skeleton = MaterialTheme.colorScheme.surfaceVariant,
        overlay = MaterialTheme.colorScheme.scrim,
        success = MaterialTheme.colorScheme.primary,
        successMuted = MaterialTheme.colorScheme.primaryContainer,
        error = MaterialTheme.colorScheme.error,
        errorMuted = MaterialTheme.colorScheme.errorContainer,
        warning = MaterialTheme.colorScheme.tertiary,
        warningMuted = MaterialTheme.colorScheme.tertiaryContainer,
        categoryBlueBg = MaterialTheme.colorScheme.secondaryContainer,
        categoryBlueIcon = MaterialTheme.colorScheme.onSecondaryContainer,
        categoryGreenBg = MaterialTheme.colorScheme.primaryContainer,
        categoryGreenIcon = MaterialTheme.colorScheme.onPrimaryContainer,
        categoryOrangeBg = MaterialTheme.colorScheme.tertiaryContainer,
        categoryOrangeIcon = MaterialTheme.colorScheme.onTertiaryContainer,
        categoryRedBg = MaterialTheme.colorScheme.errorContainer,
        categoryRedIcon = MaterialTheme.colorScheme.onErrorContainer,
        categoryPurpleBg = MaterialTheme.colorScheme.secondaryContainer,
        categoryPurpleIcon = MaterialTheme.colorScheme.onSecondaryContainer
    )
    val spacing: AstryxSpacing @Composable get() = LocalAstryxSpacing.current
    val radius: AstryxRadius @Composable get() = LocalAstryxRadius.current
}

/**
 * AstryxTheme now delegates to MVIAnimalComposeTheme (Material 3)
 * Deprecated: Use MVIAnimalComposeTheme directly
 */
@Composable
fun AstryxTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Map to M3 theme
    MVIAnimalComposeTheme(darkTheme = darkTheme, dynamicColor = true) {
        CompositionLocalProvider(
            LocalAstryxColors provides AstryxThemeTokens.colors,
            LocalAstryxSpacing provides AstryxSpacingDefault,
            LocalAstryxRadius provides AstryxRadiusDefault
        ) {
            content()
        }
    }
}
