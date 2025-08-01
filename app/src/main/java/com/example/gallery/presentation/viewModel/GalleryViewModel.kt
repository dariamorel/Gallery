package com.example.gallery.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gallery.data.repository.GalleryRepository
import com.example.gallery.presentation.components.MediaItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

const val GALLERY_TAG = "MyGallery"

class GalleryViewModel(
    private val galleryRepository: GalleryRepository
): ViewModel() {
    private val _imgList = MutableStateFlow<List<MediaItem>>(listOf())
    val imgList = _imgList.asStateFlow()

    init {
        getMedia()
    }

    private fun getMedia() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _imgList.value = galleryRepository.getImagePaths()
            } catch (e: Exception) {
                Log.e(GALLERY_TAG, "Error during getting media: ${e.message}")
            }
        }
    }
}