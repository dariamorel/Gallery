package com.example.gallery.presentation.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.gallery.domein.MediaItem
import androidx.media3.common.MediaItem.fromUri

@Composable
fun VideoCard(video: MediaItem, modifier: Modifier = Modifier) {
    if (video.type != MediaItem.MediaType.VIDEO) {
        throw Exception("Not photo was provided")
    }

    val ctx = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val player = remember { ExoPlayer.Builder(ctx).build().apply {
        setMediaItem(fromUri(video.uri))
        prepare()
        playWhenReady = true
    } }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) {
                player.pause()
            } else if (event == Lifecycle.Event.ON_RESUME) {
                player.play()
            }
        }
        // подписываемся на события жизненного цикла composable функции
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            player.release()
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    AndroidView(
        factory = {
            PlayerView(it).apply {
                setPlayer(player)
            }
        },
        update = {},
        modifier = modifier.fillMaxSize()
    )
}