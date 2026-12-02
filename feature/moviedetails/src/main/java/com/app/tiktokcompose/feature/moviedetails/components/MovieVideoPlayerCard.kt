package com.app.tiktokcompose.feature.moviedetails.components

import android.net.Uri
import androidx.annotation.OptIn
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.PlayerView
import coil.compose.AsyncImage
import com.app.tiktokcompose.core.theme.DaggerColors

private val FullscreenVector: ImageVector = ImageVector.Builder(
    name = "Fullscreen",
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f
).path(fill = SolidColor(Color.White)) {
    moveTo(7f, 14f)
    lineTo(5f, 14f)
    lineTo(5f, 19f)
    lineTo(10f, 19f)
    lineTo(10f, 17f)
    lineTo(7f, 17f)
    close()
    moveTo(5f, 10f)
    lineTo(7f, 10f)
    lineTo(7f, 7f)
    lineTo(10f, 7f)
    lineTo(10f, 5f)
    lineTo(5f, 5f)
    close()
    moveTo(17f, 17f)
    lineTo(14f, 17f)
    lineTo(14f, 19f)
    lineTo(19f, 19f)
    lineTo(19f, 14f)
    lineTo(17f, 14f)
    close()
    moveTo(14f, 5f)
    lineTo(14f, 7f)
    lineTo(17f, 7f)
    lineTo(17f, 10f)
    lineTo(19f, 10f)
    lineTo(19f, 5f)
    close()
}.build()

private val FullscreenExitVector: ImageVector = ImageVector.Builder(
    name = "FullscreenExit",
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f
).path(fill = SolidColor(Color.White)) {
    moveTo(5f, 16f)
    lineTo(8f, 16f)
    lineTo(8f, 19f)
    lineTo(10f, 19f)
    lineTo(10f, 14f)
    lineTo(5f, 14f)
    close()
    moveTo(8f, 8f)
    lineTo(5f, 8f)
    lineTo(5f, 10f)
    lineTo(10f, 10f)
    lineTo(10f, 5f)
    lineTo(8f, 5f)
    close()
    moveTo(14f, 19f)
    lineTo(16f, 19f)
    lineTo(16f, 16f)
    lineTo(19f, 16f)
    lineTo(19f, 14f)
    lineTo(14f, 14f)
    close()
    moveTo(16f, 8f)
    lineTo(16f, 5f)
    lineTo(14f, 5f)
    lineTo(14f, 10f)
    lineTo(19f, 10f)
    lineTo(19f, 8f)
    close()
}.build()

@OptIn(UnstableApi::class)
@Composable
fun MovieVideoPlayerCard(
    videoUrl: String = "",
    posterUrl: String = "",
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var isFullScreen by remember { mutableStateOf(false) }
    var hasError by remember { mutableStateOf(false) }

    val exoPlayer = remember(videoUrl) {
        if (videoUrl.isEmpty()) null
        else {
            val httpDataSourceFactory = DefaultHttpDataSource.Factory()
                .setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .setAllowCrossProtocolRedirects(true)
                .setConnectTimeoutMs(15000)
                .setReadTimeoutMs(15000)
            val mediaSourceFactory = DefaultMediaSourceFactory(httpDataSourceFactory)

            ExoPlayer.Builder(context)
                .setMediaSourceFactory(mediaSourceFactory)
                .build().apply {
                    addListener(object : Player.Listener {
                        override fun onPlayerError(error: PlaybackException) {
                            hasError = true
                        }
                    })
                    val mediaItem = MediaItem.fromUri(Uri.parse(videoUrl))
                    setMediaItem(mediaItem)
                    prepare()
                    playWhenReady = false
                }
        }
    }

    DisposableEffect(videoUrl) {
        onDispose {
            exoPlayer?.release()
        }
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = DaggerColors.AccentCyan,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Трейлер фильма",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                if (videoUrl.isNotEmpty() && !hasError) {
                    IconButton(
                        onClick = { isFullScreen = true },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = FullscreenVector,
                            contentDescription = "Full screen",
                            tint = DaggerColors.AccentCyan,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                if (videoUrl.isEmpty() || hasError || exoPlayer == null) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(DaggerColors.DarkCardBg),
                        contentAlignment = Alignment.Center
                    ) {
                        if (posterUrl.isNotEmpty()) {
                            AsyncImage(
                                model = posterUrl,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.78f))
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(Color(0x66000000), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.Gray,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "🎬 Трейлер недоступен",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Видео трейлера для этого фильма отсутствует",
                                fontSize = 11.sp,
                                color = Color.LightGray
                            )
                        }
                    }
                } else {
                    AndroidView(
                        factory = { ctx ->
                            PlayerView(ctx).apply {
                                player = exoPlayer
                                useController = true
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }

    if (isFullScreen && exoPlayer != null && !hasError) {
        Dialog(
            onDismissRequest = { isFullScreen = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false,
                decorFitsSystemWindows = false
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
            ) {
                AndroidView(
                    factory = { ctx ->
                        PlayerView(ctx).apply {
                            player = exoPlayer
                            useController = true
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )

                IconButton(
                    onClick = { isFullScreen = false },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 40.dp, end = 16.dp)
                        .background(Color(0xAA000000), CircleShape)
                ) {
                    Icon(
                        imageVector = FullscreenExitVector,
                        contentDescription = "Exit full screen",
                        tint = Color.White
                    )
                }
            }
        }
    }
}