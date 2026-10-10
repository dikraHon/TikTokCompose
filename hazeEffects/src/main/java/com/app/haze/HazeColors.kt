package com.app.haze

import androidx.compose.ui.graphics.Color

object HazeColors {
    val StaticShadow = Color.Black.copy(alpha = 0.12f)
    val StaticBodyLight = Color.White.copy(alpha = 0.45f)
    val StaticBodyDark = Color.White.copy(alpha = 0.10f)
    val StaticHighlight = Color.White.copy(alpha = 0.85f)

    val SplashStreak = Color.White.copy(alpha = 0.70f)
    val SplashRing = Color.White.copy(alpha = 0.80f)
    val SplashParticleColor = Color.White.copy(alpha = 0.90f)

    val MainGlassTint = Color.White.copy(alpha = 0.25f)
    val MainGlassBorder = Color.White.copy(alpha = 0.3f)
    val ClearGlassTint = Color(0xFF007AFF).copy(alpha = 0.12f)

    val TrailShadow = Color.Black.copy(alpha = 0.20f)
    val TrailGradientTop = Color(0xFF0099FF).copy(alpha = 0.05f)
    val TrailGradientBottom = Color(0xFF0055FF).copy(alpha = 0.18f)

    val Transparent = Color.Transparent

    val HeadShadow = Color.Black.copy(alpha = 0.35f)
    val HeadFocusLight = Color.White.copy(alpha = 0.65f)
    val HeadFocusBlue = Color(0xFF00B2FF).copy(alpha = 0.30f)
    val HeadGlint = Color.White.copy(alpha = 0.92f)
    val HeadCausticArc = Color(0xFF80D8FF).copy(alpha = 0.70f)
}
