package com.example.gallery.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gallery.data.repository.GalleryRepository
import kotlinx.coroutines.launch

const val GALLERY_TAG = "MyGallery"

class GalleryViewModel(
    private val galleryRepository: GalleryRepository
): ViewModel() {

    fun getMedia() {
        viewModelScope.launch {
            try {
                galleryRepository.getImagePaths()
            } catch (e: Exception) {
                Log.e(GALLERY_TAG, "Error during getting media: ${e.message}")
            }
        }
    }
}