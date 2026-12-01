package com.app.tiktokcompose.feature.daggervisualizer.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors

@Composable
fun SimulationControlCard(
    isSimulating: Boolean,
    onRunSimulation: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accentNeon = DaggerColors.AccentNeon
    val density = LocalDensity.current.density

    val infiniteTransition = rememberInfiniteTransition(label = "3DSimulationGlow")
    val floatY by infiniteTransition.animateFloat(
        initialValue = -2.5f,
        targetValue = 2.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "FloatY"
    )

    val cardGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF2C394E),
            Color(0xFF1E283A),
            Color(0xFF121927)
        )
    )

    val bevelHighlight = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.35f),
            Color.Transparent
        )
    )

    Box(
        modifier = modifier
            .width(280.dp)
            .height(130.dp)
            .graphicsLayer {
                translationY = if (isSimulating) floatY else 0f
                rotationX = 3f
                rotationY = -2f
                cameraDistance = 14f * density
            }
            .shadow(
                elevation = if (isSimulating) 16.dp else 10.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = if (isSimulating) accentNeon else Color.Black,
                spotColor = if (isSimulating) DaggerColors.AccentCyan else Color.Black
            )
            .border(
                width = if (isSimulating) 2.5.dp else 1.5.dp,
                color = if (isSimulating) accentNeon else DaggerColors.BorderDark,
                shape = RoundedCornerShape(16.dp)
            )
            .background(cardGradient, RoundedCornerShape(16.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(bevelHighlight)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "⚡ Dagger 2 Resolution",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 13.5.sp,
                        color = Color.White
                    )

                    Surface(
                        color = if (isSimulating) accentNeon.copy(alpha = 0.2f) else Color(0xFF1E293B),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = if (isSimulating) "RUNNING..." else "READY",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace,
                            color = if (isSimulating) accentNeon else Color.Gray,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = if (isSimulating)
                        "Simulating build sequence step-by-step..."
                    else
                        "Animate & highlight node instantiation order on the map.",
                    fontSize = 10.5.sp,
                    color = accentNeon,
                    lineHeight = 14.sp,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = onRunSimulation,
                    enabled = !isSimulating,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentNeon,
                        contentColor = Color.Black,
                        disabledContainerColor = Color(0xFF1E293B),
                        disabledContentColor = Color.Gray
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isSimulating) "Injecting..." else "Run Simulation",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 12.sp
                    )
                }

                AnimatedVisibility(visible = isSimulating) {
                    Column(modifier = Modifier.padding(top = 4.dp)) {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(3.dp),
                            color = accentNeon,
                            trackColor = Color(0xFF1E293B)
                        )
                    }
                }
            }
        }
    }
}
