package com.example.gallery.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gallery.data.repository.GalleryRepository
import com.example.gallery.domein.MediaItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

const val GALLERY_TAG = "MyGallery"

@HiltViewModel
class GalleryViewModel @Inject constructor(
    private val galleryRepository: GalleryRepository
): ViewModel() {
    private val _allMedia = MutableStateFlow<List<MediaItem>>(listOf())
    val allMedia = _allMedia.asStateFlow()

    init {
        getMedia()
    }

    private fun getMedia() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                _allMedia.value = galleryRepository.getImagePaths()
            } catch (e: Exception) {
                Log.e(GALLERY_TAG, "Error during getting media: ${e.message}")
            }
        }
    }
}