import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.my.Video

@Composable
fun PlayerScreen(
    video: Video,
    onBack: () -> Unit
) {

    val context = LocalContext.current
    val loadControl = remember {
        DefaultLoadControl.Builder()
            .setBufferDurationsMs(3000, 8000, 1000, 1500)
            .build()
    }
    val player = remember {
        ExoPlayer.Builder(context)
            .setLoadControl(loadControl)
            .build().apply {

                setMediaItem(MediaItem.fromUri(video.url))
                prepare()
                playWhenReady = true
            }
    }

    var isFullScreen by remember { mutableStateOf(false) }

    BackHandler {
        if (isFullScreen) {
            isFullScreen = false
        } else {
            player.release()
            onBack()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        AndroidView(
            factory = {
                PlayerView(it).apply {
                    this.player = player
                    useController = true

                    setFullscreenButtonClickListener {
                        isFullScreen = !isFullScreen
                    }

                }
            },

            modifier = Modifier.fillMaxSize()
        )
    }

    //  FULLSCREEN SCREEN
    if (isFullScreen) {

        Dialog(
            onDismissRequest = { isFullScreen = false }
        ) {
            Box(Modifier.fillMaxSize()) {

                AndroidView(
                    factory = {
                        PlayerView(it).apply {
                            this.player = player
                            useController = true
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }


}