package com.example.gallery.presentation.activity

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.example.gallery.presentation.components.MediaItem
import com.example.gallery.presentation.ui.PhotoCard
import com.example.gallery.presentation.ui.VideoCard
import com.example.gallery.ui.theme.GalleryTheme

class MediaActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GalleryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val media = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        intent.getParcelableExtra("media", MediaItem::class.java)
                    } else {
                        intent.getParcelableExtra("media")
                    }

                    val modifier = Modifier.padding(innerPadding)
                    when (media?.type) {
                        MediaItem.MediaType.PHOTO -> PhotoCard(media, modifier)
                        MediaItem.MediaType.VIDEO -> VideoCard(media, modifier)
                        null -> Text("Can't open a media file", modifier = modifier, textAlign = TextAlign.Center)
                    }
                }
            }
        }
    }
}