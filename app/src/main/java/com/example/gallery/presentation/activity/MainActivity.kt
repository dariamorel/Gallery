package com.example.gallery.presentation.activity

import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.gallery.MyApp
import com.example.gallery.presentation.ui.StartScreen
import com.example.gallery.presentation.viewModel.GALLERY_TAG
import com.example.gallery.presentation.viewModel.PermissionViewModel
import com.example.gallery.ui.theme.GalleryTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GalleryTheme {
                val permissionViewModel = PermissionViewModel()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StartScreen(permissionViewModel, Modifier.padding(innerPadding))
                }
            }
        }
    }
}