package com.example.gallery.data.repository

import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import com.example.gallery.MyApp
import com.example.gallery.domein.MediaItem
import javax.inject.Inject


class GalleryRepository @Inject constructor() {

    private var allMedia: List<MediaItem> = listOf()

    /**
     * Получаем список с путями к фотографиям.
     */
    fun getImagePaths(): List<MediaItem> {
        if (allMedia.isNotEmpty()) {
            return allMedia
        }

        val ctx = MyApp.getAppContext()
        val imgList = mutableListOf<MediaItem>()
        val contentUri = MediaStore.Files.getContentUri("external")
        val isSDPresent = Environment.getExternalStorageState() == Environment.MEDIA_MOUNTED

        if (isSDPresent) {
            // какую информацию о фотографии хотим получать
            val columns = arrayOf(
                MediaStore.MediaColumns._ID,
                MediaStore.MediaColumns.MIME_TYPE,
                MediaStore.MediaColumns.DATE_ADDED
            )

            // по какому параметру хотим сортировать фотографии
            val orderBy = "${MediaStore.MediaColumns.DATE_ADDED} DESC"

            // создаем курсор для перемещения по фотографиям
            ctx.contentResolver.query(
                contentUri,
                columns,
                null,
                null,
                orderBy
            )?.use { cursor ->
                val idColumn = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns._ID)
                val mimeTypeColumn = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns.MIME_TYPE)

                while (cursor.moveToNext()) {
                    val id = cursor.getLong(idColumn)
                    val mimeType = cursor.getString(mimeTypeColumn)

                    val uri = Uri.withAppendedPath(contentUri, id.toString())

                    val type = when {
                        mimeType == null -> null
                        mimeType.startsWith("image") -> MediaItem.MediaType.PHOTO
                        mimeType.startsWith("video") -> MediaItem.MediaType.VIDEO
                        else -> null
                    }

                    if (type != null && uri != null) {
                        imgList.add(MediaItem(id, type, uri.toString()))
                    }
                }
            }
        }

        return imgList
    }
}