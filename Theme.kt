package com.byteblox.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

enum class ThemeScheme(val displayName: String, val subtitle: String) {
    NEON_TECH("Neon Tech", "Dark navy, glowing purple & cyan highlights"),
    PLAYFUL_LEARNING("Playful Learning", "Soft lavender, cheerful blue & bright yellow"),
    HACKER_LAB("Hacker Lab", "Terminal dark, neon green & matrix focus"),
    CREATIVE_PLAYGROUND("Creative Playground", "Vibrant cards, pink, orange & green accents")
}

enum class ThemePreference(val displayName: String) {
    AUTO_BY_SCREEN("Auto (Matches Module)"),
    NEON_TECH("Neon Tech"),
    PLAYFUL_LEARNING("Playful Learning"),
    HACKER_LAB("Hacker Lab"),
    CREATIVE_PLAYGROUND("Creative Playground")
}

@Immutable
data class ByteBloxPalette(
    val scheme: ThemeScheme,
    val isDark: Boolean,
    val background: Color,
    val backgroundSecondary: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val neuLightShadow: Color,
    val neuDarkShadow: Color,
    val neuInsetSurface: Color,
    val primary: Color,
    val secondary: Color,
    val accent: Color,
    val success: Color,
    val warning: Color,
    val danger: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val border: Color,
    val codeBg: Color,
    val codeText: Color
)

val LocalByteBloxPalette = staticCompositionLocalOf {
    paletteFor(ThemeScheme.NEON_TECH, isDark = true)
}

