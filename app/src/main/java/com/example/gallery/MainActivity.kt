package com.example.gallery

import android.Manifest
import android.Manifest.permission.READ_EXTERNAL_STORAGE
import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.fonts.FontStyle
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.gallery.ui.theme.GalleryTheme

const val IMG_TAG = "IMG"

class MyApp : Application() {
    companion object {
        private var instance: MyApp? = null

        fun getAppContext(): Context {
            return instance?.applicationContext ?:
            throw IllegalStateException("Application not initialized")
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GalleryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StartScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray,
        deviceId: Int
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId)
        Log.d(IMG_TAG, "Permissions requested")

        when(requestCode) {
            101 ->
                if(grantResults.isNotEmpty()) {
                    Log.d(IMG_TAG, "Permissions got")
                    val storageAccepted = (grantResults[0] == PackageManager.PERMISSION_GRANTED)

                    // если доступ к файлам получен
                    val toastMessage = if (storageAccepted) "Permission accepted" else "Permission denied"
                    Toast.makeText(this, toastMessage, Toast.LENGTH_SHORT).show()
                }
        }
    }


    /**
     * Получаем список с путям к фотографиям.
     */
    fun getImagePaths(): List<String> {
        val ctx = applicationContext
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