package com.example.gallery.presentation.ui

import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.gallery.presentation.activity.GalleryActivity
import com.example.gallery.presentation.viewModel.PermissionViewModel

@RequiresApi(Build.VERSION_CODES.R)
@Composable
fun StartScreen(
    modifier: Modifier = Modifier,
    viewModel: PermissionViewModel = hiltViewModel()
) {
    val ctx = LocalContext.current

    LaunchedEffect(Unit) {
        if (viewModel.checkPermission(ctx)) {
            val intent = Intent(ctx, GalleryActivity::class.java)
            ctx.startActivity(intent)
        }
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                if (viewModel.checkPermission(ctx)) {
                    val intent = Intent(ctx, GalleryActivity::class.java)
                    ctx.startActivity(intent)
                } else {
                    viewModel.requestPermission(ctx)
                }
            }
        ) {
            Text("Start")
        }
    }
}