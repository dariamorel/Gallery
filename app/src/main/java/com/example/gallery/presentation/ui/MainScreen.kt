package com.example.gallery.presentation.ui

import android.content.Intent
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.gallery.presentation.activity.MediaActivity
import com.example.gallery.presentation.components.GridItem
import com.example.gallery.presentation.components.MediaItem
import com.example.gallery.presentation.viewModel.GalleryViewModel


@Composable
fun MainScreen(
    viewModel: GalleryViewModel,
    modifier: Modifier = Modifier
    ) {
    val imgList by viewModel.imgList.collectAsState()
    val ctx = LocalContext.current

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier.padding(10.dp)
    ) {
        imgList.forEach {
            item {
                GridItem(mediaItem = it) {
                    val intent = Intent(ctx, MediaActivity::class.java)
                    intent.putExtra("media", it)
                    ctx.startActivity(intent)
                }
            }
        }
    }
}
