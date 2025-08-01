package com.example.gallery.presentation.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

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
