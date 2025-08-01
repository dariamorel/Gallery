package com.example.gallery.presentation.components

data class MediaItem(
    val id: Long,
    val type: MediaType,
    val uri: String,
) {
    enum class MediaType(name: String) {
        PHOTO("Photo"), VIDEO("Video")
    }
}