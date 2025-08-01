package com.example.gallery.data.repository

import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import com.example.gallery.presentation.activity.IMG_TAG
import com.example.gallery.presentation.activity.MyApp

class GalleryRepository {

    private var imgList: List<String> = listOf()

    /**
     * Получаем список с путями к фотографиям.
     */
    fun getImagePaths(): List<String> {
        if (imgList.isNotEmpty()) {
            return imgList
        }

        val ctx = MyApp.getAppContext()
        val imgList: MutableList<String> = ArrayList()
        val isSDPresent = Environment.getExternalStorageState() == Environment.MEDIA_MOUNTED

        if (isSDPresent) {
            // какую информацию о фотографии хотим получать
            val columns = arrayOf(MediaStore.Images.Media.DATA, MediaStore.Images.Media._ID)
            // по какому параметру хотим сортировать фотографии
            val orderBy = MediaStore.Images.Media._ID

            // создаем курсор для перемещения по фотографиям
            val cursor = ctx.contentResolver.query(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                columns,
                null,
                null,
                orderBy
            )

            val n = cursor!!.count
            for (i in 0 until n) {
                if (imgList.size > 8) {
                    break
                }

                cursor.moveToPosition(i * 3)

                // получаем номер стобца, в котором хранится путь к фотографии
                val dataColumnIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATA)
                // получаем путь к фотографии
                imgList.add(cursor.getString(dataColumnIndex))
            }
            cursor.close()
        }
        Log.d(IMG_TAG, "Count of photos: ${imgList.size}")
        return imgList
    }
}