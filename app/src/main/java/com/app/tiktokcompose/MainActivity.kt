package com.app.tiktokcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.app.tiktokcompose.feature.movies.DaggerVisualizerScreen
import com.app.tiktokcompose.core.theme.TikTokComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as TikTokApplication
        setContent {
            TikTokComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DaggerVisualizerScreen(
                        factory = app.kinoComponent.getDaggerViewModelFactory()
                    )
                }
            }
        }
    }
}
