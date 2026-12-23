package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = BrahuiDarkTealPrimary,
    onPrimary = BrahuiDarkTealOnPrimary,
    primaryContainer = BrahuiDarkTealContainer,
    onPrimaryContainer = BrahuiDarkTealOnContainer,
    secondary = BrahuiDarkTerracotta,
    secondaryContainer = BrahuiDarkTerracottaContainer,
    tertiary = BrahuiDarkSaffron,
    tertiaryContainer = BrahuiDarkSaffronContainer,
    background = BrahuiDarkBackground,
    surface = BrahuiDarkSurface,
    surfaceVariant = BrahuiDarkSurfaceVariant,
    onSurface = BrahuiDarkOnSurface,
    onSurfaceVariant = BrahuiDarkOnSurfaceVariant
)

private val LightColorScheme = lightColorScheme(
    primary = BrahuiTealPrimary,
    onPrimary = BrahuiTealOnPrimary,
    primaryContainer = BrahuiTealContainer,
    onPrimaryContainer = BrahuiTealOnContainer,
    secondary = BrahuiTerracotta,
    secondaryContainer = BrahuiTerracottaContainer,
    onSecondaryContainer = BrahuiTerracottaOnContainer,
    tertiary = BrahuiSaffronGold,
    tertiaryContainer = BrahuiGoldContainer,
    onTertiaryContainer = BrahuiGoldOnContainer,
    background = BrahuiWarmBackground,
    surface = BrahuiCardSurface,
    surfaceVariant = BrahuiSurfaceVariant,
    onSurface = BrahuiOnSurface,
    onSurfaceVariant = BrahuiOnSurfaceVariant,
    outline = BrahuiOutline
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Prefer curated palette for distinctive Baloch/Brahui visual branding
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
