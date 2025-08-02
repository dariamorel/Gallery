package com.example.gallery.presentation.components

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MediaItem(
    val id: Long,
    val type: MediaType,
    val uri: String,
): Parcelable {
    @Parcelize
    enum class MediaType(val type: String): Parcelable {
        PHOTO("Photo"), VIDEO("Video")
    }
}