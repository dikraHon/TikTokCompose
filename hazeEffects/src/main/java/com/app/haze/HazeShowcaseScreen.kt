package com.app.haze

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.ExperimentalHazeApi
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass
import dev.chrisbanes.haze.hazeSource

@OptIn(ExperimentalHazeApi::class)
@Composable
fun HazeShowcaseScreen(
    modifier: Modifier = Modifier
) {
    val hazeEffect = remember { HazeState() }
    var offsetX by remember { mutableFloatStateOf(value = 0f) }
    var offsetY by remember { mutableFloatStateOf(value = 0f) }

    var selectedStyleIsRegular by remember { mutableStateOf(value = true) }
    var tintAlpha by remember { mutableFloatStateOf(value = 0.16f) }
    var chromaticAberration by remember { mutableFloatStateOf(value = 0.5f) }

    val baseStyle = if (
        selectedStyleIsRegular
    ) {
        GlassStyle.regular
    } else {
        GlassStyle.clear
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            modifier = modifier
                .fillMaxSize()
                .hazeSource(state = hazeEffect),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = modifier
                .align(alignment = Alignment.Center)
                .offset {
                    IntOffset(
                        x = offsetX.toInt(),
                        y = offsetY.toInt()
                    )
                }
                .pointerInput(key1 = Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        offsetY += dragAmount.x
                        offsetY += dragAmount.y
                    }
                }
                .size(size = 50.dp)
                .hazeGlass(
                    input = HazeInput.Sources(state = hazeEffect),
                    style = baseStyle.then {
                        shape(shape = RoundedCornerShape(size = 28.dp))
                        tint(color = Color.White.copy(alpha = tintAlpha))
                        chromaticAberrationStrength(strength = chromaticAberration)
                    },
                )
                .border(
                    width = 2.dp,
                    shape = RoundedCornerShape(size = 28.dp),
                    color = Color.White.copy(alpha = 0.5f)
                )
                .padding(all = 20.dp),
            contentAlignment = Alignment.Center
        ) {

        }
    }
}
