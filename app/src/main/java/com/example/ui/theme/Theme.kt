package com.example.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme =
  darkColorScheme(
    primary = Accent,
    secondary = Bull,
    tertiary = Neutral,
    background = BgPrimary,
    surface = BgSecondary,
    onPrimary = TextMain,
    onSecondary = BgPrimary,
    onTertiary = BgPrimary,
    onBackground = TextMain,
    onSurface = TextMain,
    surfaceVariant = BgElevated,
    onSurfaceVariant = TextDim,
    error = Bear,
    onError = TextMain
  )

private val LightColorScheme =
  lightColorScheme(
    primary = Primary,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    secondaryContainer = SecondaryContainer,
    onSecondaryContainer = OnSecondaryContainer,
    background = BgPrimary,
    surface = BgSecondary,
    onBackground = TextMain,
    onSurface = TextMain,
    surfaceVariant = BgElevated,
    onSurfaceVariant = TextDim,
    error = Bear,
    onError = androidx.compose.ui.graphics.Color.White,
    outline = Outline
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false, // Force light theme
  dynamicColor: Boolean = false, // Force custom palette
  content: @Composable () -> Unit,
) {
  val colorScheme = LightColorScheme
  val view = LocalView.current
  if (!view.isInEditMode) {
    SideEffect {
      val window = (view.context as Activity).window
      window.statusBarColor = colorScheme.background.toArgb()
      WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
    }
  }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