fun paletteFor(scheme: ThemeScheme, isDark: Boolean): ByteBloxPalette {
    return when (scheme) {
        ThemeScheme.NEON_TECH -> if (isDark) {
            ByteBloxPalette(
                scheme = scheme,
                isDark = true,
                background = Color(0xFF161B2E),
                backgroundSecondary = Color(0xFF1A2036),
                surface = Color(0xFF1B2239),
                surfaceElevated = Color(0xFF212945),
                neuLightShadow = Color(0xFF2B3559),
                neuDarkShadow = Color(0xFF0A0D18),
                neuInsetSurface = Color(0xFF111525),
                primary = ByteBloxColors.ElectricPurple,
                secondary = ByteBloxColors.NeonBlue,
                accent = ByteBloxColors.BrightYellow,
                success = ByteBloxColors.Green,
                warning = ByteBloxColors.Orange,
                danger = ByteBloxColors.ErrorRed,
                textPrimary = ByteBloxColors.SoftWhite,
                textSecondary = ByteBloxColors.DarkTextSecondary,
                border = Color(0xFF2C365C),
                codeBg = Color(0xFF0C101E),
                codeText = ByteBloxColors.NeonBlue
            )
        } else {
            ByteBloxPalette(
                scheme = scheme,
                isDark = false,
                background = Color(0xFFE7ECF6),
                backgroundSecondary = Color(0xFFDDE4F2),
                surface = Color(0xFFEAF0FA),
                surfaceElevated = Color(0xFFE0E7F5),
                neuLightShadow = Color(0xFFFFFFFF),
                neuDarkShadow = Color(0xFFBFC8DF),
                neuInsetSurface = Color(0xFFDCE2F0),
                primary = Color(0xFF7B2FF7),
                secondary = Color(0xFF009EC4),
                accent = Color(0xFFD99100),
                success = Color(0xFF139E68),
                warning = Color(0xFFD86B1F),
                danger = Color(0xFFD92D4D),
                textPrimary = ByteBloxColors.LightTextPrimary,
                textSecondary = ByteBloxColors.LightTextSecondary,
                border = Color(0xFFCDD6EC),
                codeBg = Color(0xFF121831),
                codeText = ByteBloxColors.NeonBlue
            )
        }

        ThemeScheme.PLAYFUL_LEARNING -> if (isDark) {
            ByteBloxPalette(
                scheme = scheme,
                isDark = true,
                background = Color(0xFF1A1633),
                backgroundSecondary = Color(0xFF201B3E),
                surface = Color(0xFF211C40),
                surfaceElevated = Color(0xFF2A2450),
                neuLightShadow = Color(0xFF342D61),
                neuDarkShadow = Color(0xFF0D0B1C),
                neuInsetSurface = Color(0xFF141129),
                primary = ByteBloxColors.Lavender,
                secondary = ByteBloxColors.NeonBlue,
                accent = ByteBloxColors.BrightYellow,
                success = ByteBloxColors.Green,
                warning = ByteBloxColors.Orange,
                danger = ByteBloxColors.ErrorRed,
                textPrimary = ByteBloxColors.SoftWhite,
                textSecondary = Color(0xFFD1C9F2),
                border = Color(0xFF3E3573),
                codeBg = Color(0xFF0F0C24),
                codeText = ByteBloxColors.BrightYellow
            )
        } else {
            ByteBloxPalette(
                scheme = scheme,
                isDark = false,
                background = Color(0xFFECE8FA),
                backgroundSecondary = Color(0xFFE3DDF7),
                surface = Color(0xFFEFECFC),
                surfaceElevated = Color(0xFFE4DEF8),
                neuLightShadow = Color(0xFFFFFFFF),
                neuDarkShadow = Color(0xFFC5BBE3),
                neuInsetSurface = Color(0xFFE0DAF5),
                primary = Color(0xFF7E3AF2),
                secondary = Color(0xFF0891B2),
                accent = Color(0xFFD97706),
                success = Color(0xFF0F9D69),
                warning = Color(0xFFEA580C),
                danger = Color(0xFFE11D48),
                textPrimary = ByteBloxColors.LightTextPrimary,
                textSecondary = ByteBloxColors.LightTextSecondary,
                border = Color(0xFFD1C7F2),
                codeBg = Color(0xFF171333),
                codeText = ByteBloxColors.SoftWhite
            )
        }

        ThemeScheme.HACKER_LAB -> if (isDark) {
            ByteBloxPalette(
                scheme = scheme,
                isDark = true,
                background = Color(0xFF0D171C),
                backgroundSecondary = Color(0xFF111E25),
                surface = Color(0xFF122028),
                surfaceElevated = Color(0xFF172933),
                neuLightShadow = Color(0xFF203845),
                neuDarkShadow = Color(0xFF050A0D),
                neuInsetSurface = Color(0xFF091216),
                primary = ByteBloxColors.HackerGreen,
                secondary = ByteBloxColors.NeonBlue,
                accent = ByteBloxColors.BrightYellow,
                success = ByteBloxColors.HackerGreen,
                warning = ByteBloxColors.Orange,
                danger = ByteBloxColors.ErrorRed,
                textPrimary = Color(0xFFE6FFF4),
                textSecondary = Color(0xFF93C7B3),
                border = Color(0xFF223C47),
                codeBg = Color(0xFF060C10),
                codeText = ByteBloxColors.HackerGreen
            )
        } else {
            ByteBloxPalette(
                scheme = scheme,
                isDark = false,
                background = Color(0xFFE2F1EA),
                backgroundSecondary = Color(0xFFD6EAE0),
                surface = Color(0xFFE6F4ED),
                surfaceElevated = Color(0xFFD9ECE3),
                neuLightShadow = Color(0xFFFFFFFF),
                neuDarkShadow = Color(0xFFB3CFC2),
                neuInsetSurface = Color(0xFFD4E8DF),
                primary = Color(0xFF0E9F6E),
                secondary = Color(0xFF0284C7),
                accent = Color(0xFFD97706),
                success = Color(0xFF059669),
                warning = Color(0xFFEA580C),
                danger = Color(0xFFE11D48),
                textPrimary = Color(0xFF0D231B),
                textSecondary = Color(0xFF396153),
                border = Color(0xFFB2DFCE),
                codeBg = ByteBloxColors.HackerBg,
                codeText = ByteBloxColors.HackerGreen
            )
        }

        ThemeScheme.CREATIVE_PLAYGROUND -> if (isDark) {
            ByteBloxPalette(
                scheme = scheme,
                isDark = true,
                background = Color(0xFF1C1330),
                backgroundSecondary = Color(0xFF24183D),
                surface = Color(0xFF24193D),
                surfaceElevated = Color(0xFF2E214F),
                neuLightShadow = Color(0xFF3B2B63),
                neuDarkShadow = Color(0xFF0D0818),
                neuInsetSurface = Color(0xFF150E26),
                primary = ByteBloxColors.Pink,
                secondary = ByteBloxColors.BrightYellow,
                accent = ByteBloxColors.Green,
                success = ByteBloxColors.Green,
                warning = ByteBloxColors.Orange,
                danger = ByteBloxColors.ErrorRed,
                textPrimary = ByteBloxColors.SoftWhite,
                textSecondary = Color(0xFFE2C8F8),
                border = Color(0xFF473173),
                codeBg = Color(0xFF0E081C),
                codeText = ByteBloxColors.BrightYellow
            )
        } else {
            ByteBloxPalette(
                scheme = scheme,
                isDark = false,
                background = Color(0xFFF3ECE6),
                backgroundSecondary = Color(0xFFEBE1D8),
                surface = Color(0xFFF6F0EA),
                surfaceElevated = Color(0xFFEDE4DC),
                neuLightShadow = Color(0xFFFFFFFF),
                neuDarkShadow = Color(0xFFD1C2B6),
                neuInsetSurface = Color(0xFFE8DED5),
                primary = Color(0xFFD9267A),
                secondary = Color(0xFF8338EC),
                accent = Color(0xFFEA6B14),
                success = Color(0xFF109E69),
                warning = Color(0xFFD97706),
                danger = Color(0xFFDC2626),
                textPrimary = ByteBloxColors.LightTextPrimary,
                textSecondary = ByteBloxColors.LightTextSecondary,
                border = Color(0xFFDFD0C3),
                codeBg = ByteBloxColors.DeepNavy,
                codeText = ByteBloxColors.BrightYellow
            )
        }
    }
}

@Composable
fun ByteBloxTheme(
    scheme: ThemeScheme = ThemeScheme.NEON_TECH,
    isDark: Boolean = true,
    content: @Composable () -> Unit
) {
    val palette = paletteFor(scheme, isDark)
    val colorScheme = if (isDark) {
        darkColorScheme(
            primary = palette.primary,
            onPrimary = ByteBloxColors.DeepNavy,
            secondary = palette.secondary,
            onSecondary = ByteBloxColors.DeepNavy,
            tertiary = palette.accent,
            background = palette.background,
            onBackground = palette.textPrimary,
            surface = palette.surface,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.surfaceElevated,
            onSurfaceVariant = palette.textSecondary,
            outline = palette.border,
            error = palette.danger
        )
    } else {
        lightColorScheme(
            primary = palette.primary,
            onPrimary = Color.White,
            secondary = palette.secondary,
            onSecondary = Color.White,
            tertiary = palette.accent,
            background = palette.background,
            onBackground = palette.textPrimary,
            surface = palette.surface,
            onSurface = palette.textPrimary,
            surfaceVariant = palette.surfaceElevated,
            onSurfaceVariant = palette.textSecondary,
            outline = palette.border,
            error = palette.danger
        )
    }

    CompositionLocalProvider(LocalByteBloxPalette provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ByteBloxTypography,
            content = content
        )
    }
}
