package com.rahulrv.mvianimalcompose.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Material Design 3 Color System
 *
 * Migrated from Astryx to M3. We use a nature-inspired seed color (#2E7D32 - Green)
 * that compliments animal imagery while following M3 tonal palettes.
 *
 * Light and Dark schemes are generated following M3 guidelines with:
 * - Primary: Deep green for nature/wildlife theme
 * - Secondary: Earthy muted tones
 * - Tertiary: Teal for accent variety
 * - Neutral: Clean, modern background
 *
 * Supports dynamic color on Android 12+ via Material You
 */

// Seed colors - used to generate tonal palettes
object AppSeedColors {
    val PrimarySeed = Color(0xFF2E7D32) // Forest green - nature theme
    val SecondarySeed = Color(0xFF52634F)
    val TertiarySeed = Color(0xFF386667)
    val NeutralSeed = Color(0xFF5C5F5B)
}

// Material 3 Light Color Scheme - Custom nature theme
val md_theme_light_primary = Color(0xFF336D36)
val md_theme_light_onPrimary = Color(0xFFFFFFFF)
val md_theme_light_primaryContainer = Color(0xFFB7F2B3)
val md_theme_light_onPrimaryContainer = Color(0xFF00210C)
val md_theme_light_secondary = Color(0xFF52634F)
val md_theme_light_onSecondary = Color(0xFFFFFFFF)
val md_theme_light_secondaryContainer = Color(0xFFD5E8CF)
val md_theme_light_onSecondaryContainer = Color(0xFF111F0E)
val md_theme_light_tertiary = Color(0xFF386667)
val md_theme_light_onTertiary = Color(0xFFFFFFFF)
val md_theme_light_tertiaryContainer = Color(0xFFBCEBEC)
val md_theme_light_onTertiaryContainer = Color(0xFF002020)
val md_theme_light_error = Color(0xFFBA1A1A)
val md_theme_light_errorContainer = Color(0xFFFFDAD6)
val md_theme_light_onError = Color(0xFFFFFFFF)
val md_theme_light_onErrorContainer = Color(0xFF410002)
val md_theme_light_background = Color(0xFFFCFDF6)
val md_theme_light_onBackground = Color(0xFF1A1C18)
val md_theme_light_surface = Color(0xFFFCFDF6)
val md_theme_light_onSurface = Color(0xFF1A1C18)
val md_theme_light_surfaceVariant = Color(0xFFDFE5D9)
val md_theme_light_onSurfaceVariant = Color(0xFF424941)
val md_theme_light_outline = Color(0xFF72796E)
val md_theme_light_outlineVariant = Color(0xFFC3C9BE)
val md_theme_light_scrim = Color(0xFF000000)
val md_theme_light_inverseSurface = Color(0xFF2F312D)
val md_theme_light_inverseOnSurface = Color(0xFFF0F1EB)
val md_theme_light_inversePrimary = Color(0xFF9BD49D)
val md_theme_light_surfaceDim = Color(0xFFDCDCD6)
val md_theme_light_surfaceBright = Color(0xFFFCFDF6)
val md_theme_light_surfaceContainerLowest = Color(0xFFFFFFFF)
val md_theme_light_surfaceContainerLow = Color(0xFFF6F6F0)
val md_theme_light_surfaceContainer = Color(0xFFF0F1EB)
val md_theme_light_surfaceContainerHigh = Color(0xFFEBEBE5)
val md_theme_light_surfaceContainerHighest = Color(0xFFE5E5DF)

// Material 3 Dark Color Scheme
val md_theme_dark_primary = Color(0xFF9BD49D)
val md_theme_dark_onPrimary = Color(0xFF00390E)
val md_theme_dark_primaryContainer = Color(0xFF1D5221)
val md_theme_dark_onPrimaryContainer = Color(0xFFB7F2B3)
val md_theme_dark_secondary = Color(0xFFB9CCB3)
val md_theme_dark_onSecondary = Color(0xFF253423)
val md_theme_dark_secondaryContainer = Color(0xFF3B4B37)
val md_theme_dark_onSecondaryContainer = Color(0xFFD5E8CF)
val md_theme_dark_tertiary = Color(0xFFA0CFD0)
val md_theme_dark_onTertiary = Color(0xFF003637)
val md_theme_dark_tertiaryContainer = Color(0xFF1E4E4F)
val md_theme_dark_onTertiaryContainer = Color(0xFFBCEBEC)
val md_theme_dark_error = Color(0xFFFFB4AB)
val md_theme_dark_errorContainer = Color(0xFF93000A)
val md_theme_dark_onError = Color(0xFF690005)
val md_theme_dark_onErrorContainer = Color(0xFFFFDAD6)
val md_theme_dark_background = Color(0xFF10140F)
val md_theme_dark_onBackground = Color(0xFFE0E4DC)
val md_theme_dark_surface = Color(0xFF10140F)
val md_theme_dark_onSurface = Color(0xFFE0E4DC)
val md_theme_dark_surfaceVariant = Color(0xFF424941)
val md_theme_dark_onSurfaceVariant = Color(0xFFC3C9BE)
val md_theme_dark_outline = Color(0xFF8D9389)
val md_theme_dark_outlineVariant = Color(0xFF424941)
val md_theme_dark_scrim = Color(0xFF000000)
val md_theme_dark_inverseSurface = Color(0xFFE0E4DC)
val md_theme_dark_inverseOnSurface = Color(0xFF2F312D)
val md_theme_dark_inversePrimary = Color(0xFF336D36)
val md_theme_dark_surfaceDim = Color(0xFF10140F)
val md_theme_dark_surfaceBright = Color(0xFF363A35)
val md_theme_dark_surfaceContainerLowest = Color(0xFF0B0F0A)
val md_theme_dark_surfaceContainerLow = Color(0xFF1A1C18)
val md_theme_dark_surfaceContainer = Color(0xFF1E201D)
val md_theme_dark_surfaceContainerHigh = Color(0xFF282B27)
val md_theme_dark_surfaceContainerHighest = Color(0xFF333532)

// Legacy tokens kept for backward compatibility - now map to M3
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)
val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Additional M3 semantic colors for animal categories using M3 tonal system
object CategoryColors {
    val BlueLight = Color(0xFF006399)
    val GreenLight = Color(0xFF336D36)
    val OrangeLight = Color(0xFF8B5000)
    val RedLight = Color(0xFFBA1A1A)
    val PurpleLight = Color(0xFF6D5E0F)
    val TealLight = Color(0xFF006A60)
}
