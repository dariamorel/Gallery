package com.example.gallery.presentation.ui

import android.content.Intent
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.gallery.presentation.activity.MediaActivity
import com.example.gallery.presentation.components.GridItem
import com.example.gallery.presentation.viewModel.GalleryViewModel


@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: GalleryViewModel = hiltViewModel()
    ) {
    val allMedia by viewModel.allMedia.collectAsState()
    val ctx = LocalContext.current

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier
    ) {
        allMedia.forEachIndexed { index, media ->
            item {
                GridItem(mediaItem = media) {
                    val intent = Intent(ctx, MediaActivity::class.java)
                    intent.putExtra("mediaIdx", index)
                    ctx.startActivity(intent)
                }
            }
        }
    }
}
