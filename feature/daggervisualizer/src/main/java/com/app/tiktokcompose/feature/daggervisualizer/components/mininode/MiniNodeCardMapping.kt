package com.app.tiktokcompose.feature.daggervisualizer.components.mininode

import androidx.compose.ui.graphics.Color
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.daggervisualizer.graph.NodeType

internal fun NodeType.toAccentColor(): Color = when (this) {
    NodeType.COMPONENT          -> DaggerColors.AccentOrange
    NodeType.MODULE             -> DaggerColors.AccentBlue
    NodeType.QUALIFIER          -> DaggerColors.AccentYellow
    NodeType.SINGLETON_INSTANCE -> DaggerColors.AccentNeon
    NodeType.FACTORY            -> DaggerColors.AccentCyan
    NodeType.INJECTED_TARGET    -> DaggerColors.AccentPurple
}

internal fun NodeType.toEmoji(): String = when (this) {
    NodeType.COMPONENT          -> "🚀"
    NodeType.MODULE             -> "📦"
    NodeType.QUALIFIER          -> "🔑"
    NodeType.SINGLETON_INSTANCE -> "🔁"
    NodeType.FACTORY            -> "🏭"
    NodeType.INJECTED_TARGET    -> "🎯"
}