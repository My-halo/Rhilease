package com.aistudio.rhileaseme.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color

private val ObsidianBg = Color(0xFF0D1117)
private val CharcoalPanel = Color(0xFF161B22)
private val ElevatedSlatePanel = Color(0xFF1C2330)
private val SlateBorder = Color(0xFF2A3342)
private val OffWhiteText = Color(0xFFE8EDF4)
private val MutedSilver = Color(0xFF9AA7B8)
private val WarmAmber = Color(0xFFF0B429)
private val SeafoamTeal = Color(0xFF38B6A5)
private val DarkInk = Color(0xFF0A0D12)
private val ErrorRed = Color(0xFFFF6B6B)

val RhileasemeColorScheme = darkColorScheme(
    primary = WarmAmber,
    onPrimary = DarkInk,
    primaryContainer = ElevatedSlatePanel,
    onPrimaryContainer = WarmAmber,
    secondary = SeafoamTeal,
    onSecondary = DarkInk,
    secondaryContainer = CharcoalPanel,
    onSecondaryContainer = SeafoamTeal,
    tertiary = OffWhiteText,
    onTertiary = DarkInk,
    background = ObsidianBg,
    onBackground = OffWhiteText,
    surface = CharcoalPanel,
    onSurface = OffWhiteText,
    surfaceVariant = ElevatedSlatePanel,
    onSurfaceVariant = MutedSilver,
    outline = SlateBorder,
    outlineVariant = SlateBorder,
    error = ErrorRed,
    onError = DarkInk
)
