package com.example.gallery

import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat.startActivity

@RequiresApi(Build.VERSION_CODES.R)
@Composable
fun StartScreen(modifier: Modifier = Modifier) {
    val ctx = LocalContext.current

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                if (checkPermission(ctx)) {
                    val intent = Intent(ctx, GalleryActivity::class.java)
                    ctx.startActivity(intent)
                } else {
                    requestPermission(ctx)
                }
            }
        ) {
            Text("Start")
        }
    }
}