package com.example.gallery.presentation.ui

import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.gallery.domein.MediaItem
import com.example.gallery.presentation.components.PhotoCard
import com.example.gallery.presentation.components.VideoCard
import com.example.gallery.presentation.viewModel.GalleryViewModel

@Composable
fun Pager(
    mediaIdx: Int,
    modifier: Modifier = Modifier,
    viewModel: GalleryViewModel = hiltViewModel()
) {
    val allMedia by viewModel.allMedia.collectAsState()
    val pagerState = rememberPagerState(mediaIdx) { allMedia.size }

    val loadedMedia = remember { mutableStateMapOf<Int, MediaItem>() }

    HorizontalPager(
        state = pagerState,
        modifier = modifier,
        key = { it }
    ) { page ->
        val mediaItem = allMedia.getOrNull(page)
        if (mediaItem != null) {
            loadedMedia.getOrPut(page) { mediaItem }.let { cachedItem ->
                when (cachedItem.type) {
                    MediaItem.MediaType.PHOTO -> PhotoCard(cachedItem, modifier)
                    MediaItem.MediaType.VIDEO -> VideoCard(cachedItem, page == pagerState.currentPage, modifier)
                }
            }
        }
    }
}