package com.example.gallery.presentation.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.video.videoFrameMillis
import com.example.gallery.presentation.components.MediaItem

@Composable
fun PhotoCard(photo: MediaItem, modifier: Modifier = Modifier) {
    if (photo.type != MediaItem.MediaType.PHOTO) {
        throw Exception("Not photo was provided")
    }

    AsyncImage(
        model = photo.uri,
        contentDescription = "photo",
        modifier = Modifier.fillMaxSize(),
        alignment = Alignment.Center
    )
}