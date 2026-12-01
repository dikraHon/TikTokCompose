package com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode

@Composable
internal fun NodeDescription(
    node: GraphNode,
    modifier: Modifier = Modifier,
) {
    Text(
        text = node.description,
        fontSize = 10.5.sp,
        color = Color.LightGray,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        lineHeight = 14.sp,
        modifier = modifier,
    )
}