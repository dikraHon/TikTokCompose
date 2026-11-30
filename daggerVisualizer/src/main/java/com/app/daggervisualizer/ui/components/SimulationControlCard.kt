package com.app.daggervisualizer.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun SimulationControlCard(
    isSimulating: Boolean,
    onRunSimulation: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accentNeon = DaggerColors.AccentNeon

    Card(
        modifier = modifier
            .width(280.dp)
            .height(130.dp),
        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.5.dp, accentNeon.copy(alpha = 0.7f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Line 1: Title & Status Badge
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

            // Line 2: Subtitle Description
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

            // Line 3: Button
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

            // Line 4: Animated Progress Bar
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
