package com.example.gallery.presentation.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.gallery.data.repository.GalleryRepository
import com.example.gallery.presentation.viewModel.GalleryViewModel
import com.example.gallery.presentation.ui.MainScreen
import com.example.gallery.ui.theme.GalleryTheme

class GalleryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val galleryRepository = GalleryRepository()
            val galleryViewModel = GalleryViewModel(galleryRepository)

            GalleryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(galleryViewModel, Modifier.padding(innerPadding))
                }
            }
        }
    }
}