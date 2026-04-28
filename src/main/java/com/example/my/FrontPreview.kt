package com.example.my

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.delay

@Composable
fun FrontPreview(
    video: Video,
    onPlay: (Video) -> Unit
) {

    val context = LocalContext.current

    val player = remember {
        ExoPlayer.Builder(context).build().apply {
            volume = 0f                 // mute preview
            repeatMode = ExoPlayer.REPEAT_MODE_ONE
        }
    }

    var showVideo by remember { mutableStateOf(true) }

    // preview only few seconds then stop
    LaunchedEffect(video.url) {

        showVideo = true

        player.setMediaItem(
            MediaItem.fromUri(video.url)
        )

        player.prepare()
        player.playWhenReady = true

        delay(15000)   // 15 seconds preview

        player.pause()
        showVideo = false
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
    ) {

        if (showVideo) {

            AndroidView(
                factory = {
                    PlayerView(it).apply {
                        this.player = player
                        useController = false
                    }
                },
                modifier = Modifier.fillMaxSize()
            )

        } else {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
            )
        }

        // dark overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f))
        )

        // title + play button front view
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {

            Text(
                text = video.title,
                color = Color.White,
                fontSize = 28.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    onPlay(video)   // full video player
                },
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                )
            ) {
                Text(
                    text = "▶ Play",
                    color = Color.Black
                )
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            player.release()
        }
    }
}