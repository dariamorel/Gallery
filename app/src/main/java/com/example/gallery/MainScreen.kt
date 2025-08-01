package com.example.gallery

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import coil.compose.rememberImagePainter
import java.io.File

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    Text(
        "Main Screen!",
        modifier = modifier
    )
//    val ctx = LocalContext.current.applicationContext
//    // получаем список фотоографий
//
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(3),
//        modifier = Modifier.padding(10.dp)
//    ) {
//        imgList.forEach { img ->
//            item {
//                Card(
//                    onClick = {
//                        val intent = Intent(ctx, CardActivity::class.java)
//                        intent.putExtra("img", img)
//                        ctx.startActivity(intent)
//                    },
//                    modifier = Modifier
//                        .padding(3.dp)
//                        .width(100.dp)
//                        .height(100.dp),
//                ) {
//                    Column(
//                        Modifier
//                            .fillMaxSize()
//                            .fillMaxHeight()
//                            .fillMaxWidth(),
//                        horizontalAlignment = Alignment.CenterHorizontally,
//                        verticalArrangement = Arrangement.Center
//                    ) {
//                        val imgFile = File(img)
//                        Image(
//                            painter = rememberAsyncImagePainter(model = imgFile),
//                            contentDescription = "photo",
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .fillMaxHeight()
//                        )
//                    }
//                }
//            }
//        }
//    }
}
