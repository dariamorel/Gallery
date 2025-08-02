package com.example.gallery.presentation.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import coil3.compose.AsyncImage
import com.example.gallery.domein.MediaItem

@Composable
fun PhotoCard(photo: MediaItem, modifier: Modifier = Modifier) {
    if (photo.type != MediaItem.MediaType.PHOTO) {
        throw Exception("Not photo was provided")
    }

    AsyncImage(
        model = photo.uri,
        contentDescription = "photo",
        modifier = modifier.fillMaxSize(),
        alignment = Alignment.Center
    )
}